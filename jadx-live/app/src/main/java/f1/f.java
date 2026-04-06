package f1;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import s0.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends InputStream {
    public static final ArrayDeque l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f0 f1986j;
    public IOException k;

    static {
        char[] cArr = q.f1996a;
        l = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f1986j.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f1986j.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i10) {
        this.f1986j.mark(i10);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f1986j.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f1986j.read();
        } catch (IOException e) {
            this.k = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f1986j.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j10) throws IOException {
        try {
            return this.f1986j.skip(j10);
        } catch (IOException e) {
            this.k = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f1986j.read(bArr);
        } catch (IOException e) {
            this.k = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f1986j.read(bArr, i10, i11);
        } catch (IOException e) {
            this.k = e;
            throw e;
        }
    }
}
