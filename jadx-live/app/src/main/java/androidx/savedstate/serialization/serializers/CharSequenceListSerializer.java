package androidx.savedstate.serialization.serializers;

import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateWriter;
import androidx.savedstate.serialization.SavedStateDecoder;
import androidx.savedstate.serialization.SavedStateEncoder;
import java.util.List;
import kotlin.jvm.internal.s;
import pa.b;
import pa.e;
import ra.p;
import sa.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class CharSequenceListSerializer implements b {
    public static final CharSequenceListSerializer INSTANCE = new CharSequenceListSerializer();
    private static final p descriptor = e.d("kotlin.collections.List<kotlin.CharSequence>", new p[0]);

    private CharSequenceListSerializer() {
    }

    @Override // pa.i, pa.a
    public p getDescriptor() {
        return descriptor;
    }

    @Override // pa.a
    public List<CharSequence> deserialize(sa.e decoder) {
        s.g(decoder, "decoder");
        if (!(decoder instanceof SavedStateDecoder)) {
            throw new IllegalArgumentException(BuiltInSerializerKt.decoderErrorMessage(INSTANCE.getDescriptor().h(), decoder).toString());
        }
        SavedStateDecoder savedStateDecoder = (SavedStateDecoder) decoder;
        return SavedStateReader.m7186getCharSequenceListimpl(SavedStateReader.m7166constructorimpl(savedStateDecoder.getSavedState$savedstate()), savedStateDecoder.getKey$savedstate());
    }

    @Override // pa.i
    public void serialize(f encoder, List<? extends CharSequence> value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        if (!(encoder instanceof SavedStateEncoder)) {
            throw new IllegalArgumentException(BuiltInSerializerKt.encoderErrorMessage(INSTANCE.getDescriptor().h(), encoder).toString());
        }
        SavedStateEncoder savedStateEncoder = (SavedStateEncoder) encoder;
        SavedStateWriter.m7264putCharSequenceListimpl(SavedStateWriter.m7252constructorimpl(savedStateEncoder.getSavedState$savedstate()), savedStateEncoder.getKey$savedstate(), value);
    }
}
