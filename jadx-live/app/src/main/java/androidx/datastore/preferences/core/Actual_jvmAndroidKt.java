package androidx.datastore.preferences.core;

import androidx.annotation.RestrictTo;
import e9.m0;
import ea.p0;
import ea.y;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.s;
import la.c;
import la.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Actual_jvmAndroidKt {
    public static final <T> Set<T> immutableCopyOfSet(Set<? extends T> set) {
        s.g(set, "set");
        Set<T> setUnmodifiableSet = Collections.unmodifiableSet(m0.W(set));
        s.f(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
        return setUnmodifiableSet;
    }

    public static final <K, V> Map<K, V> immutableMap(Map<K, ? extends V> map) {
        s.g(map, "map");
        Map<K, V> mapUnmodifiableMap = Collections.unmodifiableMap(map);
        s.f(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }

    public static final y ioDispatcher() {
        d dVar = p0.f1961a;
        return c.f2573j;
    }
}
