package g3;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.GravityCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import ea.f0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import s2.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends LinearLayout {
    public boolean A;
    public EditText B;
    public final AccessibilityManager C;
    public AccessibilityManager.TouchExplorationStateChangeListener D;
    public final m E;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextInputLayout f2138j;
    public final FrameLayout k;
    public final CheckableImageButton l;
    public ColorStateList m;
    public PorterDuff.Mode n;
    public View.OnLongClickListener o;
    public final CheckableImageButton p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final o f2139q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2140r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashSet f2141s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f2142t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PorterDuff.Mode f2143u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2144v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageView.ScaleType f2145w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View.OnLongClickListener f2146x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f2147y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final AppCompatTextView f2148z;

    public p(TextInputLayout textInputLayout, TintTypedArray tintTypedArray) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f2140r = 0;
        this.f2141s = new LinkedHashSet();
        this.E = new m(this);
        n nVar = new n(this);
        this.C = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f2138j = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, GravityCompat.END));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.k = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R$id.text_input_error_icon);
        this.l = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R$id.text_input_end_icon);
        this.p = checkableImageButtonA2;
        this.f2139q = new o(this, tintTypedArray);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f2148z = appCompatTextView;
        if (tintTypedArray.hasValue(R$styleable.TextInputLayout_errorIconTint)) {
            this.m = x2.d.b(getContext(), tintTypedArray, R$styleable.TextInputLayout_errorIconTint);
        }
        if (tintTypedArray.hasValue(R$styleable.TextInputLayout_errorIconTintMode)) {
            this.n = o0.d(tintTypedArray.getInt(R$styleable.TextInputLayout_errorIconTintMode, -1), null);
        }
        if (tintTypedArray.hasValue(R$styleable.TextInputLayout_errorIconDrawable)) {
            i(tintTypedArray.getDrawable(R$styleable.TextInputLayout_errorIconDrawable));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R$string.error_icon_content_description));
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setCheckable(false);
        checkableImageButtonA.setFocusable(false);
        if (!tintTypedArray.hasValue(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            if (tintTypedArray.hasValue(R$styleable.TextInputLayout_endIconTint)) {
                this.f2142t = x2.d.b(getContext(), tintTypedArray, R$styleable.TextInputLayout_endIconTint);
            }
            if (tintTypedArray.hasValue(R$styleable.TextInputLayout_endIconTintMode)) {
                this.f2143u = o0.d(tintTypedArray.getInt(R$styleable.TextInputLayout_endIconTintMode, -1), null);
            }
        }
        if (tintTypedArray.hasValue(R$styleable.TextInputLayout_endIconMode)) {
            g(tintTypedArray.getInt(R$styleable.TextInputLayout_endIconMode, 0));
            if (tintTypedArray.hasValue(R$styleable.TextInputLayout_endIconContentDescription) && checkableImageButtonA2.getContentDescription() != (text = tintTypedArray.getText(R$styleable.TextInputLayout_endIconContentDescription))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(tintTypedArray.getBoolean(R$styleable.TextInputLayout_endIconCheckable, true));
        } else if (tintTypedArray.hasValue(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            if (tintTypedArray.hasValue(R$styleable.TextInputLayout_passwordToggleTint)) {
                this.f2142t = x2.d.b(getContext(), tintTypedArray, R$styleable.TextInputLayout_passwordToggleTint);
            }
            if (tintTypedArray.hasValue(R$styleable.TextInputLayout_passwordToggleTintMode)) {
                this.f2143u = o0.d(tintTypedArray.getInt(R$styleable.TextInputLayout_passwordToggleTintMode, -1), null);
            }
            g(tintTypedArray.getBoolean(R$styleable.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            CharSequence text2 = tintTypedArray.getText(R$styleable.TextInputLayout_passwordToggleContentDescription);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = tintTypedArray.getDimensionPixelSize(R$styleable.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f2144v) {
            this.f2144v = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (tintTypedArray.hasValue(R$styleable.TextInputLayout_endIconScaleType)) {
            ImageView.ScaleType scaleTypeM = f0.m(tintTypedArray.getInt(R$styleable.TextInputLayout_endIconScaleType, -1));
            this.f2145w = scaleTypeM;
            checkableImageButtonA2.setScaleType(scaleTypeM);
            checkableImageButtonA.setScaleType(scaleTypeM);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R$id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        appCompatTextView.setAccessibilityLiveRegion(1);
        TextViewCompat.setTextAppearance(appCompatTextView, tintTypedArray.getResourceId(R$styleable.TextInputLayout_suffixTextAppearance, 0));
        if (tintTypedArray.hasValue(R$styleable.TextInputLayout_suffixTextColor)) {
            appCompatTextView.setTextColor(tintTypedArray.getColorStateList(R$styleable.TextInputLayout_suffixTextColor));
        }
        CharSequence text3 = tintTypedArray.getText(R$styleable.TextInputLayout_suffixText);
        this.f2147y = TextUtils.isEmpty(text3) ? null : text3;
        appCompatTextView.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f1386o0.add(nVar);
        if (textInputLayout.n != null) {
            nVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new b2.b(this, 2));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R$layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        if (x2.d.e(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final q b() {
        q eVar;
        int i10 = this.f2140r;
        o oVar = this.f2139q;
        SparseArray sparseArray = oVar.f2137a;
        q qVar = (q) sparseArray.get(i10);
        if (qVar != null) {
            return qVar;
        }
        p pVar = oVar.b;
        if (i10 == -1) {
            eVar = new e(pVar, 0);
        } else if (i10 == 0) {
            eVar = new e(pVar, 1);
        } else if (i10 == 1) {
            eVar = new x(pVar, oVar.d);
        } else if (i10 == 2) {
            eVar = new d(pVar);
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException(a5.a.h(i10, "Invalid end icon mode: "));
            }
            eVar = new l(pVar);
        }
        sparseArray.append(i10, eVar);
        return eVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.p;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        return this.f2148z.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.k.getVisibility() == 0 && this.p.getVisibility() == 0;
    }

    public final boolean e() {
        return this.l.getVisibility() == 0;
    }

    public final void f(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean z12;
        q qVarB = b();
        boolean zJ = qVarB.j();
        CheckableImageButton checkableImageButton = this.p;
        boolean z13 = true;
        if (!zJ || (z12 = checkableImageButton.f1286j) == qVarB.k()) {
            z11 = false;
        } else {
            checkableImageButton.setChecked(!z12);
            z11 = true;
        }
        if (!(qVarB instanceof l) || (zIsActivated = checkableImageButton.isActivated()) == ((l) qVarB).l) {
            z13 = z11;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z10 || z13) {
            f0.T(this.f2138j, checkableImageButton, this.f2142t);
        }
    }

    public final void g(int i10) {
        if (this.f2140r == i10) {
            return;
        }
        q qVarB = b();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.D;
        AccessibilityManager accessibilityManager = this.C;
        if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        }
        this.D = null;
        qVarB.r();
        this.f2140r = i10;
        Iterator it = this.f2141s.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        h(i10 != 0);
        q qVarB2 = b();
        int iD = this.f2139q.c;
        if (iD == 0) {
            iD = qVarB2.d();
        }
        Drawable drawable = iD != 0 ? AppCompatResources.getDrawable(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.p;
        checkableImageButton.setImageDrawable(drawable);
        TextInputLayout textInputLayout = this.f2138j;
        if (drawable != null) {
            f0.f(textInputLayout, checkableImageButton, this.f2142t, this.f2143u);
            f0.T(textInputLayout, checkableImageButton, this.f2142t);
        }
        int iC = qVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(qVarB2.j());
        if (!qVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        qVarB2.q();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListenerH = qVarB2.h();
        this.D = touchExplorationStateChangeListenerH;
        if (touchExplorationStateChangeListenerH != null && accessibilityManager != null && isAttachedToWindow()) {
            accessibilityManager.addTouchExplorationStateChangeListener(this.D);
        }
        View.OnClickListener onClickListenerF = qVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f2146x;
        checkableImageButton.setOnClickListener(onClickListenerF);
        f0.W(checkableImageButton, onLongClickListener);
        EditText editText = this.B;
        if (editText != null) {
            qVarB2.l(editText);
            j(qVarB2);
        }
        f0.f(textInputLayout, checkableImageButton, this.f2142t, this.f2143u);
        f(true);
    }

    public final void h(boolean z10) {
        if (d() != z10) {
            this.p.setVisibility(z10 ? 0 : 8);
            k();
            m();
            this.f2138j.s();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.l;
        checkableImageButton.setImageDrawable(drawable);
        l();
        f0.f(this.f2138j, checkableImageButton, this.m, this.n);
    }

    public final void j(q qVar) {
        if (this.B == null) {
            return;
        }
        if (qVar.e() != null) {
            this.B.setOnFocusChangeListener(qVar.e());
        }
        if (qVar.g() != null) {
            this.p.setOnFocusChangeListener(qVar.g());
        }
    }

    public final void k() {
        this.k.setVisibility((this.p.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.f2147y == null || this.A) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.l;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f2138j;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f1394t.f2155q && textInputLayout.o()) ? 0 : 8);
        k();
        m();
        if (this.f2140r != 0) {
            return;
        }
        textInputLayout.s();
    }

    public final void m() {
        TextInputLayout textInputLayout = this.f2138j;
        if (textInputLayout.n == null) {
            return;
        }
        this.f2148z.setPaddingRelative(getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), textInputLayout.n.getPaddingTop(), (d() || e()) ? 0 : textInputLayout.n.getPaddingEnd(), textInputLayout.n.getPaddingBottom());
    }

    public final void n() {
        AppCompatTextView appCompatTextView = this.f2148z;
        int visibility = appCompatTextView.getVisibility();
        int i10 = (this.f2147y == null || this.A) ? 8 : 0;
        if (visibility != i10) {
            b().o(i10 == 0);
        }
        k();
        appCompatTextView.setVisibility(i10);
        this.f2138j.s();
    }
}
