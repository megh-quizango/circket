package androidx.savedstate.serialization.serializers;

import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import sa.e;
import sa.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInSerializerKt {
    public static final String decoderErrorMessage(String serialName, e decoder) {
        s.g(serialName, "serialName");
        s.g(decoder, "decoder");
        return "Cannot deserialize " + serialName + " with '" + m0.a(decoder.getClass()).c() + "'. This serializer can only be used with SavedStateDecoder. Use 'decodeFromSavedState' instead.";
    }

    public static final String encoderErrorMessage(String serialName, f encoder) {
        s.g(serialName, "serialName");
        s.g(encoder, "encoder");
        return "Cannot serialize " + serialName + " with '" + m0.a(encoder.getClass()).c() + "'. This serializer can only be used with SavedStateEncoder. Use 'encodeToSavedState' instead.";
    }
}
