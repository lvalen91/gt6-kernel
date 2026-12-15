package com.szchoiceway.canbus.jly.data;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DataFormatFactory {
    private static final String TAG = "DataFormatFactory";
    private static DataFormatFactory mDataFormatFactory;
    private Builder mBuilder;

    private DataFormatFactory() {
    }

    public static DataFormatFactory getInstance() {
        synchronized (DataFormatFactory.class) {
            if (mDataFormatFactory == null) {
                synchronized (DataFormatFactory.class) {
                    if (mDataFormatFactory == null) {
                        mDataFormatFactory = new DataFormatFactory();
                    }
                }
            }
        }
        return mDataFormatFactory;
    }

    public Builder build() {
        if (this.mBuilder == null) {
            this.mBuilder = new Builder();
        }
        return this.mBuilder;
    }

    public static final class Builder {
        private boolean isClear = false;
        private String mCacheJsonStr;

        public void produce(ConcurrentHashMap<Integer, DataEntity> items, boolean isInit, String jSonPath, Context context, OnDataProduce<Integer, DataEntity> onProduceFinish) {
            getData(isInit, onProduceFinish, context, jSonPath, items);
            if (onProduceFinish != null) {
                onProduceFinish.onFinish(items);
            }
        }

        private void getData(boolean isInit, OnDataProduce<Integer, DataEntity> onProduceFinish, Context context, String jSonPath, ConcurrentHashMap<Integer, DataEntity> items) {
            if (!isInit) {
                if (onProduceFinish != null) {
                    onProduceFinish.onItemRefresh(items);
                    return;
                }
                return;
            }
            List<DataEntity> entity = getEntity(context, jSonPath);
            if (entity != null) {
                for (int i = 0; i < entity.size(); i++) {
                    DataEntity dataEntity = entity.get(i);
                    if (onProduceFinish != null) {
                        onProduceFinish.onItemAdd(dataEntity);
                    }
                    items.put(Integer.valueOf(dataEntity.id), dataEntity);
                }
            }
        }

        public Builder setCacheJsonStr(String mCacheJsonStr) {
            this.mCacheJsonStr = mCacheJsonStr;
            return this;
        }

        private List<DataEntity> getEntity(Context context, String path) {
            String json;
            if (TextUtils.isEmpty(this.mCacheJsonStr)) {
                json = getJson(path, context);
            } else {
                json = this.mCacheJsonStr;
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(json).optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        String strOptString = jSONObjectOptJSONObject.optString("title");
                        int iOptInt = jSONObjectOptJSONObject.optInt("value");
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("maxValue");
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("valueArray");
                        int i2 = jSONObjectOptJSONObject.getInt("type");
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("id");
                        String strOptString2 = jSONObjectOptJSONObject.optString("unit");
                        int i3 = jSONObjectOptJSONObject.getInt("Offset");
                        int iOptInt4 = jSONObjectOptJSONObject.optInt("canCmdId");
                        int iOptInt5 = jSONObjectOptJSONObject.optInt("canCmdSubId");
                        String strOptString3 = jSONObjectOptJSONObject.optString("valueStr");
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                arrayList2.add((String) jSONArrayOptJSONArray2.get(i4));
                            }
                        }
                        arrayList.add(new DataEntity(iOptInt3, i3, strOptString, iOptInt, iOptInt2, arrayList2, i2, strOptString2, iOptInt4, iOptInt5, strOptString3));
                    }
                }
                return arrayList;
            } catch (JSONException e) {
                Log.e(DataFormatFactory.TAG, "===JSONException=" + e.getMessage());
                return null;
            }
        }

        private String getJson(String fileName, Context context) {
            StringBuilder sb = new StringBuilder();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(fileName)));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return sb.toString();
        }

        public void saveCache(final Context context, final String saveFileName, final List<DataEntity> dataEntities) {
            if (TextUtils.isEmpty(saveFileName)) {
                return;
            }
            if (this.isClear) {
                this.isClear = false;
            } else {
                AsyncTask.execute(new Runnable() { // from class: com.szchoiceway.canbus.jly.data.DataFormatFactory.Builder.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            JSONArray jSONArray = new JSONArray();
                            for (int i = 0; i < dataEntities.size(); i++) {
                                DataEntity dataEntity = (DataEntity) dataEntities.get(i);
                                JSONArray jSONArray2 = null;
                                if (dataEntity.valueArr != null) {
                                    jSONArray2 = new JSONArray();
                                    for (int i2 = 0; i2 < dataEntity.valueArr.size(); i2++) {
                                        jSONArray2.put(dataEntity.valueArr.get(i2));
                                    }
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("id", dataEntity.id);
                                jSONObject.put("Offset", dataEntity.Offset);
                                jSONObject.put("title", dataEntity.title);
                                jSONObject.put("value", dataEntity.value);
                                jSONObject.put("maxValue", dataEntity.maxValue);
                                jSONObject.put("valueArray", jSONArray2);
                                jSONObject.put("type", dataEntity.type);
                                jSONObject.put("unit", dataEntity.unit);
                                jSONObject.put("canCmdId", dataEntity.canCmd);
                                jSONObject.put("canCmdSubId", dataEntity.canSubCmd);
                                jSONObject.put("valueStr", dataEntity.strValue);
                                jSONArray.put(jSONObject);
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("data", jSONArray);
                            Builder.this.saveSpConfig(context, saveFileName, jSONObject2.toString());
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void saveSpConfig(Context context, String saveFileName, String jsonStrSave) {
            context.getSharedPreferences("Json_config", 0).edit().putString(saveFileName, jsonStrSave).apply();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getSpConfig(Context context, String saveFileName) {
            String string = context.getSharedPreferences("Json_config", 0).getString(saveFileName, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return string;
        }

        public void getCache(final Context context, final String saveFileName, final OnGetCache onGetCache) {
            if (TextUtils.isEmpty(saveFileName)) {
                return;
            }
            AsyncTask.execute(new Runnable() { // from class: com.szchoiceway.canbus.jly.data.DataFormatFactory.Builder.2
                @Override // java.lang.Runnable
                public void run() {
                    String spConfig = Builder.this.getSpConfig(context, saveFileName);
                    OnGetCache onGetCache2 = onGetCache;
                    if (onGetCache2 != null) {
                        onGetCache2.finish(spConfig);
                    }
                }
            });
        }

        public void clearCache(Context context) {
            context.getSharedPreferences("Json_config", 0).edit().clear().apply();
            this.isClear = true;
        }
    }
}
