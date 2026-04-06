package ga;

import d9.r0;
import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d extends kotlin.jvm.internal.p implements s9.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2194j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, obj, cls, str, str2, i11);
        this.f2194j = i12;
    }

    @Override // s9.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f2194j) {
            case 0:
                s9.c cVar = ((c) this.receiver).k;
                kotlin.jvm.internal.s.d(cVar);
                f0.i(cVar, obj2, (i9.j) obj3);
                break;
            default:
                Object obj4 = ((n) obj2).f2205a;
                i9.j jVar = (i9.j) obj3;
                s9.c cVar2 = ((c) this.receiver).k;
                kotlin.jvm.internal.s.d(cVar2);
                if (obj4 instanceof m) {
                    obj4 = null;
                }
                kotlin.jvm.internal.s.d(obj4);
                f0.i(cVar2, obj4, jVar);
                break;
        }
        return r0.f1833a;
    }
}
