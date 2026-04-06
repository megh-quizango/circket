package x0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import j0.j;
import java.io.ByteArrayOutputStream;
import l0.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap.CompressFormat f3973a;
    public final int b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // x0.e
    public final i0 a(i0 i0Var, j jVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) i0Var.get()).compress(this.f3973a, this.b, byteArrayOutputStream);
        i0Var.recycle();
        return new t0.b(byteArrayOutputStream.toByteArray());
    }

    public a(@NonNull Bitmap.CompressFormat compressFormat, int i10) {
        this.f3973a = compressFormat;
        this.b = i10;
    }
}
