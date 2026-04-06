package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends g {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l writer, boolean z10) {
        super(writer);
        kotlin.jvm.internal.s.g(writer, "writer");
        this.c = z10;
    }

    @Override // va.g
    public final void j(String value) {
        kotlin.jvm.internal.s.g(value, "value");
        if (this.c) {
            super.j(value);
        } else {
            h(value);
        }
    }
}
