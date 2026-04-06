package androidx.savedstate.compose.serialization.serializers;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import e9.m0;
import java.util.List;
import kotlin.jvm.internal.s;
import pa.b;
import qa.a;
import ra.p;
import sa.f;
import ta.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SnapshotStateListSerializer<T> implements b {
    private final b base;
    private final p descriptor;
    private final b elementSerializer;

    public SnapshotStateListSerializer(b elementSerializer) {
        s.g(elementSerializer, "elementSerializer");
        this.elementSerializer = elementSerializer;
        e eVarB = a.b(elementSerializer);
        this.base = eVarB;
        this.descriptor = pa.e.b("androidx.compose.runtime.SnapshotStateList", eVarB.b);
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }

    @Override // pa.i, pa.a
    public p getDescriptor() {
        return this.descriptor;
    }

    @Override // pa.a
    public SnapshotStateList<T> deserialize(sa.e decoder) {
        s.g(decoder, "decoder");
        List list = (List) decoder.decodeSerializableValue(this.base);
        SnapshotStateList<T> snapshotStateList = new SnapshotStateList<>();
        snapshotStateList.addAll(m0.S(list));
        return snapshotStateList;
    }

    @Override // pa.i
    public void serialize(f encoder, SnapshotStateList<T> value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        encoder.encodeSerializableValue(this.base, value);
    }
}
