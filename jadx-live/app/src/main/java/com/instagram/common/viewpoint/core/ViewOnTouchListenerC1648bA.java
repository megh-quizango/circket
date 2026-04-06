package com.instagram.common.viewpoint.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class ViewOnTouchListenerC1648bA implements View.OnTouchListener {
    public final /* synthetic */ ViewOnClickListenerC1649bB A00;

    public ViewOnTouchListenerC1648bA(ViewOnClickListenerC1649bB viewOnClickListenerC1649bB) {
        this.A00 = viewOnClickListenerC1649bB;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.A00.A00(motionEvent.getX(), motionEvent.getY());
            return false;
        }
        return false;
    }
}
