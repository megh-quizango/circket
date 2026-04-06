package n1;

import n1.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2682a;
    public byte[] b;
    public k1.f c;

    public final m a() {
        String strConcat = this.f2682a == null ? " backendName" : "";
        if (this.c == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new m(this.f2682a, this.b, this.c);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }
}
