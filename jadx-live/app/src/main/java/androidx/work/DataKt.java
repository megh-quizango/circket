package androidx.work;

import androidx.work.Data;
import d9.q;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class DataKt {
    public static final <T> boolean hasKeyWithValueOfType(Data data, String key) {
        s.g(data, "<this>");
        s.g(key, "key");
        s.n();
        throw null;
    }

    public static final Data workDataOf(q... pairs) throws Throwable {
        s.g(pairs, "pairs");
        Data.Builder builder = new Data.Builder();
        for (q qVar : pairs) {
            builder.put((String) qVar.f1832j, qVar.k);
        }
        Data dataBuild = builder.build();
        s.f(dataBuild, "dataBuilder.build()");
        return dataBuild;
    }
}
