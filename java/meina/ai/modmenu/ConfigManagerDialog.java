package meina.ai.modmenu;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import android.os.Bundle;
import android.graphics.drawable.*;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import java.util.List;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;
import android.content.ClipboardManager;

public class ConfigManagerDialog extends Dialog {

    private ConfigManager configManager;
    private FloatingModMenuService mService;
    private OnConfigSelectedListener listener;
    private List<ConfigManager.ConfigData> currentConfigs;
    private int sortMode = ConfigManager.SORT_DATE;
    private boolean sortReverse = true;
    private String searchQuery = "";

    private ListView listView;
    private ConfigAdapter adapter;
    private TextView countTv, sizeTv;
    private EditText searchInput;

    public interface OnConfigSelectedListener {
        void onConfigSelected(String name, ConfigManager.ConfigData data);
        void onConfigDeleted(String name);
    }

    public ConfigManagerDialog(Context ctx, ConfigManager cm) {
        super(ctx);
        configManager = cm;
        if (ctx instanceof FloatingModMenuService) {
            mService = (FloatingModMenuService) ctx;
        } else if (ctx instanceof ContextWrapper) {
            Context base = ((ContextWrapper) ctx).getBaseContext();
            if (base instanceof FloatingModMenuService) {
                mService = (FloatingModMenuService) base;
            }
        }
    }

    public void setOnConfigSelectedListener(OnConfigSelectedListener l) {
        listener = l;
    }

    protected void onCreate(Bundle b) {
        super.onCreate(b);

        Window win = getWindow();
        if (win != null) {
            win.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            if (android.os.Build.VERSION.SDK_INT >= 26)
                win.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                win.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);

            win.setLayout(dp(500), dp(650));
            win.setGravity(Gravity.CENTER);
        }

        LinearLayout blurWrapper = new LinearLayout(getContext());
        blurWrapper.setPadding(dp(16), dp(16), dp(16), dp(16));

        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackground(createBorderRect(Color.parseColor("#ED080B10"), Color.parseColor("#404D5B75"), 20, dp(1)));

        blurWrapper.addView(root, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        root.addView(createHeader());
        root.addView(createSearchBar());
        root.addView(createActionBar());

        listView = new ListView(getContext());
        listView.setDivider(null);
        listView.setDividerHeight(0);
        listView.setSelector(new ColorDrawable(Color.TRANSPARENT));
        listView.setClipToPadding(false);
        listView.setPadding(0, dp(8), 0, dp(8));
        
        adapter = new ConfigAdapter();
        listView.setAdapter(adapter);
        
        root.addView(listView, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        
        root.addView(createStatusBar());

        setContentView(blurWrapper);
        refreshList();
    }

    private LinearLayout createHeader() {
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(20), dp(16), dp(20), dp(12));

        TextView title = new TextView(getContext());
        title.setText("Config Studio");
        title.setTextColor(Color.parseColor("#FFFFFFFF"));
        title.setTextSize(22);
        title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        title.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        Button btnClose = new Button(getContext());
        btnClose.setText("X");
        btnClose.setTextColor(Color.parseColor("#FFA0AAB5"));
        btnClose.setTextSize(14);
        btnClose.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        btnClose.setBackground(createButtonState(Color.parseColor("#00000000"), Color.parseColor("#33FFFFFF"), 12));
        btnClose.setMinWidth(0);
        btnClose.setMinimumWidth(0);
        btnClose.setPadding(dp(12), dp(6), dp(12), dp(6));
        btnClose.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(32)));
        btnClose.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { dismiss(); }
        });

        row.addView(title);
        row.addView(btnClose);
        return row;
    }

    private LinearLayout createSearchBar() {
        LinearLayout wrapper = new LinearLayout(getContext());
        wrapper.setPadding(dp(20), 0, dp(20), dp(12));

        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(LinearLayout.HORIZONTAL);
        box.setGravity(Gravity.CENTER_VERTICAL);
        box.setBackground(createRoundRect(Color.parseColor("#1AFFFFFF"), 12));
        box.setPadding(dp(12), 0, dp(4), 0);

        searchInput = new EditText(getContext());
        searchInput.setHint("Search configs...");
        searchInput.setHintTextColor(Color.parseColor("#FF606875"));
        searchInput.setTextColor(Color.WHITE);
        searchInput.setTextSize(14);
        searchInput.setBackgroundColor(Color.TRANSPARENT);
        searchInput.setSingleLine(true);
        searchInput.setPadding(0, dp(10), 0, dp(10));
        searchInput.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        searchInput.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchQuery = s.toString();
                refreshList();
            }
            public void afterTextChanged(Editable s) {}
        });

        Button btnClear = new Button(getContext());
        btnClear.setText("CLEAR");
        btnClear.setTextColor(Color.parseColor("#FF8A95A5"));
        btnClear.setTextSize(10);
        btnClear.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        btnClear.setBackground(createButtonState(Color.TRANSPARENT, Color.parseColor("#22FFFFFF"), 8));
        btnClear.setPadding(dp(8), 0, dp(8), 0);
        btnClear.setMinWidth(0);
        btnClear.setMinimumWidth(0);
        btnClear.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(28)));
        btnClear.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { searchInput.setText(""); }
        });

        box.addView(searchInput);
        box.addView(btnClear);
        wrapper.addView(box, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return wrapper;
    }

    private HorizontalScrollView createActionBar() {
        HorizontalScrollView hsv = new HorizontalScrollView(getContext());
        hsv.setHorizontalScrollBarEnabled(false);
        hsv.setPadding(dp(16), 0, dp(16), dp(12));
        hsv.setClipToPadding(false);

        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(LinearLayout.HORIZONTAL);

        row.addView(createActionBtn("+ New", "#FF00D2FF", "#2600D2FF", new View.OnClickListener() {
            public void onClick(View v) { showNewConfigDialog(); }
        }));
        row.addView(createActionBtn("Import", "#FFFFFFFF", "#1AFFFFFF", new View.OnClickListener() {
            public void onClick(View v) { importFromClipboard(); }
        }));
        row.addView(createActionBtn("Restore", "#FFFFFFFF", "#1AFFFFFF", new View.OnClickListener() {
            public void onClick(View v) { showRestoreBackupDialog(); }
        }));
        row.addView(createActionBtn("Backup All", "#FFFFFFFF", "#1AFFFFFF", new View.OnClickListener() {
            public void onClick(View v) { 
                if (configManager.createFullBackup(null)) {
                    toast("Created full ZIP backup successfully!");
                } else {
                    toast("Failed to create backup.");
                }
            }
        }));
        row.addView(createActionBtn("Export All", "#FFFFFFFF", "#1AFFFFFF", new View.OnClickListener() {
            public void onClick(View v) { showExportAllDialog(); }
        }));
        row.addView(createActionBtn("Sort", "#FFFFFFFF", "#1AFFFFFF", new View.OnClickListener() {
            public void onClick(View v) { showSortDialog(); }
        }));

        hsv.addView(row);
        return hsv;
    }

    private View createActionBtn(String text, String textColor, String bgColor, View.OnClickListener l) {
        Button b = new Button(getContext());
        b.setText(text);
        b.setTextColor(Color.parseColor(textColor));
        b.setTextSize(11);
        b.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        b.setAllCaps(false);
        b.setBackground(createButtonState(Color.parseColor(bgColor), Color.parseColor("#33FFFFFF"), 16));
        b.setPadding(dp(16), dp(6), dp(16), dp(6));
        b.setMinWidth(0);
        b.setMinimumWidth(0);
        
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(32));
        lp.setMargins(dp(4), 0, dp(4), 0);
        b.setLayoutParams(lp);
        b.setOnClickListener(l);
        return b;
    }

    private LinearLayout createStatusBar() {
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setBackgroundColor(Color.parseColor("#33000000"));
        row.setPadding(dp(20), dp(12), dp(20), dp(12));

        countTv = new TextView(getContext());
        countTv.setTextColor(Color.parseColor("#FF7A8595"));
        countTv.setTextSize(11);
        countTv.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        sizeTv = new TextView(getContext());
        sizeTv.setTextColor(Color.parseColor("#FF7A8595"));
        sizeTv.setTextSize(11);
        sizeTv.setGravity(Gravity.END);

        row.addView(countTv);
        row.addView(sizeTv);
        return row;
    }

    private void refreshList() {
        List<ConfigManager.ConfigData> configs;
        if (searchQuery.isEmpty()) {
            configs = configManager.listConfigsWithData(sortMode, sortReverse);
        } else {
            List<String> names = configManager.searchConfigs(searchQuery);
            configs = new ArrayList<ConfigManager.ConfigData>();
            for (String name : names) {
                ConfigManager.ConfigData data = configManager.loadConfig(name);
                if (data != null) configs.add(data);
            }
        }
        currentConfigs = configs;
        if (adapter != null) adapter.notifyDataSetChanged();
        
        int count = configManager.getConfigCount();
        long size = configManager.getTotalConfigsSize();
        if (countTv != null) countTv.setText(count + " config" + (count != 1 ? "s" : ""));
        if (sizeTv != null) sizeTv.setText(formatSize(size));
    }

    private class ConfigAdapter extends BaseAdapter {
        public int getCount() { return currentConfigs != null ? currentConfigs.size() : 0; }
        public Object getItem(int p) { return currentConfigs.get(p); }
        public long getItemId(int p) { return p; }

        public View getView(final int pos, View cv, ViewGroup parent) {
            if (cv == null) {
                LinearLayout wrapper = new LinearLayout(getContext());
                wrapper.setPadding(dp(20), dp(6), dp(20), dp(6));

                LinearLayout card = new LinearLayout(getContext());
                card.setOrientation(LinearLayout.VERTICAL);
                card.setBackground(createBorderRect(Color.parseColor("#FF171C26"), Color.parseColor("#FF252B3A"), 16, dp(1)));
                card.setPadding(dp(16), dp(16), dp(16), dp(16));

                LinearLayout topRow = new LinearLayout(getContext());
                topRow.setOrientation(LinearLayout.HORIZONTAL);
                topRow.setGravity(Gravity.CENTER_VERTICAL);
                
                TextView title = new TextView(getContext());
                title.setTextColor(Color.WHITE);
                title.setTextSize(16);
                title.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
                title.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

                Button btnAction = new Button(getContext());
                btnAction.setText("...");
                btnAction.setTextColor(Color.parseColor("#FF8A95A5"));
                btnAction.setTextSize(16);
                btnAction.setBackground(createButtonState(Color.TRANSPARENT, Color.parseColor("#1AFFFFFF"), 8));
                btnAction.setPadding(dp(8), dp(0), dp(8), dp(4));
                btnAction.setMinWidth(0);
                btnAction.setMinimumWidth(0);
                btnAction.setLayoutParams(new LinearLayout.LayoutParams(dp(40), dp(32)));

                topRow.addView(title);
                topRow.addView(btnAction);

                TextView desc = new TextView(getContext());
                desc.setTextColor(Color.parseColor("#FFA0AAB5"));
                desc.setTextSize(12);
                desc.setPadding(0, dp(4), 0, dp(8));

                LinearLayout tagsRow = new LinearLayout(getContext());
                tagsRow.setOrientation(LinearLayout.HORIZONTAL);
                
                TextView tagFeats = createTagLabel("");
                TextView tagDate = createTagLabel("");

                tagsRow.addView(tagFeats);
                tagsRow.addView(tagDate);

                card.addView(topRow);
                card.addView(desc);
                card.addView(tagsRow);
                
                wrapper.addView(card, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                cv = wrapper;
                
                cv.setTag(new Object[]{title, desc, tagFeats, tagDate, btnAction, card});
            }

            Object[] views = (Object[]) cv.getTag();
            TextView title = (TextView) views[0];
            TextView desc = (TextView) views[1];
            TextView tagFeats = (TextView) views[2];
            TextView tagDate = (TextView) views[3];
            Button btnAction = (Button) views[4];
            LinearLayout card = (LinearLayout) views[5];

            final ConfigManager.ConfigData data = currentConfigs.get(pos);

            title.setText(data.name);
            if (data.description == null || data.description.trim().isEmpty()) {
                desc.setVisibility(View.GONE);
            } else {
                desc.setVisibility(View.VISIBLE);
                desc.setText(data.description);
            }

            tagFeats.setText(data.featureCount + " Features");
            tagDate.setText("Used: " + formatDate(data.lastUsed));

            btnAction.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { showConfigOptionsDialog(data.name); }
            });

            card.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    if (listener != null) listener.onConfigSelected(data.name, data);
                    configManager.setLastUsed(data.name);
                    dismiss();
                }
            });

            return cv;
        }
    }

    private TextView createTagLabel(String text) {
        TextView tv = new TextView(getContext());
        tv.setText(text);
        tv.setTextColor(Color.parseColor("#FF00D2FF"));
        tv.setTextSize(10);
        tv.setBackground(createRoundRect(Color.parseColor("#1A00D2FF"), 8));
        tv.setPadding(dp(8), dp(4), dp(8), dp(4));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 0, dp(8), 0);
        tv.setLayoutParams(lp);
        return tv;
    }

    private void showConfigOptionsDialog(final String name) {
        AlertDialog.Builder b = new AlertDialog.Builder(getContext(), android.R.style.Theme_DeviceDefault_Dialog_Alert);
        b.setTitle("Manage: " + name);
        String[] opts = { "Load", "Update", "Rename", "Duplicate", "Backup", "Export / Copy", "Delete" };
        b.setItems(opts, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int w) {
                switch(w) {
                    case 0:
                        if (listener != null) listener.onConfigSelected(name, configManager.loadConfig(name));
                        configManager.setLastUsed(name);
                        dismiss();
                        break;
                    case 1:
                        if (mService != null) mService.executeUpdateConfig(name);
                        toast("Updated: " + name);
                        refreshList();
                        break;
                    case 2: showRenameDialog(name); break;
                    case 3: showDuplicateDialog(name); break;
                    case 4:
                        if (configManager.createBackup(name)) toast("Backup created!");
                        else toast("Backup failed.");
                        break;
                    case 5: showExportConfigDialog(name); break;
                    case 6: showDeleteConfirm(name); break;
                }
            }
        });
        showModernAlertDialog(b.create());
    }

    private void showExportAllDialog() {
        try {
            String content = configManager.exportAllConfigsToString();
            showCopyableTextDialog("Export All Configs", content);
        } catch (JSONException e) {
            toast("Export failed: " + e.getMessage());
        }
    }

    private void showExportConfigDialog(String name) {
        try {
            String content = configManager.exportConfigToString(name);
            showCopyableTextDialog("Export: " + name, content);
        } catch (JSONException e) {
            toast("Export failed: " + e.getMessage());
        }
    }

    private void showCopyableTextDialog(String titleStr, final String content) {
        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(dp(20), dp(20), dp(20), dp(20));

        ScrollView sv = new ScrollView(getContext());
        sv.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(200)));
        TextView tv = new TextView(getContext());
        tv.setText(content != null ? content : "Error");
        tv.setTextColor(Color.WHITE);
        tv.setTextSize(10);
        tv.setTypeface(Typeface.MONOSPACE);
        sv.addView(tv);
        layout.addView(sv);

        AlertDialog.Builder b = new AlertDialog.Builder(getContext(), android.R.style.Theme_DeviceDefault_Dialog_Alert);
        b.setTitle(titleStr);
        b.setView(layout);
        b.setPositiveButton("Close", null);
        b.setNeutralButton("Copy to Clipboard", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int w) {
                ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                if (clipboard != null) {
                    clipboard.setPrimaryClip(ClipData.newPlainText("ConfigData", content));
                    toast("Copied to clipboard!");
                }
            }
        });
        showModernAlertDialog(b.create());
    }

    private void importFromClipboard() {
        ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard != null && clipboard.hasPrimaryClip()) {
            ClipData.Item item = clipboard.getPrimaryClip().getItemAt(0);
            if (item != null && item.getText() != null) {
                String text = item.getText().toString().trim();
                if (text.startsWith("{")) {
                    try {
                        JSONObject obj = new JSONObject(text);
                        configManager.importConfig(obj);
                        toast("Config imported perfectly!");
                        refreshList();
                        return;
                    } catch (Exception e) {}
                } else if (text.startsWith("[")) {
                     try {
                        org.json.JSONArray arr = new org.json.JSONArray(text);
                        configManager.importConfigs(arr);
                        toast("Configs imported perfectly!");
                        refreshList();
                        return;
                     } catch (Exception e) {}
                }
            }
        }
        toast("No valid JSON config found in clipboard.");
    }

    private void showRestoreBackupDialog() {
        final List<ConfigManager.BackupInfo> backups = configManager.listBackups();
        if (backups.isEmpty()) {
            toast("No backups found.");
            return;
        }
        String[] items = new String[backups.size()];
        for (int i = 0; i < backups.size(); i++) {
            ConfigManager.BackupInfo bi = backups.get(i);
            items[i] = bi.name + "\n(" + formatSize(bi.size) + " - " + formatFullDate(bi.date) + ")";
        }

        AlertDialog.Builder b = new AlertDialog.Builder(getContext(), android.R.style.Theme_DeviceDefault_Dialog_Alert);
        b.setTitle("Restore Backup");
        b.setItems(items, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int w) {
                ConfigManager.BackupInfo bi = backups.get(w);
                if (bi.name.endsWith(".json")) {
                    if (configManager.restoreBackup(bi.path)) {
                        toast("Restored " + bi.name);
                        refreshList();
                    } else {
                        toast("Failed to restore.");
                    }
                } else if (bi.name.endsWith(".zip")) {
                    toast("Zip restore is not fully supported via UI yet.");
                }
            }
        });
        b.setNegativeButton("Cancel", null);
        showModernAlertDialog(b.create());
    }

    private void showNewConfigDialog() {
        final EditText input = createModernInput("Config Name");
        LinearLayout l = new LinearLayout(getContext());
        l.setPadding(dp(20), dp(10), dp(20), dp(0));
        l.addView(input, new LinearLayout.LayoutParams(-1, -2));

        AlertDialog.Builder b = new AlertDialog.Builder(getContext(), android.R.style.Theme_DeviceDefault_Dialog_Alert);
        b.setTitle("New Config");
        b.setView(l);
        b.setPositiveButton("Create", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int w) {
                String name = input.getText().toString().trim();
                if (!name.isEmpty() && !configManager.configExists(name)) {
                    if (mService != null) mService.executeSaveConfig(name, "");
                    refreshList();
                    toast("Created: " + name);
                } else {
                    toast("Invalid or duplicate name.");
                }
            }
        });
        b.setNegativeButton("Cancel", null);
        showModernAlertDialog(b.create());
    }

    private void showRenameDialog(final String oldName) {
        final EditText input = createModernInput(oldName);
        input.setText(oldName);
        input.setSelectAllOnFocus(true);
        LinearLayout l = new LinearLayout(getContext());
        l.setPadding(dp(20), dp(10), dp(20), dp(0));
        l.addView(input, new LinearLayout.LayoutParams(-1, -2));

        AlertDialog.Builder b = new AlertDialog.Builder(getContext(), android.R.style.Theme_DeviceDefault_Dialog_Alert);
        b.setTitle("Rename Config");
        b.setView(l);
        b.setPositiveButton("Rename", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int w) {
                String n = input.getText().toString().trim();
                if (!n.isEmpty() && configManager.renameConfig(oldName, n)) {
                    refreshList();
                    toast("Renamed to " + n);
                } else toast("Rename failed.");
            }
        });
        b.setNegativeButton("Cancel", null);
        showModernAlertDialog(b.create());
    }

    private void showDuplicateDialog(final String name) {
        final EditText input = createModernInput(name + "_copy");
        input.setText(name + "_copy");
        input.setSelectAllOnFocus(true);
        LinearLayout l = new LinearLayout(getContext());
        l.setPadding(dp(20), dp(10), dp(20), dp(0));
        l.addView(input, new LinearLayout.LayoutParams(-1, -2));

        AlertDialog.Builder b = new AlertDialog.Builder(getContext(), android.R.style.Theme_DeviceDefault_Dialog_Alert);
        b.setTitle("Duplicate Config");
        b.setView(l);
        b.setPositiveButton("Duplicate", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int w) {
                String n = input.getText().toString().trim();
                if (!n.isEmpty() && configManager.duplicateConfig(name, n)) {
                    refreshList();
                    toast("Duplicated to " + n);
                } else toast("Duplicate failed.");
            }
        });
        b.setNegativeButton("Cancel", null);
        showModernAlertDialog(b.create());
    }

    private void showDeleteConfirm(final String name) {
        AlertDialog.Builder b = new AlertDialog.Builder(getContext(), android.R.style.Theme_DeviceDefault_Dialog_Alert);
        b.setTitle("Delete Config");
        b.setMessage("Are you sure you want to delete '" + name + "'?");
        b.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int w) {
                configManager.deleteConfig(name);
                if (listener != null) listener.onConfigDeleted(name);
                refreshList();
                toast("Deleted.");
            }
        });
        b.setNegativeButton("Cancel", null);
        showModernAlertDialog(b.create());
    }

    private void showSortDialog() {
        String[] opts = {"Name (A-Z)", "Name (Z-A)", "Newest First", "Oldest First", "Largest First", "Smallest First"};
        AlertDialog.Builder b = new AlertDialog.Builder(getContext(), android.R.style.Theme_DeviceDefault_Dialog_Alert);
        b.setTitle("Sort By");
        b.setItems(opts, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int w) {
                switch(w) {
                    case 0: sortMode = ConfigManager.SORT_NAME; sortReverse = false; break;
                    case 1: sortMode = ConfigManager.SORT_NAME; sortReverse = true; break;
                    case 2: sortMode = ConfigManager.SORT_DATE; sortReverse = true; break;
                    case 3: sortMode = ConfigManager.SORT_DATE; sortReverse = false; break;
                    case 4: sortMode = ConfigManager.SORT_SIZE; sortReverse = true; break;
                    case 5: sortMode = ConfigManager.SORT_SIZE; sortReverse = false; break;
                }
                refreshList();
            }
        });
        showModernAlertDialog(b.create());
    }

    private void showModernAlertDialog(AlertDialog d) {
        if (d.getWindow() != null) {
            if (android.os.Build.VERSION.SDK_INT >= 26)
                d.getWindow().setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            else
                d.getWindow().setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);
        }
        d.show();
    }

    private EditText createModernInput(String hint) {
        EditText et = new EditText(getContext());
        et.setHint(hint);
        et.setSingleLine(true);
        et.setTextColor(Color.WHITE);
        return et;
    }

    private Drawable createRoundRect(int color, float radius) {
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(color);
        gd.setCornerRadius(dp(radius));
        return gd;
    }

    private Drawable createBorderRect(int fill, int border, float radius, int strokeW) {
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(fill);
        gd.setStroke(strokeW, border);
        gd.setCornerRadius(dp(radius));
        return gd;
    }

    private Drawable createButtonState(int normal, int pressed, float radius) {
        StateListDrawable states = new StateListDrawable();
        states.addState(new int[]{android.R.attr.state_pressed}, createRoundRect(pressed, radius));
        states.addState(new int[]{}, createRoundRect(normal, radius));
        return states;
    }

    private void toast(String msg) {
        Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
    }

    private String formatDate(long ts) {
        if (ts == 0) return "Never";
        return new SimpleDateFormat("MMM dd, HH:mm").format(new Date(ts));
    }

    private String formatFullDate(long ts) {
        if (ts == 0) return "Never";
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(ts));
    }

    private String formatSize(long bytes) {
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return String.format("%.1f KB", bytes / 1024.0f);
        return String.format("%.2f MB", bytes / (1024.0f * 1024.0f));
    }

    private int dp(float v) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, getContext().getResources().getDisplayMetrics());
    }
}
