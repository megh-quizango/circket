package ta;

import da.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x1 implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1 f3712a = new x1();
    public static final a1 b = new a1("kotlin.uuid.Uuid", ra.n.f3127a);

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        String strConcat;
        kotlin.jvm.internal.s.g(decoder, "decoder");
        a.C0227a c0227a = da.a.l;
        String uuidString = decoder.decodeString();
        c0227a.getClass();
        kotlin.jvm.internal.s.g(uuidString, "uuidString");
        int length = uuidString.length();
        if (length == 32) {
            long jB = ba.g.b(0, 16, uuidString);
            long jB2 = ba.g.b(16, 32, uuidString);
            return (jB == 0 && jB2 == 0) ? da.a.m : new da.a(jB, jB2, null);
        }
        if (length != 36) {
            StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
            if (uuidString.length() <= 64) {
                strConcat = uuidString;
            } else {
                String strSubstring = uuidString.substring(0, 64);
                kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
                strConcat = strSubstring.concat("...");
            }
            sb.append(strConcat);
            sb.append("\" of length ");
            sb.append(uuidString.length());
            throw new IllegalArgumentException(sb.toString());
        }
        long jB3 = ba.g.b(0, 8, uuidString);
        da.c.b(8, uuidString);
        long jB4 = ba.g.b(9, 13, uuidString);
        da.c.b(13, uuidString);
        long jB5 = ba.g.b(14, 18, uuidString);
        da.c.b(18, uuidString);
        long jB6 = ba.g.b(19, 23, uuidString);
        da.c.b(23, uuidString);
        long j10 = (jB3 << 32) | (jB4 << 16) | jB5;
        long jB7 = (jB6 << 48) | ba.g.b(24, 36, uuidString);
        return (j10 == 0 && jB7 == 0) ? da.a.m : new da.a(j10, jB7, null);
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        da.a value = (da.a) obj;
        kotlin.jvm.internal.s.g(value, "value");
        fVar.encodeString(value.toString());
    }
}
