package androidx.savedstate.serialization.serializers;

import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateWriter;
import androidx.savedstate.serialization.SavedStateDecoder;
import androidx.savedstate.serialization.SavedStateEncoder;
import java.io.Serializable;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import pa.b;
import pa.e;
import ra.p;
import sa.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class JavaSerializableSerializer<T extends Serializable> implements b {
    private final p descriptor = e.d("java.io.Serializable", new p[0]);

    @Override // pa.i, pa.a
    public final p getDescriptor() {
        return this.descriptor;
    }

    @Override // pa.a
    public final T deserialize(sa.e decoder) {
        s.g(decoder, "decoder");
        if (!(decoder instanceof SavedStateDecoder)) {
            throw new IllegalArgumentException(BuiltInSerializerKt.decoderErrorMessage(this.descriptor.h(), decoder).toString());
        }
        SavedStateDecoder savedStateDecoder = (SavedStateDecoder) decoder;
        T t2 = (T) SavedStateReader.m7204getJavaSerializableimpl(SavedStateReader.m7166constructorimpl(savedStateDecoder.getSavedState$savedstate()), savedStateDecoder.getKey$savedstate(), m0.a(Serializable.class));
        s.e(t2, "null cannot be cast to non-null type T of androidx.savedstate.serialization.serializers.JavaSerializableSerializer");
        return t2;
    }

    @Override // pa.i
    public final void serialize(f encoder, T value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        if (!(encoder instanceof SavedStateEncoder)) {
            throw new IllegalArgumentException(BuiltInSerializerKt.encoderErrorMessage(this.descriptor.h(), encoder).toString());
        }
        SavedStateEncoder savedStateEncoder = (SavedStateEncoder) encoder;
        SavedStateWriter.m7272putJavaSerializableimpl(SavedStateWriter.m7252constructorimpl(savedStateEncoder.getSavedState$savedstate()), savedStateEncoder.getKey$savedstate(), value);
    }
}
