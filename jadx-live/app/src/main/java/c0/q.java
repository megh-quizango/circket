package c0;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q {
    public static SparseArrayCompat b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f940a = new LinearInterpolator();
    public static final d0.c c = d0.c.m("t", CmcdData.STREAMING_FORMAT_SS, "e", w6.a.PUSH_MINIFIED_BUTTONS_LIST, "i", CmcdData.STREAMING_FORMAT_HLS, TypedValues.TransitionType.S_TO, "ti");
    public static final d0.c d = d0.c.m("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator interpolatorCreate;
        pointF.x = e0.i.b(pointF.x, -1.0f, 1.0f);
        pointF.y = e0.i.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = e0.i.b(pointF2.x, -1.0f, 1.0f);
        float fB = e0.i.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        float f = pointF.x;
        float f8 = pointF.y;
        float f10 = pointF2.x;
        Matrix matrix = e0.l.f1881a;
        int i10 = f != 0.0f ? (int) (527 * f) : 17;
        if (f8 != 0.0f) {
            i10 = (int) (i10 * 31 * f8);
        }
        if (f10 != 0.0f) {
            i10 = (int) (i10 * 31 * f10);
        }
        if (fB != 0.0f) {
            i10 = (int) (i10 * 31 * fB);
        }
        b0.g gVar = r.d.f3000a;
        synchronized (q.class) {
            if (b == null) {
                b = new SparseArrayCompat();
            }
            weakReference = (WeakReference) b.get(i10);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorCreate = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            interpolatorCreate = "The Path cannot loop back on itself.".equals(e.getMessage()) ? PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        b0.g gVar2 = r.d.f3000a;
        try {
            WeakReference weakReference2 = new WeakReference(interpolatorCreate);
            synchronized (q.class) {
                b.put(i10, weakReference2);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return interpolatorCreate;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static f0.a b(d0.d r25, r.i r26, float r27, c0.f0 r28, boolean r29, boolean r30) {
        /*
            Method dump skipped, instruction units count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.q.b(d0.d, r.i, float, c0.f0, boolean, boolean):f0.a");
    }
}
