package androidx.savedstate.serialization;

import android.os.IBinder;
import android.os.Parcelable;
import androidx.savedstate.serialization.serializers.CharSequenceSerializer;
import androidx.savedstate.serialization.serializers.DefaultParcelableSerializer;
import androidx.savedstate.serialization.serializers.SparseArraySerializer;
import java.io.Serializable;
import kotlin.jvm.internal.m0;
import pa.d;
import qa.a;
import ra.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateCodecUtils_androidKt {
    private static final p charSequenceArrayDescriptor;
    private static final p charSequenceListDescriptor;
    private static final p nullablePolymorphicSparseParcelableArrayDescriptor;
    private static final p parcelableArrayDescriptor;
    private static final p parcelableListDescriptor;
    private static final p polymorphicCharSequenceArrayDescriptor;
    private static final p polymorphicCharSequenceListDescriptor;
    private static final p polymorphicParcelableArrayDescriptor;
    private static final p polymorphicParcelableListDescriptor;
    private static final p polymorphicSparseParcelableArrayDescriptor;
    private static final p sparseParcelableArrayDescriptor;
    private static final p polymorphicCharSequenceDescriptor = new d(m0.a(CharSequence.class)).getDescriptor();
    private static final p polymorphicParcelableDescriptor = new d(m0.a(Parcelable.class)).getDescriptor();
    private static final p polymorphicJavaSerializableDescriptor = new d(m0.a(Serializable.class)).getDescriptor();
    private static final p polymorphicIBinderDescriptor = new d(m0.a(IBinder.class)).getDescriptor();

    static {
        DefaultParcelableSerializer defaultParcelableSerializer = DefaultParcelableSerializer.INSTANCE;
        parcelableArrayDescriptor = a.a(m0.a(Parcelable.class), defaultParcelableSerializer).c;
        polymorphicParcelableArrayDescriptor = a.a(m0.a(Parcelable.class), new d(m0.a(Parcelable.class))).c;
        parcelableListDescriptor = a.b(defaultParcelableSerializer).b;
        polymorphicParcelableListDescriptor = a.b(new d(m0.a(Parcelable.class))).b;
        CharSequenceSerializer charSequenceSerializer = CharSequenceSerializer.INSTANCE;
        charSequenceArrayDescriptor = a.a(m0.a(CharSequence.class), charSequenceSerializer).c;
        polymorphicCharSequenceArrayDescriptor = a.a(m0.a(CharSequence.class), new d(m0.a(CharSequence.class))).c;
        charSequenceListDescriptor = a.b(charSequenceSerializer).b;
        polymorphicCharSequenceListDescriptor = a.b(new d(m0.a(CharSequence.class))).b;
        sparseParcelableArrayDescriptor = new SparseArraySerializer(defaultParcelableSerializer).getDescriptor();
        polymorphicSparseParcelableArrayDescriptor = new SparseArraySerializer(new d(m0.a(Parcelable.class))).getDescriptor();
        nullablePolymorphicSparseParcelableArrayDescriptor = new SparseArraySerializer(a.c(new d(m0.a(Parcelable.class)))).getDescriptor();
    }

    public static final p getCharSequenceArrayDescriptor() {
        return charSequenceArrayDescriptor;
    }

    public static /* synthetic */ void getCharSequenceArrayDescriptor$annotations() {
    }

    public static final p getCharSequenceListDescriptor() {
        return charSequenceListDescriptor;
    }

    public static final p getNullablePolymorphicSparseParcelableArrayDescriptor() {
        return nullablePolymorphicSparseParcelableArrayDescriptor;
    }

    public static final p getParcelableArrayDescriptor() {
        return parcelableArrayDescriptor;
    }

    public static /* synthetic */ void getParcelableArrayDescriptor$annotations() {
    }

    public static final p getParcelableListDescriptor() {
        return parcelableListDescriptor;
    }

    public static final p getPolymorphicCharSequenceArrayDescriptor() {
        return polymorphicCharSequenceArrayDescriptor;
    }

    public static /* synthetic */ void getPolymorphicCharSequenceArrayDescriptor$annotations() {
    }

    public static final p getPolymorphicCharSequenceDescriptor() {
        return polymorphicCharSequenceDescriptor;
    }

    public static final p getPolymorphicCharSequenceListDescriptor() {
        return polymorphicCharSequenceListDescriptor;
    }

    public static final p getPolymorphicIBinderDescriptor() {
        return polymorphicIBinderDescriptor;
    }

    public static final p getPolymorphicJavaSerializableDescriptor() {
        return polymorphicJavaSerializableDescriptor;
    }

    public static final p getPolymorphicParcelableArrayDescriptor() {
        return polymorphicParcelableArrayDescriptor;
    }

    public static /* synthetic */ void getPolymorphicParcelableArrayDescriptor$annotations() {
    }

    public static final p getPolymorphicParcelableDescriptor() {
        return polymorphicParcelableDescriptor;
    }

    public static final p getPolymorphicParcelableListDescriptor() {
        return polymorphicParcelableListDescriptor;
    }

    public static final p getPolymorphicSparseParcelableArrayDescriptor() {
        return polymorphicSparseParcelableArrayDescriptor;
    }

    public static final p getSparseParcelableArrayDescriptor() {
        return sparseParcelableArrayDescriptor;
    }
}
