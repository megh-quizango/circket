package p0;

import android.net.Uri;
import androidx.webkit.ProxyConfig;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class s0 implements d0 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList(ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS)));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f2812a;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a implements e0 {
        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new s0(k0Var.b(s.class, InputStream.class));
        }
    }

    public s0(d0 d0Var) {
        this.f2812a = d0Var;
    }

    @Override // p0.d0
    public final boolean a(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        return this.f2812a.b(new s(((Uri) obj).toString()), i10, i11, jVar);
    }
}
