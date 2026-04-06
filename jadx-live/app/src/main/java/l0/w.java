package l0;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b1.h f2532a;
    public final Executor b;

    public w(b1.h hVar, Executor executor) {
        this.f2532a = hVar;
        this.b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.f2532a.equals(((w) obj).f2532a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2532a.hashCode();
    }
}
