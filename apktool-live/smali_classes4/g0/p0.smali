.class public final Lg0/p0;
.super Lg0/e;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final A:Landroid/content/Context;

.field public volatile B:I

.field public volatile C:Lcom/google/android/gms/internal/play_billing/zzay;

.field public volatile D:Lg0/o0;

.field public volatile E:Ljava/util/concurrent/ScheduledExecutorService;


# direct methods
.method public constructor <init>(Lb4/c;Landroid/content/Context;Lg0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lg0/e;-><init>(Lb4/c;Landroid/content/Context;Lg0/c;)V

    const/4 p1, 0x0

    iput p1, p0, Lg0/p0;->B:I

    iput-object p2, p0, Lg0/p0;->A:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Lb4/c;Landroid/content/Context;Lg0/m;Lg0/c;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lg0/e;-><init>(Lb4/c;Landroid/content/Context;Lg0/m;Lg0/c;)V

    const/4 p1, 0x0

    iput p1, p0, Lg0/p0;->B:I

    iput-object p2, p0, Lg0/p0;->A:Landroid/content/Context;

    return-void
.end method

.method public static synthetic G(Lg0/p0;Landroid/app/Activity;Lg0/g;)Lg0/h;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lg0/e;->b(Landroid/app/Activity;Lg0/g;)Lg0/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic H(Lg0/p0;Lg0/a;Lg0/b;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lg0/e;->a(Lg0/a;Lg0/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I(Lg0/p0;Lg0/p;Lg0/l;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lg0/e;->c(Lg0/p;Lg0/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final declared-synchronized C()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lg0/p0;->B:I

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lg0/p0;->C:Lcom/google/android/gms/internal/play_billing/zzay;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lg0/p0;->D:Lg0/o0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    monitor-exit p0

    .line 21
    const/4 v0, 0x0

    .line 22
    return v0

    .line 23
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v0
.end method

.method public final D(I)Lcom/google/android/gms/internal/play_billing/zzdc;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lg0/p0;->C()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "BillingClientTesting"

    .line 8
    .line 9
    const-string v0, "Billing Override Service is not ready."

    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaP:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 15
    .line 16
    const/4 v0, -0x1

    .line 17
    const-string v1, "Billing Override Service connection is disconnected."

    .line 18
    .line 19
    invoke-static {v0, v1}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/16 v1, 0x1c

    .line 24
    .line 25
    invoke-virtual {p0, v1, p1, v0}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/zzcx;->zza(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/zzdc;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_0
    new-instance v0, Lg0/i0;

    .line 39
    .line 40
    invoke-direct {v0, p0, p1}, Lg0/i0;-><init>(Lg0/p0;I)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/zzu;->zza(Lcom/google/android/gms/internal/play_billing/zzr;)Lcom/google/android/gms/internal/play_billing/zzdc;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public final E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V
    .locals 2

    .line 1
    sget v0, Lg0/q0;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 5
    .line 6
    invoke-static {p2, p1, p3, v0, v1}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string p2, "ApiFailure should not be null"

    .line 11
    .line 12
    invoke-static {p1, p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lg0/e;->h:Ld0/c;

    .line 16
    .line 17
    invoke-virtual {p2, p1}, Ld0/c;->r(Lcom/google/android/gms/internal/play_billing/zziw;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final F(ILandroidx/core/util/Consumer;Ljava/lang/Runnable;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Lg0/p0;->D(I)Lcom/google/android/gms/internal/play_billing/zzdc;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v2, p0, Lg0/p0;->E:Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iput-object v2, p0, Lg0/p0;->E:Ljava/util/concurrent/ScheduledExecutorService;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    iget-object v2, p0, Lg0/p0;->E:Ljava/util/concurrent/ScheduledExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    const-wide/16 v3, 0x6f54

    .line 25
    .line 26
    invoke-static {v0, v3, v4, v1, v2}, Lcom/google/android/gms/internal/play_billing/zzcx;->zzb(Lcom/google/android/gms/internal/play_billing/zzdc;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lcom/google/android/gms/internal/play_billing/zzdc;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Lg0/f0;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1, p2, p3}, Lg0/f0;-><init>(Lg0/p0;ILandroidx/core/util/Consumer;Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lg0/e;->e()Ljava/util/concurrent/ExecutorService;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/zzcx;->zzc(Lcom/google/android/gms/internal/play_billing/zzdc;Lcom/google/android/gms/internal/play_billing/zzcv;Ljava/util/concurrent/Executor;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw p1
.end method

.method public final a(Lg0/a;Lg0/b;)V
    .locals 2

    .line 1
    new-instance v0, Lg0/j0;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lg0/j0;-><init>(Lg0/b;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lg0/k0;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, p2}, Lg0/k0;-><init>(Lg0/p0;Lg0/a;Lg0/b;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lg0/p0;->F(ILandroidx/core/util/Consumer;Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final b(Landroid/app/Activity;Lg0/g;)Lg0/h;
    .locals 8

    .line 1
    new-instance v0, Lg0/l0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lg0/l0;-><init>(Lg0/p0;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lg0/m0;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, p2}, Lg0/m0;-><init>(Lg0/p0;Landroid/app/Activity;Lg0/g;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-virtual {p0, p1}, Lg0/p0;->D(I)Lcom/google/android/gms/internal/play_billing/zzdc;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const-string v2, "BillingClientTesting"

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    const/16 v4, 0x1c

    .line 20
    .line 21
    :try_start_0
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 22
    .line 23
    const-wide/16 v6, 0x6f54

    .line 24
    .line 25
    invoke-interface {p2, v6, v7, v5}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Ljava/lang/Integer;

    .line 30
    .line 31
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v3
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    goto :goto_2

    .line 36
    :catch_0
    move-exception p2

    .line 37
    goto :goto_0

    .line 38
    :catch_1
    move-exception p2

    .line 39
    goto :goto_1

    .line 40
    :goto_0
    instance-of v5, p2, Ljava/lang/InterruptedException;

    .line 41
    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5}, Ljava/lang/Thread;->interrupt()V

    .line 49
    .line 50
    .line 51
    :cond_0
    sget-object v5, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaQ:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 52
    .line 53
    sget-object v6, Lg0/s0;->q:Lg0/h;

    .line 54
    .line 55
    invoke-virtual {p0, v4, v5, v6}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 56
    .line 57
    .line 58
    const-string v4, "An error occurred while retrieving billing override."

    .line 59
    .line 60
    invoke-static {v2, v4, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :goto_1
    sget-object v5, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaX:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 65
    .line 66
    sget-object v6, Lg0/s0;->q:Lg0/h;

    .line 67
    .line 68
    invoke-virtual {p0, v4, v5, v6}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 69
    .line 70
    .line 71
    const-string v4, "Asynchronous call to Billing Override Service timed out."

    .line 72
    .line 73
    invoke-static {v2, v4, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_2
    if-lez v3, :cond_1

    .line 77
    .line 78
    const-string p2, "Billing override value was set by a license tester."

    .line 79
    .line 80
    invoke-static {v3, p2}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaO:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 85
    .line 86
    invoke-virtual {p0, p1, v1, p2}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, p2}, Lg0/l0;->accept(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_1
    :try_start_1
    invoke-virtual {v1}, Lg0/m0;->call()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    check-cast p2, Lg0/h;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :catch_2
    move-exception p2

    .line 101
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaY:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 102
    .line 103
    sget-object v1, Lg0/s0;->g:Lg0/h;

    .line 104
    .line 105
    invoke-virtual {p0, p1, v0, v1}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 106
    .line 107
    .line 108
    const-string p1, "An internal error occurred."

    .line 109
    .line 110
    invoke-static {v2, p1, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 111
    .line 112
    .line 113
    move-object p2, v1

    .line 114
    :goto_3
    return-object p2
.end method

.method public final c(Lg0/p;Lg0/l;)V
    .locals 2

    .line 1
    new-instance v0, Lg0/g0;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lg0/g0;-><init>(Lg0/l;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lg0/h0;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, p2}, Lg0/h0;-><init>(Lg0/p0;Lg0/p;Lg0/l;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x7

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lg0/p0;->F(ILandroidx/core/util/Consumer;Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final d(La4/g;)V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lg0/p0;->C()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/16 v2, 0x1a

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v0, "BillingClientTesting"

    .line 12
    .line 13
    const-string v3, "Billing Override Service connection is valid. No need to re-initialize."

    .line 14
    .line 15
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sget v0, Lg0/q0;->a:I

    .line 19
    .line 20
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 21
    .line 22
    invoke-static {v2, v0}, Lg0/q0;->c(ILcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zzja;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v2, "ApiSuccess should not be null"

    .line 27
    .line 28
    invoke-static {v0, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lg0/e;->h:Ld0/c;

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 34
    .line 35
    .line 36
    :try_start_1
    iget-object v3, v2, Ld0/c;->k:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v3, Lcom/google/android/gms/internal/play_billing/zzjr;

    .line 39
    .line 40
    invoke-virtual {v2, v0, v3}, Ld0/c;->x(Lcom/google/android/gms/internal/play_billing/zzja;Lcom/google/android/gms/internal/play_billing/zzjr;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    :try_start_2
    const-string v2, "BillingLogger"

    .line 46
    .line 47
    const-string v3, "Unable to log."

    .line 48
    .line 49
    invoke-static {v2, v3, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    .line 51
    .line 52
    :goto_0
    monitor-exit p0

    .line 53
    goto/16 :goto_2

    .line 54
    .line 55
    :catchall_1
    move-exception p1

    .line 56
    goto/16 :goto_3

    .line 57
    .line 58
    :cond_0
    :try_start_3
    iget v0, p0, Lg0/p0;->B:I

    .line 59
    .line 60
    const/4 v3, 0x1

    .line 61
    if-ne v0, v3, :cond_1

    .line 62
    .line 63
    const-string v0, "BillingClientTesting"

    .line 64
    .line 65
    const-string v2, "Client is already in the process of connecting to Billing Override Service."

    .line 66
    .line 67
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 68
    .line 69
    .line 70
    monitor-exit p0

    .line 71
    goto/16 :goto_2

    .line 72
    .line 73
    :cond_1
    :try_start_4
    iget v0, p0, Lg0/p0;->B:I

    .line 74
    .line 75
    const/4 v4, 0x3

    .line 76
    if-ne v0, v4, :cond_2

    .line 77
    .line 78
    const-string v0, "BillingClientTesting"

    .line 79
    .line 80
    const-string v3, "Billing Override Service Client was already closed and can\'t be reused. Please create another instance."

    .line 81
    .line 82
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v0, "Billing Override Service connection is disconnected."

    .line 86
    .line 87
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzjd;->zzL:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 88
    .line 89
    const/4 v4, -0x1

    .line 90
    invoke-static {v4, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p0, v2, v3, v0}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 95
    .line 96
    .line 97
    monitor-exit p0

    .line 98
    goto/16 :goto_2

    .line 99
    .line 100
    :cond_2
    :try_start_5
    iput v3, p0, Lg0/p0;->B:I

    .line 101
    .line 102
    const-string v0, "BillingClientTesting"

    .line 103
    .line 104
    const-string v4, "Starting Billing Override Service setup."

    .line 105
    .line 106
    invoke-static {v0, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    new-instance v0, Lg0/o0;

    .line 110
    .line 111
    invoke-direct {v0, p0, v1}, Lg0/o0;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    iput-object v0, p0, Lg0/p0;->D:Lg0/o0;

    .line 115
    .line 116
    new-instance v0, Landroid/content/Intent;

    .line 117
    .line 118
    const-string v4, "com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND"

    .line 119
    .line 120
    invoke-direct {v0, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const-string v4, "com.google.android.apps.play.billingtestcompanion"

    .line 124
    .line 125
    invoke-virtual {v0, v4}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 126
    .line 127
    .line 128
    iget-object v4, p0, Lg0/p0;->A:Landroid/content/Context;

    .line 129
    .line 130
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v5, v0, v1}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    sget-object v6, Lcom/google/android/gms/internal/play_billing/zzjd;->zza:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 139
    .line 140
    if-eqz v5, :cond_5

    .line 141
    .line 142
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    if-nez v7, :cond_5

    .line 147
    .line 148
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    check-cast v5, Landroid/content/pm/ResolveInfo;

    .line 153
    .line 154
    iget-object v5, v5, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 155
    .line 156
    if-eqz v5, :cond_6

    .line 157
    .line 158
    iget-object v6, v5, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 159
    .line 160
    iget-object v5, v5, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 161
    .line 162
    const-string v7, "com.google.android.apps.play.billingtestcompanion"

    .line 163
    .line 164
    invoke-static {v6, v7}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    if-eqz v7, :cond_4

    .line 169
    .line 170
    if-eqz v5, :cond_4

    .line 171
    .line 172
    new-instance v7, Landroid/content/ComponentName;

    .line 173
    .line 174
    invoke-direct {v7, v6, v5}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    new-instance v5, Landroid/content/Intent;

    .line 178
    .line 179
    invoke-direct {v5, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v5, v7}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 183
    .line 184
    .line 185
    iget-object v0, p0, Lg0/p0;->D:Lg0/o0;

    .line 186
    .line 187
    invoke-virtual {v4, v5, v0, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_3

    .line 192
    .line 193
    const-string v0, "BillingClientTesting"

    .line 194
    .line 195
    const-string v2, "Billing Override Service was bonded successfully."

    .line 196
    .line 197
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 198
    .line 199
    .line 200
    monitor-exit p0

    .line 201
    goto :goto_2

    .line 202
    :cond_3
    :try_start_6
    const-string v0, "BillingClientTesting"

    .line 203
    .line 204
    const-string v3, "Connection to Billing Override Service is blocked."

    .line 205
    .line 206
    sget-object v6, Lcom/google/android/gms/internal/play_billing/zzjd;->zzM:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 207
    .line 208
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_4
    const-string v0, "BillingClientTesting"

    .line 213
    .line 214
    const-string v3, "The device doesn\'t have valid Play Billing Lab."

    .line 215
    .line 216
    sget-object v6, Lcom/google/android/gms/internal/play_billing/zzjd;->zzM:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 217
    .line 218
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    goto :goto_1

    .line 222
    :cond_5
    sget-object v6, Lcom/google/android/gms/internal/play_billing/zzjd;->zzO:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 223
    .line 224
    :cond_6
    :goto_1
    iput v1, p0, Lg0/p0;->B:I

    .line 225
    .line 226
    const-string v0, "BillingClientTesting"

    .line 227
    .line 228
    const-string v3, "Billing Override Service unavailable on device."

    .line 229
    .line 230
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    const-string v0, "Billing Override Service unavailable on device."

    .line 234
    .line 235
    const/4 v3, 0x2

    .line 236
    invoke-static {v3, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-virtual {p0, v2, v6, v0}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 241
    .line 242
    .line 243
    monitor-exit p0

    .line 244
    :goto_2
    invoke-virtual {p0, p1, v1}, Lg0/e;->s(La4/g;I)V

    .line 245
    .line 246
    .line 247
    return-void

    .line 248
    :goto_3
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 249
    throw p1
.end method
