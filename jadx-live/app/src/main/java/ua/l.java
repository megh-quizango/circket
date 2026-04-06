package ua;

import e9.p0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements ra.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d9.w f3807a;

    public l(s9.a aVar) {
        this.f3807a = d9.m.b(aVar);
    }

    public final ra.p a() {
        return (ra.p) this.f3807a.getValue();
    }

    @Override // ra.p
    public final boolean b() {
        return false;
    }

    @Override // ra.p
    public final int c(String name) {
        kotlin.jvm.internal.s.g(name, "name");
        return a().c(name);
    }

    @Override // ra.p
    public final int d() {
        return a().d();
    }

    @Override // ra.p
    public final String e(int i10) {
        return a().e(i10);
    }

    @Override // ra.p
    public final List f(int i10) {
        return a().f(i10);
    }

    @Override // ra.p
    public final ra.p g(int i10) {
        return a().g(i10);
    }

    @Override // ra.p
    public final List getAnnotations() {
        return p0.f1915j;
    }

    @Override // ra.p
    public final ra.u getKind() {
        return a().getKind();
    }

    @Override // ra.p
    public final String h() {
        return a().h();
    }

    @Override // ra.p
    public final boolean i(int i10) {
        return a().i(i10);
    }

    @Override // ra.p
    public final boolean isInline() {
        return false;
    }
}
