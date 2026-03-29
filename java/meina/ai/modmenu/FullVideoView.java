package meina.ai.modmenu;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Matrix;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import java.io.IOException;

public class FullVideoView extends TextureView implements TextureView.SurfaceTextureListener {

    private MediaPlayer player;
    private String assetFile;
    private boolean prepared = false;
    private OnVideoFinishedListener finishListener;

    public FullVideoView(Context context) {
        super(context);
        init();
    }

    public FullVideoView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    
    public void start() {
    // Force replay if already prepared
    if (player != null) {
        try {
            player.seekTo(0);
            player.start();
        } catch (Exception ignored) {}
    }
}

    private void init() {
    setSurfaceTextureListener(this);
    setClickable(false);
    setFocusable(false);
    setFocusableInTouchMode(false);
    setKeepScreenOn(true);

    // This makes touches pass through to views behind
    setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
}

    public void setVideoAsset(String assetFile) {
        this.assetFile = assetFile;
    }

    public void setOnVideoFinishedListener(OnVideoFinishedListener listener) {
        this.finishListener = listener;
    }

    @Override
    public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture surface, int width, int height) {
        startPlayback(new Surface(surface));
    }

    private void startPlayback(Surface surface) {
        try {
            player = new MediaPlayer();
            AssetFileDescriptor afd = getContext().getAssets().openFd(assetFile);
            player.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
            afd.close();
            player.setSurface(surface);
            player.setLooping(false);
            player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    prepared = true;
                    adjustAspectRatio(mp.getVideoWidth(), mp.getVideoHeight());
                    mp.start();
                }
            });
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    if (finishListener != null) finishListener.onVideoFinished();
                }
            });
            player.prepareAsync();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void adjustAspectRatio(int videoWidth, int videoHeight) {
    int viewWidth = getWidth();
    int viewHeight = getHeight();

    if (viewWidth == 0 || viewHeight == 0 || videoWidth == 0 || videoHeight == 0)
        return;

    float viewRatio = (float) viewWidth / viewHeight;
    float videoRatio = (float) videoWidth / videoHeight;

    float scaleX = 1.0f;
    float scaleY = 1.0f;

    // Center-crop like Unity splash screen
    if (videoRatio > viewRatio) {
        // Video is wider → scale up X
        scaleX = videoRatio / viewRatio;
    } else {
        // Video is taller → scale up Y
        scaleY = viewRatio / videoRatio;
    }

    Matrix matrix = new Matrix();
    matrix.setScale(scaleX, scaleY, viewWidth / 2f, viewHeight / 2f);
    setTransform(matrix);
    postInvalidate();
}

    @Override
    public boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture surface) {
        if (player != null) {
            player.release();
            player = null;
        }
        return true;
    }

    @Override
    public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture surface, int width, int height) {}

    @Override
    public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture surface) {}

    public interface OnVideoFinishedListener {
        void onVideoFinished();
    }
}