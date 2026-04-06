package ra;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f3115a;
    public final String b;

    public a0(String serialName, p original) {
        kotlin.jvm.internal.s.g(serialName, "serialName");
        kotlin.jvm.internal.s.g(original, "original");
        this.f3115a = original;
        this.b = serialName;
    }

    @Override // ra.p
    public final boolean b() {
        return this.f3115a.b();
    }

    @Override // ra.p
    public final int c(String name) {
        kotlin.jvm.internal.s.g(name, "name");
        return this.f3115a.c(name);
    }

    @Override // ra.p
    public final int d() {
        return this.f3115a.d();
    }

    @Override // ra.p
    public final String e(int i10) {
        return this.f3115a.e(i10);
    }

    @Override // ra.p
    public final List f(int i10) {
        return this.f3115a.f(i10);
    }

    @Override // ra.p
    public final p g(int i10) {
        return this.f3115a.g(i10);
    }

    @Override // ra.p
    public final List getAnnotations() {
        return this.f3115a.getAnnotations();
    }

    @Override // ra.p
    public final u getKind() {
        return this.f3115a.getKind();
    }

    @Override // ra.p
    public final String h() {
        return this.b;
    }

    @Override // ra.p
    public final boolean i(int i10) {
        return this.f3115a.i(i10);
    }

    @Override // ra.p
    public final boolean isInline() {
        return this.f3115a.isInline();
    }
}
