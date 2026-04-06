package w0;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends c1.c {
    public final Handler m;
    public final int n;
    public final long o;
    public Bitmap p;

    public g(Handler handler, int i10, long j10) {
        this.m = handler;
        this.n = i10;
        this.o = j10;
    }

    @Override // c1.h
    public final void a(Object obj) {
        this.p = (Bitmap) obj;
        Handler handler = this.m;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.o);
    }

    @Override // c1.h
    public final void d(Drawable drawable) {
        this.p = null;
    }
}
