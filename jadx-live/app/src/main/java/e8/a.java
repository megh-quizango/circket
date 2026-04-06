package e8;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends t implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.tbuonomo.viewpagerdotsindicator.a f1897j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.tbuonomo.viewpagerdotsindicator.a aVar) {
        super(0);
        this.f1897j = aVar;
    }

    @Override // s9.a
    public final Object invoke() {
        com.tbuonomo.viewpagerdotsindicator.a aVar = this.f1897j;
        aVar.post(new d8.a(aVar, 3));
        return r0.f1833a;
    }
}
