package ta;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f3702a = new u();
    public static final a1 b = new a1("kotlin.time.Duration", ra.n.f3127a);

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        ca.a aVar = ca.b.k;
        String value = decoder.decodeString();
        aVar.getClass();
        kotlin.jvm.internal.s.g(value, "value");
        try {
            return new ca.b(ea.f0.e(value));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(a5.a.k("Invalid ISO duration string format: '", value, "'."), e);
        }
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        long j10;
        long j11;
        int iG;
        long j12 = ((ca.b) obj).f974j;
        ca.a aVar = ca.b.k;
        StringBuilder sb = new StringBuilder();
        if (j12 < 0) {
            sb.append('-');
        }
        sb.append("PT");
        boolean z10 = true;
        if (j12 < 0) {
            j10 = ((-(j12 >> 1)) << 1) + ((long) (((int) j12) & 1));
            int i10 = ca.c.f975a;
        } else {
            j10 = j12;
        }
        long jG = ca.b.g(j10, ca.d.o);
        if (ca.b.e(j10)) {
            j11 = 0;
            iG = 0;
        } else {
            j11 = 0;
            iG = (int) (ca.b.g(j10, ca.d.n) % ((long) 60));
        }
        int iG2 = ca.b.e(j10) ? 0 : (int) (ca.b.g(j10, ca.d.m) % ((long) 60));
        int iD = ca.b.d(j10);
        if (ca.b.e(j12)) {
            jG = 9999999999999L;
        }
        boolean z11 = jG != j11;
        boolean z12 = (iG2 == 0 && iD == 0) ? false : true;
        if (iG == 0 && (!z12 || !z11)) {
            z10 = false;
        }
        if (z11) {
            sb.append(jG);
            sb.append('H');
        }
        if (z10) {
            sb.append(iG);
            sb.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            ca.b.b(sb, iG2, iD, 9, ExifInterface.LATITUDE_SOUTH, true);
        }
        fVar.encodeString(sb.toString());
    }
}
