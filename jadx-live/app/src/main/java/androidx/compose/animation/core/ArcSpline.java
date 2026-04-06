package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@ExperimentalAnimationSpecApi
public final class ArcSpline {
    public static final int ArcAbove = 5;
    public static final int ArcBelow = 4;
    public static final int ArcStartFlip = 3;
    public static final int ArcStartHorizontal = 2;
    public static final int ArcStartLinear = 0;
    public static final int ArcStartVertical = 1;
    private static final int DownArc = 4;
    private static final int StartHorizontal = 2;
    private static final int StartLinear = 3;
    private static final int StartVertical = 1;
    private static final int UpArc = 5;
    private final Arc[][] arcs;
    private final boolean isExtrapolate = true;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 0)
    public static final class Arc {
        private static final float Epsilon = 0.001f;
        private static float[] _ourPercent;
        private float arcDistance;
        private final float arcVelocity;
        private final float ellipseA;
        private final float ellipseB;
        private final float ellipseCenterX;
        private final float ellipseCenterY;
        private final boolean isLinear;
        private final boolean isVertical;
        private final float[] lut;
        private final float oneOverDeltaTime;
        private final float time1;
        private final float time2;
        private float tmpCosAngle;
        private float tmpSinAngle;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        private final float f229x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        private final float f230x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        private final float f231y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        private final float f232y2;
        public static final Companion Companion = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class Companion {
            public /* synthetic */ Companion(k kVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final float[] getOurPercent() {
                if (Arc._ourPercent != null) {
                    float[] fArr = Arc._ourPercent;
                    s.d(fArr);
                    return fArr;
                }
                Arc._ourPercent = new float[91];
                float[] fArr2 = Arc._ourPercent;
                s.d(fArr2);
                return fArr2;
            }

            private Companion() {
            }
        }

        public Arc(int i10, float f, float f8, float f10, float f11, float f12, float f13) {
            this.time1 = f;
            this.time2 = f8;
            this.f229x1 = f10;
            this.f231y1 = f11;
            this.f230x2 = f12;
            this.f232y2 = f13;
            float f14 = f12 - f10;
            float f15 = f13 - f11;
            boolean z10 = true;
            boolean z11 = i10 == 1 || (i10 == 4 ? f15 > 0.0f : !(i10 != 5 || f15 >= 0.0f));
            this.isVertical = z11;
            float f16 = 1 / (f8 - f);
            this.oneOverDeltaTime = f16;
            boolean z12 = 3 == i10;
            if (z12 || Math.abs(f14) < Epsilon || Math.abs(f15) < Epsilon) {
                float fHypot = (float) Math.hypot(f15, f14);
                this.arcDistance = fHypot;
                this.arcVelocity = fHypot * f16;
                this.ellipseCenterX = f14 / (f8 - f);
                this.ellipseCenterY = f15 / (f8 - f);
                this.lut = new float[101];
                this.ellipseA = Float.NaN;
                this.ellipseB = Float.NaN;
            } else {
                this.lut = new float[101];
                this.ellipseA = f14 * (z11 ? -1 : 1);
                this.ellipseB = f15 * (z11 ? 1 : -1);
                this.ellipseCenterX = z11 ? f12 : f10;
                this.ellipseCenterY = z11 ? f11 : f13;
                buildTable(f10, f11, f12, f13);
                this.arcVelocity = this.arcDistance * f16;
                z10 = z12;
            }
            this.isLinear = z10;
        }

        private final void buildTable(float f, float f8, float f10, float f11) {
            float f12 = f10 - f;
            float f13 = f8 - f11;
            int length = Companion.getOurPercent().length;
            float fHypot = 0.0f;
            float f14 = 0.0f;
            float f15 = 0.0f;
            int i10 = 0;
            while (i10 < length) {
                Companion companion = Companion;
                double radians = (float) Math.toRadians((((double) i10) * 90.0d) / ((double) (companion.getOurPercent().length - 1)));
                float fSin = ((float) Math.sin(radians)) * f12;
                float fCos = ((float) Math.cos(radians)) * f13;
                if (i10 > 0) {
                    fHypot += (float) Math.hypot(fSin - f14, fCos - f15);
                    companion.getOurPercent()[i10] = fHypot;
                }
                i10++;
                f15 = fCos;
                f14 = fSin;
            }
            this.arcDistance = fHypot;
            int length2 = Companion.getOurPercent().length;
            for (int i11 = 0; i11 < length2; i11++) {
                float[] ourPercent = Companion.getOurPercent();
                ourPercent[i11] = ourPercent[i11] / fHypot;
            }
            int length3 = this.lut.length;
            for (int i12 = 0; i12 < length3; i12++) {
                float length4 = i12 / (this.lut.length - 1);
                Companion companion2 = Companion;
                float[] ourPercent2 = companion2.getOurPercent();
                int iBinarySearch = Arrays.binarySearch(ourPercent2, 0, ourPercent2.length, length4);
                if (iBinarySearch >= 0) {
                    this.lut[i12] = iBinarySearch / (companion2.getOurPercent().length - 1);
                } else if (iBinarySearch == -1) {
                    this.lut[i12] = 0.0f;
                } else {
                    int i13 = -iBinarySearch;
                    int i14 = i13 - 2;
                    this.lut[i12] = (((length4 - companion2.getOurPercent()[i14]) / (companion2.getOurPercent()[i13 - 1] - companion2.getOurPercent()[i14])) + i14) / (companion2.getOurPercent().length - 1);
                }
            }
        }

        private final float lookup(float f) {
            if (f <= 0.0f) {
                return 0.0f;
            }
            if (f >= 1.0f) {
                return 1.0f;
            }
            float[] fArr = this.lut;
            float length = f * (fArr.length - 1);
            int i10 = (int) length;
            float f8 = length - i10;
            float f10 = fArr[i10];
            return a5.a.a(fArr[i10 + 1], f10, f8, f10);
        }

        public final float calcDX() {
            float f = this.ellipseA * this.tmpCosAngle;
            float fHypot = this.arcVelocity / ((float) Math.hypot(f, (-this.ellipseB) * this.tmpSinAngle));
            return this.isVertical ? (-f) * fHypot : f * fHypot;
        }

        public final float calcDY() {
            float f = this.ellipseA * this.tmpCosAngle;
            float f8 = (-this.ellipseB) * this.tmpSinAngle;
            float fHypot = this.arcVelocity / ((float) Math.hypot(f, f8));
            return this.isVertical ? (-f8) * fHypot : f8 * fHypot;
        }

        public final float calcX() {
            return (this.ellipseA * this.tmpSinAngle) + this.ellipseCenterX;
        }

        public final float calcY() {
            return (this.ellipseB * this.tmpCosAngle) + this.ellipseCenterY;
        }

        public final float getLinearDX() {
            return this.ellipseCenterX;
        }

        public final float getLinearDY() {
            return this.ellipseCenterY;
        }

        public final float getLinearX(float f) {
            float f8 = (f - this.time1) * this.oneOverDeltaTime;
            float f10 = this.f229x1;
            return a5.a.a(this.f230x2, f10, f8, f10);
        }

        public final float getLinearY(float f) {
            float f8 = (f - this.time1) * this.oneOverDeltaTime;
            float f10 = this.f231y1;
            return a5.a.a(this.f232y2, f10, f8, f10);
        }

        public final float getTime1() {
            return this.time1;
        }

        public final float getTime2() {
            return this.time2;
        }

        public final boolean isLinear() {
            return this.isLinear;
        }

        public final void setPoint(float f) {
            double dLookup = lookup((this.isVertical ? this.time2 - f : f - this.time1) * this.oneOverDeltaTime) * 1.5707964f;
            this.tmpSinAngle = (float) Math.sin(dLookup);
            this.tmpCosAngle = (float) Math.cos(dLookup);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[PHI: r10
  0x0028: PHI (r10v1 int) = (r10v0 int), (r10v5 int), (r10v6 int) binds: [B:5:0x0018, B:10:0x0021, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ArcSpline(int[] r21, float[] r22, float[][] r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            r0.<init>()
            r2 = 1
            r0.isExtrapolate = r2
            int r3 = r1.length
            int r3 = r3 - r2
            androidx.compose.animation.core.ArcSpline$Arc[][] r4 = new androidx.compose.animation.core.ArcSpline.Arc[r3][]
            r5 = 0
            r7 = r2
            r8 = r7
            r6 = r5
        L12:
            if (r6 >= r3) goto L6b
            r9 = r21[r6]
            r10 = 3
            r11 = 2
            if (r9 == 0) goto L28
            if (r9 == r2) goto L31
            if (r9 == r11) goto L2f
            if (r9 == r10) goto L2a
            r10 = 4
            if (r9 == r10) goto L28
            r10 = 5
            if (r9 == r10) goto L28
            r13 = r8
            goto L33
        L28:
            r13 = r10
            goto L33
        L2a:
            if (r7 != r2) goto L31
            goto L2f
        L2d:
            r13 = r7
            goto L33
        L2f:
            r7 = r11
            goto L2d
        L31:
            r7 = r2
            goto L2d
        L33:
            r8 = r23[r6]
            int r9 = r8.length
            int r9 = r9 / r11
            int r8 = r8.length
            int r8 = r8 % r11
            int r8 = r8 + r9
            androidx.compose.animation.core.ArcSpline$Arc[] r9 = new androidx.compose.animation.core.ArcSpline.Arc[r8]
            r10 = r5
        L3d:
            if (r10 >= r8) goto L65
            int r11 = r10 * 2
            androidx.compose.animation.core.ArcSpline$Arc r12 = new androidx.compose.animation.core.ArcSpline$Arc
            r14 = r1[r6]
            int r15 = r6 + 1
            r16 = r15
            r15 = r1[r16]
            r17 = r23[r6]
            r18 = r16
            r16 = r17[r11]
            int r19 = r11 + 1
            r17 = r17[r19]
            r18 = r23[r18]
            r11 = r18[r11]
            r19 = r18[r19]
            r18 = r11
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r9[r10] = r12
            int r10 = r10 + 1
            goto L3d
        L65:
            r4[r6] = r9
            int r6 = r6 + 1
            r8 = r13
            goto L12
        L6b:
            r0.arcs = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.ArcSpline.<init>(int[], float[], float[][]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r9 > r0[r0.length - 1][0].getTime2()) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getPos(float r9, float[] r10) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.ArcSpline.getPos(float, float[]):void");
    }

    public final void getSlope(float f, float[] fArr) {
        if (f < this.arcs[0][0].getTime1()) {
            f = this.arcs[0][0].getTime1();
        } else {
            Arc[][] arcArr = this.arcs;
            if (f > arcArr[arcArr.length - 1][0].getTime2()) {
                Arc[][] arcArr2 = this.arcs;
                f = arcArr2[arcArr2.length - 1][0].getTime2();
            }
        }
        int length = this.arcs.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = 0;
            int i12 = 0;
            while (i11 < fArr.length) {
                if (f <= this.arcs[i10][i12].getTime2()) {
                    if (this.arcs[i10][i12].isLinear()) {
                        fArr[i11] = this.arcs[i10][i12].getLinearDX();
                        fArr[i11 + 1] = this.arcs[i10][i12].getLinearDY();
                    } else {
                        this.arcs[i10][i12].setPoint(f);
                        fArr[i11] = this.arcs[i10][i12].calcDX();
                        fArr[i11 + 1] = this.arcs[i10][i12].calcDY();
                    }
                    z10 = true;
                }
                i11 += 2;
                i12++;
            }
            if (z10) {
                return;
            }
        }
    }
}
