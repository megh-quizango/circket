package ta;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m0 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pa.b f3686a;
    public final pa.b b;

    public m0(pa.b bVar, pa.b bVar2, kotlin.jvm.internal.k kVar) {
        super(null);
        this.f3686a = bVar;
        this.b = bVar2;
    }

    @Override // ta.a
    public final void g(sa.c cVar, Object obj, int i10, int i11) {
        Map builder = (Map) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        y9.d dVarG = y9.h.g(y9.h.h(0, i11 * 2), 2);
        int i12 = dVarG.f4030j;
        int i13 = dVarG.k;
        int i14 = dVarG.l;
        if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
            return;
        }
        while (true) {
            k(cVar, i10 + i12, builder, false);
            if (i12 == i13) {
                return;
            } else {
                i12 += i14;
            }
        }
    }

    @Override // ta.a
    public final /* bridge */ /* synthetic */ void h(sa.c cVar, int i10, Object obj) {
        k(cVar, i10, (Map) obj, true);
    }

    public final void k(sa.c cVar, int i10, Map builder, boolean z10) {
        int iDecodeElementIndex;
        kotlin.jvm.internal.s.g(builder, "builder");
        Object objDecodeSerializableElement = cVar.decodeSerializableElement(getDescriptor(), i10, this.f3686a, null);
        if (z10) {
            iDecodeElementIndex = cVar.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex != i10 + 1) {
                throw new IllegalArgumentException(androidx.compose.foundation.b.r("Value must follow key in a map, index for key: ", i10, ", returned index for value: ", iDecodeElementIndex).toString());
            }
        } else {
            iDecodeElementIndex = i10 + 1;
        }
        boolean zContainsKey = builder.containsKey(objDecodeSerializableElement);
        pa.b bVar = this.b;
        builder.put(objDecodeSerializableElement, (!zContainsKey || (bVar.getDescriptor().getKind() instanceof ra.o)) ? cVar.decodeSerializableElement(getDescriptor(), iDecodeElementIndex, bVar, null) : cVar.decodeSerializableElement(getDescriptor(), iDecodeElementIndex, bVar, e9.a1.d(builder, objDecodeSerializableElement)));
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        int iE = e(obj);
        ra.p descriptor = getDescriptor();
        sa.d dVarBeginCollection = fVar.beginCollection(descriptor, iE);
        Iterator itD = d(obj);
        int i10 = 0;
        while (itD.hasNext()) {
            Map.Entry entry = (Map.Entry) itD.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            dVarBeginCollection.encodeSerializableElement(getDescriptor(), i10, this.f3686a, key);
            i10 += 2;
            dVarBeginCollection.encodeSerializableElement(getDescriptor(), i11, this.b, value);
        }
        dVarBeginCollection.endStructure(descriptor);
    }
}
