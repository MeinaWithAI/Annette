package meina.ai.modmenu;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.AlertDialog;
import android.app.Service;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.text.Html;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import android.os.Looper;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import android.content.pm.Signature;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.widget.RelativeLayout.ALIGN_PARENT_LEFT;
import static android.widget.RelativeLayout.ALIGN_PARENT_RIGHT;
import android.widget.HorizontalScrollView;
import android.view.animation.LinearInterpolator;
import android.view.LayoutInflater;
import org.xml.sax.ErrorHandler;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.AnimationDrawable;
import java.io.IOException;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.BitmapDrawable;
import java.io.InputStream;
import android.animation.ObjectAnimator;
import android.animation.Animator;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.Window;
import android.animation.ArgbEvaluator;
import android.animation.TimeAnimator;
import android.graphics.drawable.StateListDrawable;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.animation.AlphaAnimation;
import org.w3c.dom.Text;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.Handler;
import android.os.IBinder;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.Locale;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.view.Display;
import android.util.DisplayMetrics;
import android.os.BatteryManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.Environment;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import android.media.MediaPlayer;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import java.io.IOException;
import java.io.File;
import android.graphics.Paint;
import android.graphics.ColorFilter;
import android.graphics.drawable.LayerDrawable;
import android.graphics.Path;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.content.res.AssetFileDescriptor;
import android.opengl.GLES11Ext;
import android.view.WindowManager;
import android.graphics.PixelFormat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import android.content.Context;
import android.graphics.PixelFormat;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.TextView;
import android.content.Context;
import android.os.Build;
import android.opengl.GLES20;
import android.os.Environment;
import android.annotation.SuppressLint;
import android.widget.Toast;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import android.os.IBinder;
import android.os.Looper;
import java.net.SocketException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import android.net.Proxy;
import android.text.TextUtils;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Looper;
import android.os.Handler;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import java.util.Enumeration;
import java.util.Iterator;
import android.app.Application;
import android.app.Activity;
import android.os.Bundle;
import android.view.animation.OvershootInterpolator;
import android.view.animation.AlphaAnimation;
import android.content.res.AssetFileDescriptor;
import android.graphics.Matrix;
import android.graphics.PixelFormat;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Gravity;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import android.view.Choreographer;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.LayerDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import android.opengl.GLSurfaceView;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.view.MotionEvent;
import android.view.KeyEvent;
import android.view.ViewTreeObserver;
import android.view.View;
import android.widget.LinearLayout;
import android.graphics.Rect;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.json.JSONObject;
import java.io.File;
import java.io.FileWriter;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
class FloatingTextOverlay {
    private final Context context;
    private final WindowManager windowManager;
    private final List<FloatingText> floatingTexts = new ArrayList<>(2);
    private final int screenWidth, screenHeight;
    private boolean isRunning = false;
    private final Choreographer choreographer = Choreographer.getInstance();
    private long lastFrameTimeNanos = 0;
    private final Choreographer.FrameCallback frameCallback =
            new Choreographer.FrameCallback() {
        @Override
        public void doFrame(long frameTimeNanos) {
            if (!isRunning) return;
            if (lastFrameTimeNanos == 0) {
                lastFrameTimeNanos = frameTimeNanos;
                choreographer.postFrameCallback(this);
                return;
            }
            float deltaSeconds =
                    (frameTimeNanos - lastFrameTimeNanos) / 1_000_000_000f;
            lastFrameTimeNanos = frameTimeNanos;
            for (int i = 0, size = floatingTexts.size(); i < size; i++) {
                floatingTexts.get(i).updatePosition(deltaSeconds);
            }
            choreographer.postFrameCallback(this);
        }
    };
    public FloatingTextOverlay(Context context) {
        this.context = context.getApplicationContext();
        this.windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics metrics = context.getResources().getDisplayMetrics();
        screenWidth = metrics.widthPixels;
        screenHeight = metrics.heightPixels;
        int overlayType = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                : WindowManager.LayoutParams.TYPE_PHONE;
        int flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                | WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
                | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE;
        floatingTexts.add(new FloatingText(
                "@MeinaWithAI",
                120, 120,          
                0, 0,
                overlayType,
                flags
        ));
        floatingTexts.add(new FloatingText(
                "discord.gg/x7esVwErK6",
                -120, 120,
                screenWidth - 400,
                screenHeight / 3,
                overlayType,
                flags
        ));
    }
    public void show() {
        if (isRunning) return;
        isRunning = true;
        lastFrameTimeNanos = 0;
        for (int i = 0; i < floatingTexts.size(); i++) {
            FloatingText ft = floatingTexts.get(i);
            try {
                windowManager.addView(ft.view, ft.params);
            } catch (Exception ignored) {}
        }
        choreographer.postFrameCallback(frameCallback);
    }
    public void hide() {
        if (!isRunning) return;
        isRunning = false;
        choreographer.removeFrameCallback(frameCallback);
        for (int i = 0; i < floatingTexts.size(); i++) {
            FloatingText ft = floatingTexts.get(i);
            try {
                windowManager.removeView(ft.view);
            } catch (Exception ignored) {}
        }
    }
    private class FloatingText {
        final TextView view;
        final WindowManager.LayoutParams params;
        int speedX, speedY;     
        float x, y;
        int width = -1, height = -1;
        FloatingText(String text,
                     int speedX, int speedY,
                     int startX, int startY,
                     int type, int flags) {
            this.speedX = speedX;
            this.speedY = speedY;
            this.x = startX;
            this.y = startY;
            view = new TextView(context);
            view.setText(text);
            view.setTextColor(Color.WHITE);
            view.setTextSize(16f);
            view.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
            view.setBackgroundColor(0x55000000);
            view.setPadding(16, 8, 16, 8);
            params = new WindowManager.LayoutParams(
                    WindowManager.LayoutParams.WRAP_CONTENT,
                    WindowManager.LayoutParams.WRAP_CONTENT,
                    type,
                    flags,
                    PixelFormat.TRANSLUCENT
            );
            params.gravity = Gravity.TOP | Gravity.START;
            params.x = startX;
            params.y = startY;
            view.post(new Runnable() {
                @Override
                public void run() {
                    width = view.getWidth();
                    height = view.getHeight();
                }
            });
        }
        void updatePosition(float deltaSeconds) {
            x += speedX * deltaSeconds;
            y += speedY * deltaSeconds;
            if (width > 0 && height > 0) {
                if (x <= 0 || x + width >= screenWidth) {
                    speedX = -speedX;
                }
                if (y <= 0 || y + height >= screenHeight) {
                    speedY = -speedY;
                }
            }
            int ix = (int) x;
            int iy = (int) y;
            if (params.x != ix || params.y != iy) {
                params.x = ix;
                params.y = iy;
                try {
                    windowManager.updateViewLayout(view, params);
                } catch (IllegalArgumentException ignored) {}
            }
        }
    }
}
class ChromaVideoGLView extends GLSurfaceView {
private int lastHandsType = 0;
    private final ChromaRenderer renderer;
    public ChromaVideoGLView(Context context) {
        super(context);
        setEGLContextClientVersion(2);
        setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        getHolder().setFormat(PixelFormat.TRANSLUCENT);
        setZOrderOnTop(true);
        renderer = new ChromaRenderer(context, this);
        setRenderer(renderer);
        setRenderMode(RENDERMODE_WHEN_DIRTY);
    }
    public void stopPlayback() {
        renderer.release();
    }
    public void setHandsType(int type) {
    lastHandsType = type;
    renderer.setHandsType(type);
}
    private static class ChromaRenderer implements Renderer {
        private static final int VIDEO_COUNT = 2;
        private static final String[] ASSET_NAMES = { "video.mp4", "video2.mp4" };
        private final Context context;
        private final GLSurfaceView view;
        private final MediaPlayer[] players = new MediaPlayer[VIDEO_COUNT];
        private final boolean[] isPrepared = new boolean[VIDEO_COUNT];
        private final boolean[] pendingStart = new boolean[VIDEO_COUNT];
        private final SurfaceTexture[] surfaces = new SurfaceTexture[VIDEO_COUNT];
        private final int[] textureIds = new int[VIDEO_COUNT];
        private final float[] lastAppliedSpeeds = new float[VIDEO_COUNT];
        private FloatBuffer vertexBuffer, texBuffer;
        private int program;
        private final float[] vertices = {
                -1f, 1f, -1f, -1f, 1f, 1f, 1f, -1f
        };
        private final float[] texCoords = {
                0f, 0f, 0f, 1f, 1f, 0f, 1f, 1f
        };
        ChromaRenderer(Context ctx, GLSurfaceView glView) {
            this.context = ctx;
            this.view = glView;
            this.vertexBuffer = createBuffer(vertices);
            this.texBuffer = createBuffer(texCoords);
        }
        @Override
        public void onSurfaceCreated(GL10 gl, EGLConfig config) {
            GLES20.glClearColor(0f, 0f, 0f, 0f);
            program = createProgram(vertexShader, fragmentShader);
            DisplayMetrics dm = context.getResources().getDisplayMetrics();
            for (int i = 0; i < VIDEO_COUNT; i++) {
                textureIds[i] = createTexture();
                final int index = i;
                surfaces[i] = new SurfaceTexture(textureIds[i]);
                surfaces[i].setDefaultBufferSize(dm.widthPixels, dm.heightPixels);
                surfaces[i].setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() {
                    @Override
                    public void onFrameAvailable(SurfaceTexture surface) {
                        view.requestRender();
                    }
                });
                players[i] = new MediaPlayer();
                initMediaPlayer(players[i], surfaces[i], ASSET_NAMES[i], index);
            }
        }
        @Override
        public void onSurfaceChanged(GL10 gl, int w, int h) {
            GLES20.glViewport(0, 0, w, h);
        }
        @Override
        public void onDrawFrame(GL10 gl) {
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                try {
                    float targetSpeed = FloatingModMenuService.getTimescaleValue();
                    for (int i = 0; i < VIDEO_COUNT; i++) {
                        if (isPrepared[i] && players[i] != null && players[i].isPlaying()) {
                            if (Math.abs(lastAppliedSpeeds[i] - targetSpeed) > 0.01f) {
                                lastAppliedSpeeds[i] = targetSpeed;
                                PlaybackParams params = players[i].getPlaybackParams();
                                if (params == null) params = new PlaybackParams();
                                params.setSpeed(targetSpeed);
                                params.setPitch(targetSpeed);
                                players[i].setPlaybackParams(params);
                            }
                        }
                    }
                } catch (Exception e) {}
            }
            for (int i = 0; i < VIDEO_COUNT; i++) {
                if (isPrepared[i] && players[i] != null && players[i].isPlaying()) {
                    surfaces[i].updateTexImage();
                    draw(textureIds[i], i + 1); 
                }
            }
        }
        private void initMediaPlayer(MediaPlayer player, SurfaceTexture st, String asset, final int index) {
            try {
                AssetFileDescriptor afd = context.getAssets().openFd("annette/" + asset);
                player.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
                player.setSurface(new Surface(st));
                player.setLooping(true);
                player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mp) {
                        isPrepared[index] = true;
                        if (pendingStart[index]) {
                            pendingStart[index] = false;
                            mp.seekTo(0);
                            mp.start();
                        }
                    }
                });
                player.prepareAsync();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        public void setHandsType(int type) {
            for (int i = 0; i < VIDEO_COUNT; i++) {
                if (type == i + 1) {
                    if (isPrepared[i]) {
                        players[i].seekTo(0);
                        players[i].start();
                    } else {
                        pendingStart[i] = true;
                    }
                } else {
                    pause(players[i]);
                }
            }
            view.requestRender();
        }
        public void release() {
            for (int i = 0; i < VIDEO_COUNT; i++) {
                pause(players[i]);
                if (players[i] != null) {
                    players[i].release();
                    players[i] = null;
                }
                if (surfaces[i] != null) {
                    surfaces[i].release();
                    surfaces[i] = null;
                }
            }
        }
        private void pause(MediaPlayer mp) {
            if (mp != null && mp.isPlaying()) {
                mp.pause();
                mp.seekTo(0);
            }
        }
        private void draw(int texId, int type) {
            GLES20.glUseProgram(program);
            GLES20.glVertexAttribPointer(0, 2, GLES20.GL_FLOAT, false, 0, vertexBuffer);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, GLES20.GL_FLOAT, false, 0, texBuffer);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
            GLES20.glBindTexture(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, texId);
            GLES20.glUniform1i(GLES20.glGetUniformLocation(program, "u_Texture"), 0);
            GLES20.glUniform1i(GLES20.glGetUniformLocation(program, "u_SourceType"), type);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4);
        }
        private int createTexture() {
            int[] tex = new int[1];
            GLES20.glGenTextures(1, tex, 0);
            GLES20.glBindTexture(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, tex[0]);
            GLES20.glTexParameterf(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameterf(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
            return tex[0];
        }
        private FloatBuffer createBuffer(float[] data) {
            ByteBuffer bb = ByteBuffer.allocateDirect(data.length * 4);
            bb.order(ByteOrder.nativeOrder());
            FloatBuffer buffer = bb.asFloatBuffer();
            buffer.put(data);
            buffer.position(0);
            return buffer;
        }
        private int createProgram(String vSrc, String fSrc) {
            int vShader = loadShader(GLES20.GL_VERTEX_SHADER, vSrc);
            int fShader = loadShader(GLES20.GL_FRAGMENT_SHADER, fSrc);
            int prog = GLES20.glCreateProgram();
            GLES20.glAttachShader(prog, vShader);
            GLES20.glAttachShader(prog, fShader);
            GLES20.glBindAttribLocation(prog, 0, "a_Position");
            GLES20.glBindAttribLocation(prog, 1, "a_TexCoord");
            GLES20.glLinkProgram(prog);
            return prog;
        }
        private int loadShader(int type, String code) {
            int shader = GLES20.glCreateShader(type);
            GLES20.glShaderSource(shader, code);
            GLES20.glCompileShader(shader);
            return shader;
        }
        private static final String vertexShader =
            "attribute vec4 a_Position;" +
            "attribute vec2 a_TexCoord;" +
            "varying vec2 v_TexCoord;" +
            "void main() {" +
            "  gl_Position = a_Position;" +
            "  v_TexCoord = a_TexCoord;" +
            "}";
        private static final String fragmentShader =
            "#extension GL_OES_EGL_image_external : require\n" +
            "precision mediump float;\n" +
            "uniform samplerExternalOES u_Texture;\n" +
            "uniform int u_SourceType;\n" +
            "varying vec2 v_TexCoord;\n" +
            "float getMask(vec2 uv, vec3 key, float thresh) {\n" +
            "  vec4 c = texture2D(u_Texture, uv);\n" +
            "  float chromaDist = c.g - max(c.r, c.b);\n" +
            "  float keyDist = key.g - max(key.r, key.b);\n" +
            "  float similarity = clamp(chromaDist / (keyDist + 0.001), 0.0, 1.0);\n" +
            "  return 1.0 - smoothstep(thresh - 0.05, thresh + 0.05, similarity);\n" +
            "}\n" +
            "void main() {\n" +
            "  vec4 c = texture2D(u_Texture, v_TexCoord);\n" +
            "  vec3 key = (u_SourceType == 1) ? vec3(0.094, 0.945, 0.216) : vec3(0.055, 0.973, 0.0);\n" +
            "  float thresh = (u_SourceType == 1) ? 0.35 : 0.65;\n" +
            // 9-Tap Spatial Blur for true edge feathering
            // Adjust the vec2 radius (e.g. 2.5) to make the feathering thicker/thinner
            "  vec2 radius = vec2(1.5 / 800.0, 1.5 / 600.0);\n" +
            "  float mask = getMask(v_TexCoord, key, thresh);\n" +
            "  mask += getMask(v_TexCoord + vec2(radius.x, 0.0), key, thresh);\n" +
            "  mask += getMask(v_TexCoord + vec2(-radius.x, 0.0), key, thresh);\n" +
            "  mask += getMask(v_TexCoord + vec2(0.0, radius.y), key, thresh);\n" +
            "  mask += getMask(v_TexCoord + vec2(0.0, -radius.y), key, thresh);\n" +
            "  mask += getMask(v_TexCoord + vec2(radius.x, radius.y), key, thresh);\n" +
            "  mask += getMask(v_TexCoord + vec2(-radius.x, radius.y), key, thresh);\n" +
            "  mask += getMask(v_TexCoord + vec2(radius.x, -radius.y), key, thresh);\n" +
            "  mask += getMask(v_TexCoord + vec2(-radius.x, -radius.y), key, thresh);\n" +
            "  mask /= 9.0;\n" +
            // Discard fully transparent pixels immediately to save fill-rate operations (huge perf boost)
            "  if (mask < 0.01) discard;\n" +
            // Despill: suppress harsh green fringes on edges
            "  c.g = min(c.g, mix(max(c.r, c.b) * 1.1, c.g, mask));\n" +
            // Return premultiplied alpha. Android's Translucent SurfaceFlinger expects premultiplied vectors.
            "  gl_FragColor = vec4(c.rgb * mask, mask);\n" +
            "}";
    }
}
public class FloatingModMenuService extends Service {
    public static final String TAG = "Mod_Menu"; 
    int TEXT_COLOR = Color.WHITE;
    int TEXT_COLOR_2 = Color.WHITE;
    int BTN_COLOR = Color.TRANSPARENT;
    int MENU_BG_COLOR = Color.parseColor("#FF122228");
    int MENU_FEATURE_BG_COLOR = Color.TRANSPARENT;
    int MENU_WIDTH = 310;
    int MENU_HEIGHT = 210;
    float MENU_CORNER = 30;
    int ICON_SIZE = 45; 
    float ICON_ALPHA = 0.7f; 
    int ToggleON = Color.GREEN;
    int ToggleOFF = Color.RED;
    int BtnON = Color.parseColor("#1b5e20");
    int BtnOFF = Color.parseColor("#7f0000");
    int CategoryBG = Color.TRANSPARENT;
    int SeekBarColor = Color.parseColor("#FF5000FF");
    int SeekBarProgressColor = Color.parseColor("#FF5000FF");
    int CheckBoxColor = Color.parseColor("#FF5000FF");
    int RadioColor = Color.parseColor("#FF5000FF");
    String NumberTxtColor = "#FF5000FF";
    int LST_MAB = Color.parseColor(new String(Base64.decode("Izk5RkYwMDAw", 0)));
    RelativeLayout mCollapsed, mRootContainer;
    LinearLayout mExpanded, patches, mSettings, mCollapse;
    LinearLayout.LayoutParams scrlLLExpanded, scrlLL;
    WindowManager mWindowManager;
    WindowManager.LayoutParams params;
    ImageView startimage;
    FrameLayout rootFrame;
    ScrollView scrollView;
    /** NEW: Lazy ListView replaces the old patches LinearLayout + ScrollView */
    android.widget.ListView patchesListView;
    FrameLayout menuContent;
    ScrollView settingsScrollView;
    Context getContext = this;
    public static native void DrawOn(ESPView espView, Canvas canvas);
    private WindowManager.LayoutParams espParams;
    private ESPView overlayView;
    private ChromaVideoGLView glView;
    private WindowManager wm;
    private FloatingTextOverlay floatingTextOverlay;
    private int activityReferences = 0;
    private boolean isChangingConfigurations = false;
    private boolean isAppInForeground = true;
    private Handler focusHandler = new Handler();
    private Runnable focusCheckRunnable;
    private boolean wasInForeground = true;
    private boolean isSearching = false;
    private JoystickView joystick;
    private WindowManager.LayoutParams joystickParams;
    private boolean joystickVisible = false;
    public static native void nativeJoystick(float x, float y);
    public static native float getTimescaleValue();
    private FrameLayout joystickContainer;
    private boolean freecamEnabled = false;
    private native void Changes(int featNum, boolean value);
    private ConfigManager configManager;
    private String activeConfig = null;
    private boolean isConfigDialogOpen = false;
    private Handler uiHandler = new Handler(Looper.getMainLooper());
    int ICON_SELECTION = 0;
    String[] ICON_OPTIONS = {"Annette", "YueAdvanced"};
    private Handler handler = new Handler(Looper.getMainLooper());
    private TextView textView;
    private LinearLayout linLayout;
    private MediaPlayer mediaPlayer = null;
    private SeekBar seekBar;
    private SeekBar speedSeekBar;
    private TextView speedLabel;
    boolean stopChecking;
    private final Map<LinearLayout, ArrayList<String>> collapseFeatureMap = new HashMap<>();
    private final Set<LinearLayout> builtCollapses = new HashSet<>();
    private Typeface exoBold;    
    private final Map<Integer, CheckBox> featureCheckBoxes = new HashMap<>();
    private final Map<Integer, SeekBar> featureSeekBars = new HashMap<>();
    private HashMap<Integer,String> featureValues = new HashMap<>();
    private HashMap<Integer, String> pendingConfig = null;
    private boolean configApplied = false;
    private AlertDialog dialog;
    private HashSet<String> favoriteConfigs = new HashSet<>();
    private HashSet<String> lockedConfigs = new HashSet<>();
    private HashMap<String,String> configTags = new HashMap<>();
    private final Map<String, Drawable> cityIconCache = new HashMap<>();
    native void setTitleText(TextView textView);
    native void setHeadingText(TextView textView);
    native String Icon();
    native String Icon2();
    native String lLeft ();
    native String right();
    native String EYE();
    native String InputBGEDT();
    native String InfoIcon();
    native String IconWebViewData();
    native String[] settingsList();
    native String[] getFeatureList();
    native boolean isGameLibLoaded();
    private void showSearchDialog() {
    final Context context = this;
    LinearLayout root = new LinearLayout(context);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setPadding(50, 40, 50, 40);
    root.setBackground(createDialogBackground());
    TextView title = new TextView(context);
    title.setText("Search Features");
    title.setTextSize(20);
    title.setTextColor(Color.WHITE);
    final EditText input = new EditText(context);
    input.setHint("Enter feature name");
    input.setHintTextColor(Color.parseColor("#888888"));
    input.setTextColor(Color.WHITE);
    final CheckBox exactMatchBox = new CheckBox(context);
    exactMatchBox.setText("Exact match");
    exactMatchBox.setTextColor(Color.WHITE);
    LinearLayout buttons = new LinearLayout(context);
    buttons.setGravity(Gravity.END);
    Button cancel = new Button(context);
    cancel.setText("Cancel");
    Button search = new Button(context);
    search.setText("Search");
    buttons.addView(cancel);
    buttons.addView(search);
    root.addView(title);
    root.addView(input);
    root.addView(exactMatchBox);
    root.addView(buttons);
    final AlertDialog dialog = new AlertDialog.Builder(context)
            .setView(root)
            .setCancelable(true)
            .create();
    if (dialog.getWindow() != null) {
        dialog.getWindow().setType(
                Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                        ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                        : WindowManager.LayoutParams.TYPE_SYSTEM_ALERT
        );
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
    }
    cancel.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            dialog.dismiss();
        }
    });
    search.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            String query = input.getText().toString().trim();
            boolean exact = exactMatchBox.isChecked();
            dialog.dismiss();
            performSearch(query, exact);
        }
    });
    dialog.show();
}
    private void performSearch(String query, boolean exactMatch) {
    if (query.isEmpty()) {
        showAllFeatures();
        return;
    }
    String[] originalFeatures = getFeatureList();
    List<String> filtered = new ArrayList<>();
    for (String feature : originalFeatures) {
        String name = feature;
        boolean matches = exactMatch
                ? name.equalsIgnoreCase(query)
                : name.toLowerCase().contains(query.toLowerCase());
        if (matches) filtered.add(feature);
    }
    if (filtered.isEmpty()) {
        patches.removeAllViews();
        TextView tv = new TextView(this);
        tv.setText("No results for: " + query);
        tv.setTextColor(Color.WHITE);
        tv.setPadding(dp(10), dp(10), dp(10), dp(10));
        patches.addView(tv);
        patchesListView.setAdapter(new android.widget.BaseAdapter() {
            @Override public int getCount() { return 1; }
            @Override public Object getItem(int p) { return null; }
            @Override public long getItemId(int p) { return 0; }
            @Override public View getView(int p, View cv, ViewGroup vg) { return patches; }
        });
    } else {
        isSearching = true;
        patchesListView.setAdapter(
            new FeatureListAdapter(FloatingModMenuService.this, filtered.toArray(new String[0])));
        isSearching = false;
        if (activeConfig != null) {
            ConfigManager.ConfigData data = configManager.loadConfig(activeConfig);
            if (data != null) {
                applyConfig(data.features);
            }
        }
    }
    patchesListView.setSelection(0);
}
    private void showAllFeatures() {
    isSearching = false;
    patchesListView.setAdapter(
        new FeatureListAdapter(FloatingModMenuService.this, getFeatureList()));
    patchesListView.setSelection(0);
}
    private String extractFeatureName(String feature) {
        if (feature.contains("_True")) {
            feature = feature.replace("_True", "");
        }
        if (feature.matches("^-?\\d+_.*")) {
            String[] parts = feature.split("_", 2);
            if (parts.length > 1) feature = parts[1];
        }
        if (feature.contains("CollapseAdd_")) {
            feature = feature.replace("CollapseAdd_", "");
        }
        String[] parts = feature.split("_");
        if (parts.length >= 2) return parts[1];
        return feature;
    }
    private String getSelectedIcon() {
    switch (ICON_SELECTION) {
        case 0:
            return Icon();
        case 1:
            return Icon2();
        default:
            return Icon();
    }
}
    private int getLayoutType() {
        if (Build.VERSION.SDK_INT >= 26) {
            return 2038;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return 2002;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return 2005;
        }
        return 2003;
    }
    private Bitmap createBitmapFromMovie(Movie movie) {
        int width = movie.width();
        int height = movie.height();
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        movie.draw(canvas, 0, 0);
        return bitmap;
    }
    private void registerAppFocusCallback(Application app) {
    app.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
        @Override
        public void onActivityStarted(Activity activity) {
            if (++activityReferences == 1 && !isChangingConfigurations) {
                isAppInForeground = true;
                if (mExpanded != null && mExpanded.getVisibility() == View.VISIBLE) {
                    floatingTextOverlay.show();
                }
                showJoystick();
            }
        }
        @Override
        public void onActivityStopped(Activity activity) {
            isChangingConfigurations = activity.isChangingConfigurations();
            if (--activityReferences == 0 && !isChangingConfigurations) {
                isAppInForeground = false;
                floatingTextOverlay.hide();
                hideJoystick();
            }
        }
        @Override public void onActivityCreated(Activity activity, Bundle bundle) {}
        @Override public void onActivityResumed(Activity activity) {}
        @Override public void onActivityPaused(Activity activity) {}
        @Override public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {}
        @Override public void onActivityDestroyed(Activity activity) {}
    });
}
private boolean isAppInForeground() {
    ActivityManager am = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
    if (am == null) return false;
    List<ActivityManager.RunningAppProcessInfo> processes = am.getRunningAppProcesses();
    if (processes == null) return false;
    final String packageName = getPackageName();
    for (ActivityManager.RunningAppProcessInfo process : processes) {
        if (process.importance == ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND
                && process.processName.equals(packageName)) {
            return true;
        }
    }
    return false;
}
private void startForegroundCheckLoop() {
    focusCheckRunnable = new Runnable() {
        @Override
        public void run() {
            boolean isInForeground = isAppInForeground();
            if (mExpanded != null && mExpanded.getVisibility() == View.VISIBLE) {
                if (isInForeground && !wasInForeground) {
                    floatingTextOverlay.show();
                }
                else if (!isInForeground && wasInForeground) {
                    floatingTextOverlay.hide();
                }
            }
            if (isInForeground && !wasInForeground) {
                showJoystick();
            }
            else if (!isInForeground && wasInForeground) {
                hideJoystick();
            }
            wasInForeground = isInForeground;
            focusHandler.postDelayed(this, 2000);
        }
    };
    focusHandler.post(focusCheckRunnable);
}
private Activity getUnityActivity() {
    try {
        Class<?> unityPlayer = Class.forName("com.unity3d.player.UnityPlayer");
        Activity act = (Activity) unityPlayer.getField("currentActivity").get(null);
        return act;
    } catch (Exception e) {
        return null;
    }
}
private void showJoystick() {
    if (!freecamEnabled)
        return;
    if (joystickVisible)
        return;
    Activity activity = getUnityActivity();
    if (activity == null) {
        return;
    }
    injectJoystick(activity);
}
private void injectJoystick(final Activity activity) {
    activity.runOnUiThread(new Runnable() {
        @Override
        public void run() {
            try {
                if (joystickContainer == null) {
                    joystickContainer = new FrameLayout(activity);
                    joystick = new JoystickView(activity);
                    joystick.setListener(new JoystickView.JoystickListener() {
                        @Override
                        public void onMove(float x, float y) {
                            FloatingModMenuService.nativeJoystick(x, y);
                        }
                    });
                    FrameLayout.LayoutParams joyParams =
                            new FrameLayout.LayoutParams(
                                    joystick.getRequiredSize(),
                                    joystick.getRequiredSize()
                            );
                    joyParams.gravity = Gravity.BOTTOM | Gravity.LEFT;
                    joyParams.leftMargin = 60;
                    joyParams.bottomMargin = 120;
                    joystickContainer.addView(joystick, joyParams);
                }
                ViewGroup root = activity.findViewById(android.R.id.content);
                if (joystickContainer.getParent() != null) {
                    ((ViewGroup) joystickContainer.getParent())
                            .removeView(joystickContainer);
                }
                root.addView(joystickContainer);
                joystickVisible = true;
            } catch (Exception e) {
            }
        }
    });
}
private void hideJoystick() {
    Activity activity = getUnityActivity();
    if (activity == null) return;
    activity.runOnUiThread(new Runnable() {
        @Override
        public void run() {
            try {
                if (joystickContainer != null &&
                    joystickContainer.getParent() != null) {
                    ((ViewGroup) joystickContainer.getParent())
                            .removeView(joystickContainer);
                }
                joystickVisible = false;
                FloatingModMenuService.nativeJoystick(0f, 0f);
            } catch (Exception ignored) {}
        }
    });
}
private AlertDialog createStyledDialog(Context context, View content) {
    AlertDialog dlg = new AlertDialog.Builder(context)
            .setCancelable(false)
            .setView(content)
            .create();
    if (dlg.getWindow() != null) {
        dlg.getWindow().setType(
                Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                        ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                        : WindowManager.LayoutParams.TYPE_SYSTEM_ALERT
        );
        dlg.getWindow().setBackgroundDrawableResource(
                android.R.color.transparent
        );
    }
    return dlg;
}
private LinearLayout createBaseDialogLayout(Context context,
                                            String titleText,
                                            String messageText) {
    LinearLayout root = new LinearLayout(context);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setPadding(50, 40, 50, 40);
    root.setBackground(createDialogBackground());
    TextView title = new TextView(context);
    title.setText(titleText);
    title.setTextSize(20);
    title.setTextColor(Color.WHITE);
    TextView message = new TextView(context);
    message.setText(messageText);
    message.setTextColor(Color.parseColor("#CCCCCC"));
    message.setPadding(0, 20, 0, 25);
    root.addView(title);
    root.addView(message);
    return root;
}
private void autoApplyLastConfig() {
    String last = configManager.getLastUsed();
    if (last == null) return;
    ConfigManager.ConfigData data = configManager.loadConfig(last);
    if (data == null) return;
    activeConfig = last;
    applyConfig(data.features);
}
private void applyConfig(HashMap<Integer,String> data) {
    if (data == null) return;
    FeatureListAdapter tempAdapter = new FeatureListAdapter(this, getFeatureList());
    if (tempAdapter.getItems() != null) {
        applyRecursive(data, tempAdapter.getItems());
    }
    
    if (patchesListView != null && patchesListView.getAdapter() != null) {
        ((android.widget.BaseAdapter) patchesListView.getAdapter()).notifyDataSetChanged();
    }
}

private void applyRecursive(HashMap<Integer,String> data, List<FeatureListAdapter.FeatureItem> list) {
    for (FeatureListAdapter.FeatureItem item : list) {
        if (!data.containsKey(item.featNum)) {
            if (item.children != null) applyRecursive(data, item.children);
            continue;
        }
        String valStr = data.get(item.featNum);

        switch (item.type) {
            case FeatureListAdapter.TYPE_TOGGLE:
            case FeatureListAdapter.TYPE_BUTTON_ONOFF:
            case FeatureListAdapter.TYPE_CHECKBOX:
                boolean b = Boolean.parseBoolean(valStr);
                Preferences.changeFeatureBool(item.featName, item.featNum, b);
                break;
            case FeatureListAdapter.TYPE_SEEKBAR:
            case FeatureListAdapter.TYPE_SPINNER:
            case FeatureListAdapter.TYPE_SPINNER_ICON:
            case FeatureListAdapter.TYPE_RADIO:
            case FeatureListAdapter.TYPE_COLOR_PICKER:
                try {
                    int i = Integer.parseInt(valStr);
                    Preferences.changeFeatureInt(item.featName, item.featNum, i);
                } catch (Exception ignored){}
                break;
            case FeatureListAdapter.TYPE_INPUT_FLOAT:
                try {
                    float f = Float.parseFloat(valStr);
                    Preferences.changeFeatureFloat(item.featName, item.featNum, f);
                } catch (Exception ignored){}
                break;
            case FeatureListAdapter.TYPE_INPUT_TEXT:
            case FeatureListAdapter.TYPE_INPUT_VALUE:
                Preferences.changeFeatureString(item.featName, item.featNum, valStr);
                break;
        }

        if (item.children != null) {
            applyRecursive(data, item.children);
        }
    }
}
    public void executeSaveConfig(String name, String desc) {
        collectAllFeatureValues();
        configManager.saveConfig(name, desc, featureValues);
    }

    public void executeUpdateConfig(String name) {
        ConfigManager.ConfigData data = configManager.loadConfig(name);
        String desc = data != null ? data.description : "";
        executeSaveConfig(name, desc);
    }
private void collectAllFeatureValues() {
    featureValues.clear();
    FeatureListAdapter tempAdapter = new FeatureListAdapter(this, getFeatureList());
    if (tempAdapter.getItems() != null) {
        collectRecursive(tempAdapter.getItems());
    }
}

private void collectRecursive(List<FeatureListAdapter.FeatureItem> list) {
    if (list == null) return;
    for (FeatureListAdapter.FeatureItem item : list) {
        switch (item.type) {
            case FeatureListAdapter.TYPE_TOGGLE:
            case FeatureListAdapter.TYPE_BUTTON_ONOFF:
            case FeatureListAdapter.TYPE_CHECKBOX:
                boolean b = Preferences.loadPrefBool(item.featName, item.featNum, item.switchedOn);
                featureValues.put(item.featNum, String.valueOf(b));
                break;
            case FeatureListAdapter.TYPE_SEEKBAR:
            case FeatureListAdapter.TYPE_SPINNER:
            case FeatureListAdapter.TYPE_SPINNER_ICON:
            case FeatureListAdapter.TYPE_RADIO:
            case FeatureListAdapter.TYPE_COLOR_PICKER:
                int i = Preferences.loadPrefInt(item.featName, item.featNum);
                featureValues.put(item.featNum, String.valueOf(i));
                break;
            case FeatureListAdapter.TYPE_INPUT_FLOAT:
                float f = Preferences.loadPrefFloat(item.featName, item.featNum);
                featureValues.put(item.featNum, String.valueOf(f));
                break;
            case FeatureListAdapter.TYPE_INPUT_TEXT:
            case FeatureListAdapter.TYPE_INPUT_VALUE:
                String s = Preferences.loadPrefString(item.featName, item.featNum);
                if (s != null) featureValues.put(item.featNum, s);
                break;
        }
        if (item.children != null) {
            collectRecursive(item.children);
        }
    }
}


    @Override
    public void onCreate() {
        super.onCreate();
        Preferences.context = this; 
        configManager = new ConfigManager(this); 
        mWindowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        this.overlayView = new ESPView((Context) this);
        registerAppFocusCallback((Application) getApplicationContext());
        startForegroundCheckLoop();
        UnityOfflineOverlay.showIfNeeded(this);
        StartMenuActivity();        
        DrawCanvas();
        glView = new ChromaVideoGLView(this);
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
        WindowManager.LayoutParams.MATCH_PARENT,
        WindowManager.LayoutParams.MATCH_PARENT,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE |
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
        WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS |
        WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
        PixelFormat.TRANSLUCENT
        );
        wm.addView(glView, params);
        floatingTextOverlay = new FloatingTextOverlay(this);
        final Handler handler = new Handler();
        handler.post(new Runnable() {
            public void run() {
                Thread();
                handler.postDelayed(this, 1000);
            }
        });
    }
        private static GradientDrawable createDialogBackground() {
            GradientDrawable d = new GradientDrawable();
            d.setColor(Color.parseColor("#1A1A1A"));
            d.setCornerRadius(45);
            d.setStroke(2, Color.parseColor("#2A2A2A"));
            return d;
        }
    static class UnityOfflineOverlay {
        private static final String PREFS = "unity_offline_prefs";
        private static final String KEY_SHOWN = "offline_dialog_shown";
        private static AlertDialog dialog;
        private static ProgressBar progressBar;
        private static TextView progressText;
        private static TextView fileText;
        static void showIfNeeded(final Context context) {
            SharedPreferences prefs =
                    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            if (prefs.getBoolean(KEY_SHOWN, false)) {
                return;
            }
            prefs.edit().putBoolean(KEY_SHOWN, true).apply();
            new Handler(Looper.getMainLooper()).post(
                    new Runnable() {
                        @Override
                        public void run() {
                            showDialog(context);
                        }
                    }
            );
        }
        private static void showDialog(final Context context) {
            LinearLayout root = new LinearLayout(context);
            root.setOrientation(LinearLayout.VERTICAL);
            root.setPadding(50, 40, 50, 40);
            root.setBackground(createDialogBackground());
            TextView title = new TextView(context);
            title.setText("Offline Content");
            title.setTextSize(20);
            title.setTextColor(Color.WHITE);
            TextView message = new TextView(context);
            message.setText(
                    "Do you want to add offline contents to the game directory?\nThis will take a while."
            );
            message.setTextColor(Color.parseColor("#CCCCCC"));
            message.setPadding(0, 20, 0, 30);
            progressBar = new ProgressBar(
                    context,
                    null,
                    android.R.attr.progressBarStyleHorizontal
            );
            progressBar.setMax(100);
            progressBar.setProgress(0);
            progressBar.setVisibility(View.GONE);
            progressBar.setProgressDrawable(createRoundedProgressDrawable());
            progressText = new TextView(context);
            progressText.setTextColor(Color.WHITE);
            progressText.setVisibility(View.GONE);
            fileText = new TextView(context);
            fileText.setTextColor(Color.parseColor("#AAAAAA"));
            fileText.setTextSize(12);
            fileText.setVisibility(View.GONE);
            ScrollView scroll = new ScrollView(context);
            scroll.addView(fileText);
            LinearLayout buttons = new LinearLayout(context);
            buttons.setGravity(Gravity.END);
            final Button no = new Button(context);
            no.setText("No");
            final Button yes = new Button(context);
            yes.setText("Yes");
            buttons.addView(no);
            buttons.addView(yes);
            root.addView(title);
            root.addView(message);
            root.addView(progressBar,
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, 30));
            root.addView(progressText);
            root.addView(scroll,
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, 250));
            root.addView(buttons);
            dialog = new AlertDialog.Builder(context)
                    .setCancelable(false)
                    .setView(root)
                    .create();
            if (dialog.getWindow() != null) {
                dialog.getWindow().setType(
                        Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                                ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                                : WindowManager.LayoutParams.TYPE_SYSTEM_ALERT
                );
            }
            no.setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    }
            );
            yes.setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            no.setEnabled(false);
                            yes.setEnabled(false);
                            startCopy(context);
                        }
                    }
            );
            dialog.show();
            if (dialog.getWindow() != null) {
                dialog.getWindow().setBackgroundDrawableResource(
                        android.R.color.transparent
                );
            }
        }
        private static void startCopy(Context context) {
            progressBar.setVisibility(View.VISIBLE);
            progressText.setVisibility(View.VISIBLE);
            fileText.setVisibility(View.VISIBLE);
            File targetDir = context.getExternalFilesDir(null);
            if (targetDir == null) {
                return;
            }
            new CopyTask(
                    context.getApplicationContext(),
                    context.getAssets(),
                    "annette/UnityCache",
                    new File(targetDir, "UnityCache")
            ).execute();
        }
        private static class CopyTask extends AsyncTask<Void, CopyProgress, Void> {
            private final Context context;
            private final AssetManager assets;
            private final String assetRoot;
            private final File outDir;
            private final List<String> files = new ArrayList<String>();
            CopyTask(Context ctx, AssetManager a, String root, File out) {
                context = ctx;
                assets = a;
                assetRoot = root;
                outDir = out;
            }
            @Override
            protected Void doInBackground(Void... params) {
                collect(assetRoot);
                int total = files.size();
                int index = 0;
                for (String f : files) {
                    index++;
                    copyFileSafe(f);
                    publishProgress(
                            new CopyProgress(index, total, f)
                    );
                }
                return null;
            }
            private void collect(String path) {
                try {
                    String[] list = assets.list(path);
                    if (list == null || list.length == 0) {
                        files.add(path);
                        return;
                    }
                    for (String s : list) {
                        collect(path + "/" + s);
                    }
                } catch (Exception e) {
                    files.add(path);
                }
            }
            private void copyFileSafe(String assetPath) {
                InputStream in = null;
                FileOutputStream fos = null;
                try {
                    File out = new File(
                            outDir,
                            assetPath.substring(assetRoot.length() + 1)
                    );
                    if (out.exists() && out.length() > 0) {
                        return;
                    }
                    out.getParentFile().mkdirs();
                    in = assets.open(assetPath);
                    fos = new FileOutputStream(out);
                    byte[] buf = new byte[8192];
                    int r;
                    while ((r = in.read(buf)) != -1) {
                        fos.write(buf, 0, r);
                    }
                    fos.flush();
                    fos.getFD().sync();
                } catch (Exception ignored) {
                } finally {
                    try {
                        if (in != null) in.close();
                        if (fos != null) fos.close();
                    } catch (Exception ignored) {
                    }
                }
            }
            @Override
            protected void onProgressUpdate(CopyProgress... values) {
                CopyProgress p = values[0];
                int percent = 0;
                if (p.total > 0) {
                    percent = (int) ((p.current * 100f) / p.total);
                }
                progressBar.setProgress(percent);
                progressBar.invalidate();
                progressText.setText(percent + "%");
                fileText.setText(p.file);
            }
            @Override
            protected void onPostExecute(Void result) {
                new Handler(Looper.getMainLooper()).postDelayed(
                        new Runnable() {
                            @Override
                            public void run() {
                                if (dialog != null) {
                                    dialog.dismiss();
                                }
                            }
                        },
                        300
                );
                new Thread(
                        new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    Thread.sleep(1200);
                                } catch (InterruptedException ignored) {
                                }
                                restartApp(context);
                            }
                        }
                ).start();
            }
        }
        private static class CopyProgress {
            int current;
            int total;
            String file;
            CopyProgress(int c, int t, String f) {
                current = c;
                total = t;
                file = f;
            }
        }
        private static Drawable createRoundedProgressDrawable() {
            GradientDrawable background = new GradientDrawable();
            background.setColor(Color.parseColor("#2A2A2A"));
            background.setCornerRadius(25);
            GradientDrawable progress = new GradientDrawable();
            progress.setColor(Color.parseColor("#1DB954"));
            progress.setCornerRadius(25);
            ClipDrawable clip = new ClipDrawable(
                    progress,
                    Gravity.LEFT,
                    ClipDrawable.HORIZONTAL
            );
            Drawable[] layers = new Drawable[3];
            layers[0] = background;
            layers[1] = background;
            layers[2] = clip;
            LayerDrawable ld = new LayerDrawable(layers);
            ld.setId(0, android.R.id.background);
            ld.setId(1, android.R.id.secondaryProgress);
            ld.setId(2, android.R.id.progress);
            return ld;
        }
        private static void restartApp(Context context) {
            try {
                Intent intent = context.getPackageManager()
                        .getLaunchIntentForPackage(context.getPackageName());
                if (intent != null) {
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    context.startActivity(intent);
                }
                android.os.Process.killProcess(
                        android.os.Process.myPid()
                );
                System.exit(0);
            } catch (Exception ignored) {
            }
        }
    }
    private void DrawCanvas() {
        WindowManager.LayoutParams layoutParams;
        this.espParams = layoutParams = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            this.getLayoutType(),
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL |
            WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
            PixelFormat.TRANSLUCENT);
        layoutParams.gravity = Gravity.TOP | Gravity.START;
        this.espParams.x = 0;
        this.espParams.y = 100;
        this.mWindowManager.addView((View) this.overlayView, (ViewGroup.LayoutParams) this.espParams);
    }
    public static Animation fadeout() { 
        ScaleAnimation alphaAnimation = new ScaleAnimation(0, 1, 0, 1, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 1.0f); 
        alphaAnimation.setDuration((long)500); 
        return alphaAnimation; 
    } 
    public static Animation fadein() { 
        ScaleAnimation alphaAnimation = new ScaleAnimation(1, 0, 1, 0, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 1.0f); 
        alphaAnimation.setDuration((long)500); 
        return alphaAnimation; 
    }
    private GradientDrawable createRoundedCornerBackground(int backgroundColor, int cornerRadius) {
    GradientDrawable drawable = new GradientDrawable();
    drawable.setColor(backgroundColor); 
    drawable.setCornerRadius(cornerRadius); 
    return drawable;
}
    public void showToast(Context context, String message, int length) {
    final TextView textView = new TextView(context);
    textView.setText(message);
    textView.setTextColor(Color.WHITE);
    textView.setTextSize(16);
    textView.setTypeface(exoBold);
    textView.setPadding(30, 10, 30, 10);
    textView.setGravity(Gravity.CENTER);
    GradientDrawable background = new GradientDrawable();
    background.setColor(Color.parseColor("#1a1a1a"));
    background.setCornerRadius(10f);
    textView.setBackground(background);
    final WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
    final WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
    layoutParams.type = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
    layoutParams.format = PixelFormat.TRANSLUCENT;
    layoutParams.flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE;
    layoutParams.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
    layoutParams.x = 0;
    layoutParams.y = 100;
    layoutParams.width = WindowManager.LayoutParams.WRAP_CONTENT;
    layoutParams.height = WindowManager.LayoutParams.WRAP_CONTENT;
    windowManager.addView(textView, layoutParams);
    final Handler handler = new Handler(Looper.getMainLooper());
    handler.postDelayed(new Runnable() {
        @Override
        public void run() {
            windowManager.removeView(textView);
        }
    }, length == Toast.LENGTH_SHORT ? 2000 : 3500);
}
    private void setMenuVisibility(int visibility) {
    mExpanded.setVisibility(visibility);
    // Pause/resume the animated mesh background with menu visibility
    if (mExpanded.getBackground() instanceof LayerDrawable) {
        android.graphics.drawable.Drawable mesh =
                ((LayerDrawable) mExpanded.getBackground()).getDrawable(1);
        if (mesh instanceof AnimatedMeshDrawable) {
            if (visibility == View.VISIBLE) ((AnimatedMeshDrawable) mesh).startAnimation();
            else ((AnimatedMeshDrawable) mesh).stopAnimation();
        }
    }
    if (floatingTextOverlay == null) return;
    if (visibility == View.VISIBLE && isAppInForeground) {
        floatingTextOverlay.show();
    } else {
        floatingTextOverlay.hide();
    }
}
    public void StartMenuActivity() {
        exoBold = Typeface.createFromAsset(getAssets(), "annette/Fonts/Exo2-SemiBold.otf");
        rootFrame = new FrameLayout(this);
        rootFrame.setOnTouchListener(onTouchListener());
        mRootContainer = new RelativeLayout(this);
        mCollapsed = new RelativeLayout(this);
        ObjectAnimator animation = ObjectAnimator.ofFloat(mCollapsed, "alpha", 0, 1.0f);
        animation.setDuration(3000);
        animation.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {
                }
                @Override
                public void onAnimationEnd(Animator animation) {
                }
                @Override
                public void onAnimationCancel(Animator animation) {
                }
                @Override
                public void onAnimationRepeat(Animator animation) {
                }
            });
        animation.start();
        mCollapsed.setVisibility(View.VISIBLE);
        mCollapsed.setAlpha(ICON_ALPHA);
        mExpanded = new LinearLayout(this); 
        setMenuVisibility(View.GONE);
        mExpanded.setBackgroundColor(Color.TRANSPARENT); 
        mExpanded.setOrientation(LinearLayout.VERTICAL);
        mExpanded.setLayoutParams(new LinearLayout.LayoutParams(dp(MENU_WIDTH), WRAP_CONTENT));
        LayerDrawable layeredDrawable = new LayerDrawable(new Drawable[]{
            new GradientDrawable() {{
                setCornerRadius(MENU_CORNER);
                setColor(MENU_BG_COLOR);
            }},
            new AnimatedMeshDrawable()
        });
        mExpanded.setBackground(layeredDrawable);
        startimage = new ImageView(this);
        startimage.setLayoutParams(new RelativeLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT));
        int applyDimension = (int) TypedValue.applyDimension(1, ICON_SIZE, getResources().getDisplayMetrics()); 
        startimage.getLayoutParams().height = applyDimension;
        startimage.getLayoutParams().width = applyDimension;
        startimage.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode = Base64.decode(getSelectedIcon(), 0);
        startimage.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        ((ViewGroup.MarginLayoutParams) startimage.getLayoutParams()).topMargin = convertDipToPixels(10);
        startimage.setOnTouchListener(onTouchListener());
        startimage.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                mCollapsed.setVisibility(View.GONE);
                setMenuVisibility(View.VISIBLE); 
            }
        });
        WebView wView = new WebView(this); 
        wView.setLayoutParams(new RelativeLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT));
        int applyDimension2 = (int) TypedValue.applyDimension(1, ICON_SIZE, getResources().getDisplayMetrics()); 
        wView.getLayoutParams().height = applyDimension2;
        wView.getLayoutParams().width = applyDimension2;
        wView.loadData("<html>" +
                "<head></head>" +
                "<body style=\"margin: 0; padding: 0\">" +
                "<img src=\"" + IconWebViewData() + "\" width=\"" + ICON_SIZE + "\" height=\"" + ICON_SIZE + "\" >" +
                "</body>" +
                "</html>", "text/html", "utf-8");
        wView.setBackgroundColor(0x00000000); 
        wView.setAlpha(ICON_ALPHA);
        wView.getSettings().setAppCacheEnabled(true);
        wView.setOnTouchListener(onTouchListener());
        TextView settings = new TextView(this); 
        settings.setText(Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M ? "⚙" : "\uD83D\uDD27");
        settings.setTextColor(TEXT_COLOR);
        settings.setTypeface(Typeface.DEFAULT_BOLD);
        settings.setTextSize(20.0f);
        RelativeLayout.LayoutParams rlsettings = new RelativeLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT);
        rlsettings.addRule(ALIGN_PARENT_RIGHT);
        settings.setLayoutParams(rlsettings);
        settings.setOnClickListener(new View.OnClickListener() {
            boolean settingsOpen;
            @Override
            public void onClick(View v) {
                try {
                    settingsOpen = !settingsOpen;
                    if (settingsOpen) {
                        patchesListView.setVisibility(View.GONE);
                        settingsScrollView.setVisibility(View.VISIBLE);
                        settingsScrollView.scrollTo(0, 0);
                    } else {
                        settingsScrollView.setVisibility(View.GONE);
                        patchesListView.setVisibility(View.VISIBLE);
                    }
                } catch (IllegalStateException e) {
                }
            }
        });

        RelativeLayout titleText = new RelativeLayout(this);
        titleText.setPadding(10, 5, 10, 5);
        titleText.setVerticalGravity(16);
        TextView title = new TextView(this);
        title.setTextColor(TEXT_COLOR);
        title.setTextSize(18.0f);
        title.setGravity(Gravity.CENTER);
        RelativeLayout.LayoutParams rl = new RelativeLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT);
        rl.addRule(RelativeLayout.CENTER_HORIZONTAL);
        title.setLayoutParams(rl);
        title.setTypeface(exoBold);
        setTitleText(title);
        TextView heading = new TextView(this);
        heading.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        heading.setMarqueeRepeatLimit(-1);
        heading.setSingleLine(true);
        heading.setSelected(true);
        heading.setTextColor(TEXT_COLOR);
        heading.setTypeface(exoBold);
        heading.setTextSize(10.0f);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(0, 0, 0, 5);
        setHeadingText(heading);
        // ── Performance: FrameLayout host for ListView (features) + ScrollView (settings) ──
        menuContent = new FrameLayout(this);
        scrlLL = new LinearLayout.LayoutParams(MATCH_PARENT, dp(MENU_HEIGHT));
        scrlLLExpanded = new LinearLayout.LayoutParams(MATCH_PARENT, mExpanded.getLayoutParams().height);
        scrlLLExpanded = new LinearLayout.LayoutParams(mExpanded.getLayoutParams());
        scrlLLExpanded.weight = 1.0f;
        menuContent.setLayoutParams(Preferences.isExpanded ? scrlLLExpanded : scrlLL);
        menuContent.setBackgroundColor(MENU_FEATURE_BG_COLOR);
        // Lazy feature list — only visible rows are created (~10 at a time, not 1000)
        patchesListView = new android.widget.ListView(this);
        patchesListView.setLayoutParams(new FrameLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
        patchesListView.setBackgroundColor(MENU_FEATURE_BG_COLOR);
        patchesListView.setDivider(null);
        patchesListView.setDividerHeight(0);
        patchesListView.setOverScrollMode(View.OVER_SCROLL_NEVER);
        // Settings panel (small list, keeps ScrollView+LinearLayout approach)
        settingsScrollView = new ScrollView(this);
        settingsScrollView.setLayoutParams(new FrameLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
        settingsScrollView.setVisibility(View.GONE);
        mSettings = new LinearLayout(this);
        mSettings.setOrientation(LinearLayout.VERTICAL);
        featureList(settingsList(), mSettings);
        settingsScrollView.addView(mSettings);
        // Keep patches as a fallback LinearLayout for transient messages (loading state, search empty)
        patches = new LinearLayout(this);
        patches.setOrientation(LinearLayout.VERTICAL);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setPadding(10, 3, 10, 3);
        relativeLayout.setVerticalGravity(Gravity.CENTER);
        LinearLayout LtTxt = new LinearLayout(this);
        LtTxt.setOrientation(LinearLayout.HORIZONTAL);
        LtTxt.setGravity(Gravity.CENTER);
        TextView txtlt = new TextView(this);
        txtlt.setText("youtube.com/MeinaWithAI");
        txtlt.setTextColor(TEXT_COLOR);
        txtlt.setTextSize(11.0f);
        txtlt.setPadding(0, 14, 0, 14);
        txtlt.setTypeface(exoBold);
        RelativeLayout.LayoutParams lParamsHideBtn = new RelativeLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT);
        lParamsHideBtn.addRule(ALIGN_PARENT_LEFT);
        Button hideBtn = new Button(this);
        hideBtn.setLayoutParams(lParamsHideBtn);
        hideBtn.setBackground(createRoundedCornerBackground(Color.parseColor("#1A1A1A"), 15));
        hideBtn.setText("Hide/Kill");
        hideBtn.setAllCaps(false);
        hideBtn.setTypeface(exoBold);
        hideBtn.setTextColor(TEXT_COLOR);
        hideBtn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        mCollapsed.setVisibility(View.VISIBLE);
        mCollapsed.setAlpha(0);
        setMenuVisibility(View.GONE);
        if (floatingTextOverlay != null) {
            floatingTextOverlay.hide();
        }
        showToast(view.getContext(), "Icon hidden. Remember the hidden icon position.", Toast.LENGTH_LONG);
    }
});
        hideBtn.setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View view) {
                showToast(view.getContext(), "Menu service killed.", Toast.LENGTH_LONG);
                FloatingModMenuService.this.stopSelf();
                return false;
            }
        });
        RelativeLayout.LayoutParams lParamsSearchBtn = new RelativeLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT);
        lParamsSearchBtn.addRule(RelativeLayout.CENTER_HORIZONTAL);
        Button searchBtn = new Button(this);
        searchBtn.setLayoutParams(lParamsSearchBtn);
        searchBtn.setBackgroundColor(Color.TRANSPARENT);
        searchBtn.setText("🔍");
        searchBtn.setTextColor(TEXT_COLOR);
        searchBtn.setTextSize(16f);
        searchBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                            showSearchDialog();
                        }
                });
        RelativeLayout.LayoutParams lParamsCloseBtn = new RelativeLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT);
        lParamsCloseBtn.addRule(ALIGN_PARENT_RIGHT);
        Button closeBtn = new Button(this);
        closeBtn.setLayoutParams(lParamsCloseBtn);
        closeBtn.setBackground(createRoundedCornerBackground(Color.parseColor("#1A1A1A"), 15));
        closeBtn.setText("Minimize");
        closeBtn.setAllCaps(false);
        closeBtn.setTypeface(exoBold);
        closeBtn.setTextColor(TEXT_COLOR);
        closeBtn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        mCollapsed.setVisibility(View.VISIBLE);
        mCollapsed.setAlpha(ICON_ALPHA);
        setMenuVisibility(View.GONE);
        if (floatingTextOverlay != null) {
            floatingTextOverlay.hide();
        }
    }
});
        int iparams = Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O ? 2038 : 2002;
        params = new WindowManager.LayoutParams(WRAP_CONTENT, WRAP_CONTENT, iparams, 8, -3);
        params.gravity = 51;
        params.x = 0;
        params.y = 100;
        rootFrame.addView(mRootContainer, new FrameLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT));
        mRootContainer.addView(mCollapsed);
        mRootContainer.addView(mExpanded);
        if (IconWebViewData() != null) {
            mCollapsed.addView(wView);
        } else {
            mCollapsed.addView(startimage);
        }
        titleText.addView(title);
        titleText.addView(settings);
        mExpanded.addView(titleText);
        mExpanded.addView(heading);
        menuContent.addView(patchesListView);
        menuContent.addView(settingsScrollView);
        mExpanded.addView(menuContent);
        mExpanded.addView(LtTxt, -1, -2);
        LtTxt.addView(txtlt);
        relativeLayout.addView(hideBtn);
        relativeLayout.addView(searchBtn);
        relativeLayout.addView(closeBtn);
        mExpanded.addView(relativeLayout);
        mWindowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        mWindowManager.addView(rootFrame, params);
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            boolean viewLoaded = false;
            @Override
            public void run() {
                if (Preferences.loadPref && !isGameLibLoaded() && !stopChecking) {
                    if (!viewLoaded) {
                        // Show a temporary "waiting" message as a single-row adapter
                        patches.removeAllViews();
                        patches.addView(Category("Save preferences was been enabled. Waiting for game lib to be loaded...\n\nForce load menu may not apply mods instantly. You would need to reactivate them again"));
                        patches.addView(Button(-100, "Force load menu"));
                        patchesListView.setAdapter(new android.widget.BaseAdapter() {
                            @Override public int getCount() { return 1; }
                            @Override public Object getItem(int p) { return null; }
                            @Override public long getItemId(int p) { return 0; }
                            @Override public View getView(int p, View cv, ViewGroup vg) { return patches; }
                        });
                        viewLoaded = true;
                    }
                    handler.postDelayed(this, 600);
                } else {
                    // ── KEY CHANGE: lazy adapter instead of all-at-once featureList() ──
                    patchesListView.setAdapter(
                        new FeatureListAdapter(FloatingModMenuService.this, getFeatureList()));
                    autoApplyLastConfig();
                }
            }
        }, 500);
    }
    private View.OnTouchListener onTouchListener() {
        return new View.OnTouchListener() {
            final View collapsedView = mCollapsed;
            final View expandedView = mExpanded;
            private float initialTouchX, initialTouchY;
            private int initialX, initialY;
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        initialX = params.x;
                        initialY = params.y;
                        initialTouchX = motionEvent.getRawX();
                        initialTouchY = motionEvent.getRawY();
                        return true;
                    case MotionEvent.ACTION_UP:
                        int rawX = (int) (motionEvent.getRawX() - initialTouchX);
                        int rawY = (int) (motionEvent.getRawY() - initialTouchY);
                        if (rawX < 10 && rawY < 10 && isViewCollapsed()) {
                    try {
                        expandedView.setAnimation(fadein());
                        expandedView.setAnimation(fadeout());
                        collapsedView.setVisibility(View.GONE);
                        setMenuVisibility(View.VISIBLE);
    } catch (NullPointerException e) { }
}
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        params.x = initialX + ((int) (motionEvent.getRawX() - initialTouchX));
                        params.y = initialY + ((int) (motionEvent.getRawY() - initialTouchY));
                        mWindowManager.updateViewLayout(rootFrame, params);
                        return true;
                    default:
                        return false;
                }
            }
        };
    }
    private void featureList(String[] listFT, LinearLayout linearLayout) {
    int featNum, subFeat = 0;
    LinearLayout llBak = linearLayout;
    llBak.setLayoutTransition(null);
    if (mCollapse != null) mCollapse.setLayoutTransition(null);
    for (int i = 0; i < listFT.length; i++) {
        boolean switchedOn = false;
        String feature = listFT[i];
        if (feature.contains("True_")) {
            switchedOn = true;
            feature = feature.replaceFirst("True_", "");
        }
        linearLayout = llBak;
        if (feature.contains("CollapseAdd_")) {
    feature = feature.replaceFirst("CollapseAdd_", "");
    if (!isSearching) {
        if (mCollapse != null) {
            ArrayList<String> list = collapseFeatureMap.get(mCollapse);
            if (list == null) {
                list = new ArrayList<>();
                collapseFeatureMap.put(mCollapse, list);
            }
            list.add(feature);
        }
        continue;
    }
}
        String[] str = feature.split("_");
        if (TextUtils.isDigitsOnly(str[0]) || str[0].matches("-[0-9]*")) {
            featNum = Integer.parseInt(str[0]);
            feature = feature.replaceFirst(str[0] + "_", "");
            subFeat++;
        } else {
            featNum = i - subFeat;
        }
        String[] strSplit = feature.split("_");
        switch (strSplit[0]) {
            case "Toggle":
                linearLayout.addView(Switch(featNum, strSplit[1], switchedOn));
                break;
            case "SeekBar":
                linearLayout.addView(
                        SeekBar(
                                featNum,
                                strSplit[1],
                                Integer.parseInt(strSplit[2]),
                                Integer.parseInt(strSplit[3])
                        )
                );
                break;
            case "Button":
                linearLayout.addView(Button(featNum, strSplit[1]));
                break;
            case "ButtonOnOff":
                linearLayout.addView(ButtonOnOff(featNum, strSplit[1], switchedOn));
                break;
            case "Spinner":
                linearLayout.addView(RichTextView(strSplit[1]));
                linearLayout.addView(Spinner(featNum, strSplit[1], strSplit[2]));
                break;
            case "InputText":
                linearLayout.addView(InputText(featNum, strSplit[1]));
                break;
            case "InputFloat":
                if (strSplit.length == 3)
                    linearLayout.addView(FloatField(featNum, strSplit[2], true, Integer.parseInt(strSplit[1])));
                if (strSplit.length == 2)
                    linearLayout.addView(FloatField(featNum, strSplit[1], true, 0));
                break;
            case "InputValue":
                if (strSplit.length == 3)
                    linearLayout.addView(InputValue(featNum, strSplit[2], Integer.parseInt(strSplit[1])));
                if (strSplit.length == 2)
                    linearLayout.addView(InputValue(featNum, strSplit[1], 0));
                break;
            case "CheckBox":
                if (strSplit.length == 3)
                    linearLayout.addView(CheckBox(featNum, strSplit[1], switchedOn, strSplit[2], true));
                if (strSplit.length == 2)
                    linearLayout.addView(CheckBox(featNum, strSplit[1], switchedOn, "", false));
                break;
            case "RadioButton":
                linearLayout.addView(RadioButton(featNum, strSplit[1], strSplit[2]));
                break;
            case "Collapse":
                Collapse(linearLayout, strSplit[1]);
                subFeat++;
                break;
            case "ButtonLink":
                subFeat++;
                linearLayout.addView(ButtonLink(strSplit[1], strSplit[2]));
                break;
            case "Category":
                subFeat++;
                linearLayout.addView(Category(strSplit[1]));
                break;
            case "RichTextView":
                subFeat++;
                linearLayout.addView(RichTextView(strSplit[1]));
                break;
            case "RichWebView":
                subFeat++;
                linearLayout.addView(RichWebView(strSplit[1]));
                break;
            case "ParsastInfoPanel":
                linearLayout.addView(ParsastInfoPanel());
                break;
            case "playMusic":
                linearLayout.addView(addButton(featNum, strSplit[1]));
                break;
            case "ColorPicker":
                linearLayout.addView(
                        ColorPicker(
                                featNum,
                                strSplit[1],
                                Integer.parseInt(strSplit[2]),
                                Integer.parseInt(strSplit[3]),
                                Integer.parseInt(strSplit[4]),
                                Integer.parseInt(strSplit[5])
                        )
                );
                break;
            case "SpinnerIcon":
                linearLayout.addView(RichTextView(strSplit[1]));
                linearLayout.addView(createIconSpinner(featNum, strSplit[1], strSplit[2]));
                break;
            case "ModelViewer": {
                String name = "";
                String param = "";
                if (strSplit.length > 1) name = strSplit[1];
                if (strSplit.length > 2) param = strSplit[2];
                linearLayout.addView(createModelViewerItem(featNum, name, param));
                break;
            }  
        }
    }
}
private void buildAllCollapseFeatures() {
    if (collapseFeatureMap == null) return;
    for (Map.Entry<LinearLayout, ArrayList<String>> entry : collapseFeatureMap.entrySet()) {
        LinearLayout collapseLayout = entry.getKey();
        ArrayList<String> features = entry.getValue();
        if (collapseLayout == null || features == null || features.isEmpty())
            continue;
        String[] arr = features.toArray(new String[0]);
        featureList(arr, collapseLayout);
        features.clear();
    }
    if (!configApplied && pendingConfig != null) {
        applyConfig(pendingConfig);
        pendingConfig = null;
        configApplied = true;
    }
}
 View createModelViewerItem(final int featNum, final String featName, final String list) {
    final LinearLayout linearLayout = new LinearLayout(this);
    linearLayout.setOrientation(LinearLayout.VERTICAL);
    linearLayout.setPadding(10, 5, 10, 5);
    final ModelGLSurfaceView glView = new ModelGLSurfaceView(this);
    LinearLayout.LayoutParams glParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            250
    );
    linearLayout.addView(glView, glParams);
    ViewTreeObserver vto = linearLayout.getViewTreeObserver();
    vto.addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() {
        @Override
        public void onScrollChanged() {
            if (isModelViewVisible(linearLayout)) {
                glView.resumeRendering();
            } else {
                glView.pauseRendering();
            }
        }
    });
    linearLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
        @Override
        public void onViewAttachedToWindow(View v) {
            glView.resumeRendering();
        }
        @Override
        public void onViewDetachedFromWindow(View v) {
            glView.pauseRendering();
        }
    });
    return linearLayout;
}
private boolean isModelViewVisible(View v) {
    Rect r = new Rect();
    return v.getGlobalVisibleRect(r) && r.height() > 50 && r.width() > 50;
}
 View createIconSpinner(final int featNum, final String featName, final String list) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(LinearLayout.VERTICAL);
            linearLayout.setPadding(10, 5, 10, 5);
            Spinner spinner = new Spinner(this);
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ICON_OPTIONS);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinner.setAdapter(adapter);
            int savedPosition = Preferences.loadPrefInt("icon_selection", 0);
            spinner.setSelection(savedPosition);
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                                ICON_SELECTION = position;
                                Preferences.changeFeatureInt("icon_selection", -4167, position);
                                updateMenuIcon();
                            }
                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {}
                    });
            linearLayout.addView(spinner);
            return linearLayout;
        }
    private void updateMenuIcon() {
        if (startimage != null) {
            byte[] decode = Base64.decode(getSelectedIcon(), 0);
            startimage.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        }
        }
    View ParsastInfoPanel() {
    textView = new TextView(this);
    GradientDrawable Parsast = new GradientDrawable();
    Parsast.setColor(Color.parseColor("#00000000"));
    textView.setGravity(Gravity.CENTER);
    textView.setTextSize(13);
    textView.setTextColor(Color.WHITE);
    textView.setBackground(Parsast);
    textView.setTypeface(exoBold);
    handler = new Handler();
    // --- Cache static values once (never change per session) ---
    final String cachedAppName       = getAppName(getApplicationContext());
    final String cachedAppVersion    = getAppVersion(getApplicationContext());
    final String cachedAndroidVer    = "Android " + Build.VERSION.RELEASE;
    final String cachedArch          = Build.SUPPORTED_ABIS[0];
    final String cachedScreenType    = getScreenType(getApplicationContext());
    final ActivityManager cachedAM   = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
    final ActivityManager.MemoryInfo cachedMemInfo = new ActivityManager.MemoryInfo();
    cachedAM.getMemoryInfo(cachedMemInfo);
    final long cachedTotalRam        = cachedMemInfo.totalMem / (1024 * 1024);
    final SimpleDateFormat timeFmt   = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
    final SimpleDateFormat dateFmt   = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    final String cachedStoragePath   = Environment.getDataDirectory().getPath();
    final IntentFilter batteryFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
    // -----------------------------------------------------------
    Runnable updateTimeRunnable = new Runnable() {
        @Override
        public void run() {
            // Only dynamic values queried each second
            long nowMs = System.currentTimeMillis();
            String currentTime = timeFmt.format(nowMs);
            String currentDate = dateFmt.format(nowMs);
            cachedAM.getMemoryInfo(cachedMemInfo);  // reuse object, no alloc
            long availableRam = cachedMemInfo.availMem / (1024 * 1024);
            StatFs statFs = new StatFs(cachedStoragePath);
            long blockSize = statFs.getBlockSizeLong();
            long totalStorage = statFs.getBlockCountLong() * blockSize / (1024 * 1024);
            long availableStorage = statFs.getAvailableBlocksLong() * blockSize / (1024 * 1024);
            long uptimeSeconds = SystemClock.elapsedRealtime() / 1000;
            long hours = uptimeSeconds / 3600;
            long minutes = (uptimeSeconds % 3600) / 60;
            long seconds = uptimeSeconds % 60;
            Intent batteryStatus = getApplicationContext().registerReceiver(null, batteryFilter);
            if (batteryStatus != null) {
                int level = batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
                String displayText = String.format(
                    "Application Name: %s\nVersion: %s\n\uD83D\uDDD3\uFE0F DATE: %s \uD83D\uDCC5\n" +
                    "\uD83D\uDD61 TIME: %s \uD83D\uDD61\n\uD83D\uDD0B Battery: %d%% \uD83D\uDD0B\n" +
                    "\uD83E\uDD16 Android Version: %s \uD83E\uDD16\n" +
                    "RAM Total: %d MB\nRAM Available: %d MB\n" +
                    "Storage Total: %d MB\nStorage Available: %d MB\n" +
                    "\uD83C\uDFAE Uptime: %02d:%02d:%02d \uD83C\uDFAE",
                    cachedAppName, cachedAppVersion, currentDate, currentTime,
                    level, cachedAndroidVer,
                    cachedTotalRam, availableRam,
                    totalStorage, availableStorage,
                    hours, minutes, seconds);
                textView.setText(displayText);
            } else {
                textView.setText("Battery status unavailable");
            }
            handler.postDelayed(this, 1000);
        }
    };
    handler.post(updateTimeRunnable);
    return textView;
}
public String detectArchitecture() {
    return Build.SUPPORTED_ABIS[0];
}
public String getScreenType(Context context) {
    DisplayMetrics metrics = new DisplayMetrics();
    WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
    Display display = windowManager.getDefaultDisplay();
    if (display != null) {
        display.getRealMetrics(metrics);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            if (display.getHdrCapabilities() != null) {
                return "Dynamic OLED"; 
            }
        }
        if ((display.getFlags() & Display.FLAG_SUPPORTS_PROTECTED_BUFFERS) != 0) {
            return "OLED"; 
        }
    }
    return "Unknown";
}
public String getAppVersion(Context context) {
    try {
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
        return packageInfo.versionName;
    } catch (PackageManager.NameNotFoundException e) {
        e.printStackTrace();
        return "Unknown";
    }
}
public String getBuildNumber(Context context) {
    try {
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
        return String.valueOf(packageInfo.versionCode);
    } catch (PackageManager.NameNotFoundException e) {
        e.printStackTrace();
        return "Unknown";
    }
}
public String getAppName(Context context) {
    PackageManager packageManager = context.getPackageManager();
    ApplicationInfo applicationInfo = null;
    try {
        applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
    } catch (PackageManager.NameNotFoundException e) {
        e.printStackTrace();
    }
    return (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : "Unknown");
}
    View Switch(final int featNum, final String featName, boolean swiOn) {
        final Switch switchR = new Switch(this);
        final GradientDrawable GD_THUMB_ON = new GradientDrawable();
        GD_THUMB_ON.setSize(dp(20),dp(20));
        GD_THUMB_ON.setShape(1);
        GD_THUMB_ON.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        GD_THUMB_ON.setColor(Color.parseColor("#FFFF00FF"));
        final GradientDrawable GD_THUMB_OFF = new GradientDrawable();
        GD_THUMB_OFF.setSize(dp(20),dp(20));
        GD_THUMB_OFF.setShape(1);
        GD_THUMB_OFF.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        GD_THUMB_OFF.setColor(Color.parseColor("#FF00FFFF"));
        final GradientDrawable GD_TRACK = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#FF00FFFF"), Color.parseColor("#FFFF00FF")});
        GD_TRACK.setSize(dp(10), dp(10));
        GD_TRACK.setCornerRadius(100);
        GD_TRACK.setStroke(dp(2), Color.parseColor("#FF5000FF"));      
        StateListDrawable thumbStates = new StateListDrawable();
        thumbStates.addState(new int[]{android.R.attr.state_checked},GD_THUMB_OFF);
        thumbStates.addState(new int[]{-android.R.attr.state_checked}, GD_THUMB_ON);
        thumbStates.addState(new int[]{}, GD_THUMB_OFF);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            switchR.setThumbDrawable(thumbStates);
        }
        switchR.setText(Html.fromHtml("<font color=white>➢ " + featName));
        switchR.setTextColor(Color.WHITE);
        switchR.setPadding(dp(7),dp(5),dp(7),dp(5));
        switchR.setTextSize(12.5f);
        switchR.setTypeface(exoBold);
        switchR.setSingleLine(true);
        switchR.setElevation((float) 5);
        switchR.setGravity(Gravity.CENTER | Gravity.LEFT);
        switchR.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT,MATCH_PARENT));
        switchR.setTrackDrawable(GD_TRACK);
        switchR.setChecked(Preferences.loadPrefBool(featName, featNum, swiOn));
        switchR.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean bool) {
                Preferences.changeFeatureBool(featName, featNum, bool);
                if (featNum == 322) {
                    setFeatureEnabled(323, bool);
                    setFeatureEnabled(324, bool);
                    setFeatureEnabled(325, bool);
                }
                switch (featNum) {
                    case -1: 
                        Preferences.with(switchR.getContext()).writeBoolean(-1, bool);
                        if (!bool)
                            Preferences.with(switchR.getContext()).clear();
                        break;
                    case -3:
                        Preferences.isExpanded = bool;
                        menuContent.setLayoutParams(bool ? scrlLLExpanded : scrlLL);
                        break;
                }
            }
        });
        return switchR;
    }
    private void setSeekBarEnabled(int featNum, boolean enabled) {
        SeekBar sb = featureSeekBars.get(featNum);
        if (sb == null) return;
        sb.setEnabled(enabled);
        sb.setAlpha(enabled ? 1.0f : 0.4f);
        if (enabled) {
            sb.setOnTouchListener(null);
        } else {
            sb.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    return true;
                }
            });
        }
    }   
    View SeekBar(final int featNum, final String featName, final int min, int max) {
    int loadedProg = Preferences.loadPrefInt(featName, featNum);
    LinearLayout linearLayout = new LinearLayout(this);
    linearLayout.setPadding(10, 5, 0, 5);
    linearLayout.setOrientation(LinearLayout.VERTICAL);
    linearLayout.setGravity(Gravity.CENTER);
    final TextView textView = new TextView(this);
    textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "DEFAULT" + " )"));
    textView.setTextSize(12.5f);
    textView.setGravity(Gravity.CENTER | Gravity.LEFT);
    textView.setTextColor(Color.WHITE);
    textView.setTypeface(exoBold);
    SeekBar seekBar = new SeekBar(this);
    featureSeekBars.put(featNum, seekBar);
    seekBar.setPadding(25, 10, 35, 10);
    seekBar.setMax(max);
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
        seekBar.setMin(min);
    seekBar.setProgress((loadedProg == 0) ? min : loadedProg);
    int progress = seekBar.getProgress();
    if(progress == min && min<0) seekBar.setProgress(0);
    seekBar.getThumb().setColorFilter(SeekBarColor, PorterDuff.Mode.SRC_ATOP);
    seekBar.getProgressDrawable().setColorFilter(SeekBarProgressColor, PorterDuff.Mode.SRC_ATOP);
    GradientDrawable GD_THUMB = new GradientDrawable();
    GD_THUMB.setColor(Color.TRANSPARENT);
    GD_THUMB.setStroke(3, Color.parseColor("#ffffff"));
    GD_THUMB.setOrientation(GradientDrawable.Orientation.RIGHT_LEFT);
    GD_THUMB.setCornerRadii(new float[]{10f, 10f, 0f, 0f, 10f, 10f, 0f, 0f});
    GD_THUMB.setSize(30, 30);
    seekBar.setThumb(GD_THUMB);
    seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        }
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        }
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            int value = i < min ? min : i;
            String displayValue = (value == min) ? "DEFAULT" : String.valueOf(value);
            textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + displayValue + " )"));
            Preferences.changeFeatureInt(featName, featNum, value);
            updateIconSizeAndSpin(featNum, value);
            switch (featNum) {
                case -7:
                    ICON_ALPHA = (value + 1) / 10.0F;
                    if (value == min)
                        ICON_ALPHA = 1.0F;
                    break;
                case 150:
                case 387:
                case 393:
                case 511:
                    String[] colors = {
                        "Black", "White", "Red", "Green", "Blue", "Purple", "Yellow", "Magenta", "Gray", "Cyan",
                        "Amber", "Aqua", "Beige", "Chartreuse", "Chocolate", "Copper", "Crimson", "Dark Green", 
                        "Emerald", "Fuchsia", "Hot Pink", "Ivory", "Jade", "Lavender Blush", "Lemon Chiffon", 
                        "Light Blue", "Light Coral", "Light Goldenrod Yellow", "Light Green", "Light Pink", 
                        "Light Salmon", "Lime Green", "Medium Blue", "Medium Orchid", "Medium Sea Green", 
                        "Midnight Blue", "Mint Cream", "Misty Rose", "Navajo White", "Olive Drab", "Orange Red", 
                        "Papaya Whip", "Peach Puff", "Peru", "Plum", "Powder Blue", "Rebecca Purple", "Rosy Brown", 
                        "Royal Blue", "Sea Shell", "Sienna", "Sky Blue", "Slate Blue", "Slate Gray", "Snow", 
                        "Spring Green", "Steel Blue", "Tomato", "Turquoise", "Violet Red", "Wheat", "Yellow Green"
                    };
                if (value >= 1 && value <= colors.length) {
                    textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + colors[value - 1] + " )"));
                }
                break;
                case 250:
                    displayValue = (i == 3) ? "DEFAULT" : String.valueOf(i);
                    textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + displayValue + " )"));
                    break;
                case 142:
                case 143:
                case 144:
                case 232:
                case 233:
                case 234:
                case 239:
                case 240:
                case 241:
                case 335:
                case 336:
                case 337:
                    String[] percentages = {
                        "0.1%", "0.2%", "0.3%", "0.4%", "0.5%",
                        "0.6%", "0.7%", "0.8%", "0.9%", "1% [DEFAULT]",
                        "2%", "3%", "4%", "5%"
                    };
                    if (i >= 0 && i < percentages.length) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + percentages[i] + " )"));
                    }
                    break;
                case 271:
                    String[] values271 = {"0.1", "0.15", "0.2"};
                    if (i >= 1 && i <= values271.length) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + values271[i - 1] + " )"));
                    }
                    break;
                case 86:
                    if (i == 0) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "LEVEL: 1 [DEFAULT]" + " )"));
                    }
                    if (i == 1) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "LEVEL: 2" + " )"));
                    }
                    if (i == 2) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "LEVEL: 3" + " )"));
                    }
                    if (i == 3) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "LEVEL: 4" + " )"));
                    }
                    if (i == 4) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "LEVEL: 5" + " )"));
                    }
                    if (i == 5) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "LEVEL: 6" + " )"));
                    }
                    if (i == 6) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "LEVEL: 7 [MAX]" + " )"));
                    }
                    break;
                case 255:
                    if (i == 1) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "DEFAULT" + " )"));
                    }
                    break;
                case 296:
                    int[] keys = {-20, 0};
                    String[] modes = {" -20", "DEFAULT"};
                    for (int j = 0; j < keys.length; j++) {
                        if (i == keys[j]) {
                            textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + modes[j] + " )"));
                            break;
                        }
                    }
                    break;
                case 396:
                    if (i == -1) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "No Coyote Time" + " )"));
                    }
                    if (i == 0) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "DEFAULT" + " )"));
                    }
                    break;
                case 425:
                case 426:
                case 427:
                    if (i == 1) {
                        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + "DEFAULT" + " )"));
                    }
                    break;         
            }
        }
    });
    linearLayout.addView(textView);
    linearLayout.addView(seekBar);
    updateIconSizeAndSpin(featNum, loadedProg);
    if (featNum == 323 || featNum == 324 || featNum == 325) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Custom Position", 322, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 348 || featNum == 349 || featNum == 350) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Custom Rotation", 347, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 340 || featNum == 341 || featNum == 342) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Custom Rotation", 339, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 312 || featNum == 313 || featNum == 314) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Custom Rotation", 311, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 344 || featNum == 345 || featNum == 346) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Custom Rotation", 343, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 168 || featNum == 169) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Curved Tracks", 162, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 361 || featNum == 362) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Auto Bend", 360, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 366 || featNum == 367) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Strafing", 365, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 257) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Orthographic Camera", 256, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 148 || featNum == 149 || featNum == 150) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Fog", 147, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 374) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Rainbow Effect", 359, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 393) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Sky Color Customization", 392, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 395) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Rainbow Effect", 394, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 387) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Rainbow Effect", 386, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 389) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Rainbow Effect", 388, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 511) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable GUI Color Customization", 510, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    if (featNum == 511) {
        boolean masterEnabled = Preferences.loadPrefBool("Enable Soild Color Customization", 510, false);
        setSeekBarEnabled(featNum, masterEnabled);
    }
    return linearLayout;
}
    private void updateIconSizeAndSpin(int featNum, int progress) {
        if (featNum == -8) {
            if (progress >= 1) {
                startimage.getLayoutParams().height = (progress + 13) * 5;
                startimage.getLayoutParams().width = (progress + 13) * 5;
            } else {
                int normalSize = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, ICON_SIZE, getResources().getDisplayMetrics());
                startimage.getLayoutParams().height = normalSize;
                startimage.getLayoutParams().width = normalSize;
            }
        }
        if (featNum == -9) {
    if (featNum == -9) {
    if (progress >= 1) {
        RotateAnimation rotateAnimation = new RotateAnimation(
            0, 360, 
            Animation.RELATIVE_TO_SELF, 0.5f, 
            Animation.RELATIVE_TO_SELF, 0.5f
        );
        int speed = progress > 10 ? ((progress - 10) * 1000) : progress * 100;
        rotateAnimation.setDuration(360 * 1000 / speed);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatCount(Animation.INFINITE);
        startimage.startAnimation(rotateAnimation);
    } else {
        startimage.clearAnimation();
    }
}
    }}
    View Button(final int featNum, final String featName) {
        final Button button = new Button(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT);
        layoutParams.setMargins(dp(5),dp(2),dp(5),dp(2));
        button.setLayoutParams(layoutParams);
        button.setPadding(dp(4),dp(5),dp(4),dp(4));
        button.setTextSize(12.5f);
        button.setTypeface(exoBold);
        button.setSingleLine(true);
        button.setTextColor(Color.WHITE);
        button.setGravity(Gravity.CENTER);
        button.setText(featName);
        GradientDrawable gdMenuBody = new GradientDrawable();
        gdMenuBody.setColor(Color.parseColor("#90FF00FF"));
        gdMenuBody.setCornerRadius(dp(10));
        gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        button.setBackgroundDrawable(gdMenuBody);
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
            button.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100)
                                        .withEndAction(new Runnable() {
                                                @Override
                                                public void run() {
                                                        button.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                                                    }
                                            }).start();
                switch (featNum) {
                    case -4:
                        Logcat.Save(getApplicationContext());
                        break;
                    case -5:
                        Logcat.Clear(getApplicationContext());
                        break;
                    case -6:
                        settingsScrollView.setVisibility(View.GONE);
                        patchesListView.setVisibility(View.VISIBLE);
                        break;
                    case -100:
                        stopChecking = true;
                        break;
                    case -200:
                        TexturePainterDialog dlg = new TexturePainterDialog(FloatingModMenuService.this);
                        dlg.show();
                        break;   
                    case 509:
                        ConfigManagerDialog cmdlg = new ConfigManagerDialog(FloatingModMenuService.this, configManager);
                        cmdlg.setOnConfigSelectedListener(new ConfigManagerDialog.OnConfigSelectedListener() {
                            public void onConfigSelected(String name, ConfigManager.ConfigData data) {
                                activeConfig = name;
                                applyConfig(data.features);
                            }
                            public void onConfigDeleted(String name) {
                                if (name.equals(activeConfig)) {
                                    activeConfig = null;
                                    configManager.setLastUsed(null);
                                }
                            }
                        });
                        cmdlg.show();
                        break;     
                }
                Preferences.changeFeatureInt(featName, featNum, 0);
            }
        });
        return button;
    }
    View ButtonLink(final String featName, final String url) {
        final Button button = new Button(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT);
        layoutParams.setMargins(dp(5),dp(2),dp(5),dp(2));
        button.setLayoutParams(layoutParams);
        button.setPadding(dp(4),dp(5),dp(4),dp(4));
        button.setTextSize(12.5f);
        button.setTypeface(exoBold);
        button.setSingleLine(true);
        button.setTextColor(Color.WHITE);
        button.setGravity(Gravity.CENTER);
        button.setText(featName);
        GradientDrawable gdMenuBody = new GradientDrawable();
        gdMenuBody.setColor(Color.parseColor("#90FF00FF"));
        gdMenuBody.setCornerRadius(dp(10));
        gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        button.setBackgroundDrawable(gdMenuBody);
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                button.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100)
                                        .withEndAction(new Runnable() {
                                                @Override
                                                public void run() {
                                                        button.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                                                    }
                                            }).start();
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });
        return button;
    }
    View ButtonOnOff(final int featNum, String featName, boolean switchedOn) {
        final Button button = new Button(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MATCH_PARENT,MATCH_PARENT);
        layoutParams.setMargins(dp(5),dp(2),dp(5),dp(2));
        button.setLayoutParams(layoutParams);
        button.setTextSize(12.5f);
        button.setAllCaps(false);
        button.setTextColor(Color.WHITE);
        GradientDrawable gdMenuBody = new GradientDrawable();
        gdMenuBody.setColor(Color.parseColor("#90FF00FF"));
        gdMenuBody.setCornerRadius(dp(10));
        gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        button.setGravity(Gravity.CENTER);
        button.setBackground(gdMenuBody);
        button.setPadding(dp(0),dp(3),dp(0),dp(3));
        final String finalfeatName = featName.replace("OnOff_", "");
        boolean isOn = Preferences.loadPrefBool(featName, featNum, switchedOn);
        if (isOn) {
            button.setText(finalfeatName + "\n╰╴( ON )╶╯");
            gdMenuBody = new GradientDrawable();
            gdMenuBody.setColor(Color.parseColor("#9000FFFF"));
            gdMenuBody.setCornerRadius(dp(10));
            gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
            button.setBackground(gdMenuBody);
            isOn = false;
        } else {
            button.setText(finalfeatName + "\n╰╴( OFF )╶╯");
            gdMenuBody = new GradientDrawable();
            gdMenuBody.setColor(Color.parseColor("#90FF00FF"));
            gdMenuBody.setCornerRadius(dp(10));
            gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
            button.setBackground(gdMenuBody);
            isOn = true;
        }
        final boolean finalIsOn = isOn;
        button.setOnClickListener(new View.OnClickListener() {
            boolean isOn = finalIsOn;
            public void onClick(View v) {
                Preferences.changeFeatureBool(finalfeatName, featNum, isOn);
                if (isOn) {
                    button.setText(finalfeatName + "\n╰╴( ON )╶╯");
                    GradientDrawable gdMenuBody = new GradientDrawable();
                    gdMenuBody.setColor(Color.parseColor("#9000FFFF"));
                    gdMenuBody.setCornerRadius(dp(10));
                    gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
                    button.setBackground(gdMenuBody);
                    isOn = false;
                } else {
                    button.setText(finalfeatName + "\n╰╴( OFF )╶╯");
                    GradientDrawable gdMenuBody = new GradientDrawable();
                    gdMenuBody.setColor(Color.parseColor("#90FF00FF"));
                    gdMenuBody.setCornerRadius(dp(10));
                    gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
                    button.setBackground(gdMenuBody);
                    isOn = true;
                }
            }
        });
        return button;
    }
    View Spinner(final int featNum, final String featName, final String list) {
        Log.d(TAG, "spinner " + featNum + " " + featName + " " + list);
        final List<String> lists = new LinkedList<>(Arrays.asList(list.split(",")));
        LinearLayout mainLayout = new LinearLayout(this);
        LinearLayout.LayoutParams mainLayoutParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        mainLayoutParams.setMargins(7, 7, 7, 7);
        mainLayout.setOrientation(LinearLayout.HORIZONTAL);
        mainLayout.setBackgroundColor(Color.TRANSPARENT);
        mainLayout.setLayoutParams(mainLayoutParams);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        int height = (featNum == 407) ? dp(45) : (int) (dp(25) * getResources().getDisplayMetrics().density);
        LinearLayout.LayoutParams relativeLayoutParams = new LinearLayout.LayoutParams(
            0, 
            height,
            1
        );
        relativeLayout.setLayoutParams(relativeLayoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.WHITE); 
        gradientDrawable.setCornerRadii(new float[]{20, 20, 20, 20, 20, 20, 20, 20});
        gradientDrawable.setStroke(5, Color.BLACK);
        relativeLayout.setBackground(gradientDrawable);
        relativeLayout.setLayoutParams(relativeLayoutParams);
        final LinearLayout selectedItemContainer = new LinearLayout(this);
        selectedItemContainer.setOrientation(LinearLayout.HORIZONTAL);
        selectedItemContainer.setGravity(Gravity.CENTER);
        
        final ImageView selectedItemIcon = new ImageView(this);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(dp(32), dp(32));
        iconParams.rightMargin = dp(6);
        selectedItemIcon.setLayoutParams(iconParams);
        selectedItemIcon.setVisibility(View.GONE);
        
        final TextView selectedItemView = new TextView(this);
        selectedItemView.setId(View.generateViewId());
        selectedItemView.setTextColor(Color.parseColor("#FF5000FF")); 
        selectedItemView.setTextSize(18);  
        selectedItemView.setTypeface(exoBold);
        
        selectedItemContainer.addView(selectedItemIcon);
        selectedItemContainer.addView(selectedItemView);
        
        RelativeLayout.LayoutParams containerParams = new RelativeLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT);
        containerParams.addRule(RelativeLayout.CENTER_IN_PARENT);
        selectedItemContainer.setLayoutParams(containerParams);
        relativeLayout.addView(selectedItemContainer);
        final Spinner spinner = new Spinner(this, Spinner.MODE_DROPDOWN);
        spinner.setId(View.generateViewId());
        RelativeLayout.LayoutParams spinnerParams = new RelativeLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT);
        spinnerParams.addRule(RelativeLayout.ALIGN_PARENT_TOP);
        spinner.setLayoutParams(spinnerParams);
        spinner.getBackground().setColorFilter(new PorterDuffColorFilter(Color.TRANSPARENT, PorterDuff.Mode.CLEAR));
        ArrayAdapter<String> aa = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, lists) {
        @Override
        public View getDropDownView(int position, View convertView, ViewGroup parent) {
            RelativeLayout layout = new RelativeLayout(getContext());
            layout.setLayoutParams(new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            layout.setPadding(dp(12), dp(8), dp(12), dp(8));
            
            LinearLayout contentLayout = new LinearLayout(getContext());
            contentLayout.setOrientation(LinearLayout.HORIZONTAL);
            contentLayout.setGravity(Gravity.CENTER_VERTICAL);
            RelativeLayout.LayoutParams contentParams = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            contentParams.addRule(RelativeLayout.ALIGN_PARENT_START);
            contentParams.addRule(RelativeLayout.CENTER_VERTICAL);
            contentLayout.setLayoutParams(contentParams);

            if (featNum == 407) {
                ImageView iconView = new ImageView(getContext());
                String cityName = lists.get(position);
                Drawable icon = getCityIconDrawable(cityName);
                if (icon != null) {
                    iconView.setImageDrawable(icon);
                    LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(dp(32), dp(32));
                    iconParams.rightMargin = dp(10);
                    iconView.setLayoutParams(iconParams);
                    contentLayout.addView(iconView);
                }
            }

            TextView label = new TextView(getContext());
            label.setText(lists.get(position));
            label.setTextColor(Color.BLACK);
            label.setTextSize(16f);
            label.setTypeface(Typeface.createFromAsset(getAssets(), "annette/Fonts/TitanOne-Regular.ttf"));
            contentLayout.addView(label);

            TextView checkmark = new TextView(getContext());
            checkmark.setText("✓");
            checkmark.setTextColor(Color.parseColor("#FF5000FF"));
            checkmark.setTextSize(16f);
            checkmark.setVisibility(position == spinner.getSelectedItemPosition() ? View.VISIBLE : View.GONE);
            RelativeLayout.LayoutParams checkParams = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            checkParams.addRule(RelativeLayout.ALIGN_PARENT_END);
            checkParams.addRule(RelativeLayout.CENTER_VERTICAL);
            checkmark.setLayoutParams(checkParams);
            
            layout.addView(contentLayout);
            layout.addView(checkmark);
            return layout;
        }
    };
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
        @Override
        public void onItemSelected(AdapterView<?> parentView, View selectedItemViewSpinner, int position, long id) {
            Preferences.changeFeatureInt(spinner.getSelectedItem().toString(), featNum, position);
            ((TextView) parentView.getChildAt(0)).setTextColor(Color.TRANSPARENT); 
            String selectedText = spinner.getSelectedItem().toString();
            selectedItemView.setText(selectedText);
            if (featNum == 407) {
                Drawable icon = getCityIconDrawable(selectedText);
                if (icon != null) {
                    selectedItemIcon.setImageDrawable(icon);
                    selectedItemIcon.setVisibility(View.VISIBLE);
                } else {
                    selectedItemIcon.setVisibility(View.GONE);
                }
            } else {
                selectedItemIcon.setVisibility(View.GONE);
            }
        if (featNum == 409 && glView != null) {
            glView.setHandsType(position); 
        }
    }
    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }
});
        spinner.setAdapter(aa);
        spinner.setSelection(Preferences.loadPrefInt(featName, featNum));
        int buttonWidth = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 50, getResources().getDisplayMetrics());
        int buttonHeight = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 50, getResources().getDisplayMetrics());
        byte[] leftBg = Base64.decode(lLeft(), Base64.DEFAULT);
        Bitmap leftBitmap = BitmapFactory.decodeByteArray(leftBg, 0, leftBg.length);
        BitmapDrawable leftBackground = new BitmapDrawable(getResources(), leftBitmap);
        Button leftButton = new Button(this);
        leftButton.setLayoutParams(new LinearLayout.LayoutParams(buttonWidth, buttonHeight));
        leftButton.setBackground(leftBackground);
        leftButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int currentPosition = spinner.getSelectedItemPosition();
                    if (currentPosition > 0) {
                        spinner.setSelection(currentPosition - 1);
                    }
                }
            });
        byte[] rightBg = Base64.decode(right(), Base64.DEFAULT);
        Bitmap rightBitmap = BitmapFactory.decodeByteArray(rightBg, 0, rightBg.length);
        BitmapDrawable rightBackground = new BitmapDrawable(getResources(), rightBitmap);
        Button rightButton = new Button(this);
        rightButton.setLayoutParams(new LinearLayout.LayoutParams(buttonWidth, buttonHeight));
        rightButton.setBackground(rightBackground);
        rightButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int currentPosition = spinner.getSelectedItemPosition();
                    if (currentPosition < lists.size() - 1) {
                        spinner.setSelection(currentPosition + 1);
                    }
                }
            });
        relativeLayout.addView(spinner);
        mainLayout.addView(leftButton);
        mainLayout.addView(relativeLayout);
        mainLayout.addView(rightButton);
        return mainLayout;
    }

    private Drawable getCityIconDrawable(String cityName) {
        if (cityIconCache.containsKey(cityName)) {
            return cityIconCache.get(cityName);
        }
        String base = "annette/Icons/city/";
        String filename = null;
        switch (cityName) {
            case "Marrakesh": filename = "Marrakesh_City_Icon.png"; break;
            case "Seoul 2019": filename = "SubwaySurfersSeoulOfficialCityIcon.png"; break;
            case "Amsterdam": filename = "Amsterdam_City_Icon.png"; break;
            case "Barcelona": filename = "Barcelona2022CityIcon.png"; break;
            case "Berlin": filename = "BerlinCityIcon.png"; break;
            case "Copenhagen": filename = "Copenhagen_2023_City_Icon.png"; break;
            case "Copenhagen Viking": filename = "CopenhagenViking2021CityIcon.png"; break;
            case "Copenhagen Superrunner": filename = "CopenhagenSuperRunner_2022_City_Icon.png"; break;
            case "Monaco": filename = "Monaco2022CityIcon.png"; break;
            case "Zurich": filename = "ZurichCityIcon.png"; break;
            case "Miami": filename = "SubwaySurfersMiami2020CityIcon.png"; break;
            case "Moscow": filename = "Moscow_City_Icon.png"; break;
            case "Rio": filename = "Rio2023CityIcon.png"; break;
            case "San Francisco": filename = "San_Francisco_City_Icon.png"; break;
            case "Sydney": filename = "Sydney2024CityIcon.png"; break;
            case "The North Pole": filename = "NorthPole2021CityIcon.png"; break;
            case "Tokyo": filename = "Tokyo_City_Icon.png"; break;
            case "Bali": filename = "Bali_City_Icon.png"; break;
            case "Arabia": filename = "Arabia_City_Icon.png"; break;
            case "Bangkok": filename = "Bangkok_City_Icon.png"; break;
            case "Buenos Aires": filename = "Buenos_Aires_City_Icon.png"; break;
            case "Cairo": filename = "Cairo2022CityIcon.png"; break;
            case "Chicago": filename = "Chicago_City_Icon.png"; break;
            case "Hawaii": filename = "Hawaii_City_Icon.png"; break;
            case "Hong Kong": filename = "Hong_Kong_City_Icon.png"; break;
            case "Iceland": filename = "Iceland_City_Icon.png"; break;
            case "Peru": filename = "Peru_City_Icon.png"; break;
            case "Beijing": filename = "BeijingCityIcon.png"; break;
            case "Houston": filename = "Houston2021CityIcon.png"; break;
            case "St. Petersburg": filename = "SaintPetersburgCityIcon.png"; break;
            case "Edinburgh": filename = "EdinburghCityIcon.png"; break;
            case "Little Rock": filename = "LittleRockCityIcon.png"; break;
            case "Miami NFL": filename = "SubwaySurfersMiami2020CityIcon.png"; break;
            case "Sky City": filename = "SkyCityGraffiti.png"; break;
            case "Cambridge Halloween": filename = "CambridgeCityIcon.png"; break;
            case "Seattle": filename = "SeattleCityIcon.png"; break;
            case "Space Station": filename = "SpaceStationCityIcon.png"; break;
            case "Journey to the East": filename = "JourneyToTheEastCityIcon.png"; break;
            case "Oxford": filename = "OxfordCityIcon.png"; break;
            case "Mumbai": filename = "MumbaiCityIcon.png"; break;
            case "New York": filename = "New_York_City_Icon.png"; break;
            case "New York Play2Plant": filename = "Header_image_playtoplant.png"; break;
            case "Paris": filename = "Paris2021CityIcon.png"; break;
            case "Changan": filename = "Chang%27an_City_Icon.png"; break;
            case "Venice Beach": filename = "Venice_Beach_City_Icon.png"; break;
            case "Las Vegas": filename = "LasVegas_City_Icon.png"; break;
            case "Subway Classic": filename = "Classic2024CityIcon.png"; break;
            case "Vancouver Spring": filename = "Vancouver2022CityIcon.png"; break;
            case "Lunar New Year": filename = "LunarNewYear_City_Icon.png"; break;
            case "Subway City": filename = "SubwayCityCityIcon.png"; break;
            case "Greece": filename = "SubwaySurfersGreeceCityIcon.png"; break;
            case "Shenzhen": filename = "SubwaySurfersShenzhenCityIcon.png"; break;
        }
        if (filename == null) {
            return null;
        }
        try {
            InputStream is = getAssets().open(base + filename);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(is, null, options);
            is.close();
            
            int targetSize = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 32, getResources().getDisplayMetrics());
            options.inSampleSize = calculateInSampleSize(options, targetSize, targetSize);
            options.inJustDecodeBounds = false;
            
            is = getAssets().open(base + filename);
            Bitmap bitmap = BitmapFactory.decodeStream(is, null, options);
            is.close();

            if (bitmap != null) {
                Bitmap resized = Bitmap.createScaledBitmap(bitmap, targetSize, targetSize, true);
                BitmapDrawable drawable = new BitmapDrawable(getResources(), resized);
                drawable.setFilterBitmap(true);
                drawable.setAntiAlias(true);
                cityIconCache.put(cityName, drawable);
                return drawable;
            }
        } catch (IOException e) {
            Log.e(TAG, "Error loading icon for " + cityName + ": " + e.getMessage());
        }
        return null;
    }

    private int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        final int height = options.outHeight;
        final int width = options.outWidth;
        int inSampleSize = 1;
        if (height > reqHeight || width > reqWidth) {
            final int halfHeight = height / 2;
            final int halfWidth = width / 2;
            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }
        return inSampleSize;
    }
    View InputText(final int featNum, final String featName) {
        final EditTextString edittextstring = new EditTextString();
        final Context context = this;
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MATCH_PARENT,MATCH_PARENT);
        layoutParams.setMargins(dp(5),dp(2),dp(5),dp(2));
        final Button button = new Button(this);
        String string = Preferences.loadPrefString(featName, featNum);
        edittextstring.setString((string == "") ? "" : string);
        button.setLayoutParams(layoutParams);
        button.setPadding(dp(4),dp(6),dp(4),dp(4));
        button.setTextSize(12.5f);
        button.setTypeface(exoBold);
        button.setTextColor(Color.WHITE);
        button.setGravity(Gravity.CENTER);
        button.setAllCaps(false);
        button.setText(Html.fromHtml("<font color=white>" + featName + "</font><br/><font color='#FF00FF'>╰╴( ? )╶╯"));
        GradientDrawable gdMenuBody = new GradientDrawable();
        gdMenuBody.setColor(Color.parseColor("#20000000"));
        gdMenuBody.setCornerRadius(dp(10));
        gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        button.setBackgroundDrawable(gdMenuBody);
        button.setOnClickListener(new View.OnClickListener() {
        final TextView eye = new TextView(getApplicationContext());
        byte[] eyedecode = Base64.decode(EYE(), 0);
        Bitmap eyebitmap = BitmapFactory.decodeByteArray(eyedecode, 0, eyedecode.length);
        final BitmapDrawable blackgamer = new BitmapDrawable(eyebitmap);
            @Override
            public void onClick(View view) {
                final AlertDialog alert = new AlertDialog.Builder(getApplicationContext(), 2).create();
                LinearLayout linTextField = new LinearLayout(getApplicationContext());
                linTextField.setOrientation(LinearLayout.VERTICAL);
                byte[] editbgdecode = Base64.decode(InputBGEDT(), 0);
                    Bitmap editbg = BitmapFactory.decodeByteArray(editbgdecode,0,editbgdecode.length);
                    BitmapDrawable editbgdrawa = new BitmapDrawable(editbg);
                    editbgdrawa.setGravity(Gravity.FILL);
                    linTextField.setBackgroundDrawable(editbgdrawa);
               Animation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(1000);
                alphaAnimation.setFillAfter(true);
                linTextField.startAnimation(alphaAnimation);
                final TextView textView = new TextView(getApplicationContext());
                textView.setText("\nENTER TEXT");
                textView.setGravity(Gravity.CENTER);
                textView.setTextColor(Color.WHITE);
                textView.setTextSize(14.5f);
                textView.setTypeface(exoBold);
                final EditText edittextstring1 = new EditText(getApplicationContext());
                edittextstring1.setMaxLines(1);
                edittextstring1.setHint("ENTER TEXT");
                edittextstring1.setWidth(convertDipToPixels(300));
                edittextstring1.setTextColor(Color.WHITE);
                edittextstring1.setTextSize(14.5f);
                edittextstring1.setTypeface(exoBold);
                edittextstring1.setHintTextColor(Color.parseColor("#434d52"));
                edittextstring1.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View v, boolean hasFocus) {
                            InputMethodManager imm = (InputMethodManager) getApplicationContext().getSystemService(getApplicationContext().INPUT_METHOD_SERVICE);
                            if (hasFocus) {
                                imm.toggleSoftInput(InputMethodManager.SHOW_FORCED, InputMethodManager.HIDE_IMPLICIT_ONLY);
                            } else {
                                imm.toggleSoftInput(InputMethodManager.HIDE_IMPLICIT_ONLY, 0);
                            }
                        }
                    });
                edittextstring1.requestFocus();
                Button modif = new Button(getApplicationContext());
                modif.setTextColor(Color.WHITE);
                modif.setText("MODIFY");
                modif.setTextSize(14.5f);
                modif.setTypeface(exoBold);
                GradientDrawable gdMenuBody2 = new GradientDrawable();
                gdMenuBody2.setColor(Color.parseColor("#90003300"));
                gdMenuBody2.setStroke(dp(2), Color.WHITE);
                gdMenuBody2.setCornerRadii(new float[]{dp(10),dp(10),dp(10),dp(10),dp(0),dp(0),dp(0),dp(0)});
                modif.setBackground(gdMenuBody2);
                modif.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        String str = edittextstring1.getText().toString();
        edittextstring.setString(str);
        button.setText(Html.fromHtml("<font color=white>" + featName + "</font><br/><font color='#FF00FF'>╰╴( " + str + " )╶╯"));
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(edittextstring1.getWindowToken(), 0);
        }
        alert.dismiss();
        Preferences.changeFeatureString(featName, featNum, str);
    }
});
                Button cancel = new Button(getApplicationContext());
                cancel.setTextColor(Color.WHITE);
                cancel.setText("CANCEL");
                cancel.setTextSize(14.5f);
                cancel.setTypeface(exoBold);
                GradientDrawable gdMenuBody3 = new GradientDrawable();
                gdMenuBody3.setColor(Color.parseColor("#907F0000"));
                gdMenuBody3.setStroke(dp(2), Color.WHITE);
                gdMenuBody3.setCornerRadii(new float[]{dp(0),dp(0),dp(0),dp(0),dp(10),dp(10),dp(10),dp(10)});
                cancel.setBackground(gdMenuBody3);
                cancel.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            alert.dismiss();
                        }
                    });
                alert.setCancelable(false);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    Objects.requireNonNull(alert.getWindow()).setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
                }
                linTextField.addView(textView);
                linTextField.addView(edittextstring1);
                linTextField.addView(modif);
                linTextField.addView(cancel);
                alert.setView(linTextField);
                alert.show();
            }
        });
        linearLayout.addView(button);
        return linearLayout;
    }
    View FloatField(final int featNum, final String featName, final boolean numOnly, final int maxValue) {
        final Context context = this;
        final EditTextNum edittextnum = new EditTextNum();
        edittextnum.setNum(0.0f);
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        relativeLayout2.setPadding(dp(3),dp(3),dp(3),dp(3));
        relativeLayout2.setHorizontalGravity(16);
        GradientDrawable gdMenuBody = new GradientDrawable();
        gdMenuBody.setColor(Color.parseColor("#20000000"));
        gdMenuBody.setCornerRadius(dp(10));
        gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        relativeLayout2.setBackgroundDrawable(gdMenuBody);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(WRAP_CONTENT,WRAP_CONTENT);
        layoutParams.setMargins(dp(5),dp(2),dp(5),dp(2));
        relativeLayout2.setLayoutParams(layoutParams);
        final TextView textView = new TextView(this);
        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( ? )"));
        textView.setTextColor(Color.WHITE);
        textView.setPadding(dp(0),dp(8),dp(0),dp(0));
        textView.setTextSize(12.5f);
        textView.setTypeface(exoBold);
        textView.setX(dp(8));
        textView.setY(dp(-3));
        textView.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(WRAP_CONTENT,WRAP_CONTENT);
        layoutParams2.setMargins(dp(0),dp(0),dp(0),dp(0));
        layoutParams2.addRule(ALIGN_PARENT_RIGHT);
        TextView button2 = new TextView(this);
        button2.setText("ENTER");
        button2.setSingleLine(true);
        button2.setTextColor(Color.WHITE);
        button2.setLayoutParams(layoutParams2);
        button2.setGravity(Gravity.CENTER);
        button2.setTextSize(14.5f);
        button2.setTypeface(exoBold);
        gdMenuBody = new GradientDrawable();
        gdMenuBody.setCornerRadius(dp(8));
        gdMenuBody.setSize(dp(60),dp(42));
        gdMenuBody.setColor(Color.parseColor("#90FF00FF"));
        gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        button2.setBackground(gdMenuBody);
        button2.setOnClickListener(new View.OnClickListener() {
        final TextView eye = new TextView(getApplicationContext());
        byte[] eyedecode = Base64.decode(EYE(), 0);
        Bitmap eyebitmap = BitmapFactory.decodeByteArray(eyedecode, 0, eyedecode.length);
        final BitmapDrawable blackgamer = new BitmapDrawable(eyebitmap);
            @Override
            public void onClick(View view) {
                final AlertDialog alert = new AlertDialog.Builder(getApplicationContext(), 2).create();
                LinearLayout linTextField = new LinearLayout(getApplicationContext());
                linTextField.setOrientation(LinearLayout.VERTICAL);
                byte[] editbgdecode = Base64.decode(InputBGEDT(), 0);
                    Bitmap editbg = BitmapFactory.decodeByteArray(editbgdecode,0,editbgdecode.length);
                    BitmapDrawable editbgdrawa = new BitmapDrawable(editbg);
                    editbgdrawa.setGravity(Gravity.FILL);
                    linTextField.setBackgroundDrawable(editbgdrawa);
                    Animation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(1000);
                    alphaAnimation.setFillAfter(true);
                    linTextField.startAnimation(alphaAnimation);
                    final TextView textView2 = new TextView(getApplicationContext());
                    if (maxValue != 0) {
                    textView2.setText("\nINPUT VALUE/MAX VALUE : " + maxValue);
                    } else {
                    textView2.setText("\nINPUT VALUE");
                    }
                    textView2.setGravity(Gravity.CENTER);
                    textView2.setTextColor(Color.WHITE);
                    textView2.setTextSize(14.5f);
                    textView2.setTypeface(exoBold);
                    final EditText edittextvalue = new EditText(getApplicationContext());
                    edittextvalue.setMaxLines(1);
                    edittextvalue.setHint("ENTER VALUE");
                    edittextvalue.setWidth(convertDipToPixels(300));
                    edittextvalue.setTextColor(Color.WHITE);
                    edittextvalue.setTextSize(14.5f);
                    edittextvalue.setTypeface(exoBold);
                    edittextvalue.setHintTextColor(Color.parseColor("#434d52"));
                    edittextvalue.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                    edittextvalue.setKeyListener(DigitsKeyListener.getInstance("0123456789-."));
                    InputFilter[] FilterArray = new InputFilter[1];
                    FilterArray[0] = new InputFilter.LengthFilter(10);
                    edittextvalue.setFilters(FilterArray);
                    edittextvalue.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                            @Override
                            public void onFocusChange(View v, boolean hasFocus) {
                                InputMethodManager imm = (InputMethodManager) getApplicationContext().getSystemService(getApplicationContext().INPUT_METHOD_SERVICE);
                                if (hasFocus) {
                                    imm.toggleSoftInput(InputMethodManager.SHOW_FORCED, InputMethodManager.HIDE_IMPLICIT_ONLY);
                                } else {
                                    imm.toggleSoftInput(InputMethodManager.HIDE_IMPLICIT_ONLY, 0);
                                }
                            }
                        });
                    edittextvalue.requestFocus();
                    Button button = new Button(getApplicationContext());
                    button.setTextColor(Color.WHITE);
                    button.setText("MODIFY");
                    button.setTextSize(14.5f);
                    button.setTypeface(exoBold);
                    GradientDrawable gdMenuBody2 = new GradientDrawable();
                    gdMenuBody2.setColor(Color.parseColor("#90003300"));
                    gdMenuBody2.setStroke(dp(2), Color.WHITE);
                    gdMenuBody2.setCornerRadii(new float[]{dp(10),dp(10),dp(10),dp(10),dp(0),dp(0),dp(0),dp(0)});
                    button.setBackground(gdMenuBody2);
                    button.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        float num;
        try {
            num = Float.parseFloat(TextUtils.isEmpty(edittextvalue.getText().toString()) ? "0" : edittextvalue.getText().toString());
            if (maxValue != 0 && num >= maxValue)
                num = (float) maxValue;
        } catch (NumberFormatException ex) {
            num = 2147483640.0f;
        }
        edittextnum.setNum(num);
        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + num + " )"));
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(edittextvalue.getWindowToken(), 0);
        }
        alert.dismiss();
        Preferences.changeFeatureFloat(featName, featNum, num);
    }
});
                    Button cancel = new Button(getApplicationContext());
                    cancel.setTextColor(Color.WHITE);
                    cancel.setText("CANCEL");
                    cancel.setTextSize(14.5f);
                    cancel.setTypeface(exoBold);
                    GradientDrawable gdMenuBody3 = new GradientDrawable();
                    gdMenuBody3.setColor(Color.parseColor("#907F0000"));
                    gdMenuBody3.setStroke(dp(2), Color.WHITE);
                    gdMenuBody3.setCornerRadii(new float[]{dp(0),dp(0),dp(0),dp(0),dp(10),dp(10),dp(10),dp(10)});
                    cancel.setBackground(gdMenuBody3);
                    cancel.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alert.dismiss();
                            }
                        });
                    alert.setCancelable(false);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                        Objects.requireNonNull(alert.getWindow()).setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
                    }
                    linTextField.addView(textView2);
                    linTextField.addView(edittextvalue);
                    linTextField.addView(button);
                    linTextField.addView(cancel);
                    alert.setView(linTextField);
                    alert.show();
                }
            });
        relativeLayout2.addView(textView);
        relativeLayout2.addView(button2);
        return relativeLayout2;
    }
    View InputValue(final int featNum, final String featName, final int maxValue) {
        final Context context = this;
        final EditTextNum edittextnum = new EditTextNum();
        edittextnum.setNum(0);
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        relativeLayout2.setPadding(dp(3),dp(3),dp(3),dp(3));
        relativeLayout2.setHorizontalGravity(16);
        GradientDrawable gdMenuBody = new GradientDrawable();
        gdMenuBody.setColor(Color.parseColor("#20000000"));
        gdMenuBody.setCornerRadius(dp(10));
        gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        relativeLayout2.setBackgroundDrawable(gdMenuBody);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(WRAP_CONTENT,WRAP_CONTENT);
        layoutParams.setMargins(dp(5),dp(2),dp(5),dp(2));
        relativeLayout2.setLayoutParams(layoutParams);
        final TextView textView = new TextView(this);
        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( ? )"));
        textView.setTextColor(Color.WHITE);
        textView.setPadding(dp(0),dp(8),dp(0),dp(0));
        textView.setTextSize(12.5f);
        textView.setX(dp(8));
        textView.setY(dp(-3));
        textView.setLayoutParams(layoutParams);
        textView.setTypeface(exoBold);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(WRAP_CONTENT,WRAP_CONTENT);
        layoutParams2.setMargins(dp(0),dp(0),dp(0),dp(0));
        layoutParams2.addRule(ALIGN_PARENT_RIGHT);
        TextView button2 = new TextView(this);
        button2.setText("ENTER");
        button2.setSingleLine(true);
        button2.setTextColor(Color.WHITE);
        button2.setLayoutParams(layoutParams2);
        button2.setGravity(Gravity.CENTER);
        button2.setTextSize(14.5f);
        button2.setTypeface(exoBold);
        gdMenuBody = new GradientDrawable();
        gdMenuBody.setCornerRadius(dp(8));
        gdMenuBody.setSize(dp(60),dp(42));
        gdMenuBody.setColor(Color.parseColor("#90FF00FF"));
        gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        button2.setBackground(gdMenuBody);
        button2.setOnClickListener(new View.OnClickListener() {
        final TextView eye = new TextView(getApplicationContext());
        byte[] eyedecode = Base64.decode(EYE(), 0);
        Bitmap eyebitmap = BitmapFactory.decodeByteArray(eyedecode, 0, eyedecode.length);
        final BitmapDrawable blackgamer = new BitmapDrawable(eyebitmap);
            @Override
            public void onClick(View view) {
                final AlertDialog alert = new AlertDialog.Builder(getApplicationContext(), 2).create();
                LinearLayout linTextField = new LinearLayout(getApplicationContext());
                linTextField.setOrientation(LinearLayout.VERTICAL);
                byte[] editbgdecode = Base64.decode(InputBGEDT(), 0);
                    Bitmap editbg = BitmapFactory.decodeByteArray(editbgdecode,0,editbgdecode.length);
                    BitmapDrawable editbgdrawa = new BitmapDrawable(editbg);
                    editbgdrawa.setGravity(Gravity.FILL);
                    linTextField.setBackgroundDrawable(editbgdrawa);
                    Animation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(1000);
                    alphaAnimation.setFillAfter(true);
                    linTextField.startAnimation(alphaAnimation);
                    final TextView textView2 = new TextView(getApplicationContext());
                    if (maxValue != 0) {
                    textView2.setText("\nINPUT VALUE/MAX VALUE : " + maxValue);
                    } else {
                    textView2.setText("\nINPUT VALUE");
                    }
                    textView2.setGravity(Gravity.CENTER);
                    textView2.setTextColor(Color.WHITE);
                    textView2.setTextSize(14.5f);
                    textView2.setTypeface(exoBold);
                    final EditText edittextvalue = new EditText(getApplicationContext());
                    edittextvalue.setMaxLines(1);
                    edittextvalue.setHint("ENTER VALUE");
                    edittextvalue.setWidth(convertDipToPixels(300));
                    edittextvalue.setTextColor(Color.WHITE);
                    edittextvalue.setTextSize(14.5f);
                    edittextvalue.setTypeface(exoBold);
                    edittextvalue.setHintTextColor(Color.parseColor("#434d52"));
                    edittextvalue.setInputType(InputType.TYPE_CLASS_NUMBER);
                    edittextvalue.setKeyListener(DigitsKeyListener.getInstance("0123456789-"));
                    InputFilter[] FilterArray = new InputFilter[1];
                    FilterArray[0] = new InputFilter.LengthFilter(10);
                    edittextvalue.setFilters(FilterArray);
                    edittextvalue.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                            @Override
                            public void onFocusChange(View v, boolean hasFocus) {
                                InputMethodManager imm = (InputMethodManager) getApplicationContext().getSystemService(getApplicationContext().INPUT_METHOD_SERVICE);
                                if (hasFocus) {
                                    imm.toggleSoftInput(InputMethodManager.SHOW_FORCED, InputMethodManager.HIDE_IMPLICIT_ONLY);
                                } else {
                                    imm.toggleSoftInput(InputMethodManager.HIDE_IMPLICIT_ONLY, 0);
                                }
                            }
                        });
                    edittextvalue.requestFocus();
                    Button button = new Button(getApplicationContext());
                    button.setTextColor(Color.WHITE);
                    button.setText("MODIFY");
                    button.setTextSize(14.5f);
                    button.setTypeface(exoBold);
                    GradientDrawable gdMenuBody2 = new GradientDrawable();
                    gdMenuBody2.setColor(Color.parseColor("#90003300"));
                    gdMenuBody2.setStroke(dp(2), Color.WHITE);
                    gdMenuBody2.setCornerRadii(new float[]{dp(10),dp(10),dp(10),dp(10),dp(0),dp(0),dp(0),dp(0)});
                    button.setBackground(gdMenuBody2);
                    button.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        int num = Preferences.loadPrefInt(featName, featNum);
        try {
            num = Integer.parseInt(TextUtils.isEmpty(edittextvalue.getText().toString()) ? "0" : edittextvalue.getText().toString());
            if (maxValue != 0 && num >= maxValue) {
                num = maxValue;
            }
        } catch (NumberFormatException ex) {
            num = (maxValue != 0) ? maxValue : 2147483640;
        }
        edittextnum.setNum(num);
        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + num + " )"));
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(edittextvalue.getWindowToken(), 0);
        }
        alert.dismiss();
        Preferences.changeFeatureInt(featName, featNum, num);
    }
});
                    Button cancel = new Button(getApplicationContext());
                    cancel.setTextColor(Color.WHITE);
                    cancel.setText("CANCEL");
                    cancel.setTextSize(14.5f);
                    cancel.setTypeface(exoBold);
                    GradientDrawable gdMenuBody3 = new GradientDrawable();
                    gdMenuBody3.setColor(Color.parseColor("#907F0000"));
                    gdMenuBody3.setStroke(dp(2), Color.WHITE);
                    gdMenuBody3.setCornerRadii(new float[]{dp(0),dp(0),dp(0),dp(0),dp(10),dp(10),dp(10),dp(10)});
                    cancel.setBackground(gdMenuBody3);
                    cancel.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                alert.dismiss();
                            }
                        });
                    alert.setCancelable(false);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                        Objects.requireNonNull(alert.getWindow()).setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
                    }
                    linTextField.addView(textView2);
                    linTextField.addView(edittextvalue);
                    linTextField.addView(button);
                    linTextField.addView(cancel);
                    alert.setView(linTextField);
                    alert.show();
                }
            });
        relativeLayout2.addView(textView);
        relativeLayout2.addView(button2);
        return relativeLayout2;
    }
    private void setFeatureEnabled(int featNum, boolean enabled) {
        CheckBox cb = featureCheckBoxes.get(featNum);
        if (cb == null) return;
        cb.setEnabled(enabled);
        cb.setAlpha(enabled ? 1.0f : 0.4f);
    }
    View CheckBox(final int featNum, final String featName, boolean switchedOn, final String featInfo, boolean IsInfoEnabled) {
    final CheckBox checkBox = new CheckBox(this);
    featureCheckBoxes.put(featNum, checkBox);
    LinearLayout linearLayout = new LinearLayout(this);
    linearLayout.setPadding(dp(0), dp(4), dp(0), dp(4));
    linearLayout.setOrientation(LinearLayout.HORIZONTAL);
    linearLayout.setGravity(Gravity.LEFT);
    ColorStateList buttonStates = new ColorStateList(
        new int[][]{
            new int[]{-android.R.attr.state_enabled},
            new int[]{android.R.attr.state_checked},
            new int[]{}
        },
        new int[]{
            Color.BLUE,
            Color.parseColor("#FF5000FF"),
            Color.parseColor("#FF5000FF"),
        }
    );
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        checkBox.setButtonTintList(buttonStates);
    }
    checkBox.setText(Html.fromHtml("<font color=white>➢ " + featName));
    checkBox.setTextColor(Color.WHITE);
    checkBox.setGravity(Gravity.CENTER | Gravity.LEFT);
    checkBox.setTextSize(12.5f);
    checkBox.setTypeface(exoBold);
    checkBox.setX(dp(1));
    checkBox.setSingleLine(true);
    checkBox.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
    checkBox.setPadding(dp(0), dp(2), dp(0), dp(2)); 
    checkBox.setY(dp(-1)); 
    checkBox.setChecked(Preferences.loadPrefBool(featName, featNum, switchedOn));
    checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (isChecked) {
            checkBox.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><font color='#00FFFF'> : ON"));
        } else {
            checkBox.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><font color='#FF00FF'> : OFF"));
        }
        Preferences.changeFeatureBool(featName, featNum, isChecked);
        featureValues.put(featNum, String.valueOf(isChecked));
        if (featNum == 506) {
        freecamEnabled = isChecked;
        if (isChecked) {
            showJoystick();
        } else {
            hideJoystick();
        }
    }
        if (featNum == 322) {
            setSeekBarEnabled(323, isChecked);
            setSeekBarEnabled(324, isChecked);
            setSeekBarEnabled(325, isChecked);
        }
        if (featNum == 347) {
            setSeekBarEnabled(348, isChecked);
            setSeekBarEnabled(349, isChecked);
            setSeekBarEnabled(350, isChecked);
        }
        if (featNum == 339) {
            setSeekBarEnabled(340, isChecked);
            setSeekBarEnabled(341, isChecked);
            setSeekBarEnabled(342, isChecked);
        }
        if (featNum == 311) {
            setSeekBarEnabled(312, isChecked);
            setSeekBarEnabled(313, isChecked);
            setSeekBarEnabled(314, isChecked);
        }
        if (featNum == 343) {
            setSeekBarEnabled(344, isChecked);
            setSeekBarEnabled(345, isChecked);
            setSeekBarEnabled(346, isChecked);
        }
        if (featNum == 162) {
            setSeekBarEnabled(168, isChecked);
            setSeekBarEnabled(169, isChecked);
        }
        if (featNum == 360) {
            setSeekBarEnabled(361, isChecked);
            setSeekBarEnabled(362, isChecked);
        }
        if (featNum == 256) {
            setSeekBarEnabled(257, isChecked);
        }
        if (featNum == 365) {
            setSeekBarEnabled(366, isChecked);
            setSeekBarEnabled(367, isChecked);
        }
        if (featNum == 147) {
            setSeekBarEnabled(148, isChecked);
            setSeekBarEnabled(149, isChecked);
            setSeekBarEnabled(150, isChecked);
        }
        if (featNum == 359) {
            setSeekBarEnabled(374, isChecked);
        }
        if (featNum == 392) {
            setSeekBarEnabled(393, isChecked);
        }
        if (featNum == 394) {
            setSeekBarEnabled(395, isChecked);
        }
        if (featNum == 386) {
            setSeekBarEnabled(387, isChecked);
        }
        if (featNum == 388) {
            setSeekBarEnabled(389, isChecked);
        }
        if (featNum == 510) {
            setSeekBarEnabled(511, isChecked);
        }
    }
});
    TextView infobtn = new TextView(this);
    infobtn.setText(Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M ? "😐" : "\uD83D\uDD27");
    infobtn.setTextColor(Color.TRANSPARENT);
    infobtn.setTypeface(Typeface.DEFAULT_BOLD);
    infobtn.setPadding(dp(2), dp(1), dp(2), dp(1));
    infobtn.setTextSize(16f);
    byte[] bgdecode3 = Base64.decode(InfoIcon(), 0); 
    Bitmap backgroundbitmap3 = BitmapFactory.decodeByteArray(bgdecode3, 0, bgdecode3.length);
    BitmapDrawable bgimage3 = new BitmapDrawable(backgroundbitmap3);
    infobtn.setBackground(bgimage3);
    infobtn.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            switch (featNum) {            
            case 1:
    showToast(v.getContext(), "Default Chams -> Displays players or objects with a basic cham effect.", Toast.LENGTH_LONG);
    break;
case 2:
    showToast(v.getContext(), "Shading Chams -> Applies a shaded cham effect for better visual depth.", Toast.LENGTH_LONG);
    break;
case 3:
    showToast(v.getContext(), "Wireframe Chams -> Highlights players or objects with a wireframe overlay.", Toast.LENGTH_LONG);
    break;
case 4:
    showToast(v.getContext(), "Glow Chams -> Adds a glowing effect to the selected targets.", Toast.LENGTH_LONG);
    break;
case 5:
    showToast(v.getContext(), "Outline Chams -> Outlines objects or players with a bold edge effect.", Toast.LENGTH_LONG);
    break;
case 6:
    showToast(v.getContext(), "Rainbow Chams -> Displays players or objects with a dynamic rainbow effect.", Toast.LENGTH_LONG);
    break;
case 12:
    showToast(v.getContext(), "Remove All Coins And Powerups -> Remove all coins & powerup in the run.", Toast.LENGTH_LONG);
    break;
case 13:
    showToast(v.getContext(), "No Pickup Despawn -> Prevents pickups from disappearing over time.", Toast.LENGTH_LONG);
    break;
case 14:
    showToast(v.getContext(), "No Pickup Rotation -> Stops pickups from rotating in the game.", Toast.LENGTH_LONG);
    break;
case 15:
    showToast(v.getContext(), "Invisible Track (!) -> Makes the track invisible.", Toast.LENGTH_LONG);
    break;
case 117:
    showToast(v.getContext(), "Remove City Model (!) -> Removes the city model from the game.", Toast.LENGTH_LONG);
    break;
case 286:
    showToast(v.getContext(), "Destroy The Map -> Completely destroys the map.", Toast.LENGTH_LONG);
    break;
case 258:
    showToast(v.getContext(), "Underground -> Enables underground mode.", Toast.LENGTH_LONG);
    break;
    case 242:
    showToast(v.getContext(), "Toggle Spinbot X -> Activates spinbot on the X-axis.", Toast.LENGTH_LONG);
    break;
case 243:
    showToast(v.getContext(), "Toggle Spinbot Y -> Activates spinbot on the Y-axis.", Toast.LENGTH_LONG);
    break;
case 244:
    showToast(v.getContext(), "Toggle Spinbot Z -> Activates spinbot on the Z-axis.", Toast.LENGTH_LONG);
    break;
case 245:
    showToast(v.getContext(), "Toggle Crazy Spinbot -> Activates an unpredictable spinbot.", Toast.LENGTH_LONG);
    break;
case 347:
    showToast(v.getContext(), "Enable Custom Rotation -> Allows custom rotation settings for objects.", Toast.LENGTH_LONG);
    break;
case 38:
    showToast(v.getContext(), "Stop Moving Trains -> Prevents trains from moving in the game.", Toast.LENGTH_LONG);
    break;
    case 17:
    showToast(v.getContext(), "Infinite Jumps -> Allows the player to jump infinitely.", Toast.LENGTH_LONG);
    break;
case 18:
    showToast(v.getContext(), "No Stumble -> Prevents the player from stumbling when moving.", Toast.LENGTH_LONG);
    break;
case 19:
    showToast(v.getContext(), "No Boundary Limit -> Removes the boundary limit for the player's movement.", Toast.LENGTH_LONG);
    break;
case 151:
    showToast(v.getContext(), "No Boundary Impact -> Disables the boundary impact effects.", Toast.LENGTH_LONG);
    break;
case 20:
    showToast(v.getContext(), "No Gravity -> Disables gravity for the player.", Toast.LENGTH_LONG);
    break;
case 21:
    showToast(v.getContext(), "Teleport -> Enables instant teleportation to the selected location.", Toast.LENGTH_LONG);
    break;
case 130:
    showToast(v.getContext(), "Clip Into Trains -> Allows the player to clip to the side of trains.", Toast.LENGTH_LONG);
    break;
case 132:
    showToast(v.getContext(), "Enable Dirt Trail Glitch -> Activates a glitch that leaves a dirt trail.", Toast.LENGTH_LONG);
    break;
case 22:
    showToast(v.getContext(), "No Character Texture -> Hides the character texture in the game.", Toast.LENGTH_LONG);
    break;
case 246:
    showToast(v.getContext(), "No Character Texture V2 -> Another version of the character texture removal.", Toast.LENGTH_LONG);
    break;
case 310:
    showToast(v.getContext(), "Invisible Player -> Makes the player invisible in the game.", Toast.LENGTH_LONG);
    break;
case 23:
    showToast(v.getContext(), "Freeze Player -> Freezes the player in place, preventing movement.", Toast.LENGTH_LONG);
    break;
case 24:
    showToast(v.getContext(), "Freeze Animations -> Freezes the player's animations.", Toast.LENGTH_LONG);
    break;
case 152:
    showToast(v.getContext(), "Freeze Animations V2 -> Another version of freezing animations.", Toast.LENGTH_LONG);
    break;
case 25:
    showToast(v.getContext(), "No Animations -> Disables all animations for the player.", Toast.LENGTH_LONG);
    break;
case 26:
    showToast(v.getContext(), "No Animations Randomness -> Disables randomness in the animations.", Toast.LENGTH_LONG);
    break;
case 27:
    showToast(v.getContext(), "No Animations Override -> Disables overrides for animations.", Toast.LENGTH_LONG);
    break;
case 28:
    showToast(v.getContext(), "No Start Run Transition -> Skips the start run transition.", Toast.LENGTH_LONG);
    break;
case 29:
    showToast(v.getContext(), "No Character Rotation -> Disables character rotation in the game.", Toast.LENGTH_LONG);
    break;
case 30:
    showToast(v.getContext(), "Instant Lane Change -> Allows the player to instantly change lanes.", Toast.LENGTH_LONG);
    break;
case 170:
    showToast(v.getContext(), "No Player Increase Speed -> Prevents the player's speed from increasing.", Toast.LENGTH_LONG);
    break;
case 339:
    showToast(v.getContext(), "Enable Custom Rotation -> Enables the option for custom player rotation.", Toast.LENGTH_LONG);
    break;
case 247:
    showToast(v.getContext(), "Auto Bunny Hopping -> Automatically perform bunny hopping.", Toast.LENGTH_LONG);
    break;
case 248:
    showToast(v.getContext(), "Auto Rolling -> Automatically perform rolling actions.", Toast.LENGTH_LONG);
    break;
case 291:
    showToast(v.getContext(), "Auto Change Lane Right -> Automatically change lane to the right.", Toast.LENGTH_LONG);
    break;
case 292:
    showToast(v.getContext(), "Auto Change Lane Left -> Automatically change lane to the left.", Toast.LENGTH_LONG);
    break;
case 332:
    showToast(v.getContext(), "No Lane Change Delay -> Eliminates any delay when changing lanes.", Toast.LENGTH_LONG);
    break;
case 39:
    showToast(v.getContext(), "GodMode V1 -> Enable invincibility with basic GodMode.", Toast.LENGTH_LONG);
    break;
case 40:
    showToast(v.getContext(), "GodMode V2 -> Enhanced invincibility with hoverboard sounds.", Toast.LENGTH_LONG);
    break;
case 41:
    showToast(v.getContext(), "GodMode V3 -> Further enhanced GodMode with no sounds.", Toast.LENGTH_LONG);
    break;
case 42:
    showToast(v.getContext(), "GodMode V4 (Tutorial) -> GodMode with a special tutorial revive effect.", Toast.LENGTH_LONG);
    break;
case 252:
    showToast(v.getContext(), "GodMode V5 (Teleportation) -> GodMode with teleportation abilities.", Toast.LENGTH_LONG);
    break;
case 43:
    showToast(v.getContext(), "Unlimited Everything -> Get unlimited resources.", Toast.LENGTH_LONG);
    break;
case 44:
    showToast(v.getContext(), "Unlock All Characters & Skins -> Unlock all characters and skins in the game.", Toast.LENGTH_LONG);
    break;
case 45:
    showToast(v.getContext(), "Free In-app Purchase (Google Play Bypass) -> Bypass in-app purchase restrictions on Google Play.", Toast.LENGTH_LONG);
    break;
case 272:
    showToast(v.getContext(), "Free All Products -> Unlock all products for free.", Toast.LENGTH_LONG);
    break;
case 46:
    showToast(v.getContext(), "Unlock All Achievements -> Unlock all in-game achievements.", Toast.LENGTH_LONG);
    break;
case 372:
    showToast(v.getContext(), "Purchased Shop -> Access items from the purchased shop.", Toast.LENGTH_LONG);
    break;
case 207:
    showToast(v.getContext(), "Break The Top Run -> Break the highest run score in the game.", Toast.LENGTH_LONG);
    break;
case 126:
    showToast(v.getContext(), "Always 0 Coins -> Always have 0 coins available.", Toast.LENGTH_LONG);
    break;
case 273:
    showToast(v.getContext(), "Double Coins -> Earn double the coins during the game.", Toast.LENGTH_LONG);
    break;
case 136:
    showToast(v.getContext(), "Freeze Revive Cost -> Prevent revive cost from increasing.", Toast.LENGTH_LONG);
    break;
case 47:
    showToast(v.getContext(), "Revive With Bonus Powerups -> Revive with additional bonus power-ups.", Toast.LENGTH_LONG);
    break;
case 48:
    showToast(v.getContext(), "Unlimited Revive Time -> Get unlimited time for revives.", Toast.LENGTH_LONG);
    break;
case 113:
    showToast(v.getContext(), "Instant Leave -> Instantly leave the game without delay.", Toast.LENGTH_LONG);
    break;
case 49:
    showToast(v.getContext(), "No Keys Revive -> Revive without using keys.", Toast.LENGTH_LONG);
    break;
case 288:
    showToast(v.getContext(), "0 Key Revive -> Revive with zero keys required.", Toast.LENGTH_LONG);
    break;
case 287:
    showToast(v.getContext(), "No Delay Dismiss -> Dismiss menus and pop-ups without delay.", Toast.LENGTH_LONG);
    break;
case 199:
    showToast(v.getContext(), "No Pause -> Disable the pause feature during gameplay.", Toast.LENGTH_LONG);
    break;
case 50:
    showToast(v.getContext(), "No Pause Countdown -> Disable the pause countdown timer.", Toast.LENGTH_LONG);
    break;
case 129:
    showToast(v.getContext(), "Hide GUI -> Hide the game's graphical user interface.", Toast.LENGTH_LONG);
    break;
case 107:
    showToast(v.getContext(), "No Background -> Remove the background from the game.", Toast.LENGTH_LONG);
    break;
case 108:
    showToast(v.getContext(), "No GUI Topbar -> Hide the top bar of the user interface.", Toast.LENGTH_LONG);
    break;
case 109:
    showToast(v.getContext(), "Show GUI Hitboxes (Chaos) -> Display the hitboxes of the game UI elements.", Toast.LENGTH_LONG);
    break;
case 115:
    showToast(v.getContext(), "Show Speedometer -> Display a speedometer during gameplay.", Toast.LENGTH_LONG);
    break;
case 215:
    showToast(v.getContext(), "Change Character Name -> Change the character's name in the game.", Toast.LENGTH_LONG);
    break;
case 353:
    showToast(v.getContext(), "Change Toprun Username -> Change the username in the Toprun leaderboard.", Toast.LENGTH_LONG);
    break;
case 219:
    showToast(v.getContext(), "Change Hoverboard Name -> Change the name of the hoverboard in the game.", Toast.LENGTH_LONG);
    break;
case 293:
    showToast(v.getContext(), "Change Hoverboard Power Name -> Change the power name of the hoverboard.", Toast.LENGTH_LONG);
    break;
case 221:
    showToast(v.getContext(), "Change City Name -> Change the name of the city in the game.", Toast.LENGTH_LONG);
    break;
case 223:
    showToast(v.getContext(), "Change Mission Description Name -> Change the description name of the mission.", Toast.LENGTH_LONG);
    break;
case 225:
    showToast(v.getContext(), "Change Achievement Title Name -> Change the title of the achievement.", Toast.LENGTH_LONG);
    break;
case 227:
    showToast(v.getContext(), "Change Achievement Description Name -> Change the description of the achievement.", Toast.LENGTH_LONG);
    break;
case 229:
    showToast(v.getContext(), "Change Current Word Hunt -> Change the current word hunt in the game.", Toast.LENGTH_LONG);
    break;
case 262:
    showToast(v.getContext(), "Change Country Name -> Change the name of the country in the game.", Toast.LENGTH_LONG);
    break;
case 175:
    showToast(v.getContext(), "Disable Coins Collect Mission Target -> Disable the mission target for collecting coins.", Toast.LENGTH_LONG);
    break;
case 176:
    showToast(v.getContext(), "Disable Keys Collect Mission Target -> Disable the mission target for collecting keys.", Toast.LENGTH_LONG);
    break;
case 177:
    showToast(v.getContext(), "Disable Word Hunt Letter Collect Mission Target -> Disable the mission target for collecting word hunt letters.", Toast.LENGTH_LONG);
    break;
case 178:
    showToast(v.getContext(), "Disable Mystery Box Collect Mission Target -> Disable the mission target for collecting mystery boxes.", Toast.LENGTH_LONG);
    break;
case 179:
    showToast(v.getContext(), "Disable Jetpack Collect Mission Target -> Disable the mission target for collecting jetpacks.", Toast.LENGTH_LONG);
    break;
case 180:
    showToast(v.getContext(), "Disable Magnet Collect Mission Target -> Disable the mission target for collecting magnets.", Toast.LENGTH_LONG);
    break;
case 181:
    showToast(v.getContext(), "Disable Double Score Collect Mission Target -> Disable the mission target for collecting double score items.", Toast.LENGTH_LONG);
    break;
case 182:
    showToast(v.getContext(), "Disable Super Sneakers Collect Mission Target -> Disable the mission target for collecting super sneakers.", Toast.LENGTH_LONG);
    break;
case 183:
    showToast(v.getContext(), "Disable Pogostick Collect Mission Target -> Disable the mission target for collecting pogo sticks.", Toast.LENGTH_LONG);
    break;
case 184:
    showToast(v.getContext(), "Disable Mystery Powerup Collect Mission Target -> Disable the mission target for collecting mystery powerups.", Toast.LENGTH_LONG);
    break;
case 185:
    showToast(v.getContext(), "Disable Block Passed Collect Mission Target -> Disable the mission target for collecting passed blocks.", Toast.LENGTH_LONG);
    break;
case 186:
    showToast(v.getContext(), "Disable Jump Mission Target -> Disable the mission target for performing jumps.", Toast.LENGTH_LONG);
    break;
case 187:
    showToast(v.getContext(), "Disable Roll Mission Target -> Disable the mission target for performing rolls.", Toast.LENGTH_LONG);
    break;
case 188:
    showToast(v.getContext(), "Disable Lane Change Mission Target -> Disable the mission target for changing lanes.", Toast.LENGTH_LONG);
    break;
case 189:
    showToast(v.getContext(), "Disable Land Mission Target -> Disable the mission target for landing.", Toast.LENGTH_LONG);
    break;
case 190:
    showToast(v.getContext(), "Disable Stumble Mission Target -> Disable the mission target for stumbling.", Toast.LENGTH_LONG);
    break;
case 191:
    showToast(v.getContext(), "Disable Word Hunt Completion Mission Target -> Disable the mission target for completing the word hunt.", Toast.LENGTH_LONG);
    break;
case 192:
    showToast(v.getContext(), "Disable Revive Mission Target -> Disable the mission target for reviving.", Toast.LENGTH_LONG);
    break;
case 153:
    showToast(v.getContext(), "Disable Word Hunt Progression Notification -> Disable notifications for word hunt progression.", Toast.LENGTH_LONG);
    break;
case 154:
    showToast(v.getContext(), "Disable Word Hunt Completion Notification -> Disable notifications for word hunt completion.", Toast.LENGTH_LONG);
    break;
case 155:
    showToast(v.getContext(), "Disable Character Hunt Progression Notification -> Disable notifications for character hunt progression.", Toast.LENGTH_LONG);
    break;
case 156:
    showToast(v.getContext(), "Disable Character Hunt Completion Notification -> Disable notifications for character hunt completion.", Toast.LENGTH_LONG);
    break;
case 157:
    showToast(v.getContext(), "Disable Missions Completion Notification -> Disable notifications for missions completion.", Toast.LENGTH_LONG);
    break;
case 158:
    showToast(v.getContext(), "Disable Missions Set Notification -> Disable notifications for missions set.", Toast.LENGTH_LONG);
    break;
case 159:
    showToast(v.getContext(), "Disable Ads Meter Progression Notification -> Disable notifications for ads meter progression.", Toast.LENGTH_LONG);
    break;
case 160:
    showToast(v.getContext(), "Disable Achievement Completion Notification -> Disable notifications for achievement completion.", Toast.LENGTH_LONG);
    break;
case 76:
    showToast(v.getContext(), "Add +3 Pitch to Audio -> Increase the audio pitch by 3.", Toast.LENGTH_LONG);
    break;
case 77:
    showToast(v.getContext(), "Add +5 Pitch to Audio -> Increase the audio pitch by 5.", Toast.LENGTH_LONG);
    break;
case 78:
    showToast(v.getContext(), "I have no idea how to describe this -> Unknown audio effect.", Toast.LENGTH_LONG);
    break;
case 79:
    showToast(v.getContext(), "No Stumble Sound -> Disable the stumble sound effect.", Toast.LENGTH_LONG);
    break;
case 80:
    showToast(v.getContext(), "No Lane Change Sound -> Disable the lane change sound effect.", Toast.LENGTH_LONG);
    break;
case 81:
    showToast(v.getContext(), "No Pickup Coin Sound -> Disable the sound effect when picking up coins.", Toast.LENGTH_LONG);
    break;
case 82:
    showToast(v.getContext(), "No Powerup Sound -> Disable the sound effect when picking up powerups.", Toast.LENGTH_LONG);
    break;
case 83:
    showToast(v.getContext(), "No Headstart Sound -> Disable the headstart sound effect.", Toast.LENGTH_LONG);
    break;
case 84:
    showToast(v.getContext(), "No Score Booster Sound -> Disable the sound effect for score boosters.", Toast.LENGTH_LONG);
    break;
case 206:
    showToast(v.getContext(), "No Moving Train Sound -> Disable the sound effect of moving trains.", Toast.LENGTH_LONG);
    break;
case 85:
    showToast(v.getContext(), "No Music Filter -> Disable the music filter effect.", Toast.LENGTH_LONG);
    break;
case 364:
    showToast(v.getContext(), "Fast Mystery Box Open -> Speed up the mystery box opening process.", Toast.LENGTH_LONG);
    break;
case 270:
    showToast(v.getContext(), "Auto Complete Missions -> Automatically complete all missions.", Toast.LENGTH_LONG);
    break;
case 174:
    showToast(v.getContext(), "No Missions Ads Skip -> Skip the ads in missions.", Toast.LENGTH_LONG);
    break;
case 328:
    showToast(v.getContext(), "X Camera Spin -> Enable spin on the X-axis for the camera.", Toast.LENGTH_LONG);
    break;
case 329:
    showToast(v.getContext(), "Y Camera Spin -> Enable spin on the Y-axis for the camera.", Toast.LENGTH_LONG);
    break;
case 330:
    showToast(v.getContext(), "Z Camera Spin -> Enable spin on the Z-axis for the camera.", Toast.LENGTH_LONG);
    break;
case 326:
    showToast(v.getContext(), "2D Mode -> Switch the game to 2D mode.", Toast.LENGTH_LONG);
    break;
case 327:
    showToast(v.getContext(), "2D Mode Reverse -> Reverse the 2D mode view.", Toast.LENGTH_LONG);
    break;
case 309:
    showToast(v.getContext(), "First Person View -> Switch to the first person camera view.", Toast.LENGTH_LONG);
    break;
case 64:
    showToast(v.getContext(), "Disable Skybox -> Disable the skybox in the game.", Toast.LENGTH_LONG);
    break;
case 122:
    showToast(v.getContext(), "First Person Pogostick & Super Sneakers -> Enable first-person view for Pogostick and Super Sneakers.", Toast.LENGTH_LONG);
    break;
case 127:
    showToast(v.getContext(), "No Speedup Stripes -> Disable the speedup stripes effect.", Toast.LENGTH_LONG);
    break;
case 128:
    showToast(v.getContext(), "Freeze Speedup Stripes -> Freeze the speedup stripes effect.", Toast.LENGTH_LONG);
    break;
case 65:
    showToast(v.getContext(), "Camera Follow -> Enable camera to follow the player.", Toast.LENGTH_LONG);
    break;
case 66:
    showToast(v.getContext(), "Stop Camera -> Disable camera movement and stop it.", Toast.LENGTH_LONG);
    break;
case 67:
    showToast(v.getContext(), "View Seeds Before Run -> View the seeds before the run starts.", Toast.LENGTH_LONG);
    break;
case 231:
    showToast(v.getContext(), "No Camera Shake -> Disable camera shake effect.", Toast.LENGTH_LONG);
    break;
case 322:
    showToast(v.getContext(), "Enable Custom Position -> Enable the ability to customize the camera's position.", Toast.LENGTH_LONG);
    break;
case 311:
    showToast(v.getContext(), "Enable Custom Rotation -> Enable the ability to customize the camera's rotation.", Toast.LENGTH_LONG);
    break;
case 162:
    showToast(v.getContext(), "Enable Curved Tracks -> Enable the use of curved tracks in the game.", Toast.LENGTH_LONG);
    break;
case 360:
    showToast(v.getContext(), "Enable Auto Bend -> Automatically bend the track based on movement.", Toast.LENGTH_LONG);
    break;
case 365:
    showToast(v.getContext(), "Enable Strafing -> Enable strafing movement in the game.", Toast.LENGTH_LONG);
    break;
case 256:
    showToast(v.getContext(), "Enable Orthographic Camera -> Enable orthographic camera view.", Toast.LENGTH_LONG);
    break;
case 147:
    showToast(v.getContext(), "Enable Fog -> Enable the fog effect in the game.", Toast.LENGTH_LONG);
    break;
case 359:
    showToast(v.getContext(), "Enable Rainbow Effect -> Enable the rainbow effect of the fog.", Toast.LENGTH_LONG);
    break;
case 52:
    showToast(v.getContext(), "No Shadows -> Disable the shadow effects in the game.", Toast.LENGTH_LONG);
    break;
case 53:
    showToast(v.getContext(), "No Dizzy Stars Particles -> Disable the dizzy stars particle effect.", Toast.LENGTH_LONG);
    break;
case 54:
    showToast(v.getContext(), "No Hoverboard Crash Particles -> Disable the hoverboard crash particles.", Toast.LENGTH_LONG);
    break;
case 55:
    showToast(v.getContext(), "No Rolling Dirt Particles -> Disable the rolling dirt particles effect.", Toast.LENGTH_LONG);
    break;
case 56:
    showToast(v.getContext(), "No Bush Leaves Particles -> Disable the bush leaves particles effect.", Toast.LENGTH_LONG);
    break;
case 57:
    showToast(v.getContext(), "No Hoverboard Grind Particles -> Disable the hoverboard grind particles.", Toast.LENGTH_LONG);
    break;
case 58:
    showToast(v.getContext(), "No Jetpack Flight Particles -> Disable the jetpack flight particles.", Toast.LENGTH_LONG);
    break;
case 59:
    showToast(v.getContext(), "No Pogostick Flight Particles -> Disable the pogostick flight particles.", Toast.LENGTH_LONG);
    break;
case 60:
    showToast(v.getContext(), "No Score Boosters Particles -> Disable the score boosters particles.", Toast.LENGTH_LONG);
    break;
case 61:
    showToast(v.getContext(), "No Revive Effect -> Disable the revive effect.", Toast.LENGTH_LONG);
    break;
case 204:
    showToast(v.getContext(), "No Spray Can -> Disable the spray can effect.", Toast.LENGTH_LONG);
    break;
case 62:
    showToast(v.getContext(), "No Pickup Animation -> Disable the pickup animation effect.", Toast.LENGTH_LONG);
    break;
case 163:
    showToast(v.getContext(), "Freeze Dizzy Stars Particles -> Freeze the dizzy stars particles.", Toast.LENGTH_LONG);
    break;
case 164:
    showToast(v.getContext(), "Freeze Bush Leaves Particles -> Freeze the bush leaves particles.", Toast.LENGTH_LONG);
    break;
case 165:
    showToast(v.getContext(), "Freeze Rolling Dirt Particles -> Freeze the rolling dirt particles.", Toast.LENGTH_LONG);
    break;
case 166:
    showToast(v.getContext(), "Freeze Hoverboard Grind Particles -> Freeze the hoverboard grind particles.", Toast.LENGTH_LONG);
    break;
case 167:
    showToast(v.getContext(), "Freeze All Particles -> Freeze all particles in the game.", Toast.LENGTH_LONG);
    break;
case 210:
    showToast(v.getContext(), "Toggle Spinbot X -> Toggle the spinbot on the X-axis.", Toast.LENGTH_LONG);
    break;
case 124:
    showToast(v.getContext(), "Toggle Spinbot Y -> Toggle the spinbot on the Y-axis.", Toast.LENGTH_LONG);
    break;
case 211:
    showToast(v.getContext(), "Toggle Spinbot Z -> Toggle the spinbot on the Z-axis.", Toast.LENGTH_LONG);
    break;
case 212:
    showToast(v.getContext(), "Toggle Crazy Spinbot -> Activate a random, unpredictable spinbot behavior.", Toast.LENGTH_LONG);
    break;
case 276:
    showToast(v.getContext(), "Lane Change Spinbot -> Enable spinbot for lane changes.", Toast.LENGTH_LONG);
    break;
case 71:
    showToast(v.getContext(), "NoClip -> Enable the no-clip mode in the game.", Toast.LENGTH_LONG);
    break;
case 72:
    showToast(v.getContext(), "No Pickup -> Disable the ability to pick up items in the game.", Toast.LENGTH_LONG);
    break;
case 73:
    showToast(v.getContext(), "No Coins Pickup -> Disable the ability to pick up coins in the game.", Toast.LENGTH_LONG);
    break;
case 74:
    showToast(v.getContext(), "No Letter Pickup -> Disable the ability to pick up letters in the game.", Toast.LENGTH_LONG);
    break;
case 75:
    showToast(v.getContext(), "No Pogostick Pickup -> Disable the ability to pick up the pogostick.", Toast.LENGTH_LONG);
    break;
case 334:
    showToast(v.getContext(), "Show Swipe Counter -> Display a counter for the number of swipes made.", Toast.LENGTH_LONG);
    break;
case 357:
    showToast(v.getContext(), "Show Swipe Per Second Counter -> Display a counter for the number of swipes per second.", Toast.LENGTH_LONG);
    break;
case 358:
    showToast(v.getContext(), "Combine Counter -> Combine the swipe counters for a total count.", Toast.LENGTH_LONG);
    break;
case 333:
    showToast(v.getContext(), "Show Current Seed -> Display the current game seed in the overlay.", Toast.LENGTH_LONG);
    break;
case 338:
    showToast(v.getContext(), "Show Speedrun Timer -> Display a timer to track speedrun progress.", Toast.LENGTH_LONG);
    break;
case 355:
    showToast(v.getContext(), "Show System Time -> Display the system time in the overlay.", Toast.LENGTH_LONG);
    break;
case 253:
    showToast(v.getContext(), "Unlimited Powerup Time -> Enable unlimited powerup time.", Toast.LENGTH_LONG);
    break;
case 87:
    showToast(v.getContext(), "Hide Powerups List -> Hide the list of available powerups.", Toast.LENGTH_LONG);
    break;
case 88:
    showToast(v.getContext(), "Hide Headstart Button -> Hide the headstart button in the game.", Toast.LENGTH_LONG);
    break;
case 89:
    showToast(v.getContext(), "Hide Boosters Button -> Hide the boosters button in the game.", Toast.LENGTH_LONG);
    break;
case 90:
    showToast(v.getContext(), "No Boosters Start Run -> Disable boosters at the start of a run.", Toast.LENGTH_LONG);
    break;
case 285:
    showToast(v.getContext(), "Remove Headstart & Score Booster Glow -> Disable the glow effect for headstarts and score boosters.", Toast.LENGTH_LONG);
    break;
case 278:
    showToast(v.getContext(), "Coins Rush -> Enable the coins rush powerup in the game.", Toast.LENGTH_LONG);
    break;
case 200:
    showToast(v.getContext(), "Disable Teleportation Effect -> Disable the teleportation effect in the game.", Toast.LENGTH_LONG);
    break;
case 201:
    showToast(v.getContext(), "Disable Glider/Smooth Drift Power -> Disable the glider or smooth drift power in the game.", Toast.LENGTH_LONG);
    break;
case 202:
    showToast(v.getContext(), "Disable Lowrider Power -> Disable the lowrider power in the game.", Toast.LENGTH_LONG);
    break;
case 203:
    showToast(v.getContext(), "Disable Speedup Power -> Disable the speedup power in the game.", Toast.LENGTH_LONG);
    break;
case 91:
    showToast(v.getContext(), "Invisible Hoverboard -> Enable an invisible hoverboard.", Toast.LENGTH_LONG);
    break;
case 92:
    showToast(v.getContext(), "Invisible Hoverboard V2 -> Enable a second version of the invisible hoverboard.", Toast.LENGTH_LONG);
    break;
case 133:
    showToast(v.getContext(), "Invisible Hoverboard V3 -> Enable a third version of the invisible hoverboard.", Toast.LENGTH_LONG);
    break;
case 93:
    showToast(v.getContext(), "No Hoverboard Double Tap -> Disable the double tap action for the hoverboard.", Toast.LENGTH_LONG);
    break;
case 254:
    showToast(v.getContext(), "No Hoverboard Cooldown -> Disable the cooldown for the hoverboard.", Toast.LENGTH_LONG);
    break;
case 94:
    showToast(v.getContext(), "Invisible Super Sneakers -> Enable invisible super sneakers.", Toast.LENGTH_LONG);
    break;
case 95:
    showToast(v.getContext(), "Invisible Super Sneakers V2 -> Enable a second version of invisible super sneakers.", Toast.LENGTH_LONG);
    break;
case 283:
    showToast(v.getContext(), "Remove Super Sneakers Animations -> Disable animations for super sneakers.", Toast.LENGTH_LONG);
    break;
case 96:
    showToast(v.getContext(), "Unlimited Jetpack Time -> Enable unlimited jetpack time.", Toast.LENGTH_LONG);
    break;
case 97:
    showToast(v.getContext(), "Invisible Jetpack -> Enable an invisible jetpack.", Toast.LENGTH_LONG);
    break;
case 98:
    showToast(v.getContext(), "Invisible Jetpack V2 -> Enable a second version of the invisible jetpack.", Toast.LENGTH_LONG);
    break;
case 173:
    showToast(v.getContext(), "Remove Jetpack Coins -> Disable the collection of coins while using the jetpack.", Toast.LENGTH_LONG);
    break;
case 99:
    showToast(v.getContext(), "Invisible Pogostick -> Enable an invisible pogostick.", Toast.LENGTH_LONG);
    break;
case 100:
    showToast(v.getContext(), "Invisible Pogostick V2 -> Enable a second version of the invisible pogostick.", Toast.LENGTH_LONG);
    break;
case 131:
    showToast(v.getContext(), "Remove Pogostick Coins -> Disable the collection of coins while using the pogostick.", Toast.LENGTH_LONG);
    break;
case 101:
    showToast(v.getContext(), "Invisible Magnet -> Enable an invisible magnet.", Toast.LENGTH_LONG);
    break;
case 102:
    showToast(v.getContext(), "Invisible Magnet V2 -> Enable a second version of the invisible magnet.", Toast.LENGTH_LONG);
    break;
case 103:
    showToast(v.getContext(), "No Magnet Effect -> Disable the effect of the magnet powerup.", Toast.LENGTH_LONG);
    break;
case 193:
    showToast(v.getContext(), "Disable Magnet -> Disable the magnet powerup.", Toast.LENGTH_LONG);
    break;
case 194:
    showToast(v.getContext(), "Disable Jetpack -> Disable the jetpack powerup.", Toast.LENGTH_LONG);
    break;
case 195:
    showToast(v.getContext(), "Disable Super Sneakers -> Disable the super sneakers powerup.", Toast.LENGTH_LONG);
    break;
case 196:
    showToast(v.getContext(), "Disable Double Score -> Disable the double score powerup.", Toast.LENGTH_LONG);
    break;
case 197:
    showToast(v.getContext(), "Disable Mystery Powerup -> Disable the mystery powerup.", Toast.LENGTH_LONG);
    break;
case 198:
    showToast(v.getContext(), "Disable Pogostick -> Disable the pogostick powerup.", Toast.LENGTH_LONG);
    break;
case 104:
    showToast(v.getContext(), "Invisible Policeman -> Enable an invisible policeman.", Toast.LENGTH_LONG);
    break;
case 105:
    showToast(v.getContext(), "Freeze Policeman -> Freeze the policeman in place.", Toast.LENGTH_LONG);
    break;
case 106:
    showToast(v.getContext(), "Chase Policeman -> Enable the player to chase the policeman.", Toast.LENGTH_LONG);
    break;
case 209:
    showToast(v.getContext(), "0 Delay Reaction -> Remove the delay for the policeman's reaction.", Toast.LENGTH_LONG);
    break;
case 261:
    showToast(v.getContext(), "Play As Policeman -> Enable playing as the policeman character.", Toast.LENGTH_LONG);
    break;
case 235:
    showToast(v.getContext(), "Toggle Spinbot X -> Toggle spinbot behavior on the X-axis.", Toast.LENGTH_LONG);
    break;
case 236:
    showToast(v.getContext(), "Toggle Spinbot Y -> Toggle spinbot behavior on the Y-axis.", Toast.LENGTH_LONG);
    break;
case 237:
    showToast(v.getContext(), "Toggle Spinbot Z -> Toggle spinbot behavior on the Z-axis.", Toast.LENGTH_LONG);
    break;
case 238:
    showToast(v.getContext(), "Toggle Crazy Spinbot -> Enable an unpredictable spinbot behavior.", Toast.LENGTH_LONG);
    break;
case 232:
    showToast(v.getContext(), "Policeman Size X -> Set the policeman's size on the X-axis.", Toast.LENGTH_LONG);
    break;
case 233:
    showToast(v.getContext(), "Policeman Size Y -> Set the policeman's size on the Y-axis.", Toast.LENGTH_LONG);
    break;
case 234:
    showToast(v.getContext(), "Policeman Size Z -> Set the policeman's size on the Z-axis.", Toast.LENGTH_LONG);
    break;
case 343:
    showToast(v.getContext(), "Enable Custom Rotation -> Enable custom rotation for the character.", Toast.LENGTH_LONG);
    break;
case 344:
    showToast(v.getContext(), "X Rotation -> Set the rotation on the X-axis.", Toast.LENGTH_LONG);
    break;
case 345:
    showToast(v.getContext(), "Y Rotation -> Set the rotation on the Y-axis.", Toast.LENGTH_LONG);
    break;
case 346:
    showToast(v.getContext(), "Z Rotation -> Set the rotation on the Z-axis.", Toast.LENGTH_LONG);
    break;
case 110:
    showToast(v.getContext(), "No Jump Challenge -> Disable jumping in the game challenge.", Toast.LENGTH_LONG);
    break;
case 111:
    showToast(v.getContext(), "No Roll Challenge -> Disable rolling in the game challenge.", Toast.LENGTH_LONG);
    break;
case 112:
    showToast(v.getContext(), "One Lane Challenge -> Enable a one-lane challenge.", Toast.LENGTH_LONG);
    break;
case 172:
    showToast(v.getContext(), "One Lane Challenge V2 -> Enable a second version of the one-lane challenge.", Toast.LENGTH_LONG);
    break;
case 356:
    showToast(v.getContext(), "Game Speedup Every Seconds -> Speed up the game every few seconds.", Toast.LENGTH_LONG);
    break;
case 373:
    showToast(v.getContext(), "Game Speedup Every Coin Pickup -> Speed up the game every time a coin is picked up.", Toast.LENGTH_LONG);
    break;
case 363:
    showToast(v.getContext(), "Darkness Every 3 Seconds -> Apply darkness every 3 seconds.", Toast.LENGTH_LONG);
    break;
case 368:
    showToast(v.getContext(), "Randomizer -> Enable random game events.", Toast.LENGTH_LONG);
    break;
case 375:
    showToast(v.getContext(), "Speed Mania -> Remove the player speed limit, player get faster overtime.", Toast.LENGTH_LONG);
    break;
case 386:
    showToast(v.getContext(), "Enable Dust Color Customization -> Enable the ability to customize the player's rolling dirt.", Toast.LENGTH_LONG);    
    break;
case 388:
     showToast(v.getContext(), "Enable Rainbow Dust Effect -> Enable the rainbow effect of the rolling dust particles.", Toast.LENGTH_LONG);    
     break;
case 390:
     showToast(v.getContext(), "Enable Keyboard Input -> Enable the keyboard input movement, WASD and arrow keys can be used. An overlay indicator is enabled and disabled all side stumble.", Toast.LENGTH_LONG);    
     break;
case 392:
     showToast(v.getContext(), "Enable Sky Color Customization -> Enable the ability to customize the skybox's color.", Toast.LENGTH_LONG);    
     break;
case 394:
     showToast(v.getContext(), "Enable Rainbow Sky Effect -> Enable the rainbow effect of the skybox.", Toast.LENGTH_LONG);    
     break;
            }
        }   
    });
    linearLayout.addView(infobtn);
    linearLayout.addView(checkBox);
    return linearLayout;
}
    View RadioButton(final int featNum, String featName, final String list) {
    final List<String> lists = new LinkedList<>(Arrays.asList(list.split(",")));
    final TextView textView = new TextView(this);
    textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( ? )"));
    textView.setTextColor(Color.WHITE);
    textView.setGravity(Gravity.CENTER | Gravity.LEFT);
    textView.setTextSize(12.5f);
    textView.setTypeface(exoBold);
    LinearLayout container = new LinearLayout(this);
    container.setOrientation(LinearLayout.VERTICAL);
    container.setPadding(dp(5), dp(2), dp(5), dp(2));
    container.addView(textView);
    HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
    horizontalScrollView.setHorizontalScrollBarEnabled(false);
    LinearLayout radioRow = new LinearLayout(this);
    radioRow.setOrientation(LinearLayout.HORIZONTAL);
    radioRow.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT));
    radioRow.setPadding(dp(4), dp(2), dp(4), dp(2));
    final RadioGroup radioGroup = new RadioGroup(this);
    radioGroup.setOrientation(RadioGroup.HORIZONTAL); 
    radioGroup.setLayoutParams(new LinearLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT));
    radioGroup.setPadding(0, 0, 0, 0);
    for (int i = 0; i < lists.size(); i++) {
        final RadioButton Radioo = new RadioButton(this);
        final String finalfeatName = featName, radioName = lists.get(i);
        Radioo.setText(radioName);
        Radioo.setGravity(Gravity.CENTER | Gravity.LEFT);
        Radioo.setTextColor(Color.LTGRAY);
        Radioo.setTextSize(12.5f);
        Radioo.setPadding(dp(8), 0, dp(8), 0); 
        Radioo.setX(dp(-6));
        Radioo.setTypeface(exoBold);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP)
            Radioo.setButtonTintList(ColorStateList.valueOf(Color.parseColor("#FF5000FF")));
        Radioo.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                textView.setText(Html.fromHtml("<font color=white>➢ " + finalfeatName + "</font><br/><font color='#FF00FF'>╰╴( " + radioName + " )"));
                Preferences.changeFeatureInt(finalfeatName, featNum, radioGroup.indexOfChild(Radioo) + 1);
            }
        });
        radioGroup.addView(Radioo);
    }
    radioRow.addView(radioGroup);
    horizontalScrollView.addView(radioRow);
    container.addView(horizontalScrollView);
    int index = Preferences.loadPrefInt(featName, featNum); 
    if (index > 0 && index < lists.size()) {
        textView.setText(Html.fromHtml("<font color=white>➢ " + featName + "</font><br/><font color='#FF00FF'>╰╴( " + lists.get(index) + " )"));
        ((RadioButton) radioGroup.getChildAt(index)).setChecked(true);
    }
    return container;
}
    private void Collapse(LinearLayout linLayout, final String text) {
    LinearLayout.LayoutParams layoutParamsLL =
            new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT);
    layoutParamsLL.setMargins(dp(5), dp(2), dp(5), dp(2));
    LinearLayout collapse = new LinearLayout(this);
    collapse.setLayoutParams(layoutParamsLL);
    collapse.setVerticalGravity(Gravity.CENTER);
    collapse.setOrientation(LinearLayout.VERTICAL);
    final GradientDrawable gdMenuBody2 = new GradientDrawable();
    gdMenuBody2.setColor(Color.parseColor("#20000000"));
    gdMenuBody2.setCornerRadius(dp(10));
    gdMenuBody2.setStroke(dp(2), Color.parseColor("#FFFF00FF"));
    collapse.setBackgroundDrawable(gdMenuBody2);
    final LinearLayout collapseSub = new LinearLayout(this);
    collapseSub.setVerticalGravity(Gravity.CENTER);
    collapseSub.setPadding(dp(4), dp(4), dp(4), dp(4));
    collapseSub.setOrientation(LinearLayout.VERTICAL);
    collapseSub.setBackgroundColor(Color.TRANSPARENT);
    collapseSub.setVisibility(View.GONE);
    mCollapse = collapseSub;
    final Button textView = new Button(this);
    textView.setText("▽ " + text + " ▽");
    textView.setBackgroundColor(Color.TRANSPARENT);
    textView.setGravity(Gravity.CENTER);
    textView.setTextColor(Color.WHITE);
    textView.setTextSize(12.5f);
    textView.setSingleLine(true);
    textView.setShadowLayer(dp(12), dp(1), dp(1), Color.parseColor("#FF000000"));
    textView.setPadding(dp(0), dp(3), dp(0), dp(3));
    textView.setTypeface(exoBold);
    textView.setOnClickListener(new View.OnClickListener() {
        boolean isChecked;
        @Override
        public void onClick(View v) {
            boolean z = !this.isChecked;
            this.isChecked = z;
            if (z) {
                if (!builtCollapses.contains(collapseSub)) {
                    builtCollapses.add(collapseSub);
                    ArrayList<String> features =
                            collapseFeatureMap.get(collapseSub);
                    if (features != null && !features.isEmpty()) {
                        featureList(
                                features.toArray(new String[0]),
                                collapseSub
                        );
                    }
                }
                ObjectAnimator animation =
                        ObjectAnimator.ofFloat(collapseSub, "alpha", 0f, 1f);
                animation.setDuration(750);
                animation.start();
                collapseSub.setVisibility(View.VISIBLE);
                textView.setText("△ " + text + " △");
                gdMenuBody2.setStroke(dp(2), Color.parseColor("#FF00FFFF"));
                return;
            }
            collapseSub.setVisibility(View.GONE);
            textView.setText("▽ " + text + " ▽");
            gdMenuBody2.setStroke(dp(2), Color.parseColor("#FFFF00FF"));
        }
    });
    collapse.addView(textView);
    collapse.addView(collapseSub);
    linLayout.addView(collapse);
}
    /**
     * Returns a standalone Collapse header View for use with FeatureListAdapter.
     * When tapped, calls onToggle.run() so the adapter can expand/collapse inline.
     */
    View CollapseHeader(final String text, final boolean expanded, final Runnable onToggle) {
        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT);
        lp.setMargins(dp(5), dp(2), dp(5), dp(2));
        LinearLayout wrapper = new LinearLayout(this);
        wrapper.setLayoutParams(lp);
        wrapper.setVerticalGravity(Gravity.CENTER);
        wrapper.setOrientation(LinearLayout.VERTICAL);
        final GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.parseColor("#20000000"));
        gd.setCornerRadius(dp(10));
        gd.setStroke(dp(2), expanded
                ? Color.parseColor("#FF00FFFF")
                : Color.parseColor("#FFFF00FF"));
        wrapper.setBackgroundDrawable(gd);
        final Button header = new Button(this);
        header.setText((expanded ? "\u25b3 " : "\u25bd ") + text
                + (expanded ? " \u25b3" : " \u25bd"));
        header.setBackgroundColor(Color.TRANSPARENT);
        header.setGravity(Gravity.CENTER);
        header.setTextColor(Color.WHITE);
        header.setTextSize(12.5f);
        header.setSingleLine(true);
        header.setShadowLayer(dp(12), dp(1), dp(1), Color.parseColor("#FF000000"));
        header.setPadding(dp(0), dp(3), dp(0), dp(3));
        header.setTypeface(exoBold);
        header.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (onToggle != null) onToggle.run();
            }
        });
        wrapper.addView(header);
        return wrapper;
    }
    View Category(String text) {
        int upColor = Color.parseColor("#90FF00FF");
        int downColor = Color.parseColor("#9000FFFF");
        TextView textView = new TextView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT);
        layoutParams.setMargins(dp(4),dp(2),dp(4),dp(2));
        textView.setLayoutParams(layoutParams);
        textView.setText(text);
        textView.setGravity(Gravity.CENTER);
        textView.setShadowLayer(dp(12),dp(1),dp(1), Color.parseColor("#FF000000"));
        textView.setTextSize(15.5f);
        textView.setSingleLine(true);
        GradientDrawable gdMenuBody = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{upColor, downColor});
        gdMenuBody.setCornerRadius(dp(5));
        gdMenuBody.setStroke(dp(2), Color.parseColor("#FF5000FF"));
        textView.setBackground(gdMenuBody);
        textView.setTextColor(Color.WHITE);
        textView.setPadding(dp(7),dp(3),dp(7),dp(3));
        textView.setTypeface(exoBold);
        return textView;
    }
    View RichTextView(String text) {
        TextView textView = new TextView(this);
        textView.setText(Html.fromHtml(text));
        textView.setTextColor(TEXT_COLOR_2);
        textView.setPadding(10, 5, 10, 5);
        textView.setTypeface(exoBold);
        return textView;
    }
    View RichWebView(String text) {
        WebView wView = new WebView(this);
        wView.loadData(text, "text/html", "utf-8");
        wView.setBackgroundColor(0x00000000); 
        wView.setPadding(0, 5, 0, 5);
        wView.getSettings().setAppCacheEnabled(false);
        return wView;
    }
    View addButton(final int featNum, final String featName) {
    final LinearLayout rowContainer = new LinearLayout(this);
    rowContainer.setOrientation(LinearLayout.VERTICAL);
    
    final Button button = new Button(this);
    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
    layoutParams.setMargins(7, 5, 7, 5);
    button.setLayoutParams(layoutParams);
    button.setTextColor(Color.WHITE);
    button.setAllCaps(false);
    button.setText(Html.fromHtml(featName));
    GradientDrawable background = new GradientDrawable();
    background.setShape(GradientDrawable.RECTANGLE);
    background.setColor(Color.TRANSPARENT);
    background.setStroke(dp(2), Color.parseColor("#FF5000FF"));
    background.setCornerRadius(dp(10));
    button.setBackground(background);
    
    button.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            removeSeekBarsIfExists(rowContainer);
            
            final SeekBar sb = new SeekBar(getContext);
            LinearLayout.LayoutParams seekBarParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            seekBarParams.setMargins(0, 10, 0, 0);
            sb.setLayoutParams(seekBarParams);
            sb.setMax(100);
            rowContainer.addView(sb);
            
            final TextView progressText = new TextView(getContext);
            LinearLayout.LayoutParams progressTextParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            progressTextParams.setMargins(0, 5, 0, 0);
            progressText.setLayoutParams(progressTextParams);
            progressText.setTextColor(Color.WHITE);
            progressText.setText("0:00");
            rowContainer.addView(progressText);
            
            final SeekBar ssb = new SeekBar(getContext);
            LinearLayout.LayoutParams speedSeekBarParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            speedSeekBarParams.setMargins(0, 10, 0, 0);
            ssb.setLayoutParams(speedSeekBarParams);
            ssb.setMax(4);
            rowContainer.addView(ssb);
            
            final TextView sl = new TextView(getContext);
            LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            labelParams.setMargins(0, 5, 0, 0);
            sl.setLayoutParams(labelParams);
            sl.setTextColor(Color.WHITE);
            sl.setText("Speed: 1x");
            rowContainer.addView(sl);
            
            playMusic(featNum, featName, progressText, sb, ssb, sl);
        }
    });
    rowContainer.addView(button);
    return rowContainer;
}
private void playMusic(final int featNum, final String featName, final TextView progressText, final SeekBar seekBar, final SeekBar speedSeekBar, final TextView speedLabel) {
    if (mediaPlayer != null) {
        mediaPlayer.stop();
        mediaPlayer.release();
        mediaPlayer = null;
    }
    mediaPlayer = new MediaPlayer();
    try {
        String fileName = getFileNameForFeatNum(featNum);
        AssetFileDescriptor afd = getAssets().openFd("annette/Sounds/" + fileName);    
        mediaPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
        afd.close();
        mediaPlayer.prepare();
    } catch (Exception e) {
        e.printStackTrace();
    }
    mediaPlayer.setVolume(1, 1);
    mediaPlayer.seekTo(0);
    mediaPlayer.start();
    seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
        int progressChanged = 0;
        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (fromUser && mediaPlayer != null) {
                int duration = mediaPlayer.getDuration();
                progressChanged = progress * duration / 100;
                mediaPlayer.seekTo(progressChanged);
            }
        }
        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        }
        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
        }
    });
    speedSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            float speedMultiplier = 1.0f;
            switch (progress) {
                case 0:
                    speedMultiplier = 1.0f;
                    speedLabel.setText("Speed: 1x");
                    break;
                case 1:
                    speedMultiplier = 1.2f;
                    speedLabel.setText("Speed: 1.2x");
                    break;
                case 2:
                    speedMultiplier = 1.3f;
                    speedLabel.setText("Speed: 1.3x");
                    break;
                case 3:
                    speedMultiplier = 1.5f;
                    speedLabel.setText("Speed: 1.5x");
                    break;
                case 4:
                    speedMultiplier = 2.0f;
                    speedLabel.setText("Speed: 2x");
                    break;
                default:
                    speedMultiplier = 1.0f;
                    speedLabel.setText("Speed: 1x");
                    break;
            }
            if (mediaPlayer != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                try {
                    mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(speedMultiplier));
                } catch (Exception e) {}
            }
        }
        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {}
        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {}
    });
    final Handler handler = new Handler();
    handler.postDelayed(new Runnable() {
        @Override
        public void run() {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                int currentPosition = mediaPlayer.getCurrentPosition();
                int totalDuration = mediaPlayer.getDuration();
                seekBar.setProgress((currentPosition * 100) / totalDuration);
                int minutes = (currentPosition / 1000) / 60;
                int seconds = (currentPosition / 1000) % 60;
                progressText.setText(String.format("%d:%02d", minutes, seconds));
            }
            handler.postDelayed(this, 250);
        }
    }, 1);
    Preferences.changeFeatureInt(featName, featNum, 0);
}
private void removeSeekBarsIfExists(LinearLayout container) {
    if (container == null) {
        return;
    }
    for (int i = container.getChildCount() - 1; i >= 0; i--) {
        View child = container.getChildAt(i);
        if (child instanceof SeekBar || child instanceof TextView) {
            if (!(child instanceof Button)) {
                container.removeView(child);
            }
        }
    }
}
private String getFileNameForFeatNum(int featNum) {
    switch (featNum) {
        case -1000:
            return "Coin.mp3";
        case -1001:
            return "Death.mp3";
        case -1002:
            return "GuardGameStart.mp3";
        case -1003:
            return "GuardProximityLoop.mp3";
        case -1004:
            return "MissionReward.mp3";
        case -1005:
            return "MysteryBoxOpen.mp3";
        case -1006:
            return "PowerDown.mp3";
        case -1007:
            return "PowerUp.mp3";
        case -1008:
            return "Revive.mp3";
        case -1009:
            return "SlideInLetters.mp3";
        case -1010:
            return "Stumble.mp3";
        case -1011:
            return "StumbleBush.mp3";
        case -1012:
            return "StumbleSide.mp3";
        case -1013:
            return "Music1.mp3";
        case -1014:
            return "Music2.mp3";
        case -1015:
            return "Music3.mp3";
        case -1016:
            return "Music4.mp3";
        case -1017:
            return "Music5.mp3";
        default:
            return "";
    }
}
    public int onStartCommand(Intent intent, int i, int i2) {
        return Service.START_NOT_STICKY;
    }
    private boolean isViewCollapsed() {
        return rootFrame == null || mCollapsed.getVisibility() == View.VISIBLE;
    }
    private int convertDipToPixels(int i) {
        return (int) ((((float) i) * getResources().getDisplayMetrics().density) + 0.5f);
    }
    private int dp(int i) {
        return (int) TypedValue.applyDimension(1, (float) i, getResources().getDisplayMetrics());
    }
    private boolean isNotInGame() {
        RunningAppProcessInfo runningAppProcessInfo = new RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance != 100;
    }
    public void onDestroy() {
        super.onDestroy();
        if (rootFrame != null) {
            mWindowManager.removeView(rootFrame);
        }
        if (floatingTextOverlay != null) {
        floatingTextOverlay.hide();
    }
        if (glView != null) {
        glView.stopPlayback();
        wm.removeView(glView);
        glView = null;
    }
        if (mExpanded != null && mExpanded.getBackground() instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) mExpanded.getBackground();
            Drawable meshDrawable = layerDrawable.getDrawable(1);
            if (meshDrawable instanceof AnimatedMeshDrawable) {
                ((AnimatedMeshDrawable) meshDrawable).stopAnimation();
            }
        }
    }
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        stopSelf();
    }
    private void Thread() {
        if (rootFrame == null) {
            return;
        }
        if (isNotInGame()) {
            rootFrame.setVisibility(View.INVISIBLE);
        } else {
            rootFrame.setVisibility(View.VISIBLE);
        }
    }
    private class EditTextString {
        private String text;
        public void setString(String s) {
            text = s;
        }
        public String getString() {
            return text;
        }
    }
    private class EditTextNum {
        private float val;
        public void setNum(float i) {
            val = i;
        }
        public float getNum() {
            return val;
        }
    }
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
    private class AnimatedMeshDrawable extends Drawable {
    private final Paint paint;
    private int width;
    private int height;
    private final float lineWidth = 0.5f;
    private float animationOffset = 0f;
    private Path roundedRectPath;
    private static final int DOT_COUNT = 36;
    private static final float MAX_DISTANCE = 150f;
    private static final float MAX_DISTANCE_SQ = MAX_DISTANCE * MAX_DISTANCE;
    private static final float DOT_RADIUS = 2f;
    private static final int MAX_ALPHA = 60;
    private static final float DOT_SPEED = 60f;
    private static final float ANIMATION_SPEED = 30f;
    private final List<Dot> dots = new ArrayList<>(DOT_COUNT);
    private final Choreographer choreographer = Choreographer.getInstance();
    private boolean running = false;
    private boolean started = false;
    private boolean dotsInitialized = false;
    private long lastFrameTimeNanos = 0;
    // 30fps throttle: skip every other Choreographer frame (display runs at 60fps)
    private boolean skipFrame = false;
    private final Choreographer.FrameCallback frameCallback =
            new Choreographer.FrameCallback() {
                @Override
                public void doFrame(long frameTimeNanos) {
                    if (!running || !started) return;
                    // Throttle to ~30fps by skipping every other frame
                    skipFrame = !skipFrame;
                    if (skipFrame) {
                        choreographer.postFrameCallback(this);
                        return;
                    }
                    if (lastFrameTimeNanos == 0) {
                        lastFrameTimeNanos = frameTimeNanos;
                        choreographer.postFrameCallback(this);
                        return;
                    }
                    float deltaSeconds =
                            (frameTimeNanos - lastFrameTimeNanos) / 1_000_000_000f;
                    lastFrameTimeNanos = frameTimeNanos;
                    animationOffset += ANIMATION_SPEED * deltaSeconds;
                    updateDots(deltaSeconds);
                    invalidateSelf();
                    choreographer.postFrameCallback(this);
                }
            };
    private class Dot {
        float x, y;
        float vx, vy;
    }
    public AnimatedMeshDrawable() {
        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(Color.parseColor("#1AFFFFFF"));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(lineWidth);
        for (int i = 0; i < DOT_COUNT; i++) {
            Dot dot = new Dot();
            dot.x = 0f;
            dot.y = 0f;
            float angle = (float) (Math.random() * Math.PI * 2.0);
            dot.vx = (float) Math.cos(angle);
            dot.vy = (float) Math.sin(angle);
            dots.add(dot);
        }
    }
    /** Called when menu becomes visible — starts the Choreographer loop. */
    public void startAnimation() {
        if (running) return;
        running = true;
        skipFrame = false;
        if (started) {
            lastFrameTimeNanos = 0;
            choreographer.postFrameCallback(frameCallback);
        } else {
            startIfReady();
        }
    }
    private void startIfReady() {
        if (!started && width > 0 && height > 0) {
            started = true;
            running = true;
            lastFrameTimeNanos = 0;
            choreographer.postFrameCallback(frameCallback);
        }
    }
    private void initializeDotsIfNeeded() {
        if (dotsInitialized || width <= 0 || height <= 0) return;
        for (int i = 0; i < DOT_COUNT; i++) {
            Dot d = dots.get(i);
            d.x = (float) (Math.random() * width);
            d.y = (float) (Math.random() * height);
        }
        dotsInitialized = true;
    }
    private void updateDots(float deltaSeconds) {
        float move = DOT_SPEED * deltaSeconds;
        for (int i = 0; i < DOT_COUNT; i++) {
            Dot d = dots.get(i);
            d.x += d.vx * move;
            d.y += d.vy * move;
            if (d.x <= 0f) {
                d.x = 0f;
                d.vx = -d.vx;
            } else if (d.x >= width) {
                d.x = width;
                d.vx = -d.vx;
            }
            if (d.y <= 0f) {
                d.y = 0f;
                d.vy = -d.vy;
            } else if (d.y >= height) {
                d.y = height;
                d.vy = -d.vy;
            }
        }
    }
    @Override
    public void draw(Canvas canvas) {
        int bw = getBounds().width();
        int bh = getBounds().height();
        if (bw != width || bh != height) {
            width = bw;
            height = bh;
            rebuildClipPath();
        }
        startIfReady();
        initializeDotsIfNeeded();
        if (roundedRectPath == null) return;
        canvas.save();
        canvas.clipPath(roundedRectPath);
        paint.setAlpha(MAX_ALPHA);
        for (int i = 0; i < DOT_COUNT; i++) {
            Dot d = dots.get(i);
            canvas.drawCircle(d.x, d.y, DOT_RADIUS, paint);
        }
        for (int i = 0; i < DOT_COUNT; i++) {
            Dot d1 = dots.get(i);
            for (int j = i + 1; j < DOT_COUNT; j++) {
                Dot d2 = dots.get(j);
                float dx = d1.x - d2.x;
                float dy = d1.y - d2.y;
                float distSq = dx * dx + dy * dy;
                if (distSq < MAX_DISTANCE_SQ) {
                    float alphaFactor = 1f - (distSq / MAX_DISTANCE_SQ);
                    paint.setAlpha((int) (alphaFactor * MAX_ALPHA));
                    canvas.drawLine(d1.x, d1.y, d2.x, d2.y, paint);
                }
            }
        }
        canvas.restore();
    }
    private void rebuildClipPath() {
        if (roundedRectPath == null) {
            roundedRectPath = new Path();
        } else {
            roundedRectPath.reset();
        }
        float[] radii = {
                MENU_CORNER, MENU_CORNER,
                MENU_CORNER, MENU_CORNER,
                MENU_CORNER, MENU_CORNER,
                MENU_CORNER, MENU_CORNER
        };
        roundedRectPath.addRoundRect(
                0f, 0f, (float) width, (float) height,
                radii,
                Path.Direction.CW
        );
    }
    @Override
    public void setAlpha(int alpha) {
        paint.setAlpha(alpha);
    }
    @Override
    public void setColorFilter(ColorFilter colorFilter) {
        paint.setColorFilter(colorFilter);
    }
    @Override
    public int getOpacity() {
        return PixelFormat.TRANSLUCENT;
    }
    /** Called when menu is hidden — stops the Choreographer loop. Zero CPU when collapsed. */
    public void stopAnimation() {
        running = false;
        started = false;
        lastFrameTimeNanos = 0;
        choreographer.removeFrameCallback(frameCallback);
    }
}
    View ColorPicker(final int featNum, final String featName, final int alpha, final int red, final int green, final int blue) {
    final Context context = this;
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT);
        layoutParams.setMargins(20, 10, 20, 10);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(10, 8, 8, 8);
        GradientDrawable gdLayout = new GradientDrawable();
        gdLayout.setColor(Color.argb(0, 0, 0, 0));
        gdLayout.setCornerRadii(new float[]{60, 60, 0, 0, 60, 60, 0, 0});
        gdLayout.setStroke(4, Color.WHITE, 5, 5);
        linearLayout.setBackground(gdLayout);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(WRAP_CONTENT, WRAP_CONTENT);
        lp.weight = 1.0f;
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setLayoutParams(lp);
        linearLayout4.setGravity(8388611);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(this);
        textView.setTextColor(Color.WHITE);
        textView.setText(featName);
        textView.setTextSize(14.0F);
        textView.setGravity(3);
        textView.setPadding(20, 0, 10, 0);
        textView.setTypeface(exoBold);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(20, 5, 0, 5);
        linearLayout3.setGravity(16);
        final int[] initialProgress = new int[]{alpha, red, green, blue};
        final View colorView = new View(this);
        colorView.setLayoutParams(new LinearLayout.LayoutParams(dp(20), dp(20)));
        colorView.setBackgroundColor(Color.argb(alpha, red, green, blue));
        final TextView colorTextView = new TextView(this);
        colorTextView.setText(("#" + String.format("%02x", new Object[]{new Integer(alpha)}) + String.format("%02x", new Object[]{new Integer(red)}) + String.format("%02x", new Object[]{new Integer(green)}) + String.format("%02x", new Object[]{new Integer(blue)})).toUpperCase());
        colorTextView.setTextColor(Color.WHITE);
        colorTextView.setTextSize(14.0F);
        colorTextView.setGravity(3);
        colorTextView.setPadding(5, 0, 0, 0);
        colorTextView.setTypeface(exoBold);
        final Button button = new Button(this);
        button.setText("Pick");
        button.setTypeface(exoBold);
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.BLACK);
        gd.setCornerRadii(new float[]{60, 60, 0, 0, 60, 60, 0, 0});
        gd.setStroke(3, Color.WHITE, 0, 0);
        button.setBackground(gd);
        button.setTextColor(Color.WHITE);
        button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    final AlertDialog alert = new AlertDialog.Builder(getApplicationContext(), 2).create();
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                        Objects.requireNonNull(alert.getWindow()).setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
                    }
                    alert.setOnCancelListener(new DialogInterface.OnCancelListener() {
                            public void onCancel(DialogInterface dialog) {
                                InputMethodManager imm = (InputMethodManager) getSystemService(getApplicationContext().INPUT_METHOD_SERVICE);
                                imm.toggleSoftInput(InputMethodManager.HIDE_IMPLICIT_ONLY, 0);
                            }
                        });
                    LinearLayout linearLayout1 = new LinearLayout(getApplicationContext());
                    linearLayout1.setPadding(5, 5, 5, 5);
                    linearLayout1.setOrientation(LinearLayout.VERTICAL);
                    GradientDrawable gdLayout2 = new GradientDrawable();
                    gdLayout2.setColor(Color.BLACK);
                    gdLayout2.setStroke(3, Color.WHITE);
                    linearLayout1.setBackground(gdLayout2);
                    final TextView titleText = new TextView(getApplicationContext());
                    titleText.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append("<u>").append(featName).toString()).append("</u>").toString()));        
                    titleText.setGravity(Gravity.CENTER);
                    titleText.setTextColor(Color.WHITE);
                    titleText.setTextSize(22f);
                    titleText.setTypeface(exoBold);
                    LinearLayout previewLayout = new LinearLayout(getApplicationContext());
                    previewLayout.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT));
                    previewLayout.setGravity(Gravity.CENTER_VERTICAL);
                    previewLayout.setPadding(15, 10, 15, 10);
                    previewLayout.setOrientation(0);
                    final View colorview2 = new View(getApplicationContext());
                    colorview2.setLayoutParams(new LinearLayout.LayoutParams(dp(20),dp(20)));
                    colorview2.setBackgroundColor(Color.argb(initialProgress[0], initialProgress[1], initialProgress[2], initialProgress[3]));
                    final TextView colorTextView2 = new TextView(getApplicationContext());
                    colorTextView2.setText(("#" + String.format("%02x", new Object[]{new Integer(initialProgress[0])}) + String.format("%02x", new Object[]{new Integer(initialProgress[1])}) + String.format("%02x", new Object[]{new Integer(initialProgress[2])}) + String.format("%02x", new Object[]{new Integer(initialProgress[3])})).toUpperCase());
                    colorTextView2.setTextColor(Color.WHITE);
                    colorTextView2.setPadding(5, 0, 0, 0);
                    colorTextView2.setTextSize(20f);
                    colorTextView2.setTypeface(exoBold);
                    LinearLayout seekLayout = new LinearLayout(getApplicationContext());
                    seekLayout.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT));
                    seekLayout.setPadding(10,0,0,0);
                    seekLayout.setOrientation(1);
                    final String[] strArr = new String[]{"Transparency", "Red", "Green", "Blue"};
                    final SeekBar[] seekBarArr = new SeekBar[4];
                    int[] iArr = new int[]{Color.WHITE, Color.RED, Color.GREEN, Color.BLUE};
                    for (int i = 0; i < 4; i++) {
                        LinearLayout linearLayout3 = new LinearLayout(getApplicationContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.setGravity(17);
                        final TextView textView3 = new TextView(getApplicationContext());
                        textView3.setText(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(strArr[i]).append(" (").toString()).append(initialProgress[i]).toString()).append(") ").toString());
                        textView3.setTextColor(iArr[i]);
                        textView3.setGravity(8388611);
                        textView3.setPadding(10, 0, 0, 0);
                        textView3.setTypeface(exoBold);
                        SeekBar seekBar = new SeekBar(getApplicationContext());
                        seekBar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                        seekBar.setMax(255);
                        seekBar.setProgress(initialProgress[i]);
                        seekBar.getProgressDrawable().setColorFilter(new PorterDuffColorFilter(iArr[i], PorterDuff.Mode.MULTIPLY));
                        seekBar.getThumb().setColorFilter(iArr[i], PorterDuff.Mode.SRC_IN);
                        final int xg = i;
                        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
                                @Override
                                public void onProgressChanged(SeekBar p1, int p2, boolean p3) {
                                    int alpha = seekBarArr[0].getProgress();
                                    int red = seekBarArr[1].getProgress();
                                    int green = seekBarArr[2].getProgress();
                                    int blue = seekBarArr[3].getProgress();
                                    int bg = Color.argb(alpha, red, green, blue);
                                    colorview2.setBackgroundColor(bg);
                                    colorTextView2.setText(("#" + String.format("%02x", new Object[]{new Integer(alpha)}) + String.format("%02x", new Object[]{new Integer(red)}) + String.format("%02x", new Object[]{new Integer(green)}) + String.format("%02x", new Object[]{new Integer(blue)})).toUpperCase());
                                    textView3.setText(strArr[xg] + " (" + p2 + ") ");
                                }
                                @Override
                                public void onStartTrackingTouch(SeekBar p1) {
                                }
                                @Override
                                public void onStopTrackingTouch(SeekBar p1) {
                                }
                            });
                        linearLayout3.addView(textView3);
                        linearLayout3.addView(seekBar);
                        seekLayout.addView(linearLayout3);
                        seekBarArr[i] = seekBar;
                    }
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT);
                    layoutParams2.setMargins(20, 10, 20, 15);
                    Button btndialog = new Button(getApplicationContext());
                    btndialog.setLayoutParams(layoutParams2);
                    GradientDrawable gdBtnDialog = new GradientDrawable();
                    gdBtnDialog.setColor(Color.argb(40, 0, 0, 0));
                    gdBtnDialog.setCornerRadii(new float[]{60, 60, 0, 0, 60, 60, 0, 0});
                    gdBtnDialog.setStroke(3, Color.WHITE, 0, 0);
                    btndialog.setBackground(gdBtnDialog);
                    btndialog.setTextColor(Color.WHITE);
                    btndialog.setPadding(15,10,15,10);
                    btndialog.setTypeface(exoBold);
                    btndialog.setText("SET VALUE");
                    btndialog.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                int intAlpha = seekBarArr[0].getProgress();
                                int intRed = seekBarArr[1].getProgress();
                                int intGreen = seekBarArr[2].getProgress();
                                int intBlue = seekBarArr[3].getProgress();
                                for (int i = 0; i < 4; i++) {
                                    initialProgress[i] = seekBarArr[i].getProgress();
                                }
                                int bg = Color.argb(intAlpha, intRed, intGreen, intBlue);
                                colorView.setBackgroundColor(bg);
                                colorTextView.setText(("#" + String.format("%02x", new Object[]{new Integer(intAlpha)}) + String.format("%02x", new Object[]{new Integer(intRed)}) + String.format("%02x", new Object[]{new Integer(intGreen)}) + String.format("%02x", new Object[]{new Integer(intBlue)})).toUpperCase());
                                updateColorVariable(featNum, bg);
                                alert.dismiss();
                            }
                        });
                    linearLayout1.addView(titleText);
                    linearLayout1.addView(previewLayout);
                    previewLayout.addView(colorview2);
                    previewLayout.addView(colorTextView2);
                    linearLayout1.addView(seekLayout);
                    linearLayout1.addView(btndialog);
                    alert.setView(linearLayout1);
                    alert.show();
                }
            });
        linearLayout.addView(linearLayout4);
        linearLayout4.addView(linearLayout2);
        linearLayout2.addView(textView);
        linearLayout2.addView(linearLayout3);
        linearLayout3.addView(colorView);
        linearLayout3.addView(colorTextView);
        linearLayout.addView(button);
        return linearLayout;
    }
    private void updateColorVariable(int featNum, int color) {
        switch (featNum) {
            case -2000: 
                MENU_BG_COLOR = color;
                updateMenuBackground();
                break;
            case -2001: 
                MENU_FEATURE_BG_COLOR = color;
                updateMenuFeatureBackground();
                break;
        }
    }
    private void updateMenuBackground() {
        if (mExpanded != null && mExpanded.getBackground() instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) mExpanded.getBackground();
            Drawable backgroundDrawable = layerDrawable.getDrawable(0);
            if (backgroundDrawable instanceof GradientDrawable) {
                ((GradientDrawable) backgroundDrawable).setColor(MENU_BG_COLOR);
            }
        }
    }
    private void updateMenuFeatureBackground() {
        if (menuContent != null) {
            menuContent.setBackgroundColor(MENU_FEATURE_BG_COLOR);
        }
        if (patchesListView != null) {
            patchesListView.setBackgroundColor(MENU_FEATURE_BG_COLOR);
        }
    }    
}