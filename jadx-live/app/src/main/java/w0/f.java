package w0;

import android.content.Context;
import android.graphics.Bitmap;
import j0.n;
import java.security.MessageDigest;
import l0.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class f implements n {
    public final n b;

    public f(n nVar) {
        f1.h.c(nVar, "Argument must not be null");
        this.b = nVar;
    }

    @Override // j0.n
    public final i0 a(Context context, i0 i0Var, int i10, int i11) {
        c cVar = (c) i0Var.get();
        i0 fVar = new s0.f(((i) cVar.f3940j.b).l, com.bumptech.glide.c.a(context).f995j);
        n nVar = this.b;
        i0 i0VarA = nVar.a(context, fVar, i10, i11);
        if (!fVar.equals(i0VarA)) {
            fVar.recycle();
        }
        ((i) cVar.f3940j.b).c(nVar, (Bitmap) i0VarA.get());
        return i0Var;
    }

    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.b.equals(((f) obj).b);
        }
        return false;
    }

    @Override // j0.g
    public final int hashCode() {
        return this.b.hashCode();
    }
}
