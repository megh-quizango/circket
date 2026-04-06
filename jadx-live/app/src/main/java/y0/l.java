package y0;

import android.content.Context;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import s0.k0;
import s0.m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4011a;
    public final Object b;

    public l(n nVar) {
        this.f4011a = new HashMap();
        this.b = nVar;
    }

    public static k0 a(ImageDecoder.Source source, int i10, int i11, j0.j jVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new r0.b(i10, i11, jVar));
        if (s0.d.j(drawableDecodeDrawable)) {
            return new k0(s0.d.f(drawableDecodeDrawable), 1);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    public com.bumptech.glide.p b(Context context, com.bumptech.glide.c cVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z10) {
        f1.q.a();
        f1.q.a();
        HashMap map = (HashMap) this.f4011a;
        com.bumptech.glide.p pVar = (com.bumptech.glide.p) map.get(lifecycle);
        if (pVar != null) {
            return pVar;
        }
        i iVar = new i(lifecycle);
        n nVar = (n) this.b;
        m0 m0Var = new m0(this, fragmentManager);
        ((m0) nVar).getClass();
        com.bumptech.glide.p pVar2 = new com.bumptech.glide.p(cVar, iVar, m0Var, context);
        map.put(lifecycle, pVar2);
        iVar.f(new k(this, lifecycle));
        if (z10) {
            pVar2.onStart();
        }
        return pVar2;
    }

    public l(ArrayList arrayList, m0.b bVar) {
        this.f4011a = arrayList;
        this.b = bVar;
    }
}
