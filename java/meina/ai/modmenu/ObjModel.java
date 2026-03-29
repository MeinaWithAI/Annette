package meina.ai.modmenu;

import java.nio.*;
import android.opengl.*;
import android.graphics.*;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class ObjModel {

    private FloatBuffer vertexBuffer;
    private FloatBuffer texBuffer;
    private int vertexCount;

    private int program;
    private int posHandle;
    private int texHandle;
    private int mvpHandle;
    private int samplerHandle;

    private int textureId;

    private final float[] mvp = new float[16];
    private final float[] proj = new float[16];
    private final float[] view = new float[16];
    private final float[] model = new float[16];
    private final float[] temp = new float[16];
    private float zoom = 14.5f;
    private int overrideTexture = 0;

    // x, y of camera
    float camX = 0f;
    float camY = -5f;   // move up

    public void zoom(float amount) {
        zoom += amount * 0.01f;

        if (zoom < 1.0f) zoom = 1.0f;
        if (zoom > 10.0f) zoom = 10.0f;
    }

    public void overrideTexture(int texId){
        overrideTexture = texId;
    }

    public ObjModel(float[] verts, float[] tex, int textureId) {

        this.vertexCount = verts.length / 3;
        this.textureId = textureId;

        vertexBuffer = makeBuffer(verts);
        texBuffer = makeBuffer(tex);

        initGL();
    }

    private FloatBuffer makeBuffer(float[] arr) {
        ByteBuffer bb = ByteBuffer.allocateDirect(arr.length * 4);
        bb.order(ByteOrder.nativeOrder());
        FloatBuffer fb = bb.asFloatBuffer();
        fb.put(arr);
        fb.position(0);
        return fb;
    }

    private void initGL() {

        String vShader =
                "uniform mat4 uMVP;" +
                "attribute vec3 aPos;" +
                "attribute vec2 aTex;" +
                "varying vec2 vTex;" +
                "void main(){ vTex=aTex; gl_Position=uMVP*vec4(aPos,1.0); }";

        String fShader =
                "precision mediump float;" +
                "varying vec2 vTex;" +
                "uniform sampler2D uTex;" +
                "void main(){ gl_FragColor = texture2D(uTex,vTex); }";

        int vs = loadShader(GLES20.GL_VERTEX_SHADER, vShader);
        int fs = loadShader(GLES20.GL_FRAGMENT_SHADER, fShader);

        program = GLES20.glCreateProgram();
        GLES20.glAttachShader(program, vs);
        GLES20.glAttachShader(program, fs);
        GLES20.glLinkProgram(program);

        posHandle = GLES20.glGetAttribLocation(program, "aPos");
        texHandle = GLES20.glGetAttribLocation(program, "aTex");
        mvpHandle = GLES20.glGetUniformLocation(program, "uMVP");
        samplerHandle = GLES20.glGetUniformLocation(program, "uTex");
    }

    private int loadShader(int type, String src) {
        int s = GLES20.glCreateShader(type);
        GLES20.glShaderSource(s, src);
        GLES20.glCompileShader(s);
        return s;
    }

    public void draw(float rx, float ry, float px, float py, int w, int h) {

        GLES20.glUseProgram(program);

        Matrix.setLookAtM(view, 0,0,0,zoom, 0,0,0, 0,1,0);
        Matrix.perspectiveM(proj, 0, 45, (float)w/h, 0.1f, 100f);

        Matrix.setIdentityM(model, 0);
        Matrix.translateM(model, 0, camX, camY, 0);
        Matrix.rotateM(model, 0, rx, 1, 0, 0);
        Matrix.rotateM(model, 0, ry, 0, 1, 0);

        Matrix.multiplyMM(temp, 0, view, 0, model, 0);
        Matrix.multiplyMM(mvp, 0, proj, 0, temp, 0);

        GLES20.glUniformMatrix4fv(mvpHandle, 1, false, mvp, 0);

        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);

        if (overrideTexture != 0) {
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, overrideTexture);
        } else {
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, textureId);
        }

        GLES20.glUniform1i(samplerHandle, 0);

        GLES20.glEnableVertexAttribArray(posHandle);
        GLES20.glVertexAttribPointer(posHandle, 3, GLES20.GL_FLOAT, false, 0, vertexBuffer);

        GLES20.glEnableVertexAttribArray(texHandle);
        GLES20.glVertexAttribPointer(texHandle, 2, GLES20.GL_FLOAT, false, 0, texBuffer);

        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, vertexCount);

        GLES20.glDisableVertexAttribArray(posHandle);
        GLES20.glDisableVertexAttribArray(texHandle);
    }
}
