.class public Lg0/e;
.super Lg0/d;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Ljava/lang/Object;

.field public volatile b:I

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Landroid/os/Handler;

.field public volatile f:Lg0/s;

.field public final g:Landroid/content/Context;

.field public final h:Ld0/c;

.field public volatile i:Lcom/google/android/gms/internal/play_billing/zzap;

.field public volatile j:Lg0/e0;

.field public k:Z

.field public l:I

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public final v:Lb4/c;

.field public final w:Z

.field public x:Ljava/util/concurrent/ExecutorService;

.field public final y:Ljava/lang/Long;

.field public final z:Lcom/google/android/gms/internal/play_billing/zzbo;


# direct methods
.method public constructor <init>(Lb4/c;Landroid/content/Context;Lg0/c;)V
    .locals 6

    .line 1
    const-string p3, "BillingClient"

    invoke-direct {p0}, Lg0/d;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lg0/e;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lg0/e;->b:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lg0/e;->e:Landroid/os/Handler;

    iput v0, p0, Lg0/e;->l:I

    new-instance v1, Ljava/util/Random;

    .line 2
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, p0, Lg0/e;->y:Ljava/lang/Long;

    .line 3
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbd;->zza()Lcom/google/android/gms/internal/play_billing/zzbo;

    move-result-object v3

    iput-object v3, p0, Lg0/e;->z:Lcom/google/android/gms/internal/play_billing/zzbo;

    const-string v3, "8.3.0"

    iput-object v3, p0, Lg0/e;->c:Ljava/lang/String;

    .line 4
    invoke-static {}, Lg0/e;->h()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lg0/e;->d:Ljava/lang/String;

    .line 5
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iput-object v5, p0, Lg0/e;->g:Landroid/content/Context;

    .line 6
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzjr;->zza()Lcom/google/android/gms/internal/play_billing/zzjp;

    move-result-object v5

    .line 7
    invoke-virtual {v5, v3}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzx(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;

    if-eqz v4, :cond_0

    .line 8
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzy(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;

    :cond_0
    iget-object v3, p0, Lg0/e;->g:Landroid/content/Context;

    .line 9
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzq(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 10
    invoke-virtual {v5, v1, v2}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzd(J)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 11
    invoke-virtual {v5, v0}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzw(Z)Lcom/google/android/gms/internal/play_billing/zzjp;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    invoke-virtual {v5, v1}, Lcom/google/android/gms/internal/play_billing/zzjp;->zza(I)Lcom/google/android/gms/internal/play_billing/zzjp;

    const-wide/32 v1, 0x3274082a

    .line 13
    invoke-virtual {v5, v1, v2}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzp(J)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 14
    invoke-static {v5, p2}, Lg0/e;->w(Lcom/google/android/gms/internal/play_billing/zzjp;Landroid/content/Context;)V

    :try_start_0
    iget-object p2, p0, Lg0/e;->g:Landroid/content/Context;

    .line 15
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p2

    iget-object v1, p0, Lg0/e;->g:Landroid/content/Context;

    .line 16
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 17
    invoke-virtual {p2, v1, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p2

    iget p2, p2, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 18
    invoke-virtual {v5, p2}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzb(I)Lcom/google/android/gms/internal/play_billing/zzjp;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    .line 19
    const-string v0, "Error getting app version code."

    .line 20
    invoke-static {p3, v0, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    :goto_0
    iget-object p2, p0, Lg0/e;->g:Landroid/content/Context;

    .line 22
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/zzjr;

    new-instance v1, Ld0/c;

    .line 23
    invoke-direct {v1, p2, v0}, Ld0/c;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/zzjr;)V

    iput-object v1, p0, Lg0/e;->h:Ld0/c;

    const-string p2, "Billing client should have a valid listener but the provided is null."

    .line 24
    invoke-static {p3, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p2, Lg0/s;

    iget-object p3, p0, Lg0/e;->g:Landroid/content/Context;

    const/4 v0, 0x0

    iget-object v1, p0, Lg0/e;->h:Ld0/c;

    .line 25
    invoke-direct {p2, p3, v0, v1}, Lg0/s;-><init>(Landroid/content/Context;Lg0/m;Ld0/c;)V

    iput-object p2, p0, Lg0/e;->f:Lg0/s;

    iput-object p1, p0, Lg0/e;->v:Lb4/c;

    iget-object p1, p0, Lg0/e;->g:Landroid/content/Context;

    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lb4/c;Landroid/content/Context;Lg0/m;Lg0/c;)V
    .locals 6

    .line 27
    invoke-direct {p0}, Lg0/d;-><init>()V

    new-instance p4, Ljava/lang/Object;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Lg0/e;->a:Ljava/lang/Object;

    const/4 p4, 0x0

    iput p4, p0, Lg0/e;->b:I

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lg0/e;->e:Landroid/os/Handler;

    iput p4, p0, Lg0/e;->l:I

    new-instance v0, Ljava/util/Random;

    .line 28
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, p0, Lg0/e;->y:Ljava/lang/Long;

    .line 29
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbd;->zza()Lcom/google/android/gms/internal/play_billing/zzbo;

    move-result-object v2

    iput-object v2, p0, Lg0/e;->z:Lcom/google/android/gms/internal/play_billing/zzbo;

    const-string v2, "8.3.0"

    iput-object v2, p0, Lg0/e;->c:Ljava/lang/String;

    .line 30
    invoke-static {}, Lg0/e;->h()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lg0/e;->d:Ljava/lang/String;

    .line 31
    const-string v4, "BillingClient"

    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iput-object v5, p0, Lg0/e;->g:Landroid/content/Context;

    .line 32
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzjr;->zza()Lcom/google/android/gms/internal/play_billing/zzjp;

    move-result-object v5

    .line 33
    invoke-virtual {v5, v2}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzx(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;

    if-eqz v3, :cond_0

    .line 34
    invoke-virtual {v5, v3}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzy(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;

    :cond_0
    iget-object v2, p0, Lg0/e;->g:Landroid/content/Context;

    .line 35
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v2}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzq(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 36
    invoke-virtual {v5, v0, v1}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzd(J)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 37
    invoke-virtual {v5, p4}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzw(Z)Lcom/google/android/gms/internal/play_billing/zzjp;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 38
    invoke-virtual {v5, v0}, Lcom/google/android/gms/internal/play_billing/zzjp;->zza(I)Lcom/google/android/gms/internal/play_billing/zzjp;

    const-wide/32 v0, 0x3274082a

    .line 39
    invoke-virtual {v5, v0, v1}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzp(J)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 40
    invoke-static {v5, p2}, Lg0/e;->w(Lcom/google/android/gms/internal/play_billing/zzjp;Landroid/content/Context;)V

    :try_start_0
    iget-object p2, p0, Lg0/e;->g:Landroid/content/Context;

    .line 41
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p2

    iget-object v0, p0, Lg0/e;->g:Landroid/content/Context;

    .line 42
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    .line 43
    invoke-virtual {p2, v0, p4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p2

    iget p2, p2, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 44
    invoke-virtual {v5, p2}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzb(I)Lcom/google/android/gms/internal/play_billing/zzjp;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    .line 45
    const-string v0, "Error getting app version code."

    .line 46
    invoke-static {v4, v0, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    :goto_0
    iget-object p2, p0, Lg0/e;->g:Landroid/content/Context;

    .line 48
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/zzjr;

    new-instance v1, Ld0/c;

    .line 49
    invoke-direct {v1, p2, v0}, Ld0/c;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/zzjr;)V

    iput-object v1, p0, Lg0/e;->h:Ld0/c;

    if-nez p3, :cond_1

    .line 50
    const-string p2, "Billing client should have a valid listener but the provided is null."

    .line 51
    invoke-static {v4, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    new-instance p2, Lg0/s;

    iget-object v0, p0, Lg0/e;->g:Landroid/content/Context;

    iget-object v1, p0, Lg0/e;->h:Ld0/c;

    .line 52
    invoke-direct {p2, v0, p3, v1}, Lg0/s;-><init>(Landroid/content/Context;Lg0/m;Ld0/c;)V

    iput-object p2, p0, Lg0/e;->f:Lg0/s;

    iput-object p1, p0, Lg0/e;->v:Lb4/c;

    iput-boolean p4, p0, Lg0/e;->w:Z

    iget-object p1, p0, Lg0/e;->g:Landroid/content/Context;

    .line 53
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    return-void
.end method

.method public static f(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;
    .locals 2

    .line 1
    :try_start_0
    invoke-interface {p5, p0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    long-to-double p1, p1

    .line 6
    new-instance p5, Lg0/y;

    .line 7
    .line 8
    invoke-direct {p5, p0, p3}, Lg0/y;-><init>(Ljava/util/concurrent/Future;Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    const-wide v0, 0x3fee666666666666L    # 0.95

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    mul-double/2addr p1, v0

    .line 17
    double-to-long p1, p1

    .line 18
    invoke-virtual {p4, p5, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    const-string p1, "BillingClient"

    .line 24
    .line 25
    const-string p2, "Async task throws exception!"

    .line 26
    .line 27
    invoke-static {p1, p2, p0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    return-object p0
.end method

.method public static h()Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "com.android.billingclient.ktx.BuildConfig"

    .line 3
    .line 4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "VERSION_NAME"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    return-object v1

    .line 21
    :catch_0
    return-object v0
.end method

.method public static j(Lg0/e;I)V
    .locals 7

    .line 1
    if-nez p1, :cond_7

    .line 2
    .line 3
    iget-object p1, p0, Lg0/e;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget v0, p0, Lg0/e;->b:I

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    monitor-exit p1

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    goto :goto_3

    .line 15
    :cond_0
    const/4 v0, 0x2

    .line 16
    invoke-virtual {p0, v0}, Lg0/e;->r(I)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lg0/e;->f:Lg0/s;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Lg0/e;->f:Lg0/s;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-object v1, v2

    .line 28
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    if-eqz v1, :cond_6

    .line 30
    .line 31
    iget-boolean p0, p0, Lg0/e;->u:Z

    .line 32
    .line 33
    new-instance p1, Landroid/content/IntentFilter;

    .line 34
    .line 35
    const-string v3, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 36
    .line 37
    invoke-direct {p1, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, Landroid/content/IntentFilter;

    .line 41
    .line 42
    const-string v4, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 43
    .line 44
    invoke-direct {v3, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v4, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iput-boolean p0, v1, Lg0/s;->f:Z

    .line 53
    .line 54
    iget-object p0, v1, Lg0/s;->e:Lg0/r;

    .line 55
    .line 56
    iget-object v4, v1, Lg0/s;->a:Landroid/content/Context;

    .line 57
    .line 58
    invoke-virtual {p0, v4, v3}, Lg0/r;->a(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 59
    .line 60
    .line 61
    iget-boolean p0, v1, Lg0/s;->f:Z

    .line 62
    .line 63
    if-eqz p0, :cond_5

    .line 64
    .line 65
    iget-object p0, v1, Lg0/s;->d:Lg0/r;

    .line 66
    .line 67
    monitor-enter p0

    .line 68
    :try_start_1
    iget-boolean v1, p0, Lg0/r;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    monitor-exit p0

    .line 73
    return-void

    .line 74
    :cond_2
    :try_start_2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 75
    .line 76
    const-string v3, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST"

    .line 77
    .line 78
    const/16 v5, 0x21

    .line 79
    .line 80
    const/4 v6, 0x1

    .line 81
    if-lt v1, v5, :cond_4

    .line 82
    .line 83
    iget-boolean v1, p0, Lg0/r;->b:Z

    .line 84
    .line 85
    if-eq v6, v1, :cond_3

    .line 86
    .line 87
    const/4 v0, 0x4

    .line 88
    :cond_3
    invoke-static {v4, p0, p1, v0}, Lcom/google/android/gms/internal/ads/b;->C(Landroid/content/Context;Lg0/r;Landroid/content/IntentFilter;I)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :catchall_1
    move-exception p1

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    invoke-virtual {v4, p0, p1, v3, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 95
    .line 96
    .line 97
    :goto_1
    iput-boolean v6, p0, Lg0/r;->a:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 98
    .line 99
    monitor-exit p0

    .line 100
    return-void

    .line 101
    :goto_2
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 102
    throw p1

    .line 103
    :cond_5
    iget-object p0, v1, Lg0/s;->d:Lg0/r;

    .line 104
    .line 105
    invoke-virtual {p0, v4, p1}, Lg0/r;->a(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 106
    .line 107
    .line 108
    :cond_6
    return-void

    .line 109
    :goto_3
    :try_start_4
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 110
    throw p0

    .line 111
    :cond_7
    const/4 p1, 0x0

    .line 112
    invoke-virtual {p0, p1}, Lg0/e;->r(I)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public static final w(Lcom/google/android/gms/internal/play_billing/zzjp;Landroid/content/Context;)V
    .locals 4

    .line 1
    :try_start_0
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/app/ActivityManager;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroid/app/ActivityManager$MemoryInfo;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    .line 17
    .line 18
    .line 19
    iget-wide v0, v0, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    .line 20
    .line 21
    const-wide/32 v2, 0x100000

    .line 22
    .line 23
    .line 24
    div-long/2addr v0, v2

    .line 25
    long-to-int p1, v0

    .line 26
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzv(I)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 27
    .line 28
    .line 29
    sget-object p1, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzr(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 32
    .line 33
    .line 34
    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzu(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 37
    .line 38
    .line 39
    sget-object p1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzt(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 42
    .line 43
    .line 44
    sget-object p1, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzs(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/zzjp;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void

    .line 50
    :catch_0
    move-exception p0

    .line 51
    const-string p1, "BillingClient"

    .line 52
    .line 53
    const-string v0, "Runtime error while populating device info."

    .line 54
    .line 55
    invoke-static {p1, v0, p0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final A(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;Ljava/lang/String;JZ)V
    .locals 4

    .line 1
    const-string v1, "Unable to log."

    .line 2
    .line 3
    const-string v2, "BillingClient"

    .line 4
    .line 5
    :try_start_0
    sget v0, Lg0/q0;->a:I

    .line 6
    .line 7
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    invoke-static {p1, v3, p2, p3, v0}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 11
    .line 12
    .line 13
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    :try_start_1
    iget-object p1, p0, Lg0/e;->h:Ld0/c;

    .line 15
    .line 16
    iget p3, p0, Lg0/e;->l:I

    .line 17
    .line 18
    invoke-virtual/range {p1 .. p6}, Ld0/c;->u(Lcom/google/android/gms/internal/play_billing/zziw;IJZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    move-object p1, v0

    .line 24
    :try_start_2
    invoke-static {v2, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void

    .line 28
    :catchall_1
    move-exception v0

    .line 29
    move-object p1, v0

    .line 30
    invoke-static {v2, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final B(Lg0/h;)V
    .locals 1

    .line 1
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Lg0/x;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Lg0/x;-><init>(Lg0/e;Lg0/h;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lg0/e;->e:Landroid/os/Handler;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public a(Lg0/a;Lg0/b;)V
    .locals 6

    .line 1
    new-instance v0, Lg0/v;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lg0/v;-><init>(Lg0/e;Lg0/b;Lg0/a;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lg0/w;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lg0/w;-><init>(Lg0/e;Lg0/b;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lg0/e;->e:Landroid/os/Handler;

    .line 18
    .line 19
    :goto_0
    move-object v4, p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance p1, Landroid/os/Handler;

    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {p1, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    invoke-virtual {p0}, Lg0/e;->e()Ljava/util/concurrent/ExecutorService;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    const-wide/16 v1, 0x7530

    .line 36
    .line 37
    invoke-static/range {v0 .. v5}, Lg0/e;->f(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-nez p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Lg0/e;->m()Lg0/h;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzy:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 48
    .line 49
    const/4 v1, 0x3

    .line 50
    invoke-virtual {p0, v1, v0, p1}, Lg0/e;->x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 51
    .line 52
    .line 53
    check-cast p2, Ln4/c;

    .line 54
    .line 55
    invoke-virtual {p2, p1}, Ln4/c;->a(Lg0/h;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void
.end method

.method public b(Landroid/app/Activity;Lg0/g;)Lg0/h;
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v5, p2

    .line 4
    .line 5
    new-instance v0, Ljava/util/Random;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    iget-object v0, v1, Lg0/e;->f:Lg0/s;

    .line 15
    .line 16
    if-eqz v0, :cond_44

    .line 17
    .line 18
    iget-object v0, v1, Lg0/e;->f:Lg0/s;

    .line 19
    .line 20
    iget-object v0, v0, Lg0/s;->b:Lg0/m;

    .line 21
    .line 22
    if-eqz v0, :cond_44

    .line 23
    .line 24
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    const-string v4, "BillingClient"

    .line 28
    .line 29
    const-string v0, "Reconnection failed with result: "

    .line 30
    .line 31
    const-string v6, "Reconnection succeeded with result: "

    .line 32
    .line 33
    const/4 v8, 0x1

    .line 34
    :try_start_0
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 35
    .line 36
    const/16 v10, 0x1d

    .line 37
    .line 38
    if-ge v9, v10, :cond_0

    .line 39
    .line 40
    const-wide/16 v9, 0x0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const-wide/16 v9, 0xbb8

    .line 44
    .line 45
    :goto_0
    invoke-virtual {v1, v8}, Lg0/e;->n(I)Lcom/google/android/gms/internal/play_billing/zzdc;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    sget-object v12, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 50
    .line 51
    invoke-interface {v11, v9, v10, v12}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    check-cast v9, Lg0/h;

    .line 56
    .line 57
    iget v9, v9, Lg0/h;->a:I

    .line 58
    .line 59
    if-nez v9, :cond_1

    .line 60
    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v4, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :catch_0
    move-exception v0

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    new-instance v6, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {v4, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :goto_1
    instance-of v6, v0, Ljava/lang/InterruptedException;

    .line 96
    .line 97
    if-eqz v6, :cond_2

    .line 98
    .line 99
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    invoke-virtual {v6}, Ljava/lang/Thread;->interrupt()V

    .line 104
    .line 105
    .line 106
    :cond_2
    const-string v6, "Error during reconnection attempt: "

    .line 107
    .line 108
    invoke-static {v4, v6, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    :goto_2
    invoke-virtual {v1}, Lg0/e;->v()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-nez v0, :cond_3

    .line 116
    .line 117
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzb:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 118
    .line 119
    sget-object v4, Lg0/s0;->i:Lg0/h;

    .line 120
    .line 121
    invoke-virtual {v1, v0, v4, v2, v3}, Lg0/e;->y(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;J)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v4}, Lg0/e;->B(Lg0/h;)V

    .line 125
    .line 126
    .line 127
    return-object v4

    .line 128
    :cond_3
    iget-object v4, v1, Lg0/e;->a:Ljava/lang/Object;

    .line 129
    .line 130
    monitor-enter v4

    .line 131
    :try_start_1
    iget-object v0, v1, Lg0/e;->j:Lg0/e0;

    .line 132
    .line 133
    const/4 v6, 0x0

    .line 134
    if-eqz v0, :cond_5

    .line 135
    .line 136
    iget-object v0, v1, Lg0/e;->j:Lg0/e0;

    .line 137
    .line 138
    iget v0, v0, Lg0/e0;->m:I

    .line 139
    .line 140
    if-lez v0, :cond_4

    .line 141
    .line 142
    move v0, v8

    .line 143
    goto :goto_3

    .line 144
    :cond_4
    move v0, v6

    .line 145
    :goto_3
    move/from16 v29, v6

    .line 146
    .line 147
    move v6, v0

    .line 148
    move/from16 v0, v29

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :catchall_0
    move-exception v0

    .line 152
    goto/16 :goto_29

    .line 153
    .line 154
    :cond_5
    move v0, v6

    .line 155
    :goto_4
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 156
    new-instance v4, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    iget-object v9, v5, Lg0/g;->d:Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 164
    .line 165
    .line 166
    iget-object v9, v5, Lg0/g;->c:Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 167
    .line 168
    const/4 v10, 0x0

    .line 169
    invoke-static {v4, v10}, Lcom/google/android/gms/internal/play_billing/zzcb;->zza(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v11

    .line 173
    check-cast v11, Lcom/android/billingclient/api/SkuDetails;

    .line 174
    .line 175
    invoke-static {v9, v10}, Lcom/google/android/gms/internal/play_billing/zzcb;->zza(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v12

    .line 179
    check-cast v12, Lg0/f;

    .line 180
    .line 181
    if-eqz v11, :cond_6

    .line 182
    .line 183
    iget-object v13, v11, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 184
    .line 185
    const-string v14, "productId"

    .line 186
    .line 187
    invoke-virtual {v13, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v13

    .line 191
    iget-object v14, v11, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 192
    .line 193
    const-string v15, "type"

    .line 194
    .line 195
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v14

    .line 199
    move-object/from16 v21, v13

    .line 200
    .line 201
    move-object v13, v14

    .line 202
    goto :goto_5

    .line 203
    :cond_6
    iget-object v13, v12, Lg0/f;->a:Lg0/k;

    .line 204
    .line 205
    iget-object v14, v13, Lg0/k;->c:Ljava/lang/String;

    .line 206
    .line 207
    iget-object v13, v13, Lg0/k;->d:Ljava/lang/String;

    .line 208
    .line 209
    move-object/from16 v21, v14

    .line 210
    .line 211
    :goto_5
    const-string v14, "subs"

    .line 212
    .line 213
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v14

    .line 217
    if-eqz v14, :cond_7

    .line 218
    .line 219
    iget-boolean v14, v1, Lg0/e;->k:Z

    .line 220
    .line 221
    if-eqz v14, :cond_8

    .line 222
    .line 223
    :cond_7
    move-wide/from16 v19, v2

    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_8
    const-string v0, "BillingClient"

    .line 227
    .line 228
    const-string v4, "Current client doesn\'t support subscriptions."

    .line 229
    .line 230
    invoke-static {v0, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    move-wide v4, v2

    .line 234
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzi:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 235
    .line 236
    sget-object v3, Lg0/s0;->k:Lg0/h;

    .line 237
    .line 238
    invoke-virtual/range {v1 .. v6}, Lg0/e;->z(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;JZ)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 242
    .line 243
    .line 244
    return-object v3

    .line 245
    :goto_6
    iget-object v2, v5, Lg0/g;->b:Lb4/c;

    .line 246
    .line 247
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    iget-boolean v2, v5, Lg0/g;->a:Z

    .line 251
    .line 252
    if-nez v2, :cond_9

    .line 253
    .line 254
    iget-object v2, v5, Lg0/g;->c:Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 255
    .line 256
    if-eqz v2, :cond_a

    .line 257
    .line 258
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    move v14, v0

    .line 263
    :goto_7
    if-ge v14, v3, :cond_a

    .line 264
    .line 265
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v15

    .line 269
    check-cast v15, Lg0/f;

    .line 270
    .line 271
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    .line 273
    .line 274
    add-int/lit8 v14, v14, 0x1

    .line 275
    .line 276
    goto :goto_7

    .line 277
    :cond_9
    iget-boolean v2, v1, Lg0/e;->m:Z

    .line 278
    .line 279
    if-nez v2, :cond_a

    .line 280
    .line 281
    const-string v0, "BillingClient"

    .line 282
    .line 283
    const-string v2, "Current client doesn\'t support extra params for buy intent."

    .line 284
    .line 285
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzr:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 289
    .line 290
    sget-object v3, Lg0/s0;->e:Lg0/h;

    .line 291
    .line 292
    move-wide/from16 v4, v19

    .line 293
    .line 294
    invoke-virtual/range {v1 .. v6}, Lg0/e;->z(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;JZ)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 298
    .line 299
    .line 300
    return-object v3

    .line 301
    :cond_a
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    if-le v2, v8, :cond_b

    .line 306
    .line 307
    iget-boolean v2, v1, Lg0/e;->q:Z

    .line 308
    .line 309
    if-nez v2, :cond_b

    .line 310
    .line 311
    const-string v0, "BillingClient"

    .line 312
    .line 313
    const-string v2, "Current client doesn\'t support multi-item purchases."

    .line 314
    .line 315
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzs:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 319
    .line 320
    sget-object v3, Lg0/s0;->l:Lg0/h;

    .line 321
    .line 322
    move-wide/from16 v4, v19

    .line 323
    .line 324
    invoke-virtual/range {v1 .. v6}, Lg0/e;->z(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;JZ)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 328
    .line 329
    .line 330
    return-object v3

    .line 331
    :cond_b
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    if-nez v2, :cond_c

    .line 336
    .line 337
    iget-boolean v2, v1, Lg0/e;->r:Z

    .line 338
    .line 339
    if-nez v2, :cond_c

    .line 340
    .line 341
    const-string v0, "BillingClient"

    .line 342
    .line 343
    const-string v2, "Current client doesn\'t support purchases with ProductDetails."

    .line 344
    .line 345
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzt:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 349
    .line 350
    sget-object v3, Lg0/s0;->n:Lg0/h;

    .line 351
    .line 352
    move-wide/from16 v4, v19

    .line 353
    .line 354
    invoke-virtual/range {v1 .. v6}, Lg0/e;->z(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;JZ)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 358
    .line 359
    .line 360
    return-object v3

    .line 361
    :cond_c
    const-string v2, "packageName"

    .line 362
    .line 363
    const-string v3, "."

    .line 364
    .line 365
    const-string v14, "play_pass_subs"

    .line 366
    .line 367
    iget-object v15, v5, Lg0/g;->c:Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 368
    .line 369
    invoke-virtual {v15}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 370
    .line 371
    .line 372
    move-result v15

    .line 373
    if-eqz v15, :cond_d

    .line 374
    .line 375
    sget-object v2, Lg0/s0;->h:Lg0/h;

    .line 376
    .line 377
    :goto_8
    move-object v3, v2

    .line 378
    move/from16 v23, v6

    .line 379
    .line 380
    move-object/from16 v24, v9

    .line 381
    .line 382
    goto/16 :goto_e

    .line 383
    .line 384
    :cond_d
    iget-object v15, v5, Lg0/g;->c:Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 385
    .line 386
    const/4 v8, 0x0

    .line 387
    invoke-interface {v15, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v15

    .line 391
    check-cast v15, Lg0/f;

    .line 392
    .line 393
    const/16 v17, 0x1

    .line 394
    .line 395
    move/from16 v8, v17

    .line 396
    .line 397
    :goto_9
    iget-object v10, v5, Lg0/g;->c:Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 398
    .line 399
    invoke-virtual {v10}, Ljava/util/AbstractCollection;->size()I

    .line 400
    .line 401
    .line 402
    move-result v10

    .line 403
    if-ge v8, v10, :cond_f

    .line 404
    .line 405
    iget-object v10, v5, Lg0/g;->c:Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 406
    .line 407
    invoke-interface {v10, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v10

    .line 411
    check-cast v10, Lg0/f;

    .line 412
    .line 413
    iget-object v0, v10, Lg0/f;->a:Lg0/k;

    .line 414
    .line 415
    iget-object v0, v0, Lg0/k;->d:Ljava/lang/String;

    .line 416
    .line 417
    iget-object v1, v15, Lg0/f;->a:Lg0/k;

    .line 418
    .line 419
    iget-object v1, v1, Lg0/k;->d:Ljava/lang/String;

    .line 420
    .line 421
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v0

    .line 425
    if-nez v0, :cond_e

    .line 426
    .line 427
    iget-object v0, v10, Lg0/f;->a:Lg0/k;

    .line 428
    .line 429
    iget-object v0, v0, Lg0/k;->d:Ljava/lang/String;

    .line 430
    .line 431
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result v0

    .line 435
    if-nez v0, :cond_e

    .line 436
    .line 437
    const-string v0, "All products should have same ProductType."

    .line 438
    .line 439
    const/4 v1, 0x5

    .line 440
    invoke-static {v1, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    goto :goto_8

    .line 445
    :cond_e
    add-int/lit8 v8, v8, 0x1

    .line 446
    .line 447
    const/4 v0, 0x0

    .line 448
    move-object/from16 v1, p0

    .line 449
    .line 450
    goto :goto_9

    .line 451
    :cond_f
    iget-object v0, v15, Lg0/f;->a:Lg0/k;

    .line 452
    .line 453
    iget-object v1, v0, Lg0/k;->b:Lorg/json/JSONObject;

    .line 454
    .line 455
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    new-instance v8, Ljava/util/HashMap;

    .line 460
    .line 461
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 462
    .line 463
    .line 464
    new-instance v10, Ljava/util/HashSet;

    .line 465
    .line 466
    invoke-direct {v10}, Ljava/util/HashSet;-><init>()V

    .line 467
    .line 468
    .line 469
    move/from16 v23, v6

    .line 470
    .line 471
    iget-object v6, v5, Lg0/g;->c:Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 472
    .line 473
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 474
    .line 475
    .line 476
    move-result v5

    .line 477
    move-object/from16 v24, v9

    .line 478
    .line 479
    const/4 v9, 0x0

    .line 480
    :goto_a
    if-ge v9, v5, :cond_15

    .line 481
    .line 482
    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v25

    .line 486
    move/from16 v26, v5

    .line 487
    .line 488
    move-object/from16 v5, v25

    .line 489
    .line 490
    check-cast v5, Lg0/f;

    .line 491
    .line 492
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 493
    .line 494
    .line 495
    move-object/from16 v25, v6

    .line 496
    .line 497
    iget-object v6, v5, Lg0/f;->a:Lg0/k;

    .line 498
    .line 499
    move/from16 v27, v9

    .line 500
    .line 501
    iget-object v9, v6, Lg0/k;->h:Ljava/util/ArrayList;

    .line 502
    .line 503
    move-object/from16 v28, v9

    .line 504
    .line 505
    iget-object v9, v6, Lg0/k;->c:Ljava/lang/String;

    .line 506
    .line 507
    if-eqz v28, :cond_10

    .line 508
    .line 509
    move-object/from16 v28, v10

    .line 510
    .line 511
    iget-object v10, v5, Lg0/f;->b:Ljava/lang/String;

    .line 512
    .line 513
    if-nez v10, :cond_11

    .line 514
    .line 515
    new-instance v0, Ljava/lang/StringBuilder;

    .line 516
    .line 517
    const-string v1, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: "

    .line 518
    .line 519
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    const/4 v1, 0x5

    .line 530
    invoke-static {v1, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    :goto_b
    move-object v3, v2

    .line 535
    goto/16 :goto_e

    .line 536
    .line 537
    :cond_10
    move-object/from16 v28, v10

    .line 538
    .line 539
    :cond_11
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v10

    .line 543
    if-eqz v10, :cond_12

    .line 544
    .line 545
    new-instance v0, Ljava/lang/StringBuilder;

    .line 546
    .line 547
    const-string v1, "ProductId can not be duplicated. Invalid product id: "

    .line 548
    .line 549
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    const/4 v1, 0x5

    .line 563
    invoke-static {v1, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 564
    .line 565
    .line 566
    move-result-object v2

    .line 567
    goto :goto_b

    .line 568
    :cond_12
    invoke-virtual {v8, v9, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    iget-object v5, v0, Lg0/k;->d:Ljava/lang/String;

    .line 572
    .line 573
    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v5

    .line 577
    if-nez v5, :cond_14

    .line 578
    .line 579
    iget-object v5, v6, Lg0/k;->d:Ljava/lang/String;

    .line 580
    .line 581
    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    move-result v5

    .line 585
    if-nez v5, :cond_14

    .line 586
    .line 587
    iget-object v5, v6, Lg0/k;->b:Lorg/json/JSONObject;

    .line 588
    .line 589
    invoke-virtual {v5, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v5

    .line 593
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 594
    .line 595
    .line 596
    move-result v5

    .line 597
    if-eqz v5, :cond_13

    .line 598
    .line 599
    goto :goto_c

    .line 600
    :cond_13
    const-string v0, "All products must have the same package name."

    .line 601
    .line 602
    const/4 v1, 0x5

    .line 603
    invoke-static {v1, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 604
    .line 605
    .line 606
    move-result-object v2

    .line 607
    goto :goto_b

    .line 608
    :cond_14
    :goto_c
    add-int/lit8 v9, v27, 0x1

    .line 609
    .line 610
    move-object/from16 v6, v25

    .line 611
    .line 612
    move/from16 v5, v26

    .line 613
    .line 614
    move-object/from16 v10, v28

    .line 615
    .line 616
    goto/16 :goto_a

    .line 617
    .line 618
    :cond_15
    move-object/from16 v28, v10

    .line 619
    .line 620
    invoke-virtual/range {v28 .. v28}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 621
    .line 622
    .line 623
    move-result-object v1

    .line 624
    :cond_16
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 625
    .line 626
    .line 627
    move-result v2

    .line 628
    if-eqz v2, :cond_17

    .line 629
    .line 630
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v2

    .line 634
    check-cast v2, Ljava/lang/String;

    .line 635
    .line 636
    invoke-virtual {v8, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 637
    .line 638
    .line 639
    move-result v5

    .line 640
    if-eqz v5, :cond_16

    .line 641
    .line 642
    invoke-virtual {v8, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    check-cast v0, Lg0/f;

    .line 647
    .line 648
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 649
    .line 650
    .line 651
    new-instance v0, Ljava/lang/StringBuilder;

    .line 652
    .line 653
    const-string v1, "OldProductId must not be one of the products to be purchased. Invalid old product id: "

    .line 654
    .line 655
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 656
    .line 657
    .line 658
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 659
    .line 660
    .line 661
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 662
    .line 663
    .line 664
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v0

    .line 668
    const/4 v1, 0x5

    .line 669
    invoke-static {v1, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 670
    .line 671
    .line 672
    move-result-object v2

    .line 673
    goto/16 :goto_b

    .line 674
    .line 675
    :cond_17
    iget-object v0, v0, Lg0/k;->i:Ljava/util/ArrayList;

    .line 676
    .line 677
    iget-object v1, v15, Lg0/f;->b:Ljava/lang/String;

    .line 678
    .line 679
    if-eqz v1, :cond_1a

    .line 680
    .line 681
    if-eqz v0, :cond_1a

    .line 682
    .line 683
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 684
    .line 685
    .line 686
    move-result v2

    .line 687
    const/4 v8, 0x0

    .line 688
    :cond_18
    if-ge v8, v2, :cond_19

    .line 689
    .line 690
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v3

    .line 694
    add-int/lit8 v8, v8, 0x1

    .line 695
    .line 696
    check-cast v3, Lg0/j;

    .line 697
    .line 698
    iget-object v5, v3, Lg0/j;->a:Ljava/lang/String;

    .line 699
    .line 700
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    move-result v5

    .line 704
    if-eqz v5, :cond_18

    .line 705
    .line 706
    goto :goto_d

    .line 707
    :cond_19
    const/4 v3, 0x0

    .line 708
    :goto_d
    if-eqz v3, :cond_1a

    .line 709
    .line 710
    iget-object v0, v3, Lg0/j;->d:Lb4/c;

    .line 711
    .line 712
    if-eqz v0, :cond_1a

    .line 713
    .line 714
    const-string v0, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay."

    .line 715
    .line 716
    const/4 v1, 0x5

    .line 717
    invoke-static {v1, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 718
    .line 719
    .line 720
    move-result-object v2

    .line 721
    goto/16 :goto_b

    .line 722
    .line 723
    :cond_1a
    sget-object v2, Lg0/s0;->h:Lg0/h;

    .line 724
    .line 725
    goto/16 :goto_b

    .line 726
    .line 727
    :goto_e
    sget-object v0, Lg0/s0;->h:Lg0/h;

    .line 728
    .line 729
    if-eq v3, v0, :cond_1b

    .line 730
    .line 731
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzbd:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 732
    .line 733
    move-object/from16 v1, p0

    .line 734
    .line 735
    move-wide/from16 v4, v19

    .line 736
    .line 737
    move/from16 v6, v23

    .line 738
    .line 739
    invoke-virtual/range {v1 .. v6}, Lg0/e;->z(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;JZ)V

    .line 740
    .line 741
    .line 742
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 743
    .line 744
    .line 745
    return-object v3

    .line 746
    :cond_1b
    move-object/from16 v1, p0

    .line 747
    .line 748
    move/from16 v6, v23

    .line 749
    .line 750
    iget-boolean v0, v1, Lg0/e;->m:Z

    .line 751
    .line 752
    if-eqz v0, :cond_3c

    .line 753
    .line 754
    iget-boolean v9, v1, Lg0/e;->n:Z

    .line 755
    .line 756
    iget-boolean v10, v1, Lg0/e;->s:Z

    .line 757
    .line 758
    iget-object v0, v1, Lg0/e;->v:Lb4/c;

    .line 759
    .line 760
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 761
    .line 762
    .line 763
    iget-object v0, v1, Lg0/e;->v:Lb4/c;

    .line 764
    .line 765
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 766
    .line 767
    .line 768
    move-object v14, v13

    .line 769
    iget-boolean v13, v1, Lg0/e;->w:Z

    .line 770
    .line 771
    move-object v0, v14

    .line 772
    iget-object v14, v1, Lg0/e;->c:Ljava/lang/String;

    .line 773
    .line 774
    iget-object v15, v1, Lg0/e;->d:Ljava/lang/String;

    .line 775
    .line 776
    iget-object v2, v1, Lg0/e;->y:Ljava/lang/Long;

    .line 777
    .line 778
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 779
    .line 780
    .line 781
    move-result-wide v2

    .line 782
    iget-object v5, v1, Lg0/e;->g:Landroid/content/Context;

    .line 783
    .line 784
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object v18

    .line 788
    move-object v5, v11

    .line 789
    const/4 v11, 0x1

    .line 790
    move-object v8, v12

    .line 791
    const/4 v12, 0x1

    .line 792
    move-object/from16 v23, v0

    .line 793
    .line 794
    move-wide/from16 v16, v2

    .line 795
    .line 796
    move-object v3, v8

    .line 797
    move-object/from16 v0, v24

    .line 798
    .line 799
    const/4 v2, 0x1

    .line 800
    const/16 v22, 0x0

    .line 801
    .line 802
    move-object/from16 v8, p2

    .line 803
    .line 804
    invoke-static/range {v8 .. v20}, Lcom/google/android/gms/internal/play_billing/zzc;->zzf(Lg0/g;ZZZZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;J)Landroid/os/Bundle;

    .line 805
    .line 806
    .line 807
    move-result-object v9

    .line 808
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 809
    .line 810
    .line 811
    move-result v8

    .line 812
    if-nez v8, :cond_27

    .line 813
    .line 814
    new-instance v8, Ljava/util/ArrayList;

    .line 815
    .line 816
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 817
    .line 818
    .line 819
    new-instance v10, Ljava/util/ArrayList;

    .line 820
    .line 821
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 822
    .line 823
    .line 824
    new-instance v11, Ljava/util/ArrayList;

    .line 825
    .line 826
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 827
    .line 828
    .line 829
    new-instance v12, Ljava/util/ArrayList;

    .line 830
    .line 831
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 832
    .line 833
    .line 834
    new-instance v13, Ljava/util/ArrayList;

    .line 835
    .line 836
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 840
    .line 841
    .line 842
    move-result v14

    .line 843
    move/from16 v24, v2

    .line 844
    .line 845
    const/4 v2, 0x0

    .line 846
    const/4 v15, 0x0

    .line 847
    const/16 v16, 0x0

    .line 848
    .line 849
    const/16 v17, 0x0

    .line 850
    .line 851
    const/16 v18, 0x0

    .line 852
    .line 853
    :goto_f
    if-ge v2, v14, :cond_1f

    .line 854
    .line 855
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 856
    .line 857
    .line 858
    move-result-object v25

    .line 859
    add-int/lit8 v2, v2, 0x1

    .line 860
    .line 861
    move/from16 v26, v2

    .line 862
    .line 863
    move-object/from16 v2, v25

    .line 864
    .line 865
    check-cast v2, Lcom/android/billingclient/api/SkuDetails;

    .line 866
    .line 867
    move/from16 v25, v6

    .line 868
    .line 869
    iget-object v6, v2, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 870
    .line 871
    move/from16 v27, v14

    .line 872
    .line 873
    const-string v14, "skuDetailsToken"

    .line 874
    .line 875
    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 876
    .line 877
    .line 878
    move-result-object v6

    .line 879
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 880
    .line 881
    .line 882
    move-result v6

    .line 883
    if-nez v6, :cond_1c

    .line 884
    .line 885
    iget-object v6, v2, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 886
    .line 887
    const-string v14, "skuDetailsToken"

    .line 888
    .line 889
    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v6

    .line 893
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 894
    .line 895
    .line 896
    :cond_1c
    iget-object v6, v2, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 897
    .line 898
    const-string v14, "offerIdToken"

    .line 899
    .line 900
    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 901
    .line 902
    .line 903
    move-result-object v14

    .line 904
    invoke-virtual {v14}, Ljava/lang/String;->isEmpty()Z

    .line 905
    .line 906
    .line 907
    move-result v28

    .line 908
    if-eqz v28, :cond_1d

    .line 909
    .line 910
    const-string v14, "offer_id_token"

    .line 911
    .line 912
    invoke-virtual {v6, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 913
    .line 914
    .line 915
    move-result-object v14

    .line 916
    :cond_1d
    iget-object v6, v2, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 917
    .line 918
    move/from16 v28, v15

    .line 919
    .line 920
    const-string v15, "offer_id"

    .line 921
    .line 922
    invoke-virtual {v6, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 923
    .line 924
    .line 925
    move-result-object v6

    .line 926
    iget-object v15, v2, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 927
    .line 928
    const-string v7, "offer_type"

    .line 929
    .line 930
    invoke-virtual {v15, v7}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 931
    .line 932
    .line 933
    move-result v7

    .line 934
    iget-object v2, v2, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 935
    .line 936
    const-string v15, "serializedDocid"

    .line 937
    .line 938
    invoke-virtual {v2, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 939
    .line 940
    .line 941
    move-result-object v2

    .line 942
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 943
    .line 944
    .line 945
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 946
    .line 947
    .line 948
    move-result v14

    .line 949
    xor-int/lit8 v14, v14, 0x1

    .line 950
    .line 951
    or-int v15, v28, v14

    .line 952
    .line 953
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 954
    .line 955
    .line 956
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 957
    .line 958
    .line 959
    move-result v6

    .line 960
    xor-int/lit8 v6, v6, 0x1

    .line 961
    .line 962
    or-int v16, v16, v6

    .line 963
    .line 964
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 965
    .line 966
    .line 967
    move-result-object v6

    .line 968
    invoke-virtual {v12, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 969
    .line 970
    .line 971
    if-eqz v7, :cond_1e

    .line 972
    .line 973
    move/from16 v6, v24

    .line 974
    .line 975
    goto :goto_10

    .line 976
    :cond_1e
    const/4 v6, 0x0

    .line 977
    :goto_10
    or-int v17, v17, v6

    .line 978
    .line 979
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 980
    .line 981
    .line 982
    move-result v6

    .line 983
    xor-int/lit8 v6, v6, 0x1

    .line 984
    .line 985
    or-int v18, v18, v6

    .line 986
    .line 987
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 988
    .line 989
    .line 990
    move/from16 v6, v25

    .line 991
    .line 992
    move/from16 v2, v26

    .line 993
    .line 994
    move/from16 v14, v27

    .line 995
    .line 996
    goto/16 :goto_f

    .line 997
    .line 998
    :cond_1f
    move/from16 v25, v6

    .line 999
    .line 1000
    move/from16 v28, v15

    .line 1001
    .line 1002
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1003
    .line 1004
    .line 1005
    move-result v2

    .line 1006
    if-nez v2, :cond_20

    .line 1007
    .line 1008
    const-string v2, "skuDetailsTokens"

    .line 1009
    .line 1010
    invoke-virtual {v9, v2, v8}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1011
    .line 1012
    .line 1013
    :cond_20
    if-eqz v28, :cond_21

    .line 1014
    .line 1015
    const-string v2, "SKU_OFFER_ID_TOKEN_LIST"

    .line 1016
    .line 1017
    invoke-virtual {v9, v2, v10}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1018
    .line 1019
    .line 1020
    :cond_21
    if-eqz v16, :cond_22

    .line 1021
    .line 1022
    const-string v2, "SKU_OFFER_ID_LIST"

    .line 1023
    .line 1024
    invoke-virtual {v9, v2, v11}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1025
    .line 1026
    .line 1027
    :cond_22
    if-eqz v17, :cond_23

    .line 1028
    .line 1029
    const-string v2, "SKU_OFFER_TYPE_LIST"

    .line 1030
    .line 1031
    invoke-virtual {v9, v2, v12}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1032
    .line 1033
    .line 1034
    :cond_23
    if-eqz v18, :cond_24

    .line 1035
    .line 1036
    const-string v2, "SKU_SERIALIZED_DOCID_LIST"

    .line 1037
    .line 1038
    invoke-virtual {v9, v2, v13}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1039
    .line 1040
    .line 1041
    :cond_24
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 1042
    .line 1043
    .line 1044
    move-result v2

    .line 1045
    move/from16 v6, v24

    .line 1046
    .line 1047
    if-le v2, v6, :cond_26

    .line 1048
    .line 1049
    new-instance v2, Ljava/util/ArrayList;

    .line 1050
    .line 1051
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 1052
    .line 1053
    .line 1054
    move-result v7

    .line 1055
    add-int/lit8 v7, v7, -0x1

    .line 1056
    .line 1057
    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 1058
    .line 1059
    .line 1060
    new-instance v7, Ljava/util/ArrayList;

    .line 1061
    .line 1062
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 1063
    .line 1064
    .line 1065
    move-result v8

    .line 1066
    add-int/lit8 v8, v8, -0x1

    .line 1067
    .line 1068
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 1069
    .line 1070
    .line 1071
    move v8, v6

    .line 1072
    :goto_11
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 1073
    .line 1074
    .line 1075
    move-result v10

    .line 1076
    if-ge v8, v10, :cond_25

    .line 1077
    .line 1078
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v10

    .line 1082
    check-cast v10, Lcom/android/billingclient/api/SkuDetails;

    .line 1083
    .line 1084
    iget-object v10, v10, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 1085
    .line 1086
    const-string v11, "productId"

    .line 1087
    .line 1088
    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v10

    .line 1092
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1093
    .line 1094
    .line 1095
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1096
    .line 1097
    .line 1098
    move-result-object v10

    .line 1099
    check-cast v10, Lcom/android/billingclient/api/SkuDetails;

    .line 1100
    .line 1101
    iget-object v10, v10, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 1102
    .line 1103
    const-string v11, "type"

    .line 1104
    .line 1105
    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v10

    .line 1109
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1110
    .line 1111
    .line 1112
    add-int/lit8 v8, v8, 0x1

    .line 1113
    .line 1114
    goto :goto_11

    .line 1115
    :cond_25
    const-string v4, "additionalSkus"

    .line 1116
    .line 1117
    invoke-virtual {v9, v4, v2}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1118
    .line 1119
    .line 1120
    const-string v2, "additionalSkuTypes"

    .line 1121
    .line 1122
    invoke-virtual {v9, v2, v7}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1123
    .line 1124
    .line 1125
    :cond_26
    move-object/from16 v17, v3

    .line 1126
    .line 1127
    goto/16 :goto_15

    .line 1128
    .line 1129
    :cond_27
    move/from16 v25, v6

    .line 1130
    .line 1131
    move v6, v2

    .line 1132
    new-instance v2, Ljava/util/ArrayList;

    .line 1133
    .line 1134
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1135
    .line 1136
    .line 1137
    move-result v4

    .line 1138
    add-int/lit8 v4, v4, -0x1

    .line 1139
    .line 1140
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 1141
    .line 1142
    .line 1143
    new-instance v4, Ljava/util/ArrayList;

    .line 1144
    .line 1145
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1146
    .line 1147
    .line 1148
    move-result v7

    .line 1149
    add-int/lit8 v7, v7, -0x1

    .line 1150
    .line 1151
    invoke-direct {v4, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 1152
    .line 1153
    .line 1154
    new-instance v7, Ljava/util/ArrayList;

    .line 1155
    .line 1156
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 1157
    .line 1158
    .line 1159
    new-instance v8, Ljava/util/ArrayList;

    .line 1160
    .line 1161
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 1162
    .line 1163
    .line 1164
    new-instance v10, Ljava/util/ArrayList;

    .line 1165
    .line 1166
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 1167
    .line 1168
    .line 1169
    new-instance v11, Ljava/util/ArrayList;

    .line 1170
    .line 1171
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 1172
    .line 1173
    .line 1174
    const/4 v12, 0x0

    .line 1175
    :goto_12
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1176
    .line 1177
    .line 1178
    move-result v13

    .line 1179
    if-ge v12, v13, :cond_2e

    .line 1180
    .line 1181
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v13

    .line 1185
    check-cast v13, Lg0/f;

    .line 1186
    .line 1187
    iget-object v14, v13, Lg0/f;->a:Lg0/k;

    .line 1188
    .line 1189
    iget-object v15, v14, Lg0/k;->f:Ljava/lang/String;

    .line 1190
    .line 1191
    invoke-virtual {v15}, Ljava/lang/String;->isEmpty()Z

    .line 1192
    .line 1193
    .line 1194
    move-result v15

    .line 1195
    if-nez v15, :cond_28

    .line 1196
    .line 1197
    iget-object v15, v14, Lg0/k;->f:Ljava/lang/String;

    .line 1198
    .line 1199
    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1200
    .line 1201
    .line 1202
    :cond_28
    iget-object v13, v13, Lg0/f;->b:Ljava/lang/String;

    .line 1203
    .line 1204
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1205
    .line 1206
    .line 1207
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1208
    .line 1209
    .line 1210
    move-result v15

    .line 1211
    if-nez v15, :cond_2a

    .line 1212
    .line 1213
    iget-object v15, v14, Lg0/k;->i:Ljava/util/ArrayList;

    .line 1214
    .line 1215
    if-eqz v15, :cond_2a

    .line 1216
    .line 1217
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1218
    .line 1219
    .line 1220
    move-result v16

    .line 1221
    if-nez v16, :cond_2a

    .line 1222
    .line 1223
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 1224
    .line 1225
    .line 1226
    move-result v6

    .line 1227
    move-object/from16 v17, v3

    .line 1228
    .line 1229
    const/4 v3, 0x0

    .line 1230
    :goto_13
    if-ge v3, v6, :cond_2b

    .line 1231
    .line 1232
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v18

    .line 1236
    add-int/lit8 v3, v3, 0x1

    .line 1237
    .line 1238
    move/from16 v24, v3

    .line 1239
    .line 1240
    move-object/from16 v3, v18

    .line 1241
    .line 1242
    check-cast v3, Lg0/j;

    .line 1243
    .line 1244
    move/from16 v18, v6

    .line 1245
    .line 1246
    iget-object v6, v3, Lg0/j;->c:Ljava/lang/String;

    .line 1247
    .line 1248
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1249
    .line 1250
    .line 1251
    move-result v6

    .line 1252
    if-nez v6, :cond_29

    .line 1253
    .line 1254
    iget-object v6, v3, Lg0/j;->a:Ljava/lang/String;

    .line 1255
    .line 1256
    invoke-static {v6, v13}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1257
    .line 1258
    .line 1259
    move-result v6

    .line 1260
    if-eqz v6, :cond_29

    .line 1261
    .line 1262
    iget-object v3, v3, Lg0/j;->c:Ljava/lang/String;

    .line 1263
    .line 1264
    goto :goto_14

    .line 1265
    :cond_29
    move/from16 v6, v18

    .line 1266
    .line 1267
    move/from16 v3, v24

    .line 1268
    .line 1269
    goto :goto_13

    .line 1270
    :cond_2a
    move-object/from16 v17, v3

    .line 1271
    .line 1272
    :cond_2b
    iget-object v3, v14, Lg0/k;->g:Ljava/lang/String;

    .line 1273
    .line 1274
    :goto_14
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1275
    .line 1276
    .line 1277
    move-result v6

    .line 1278
    if-nez v6, :cond_2c

    .line 1279
    .line 1280
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1281
    .line 1282
    .line 1283
    :cond_2c
    if-lez v12, :cond_2d

    .line 1284
    .line 1285
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v3

    .line 1289
    check-cast v3, Lg0/f;

    .line 1290
    .line 1291
    iget-object v3, v3, Lg0/f;->a:Lg0/k;

    .line 1292
    .line 1293
    iget-object v3, v3, Lg0/k;->c:Ljava/lang/String;

    .line 1294
    .line 1295
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1296
    .line 1297
    .line 1298
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v3

    .line 1302
    check-cast v3, Lg0/f;

    .line 1303
    .line 1304
    iget-object v3, v3, Lg0/f;->a:Lg0/k;

    .line 1305
    .line 1306
    iget-object v3, v3, Lg0/k;->d:Ljava/lang/String;

    .line 1307
    .line 1308
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1309
    .line 1310
    .line 1311
    :cond_2d
    add-int/lit8 v12, v12, 0x1

    .line 1312
    .line 1313
    move-object/from16 v3, v17

    .line 1314
    .line 1315
    const/4 v6, 0x1

    .line 1316
    goto/16 :goto_12

    .line 1317
    .line 1318
    :cond_2e
    move-object/from16 v17, v3

    .line 1319
    .line 1320
    const-string v3, "SKU_OFFER_ID_TOKEN_LIST"

    .line 1321
    .line 1322
    invoke-virtual {v9, v3, v8}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1323
    .line 1324
    .line 1325
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1326
    .line 1327
    .line 1328
    move-result v3

    .line 1329
    if-nez v3, :cond_2f

    .line 1330
    .line 1331
    const-string v3, "autoPayBalanceThresholdList"

    .line 1332
    .line 1333
    invoke-virtual {v9, v3, v11}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1334
    .line 1335
    .line 1336
    :cond_2f
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1337
    .line 1338
    .line 1339
    move-result v3

    .line 1340
    if-nez v3, :cond_30

    .line 1341
    .line 1342
    const-string v3, "skuDetailsTokens"

    .line 1343
    .line 1344
    invoke-virtual {v9, v3, v7}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1345
    .line 1346
    .line 1347
    :cond_30
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1348
    .line 1349
    .line 1350
    move-result v3

    .line 1351
    if-nez v3, :cond_31

    .line 1352
    .line 1353
    const-string v3, "SKU_SERIALIZED_DOCID_LIST"

    .line 1354
    .line 1355
    invoke-virtual {v9, v3, v10}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1356
    .line 1357
    .line 1358
    :cond_31
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1359
    .line 1360
    .line 1361
    move-result v3

    .line 1362
    if-nez v3, :cond_32

    .line 1363
    .line 1364
    const-string v3, "additionalSkus"

    .line 1365
    .line 1366
    invoke-virtual {v9, v3, v2}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1367
    .line 1368
    .line 1369
    const-string v2, "additionalSkuTypes"

    .line 1370
    .line 1371
    invoke-virtual {v9, v2, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1372
    .line 1373
    .line 1374
    :cond_32
    :goto_15
    const-string v2, "SKU_OFFER_ID_TOKEN_LIST"

    .line 1375
    .line 1376
    invoke-virtual {v9, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 1377
    .line 1378
    .line 1379
    move-result v2

    .line 1380
    if-eqz v2, :cond_33

    .line 1381
    .line 1382
    iget-boolean v2, v1, Lg0/e;->o:Z

    .line 1383
    .line 1384
    if-nez v2, :cond_33

    .line 1385
    .line 1386
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzu:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 1387
    .line 1388
    sget-object v3, Lg0/s0;->m:Lg0/h;

    .line 1389
    .line 1390
    move-wide/from16 v4, v19

    .line 1391
    .line 1392
    move/from16 v6, v25

    .line 1393
    .line 1394
    invoke-virtual/range {v1 .. v6}, Lg0/e;->z(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;JZ)V

    .line 1395
    .line 1396
    .line 1397
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 1398
    .line 1399
    .line 1400
    return-object v3

    .line 1401
    :cond_33
    move/from16 v7, v25

    .line 1402
    .line 1403
    if-eqz v5, :cond_34

    .line 1404
    .line 1405
    iget-object v2, v5, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 1406
    .line 1407
    const-string v3, "packageName"

    .line 1408
    .line 1409
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v2

    .line 1413
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1414
    .line 1415
    .line 1416
    move-result v2

    .line 1417
    if-nez v2, :cond_34

    .line 1418
    .line 1419
    iget-object v2, v5, Lcom/android/billingclient/api/SkuDetails;->b:Lorg/json/JSONObject;

    .line 1420
    .line 1421
    const-string v3, "packageName"

    .line 1422
    .line 1423
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v2

    .line 1427
    const-string v3, "skuPackageName"

    .line 1428
    .line 1429
    invoke-virtual {v9, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1430
    .line 1431
    .line 1432
    :goto_16
    const/4 v8, 0x1

    .line 1433
    goto :goto_17

    .line 1434
    :cond_34
    if-eqz v17, :cond_35

    .line 1435
    .line 1436
    move-object/from16 v3, v17

    .line 1437
    .line 1438
    iget-object v2, v3, Lg0/f;->a:Lg0/k;

    .line 1439
    .line 1440
    iget-object v2, v2, Lg0/k;->b:Lorg/json/JSONObject;

    .line 1441
    .line 1442
    const-string v4, "packageName"

    .line 1443
    .line 1444
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v2

    .line 1448
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1449
    .line 1450
    .line 1451
    move-result v2

    .line 1452
    if-nez v2, :cond_35

    .line 1453
    .line 1454
    iget-object v2, v3, Lg0/f;->a:Lg0/k;

    .line 1455
    .line 1456
    iget-object v2, v2, Lg0/k;->b:Lorg/json/JSONObject;

    .line 1457
    .line 1458
    const-string v3, "packageName"

    .line 1459
    .line 1460
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1461
    .line 1462
    .line 1463
    move-result-object v2

    .line 1464
    const-string v3, "skuPackageName"

    .line 1465
    .line 1466
    invoke-virtual {v9, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1467
    .line 1468
    .line 1469
    goto :goto_16

    .line 1470
    :cond_35
    const/4 v8, 0x0

    .line 1471
    :goto_17
    invoke-static/range {v22 .. v22}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1472
    .line 1473
    .line 1474
    move-result v2

    .line 1475
    if-nez v2, :cond_36

    .line 1476
    .line 1477
    const-string v2, "accountName"

    .line 1478
    .line 1479
    move-object/from16 v3, v22

    .line 1480
    .line 1481
    invoke-virtual {v9, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1482
    .line 1483
    .line 1484
    goto :goto_18

    .line 1485
    :cond_36
    move-object/from16 v3, v22

    .line 1486
    .line 1487
    :goto_18
    invoke-virtual/range {p1 .. p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v2

    .line 1491
    if-nez v2, :cond_37

    .line 1492
    .line 1493
    const-string v2, "BillingClient"

    .line 1494
    .line 1495
    const-string v4, "Activity\'s intent is null."

    .line 1496
    .line 1497
    invoke-static {v2, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 1498
    .line 1499
    .line 1500
    goto :goto_19

    .line 1501
    :cond_37
    const-string v4, "PROXY_PACKAGE"

    .line 1502
    .line 1503
    invoke-virtual {v2, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1504
    .line 1505
    .line 1506
    move-result-object v4

    .line 1507
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1508
    .line 1509
    .line 1510
    move-result v4

    .line 1511
    if-nez v4, :cond_38

    .line 1512
    .line 1513
    const-string v4, "PROXY_PACKAGE"

    .line 1514
    .line 1515
    invoke-virtual {v2, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1516
    .line 1517
    .line 1518
    move-result-object v2

    .line 1519
    const-string v4, "proxyPackage"

    .line 1520
    .line 1521
    invoke-virtual {v9, v4, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1522
    .line 1523
    .line 1524
    :try_start_2
    iget-object v4, v1, Lg0/e;->g:Landroid/content/Context;

    .line 1525
    .line 1526
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1527
    .line 1528
    .line 1529
    move-result-object v4

    .line 1530
    const/4 v5, 0x0

    .line 1531
    invoke-virtual {v4, v2, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 1532
    .line 1533
    .line 1534
    move-result-object v2

    .line 1535
    iget-object v2, v2, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 1536
    .line 1537
    const-string v4, "proxyPackageVersion"

    .line 1538
    .line 1539
    invoke-virtual {v9, v4, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_2 .. :try_end_2} :catch_1

    .line 1540
    .line 1541
    .line 1542
    goto :goto_19

    .line 1543
    :catch_1
    const-string v2, "proxyPackageVersion"

    .line 1544
    .line 1545
    const-string v4, "package not found"

    .line 1546
    .line 1547
    invoke-virtual {v9, v2, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1548
    .line 1549
    .line 1550
    :cond_38
    :goto_19
    iget-boolean v2, v1, Lg0/e;->r:Z

    .line 1551
    .line 1552
    if-eqz v2, :cond_39

    .line 1553
    .line 1554
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 1555
    .line 1556
    .line 1557
    move-result v0

    .line 1558
    if-nez v0, :cond_39

    .line 1559
    .line 1560
    const/16 v0, 0x11

    .line 1561
    .line 1562
    :goto_1a
    move v2, v0

    .line 1563
    goto :goto_1b

    .line 1564
    :cond_39
    iget-boolean v0, v1, Lg0/e;->p:Z

    .line 1565
    .line 1566
    if-eqz v0, :cond_3a

    .line 1567
    .line 1568
    if-eqz v8, :cond_3a

    .line 1569
    .line 1570
    const/16 v0, 0xf

    .line 1571
    .line 1572
    goto :goto_1a

    .line 1573
    :cond_3a
    iget-boolean v0, v1, Lg0/e;->n:Z

    .line 1574
    .line 1575
    if-eqz v0, :cond_3b

    .line 1576
    .line 1577
    const/16 v0, 0x9

    .line 1578
    .line 1579
    goto :goto_1a

    .line 1580
    :cond_3b
    const/4 v0, 0x6

    .line 1581
    goto :goto_1a

    .line 1582
    :goto_1b
    new-instance v0, Lg0/t;

    .line 1583
    .line 1584
    move-object/from16 v5, p2

    .line 1585
    .line 1586
    move-object/from16 v17, v3

    .line 1587
    .line 1588
    move-object v6, v9

    .line 1589
    move-object/from16 v3, v21

    .line 1590
    .line 1591
    move-object/from16 v4, v23

    .line 1592
    .line 1593
    invoke-direct/range {v0 .. v6}, Lg0/t;-><init>(Lg0/e;ILjava/lang/String;Ljava/lang/String;Lg0/g;Landroid/os/Bundle;)V

    .line 1594
    .line 1595
    .line 1596
    iget-object v14, v1, Lg0/e;->e:Landroid/os/Handler;

    .line 1597
    .line 1598
    invoke-virtual {v1}, Lg0/e;->e()Ljava/util/concurrent/ExecutorService;

    .line 1599
    .line 1600
    .line 1601
    move-result-object v15

    .line 1602
    const-wide/16 v11, 0x1388

    .line 1603
    .line 1604
    const/4 v13, 0x0

    .line 1605
    move-object v10, v0

    .line 1606
    invoke-static/range {v10 .. v15}, Lg0/e;->f(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 1607
    .line 1608
    .line 1609
    move-result-object v0

    .line 1610
    goto :goto_1c

    .line 1611
    :cond_3c
    move v7, v6

    .line 1612
    move-object v14, v13

    .line 1613
    move-object/from16 v3, v21

    .line 1614
    .line 1615
    const/16 v17, 0x0

    .line 1616
    .line 1617
    new-instance v8, Lg0/u;

    .line 1618
    .line 1619
    invoke-direct {v8, v1, v3, v14}, Lg0/u;-><init>(Lg0/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 1620
    .line 1621
    .line 1622
    iget-object v12, v1, Lg0/e;->e:Landroid/os/Handler;

    .line 1623
    .line 1624
    invoke-virtual {v1}, Lg0/e;->e()Ljava/util/concurrent/ExecutorService;

    .line 1625
    .line 1626
    .line 1627
    move-result-object v13

    .line 1628
    const-wide/16 v9, 0x1388

    .line 1629
    .line 1630
    const/4 v11, 0x0

    .line 1631
    invoke-static/range {v8 .. v13}, Lg0/e;->f(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 1632
    .line 1633
    .line 1634
    move-result-object v0

    .line 1635
    :goto_1c
    if-nez v0, :cond_3d

    .line 1636
    .line 1637
    :try_start_3
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzy:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 1638
    .line 1639
    sget-object v3, Lg0/s0;->c:Lg0/h;
    :try_end_3
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_3 .. :try_end_3} :catch_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_9
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_8

    .line 1640
    .line 1641
    move v6, v7

    .line 1642
    move-wide/from16 v4, v19

    .line 1643
    .line 1644
    :try_start_4
    invoke-virtual/range {v1 .. v6}, Lg0/e;->z(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;JZ)V
    :try_end_4
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_6
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_5

    .line 1645
    .line 1646
    .line 1647
    move-wide/from16 v19, v4

    .line 1648
    .line 1649
    :try_start_5
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 1650
    .line 1651
    .line 1652
    return-object v3

    .line 1653
    :catch_2
    move-exception v0

    .line 1654
    :goto_1d
    move-wide/from16 v4, v19

    .line 1655
    .line 1656
    goto/16 :goto_27

    .line 1657
    .line 1658
    :catch_3
    move-exception v0

    .line 1659
    goto/16 :goto_28

    .line 1660
    .line 1661
    :catch_4
    move-exception v0

    .line 1662
    goto/16 :goto_28

    .line 1663
    .line 1664
    :catch_5
    move-exception v0

    .line 1665
    move-wide/from16 v19, v4

    .line 1666
    .line 1667
    goto/16 :goto_27

    .line 1668
    .line 1669
    :catch_6
    move-exception v0

    .line 1670
    :goto_1e
    move-wide/from16 v19, v4

    .line 1671
    .line 1672
    goto/16 :goto_28

    .line 1673
    .line 1674
    :catch_7
    move-exception v0

    .line 1675
    goto :goto_1e

    .line 1676
    :catch_8
    move-exception v0

    .line 1677
    move v6, v7

    .line 1678
    goto :goto_1d

    .line 1679
    :catch_9
    move-exception v0

    .line 1680
    :goto_1f
    move v6, v7

    .line 1681
    goto/16 :goto_28

    .line 1682
    .line 1683
    :catch_a
    move-exception v0

    .line 1684
    goto :goto_1f

    .line 1685
    :cond_3d
    move v6, v7

    .line 1686
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;
    :try_end_5
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 1687
    .line 1688
    const-wide/16 v3, 0x1388

    .line 1689
    .line 1690
    :try_start_6
    invoke-interface {v0, v3, v4, v2}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 1691
    .line 1692
    .line 1693
    move-result-object v0

    .line 1694
    move-object v2, v0

    .line 1695
    check-cast v2, Landroid/os/Bundle;

    .line 1696
    .line 1697
    const-string v0, "BillingClient"

    .line 1698
    .line 1699
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzb(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 1700
    .line 1701
    .line 1702
    move-result v0

    .line 1703
    const-string v3, "BillingClient"

    .line 1704
    .line 1705
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzk(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v3

    .line 1709
    if-eqz v0, :cond_43

    .line 1710
    .line 1711
    const-string v4, "BillingClient"

    .line 1712
    .line 1713
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1714
    .line 1715
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1716
    .line 1717
    .line 1718
    const-string v7, "Unable to buy item, Error response code: "

    .line 1719
    .line 1720
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1721
    .line 1722
    .line 1723
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1724
    .line 1725
    .line 1726
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1727
    .line 1728
    .line 1729
    move-result-object v5

    .line 1730
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 1731
    .line 1732
    .line 1733
    invoke-static {v0, v3}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 1734
    .line 1735
    .line 1736
    move-result-object v3

    .line 1737
    const-string v4, "BillingClient"
    :try_end_6
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_6 .. :try_end_6} :catch_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_f
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 1738
    .line 1739
    if-nez v2, :cond_3e

    .line 1740
    .line 1741
    :try_start_7
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zza:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 1742
    .line 1743
    goto :goto_21

    .line 1744
    :catchall_1
    move-exception v0

    .line 1745
    goto :goto_20

    .line 1746
    :cond_3e
    const-string v0, "LOG_REASON"

    .line 1747
    .line 1748
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1749
    .line 1750
    .line 1751
    move-result-object v0

    .line 1752
    if-nez v0, :cond_3f

    .line 1753
    .line 1754
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zza:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 1755
    .line 1756
    goto :goto_21

    .line 1757
    :cond_3f
    instance-of v5, v0, Ljava/lang/Integer;

    .line 1758
    .line 1759
    if-eqz v5, :cond_40

    .line 1760
    .line 1761
    check-cast v0, Ljava/lang/Integer;

    .line 1762
    .line 1763
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1764
    .line 1765
    .line 1766
    move-result v0

    .line 1767
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/zzjd;->zzb(I)Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 1768
    .line 1769
    .line 1770
    move-result-object v0

    .line 1771
    goto :goto_21

    .line 1772
    :cond_40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1773
    .line 1774
    .line 1775
    move-result-object v0

    .line 1776
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1777
    .line 1778
    .line 1779
    move-result-object v0

    .line 1780
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1781
    .line 1782
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1783
    .line 1784
    .line 1785
    const-string v7, "Unexpected type for bundle log reason: "

    .line 1786
    .line 1787
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1788
    .line 1789
    .line 1790
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1791
    .line 1792
    .line 1793
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1794
    .line 1795
    .line 1796
    move-result-object v0

    .line 1797
    invoke-static {v4, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 1798
    .line 1799
    .line 1800
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zza:Lcom/google/android/gms/internal/play_billing/zzjd;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 1801
    .line 1802
    goto :goto_21

    .line 1803
    :goto_20
    :try_start_8
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1804
    .line 1805
    .line 1806
    move-result-object v0

    .line 1807
    const-string v5, "Failed to get log reason from bundle: "

    .line 1808
    .line 1809
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1810
    .line 1811
    .line 1812
    move-result-object v0

    .line 1813
    invoke-virtual {v5, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v0

    .line 1817
    invoke-static {v4, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 1818
    .line 1819
    .line 1820
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zza:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 1821
    .line 1822
    :goto_21
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzjd;->zza:Lcom/google/android/gms/internal/play_billing/zzjd;
    :try_end_8
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_8 .. :try_end_8} :catch_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_f
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2

    .line 1823
    .line 1824
    if-ne v0, v4, :cond_41

    .line 1825
    .line 1826
    :try_start_9
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzw:Lcom/google/android/gms/internal/play_billing/zzjd;
    :try_end_9
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_9 .. :try_end_9} :catch_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_3
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_2

    .line 1827
    .line 1828
    :cond_41
    move-object v4, v0

    .line 1829
    :try_start_a
    const-string v5, "BillingClient"
    :try_end_a
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_a .. :try_end_a} :catch_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_f
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_2

    .line 1830
    .line 1831
    if-nez v2, :cond_42

    .line 1832
    .line 1833
    :goto_22
    move-object v2, v4

    .line 1834
    move v7, v6

    .line 1835
    move-object/from16 v4, v17

    .line 1836
    .line 1837
    :goto_23
    move-wide/from16 v5, v19

    .line 1838
    .line 1839
    goto :goto_24

    .line 1840
    :cond_42
    :try_start_b
    const-string v0, "ADDITIONAL_LOG_DETAILS"

    .line 1841
    .line 1842
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1843
    .line 1844
    .line 1845
    move-result-object v10
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 1846
    move-object v2, v4

    .line 1847
    move v7, v6

    .line 1848
    move-object v4, v10

    .line 1849
    goto :goto_23

    .line 1850
    :catchall_2
    move-exception v0

    .line 1851
    :try_start_c
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1852
    .line 1853
    .line 1854
    move-result-object v0

    .line 1855
    const-string v2, "Failed to get additional log details from bundle: "

    .line 1856
    .line 1857
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1858
    .line 1859
    .line 1860
    move-result-object v0

    .line 1861
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1862
    .line 1863
    .line 1864
    move-result-object v0

    .line 1865
    invoke-static {v5, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_c
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_c .. :try_end_c} :catch_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_f
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_2

    .line 1866
    .line 1867
    .line 1868
    goto :goto_22

    .line 1869
    :goto_24
    :try_start_d
    invoke-virtual/range {v1 .. v7}, Lg0/e;->A(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;Ljava/lang/String;JZ)V
    :try_end_d
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_d .. :try_end_d} :catch_e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_c

    .line 1870
    .line 1871
    .line 1872
    move-wide v4, v5

    .line 1873
    move v6, v7

    .line 1874
    :try_start_e
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 1875
    .line 1876
    .line 1877
    return-object v3

    .line 1878
    :catch_b
    move-exception v0

    .line 1879
    goto :goto_27

    .line 1880
    :catch_c
    move-exception v0

    .line 1881
    move-wide v4, v5

    .line 1882
    move v6, v7

    .line 1883
    goto :goto_27

    .line 1884
    :catch_d
    move-exception v0

    .line 1885
    :goto_25
    move-wide v4, v5

    .line 1886
    move v6, v7

    .line 1887
    goto/16 :goto_1e

    .line 1888
    .line 1889
    :catch_e
    move-exception v0

    .line 1890
    goto :goto_25

    .line 1891
    :catch_f
    move-exception v0

    .line 1892
    :goto_26
    move-wide/from16 v4, v19

    .line 1893
    .line 1894
    goto :goto_28

    .line 1895
    :catch_10
    move-exception v0

    .line 1896
    goto :goto_26

    .line 1897
    :cond_43
    move-wide/from16 v4, v19

    .line 1898
    .line 1899
    new-instance v0, Landroid/content/Intent;

    .line 1900
    .line 1901
    const-class v3, Lcom/android/billingclient/api/ProxyBillingActivity;

    .line 1902
    .line 1903
    move-object/from16 v7, p1

    .line 1904
    .line 1905
    invoke-direct {v0, v7, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 1906
    .line 1907
    .line 1908
    const-string v3, "BUY_INTENT"

    .line 1909
    .line 1910
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1911
    .line 1912
    .line 1913
    move-result-object v2

    .line 1914
    check-cast v2, Landroid/app/PendingIntent;

    .line 1915
    .line 1916
    const-string v3, "BUY_INTENT"

    .line 1917
    .line 1918
    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 1919
    .line 1920
    .line 1921
    const-string v2, "billingClientTransactionId"

    .line 1922
    .line 1923
    invoke-virtual {v0, v2, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 1924
    .line 1925
    .line 1926
    const-string v2, "wasServiceAutoReconnected"

    .line 1927
    .line 1928
    invoke-virtual {v0, v2, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 1929
    .line 1930
    .line 1931
    invoke-virtual {v7, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_e
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_e .. :try_end_e} :catch_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e .. :try_end_e} :catch_6
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_b

    .line 1932
    .line 1933
    .line 1934
    sget-object v0, Lg0/s0;->h:Lg0/h;

    .line 1935
    .line 1936
    return-object v0

    .line 1937
    :goto_27
    const-string v2, "BillingClient"

    .line 1938
    .line 1939
    const-string v3, "Exception while launching billing flow. Try to reconnect"

    .line 1940
    .line 1941
    invoke-static {v2, v3, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1942
    .line 1943
    .line 1944
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zze:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 1945
    .line 1946
    sget-object v3, Lg0/s0;->i:Lg0/h;

    .line 1947
    .line 1948
    invoke-static {v0}, Lg0/q0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 1949
    .line 1950
    .line 1951
    move-result-object v0

    .line 1952
    move v7, v6

    .line 1953
    move-wide v5, v4

    .line 1954
    move-object v4, v0

    .line 1955
    invoke-virtual/range {v1 .. v7}, Lg0/e;->A(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;Ljava/lang/String;JZ)V

    .line 1956
    .line 1957
    .line 1958
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 1959
    .line 1960
    .line 1961
    return-object v3

    .line 1962
    :goto_28
    const-string v2, "BillingClient"

    .line 1963
    .line 1964
    const-string v3, "Time out while launching billing flow. Try to reconnect"

    .line 1965
    .line 1966
    invoke-static {v2, v3, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1967
    .line 1968
    .line 1969
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzd:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 1970
    .line 1971
    sget-object v3, Lg0/s0;->j:Lg0/h;

    .line 1972
    .line 1973
    invoke-static {v0}, Lg0/q0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 1974
    .line 1975
    .line 1976
    move-result-object v4

    .line 1977
    move v7, v6

    .line 1978
    move-wide/from16 v5, v19

    .line 1979
    .line 1980
    invoke-virtual/range {v1 .. v7}, Lg0/e;->A(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;Ljava/lang/String;JZ)V

    .line 1981
    .line 1982
    .line 1983
    invoke-virtual {v1, v3}, Lg0/e;->B(Lg0/h;)V

    .line 1984
    .line 1985
    .line 1986
    return-object v3

    .line 1987
    :goto_29
    :try_start_f
    monitor-exit v4
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 1988
    throw v0

    .line 1989
    :cond_44
    move-wide v5, v2

    .line 1990
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzl:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 1991
    .line 1992
    sget-object v2, Lg0/s0;->p:Lg0/h;

    .line 1993
    .line 1994
    invoke-virtual {v1, v0, v2, v5, v6}, Lg0/e;->y(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;J)V

    .line 1995
    .line 1996
    .line 1997
    return-object v2
.end method

.method public c(Lg0/p;Lg0/l;)V
    .locals 6

    .line 1
    new-instance v0, Lg0/z;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lg0/z;-><init>(Lg0/e;Lg0/l;Lg0/p;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lg0/a0;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lg0/a0;-><init>(Lg0/e;Lg0/l;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lg0/e;->e:Landroid/os/Handler;

    .line 18
    .line 19
    :goto_0
    move-object v4, p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance p1, Landroid/os/Handler;

    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {p1, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    invoke-virtual {p0}, Lg0/e;->e()Ljava/util/concurrent/ExecutorService;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    const-wide/16 v1, 0x7530

    .line 36
    .line 37
    invoke-static/range {v0 .. v5}, Lg0/e;->f(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-nez p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Lg0/e;->m()Lg0/h;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzy:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 48
    .line 49
    const/4 v1, 0x7

    .line 50
    invoke-virtual {p0, v1, v0, p1}, Lg0/e;->x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, Ld0/c;

    .line 54
    .line 55
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const/4 v3, 0x4

    .line 64
    invoke-direct {v0, v3, v1, v2}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    check-cast p2, Ln4/c;

    .line 68
    .line 69
    invoke-virtual {p2, p1, v0}, Ln4/c;->b(Lg0/h;Ld0/c;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    return-void
.end method

.method public d(La4/g;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lg0/e;->s(La4/g;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final declared-synchronized e()Ljava/util/concurrent/ExecutorService;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lg0/e;->x:Ljava/util/concurrent/ExecutorService;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget v0, Lcom/google/android/gms/internal/play_billing/zzc;->zza:I

    .line 7
    .line 8
    new-instance v1, Lg0/b0;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lg0/b0;-><init>(Lg0/e;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lg0/e;->x:Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iget-object v0, p0, Lg0/e;->x:Ljava/util/concurrent/ExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-object v0

    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw v0
.end method

.method public final g()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lg0/e;->g:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final i(Lg0/b;Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/Exception;)V
    .locals 3

    .line 1
    const-string v0, "Error in acknowledge purchase!"

    .line 2
    .line 3
    const-string v1, "BillingClient"

    .line 4
    .line 5
    invoke-static {v1, v0, p4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p4}, Lg0/q0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    :try_start_0
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    invoke-static {p3, v2, p2, p4, v0}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    invoke-virtual {p0, p3}, Lg0/e;->o(Lcom/google/android/gms/internal/play_billing/zziw;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p3

    .line 24
    const-string p4, "Unable to log."

    .line 25
    .line 26
    invoke-static {v1, p4, p3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    check-cast p1, Ln4/c;

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Ln4/c;->a(Lg0/h;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;
    .locals 2

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p3, p4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p4}, Lg0/q0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    :try_start_0
    sget-object p4, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 11
    .line 12
    const/4 v1, 0x7

    .line 13
    invoke-static {p2, v1, p1, p3, p4}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p0, p2}, Lg0/e;->o(Lcom/google/android/gms/internal/play_billing/zziw;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p2

    .line 22
    const-string p3, "Unable to log."

    .line 23
    .line 24
    invoke-static {v0, p3, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    new-instance p2, Lg0/f0;

    .line 28
    .line 29
    iget p3, p1, Lg0/h;->a:I

    .line 30
    .line 31
    iget-object p1, p1, Lg0/h;->c:Ljava/lang/String;

    .line 32
    .line 33
    new-instance p4, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v0, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-direct {p2, p3, p1, p4, v0}, Lg0/f0;-><init>(ILjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 44
    .line 45
    .line 46
    return-object p2
.end method

.method public final l(I)Lg0/h;
    .locals 3

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Service connection is valid. No need to re-initialize."

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzja;->zza()Lcom/google/android/gms/internal/play_billing/zziy;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x6

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/zziy;->zze(I)Lcom/google/android/gms/internal/play_billing/zziy;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzku;->zza()Lcom/google/android/gms/internal/play_billing/zzks;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzks;->zze(Z)Lcom/google/android/gms/internal/play_billing/zzks;

    .line 22
    .line 23
    .line 24
    if-lez p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :goto_0
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzks;->zza(Z)Lcom/google/android/gms/internal/play_billing/zzks;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/play_billing/zzks;->zzb(I)Lcom/google/android/gms/internal/play_billing/zzks;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/zziy;->zzd(Lcom/google/android/gms/internal/play_billing/zzks;)Lcom/google/android/gms/internal/play_billing/zziy;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzja;

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lg0/e;->p(Lcom/google/android/gms/internal/play_billing/zzja;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, Lg0/s0;->h:Lg0/h;

    .line 47
    .line 48
    return-object p1
.end method

.method public final m()Lg0/h;
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    filled-new-array {v1, v0}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v2, p0, Lg0/e;->a:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :goto_0
    const/4 v3, 0x2

    .line 11
    if-ge v1, v3, :cond_1

    .line 12
    .line 13
    :try_start_0
    aget v3, v0, v1

    .line 14
    .line 15
    iget v4, p0, Lg0/e;->b:I

    .line 16
    .line 17
    if-ne v4, v3, :cond_0

    .line 18
    .line 19
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    sget-object v0, Lg0/s0;->i:Lg0/h;

    .line 21
    .line 22
    return-object v0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    sget-object v0, Lg0/s0;->g:Lg0/h;

    .line 30
    .line 31
    return-object v0

    .line 32
    :goto_1
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    throw v0
.end method

.method public final n(I)Lcom/google/android/gms/internal/play_billing/zzdc;
    .locals 1

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    const-string v0, "Already connected or not opted into auto reconnection."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lg0/s0;->h:Lg0/h;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/zzcx;->zza(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/zzdc;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final o(Lcom/google/android/gms/internal/play_billing/zziw;)V
    .locals 4

    .line 1
    const-string v0, "Unable to log."

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lg0/e;->h:Ld0/c;

    .line 4
    .line 5
    iget v2, p0, Lg0/e;->l:I

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 8
    .line 9
    .line 10
    :try_start_1
    iget-object v3, v1, Ld0/c;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v3, Lcom/google/android/gms/internal/play_billing/zzjr;

    .line 13
    .line 14
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/zzfu;->zzq()Lcom/google/android/gms/internal/play_billing/zzfq;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 19
    .line 20
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzc(I)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/google/android/gms/internal/play_billing/zzjr;

    .line 28
    .line 29
    iput-object v2, v1, Ld0/c;->k:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v1, p1}, Ld0/c;->r(Lcom/google/android/gms/internal/play_billing/zziw;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    :try_start_2
    const-string v1, "BillingLogger"

    .line 37
    .line 38
    invoke-static {v1, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catchall_1
    move-exception p1

    .line 43
    const-string v1, "BillingClient"

    .line 44
    .line 45
    invoke-static {v1, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final p(Lcom/google/android/gms/internal/play_billing/zzja;)V
    .locals 5

    .line 1
    const-string v0, "BillingLogger"

    .line 2
    .line 3
    const-string v1, "Unable to log."

    .line 4
    .line 5
    :try_start_0
    iget-object v2, p0, Lg0/e;->h:Ld0/c;

    .line 6
    .line 7
    iget v3, p0, Lg0/e;->l:I

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 10
    .line 11
    .line 12
    :try_start_1
    iget-object v4, v2, Ld0/c;->k:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v4, Lcom/google/android/gms/internal/play_billing/zzjr;

    .line 15
    .line 16
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/zzfu;->zzq()Lcom/google/android/gms/internal/play_billing/zzfq;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 21
    .line 22
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/play_billing/zzjp;->zzc(I)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lcom/google/android/gms/internal/play_billing/zzjr;

    .line 30
    .line 31
    iput-object v3, v2, Ld0/c;->k:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 32
    .line 33
    :try_start_2
    invoke-virtual {v2, p1, v3}, Ld0/c;->x(Lcom/google/android/gms/internal/play_billing/zzja;Lcom/google/android/gms/internal/play_billing/zzjr;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    :try_start_3
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_1
    move-exception p1

    .line 43
    :try_start_4
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void

    .line 47
    :catchall_2
    move-exception p1

    .line 48
    const-string v0, "BillingClient"

    .line 49
    .line 50
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final q(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V
    .locals 3

    .line 1
    :try_start_0
    sget v0, Lg0/q0;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {p2, v1, p3, v2, v0}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/zzfu;->zzq()Lcom/google/android/gms/internal/play_billing/zzfq;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/google/android/gms/internal/play_billing/zziu;

    .line 16
    .line 17
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzku;->zza()Lcom/google/android/gms/internal/play_billing/zzks;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    if-lez p1, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-virtual {p3, v0}, Lcom/google/android/gms/internal/play_billing/zzks;->zza(Z)Lcom/google/android/gms/internal/play_billing/zzks;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3, p1}, Lcom/google/android/gms/internal/play_billing/zzks;->zzb(I)Lcom/google/android/gms/internal/play_billing/zzks;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/zziu;->zze(Lcom/google/android/gms/internal/play_billing/zzks;)Lcom/google/android/gms/internal/play_billing/zziu;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zziw;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lg0/e;->o(Lcom/google/android/gms/internal/play_billing/zziw;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    const-string p2, "BillingClient"

    .line 47
    .line 48
    const-string p3, "Unable to log."

    .line 49
    .line 50
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final r(I)V
    .locals 6

    .line 1
    const-string v0, "Setting clientState from "

    .line 2
    .line 3
    iget-object v1, p0, Lg0/e;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget v2, p0, Lg0/e;->b:I

    .line 7
    .line 8
    const/4 v3, 0x3

    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    monitor-exit v1

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_2

    .line 15
    :cond_0
    const-string v2, "BillingClient"

    .line 16
    .line 17
    iget v3, p0, Lg0/e;->b:I

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    const/4 v5, 0x1

    .line 21
    if-eqz v3, :cond_3

    .line 22
    .line 23
    if-eq v3, v5, :cond_2

    .line 24
    .line 25
    if-eq v3, v4, :cond_1

    .line 26
    .line 27
    const-string v3, "CLOSED"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v3, "CONNECTED"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const-string v3, "CONNECTING"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    const-string v3, "DISCONNECTED"

    .line 37
    .line 38
    :goto_0
    if-eqz p1, :cond_6

    .line 39
    .line 40
    if-eq p1, v5, :cond_5

    .line 41
    .line 42
    if-eq p1, v4, :cond_4

    .line 43
    .line 44
    const-string v4, "CLOSED"

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_4
    const-string v4, "CONNECTED"

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_5
    const-string v4, "CONNECTING"

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_6
    const-string v4, "DISCONNECTED"

    .line 54
    .line 55
    :goto_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, " to "

    .line 64
    .line 65
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iput p1, p0, Lg0/e;->b:I

    .line 79
    .line 80
    monitor-exit v1

    .line 81
    return-void

    .line 82
    :goto_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    throw p1
.end method

.method public final s(La4/g;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lg0/e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lg0/e;->v()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lg0/e;->l(I)Lg0/h;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    monitor-exit v0

    .line 15
    goto/16 :goto_4

    .line 16
    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto/16 :goto_5

    .line 19
    .line 20
    :cond_0
    iget v1, p0, Lg0/e;->b:I

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    const-string v1, "BillingClient"

    .line 26
    .line 27
    const-string v2, "Client is already in the process of connecting to billing service."

    .line 28
    .line 29
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzjd;->zzK:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 33
    .line 34
    sget-object v2, Lg0/s0;->d:Lg0/h;

    .line 35
    .line 36
    invoke-virtual {p0, p2, v1, v2}, Lg0/e;->q(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 37
    .line 38
    .line 39
    monitor-exit v0

    .line 40
    :goto_0
    move-object p2, v2

    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :cond_1
    iget v1, p0, Lg0/e;->b:I

    .line 44
    .line 45
    const/4 v3, 0x3

    .line 46
    if-ne v1, v3, :cond_2

    .line 47
    .line 48
    const-string v1, "BillingClient"

    .line 49
    .line 50
    const-string v2, "Client was already closed and can\'t be reused. Please create another instance."

    .line 51
    .line 52
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzjd;->zzL:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 56
    .line 57
    sget-object v2, Lg0/s0;->i:Lg0/h;

    .line 58
    .line 59
    invoke-virtual {p0, p2, v1, v2}, Lg0/e;->q(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 60
    .line 61
    .line 62
    monitor-exit v0

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-virtual {p0, v2}, Lg0/e;->r(I)V

    .line 65
    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    if-nez p2, :cond_3

    .line 69
    .line 70
    move p2, v1

    .line 71
    :cond_3
    invoke-virtual {p0}, Lg0/e;->t()V

    .line 72
    .line 73
    .line 74
    const-string v3, "BillingClient"

    .line 75
    .line 76
    const-string v4, "Starting in-app billing setup."

    .line 77
    .line 78
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance v3, Lg0/e0;

    .line 82
    .line 83
    invoke-direct {v3, p0, p1, p2}, Lg0/e0;-><init>(Lg0/e;La4/g;I)V

    .line 84
    .line 85
    .line 86
    iput-object v3, p0, Lg0/e;->j:Lg0/e0;

    .line 87
    .line 88
    iget-object v3, p0, Lg0/e;->j:Lg0/e0;

    .line 89
    .line 90
    iget-object v4, v3, Lg0/e0;->n:Lg0/e;

    .line 91
    .line 92
    iget-object v4, v4, Lg0/e;->a:Ljava/lang/Object;

    .line 93
    .line 94
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    :try_start_1
    iget-object v3, v3, Lg0/e0;->k:Lcom/google/android/gms/internal/play_billing/zzbl;

    .line 96
    .line 97
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/zzbl;->zzd()Lcom/google/android/gms/internal/play_billing/zzbl;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/zzbl;->zze()Lcom/google/android/gms/internal/play_billing/zzbl;

    .line 101
    .line 102
    .line 103
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 104
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 105
    new-instance v0, Landroid/content/Intent;

    .line 106
    .line 107
    const-string v3, "com.android.vending.billing.InAppBillingService.BIND"

    .line 108
    .line 109
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const-string v3, "com.android.vending"

    .line 113
    .line 114
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 115
    .line 116
    .line 117
    iget-object v3, p0, Lg0/e;->g:Landroid/content/Context;

    .line 118
    .line 119
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v3, v0, v1}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    if-eqz v3, :cond_a

    .line 128
    .line 129
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-nez v4, :cond_a

    .line 134
    .line 135
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    check-cast v3, Landroid/content/pm/ResolveInfo;

    .line 140
    .line 141
    iget-object v3, v3, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 142
    .line 143
    if-eqz v3, :cond_9

    .line 144
    .line 145
    iget-object v4, v3, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 146
    .line 147
    iget-object v3, v3, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 148
    .line 149
    const-string v5, "com.android.vending"

    .line 150
    .line 151
    invoke-static {v4, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    if-eqz v5, :cond_8

    .line 156
    .line 157
    if-eqz v3, :cond_8

    .line 158
    .line 159
    new-instance v5, Landroid/content/ComponentName;

    .line 160
    .line 161
    invoke-direct {v5, v4, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    new-instance v3, Landroid/content/Intent;

    .line 165
    .line 166
    invoke-direct {v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Lg0/e;->c:Ljava/lang/String;

    .line 173
    .line 174
    const-string v4, "playBillingLibraryVersion"

    .line 175
    .line 176
    invoke-virtual {v3, v4, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 177
    .line 178
    .line 179
    iget-object v0, p0, Lg0/e;->a:Ljava/lang/Object;

    .line 180
    .line 181
    monitor-enter v0

    .line 182
    :try_start_3
    iget v4, p0, Lg0/e;->b:I

    .line 183
    .line 184
    const/4 v5, 0x2

    .line 185
    if-ne v4, v5, :cond_4

    .line 186
    .line 187
    invoke-virtual {p0, p2}, Lg0/e;->l(I)Lg0/h;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    monitor-exit v0

    .line 192
    goto/16 :goto_4

    .line 193
    .line 194
    :catchall_1
    move-exception p1

    .line 195
    goto :goto_2

    .line 196
    :cond_4
    iget v4, p0, Lg0/e;->b:I

    .line 197
    .line 198
    if-eq v4, v2, :cond_5

    .line 199
    .line 200
    const-string v1, "BillingClient"

    .line 201
    .line 202
    const-string v2, "Client state no longer CONNECTING, returning service disconnected."

    .line 203
    .line 204
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzjd;->zzba:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 208
    .line 209
    sget-object v2, Lg0/s0;->i:Lg0/h;

    .line 210
    .line 211
    invoke-virtual {p0, p2, v1, v2}, Lg0/e;->q(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 212
    .line 213
    .line 214
    monitor-exit v0

    .line 215
    goto/16 :goto_0

    .line 216
    .line 217
    :cond_5
    iget-object v4, p0, Lg0/e;->j:Lg0/e0;

    .line 218
    .line 219
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 220
    if-lez p2, :cond_6

    .line 221
    .line 222
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 223
    .line 224
    const/16 v5, 0x1d

    .line 225
    .line 226
    if-lt v0, v5, :cond_6

    .line 227
    .line 228
    iget-object v0, p0, Lg0/e;->g:Landroid/content/Context;

    .line 229
    .line 230
    invoke-virtual {p0}, Lg0/e;->e()Ljava/util/concurrent/ExecutorService;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    invoke-static {v0, v3, v2, v4}, Lcom/google/android/gms/internal/ads/a;->r(Landroid/content/Context;Landroid/content/Intent;Ljava/util/concurrent/ExecutorService;Landroid/content/ServiceConnection;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    goto :goto_1

    .line 239
    :cond_6
    iget-object v0, p0, Lg0/e;->g:Landroid/content/Context;

    .line 240
    .line 241
    invoke-virtual {v0, v3, v4, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    :goto_1
    if-eqz v0, :cond_7

    .line 246
    .line 247
    const-string p2, "BillingClient"

    .line 248
    .line 249
    const-string v0, "Service was bonded successfully."

    .line 250
    .line 251
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    const/4 p2, 0x0

    .line 255
    goto :goto_4

    .line 256
    :cond_7
    const-string v0, "BillingClient"

    .line 257
    .line 258
    const-string v2, "Connection to Billing service is blocked."

    .line 259
    .line 260
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzjd;->zzM:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 261
    .line 262
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    goto :goto_3

    .line 266
    :goto_2
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 267
    throw p1

    .line 268
    :cond_8
    const-string v0, "BillingClient"

    .line 269
    .line 270
    const-string v2, "The device doesn\'t have valid Play Store."

    .line 271
    .line 272
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzjd;->zzN:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 273
    .line 274
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    goto :goto_3

    .line 278
    :cond_9
    const-string v0, "BillingClient"

    .line 279
    .line 280
    const-string v2, "The device doesn\'t have valid Play Store."

    .line 281
    .line 282
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzjd;->zzN:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 283
    .line 284
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_a
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzjd;->zzO:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 289
    .line 290
    :goto_3
    invoke-virtual {p0, v1}, Lg0/e;->r(I)V

    .line 291
    .line 292
    .line 293
    const-string v0, "BillingClient"

    .line 294
    .line 295
    const-string v1, "Billing service unavailable on device."

    .line 296
    .line 297
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    sget-object v0, Lg0/s0;->b:Lg0/h;

    .line 301
    .line 302
    invoke-virtual {p0, p2, v3, v0}, Lg0/e;->q(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 303
    .line 304
    .line 305
    move-object p2, v0

    .line 306
    :goto_4
    if-eqz p2, :cond_b

    .line 307
    .line 308
    invoke-virtual {p1, p2}, La4/g;->e(Lg0/h;)V

    .line 309
    .line 310
    .line 311
    :cond_b
    return-void

    .line 312
    :catchall_2
    move-exception p1

    .line 313
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 314
    :try_start_6
    throw p1

    .line 315
    :goto_5
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 316
    throw p1
.end method

.method public final t()V
    .locals 5

    .line 1
    iget-object v0, p0, Lg0/e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lg0/e;->j:Lg0/e0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_1
    iget-object v2, p0, Lg0/e;->g:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v3, p0, Lg0/e;->j:Lg0/e0;

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_2
    iput-object v1, p0, Lg0/e;->i:Lcom/google/android/gms/internal/play_billing/zzap;

    .line 17
    .line 18
    iput-object v1, p0, Lg0/e;->j:Lg0/e0;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :catchall_1
    move-exception v2

    .line 24
    :try_start_3
    const-string v3, "BillingClient"

    .line 25
    .line 26
    const-string v4, "There was an exception while unbinding service!"

    .line 27
    .line 28
    invoke-static {v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 29
    .line 30
    .line 31
    :try_start_4
    iput-object v1, p0, Lg0/e;->i:Lcom/google/android/gms/internal/play_billing/zzap;

    .line 32
    .line 33
    iput-object v1, p0, Lg0/e;->j:Lg0/e0;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_2
    move-exception v2

    .line 37
    iput-object v1, p0, Lg0/e;->i:Lcom/google/android/gms/internal/play_billing/zzap;

    .line 38
    .line 39
    iput-object v1, p0, Lg0/e;->j:Lg0/e0;

    .line 40
    .line 41
    throw v2

    .line 42
    :cond_0
    :goto_0
    monitor-exit v0

    .line 43
    return-void

    .line 44
    :goto_1
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 45
    throw v1
.end method

.method public final u()Z
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lg0/e;->z:Lcom/google/android/gms/internal/play_billing/zzbo;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/zzbl;->zzb(Lcom/google/android/gms/internal/play_billing/zzbo;)Lcom/google/android/gms/internal/play_billing/zzbl;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v0, 0x1

    .line 10
    const-wide/16 v3, 0x7530

    .line 11
    .line 12
    move v5, v0

    .line 13
    move-wide v6, v3

    .line 14
    :goto_0
    const/4 v8, 0x3

    .line 15
    const-string v9, "BillingClient"

    .line 16
    .line 17
    if-gt v5, v8, :cond_5

    .line 18
    .line 19
    const-wide/16 v10, 0x0

    .line 20
    .line 21
    :try_start_0
    invoke-static {v10, v11, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 22
    .line 23
    .line 24
    move-result-wide v6

    .line 25
    cmp-long v0, v6, v10

    .line 26
    .line 27
    if-gtz v0, :cond_0

    .line 28
    .line 29
    const-string v0, "No time remaining for reconnection attempt."

    .line 30
    .line 31
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Lg0/e;->v()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    return v0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    invoke-virtual {v1, v5}, Lg0/e;->n(I)Lcom/google/android/gms/internal/play_billing/zzdc;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sget-object v12, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 46
    .line 47
    invoke-interface {v0, v6, v7, v12}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lg0/h;

    .line 52
    .line 53
    iget v0, v0, Lg0/h;->a:I

    .line 54
    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    new-instance v6, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v7, "Reconnection succeeded with result: "

    .line 63
    .line 64
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Lg0/e;->v()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    return v0

    .line 82
    :cond_1
    new-instance v6, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v7, "Reconnection failed with result: "

    .line 88
    .line 89
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :goto_1
    instance-of v6, v0, Ljava/lang/InterruptedException;

    .line 104
    .line 105
    if-eqz v6, :cond_2

    .line 106
    .line 107
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    invoke-virtual {v6}, Ljava/lang/Thread;->interrupt()V

    .line 112
    .line 113
    .line 114
    :cond_2
    const-string v6, "Error during reconnection attempt: "

    .line 115
    .line 116
    invoke-static {v9, v6, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 117
    .line 118
    .line 119
    :goto_2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 120
    .line 121
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/play_billing/zzbl;->zza(Ljava/util/concurrent/TimeUnit;)J

    .line 122
    .line 123
    .line 124
    move-result-wide v6

    .line 125
    sub-long v6, v3, v6

    .line 126
    .line 127
    add-int/lit8 v12, v5, -0x1

    .line 128
    .line 129
    int-to-double v12, v12

    .line 130
    const-wide/high16 v14, 0x4000000000000000L    # 2.0

    .line 131
    .line 132
    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->pow(DD)D

    .line 133
    .line 134
    .line 135
    move-result-wide v12

    .line 136
    double-to-long v12, v12

    .line 137
    const-wide/16 v14, 0x3e8

    .line 138
    .line 139
    mul-long/2addr v12, v14

    .line 140
    cmp-long v14, v6, v12

    .line 141
    .line 142
    if-gez v14, :cond_3

    .line 143
    .line 144
    const-string v0, "Reconnection failed due to timeout limit reached."

    .line 145
    .line 146
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1}, Lg0/e;->v()Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    return v0

    .line 154
    :cond_3
    if-ge v5, v8, :cond_4

    .line 155
    .line 156
    cmp-long v8, v12, v10

    .line 157
    .line 158
    if-lez v8, :cond_4

    .line 159
    .line 160
    :try_start_1
    invoke-static {v12, v13}, Ljava/lang/Thread;->sleep(J)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/play_billing/zzbl;->zza(Ljava/util/concurrent/TimeUnit;)J

    .line 164
    .line 165
    .line 166
    move-result-wide v6
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 167
    sub-long v6, v3, v6

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :catch_1
    move-exception v0

    .line 171
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 176
    .line 177
    .line 178
    const-string v2, "Error sleeping during reconnection attempt: "

    .line 179
    .line 180
    invoke-static {v9, v2, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 181
    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_4
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 185
    .line 186
    goto/16 :goto_0

    .line 187
    .line 188
    :cond_5
    :goto_4
    const-string v0, "Max retries reached."

    .line 189
    .line 190
    invoke-static {v9, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v1}, Lg0/e;->v()Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    return v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lg0/e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lg0/e;->b:I

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lg0/e;->i:Lcom/google/android/gms/internal/play_billing/zzap;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lg0/e;->j:Lg0/e0;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    return v3

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1
.end method

.method public final x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V
    .locals 2

    .line 1
    :try_start_0
    sget v0, Lg0/q0;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p2, p1, p3, v1, v0}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lg0/e;->o(Lcom/google/android/gms/internal/play_billing/zziw;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    const-string p2, "BillingClient"

    .line 16
    .line 17
    const-string p3, "Unable to log."

    .line 18
    .line 19
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final y(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;J)V
    .locals 5

    .line 1
    const-string v0, "Unable to log."

    .line 2
    .line 3
    const-string v1, "BillingClient"

    .line 4
    .line 5
    :try_start_0
    sget v2, Lg0/q0;->a:I

    .line 6
    .line 7
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-static {p1, v3, p2, v4, v2}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    :try_start_1
    iget-object p2, p0, Lg0/e;->h:Ld0/c;

    .line 16
    .line 17
    iget v2, p0, Lg0/e;->l:I

    .line 18
    .line 19
    invoke-virtual {p2, p1, v2, p3, p4}, Ld0/c;->s(Lcom/google/android/gms/internal/play_billing/zziw;IJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_2
    invoke-static {v1, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catchall_1
    move-exception p1

    .line 29
    invoke-static {v1, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final z(Lcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;JZ)V
    .locals 11

    .line 1
    const-string v1, "Unable to log."

    .line 2
    .line 3
    const-string v2, "BillingClient"

    .line 4
    .line 5
    :try_start_0
    sget v0, Lg0/q0;->a:I

    .line 6
    .line 7
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-static {p1, v3, p2, v4, v0}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 12
    .line 13
    .line 14
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    :try_start_1
    iget-object v5, p0, Lg0/e;->h:Ld0/c;

    .line 16
    .line 17
    iget v7, p0, Lg0/e;->l:I

    .line 18
    .line 19
    move-wide v8, p3

    .line 20
    move/from16 v10, p5

    .line 21
    .line 22
    invoke-virtual/range {v5 .. v10}, Ld0/c;->u(Lcom/google/android/gms/internal/play_billing/zziw;IJZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    :try_start_2
    invoke-static {v2, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void

    .line 32
    :catchall_1
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    invoke-static {v2, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
