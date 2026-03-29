package meina.ai.modmenu;

import android.content.*;
import android.graphics.*;
import android.opengl.*;
import android.view.*;

public class ModelGLSurfaceView extends GLSurfaceView {

    private final ModelRenderer renderer;

    public ModelGLSurfaceView(Context ctx) {
        super(ctx);

        setEGLContextClientVersion(2);

        setEGLConfigChooser(8,8,8,8,16,0);

        setFocusable(true);
        setFocusableInTouchMode(true);
        setClickable(true);


        renderer = new ModelRenderer(ctx, this);
        setRenderer(renderer);

        setRenderMode(GLSurfaceView.RENDERMODE_WHEN_DIRTY);

        TouchController tc = new TouchController(renderer);
        setOnTouchListener(tc);

    }

    public void resumeRendering() {
        renderer.start();
    }

    public void pauseRendering() {
        renderer.stop();
    }
}
