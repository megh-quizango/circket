package com.instagram.common.viewpoint.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class ViewOnTouchListenerC1762d0 implements View.OnTouchListener {
    public final /* synthetic */ AnonymousClass66 A00;

    public ViewOnTouchListenerC1762d0(AnonymousClass66 anonymousClass66) {
        this.A00 = anonymousClass66;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.A00.A0E.dispatchTouchEvent(MotionEvent.obtain(motionEvent));
        return false;
    }
}
