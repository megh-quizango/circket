package r2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.core.util.Preconditions;
import com.google.android.material.R$animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends c {
    public final i g;
    public final boolean h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f3052i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ExtendedFloatingActionButton extendedFloatingActionButton, a aVar, i iVar, boolean z10) {
        super(extendedFloatingActionButton, aVar);
        this.f3052i = extendedFloatingActionButton;
        this.g = iVar;
        this.h = z10;
    }

    @Override // r2.c
    public final AnimatorSet a() {
        y1.h hVar = this.f;
        if (hVar == null) {
            if (this.e == null) {
                this.e = y1.h.b(this.f3045a, c());
            }
            hVar = (y1.h) Preconditions.checkNotNull(this.e);
        }
        boolean zG = hVar.g("width");
        i iVar = this.g;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f3052i;
        if (zG) {
            PropertyValuesHolder[] propertyValuesHolderArrE = hVar.e("width");
            propertyValuesHolderArrE[0].setFloatValues(extendedFloatingActionButton.getWidth(), iVar.getWidth());
            hVar.h("width", propertyValuesHolderArrE);
        }
        if (hVar.g("height")) {
            PropertyValuesHolder[] propertyValuesHolderArrE2 = hVar.e("height");
            propertyValuesHolderArrE2[0].setFloatValues(extendedFloatingActionButton.getHeight(), iVar.getHeight());
            hVar.h("height", propertyValuesHolderArrE2);
        }
        if (hVar.g("paddingStart")) {
            PropertyValuesHolder[] propertyValuesHolderArrE3 = hVar.e("paddingStart");
            propertyValuesHolderArrE3[0].setFloatValues(extendedFloatingActionButton.getPaddingStart(), iVar.b());
            hVar.h("paddingStart", propertyValuesHolderArrE3);
        }
        if (hVar.g("paddingEnd")) {
            PropertyValuesHolder[] propertyValuesHolderArrE4 = hVar.e("paddingEnd");
            propertyValuesHolderArrE4[0].setFloatValues(extendedFloatingActionButton.getPaddingEnd(), iVar.a());
            hVar.h("paddingEnd", propertyValuesHolderArrE4);
        }
        if (hVar.g("labelOpacity")) {
            PropertyValuesHolder[] propertyValuesHolderArrE5 = hVar.e("labelOpacity");
            boolean z10 = this.h;
            propertyValuesHolderArrE5[0].setFloatValues(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            hVar.h("labelOpacity", propertyValuesHolderArrE5);
        }
        return b(hVar);
    }

    @Override // r2.c
    public final int c() {
        return this.h ? R$animator.mtrl_extended_fab_change_size_expand_motion_spec : R$animator.mtrl_extended_fab_change_size_collapse_motion_spec;
    }

    @Override // r2.c
    public final void e() {
        this.d.f3043a = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f3052i;
        extendedFloatingActionButton.f1267e0 = false;
        extendedFloatingActionButton.setHorizontallyScrolling(false);
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        i iVar = this.g;
        layoutParams.width = iVar.getLayoutParams().width;
        layoutParams.height = iVar.getLayoutParams().height;
    }

    @Override // r2.c
    public final void f(Animator animator) {
        a aVar = this.d;
        Animator animator2 = aVar.f3043a;
        if (animator2 != null) {
            animator2.cancel();
        }
        aVar.f3043a = animator;
        boolean z10 = this.h;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f3052i;
        extendedFloatingActionButton.f1266d0 = z10;
        extendedFloatingActionButton.f1267e0 = true;
        extendedFloatingActionButton.setHorizontallyScrolling(true);
    }

    @Override // r2.c
    public final void g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f3052i;
        boolean z10 = this.h;
        extendedFloatingActionButton.f1266d0 = z10;
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (!z10) {
            extendedFloatingActionButton.f1270h0 = layoutParams.width;
            extendedFloatingActionButton.f1271i0 = layoutParams.height;
        }
        i iVar = this.g;
        layoutParams.width = iVar.getLayoutParams().width;
        layoutParams.height = iVar.getLayoutParams().height;
        if (z10) {
            extendedFloatingActionButton.l(extendedFloatingActionButton.f1269g0);
        } else if (extendedFloatingActionButton.getText() != null && extendedFloatingActionButton.getText() != "") {
            extendedFloatingActionButton.l(ColorStateList.valueOf(0));
        }
        extendedFloatingActionButton.setPaddingRelative(iVar.b(), extendedFloatingActionButton.getPaddingTop(), iVar.a(), extendedFloatingActionButton.getPaddingBottom());
        extendedFloatingActionButton.requestLayout();
    }

    @Override // r2.c
    public final boolean h() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f3052i;
        return this.h == extendedFloatingActionButton.f1266d0 || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
    }
}
