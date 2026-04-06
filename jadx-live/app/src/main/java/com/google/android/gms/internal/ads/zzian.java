package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzian implements Iterable<Byte>, Serializable {
    public static final zzian zza = new zzial(zzice.zzb);
    private int zzb = 0;

    static {
        int i10 = zziaa.zza;
    }

    public static zziam zzA() {
        return new zziam(128);
    }

    public static void zzB(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(i10).length() + 11), "Index < 0: ", i10));
            }
            throw new ArrayIndexOutOfBoundsException(androidx.compose.foundation.b.v(new StringBuilder(String.valueOf(i10).length() + 18 + String.valueOf(i11).length()), "Index > length: ", i10, ", ", i11));
        }
    }

    public static int zzC(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.gms.ads.internal.client.a.j(new StringBuilder(String.valueOf(i10).length() + 21), "Beginning index: ", i10, " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(androidx.compose.foundation.b.v(new StringBuilder(String.valueOf(i10).length() + 44 + String.valueOf(i11).length()), "Beginning index larger than ending index: ", i10, ", ", i11));
        }
        throw new IndexOutOfBoundsException(androidx.compose.foundation.b.v(new StringBuilder(String.valueOf(i11).length() + 15 + String.valueOf(i12).length()), "End index: ", i11, " >= ", i12));
    }

    public static /* synthetic */ boolean zzD(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        int i13 = i10 + i12;
        zzC(i10, i13, bArr.length);
        zzC(i11, i12 + i11, bArr2.length);
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    private static zzian zzk(Iterator it, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "length (", ") must be >= 1"));
        }
        if (i10 == 1) {
            return (zzian) it.next();
        }
        int i11 = i10 >>> 1;
        zzian zzianVarZzk = zzk(it, i11);
        zzian zzianVarZzk2 = zzk(it, i10 - i11);
        if (Integer.MAX_VALUE - zzianVarZzk.zzc() >= zzianVarZzk2.zzc()) {
            return zzidt.zzk(zzianVarZzk, zzianVarZzk2);
        }
        int iZzc = zzianVarZzk.zzc();
        int iZzc2 = zzianVarZzk2.zzc();
        throw new IllegalArgumentException(androidx.compose.foundation.b.v(new StringBuilder(String.valueOf(iZzc).length() + 31 + String.valueOf(iZzc2).length()), "ByteString would be too long: ", iZzc, "+", iZzc2));
    }

    public static zzian zzs(byte[] bArr, int i10, int i11) {
        try {
            return zzt(bArr, i10, i11, false);
        } catch (zzicg e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static zzian zzt(byte[] bArr, int i10, int i11, boolean z10) throws zzicg {
        zzC(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new zzial(bArr2);
    }

    public static zzian zzu(byte[] bArr) {
        try {
            return new zzial(bArr);
        } catch (zzicg e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static zzian zzv(String str) {
        return new zzial(str.getBytes(zzice.zza));
    }

    public static zzian zzw(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? zza : zzk(iterable.iterator(), size);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzian)) {
            return false;
        }
        zzian zzianVar = (zzian) obj;
        int iZzc = zzc();
        if (iZzc != zzianVar.zzc()) {
            return false;
        }
        if (iZzc == 0) {
            return true;
        }
        int i10 = this.zzb;
        int i11 = zzianVar.zzb;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return zzj(zzianVar);
        }
        return false;
    }

    public final int hashCode() {
        int iZzl = this.zzb;
        if (iZzl == 0) {
            int iZzc = zzc();
            iZzl = zzl(iZzc, 0, iZzc);
            if (iZzl == 0) {
                iZzl = 1;
            }
            this.zzb = iZzl;
        }
        return iZzl;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iZzc = zzc();
        String strZza = zzc() <= 50 ? zzied.zza(this) : zzied.zza(zzd(0, 47)).concat("...");
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iZzc);
        sb.append(" contents=\"");
        return androidx.compose.foundation.b.w(sb, strZza, "\">");
    }

    public abstract byte zza(int i10);

    public abstract byte zzb(int i10);

    public abstract int zzc();

    public abstract zzian zzd(int i10, int i11);

    public abstract void zze(byte[] bArr, int i10, int i11, int i12);

    public abstract ByteBuffer zzf();

    public abstract void zzg(zziae zziaeVar) throws IOException;

    public abstract String zzh(Charset charset);

    public abstract boolean zzi();

    public abstract boolean zzj(zzian zzianVar);

    public abstract int zzl(int i10, int i11, int i12);

    public abstract zziaq zzm();

    public abstract int zzp();

    public abstract boolean zzq();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public zziai iterator() {
        return new zziaf(this);
    }

    @Deprecated
    public final void zzx(byte[] bArr, int i10, int i11, int i12) {
        zzC(0, i12, zzc());
        zzC(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            zze(bArr, 0, i11, i12);
        }
    }

    public final byte[] zzy() {
        int iZzc = zzc();
        if (iZzc == 0) {
            return zzice.zzb;
        }
        byte[] bArr = new byte[iZzc];
        zze(bArr, 0, 0, iZzc);
        return bArr;
    }

    public final String zzz() {
        return zzc() == 0 ? "" : zzh(zzice.zza);
    }
}
