package t1;

import java.util.Set;
import t1.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends e.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f3643a;
    public Long b;
    public Set c;

    public final c a() {
        String strS = this.f3643a == null ? " delta" : "";
        if (this.b == null) {
            strS = strS.concat(" maxAllowedDelay");
        }
        if (this.c == null) {
            strS = androidx.compose.foundation.b.s(strS, " flags");
        }
        if (strS.isEmpty()) {
            return new c(this.f3643a.longValue(), this.b.longValue(), this.c);
        }
        throw new IllegalStateException("Missing required properties:".concat(strS));
    }
}
