package androidx.savedstate.serialization;

import kotlin.jvm.internal.s;
import ra.p;
import sa.a;
import wa.d;
import wa.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class EmptyArrayDecoder extends a {
    public static final EmptyArrayDecoder INSTANCE = new EmptyArrayDecoder();
    private static final d serializersModule = h.f3961a;

    private EmptyArrayDecoder() {
    }

    @Override // sa.c
    public int decodeElementIndex(p descriptor) {
        s.g(descriptor, "descriptor");
        return -1;
    }

    @Override // sa.c
    public d getSerializersModule() {
        return serializersModule;
    }
}
