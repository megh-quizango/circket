package p3;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u1 implements o3.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2861a;
    public final /* synthetic */ x1 b;

    public /* synthetic */ u1(x1 x1Var, int i10) {
        this.f2861a = i10;
        this.b = x1Var;
    }

    @Override // o3.l
    public final Object apply(Object obj) {
        switch (this.f2861a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                o3.x xVar = (o3.x) this.b;
                entry.getKey();
                return ((o3.l) xVar.k).apply(entry.getValue());
            default:
                Map.Entry entry2 = (Map.Entry) obj;
                x1 x1Var = this.b;
                x1Var.getClass();
                entry2.getClass();
                return new v1(entry2, x1Var);
        }
    }
}
