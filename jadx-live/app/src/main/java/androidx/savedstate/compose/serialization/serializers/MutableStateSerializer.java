package androidx.savedstate.compose.serialization.serializers;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.jvm.internal.s;
import pa.b;
import pa.e;
import ra.o;
import ra.p;
import ra.u;
import sa.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MutableStateSerializer<T> implements b {
    private final p descriptor;
    private final b valueSerializer;

    public MutableStateSerializer(b valueSerializer) {
        s.g(valueSerializer, "valueSerializer");
        this.valueSerializer = valueSerializer;
        u kind = valueSerializer.getDescriptor().getKind();
        this.descriptor = kind instanceof o ? e.a("androidx.compose.runtime.MutableState", (o) kind) : e.b("androidx.compose.runtime.MutableState", valueSerializer.getDescriptor());
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }

    @Override // pa.i, pa.a
    public p getDescriptor() {
        return this.descriptor;
    }

    @Override // pa.a
    public MutableState<T> deserialize(sa.e decoder) {
        s.g(decoder, "decoder");
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(decoder.decodeSerializableValue(this.valueSerializer), null, 2, null);
    }

    @Override // pa.i
    public void serialize(f encoder, MutableState<T> value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        encoder.encodeSerializableValue(this.valueSerializer, value.getValue());
    }
}
