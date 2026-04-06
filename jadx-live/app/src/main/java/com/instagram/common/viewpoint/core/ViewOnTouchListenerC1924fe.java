package com.instagram.common.viewpoint.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class ViewOnTouchListenerC1924fe implements View.OnTouchListener {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC0990Cz A00;

    public ViewOnTouchListenerC1924fe(TextureViewSurfaceTextureListenerC0990Cz textureViewSurfaceTextureListenerC0990Cz) {
        this.A00 = textureViewSurfaceTextureListenerC0990Cz;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.A00.A09 != null && motionEvent.getAction() == 1) {
            if (this.A00.A09.isShowing()) {
                this.A00.A09.hide();
            } else {
                this.A00.A09.show();
            }
        }
        return true;
    }
}
