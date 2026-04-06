package androidx.savedstate.serialization.serializers;

import android.os.Parcelable;
import android.util.SparseArray;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateWriter;
import androidx.savedstate.serialization.SavedStateDecoder;
import androidx.savedstate.serialization.SavedStateEncoder;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import pa.b;
import pa.e;
import ra.p;
import sa.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SparseParcelableArraySerializer implements b {
    public static final SparseParcelableArraySerializer INSTANCE = new SparseParcelableArraySerializer();
    private static final p descriptor = e.d("android.util.SparseArray<android.os.Parcelable>", new p[0]);

    private SparseParcelableArraySerializer() {
    }

    @Override // pa.i, pa.a
    public p getDescriptor() {
        return descriptor;
    }

    @Override // pa.a
    public SparseArray<Parcelable> deserialize(sa.e decoder) {
        s.g(decoder, "decoder");
        if (!(decoder instanceof SavedStateDecoder)) {
            throw new IllegalArgumentException(BuiltInSerializerKt.decoderErrorMessage(INSTANCE.getDescriptor().h(), decoder).toString());
        }
        SavedStateDecoder savedStateDecoder = (SavedStateDecoder) decoder;
        return SavedStateReader.m7234getSparseParcelableArrayimpl(SavedStateReader.m7166constructorimpl(savedStateDecoder.getSavedState$savedstate()), savedStateDecoder.getKey$savedstate(), m0.a(Parcelable.class));
    }

    @Override // pa.i
    public void serialize(f encoder, SparseArray<Parcelable> value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        if (!(encoder instanceof SavedStateEncoder)) {
            throw new IllegalArgumentException(BuiltInSerializerKt.encoderErrorMessage(INSTANCE.getDescriptor().h(), encoder).toString());
        }
        SavedStateEncoder savedStateEncoder = (SavedStateEncoder) encoder;
        SavedStateWriter.m7284putSparseParcelableArrayimpl(SavedStateWriter.m7252constructorimpl(savedStateEncoder.getSavedState$savedstate()), savedStateEncoder.getKey$savedstate(), value);
    }
}
