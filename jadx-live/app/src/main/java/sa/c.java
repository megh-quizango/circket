package sa;

import ra.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface c {
    boolean decodeBooleanElement(p pVar, int i10);

    byte decodeByteElement(p pVar, int i10);

    char decodeCharElement(p pVar, int i10);

    int decodeCollectionSize(p pVar);

    double decodeDoubleElement(p pVar, int i10);

    int decodeElementIndex(p pVar);

    float decodeFloatElement(p pVar, int i10);

    e decodeInlineElement(p pVar, int i10);

    int decodeIntElement(p pVar, int i10);

    long decodeLongElement(p pVar, int i10);

    Object decodeNullableSerializableElement(p pVar, int i10, pa.a aVar, Object obj);

    boolean decodeSequentially();

    Object decodeSerializableElement(p pVar, int i10, pa.a aVar, Object obj);

    short decodeShortElement(p pVar, int i10);

    String decodeStringElement(p pVar, int i10);

    void endStructure(p pVar);

    wa.d getSerializersModule();
}
