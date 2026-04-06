package ia;

import d9.r0;
import ea.c0;
import kotlin.jvm.internal.l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends k9.j implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2346j = 1;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ l m;
    public final /* synthetic */ ha.k n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, ha.k kVar, i9.e eVar) {
        super(2, eVar);
        this.m = lVar;
        this.n = kVar;
    }

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        switch (this.f2346j) {
            case 0:
                return new i(this.m, this.n, this.l, eVar);
            default:
                i iVar = new i(this.m, this.n, eVar);
                iVar.l = obj;
                return iVar;
        }
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        i9.e eVar = (i9.e) obj2;
        switch (this.f2346j) {
        }
        return ((i) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f2346j) {
            case 0:
                j9.a aVar = j9.a.f2417j;
                int i10 = this.k;
                if (i10 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    s9.f fVar = this.m.n;
                    Object obj2 = this.l;
                    this.k = 1;
                    if (fVar.invoke(this.n, obj2, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
                return r0.f1833a;
            default:
                j9.a aVar2 = j9.a.f2417j;
                int i11 = this.k;
                if (i11 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    c0 c0Var = (c0) this.l;
                    l0 l0Var = new l0();
                    l lVar = this.m;
                    ha.j jVar = lVar.m;
                    k kVar = new k(l0Var, c0Var, lVar, this.n);
                    this.k = 1;
                    if (jVar.collect(kVar, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
                return r0.f1833a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, ha.k kVar, Object obj, i9.e eVar) {
        super(2, eVar);
        this.m = lVar;
        this.n = kVar;
        this.l = obj;
    }
}
