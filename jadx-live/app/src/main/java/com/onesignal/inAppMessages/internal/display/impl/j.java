package com.onesignal.inAppMessages.internal.display.impl;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.core.graphics.ColorUtils;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import r.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1702a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f1702a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f1702a) {
            case 0:
                k.animateViewColor$lambda$0((View) this.b, valueAnimator);
                break;
            case 1:
                g2.d dVar = (g2.d) this.b;
                ColorDrawable colorDrawable = g2.d.f2108z;
                dVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dVar.f2111j.setAlpha((int) (255.0f * fFloatValue));
                dVar.f2119x = fFloatValue;
                break;
            case 2:
                g3.l lVar = (g3.l) this.b;
                lVar.getClass();
                lVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                w wVar = (w) this.b;
                boolean z10 = w.f3022d0;
                r.a aVar = wVar.W;
                if (aVar == null) {
                    b0.g gVar = r.d.f3000a;
                    aVar = r.a.f2984j;
                }
                if (aVar != r.a.k) {
                    a0.b bVar = wVar.f3038z;
                    if (bVar != null) {
                        bVar.q(wVar.k.c());
                    }
                } else {
                    wVar.invalidateSelf();
                }
                break;
            case 4:
                ((ClippableRoundedCornerLayout) this.b).a((float[]) valueAnimator.getAnimatedValue(), r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
                break;
            case 5:
                ((DrawerLayout) this.b).setScrimColor(ColorUtils.setAlphaComponent(-1728053248, y1.a.c(v2.b.f3816a, 0, valueAnimator.getAnimatedFraction())));
                break;
            case 6:
                ((DrawerArrowDrawable) this.b).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                ((s2.f) this.b).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                z2.k kVar = (z2.k) this.b;
                kVar.f4085j.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                kVar.p.getTextView().setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ((ImageButton) this.b).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
