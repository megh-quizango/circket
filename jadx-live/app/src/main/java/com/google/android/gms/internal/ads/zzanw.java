package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzanw {
    public static final Pattern zza = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");
    private static final Pattern zzb = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map zzc;
    private static final Map zzd;

    static {
        HashMap map = new HashMap();
        androidx.compose.ui.graphics.vector.a.s(255, 255, 255, map, "white");
        androidx.compose.ui.graphics.vector.a.s(0, 255, 0, map, "lime");
        androidx.compose.ui.graphics.vector.a.s(0, 255, 255, map, "cyan");
        androidx.compose.ui.graphics.vector.a.s(255, 0, 0, map, "red");
        androidx.compose.ui.graphics.vector.a.s(255, 255, 0, map, "yellow");
        androidx.compose.ui.graphics.vector.a.s(255, 0, 255, map, "magenta");
        androidx.compose.ui.graphics.vector.a.s(0, 0, 255, map, "blue");
        androidx.compose.ui.graphics.vector.a.s(0, 0, 0, map, "black");
        zzc = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        androidx.compose.ui.graphics.vector.a.s(255, 255, 255, map2, "bg_white");
        androidx.compose.ui.graphics.vector.a.s(0, 255, 0, map2, "bg_lime");
        androidx.compose.ui.graphics.vector.a.s(0, 255, 255, map2, "bg_cyan");
        androidx.compose.ui.graphics.vector.a.s(255, 0, 0, map2, "bg_red");
        androidx.compose.ui.graphics.vector.a.s(255, 255, 0, map2, "bg_yellow");
        androidx.compose.ui.graphics.vector.a.s(255, 0, 255, map2, "bg_magenta");
        androidx.compose.ui.graphics.vector.a.s(0, 0, 255, map2, "bg_blue");
        androidx.compose.ui.graphics.vector.a.s(0, 0, 0, map2, "bg_black");
        zzd = Collections.unmodifiableMap(map2);
    }

    @Nullable
    public static zzanq zza(zzer zzerVar, List list) {
        Charset charset = StandardCharsets.UTF_8;
        String strZzN = zzerVar.zzN(charset);
        if (strZzN != null) {
            Pattern pattern = zza;
            Matcher matcher = pattern.matcher(strZzN);
            if (matcher.matches()) {
                return zzd(null, matcher, zzerVar, list);
            }
            String strZzN2 = zzerVar.zzN(charset);
            if (strZzN2 != null) {
                Matcher matcher2 = pattern.matcher(strZzN2);
                if (matcher2.matches()) {
                    return zzd(strZzN.trim(), matcher2, zzerVar, list);
                }
            }
        }
        return null;
    }

    public static zzcw zzb(String str) {
        zzanv zzanvVar = new zzanv();
        zze(str, zzanvVar);
        return zzanvVar.zza();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.text.SpannedString zzc(@androidx.annotation.Nullable java.lang.String r13, java.lang.String r14, java.util.List r15) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzanw.zzc(java.lang.String, java.lang.String, java.util.List):android.text.SpannedString");
    }

    @Nullable
    private static zzanq zzd(@Nullable String str, Matcher matcher, zzer zzerVar, List list) {
        zzanv zzanvVar = new zzanv();
        try {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw null;
            }
            zzanvVar.zza = zzany.zza(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                throw null;
            }
            zzanvVar.zzb = zzany.zza(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            zze(strGroup3, zzanvVar);
            StringBuilder sb = new StringBuilder();
            String strZzN = zzerVar.zzN(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strZzN)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strZzN.trim());
                strZzN = zzerVar.zzN(StandardCharsets.UTF_8);
            }
            zzanvVar.zzc = zzc(str, sb.toString(), list);
            return new zzanq(zzanvVar.zza().zzr(), zzanvVar.zza, zzanvVar.zzb);
        } catch (IllegalArgumentException unused) {
            zzee.zzc("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0146 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0190 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zze(java.lang.String r16, com.google.android.gms.internal.ads.zzanv r17) {
        /*
            Method dump skipped, instruction units count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzanw.zze(java.lang.String, com.google.android.gms.internal.ads.zzanv):void");
    }

    private static void zzf(@Nullable String str, zzant zzantVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i10 = zzantVar.zzb;
        int length = spannableStringBuilder.length();
        String str2 = zzantVar.zza;
        int iHashCode = str2.hashCode();
        int i11 = -1;
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode == 3511770) {
                        if (!str2.equals(TtmlNode.ATTR_TTS_RUBY)) {
                            return;
                        }
                        int iZzg = zzg(list2, str, zzantVar);
                        ArrayList arrayList = new ArrayList(list.size());
                        arrayList.addAll(list);
                        Collections.sort(arrayList, zzans.zza);
                        int i12 = i10;
                        int i13 = 0;
                        int length2 = 0;
                        while (i13 < arrayList.size()) {
                            if ("rt".equals(((zzans) arrayList.get(i13)).zzc().zza)) {
                                zzans zzansVar = (zzans) arrayList.get(i13);
                                int iZzg2 = zzg(list2, str, zzansVar.zzc());
                                if (iZzg2 == i11) {
                                    iZzg2 = iZzg != i11 ? iZzg : 1;
                                }
                                int i14 = zzansVar.zzc().zzb - length2;
                                int iZzd = zzansVar.zzd() - length2;
                                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i14, iZzd);
                                spannableStringBuilder.delete(i14, iZzd);
                                spannableStringBuilder.setSpan(new zzdc(charSequenceSubSequence.toString(), iZzg2), i12, i14, 33);
                                length2 += charSequenceSubSequence.length();
                                i12 = i14;
                            }
                            i13++;
                            i11 = -1;
                        }
                    } else if (iHashCode != 98) {
                        if (iHashCode == 99) {
                            if (!str2.equals("c")) {
                                return;
                            }
                            for (String str3 : zzantVar.zzd) {
                                Map map = zzc;
                                if (map.containsKey(str3)) {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i10, length, 33);
                                } else {
                                    Map map2 = zzd;
                                    if (map2.containsKey(str3)) {
                                        spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i10, length, 33);
                                    }
                                }
                            }
                        } else if (iHashCode != 117) {
                            if (iHashCode != 118 || !str2.equals("v")) {
                                return;
                            } else {
                                spannableStringBuilder.setSpan(new zzdf(zzantVar.zzc), i10, length, 33);
                            }
                        } else if (!str2.equals("u")) {
                            return;
                        } else {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                        }
                    } else if (!str2.equals("b")) {
                        return;
                    } else {
                        spannableStringBuilder.setSpan(new StyleSpan(1), i10, length, 33);
                    }
                } else if (!str2.equals("lang")) {
                    return;
                }
            } else if (!str2.equals("i")) {
                return;
            } else {
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
            }
        } else if (!str2.equals("")) {
            return;
        }
        List listZzh = zzh(list2, str, zzantVar);
        for (int i15 = 0; i15 < listZzh.size(); i15++) {
            zzanp zzanpVar = ((zzanu) listZzh.get(i15)).zzb;
            if (zzanpVar != null) {
                if (zzanpVar.zzf() != -1) {
                    zzdd.zza(spannableStringBuilder, new StyleSpan(zzanpVar.zzf()), i10, length, 33);
                }
                if (zzanpVar.zzg()) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                }
                if (zzanpVar.zzo()) {
                    zzdd.zza(spannableStringBuilder, new ForegroundColorSpan(zzanpVar.zzm()), i10, length, 33);
                }
                if (zzanpVar.zzr()) {
                    zzdd.zza(spannableStringBuilder, new BackgroundColorSpan(zzanpVar.zzp()), i10, length, 33);
                }
                if (zzanpVar.zzk() != null) {
                    zzdd.zza(spannableStringBuilder, new TypefaceSpan(zzanpVar.zzk()), i10, length, 33);
                }
                int iZzu = zzanpVar.zzu();
                if (iZzu == 1) {
                    zzdd.zza(spannableStringBuilder, new AbsoluteSizeSpan((int) zzanpVar.zzv(), true), i10, length, 33);
                } else if (iZzu == 2) {
                    zzdd.zza(spannableStringBuilder, new RelativeSizeSpan(zzanpVar.zzv()), i10, length, 33);
                } else if (iZzu == 3) {
                    zzdd.zza(spannableStringBuilder, new RelativeSizeSpan(zzanpVar.zzv() / 100.0f), i10, length, 33);
                }
                if (zzanpVar.zzz()) {
                    spannableStringBuilder.setSpan(new zzdb(), i10, length, 33);
                }
            }
        }
    }

    private static int zzg(List list, @Nullable String str, zzant zzantVar) {
        List listZzh = zzh(list, str, zzantVar);
        for (int i10 = 0; i10 < listZzh.size(); i10++) {
            zzanp zzanpVar = ((zzanu) listZzh.get(i10)).zzb;
            if (zzanpVar.zzx() != -1) {
                return zzanpVar.zzx();
            }
        }
        return -1;
    }

    private static List zzh(List list, @Nullable String str, zzant zzantVar) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            zzanp zzanpVar = (zzanp) list.get(i10);
            int iZze = zzanpVar.zze(str, zzantVar.zza, zzantVar.zzd, zzantVar.zzc);
            if (iZze > 0) {
                arrayList.add(new zzanu(iZze, zzanpVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
