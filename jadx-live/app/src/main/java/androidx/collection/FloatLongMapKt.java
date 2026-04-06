package androidx.collection;

import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FloatLongMapKt {
    private static final MutableFloatLongMap EmptyFloatLongMap = new MutableFloatLongMap(0);

    public static final FloatLongMap buildFloatLongMap(c builderAction) {
        s.g(builderAction, "builderAction");
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        builderAction.invoke(mutableFloatLongMap);
        return mutableFloatLongMap;
    }

    public static final FloatLongMap emptyFloatLongMap() {
        return EmptyFloatLongMap;
    }

    public static final FloatLongMap floatLongMapOf() {
        return EmptyFloatLongMap;
    }

    public static final MutableFloatLongMap mutableFloatLongMapOf() {
        return new MutableFloatLongMap(0, 1, null);
    }

    public static final FloatLongMap buildFloatLongMap(int i10, c builderAction) {
        s.g(builderAction, "builderAction");
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(i10);
        builderAction.invoke(mutableFloatLongMap);
        return mutableFloatLongMap;
    }

    public static final FloatLongMap floatLongMapOf(float f, long j10) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        return mutableFloatLongMap;
    }

    public static final MutableFloatLongMap mutableFloatLongMapOf(float f, long j10) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        return mutableFloatLongMap;
    }

    public static final FloatLongMap floatLongMapOf(float f, long j10, float f8, long j11) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        mutableFloatLongMap.set(f8, j11);
        return mutableFloatLongMap;
    }

    public static final MutableFloatLongMap mutableFloatLongMapOf(float f, long j10, float f8, long j11) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        mutableFloatLongMap.set(f8, j11);
        return mutableFloatLongMap;
    }

    public static final FloatLongMap floatLongMapOf(float f, long j10, float f8, long j11, float f10, long j12) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        mutableFloatLongMap.set(f8, j11);
        mutableFloatLongMap.set(f10, j12);
        return mutableFloatLongMap;
    }

    public static final MutableFloatLongMap mutableFloatLongMapOf(float f, long j10, float f8, long j11, float f10, long j12) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        mutableFloatLongMap.set(f8, j11);
        mutableFloatLongMap.set(f10, j12);
        return mutableFloatLongMap;
    }

    public static final FloatLongMap floatLongMapOf(float f, long j10, float f8, long j11, float f10, long j12, float f11, long j13) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        mutableFloatLongMap.set(f8, j11);
        mutableFloatLongMap.set(f10, j12);
        mutableFloatLongMap.set(f11, j13);
        return mutableFloatLongMap;
    }

    public static final MutableFloatLongMap mutableFloatLongMapOf(float f, long j10, float f8, long j11, float f10, long j12, float f11, long j13) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        mutableFloatLongMap.set(f8, j11);
        mutableFloatLongMap.set(f10, j12);
        mutableFloatLongMap.set(f11, j13);
        return mutableFloatLongMap;
    }

    public static final FloatLongMap floatLongMapOf(float f, long j10, float f8, long j11, float f10, long j12, float f11, long j13, float f12, long j14) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        mutableFloatLongMap.set(f8, j11);
        mutableFloatLongMap.set(f10, j12);
        mutableFloatLongMap.set(f11, j13);
        mutableFloatLongMap.set(f12, j14);
        return mutableFloatLongMap;
    }

    public static final MutableFloatLongMap mutableFloatLongMapOf(float f, long j10, float f8, long j11, float f10, long j12, float f11, long j13, float f12, long j14) {
        MutableFloatLongMap mutableFloatLongMap = new MutableFloatLongMap(0, 1, null);
        mutableFloatLongMap.set(f, j10);
        mutableFloatLongMap.set(f8, j11);
        mutableFloatLongMap.set(f10, j12);
        mutableFloatLongMap.set(f11, j13);
        mutableFloatLongMap.set(f12, j14);
        return mutableFloatLongMap;
    }
}
