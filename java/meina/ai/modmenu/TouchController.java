package meina.ai.modmenu;

import android.view.*;

public class TouchController implements View.OnTouchListener {

    private float lastX, lastY;
    private boolean twoFinger;
    private float lastDist;

    private final ModelRenderer renderer;

    public TouchController(ModelRenderer r) {
        renderer = r;
    }

    @Override
    public boolean onTouch(View v, MotionEvent e) {

        ViewParent parent = v.getParent();

        switch (e.getActionMasked()) {

            case MotionEvent.ACTION_DOWN:
                lastX = e.getX();
                lastY = e.getY();
                twoFinger = false;

                // LOCK menu scrolling immediately
                if (parent != null)
                    parent.requestDisallowInterceptTouchEvent(true);
                break;

            case MotionEvent.ACTION_POINTER_DOWN:
                if (e.getPointerCount() == 2) {
                    twoFinger = true;
                    lastDist = distance(e);
                }
                break;

            case MotionEvent.ACTION_MOVE:

                float x = e.getX();
                float y = e.getY();

                float dx = x - lastX;
                float dy = y - lastY;

                if (twoFinger && e.getPointerCount() >= 2) {

                    // PAN
                    renderer.pan(dx, dy);

                    // ZOOM
                    float newDist = distance(e);
                    float diff = newDist - lastDist;
                    renderer.zoom(diff);
                    lastDist = newDist;

                } else {
                    // ROTATE
                    renderer.rotate(dx, dy);
                }

                lastX = x;
                lastY = y;
                break;

            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:

                // RELEASE menu scrolling
                if (parent != null)
                    parent.requestDisallowInterceptTouchEvent(false);

                twoFinger = false;
                break;
        }

        return true; // fully consume touch
    }

    private float distance(MotionEvent e) {
        float dx = e.getX(0) - e.getX(1);
        float dy = e.getY(0) - e.getY(1);
        return (float)Math.sqrt(dx * dx + dy * dy);
    }
}
