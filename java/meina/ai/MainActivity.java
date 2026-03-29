package meina.ai;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.Settings;
import android.widget.Toast;
import android.media.MediaPlayer;

import meina.ai.modmenu.FullVideoView; // your splash video player
import meina.ai.modmenu.CrashHandler;
import meina.ai.modmenu.FloatingModMenuService;

public class MainActivity extends Activity {

    public String GameActivity = "com.sybogames.chili.multidex.ChiliMultidexSupportActivity";
    public boolean hasLaunched = false;

    static {
        System.loadLibrary("Meina");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 🔹 Create splash video view
        FullVideoView splash = new FullVideoView(this);
        splash.setVideoAsset("annette/splash_video.mp4");

        // 🔹 When the video finishes, start Unity
        splash.setOnVideoFinishedListener(new FullVideoView.OnVideoFinishedListener() {
            @Override
            public void onVideoFinished() {
                Start(MainActivity.this);
                launchGame();
            }
        });

        setContentView(splash);
        splash.start();
    }

    private void launchGame() {
        if (!hasLaunched) {
            try {
                Intent intent = new Intent(this, Class.forName(GameActivity));
                startActivity(intent);
                hasLaunched = true;
                finish();
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    public static void Start(final Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(context)) {
            Toast.makeText(context, "Overlay permission is required", Toast.LENGTH_LONG).show();
            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + context.getPackageName()));
            context.startActivity(intent);
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    System.exit(1);
                }
            }, 5000);
        } else {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    CrashHandler.init(context, false);
                    context.startService(new Intent(context, FloatingModMenuService.class));
                }
            }, 500);
        }
    }
}