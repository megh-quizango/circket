package e8;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends b {
    @Override // e8.b
    public final d8.b a(Object obj, Object obj2) {
        ViewPager attachable = (ViewPager) obj;
        s.g(attachable, "attachable");
        return new h(attachable);
    }

    @Override // e8.b
    public final Object b(Object obj) {
        ViewPager attachable = (ViewPager) obj;
        s.g(attachable, "attachable");
        return attachable.getAdapter();
    }

    @Override // e8.b
    public final void c(Object obj, Object obj2, a aVar) {
        ViewPager attachable = (ViewPager) obj;
        s.g(attachable, "attachable");
        ((PagerAdapter) obj2).registerDataSetObserver(new i(aVar, 0));
    }
}
