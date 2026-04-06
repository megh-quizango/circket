package s0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements n, j0.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3156j;
    public final ByteBuffer k;

    public l(int i10) {
        this.f3156j = i10;
        switch (i10) {
            case 2:
                this.k = ByteBuffer.allocate(4);
                break;
            default:
                this.k = ByteBuffer.allocate(8);
                break;
        }
    }

    @Override // j0.h
    public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        switch (this.f3156j) {
            case 1:
                Long l = (Long) obj;
                messageDigest.update(bArr);
                synchronized (this.k) {
                    this.k.position(0);
                    messageDigest.update(this.k.putLong(l.longValue()).array());
                    break;
                }
                return;
            default:
                Integer num = (Integer) obj;
                if (num == null) {
                    return;
                }
                messageDigest.update(bArr);
                synchronized (this.k) {
                    this.k.position(0);
                    messageDigest.update(this.k.putInt(num.intValue()).array());
                    break;
                }
                return;
        }
    }

    @Override // s0.n
    public int b() {
        return (f() << 8) | f();
    }

    @Override // s0.n
    public int e(byte[] bArr, int i10) {
        ByteBuffer byteBuffer = this.k;
        int iMin = Math.min(i10, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // s0.n
    public short f() throws m {
        ByteBuffer byteBuffer = this.k;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new m();
    }

    @Override // s0.n
    public long skip(long j10) {
        ByteBuffer byteBuffer = this.k;
        int iMin = (int) Math.min(byteBuffer.remaining(), j10);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    public l(ByteBuffer byteBuffer) {
        this.f3156j = 0;
        this.k = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
