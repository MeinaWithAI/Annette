package meina.ai.modmenu;

import android.content.*;
import android.graphics.*;
import android.view.*;

public class ColorPickerView extends View {

    public interface OnColorChangedListener {
        void onColorChanged(int color);
    }

    private Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Bitmap wheelBitmap;
    private int radius;
    private OnColorChangedListener listener;

    public ColorPickerView(Context ctx) {
        super(ctx);
    }

    public void setOnColorChangedListener(OnColorChangedListener l) {
        listener = l;
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        radius = Math.min(w, h) / 2;
        wheelBitmap = createColorWheel(radius * 2, radius * 2);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (wheelBitmap != null) {
            canvas.drawBitmap(wheelBitmap, 0, 0, null);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        float x = e.getX() - radius;
        float y = e.getY() - radius;

        float dist = (float) Math.sqrt(x * x + y * y);
        if (dist > radius) return true;

        float angle = (float) Math.atan2(y, x);
        float hue = (float) Math.toDegrees(angle);
        if (hue < 0) hue += 360;

        float sat = dist / radius;

        float[] hsv = { hue, sat, 1f };
        int color = Color.HSVToColor(hsv);

        if (listener != null) listener.onColorChanged(color);

        return true;
    }

    private Bitmap createColorWheel(int w, int h) {
        Bitmap bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        int[] pixels = new int[w * h];

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                float dx = x - w / 2f;
                float dy = y - h / 2f;
                float dist = (float) Math.sqrt(dx * dx + dy * dy);

                if (dist <= w / 2f) {
                    float angle = (float) Math.atan2(dy, dx);
                    float hue = (float) Math.toDegrees(angle);
                    if (hue < 0) hue += 360;

                    float sat = dist / (w / 2f);

                    float[] hsv = { hue, sat, 1f };
                    pixels[y * w + x] = Color.HSVToColor(hsv);
                } else {
                    pixels[y * w + x] = 0x00000000;
                }
            }
        }

        bmp.setPixels(pixels, 0, w, 0, 0, w, h);
        return bmp;
    }
}
