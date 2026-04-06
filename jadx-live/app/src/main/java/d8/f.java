package d8;

import android.view.View;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends h {
    public final /* synthetic */ DotsIndicator c;

    public f(DotsIndicator dotsIndicator) {
        this.c = dotsIndicator;
    }

    @Override // d8.h
    public final int a() {
        return this.c.f1771j.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00cb  */
    @Override // d8.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(float r8, int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.f.c(float, int, int):void");
    }

    @Override // d8.h
    public final void d(int i10) {
        DotsIndicator dotsIndicator = this.c;
        Object obj = dotsIndicator.f1771j.get(i10);
        s.f(obj, "get(...)");
        g.a((View) obj, (int) dotsIndicator.getDotsSize());
        dotsIndicator.c(i10);
    }
}
