package u;

import androidx.annotation.Nullable;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class x extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3742i;

    public x(f0.c cVar) {
        this(cVar, null);
    }

    @Override // u.e
    public final float c() {
        return 1.0f;
    }

    @Override // u.e
    public final Object f() {
        f0.c cVar = this.e;
        Object obj = this.f3742i;
        float f = this.d;
        return cVar.b(0.0f, 0.0f, obj, obj, f, f, f);
    }

    @Override // u.e
    public final Object g(f0.a aVar, float f) {
        return f();
    }

    @Override // u.e
    public final void i() {
        if (this.e != null) {
            super.i();
        }
    }

    @Override // u.e
    public final void j(float f) {
        this.d = f;
    }

    public x(f0.c cVar, @Nullable Object obj) {
        super(Collections.EMPTY_LIST);
        k(cVar);
        this.f3742i = obj;
    }
}
