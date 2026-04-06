package ta;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements pa.b {
    public a(kotlin.jvm.internal.k kVar) {
    }

    public abstract Object a();

    public abstract int b(Object obj);

    public abstract void c(int i10, Object obj);

    public abstract Iterator d(Object obj);

    @Override // pa.a
    public Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        return f(decoder);
    }

    public abstract int e(Object obj);

    public final Object f(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        Object objA = a();
        int iB = b(objA);
        sa.c cVarBeginStructure = decoder.beginStructure(getDescriptor());
        if (!cVarBeginStructure.decodeSequentially()) {
            while (true) {
                int iDecodeElementIndex = cVarBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex == -1) {
                    break;
                }
                h(cVarBeginStructure, iDecodeElementIndex + iB, objA);
            }
        } else {
            int iDecodeCollectionSize = cVarBeginStructure.decodeCollectionSize(getDescriptor());
            c(iDecodeCollectionSize, objA);
            g(cVarBeginStructure, objA, iB, iDecodeCollectionSize);
        }
        cVarBeginStructure.endStructure(getDescriptor());
        return j(objA);
    }

    public abstract void g(sa.c cVar, Object obj, int i10, int i11);

    public abstract void h(sa.c cVar, int i10, Object obj);

    public abstract Object i(Object obj);

    public abstract Object j(Object obj);
}
