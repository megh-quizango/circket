package j2;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.Chip;
import o3.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f2406j;
    public final /* synthetic */ g k;

    public j(g gVar) {
        this.k = gVar;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        g gVar = this.k;
        if (view == gVar && (view2 instanceof Chip)) {
            if (view2.getId() == -1) {
                view2.setId(View.generateViewId());
            }
            s2.a aVar = gVar.f2403q;
            Chip chip = (Chip) view2;
            aVar.f3171a.put(Integer.valueOf(chip.getId()), chip);
            if (chip.isChecked()) {
                aVar.a(chip);
            }
            chip.setInternalOnCheckedChangeListener(new x(aVar, 6));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f2406j;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        g gVar = this.k;
        if (view == gVar && (view2 instanceof Chip)) {
            s2.a aVar = gVar.f2403q;
            Chip chip = (Chip) view2;
            aVar.getClass();
            chip.setInternalOnCheckedChangeListener(null);
            aVar.f3171a.remove(Integer.valueOf(chip.getId()));
            aVar.b.remove(Integer.valueOf(chip.getId()));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f2406j;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
    }
}
