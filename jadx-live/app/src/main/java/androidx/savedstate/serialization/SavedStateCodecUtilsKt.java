package androidx.savedstate.serialization;

import kotlin.jvm.internal.m0;
import qa.a;
import ra.p;
import ta.d0;
import ta.e0;
import ta.g;
import ta.i1;
import ta.j0;
import ta.n;
import ta.s;
import ta.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateCodecUtilsKt {
    private static final p booleanArrayDescriptor;
    private static final p charArrayDescriptor;
    private static final p doubleArrayDescriptor;
    private static final p floatArrayDescriptor;
    private static final p intArrayDescriptor;
    private static final p intListDescriptor = a.b(e0.f3671a).b;
    private static final p longArrayDescriptor;
    private static final p stringArrayDescriptor;
    private static final p stringListDescriptor;

    static {
        i1 i1Var = i1.f3679a;
        stringListDescriptor = a.b(i1Var).b;
        booleanArrayDescriptor = g.c.b;
        charArrayDescriptor = n.c.b;
        doubleArrayDescriptor = s.c.b;
        floatArrayDescriptor = x.c.b;
        intArrayDescriptor = d0.c.b;
        longArrayDescriptor = j0.c.b;
        stringArrayDescriptor = a.a(m0.a(String.class), i1Var).c;
    }

    public static final p getBooleanArrayDescriptor() {
        return booleanArrayDescriptor;
    }

    public static final p getCharArrayDescriptor() {
        return charArrayDescriptor;
    }

    public static final p getDoubleArrayDescriptor() {
        return doubleArrayDescriptor;
    }

    public static final p getFloatArrayDescriptor() {
        return floatArrayDescriptor;
    }

    public static final p getIntArrayDescriptor() {
        return intArrayDescriptor;
    }

    public static final p getIntListDescriptor() {
        return intListDescriptor;
    }

    public static final p getLongArrayDescriptor() {
        return longArrayDescriptor;
    }

    public static final p getStringArrayDescriptor() {
        return stringArrayDescriptor;
    }

    public static /* synthetic */ void getStringArrayDescriptor$annotations() {
    }

    public static final p getStringListDescriptor() {
        return stringListDescriptor;
    }
}
