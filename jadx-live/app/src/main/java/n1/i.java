package n1;

import java.util.HashMap;
import java.util.Map;
import n1.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2675a;
    public Integer b;
    public q c;
    public Long d;
    public Long e;
    public HashMap f;
    public Integer g;
    public String h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f2676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f2677j;

    @Override // n1.r.a
    public final Map b() {
        HashMap map = this.f;
        if (map != null) {
            return map;
        }
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    }

    public final j c() {
        String strS = this.f2675a == null ? " transportName" : "";
        if (this.c == null) {
            strS = strS.concat(" encodedPayload");
        }
        if (this.d == null) {
            strS = androidx.compose.foundation.b.s(strS, " eventMillis");
        }
        if (this.e == null) {
            strS = androidx.compose.foundation.b.s(strS, " uptimeMillis");
        }
        if (this.f == null) {
            strS = androidx.compose.foundation.b.s(strS, " autoMetadata");
        }
        if (strS.isEmpty()) {
            return new j(this.f2675a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f, this.g, this.h, this.f2676i, this.f2677j);
        }
        throw new IllegalStateException("Missing required properties:".concat(strS));
    }
}
