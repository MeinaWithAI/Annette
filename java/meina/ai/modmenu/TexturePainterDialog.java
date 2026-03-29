package meina.ai.modmenu;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import android.os.Bundle;
import android.graphics.drawable.*;

public class TexturePainterDialog extends Dialog {

    private TexturePainterView painter;
    private int currentColor = Color.RED;

    private int brValue = 50;
    private int satValue = 50;
    private int conValue = 50;

    public TexturePainterDialog(Context ctx) {
        super(ctx);
    }

    protected void onCreate(Bundle b) {
        super.onCreate(b);

        Window win = getWindow();
        if (win != null) {
            win.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FF122228")));
            if (android.os.Build.VERSION.SDK_INT >= 26)
                win.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                win.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);

            win.setLayout(dp(420), dp(650));
            win.setGravity(Gravity.CENTER);
        }

        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(LinearLayout.VERTICAL);

        LinearLayout tools = new LinearLayout(getContext());

        Button undo = btn("Undo");
        Button redo = btn("Redo");
        Button color = btn("Color");
        Button brush = btn("Brush");
        Button apply = btn("Display");
        Button save = btn("Save");
        Button close = btn("Close");

        tools.addView(undo);
        tools.addView(redo);
        tools.addView(color);
        tools.addView(brush);
        tools.addView(apply);
        tools.addView(save);
        tools.addView(close);

        painter = new TexturePainterView(getContext());
        painter.loadSession(getContext());

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(dp(360), dp(360));
        p.gravity = Gravity.CENTER;

        undo.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ painter.undo(); }});
        redo.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ painter.redo(); }});
        color.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ showColorDialog(); }});
        brush.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ showBrushDialog(); }});
        save.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ painter.saveSession(getContext()); }});
        close.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ dismiss(); }});
        apply.setOnClickListener(new View.OnClickListener(){
        public void onClick(View v){
            painter.applyFiltersToBitmap();
            LiveModelTextureBridge.push(painter.getBitmap());
        }
    });

        root.addView(tools);
        root.addView(painter,p);

        setContentView(root);
    }

    private void showColorDialog(){

        final Dialog d=new Dialog(getContext());

        Window w = d.getWindow();
        if(w!=null){
            if (android.os.Build.VERSION.SDK_INT >= 26)
                w.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                w.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);

            w.setLayout(dp(360),dp(560));
            w.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FF1C1C1C")));
        }

        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(12,12,12,12);
        root.setGravity(Gravity.CENTER_HORIZONTAL);

        final View preview=new View(getContext());
        preview.setLayoutParams(new LinearLayout.LayoutParams(dp(60),dp(60)));

        final TextView hex=new TextView(getContext());
        hex.setTextColor(Color.WHITE);

        updatePreview(preview,currentColor);
        hex.setText(String.format("#%06X",(0xFFFFFF&currentColor)));

        ColorPickerView picker=new ColorPickerView(getContext());
        LinearLayout.LayoutParams pickerLp =
        new LinearLayout.LayoutParams(dp(240), dp(240));
        pickerLp.gravity = Gravity.CENTER_HORIZONTAL;
        picker.setLayoutParams(pickerLp);

        picker.setOnColorChangedListener(new ColorPickerView.OnColorChangedListener(){
            public void onColorChanged(int c){
                currentColor=c;
                painter.setColor(c);
                updatePreview(preview,c);
                hex.setText(String.format("#%06X",(0xFFFFFF&c)));
            }
        });

        SeekBar br=shortSlider();
        SeekBar sat=shortSlider();
        SeekBar con=shortSlider();
        SeekBar op=shortSlider();

        br.setProgress(brValue);
        sat.setProgress(satValue);
        con.setProgress(conValue);
        op.setProgress((int)(painter.getBrushOpacity()*100));

        br.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(SeekBar s,int v,boolean f){
                brValue=v;
                painter.setBrightness((v-50)/50f);
            }
            public void onStartTrackingTouch(SeekBar s){}
            public void onStopTrackingTouch(SeekBar s){}
        });

        sat.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(SeekBar s,int v,boolean f){
                satValue=v;
                painter.setSaturation(v/50f);
            }
            public void onStartTrackingTouch(SeekBar s){}
            public void onStopTrackingTouch(SeekBar s){}
        });

        con.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(SeekBar s,int v,boolean f){
                conValue=v;
                painter.setContrast(v/50f);
            }
            public void onStartTrackingTouch(SeekBar s){}
            public void onStopTrackingTouch(SeekBar s){}
        });

        op.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(SeekBar s,int v,boolean f){
                painter.setBrushOpacity(v/100f);
                updatePreview(preview,currentColor);
            }
            public void onStartTrackingTouch(SeekBar s){}
            public void onStopTrackingTouch(SeekBar s){}
        });

        Button inv=btn("Invert");
        Button bw=btn("B/W");

        inv.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ painter.invert(); }});
        bw.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ painter.blackWhite(); }});

        root.addView(preview);
        root.addView(hex);
        root.addView(picker);
        root.addView(label("Brightness"));root.addView(br);
        root.addView(label("Saturation"));root.addView(sat);
        root.addView(label("Contrast"));root.addView(con);
        root.addView(label("Opacity"));root.addView(op);
        LinearLayout fxRow = new LinearLayout(getContext());
        fxRow.setOrientation(LinearLayout.HORIZONTAL);
        fxRow.setGravity(Gravity.CENTER);

        LinearLayout.LayoutParams fxParams =
                new LinearLayout.LayoutParams(0, dp(36), 1f);

        inv.setLayoutParams(fxParams);
        bw.setLayoutParams(fxParams);

        fxRow.addView(inv);
        fxRow.addView(bw);

        root.addView(fxRow);


        d.setContentView(root);
        d.show();
    }

    private void showBrushDialog(){

        final Dialog d=new Dialog(getContext());

        Window w = d.getWindow();
        if(w!=null){
            if (android.os.Build.VERSION.SDK_INT >= 26)
                w.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                w.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);

            w.setLayout(dp(300),dp(420));
            w.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FF1C1C1C")));
        }

        LinearLayout root=new LinearLayout(getContext());
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(10,10,10,10);

        SeekBar size=shortSlider();
        SeekBar op=shortSlider();
        SeekBar sp=shortSlider();

        size.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(SeekBar s,int v,boolean f){ painter.setBrushSize(v+1); }
            public void onStartTrackingTouch(SeekBar s){}
            public void onStopTrackingTouch(SeekBar s){}
        });

        op.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(SeekBar s,int v,boolean f){ painter.setBrushOpacity(v/100f); }
            public void onStartTrackingTouch(SeekBar s){}
            public void onStopTrackingTouch(SeekBar s){}
        });

        sp.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(SeekBar s,int v,boolean f){ painter.setBrushSpacing(v/100f); }
            public void onStartTrackingTouch(SeekBar s){}
            public void onStopTrackingTouch(SeekBar s){}
        });

        Button r=btn("Round");
        Button sq=btn("Square");
        Button spr=btn("Spray");

        r.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ painter.setBrushType(TexturePainterView.BRUSH_ROUND); }});
        sq.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ painter.setBrushType(TexturePainterView.BRUSH_SQUARE); }});
        spr.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ painter.setBrushType(TexturePainterView.BRUSH_SPRAY); }});

        root.addView(label("Size"));root.addView(size);
        root.addView(label("Opacity"));root.addView(op);
        root.addView(label("Spacing"));root.addView(sp);
        root.addView(r);root.addView(sq);root.addView(spr);

        d.setContentView(root);
        d.show();
    }

    private SeekBar shortSlider(){
        SeekBar s = new SeekBar(getContext());
        s.setMax(100);

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(dp(220), ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.gravity = Gravity.CENTER_HORIZONTAL;

        s.setLayoutParams(lp);
        return s;
    }

    private void updatePreview(View v,int color){
        int a=(int)(255*painter.getBrushOpacity());
        v.setBackgroundColor(Color.argb(a,Color.red(color),Color.green(color),Color.blue(color)));
    }

    private Button btn(String t){
        Button b=new Button(getContext());
        b.setText(t);
        b.setTextSize(12);
        b.setMinHeight(dp(36));
        b.setPadding(dp(6),0,dp(6),0);
        return b;
    }

    private TextView label(String t){
        TextView tv=new TextView(getContext());
        tv.setTextColor(Color.WHITE);
        tv.setText(t);
        return tv;
    }

    private int dp(int v){
        return (int)(v*getContext().getResources().getDisplayMetrics().density);
    }
}
