package meina.ai.modmenu;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONException;

public class ConfigManager {

    private Context ctx;
    private File configDir;
    private File lastConfigFile;
    private File backupDir;

    public static final int SORT_NAME = 0;
    public static final int SORT_DATE = 1;
    public static final int SORT_SIZE = 2;

    public static class ConfigData {
        public String name;
        public String description;
        public HashMap<Integer, String> features;
        public long lastUsed;
        public long createdAt;
        public int featureCount;
    }

    public static class BackupInfo {
        public String name;
        public String path;
        public long date;
        public long size;
    }

    public ConfigManager(Context c) {
        ctx = c;

        configDir = new File(
                ctx.getExternalFilesDir(null),
                "configs"
        );

        if (!configDir.exists())
            configDir.mkdirs();

        backupDir = new File(
                ctx.getExternalFilesDir(null),
                "backups"
        );

        if (!backupDir.exists())
            backupDir.mkdirs();

        lastConfigFile = new File(configDir, "last.txt");
    }

    private File getFile(String name) {
        return new File(configDir, name + ".json");
    }

    public File getConfigDir() {
        return configDir;
    }

    public File getBackupDir() {
        return backupDir;
    }

    public void saveConfig(String name, String desc,
                         HashMap<Integer, String> feats) {

        try {
            name = sanitizeName(name);

            JSONObject root = new JSONObject();
            root.put("name", name);
            root.put("description", desc);
            root.put("lastUsed", System.currentTimeMillis());
            root.put("createdAt", System.currentTimeMillis());
            root.put("version", "2.0");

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

    public ConfigData loadConfig(String name) {

        ConfigData d = new ConfigData();
        d.name = name;

        try {
            File f = getFile(name);
            if (!f.exists()) return null;

            BufferedReader br = new BufferedReader(new FileReader(f));

            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null)
                sb.append(line);

            br.close();

            JSONObject json = new JSONObject(sb.toString());

            d.description = json.optString("description", "");
            d.lastUsed = json.optLong("lastUsed", 0);
            d.createdAt = json.optLong("createdAt", System.currentTimeMillis());
            d.featureCount = 0;

            JSONObject feats = json.optJSONObject("features");
            if (feats == null) feats = new JSONObject();

            d.features = new HashMap<Integer, String>();

            Iterator<String> it = feats.keys();
            while (it.hasNext()) {
                String k = it.next();
                String val = feats.getString(k);
                d.features.put(Integer.parseInt(k), val);
                if ("true".equals(val)) {
                    d.featureCount++;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return d;
    }

    public List<String> listConfigs() {
        return listConfigs(SORT_NAME, false);
    }

    public List<String> listConfigs(int sortBy, final boolean reverse) {

        List<String> out = new ArrayList<String>();

        File[] files = configDir.listFiles();
        if (files == null) return out;

        for (File f : files) {
            if (f.getName().endsWith(".json")) {
                out.add(f.getName().replace(".json", ""));
            }
        }

        switch (sortBy) {
            case SORT_DATE:
                Collections.sort(out, new java.util.Comparator<String>() {
                    public int compare(String a, String b) {
                        File fa = getFile(a);
                        File fb = getFile(b);
                        long ta = fa.lastModified();
                        long tb = fb.lastModified();
                        return reverse ? Long.signum(tb - ta) : Long.signum(ta - tb);
                    }
                });
                break;
            case SORT_SIZE:
                Collections.sort(out, new java.util.Comparator<String>() {
                    public int compare(String a, String b) {
                        File fa = getFile(a);
                        File fb = getFile(b);
                        long sa = fa.length();
                        long sb = fb.length();
                        return reverse ? Long.signum(sb - sa) : Long.signum(sa - sb);
                    }
                });
                break;
            case SORT_NAME:
            default:
                Collections.sort(out);
                if (reverse) Collections.reverse(out);
                break;
        }

        return out;
    }

    public List<ConfigData> listConfigsWithData(int sortBy, boolean reverse) {
        List<String> names = listConfigs(sortBy, reverse);
        List<ConfigData> results = new ArrayList<ConfigData>();
        for (String name : names) {
            ConfigData data = loadConfig(name);
            if (data != null) {
                results.add(data);
            }
        }
        return results;
    }

    public List<String> searchConfigs(String query) {
        List<String> results = new ArrayList<String>();
        query = query.toLowerCase();

        List<String> all = listConfigs();
        for (String name : all) {
            if (name.toLowerCase().contains(query)) {
                results.add(name);
            } else {
                ConfigData data = loadConfig(name);
                if (data != null && data.description.toLowerCase().contains(query)) {
                    results.add(name);
                }
            }
        }

        return results;
    }

    public void deleteConfig(String name) {
        getFile(name).delete();
    }

    public void deleteConfigs(List<String> names) {
        for (String name : names) {
            deleteConfig(name);
        }
    }

    public boolean renameConfig(String oldName, String newName) {
        try {
            newName = sanitizeName(newName);
            File oldFile = getFile(oldName);
            File newFile = getFile(newName);

            if (newFile.exists()) return false;

            ConfigData data = loadConfig(oldName);
            if (data == null) return false;

            saveConfig(newName, data.description, data.features);
            deleteConfig(oldName);

            if (getLastUsed() != null && getLastUsed().equals(oldName)) {
                setLastUsed(newName);
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean duplicateConfig(String name, String newName) {
        try {
            newName = sanitizeName(newName);
            ConfigData data = loadConfig(name);
            if (data == null) return false;

            if (getFile(newName).exists()) return false;

            saveConfig(newName, data.description, data.features);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean configExists(String name) {
        return getFile(name).exists();
    }

    public int getConfigCount() {
        File[] files = configDir.listFiles(new java.io.FilenameFilter() {
            public boolean accept(File dir, String name) {
                return name.endsWith(".json");
            }
        });
        return files != null ? files.length : 0;
    }

    public void setLastUsed(String name) {
        try {
            FileOutputStream fos = new FileOutputStream(lastConfigFile);
            fos.write(name.getBytes());
            fos.close();
        } catch (Exception e) {
        }
    }

    public String getLastUsed() {
        try {
            if (!lastConfigFile.exists()) return null;
            BufferedReader br = new BufferedReader(new FileReader(lastConfigFile));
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

            HashMap<Integer, String> map = new HashMap<Integer, String>();

            for (Iterator<String> it = feats.keys(); it.hasNext(); ) {
                String key = it.next();
                map.put(Integer.parseInt(key), feats.getString(key));
            }

            saveConfig(name, desc, map);

        } catch (Exception ignored) {
        }
    }

    public void importConfigs(JSONArray configs) {
        for (int i = 0; i < configs.length(); i++) {
            try {
                importConfig(configs.getJSONObject(i));
            } catch (Exception ignored) {
            }
        }
    }

    public JSONObject exportConfig(String name) {
        ConfigData d = loadConfig(name);
        if (d == null) return null;

        JSONObject obj = new JSONObject();

        try {
            obj.put("name", name);
            obj.put("description", d.description);
            obj.put("version", "2.0");

            JSONObject feats = new JSONObject();

            for (HashMap.Entry<Integer, String> e : d.features.entrySet()) {
                feats.put(String.valueOf(e.getKey()), e.getValue());
            }

            obj.put("features", feats);

        } catch (Exception ignored) {
        }

        return obj;
    }

    public JSONArray exportAllConfigs() {
        JSONArray array = new JSONArray();
        List<String> names = listConfigs();

        for (String name : names) {
            JSONObject obj = exportConfig(name);
            if (obj != null) {
                array.put(obj);
            }
        }

        return array;
    }

    public String exportAllConfigsToString() throws JSONException {
        return exportAllConfigs().toString(4);
    }

    public String exportConfigToString(String name) throws JSONException {
        JSONObject obj = exportConfig(name);
        if (obj == null) return null;
        return obj.toString(4);
    }

    public boolean createBackup(String name) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String backupName = name + "_backup_" + timestamp + ".json";
            File backupFile = new File(backupDir, backupName);

            String content = exportConfigToString(name);
            if (content == null) return false;

            FileOutputStream fos = new FileOutputStream(backupFile);
            fos.write(content.getBytes());
            fos.close();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean createFullBackup(String backupName) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String zipName = (backupName != null ? backupName : "configs_backup_" + timestamp) + ".zip";
            File zipFile = new File(backupDir, zipName);

            ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFile));

            List<String> configs = listConfigs();
            for (String name : configs) {
                JSONObject obj = exportConfig(name);
                if (obj != null) {
                    zos.putNextEntry(new ZipEntry(name + ".json"));
                    zos.write(obj.toString(4).getBytes());
                    zos.closeEntry();
                }
            }

            zos.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<BackupInfo> listBackups() {
        List<BackupInfo> backups = new ArrayList<BackupInfo>();

        File[] files = backupDir.listFiles();
        if (files == null) return backups;

        for (File f : files) {
            if (f.getName().endsWith(".json") || f.getName().endsWith(".zip")) {
                BackupInfo bi = new BackupInfo();
                bi.name = f.getName();
                bi.path = f.getAbsolutePath();
                bi.date = f.lastModified();
                bi.size = f.length();
                backups.add(bi);
            }
        }

        Collections.sort(backups, new java.util.Comparator<BackupInfo>() {
            public int compare(BackupInfo a, BackupInfo b) {
                return Long.signum(b.date - a.date);
            }
        });

        return backups;
    }

    public boolean restoreBackup(String path) {
        try {
            File file = new File(path);
            if (!file.exists()) return false;

            if (path.endsWith(".json")) {
                BufferedReader br = new BufferedReader(new FileReader(file));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) sb.append(line);
                br.close();

                JSONObject obj = new JSONObject(sb.toString());
                importConfig(obj);
                return true;
            }

            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void deleteBackup(String path) {
        new File(path).delete();
    }

    public void deleteAllBackups() {
        File[] files = backupDir.listFiles();
        if (files != null) {
            for (File f : files) {
                f.delete();
            }
        }
    }

    public String getConfigInfo(String name) {
        ConfigData data = loadConfig(name);
        if (data == null) return null;

        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(data.name).append("\n");
        sb.append("Description: ").append(data.description).append("\n");
        sb.append("Features: ").append(data.featureCount).append("\n");
        sb.append("Created: ").append(formatDate(data.createdAt)).append("\n");
        sb.append("Last Used: ").append(formatDate(data.lastUsed)).append("\n");

        File f = getFile(name);
        if (f.exists()) {
            sb.append("Size: ").append(f.length()).append(" bytes\n");
        }

        return sb.toString();
    }

    public long getConfigSize(String name) {
        File f = getFile(name);
        return f.exists() ? f.length() : 0;
    }

    public long getTotalConfigsSize() {
        long total = 0;
        File[] files = configDir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.getName().endsWith(".json")) {
                    total += f.length();
                }
            }
        }
        return total;
    }

    private String sanitizeName(String name) {
        return name.replaceAll("[^a-zA-Z0-9_-]", "_").trim();
    }

    private String formatDate(long timestamp) {
        if (timestamp == 0) return "Never";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(new Date(timestamp));
    }

    public void exportConfigToExternal(String name, String externalPath) {
        try {
            String content = exportConfigToString(name);
            if (content != null) {
                FileOutputStream fos = new FileOutputStream(new File(externalPath));
                fos.write(content.getBytes());
                fos.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void importConfigFromExternal(String externalPath) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(new File(externalPath)));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();

            JSONObject obj = new JSONObject(sb.toString());
            importConfig(obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clearAllConfigs() {
        File[] files = configDir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.getName().endsWith(".json")) {
                    f.delete();
                }
            }
        }
    }

    public boolean copyConfigTo(String name, String destPath) {
        try {
            File src = getFile(name);
            if (!src.exists()) return false;

            File dest = new File(destPath);
            BufferedReader br = new BufferedReader(new FileReader(src));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();

            FileOutputStream fos = new FileOutputStream(dest);
            fos.write(sb.toString().getBytes());
            fos.close();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
