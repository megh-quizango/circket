package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends w0 {
    public final boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String name, z generatedSerializer) {
        super(name, generatedSerializer, 1);
        kotlin.jvm.internal.s.g(name, "name");
        kotlin.jvm.internal.s.g(generatedSerializer, "generatedSerializer");
        this.l = true;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [d9.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [d9.l, java.lang.Object] */
    @Override // ta.w0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            ra.p pVar = (ra.p) obj;
            if (kotlin.jvm.internal.s.b(this.f3708a, pVar.h())) {
                a0 a0Var = (a0) obj;
                if (a0Var.l && Arrays.equals((ra.p[]) this.f3710j.getValue(), (ra.p[]) a0Var.f3710j.getValue())) {
                    int iD = pVar.d();
                    int i10 = this.c;
                    if (i10 == iD) {
                        for (int i11 = 0; i11 < i10; i11++) {
                            if (kotlin.jvm.internal.s.b(g(i11).h(), pVar.g(i11).h()) && kotlin.jvm.internal.s.b(g(i11).getKind(), pVar.g(i11).getKind())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // ta.w0
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // ta.w0, ra.p
    public final boolean isInline() {
        return this.l;
    }
}
