package s0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class v implements j0.n {
    public final j0.n b;
    public final boolean c;

    public v(j0.n nVar, boolean z10) {
        this.b = nVar;
        this.c = z10;
    }

    @Override // j0.n
    public final l0.i0 a(Context context, l0.i0 i0Var, int i10, int i11) {
        m0.d dVar = com.bumptech.glide.c.a(context).f995j;
        Drawable drawable = (Drawable) i0Var.get();
        f fVarA = u.a(dVar, drawable, i10, i11);
        if (fVarA != null) {
            l0.i0 i0VarA = this.b.a(context, fVarA, i10, i11);
            if (!i0VarA.equals(fVarA)) {
                return new d0(context.getResources(), i0VarA);
            }
            i0VarA.recycle();
            return i0Var;
        }
        if (!this.c) {
            return i0Var;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.b.equals(((v) obj).b);
        }
        return false;
    }

    @Override // j0.g
    public final int hashCode() {
        return this.b.hashCode();
    }
}
