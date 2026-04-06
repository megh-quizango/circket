package s2;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.SubMenu;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.NavigationMenuItemView;
import java.util.ArrayList;
import s2.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3237a = new ArrayList();
    public MenuItemImpl b;
    public boolean c;
    public final /* synthetic */ o d;

    public q(o oVar) {
        this.d = oVar;
        a();
    }

    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        ArrayList arrayList = this.f3237a;
        arrayList.clear();
        arrayList.add(new r());
        o oVar = this.d;
        int size = oVar.m.getVisibleItems().size();
        boolean z10 = false;
        int i10 = -1;
        int i11 = 0;
        boolean z11 = false;
        int size2 = 0;
        while (i11 < size) {
            MenuItemImpl menuItemImpl = oVar.m.getVisibleItems().get(i11);
            if (menuItemImpl.isChecked()) {
                b(menuItemImpl);
            }
            if (menuItemImpl.isCheckable()) {
                menuItemImpl.setExclusiveCheckable(z10);
            }
            if (menuItemImpl.hasSubMenu()) {
                SubMenu subMenu = menuItemImpl.getSubMenu();
                if (subMenu.hasVisibleItems()) {
                    if (i11 != 0) {
                        arrayList.add(new o.b(oVar.K, z10 ? 1 : 0));
                    }
                    arrayList.add(new t(menuItemImpl));
                    int size3 = subMenu.size();
                    int i12 = z10 ? 1 : 0;
                    int i13 = i12;
                    while (i12 < size3) {
                        MenuItemImpl menuItemImpl2 = (MenuItemImpl) subMenu.getItem(i12);
                        if (menuItemImpl2.isVisible()) {
                            if (i13 == 0 && menuItemImpl2.getIcon() != null) {
                                i13 = 1;
                            }
                            if (menuItemImpl2.isCheckable()) {
                                menuItemImpl2.setExclusiveCheckable(z10);
                            }
                            if (menuItemImpl2.isChecked()) {
                                b(menuItemImpl2);
                            }
                            arrayList.add(new t(menuItemImpl2));
                        }
                        i12++;
                        z10 = false;
                    }
                    if (i13 != 0) {
                        int size4 = arrayList.size();
                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                            ((t) arrayList.get(size5)).b = true;
                        }
                    }
                }
            } else {
                int groupId = menuItemImpl.getGroupId();
                if (groupId != i10) {
                    size2 = arrayList.size();
                    z11 = menuItemImpl.getIcon() != null;
                    if (i11 != 0) {
                        size2++;
                        int i14 = oVar.K;
                        arrayList.add(new o.b(i14, i14));
                    }
                } else if (!z11 && menuItemImpl.getIcon() != null) {
                    int size6 = arrayList.size();
                    for (int i15 = size2; i15 < size6; i15++) {
                        ((t) arrayList.get(i15)).b = true;
                    }
                    z11 = true;
                }
                t tVar = new t(menuItemImpl);
                tVar.b = z11;
                arrayList.add(tVar);
                i10 = groupId;
            }
            i11++;
            z10 = false;
        }
        this.c = z10;
    }

    public final void b(MenuItemImpl menuItemImpl) {
        if (this.b == menuItemImpl || !menuItemImpl.isCheckable()) {
            return;
        }
        MenuItemImpl menuItemImpl2 = this.b;
        if (menuItemImpl2 != null) {
            menuItemImpl2.setChecked(false);
        }
        this.b = menuItemImpl;
        menuItemImpl.setChecked(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f3237a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        s sVar = (s) this.f3237a.get(i10);
        if (sVar instanceof o.b) {
            return 2;
        }
        if (sVar instanceof r) {
            return 3;
        }
        if (sVar instanceof t) {
            return ((t) sVar).f3238a.hasSubMenu() ? 1 : 0;
        }
        throw new RuntimeException("Unknown item type.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        o.f fVar = (o.f) viewHolder;
        int itemViewType = getItemViewType(i10);
        ArrayList arrayList = this.f3237a;
        o oVar = this.d;
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    return;
                }
                o.b bVar = (o.b) arrayList.get(i10);
                fVar.itemView.setPaddingRelative(oVar.C, bVar.f3234a, oVar.D, bVar.b);
                return;
            }
            TextView textView = (TextView) fVar.itemView;
            textView.setText(((t) arrayList.get(i10)).f3238a.getTitle());
            TextViewCompat.setTextAppearance(textView, oVar.f3224q);
            textView.setPaddingRelative(oVar.E, textView.getPaddingTop(), oVar.F, textView.getPaddingBottom());
            ColorStateList colorStateList = oVar.f3225r;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            ViewCompat.setAccessibilityDelegate(textView, new p(this, i10, true));
            return;
        }
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) fVar.itemView;
        navigationMenuItemView.setIconTintList(oVar.f3229v);
        navigationMenuItemView.setTextAppearance(oVar.f3226s);
        ColorStateList colorStateList2 = oVar.f3228u;
        if (colorStateList2 != null) {
            navigationMenuItemView.setTextColor(colorStateList2);
        }
        Drawable drawable = oVar.f3230w;
        navigationMenuItemView.setBackground(drawable != null ? drawable.getConstantState().newDrawable() : null);
        RippleDrawable rippleDrawable = oVar.f3231x;
        if (rippleDrawable != null) {
            navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
        }
        t tVar = (t) arrayList.get(i10);
        navigationMenuItemView.setNeedsEmptyIcon(tVar.b);
        int i11 = oVar.f3232y;
        int i12 = oVar.f3233z;
        navigationMenuItemView.setPadding(i11, i12, i11, i12);
        navigationMenuItemView.setIconPadding(oVar.A);
        if (oVar.G) {
            navigationMenuItemView.setIconSize(oVar.B);
        }
        navigationMenuItemView.setMaxLines(oVar.I);
        MenuItemImpl menuItemImpl = tVar.f3238a;
        navigationMenuItemView.f1291s = oVar.f3227t;
        navigationMenuItemView.initialize(menuItemImpl, 0);
        ViewCompat.setAccessibilityDelegate(navigationMenuItemView, new p(this, i10, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        o oVar = this.d;
        if (i10 == 0) {
            return new o.c(oVar.p, viewGroup, oVar.M);
        }
        if (i10 == 1) {
            return new o.e(oVar.p, viewGroup);
        }
        if (i10 == 2) {
            return new o.d(oVar.p, viewGroup);
        }
        if (i10 != 3) {
            return null;
        }
        return new o.a(oVar.k);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        o.f fVar = (o.f) viewHolder;
        if (fVar instanceof o.c) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) fVar.itemView;
            FrameLayout frameLayout = navigationMenuItemView.f1293u;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            navigationMenuItemView.f1292t.setCompoundDrawables(null, null, null, null);
        }
    }
}
