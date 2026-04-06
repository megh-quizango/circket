package com.google.android.gms.internal.ads;

import androidx.datastore.core.DataStore;
import ea.c0;
import ea.f0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgaf implements zzfyv {
    private final c0 zza;
    private final na.a zzb;
    private final na.a zzc;
    private final na.a zzd;
    private boolean zze;
    private zzfyt zzf;
    private boolean zzg;
    private final DataStore zzh;
    private final zzdvj zzi;

    public zzgaf(DataStore adQualityDataStore, zzfzh coroutineScopeProvider, zzdvj dataPinger, zzfze clock) {
        s.g(adQualityDataStore, "adQualityDataStore");
        s.g(coroutineScopeProvider, "coroutineScopeProvider");
        s.g(dataPinger, "dataPinger");
        s.g(clock, "clock");
        this.zzi = dataPinger;
        this.zza = coroutineScopeProvider.zza();
        this.zzb = na.c.a();
        this.zzc = na.c.a();
        this.zzd = na.c.a();
        this.zzh = adQualityDataStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzs(java.lang.String r8, i9.e r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.google.android.gms.internal.ads.zzfzk
            if (r0 == 0) goto L13
            r0 = r9
            com.google.android.gms.internal.ads.zzfzk r0 = (com.google.android.gms.internal.ads.zzfzk) r0
            int r1 = r0.zze
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zze = r1
            goto L18
        L13:
            com.google.android.gms.internal.ads.zzfzk r0 = new com.google.android.gms.internal.ads.zzfzk
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.zzc
            j9.a r1 = j9.a.f2417j
            int r2 = r0.zze
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r8 = r0.zza
            na.a r8 = (na.a) r8
            com.bumptech.glide.d.p0(r9)     // Catch: java.lang.Throwable -> L2f
            goto L70
        L2f:
            r9 = move-exception
            goto L7e
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            java.lang.Object r8 = r0.zzb
            na.a r8 = (na.a) r8
            java.lang.Object r2 = r0.zza
            java.lang.String r2 = (java.lang.String) r2
            com.bumptech.glide.d.p0(r9)
            r9 = r8
            r8 = r2
            goto L5a
        L47:
            com.bumptech.glide.d.p0(r9)
            na.a r9 = r7.zzd
            r0.zza = r8
            r0.zzb = r9
            r0.zze = r4
            na.b r9 = (na.b) r9
            java.lang.Object r2 = r9.d(r0)
            if (r2 == r1) goto L84
        L5a:
            androidx.datastore.core.DataStore r2 = r7.zzh     // Catch: java.lang.Throwable -> L7a
            com.google.android.gms.internal.ads.zzfzl r4 = new com.google.android.gms.internal.ads.zzfzl     // Catch: java.lang.Throwable -> L7a
            r4.<init>(r8, r5)     // Catch: java.lang.Throwable -> L7a
            r0.zza = r9     // Catch: java.lang.Throwable -> L7a
            r0.zzb = r5     // Catch: java.lang.Throwable -> L7a
            r0.zze = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r8 = r2.updateData(r4, r0)     // Catch: java.lang.Throwable -> L7a
            if (r8 == r1) goto L84
            r6 = r9
            r9 = r8
            r8 = r6
        L70:
            com.google.android.gms.internal.ads.zzfyy r9 = (com.google.android.gms.internal.ads.zzfyy) r9     // Catch: java.lang.Throwable -> L2f
            na.b r8 = (na.b) r8
            r8.f(r5)
            d9.r0 r8 = d9.r0.f1833a
            return r8
        L7a:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L7e:
            na.b r8 = (na.b) r8
            r8.f(r5)
            throw r9
        L84:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzs(java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzt(i9.e r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.google.android.gms.internal.ads.zzfzn
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.gms.internal.ads.zzfzn r0 = (com.google.android.gms.internal.ads.zzfzn) r0
            int r1 = r0.zzd
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzd = r1
            goto L18
        L13:
            com.google.android.gms.internal.ads.zzfzn r0 = new com.google.android.gms.internal.ads.zzfzn
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.zzb
            j9.a r1 = j9.a.f2417j
            int r2 = r0.zzd
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L42
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r0 = r0.zza
            na.a r0 = (na.a) r0
            com.bumptech.glide.d.p0(r8)     // Catch: java.lang.Throwable -> L2f
            goto L67
        L2f:
            r8 = move-exception
            goto L75
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L39:
            java.lang.Object r2 = r0.zza
            na.a r2 = (na.a) r2
            com.bumptech.glide.d.p0(r8)
            r8 = r2
            goto L53
        L42:
            com.bumptech.glide.d.p0(r8)
            na.a r8 = r7.zzd
            r0.zza = r8
            r0.zzd = r4
            na.b r8 = (na.b) r8
            java.lang.Object r2 = r8.d(r0)
            if (r2 == r1) goto L7b
        L53:
            androidx.datastore.core.DataStore r2 = r7.zzh     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.internal.ads.zzfzo r4 = new com.google.android.gms.internal.ads.zzfzo     // Catch: java.lang.Throwable -> L71
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L71
            r0.zza = r8     // Catch: java.lang.Throwable -> L71
            r0.zzd = r3     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r2.updateData(r4, r0)     // Catch: java.lang.Throwable -> L71
            if (r0 == r1) goto L7b
            r6 = r0
            r0 = r8
            r8 = r6
        L67:
            com.google.android.gms.internal.ads.zzfyy r8 = (com.google.android.gms.internal.ads.zzfyy) r8     // Catch: java.lang.Throwable -> L2f
            na.b r0 = (na.b) r0
            r0.f(r5)
            d9.r0 r8 = d9.r0.f1833a
            return r8
        L71:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L75:
            na.b r0 = (na.b) r0
            r0.f(r5)
            throw r8
        L7b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzt(i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzu(long r6, i9.e r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.google.android.gms.internal.ads.zzfzm
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.gms.internal.ads.zzfzm r0 = (com.google.android.gms.internal.ads.zzfzm) r0
            int r1 = r0.zze
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zze = r1
            goto L18
        L13:
            com.google.android.gms.internal.ads.zzfzm r0 = new com.google.android.gms.internal.ads.zzfzm
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.zzc
            j9.a r1 = j9.a.f2417j
            int r2 = r0.zze
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r6 = r0.zza
            java.lang.Object r0 = r0.zzb
            na.a r0 = (na.a) r0
            com.bumptech.glide.d.p0(r8)
            goto L49
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            com.bumptech.glide.d.p0(r8)
            na.a r8 = r5.zzb
            r0.zzb = r8
            r0.zza = r6
            r0.zze = r3
            na.b r8 = (na.b) r8
            java.lang.Object r0 = r8.d(r0)
            if (r0 == r1) goto L79
            r0 = r8
        L49:
            r8 = 0
            com.google.android.gms.internal.ads.zzfyt r1 = r5.zzf     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = "adQualityDataBuilder"
            if (r1 == 0) goto L6f
            long r3 = r1.zzi()     // Catch: java.lang.Throwable -> L69
            long r6 = r6 - r3
            com.google.android.gms.internal.ads.zzfyt r3 = r5.zzf     // Catch: java.lang.Throwable -> L69
            if (r3 == 0) goto L6b
            long r2 = r3.zzg()     // Catch: java.lang.Throwable -> L69
            long r6 = r6 - r2
            r1.zzb(r6)     // Catch: java.lang.Throwable -> L69
            na.b r0 = (na.b) r0
            r0.f(r8)
            d9.r0 r6 = d9.r0.f1833a
            return r6
        L69:
            r6 = move-exception
            goto L73
        L6b:
            kotlin.jvm.internal.s.o(r2)     // Catch: java.lang.Throwable -> L69
            throw r8     // Catch: java.lang.Throwable -> L69
        L6f:
            kotlin.jvm.internal.s.o(r2)     // Catch: java.lang.Throwable -> L69
            throw r8     // Catch: java.lang.Throwable -> L69
        L73:
            na.b r0 = (na.b) r0
            r0.f(r8)
            throw r6
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzu(long, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzv(i9.e r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.google.android.gms.internal.ads.zzfzr
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.gms.internal.ads.zzfzr r0 = (com.google.android.gms.internal.ads.zzfzr) r0
            int r1 = r0.zze
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zze = r1
            goto L18
        L13:
            com.google.android.gms.internal.ads.zzfzr r0 = new com.google.android.gms.internal.ads.zzfzr
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.zzc
            j9.a r1 = j9.a.f2417j
            int r2 = r0.zze
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L51
            if (r2 == r5) goto L49
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r0 = r0.zza
            na.a r0 = (na.a) r0
            com.bumptech.glide.d.p0(r8)     // Catch: java.lang.Throwable -> L32
            goto L9a
        L32:
            r8 = move-exception
            goto La6
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3d:
            java.lang.Object r2 = r0.zzb
            na.a r2 = (na.a) r2
            java.lang.Object r4 = r0.zza
            com.google.android.gms.internal.ads.zzfyu r4 = (com.google.android.gms.internal.ads.zzfyu) r4
            com.bumptech.glide.d.p0(r8)
            goto L86
        L49:
            java.lang.Object r2 = r0.zza
            na.a r2 = (na.a) r2
            com.bumptech.glide.d.p0(r8)
            goto L63
        L51:
            com.bumptech.glide.d.p0(r8)
            na.a r8 = r7.zzb
            r0.zza = r8
            r0.zze = r5
            r2 = r8
            na.b r2 = (na.b) r2
            java.lang.Object r8 = r2.d(r0)
            if (r8 == r1) goto Lba
        L63:
            com.google.android.gms.internal.ads.zzfyt r8 = r7.zzf     // Catch: java.lang.Throwable -> Lac
            if (r8 == 0) goto Lae
            com.google.android.gms.internal.ads.zzibr r8 = r8.zzbu()     // Catch: java.lang.Throwable -> Lac
            com.google.android.gms.internal.ads.zzfyu r8 = (com.google.android.gms.internal.ads.zzfyu) r8     // Catch: java.lang.Throwable -> Lac
            na.b r2 = (na.b) r2
            r2.f(r6)
            kotlin.jvm.internal.s.d(r8)
            na.a r2 = r7.zzd
            r0.zza = r8
            r0.zzb = r2
            r0.zze = r4
            na.b r2 = (na.b) r2
            java.lang.Object r4 = r2.d(r0)
            if (r4 == r1) goto Lba
            r4 = r8
        L86:
            androidx.datastore.core.DataStore r8 = r7.zzh     // Catch: java.lang.Throwable -> La4
            com.google.android.gms.internal.ads.zzfzs r5 = new com.google.android.gms.internal.ads.zzfzs     // Catch: java.lang.Throwable -> La4
            r5.<init>(r4, r6)     // Catch: java.lang.Throwable -> La4
            r0.zza = r2     // Catch: java.lang.Throwable -> La4
            r0.zzb = r6     // Catch: java.lang.Throwable -> La4
            r0.zze = r3     // Catch: java.lang.Throwable -> La4
            java.lang.Object r8 = r8.updateData(r5, r0)     // Catch: java.lang.Throwable -> La4
            if (r8 == r1) goto Lba
            r0 = r2
        L9a:
            com.google.android.gms.internal.ads.zzfyy r8 = (com.google.android.gms.internal.ads.zzfyy) r8     // Catch: java.lang.Throwable -> L32
            na.b r0 = (na.b) r0
            r0.f(r6)
            d9.r0 r8 = d9.r0.f1833a
            return r8
        La4:
            r8 = move-exception
            r0 = r2
        La6:
            na.b r0 = (na.b) r0
            r0.f(r6)
            throw r8
        Lac:
            r8 = move-exception
            goto Lb4
        Lae:
            java.lang.String r8 = "adQualityDataBuilder"
            kotlin.jvm.internal.s.o(r8)     // Catch: java.lang.Throwable -> Lac
            throw r6     // Catch: java.lang.Throwable -> Lac
        Lb4:
            na.b r2 = (na.b) r2
            r2.f(r6)
            throw r8
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzv(i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final boolean zzw(com.google.android.gms.internal.ads.zzfyu r9) {
        /*
            java.util.List r0 = r9.zzk()
            if (r0 == 0) goto Ld
            java.lang.Object r0 = e9.m0.I(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            int r1 = r9.zzl()
            int r2 = r9.zzm()
            r3 = 1
            r4 = 0
            if (r1 <= r2) goto L22
            boolean r1 = r9.zzd()
            if (r1 != 0) goto L22
            r1 = r3
            goto L23
        L22:
            r1 = r4
        L23:
            if (r0 == 0) goto L36
            long r5 = r0.longValue()
            long r7 = r9.zzi()
            long r7 = r7 - r5
            r5 = 5000(0x1388, double:2.4703E-320)
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 <= 0) goto L36
            r9 = r3
            goto L37
        L36:
            r9 = r4
        L37:
            if (r1 != 0) goto L3d
            if (r9 == 0) goto L3c
            goto L3d
        L3c:
            return r4
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzw(com.google.android.gms.internal.ads.zzfyu):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zza() {
        f0.J(this.zza, null, new zzgaa(this, null), 3);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzb(String gwsQueryId) {
        s.g(gwsQueryId, "gwsQueryId");
        f0.J(this.zza, null, new zzfzu(this, gwsQueryId, null), 3);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzc() {
        f0.J(this.zza, null, new zzfzq(this, null), 3);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzd() {
        f0.J(this.zza, null, new zzgae(this, null), 3);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zze() {
        f0.J(this.zza, null, new zzfzy(this, null), 3);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzf() {
        f0.J(this.zza, null, new zzgac(this, null), 3);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzg() {
        f0.J(this.zza, null, new zzfzw(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.gms.internal.ads.zzgaf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzh(i9.e r10) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzh(i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzi(java.lang.String r7, i9.e r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.google.android.gms.internal.ads.zzfzt
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.gms.internal.ads.zzfzt r0 = (com.google.android.gms.internal.ads.zzfzt) r0
            int r1 = r0.zze
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zze = r1
            goto L18
        L13:
            com.google.android.gms.internal.ads.zzfzt r0 = new com.google.android.gms.internal.ads.zzfzt
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.zzc
            j9.a r1 = j9.a.f2417j
            int r2 = r0.zze
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            long r1 = r0.zzb
            java.lang.Object r7 = r0.zza
            na.a r7 = (na.a) r7
            java.lang.String r0 = r0.zzf
            com.bumptech.glide.d.p0(r8)
            goto L53
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            com.bumptech.glide.d.p0(r8)
            na.a r8 = r6.zzb
            long r4 = java.lang.System.currentTimeMillis()
            r0.zzf = r7
            r0.zza = r8
            r0.zzb = r4
            r0.zze = r3
            na.b r8 = (na.b) r8
            java.lang.Object r0 = r8.d(r0)
            if (r0 == r1) goto L81
            r0 = r7
            r7 = r8
            r1 = r4
        L53:
            r8 = 0
            boolean r4 = r6.zze     // Catch: java.lang.Throwable -> L7a
            d9.r0 r5 = d9.r0.f1833a
            if (r4 == 0) goto L60
        L5a:
            na.b r7 = (na.b) r7
            r7.f(r8)
            return r5
        L60:
            r6.zze = r3     // Catch: java.lang.Throwable -> L7a
            com.google.android.gms.internal.ads.zzfyu r3 = com.google.android.gms.internal.ads.zzfyu.zzp()     // Catch: java.lang.Throwable -> L7a
            com.google.android.gms.internal.ads.zzibl r3 = r3.zzcc()     // Catch: java.lang.Throwable -> L7a
            java.lang.String r4 = "toBuilder(...)"
            kotlin.jvm.internal.s.f(r3, r4)     // Catch: java.lang.Throwable -> L7a
            com.google.android.gms.internal.ads.zzfyt r3 = (com.google.android.gms.internal.ads.zzfyt) r3     // Catch: java.lang.Throwable -> L7a
            r6.zzf = r3     // Catch: java.lang.Throwable -> L7a
            r3.zza(r0)     // Catch: java.lang.Throwable -> L7a
            r3.zzj(r1)     // Catch: java.lang.Throwable -> L7a
            goto L5a
        L7a:
            r0 = move-exception
            na.b r7 = (na.b) r7
            r7.f(r8)
            throw r0
        L81:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzi(java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008e A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #1 {all -> 0x00aa, blocks: (B:31:0x008a, B:33:0x008e, B:42:0x00ac, B:43:0x00b1), top: B:52:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac A[Catch: all -> 0x00aa, TRY_ENTER, TryCatch #1 {all -> 0x00aa, blocks: (B:31:0x008a, B:33:0x008e, B:42:0x00ac, B:43:0x00b1), top: B:52:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzj(i9.e r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.google.android.gms.internal.ads.zzfzp
            if (r0 == 0) goto L13
            r0 = r12
            com.google.android.gms.internal.ads.zzfzp r0 = (com.google.android.gms.internal.ads.zzfzp) r0
            int r1 = r0.zze
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zze = r1
            goto L18
        L13:
            com.google.android.gms.internal.ads.zzfzp r0 = new com.google.android.gms.internal.ads.zzfzp
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.zzc
            j9.a r1 = j9.a.f2417j
            int r2 = r0.zze
            d9.r0 r3 = d9.r0.f1833a
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L51
            if (r2 == r7) goto L49
            if (r2 == r6) goto L3f
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            com.bumptech.glide.d.p0(r12)
            return r3
        L33:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L3b:
            com.bumptech.glide.d.p0(r12)
            goto La0
        L3f:
            long r6 = r0.zzb
            java.lang.Object r2 = r0.zza
            na.a r2 = (na.a) r2
            com.bumptech.glide.d.p0(r12)
            goto L8a
        L49:
            java.lang.Object r2 = r0.zza
            na.a r2 = (na.a) r2
            com.bumptech.glide.d.p0(r12)
            goto L63
        L51:
            com.bumptech.glide.d.p0(r12)
            na.a r12 = r11.zzc
            r0.zza = r12
            r0.zze = r7
            r2 = r12
            na.b r2 = (na.b) r2
            java.lang.Object r12 = r2.d(r0)
            if (r12 == r1) goto Lbf
        L63:
            boolean r12 = r11.zzg     // Catch: java.lang.Throwable -> Lb8
            if (r12 == 0) goto L6d
            na.b r2 = (na.b) r2
            r2.f(r8)
            return r3
        L6d:
            r11.zzg = r7     // Catch: java.lang.Throwable -> Lb8
            na.b r2 = (na.b) r2
            r2.f(r8)
            na.a r12 = r11.zzb
            long r9 = java.lang.System.currentTimeMillis()
            r0.zza = r12
            r0.zzb = r9
            r0.zze = r6
            r2 = r12
            na.b r2 = (na.b) r2
            java.lang.Object r12 = r2.d(r0)
            if (r12 == r1) goto Lbf
            r6 = r9
        L8a:
            com.google.android.gms.internal.ads.zzfyt r12 = r11.zzf     // Catch: java.lang.Throwable -> Laa
            if (r12 == 0) goto Lac
            r12.zzo(r6)     // Catch: java.lang.Throwable -> Laa
            na.b r2 = (na.b) r2
            r2.f(r8)
            r0.zza = r8
            r0.zze = r5
            java.lang.Object r12 = r11.zzu(r6, r0)
            if (r12 == r1) goto Lbf
        La0:
            r0.zze = r4
            java.lang.Object r12 = r11.zzv(r0)
            if (r12 != r1) goto La9
            goto Lbf
        La9:
            return r3
        Laa:
            r12 = move-exception
            goto Lb2
        Lac:
            java.lang.String r12 = "adQualityDataBuilder"
            kotlin.jvm.internal.s.o(r12)     // Catch: java.lang.Throwable -> Laa
            throw r8     // Catch: java.lang.Throwable -> Laa
        Lb2:
            na.b r2 = (na.b) r2
            r2.f(r8)
            throw r12
        Lb8:
            r12 = move-exception
            na.b r2 = (na.b) r2
            r2.f(r8)
            throw r12
        Lbf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzj(i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083 A[Catch: all -> 0x00c1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00c1, blocks: (B:27:0x007d, B:30:0x0083, B:33:0x008b, B:35:0x008f, B:37:0x00ab, B:39:0x00b4, B:41:0x00b8, B:44:0x00c3, B:45:0x00c6, B:46:0x00c7, B:47:0x00ca, B:48:0x00cb, B:49:0x00ce, B:50:0x00cf, B:52:0x00d3, B:54:0x00d9, B:56:0x00dd, B:58:0x00f9, B:59:0x0102, B:60:0x0105, B:61:0x0106, B:62:0x0109, B:63:0x010a, B:65:0x010e, B:68:0x0117, B:69:0x011a, B:70:0x011b, B:71:0x011e, B:72:0x011f, B:73:0x0122), top: B:80:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011f A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:27:0x007d, B:30:0x0083, B:33:0x008b, B:35:0x008f, B:37:0x00ab, B:39:0x00b4, B:41:0x00b8, B:44:0x00c3, B:45:0x00c6, B:46:0x00c7, B:47:0x00ca, B:48:0x00cb, B:49:0x00ce, B:50:0x00cf, B:52:0x00d3, B:54:0x00d9, B:56:0x00dd, B:58:0x00f9, B:59:0x0102, B:60:0x0105, B:61:0x0106, B:62:0x0109, B:63:0x010a, B:65:0x010e, B:68:0x0117, B:69:0x011a, B:70:0x011b, B:71:0x011e, B:72:0x011f, B:73:0x0122), top: B:80:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzk(i9.e r13) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzk(i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0096 A[Catch: all -> 0x00e9, TRY_ENTER, TryCatch #1 {all -> 0x00e9, blocks: (B:32:0x0090, B:35:0x0096, B:37:0x00a0, B:39:0x00ac, B:41:0x00b3, B:53:0x00eb, B:54:0x00ee, B:55:0x00ef, B:56:0x00f2, B:57:0x00f3, B:58:0x00f6, B:59:0x00f7, B:60:0x00fa), top: B:69:0x0090 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f7 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:32:0x0090, B:35:0x0096, B:37:0x00a0, B:39:0x00ac, B:41:0x00b3, B:53:0x00eb, B:54:0x00ee, B:55:0x00ef, B:56:0x00f2, B:57:0x00f3, B:58:0x00f6, B:59:0x00f7, B:60:0x00fa), top: B:69:0x0090 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzl(i9.e r15) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzl(i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[Catch: all -> 0x00f3, TRY_ENTER, TryCatch #0 {all -> 0x00f3, blocks: (B:31:0x0093, B:34:0x0099, B:36:0x00a3, B:38:0x00af, B:40:0x00b6, B:42:0x00bd, B:54:0x00f5, B:55:0x00f8, B:56:0x00f9, B:57:0x00fc, B:58:0x00fd, B:59:0x0100, B:60:0x0101, B:61:0x0104, B:62:0x0105, B:63:0x0108), top: B:70:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0105 A[Catch: all -> 0x00f3, TryCatch #0 {all -> 0x00f3, blocks: (B:31:0x0093, B:34:0x0099, B:36:0x00a3, B:38:0x00af, B:40:0x00b6, B:42:0x00bd, B:54:0x00f5, B:55:0x00f8, B:56:0x00f9, B:57:0x00fc, B:58:0x00fd, B:59:0x0100, B:60:0x0101, B:61:0x0104, B:62:0x0105, B:63:0x0108), top: B:70:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzm(i9.e r18) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzm(i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzn(i9.e r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.google.android.gms.internal.ads.zzfzv
            if (r0 == 0) goto L13
            r0 = r7
            com.google.android.gms.internal.ads.zzfzv r0 = (com.google.android.gms.internal.ads.zzfzv) r0
            int r1 = r0.zze
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zze = r1
            goto L18
        L13:
            com.google.android.gms.internal.ads.zzfzv r0 = new com.google.android.gms.internal.ads.zzfzv
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.zzc
            j9.a r1 = j9.a.f2417j
            int r2 = r0.zze
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r1 = r0.zza
            java.lang.Object r0 = r0.zzb
            na.a r0 = (na.a) r0
            com.bumptech.glide.d.p0(r7)
            goto L4e
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            com.bumptech.glide.d.p0(r7)
            na.a r7 = r6.zzb
            long r4 = java.lang.System.currentTimeMillis()
            r0.zzb = r7
            r0.zza = r4
            r0.zze = r3
            na.b r7 = (na.b) r7
            java.lang.Object r0 = r7.d(r0)
            if (r0 == r1) goto L6c
            r0 = r7
            r1 = r4
        L4e:
            r7 = 0
            com.google.android.gms.internal.ads.zzfyt r3 = r6.zzf     // Catch: java.lang.Throwable -> L5e
            if (r3 == 0) goto L60
            r3.zzs(r1)     // Catch: java.lang.Throwable -> L5e
            na.b r0 = (na.b) r0
            r0.f(r7)
            d9.r0 r7 = d9.r0.f1833a
            return r7
        L5e:
            r1 = move-exception
            goto L66
        L60:
            java.lang.String r1 = "adQualityDataBuilder"
            kotlin.jvm.internal.s.o(r1)     // Catch: java.lang.Throwable -> L5e
            throw r7     // Catch: java.lang.Throwable -> L5e
        L66:
            na.b r0 = (na.b) r0
            r0.f(r7)
            throw r1
        L6c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzn(i9.e):java.lang.Object");
    }
}
