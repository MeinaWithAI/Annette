package meina.ai.modmenu;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.view.Choreographer;
import android.graphics.Bitmap;
import android.opengl.GLUtils;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class ModelRenderer implements GLSurfaceView.Renderer, Choreographer.FrameCallback {

    private final Context ctx;
    private final GLSurfaceView view;
    private boolean running = false;

    private float rotX, rotY;
    private float panX, panY;
    private int width, height;
    private float zoom = 3.0f;
    private int dynamicTextureId = 0;

    private ObjModel model;

    public void zoom(float dz) {
    if (model != null) model.zoom(dz);
}

    public ModelRenderer(Context ctx, GLSurfaceView view) {
        this.ctx = ctx;
        this.view = view;
    }

    public void start() {
        if (!running) {
            running = true;
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public void stop() {
        running = false;
    }

    private void updateTexture(Bitmap bmp) {
        if (bmp == null) return;

        if (dynamicTextureId == 0) {
            int[] t = new int[1];
            GLES20.glGenTextures(1, t, 0);
            dynamicTextureId = t[0];

            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, dynamicTextureId);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);

            GLUtils.texImage2D(GLES20.GL_TEXTURE_2D, 0, bmp, 0);
        } else {
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, dynamicTextureId);
            GLUtils.texSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, bmp);
        }

        if (model != null) {
            model.overrideTexture(dynamicTextureId);
        }
    }

    @Override
    public void doFrame(long frameTimeNanos) {
        if (!running) return;

        view.requestRender();
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        GLES20.glClearColor(18f/255f, 34f/255f, 40f/255f, 1f);
        GLES20.glEnable(GLES20.GL_DEPTH_TEST);

        model = ObjLoader.loadFromAssets(
                ctx,
                "annette/Models/jake.obj",
                "annette/Models/jake.mtl",
                "annette/Models/jake_texture.png"
        );
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int w, int h) {
        width = w;
        height = h;
        GLES20.glViewport(0, 0, w, h);
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT | GLES20.GL_DEPTH_BUFFER_BIT);

        Bitmap update = LiveModelTextureBridge.pull();
        if (update != null) {
            updateTexture(update);
        }

        if (model != null) {
            model.draw(rotX, rotY, panX, panY, width, height);
        }
    }

    public void rotate(float dx, float dy) {
        rotY += dx * 0.5f;
        rotX += dy * 0.5f;
    }

    public void pan(float dx, float dy) {
        panX += dx * 0.005f;
        panY -= dy * 0.005f;
    }
}
