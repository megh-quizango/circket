package q8;

import com.bumptech.glide.d;
import g8.r;
import g8.x;
import i8.b;
import l8.c;
import o8.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends i implements g8.i, x {
    public final /* synthetic */ int l;
    public Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(r rVar, int i10) {
        super(rVar);
        this.l = i10;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i8.b, java.lang.Object] */
    @Override // o8.i, i8.b
    public final void dispose() {
        switch (this.l) {
            case 0:
                super.dispose();
                this.m.dispose();
                break;
            default:
                super.dispose();
                ((b) this.m).dispose();
                break;
        }
    }

    @Override // g8.i
    public void onComplete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.f2758j.onComplete();
    }

    @Override // g8.i, g8.x
    public final void onError(Throwable th) {
        switch (this.l) {
            case 0:
                if ((get() & 54) == 0) {
                    lazySet(2);
                    this.f2758j.onError(th);
                } else {
                    d.d0(th);
                }
                break;
            default:
                if ((get() & 54) == 0) {
                    lazySet(2);
                    this.f2758j.onError(th);
                } else {
                    d.d0(th);
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i8.b, java.lang.Object] */
    @Override // g8.i, g8.x
    public final void onSubscribe(b bVar) {
        switch (this.l) {
            case 0:
                if (c.f(this.m, bVar)) {
                    this.m = bVar;
                    this.f2758j.onSubscribe(this);
                }
                break;
            default:
                if (c.f((b) this.m, bVar)) {
                    this.m = bVar;
                    this.f2758j.onSubscribe(this);
                }
                break;
        }
    }
}
