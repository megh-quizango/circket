package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements pa.b {
    public pa.a a(sa.c cVar, String str) {
        return cVar.getSerializersModule().c(str, c());
    }

    public pa.i b(sa.b bVar, Object value) {
        kotlin.jvm.internal.s.g(value, "value");
        return bVar.getSerializersModule().d(c(), value);
    }

    public abstract z9.c c();

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        Object objDecodeSerializableElement;
        kotlin.jvm.internal.s.g(decoder, "decoder");
        ra.p descriptor = getDescriptor();
        sa.c cVarBeginStructure = decoder.beginStructure(descriptor);
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
        if (cVarBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = cVarBeginStructure.decodeSerializableElement(getDescriptor(), 1, pa.e.x(this, cVarBeginStructure, cVarBeginStructure.decodeStringElement(getDescriptor(), 0)), null);
        } else {
            Object objDecodeSerializableElement2 = null;
            while (true) {
                int iDecodeElementIndex = cVarBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex != -1) {
                    if (iDecodeElementIndex == 0) {
                        l0Var.f2480j = cVarBeginStructure.decodeStringElement(getDescriptor(), iDecodeElementIndex);
                    } else {
                        if (iDecodeElementIndex != 1) {
                            StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                            String str = (String) l0Var.f2480j;
                            if (str == null) {
                                str = "unknown class";
                            }
                            sb.append(str);
                            sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                            sb.append(iDecodeElementIndex);
                            throw new pa.h(sb.toString());
                        }
                        Object obj = l0Var.f2480j;
                        if (obj == null) {
                            throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                        }
                        l0Var.f2480j = obj;
                        objDecodeSerializableElement2 = cVarBeginStructure.decodeSerializableElement(getDescriptor(), iDecodeElementIndex, pa.e.x(this, cVarBeginStructure, (String) obj), null);
                    }
                } else {
                    if (objDecodeSerializableElement2 == null) {
                        throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) l0Var.f2480j)).toString());
                    }
                    objDecodeSerializableElement = objDecodeSerializableElement2;
                }
            }
        }
        cVarBeginStructure.endStructure(descriptor);
        return objDecodeSerializableElement;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object value) {
        kotlin.jvm.internal.s.g(value, "value");
        pa.i iVarY = pa.e.y(this, (sa.b) fVar, value);
        ra.p descriptor = getDescriptor();
        sa.d dVarBeginStructure = fVar.beginStructure(descriptor);
        dVarBeginStructure.encodeStringElement(getDescriptor(), 0, iVarY.getDescriptor().h());
        dVarBeginStructure.encodeSerializableElement(getDescriptor(), 1, iVarY, value);
        dVarBeginStructure.endStructure(descriptor);
    }
}
