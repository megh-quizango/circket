package com.onesignal.inAppMessages.internal.display.impl;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements Interpolator {
    private double mAmplitude;
    private double mFrequency;

    public l(double d, double d10) {
        this.mAmplitude = d;
        this.mFrequency = d10;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return (float) ((Math.cos(this.mFrequency * ((double) f)) * Math.pow(2.718281828459045d, ((double) (-f)) / this.mAmplitude) * ((double) (-1))) + ((double) 1));
    }
}
