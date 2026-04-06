package androidx.savedstate.serialization.serializers;

import android.util.SparseArray;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import d9.l;
import d9.m;
import d9.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import pa.b;
import pa.i;
import ra.p;
import sa.d;
import sa.f;
import ta.e;
import ta.e0;
import ta.e1;
import ta.u0;
import ta.w0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SparseArraySerializer<T> implements b {
    private final p descriptor;
    private final b surrogateSerializer;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class SparseArraySurrogate<T> {
        private static final p $cachedDescriptor;
        private final List<Integer> keys;
        private final List<T> values;
        public static final Companion Companion = new Companion(null);
        private static final l[] $childSerializers = {m.a(n.f1828j, new a()), null};

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class Companion {
            private Companion() {
            }

            public final <T> b serializer(b typeSerial0) {
                s.g(typeSerial0, "typeSerial0");
                return new SparseArraySerializer$SparseArraySurrogate$$serializer(typeSerial0);
            }

            public /* synthetic */ Companion(k kVar) {
                this();
            }
        }

        static {
            w0 w0Var = new w0("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", null, 2);
            w0Var.j(UserMetadata.KEYDATA_FILENAME, false);
            w0Var.j("values", false);
            $cachedDescriptor = w0Var;
        }

        public /* synthetic */ SparseArraySurrogate(int i10, List list, List list2, e1 e1Var) {
            if (3 != (i10 & 3)) {
                u0.e($cachedDescriptor, i10, 3);
                throw null;
            }
            this.keys = list;
            this.values = list2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ b _childSerializers$_anonymous_() {
            return new e(e0.f3671a);
        }

        public static final /* synthetic */ void write$Self$savedstate(SparseArraySurrogate sparseArraySurrogate, d dVar, p pVar, b bVar) {
            dVar.encodeSerializableElement(pVar, 0, (i) $childSerializers[0].getValue(), sparseArraySurrogate.keys);
            dVar.encodeSerializableElement(pVar, 1, new e(bVar), sparseArraySurrogate.values);
        }

        public final List<Integer> getKeys() {
            return this.keys;
        }

        public final List<T> getValues() {
            return this.values;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SparseArraySurrogate(List<Integer> keys, List<? extends T> values) {
            s.g(keys, "keys");
            s.g(values, "values");
            this.keys = keys;
            this.values = values;
        }
    }

    public SparseArraySerializer(b elementSerializer) {
        s.g(elementSerializer, "elementSerializer");
        b bVarSerializer = SparseArraySurrogate.Companion.serializer(elementSerializer);
        this.surrogateSerializer = bVarSerializer;
        this.descriptor = bVarSerializer.getDescriptor();
    }

    @Override // pa.i, pa.a
    public p getDescriptor() {
        return this.descriptor;
    }

    @Override // pa.a
    public SparseArray<T> deserialize(sa.e decoder) {
        s.g(decoder, "decoder");
        SparseArraySurrogate sparseArraySurrogate = (SparseArraySurrogate) decoder.decodeSerializableValue(this.surrogateSerializer);
        if (sparseArraySurrogate.getKeys().size() != sparseArraySurrogate.getValues().size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        SparseArray<T> sparseArray = new SparseArray<>(sparseArraySurrogate.getKeys().size());
        int size = sparseArraySurrogate.getKeys().size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.append(sparseArraySurrogate.getKeys().get(i10).intValue(), sparseArraySurrogate.getValues().get(i10));
        }
        return sparseArray;
    }

    @Override // pa.i
    public void serialize(f encoder, SparseArray<T> value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        int size = value.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(Integer.valueOf(value.keyAt(i10)));
        }
        int size2 = value.size();
        ArrayList arrayList2 = new ArrayList(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            arrayList2.add(value.valueAt(i11));
        }
        encoder.encodeSerializableValue(this.surrogateSerializer, new SparseArraySurrogate(arrayList, arrayList2));
    }
}
