package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ja.x f2239a = new ja.x("NO_VALUE");

    public static y0 a(ga.a aVar, int i10) {
        int i11 = (i10 & 1) != 0 ? 0 : 1;
        int i12 = (i10 & 2) == 0 ? 16 : 0;
        if (i11 <= 0 && i12 <= 0 && aVar != ga.a.f2184j) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
        }
        int i13 = i12 + i11;
        if (i13 < 0) {
            i13 = Integer.MAX_VALUE;
        }
        return new y0(i11, i13, aVar);
    }

    public static final void b(Object[] objArr, long j10, Object obj) {
        objArr[((int) j10) & (objArr.length - 1)] = obj;
    }
}
