package f1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends FilterInputStream {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f1985j;
    public int k;

    public e(InputStream inputStream, long j10) {
        super(inputStream);
        this.f1985j = j10;
    }

    public final void a(int i10) throws IOException {
        if (i10 >= 0) {
            this.k += i10;
            return;
        }
        long j10 = this.k;
        long j11 = this.f1985j;
        if (j11 - j10 <= 0) {
            return;
        }
        StringBuilder sbX = androidx.compose.foundation.b.x(j11, "Failed to read all expected data, expected: ", ", but read: ");
        sbX.append(this.k);
        throw new IOException(sbX.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f1985j - ((long) this.k), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i10;
        i10 = super.read();
        a(i10 >= 0 ? 1 : -1);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i10, int i11) {
        int i12;
        i12 = super.read(bArr, i10, i11);
        a(i12);
        return i12;
    }
}
