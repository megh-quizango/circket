package h0;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2213a;
    public final long[] b;
    public final File[] c;
    public final File[] d;
    public boolean e;
    public c f;
    public final /* synthetic */ e g;

    public d(e eVar, String str) {
        this.g = eVar;
        this.f2213a = str;
        int i10 = eVar.p;
        File file = eVar.f2214j;
        this.b = new long[i10];
        this.c = new File[i10];
        this.d = new File[i10];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i11 = 0; i11 < i10; i11++) {
            sb.append(i11);
            this.c[i11] = new File(file, sb.toString());
            sb.append(".tmp");
            this.d[i11] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (long j10 : this.b) {
            sb.append(' ');
            sb.append(j10);
        }
        return sb.toString();
    }
}
