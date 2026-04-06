package androidx.collection;

import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LongFloatMapKt {
    private static final MutableLongFloatMap EmptyLongFloatMap = new MutableLongFloatMap(0);

    public static final LongFloatMap buildLongFloatMap(c builderAction) {
        s.g(builderAction, "builderAction");
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        builderAction.invoke(mutableLongFloatMap);
        return mutableLongFloatMap;
    }

    public static final LongFloatMap emptyLongFloatMap() {
        return EmptyLongFloatMap;
    }

    public static final LongFloatMap longFloatMapOf() {
        return EmptyLongFloatMap;
    }

    public static final MutableLongFloatMap mutableLongFloatMapOf() {
        return new MutableLongFloatMap(0, 1, null);
    }

    public static final LongFloatMap buildLongFloatMap(int i10, c builderAction) {
        s.g(builderAction, "builderAction");
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(i10);
        builderAction.invoke(mutableLongFloatMap);
        return mutableLongFloatMap;
    }

    public static final LongFloatMap longFloatMapOf(long j10, float f) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        return mutableLongFloatMap;
    }

    public static final MutableLongFloatMap mutableLongFloatMapOf(long j10, float f) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        return mutableLongFloatMap;
    }

    public static final LongFloatMap longFloatMapOf(long j10, float f, long j11, float f8) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        mutableLongFloatMap.set(j11, f8);
        return mutableLongFloatMap;
    }

    public static final MutableLongFloatMap mutableLongFloatMapOf(long j10, float f, long j11, float f8) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        mutableLongFloatMap.set(j11, f8);
        return mutableLongFloatMap;
    }

    public static final LongFloatMap longFloatMapOf(long j10, float f, long j11, float f8, long j12, float f10) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        mutableLongFloatMap.set(j11, f8);
        mutableLongFloatMap.set(j12, f10);
        return mutableLongFloatMap;
    }

    public static final MutableLongFloatMap mutableLongFloatMapOf(long j10, float f, long j11, float f8, long j12, float f10) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        mutableLongFloatMap.set(j11, f8);
        mutableLongFloatMap.set(j12, f10);
        return mutableLongFloatMap;
    }

    public static final LongFloatMap longFloatMapOf(long j10, float f, long j11, float f8, long j12, float f10, long j13, float f11) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        mutableLongFloatMap.set(j11, f8);
        mutableLongFloatMap.set(j12, f10);
        mutableLongFloatMap.set(j13, f11);
        return mutableLongFloatMap;
    }

    public static final MutableLongFloatMap mutableLongFloatMapOf(long j10, float f, long j11, float f8, long j12, float f10, long j13, float f11) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        mutableLongFloatMap.set(j11, f8);
        mutableLongFloatMap.set(j12, f10);
        mutableLongFloatMap.set(j13, f11);
        return mutableLongFloatMap;
    }

    public static final LongFloatMap longFloatMapOf(long j10, float f, long j11, float f8, long j12, float f10, long j13, float f11, long j14, float f12) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        mutableLongFloatMap.set(j11, f8);
        mutableLongFloatMap.set(j12, f10);
        mutableLongFloatMap.set(j13, f11);
        mutableLongFloatMap.set(j14, f12);
        return mutableLongFloatMap;
    }

    public static final MutableLongFloatMap mutableLongFloatMapOf(long j10, float f, long j11, float f8, long j12, float f10, long j13, float f11, long j14, float f12) {
        MutableLongFloatMap mutableLongFloatMap = new MutableLongFloatMap(0, 1, null);
        mutableLongFloatMap.set(j10, f);
        mutableLongFloatMap.set(j11, f8);
        mutableLongFloatMap.set(j12, f10);
        mutableLongFloatMap.set(j13, f11);
        mutableLongFloatMap.set(j14, f12);
        return mutableLongFloatMap;
    }
}
