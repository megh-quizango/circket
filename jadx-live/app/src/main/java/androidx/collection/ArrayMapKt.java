package androidx.collection;

import d9.q;
import f1.d;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ArrayMapKt {
    public static final <K, V> ArrayMap<K, V> arrayMapOf() {
        return new ArrayMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> ArrayMap<K, V> arrayMapOf(q... pairs) {
        s.g(pairs, "pairs");
        d dVar = (ArrayMap<K, V>) new ArrayMap(pairs.length);
        for (q qVar : pairs) {
            dVar.put(qVar.f1832j, qVar.k);
        }
        return dVar;
    }
}
