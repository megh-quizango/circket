.class public final synthetic Lg0/a0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Lg0/e;

.field public final synthetic k:Lg0/l;


# direct methods
.method public synthetic constructor <init>(Lg0/e;Lg0/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/a0;->j:Lg0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/a0;->k:Lg0/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzx:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 2
    .line 3
    sget-object v1, Lg0/s0;->j:Lg0/h;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    iget-object v3, p0, Lg0/a0;->j:Lg0/e;

    .line 7
    .line 8
    invoke-virtual {v3, v2, v0, v1}, Lg0/e;->x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ld0/c;

    .line 12
    .line 13
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/4 v4, 0x4

    .line 22
    invoke-direct {v0, v4, v2, v3}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lg0/a0;->k:Lg0/l;

    .line 26
    .line 27
    check-cast v2, Ln4/c;

    .line 28
    .line 29
    invoke-virtual {v2, v1, v0}, Ln4/c;->b(Lg0/h;Ld0/c;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
