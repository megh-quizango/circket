package androidx.savedstate.serialization;

import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.savedstate.serialization.serializers.CharSequenceArraySerializer;
import androidx.savedstate.serialization.serializers.CharSequenceListSerializer;
import androidx.savedstate.serialization.serializers.CharSequenceSerializer;
import androidx.savedstate.serialization.serializers.DefaultJavaSerializableSerializer;
import androidx.savedstate.serialization.serializers.DefaultParcelableSerializer;
import androidx.savedstate.serialization.serializers.IBinderSerializer;
import androidx.savedstate.serialization.serializers.ParcelableArraySerializer;
import androidx.savedstate.serialization.serializers.ParcelableListSerializer;
import androidx.savedstate.serialization.serializers.SparseParcelableArraySerializer;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.s;
import pa.i;
import ra.p;
import sa.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateEncoder_androidKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean encodeFormatSpecificTypesOnPlatform(SavedStateEncoder savedStateEncoder, i strategy, T t2) {
        s.g(savedStateEncoder, "<this>");
        s.g(strategy, "strategy");
        p descriptor = strategy.getDescriptor();
        if (s.b(descriptor, SavedStateCodecUtils_androidKt.getPolymorphicCharSequenceDescriptor())) {
            CharSequenceSerializer charSequenceSerializer = CharSequenceSerializer.INSTANCE;
            s.e(t2, "null cannot be cast to non-null type kotlin.CharSequence");
            charSequenceSerializer.serialize((f) savedStateEncoder, (CharSequence) t2);
            return true;
        }
        if (s.b(descriptor, SavedStateCodecUtils_androidKt.getPolymorphicParcelableDescriptor())) {
            DefaultParcelableSerializer defaultParcelableSerializer = DefaultParcelableSerializer.INSTANCE;
            s.e(t2, "null cannot be cast to non-null type android.os.Parcelable");
            defaultParcelableSerializer.serialize((f) savedStateEncoder, (Parcelable) t2);
            return true;
        }
        if (s.b(descriptor, SavedStateCodecUtils_androidKt.getPolymorphicJavaSerializableDescriptor())) {
            DefaultJavaSerializableSerializer defaultJavaSerializableSerializer = DefaultJavaSerializableSerializer.INSTANCE;
            s.e(t2, "null cannot be cast to non-null type java.io.Serializable");
            defaultJavaSerializableSerializer.serialize((f) savedStateEncoder, (Serializable) t2);
            return true;
        }
        if (s.b(descriptor, SavedStateCodecUtils_androidKt.getPolymorphicIBinderDescriptor())) {
            IBinderSerializer iBinderSerializer = IBinderSerializer.INSTANCE;
            s.e(t2, "null cannot be cast to non-null type android.os.IBinder");
            iBinderSerializer.serialize((f) savedStateEncoder, (IBinder) t2);
            return true;
        }
        if (s.b(descriptor, SavedStateCodecUtils_androidKt.getCharSequenceArrayDescriptor()) || s.b(descriptor, SavedStateCodecUtils_androidKt.getPolymorphicCharSequenceArrayDescriptor())) {
            CharSequenceArraySerializer charSequenceArraySerializer = CharSequenceArraySerializer.INSTANCE;
            s.e(t2, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
            charSequenceArraySerializer.serialize((f) savedStateEncoder, (CharSequence[]) t2);
            return true;
        }
        if (s.b(descriptor, SavedStateCodecUtils_androidKt.getCharSequenceListDescriptor()) || s.b(descriptor, SavedStateCodecUtils_androidKt.getPolymorphicCharSequenceListDescriptor())) {
            CharSequenceListSerializer charSequenceListSerializer = CharSequenceListSerializer.INSTANCE;
            s.e(t2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.CharSequence>");
            charSequenceListSerializer.serialize((f) savedStateEncoder, (List<? extends CharSequence>) t2);
            return true;
        }
        if (s.b(descriptor, SavedStateCodecUtils_androidKt.getParcelableArrayDescriptor()) || s.b(descriptor, SavedStateCodecUtils_androidKt.getPolymorphicParcelableArrayDescriptor())) {
            ParcelableArraySerializer parcelableArraySerializer = ParcelableArraySerializer.INSTANCE;
            s.e(t2, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
            parcelableArraySerializer.serialize((f) savedStateEncoder, (Parcelable[]) t2);
            return true;
        }
        if (s.b(descriptor, SavedStateCodecUtils_androidKt.getParcelableListDescriptor()) || s.b(descriptor, SavedStateCodecUtils_androidKt.getPolymorphicParcelableListDescriptor())) {
            ParcelableListSerializer parcelableListSerializer = ParcelableListSerializer.INSTANCE;
            s.e(t2, "null cannot be cast to non-null type kotlin.collections.List<android.os.Parcelable>");
            parcelableListSerializer.serialize((f) savedStateEncoder, (List<? extends Parcelable>) t2);
            return true;
        }
        if (!s.b(descriptor, SavedStateCodecUtils_androidKt.getSparseParcelableArrayDescriptor()) && !s.b(descriptor, SavedStateCodecUtils_androidKt.getPolymorphicSparseParcelableArrayDescriptor()) && !s.b(descriptor, SavedStateCodecUtils_androidKt.getNullablePolymorphicSparseParcelableArrayDescriptor())) {
            return false;
        }
        SparseParcelableArraySerializer sparseParcelableArraySerializer = SparseParcelableArraySerializer.INSTANCE;
        s.e(t2, "null cannot be cast to non-null type android.util.SparseArray<android.os.Parcelable>");
        sparseParcelableArraySerializer.serialize((f) savedStateEncoder, (SparseArray<Parcelable>) t2);
        return true;
    }
}
