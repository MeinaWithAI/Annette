package meina.ai.modmenu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;

public class JoystickView extends View {

    private float centerX;
    private float centerY;

    private float baseRadius;
    private float knobRadius;
    private float padding = 8f;

    private float knobX;
    private float knobY;

    private Paint basePaint;
    private Paint knobPaint;

    private int activePointerId = -1;

    public interface JoystickListener {
        void onMove(float x, float y);
    }

    private JoystickListener listener;

    public void setListener(JoystickListener l) {
        listener = l;
    }

    public JoystickView(Context context) {
        super(context);

        setClickable(false);
        setFocusable(false);
        setFocusableInTouchMode(false);

        setLayerType(View.LAYER_TYPE_HARDWARE, null);

        DisplayMetrics metrics = getResources().getDisplayMetrics();
        float scale = metrics.density;

        baseRadius = 75f * scale;
        knobRadius = 35f * scale;

        basePaint = new Paint();
        basePaint.setColor(Color.argb(120, 0, 0, 0));
        basePaint.setAntiAlias(true);

        knobPaint = new Paint();
        knobPaint.setColor(Color.argb(200, 255, 255, 255));
        knobPaint.setAntiAlias(true);
    }

    public int getRequiredSize() {
        return (int) ((baseRadius + knobRadius + padding) * 2f);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = getRequiredSize();
        setMeasuredDimension(size, size);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        centerX = w / 2f;
        centerY = h / 2f;

        knobX = centerX;
        knobY = centerY;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        canvas.drawCircle(centerX, centerY, baseRadius, basePaint);
        canvas.drawCircle(knobX, knobY, knobRadius, knobPaint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getActionMasked();
        int actionIndex = event.getActionIndex();
        int pointerId = event.getPointerId(actionIndex);

        switch (action) {
            case MotionEvent.ACTION_DOWN:
            case MotionEvent.ACTION_POINTER_DOWN: {
                if (activePointerId == -1) {
                    float x = event.getX(actionIndex);
                    float y = event.getY(actionIndex);
                    if (isInsideBase(x, y)) {
                        activePointerId = pointerId;
                        updateKnob(x, y);
                        return true;
                    }
                }
                return true;
            }

            case MotionEvent.ACTION_MOVE: {
                if (activePointerId == -1)
                    return true;

                int index = event.findPointerIndex(activePointerId);
                if (index == -1) {
                    activePointerId = -1;
                    resetKnob();
                    return true;
                }

                int historySize = event.getHistorySize();
                for (int i = 0; i <= historySize; i++) {
                    float x = (i < historySize) ? event.getHistoricalX(index, i) : event.getX(index);
                    float y = (i < historySize) ? event.getHistoricalY(index, i) : event.getY(index);
                    updateKnobNoInvalidate(x, y);
                }

                invalidate();
                return true;
            }

            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_POINTER_UP:
            case MotionEvent.ACTION_CANCEL: {
                if (pointerId == activePointerId) {
                    activePointerId = -1;
                    resetKnob();
                }
                return true;
            }
        }

        return true;
    }

    private boolean isInsideBase(float x, float y) {
        float dx = x - centerX;
        float dy = y - centerY;
        return Math.sqrt(dx * dx + dy * dy) <= baseRadius;
    }

    private void resetKnob() {
        knobX = centerX;
        knobY = centerY;

        if (listener != null)
            listener.onMove(0f, 0f);

        invalidate();
    }

    private void updateKnobNoInvalidate(float x, float y) {
        float dx = x - centerX;
        float dy = y - centerY;

        float distance = (float)Math.sqrt(dx * dx + dy * dy);

        if (distance < baseRadius) {
            knobX = x;
            knobY = y;
        } else {
            float ratio = baseRadius / distance;
            knobX = centerX + dx * ratio;
            knobY = centerY + dy * ratio;
        }

        float inputX = (knobX - centerX) / baseRadius;
        float inputY = (knobY - centerY) / baseRadius;

        if (listener != null)
            listener.onMove(inputX, inputY);
    }

    private void updateKnob(float x, float y) {

        float dx = x - centerX;
        float dy = y - centerY;

        float distance = (float)Math.sqrt(dx * dx + dy * dy);

        if (distance < baseRadius) {
            knobX = x;
            knobY = y;
        } else {
            float ratio = baseRadius / distance;
            knobX = centerX + dx * ratio;
            knobY = centerY + dy * ratio;
        }

        float inputX = (knobX - centerX) / baseRadius;
        float inputY = (knobY - centerY) / baseRadius;

        if (listener != null)
            listener.onMove(inputX, inputY);

        invalidate();
    }
}
