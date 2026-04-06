package androidx.constraintlayout.motion.widget;

import a5.a;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
class MotionPaths implements Comparable<MotionPaths> {
    static final int CARTESIAN = 0;
    public static final boolean DEBUG = false;
    static final int OFF_HEIGHT = 4;
    static final int OFF_PATH_ROTATE = 5;
    static final int OFF_POSITION = 0;
    static final int OFF_WIDTH = 3;
    static final int OFF_X = 1;
    static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    static final int PERPENDICULAR = 1;
    static final int SCREEN = 2;
    public static final String TAG = "MotionPaths";
    static String[] sNames = {"position", "x", "y", "width", "height", "pathRotate"};
    int mAnimateCircleAngleTo;
    int mAnimateRelativeTo;
    LinkedHashMap<String, ConstraintAttribute> mAttributes;
    float mHeight;
    Easing mKeyFrameEasing;
    int mMode;
    int mPathMotionArc;
    float mPosition;
    float mRelativeAngle;
    MotionController mRelativeToController;
    double[] mTempDelta;
    double[] mTempValue;
    float mTime;
    float mWidth;
    float mX;
    float mY;
    int mDrawPath = 0;
    float mPathRotate = Float.NaN;
    float mProgress = Float.NaN;

    public MotionPaths() {
        int i10 = Key.UNSET;
        this.mPathMotionArc = i10;
        this.mAnimateRelativeTo = i10;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.mAttributes = new LinkedHashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
    }

    private boolean diff(float f, float f8) {
        return (Float.isNaN(f) || Float.isNaN(f8)) ? Float.isNaN(f) != Float.isNaN(f8) : Math.abs(f - f8) > 1.0E-6f;
    }

    private static float xRotate(float f, float f8, float f10, float f11, float f12, float f13) {
        return (((f12 - f10) * f8) - ((f13 - f11) * f)) + f10;
    }

    private static float yRotate(float f, float f8, float f10, float f11, float f12, float f13) {
        return ((f13 - f11) * f8) + ((f12 - f10) * f) + f11;
    }

    public void applyParameters(ConstraintSet.Constraint constraint) {
        this.mKeyFrameEasing = Easing.getInterpolator(constraint.motion.mTransitionEasing);
        ConstraintSet.Motion motion = constraint.motion;
        this.mPathMotionArc = motion.mPathMotionArc;
        this.mAnimateRelativeTo = motion.mAnimateRelativeTo;
        this.mPathRotate = motion.mPathRotate;
        this.mDrawPath = motion.mDrawPath;
        this.mAnimateCircleAngleTo = motion.mAnimateCircleAngleTo;
        this.mProgress = constraint.propertySet.mProgress;
        this.mRelativeAngle = constraint.layout.circleAngle;
        for (String str : constraint.mCustomConstraints.keySet()) {
            ConstraintAttribute constraintAttribute = constraint.mCustomConstraints.get(str);
            if (constraintAttribute != null && constraintAttribute.isContinuous()) {
                this.mAttributes.put(str, constraintAttribute);
            }
        }
    }

    public void configureRelativeTo(MotionController motionController) {
        motionController.getPos(this.mProgress);
    }

    public void different(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z10) {
        boolean zDiff = diff(this.mX, motionPaths.mX);
        boolean zDiff2 = diff(this.mY, motionPaths.mY);
        zArr[0] = zArr[0] | diff(this.mPosition, motionPaths.mPosition);
        boolean z11 = zDiff | zDiff2 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | diff(this.mWidth, motionPaths.mWidth);
        zArr[4] = diff(this.mHeight, motionPaths.mHeight) | zArr[4];
    }

    public void fillStandard(double[] dArr, int[] iArr) {
        float[] fArr = {this.mPosition, this.mX, this.mY, this.mWidth, this.mHeight, this.mPathRotate};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = fArr[r1];
                i10++;
            }
        }
    }

    public void getBounds(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f = this.mWidth;
        float f8 = this.mHeight;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f10 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 3) {
                f = f10;
            } else if (i12 == 4) {
                f8 = f10;
            }
        }
        fArr[i10] = f;
        fArr[i10 + 1] = f8;
    }

    public void getCenter(double d, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fSin = this.mX;
        float fCos = this.mY;
        float f = this.mWidth;
        float f8 = this.mHeight;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f10 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fSin = f10;
            } else if (i12 == 2) {
                fCos = f10;
            } else if (i12 == 3) {
                f = f10;
            } else if (i12 == 4) {
                f8 = f10;
            }
        }
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr2 = new float[2];
            motionController.getCenter(d, fArr2, new float[2]);
            float f11 = fArr2[0];
            float f12 = fArr2[1];
            double d10 = f11;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) (((Math.sin(d12) * d11) + d10) - ((double) (f / 2.0f)));
            fCos = (float) ((((double) f12) - (Math.cos(d12) * d11)) - ((double) (f8 / 2.0f)));
        }
        fArr[i10] = (f / 2.0f) + fSin + 0.0f;
        fArr[i10 + 1] = (f8 / 2.0f) + fCos + 0.0f;
    }

    public void getCenterVelocity(double d, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fSin = this.mX;
        float fCos = this.mY;
        float f = this.mWidth;
        float f8 = this.mHeight;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f10 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fSin = f10;
            } else if (i12 == 2) {
                fCos = f10;
            } else if (i12 == 3) {
                f = f10;
            } else if (i12 == 4) {
                f8 = f10;
            }
        }
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr2 = new float[2];
            motionController.getCenter(d, fArr2, new float[2]);
            float f11 = fArr2[0];
            float f12 = fArr2[1];
            double d10 = f11;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) (((Math.sin(d12) * d11) + d10) - ((double) (f / 2.0f)));
            fCos = (float) ((((double) f12) - (Math.cos(d12) * d11)) - ((double) (f8 / 2.0f)));
        }
        fArr[i10] = (f / 2.0f) + fSin + 0.0f;
        fArr[i10 + 1] = (f8 / 2.0f) + fCos + 0.0f;
    }

    public int getCustomData(String str, double[] dArr, int i10) {
        ConstraintAttribute constraintAttribute = this.mAttributes.get(str);
        int i11 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.numberOfInterpolatedValues() == 1) {
            dArr[i10] = constraintAttribute.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = constraintAttribute.numberOfInterpolatedValues();
        constraintAttribute.getValuesToInterpolate(new float[iNumberOfInterpolatedValues]);
        while (i11 < iNumberOfInterpolatedValues) {
            dArr[i10] = r2[i11];
            i11++;
            i10++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int getCustomDataCount(String str) {
        ConstraintAttribute constraintAttribute = this.mAttributes.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.numberOfInterpolatedValues();
    }

    public void getRect(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f = this.mX;
        float fCos = this.mY;
        float f8 = this.mWidth;
        float f10 = this.mHeight;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f11 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f = f11;
            } else if (i12 == 2) {
                fCos = f11;
            } else if (i12 == 3) {
                f8 = f11;
            } else if (i12 == 4) {
                f10 = f11;
            }
        }
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float centerX = motionController.getCenterX();
            float centerY = this.mRelativeToController.getCenterY();
            double d = f;
            double d10 = fCos;
            float fSin = (float) (((Math.sin(d10) * d) + ((double) centerX)) - ((double) (f8 / 2.0f)));
            fCos = (float) ((((double) centerY) - (Math.cos(d10) * d)) - ((double) (f10 / 2.0f)));
            f = fSin;
        }
        float f12 = f8 + f;
        float f13 = f10 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i10] = f + 0.0f;
        fArr[i10 + 1] = fCos + 0.0f;
        fArr[i10 + 2] = f12 + 0.0f;
        fArr[i10 + 3] = fCos + 0.0f;
        fArr[i10 + 4] = f12 + 0.0f;
        fArr[i10 + 5] = f13 + 0.0f;
        fArr[i10 + 6] = f + 0.0f;
        fArr[i10 + 7] = f13 + 0.0f;
    }

    public boolean hasCustomData(String str) {
        return this.mAttributes.containsKey(str);
    }

    public void initAxis(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f = keyPosition.mFramePosition / 100.0f;
        this.mTime = f;
        this.mDrawPath = keyPosition.mDrawPath;
        float f8 = Float.isNaN(keyPosition.mPercentWidth) ? f : keyPosition.mPercentWidth;
        float f10 = Float.isNaN(keyPosition.mPercentHeight) ? f : keyPosition.mPercentHeight;
        float f11 = motionPaths2.mWidth;
        float f12 = motionPaths.mWidth;
        float f13 = f11 - f12;
        float f14 = motionPaths2.mHeight;
        float f15 = motionPaths.mHeight;
        float f16 = f14 - f15;
        this.mPosition = this.mTime;
        float f17 = (f12 / 2.0f) + motionPaths.mX;
        float f18 = (f15 / 2.0f) + motionPaths.mY;
        float f19 = f;
        float f20 = (f11 / 2.0f) + motionPaths2.mX;
        float f21 = (f14 / 2.0f) + motionPaths2.mY;
        if (f17 > f20) {
            f17 = f20;
            f20 = f17;
        }
        if (f18 <= f21) {
            f18 = f21;
            f21 = f18;
        }
        float f22 = f20 - f17;
        float f23 = f18 - f21;
        float f24 = (f13 * f8) / 2.0f;
        this.mX = (int) (((f22 * f19) + r13) - f24);
        float f25 = (f16 * f10) / 2.0f;
        this.mY = (int) (((f23 * f19) + r14) - f25);
        this.mWidth = (int) (f12 + r9);
        this.mHeight = (int) (f15 + r12);
        float f26 = Float.isNaN(keyPosition.mPercentX) ? f19 : keyPosition.mPercentX;
        float f27 = Float.isNaN(keyPosition.mAltPercentY) ? 0.0f : keyPosition.mAltPercentY;
        if (!Float.isNaN(keyPosition.mPercentY)) {
            f19 = keyPosition.mPercentY;
        }
        float f28 = Float.isNaN(keyPosition.mAltPercentX) ? 0.0f : keyPosition.mAltPercentX;
        this.mMode = 0;
        this.mX = (int) (((f28 * f23) + ((f26 * f22) + motionPaths.mX)) - f24);
        this.mY = (int) (((f23 * f19) + ((f22 * f27) + motionPaths.mY)) - f25);
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    public void initCartesian(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f = keyPosition.mFramePosition / 100.0f;
        this.mTime = f;
        this.mDrawPath = keyPosition.mDrawPath;
        float f8 = Float.isNaN(keyPosition.mPercentWidth) ? f : keyPosition.mPercentWidth;
        float f10 = Float.isNaN(keyPosition.mPercentHeight) ? f : keyPosition.mPercentHeight;
        float f11 = motionPaths2.mWidth;
        float f12 = motionPaths.mWidth;
        float f13 = f11 - f12;
        float f14 = motionPaths2.mHeight;
        float f15 = motionPaths.mHeight;
        float f16 = f14 - f15;
        this.mPosition = this.mTime;
        float f17 = motionPaths.mX;
        float f18 = motionPaths.mY;
        float f19 = f;
        float f20 = ((f11 / 2.0f) + motionPaths2.mX) - ((f12 / 2.0f) + f17);
        float f21 = ((f14 / 2.0f) + motionPaths2.mY) - ((f15 / 2.0f) + f18);
        float f22 = (f13 * f8) / 2.0f;
        this.mX = (int) (((f20 * f19) + f17) - f22);
        float f23 = (f16 * f10) / 2.0f;
        this.mY = (int) (((f21 * f19) + f18) - f23);
        this.mWidth = (int) (f12 + r9);
        this.mHeight = (int) (f15 + r12);
        float f24 = Float.isNaN(keyPosition.mPercentX) ? f19 : keyPosition.mPercentX;
        float f25 = Float.isNaN(keyPosition.mAltPercentY) ? 0.0f : keyPosition.mAltPercentY;
        if (!Float.isNaN(keyPosition.mPercentY)) {
            f19 = keyPosition.mPercentY;
        }
        float f26 = Float.isNaN(keyPosition.mAltPercentX) ? 0.0f : keyPosition.mAltPercentX;
        this.mMode = 0;
        this.mX = (int) (((f26 * f21) + ((f24 * f20) + motionPaths.mX)) - f22);
        this.mY = (int) (((f21 * f19) + ((f20 * f25) + motionPaths.mY)) - f23);
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    public void initPath(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f = keyPosition.mFramePosition / 100.0f;
        this.mTime = f;
        this.mDrawPath = keyPosition.mDrawPath;
        float f8 = Float.isNaN(keyPosition.mPercentWidth) ? f : keyPosition.mPercentWidth;
        float f10 = Float.isNaN(keyPosition.mPercentHeight) ? f : keyPosition.mPercentHeight;
        float f11 = motionPaths2.mWidth - motionPaths.mWidth;
        float f12 = motionPaths2.mHeight - motionPaths.mHeight;
        this.mPosition = this.mTime;
        if (!Float.isNaN(keyPosition.mPercentX)) {
            f = keyPosition.mPercentX;
        }
        float f13 = motionPaths.mX;
        float f14 = motionPaths.mWidth;
        float f15 = motionPaths.mY;
        float f16 = motionPaths.mHeight;
        float f17 = f;
        float f18 = ((motionPaths2.mWidth / 2.0f) + motionPaths2.mX) - ((f14 / 2.0f) + f13);
        float f19 = ((motionPaths2.mHeight / 2.0f) + motionPaths2.mY) - ((f16 / 2.0f) + f15);
        float f20 = f18 * f17;
        float f21 = (f11 * f8) / 2.0f;
        this.mX = (int) ((f13 + f20) - f21);
        float f22 = f19 * f17;
        float f23 = (f12 * f10) / 2.0f;
        this.mY = (int) ((f15 + f22) - f23);
        this.mWidth = (int) (f14 + r7);
        this.mHeight = (int) (f16 + r8);
        float f24 = Float.isNaN(keyPosition.mPercentY) ? 0.0f : keyPosition.mPercentY;
        this.mMode = 1;
        float f25 = (int) ((motionPaths.mX + f20) - f21);
        float f26 = (int) ((motionPaths.mY + f22) - f23);
        this.mX = f25 + ((-f19) * f24);
        this.mY = f26 + (f18 * f24);
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    public void initPolar(int i10, int i11, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float fMin;
        float fA;
        float f = keyPosition.mFramePosition / 100.0f;
        this.mTime = f;
        this.mDrawPath = keyPosition.mDrawPath;
        this.mMode = keyPosition.mPositionType;
        float f8 = Float.isNaN(keyPosition.mPercentWidth) ? f : keyPosition.mPercentWidth;
        float f10 = Float.isNaN(keyPosition.mPercentHeight) ? f : keyPosition.mPercentHeight;
        float f11 = motionPaths2.mWidth;
        float f12 = motionPaths.mWidth;
        float f13 = motionPaths2.mHeight;
        float f14 = motionPaths.mHeight;
        this.mPosition = this.mTime;
        this.mWidth = (int) (((f11 - f12) * f8) + f12);
        this.mHeight = (int) (((f13 - f14) * f10) + f14);
        if (keyPosition.mPositionType != 2) {
            float f15 = Float.isNaN(keyPosition.mPercentX) ? f : keyPosition.mPercentX;
            float f16 = motionPaths2.mX;
            float f17 = motionPaths.mX;
            this.mX = a.a(f16, f17, f15, f17);
            if (!Float.isNaN(keyPosition.mPercentY)) {
                f = keyPosition.mPercentY;
            }
            float f18 = motionPaths2.mY;
            float f19 = motionPaths.mY;
            this.mY = a.a(f18, f19, f, f19);
        } else {
            if (Float.isNaN(keyPosition.mPercentX)) {
                float f20 = motionPaths2.mX;
                float f21 = motionPaths.mX;
                fMin = a.a(f20, f21, f, f21);
            } else {
                fMin = Math.min(f10, f8) * keyPosition.mPercentX;
            }
            this.mX = fMin;
            if (Float.isNaN(keyPosition.mPercentY)) {
                float f22 = motionPaths2.mY;
                float f23 = motionPaths.mY;
                fA = a.a(f22, f23, f, f23);
            } else {
                fA = keyPosition.mPercentY;
            }
            this.mY = fA;
        }
        this.mAnimateRelativeTo = motionPaths.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    public void initScreen(int i10, int i11, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f = keyPosition.mFramePosition / 100.0f;
        this.mTime = f;
        this.mDrawPath = keyPosition.mDrawPath;
        float f8 = Float.isNaN(keyPosition.mPercentWidth) ? f : keyPosition.mPercentWidth;
        float f10 = Float.isNaN(keyPosition.mPercentHeight) ? f : keyPosition.mPercentHeight;
        float f11 = motionPaths2.mWidth;
        float f12 = f11 - motionPaths.mWidth;
        float f13 = motionPaths2.mHeight;
        float f14 = f13 - motionPaths.mHeight;
        this.mPosition = this.mTime;
        float f15 = motionPaths.mX;
        float f16 = motionPaths.mY;
        float f17 = (f11 / 2.0f) + motionPaths2.mX;
        float f18 = (f13 / 2.0f) + motionPaths2.mY;
        float f19 = f12 * f8;
        this.mX = (int) ((((f17 - ((r8 / 2.0f) + f15)) * f) + f15) - (f19 / 2.0f));
        float f20 = f14 * f10;
        this.mY = (int) ((((f18 - ((r11 / 2.0f) + f16)) * f) + f16) - (f20 / 2.0f));
        this.mWidth = (int) (r8 + f19);
        this.mHeight = (int) (r11 + f20);
        this.mMode = 2;
        if (!Float.isNaN(keyPosition.mPercentX)) {
            this.mX = (int) (keyPosition.mPercentX * (i10 - ((int) this.mWidth)));
        }
        if (!Float.isNaN(keyPosition.mPercentY)) {
            this.mY = (int) (keyPosition.mPercentY * (i11 - ((int) this.mHeight)));
        }
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    public void setBounds(float f, float f8, float f10, float f11) {
        this.mX = f;
        this.mY = f8;
        this.mWidth = f10;
        this.mHeight = f11;
    }

    public void setDpDt(float f, float f8, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f14 = (float) dArr[i10];
            double d = dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f10 = f14;
            } else if (i11 == 2) {
                f12 = f14;
            } else if (i11 == 3) {
                f11 = f14;
            } else if (i11 == 4) {
                f13 = f14;
            }
        }
        float f15 = f10 - ((0.0f * f11) / 2.0f);
        float f16 = f12 - ((0.0f * f13) / 2.0f);
        fArr[0] = (((f11 * 1.0f) + f15) * f) + ((1.0f - f) * f15) + 0.0f;
        fArr[1] = (((f13 * 1.0f) + f16) * f8) + ((1.0f - f8) * f16) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setView(float f, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z10) {
        float f8;
        float fSin = this.mX;
        float fCos = this.mY;
        float f10 = this.mWidth;
        float f11 = this.mHeight;
        if (iArr.length != 0 && this.mTempValue.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.mTempValue = new double[i10];
            this.mTempDelta = new double[i10];
        }
        Arrays.fill(this.mTempValue, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.mTempValue;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.mTempDelta[i12] = dArr2[i11];
        }
        float f12 = Float.NaN;
        int i13 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (true) {
            double[] dArr5 = this.mTempValue;
            if (i13 >= dArr5.length) {
                break;
            }
            boolean zIsNaN = Double.isNaN(dArr5[i13]);
            double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (zIsNaN && (dArr3 == null || dArr3[i13] == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                f8 = f12;
            } else {
                if (dArr3 != null) {
                    d = dArr3[i13];
                }
                if (!Double.isNaN(this.mTempValue[i13])) {
                    d = this.mTempValue[i13] + d;
                }
                f8 = f12;
                float f17 = (float) d;
                float f18 = (float) this.mTempDelta[i13];
                if (i13 == 1) {
                    f12 = f8;
                    f13 = f18;
                    fSin = f17;
                } else if (i13 == 2) {
                    f12 = f8;
                    f14 = f18;
                    fCos = f17;
                } else if (i13 == 3) {
                    f12 = f8;
                    f15 = f18;
                    f10 = f17;
                } else if (i13 == 4) {
                    f12 = f8;
                    f16 = f18;
                    f11 = f17;
                } else if (i13 == 5) {
                    f12 = f17;
                }
                i13++;
            }
            f12 = f8;
            i13++;
        }
        float f19 = f12;
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motionController.getCenter(f, fArr, fArr2);
            float f20 = fArr[0];
            float f21 = fArr[1];
            float f22 = fArr2[0];
            float f23 = fArr2[1];
            double d10 = f20;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) (((Math.sin(d12) * d11) + d10) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) f21) - (Math.cos(d12) * d11)) - ((double) (f11 / 2.0f)));
            double d13 = f22;
            double d14 = f13;
            double dSin = (Math.sin(d12) * d14) + d13;
            double dCos = Math.cos(d12) * d11;
            double d15 = f14;
            float f24 = (float) ((dCos * d15) + dSin);
            float fSin2 = (float) ((Math.sin(d12) * d11 * d15) + (((double) f23) - (Math.cos(d12) * d14)));
            if (dArr2.length >= 2) {
                dArr2[0] = f24;
                dArr2[1] = fSin2;
            }
            if (!Float.isNaN(f19)) {
                view.setRotation((float) (Math.toDegrees(Math.atan2(fSin2, f24)) + ((double) f19)));
            }
        } else if (!Float.isNaN(f19)) {
            view.setRotation(f19 + ((float) Math.toDegrees(Math.atan2((f16 / 2.0f) + f14, (f15 / 2.0f) + f13))) + 0.0f);
        }
        if (view instanceof FloatLayout) {
            ((FloatLayout) view).layout(fSin, fCos, f10 + fSin, f11 + fCos);
            return;
        }
        float f25 = fSin + 0.5f;
        int i14 = (int) f25;
        float f26 = fCos + 0.5f;
        int i15 = (int) f26;
        int i16 = (int) (f25 + f10);
        int i17 = (int) (f26 + f11);
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (i18 != view.getMeasuredWidth() || i19 != view.getMeasuredHeight() || z10) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
        }
        view.layout(i14, i15, i16, i17);
    }

    public void setupRelative(MotionController motionController, MotionPaths motionPaths) {
        double d = (((this.mWidth / 2.0f) + this.mX) - motionPaths.mX) - (motionPaths.mWidth / 2.0f);
        double d10 = (((this.mHeight / 2.0f) + this.mY) - motionPaths.mY) - (motionPaths.mHeight / 2.0f);
        this.mRelativeToController = motionController;
        this.mX = (float) Math.hypot(d10, d);
        if (Float.isNaN(this.mRelativeAngle)) {
            this.mY = (float) (Math.atan2(d10, d) + 1.5707963267948966d);
        } else {
            this.mY = (float) Math.toRadians(this.mRelativeAngle);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull MotionPaths motionPaths) {
        return Float.compare(this.mPosition, motionPaths.mPosition);
    }

    public MotionPaths(int i10, int i11, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        int i12 = Key.UNSET;
        this.mPathMotionArc = i12;
        this.mAnimateRelativeTo = i12;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.mAttributes = new LinkedHashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
        if (motionPaths.mAnimateRelativeTo != Key.UNSET) {
            initPolar(i10, i11, keyPosition, motionPaths, motionPaths2);
            return;
        }
        int i13 = keyPosition.mPositionType;
        if (i13 == 1) {
            initPath(keyPosition, motionPaths, motionPaths2);
            return;
        }
        if (i13 == 2) {
            initScreen(i10, i11, keyPosition, motionPaths, motionPaths2);
        } else if (i13 != 3) {
            initCartesian(keyPosition, motionPaths, motionPaths2);
        } else {
            initAxis(keyPosition, motionPaths, motionPaths2);
        }
    }

    public void getCenter(double d, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f;
        float fSin = this.mX;
        float fCos = this.mY;
        float f8 = this.mWidth;
        float f10 = this.mHeight;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f15 = (float) dArr[i10];
            float f16 = (float) dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                fSin = f15;
                f11 = f16;
            } else if (i11 == 2) {
                fCos = f15;
                f13 = f16;
            } else if (i11 == 3) {
                f8 = f15;
                f12 = f16;
            } else if (i11 == 4) {
                f10 = f15;
                f14 = f16;
            }
        }
        float f17 = (f12 / 2.0f) + f11;
        float fSin2 = (f14 / 2.0f) + f13;
        MotionController motionController = this.mRelativeToController;
        if (motionController != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            motionController.getCenter(d, fArr3, fArr4);
            float f18 = fArr3[0];
            float f19 = fArr3[1];
            float f20 = fArr4[0];
            float f21 = fArr4[1];
            f = 2.0f;
            double d10 = fSin;
            double d11 = fCos;
            fSin = (float) (((Math.sin(d11) * d10) + ((double) f18)) - ((double) (f8 / 2.0f)));
            fCos = (float) ((((double) f19) - (Math.cos(d11) * d10)) - ((double) (f10 / 2.0f)));
            double d12 = f11;
            double dSin = (Math.sin(d11) * d12) + ((double) f20);
            double d13 = f13;
            float fCos2 = (float) ((Math.cos(d11) * d13) + dSin);
            fSin2 = (float) ((Math.sin(d11) * d13) + (((double) f21) - (Math.cos(d11) * d12)));
            f17 = fCos2;
        } else {
            f = 2.0f;
        }
        fArr[0] = (f8 / f) + fSin + 0.0f;
        fArr[1] = (f10 / f) + fCos + 0.0f;
        fArr2[0] = f17;
        fArr2[1] = fSin2;
    }
}
