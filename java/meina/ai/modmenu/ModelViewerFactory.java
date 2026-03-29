package meina.ai.modmenu;

import android.content.*;
import android.graphics.*;
import android.os.Build;
import android.view.*;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;

public final class ModelViewerFactory {

    public static View createModelViewerView(Context ctx) {

        // --- GLSurfaceView ---
        final ModelGLSurfaceView glView = new ModelGLSurfaceView(ctx);

        // --- Container ---
        final LinearLayout container = new LinearLayout(ctx);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(ctx, 6), dp(ctx, 6), dp(ctx, 6), dp(ctx, 6));

        // Rounded background
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(0x22000000);            // subtle transparent dark
        bg.setCornerRadius(dp(ctx, 14));    // rounded corners

        container.setBackground(bg);

        if (Build.VERSION.SDK_INT >= 21) {
            container.setClipToOutline(true);
            container.setElevation(dp(ctx, 2));
        }

        // --- Size (dp based) ---
        int heightPx = dp(ctx, 220);

        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                heightPx
        );

        container.addView(glView, lp);

        // --- Scroll visibility optimization ---
        container.getViewTreeObserver().addOnScrollChangedListener(
                new ViewTreeObserver.OnScrollChangedListener() {
                    @Override
                    public void onScrollChanged() {
                        if (isViewVisible(container)) {
                            glView.resumeRendering();
                        } else {
                            glView.pauseRendering();
                        }
                    }
                }
        );

        return container;
    }

    private static boolean isViewVisible(View v) {
        Rect r = new Rect();
        return v.getGlobalVisibleRect(r) && r.height() > 60 && r.width() > 60;
    }

    private static int dp(Context ctx, int dp) {
        float density = ctx.getResources().getDisplayMetrics().density;
        return (int)(dp * density + 0.5f);
    }
}
