package com.google.android.material.timepicker;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ TimePickerView f1464j;

    public v(TimePickerView timePickerView) {
        this.f1464j = timePickerView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        MaterialTimePicker materialTimePicker = this.f1464j.f1444q;
        if (materialTimePicker == null) {
            return false;
        }
        materialTimePicker.C = 1;
        materialTimePicker.b(materialTimePicker.A);
        materialTimePicker.f1432q.b();
        return true;
    }
}
