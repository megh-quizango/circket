package v2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.util.Pools;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.transition.AutoTransition;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import com.google.android.material.R$layout;
import java.util.HashSet;
import s2.g0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j extends ViewGroup implements MenuView {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int[] f3853i0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int[] f3854j0 = {-16842910};
    public boolean A;
    public Drawable B;
    public ColorStateList C;
    public int D;
    public final SparseArray E;
    public int F;
    public int G;
    public int H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public b3.n R;
    public boolean S;
    public ColorStateList T;
    public l U;
    public h V;
    public boolean W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3855a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f3856b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f3857c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f3858d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public MenuItem f3859e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3860f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3861g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Rect f3862h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AutoTransition f3863j;
    public final b4.a k;
    public Pools.SynchronizedPool l;
    public final SparseArray m;
    public int n;
    public int o;
    public i[] p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3864q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3865r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f3866s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3867t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f3868u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ColorStateList f3869v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3870w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3871x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3872y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3873z;

    public j(@NonNull Context context) {
        super(context);
        this.m = new SparseArray();
        this.f3864q = -1;
        this.f3865r = -1;
        this.E = new SparseArray();
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.Q = 49;
        this.S = false;
        this.f3856b0 = 1;
        this.f3857c0 = 0;
        this.f3859e0 = null;
        this.f3860f0 = 7;
        this.f3861g0 = false;
        this.f3862h0 = new Rect();
        this.f3869v = b();
        if (isInEditMode()) {
            this.f3863j = null;
        } else {
            AutoTransition autoTransition = new AutoTransition();
            this.f3863j = autoTransition;
            autoTransition.setOrdering(0);
            autoTransition.excludeTarget(TextView.class, true);
            autoTransition.setDuration(p9.a.G(getContext(), R$attr.motionDurationMedium4, getResources().getInteger(R$integer.material_motion_duration_long_1)));
            autoTransition.setInterpolator(p9.a.H(getContext(), R$attr.motionEasingStandard, y1.a.b));
            autoTransition.addTransition(new g0());
        }
        this.k = new b4.a(this, 8);
        setImportantForAccessibility(1);
    }

    private int getCollapsedVisibleItemCount() {
        return Math.min(this.f3860f0, this.V.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private f getNewItem() {
        Pools.SynchronizedPool synchronizedPool = this.l;
        f fVar = synchronizedPool != null ? (f) synchronizedPool.acquire() : null;
        return fVar == null ? e(getContext()) : fVar;
    }

    private void setBadgeIfNeeded(@NonNull f fVar) {
        a2.a aVar;
        int id = fVar.getId();
        if (id == -1 || (aVar = (a2.a) this.E.get(id)) == null) {
            return;
        }
        fVar.setBadge(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        View viewD;
        removeAllViews();
        i[] iVarArr = this.p;
        if (iVarArr != null && this.l != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    f fVar = (f) iVar;
                    this.l.release(fVar);
                    ImageView imageView = fVar.C;
                    if (fVar.f3832j0 != null) {
                        if (imageView != null) {
                            fVar.setClipChildren(true);
                            fVar.setClipToPadding(true);
                            a2.a aVar = fVar.f3832j0;
                            if (aVar != null) {
                                if (aVar.e() != null) {
                                    aVar.e().setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        fVar.f3832j0 = null;
                    }
                    fVar.R = null;
                    fVar.f3822a0 = 0.0f;
                    fVar.f3831j = false;
                }
            }
        }
        this.U.k = true;
        this.V.b();
        this.U.k = false;
        int i10 = this.V.c;
        if (i10 == 0) {
            this.f3864q = 0;
            this.f3865r = 0;
            this.p = null;
            this.l = null;
            return;
        }
        if (this.l == null || this.f3857c0 != i10) {
            this.f3857c0 = i10;
            this.l = new Pools.SynchronizedPool(i10);
        }
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < this.V.b.size(); i11++) {
            hashSet.add(Integer.valueOf(this.V.a(i11).getItemId()));
        }
        int i12 = 0;
        while (true) {
            SparseArray sparseArray = this.E;
            if (i12 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i12);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i12++;
        }
        int size = this.V.b.size();
        this.p = new i[size];
        int i13 = this.n;
        boolean z10 = i13 != -1 ? i13 == 0 : getCurrentVisibleContentItemCount() > 3;
        int size2 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            MenuItem menuItemA = this.V.a(i15);
            boolean z11 = menuItemA instanceof a;
            if (z11) {
                Context context = getContext();
                c cVar = new c(context);
                LayoutInflater.from(context).inflate(R$layout.m3_navigation_menu_divider, (ViewGroup) cVar, true);
                cVar.a();
                cVar.setOnlyShowWhenExpanded(true);
                cVar.setDividersEnabled(this.f3861g0);
                viewD = cVar;
            } else if (menuItemA.hasSubMenu()) {
                if (size2 > 0) {
                    throw new IllegalArgumentException("Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar.");
                }
                n nVar = new n(getContext());
                int i16 = this.f3873z;
                if (i16 == 0) {
                    i16 = this.f3871x;
                }
                nVar.setTextAppearance(i16);
                nVar.setTextColor(this.f3868u);
                nVar.setOnlyShowWhenExpanded(true);
                nVar.initialize((MenuItemImpl) menuItemA, 0);
                size2 = menuItemA.getSubMenu().size();
                viewD = nVar;
            } else if (size2 > 0) {
                size2--;
                viewD = d(i15, (MenuItemImpl) menuItemA, z10, true);
            } else {
                MenuItemImpl menuItemImpl = (MenuItemImpl) menuItemA;
                boolean z12 = i14 >= this.f3860f0;
                i14++;
                viewD = d(i15, menuItemImpl, z10, z12);
            }
            if (!z11 && menuItemA.isCheckable() && this.f3865r == -1) {
                this.f3865r = i15;
            }
            this.p[i15] = viewD;
            addView(viewD);
        }
        int iMin = Math.min(size - 1, this.f3865r);
        this.f3865r = iMin;
        setCheckedItem(this.p[iMin].getItemData());
    }

    public final ColorStateList b() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = AppCompatResources.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i10 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = f3853i0;
        int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
        int[] iArr3 = f3854j0;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateList.getColorForState(iArr3, defaultColor), i10, defaultColor});
    }

    public final b3.i c() {
        if (this.R == null || this.T == null) {
            return null;
        }
        b3.i iVar = new b3.i(this.R);
        iVar.r(this.T);
        return iVar;
    }

    public final f d(int i10, MenuItemImpl menuItemImpl, boolean z10, boolean z11) {
        this.U.k = true;
        menuItemImpl.setCheckable(true);
        this.U.k = false;
        f newItem = getNewItem();
        newItem.setShifting(z10);
        newItem.setLabelMaxLines(this.f3856b0);
        newItem.setIconTintList(this.f3866s);
        newItem.setIconSize(this.f3867t);
        newItem.setTextColor(this.f3869v);
        newItem.setTextAppearanceInactive(this.f3870w);
        newItem.setTextAppearanceActive(this.f3871x);
        newItem.setHorizontalTextAppearanceInactive(this.f3872y);
        newItem.setHorizontalTextAppearanceActive(this.f3873z);
        newItem.setTextAppearanceActiveBoldEnabled(this.A);
        newItem.setTextColor(this.f3868u);
        int i11 = this.F;
        if (i11 != -1) {
            newItem.setItemPaddingTop(i11);
        }
        int i12 = this.G;
        if (i12 != -1) {
            newItem.setItemPaddingBottom(i12);
        }
        newItem.setMeasureBottomPaddingFromLabelBaseline(this.W);
        newItem.setLabelFontScalingEnabled(this.f3855a0);
        int i13 = this.H;
        if (i13 != -1) {
            newItem.setActiveIndicatorLabelPadding(i13);
        }
        int i14 = this.I;
        if (i14 != -1) {
            newItem.setIconLabelHorizontalSpacing(i14);
        }
        newItem.setActiveIndicatorWidth(this.K);
        newItem.setActiveIndicatorHeight(this.L);
        newItem.setActiveIndicatorExpandedWidth(this.M);
        newItem.setActiveIndicatorExpandedHeight(this.N);
        newItem.setActiveIndicatorMarginHorizontal(this.O);
        newItem.setItemGravity(this.Q);
        newItem.setActiveIndicatorExpandedPadding(this.f3862h0);
        newItem.setActiveIndicatorExpandedMarginHorizontal(this.P);
        newItem.setActiveIndicatorDrawable(c());
        newItem.setActiveIndicatorResizeable(this.S);
        newItem.setActiveIndicatorEnabled(this.J);
        Drawable drawable = this.B;
        if (drawable != null) {
            newItem.setItemBackground(drawable);
        } else {
            newItem.setItemBackground(this.D);
        }
        newItem.setItemRippleColor(this.C);
        newItem.setLabelVisibilityMode(this.n);
        newItem.setItemIconGravity(this.o);
        newItem.setOnlyShowWhenExpanded(z11);
        newItem.setExpanded(this.f3858d0);
        newItem.initialize(menuItemImpl, 0);
        newItem.setItemPosition(i10);
        int itemId = menuItemImpl.getItemId();
        newItem.setOnTouchListener((View.OnTouchListener) this.m.get(itemId));
        newItem.setOnClickListener(this.k);
        int i15 = this.f3864q;
        if (i15 != 0 && itemId == i15) {
            this.f3865r = i10;
        }
        setBadgeIfNeeded(newItem);
        return newItem;
    }

    public abstract d2.a e(Context context);

    @Px
    public int getActiveIndicatorLabelPadding() {
        return this.H;
    }

    public SparseArray<a2.a> getBadgeDrawables() {
        return this.E;
    }

    public int getCurrentVisibleContentItemCount() {
        return this.f3858d0 ? this.V.d : getCollapsedVisibleItemCount();
    }

    @StyleRes
    public int getHorizontalItemTextAppearanceActive() {
        return this.f3873z;
    }

    @StyleRes
    public int getHorizontalItemTextAppearanceInactive() {
        return this.f3872y;
    }

    @Px
    public int getIconLabelHorizontalSpacing() {
        return this.I;
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.f3866s;
    }

    @Nullable
    public ColorStateList getItemActiveIndicatorColor() {
        return this.T;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.J;
    }

    @Px
    public int getItemActiveIndicatorExpandedHeight() {
        return this.N;
    }

    @Px
    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.P;
    }

    @Px
    public int getItemActiveIndicatorExpandedWidth() {
        return this.M;
    }

    @Px
    public int getItemActiveIndicatorHeight() {
        return this.L;
    }

    @Px
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.O;
    }

    @Nullable
    public b3.n getItemActiveIndicatorShapeAppearance() {
        return this.R;
    }

    @Px
    public int getItemActiveIndicatorWidth() {
        return this.K;
    }

    @Nullable
    public Drawable getItemBackground() {
        i[] iVarArr = this.p;
        if (iVarArr != null && iVarArr.length > 0) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    return ((f) iVar).getBackground();
                }
            }
        }
        return this.B;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.D;
    }

    public int getItemGravity() {
        return this.Q;
    }

    public int getItemIconGravity() {
        return this.o;
    }

    @Dimension
    public int getItemIconSize() {
        return this.f3867t;
    }

    @Px
    public int getItemPaddingBottom() {
        return this.G;
    }

    @Px
    public int getItemPaddingTop() {
        return this.F;
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.C;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f3871x;
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f3870w;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f3868u;
    }

    public int getLabelMaxLines() {
        return this.f3856b0;
    }

    public int getLabelVisibilityMode() {
        return this.n;
    }

    @Nullable
    public h getMenu() {
        return this.V;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.f3855a0;
    }

    public int getSelectedItemId() {
        return this.f3864q;
    }

    public int getSelectedItemPosition() {
        return this.f3865r;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public final void initialize(MenuBuilder menuBuilder) {
        this.V = new h(menuBuilder);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getCurrentVisibleContentItemCount(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(@Px int i10) {
        this.H = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorLabelPadding(i10);
                }
            }
        }
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        if (this.f3859e0 == menuItem || !menuItem.isCheckable()) {
            return;
        }
        MenuItem menuItem2 = this.f3859e0;
        if (menuItem2 != null && menuItem2.isChecked()) {
            this.f3859e0.setChecked(false);
        }
        menuItem.setChecked(true);
        this.f3859e0 = menuItem;
    }

    public void setCollapsedMaxItemCount(int i10) {
        this.f3860f0 = i10;
    }

    public void setExpanded(boolean z10) {
        this.f3858d0 = z10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                iVar.setExpanded(z10);
            }
        }
    }

    public void setHorizontalItemTextAppearanceActive(@StyleRes int i10) {
        this.f3873z = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setHorizontalTextAppearanceActive(i10);
                }
            }
        }
    }

    public void setHorizontalItemTextAppearanceInactive(@StyleRes int i10) {
        this.f3872y = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setHorizontalTextAppearanceInactive(i10);
                }
            }
        }
    }

    public void setIconLabelHorizontalSpacing(@Px int i10) {
        this.I = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setIconLabelHorizontalSpacing(i10);
                }
            }
        }
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f3866s = colorStateList;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setIconTintList(colorStateList);
                }
            }
        }
    }

    public void setItemActiveIndicatorColor(@Nullable ColorStateList colorStateList) {
        this.T = colorStateList;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorDrawable(c());
                }
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.J = z10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorEnabled(z10);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedHeight(@Px int i10) {
        this.N = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorExpandedHeight(i10);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(@Px int i10) {
        this.P = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorExpandedMarginHorizontal(i10);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedWidth(@Px int i10) {
        this.M = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorExpandedWidth(i10);
                }
            }
        }
    }

    public void setItemActiveIndicatorHeight(@Px int i10) {
        this.L = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorHeight(i10);
                }
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(@Px int i10) {
        this.O = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorMarginHorizontal(i10);
                }
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z10) {
        this.S = z10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorResizeable(z10);
                }
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(@Nullable b3.n nVar) {
        this.R = nVar;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorDrawable(c());
                }
            }
        }
    }

    public void setItemActiveIndicatorWidth(@Px int i10) {
        this.K = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setActiveIndicatorWidth(i10);
                }
            }
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.B = drawable;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setItemBackground(drawable);
                }
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.D = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setItemBackground(i10);
                }
            }
        }
    }

    public void setItemGravity(int i10) {
        this.Q = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setItemGravity(i10);
                }
            }
        }
    }

    public void setItemIconGravity(int i10) {
        this.o = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setItemIconGravity(i10);
                }
            }
        }
    }

    public void setItemIconSize(@Dimension int i10) {
        this.f3867t = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setIconSize(i10);
                }
            }
        }
    }

    public void setItemPaddingBottom(@Px int i10) {
        this.G = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setItemPaddingBottom(this.G);
                }
            }
        }
    }

    public void setItemPaddingTop(@Px int i10) {
        this.F = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setItemPaddingTop(i10);
                }
            }
        }
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.C = colorStateList;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setItemRippleColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i10) {
        this.f3871x = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setTextAppearanceActive(i10);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.A = z10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setTextAppearanceActiveBoldEnabled(z10);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(@StyleRes int i10) {
        this.f3870w = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setTextAppearanceInactive(i10);
                }
            }
        }
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f3868u = colorStateList;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setTextColor(colorStateList);
                }
            }
        }
    }

    public void setLabelFontScalingEnabled(boolean z10) {
        this.f3855a0 = z10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setLabelFontScalingEnabled(z10);
                }
            }
        }
    }

    public void setLabelMaxLines(int i10) {
        this.f3856b0 = i10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setLabelMaxLines(i10);
                }
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.n = i10;
    }

    public void setMeasurePaddingFromLabelBaseline(boolean z10) {
        this.W = z10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof f) {
                    ((f) iVar).setMeasureBottomPaddingFromLabelBaseline(z10);
                }
            }
        }
    }

    public void setPresenter(@NonNull l lVar) {
        this.U = lVar;
    }

    public void setSubmenuDividersEnabled(boolean z10) {
        if (this.f3861g0 == z10) {
            return;
        }
        this.f3861g0 = z10;
        i[] iVarArr = this.p;
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                if (iVar instanceof c) {
                    ((c) iVar).setDividersEnabled(z10);
                }
            }
        }
    }
}
