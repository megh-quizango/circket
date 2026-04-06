package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.avi.AviExtractor;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzagx implements zzagq {
    public final zzguf zza;
    private final int zzb;

    private zzagx(int i10, zzguf zzgufVar) {
        this.zzb = i10;
        this.zza = zzgufVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static zzagx zzb(int i10, zzer zzerVar) {
        zzagq zzagyVar;
        String str;
        zzguc zzgucVar = new zzguc();
        int iZze = zzerVar.zze();
        int iZzc = -2;
        while (zzerVar.zzd() > 8) {
            int iZzC = zzerVar.zzC();
            int iZzg = zzerVar.zzg() + zzerVar.zzC();
            zzerVar.zzf(iZzg);
            if (iZzC != 1414744396) {
                zzagy zzagyVar2 = null;
                switch (iZzC) {
                    case AviExtractor.FOURCC_strf /* 1718776947 */:
                        if (iZzc != 2) {
                            if (iZzc == 1) {
                                int iZzu = zzerVar.zzu();
                                String str2 = iZzu != 1 ? iZzu != 85 ? iZzu != 255 ? iZzu != 8192 ? iZzu != 8193 ? null : MimeTypes.AUDIO_DTS : MimeTypes.AUDIO_AC3 : MimeTypes.AUDIO_AAC : MimeTypes.AUDIO_MPEG : MimeTypes.AUDIO_RAW;
                                if (str2 != null) {
                                    int iZzu2 = zzerVar.zzu();
                                    int iZzC2 = zzerVar.zzC();
                                    zzerVar.zzk(6);
                                    int iZzz = zzfj.zzz(zzerVar.zzu(), ByteOrder.LITTLE_ENDIAN);
                                    int iZzu3 = zzerVar.zzd() > 0 ? zzerVar.zzu() : 0;
                                    zzt zztVar = new zzt();
                                    zztVar.zzm(str2);
                                    zztVar.zzE(iZzu2);
                                    zztVar.zzF(iZzC2);
                                    if (str2.equals(MimeTypes.AUDIO_RAW) && iZzz != 0) {
                                        zztVar.zzG(iZzz);
                                    }
                                    if (str2.equals(MimeTypes.AUDIO_AAC) && iZzu3 > 0) {
                                        byte[] bArr = new byte[iZzu3];
                                        zzerVar.zzm(bArr, 0, iZzu3);
                                        zztVar.zzp(zzguf.zzj(bArr));
                                    }
                                    zzagyVar = new zzagy(zztVar.zzM());
                                } else {
                                    com.google.android.gms.ads.internal.client.a.p(new StringBuilder(String.valueOf(iZzu).length() + 43), "Ignoring track with unsupported format tag ", iZzu, "StreamFormatChunk");
                                }
                            } else {
                                zzee.zzc("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(zzfj.zzP(iZzc)));
                            }
                            break;
                        } else {
                            zzerVar.zzk(4);
                            int iZzC3 = zzerVar.zzC();
                            int iZzC4 = zzerVar.zzC();
                            zzerVar.zzk(4);
                            int iZzC5 = zzerVar.zzC();
                            switch (iZzC5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = MimeTypes.VIDEO_MP4V;
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = MimeTypes.VIDEO_H264;
                                    break;
                                case 842289229:
                                    str = MimeTypes.VIDEO_MP42;
                                    break;
                                case 859066445:
                                    str = MimeTypes.VIDEO_MP43;
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = MimeTypes.VIDEO_MJPEG;
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str == null) {
                                com.google.android.gms.ads.internal.client.a.p(new StringBuilder(String.valueOf(iZzC5).length() + 44), "Ignoring track with unsupported compression ", iZzC5, "StreamFormatChunk");
                            } else {
                                zzt zztVar2 = new zzt();
                                zztVar2.zzt(iZzC3);
                                zztVar2.zzu(iZzC4);
                                zztVar2.zzm(str);
                                zzagyVar2 = new zzagy(zztVar2.zzM());
                            }
                        }
                        zzagyVar = zzagyVar2;
                        break;
                    case AviExtractor.FOURCC_avih /* 1751742049 */:
                        zzagyVar = zzagu.zzb(zzerVar);
                        break;
                    case AviExtractor.FOURCC_strh /* 1752331379 */:
                        zzagyVar = zzagv.zzb(zzerVar);
                        break;
                    case AviExtractor.FOURCC_strn /* 1852994675 */:
                        zzagyVar = zzagz.zzb(zzerVar);
                        break;
                    default:
                        zzagyVar = zzagyVar2;
                        break;
                }
            } else {
                zzagyVar = zzb(zzerVar.zzC(), zzerVar);
            }
            if (zzagyVar != null) {
                if (zzagyVar.zza() == 1752331379) {
                    iZzc = ((zzagv) zzagyVar).zzc();
                }
                zzgucVar.zzf(zzagyVar);
            }
            zzerVar.zzh(iZzg);
            zzerVar.zzf(iZze);
        }
        return new zzagx(i10, zzgucVar.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzagq
    public final int zza() {
        return this.zzb;
    }

    @Nullable
    public final zzagq zzc(Class cls) {
        zzguf zzgufVar = this.zza;
        int size = zzgufVar.size();
        int i10 = 0;
        while (i10 < size) {
            zzagq zzagqVar = (zzagq) zzgufVar.get(i10);
            i10++;
            if (zzagqVar.getClass() == cls) {
                return zzagqVar;
            }
        }
        return null;
    }
}
