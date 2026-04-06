package q0;

import j0.j;
import java.io.InputStream;
import java.net.URL;
import p0.c0;
import p0.d0;
import p0.e0;
import p0.k0;
import p0.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class i implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f2914a;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a implements e0 {
        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new i(k0Var.b(s.class, InputStream.class));
        }
    }

    public i(d0 d0Var) {
        this.f2914a = d0Var;
    }

    @Override // p0.d0
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j jVar) {
        return this.f2914a.b(new s((URL) obj), i10, i11, jVar);
    }
}
