package e8;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements d8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f1899a;
    public final /* synthetic */ ViewPager2 b;

    public d(ViewPager2 viewPager2) {
        this.b = viewPager2;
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
        ViewPager2 viewPager2 = this.b;
        s.g(viewPager2, "<this>");
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        return (adapter != null ? adapter.getItemCount() : 0) > 0;
    }

    @Override // d8.b
    public final void d() {
        c cVar = this.f1899a;
        if (cVar != null) {
            this.b.unregisterOnPageChangeCallback(cVar);
        }
    }

    @Override // d8.b
    public final void e(d8.h onPageChangeListenerHelper) {
        s.g(onPageChangeListenerHelper, "onPageChangeListenerHelper");
        c cVar = new c(onPageChangeListenerHelper);
        this.f1899a = cVar;
        this.b.registerOnPageChangeCallback(cVar);
    }

    @Override // d8.b
    public final int getCount() {
        RecyclerView.Adapter adapter = this.b.getAdapter();
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }
}
