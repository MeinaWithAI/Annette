package meina.ai.modmenu;

import android.content.*;
import android.graphics.*;
import android.view.*;
import java.io.*;
import java.util.*;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;

public class TexturePainterView extends View {

    public static final int BRUSH_ROUND = 0;
    public static final int BRUSH_SQUARE = 1;
    public static final int BRUSH_SPRAY = 2;
    public static final int BRUSH_ERASER = 3;
    public static final int BRUSH_PENCIL = 4;
    public static final int BRUSH_AIRBRUSH = 5;

    private Bitmap originalBitmap;
    private Bitmap bitmap;
    private Canvas canvas;

    private Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Paint displayPaint = new Paint();
    private Paint eraserPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private float lastX,lastY;

    private float brushSize = 16f;
    private float brushOpacity = 1f;
    private float brushSpacing = 0.25f;
    private int brushType = BRUSH_ROUND;
    private float brushHardness = 1f;

    private float fBrightness = 0f;
    private float fSaturation = 1f;
    private float fContrast = 1f;
    private boolean fInvert = false;
    private boolean fBW = false;

    private Rect drawRect = new Rect();

    private Stack<Bitmap> undoStack = new Stack<>();
    private Stack<Bitmap> redoStack = new Stack<>();
    private static final int MAX_UNDO = 30;

    private boolean isEraser = false;
    private boolean mirrorX = false;
    private boolean mirrorY = false;
    private boolean zoomEnabled = false;
    private float zoomScale = 1f;
    private float panX = 0f, panY = 0f;
    private float touchZoomStart = 1f;
    private PointF touchStart = new PointF();
    private PointF touchCurrent = new PointF();
    private boolean isPanning = false;

    private int[][] fillBuffer;
    private int fillColor;
    private int targetColor;

    public TexturePainterView(Context ctx) {
        super(ctx);
        originalBitmap = loadTexture(ctx).copy(Bitmap.Config.ARGB_8888,true);
        bitmap = originalBitmap.copy(Bitmap.Config.ARGB_8888,true);
        canvas = new Canvas(bitmap);
        paint.setColor(Color.RED);
        paint.setStyle(Paint.Style.FILL);

        eraserPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        eraserPaint.setAntiAlias(true);
    }

    private Bitmap loadTexture(Context ctx) {
        try {
            InputStream is = ctx.getAssets().open("annette/Models/jake_texture.png");
            return BitmapFactory.decodeStream(is);
        } catch(Exception e) {
            return Bitmap.createBitmap(512,512,Bitmap.Config.ARGB_8888);
        }
    }

    @Override
    protected void onDraw(Canvas c) {
        c.save();

        float vw = getWidth();
        float vh = getHeight();

        if (zoomEnabled) {
            float cx = vw / 2 + panX;
            float cy = vh / 2 + panY;
            c.translate(cx, cy);
            c.scale(zoomScale, zoomScale);
            c.translate(-cx, -cy);
        }

        float bw = bitmap.getWidth();
        float bh = bitmap.getHeight();

        float scale = Math.min(vw/bw, vh/bh);

        int dw = (int)(bw*scale);
        int dh = (int)(bh*scale);

        int left = (int)((vw-dw)/2);
        int top = (int)((vh-dh)/2);

        drawRect.set(left,top,left+dw,top+dh);

        displayPaint.setColorFilter(createFilter());
        c.drawBitmap(bitmap,null,drawRect,displayPaint);
        displayPaint.setColorFilter(null);

        c.restore();

        drawBrushCursor(c);
    }

    private void drawBrushCursor(Canvas c) {
        if (!drawRect.contains((int)touchCurrent.x, (int)touchCurrent.y)) return;

        float u = (touchCurrent.x - drawRect.left) / drawRect.width();
        float v = (touchCurrent.y - drawRect.top) / drawRect.height();

        float x = u * bitmap.getWidth();
        float y = v * bitmap.getHeight();

        float displaySize = brushSize * (drawRect.width() / bitmap.getWidth());
        if (zoomEnabled) {
            displaySize *= zoomScale;
        }

        Paint cursorPaint = new Paint();
        cursorPaint.setStyle(Paint.Style.STROKE);
        cursorPaint.setStrokeWidth(2f);
        cursorPaint.setColor(isEraser ? Color.WHITE : Color.BLACK);

        c.drawCircle(touchCurrent.x, touchCurrent.y, displaySize, cursorPaint);

        if (mirrorX || mirrorY) {
            float cx = drawRect.centerX();
            float cy = drawRect.centerY();
            if (mirrorX) {
                c.drawCircle(2 * cx - touchCurrent.x, touchCurrent.y, displaySize, cursorPaint);
            }
            if (mirrorY) {
                c.drawCircle(touchCurrent.x, 2 * cy - touchCurrent.y, displaySize, cursorPaint);
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {

        switch (e.getAction() & MotionEvent.ACTION_MASK) {
            case MotionEvent.ACTION_DOWN:
                touchStart.set(e.getX(), e.getY());
                touchCurrent.set(e.getX(), e.getY());

                if (e.getPointerCount() == 2 && zoomEnabled) {
                    touchZoomStart = zoomScale;
                    isPanning = true;
                    return true;
                }

                if (brushType == BRUSH_ERASER) {
                    isEraser = true;
                } else {
                    isEraser = false;
                }

                if (drawRect.contains((int)e.getX(), (int)e.getY())) {
                    saveUndo();
                    float u = (e.getX() - drawRect.left) / drawRect.width();
                    float v = (e.getY() - drawRect.top) / drawRect.height();
                    float x = u * bitmap.getWidth();
                    float y = v * bitmap.getHeight();
                    lastX = x;
                    lastY = y;
                    drawBrush(x, y);
                }
                break;

            case MotionEvent.ACTION_POINTER_DOWN:
                if (e.getPointerCount() == 2 && zoomEnabled) {
                    touchZoomStart = zoomScale;
                    isPanning = true;
                }
                break;

            case MotionEvent.ACTION_MOVE:
                touchCurrent.set(e.getX(), e.getY());

                if (e.getPointerCount() == 2 && zoomEnabled && isPanning) {
                    float dx = e.getX(1) - e.getX(0);
                    float dy = e.getY(1) - e.getY(0);
                    float newDist = (float) Math.sqrt(dx * dx + dy * dy);
                    float oldDist = e.getPointerId(0) == 0 ? touchStart.x : touchStart.y;
                    zoomScale = Math.max(0.5f, Math.min(5f, touchZoomStart * (newDist / 100f)));
                    panX = e.getX() - touchStart.x;
                    panY = e.getY() - touchStart.y;
                    invalidate();
                    return true;
                }

                if (!isPanning && drawRect.contains((int)e.getX(), (int)e.getY())) {
                    float u = (e.getX() - drawRect.left) / drawRect.width();
                    float v = (e.getY() - drawRect.top) / drawRect.height();
                    float x = u * bitmap.getWidth();
                    float y = v * bitmap.getHeight();

                    float dx = x - lastX;
                    float dy = y - lastY;
                    float dist = (float) Math.sqrt(dx * dx + dy * dy);

                    float step = Math.max(1, brushSize * brushSpacing);
                    int steps = (int) (dist / step) + 1;

                    for (int i = 0; i < steps; i++) {
                        float px = lastX + dx * i / steps;
                        float py = lastY + dy * i / steps;
                        drawBrush(px, py);
                    }

                    lastX = x;
                    lastY = y;
                }
                invalidate();
                break;

            case MotionEvent.ACTION_UP:
                isPanning = false;
                touchCurrent.set(e.getX(), e.getY());
                invalidate();
                break;

            case MotionEvent.ACTION_CANCEL:
                isPanning = false;
                break;
        }

        return true;
    }

    public void applyFiltersToBitmap() {
        Bitmap filtered = Bitmap.createBitmap(
                bitmap.getWidth(),
                bitmap.getHeight(),
                Bitmap.Config.ARGB_8888
        );

        Canvas c = new Canvas(filtered);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setColorFilter(createFilter());

        c.drawBitmap(bitmap, 0, 0, p);

        saveUndo();

        bitmap.recycle();
        bitmap = filtered;
        canvas = new Canvas(bitmap);

        fBrightness = 0f;
        fSaturation = 1f;
        fContrast = 1f;
        fInvert = false;
        fBW = false;

        invalidate();
    }

    private void drawBrush(float x, float y) {
        Paint activePaint = isEraser ? eraserPaint : paint;
        activePaint.setAlpha((int)(255 * brushOpacity));

        float drawX = x;
        float drawY = y;

        switch (brushType) {
            case BRUSH_ROUND:
                canvas.drawCircle(drawX, drawY, brushSize, activePaint);
                if (mirrorX) canvas.drawCircle(bitmap.getWidth() - drawX, drawY, brushSize, activePaint);
                if (mirrorY) canvas.drawCircle(drawX, bitmap.getHeight() - drawY, brushSize, activePaint);
                if (mirrorX && mirrorY) canvas.drawCircle(bitmap.getWidth() - drawX, bitmap.getHeight() - drawY, brushSize, activePaint);
                break;

            case BRUSH_SQUARE:
                canvas.drawRect(drawX - brushSize, drawY - brushSize, drawX + brushSize, drawY + brushSize, activePaint);
                if (mirrorX) canvas.drawRect(bitmap.getWidth() - drawX - brushSize, drawY - brushSize, bitmap.getWidth() - drawX + brushSize, drawY + brushSize, activePaint);
                if (mirrorY) canvas.drawRect(drawX - brushSize, bitmap.getHeight() - drawY - brushSize, drawX + brushSize, bitmap.getHeight() - drawY + brushSize, activePaint);
                break;

            case BRUSH_SPRAY:
                int sprayCount = (int) (brushSize * 3);
                for (int i = 0; i < sprayCount; i++) {
                    float rx = (float) (Math.random() * brushSize * 2 - brushSize);
                    float ry = (float) (Math.random() * brushSize * 2 - brushSize);
                    float dist = (float) Math.sqrt(rx * rx + ry * ry);
                    if (dist <= brushSize) {
                        canvas.drawPoint(drawX + rx, drawY + ry, activePaint);
                    }
                }
                break;

            case BRUSH_PENCIL:
                activePaint.setStrokeWidth(brushSize * 0.3f);
                activePaint.setStyle(Paint.Style.STROKE);
                activePaint.setStrokeCap(Paint.Cap.ROUND);
                canvas.drawPoint(drawX, drawY, activePaint);
                activePaint.setStyle(Paint.Style.FILL);
                break;

            case BRUSH_AIRBRUSH:
                int airCount = (int) (brushSize * 2);
                for (int i = 0; i < airCount; i++) {
                    float angle = (float) (Math.random() * Math.PI * 2);
                    float dist = (float) (Math.random() * brushSize);
                    float rx = (float) (Math.cos(angle) * dist);
                    float ry = (float) (Math.sin(angle) * dist);
                    float alpha = (float) (Math.random() * 0.3);
                    activePaint.setAlpha((int)(alpha * 255));
                    canvas.drawPoint(drawX + rx, drawY + ry, activePaint);
                }
                activePaint.setAlpha((int)(255 * brushOpacity));
                break;

            case BRUSH_ERASER:
            default:
                canvas.drawCircle(drawX, drawY, brushSize, activePaint);
                if (mirrorX) canvas.drawCircle(bitmap.getWidth() - drawX, drawY, brushSize, activePaint);
                if (mirrorY) canvas.drawCircle(drawX, bitmap.getHeight() - drawY, brushSize, activePaint);
                break;
        }
    }

    public void floodFill(int startX, int startY, int newColor) {
        if (startX < 0 || startX >= bitmap.getWidth() || startY < 0 || startY >= bitmap.getHeight()) return;

        saveUndo();

        int[] pixels = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(pixels, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());

        targetColor = pixels[startY * bitmap.getWidth() + startX];
        if (targetColor == newColor) return;

        int width = bitmap.getWidth();
        int height = bitmap.getHeight();

        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(startY * width + startX);

        boolean[] visited = new boolean[width * height];
        visited[startY * width + startX] = true;

        int tolerance = 30;

        while (!queue.isEmpty()) {
            int pos = queue.poll();
            int x = pos % width;
            int y = pos / width;

            pixels[pos] = newColor;

            if (x > 0 && !visited[y * width + (x - 1)] && colorMatch(pixels[y * width + (x - 1)], targetColor, tolerance)) {
                visited[y * width + (x - 1)] = true;
                queue.add(y * width + (x - 1));
            }
            if (x < width - 1 && !visited[y * width + (x + 1)] && colorMatch(pixels[y * width + (x + 1)], targetColor, tolerance)) {
                visited[y * width + (x + 1)] = true;
                queue.add(y * width + (x + 1));
            }
            if (y > 0 && !visited[(y - 1) * width + x] && colorMatch(pixels[(y - 1) * width + x], targetColor, tolerance)) {
                visited[(y - 1) * width + x] = true;
                queue.add((y - 1) * width + x);
            }
            if (y < height - 1 && !visited[(y + 1) * width + x] && colorMatch(pixels[(y + 1) * width + x], targetColor, tolerance)) {
                visited[(y + 1) * width + x] = true;
                queue.add((y + 1) * width + x);
            }
        }

        bitmap.setPixels(pixels, 0, width, 0, 0, width, height);
        invalidate();
    }

    private boolean colorMatch(int c1, int c2, int tolerance) {
        int r1 = (c1 >> 16) & 0xFF;
        int g1 = (c1 >> 8) & 0xFF;
        int b1 = c1 & 0xFF;
        int r2 = (c2 >> 16) & 0xFF;
        int g2 = (c2 >> 8) & 0xFF;
        int b2 = c2 & 0xFF;

        return Math.abs(r1 - r2) <= tolerance && Math.abs(g1 - g2) <= tolerance && Math.abs(b1 - b2) <= tolerance;
    }

    public int getColorAt(int x, int y) {
        if (x < 0 || x >= bitmap.getWidth() || y < 0 || y >= bitmap.getHeight()) return 0;
        int[] pixels = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(pixels, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        return pixels[y * bitmap.getWidth() + x];
    }

    private void saveUndo() {
        if (undoStack.size() >= MAX_UNDO) {
            undoStack.remove(0);
        }
        undoStack.push(bitmap.copy(Bitmap.Config.ARGB_8888, true));
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.empty()) {
            redoStack.push(bitmap.copy(Bitmap.Config.ARGB_8888, true));
            bitmap = undoStack.pop();
            canvas = new Canvas(bitmap);
            invalidate();
        }
    }

    public void redo() {
        if (!redoStack.empty()) {
            undoStack.push(bitmap.copy(Bitmap.Config.ARGB_8888, true));
            bitmap = redoStack.pop();
            canvas = new Canvas(bitmap);
            invalidate();
        }
    }

    public boolean canUndo() { return !undoStack.empty(); }
    public boolean canRedo() { return !redoStack.empty(); }
    public int getUndoCount() { return undoStack.size(); }

    public void resetToOriginal() {
        saveUndo();
        bitmap = originalBitmap.copy(Bitmap.Config.ARGB_8888, true);
        canvas = new Canvas(bitmap);
        invalidate();
    }

    public void clearCanvas() {
        saveUndo();
        canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);
        invalidate();
    }

    public void setColor(int c) { paint.setColor(c); }
    public void setBrushSize(float v) { brushSize = v; }
    public void setBrushOpacity(float v) { brushOpacity = v; }
    public void setBrushSpacing(float v) { brushSpacing = v; }
    public void setBrushType(int v) { brushType = v; isEraser = (v == BRUSH_ERASER); }
    public void setBrushHardness(float v) { brushHardness = v; }
    public float getBrushOpacity() { return brushOpacity; }
    public float getBrushSize() { return brushSize; }
    public int getBrushType() { return brushType; }
    public boolean isEraser() { return isEraser; }

    public void setMirrorX(boolean v) { mirrorX = v; invalidate(); }
    public void setMirrorY(boolean v) { mirrorY = v; invalidate(); }
    public boolean getMirrorX() { return mirrorX; }
    public boolean getMirrorY() { return mirrorY; }

    public void setZoomEnabled(boolean v) { zoomEnabled = v; if (!v) { zoomScale = 1f; panX = 0f; panY = 0f; } invalidate(); }
    public boolean isZoomEnabled() { return zoomEnabled; }
    public float getZoomScale() { return zoomScale; }
    public void resetZoom() { zoomScale = 1f; panX = 0f; panY = 0f; invalidate(); }

    public void setBrightness(float v) { fBrightness = v; invalidate(); }
    public void setSaturation(float v) { fSaturation = v; invalidate(); }
    public void setContrast(float v) { fContrast = v; invalidate(); }
    public void invert() { fInvert = !fInvert; invalidate(); }
    public void blackWhite() { fBW = !fBW; invalidate(); }
    public boolean isInverted() { return fInvert; }
    public boolean isBW() { return fBW; }

    public float getBrightness() { return fBrightness; }
    public float getSaturation() { return fSaturation; }
    public float getContrast() { return fContrast; }

    private ColorMatrixColorFilter createFilter() {
        ColorMatrix m = new ColorMatrix();

        ColorMatrix sat = new ColorMatrix();
        sat.setSaturation(fSaturation);
        m.postConcat(sat);

        ColorMatrix con = new ColorMatrix(new float[]{
            fContrast,0,0,0,128*(1-fContrast),
            0,fContrast,0,0,128*(1-fContrast),
            0,0,fContrast,0,128*(1-fContrast),
            0,0,0,1,0
        });
        m.postConcat(con);

        ColorMatrix bri = new ColorMatrix(new float[]{
            1,0,0,0,fBrightness*255,
            0,1,0,0,fBrightness*255,
            0,0,1,0,fBrightness*255,
            0,0,0,1,0
        });
        m.postConcat(bri);

        if (fInvert) {
            ColorMatrix inv = new ColorMatrix(new float[]{
                -1,0,0,0,255,
                0,-1,0,0,255,
                0,0,-1,0,255,
                0,0,0,1,0
            });
            m.postConcat(inv);
        }

        if (fBW) {
            ColorMatrix bw = new ColorMatrix();
            bw.setSaturation(0);
            m.postConcat(bw);
        }

        return new ColorMatrixColorFilter(m);
    }

    public void saveSession(Context ctx) {
        try {
            File f = new File(ctx.getFilesDir(), "texture_save.png");
            FileOutputStream o = new FileOutputStream(f);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, o);
            o.close();
        } catch (Exception e) {}
    }

    public void loadSession(Context ctx) {
        try {
            File f = new File(ctx.getFilesDir(), "texture_save.png");
            if (!f.exists()) return;
            originalBitmap = BitmapFactory.decodeFile(f.getAbsolutePath()).copy(Bitmap.Config.ARGB_8888, true);
            bitmap = originalBitmap.copy(Bitmap.Config.ARGB_8888, true);
            canvas = new Canvas(bitmap);
        } catch (Exception e) {}
    }

    public Bitmap getBitmap() { return bitmap; }
    public Bitmap getOriginalBitmap() { return originalBitmap; }
    public void setBitmap(Bitmap bmp) {
        saveUndo();
        bitmap.recycle();
        originalBitmap = bmp.copy(Bitmap.Config.ARGB_8888, true);
        bitmap = bmp.copy(Bitmap.Config.ARGB_8888, true);
        canvas = new Canvas(bitmap);
        invalidate();
    }

    public void loadFromAssets(String path) {
        try {
            InputStream is = getContext().getAssets().open(path);
            Bitmap newBmp = BitmapFactory.decodeStream(is);
            if (newBmp != null) {
                setBitmap(newBmp);
            }
        } catch (Exception e) {}
    }

    public void exportToFile(File file) {
        try {
            FileOutputStream o = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, o);
            o.close();
        } catch (Exception e) {}
    }
}