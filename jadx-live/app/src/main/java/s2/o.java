package s2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class o implements MenuPresenter {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public int I;
    public int J;
    public int K;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public NavigationMenuView f3223j;
    public LinearLayout k;
    public MenuPresenter.Callback l;
    public MenuBuilder m;
    public int n;
    public q o;
    public LayoutInflater p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ColorStateList f3225r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f3228u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f3229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f3230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RippleDrawable f3231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3232y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3233z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3224q = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3226s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3227t = true;
    public boolean H = true;
    public int L = -1;
    public final b4.a M = new b4.a(this, 7);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends f {
        public a(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3234a;
        public final int b;

        public b(int i10, int i11) {
            this.f3234a = i10;
            this.b = i11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class c extends f {
        public c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(R$layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class d extends f {
        public d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R$layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class e extends f {
        public e(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R$layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static abstract class f extends RecyclerView.ViewHolder {
        public f(View view) {
            super(view);
        }
    }

    public final void a() {
        q qVar = this.o;
        if (qVar != null) {
            ArrayList arrayList = qVar.f3237a;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (arrayList.get(i10) instanceof b) {
                    qVar.notifyItemChanged(i10);
                }
            }
        }
    }

    public final void b() {
        q qVar = this.o;
        if (qVar != null) {
            ArrayList arrayList = qVar.f3237a;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if ((arrayList.get(i10) instanceof t) && qVar.getItemViewType(i10) == 1) {
                    qVar.notifyItemChanged(i10);
                }
            }
        }
    }

    public final void c() {
        q qVar = this.o;
        if (qVar != null) {
            ArrayList arrayList = qVar.f3237a;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if ((arrayList.get(i10) instanceof t) && qVar.getItemViewType(i10) == 0) {
                    qVar.notifyItemChanged(i10);
                }
            }
        }
    }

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
        return this.n;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final MenuView getMenuView(ViewGroup viewGroup) {
        if (this.f3223j == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.p.inflate(R$layout.design_navigation_menu, viewGroup, false);
            this.f3223j = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new u(this, this.f3223j));
            if (this.o == null) {
                q qVar = new q(this);
                this.o = qVar;
                qVar.setHasStableIds(true);
            }
            int i10 = this.L;
            if (i10 != -1) {
                this.f3223j.setOverScrollMode(i10);
            }
            LinearLayout linearLayout = (LinearLayout) this.p.inflate(R$layout.design_navigation_item_header, (ViewGroup) this.f3223j, false);
            this.k = linearLayout;
            linearLayout.setImportantForAccessibility(2);
            this.f3223j.setAdapter(this.o);
        }
        return this.f3223j;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void initForMenu(Context context, MenuBuilder menuBuilder) {
        this.p = LayoutInflater.from(context);
        this.m = menuBuilder;
        this.K = context.getResources().getDimensionPixelOffset(R$dimen.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z10) {
        MenuPresenter.Callback callback = this.l;
        if (callback != null) {
            callback.onCloseMenu(menuBuilder, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItemImpl menuItemImpl;
        View actionView;
        w wVar;
        MenuItemImpl menuItemImpl2;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(ListMenuPresenter.VIEWS_TAG);
            if (sparseParcelableArray != null) {
                this.f3223j.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                q qVar = this.o;
                ArrayList arrayList = qVar.f3237a;
                int i10 = bundle2.getInt("android:menu:checked", 0);
                if (i10 != 0) {
                    qVar.c = true;
                    int size = arrayList.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                            break;
                        }
                        s sVar = (s) arrayList.get(i11);
                        if ((sVar instanceof t) && (menuItemImpl2 = ((t) sVar).f3238a) != null && menuItemImpl2.getItemId() == i10) {
                            qVar.b(menuItemImpl2);
                            break;
                        }
                        i11++;
                    }
                    qVar.c = false;
                    qVar.a();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        s sVar2 = (s) arrayList.get(i12);
                        if ((sVar2 instanceof t) && (menuItemImpl = ((t) sVar2).f3238a) != null && (actionView = menuItemImpl.getActionView()) != null && (wVar = (w) sparseParcelableArray2.get(menuItemImpl.getItemId())) != null) {
                            actionView.restoreHierarchyState(wVar);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.k.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        if (this.f3223j != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f3223j.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray(ListMenuPresenter.VIEWS_TAG, sparseArray);
        }
        q qVar = this.o;
        if (qVar != null) {
            ArrayList arrayList = qVar.f3237a;
            Bundle bundle2 = new Bundle();
            MenuItemImpl menuItemImpl = qVar.b;
            if (menuItemImpl != null) {
                bundle2.putInt("android:menu:checked", menuItemImpl.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                s sVar = (s) arrayList.get(i10);
                if (sVar instanceof t) {
                    MenuItemImpl menuItemImpl2 = ((t) sVar).f3238a;
                    View actionView = menuItemImpl2 != null ? menuItemImpl2.getActionView() : null;
                    if (actionView != null) {
                        w wVar = new w();
                        actionView.saveHierarchyState(wVar);
                        sparseArray2.put(menuItemImpl2.getItemId(), wVar);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.k != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.k.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void setCallback(MenuPresenter.Callback callback) {
        this.l = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void updateMenuView(boolean z10) {
        q qVar = this.o;
        if (qVar != null) {
            ArrayList arrayList = qVar.f3237a;
            int size = arrayList.size();
            qVar.a();
            qVar.notifyDataSetChanged();
            if (size == arrayList.size()) {
                qVar.notifyItemRangeChanged(0, arrayList.size());
            }
        }
    }
}
