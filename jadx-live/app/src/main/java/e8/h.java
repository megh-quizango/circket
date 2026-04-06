package e8;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements d8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f1902a;
    public final /* synthetic */ ViewPager b;

    public h(ViewPager viewPager) {
        this.b = viewPager;
    }

    @Override // d8.b
    public final int a() {
        return this.b.getCurrentItem();
    }

    @Override // d8.b
    public final void b(int i10) {
        this.b.setCurrentItem(i10, true);
    }

    @Override // d8.b
    public final boolean c() {
        ViewPager viewPager = this.b;
        s.g(viewPager, "<this>");
        PagerAdapter adapter = viewPager.getAdapter();
        return (adapter != null ? adapter.getCount() : 0) > 0;
    }

    @Override // d8.b
    public final void d() {
        g gVar = this.f1902a;
        if (gVar != null) {
            this.b.removeOnPageChangeListener(gVar);
        }
    }

    @Override // d8.b
    public final void e(d8.h onPageChangeListenerHelper) {
        s.g(onPageChangeListenerHelper, "onPageChangeListenerHelper");
        g gVar = new g(onPageChangeListenerHelper);
        this.f1902a = gVar;
        this.b.addOnPageChangeListener(gVar);
    }

    @Override // d8.b
    public final int getCount() {
        PagerAdapter adapter = this.b.getAdapter();
        if (adapter != null) {
            return adapter.getCount();
        }
        return 0;
    }
}
