.class public final synthetic Lg0/w;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Lg0/e;

.field public final synthetic k:Lg0/b;


# direct methods
.method public synthetic constructor <init>(Lg0/e;Lg0/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/w;->j:Lg0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/w;->k:Lg0/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzx:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 2
    .line 3
    sget-object v1, Lg0/s0;->j:Lg0/h;

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    iget-object v3, p0, Lg0/w;->j:Lg0/e;

    .line 7
    .line 8
    invoke-virtual {v3, v2, v0, v1}, Lg0/e;->x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lg0/w;->k:Lg0/b;

    .line 12
    .line 13
    check-cast v0, Ln4/c;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ln4/c;->a(Lg0/h;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
