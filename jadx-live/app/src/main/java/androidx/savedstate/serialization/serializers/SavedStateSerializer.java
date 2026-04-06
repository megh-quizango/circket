package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateWriter;
import androidx.savedstate.serialization.SavedStateDecoder;
import androidx.savedstate.serialization.SavedStateEncoder;
import kotlin.jvm.internal.s;
import pa.b;
import pa.e;
import ra.p;
import sa.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateSerializer implements b {
    public static final SavedStateSerializer INSTANCE = new SavedStateSerializer();
    private static final p descriptor = e.d("androidx.savedstate.SavedState", new p[0]);

    private SavedStateSerializer() {
    }

    @Override // pa.i, pa.a
    public p getDescriptor() {
        return descriptor;
    }

    @Override // pa.a
    public Bundle deserialize(sa.e decoder) {
        s.g(decoder, "decoder");
        if (!(decoder instanceof SavedStateDecoder)) {
            throw new IllegalArgumentException(BuiltInSerializerKt.decoderErrorMessage(INSTANCE.getDescriptor().h(), decoder).toString());
        }
        SavedStateDecoder savedStateDecoder = (SavedStateDecoder) decoder;
        return s.b(savedStateDecoder.getKey$savedstate(), "") ? savedStateDecoder.getSavedState$savedstate() : SavedStateReader.m7223getSavedStateimpl(SavedStateReader.m7166constructorimpl(savedStateDecoder.getSavedState$savedstate()), savedStateDecoder.getKey$savedstate());
    }

    @Override // pa.i
    public void serialize(f encoder, Bundle value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        if (!(encoder instanceof SavedStateEncoder)) {
            throw new IllegalArgumentException(BuiltInSerializerKt.encoderErrorMessage(INSTANCE.getDescriptor().h(), encoder).toString());
        }
        SavedStateEncoder savedStateEncoder = (SavedStateEncoder) encoder;
        if (s.b(savedStateEncoder.getKey$savedstate(), "")) {
            SavedStateWriter.m7256putAllimpl(SavedStateWriter.m7252constructorimpl(savedStateEncoder.getSavedState$savedstate()), value);
        } else {
            SavedStateWriter.m7279putSavedStateimpl(SavedStateWriter.m7252constructorimpl(savedStateEncoder.getSavedState$savedstate()), savedStateEncoder.getKey$savedstate(), value);
        }
    }
}
