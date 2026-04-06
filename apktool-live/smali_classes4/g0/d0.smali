.class public final synthetic Lg0/d0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Lg0/e0;


# direct methods
.method public synthetic constructor <init>(Lg0/e0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/d0;->j:Lg0/e0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lg0/d0;->j:Lg0/e0;

    .line 2
    .line 3
    iget-object v1, v0, Lg0/e0;->n:Lg0/e;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v1, v2}, Lg0/e;->r(I)V

    .line 7
    .line 8
    .line 9
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzx:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 10
    .line 11
    sget-object v3, Lg0/s0;->j:Lg0/h;

    .line 12
    .line 13
    iget v4, v0, Lg0/e0;->m:I

    .line 14
    .line 15
    invoke-virtual {v1, v4, v2, v3}, Lg0/e;->q(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v3}, Lg0/e0;->c(Lg0/h;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
