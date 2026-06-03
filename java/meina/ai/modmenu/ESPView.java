package meina.ai.modmenu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff;
import android.graphics.PorterDuff.Mode;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import android.graphics.Typeface;

/**
 * ESPView — overlay canvas for JNI-drawn ESP.
 *
 * OPTIMIZED: Replaced background Thread + postInvalidate() with
 * Choreographer.postFrameCallback(). This eliminates the background thread,
 * synchronizes redraws to VSYNC (no wasted frames, no tearing), and removes
 * the inter-thread wakeup overhead of postInvalidate().
 *
 * Also fixed: rainbow HSV float[] is cached instead of allocated per-draw.
 */
public class ESPView extends View {

    Paint mStrokePaint;
    Paint mFilledPaint;
    Paint mTextPaint;

    Date time;
    SimpleDateFormat formatter;
    Typeface exoSemiBold;

    public static boolean TEXT_OUTLINE = false;
    public static float TEXT_OUTLINE_WIDTH = 3.0f;
    public static int TEXT_OUTLINE_COLOR = Color.BLACK;
    public static boolean TEXT_RAINBOW = false;

    private float rainbowHue = 0f;

    // Cached to avoid per-draw allocation in DrawText rainbow path
    private final float[] hsvBuf = new float[]{0f, 1f, 1f};

    // ── Choreographer-based render loop ──────────────────────────────────────
    private final Choreographer choreographer = Choreographer.getInstance();
    private boolean running = false;

    private final Choreographer.FrameCallback frameCallback =
            new Choreographer.FrameCallback() {
        @Override
        public void doFrame(long frameTimeNanos) {
            if (!running) return;
            // Already on main thread — direct invalidate, zero cross-thread overhead
            invalidate();
            choreographer.postFrameCallback(this);
        }
    };

    public void startRendering() {
        if (running) return;
        running = true;
        choreographer.postFrameCallback(frameCallback);
    }

    public void stopRendering() {
        running = false;
        choreographer.removeFrameCallback(frameCallback);
    }
    // ─────────────────────────────────────────────────────────────────────────

    public ESPView(Context context) {
        super(context, null, 0);

        InitializePaints();

        exoSemiBold = Typeface.createFromAsset(
                context.getAssets(),
                "annette/Fonts/Exo2-SemiBold.otf"
        );
        mTextPaint.setTypeface(exoSemiBold);

        setFocusableInTouchMode(false);
        setBackgroundColor(Color.TRANSPARENT);

        time = new Date();
        formatter = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());

        // Start VSYNC-synchronized rendering
        startRendering();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (canvas != null && getVisibility() == VISIBLE) {
            ClearCanvas(canvas);
            time.setTime(System.currentTimeMillis());
            FloatingModMenuService.DrawOn(this, canvas);
        }
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        startRendering();
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopRendering();
    }

    public void InitializePaints() {
        mStrokePaint = new Paint();
        mStrokePaint.setStyle(Paint.Style.STROKE);
        mStrokePaint.setAntiAlias(true);
        mStrokePaint.setColor(Color.rgb(0, 0, 0));

        mFilledPaint = new Paint();
        mFilledPaint.setStyle(Paint.Style.FILL);
        mFilledPaint.setAntiAlias(true);
        mFilledPaint.setColor(Color.rgb(0, 0, 0));

        mTextPaint = new Paint();
        mTextPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        mTextPaint.setAntiAlias(true);
        mTextPaint.setColor(Color.rgb(0, 0, 0));
        mTextPaint.setTextAlign(Paint.Align.CENTER);
        mTextPaint.setStrokeWidth(1.1f);
    }

    public void ClearCanvas(Canvas cvs) {
        cvs.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);
    }

    public void DrawText(Canvas cvs,
                 int a, int r, int g, int b,
                 String txt,
                 float posX, float posY,
                 float size, int align,
                 boolean outline,
                 boolean rainbow,
                 int opacity,
                 float rainbowSpeed) {

        mTextPaint.setTextSize(size);
        mTextPaint.setAlpha(opacity);

        if (align == 0)
            mTextPaint.setTextAlign(Paint.Align.LEFT);
        else if (align == 2)
            mTextPaint.setTextAlign(Paint.Align.RIGHT);
        else
            mTextPaint.setTextAlign(Paint.Align.CENTER);

        int finalColor;

        if (rainbow) {
            rainbowHue += rainbowSpeed;
            if (rainbowHue > 360f) rainbowHue = 0f;
            // Use cached hsvBuf — no allocation per frame
            hsvBuf[0] = rainbowHue;
            finalColor = Color.HSVToColor(opacity, hsvBuf);
        } else {
            finalColor = Color.rgb(r, g, b);
        }

        if (outline) {
            mTextPaint.setStyle(Paint.Style.STROKE);
            mTextPaint.setStrokeWidth(Math.max(1f, size / 6f));
            mTextPaint.setColor(Color.BLACK);
            mTextPaint.setAlpha(opacity);
            cvs.drawText(txt, posX, posY, mTextPaint);
            mTextPaint.setStyle(Paint.Style.FILL);
        } else {
            mTextPaint.setStyle(Paint.Style.FILL);
        }

        mTextPaint.setColor(finalColor);
        cvs.drawText(txt, posX, posY, mTextPaint);
    }
}
