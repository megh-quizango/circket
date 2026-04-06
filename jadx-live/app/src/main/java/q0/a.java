package q0;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.n;
import j0.j;
import java.util.ArrayDeque;
import p0.a0;
import p0.b0;
import p0.c0;
import p0.d0;
import p0.e0;
import p0.k0;
import p0.s;
import p0.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class a implements d0 {
    public static final j0.i b = j0.i.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f2901a;

    /* JADX INFO: renamed from: q0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class C0235a implements e0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final b0 f2902j = new b0(500);

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new a(this.f2902j);
        }
    }

    public a() {
        this(null);
    }

    @Override // p0.d0
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j jVar) {
        s sVar = (s) obj;
        b0 b0Var = this.f2901a;
        if (b0Var != null) {
            z zVar = b0Var.f2784a;
            a0 a0VarA = a0.a(sVar);
            Object objA = zVar.a(a0VarA);
            ArrayDeque arrayDeque = a0.b;
            synchronized (arrayDeque) {
                arrayDeque.offer(a0VarA);
            }
            s sVar2 = (s) objA;
            if (sVar2 == null) {
                zVar.d(a0.a(sVar), sVar);
            } else {
                sVar = sVar2;
            }
        }
        return new c0(sVar, new n(sVar, ((Integer) jVar.c(b)).intValue()));
    }

    public a(@Nullable b0 b0Var) {
        this.f2901a = b0Var;
    }
}
