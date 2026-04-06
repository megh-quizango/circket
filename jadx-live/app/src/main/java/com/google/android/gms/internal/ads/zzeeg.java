package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.os.EnvironmentCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeeg {
    private static final Pattern zza = Pattern.compile("\\?");
    private final zzcma zzb;
    private final Context zzc;
    private final VersionInfoParcel zzd;
    private final zzfjk zze;
    private final Executor zzf;
    private final ScheduledExecutorService zzg;
    private final String zzh;
    private final zzfoo zzi;
    private final zzdxt zzj;
    private final zzfqk zzk;
    private final zzdej zzl;
    private final Object zzm = new Object();
    private String zzn;
    private List zzo;

    @Nullable
    private Bundle zzp;
    private final zzcac zzq;

    public zzeeg(zzcma zzcmaVar, Context context, VersionInfoParcel versionInfoParcel, zzfjk zzfjkVar, Executor executor, String str, zzfoo zzfooVar, zzdxt zzdxtVar, zzcac zzcacVar, zzehb zzehbVar, ScheduledExecutorService scheduledExecutorService, zzfqk zzfqkVar, zzdej zzdejVar) {
        this.zzb = zzcmaVar;
        this.zzc = context;
        this.zzd = versionInfoParcel;
        this.zze = zzfjkVar;
        this.zzf = executor;
        this.zzh = str;
        this.zzi = zzfooVar;
        zzcmaVar.zzB();
        this.zzj = zzdxtVar;
        this.zzq = zzcacVar;
        this.zzg = scheduledExecutorService;
        this.zzk = zzfqkVar;
        this.zzl = zzdejVar;
    }

    private final f0 zzg(@Nullable String str, final String str2) {
        f0 f0VarZza;
        String str3;
        String str4 = "";
        if (TextUtils.isEmpty(str)) {
            return zzgzo.zzc(new zzenv(15, "Invalid ad string."));
        }
        Context context = this.zzc;
        zzfoe zzfoeVarZzn = zzfoe.zzn(context, 11);
        zzfoeVarZzn.zza();
        zzbsz zzbszVarZzb = com.google.android.gms.ads.internal.zzt.zzr().zzb(context, this.zzd, this.zzb.zzx());
        zzbst zzbstVar = zzbsw.zza;
        final zzbsp zzbspVarZza = zzbszVarZzb.zza("google.afma.response.normalize", zzbstVar, zzbstVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzia)).booleanValue()) {
            try {
                str3 = str;
            } catch (JSONException unused) {
                str3 = str;
            }
            try {
                JSONObject jSONObject = new JSONObject(str3);
                this.zzn = jSONObject.optString("fetch_url", "");
                this.zzo = com.google.android.gms.ads.internal.util.zzbp.zza(new JSONObject(jSONObject.optString("settings", "")).getJSONArray("nofill_urls"), null);
            } catch (JSONException unused2) {
                int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Invalid ad response.");
            }
            String string = this.zzn;
            final List list = this.zzo;
            if (TextUtils.isEmpty(string)) {
                f0VarZza = zzgzo.zza(str3);
                this.zzj.zzd("sst", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            } else {
                this.zzj.zzd("sst", ExifInterface.GPS_MEASUREMENT_2D);
                String str5 = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzic);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzib)).booleanValue()) {
                    List listZze = zzgrr.zzb(zza).zze(string);
                    if (listZze.size() < 2) {
                        f0VarZza = zzgzo.zzc(new zzenv(1, "Invalid fetch URL."));
                    } else {
                        str4 = (String) listZze.get(1);
                        com.google.android.gms.ads.internal.zzt.zzc();
                        string = Uri.parse(string).buildUpon().query(null).build().toString();
                        final zzegy zzegyVar = new zzegy(string, ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5, false);
                        f0VarZza = (zzgzg) zzgzo.zzh((zzgzg) zzgzo.zzi(zzgzg.zzw(zzcei.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzeed
                            @Override // java.util.concurrent.Callable
                            public final /* synthetic */ Object call() {
                                return this.zza.zzd(zzegyVar);
                            }
                        })), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzid)).intValue(), TimeUnit.MILLISECONDS, this.zzg), Exception.class, new zzgyw() { // from class: com.google.android.gms.internal.ads.zzeee
                            @Override // com.google.android.gms.internal.ads.zzgyw
                            public final /* synthetic */ f0 zza(Object obj) {
                                return this.zza.zze(list, (Exception) obj);
                            }
                        }, this.zzf);
                    }
                } else {
                    final zzegy zzegyVar2 = new zzegy(string, ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5, false);
                    f0VarZza = (zzgzg) zzgzo.zzh((zzgzg) zzgzo.zzi(zzgzg.zzw(zzcei.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzeed
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return this.zza.zzd(zzegyVar2);
                        }
                    })), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzid)).intValue(), TimeUnit.MILLISECONDS, this.zzg), Exception.class, new zzgyw() { // from class: com.google.android.gms.internal.ads.zzeee
                        @Override // com.google.android.gms.internal.ads.zzgyw
                        public final /* synthetic */ f0 zza(Object obj) {
                            return this.zza.zze(list, (Exception) obj);
                        }
                    }, this.zzf);
                }
            }
        } else {
            f0VarZza = zzgzo.zza(str);
            this.zzj.zzd("sst", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        zzgyw zzgywVar = new zzgyw(this) { // from class: com.google.android.gms.internal.ads.zzeef
            @Override // com.google.android.gms.internal.ads.zzgyw
            public final /* synthetic */ f0 zza(Object obj) throws JSONException {
                String str6 = (String) obj;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                String str7 = str2;
                try {
                    jSONObject4.put("headers", new JSONObject());
                    jSONObject4.put(TtmlNode.TAG_BODY, str6);
                    jSONObject3.put("base_url", "");
                    jSONObject3.put("signals", new JSONObject(str7));
                    jSONObject2.put("request", jSONObject3);
                    jSONObject2.put("response", jSONObject4);
                    jSONObject2.put("flags", new JSONObject());
                    return zzgzo.zza(jSONObject2);
                } catch (JSONException e) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e.getCause())));
                }
            }
        };
        Executor executor = this.zzf;
        f0 f0VarZzj = zzgzo.zzj(zzgzo.zzj(zzgzo.zzj(f0VarZza, zzgywVar, executor), new zzgyw() { // from class: com.google.android.gms.internal.ads.zzeeb
            @Override // com.google.android.gms.internal.ads.zzgyw
            public final /* synthetic */ f0 zza(Object obj) {
                return this.zza.zzb(zzbspVarZza, (JSONObject) obj);
            }
        }, executor), new zzgyw() { // from class: com.google.android.gms.internal.ads.zzeec
            @Override // com.google.android.gms.internal.ads.zzgyw
            public final /* synthetic */ f0 zza(Object obj) {
                return this.zza.zzc((JSONObject) obj);
            }
        }, executor);
        zzfon.zzd(f0VarZzj, this.zzi, zzfoeVarZzn);
        zzgzo.zzr(f0VarZzj, new zzeea(this), zzcei.zzg);
        return f0VarZzj;
    }

    private final void zzh(zzdxh zzdxhVar) {
        Bundle bundleZze = this.zzj.zze();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzif)).booleanValue()) {
            com.google.android.gms.ads.internal.client.a.m(bundleZze, zzdxhVar.zza());
        }
    }

    private final String zzi(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && EnvironmentCompat.MEDIA_UNKNOWN.equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.zzh));
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            String strConcat = "Failed to update the ad types for rendering. ".concat(e.toString());
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
            return str;
        }
    }

    private static final String zzj(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01e6 A[Catch: all -> 0x00dc, TryCatch #4 {all -> 0x00dc, blocks: (B:21:0x0078, B:23:0x0096, B:25:0x009e, B:27:0x00ab, B:29:0x00c5, B:33:0x00f5, B:36:0x0101, B:38:0x0109, B:40:0x010f, B:44:0x0118, B:53:0x0150, B:47:0x012c, B:52:0x013b, B:55:0x0155, B:32:0x00df, B:56:0x0169, B:63:0x0186, B:66:0x018e, B:70:0x01b0, B:72:0x01c5, B:76:0x01e6, B:78:0x01fb, B:81:0x020f, B:83:0x0215, B:84:0x0222, B:86:0x0224, B:89:0x022d, B:88:0x022a, B:77:0x01f0, B:73:0x01d8, B:69:0x019c, B:60:0x0176, B:61:0x017b), top: B:121:0x0078, inners: #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f0 A[Catch: all -> 0x00dc, TryCatch #4 {all -> 0x00dc, blocks: (B:21:0x0078, B:23:0x0096, B:25:0x009e, B:27:0x00ab, B:29:0x00c5, B:33:0x00f5, B:36:0x0101, B:38:0x0109, B:40:0x010f, B:44:0x0118, B:53:0x0150, B:47:0x012c, B:52:0x013b, B:55:0x0155, B:32:0x00df, B:56:0x0169, B:63:0x0186, B:66:0x018e, B:70:0x01b0, B:72:0x01c5, B:76:0x01e6, B:78:0x01fb, B:81:0x020f, B:83:0x0215, B:84:0x0222, B:86:0x0224, B:89:0x022d, B:88:0x022a, B:77:0x01f0, B:73:0x01d8, B:69:0x019c, B:60:0x0176, B:61:0x017b), top: B:121:0x0078, inners: #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x022a A[Catch: all -> 0x00dc, TryCatch #4 {all -> 0x00dc, blocks: (B:21:0x0078, B:23:0x0096, B:25:0x009e, B:27:0x00ab, B:29:0x00c5, B:33:0x00f5, B:36:0x0101, B:38:0x0109, B:40:0x010f, B:44:0x0118, B:53:0x0150, B:47:0x012c, B:52:0x013b, B:55:0x0155, B:32:0x00df, B:56:0x0169, B:63:0x0186, B:66:0x018e, B:70:0x01b0, B:72:0x01c5, B:76:0x01e6, B:78:0x01fb, B:81:0x020f, B:83:0x0215, B:84:0x0222, B:86:0x0224, B:89:0x022d, B:88:0x022a, B:77:0x01f0, B:73:0x01d8, B:69:0x019c, B:60:0x0176, B:61:0x017b), top: B:121:0x0078, inners: #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final u3.f0 zza() {
        /*
            Method dump skipped, instruction units count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeeg.zza():u3.f0");
    }

    public final /* synthetic */ f0 zzb(zzbsp zzbspVar, JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzcM)).booleanValue()) {
            com.google.android.gms.ads.internal.client.a.m(this.zzj.zze(), zzdxh.SCAR_PRELOADER_PROCESSING_DONE.zza());
        }
        return zzbspVar.zzb(jSONObject);
    }

    public final /* synthetic */ f0 zzc(JSONObject jSONObject) {
        zzfiz zzfizVar = new zzfiz(this.zze);
        String string = jSONObject.toString();
        return zzgzo.zza(new zzfjc(zzfizVar, zzfjb.zza(new StringReader(string), this.zzp)));
    }

    public final /* synthetic */ String zzd(zzegy zzegyVar) throws zzenv {
        zzh(zzdxh.RENDERING_ADSTRING_TYPE2_FETCH_START);
        int i10 = 0;
        int i11 = -1;
        while (true) {
            try {
                if (i10 >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzie)).intValue()) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i11).length() + 40);
                    sb.append("Received HTTP error code from ad server:");
                    sb.append(i11);
                    throw new zzenv(1, sb.toString());
                }
                zzegz zzegzVarZzb = new zzeha(this.zzc, this.zzd.afmaVersion, this.zzq, Binder.getCallingUid(), null).zza(zzegyVar);
                int i12 = zzegzVarZzb.zza;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzif)).booleanValue()) {
                    this.zzj.zzd("fr", String.valueOf(i10));
                }
                if (i12 == 200) {
                    zzh(zzdxh.RENDERING_ADSTRING_TYPE2_FETCH_END);
                    return zzegzVarZzb.zzc;
                }
                i10++;
                i11 = i12;
            } catch (Exception e) {
                throw new zzenv(1, e.getMessage() == null ? "Fetch failed." : e.getMessage(), e);
            }
        }
    }

    public final /* synthetic */ f0 zze(List list, Exception exc) {
        zzenv zzenvVar;
        com.google.android.gms.ads.internal.zzt.zzh().zzh(exc, "PreloadedLoader.getTypeTwoAdResponseString");
        if (exc instanceof TimeoutException) {
            zzenvVar = new zzenv(1, "Timed out waiting for ad response.");
        } else if (exc instanceof zzenv) {
            zzenvVar = (zzenv) exc;
        } else {
            zzenvVar = new zzenv(1, exc.getMessage() == null ? "Fetch failed." : exc.getMessage());
        }
        String message = zzenvVar.getMessage() == null ? "" : zzenvVar.getMessage();
        if (list != null && !list.isEmpty()) {
            String str = "0.6.0.0";
            if (!TextUtils.isEmpty(message)) {
                if (message.contains("Timed out waiting for ad response.")) {
                    message = "timeout";
                    str = "0.2.0.0";
                } else if (message.contains("Received HTTP error code from ad server:")) {
                    List listZze = zzgrr.zza(zzgqq.zzc(':')).zze(message);
                    if (listZze.size() == 2) {
                        message = (String) listZze.get(1);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzfqg.zzd(zzfqg.zzd((String) it.next(), "@gw_adnetstatus@", str), "@error_code@", message));
            }
            this.zzk.zza(arrayList, null);
        }
        return zzgzo.zzc(zzenvVar);
    }

    public final /* synthetic */ zzdej zzf() {
        return this.zzl;
    }
}
