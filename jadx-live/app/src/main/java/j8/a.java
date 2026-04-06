package j8;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends com.bumptech.glide.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2415a;
    public final Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2415a = i10;
        this.b = obj;
    }

    @Override // com.bumptech.glide.d
    public final void f0(String str) {
        switch (this.f2415a) {
            case 0:
                ((PrintStream) this.b).println((Object) str);
                break;
            default:
                ((PrintWriter) this.b).println((Object) str);
                break;
        }
    }
}
