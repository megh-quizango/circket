package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f1446j;

    public b(ClockFaceView clockFaceView) {
        this.f1446j = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f1446j;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.m.f1424t) - clockFaceView.f1414u;
        if (height != clockFaceView.k) {
            clockFaceView.k = height;
            clockFaceView.b();
            ClockHandView clockHandView = clockFaceView.m;
            clockHandView.C = clockFaceView.k;
            clockHandView.invalidate();
        }
        return true;
    }
}
