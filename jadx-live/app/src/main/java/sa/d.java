package sa;

import pa.i;
import ra.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface d {
    void encodeBooleanElement(p pVar, int i10, boolean z10);

    void encodeByteElement(p pVar, int i10, byte b);

    void encodeCharElement(p pVar, int i10, char c);

    void encodeDoubleElement(p pVar, int i10, double d);

    void encodeFloatElement(p pVar, int i10, float f);

    f encodeInlineElement(p pVar, int i10);

    void encodeIntElement(p pVar, int i10, int i11);

    void encodeLongElement(p pVar, int i10, long j10);

    void encodeNullableSerializableElement(p pVar, int i10, i iVar, Object obj);

    void encodeSerializableElement(p pVar, int i10, i iVar, Object obj);

    void encodeShortElement(p pVar, int i10, short s10);

    void encodeStringElement(p pVar, int i10, String str);

    void endStructure(p pVar);

    boolean shouldEncodeElementDefault(p pVar, int i10);
}
