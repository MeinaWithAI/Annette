package meina.ai.modmenu;

import android.content.Context;
import android.graphics.*;
import android.opengl.GLES20;

import java.io.*;
import java.util.*;

public final class ObjLoader {

    public static ObjModel loadFromAssets(Context ctx, String objPath, String mtlPath, String texOverride) {

        ArrayList<float[]> vertices = new ArrayList<float[]>();
        ArrayList<float[]> texCoords = new ArrayList<float[]>();

        ArrayList<Float> outVerts = new ArrayList<Float>();
        ArrayList<Float> outTex = new ArrayList<Float>();

        String textureFile = texOverride;

        try {

            // Load MTL if exists
            if (mtlPath != null) {
                BufferedReader mtl = new BufferedReader(
                        new InputStreamReader(ctx.getAssets().open(mtlPath))
                );
                String l;
                while ((l = mtl.readLine()) != null) {
                    l = l.trim();
                    if (l.startsWith("map_Kd")) {
                        textureFile = l.split("\\s+")[1];
                    }
                }
                mtl.close();
            }

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(ctx.getAssets().open(objPath))
            );

            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (line.startsWith("v ")) {
                    String[] s = line.split("\\s+");
                    vertices.add(new float[]{
                            Float.parseFloat(s[1]),
                            Float.parseFloat(s[2]),
                            Float.parseFloat(s[3])
                    });
                }
                else if (line.startsWith("vt ")) {
                    String[] s = line.split("\\s+");
                    texCoords.add(new float[]{
                            Float.parseFloat(s[1]),
                            1f - Float.parseFloat(s[2])
                    });
                }
                else if (line.startsWith("f ")) {
                    String[] s = line.split("\\s+");

                    for (int i = 1; i + 2 < s.length; i++) {
                        addVertex(outVerts, outTex, vertices, texCoords, s[1]);
                        addVertex(outVerts, outTex, vertices, texCoords, s[i+1]);
                        addVertex(outVerts, outTex, vertices, texCoords, s[i+2]);
                    }
                }
            }

            br.close();

            int texId = loadTexture(ctx, textureFile);

            return new ObjModel(toArray(outVerts), toArray(outTex), texId);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    private static void addVertex(ArrayList<Float> vOut, ArrayList<Float> tOut,
                                  ArrayList<float[]> verts, ArrayList<float[]> texs,
                                  String token) {

        String[] p = token.split("/");

        int v = Integer.parseInt(p[0]) - 1;
        int t = p.length > 1 && p[1].length() > 0 ? Integer.parseInt(p[1]) - 1 : -1;

        float[] vv = verts.get(v);
        vOut.add(vv[0]);
        vOut.add(vv[1]);
        vOut.add(vv[2]);

        if (t >= 0) {
            float[] tt = texs.get(t);
            tOut.add(tt[0]);
            tOut.add(tt[1]);
        } else {
            tOut.add(0f);
            tOut.add(0f);
        }
    }

    private static float[] toArray(ArrayList<Float> list) {
        float[] f = new float[list.size()];
        for (int i = 0; i < list.size(); i++) f[i] = list.get(i);
        return f;
    }

    private static int loadTexture(Context ctx, String assetPath) throws IOException {

        InputStream is = ctx.getAssets().open("annette/Models/" + assetPath);
        Bitmap bmp = BitmapFactory.decodeStream(is);
        is.close();

        int[] id = new int[1];
        GLES20.glGenTextures(1, id, 0);

        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, id[0]);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);

        android.opengl.GLUtils.texImage2D(GLES20.GL_TEXTURE_2D, 0, bmp, 0);
        bmp.recycle();

        return id[0];
    }
}
