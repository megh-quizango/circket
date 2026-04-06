package androidx.savedstate;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateWriter {
    private final Bundle source;

    private /* synthetic */ SavedStateWriter(Bundle bundle) {
        this.source = bundle;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ SavedStateWriter m7250boximpl(Bundle bundle) {
        return new SavedStateWriter(bundle);
    }

    /* JADX INFO: renamed from: clear-impl, reason: not valid java name */
    public static final void m7251clearimpl(Bundle bundle) {
        bundle.clear();
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Bundle m7252constructorimpl(Bundle source) {
        s.g(source, "source");
        return source;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m7253equalsimpl(Bundle bundle, Object obj) {
        return (obj instanceof SavedStateWriter) && s.b(bundle, ((SavedStateWriter) obj).m7290unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m7254equalsimpl0(Bundle bundle, Bundle bundle2) {
        return s.b(bundle, bundle2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m7255hashCodeimpl(Bundle bundle) {
        return bundle.hashCode();
    }

    /* JADX INFO: renamed from: putAll-impl, reason: not valid java name */
    public static final void m7256putAllimpl(Bundle bundle, Bundle from) {
        s.g(from, "from");
        bundle.putAll(from);
    }

    /* JADX INFO: renamed from: putBinder-impl, reason: not valid java name */
    public static final void m7257putBinderimpl(Bundle bundle, String key, IBinder value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putBinder(key, value);
    }

    /* JADX INFO: renamed from: putBoolean-impl, reason: not valid java name */
    public static final void m7258putBooleanimpl(Bundle bundle, String key, boolean z10) {
        s.g(key, "key");
        bundle.putBoolean(key, z10);
    }

    /* JADX INFO: renamed from: putBooleanArray-impl, reason: not valid java name */
    public static final void m7259putBooleanArrayimpl(Bundle bundle, String key, boolean[] value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putBooleanArray(key, value);
    }

    /* JADX INFO: renamed from: putChar-impl, reason: not valid java name */
    public static final void m7260putCharimpl(Bundle bundle, String key, char c) {
        s.g(key, "key");
        bundle.putChar(key, c);
    }

    /* JADX INFO: renamed from: putCharArray-impl, reason: not valid java name */
    public static final void m7261putCharArrayimpl(Bundle bundle, String key, char[] value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putCharArray(key, value);
    }

    /* JADX INFO: renamed from: putCharSequence-impl, reason: not valid java name */
    public static final void m7262putCharSequenceimpl(Bundle bundle, String key, CharSequence value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putCharSequence(key, value);
    }

    /* JADX INFO: renamed from: putCharSequenceArray-impl, reason: not valid java name */
    public static final void m7263putCharSequenceArrayimpl(Bundle bundle, String key, CharSequence[] value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putCharSequenceArray(key, value);
    }

    /* JADX INFO: renamed from: putCharSequenceList-impl, reason: not valid java name */
    public static final void m7264putCharSequenceListimpl(Bundle bundle, String key, List<? extends CharSequence> value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putCharSequenceArrayList(key, SavedStateWriterKt.toArrayListUnsafe(value));
    }

    /* JADX INFO: renamed from: putDouble-impl, reason: not valid java name */
    public static final void m7265putDoubleimpl(Bundle bundle, String key, double d) {
        s.g(key, "key");
        bundle.putDouble(key, d);
    }

    /* JADX INFO: renamed from: putDoubleArray-impl, reason: not valid java name */
    public static final void m7266putDoubleArrayimpl(Bundle bundle, String key, double[] value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putDoubleArray(key, value);
    }

    /* JADX INFO: renamed from: putFloat-impl, reason: not valid java name */
    public static final void m7267putFloatimpl(Bundle bundle, String key, float f) {
        s.g(key, "key");
        bundle.putFloat(key, f);
    }

    /* JADX INFO: renamed from: putFloatArray-impl, reason: not valid java name */
    public static final void m7268putFloatArrayimpl(Bundle bundle, String key, float[] value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putFloatArray(key, value);
    }

    /* JADX INFO: renamed from: putInt-impl, reason: not valid java name */
    public static final void m7269putIntimpl(Bundle bundle, String key, int i10) {
        s.g(key, "key");
        bundle.putInt(key, i10);
    }

    /* JADX INFO: renamed from: putIntArray-impl, reason: not valid java name */
    public static final void m7270putIntArrayimpl(Bundle bundle, String key, int[] value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putIntArray(key, value);
    }

    /* JADX INFO: renamed from: putIntList-impl, reason: not valid java name */
    public static final void m7271putIntListimpl(Bundle bundle, String key, List<Integer> value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putIntegerArrayList(key, SavedStateWriterKt.toArrayListUnsafe(value));
    }

    /* JADX INFO: renamed from: putJavaSerializable-impl, reason: not valid java name */
    public static final <T extends Serializable> void m7272putJavaSerializableimpl(Bundle bundle, String key, T value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putSerializable(key, value);
    }

    /* JADX INFO: renamed from: putLong-impl, reason: not valid java name */
    public static final void m7273putLongimpl(Bundle bundle, String key, long j10) {
        s.g(key, "key");
        bundle.putLong(key, j10);
    }

    /* JADX INFO: renamed from: putLongArray-impl, reason: not valid java name */
    public static final void m7274putLongArrayimpl(Bundle bundle, String key, long[] value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putLongArray(key, value);
    }

    /* JADX INFO: renamed from: putNull-impl, reason: not valid java name */
    public static final void m7275putNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        bundle.putString(key, null);
    }

    /* JADX INFO: renamed from: putParcelable-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m7276putParcelableimpl(Bundle bundle, String key, T value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putParcelable(key, value);
    }

    /* JADX INFO: renamed from: putParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m7277putParcelableArrayimpl(Bundle bundle, String key, T[] value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putParcelableArray(key, value);
    }

    /* JADX INFO: renamed from: putParcelableList-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m7278putParcelableListimpl(Bundle bundle, String key, List<? extends T> value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putParcelableArrayList(key, SavedStateWriterKt.toArrayListUnsafe(value));
    }

    /* JADX INFO: renamed from: putSavedState-impl, reason: not valid java name */
    public static final void m7279putSavedStateimpl(Bundle bundle, String key, Bundle value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putBundle(key, value);
    }

    /* JADX INFO: renamed from: putSavedStateArray-impl, reason: not valid java name */
    public static final void m7280putSavedStateArrayimpl(Bundle bundle, String key, Bundle[] value) {
        s.g(key, "key");
        s.g(value, "value");
        m7277putParcelableArrayimpl(bundle, key, value);
    }

    /* JADX INFO: renamed from: putSavedStateList-impl, reason: not valid java name */
    public static final void m7281putSavedStateListimpl(Bundle bundle, String key, List<Bundle> value) {
        s.g(key, "key");
        s.g(value, "value");
        m7278putParcelableListimpl(bundle, key, value);
    }

    /* JADX INFO: renamed from: putSize-impl, reason: not valid java name */
    public static final void m7282putSizeimpl(Bundle bundle, String key, Size value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putSize(key, value);
    }

    /* JADX INFO: renamed from: putSizeF-impl, reason: not valid java name */
    public static final void m7283putSizeFimpl(Bundle bundle, String key, SizeF value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putSizeF(key, value);
    }

    /* JADX INFO: renamed from: putSparseParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m7284putSparseParcelableArrayimpl(Bundle bundle, String key, SparseArray<T> value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putSparseParcelableArray(key, value);
    }

    /* JADX INFO: renamed from: putString-impl, reason: not valid java name */
    public static final void m7285putStringimpl(Bundle bundle, String key, String value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putString(key, value);
    }

    /* JADX INFO: renamed from: putStringArray-impl, reason: not valid java name */
    public static final void m7286putStringArrayimpl(Bundle bundle, String key, String[] value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putStringArray(key, value);
    }

    /* JADX INFO: renamed from: putStringList-impl, reason: not valid java name */
    public static final void m7287putStringListimpl(Bundle bundle, String key, List<String> value) {
        s.g(key, "key");
        s.g(value, "value");
        bundle.putStringArrayList(key, SavedStateWriterKt.toArrayListUnsafe(value));
    }

    /* JADX INFO: renamed from: remove-impl, reason: not valid java name */
    public static final void m7288removeimpl(Bundle bundle, String key) {
        s.g(key, "key");
        bundle.remove(key);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m7289toStringimpl(Bundle bundle) {
        return "SavedStateWriter(source=" + bundle + ')';
    }

    public boolean equals(Object obj) {
        return m7253equalsimpl(this.source, obj);
    }

    public int hashCode() {
        return m7255hashCodeimpl(this.source);
    }

    public String toString() {
        return m7289toStringimpl(this.source);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Bundle m7290unboximpl() {
        return this.source;
    }
}
