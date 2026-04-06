package qa;

import kotlin.jvm.internal.s;
import pa.b;
import ta.c1;
import ta.e;
import ta.r0;
import z9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final c1 a(c cVar, b elementSerializer) {
        s.g(elementSerializer, "elementSerializer");
        return new c1(cVar, elementSerializer);
    }

    public static final e b(b elementSerializer) {
        s.g(elementSerializer, "elementSerializer");
        return new e(elementSerializer);
    }

    public static final b c(b bVar) {
        s.g(bVar, "<this>");
        return bVar.getDescriptor().b() ? bVar : new r0(bVar);
    }
}
