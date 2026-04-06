.class public final synthetic Lg0/x;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Lg0/e;

.field public final synthetic k:Lg0/h;


# direct methods
.method public synthetic constructor <init>(Lg0/e;Lg0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/x;->j:Lg0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/x;->k:Lg0/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lg0/x;->j:Lg0/e;

    .line 2
    .line 3
    iget-object v1, p0, Lg0/x;->k:Lg0/h;

    .line 4
    .line 5
    iget-object v2, v0, Lg0/e;->f:Lg0/s;

    .line 6
    .line 7
    iget-object v2, v2, Lg0/s;->b:Lg0/m;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lg0/e;->f:Lg0/s;

    .line 12
    .line 13
    iget-object v0, v0, Lg0/s;->b:Lg0/m;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->s(Lg0/h;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const-string v0, "BillingClient"

    .line 23
    .line 24
    const-string v1, "No valid listener is set in BroadcastManager"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
