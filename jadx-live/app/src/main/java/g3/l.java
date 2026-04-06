package g3;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends q {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public AutoCompleteTextView h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b4.j f2131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f2132j;
    public final k k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public AccessibilityManager p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f2133q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f2134r;

    /* JADX WARN: Type inference failed for: r0v2, types: [g3.k] */
    public l(p pVar) {
        super(pVar);
        this.f2131i = new b4.j(this, 3);
        this.f2132j = new a(this, 1);
        this.k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: g3.k
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                l lVar = this.f2130a;
                AutoCompleteTextView autoCompleteTextView = lVar.h;
                if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
                    return;
                }
                lVar.d.setImportantForAccessibility(z10 ? 2 : 1);
            }
        };
        this.o = Long.MAX_VALUE;
        this.f = p9.a.G(pVar.getContext(), R$attr.motionDurationShort3, 67);
        this.e = p9.a.G(pVar.getContext(), R$attr.motionDurationShort3, 50);
        this.g = p9.a.H(pVar.getContext(), R$attr.motionEasingLinearInterpolator, y1.a.f4019a);
    }

    @Override // g3.q
    public final void a() {
        if (this.p.isTouchExplorationEnabled() && this.h.getInputType() != 0 && !this.d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new androidx.compose.material.ripple.a(this, 18));
    }

    @Override // g3.q
    public final int c() {
        return R$string.exposed_dropdown_menu_content_description;
    }

    @Override // g3.q
    public final int d() {
        return R$drawable.mtrl_dropdown_arrow;
    }

    @Override // g3.q
    public final View.OnFocusChangeListener e() {
        return this.f2132j;
    }

    @Override // g3.q
    public final View.OnClickListener f() {
        return this.f2131i;
    }

    @Override // g3.q
    public final AccessibilityManager.TouchExplorationStateChangeListener h() {
        return this.k;
    }

    @Override // g3.q
    public final boolean i(int i10) {
        return i10 != 0;
    }

    @Override // g3.q
    public final boolean k() {
        return this.n;
    }

    @Override // g3.q
    public final void l(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new i(this, 0));
        this.h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: g3.j
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                l lVar = this.f2129a;
                lVar.m = true;
                lVar.o = SystemClock.uptimeMillis();
                lVar.s(false);
            }
        });
        this.h.setThreshold(0);
        TextInputLayout textInputLayout = this.f2149a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.p.isTouchExplorationEnabled()) {
            this.d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // g3.q
    public final void m(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (this.h.getInputType() == 0) {
            accessibilityNodeInfoCompat.setClassName(Spinner.class.getName());
        }
        if (accessibilityNodeInfoCompat.isShowingHintText()) {
            accessibilityNodeInfoCompat.setHintText(null);
        }
    }

    @Override // g3.q
    public final void n(AccessibilityEvent accessibilityEvent) {
        if (this.p.isEnabled() && this.h.getInputType() == 0) {
            boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.n && !this.h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z10) {
                t();
                this.m = true;
                this.o = SystemClock.uptimeMillis();
            }
        }
    }

    @Override // g3.q
    public final void q() {
        int i10 = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.addUpdateListener(new com.onesignal.inAppMessages.internal.display.impl.j(this, i10));
        this.f2134r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.e);
        valueAnimatorOfFloat2.addUpdateListener(new com.onesignal.inAppMessages.internal.display.impl.j(this, i10));
        this.f2133q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new b2.c(this, 4));
        this.p = (AccessibilityManager) this.c.getSystemService("accessibility");
    }

    @Override // g3.q
    public final void r() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.h.setOnDismissListener(null);
        }
    }

    public final void s(boolean z10) {
        if (this.n != z10) {
            this.n = z10;
            this.f2134r.cancel();
            this.f2133q.start();
        }
    }

    public final void t() {
        if (this.h == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.o;
        if (jUptimeMillis < 0 || jUptimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        s(!this.n);
        if (!this.n) {
            this.h.dismissDropDown();
        } else {
            this.h.requestFocus();
            this.h.showDropDown();
        }
    }
}
