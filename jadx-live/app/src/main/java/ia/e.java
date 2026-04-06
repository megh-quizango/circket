package ia;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends k9.j implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2344j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, i9.e eVar, int i10) {
        super(2, eVar);
        this.f2344j = i10;
        this.m = obj;
    }

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        switch (this.f2344j) {
            case 0:
                e eVar2 = new e((f) this.m, eVar, 0);
                eVar2.l = obj;
                return eVar2;
            case 1:
                e eVar3 = new e((g) this.m, eVar, 1);
                eVar3.l = obj;
                return eVar3;
            default:
                e eVar4 = new e((ha.k) this.m, eVar, 2);
                eVar4.l = obj;
                return eVar4;
        }
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2344j) {
            case 0:
                return ((e) create((ga.w) obj, (i9.e) obj2)).invokeSuspend(r0.f1833a);
            case 1:
                return ((e) create((ha.k) obj, (i9.e) obj2)).invokeSuspend(r0.f1833a);
            default:
                return ((e) create(obj, (i9.e) obj2)).invokeSuspend(r0.f1833a);
        }
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f2344j) {
            case 0:
                j9.a aVar = j9.a.f2417j;
                int i10 = this.k;
                if (i10 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    ga.w wVar = (ga.w) this.l;
                    f fVar = (f) this.m;
                    this.k = 1;
                    if (fVar.e(wVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
                return r0.f1833a;
            case 1:
                j9.a aVar2 = j9.a.f2417j;
                int i11 = this.k;
                if (i11 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    ha.k kVar = (ha.k) this.l;
                    g gVar = (g) this.m;
                    this.k = 1;
                    if (gVar.i(kVar, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
                return r0.f1833a;
            default:
                j9.a aVar3 = j9.a.f2417j;
                int i12 = this.k;
                if (i12 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    Object obj2 = this.l;
                    ha.k kVar2 = (ha.k) this.m;
                    this.k = 1;
                    if (kVar2.emit(obj2, this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
                return r0.f1833a;
        }
    }
}
