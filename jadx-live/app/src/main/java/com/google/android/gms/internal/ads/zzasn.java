package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.media3.common.C;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class zzasn implements zzarr {
    protected final zzasp zza;
    private final zzasm zzb;

    public zzasn(zzasm zzasmVar) {
        zzasp zzaspVar = new zzasp(4096);
        this.zzb = zzasmVar;
        this.zza = zzaspVar;
    }

    @Override // com.google.android.gms.internal.ads.zzarr
    public zzaru zza(zzary zzaryVar) throws Throwable {
        zzasw zzaswVar;
        byte[] bArr;
        zzash zzartVar;
        String str;
        Map map;
        byte[] byteArray;
        byte[] bArrZza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            try {
                zzarh zzarhVarZzk = zzaryVar.zzk();
                if (zzarhVarZzk == null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap map2 = new HashMap();
                    String str2 = zzarhVarZzk.zzb;
                    if (str2 != null) {
                        map2.put("If-None-Match", str2);
                    }
                    long j10 = zzarhVarZzk.zzd;
                    if (j10 > 0) {
                        map2.put("If-Modified-Since", zzasv.zzc(j10));
                    }
                    map = map2;
                }
                zzasw zzaswVarZza = this.zzb.zza(zzaryVar, map);
                try {
                    int iZza = zzaswVarZza.zza();
                    List listZzb = zzaswVarZza.zzb();
                    if (iZza == 304) {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        zzarh zzarhVarZzk2 = zzaryVar.zzk();
                        if (zzarhVarZzk2 == null) {
                            return new zzaru(304, (byte[]) null, true, jElapsedRealtime2, listZzb);
                        }
                        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                        if (!listZzb.isEmpty()) {
                            Iterator it = listZzb.iterator();
                            while (it.hasNext()) {
                                treeSet.add(((zzarq) it.next()).zza());
                            }
                        }
                        ArrayList arrayList = new ArrayList(listZzb);
                        List list = zzarhVarZzk2.zzh;
                        if (list != null) {
                            if (!list.isEmpty()) {
                                for (zzarq zzarqVar : zzarhVarZzk2.zzh) {
                                    if (!treeSet.contains(zzarqVar.zza())) {
                                        arrayList.add(zzarqVar);
                                    }
                                }
                            }
                        } else if (!zzarhVarZzk2.zzg.isEmpty()) {
                            for (Map.Entry entry : zzarhVarZzk2.zzg.entrySet()) {
                                if (!treeSet.contains(entry.getKey())) {
                                    arrayList.add(new zzarq((String) entry.getKey(), (String) entry.getValue()));
                                }
                            }
                        }
                        return new zzaru(304, zzarhVarZzk2.zza, true, jElapsedRealtime2, (List) arrayList);
                    }
                    InputStream inputStreamZzd = zzaswVarZza.zzd();
                    if (inputStreamZzd != null) {
                        int iZzc = zzaswVarZza.zzc();
                        zzasp zzaspVar = this.zza;
                        zzata zzataVar = new zzata(zzaspVar, iZzc);
                        try {
                            bArrZza = zzaspVar.zza(1024);
                            while (true) {
                                try {
                                    int i10 = inputStreamZzd.read(bArrZza);
                                    if (i10 == -1) {
                                        break;
                                    }
                                    zzataVar.write(bArrZza, 0, i10);
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        inputStreamZzd.close();
                                        break;
                                    } catch (IOException unused) {
                                        zzask.zza("Error occurred when closing InputStream", new Object[0]);
                                    }
                                    zzaspVar.zzb(bArrZza);
                                    zzataVar.close();
                                    throw th;
                                }
                            }
                            byteArray = zzataVar.toByteArray();
                            try {
                                inputStreamZzd.close();
                            } catch (IOException unused2) {
                                zzask.zza("Error occurred when closing InputStream", new Object[0]);
                            }
                            zzaspVar.zzb(bArrZza);
                            zzataVar.close();
                        } catch (Throwable th2) {
                            th = th2;
                            bArrZza = null;
                        }
                    } else {
                        byteArray = new byte[0];
                    }
                    byte[] bArr2 = byteArray;
                    try {
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (zzask.zzb || jElapsedRealtime3 > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                            zzask.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", zzaryVar, Long.valueOf(jElapsedRealtime3), bArr2 != null ? Integer.valueOf(bArr2.length) : "null", Integer.valueOf(iZza), Integer.valueOf(zzaryVar.zzy().zzb()));
                        }
                        if (iZza < 200 || iZza > 299) {
                            throw new IOException();
                        }
                        return new zzaru(iZza, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listZzb);
                    } catch (IOException e) {
                        e = e;
                        zzaswVar = zzaswVarZza;
                        bArr = bArr2;
                    }
                } catch (IOException e10) {
                    e = e10;
                    zzaswVar = zzaswVarZza;
                    bArr = null;
                }
            } catch (IOException e11) {
                e = e11;
                zzaswVar = null;
            }
            if (e instanceof SocketTimeoutException) {
                zzartVar = new zzasg();
                str = "socket";
            } else {
                if (e instanceof MalformedURLException) {
                    throw new RuntimeException("Bad URL ".concat(String.valueOf(zzaryVar.zzh())), e);
                }
                if (zzaswVar == null) {
                    throw new zzarv(e);
                }
                int iZza2 = zzaswVar.zza();
                zzask.zzc("Unexpected response code %d for %s", Integer.valueOf(iZza2), zzaryVar.zzh());
                if (bArr != null) {
                    zzaru zzaruVar = new zzaru(iZza2, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzaswVar.zzb());
                    if (iZza2 != 401 && iZza2 != 403) {
                        if (iZza2 < 400 || iZza2 > 499) {
                            throw new zzasf(zzaruVar);
                        }
                        throw new zzarl(zzaruVar);
                    }
                    zzartVar = new zzarg(zzaruVar);
                    str = "auth";
                } else {
                    zzartVar = new zzart();
                    str = "network";
                }
            }
            zzarm zzarmVarZzy = zzaryVar.zzy();
            int iZzo = zzaryVar.zzo();
            try {
                zzarmVarZzy.zzc(zzartVar);
                zzaryVar.zzc(str + "-retry [timeout=" + iZzo + "]");
            } catch (zzash e12) {
                zzaryVar.zzc(str + "-timeout-giveup [timeout=" + iZzo + "]");
                throw e12;
            }
        }
    }
}
