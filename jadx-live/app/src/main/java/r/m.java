package r;

import android.content.Context;
import android.content.res.Resources;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f3014a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};
    public static final byte[] d = {31, -117, 8};

    public static d0 a(final String str, Callable callable, q.a aVar) {
        i iVarA = str == null ? null : x.h.b.a(str);
        d0 d0Var = iVarA != null ? new d0(iVarA) : null;
        HashMap map = f3014a;
        if (str != null && map.containsKey(str)) {
            d0Var = (d0) map.get(str);
        }
        if (d0Var != null) {
            if (aVar != null) {
                aVar.run();
            }
            return d0Var;
        }
        d0 d0Var2 = new d0((Callable<b0>) callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final int i10 = 0;
            d0Var2.b(new z() { // from class: r.k
                @Override // r.z
                public final void onResult(Object obj) {
                    switch (i10) {
                        case 0:
                            HashMap map2 = m.f3014a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                m.j();
                            }
                            break;
                        default:
                            HashMap map3 = m.f3014a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                m.j();
                            }
                            break;
                    }
                }
            });
            final int i11 = 1;
            d0Var2.a(new z() { // from class: r.k
                @Override // r.z
                public final void onResult(Object obj) {
                    switch (i11) {
                        case 0:
                            HashMap map2 = m.f3014a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                m.j();
                            }
                            break;
                        default:
                            HashMap map3 = m.f3014a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                m.j();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, d0Var2);
                if (map.size() == 1) {
                    j();
                }
            }
        }
        return d0Var2;
    }

    public static b0 b(Context context, String str, String str2) {
        i iVarA = str2 == null ? null : x.h.b.a(str2);
        if (iVarA != null) {
            return new b0(iVarA);
        }
        try {
            return c(context, context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new b0((Throwable) e);
        }
    }

    public static b0 c(Context context, InputStream inputStream, String str) {
        i iVarA = str == null ? null : x.h.b.a(str);
        if (iVarA != null) {
            return new b0(iVarA);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
            if (i(bufferedSourceBuffer, c).booleanValue()) {
                return g(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str);
            }
            if (i(bufferedSourceBuffer, d).booleanValue()) {
                return d(str, new GZIPInputStream(bufferedSourceBuffer.inputStream()));
            }
            String[] strArr = d0.d.n;
            return e(new d0.e(bufferedSourceBuffer), str, true);
        } catch (IOException e) {
            return new b0((Throwable) e);
        }
    }

    public static b0 d(String str, InputStream inputStream) {
        BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
        String[] strArr = d0.d.n;
        return e(new d0.e(bufferedSourceBuffer), str, true);
    }

    public static b0 e(d0.e eVar, String str, boolean z10) {
        i iVarA;
        try {
            if (str == null) {
                iVarA = null;
            } else {
                try {
                    iVarA = x.h.b.a(str);
                } catch (Exception e) {
                    b0 b0Var = new b0((Throwable) e);
                    if (z10) {
                        e0.l.b(eVar);
                    }
                    return b0Var;
                }
            }
            if (iVarA != null) {
                b0 b0Var2 = new b0(iVarA);
                if (z10) {
                    e0.l.b(eVar);
                }
                return b0Var2;
            }
            i iVarA2 = c0.t.a(eVar);
            if (str != null) {
                x.h.b.f3970a.put(str, iVarA2);
            }
            b0 b0Var3 = new b0(iVarA2);
            if (z10) {
                e0.l.b(eVar);
            }
            return b0Var3;
        } catch (Throwable th) {
            if (z10) {
                e0.l.b(eVar);
            }
            throw th;
        }
    }

    public static b0 f(Context context, int i10, String str) {
        i iVarA = str == null ? null : x.h.b.a(str);
        if (iVarA != null) {
            return new b0(iVarA);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i10)));
            if (i(bufferedSourceBuffer, c).booleanValue()) {
                return g(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str);
            }
            if (!i(bufferedSourceBuffer, d).booleanValue()) {
                String[] strArr = d0.d.n;
                return e(new d0.e(bufferedSourceBuffer), str, true);
            }
            try {
                return d(str, new GZIPInputStream(bufferedSourceBuffer.inputStream()));
            } catch (IOException e) {
                return new b0((Throwable) e);
            }
        } catch (Resources.NotFoundException e10) {
            return new b0((Throwable) e10);
        }
    }

    public static b0 g(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return h(context, zipInputStream, str);
        } finally {
            e0.l.b(zipInputStream);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x014a A[Catch: IOException -> 0x02bd, TryCatch #4 {IOException -> 0x02bd, blocks: (B:7:0x0017, B:9:0x001d, B:12:0x0026, B:14:0x0032, B:75:0x017a, B:15:0x0037, B:17:0x0043, B:18:0x0048, B:20:0x0054, B:21:0x006e, B:24:0x0078, B:26:0x0080, B:28:0x0088, B:31:0x0092, B:33:0x009a, B:36:0x00a3, B:37:0x00a8, B:39:0x00ba, B:41:0x00db, B:70:0x0140, B:72:0x014a, B:73:0x0167, B:69:0x011f, B:74:0x016b, B:5:0x000f, B:42:0x00e4, B:53:0x0105, B:68:0x011e, B:67:0x011b, B:64:0x0116, B:43:0x00e9, B:52:0x0102, B:63:0x0115, B:62:0x0112), top: B:137:0x000f, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static r.b0 h(android.content.Context r13, java.util.zip.ZipInputStream r14, java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.m.h(android.content.Context, java.util.zip.ZipInputStream, java.lang.String):r.b0");
    }

    public static Boolean i(BufferedSource bufferedSource, byte[] bArr) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b5 : bArr) {
                if (bufferedSourcePeek.readByte() != b5) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            e0.e.f1855a.getClass();
            b0.g gVar = d.f3000a;
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void j() {
        ArrayList arrayList = new ArrayList(b);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public static String k(Context context, int i10) {
        return androidx.compose.ui.graphics.vector.a.m(new StringBuilder("rawRes"), (context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_", i10);
    }
}
