package s0;

import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class b implements j0.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0.d f3141a;
    public final j0.m b;

    public b(m0.d dVar, j0.m mVar) {
        this.f3141a = dVar;
        this.b = mVar;
    }

    @Override // j0.c
    public final boolean a(Object obj, File file, j0.j jVar) {
        return this.b.a(new f(((BitmapDrawable) ((l0.i0) obj).get()).getBitmap(), this.f3141a), file, jVar);
    }

    @Override // j0.m
    public final int b(j0.j jVar) {
        return this.b.b(jVar);
    }
}
