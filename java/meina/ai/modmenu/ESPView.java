package meina.ai.modmenu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff;
import android.graphics.PorterDuff.Mode;
import android.os.Process;
import android.util.Log;
import android.view.View;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import android.graphics.Typeface;
import meina.ai.modmenu.FloatingModMenuService;

public class ESPView extends View implements Runnable {
        Paint mStrokePaint;
        Paint mFilledPaint;
        Paint mTextPaint;
        Thread mThread;
        int FPS = 60;
        long sleepTime;
        Date time;
        SimpleDateFormat formatter;
        Typeface exoSemiBold;
        public static boolean TEXT_OUTLINE = false;
        public static float TEXT_OUTLINE_WIDTH = 3.0f;
        public static int TEXT_OUTLINE_COLOR = Color.BLACK; 
        public static boolean TEXT_RAINBOW = false;
        private float rainbowHue = 0f;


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

            sleepTime = 1000 / FPS;
            mThread = new Thread(this);
            mThread.start();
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
        public void run() {
                android.os.Process.setThreadPriority(android.os.Process.THREAD_PRIORITY_BACKGROUND);
                while (mThread.isAlive() && !mThread.isInterrupted()) {
                        try {
                                long t1 = System.currentTimeMillis();
                                postInvalidate();
                                long td = System.currentTimeMillis() - t1;
                                Thread.sleep(Math.max(Math.min(0, sleepTime - td), sleepTime));
                            } catch (InterruptedException it) {
                                Log.e("OverlayThread", it.getMessage());
                            }
                    }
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

            // Use slider opacity instead of base alpha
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

                finalColor = Color.HSVToColor(
                        opacity,
                        new float[]{rainbowHue, 1f, 1f}
                );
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
