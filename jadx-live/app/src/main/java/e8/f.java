package e8;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends b {
    @Override // e8.b
    public final d8.b a(Object obj, Object obj2) {
        ViewPager2 attachable = (ViewPager2) obj;
        s.g(attachable, "attachable");
        return new d(attachable);
    }

    @Override // e8.b
    public final Object b(Object obj) {
        ViewPager2 attachable = (ViewPager2) obj;
        s.g(attachable, "attachable");
        return attachable.getAdapter();
    }

    @Override // e8.b
    public final void c(Object obj, Object obj2, a aVar) {
        ViewPager2 attachable = (ViewPager2) obj;
        s.g(attachable, "attachable");
        ((RecyclerView.Adapter) obj2).registerAdapterDataObserver(new e(aVar));
    }
}
