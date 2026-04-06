package androidx.datastore.core.okio;

import d9.r0;
import i9.e;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface OkioSerializer<T> {
    T getDefaultValue();

    Object readFrom(BufferedSource bufferedSource, e<? super T> eVar);

    Object writeTo(T t2, BufferedSink bufferedSink, e<? super r0> eVar);
}
