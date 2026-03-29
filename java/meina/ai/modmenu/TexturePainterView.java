package meina.ai.modmenu;

import android.content.*;
import android.graphics.*;
import android.view.*;
import java.io.*;
import java.util.*;

public class TexturePainterView extends View {

    public static final int BRUSH_ROUND = 0;
    public static final int BRUSH_SQUARE = 1;
    public static final int BRUSH_SPRAY = 2;

    private Bitmap originalBitmap;
    private Bitmap bitmap;
    private Canvas canvas;

    private Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Paint displayPaint = new Paint();

    private float lastX,lastY;

    private float brushSize = 16f;
    private float brushOpacity = 1f;
    private float brushSpacing = 0.25f;
    private int brushType = BRUSH_ROUND;

    private float fBrightness = 0f;
    private float fSaturation = 1f;
    private float fContrast = 1f;
    private boolean fInvert = false;
    private boolean fBW = false;

    private Rect drawRect = new Rect();

    private Stack<Bitmap> undoStack = new Stack<>();
    private Stack<Bitmap> redoStack = new Stack<>();

    public TexturePainterView(Context ctx) {
        super(ctx);
        originalBitmap = loadTexture(ctx).copy(Bitmap.Config.ARGB_8888,true);
        bitmap = originalBitmap.copy(Bitmap.Config.ARGB_8888,true);
        canvas = new Canvas(bitmap);
        paint.setColor(Color.RED);
        paint.setStyle(Paint.Style.FILL);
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

        float vw = getWidth();
        float vh = getHeight();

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
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {

        if (!drawRect.contains((int)e.getX(),(int)e.getY())) return true;

        float u = (e.getX()-drawRect.left)/drawRect.width();
        float v = (e.getY()-drawRect.top)/drawRect.height();

        float x = u*bitmap.getWidth();
        float y = v*bitmap.getHeight();

        if (e.getAction()==MotionEvent.ACTION_DOWN) {
            saveUndo();
            lastX=x;
            lastY=y;
            drawBrush(x,y);
        }

        if (e.getAction()==MotionEvent.ACTION_MOVE) {

            float dx=x-lastX;
            float dy=y-lastY;
            float dist=(float)Math.sqrt(dx*dx+dy*dy);

            float step=Math.max(1,brushSize*brushSpacing);
            int steps=(int)(dist/step)+1;

            for(int i=0;i<steps;i++){
                float px=lastX+dx*i/steps;
                float py=lastY+dy*i/steps;
                drawBrush(px,py);
            }

            lastX=x;
            lastY=y;
            invalidate();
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

        // reset filters
        fBrightness = 0f;
        fSaturation = 1f;
        fContrast = 1f;
        fInvert = false;
        fBW = false;

        invalidate();
    }

    private void drawBrush(float x,float y){

        paint.setAlpha((int)(255*brushOpacity));

        if(brushType==BRUSH_ROUND){
            canvas.drawCircle(x,y,brushSize,paint);
        }
        else if(brushType==BRUSH_SQUARE){
            canvas.drawRect(x-brushSize,y-brushSize,x+brushSize,y+brushSize,paint);
        }
        else{
            for(int i=0;i<30;i++){
                float rx=(float)(Math.random()*brushSize*2-brushSize);
                float ry=(float)(Math.random()*brushSize*2-brushSize);
                canvas.drawPoint(x+rx,y+ry,paint);
            }
        }
    }

    private void saveUndo(){
        undoStack.push(bitmap.copy(Bitmap.Config.ARGB_8888,true));
        redoStack.clear();
    }

    public void undo(){
        if(!undoStack.empty()){
            redoStack.push(bitmap.copy(Bitmap.Config.ARGB_8888,true));
            bitmap=undoStack.pop();
            canvas=new Canvas(bitmap);
            invalidate();
        }
    }

    public void redo(){
        if(!redoStack.empty()){
            undoStack.push(bitmap.copy(Bitmap.Config.ARGB_8888,true));
            bitmap=redoStack.pop();
            canvas=new Canvas(bitmap);
            invalidate();
        }
    }

    public void setColor(int c){ paint.setColor(c); }
    public void setBrushSize(float v){ brushSize=v; }
    public void setBrushOpacity(float v){ brushOpacity=v; }
    public void setBrushSpacing(float v){ brushSpacing=v; }
    public void setBrushType(int v){ brushType=v; }
    public float getBrushOpacity(){ return brushOpacity; }

    public void setBrightness(float v){ fBrightness=v; invalidate(); }
    public void setSaturation(float v){ fSaturation=v; invalidate(); }
    public void setContrast(float v){ fContrast=v; invalidate(); }
    public void invert(){ fInvert=!fInvert; invalidate(); }
    public void blackWhite(){ fBW=!fBW; invalidate(); }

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

        if(fInvert){
            ColorMatrix inv = new ColorMatrix(new float[]{
                -1,0,0,0,255,
                0,-1,0,0,255,
                0,0,-1,0,255,
                0,0,0,1,0
            });
            m.postConcat(inv);
        }

        if(fBW){
            ColorMatrix bw = new ColorMatrix();
            bw.setSaturation(0);
            m.postConcat(bw);
        }

        return new ColorMatrixColorFilter(m);
    }

    public void saveSession(Context ctx){
        try{
            File f=new File(ctx.getFilesDir(),"texture_save.png");
            FileOutputStream o=new FileOutputStream(f);
            bitmap.compress(Bitmap.CompressFormat.PNG,100,o);
            o.close();
        }catch(Exception e){}
    }

    public void loadSession(Context ctx){
        try{
            File f=new File(ctx.getFilesDir(),"texture_save.png");
            if(!f.exists()) return;
            originalBitmap=BitmapFactory.decodeFile(f.getAbsolutePath()).copy(Bitmap.Config.ARGB_8888,true);
            bitmap=originalBitmap.copy(Bitmap.Config.ARGB_8888,true);
            canvas=new Canvas(bitmap);
        }catch(Exception e){}
    }

    public Bitmap getBitmap(){ return bitmap; }
}
