package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Class f2485j;

    public z(Class<?> jClass, String moduleName) {
        s.g(jClass, "jClass");
        s.g(moduleName, "moduleName");
        this.f2485j = jClass;
    }

    @Override // kotlin.jvm.internal.i
    public final Class a() {
        return this.f2485j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            return s.b(this.f2485j, ((z) obj).f2485j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2485j.hashCode();
    }

    public final String toString() {
        return this.f2485j.toString() + " (Kotlin reflection is not available)";
    }
}
