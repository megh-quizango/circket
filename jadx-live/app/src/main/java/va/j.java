package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends g {
    public final ua.b c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l writer, ua.b json) {
        super(writer);
        kotlin.jvm.internal.s.g(writer, "writer");
        kotlin.jvm.internal.s.g(json, "json");
        this.c = json;
    }

    @Override // va.g
    public final void a() {
        this.b = true;
        this.d++;
    }

    @Override // va.g
    public final void b() {
        this.b = false;
        h("\n");
        int i10 = this.d;
        for (int i11 = 0; i11 < i10; i11++) {
            h(this.c.f3798a.g);
        }
    }

    @Override // va.g
    public final void c() {
        if (this.b) {
            this.b = false;
        } else {
            b();
        }
    }

    @Override // va.g
    public final void k() {
        e(' ');
    }

    @Override // va.g
    public final void l() {
        this.d--;
    }
}
