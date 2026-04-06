package androidx.graphics.shapes;

import androidx.graphics.shapes.MeasuredPolygon;
import d9.q;
import e9.c0;
import e9.m0;
import f9.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class Morph {
    public static final Companion Companion = new Companion(null);
    private final List<q> _morphMatch;
    private final RoundedPolygon end;
    private final RoundedPolygon start;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final List<q> match$graphics_shapes_release(RoundedPolygon p12, RoundedPolygon p22) {
            q qVarCutAtProgress;
            q qVarCutAtProgress2;
            s.g(p12, "p1");
            s.g(p22, "p2");
            MeasuredPolygon.Companion companion = MeasuredPolygon.Companion;
            MeasuredPolygon measuredPolygonMeasurePolygon$graphics_shapes_release = companion.measurePolygon$graphics_shapes_release(new AngleMeasurer(p12.getCenterX(), p12.getCenterY()), p12);
            MeasuredPolygon measuredPolygonMeasurePolygon$graphics_shapes_release2 = companion.measurePolygon$graphics_shapes_release(new AngleMeasurer(p22.getCenterX(), p22.getCenterY()), p22);
            DoubleMapper doubleMapperFeatureMapper = FeatureMappingKt.featureMapper(measuredPolygonMeasurePolygon$graphics_shapes_release.getFeatures(), measuredPolygonMeasurePolygon$graphics_shapes_release2.getFeatures());
            float map = doubleMapperFeatureMapper.map(0.0f);
            String unused = MorphKt.LOG_TAG;
            MeasuredPolygon measuredPolygonCutAndShift = measuredPolygonMeasurePolygon$graphics_shapes_release2.cutAndShift(map);
            ArrayList arrayList = new ArrayList();
            MeasuredPolygon.MeasuredCubic measuredCubic = (MeasuredPolygon.MeasuredCubic) m0.D(measuredPolygonMeasurePolygon$graphics_shapes_release, 0);
            MeasuredPolygon.MeasuredCubic measuredCubic2 = (MeasuredPolygon.MeasuredCubic) m0.D(measuredPolygonCutAndShift, 0);
            int i10 = 1;
            int i11 = 1;
            while (measuredCubic != null && measuredCubic2 != null) {
                float endOutlineProgress = i10 == measuredPolygonMeasurePolygon$graphics_shapes_release.size() ? 1.0f : measuredCubic.getEndOutlineProgress();
                float fMapBack = i11 == measuredPolygonCutAndShift.size() ? 1.0f : doubleMapperFeatureMapper.mapBack(Utils.positiveModulo(measuredCubic2.getEndOutlineProgress() + map, 1.0f));
                float fMin = Math.min(endOutlineProgress, fMapBack);
                String unused2 = MorphKt.LOG_TAG;
                float f = 1.0E-6f + fMin;
                if (endOutlineProgress > f) {
                    String unused3 = MorphKt.LOG_TAG;
                    qVarCutAtProgress = measuredCubic.cutAtProgress(fMin);
                } else {
                    q qVar = new q(measuredCubic, m0.D(measuredPolygonMeasurePolygon$graphics_shapes_release, i10));
                    i10++;
                    qVarCutAtProgress = qVar;
                }
                MeasuredPolygon.MeasuredCubic measuredCubic3 = (MeasuredPolygon.MeasuredCubic) qVarCutAtProgress.f1832j;
                measuredCubic = (MeasuredPolygon.MeasuredCubic) qVarCutAtProgress.k;
                if (fMapBack > f) {
                    String unused4 = MorphKt.LOG_TAG;
                    qVarCutAtProgress2 = measuredCubic2.cutAtProgress(Utils.positiveModulo(doubleMapperFeatureMapper.map(fMin) - map, 1.0f));
                } else {
                    q qVar2 = new q(measuredCubic2, m0.D(measuredPolygonCutAndShift, i11));
                    i11++;
                    qVarCutAtProgress2 = qVar2;
                }
                MeasuredPolygon.MeasuredCubic measuredCubic4 = (MeasuredPolygon.MeasuredCubic) qVarCutAtProgress2.f1832j;
                measuredCubic2 = (MeasuredPolygon.MeasuredCubic) qVarCutAtProgress2.k;
                String unused5 = MorphKt.LOG_TAG;
                arrayList.add(new q(measuredCubic3.getCubic(), measuredCubic4.getCubic()));
            }
            if (measuredCubic == null && measuredCubic2 == null) {
                return arrayList;
            }
            throw new IllegalArgumentException("Expected both Polygon's Cubic to be fully matched");
        }

        private Companion() {
        }
    }

    public Morph(RoundedPolygon start, RoundedPolygon end) {
        s.g(start, "start");
        s.g(end, "end");
        this.start = start;
        this.end = end;
        this._morphMatch = Companion.match$graphics_shapes_release(start, end);
    }

    public static /* synthetic */ float[] calculateBounds$default(Morph morph, float[] fArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return morph.calculateBounds(fArr, z10);
    }

    public static /* synthetic */ float[] calculateMaxBounds$default(Morph morph, float[] fArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        return morph.calculateMaxBounds(fArr);
    }

    public static void forEachCubic$default(Morph morph, float f, MutableCubic mutableCubic, c callback, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            mutableCubic = new MutableCubic();
        }
        s.g(mutableCubic, "mutableCubic");
        s.g(callback, "callback");
        int size = morph.getMorphMatch().size();
        for (int i11 = 0; i11 < size; i11++) {
            mutableCubic.interpolate((Cubic) morph.getMorphMatch().get(i11).f1832j, (Cubic) morph.getMorphMatch().get(i11).k, f);
            callback.invoke(mutableCubic);
        }
    }

    public static /* synthetic */ void getMorphMatch$annotations() {
    }

    public final List<Cubic> asCubics(float f) {
        b bVarB = c0.b();
        int size = this._morphMatch.size();
        Cubic cubic = null;
        Cubic cubic2 = null;
        int i10 = 0;
        while (i10 < size) {
            float[] fArr = new float[8];
            for (int i11 = 0; i11 < 8; i11++) {
                fArr[i11] = Utils.interpolate(((Cubic) this._morphMatch.get(i10).f1832j).getPoints$graphics_shapes_release()[i11], ((Cubic) this._morphMatch.get(i10).k).getPoints$graphics_shapes_release()[i11], f);
            }
            Cubic cubic3 = new Cubic(fArr);
            if (cubic2 == null) {
                cubic2 = cubic3;
            }
            if (cubic != null) {
                bVarB.add(cubic);
            }
            i10++;
            cubic = cubic3;
        }
        if (cubic != null && cubic2 != null) {
            bVarB.add(CubicKt.Cubic(cubic.getAnchor0X(), cubic.getAnchor0Y(), cubic.getControl0X(), cubic.getControl0Y(), cubic.getControl1X(), cubic.getControl1Y(), cubic2.getAnchor0X(), cubic2.getAnchor0Y()));
        }
        return c0.a(bVarB);
    }

    public final float[] calculateBounds() {
        return calculateBounds$default(this, null, false, 3, null);
    }

    public final float[] calculateMaxBounds(float[] bounds) {
        s.g(bounds, "bounds");
        this.start.calculateMaxBounds(bounds);
        float f = bounds[0];
        float f8 = bounds[1];
        float f10 = bounds[2];
        float f11 = bounds[3];
        this.end.calculateMaxBounds(bounds);
        bounds[0] = Math.min(f, bounds[0]);
        bounds[1] = Math.min(f8, bounds[1]);
        bounds[2] = Math.max(f10, bounds[2]);
        bounds[3] = Math.max(f11, bounds[3]);
        return bounds;
    }

    public final void forEachCubic(float f, MutableCubic mutableCubic, c callback) {
        s.g(mutableCubic, "mutableCubic");
        s.g(callback, "callback");
        int size = getMorphMatch().size();
        for (int i10 = 0; i10 < size; i10++) {
            mutableCubic.interpolate((Cubic) getMorphMatch().get(i10).f1832j, (Cubic) getMorphMatch().get(i10).k, f);
            callback.invoke(mutableCubic);
        }
    }

    public final List<q> getMorphMatch() {
        return this._morphMatch;
    }

    public final float[] calculateBounds(float[] bounds) {
        s.g(bounds, "bounds");
        return calculateBounds$default(this, bounds, false, 2, null);
    }

    public final float[] calculateBounds(float[] bounds, boolean z10) {
        s.g(bounds, "bounds");
        this.start.calculateBounds(bounds, z10);
        float f = bounds[0];
        float f8 = bounds[1];
        float f10 = bounds[2];
        float f11 = bounds[3];
        this.end.calculateBounds(bounds, z10);
        bounds[0] = Math.min(f, bounds[0]);
        bounds[1] = Math.min(f8, bounds[1]);
        bounds[2] = Math.max(f10, bounds[2]);
        bounds[3] = Math.max(f11, bounds[3]);
        return bounds;
    }

    public final void forEachCubic(float f, c callback) {
        s.g(callback, "callback");
        MutableCubic mutableCubic = new MutableCubic();
        int size = getMorphMatch().size();
        for (int i10 = 0; i10 < size; i10++) {
            mutableCubic.interpolate((Cubic) getMorphMatch().get(i10).f1832j, (Cubic) getMorphMatch().get(i10).k, f);
            callback.invoke(mutableCubic);
        }
    }
}
