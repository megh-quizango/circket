package androidx.savedstate.compose.serialization.serializers;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.Map;
import kotlin.jvm.internal.s;
import pa.b;
import pa.e;
import ra.p;
import sa.f;
import ta.g0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SnapshotStateMapSerializer<K, V> implements b {
    private final b base;
    private final p descriptor;

    public SnapshotStateMapSerializer(b keySerializer, b valueSerializer) {
        s.g(keySerializer, "keySerializer");
        s.g(valueSerializer, "valueSerializer");
        g0 g0Var = new g0(keySerializer, valueSerializer);
        this.base = g0Var;
        this.descriptor = e.b("androidx.compose.runtime.SnapshotStateMap", g0Var.c);
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }

    @Override // pa.i, pa.a
    public p getDescriptor() {
        return this.descriptor;
    }

    @Override // pa.a
    public SnapshotStateMap<K, V> deserialize(sa.e decoder) {
        s.g(decoder, "decoder");
        Map<? extends K, ? extends V> map = (Map) decoder.decodeSerializableValue(this.base);
        SnapshotStateMap<K, V> snapshotStateMap = new SnapshotStateMap<>();
        snapshotStateMap.putAll(map);
        return snapshotStateMap;
    }

    @Override // pa.i
    public void serialize(f encoder, SnapshotStateMap<K, V> value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        encoder.encodeSerializableValue(this.base, value);
    }
}
