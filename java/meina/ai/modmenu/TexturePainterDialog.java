package meina.ai.modmenu;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import android.os.Bundle;
import android.graphics.drawable.*;
import android.text.Editable;
import android.text.TextWatcher;
import java.io.File;
// import of android.widget.RelativeLayout.LayoutParams removed to avoid IDE mismatch

public class TexturePainterDialog extends Dialog {

    private TexturePainterView painter;
    private int currentColor = Color.RED;
    private int brValue = 50;
    private int satValue = 50;
    private int conValue = 50;

    private ToggleButton mirrorXBtn, mirrorYBtn, zoomBtn;
    private int selectedBrushType = TexturePainterView.BRUSH_ROUND;

    private TextView statusText;

    public TexturePainterDialog(Context ctx) {
        super(ctx);
    }

    protected void onCreate(Bundle b) {
        super.onCreate(b);

        Window win = getWindow();
        if (win != null) {
            win.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#CC0D1115")));
            if (android.os.Build.VERSION.SDK_INT >= 26)
                win.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                win.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);

            win.setLayout(dp(480), dp(720));
            win.setGravity(Gravity.CENTER);
        }

        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#CC0D1115"));

        LinearLayout titleBar = new LinearLayout(getContext());
        titleBar.setOrientation(LinearLayout.HORIZONTAL);
        titleBar.setGravity(Gravity.CENTER_VERTICAL);
        titleBar.setBackgroundColor(Color.parseColor("#FF1A2530"));
        titleBar.setPadding(dp(12), dp(8), dp(12), dp(8));

        TextView title = new TextView(getContext());
        title.setText("Texture Painter Pro");
        title.setTextSize(18);
        title.setTextColor(Color.WHITE);
        title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));

        statusText = new TextView(getContext());
        statusText.setText("Ready");
        statusText.setTextSize(11);
        statusText.setTextColor(Color.parseColor("#FF6B8A9A"));
        statusText.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams statusLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        statusLp.gravity = Gravity.END | Gravity.CENTER_VERTICAL;
        statusText.setLayoutParams(statusLp);

        titleBar.addView(title);
        titleBar.addView(statusText);

        LinearLayout toolBar = createToolBar();

        painter = new TexturePainterView(getContext());
        painter.loadSession(getContext());
        painter.setZoomEnabled(false);

        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(dp(440), dp(360));
        p.gravity = Gravity.CENTER;

        ScrollView brushPanel = createBrushPanel();
        ScrollView colorPanel = createColorPanel();
        LinearLayout quickAccess = createQuickAccess();

        root.addView(titleBar);
        root.addView(toolBar);
        root.addView(quickAccess);
        root.addView(painter, p);

        LinearLayout bottomPanels = new LinearLayout(getContext());
        bottomPanels.setOrientation(LinearLayout.HORIZONTAL);
        bottomPanels.addView(brushPanel);
        bottomPanels.addView(colorPanel);
        root.addView(bottomPanels);

        setContentView(root);
    }

    private LinearLayout createToolBar() {
        LinearLayout toolBar = new LinearLayout(getContext());
        toolBar.setOrientation(LinearLayout.HORIZONTAL);
        toolBar.setGravity(Gravity.CENTER);
        toolBar.setBackgroundColor(Color.parseColor("#FF0D1520"));
        toolBar.setPadding(dp(8), dp(6), dp(8), dp(6));

        toolBar.addView(toolBtn("Undo", new View.OnClickListener() {
            public void onClick(View v) {
                painter.undo();
                updateStatus("Undo performed");
            }
        }));
        toolBar.addView(toolBtn("Redo", new View.OnClickListener() {
            public void onClick(View v) {
                painter.redo();
                updateStatus("Redo performed");
            }
        }));
        toolBar.addView(toolBtn("Color", new View.OnClickListener() {
            public void onClick(View v) { showColorDialog(); }
        }));
        toolBar.addView(toolBtn("Brush", new View.OnClickListener() {
            public void onClick(View v) { showBrushDialog(); }
        }));
        toolBar.addView(toolBtn("Fill", new View.OnClickListener() {
            public void onClick(View v) { showFillDialog(); }
        }));
        toolBar.addView(toolBtn("Reset", new View.OnClickListener() {
            public void onClick(View v) {
                painter.resetToOriginal();
                updateStatus("Canvas reset to original");
            }
        }));
        toolBar.addView(toolBtn("Save", new View.OnClickListener() {
            public void onClick(View v) {
                painter.saveSession(getContext());
                LiveModelTextureBridge.push(painter.getBitmap());
                updateStatus("Saved & Applied!");
            }
        }));
        toolBar.addView(toolBtn("Close", new View.OnClickListener() {
            public void onClick(View v) { dismiss(); }
        }));

        return toolBar;
    }

    private Button toolBtn(String text, View.OnClickListener listener) {
        Button btn = new Button(getContext());
        btn.setText(text);
        btn.setTextSize(11);
        btn.setMinHeight(dp(32));
        btn.setMinWidth(dp(48));
        btn.setPadding(dp(4), dp(2), dp(4), dp(2));
        btn.setBackgroundColor(Color.parseColor("#FF1A3040"));
        btn.setTextColor(Color.parseColor("#FFE0E8F0"));
        btn.setOnClickListener(listener);
        return btn;
    }

    private LinearLayout createQuickAccess() {
        LinearLayout quick = new LinearLayout(getContext());
        quick.setOrientation(LinearLayout.HORIZONTAL);
        quick.setGravity(Gravity.CENTER);
        quick.setBackgroundColor(Color.parseColor("#FF0A1520"));
        quick.setPadding(dp(8), dp(4), dp(8), dp(4));

        mirrorXBtn = new ToggleButton(getContext());
        mirrorXBtn.setTextOn("MirrorX On");
        mirrorXBtn.setTextOff("MirrorX");
        mirrorXBtn.setTextSize(10);
        mirrorXBtn.setMinimumHeight(dp(28));
        mirrorXBtn.setChecked(false);
        mirrorXBtn.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton button, boolean isChecked) {
                painter.setMirrorX(isChecked);
                updateStatus("Mirror X: " + (isChecked ? "ON" : "OFF"));
            }
        });

        mirrorYBtn = new ToggleButton(getContext());
        mirrorYBtn.setTextOn("MirrorY On");
        mirrorYBtn.setTextOff("MirrorY");
        mirrorYBtn.setTextSize(10);
        mirrorYBtn.setMinimumHeight(dp(28));
        mirrorYBtn.setChecked(false);
        mirrorYBtn.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton button, boolean isChecked) {
                painter.setMirrorY(isChecked);
                updateStatus("Mirror Y: " + (isChecked ? "ON" : "OFF"));
            }
        });

        zoomBtn = new ToggleButton(getContext());
        zoomBtn.setTextOn("Zoom On");
        zoomBtn.setTextOff("Zoom");
        zoomBtn.setTextSize(10);
        zoomBtn.setMinimumHeight(dp(28));
        zoomBtn.setChecked(false);
        zoomBtn.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton button, boolean isChecked) {
                painter.setZoomEnabled(isChecked);
                updateStatus("Zoom: " + (isChecked ? "2-finger enabled" : "OFF"));
            }
        });

        Button resetZoomBtn = new Button(getContext());
        resetZoomBtn.setText("Reset Zoom");
        resetZoomBtn.setTextSize(10);
        resetZoomBtn.setMinimumHeight(dp(28));
        resetZoomBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                painter.resetZoom();
                updateStatus("Zoom reset");
            }
        });

        Button eyedropperBtn = new Button(getContext());
        eyedropperBtn.setText("Eyedrop");
        eyedropperBtn.setTextSize(10);
        eyedropperBtn.setMinimumHeight(dp(28));
        eyedropperBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { showEyedropperDialog(); }
        });

        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(4), 0, dp(4), 0);

        mirrorXBtn.setLayoutParams(lp);
        mirrorYBtn.setLayoutParams(lp);
        zoomBtn.setLayoutParams(lp);
        resetZoomBtn.setLayoutParams(lp);
        eyedropperBtn.setLayoutParams(lp);

        quick.addView(mirrorXBtn);
        quick.addView(mirrorYBtn);
        quick.addView(zoomBtn);
        quick.addView(resetZoomBtn);
        quick.addView(eyedropperBtn);

        return quick;
    }

    private ScrollView createBrushPanel() {
        LinearLayout panel = new LinearLayout(getContext());
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(10), dp(8), dp(10), dp(8));
        panel.setBackgroundColor(Color.parseColor("#FF0D1520"));

        TextView title = new TextView(getContext());
        title.setText("Brush Settings");
        title.setTextColor(Color.parseColor("#FF6B9AAF"));
        title.setTextSize(12);
        title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        panel.addView(title);

        LinearLayout brushTypes = new LinearLayout(getContext());
        brushTypes.setOrientation(LinearLayout.HORIZONTAL);
        brushTypes.setGravity(Gravity.CENTER);
        brushTypes.setPadding(0, dp(6), 0, dp(6));

        final String[] brushNames = {"Round", "Square", "Spray", "Pencil", "Air", "Eraser"};
        final int[] brushIds = {
            TexturePainterView.BRUSH_ROUND,
            TexturePainterView.BRUSH_SQUARE,
            TexturePainterView.BRUSH_SPRAY,
            TexturePainterView.BRUSH_PENCIL,
            TexturePainterView.BRUSH_AIRBRUSH,
            TexturePainterView.BRUSH_ERASER
        };

        for (int i = 0; i < brushNames.length; i++) {
            final int index = i;
            final int type = brushIds[i];
            Button b = new Button(getContext());
            b.setText(brushNames[i]);
            b.setTextSize(10);
            b.setMinHeight(dp(28));
            b.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    painter.setBrushType(type);
                    selectedBrushType = type;
                    updateStatus("Brush: " + brushNames[index]);
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(2), 0, dp(2), 0);
            b.setLayoutParams(lp);
            brushTypes.addView(b);
        }
        panel.addView(brushTypes);

        panel.addView(createSliderRow("Size", 1, 100, new SliderCallback() {
            public String onValueChanged(int v) {
                painter.setBrushSize(v + 1);
                return String.valueOf((int)(v + 1));
            }
        }));
        panel.addView(createSliderRow("Opacity", 0, 100, new SliderCallback() {
            public String onValueChanged(int v) {
                painter.setBrushOpacity(v / 100f);
                return String.valueOf((int)v) + "%";
            }
        }));
        panel.addView(createSliderRow("Spacing", 0, 100, new SliderCallback() {
            public String onValueChanged(int v) {
                painter.setBrushSpacing(v / 100f);
                return String.valueOf((int)v) + "%";
            }
        }));

        ScrollView sv = new ScrollView(getContext());
        sv.addView(panel);
        return sv;
    }

    private ScrollView createColorPanel() {
        LinearLayout panel = new LinearLayout(getContext());
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(10), dp(8), dp(10), dp(8));
        panel.setBackgroundColor(Color.parseColor("#FF0D1520"));

        TextView title = new TextView(getContext());
        title.setText("Filters");
        title.setTextColor(Color.parseColor("#FF6B9AAF"));
        title.setTextSize(12);
        title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        panel.addView(title);

        panel.addView(createSliderRow("Brightness", 0, 100, new SliderCallback() {
            public String onValueChanged(int v) {
                brValue = (int)v;
                painter.setBrightness((v - 50) / 50f);
                return String.valueOf((int)(v - 50));
            }
        }));
        panel.addView(createSliderRow("Saturation", 0, 100, new SliderCallback() {
            public String onValueChanged(int v) {
                satValue = (int)v;
                painter.setSaturation(v / 50f);
                return String.valueOf((int)((v / 50f - 1) * 100)) + "%";
            }
        }));
        panel.addView(createSliderRow("Contrast", 0, 100, new SliderCallback() {
            public String onValueChanged(int v) {
                conValue = (int)v;
                painter.setContrast(v / 50f);
                return String.valueOf((int)((v / 50f - 1) * 100)) + "%";
            }
        }));

        LinearLayout fxRow = new LinearLayout(getContext());
        fxRow.setOrientation(LinearLayout.HORIZONTAL);
        fxRow.setGravity(Gravity.CENTER);
        fxRow.setPadding(0, dp(8), 0, dp(4));

        Button invertBtn = new Button(getContext());
        invertBtn.setText("Invert");
        invertBtn.setTextSize(10);
        invertBtn.setMinHeight(dp(28));
        invertBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                painter.invert();
                updateStatus("Invert: " + (painter.isInverted() ? "ON" : "OFF"));
            }
        });

        Button bwBtn = new Button(getContext());
        bwBtn.setText("B/W");
        bwBtn.setTextSize(10);
        bwBtn.setMinHeight(dp(28));
        bwBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                painter.blackWhite();
                updateStatus("B/W: " + (painter.isBW() ? "ON" : "OFF"));
            }
        });

        Button applyBtn = new Button(getContext());
        applyBtn.setText("Apply Filters");
        applyBtn.setTextSize(10);
        applyBtn.setMinHeight(dp(28));
        applyBtn.setBackgroundColor(Color.parseColor("#FF2A5060"));
        applyBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                painter.applyFiltersToBitmap();
                LiveModelTextureBridge.push(painter.getBitmap());
                updateStatus("Filters applied!");
            }
        });

        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(2), 0, dp(2), 0);
        invertBtn.setLayoutParams(lp);
        bwBtn.setLayoutParams(lp);
        applyBtn.setLayoutParams(lp);

        fxRow.addView(invertBtn);
        fxRow.addView(bwBtn);
        fxRow.addView(applyBtn);

        panel.addView(fxRow);

        ScrollView sv = new ScrollView(getContext());
        sv.addView(panel);
        return sv;
    }

    private LinearLayout createSliderRow(String label, final int min, int max, final SliderCallback callback) {
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(2), 0, dp(2));

        TextView lbl = new TextView(getContext());
        lbl.setText(label);
        lbl.setTextColor(Color.parseColor("#FFB0C0D0"));
        lbl.setTextSize(11);
        lbl.setMinWidth(dp(60));
        lbl.setGravity(Gravity.START);

        final TextView val = new TextView(getContext());
        val.setText("0");
        val.setTextColor(Color.WHITE);
        val.setTextSize(11);
        val.setMinWidth(dp(45));
        val.setGravity(Gravity.END);

        SeekBar slider = new SeekBar(getContext());
        slider.setMax(max - min);
        slider.setProgress((max - min) / 2);
        slider.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int v, boolean f) {
                val.setText(callback.onValueChanged(v + min));
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });

        row.addView(lbl);
        row.addView(slider);
        row.addView(val);

        return row;
    }

    interface SliderCallback {
        String onValueChanged(int value);
    }

    private void updateStatus(String msg) {
        statusText.setText(msg);
    }

    private void showColorDialog() {
        final Dialog d = new Dialog(getContext());

        Window w = d.getWindow();
        if (w != null) {
            if (android.os.Build.VERSION.SDK_INT >= 26)
                w.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                w.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);

            w.setLayout(dp(400), dp(600));
            w.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FF0D1520")));
        }

        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.parseColor("#FF0D1520"));

        TextView title = new TextView(getContext());
        title.setText("Color Picker");
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        title.setGravity(Gravity.CENTER);

        final View preview = new View(getContext());
        preview.setLayoutParams(new LinearLayout.LayoutParams(dp(80), dp(40)));
        preview.setBackgroundColor(currentColor);

        final TextView hex = new TextView(getContext());
        hex.setTextColor(Color.parseColor("#FF80C0D0"));
        hex.setTextSize(14);
        hex.setGravity(Gravity.CENTER);
        hex.setText(String.format("#%06X", (0xFFFFFF & currentColor)));

        updatePreview(preview, currentColor);

        final ColorPickerView picker = new ColorPickerView(getContext());
        LinearLayout.LayoutParams pickerLp = new LinearLayout.LayoutParams(dp(280), dp(240));
        pickerLp.gravity = Gravity.CENTER_HORIZONTAL;
        picker.setLayoutParams(pickerLp);

        picker.setOnColorChangedListener(new ColorPickerView.OnColorChangedListener() {
            public void onColorChanged(int c) {
                currentColor = c;
                painter.setColor(c);
                updatePreview(preview, c);
                hex.setText(String.format("#%06X", (0xFFFFFF & c)));
            }
        });

        LinearLayout presetColors = new LinearLayout(getContext());
        presetColors.setOrientation(LinearLayout.HORIZONTAL);
        presetColors.setGravity(Gravity.CENTER);
        presetColors.setPadding(0, dp(8), 0, dp(8));

        final int[] colors = {
            Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW,
            Color.CYAN, Color.MAGENTA, Color.WHITE, Color.BLACK,
            Color.parseColor("#FF8B4513"), Color.parseColor("#FF800080"),
            Color.parseColor("#FFA0522D"), Color.parseColor("#FF2E8B57")
        };

        for (int i = 0; i < colors.length; i++) {
            final int c = colors[i];
            Button btn = new Button(getContext());
            btn.setBackgroundColor(c);
            btn.setMinHeight(dp(32));
            btn.setMinWidth(dp(32));
            btn.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    currentColor = c;
                    painter.setColor(c);
                    updatePreview(preview, c);
                    hex.setText(String.format("#%06X", (0xFFFFFF & c)));
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(32), dp(32));
            lp.setMargins(dp(2), 0, dp(2), 0);
            btn.setLayoutParams(lp);
            presetColors.addView(btn);
        }

        LinearLayout sliders = new LinearLayout(getContext());
        sliders.setOrientation(LinearLayout.VERTICAL);
        sliders.setPadding(0, dp(8), 0, 0);

        SeekBar op = new SeekBar(getContext());
        op.setMax(100);
        op.setProgress((int) (painter.getBrushOpacity() * 100));
        op.setLayoutParams(new LinearLayout.LayoutParams(dp(260), ViewGroup.LayoutParams.WRAP_CONTENT));

        op.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int v, boolean f) {
                painter.setBrushOpacity(v / 100f);
                updatePreview(preview, currentColor);
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });

        sliders.addView(label("Opacity"));
        sliders.addView(op);

        Button closeBtn = new Button(getContext());
        closeBtn.setText("Done");
        closeBtn.setMinHeight(dp(36));
        closeBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { d.dismiss(); }
        });

        root.addView(title);
        root.addView(preview);
        root.addView(hex);
        root.addView(picker);
        root.addView(presetColors);
        root.addView(sliders);
        root.addView(closeBtn);

        d.setContentView(root);
        d.show();
    }

    private void showBrushDialog() {
        final Dialog d = new Dialog(getContext());

        Window w = d.getWindow();
        if (w != null) {
            if (android.os.Build.VERSION.SDK_INT >= 26)
                w.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                w.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);

            w.setLayout(dp(320), dp(400));
            w.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FF0D1520")));
        }

        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(12), dp(12), dp(12), dp(12));

        TextView title = new TextView(getContext());
        title.setText("Advanced Brush Settings");
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        final String[] brushNames = {"Round", "Square", "Spray", "Pencil", "Airbrush", "Eraser"};
        final int[] brushIds = {
            TexturePainterView.BRUSH_ROUND,
            TexturePainterView.BRUSH_SQUARE,
            TexturePainterView.BRUSH_SPRAY,
            TexturePainterView.BRUSH_PENCIL,
            TexturePainterView.BRUSH_AIRBRUSH,
            TexturePainterView.BRUSH_ERASER
        };

        LinearLayout grid = new LinearLayout(getContext());
        grid.setOrientation(LinearLayout.VERTICAL);
        for (int i = 0; i < brushIds.length; i += 2) {
            LinearLayout row = new LinearLayout(getContext());
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER);

            for (int j = i; j < Math.min(i + 2, brushIds.length); j++) {
                final int index = j;
                final int type = brushIds[j];
                Button b = new Button(getContext());
                b.setText(brushNames[j]);
                b.setMinHeight(dp(40));
                b.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        painter.setBrushType(type);
                        d.dismiss();
                        updateStatus("Brush: " + brushNames[index]);
                    }
                });
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
                lp.setMargins(dp(4), 0, dp(4), 0);
                b.setLayoutParams(lp);
                row.addView(b);
            }
            grid.addView(row);
        }

        root.addView(grid);

        root.addView(label("Size (1-100)"));
        SeekBar size = new SeekBar(getContext());
        size.setMax(99);
        size.setProgress((int) painter.getBrushSize() - 1);
        size.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        final TextView sizeVal = new TextView(getContext());
        sizeVal.setTextColor(Color.WHITE);
        sizeVal.setText(String.valueOf((int) painter.getBrushSize()));

        size.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int v, boolean f) {
                painter.setBrushSize(v + 1);
                sizeVal.setText(String.valueOf(v + 1));
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });

        root.addView(size);
        root.addView(sizeVal);

        root.addView(label("Opacity"));
        SeekBar op = new SeekBar(getContext());
        op.setMax(100);
        op.setProgress((int) (painter.getBrushOpacity() * 100));
        final TextView opVal = new TextView(getContext());
        opVal.setTextColor(Color.WHITE);
        opVal.setText((int) (painter.getBrushOpacity() * 100) + "%");

        op.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int v, boolean f) {
                painter.setBrushOpacity(v / 100f);
                opVal.setText(v + "%");
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });

        root.addView(op);
        root.addView(opVal);

        Button close = new Button(getContext());
        close.setText("Close");
        close.setMinHeight(dp(36));
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { d.dismiss(); }
        });
        root.addView(close);

        d.setContentView(root);
        d.show();
    }

    private void showFillDialog() {
        final Dialog d = new Dialog(getContext());

        Window w = d.getWindow();
        if (w != null) {
            if (android.os.Build.VERSION.SDK_INT >= 26)
                w.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                w.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);

            w.setLayout(dp(300), dp(250));
            w.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FF0D1520")));
        }

        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));
        root.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(getContext());
        title.setText("Flood Fill");
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView desc = new TextView(getContext());
        desc.setText("Tap anywhere on the canvas to fill that area with the current color.");
        desc.setTextColor(Color.parseColor("#FF8090A0"));
        desc.setTextSize(12);
        desc.setGravity(Gravity.CENTER);
        desc.setPadding(0, dp(8), 0, dp(16));
        root.addView(desc);

        LinearLayout colorRow = new LinearLayout(getContext());
        colorRow.setOrientation(LinearLayout.HORIZONTAL);
        colorRow.setGravity(Gravity.CENTER);

        final View preview = new View(getContext());
        preview.setLayoutParams(new LinearLayout.LayoutParams(dp(60), dp(40)));
        preview.setBackgroundColor(currentColor);

        TextView hex = new TextView(getContext());
        hex.setText(String.format("#%06X", (0xFFFFFF & currentColor)));
        hex.setTextColor(Color.WHITE);
        hex.setTextSize(14);
        hex.setPadding(dp(8), 0, 0, 0);
        hex.setGravity(Gravity.CENTER_VERTICAL);

        Button colorBtn = new Button(getContext());
        colorBtn.setText("Change Color");
        colorBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { showColorDialog(); }
        });

        colorRow.addView(preview);
        colorRow.addView(hex);
        colorRow.addView(colorBtn);

        TextView note = new TextView(getContext());
        note.setText("Tip: Use the color picker first, then come back here to fill!");
        note.setTextColor(Color.parseColor("#FF607080"));
        note.setTextSize(11);
        note.setPadding(0, dp(8), 0, dp(8));
        root.addView(colorRow);
        root.addView(note);

        Button closeBtn = new Button(getContext());
        closeBtn.setText("Got it!");
        closeBtn.setMinHeight(dp(36));
        closeBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { d.dismiss(); }
        });
        root.addView(closeBtn);

        d.setContentView(root);
        d.show();
    }

    private void showEyedropperDialog() {
        final Dialog d = new Dialog(getContext());

        Window w = d.getWindow();
        if (w != null) {
            if (android.os.Build.VERSION.SDK_INT >= 26)
                w.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                w.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);

            w.setLayout(dp(300), dp(200));
            w.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FF0D1520")));
        }

        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));
        root.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(getContext());
        title.setText("Eyedropper");
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView desc = new TextView(getContext());
        desc.setText("This feature requires tapping on the canvas.\n\nIn a future update, you can tap directly on the canvas while in any brush mode to pick the color at that point.");
        desc.setTextColor(Color.parseColor("#FF8090A0"));
        desc.setTextSize(12);
        desc.setGravity(Gravity.CENTER);
        desc.setPadding(0, dp(8), 0, dp(16));
        root.addView(desc);

        TextView currentColorText = new TextView(getContext());
        currentColorText.setText("Current color: #" + String.format("%06X", (0xFFFFFF & currentColor)));
        currentColorText.setTextColor(Color.WHITE);
        currentColorText.setTextSize(14);
        currentColorText.setGravity(Gravity.CENTER);
        root.addView(currentColorText);

        Button closeBtn = new Button(getContext());
        closeBtn.setText("Close");
        closeBtn.setMinHeight(dp(36));
        closeBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { d.dismiss(); }
        });
        root.addView(closeBtn);

        d.setContentView(root);
        d.show();
    }

    private void updatePreview(View v, int color) {
        int a = (int) (255 * painter.getBrushOpacity());
        v.setBackgroundColor(Color.argb(a, Color.red(color), Color.green(color), Color.blue(color)));
    }

    private TextView label(String t) {
        TextView tv = new TextView(getContext());
        tv.setTextColor(Color.parseColor("#FF8090A0"));
        tv.setText(t);
        tv.setTextSize(12);
        tv.setPadding(0, dp(4), 0, dp(2));
        return tv;
    }

    private int dp(int v) {
        return (int) (v * getContext().getResources().getDisplayMetrics().density);
    }
}
