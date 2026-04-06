package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class SpringSimulation {
    public static final int $stable = 8;
    private double dampedFreq;
    private float finalPosition;
    private double gammaMinus;
    private double gammaPlus;
    private boolean initialized;
    private double naturalFreq = Math.sqrt(50.0d);
    private float dampingRatio = 1.0f;

    public SpringSimulation(float f) {
        this.finalPosition = f;
    }

    private final void init() {
        if (this.initialized) {
            return;
        }
        if (this.finalPosition == SpringSimulationKt.getUNSET()) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        float f = this.dampingRatio;
        double d = ((double) f) * ((double) f);
        if (f > 1.0f) {
            double d10 = this.naturalFreq;
            double d11 = d - ((double) 1);
            this.gammaPlus = (Math.sqrt(d11) * d10) + (((double) (-f)) * d10);
            double d12 = -this.dampingRatio;
            double d13 = this.naturalFreq;
            this.gammaMinus = (d12 * d13) - (Math.sqrt(d11) * d13);
        } else if (f >= 0.0f && f < 1.0f) {
            this.dampedFreq = Math.sqrt(((double) 1) - d) * this.naturalFreq;
        }
        this.initialized = true;
    }

    public final float getAcceleration(float f, float f8) {
        float f10 = f - this.finalPosition;
        double d = this.naturalFreq;
        return (float) (((-(d * d)) * ((double) f10)) - (((d * 2.0d) * ((double) this.dampingRatio)) * ((double) f8)));
    }

    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    public final float getFinalPosition() {
        return this.finalPosition;
    }

    public final float getStiffness() {
        double d = this.naturalFreq;
        return (float) (d * d);
    }

    public final void setDampingRatio(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.dampingRatio = f;
        this.initialized = false;
    }

    public final void setFinalPosition(float f) {
        this.finalPosition = f;
    }

    public final void setStiffness(float f) {
        if (getStiffness() <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.naturalFreq = Math.sqrt(f);
        this.initialized = false;
    }

    /* JADX INFO: renamed from: updateValues-IJZedt4$animation_core_release, reason: not valid java name */
    public final long m164updateValuesIJZedt4$animation_core_release(float f, float f8, long j10) {
        double dCos;
        double dExp;
        double dExp2;
        double dExp3;
        init();
        float f10 = f - this.finalPosition;
        double d = j10 / 1000.0d;
        float f11 = this.dampingRatio;
        if (f11 > 1.0f) {
            double d10 = f10;
            double d11 = this.gammaMinus;
            double d12 = f8;
            double d13 = this.gammaPlus;
            double d14 = d10 - (((d11 * d10) - d12) / (d11 - d13));
            double d15 = ((d10 * d11) - d12) / (d11 - d13);
            dExp = (Math.exp(this.gammaPlus * d) * d15) + (Math.exp(d11 * d) * d14);
            double d16 = this.gammaMinus;
            dExp2 = Math.exp(d16 * d) * d14 * d16;
            double d17 = this.gammaPlus;
            dExp3 = Math.exp(d17 * d) * d15 * d17;
        } else {
            if (f11 != 1.0f) {
                double d18 = ((double) 1) / this.dampedFreq;
                double d19 = this.naturalFreq;
                double d20 = f10;
                double d21 = ((((double) f11) * d19 * d20) + ((double) f8)) * d18;
                double dExp4 = Math.exp(((double) (-f11)) * d19 * d) * ((Math.sin(this.dampedFreq * d) * d21) + (Math.cos(this.dampedFreq * d) * d20));
                double d22 = this.naturalFreq;
                float f12 = this.dampingRatio;
                double d23 = (-d22) * dExp4 * ((double) f12);
                double dExp5 = Math.exp(((double) (-f12)) * d22 * d);
                double d24 = this.dampedFreq;
                double dSin = Math.sin(d24 * d) * (-d24) * d20;
                double d25 = this.dampedFreq;
                dCos = (((Math.cos(d25 * d) * d21 * d25) + dSin) * dExp5) + d23;
                dExp = dExp4;
                return SpringSimulationKt.Motion((float) (dExp + ((double) this.finalPosition)), (float) dCos);
            }
            double d26 = this.naturalFreq;
            double d27 = f10;
            double d28 = (d26 * d27) + ((double) f8);
            double d29 = (d28 * d) + d27;
            dExp = Math.exp((-d26) * d) * d29;
            double dExp6 = Math.exp((-this.naturalFreq) * d) * d29;
            double d30 = this.naturalFreq;
            dExp2 = dExp6 * (-d30);
            dExp3 = Math.exp((-d30) * d) * d28;
        }
        dCos = dExp3 + dExp2;
        return SpringSimulationKt.Motion((float) (dExp + ((double) this.finalPosition)), (float) dCos);
    }
}
