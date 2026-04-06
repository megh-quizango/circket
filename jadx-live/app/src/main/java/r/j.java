package r;

import android.content.Context;
import androidx.work.impl.Processor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3011j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ String l;
    public final /* synthetic */ Serializable m;

    public /* synthetic */ j(Context context, int i10, String str, String str2) {
        this.f3011j = i10;
        this.k = context;
        this.l = str;
        this.m = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [r.b0] */
    /* JADX WARN: Type inference failed for: r1v9, types: [r.b0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x014f -> B:116:0x0152). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call() {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.j.call():java.lang.Object");
    }

    public /* synthetic */ j(Processor processor, ArrayList arrayList, String str) {
        this.f3011j = 2;
        this.k = processor;
        this.m = arrayList;
        this.l = str;
    }
}
