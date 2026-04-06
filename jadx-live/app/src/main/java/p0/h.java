package p0;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2789j;
    public final Object k;

    public /* synthetic */ h(Object obj, int i10) {
        this.f2789j = i10;
        this.k = obj;
    }

    private final void c() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        switch (this.f2789j) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.k.getClass();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        int i10 = this.f2789j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i10 = this.f2789j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final j0.a d() {
        switch (this.f2789j) {
        }
        return j0.a.f2360j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.i iVar, com.bumptech.glide.load.data.d dVar) {
        switch (this.f2789j) {
            case 0:
                try {
                    dVar.f(f1.c.a((File) this.k));
                } catch (IOException e) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                    }
                    dVar.c(e);
                    return;
                }
                break;
            default:
                dVar.f(this.k);
                break;
        }
    }
}
