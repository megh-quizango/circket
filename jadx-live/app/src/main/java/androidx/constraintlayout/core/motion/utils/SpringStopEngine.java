package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public class SpringStopEngine implements StopEngine {
    private static final double UNSET = Double.MAX_VALUE;
    private float mLastTime;
    private double mLastVelocity;
    private float mMass;
    private float mPos;
    private double mStiffness;
    private float mStopThreshold;
    private double mTargetPos;
    private float mV;
    double mDamping = 0.5d;
    private boolean mInitialized = false;
    private int mBoundaryMode = 0;

    private void compute(double d) {
        if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return;
        }
        double d10 = this.mStiffness;
        double d11 = this.mDamping;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d10 / ((double) this.mMass)) * d) * 4.0d)) + 1.0d);
        double d12 = d / ((double) iSqrt);
        int i10 = 0;
        while (i10 < iSqrt) {
            float f = this.mPos;
            double d13 = this.mTargetPos;
            float f8 = this.mV;
            double d14 = d10;
            double d15 = ((-d10) * (((double) f) - d13)) - (((double) f8) * d11);
            float f10 = this.mMass;
            double d16 = d11;
            double d17 = (((d15 / ((double) f10)) * d12) / 2.0d) + ((double) f8);
            double d18 = ((((-((((d12 * d17) / 2.0d) + ((double) f)) - d13)) * d14) - (d17 * d16)) / ((double) f10)) * d12;
            double d19 = (d18 / 2.0d) + ((double) f8);
            float f11 = f8 + ((float) d18);
            this.mV = f11;
            float f12 = f + ((float) (d19 * d12));
            this.mPos = f12;
            int i11 = this.mBoundaryMode;
            if (i11 > 0) {
                if (f12 < 0.0f && (i11 & 1) == 1) {
                    this.mPos = -f12;
                    this.mV = -f11;
                }
                float f13 = this.mPos;
                if (f13 > 1.0f && (i11 & 2) == 2) {
                    this.mPos = 2.0f - f13;
                    this.mV = -this.mV;
                }
            }
            i10++;
            d10 = d14;
            d11 = d16;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public String debug(String str, float f) {
        return null;
    }

    public float getAcceleration() {
        double d = this.mStiffness;
        return ((float) (((-d) * (((double) this.mPos) - this.mTargetPos)) - (this.mDamping * ((double) this.mV)))) / this.mMass;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getInterpolation(float f) {
        compute(f - this.mLastTime);
        this.mLastTime = f;
        if (isStopped()) {
            this.mPos = (float) this.mTargetPos;
        }
        return this.mPos;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity() {
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public boolean isStopped() {
        double d = ((double) this.mPos) - this.mTargetPos;
        double d10 = this.mStiffness;
        double d11 = this.mV;
        return Math.sqrt((((d10 * d) * d) + ((d11 * d11) * ((double) this.mMass))) / d10) <= ((double) this.mStopThreshold);
    }

    public void log(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "() ";
        System.out.println(str2 + str);
    }

    public void springConfig(float f, float f8, float f10, float f11, float f12, float f13, float f14, int i10) {
        this.mTargetPos = f8;
        this.mDamping = f13;
        this.mInitialized = false;
        this.mPos = f;
        this.mLastVelocity = f10;
        this.mStiffness = f12;
        this.mMass = f11;
        this.mStopThreshold = f14;
        this.mBoundaryMode = i10;
        this.mLastTime = 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity(float f) {
        return this.mV;
    }
}
