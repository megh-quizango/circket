package com.onesignal.core.internal.preferences.impl;

import android.content.SharedPreferences;
import c5.f;
import com.onesignal.common.threading.c;
import d9.q;
import d9.r0;
import e9.a1;
import ea.b1;
import ea.c0;
import ea.f0;
import ea.i0;
import ea.p0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import k9.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import la.d;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements o5.b, p5.b {
    public static final C0174a Companion = new C0174a(null);
    private static final int WRITE_CALL_DELAY_TO_BUFFER_MS = 200;
    private final f _applicationService;
    private final q5.a _time;
    private final Map<String, Map<String, Object>> prefsToApply;
    private i0 queueJob;
    private final c waiter;

    /* JADX INFO: renamed from: com.onesignal.core.internal.preferences.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0174a {
        public /* synthetic */ C0174a(k kVar) {
            this();
        }

        private C0174a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements e {
        long J$0;
        int label;

        public b(i9.e<? super b> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return a.this.new b(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((b) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:56:0x00f7, code lost:
        
            if (ea.f0.o(r4, r11) == r0) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00fd, code lost:
        
            r4 = r6;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x010c -> B:17:0x0031). Please report as a decompilation issue!!! */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 280
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.preferences.impl.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public a(f _applicationService, q5.a _time) {
        s.g(_applicationService, "_applicationService");
        s.g(_time, "_time");
        this._applicationService = _applicationService;
        this._time = _time;
        this.prefsToApply = a1.e(new q("OneSignal", new LinkedHashMap()), new q("GTPlayerPurchases", new LinkedHashMap()));
        this.waiter = new c();
    }

    private final i0 doWorkAsync() {
        d dVar = p0.f1961a;
        return f0.g(b1.f1931j, la.c.f2573j, new b(null), 2);
    }

    private final Object get(String str, String str2, Class<?> cls, Object obj) throws Exception {
        if (!this.prefsToApply.containsKey(str)) {
            throw new Exception(a5.a.j("Store not found: ", str));
        }
        Map<String, Object> map = this.prefsToApply.get(str);
        s.d(map);
        Map<String, Object> map2 = map;
        synchronized (map2) {
            Object obj2 = map2.get(str2);
            if (obj2 == null) {
                if (!map2.containsKey(str2)) {
                    SharedPreferences sharedPrefsByName = getSharedPrefsByName(str);
                    if (sharedPrefsByName != null) {
                        try {
                            if (s.b(cls, String.class)) {
                                return sharedPrefsByName.getString(str2, (String) obj);
                            }
                            if (s.b(cls, Boolean.TYPE)) {
                                Boolean bool = (Boolean) obj;
                                return Boolean.valueOf(sharedPrefsByName.getBoolean(str2, bool != null ? bool.booleanValue() : false));
                            }
                            if (s.b(cls, Integer.TYPE)) {
                                Integer num = (Integer) obj;
                                return Integer.valueOf(sharedPrefsByName.getInt(str2, num != null ? num.intValue() : 0));
                            }
                            if (s.b(cls, Long.TYPE)) {
                                Long l = (Long) obj;
                                return Long.valueOf(sharedPrefsByName.getLong(str2, l != null ? l.longValue() : 0L));
                            }
                            if (s.b(cls, Set.class)) {
                                return sharedPrefsByName.getStringSet(str2, (Set) obj);
                            }
                            return null;
                        } catch (Exception unused) {
                        }
                    }
                    if (s.b(cls, String.class)) {
                        return (String) obj;
                    }
                    if (s.b(cls, Boolean.TYPE)) {
                        Boolean bool2 = (Boolean) obj;
                        return Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                    }
                    if (s.b(cls, Integer.TYPE)) {
                        Integer num2 = (Integer) obj;
                        return Integer.valueOf(num2 != null ? num2.intValue() : 0);
                    }
                    if (s.b(cls, Long.TYPE)) {
                        Long l4 = (Long) obj;
                        return Long.valueOf(l4 != null ? l4.longValue() : 0L);
                    }
                    if (s.b(cls, Set.class)) {
                        return (Set) obj;
                    }
                    return null;
                }
            }
            return obj2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized SharedPreferences getSharedPrefsByName(String str) {
        return this._applicationService.getAppContext().getSharedPreferences(str, 0);
    }

    private final void save(String str, String str2, Object obj) throws Exception {
        if (!this.prefsToApply.containsKey(str)) {
            throw new Exception(a5.a.j("Store not found: ", str));
        }
        Map<String, Object> map = this.prefsToApply.get(str);
        s.d(map);
        Map<String, Object> map2 = map;
        synchronized (map2) {
            map2.put(str2, obj);
        }
        this.waiter.wake();
    }

    @Override // o5.b
    public Boolean getBool(String store, String key, Boolean bool) {
        s.g(store, "store");
        s.g(key, "key");
        return (Boolean) get(store, key, Boolean.TYPE, bool);
    }

    @Override // o5.b
    public Integer getInt(String store, String key, Integer num) {
        s.g(store, "store");
        s.g(key, "key");
        return (Integer) get(store, key, Integer.TYPE, num);
    }

    @Override // o5.b
    public Long getLong(String store, String key, Long l) {
        s.g(store, "store");
        s.g(key, "key");
        return (Long) get(store, key, Long.TYPE, l);
    }

    @Override // o5.b
    public String getString(String store, String key, String str) {
        s.g(store, "store");
        s.g(key, "key");
        return (String) get(store, key, String.class, str);
    }

    @Override // o5.b
    public Set<String> getStringSet(String store, String key, Set<String> set) {
        s.g(store, "store");
        s.g(key, "key");
        return (Set) get(store, key, Set.class, set);
    }

    @Override // o5.b
    public void saveBool(String store, String key, Boolean bool) throws Exception {
        s.g(store, "store");
        s.g(key, "key");
        save(store, key, bool);
    }

    @Override // o5.b
    public void saveInt(String store, String key, Integer num) throws Exception {
        s.g(store, "store");
        s.g(key, "key");
        save(store, key, num);
    }

    @Override // o5.b
    public void saveLong(String store, String key, Long l) throws Exception {
        s.g(store, "store");
        s.g(key, "key");
        save(store, key, l);
    }

    @Override // o5.b
    public void saveString(String store, String key, String str) throws Exception {
        s.g(store, "store");
        s.g(key, "key");
        save(store, key, str);
    }

    @Override // o5.b
    public void saveStringSet(String store, String key, Set<String> set) throws Exception {
        s.g(store, "store");
        s.g(key, "key");
        save(store, key, set);
    }

    @Override // p5.b
    public void start() {
        this.queueJob = doWorkAsync();
    }
}
