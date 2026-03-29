package meina.ai.modmenu;

import android.content.Context;
import android.os.Environment;

import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;

public class ConfigManager {

    private Context ctx;
    private File configDir;
    private File lastConfigFile;

    public static class ConfigData {
        public String name;
        public String description;
        public HashMap<Integer,String> features;
        public long lastUsed;
    }

    public ConfigManager(Context c) {
        ctx = c;

        configDir = new File(
                ctx.getExternalFilesDir(null),
                "configs"
        );

        if (!configDir.exists())
            configDir.mkdirs();

        lastConfigFile = new File(configDir, "last.txt");
    }

    private File getFile(String name) {
        return new File(configDir, name + ".json");
    }

    // ---------- SAVE ----------
    public void saveConfig(String name, String desc,
                           HashMap<Integer,String> feats) {

        try {

            JSONObject root = new JSONObject();
            root.put("description", desc);
            root.put("lastUsed", System.currentTimeMillis());

            JSONObject f = new JSONObject();
            for (Integer k : feats.keySet())
                f.put(String.valueOf(k), feats.get(k));

            root.put("features", f);

            FileOutputStream fos = new FileOutputStream(getFile(name));
            fos.write(root.toString(4).getBytes());
            fos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- LOAD ----------
    public ConfigData loadConfig(String name) {

        ConfigData d = new ConfigData();
        d.name = name;

        try {

            File f = getFile(name);
            BufferedReader br = new BufferedReader(new FileReader(f));

            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null)
                sb.append(line);

            br.close();

            JSONObject json = new JSONObject(sb.toString());

            d.description = json.getString("description");
            d.lastUsed = json.optLong("lastUsed",0);

            JSONObject feats = json.getJSONObject("features");

            d.features = new HashMap<>();

            Iterator<String> it = feats.keys();
            while (it.hasNext()) {

                String k = it.next();
                d.features.put(Integer.parseInt(k),
                        feats.getString(k));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return d;
    }

    // ---------- LIST ----------
    public List<String> listConfigs() {

        List<String> out = new ArrayList<>();

        File[] files = configDir.listFiles();
        if (files == null) return out;

        for (File f : files) {

            if (f.getName().endsWith(".json")) {

                out.add(f.getName().replace(".json",""));
            }
        }

        return out;
    }

    // ---------- DELETE ----------
    public void deleteConfig(String name) {
        getFile(name).delete();
    }

    // ---------- LAST USED ----------
    public void setLastUsed(String name) {

        try {
            FileOutputStream fos = new FileOutputStream(lastConfigFile);
            fos.write(name.getBytes());
            fos.close();
        } catch (Exception e) {}
    }

    public String getLastUsed() {

        try {
            BufferedReader br = new BufferedReader(
                    new FileReader(lastConfigFile));

            String s = br.readLine();
            br.close();
            return s;

        } catch (Exception e) {
            return null;
        }
    }

    public void importConfig(JSONObject obj) {

    try {

        String name = obj.getString("name");
        String desc = obj.optString("description", "");

        JSONObject feats = obj.getJSONObject("features");

        HashMap<Integer,String> map = new HashMap<>();

        for (Iterator<String> it = feats.keys(); it.hasNext();) {

            String key = it.next();
            map.put(Integer.parseInt(key), feats.getString(key));
        }

        saveConfig(name, desc, map);

    } catch (Exception ignored) {}
}

    public JSONObject exportConfig(String name) {

    ConfigData d = loadConfig(name);
    if (d == null) return null;

    JSONObject obj = new JSONObject();

    try {

        obj.put("name", name);
        obj.put("description", d.description);

        JSONObject feats = new JSONObject();

        for (HashMap.Entry<Integer,String> e : d.features.entrySet()) {
            feats.put(String.valueOf(e.getKey()), e.getValue());
        }

        obj.put("features", feats);

    } catch (Exception ignored) {}

    return obj;
}

}
