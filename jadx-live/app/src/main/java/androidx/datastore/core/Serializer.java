package androidx.datastore.core;

import d9.r0;
import i9.e;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface Serializer<T> {
    T getDefaultValue();

    Object readFrom(InputStream inputStream, e<? super T> eVar);

    Object writeTo(T t2, OutputStream outputStream, e<? super r0> eVar);
}
