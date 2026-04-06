package androidx.savedstate.serialization.serializers;

import ha.n1;
import ha.o1;
import ha.v0;
import kotlin.jvm.internal.s;
import pa.b;
import pa.e;
import ra.o;
import ra.p;
import ra.u;
import sa.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MutableStateFlowSerializer<T> implements b {
    private final p descriptor;
    private final b valueSerializer;

    public MutableStateFlowSerializer(b valueSerializer) {
        s.g(valueSerializer, "valueSerializer");
        this.valueSerializer = valueSerializer;
        u kind = valueSerializer.getDescriptor().getKind();
        this.descriptor = kind instanceof o ? e.a("kotlinx.coroutines.flow.MutableStateFlow", (o) kind) : e.b("kotlinx.coroutines.flow.MutableStateFlow", valueSerializer.getDescriptor());
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }

    @Override // pa.i, pa.a
    public p getDescriptor() {
        return this.descriptor;
    }

    @Override // pa.a
    public v0 deserialize(sa.e decoder) {
        s.g(decoder, "decoder");
        return o1.a(decoder.decodeSerializableValue(this.valueSerializer));
    }

    @Override // pa.i
    public void serialize(f encoder, v0 value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        encoder.encodeSerializableValue(this.valueSerializer, ((n1) value).getValue());
    }
}
