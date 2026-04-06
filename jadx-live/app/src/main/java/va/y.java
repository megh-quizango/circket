package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends b {
    public final ua.c g;
    public final int h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3935i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ua.b json, ua.c value) {
        super(json, value, null, 4, null);
        kotlin.jvm.internal.s.g(json, "json");
        kotlin.jvm.internal.s.g(value, "value");
        this.g = value;
        this.h = value.f3799j.size();
        this.f3935i = -1;
    }

    @Override // sa.c
    public final int decodeElementIndex(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        int i10 = this.f3935i;
        if (i10 >= this.h - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f3935i = i11;
        return i11;
    }

    @Override // ta.n0
    public final String q(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // va.b
    public final ua.i t(String tag) {
        kotlin.jvm.internal.s.g(tag, "tag");
        return (ua.i) this.g.f3799j.get(Integer.parseInt(tag));
    }

    @Override // va.b
    public final ua.i v() {
        return this.g;
    }
}
