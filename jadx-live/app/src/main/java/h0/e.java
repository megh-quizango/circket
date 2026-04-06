package h0;

import android.os.Build;
import android.os.StrictMode;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Closeable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final File f2214j;
    public final File k;
    public final File l;
    public final File m;
    public final long o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public BufferedWriter f2216r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2218t;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f2215q = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashMap f2217s = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f2219u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ThreadPoolExecutor f2220v = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a f2221w = new a(this, 0);
    public final int n = 1;
    public final int p = 1;

    public e(File file, long j10) {
        this.f2214j = file;
        this.k = new File(file, "journal");
        this.l = new File(file, "journal.tmp");
        this.m = new File(file, "journal.bkp");
        this.o = j10;
    }

    public static void a(e eVar, c cVar, boolean z10) {
        synchronized (eVar) {
            d dVar = (d) cVar.b;
            if (dVar.f != cVar) {
                throw new IllegalStateException();
            }
            if (z10 && !dVar.e) {
                for (int i10 = 0; i10 < eVar.p; i10++) {
                    if (!((boolean[]) cVar.c)[i10]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                    }
                    if (!dVar.d[i10].exists()) {
                        cVar.a();
                        return;
                    }
                }
            }
            for (int i11 = 0; i11 < eVar.p; i11++) {
                File file = dVar.d[i11];
                if (!z10) {
                    c(file);
                } else if (file.exists()) {
                    File file2 = dVar.c[i11];
                    file.renameTo(file2);
                    long j10 = dVar.b[i11];
                    long length = file2.length();
                    dVar.b[i11] = length;
                    eVar.f2215q = (eVar.f2215q - j10) + length;
                }
            }
            eVar.f2218t++;
            dVar.f = null;
            if (dVar.e || z10) {
                dVar.e = true;
                eVar.f2216r.append((CharSequence) "CLEAN");
                eVar.f2216r.append(' ');
                eVar.f2216r.append((CharSequence) dVar.f2213a);
                eVar.f2216r.append((CharSequence) dVar.a());
                eVar.f2216r.append('\n');
                if (z10) {
                    eVar.f2219u++;
                }
            } else {
                eVar.f2217s.remove(dVar.f2213a);
                eVar.f2216r.append((CharSequence) "REMOVE");
                eVar.f2216r.append(' ');
                eVar.f2216r.append((CharSequence) dVar.f2213a);
                eVar.f2216r.append('\n');
            }
            e(eVar.f2216r);
            if (eVar.f2215q > eVar.o || eVar.g()) {
                eVar.f2220v.submit(eVar.f2221w);
            }
        }
    }

    public static void b(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void c(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void e(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static e h(File file, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m(file2, file3, false);
            }
        }
        e eVar = new e(file, j10);
        if (eVar.k.exists()) {
            try {
                eVar.j();
                eVar.i();
                return eVar;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                eVar.close();
                h.a(eVar.f2214j);
            }
        }
        file.mkdirs();
        e eVar2 = new e(file, j10);
        eVar2.l();
        return eVar2;
    }

    public static void m(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            c(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f2216r == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f2217s.values());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                c cVar = ((d) obj).f;
                if (cVar != null) {
                    cVar.a();
                }
            }
            n();
            b(this.f2216r);
            this.f2216r = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final c d(String str) {
        synchronized (this) {
            try {
                if (this.f2216r == null) {
                    throw new IllegalStateException("cache is closed");
                }
                d dVar = (d) this.f2217s.get(str);
                if (dVar == null) {
                    dVar = new d(this, str);
                    this.f2217s.put(str, dVar);
                } else if (dVar.f != null) {
                    return null;
                }
                c cVar = new c(this, dVar);
                dVar.f = cVar;
                this.f2216r.append((CharSequence) "DIRTY");
                this.f2216r.append(' ');
                this.f2216r.append((CharSequence) str);
                this.f2216r.append('\n');
                e(this.f2216r);
                return cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized a4.g f(String str) {
        if (this.f2216r == null) {
            throw new IllegalStateException("cache is closed");
        }
        d dVar = (d) this.f2217s.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.e) {
            return null;
        }
        for (File file : dVar.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f2218t++;
        this.f2216r.append((CharSequence) "READ");
        this.f2216r.append(' ');
        this.f2216r.append((CharSequence) str);
        this.f2216r.append('\n');
        if (g()) {
            this.f2220v.submit(this.f2221w);
        }
        return new a4.g(dVar.c, 9);
    }

    public final boolean g() {
        int i10 = this.f2218t;
        return i10 >= 2000 && i10 >= this.f2217s.size();
    }

    public final void i() throws IOException {
        c(this.l);
        Iterator it = this.f2217s.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            c cVar = dVar.f;
            int i10 = this.p;
            int i11 = 0;
            if (cVar == null) {
                while (i11 < i10) {
                    this.f2215q += dVar.b[i11];
                    i11++;
                }
            } else {
                dVar.f = null;
                while (i11 < i10) {
                    c(dVar.c[i11]);
                    c(dVar.d[i11]);
                    i11++;
                }
                it.remove();
            }
        }
    }

    public final void j() {
        File file = this.k;
        g gVar = new g(new FileInputStream(file), h.f2224a);
        try {
            String strA = gVar.a();
            String strA2 = gVar.a();
            String strA3 = gVar.a();
            String strA4 = gVar.a();
            String strA5 = gVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(strA2) || !Integer.toString(this.n).equals(strA3) || !Integer.toString(this.p).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    k(gVar.a());
                    i10++;
                } catch (EOFException unused) {
                    this.f2218t = i10 - this.f2217s.size();
                    if (gVar.n == -1) {
                        l();
                    } else {
                        this.f2216r = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), h.f2224a));
                    }
                    try {
                        gVar.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                gVar.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void k(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        LinkedHashMap linkedHashMap = this.f2217s;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = (d) linkedHashMap.get(strSubstring);
        if (dVar == null) {
            dVar = new d(this, strSubstring);
            linkedHashMap.put(strSubstring, dVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f = new c(this, dVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.e = true;
        dVar.f = null;
        if (strArrSplit.length != dVar.g.p) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            try {
                dVar.b[i11] = Long.parseLong(strArrSplit[i11]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void l() {
        try {
            BufferedWriter bufferedWriter = this.f2216r;
            if (bufferedWriter != null) {
                b(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.l), h.f2224a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.n));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.p));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (d dVar : this.f2217s.values()) {
                    if (dVar.f != null) {
                        bufferedWriter2.write("DIRTY " + dVar.f2213a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + dVar.f2213a + dVar.a() + '\n');
                    }
                }
                b(bufferedWriter2);
                if (this.k.exists()) {
                    m(this.k, this.m, true);
                }
                m(this.l, this.k, false);
                this.m.delete();
                this.f2216r = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.k, true), h.f2224a));
            } catch (Throwable th) {
                b(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void n() {
        while (this.f2215q > this.o) {
            String str = (String) ((Map.Entry) this.f2217s.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f2216r == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    d dVar = (d) this.f2217s.get(str);
                    if (dVar != null && dVar.f == null) {
                        for (int i10 = 0; i10 < this.p; i10++) {
                            File file = dVar.c[i10];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j10 = this.f2215q;
                            long[] jArr = dVar.b;
                            this.f2215q = j10 - jArr[i10];
                            jArr[i10] = 0;
                        }
                        this.f2218t++;
                        this.f2216r.append((CharSequence) "REMOVE");
                        this.f2216r.append(' ');
                        this.f2216r.append((CharSequence) str);
                        this.f2216r.append('\n');
                        this.f2217s.remove(str);
                        if (g()) {
                            this.f2220v.submit(this.f2221w);
                        }
                    }
                } finally {
                }
            }
        }
    }
}
