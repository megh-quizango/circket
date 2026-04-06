package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final OutputStream f1013j;
    public byte[] k;
    public final m0.b l;
    public int m;

    public c(@NonNull OutputStream outputStream, @NonNull m0.b bVar) {
        this.f1013j = outputStream;
        this.l = bVar;
        this.k = (byte[]) ((m0.k) bVar).c(byte[].class, 65536);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        OutputStream outputStream = this.f1013j;
        try {
            flush();
            outputStream.close();
            byte[] bArr = this.k;
            if (bArr != null) {
                ((m0.k) this.l).g(bArr);
                this.k = null;
            }
        } catch (Throwable th) {
            outputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i10 = this.m;
        OutputStream outputStream = this.f1013j;
        if (i10 > 0) {
            outputStream.write(this.k, 0, i10);
            this.m = 0;
        }
        outputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        byte[] bArr = this.k;
        int i11 = this.m;
        int i12 = i11 + 1;
        this.m = i12;
        bArr[i11] = (byte) i10;
        if (i12 != bArr.length || i12 <= 0) {
            return;
        }
        this.f1013j.write(bArr, 0, i12);
        this.m = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.m;
            OutputStream outputStream = this.f1013j;
            if (i15 == 0 && i13 >= this.k.length) {
                outputStream.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.k.length - i15);
            System.arraycopy(bArr, i14, this.k, this.m, iMin);
            int i16 = this.m + iMin;
            this.m = i16;
            i12 += iMin;
            byte[] bArr2 = this.k;
            if (i16 == bArr2.length && i16 > 0) {
                outputStream.write(bArr2, 0, i16);
                this.m = 0;
            }
        } while (i12 < i11);
    }
}
