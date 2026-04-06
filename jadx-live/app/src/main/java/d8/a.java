package d8;

import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1807j;
    public final /* synthetic */ com.tbuonomo.viewpagerdotsindicator.a k;

    public /* synthetic */ a(com.tbuonomo.viewpagerdotsindicator.a aVar, int i10) {
        this.f1807j = i10;
        this.k = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1807j;
        com.tbuonomo.viewpagerdotsindicator.a this$0 = this.k;
        switch (i10) {
            case 0:
                int i11 = com.tbuonomo.viewpagerdotsindicator.a.f1770q;
                s.g(this$0, "this$0");
                this$0.d();
                break;
            case 1:
                int i12 = com.tbuonomo.viewpagerdotsindicator.a.f1770q;
                ArrayList arrayList = this$0.f1771j;
                int size = arrayList.size();
                b bVar = this$0.p;
                s.d(bVar);
                int i13 = 0;
                if (size < bVar.getCount()) {
                    b bVar2 = this$0.p;
                    s.d(bVar2);
                    int count = bVar2.getCount() - arrayList.size();
                    for (int i14 = 0; i14 < count; i14++) {
                        this$0.a(i14);
                    }
                } else {
                    int size2 = arrayList.size();
                    b bVar3 = this$0.p;
                    s.d(bVar3);
                    if (size2 > bVar3.getCount()) {
                        int size3 = arrayList.size();
                        b bVar4 = this$0.p;
                        s.d(bVar4);
                        int count2 = size3 - bVar4.getCount();
                        for (int i15 = 0; i15 < count2; i15++) {
                            this$0.f();
                        }
                    }
                }
                this$0.e();
                int size4 = arrayList.size();
                while (i13 < size4) {
                    Object obj = arrayList.get(i13);
                    i13++;
                    g.a((ImageView) obj, (int) this$0.m);
                }
                b bVar5 = this$0.p;
                s.d(bVar5);
                if (bVar5.c()) {
                    b bVar6 = this$0.p;
                    s.d(bVar6);
                    bVar6.d();
                    f fVarB = this$0.b();
                    b bVar7 = this$0.p;
                    s.d(bVar7);
                    bVar7.e(fVarB);
                    b bVar8 = this$0.p;
                    s.d(bVar8);
                    fVarB.b(0.0f, bVar8.a());
                }
                break;
            case 2:
                int i16 = com.tbuonomo.viewpagerdotsindicator.a.f1770q;
                s.g(this$0, "this$0");
                this$0.d();
                break;
            default:
                s.g(this$0, "$baseDotsIndicator");
                this$0.d();
                break;
        }
    }
}
