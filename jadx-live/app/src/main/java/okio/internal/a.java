package okio.internal;

import kotlin.jvm.internal.l0;
import okio.BufferedSource;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2776j = 0;
    public final /* synthetic */ BufferedSource k;
    public final /* synthetic */ l0 l;
    public final /* synthetic */ l0 m;
    public final /* synthetic */ l0 n;

    public /* synthetic */ a(l0 l0Var, BufferedSource bufferedSource, l0 l0Var2, l0 l0Var3) {
        this.l = l0Var;
        this.k = bufferedSource;
        this.m = l0Var2;
        this.n = l0Var3;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f2776j;
        int iIntValue = ((Integer) obj).intValue();
        long jLongValue = ((Long) obj2).longValue();
        switch (i10) {
            case 0:
                return ZipFilesKt.readCentralDirectoryZipEntry$lambda$1$0(this.l, this.k, this.m, this.n, iIntValue, jLongValue);
            default:
                return ZipFilesKt.readOrSkipLocalHeader$lambda$0(this.k, this.l, this.m, this.n, iIntValue, jLongValue);
        }
    }

    public /* synthetic */ a(BufferedSource bufferedSource, l0 l0Var, l0 l0Var2, l0 l0Var3) {
        this.k = bufferedSource;
        this.l = l0Var;
        this.m = l0Var2;
        this.n = l0Var3;
    }
}
