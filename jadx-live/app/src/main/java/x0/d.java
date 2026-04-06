package x0;

import j0.j;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import l0.i0;
import w0.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class d implements e {
    /* JADX WARN: Type inference failed for: r1v5, types: [byte[], java.io.Serializable] */
    @Override // x0.e
    public final i0 a(i0 i0Var, j jVar) {
        f1.b bVar;
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((i0.f) ((i) ((w0.c) i0Var.get()).f3940j.b).f3945a).d.asReadOnlyBuffer();
        AtomicReference atomicReference = f1.c.f1983a;
        if (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) {
            bVar = null;
        } else {
            ?? Array = byteBufferAsReadOnlyBuffer.array();
            int iArrayOffset = byteBufferAsReadOnlyBuffer.arrayOffset();
            int iLimit = byteBufferAsReadOnlyBuffer.limit();
            bVar = new f1.b();
            bVar.c = Array;
            bVar.f1982a = iArrayOffset;
            bVar.b = iLimit;
        }
        if (bVar != null && bVar.f1982a == 0 && bVar.b == ((byte[]) bVar.c).length) {
            bArrArray = byteBufferAsReadOnlyBuffer.array();
        } else {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        }
        return new t0.b(bArrArray);
    }
}
