package meina.ai.modmenu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * Lazy feature list adapter — creates widget Views on demand as the user scrolls.
 * Replaces the old "build all 1000 views upfront in a LinearLayout" pattern.
 *
 * Only the ~8-12 items visible on screen exist in memory at any time.
 * When items scroll off screen, getView() is called again for new positions.
 *
 * All widget creation is still handled by FloatingModMenuService factory methods,
 * preserving 100% of the original logic and appearance.
 */
public class FeatureListAdapter extends BaseAdapter {

    // -----------------------------------------------------------------------
    // Parsed item types — mirroring featureList() switch cases
    // -----------------------------------------------------------------------
    public static final int TYPE_TOGGLE        = 0;
    public static final int TYPE_SEEKBAR       = 1;
    public static final int TYPE_BUTTON        = 2;
    public static final int TYPE_BUTTON_ONOFF  = 3;
    public static final int TYPE_SPINNER       = 4;
    public static final int TYPE_INPUT_TEXT    = 5;
    public static final int TYPE_INPUT_FLOAT   = 6;
    public static final int TYPE_INPUT_VALUE   = 7;
    public static final int TYPE_CHECKBOX      = 8;
    public static final int TYPE_RADIO         = 9;
    public static final int TYPE_COLLAPSE      = 10;
    public static final int TYPE_BUTTON_LINK   = 11;
    public static final int TYPE_CATEGORY      = 12;
    public static final int TYPE_RICH_TEXT     = 13;
    public static final int TYPE_RICH_WEB      = 14;
    public static final int TYPE_INFO_PANEL    = 15;
    public static final int TYPE_PLAY_MUSIC    = 16;
    public static final int TYPE_COLOR_PICKER  = 17;
    public static final int TYPE_SPINNER_ICON  = 18;
    public static final int TYPE_MODEL_VIEWER  = 19;
    private static final int TYPE_COUNT        = 20;

    // -----------------------------------------------------------------------
    // Item data — parsed once upfront (cheap, no Views involved)
    // -----------------------------------------------------------------------
    public static class FeatureItem {
        public int    type;
        public int    featNum;
        public String featName;
        public String raw;          // original feature string kept for complex parsing
        public boolean switchedOn;
        public int    min, max;
        public String extra1, extra2, extra3, extra4; // spinner list, radio group, etc.
        public boolean hasInfo;
        public String info;
        // For collapse items
        public boolean isCollapse;
        public String collapseName;
        // Sub-items belonging to this collapse section (lazy)
        public List<FeatureItem> children;
    }

    // -----------------------------------------------------------------------
    // Fields
    // -----------------------------------------------------------------------
    private final FloatingModMenuService service;
    private final List<FeatureItem> items;

    // Tracks which Collapse sections are currently expanded
    private final List<Integer> expandedCollapseIndices = new ArrayList<>();

    // The "flat" visible list derived from items + expanded children
    private List<FeatureItem> visibleItems = new ArrayList<>();

    // -----------------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------------
    public FeatureListAdapter(FloatingModMenuService service, String[] features) {
        this.service = service;
        this.items   = parseFeatures(features);
        rebuildVisible();
    }

    // -----------------------------------------------------------------------
    // Parse raw feature strings into FeatureItem data objects (NO View creation)
    // -----------------------------------------------------------------------
    private List<FeatureItem> parseFeatures(String[] features) {
        List<FeatureItem> result = new ArrayList<>();
        int subFeat = 0;
        FeatureItem currentCollapse = null; // current open collapse bucket

        for (int i = 0; i < features.length; i++) {
            String feature = features[i];
            boolean switchedOn = false;

            if (feature.contains("True_")) {
                switchedOn = true;
                feature   = feature.replaceFirst("True_", "");
            }

            boolean isCollapseAdd = false;
            if (feature.contains("CollapseAdd_")) {
                isCollapseAdd = true;
                feature = feature.replaceFirst("CollapseAdd_", "");
            }

            // ── Derive featNum ────────────────────────────────────────────
            String[] str = feature.split("_");
            int featNum;
            if (android.text.TextUtils.isDigitsOnly(str[0]) ||
                    str[0].matches("-[0-9]*")) {
                featNum = Integer.parseInt(str[0]);
                feature = feature.replaceFirst(str[0] + "_", "");
                subFeat++;
            } else {
                featNum = i - subFeat;
            }

            String[] parts = feature.split("_");

            FeatureItem item = new FeatureItem();
            item.featNum    = featNum;
            item.switchedOn = switchedOn;
            item.raw        = feature;

            switch (parts[0]) {
                case "Toggle":
                    item.type     = TYPE_TOGGLE;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    break;

                case "SeekBar":
                    item.type     = TYPE_SEEKBAR;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    item.min      = parts.length > 2 ? safeInt(parts[2]) : 0;
                    item.max      = parts.length > 3 ? safeInt(parts[3]) : 100;
                    break;

                case "Button":
                    item.type     = TYPE_BUTTON;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    break;

                case "ButtonOnOff":
                    item.type     = TYPE_BUTTON_ONOFF;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    break;

                case "Spinner":
                    item.type     = TYPE_SPINNER;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    item.extra1   = parts.length > 2 ? parts[2] : "";
                    break;

                case "InputText":
                    item.type     = TYPE_INPUT_TEXT;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    break;

                case "InputFloat":
                    item.type     = TYPE_INPUT_FLOAT;
                    item.featName = parts.length > 1 ?
                            (parts.length == 3 ? parts[2] : parts[1]) : "";
                    item.min      = parts.length == 3 ? safeInt(parts[1]) : 0;
                    break;

                case "InputValue":
                    item.type     = TYPE_INPUT_VALUE;
                    item.featName = parts.length > 1 ?
                            (parts.length == 3 ? parts[2] : parts[1]) : "";
                    item.min      = parts.length == 3 ? safeInt(parts[1]) : 0;
                    break;

                case "CheckBox":
                    item.type     = TYPE_CHECKBOX;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    item.hasInfo  = parts.length == 3;
                    item.extra1   = parts.length == 3 ? parts[2] : "";
                    break;

                case "RadioButton":
                    item.type     = TYPE_RADIO;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    item.extra1   = parts.length > 2 ? parts[2] : "";
                    break;

                case "Collapse":
                    item.type         = TYPE_COLLAPSE;
                    item.featName     = joinFrom(parts, 1);
                    item.isCollapse   = true;
                    item.collapseName = item.featName;
                    item.children     = new ArrayList<>();
                    subFeat++;
                    currentCollapse   = item;  // future CollapseAdd items belong here
                    break;

                case "ButtonLink":
                    item.type     = TYPE_BUTTON_LINK;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    item.extra1   = parts.length > 2 ? parts[2] : "";
                    subFeat++;
                    break;

                case "Category":
                    item.type     = TYPE_CATEGORY;
                    item.featName = joinFrom(parts, 1);
                    subFeat++;
                    break;

                case "RichTextView":
                    item.type     = TYPE_RICH_TEXT;
                    item.featName = joinFrom(parts, 1);
                    subFeat++;
                    break;

                case "RichWebView":
                    item.type     = TYPE_RICH_WEB;
                    item.featName = joinFrom(parts, 1);
                    subFeat++;
                    break;

                case "ParsastInfoPanel":
                    item.type = TYPE_INFO_PANEL;
                    break;

                case "playMusic":
                    item.type     = TYPE_PLAY_MUSIC;
                    item.featName = joinFrom(parts, 1);
                    break;

                case "ColorPicker":
                    item.type     = TYPE_COLOR_PICKER;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    item.min      = parts.length > 2 ? safeInt(parts[2]) : 0;
                    item.max      = parts.length > 3 ? safeInt(parts[3]) : 0;
                    item.extra1   = parts.length > 4 ? parts[4] : "0";
                    item.extra2   = parts.length > 5 ? parts[5] : "0";
                    subFeat++;
                    break;

                case "SpinnerIcon":
                    item.type     = TYPE_SPINNER_ICON;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    item.extra1   = parts.length > 2 ? parts[2] : "";
                    break;

                case "ModelViewer":
                    item.type     = TYPE_MODEL_VIEWER;
                    item.featName = parts.length > 1 ? parts[1] : "";
                    item.extra1   = parts.length > 2 ? parts[2] : "";
                    break;

                default:
                    // Unknown type — skip silently
                    continue;
            }

            if (isCollapseAdd) {
                if (currentCollapse != null && currentCollapse.children != null) {
                    currentCollapse.children.add(item);
                }
            } else {
                result.add(item);
            }
        }
        return result;
    }

    public List<FeatureItem> getItems() {
        return items;
    }

    // -----------------------------------------------------------------------
    // Rebuild the flat "visible" list whenever collapse state changes
    // -----------------------------------------------------------------------
    private void rebuildVisible() {
        visibleItems = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            FeatureItem item = items.get(i);
            visibleItems.add(item);
            if (item.isCollapse && expandedCollapseIndices.contains(i)
                    && item.children != null) {
                visibleItems.addAll(item.children);
            }
        }
    }

    public void toggleCollapse(int topLevelIndex) {
        if (expandedCollapseIndices.contains(topLevelIndex)) {
            expandedCollapseIndices.remove(Integer.valueOf(topLevelIndex));
        } else {
            expandedCollapseIndices.add(topLevelIndex);
        }
        rebuildVisible();
        notifyDataSetChanged();
    }

    // -----------------------------------------------------------------------
    // BaseAdapter overrides
    // -----------------------------------------------------------------------
    @Override public int getCount()                  { return visibleItems.size(); }
    @Override public FeatureItem getItem(int pos)    { return visibleItems.get(pos); }
    @Override public long getItemId(int pos)         { return pos; }
    @Override public int getViewTypeCount()          { return TYPE_COUNT; }
    @Override public int getItemViewType(int pos)    { return visibleItems.get(pos).type; }

    /**
     * getView() is called by ListView ONLY for currently-visible rows.
     * We intentionally do NOT reuse convertView for complex widget types
     * (SeekBars, Switches, etc.) that carry stateful listeners tied to
     * specific featNum values. We DO reuse simple static views (Category headers).
     *
     * Even without reuse, this is dramatically better than the original
     * approach because only ~10 views exist at any time instead of 1000.
     */
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        FeatureItem item = visibleItems.get(position);

        // Delegate to source-of-truth factory methods in FloatingModMenuService
        return buildView(item, position);
    }

    /** Route each item type to the correct FloatingModMenuService factory method. */
    private View buildView(FeatureItem item, int position) {
        switch (item.type) {

            case TYPE_TOGGLE:
                return service.Switch(item.featNum, item.featName, item.switchedOn);

            case TYPE_SEEKBAR:
                return service.SeekBar(item.featNum, item.featName, item.min, item.max);

            case TYPE_BUTTON:
                return service.Button(item.featNum, item.featName);

            case TYPE_BUTTON_ONOFF:
                return service.ButtonOnOff(item.featNum, item.featName, item.switchedOn);

            case TYPE_SPINNER: {
                LinearLayout ll = new LinearLayout(service);
                ll.setOrientation(LinearLayout.VERTICAL);
                ll.addView(service.RichTextView(item.featName));
                ll.addView(service.Spinner(item.featNum, item.featName, item.extra1));
                return ll;
            }
            case TYPE_INPUT_TEXT:
                return service.InputText(item.featNum, item.featName);

            case TYPE_INPUT_FLOAT:
                return service.FloatField(item.featNum, item.featName, true, item.min);

            case TYPE_INPUT_VALUE:
                return service.InputValue(item.featNum, item.featName, item.min);

            case TYPE_CHECKBOX:
                return service.CheckBox(item.featNum, item.featName,
                        item.switchedOn, item.extra1, item.hasInfo);

            case TYPE_RADIO:
                return service.RadioButton(item.featNum, item.featName, item.extra1);

            case TYPE_COLLAPSE: {
                // Find this item's index in the top-level items list for toggle tracking
                final int topIndex = items.indexOf(item);
                final boolean expanded = expandedCollapseIndices.contains(topIndex);
                return service.CollapseHeader(item.featName, expanded, new Runnable() {
                    @Override public void run() { toggleCollapse(topIndex); }
                });
            }
            case TYPE_BUTTON_LINK:
                return service.ButtonLink(item.featName, item.extra1);

            case TYPE_CATEGORY:
                return service.Category(item.featName);

            case TYPE_RICH_TEXT:
                return service.RichTextView(item.featName);

            case TYPE_RICH_WEB:
                return service.RichWebView(item.featName);

            case TYPE_INFO_PANEL:
                return service.ParsastInfoPanel();

            case TYPE_PLAY_MUSIC:
                return service.addButton(item.featNum, item.featName);

            case TYPE_COLOR_PICKER:
                return service.ColorPicker(item.featNum, item.featName,
                        item.min, item.max,
                        safeInt(item.extra1), safeInt(item.extra2));

            case TYPE_SPINNER_ICON: {
                LinearLayout ll = new LinearLayout(service);
                ll.setOrientation(LinearLayout.VERTICAL);
                ll.addView(service.RichTextView(item.featName));
                ll.addView(service.createIconSpinner(item.featNum,
                        item.featName, item.extra1));
                return ll;
            }
            case TYPE_MODEL_VIEWER:
                return service.createModelViewerItem(
                        item.featNum, item.featName, item.extra1);

            default:
                return new android.widget.TextView(service);
        }
    }

    // -----------------------------------------------------------------------
    // Helpers
    // -----------------------------------------------------------------------
    private static int safeInt(String s) {
        try { return Integer.parseInt(s); }
        catch (Exception e) { return 0; }
    }

    /** Join parts[from..end] with "_" — used for names that may contain underscores. */
    private static String joinFrom(String[] parts, int from) {
        if (parts.length <= from) return "";
        if (parts.length == from + 1) return parts[from];
        StringBuilder sb = new StringBuilder(parts[from]);
        for (int i = from + 1; i < parts.length; i++) {
            sb.append('_').append(parts[i]);
        }
        return sb.toString();
    }
}
