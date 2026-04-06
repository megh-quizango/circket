package androidx.collection;

import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FloatIntMapKt {
    private static final MutableFloatIntMap EmptyFloatIntMap = new MutableFloatIntMap(0);

    public static final FloatIntMap buildFloatIntMap(c builderAction) {
        s.g(builderAction, "builderAction");
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        builderAction.invoke(mutableFloatIntMap);
        return mutableFloatIntMap;
    }

    public static final FloatIntMap emptyFloatIntMap() {
        return EmptyFloatIntMap;
    }

    public static final FloatIntMap floatIntMapOf() {
        return EmptyFloatIntMap;
    }

    public static final MutableFloatIntMap mutableFloatIntMapOf() {
        return new MutableFloatIntMap(0, 1, null);
    }

    public static final FloatIntMap buildFloatIntMap(int i10, c builderAction) {
        s.g(builderAction, "builderAction");
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(i10);
        builderAction.invoke(mutableFloatIntMap);
        return mutableFloatIntMap;
    }

    public static final FloatIntMap floatIntMapOf(float f, int i10) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        return mutableFloatIntMap;
    }

    public static final MutableFloatIntMap mutableFloatIntMapOf(float f, int i10) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        return mutableFloatIntMap;
    }

    public static final FloatIntMap floatIntMapOf(float f, int i10, float f8, int i11) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        mutableFloatIntMap.set(f8, i11);
        return mutableFloatIntMap;
    }

    public static final MutableFloatIntMap mutableFloatIntMapOf(float f, int i10, float f8, int i11) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        mutableFloatIntMap.set(f8, i11);
        return mutableFloatIntMap;
    }

    public static final FloatIntMap floatIntMapOf(float f, int i10, float f8, int i11, float f10, int i12) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        mutableFloatIntMap.set(f8, i11);
        mutableFloatIntMap.set(f10, i12);
        return mutableFloatIntMap;
    }

    public static final MutableFloatIntMap mutableFloatIntMapOf(float f, int i10, float f8, int i11, float f10, int i12) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        mutableFloatIntMap.set(f8, i11);
        mutableFloatIntMap.set(f10, i12);
        return mutableFloatIntMap;
    }

    public static final FloatIntMap floatIntMapOf(float f, int i10, float f8, int i11, float f10, int i12, float f11, int i13) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        mutableFloatIntMap.set(f8, i11);
        mutableFloatIntMap.set(f10, i12);
        mutableFloatIntMap.set(f11, i13);
        return mutableFloatIntMap;
    }

    public static final MutableFloatIntMap mutableFloatIntMapOf(float f, int i10, float f8, int i11, float f10, int i12, float f11, int i13) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        mutableFloatIntMap.set(f8, i11);
        mutableFloatIntMap.set(f10, i12);
        mutableFloatIntMap.set(f11, i13);
        return mutableFloatIntMap;
    }

    public static final FloatIntMap floatIntMapOf(float f, int i10, float f8, int i11, float f10, int i12, float f11, int i13, float f12, int i14) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        mutableFloatIntMap.set(f8, i11);
        mutableFloatIntMap.set(f10, i12);
        mutableFloatIntMap.set(f11, i13);
        mutableFloatIntMap.set(f12, i14);
        return mutableFloatIntMap;
    }

    public static final MutableFloatIntMap mutableFloatIntMapOf(float f, int i10, float f8, int i11, float f10, int i12, float f11, int i13, float f12, int i14) {
        MutableFloatIntMap mutableFloatIntMap = new MutableFloatIntMap(0, 1, null);
        mutableFloatIntMap.set(f, i10);
        mutableFloatIntMap.set(f8, i11);
        mutableFloatIntMap.set(f10, i12);
        mutableFloatIntMap.set(f11, i13);
        mutableFloatIntMap.set(f12, i14);
        return mutableFloatIntMap;
    }
}
