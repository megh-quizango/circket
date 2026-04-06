package s2;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f3171a = new HashMap();
    public final HashSet b = new HashSet();
    public j2.f c;
    public boolean d;
    public boolean e;

    public final boolean a(k kVar) {
        int id = kVar.getId();
        Integer numValueOf = Integer.valueOf(id);
        HashSet hashSet = this.b;
        if (hashSet.contains(numValueOf)) {
            return false;
        }
        k kVar2 = (k) this.f3171a.get(Integer.valueOf(c()));
        if (kVar2 != null) {
            e(kVar2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id));
        if (!kVar.isChecked()) {
            kVar.setChecked(true);
        }
        return zAdd;
    }

    public final ArrayList b(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet(this.b);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof k) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public final int c() {
        if (!this.d) {
            return -1;
        }
        HashSet hashSet = this.b;
        if (hashSet.isEmpty()) {
            return -1;
        }
        return ((Integer) hashSet.iterator().next()).intValue();
    }

    public final void d() {
        j2.f fVar = this.c;
        if (fVar != null) {
            new HashSet(this.b);
            j2.g gVar = fVar.f2401a;
            j2.i iVar = gVar.p;
            if (iVar != null) {
                gVar.f2403q.b(gVar);
                j2.g gVar2 = ((j2.f) iVar).f2401a;
                if (gVar2.f2403q.d) {
                    gVar2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    public final boolean e(k kVar, boolean z10) {
        int id = kVar.getId();
        Integer numValueOf = Integer.valueOf(id);
        HashSet hashSet = this.b;
        if (!hashSet.contains(numValueOf)) {
            return false;
        }
        if (z10 && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id))) {
            kVar.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id));
        if (kVar.isChecked()) {
            kVar.setChecked(false);
        }
        return zRemove;
    }
}
