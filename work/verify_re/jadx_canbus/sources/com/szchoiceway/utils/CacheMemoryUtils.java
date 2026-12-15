package com.szchoiceway.utils;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CacheMemoryUtils {
    private static CacheMemoryUtils memoryUtils;
    private Map<String, Object> cache = new HashMap();

    private CacheMemoryUtils() {
    }

    public static synchronized CacheMemoryUtils getInstance() {
        if (memoryUtils == null) {
            memoryUtils = new CacheMemoryUtils();
        }
        return memoryUtils;
    }

    public synchronized void put(String key, Object value) {
        this.cache.put(key, value);
    }

    public synchronized <T> T get(String str) {
        return (T) this.cache.get(str);
    }

    public synchronized <T> T remove(String str) {
        return (T) this.cache.remove(str);
    }

    public synchronized void clear() {
        this.cache.clear();
    }
}
