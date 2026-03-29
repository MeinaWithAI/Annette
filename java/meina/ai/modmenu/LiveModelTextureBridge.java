package meina.ai.modmenu;

import android.graphics.Bitmap;

public class LiveModelTextureBridge {

    private static Bitmap pending;

    public static synchronized void push(Bitmap bmp) {
        if (bmp == null) return;
        pending = bmp.copy(Bitmap.Config.ARGB_8888, false);
    }

    public static synchronized Bitmap pull() {
        Bitmap b = pending;
        pending = null;
        return b;
    }
}
