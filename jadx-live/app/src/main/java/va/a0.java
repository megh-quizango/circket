package va;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends k9.i implements s9.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3911j;
    public /* synthetic */ d9.c k;
    public final /* synthetic */ c0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c0 c0Var, i9.e eVar) {
        super(3, eVar);
        this.l = c0Var;
    }

    @Override // s9.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        a0 a0Var = new a0(this.l, (i9.e) obj3);
        a0Var.k = (d9.c) obj;
        return a0Var.invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        c0 c0Var = this.l;
        a aVar = c0Var.f3914a;
        j9.a aVar2 = j9.a.f2417j;
        int i10 = this.f3911j;
        if (i10 == 0) {
            com.bumptech.glide.d.p0(obj);
            d9.c cVar = this.k;
            byte bS = aVar.s();
            if (bS == 1) {
                return c0Var.d(true);
            }
            if (bS == 0) {
                return c0Var.d(false);
            }
            if (bS != 6) {
                if (bS == 8) {
                    return c0Var.c();
                }
                a.n(aVar, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f3911j = 1;
            obj = c0.a(c0Var, cVar, this);
            if (obj == aVar2) {
                return aVar2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
        }
        return (ua.i) obj;
    }
}
