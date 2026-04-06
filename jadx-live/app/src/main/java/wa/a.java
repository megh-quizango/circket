package wa;

import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: wa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0241a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final pa.b f3956a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0241a(pa.b serializer) {
            super(null);
            s.g(serializer, "serializer");
            this.f3956a = serializer;
        }

        @Override // wa.a
        public final pa.b a(List list) {
            return this.f3956a;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof C0241a) && s.b(((C0241a) obj).f3956a, this.f3956a);
        }

        public final int hashCode() {
            return this.f3956a.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s9.c f3957a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s9.c provider) {
            super(null);
            s.g(provider, "provider");
            this.f3957a = provider;
        }

        @Override // wa.a
        public final pa.b a(List list) {
            return (pa.b) this.f3957a.invoke(list);
        }
    }

    public a(k kVar) {
    }

    public abstract pa.b a(List list);
}
