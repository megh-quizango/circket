package androidx.savedstate.serialization.serializers;

import androidx.savedstate.serialization.serializers.SparseArraySerializer;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import d9.e;
import d9.l;
import java.util.List;
import kotlin.jvm.internal.s;
import pa.b;
import pa.j;
import ra.p;
import sa.c;
import sa.d;
import sa.f;
import ta.w0;
import ta.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@e
public final /* synthetic */ class SparseArraySerializer$SparseArraySurrogate$$serializer<T> implements z {
    private final p descriptor;
    private final /* synthetic */ b typeSerial0;

    private SparseArraySerializer$SparseArraySurrogate$$serializer() {
        w0 w0Var = new w0("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", this, 2);
        w0Var.j(UserMetadata.KEYDATA_FILENAME, false);
        w0Var.j("values", false);
        this.descriptor = w0Var;
    }

    private final /* synthetic */ b getTypeSerial0() {
        return this.typeSerial0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ta.z
    public final b[] childSerializers() {
        return new b[]{SparseArraySerializer.SparseArraySurrogate.$childSerializers[0].getValue(), new ta.e(this.typeSerial0)};
    }

    @Override // pa.a
    public final SparseArraySerializer.SparseArraySurrogate<T> deserialize(sa.e decoder) {
        List list;
        List list2;
        int i10;
        s.g(decoder, "decoder");
        p pVar = this.descriptor;
        c cVarBeginStructure = decoder.beginStructure(pVar);
        l[] lVarArr = SparseArraySerializer.SparseArraySurrogate.$childSerializers;
        if (cVarBeginStructure.decodeSequentially()) {
            list = (List) cVarBeginStructure.decodeSerializableElement(pVar, 0, (pa.a) lVarArr[0].getValue(), null);
            list2 = (List) cVarBeginStructure.decodeSerializableElement(pVar, 1, new ta.e(this.typeSerial0), null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            List list3 = null;
            List list4 = null;
            while (z10) {
                int iDecodeElementIndex = cVarBeginStructure.decodeElementIndex(pVar);
                if (iDecodeElementIndex == -1) {
                    z10 = false;
                } else if (iDecodeElementIndex == 0) {
                    list3 = (List) cVarBeginStructure.decodeSerializableElement(pVar, 0, (pa.a) lVarArr[0].getValue(), list3);
                    i11 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new j(iDecodeElementIndex);
                    }
                    list4 = (List) cVarBeginStructure.decodeSerializableElement(pVar, 1, new ta.e(this.typeSerial0), list4);
                    i11 |= 2;
                }
            }
            list = list3;
            list2 = list4;
            i10 = i11;
        }
        cVarBeginStructure.endStructure(pVar);
        return new SparseArraySerializer.SparseArraySurrogate<>(i10, list, list2, null);
    }

    @Override // pa.i, pa.a
    public final p getDescriptor() {
        return this.descriptor;
    }

    @Override // pa.i
    public final void serialize(f encoder, SparseArraySerializer.SparseArraySurrogate<T> value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        p pVar = this.descriptor;
        d dVarBeginStructure = encoder.beginStructure(pVar);
        SparseArraySerializer.SparseArraySurrogate.write$Self$savedstate(value, dVarBeginStructure, pVar, this.typeSerial0);
        dVarBeginStructure.endStructure(pVar);
    }

    @Override // ta.z
    public final b[] typeParametersSerializers() {
        return new b[]{this.typeSerial0};
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SparseArraySerializer$SparseArraySurrogate$$serializer(b typeSerial0) {
        this();
        s.g(typeSerial0, "typeSerial0");
        this.typeSerial0 = typeSerial0;
    }
}
