package g3;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.R$attr;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends q {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public final TimeInterpolator h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f2125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b4.j f2126j;
    public final a k;
    public AnimatorSet l;
    public ValueAnimator m;

    public d(p pVar) {
        super(pVar);
        this.f2126j = new b4.j(this, 2);
        this.k = new a(this, 0);
        this.e = p9.a.G(pVar.getContext(), R$attr.motionDurationShort3, 100);
        this.f = p9.a.G(pVar.getContext(), R$attr.motionDurationShort3, 150);
        this.g = p9.a.H(pVar.getContext(), R$attr.motionEasingLinearInterpolator, y1.a.f4019a);
        this.h = p9.a.H(pVar.getContext(), R$attr.motionEasingEmphasizedInterpolator, y1.a.d);
    }

    @Override // g3.q
    public final void a() {
        if (this.b.f2147y != null) {
            return;
        }
        s(t());
    }

    @Override // g3.q
    public final int c() {
        return R$string.clear_text_end_icon_content_description;
    }

    @Override // g3.q
    public final int d() {
        return R$drawable.mtrl_ic_cancel;
    }

    @Override // g3.q
    public final View.OnFocusChangeListener e() {
        return this.k;
    }

    @Override // g3.q
    public final View.OnClickListener f() {
        return this.f2126j;
    }

    @Override // g3.q
    public final View.OnFocusChangeListener g() {
        return this.k;
    }

    @Override // g3.q
    public final void l(EditText editText) {
        this.f2125i = editText;
        this.f2149a.setEndIconVisible(t());
    }

    @Override // g3.q
    public final void o(boolean z10) {
        if (this.b.f2147y == null) {
            return;
        }
        s(z10);
    }

    @Override // g3.q
    public final void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.h);
        valueAnimatorOfFloat.setDuration(this.f);
        final int i10 = 1;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: g3.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i10) {
                    case 0:
                        d dVar = this.b;
                        dVar.getClass();
                        dVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.b;
                        dVar2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i11 = this.e;
        valueAnimatorOfFloat2.setDuration(i11);
        final int i12 = 0;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: g3.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i12) {
                    case 0:
                        d dVar = this.b;
                        dVar.getClass();
                        dVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.b;
                        dVar2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.l.addListener(new c(this, i12));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i11);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: g3.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i12) {
                    case 0:
                        d dVar = this.b;
                        dVar.getClass();
                        dVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.b;
                        dVar2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new c(this, i10));
    }

    @Override // g3.q
    public final void r() {
        EditText editText = this.f2125i;
        if (editText != null) {
            editText.post(new androidx.compose.material.ripple.a(this, 17));
        }
    }

    public final void s(boolean z10) {
        boolean z11 = this.b.d() == z10;
        if (z10 && !this.l.isRunning()) {
            this.m.cancel();
            this.l.start();
            if (z11) {
                this.l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.l.cancel();
        this.m.start();
        if (z11) {
            this.m.end();
        }
    }

    public final boolean t() {
        EditText editText = this.f2125i;
        if (editText != null) {
            return (editText.hasFocus() || this.d.hasFocus()) && this.f2125i.getText().length() > 0;
        }
        return false;
    }
}
