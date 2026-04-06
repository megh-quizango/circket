package androidx.savedstate;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.compose.ui.graphics.vector.a;
import androidx.core.os.BundleCompat;
import f9.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import pa.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateReader {
    private final Bundle source;

    private /* synthetic */ SavedStateReader(Bundle bundle) {
        this.source = bundle;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ SavedStateReader m7165boximpl(Bundle bundle) {
        return new SavedStateReader(bundle);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Bundle m7166constructorimpl(Bundle source) {
        s.g(source, "source");
        return source;
    }

    /* JADX INFO: renamed from: contains-impl, reason: not valid java name */
    public static final boolean m7167containsimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.containsKey(key);
    }

    /* JADX INFO: renamed from: contentDeepEquals-impl, reason: not valid java name */
    public static final boolean m7168contentDeepEqualsimpl(Bundle bundle, Bundle other) {
        s.g(other, "other");
        return SavedStateReaderKt__SavedStateReader_androidKt.contentDeepEquals$SavedStateReaderKt__SavedStateReader_androidKt(bundle, other);
    }

    /* JADX INFO: renamed from: contentDeepHashCode-impl, reason: not valid java name */
    public static final int m7169contentDeepHashCodeimpl(Bundle bundle) {
        return SavedStateReaderKt__SavedStateReader_androidKt.contentDeepHashCode$SavedStateReaderKt__SavedStateReader_androidKt(bundle);
    }

    /* JADX INFO: renamed from: contentDeepToString-impl, reason: not valid java name */
    public static final String m7170contentDeepToStringimpl(Bundle bundle) {
        int size = bundle.size();
        if (size > 429496729) {
            size = 429496729;
        }
        StringBuilder sb = new StringBuilder((size * 5) + 2);
        SavedStateReaderKt__SavedStateReader_androidKt.contentDeepToString$SavedStateReaderKt__SavedStateReader_androidKt(bundle, sb, new ArrayList());
        String string = sb.toString();
        s.f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m7171equalsimpl(Bundle bundle, Object obj) {
        return (obj instanceof SavedStateReader) && s.b(bundle, ((SavedStateReader) obj).m7249unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m7172equalsimpl0(Bundle bundle, Bundle bundle2) {
        return s.b(bundle, bundle2);
    }

    /* JADX INFO: renamed from: getBinder-impl, reason: not valid java name */
    public static final IBinder m7173getBinderimpl(Bundle bundle, String key) {
        s.g(key, "key");
        IBinder binder = bundle.getBinder(key);
        if (binder != null) {
            return binder;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getBinderOrNull-impl, reason: not valid java name */
    public static final IBinder m7174getBinderOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getBinder(key);
    }

    /* JADX INFO: renamed from: getBoolean-impl, reason: not valid java name */
    public static final boolean m7175getBooleanimpl(Bundle bundle, String key) {
        s.g(key, "key");
        boolean z10 = bundle.getBoolean(key, false);
        if (z10 || !bundle.getBoolean(key, true)) {
            return z10;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getBooleanArray-impl, reason: not valid java name */
    public static final boolean[] m7176getBooleanArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        boolean[] booleanArray = bundle.getBooleanArray(key);
        if (booleanArray != null) {
            return booleanArray;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getBooleanArrayOrNull-impl, reason: not valid java name */
    public static final boolean[] m7177getBooleanArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getBooleanArray(key);
    }

    /* JADX INFO: renamed from: getBooleanOrNull-impl, reason: not valid java name */
    public static final Boolean m7178getBooleanOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        boolean z10 = bundle.getBoolean(key, false);
        if (z10 || !bundle.getBoolean(key, true)) {
            return Boolean.valueOf(z10);
        }
        return null;
    }

    /* JADX INFO: renamed from: getChar-impl, reason: not valid java name */
    public static final char m7179getCharimpl(Bundle bundle, String key) {
        s.g(key, "key");
        char c = bundle.getChar(key, (char) 0);
        if (c == 0 && bundle.getChar(key, (char) 65535) == 65535) {
            throw a.f(key);
        }
        return c;
    }

    /* JADX INFO: renamed from: getCharArray-impl, reason: not valid java name */
    public static final char[] m7180getCharArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        char[] charArray = bundle.getCharArray(key);
        if (charArray != null) {
            return charArray;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getCharArrayOrNull-impl, reason: not valid java name */
    public static final char[] m7181getCharArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getCharArray(key);
    }

    /* JADX INFO: renamed from: getCharOrNull-impl, reason: not valid java name */
    public static final Character m7182getCharOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        char c = bundle.getChar(key, (char) 0);
        if (c == 0 && bundle.getChar(key, (char) 65535) == 65535) {
            return null;
        }
        return Character.valueOf(c);
    }

    /* JADX INFO: renamed from: getCharSequence-impl, reason: not valid java name */
    public static final CharSequence m7183getCharSequenceimpl(Bundle bundle, String key) {
        s.g(key, "key");
        CharSequence charSequence = bundle.getCharSequence(key);
        if (charSequence != null) {
            return charSequence;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getCharSequenceArray-impl, reason: not valid java name */
    public static final CharSequence[] m7184getCharSequenceArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        CharSequence[] charSequenceArray = bundle.getCharSequenceArray(key);
        if (charSequenceArray != null) {
            return charSequenceArray;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getCharSequenceArrayOrNull-impl, reason: not valid java name */
    public static final CharSequence[] m7185getCharSequenceArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getCharSequenceArray(key);
    }

    /* JADX INFO: renamed from: getCharSequenceList-impl, reason: not valid java name */
    public static final List<CharSequence> m7186getCharSequenceListimpl(Bundle bundle, String key) {
        s.g(key, "key");
        ArrayList<CharSequence> charSequenceArrayList = bundle.getCharSequenceArrayList(key);
        if (charSequenceArrayList != null) {
            return charSequenceArrayList;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getCharSequenceListOrNull-impl, reason: not valid java name */
    public static final List<CharSequence> m7187getCharSequenceListOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getCharSequenceArrayList(key);
    }

    /* JADX INFO: renamed from: getCharSequenceOrNull-impl, reason: not valid java name */
    public static final CharSequence m7188getCharSequenceOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getCharSequence(key);
    }

    /* JADX INFO: renamed from: getDouble-impl, reason: not valid java name */
    public static final double m7189getDoubleimpl(Bundle bundle, String key) {
        s.g(key, "key");
        double d = bundle.getDouble(key, Double.MIN_VALUE);
        if (d == Double.MIN_VALUE && bundle.getDouble(key, Double.MAX_VALUE) == Double.MAX_VALUE) {
            throw a.f(key);
        }
        return d;
    }

    /* JADX INFO: renamed from: getDoubleArray-impl, reason: not valid java name */
    public static final double[] m7190getDoubleArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        double[] doubleArray = bundle.getDoubleArray(key);
        if (doubleArray != null) {
            return doubleArray;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getDoubleArrayOrNull-impl, reason: not valid java name */
    public static final double[] m7191getDoubleArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getDoubleArray(key);
    }

    /* JADX INFO: renamed from: getDoubleOrNull-impl, reason: not valid java name */
    public static final Double m7192getDoubleOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        double d = bundle.getDouble(key, Double.MIN_VALUE);
        if (d == Double.MIN_VALUE && bundle.getDouble(key, Double.MAX_VALUE) == Double.MAX_VALUE) {
            return null;
        }
        return Double.valueOf(d);
    }

    /* JADX INFO: renamed from: getFloat-impl, reason: not valid java name */
    public static final float m7193getFloatimpl(Bundle bundle, String key) {
        s.g(key, "key");
        float f = bundle.getFloat(key, Float.MIN_VALUE);
        if (f == Float.MIN_VALUE && bundle.getFloat(key, Float.MAX_VALUE) == Float.MAX_VALUE) {
            throw a.f(key);
        }
        return f;
    }

    /* JADX INFO: renamed from: getFloatArray-impl, reason: not valid java name */
    public static final float[] m7194getFloatArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        float[] floatArray = bundle.getFloatArray(key);
        if (floatArray != null) {
            return floatArray;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getFloatArrayOrNull-impl, reason: not valid java name */
    public static final float[] m7195getFloatArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getFloatArray(key);
    }

    /* JADX INFO: renamed from: getFloatOrNull-impl, reason: not valid java name */
    public static final Float m7196getFloatOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        float f = bundle.getFloat(key, Float.MIN_VALUE);
        if (f == Float.MIN_VALUE && bundle.getFloat(key, Float.MAX_VALUE) == Float.MAX_VALUE) {
            return null;
        }
        return Float.valueOf(f);
    }

    /* JADX INFO: renamed from: getInt-impl, reason: not valid java name */
    public static final int m7197getIntimpl(Bundle bundle, String key) {
        s.g(key, "key");
        int i10 = bundle.getInt(key, Integer.MIN_VALUE);
        if (i10 == Integer.MIN_VALUE && bundle.getInt(key, Integer.MAX_VALUE) == Integer.MAX_VALUE) {
            throw a.f(key);
        }
        return i10;
    }

    /* JADX INFO: renamed from: getIntArray-impl, reason: not valid java name */
    public static final int[] m7198getIntArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        int[] intArray = bundle.getIntArray(key);
        if (intArray != null) {
            return intArray;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getIntArrayOrNull-impl, reason: not valid java name */
    public static final int[] m7199getIntArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getIntArray(key);
    }

    /* JADX INFO: renamed from: getIntList-impl, reason: not valid java name */
    public static final List<Integer> m7200getIntListimpl(Bundle bundle, String key) {
        s.g(key, "key");
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(key);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getIntListOrNull-impl, reason: not valid java name */
    public static final List<Integer> m7201getIntListOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getIntegerArrayList(key);
    }

    /* JADX INFO: renamed from: getIntOrNull-impl, reason: not valid java name */
    public static final Integer m7202getIntOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        int i10 = bundle.getInt(key, Integer.MIN_VALUE);
        if (i10 == Integer.MIN_VALUE && bundle.getInt(key, Integer.MAX_VALUE) == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(i10);
    }

    /* JADX INFO: renamed from: getJavaSerializable-impl, reason: not valid java name */
    public static final <T extends Serializable> T m7203getJavaSerializableimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getJavaSerializableOrNull-impl, reason: not valid java name */
    public static final <T extends Serializable> T m7205getJavaSerializableOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getLong-impl, reason: not valid java name */
    public static final long m7207getLongimpl(Bundle bundle, String key) {
        s.g(key, "key");
        long j10 = bundle.getLong(key, Long.MIN_VALUE);
        if (j10 == Long.MIN_VALUE && bundle.getLong(key, Long.MAX_VALUE) == Long.MAX_VALUE) {
            throw a.f(key);
        }
        return j10;
    }

    /* JADX INFO: renamed from: getLongArray-impl, reason: not valid java name */
    public static final long[] m7208getLongArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        long[] longArray = bundle.getLongArray(key);
        if (longArray != null) {
            return longArray;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getLongArrayOrNull-impl, reason: not valid java name */
    public static final long[] m7209getLongArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getLongArray(key);
    }

    /* JADX INFO: renamed from: getLongOrNull-impl, reason: not valid java name */
    public static final Long m7210getLongOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        long j10 = bundle.getLong(key, Long.MIN_VALUE);
        if (j10 == Long.MIN_VALUE && bundle.getLong(key, Long.MAX_VALUE) == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(j10);
    }

    /* JADX INFO: renamed from: getParcelable-impl, reason: not valid java name */
    public static final <T extends Parcelable> T m7211getParcelableimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> T[] m7213getParcelableArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getParcelableArrayOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> T[] m7215getParcelableArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getParcelableList-impl, reason: not valid java name */
    public static final <T extends Parcelable> List<T> m7217getParcelableListimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getParcelableListOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> List<T> m7219getParcelableListOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getParcelableOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> T m7221getParcelableOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getSavedState-impl, reason: not valid java name */
    public static final Bundle m7223getSavedStateimpl(Bundle bundle, String key) {
        s.g(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getSavedStateArray-impl, reason: not valid java name */
    public static final Bundle[] m7224getSavedStateArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return (Bundle[]) m7214getParcelableArrayimpl(bundle, key, m0.a(Bundle.class));
    }

    /* JADX INFO: renamed from: getSavedStateArrayOrNull-impl, reason: not valid java name */
    public static final Bundle[] m7225getSavedStateArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return (Bundle[]) m7216getParcelableArrayOrNullimpl(bundle, key, m0.a(Bundle.class));
    }

    /* JADX INFO: renamed from: getSavedStateList-impl, reason: not valid java name */
    public static final List<Bundle> m7226getSavedStateListimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return m7218getParcelableListimpl(bundle, key, m0.a(Bundle.class));
    }

    /* JADX INFO: renamed from: getSavedStateListOrNull-impl, reason: not valid java name */
    public static final List<Bundle> m7227getSavedStateListOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return m7220getParcelableListOrNullimpl(bundle, key, m0.a(Bundle.class));
    }

    /* JADX INFO: renamed from: getSavedStateOrNull-impl, reason: not valid java name */
    public static final Bundle m7228getSavedStateOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getBundle(key);
    }

    /* JADX INFO: renamed from: getSize-impl, reason: not valid java name */
    public static final Size m7229getSizeimpl(Bundle bundle, String key) {
        s.g(key, "key");
        Size size = bundle.getSize(key);
        if (size != null) {
            return size;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getSizeF-impl, reason: not valid java name */
    public static final SizeF m7230getSizeFimpl(Bundle bundle, String key) {
        s.g(key, "key");
        SizeF sizeF = bundle.getSizeF(key);
        if (sizeF != null) {
            return sizeF;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getSizeFOrNull-impl, reason: not valid java name */
    public static final SizeF m7231getSizeFOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getSizeF(key);
    }

    /* JADX INFO: renamed from: getSizeOrNull-impl, reason: not valid java name */
    public static final Size m7232getSizeOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getSize(key);
    }

    /* JADX INFO: renamed from: getSparseParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> SparseArray<T> m7233getSparseParcelableArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getSparseParcelableArrayOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> SparseArray<T> m7235getSparseParcelableArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        s.n();
        throw null;
    }

    /* JADX INFO: renamed from: getString-impl, reason: not valid java name */
    public static final String m7237getStringimpl(Bundle bundle, String key) {
        s.g(key, "key");
        String string = bundle.getString(key);
        if (string != null) {
            return string;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getStringArray-impl, reason: not valid java name */
    public static final String[] m7238getStringArrayimpl(Bundle bundle, String key) {
        s.g(key, "key");
        String[] stringArray = bundle.getStringArray(key);
        if (stringArray != null) {
            return stringArray;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getStringArrayOrNull-impl, reason: not valid java name */
    public static final String[] m7239getStringArrayOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getStringArray(key);
    }

    /* JADX INFO: renamed from: getStringList-impl, reason: not valid java name */
    public static final List<String> m7240getStringListimpl(Bundle bundle, String key) {
        s.g(key, "key");
        ArrayList<String> stringArrayList = bundle.getStringArrayList(key);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getStringListOrNull-impl, reason: not valid java name */
    public static final List<String> m7241getStringListOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getStringArrayList(key);
    }

    /* JADX INFO: renamed from: getStringOrNull-impl, reason: not valid java name */
    public static final String m7242getStringOrNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return bundle.getString(key);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m7243hashCodeimpl(Bundle bundle) {
        return bundle.hashCode();
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static final boolean m7244isEmptyimpl(Bundle bundle) {
        return bundle.isEmpty();
    }

    /* JADX INFO: renamed from: isNull-impl, reason: not valid java name */
    public static final boolean m7245isNullimpl(Bundle bundle, String key) {
        s.g(key, "key");
        return m7167containsimpl(bundle, key) && bundle.get(key) == null;
    }

    /* JADX INFO: renamed from: size-impl, reason: not valid java name */
    public static final int m7246sizeimpl(Bundle bundle) {
        return bundle.size();
    }

    /* JADX INFO: renamed from: toMap-impl, reason: not valid java name */
    public static final Map<String, Object> m7247toMapimpl(Bundle bundle) {
        c cVar = new c(bundle.size());
        for (String str : bundle.keySet()) {
            s.d(str);
            cVar.put(str, bundle.get(str));
        }
        return cVar.b();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m7248toStringimpl(Bundle bundle) {
        return "SavedStateReader(source=" + bundle + ')';
    }

    public boolean equals(Object obj) {
        return m7171equalsimpl(this.source, obj);
    }

    public int hashCode() {
        return m7243hashCodeimpl(this.source);
    }

    public String toString() {
        return m7248toStringimpl(this.source);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Bundle m7249unboximpl() {
        return this.source;
    }

    /* JADX INFO: renamed from: getJavaSerializable-impl, reason: not valid java name */
    public static final <T extends Serializable> T m7204getJavaSerializableimpl(Bundle bundle, String key, z9.c serializableClass) {
        s.g(key, "key");
        s.g(serializableClass, "serializableClass");
        T t2 = (T) BundleCompat.getSerializable(bundle, key, e.C(serializableClass));
        if (t2 != null) {
            return t2;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getJavaSerializableOrNull-impl, reason: not valid java name */
    public static final <T extends Serializable> T m7206getJavaSerializableOrNullimpl(Bundle bundle, String key, z9.c serializableClass) {
        s.g(key, "key");
        s.g(serializableClass, "serializableClass");
        return (T) BundleCompat.getSerializable(bundle, key, e.C(serializableClass));
    }

    /* JADX INFO: renamed from: getParcelable-impl, reason: not valid java name */
    public static final <T extends Parcelable> T m7212getParcelableimpl(Bundle bundle, String key, z9.c parcelableClass) {
        s.g(key, "key");
        s.g(parcelableClass, "parcelableClass");
        T t2 = (T) BundleCompat.getParcelable(bundle, key, e.C(parcelableClass));
        if (t2 != null) {
            return t2;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> T[] m7214getParcelableArrayimpl(Bundle bundle, String key, z9.c parcelableClass) {
        s.g(key, "key");
        s.g(parcelableClass, "parcelableClass");
        T[] tArr = (T[]) m7216getParcelableArrayOrNullimpl(bundle, key, parcelableClass);
        if (tArr != null) {
            return tArr;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getParcelableArrayOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> T[] m7216getParcelableArrayOrNullimpl(Bundle bundle, String key, z9.c parcelableClass) {
        s.g(key, "key");
        s.g(parcelableClass, "parcelableClass");
        T[] tArr = (T[]) BundleCompat.getParcelableArray(bundle, key, e.C(parcelableClass));
        if (tArr != null) {
            return tArr;
        }
        return null;
    }

    /* JADX INFO: renamed from: getParcelableList-impl, reason: not valid java name */
    public static final <T extends Parcelable> List<T> m7218getParcelableListimpl(Bundle bundle, String key, z9.c parcelableClass) {
        s.g(key, "key");
        s.g(parcelableClass, "parcelableClass");
        ArrayList parcelableArrayList = BundleCompat.getParcelableArrayList(bundle, key, e.C(parcelableClass));
        if (parcelableArrayList != null) {
            return parcelableArrayList;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getParcelableListOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> List<T> m7220getParcelableListOrNullimpl(Bundle bundle, String key, z9.c parcelableClass) {
        s.g(key, "key");
        s.g(parcelableClass, "parcelableClass");
        return BundleCompat.getParcelableArrayList(bundle, key, e.C(parcelableClass));
    }

    /* JADX INFO: renamed from: getParcelableOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> T m7222getParcelableOrNullimpl(Bundle bundle, String key, z9.c parcelableClass) {
        s.g(key, "key");
        s.g(parcelableClass, "parcelableClass");
        return (T) BundleCompat.getParcelable(bundle, key, e.C(parcelableClass));
    }

    /* JADX INFO: renamed from: getSparseParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> SparseArray<T> m7234getSparseParcelableArrayimpl(Bundle bundle, String key, z9.c parcelableClass) {
        s.g(key, "key");
        s.g(parcelableClass, "parcelableClass");
        SparseArray<T> sparseArrayM7236getSparseParcelableArrayOrNullimpl = m7236getSparseParcelableArrayOrNullimpl(bundle, key, parcelableClass);
        if (sparseArrayM7236getSparseParcelableArrayOrNullimpl != null) {
            return sparseArrayM7236getSparseParcelableArrayOrNullimpl;
        }
        throw a.f(key);
    }

    /* JADX INFO: renamed from: getSparseParcelableArrayOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> SparseArray<T> m7236getSparseParcelableArrayOrNullimpl(Bundle bundle, String key, z9.c parcelableClass) {
        s.g(key, "key");
        s.g(parcelableClass, "parcelableClass");
        return BundleCompat.getSparseParcelableArray(bundle, key, e.C(parcelableClass));
    }
}
