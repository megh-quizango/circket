package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends b {
    public final ua.i g;

    public /* synthetic */ v(ua.b bVar, ua.i iVar, String str, int i10, kotlin.jvm.internal.k kVar) {
        this(bVar, iVar, (i10 & 4) != 0 ? null : str);
    }

    @Override // sa.c
    public final int decodeElementIndex(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return 0;
    }

    @Override // va.b
    public final ua.i t(String tag) {
        kotlin.jvm.internal.s.g(tag, "tag");
        if (tag == "primitive") {
            return this.g;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // va.b
    public final ua.i v() {
        return this.g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ua.b json, ua.i value, String str) {
        super(json, value, str, null);
        kotlin.jvm.internal.s.g(json, "json");
        kotlin.jvm.internal.s.g(value, "value");
        this.g = value;
        this.f3680a.add("primitive");
    }
}
