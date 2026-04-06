package v2;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class l implements MenuPresenter {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public j f3875j;
    public boolean k = false;
    public int l;

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final int getId() {
        return this.l;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final MenuView getMenuView(ViewGroup viewGroup) {
        return this.f3875j;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void initForMenu(Context context, MenuBuilder menuBuilder) {
        this.f3875j.initialize(menuBuilder);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof k) {
            j jVar = this.f3875j;
            k kVar = (k) parcelable;
            int i10 = kVar.f3874j;
            int size = jVar.V.b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    break;
                }
                MenuItem menuItemA = jVar.V.a(i11);
                if (i10 == menuItemA.getItemId()) {
                    jVar.f3864q = i10;
                    jVar.f3865r = i11;
                    jVar.setCheckedItem(menuItemA);
                    break;
                }
                i11++;
            }
            Context context = this.f3875j.getContext();
            s2.w wVar = kVar.k;
            SparseArray sparseArray = new SparseArray(wVar.size());
            for (int i12 = 0; i12 < wVar.size(); i12++) {
                int iKeyAt = wVar.keyAt(i12);
                a2.c cVar = (a2.c) wVar.valueAt(i12);
                sparseArray.put(iKeyAt, cVar != null ? new a2.a(context, cVar) : null);
            }
            j jVar2 = this.f3875j;
            SparseArray sparseArray2 = jVar2.E;
            for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                int iKeyAt2 = sparseArray.keyAt(i13);
                if (sparseArray2.indexOfKey(iKeyAt2) < 0) {
                    sparseArray2.append(iKeyAt2, (a2.a) sparseArray.get(iKeyAt2));
                }
            }
            i[] iVarArr = jVar2.p;
            if (iVarArr != null) {
                for (i iVar : iVarArr) {
                    if (iVar instanceof f) {
                        f fVar = (f) iVar;
                        a2.a aVar = (a2.a) sparseArray2.get(fVar.getId());
                        if (aVar != null) {
                            fVar.setBadge(aVar);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final Parcelable onSaveInstanceState() {
        k kVar = new k();
        kVar.f3874j = this.f3875j.getSelectedItemId();
        SparseArray<a2.a> badgeDrawables = this.f3875j.getBadgeDrawables();
        s2.w wVar = new s2.w();
        for (int i10 = 0; i10 < badgeDrawables.size(); i10++) {
            int iKeyAt = badgeDrawables.keyAt(i10);
            a2.a aVarValueAt = badgeDrawables.valueAt(i10);
            wVar.put(iKeyAt, aVarValueAt != null ? aVarValueAt.n.f126a : null);
        }
        kVar.k = wVar;
        return kVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void setCallback(MenuPresenter.Callback callback) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void updateMenuView(boolean z10) {
        h hVar;
        AutoTransition autoTransition;
        if (this.k) {
            return;
        }
        if (z10) {
            this.f3875j.a();
            return;
        }
        j jVar = this.f3875j;
        h hVar2 = jVar.V;
        if (hVar2 == null || jVar.p == null) {
            return;
        }
        jVar.U.k = true;
        hVar2.b();
        jVar.U.k = false;
        if (jVar.p != null && (hVar = jVar.V) != null && hVar.b.size() == jVar.p.length) {
            for (int i10 = 0; i10 < jVar.p.length; i10++) {
                if (!(jVar.V.a(i10) instanceof a) || (jVar.p[i10] instanceof c)) {
                    boolean z11 = jVar.V.a(i10).hasSubMenu() && !(jVar.p[i10] instanceof n);
                    boolean z12 = (jVar.V.a(i10).hasSubMenu() || (jVar.p[i10] instanceof f)) ? false : true;
                    if ((jVar.V.a(i10) instanceof a) || (!z11 && !z12)) {
                    }
                }
            }
            int i11 = jVar.f3864q;
            int size = jVar.V.b.size();
            for (int i12 = 0; i12 < size; i12++) {
                MenuItem menuItemA = jVar.V.a(i12);
                if (menuItemA.isChecked()) {
                    jVar.setCheckedItem(menuItemA);
                    jVar.f3864q = menuItemA.getItemId();
                    jVar.f3865r = i12;
                }
            }
            if (i11 != jVar.f3864q && (autoTransition = jVar.f3863j) != null) {
                TransitionManager.beginDelayedTransition(jVar, autoTransition);
            }
            int i13 = jVar.n;
            boolean z13 = i13 != -1 ? i13 == 0 : jVar.getCurrentVisibleContentItemCount() > 3;
            for (int i14 = 0; i14 < size; i14++) {
                jVar.U.k = true;
                jVar.p[i14].setExpanded(jVar.f3858d0);
                i iVar = jVar.p[i14];
                if (iVar instanceof f) {
                    f fVar = (f) iVar;
                    fVar.setLabelVisibilityMode(jVar.n);
                    fVar.setItemIconGravity(jVar.o);
                    fVar.setItemGravity(jVar.Q);
                    fVar.setShifting(z13);
                }
                if (jVar.V.a(i14) instanceof MenuItemImpl) {
                    jVar.p[i14].initialize((MenuItemImpl) jVar.V.a(i14), 0);
                }
                jVar.U.k = false;
            }
            return;
        }
        jVar.a();
    }
}
