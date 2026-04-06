package com.google.android.material.timepicker;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements View.OnTouchListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ GestureDetector f1465j;

    public w(GestureDetector gestureDetector) {
        this.f1465j = gestureDetector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (((Checkable) view).isChecked()) {
            return this.f1465j.onTouchEvent(motionEvent);
        }
        return false;
    }
}
