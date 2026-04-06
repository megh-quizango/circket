package ta;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pa.b f3691a;

    public p(pa.b bVar, kotlin.jvm.internal.k kVar) {
        super(null);
        this.f3691a = bVar;
    }

    @Override // ta.a
    public final void g(sa.c cVar, Object obj, int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            h(cVar, i10 + i12, obj);
        }
    }

    @Override // ta.a
    public void h(sa.c cVar, int i10, Object obj) {
        k(i10, obj, cVar.decodeSerializableElement(getDescriptor(), i10, this.f3691a, null));
    }

    public abstract void k(int i10, Object obj, Object obj2);

    @Override // pa.i
    public void serialize(sa.f fVar, Object obj) {
        int iE = e(obj);
        ra.p descriptor = getDescriptor();
        sa.d dVarBeginCollection = fVar.beginCollection(descriptor, iE);
        Iterator itD = d(obj);
        for (int i10 = 0; i10 < iE; i10++) {
            dVarBeginCollection.encodeSerializableElement(getDescriptor(), i10, this.f3691a, itD.next());
        }
        dVarBeginCollection.endStructure(descriptor);
    }
}
