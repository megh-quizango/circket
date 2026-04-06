package s0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class f implements l0.i0, l0.f0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bitmap f3148j;
    public final m0.d k;

    public f(@NonNull Bitmap bitmap, @NonNull m0.d dVar) {
        f1.h.c(bitmap, "Bitmap must not be null");
        this.f3148j = bitmap;
        f1.h.c(dVar, "BitmapPool must not be null");
        this.k = dVar;
    }

    public static f b(Bitmap bitmap, m0.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new f(bitmap, dVar);
    }

    @Override // l0.i0
    public final Class a() {
        return Bitmap.class;
    }

    @Override // l0.i0
    public final Object get() {
        return this.f3148j;
    }

    @Override // l0.i0
    public final int getSize() {
        return f1.q.c(this.f3148j);
    }

    @Override // l0.f0
    public final void initialize() {
        this.f3148j.prepareToDraw();
    }

    @Override // l0.i0
    public final void recycle() {
        this.k.b(this.f3148j);
    }
}
