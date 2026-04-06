package r2;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import b3.u;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import o3.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q {
    public static final FastOutLinearInInterpolator B = y1.a.c;
    public static final int C = R$attr.motionDurationLong2;
    public static final int D = R$attr.motionEasingEmphasizedInterpolator;
    public static final int E = R$attr.motionDurationMedium1;
    public static final int F = R$attr.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] G = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] I = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] J = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] K = {R.attr.state_enabled};
    public static final int[] L = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b3.n f3058a;
    public o b;
    public RippleDrawable c;
    public e d;
    public RippleDrawable e;
    public boolean f;
    public float h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3060j;
    public int k;
    public StateListAnimator l;
    public Animator m;
    public y1.h n;
    public y1.h o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3061q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f3063s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f3064t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f3065u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final FloatingActionButton f3066v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final x f3067w;
    public boolean g = true;
    public float p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3062r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f3068x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f3069y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f3070z = new RectF();
    public final Matrix A = new Matrix();

    public q(FloatingActionButton floatingActionButton, x xVar) {
        this.f3066v = floatingActionButton;
        this.f3067w = xVar;
    }

    public final void a(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f3066v.getDrawable();
        if (drawable == null || this.f3061q == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF = this.f3069y;
        rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        float f8 = this.f3061q;
        RectF rectF2 = this.f3070z;
        rectF2.set(0.0f, 0.0f, f8, f8);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f10 = this.f3061q / 2.0f;
        matrix.postScale(f, f, f10, f10);
    }

    public final AnimatorSet b(y1.h hVar, float f, float f8, float f10) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.f3066v;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        hVar.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f8);
        hVar.f("scale").a(objectAnimatorOfFloat2);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 26) {
            objectAnimatorOfFloat2.setEvaluator(new n());
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f8);
        hVar.f("scale").a(objectAnimatorOfFloat3);
        if (i10 == 26) {
            objectAnimatorOfFloat3.setEvaluator(new n());
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.A;
        a(f10, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new y1.f(), new m(this), new Matrix(matrix));
        hVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        y1.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(final float f, int i10, int i11, final float f8, final float f10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f3066v;
        final float alpha = floatingActionButton.getAlpha();
        final float scaleX = floatingActionButton.getScaleX();
        final float scaleY = floatingActionButton.getScaleY();
        final float f11 = this.p;
        final Matrix matrix = new Matrix(this.A);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: r2.k
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q qVar = this.f3054a;
                qVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FloatingActionButton floatingActionButton2 = qVar.f3066v;
                floatingActionButton2.setAlpha(y1.a.b(alpha, f, 0.0f, 0.2f, fFloatValue));
                float f12 = scaleX;
                float f13 = f8;
                floatingActionButton2.setScaleX(y1.a.a(f12, f13, fFloatValue));
                floatingActionButton2.setScaleY(y1.a.a(scaleY, f13, fFloatValue));
                float f14 = f11;
                float f15 = f10;
                qVar.p = y1.a.a(f14, f15, fFloatValue);
                float fA = y1.a.a(f14, f15, fFloatValue);
                Matrix matrix2 = matrix;
                qVar.a(fA, matrix2);
                floatingActionButton2.setImageMatrix(matrix2);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        y1.b.a(animatorSet, arrayList);
        animatorSet.setDuration(p9.a.G(floatingActionButton.getContext(), i10, floatingActionButton.getContext().getResources().getInteger(R$integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(p9.a.H(floatingActionButton.getContext(), i11, y1.a.b));
        return animatorSet;
    }

    public final AnimatorSet d(float f, float f8) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.f3066v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f8).setDuration(100L));
        animatorSet.setInterpolator(B);
        return animatorSet;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(float f, float f8, float f10) {
        int i10 = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.f3066v;
        if (floatingActionButton.getStateListAnimator() == this.l) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(G, d(f, f10));
            stateListAnimator.addState(H, d(f, f8));
            stateListAnimator.addState(I, d(f, f8));
            stateListAnimator.addState(J, d(f, f8));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L));
            if (i10 <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(B);
            stateListAnimator.addState(K, animatorSet);
            stateListAnimator.addState(L, d(0.0f, 0.0f));
            this.l = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (((FloatingActionButton) this.f3067w.k).f1277t || (this.f && floatingActionButton.getSizeDimension() < this.k)) {
            i();
        }
    }

    public final void f() {
        ArrayList arrayList = this.f3065u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                j jVar = (j) obj;
                c2.c cVar = jVar.f3053a;
                FloatingActionButton floatingActionButton = jVar.b;
                cVar.getClass();
                BottomAppBar bottomAppBar = cVar.f956j;
                bottomAppBar.k.s((floatingActionButton.getVisibility() == 0 && bottomAppBar.p == 1) ? floatingActionButton.getScaleY() : 0.0f);
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.f3065u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                j jVar = (j) obj;
                c2.c cVar = jVar.f3053a;
                FloatingActionButton floatingActionButton = jVar.b;
                cVar.getClass();
                BottomAppBar bottomAppBar = cVar.f956j;
                int i11 = bottomAppBar.p;
                b3.i iVar = bottomAppBar.k;
                if (i11 == 1) {
                    float translationX = floatingActionButton.getTranslationX();
                    if (bottomAppBar.getTopEdgeTreatment().n != translationX) {
                        bottomAppBar.getTopEdgeTreatment().n = translationX;
                        iVar.invalidateSelf();
                    }
                    float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
                    if (bottomAppBar.getTopEdgeTreatment().m != fMax) {
                        bottomAppBar.getTopEdgeTreatment().b(fMax);
                        iVar.invalidateSelf();
                    }
                    iVar.s(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
                }
            }
        }
    }

    public final void h(b3.n nVar) {
        this.f3058a = nVar;
        o oVar = this.b;
        if (oVar != null) {
            oVar.setShapeAppearanceModel(nVar);
        }
        Drawable.Callback callback = this.c;
        if (callback instanceof u) {
            ((u) callback).setShapeAppearanceModel(nVar);
        }
        e eVar = this.d;
        if (eVar != null) {
            eVar.o = nVar;
            eVar.invalidateSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            r10 = this;
            o3.x r0 = r10.f3067w
            java.lang.Object r1 = r0.k
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r1
            java.lang.Object r2 = r0.k
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r2
            boolean r1 = r1.f1277t
            android.graphics.Rect r3 = r10.f3068x
            com.google.android.material.floatingactionbutton.FloatingActionButton r4 = r10.f3066v
            r5 = 0
            if (r1 == 0) goto L4c
            boolean r1 = r10.f
            if (r1 == 0) goto L24
            int r1 = r10.k
            int r6 = r4.getSizeDimension()
            int r1 = r1 - r6
            int r1 = r1 / 2
            int r5 = java.lang.Math.max(r1, r5)
        L24:
            boolean r1 = r10.g
            if (r1 == 0) goto L30
            float r1 = r4.getElevation()
            float r6 = r10.f3060j
            float r1 = r1 + r6
            goto L31
        L30:
            r1 = 0
        L31:
            double r6 = (double) r1
            double r6 = java.lang.Math.ceil(r6)
            int r6 = (int) r6
            int r6 = java.lang.Math.max(r5, r6)
            r7 = 1069547520(0x3fc00000, float:1.5)
            float r1 = r1 * r7
            double r7 = (double) r1
            double r7 = java.lang.Math.ceil(r7)
            int r1 = (int) r7
            int r1 = java.lang.Math.max(r5, r1)
            r3.set(r6, r1, r6, r1)
            goto L66
        L4c:
            boolean r1 = r10.f
            if (r1 == 0) goto L63
            int r1 = r4.getSizeDimension()
            int r6 = r10.k
            if (r1 >= r6) goto L63
            int r1 = r4.getSizeDimension()
            int r6 = r6 - r1
            int r6 = r6 / 2
            r3.set(r6, r6, r6, r6)
            goto L66
        L63:
            r3.set(r5, r5, r5, r5)
        L66:
            android.graphics.drawable.RippleDrawable r1 = r10.e
            java.lang.String r5 = "Didn't initialize content background"
            androidx.core.util.Preconditions.checkNotNull(r1, r5)
            java.lang.Object r0 = r0.k
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r0
            boolean r0 = r0.f1277t
            if (r0 != 0) goto L8a
            boolean r0 = r10.f
            if (r0 == 0) goto L82
            int r0 = r4.getSizeDimension()
            int r1 = r10.k
            if (r0 >= r1) goto L82
            goto L8a
        L82:
            android.graphics.drawable.RippleDrawable r0 = r10.e
            if (r0 == 0) goto L9c
            com.google.android.material.floatingactionbutton.FloatingActionButton.b(r2, r0)
            goto L9c
        L8a:
            android.graphics.drawable.InsetDrawable r4 = new android.graphics.drawable.InsetDrawable
            android.graphics.drawable.RippleDrawable r5 = r10.e
            int r6 = r3.left
            int r7 = r3.top
            int r8 = r3.right
            int r9 = r3.bottom
            r4.<init>(r5, r6, r7, r8, r9)
            com.google.android.material.floatingactionbutton.FloatingActionButton.b(r2, r4)
        L9c:
            int r0 = r3.left
            int r1 = r3.top
            int r4 = r3.right
            int r3 = r3.bottom
            android.graphics.Rect r5 = r2.f1278u
            r5.set(r0, r1, r4, r3)
            int r5 = r2.f1275r
            int r0 = r0 + r5
            int r1 = r1 + r5
            int r4 = r4 + r5
            int r3 = r3 + r5
            r2.setPadding(r0, r1, r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.q.i():void");
    }
}
