.class public final Lg0/f0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/zzcv;


# instance fields
.field public final a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lg0/f0;->a:I

    iput-object p2, p0, Lg0/f0;->d:Ljava/lang/Object;

    iput-object p3, p0, Lg0/f0;->b:Ljava/lang/Object;

    iput-object p4, p0, Lg0/f0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lg0/p0;ILandroidx/core/util/Consumer;Ljava/lang/Runnable;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, Lg0/f0;->a:I

    iput-object p3, p0, Lg0/f0;->b:Ljava/lang/Object;

    iput-object p4, p0, Lg0/f0;->c:Ljava/lang/Object;

    iput-object p1, p0, Lg0/f0;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public zza(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lg0/f0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg0/p0;

    .line 4
    .line 5
    instance-of v1, p1, Ljava/util/concurrent/TimeoutException;

    .line 6
    .line 7
    const/16 v2, 0x1c

    .line 8
    .line 9
    const-string v3, "BillingClientTesting"

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaX:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 14
    .line 15
    sget-object v4, Lg0/s0;->q:Lg0/h;

    .line 16
    .line 17
    invoke-virtual {v0, v2, v1, v4}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "Asynchronous call to Billing Override Service timed out."

    .line 21
    .line 22
    invoke-static {v3, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaQ:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 27
    .line 28
    sget-object v4, Lg0/s0;->q:Lg0/h;

    .line 29
    .line 30
    invoke-virtual {v0, v2, v1, v4}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 31
    .line 32
    .line 33
    const-string v0, "An error occurred while retrieving billing override."

    .line 34
    .line 35
    invoke-static {v3, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object p1, p0, Lg0/f0;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Ljava/lang/Runnable;

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public zzb(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lg0/f0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lg0/p0;

    .line 10
    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    const-string v0, "Billing override value was set by a license tester."

    .line 21
    .line 22
    invoke-static {p1, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaO:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 27
    .line 28
    iget v2, p0, Lg0/f0;->a:I

    .line 29
    .line 30
    invoke-virtual {v1, v2, v0, p1}, Lg0/p0;->E(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lg0/f0;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Landroidx/core/util/Consumer;

    .line 36
    .line 37
    invoke-interface {v0, p1}, Landroidx/core/util/Consumer;->accept(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object p1, p0, Lg0/f0;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Ljava/lang/Runnable;

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 46
    .line 47
    .line 48
    return-void
.end method
