package ta;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z0 extends p {
    public final y0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(pa.b primitiveSerializer) {
        super(primitiveSerializer, null);
        kotlin.jvm.internal.s.g(primitiveSerializer, "primitiveSerializer");
        this.b = new y0(primitiveSerializer.getDescriptor());
    }

    @Override // ta.a
    public final Object a() {
        return (x0) i(l());
    }

    @Override // ta.a
    public final int b(Object obj) {
        x0 x0Var = (x0) obj;
        kotlin.jvm.internal.s.g(x0Var, "<this>");
        return x0Var.d();
    }

    @Override // ta.a
    public final void c(int i10, Object obj) {
        x0 x0Var = (x0) obj;
        kotlin.jvm.internal.s.g(x0Var, "<this>");
        x0Var.b(i10);
    }

    @Override // ta.a
    public final Iterator d(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // ta.a, pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        return f(decoder);
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return this.b;
    }

    @Override // ta.a
    public final Object j(Object obj) {
        x0 x0Var = (x0) obj;
        kotlin.jvm.internal.s.g(x0Var, "<this>");
        return x0Var.a();
    }

    @Override // ta.p
    public final void k(int i10, Object obj, Object obj2) {
        kotlin.jvm.internal.s.g((x0) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object l();

    public abstract void m(sa.d dVar, Object obj, int i10);

    @Override // ta.p, pa.i
    public final void serialize(sa.f fVar, Object obj) {
        int iE = e(obj);
        y0 y0Var = this.b;
        sa.d dVarBeginCollection = fVar.beginCollection(y0Var, iE);
        m(dVarBeginCollection, obj, iE);
        dVarBeginCollection.endStructure(y0Var);
    }
}
