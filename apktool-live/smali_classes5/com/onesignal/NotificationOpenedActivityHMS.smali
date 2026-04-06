.class public final Lcom/onesignal/NotificationOpenedActivityHMS;
.super Landroid/app/Activity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getApplicationContext(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v1}, Lt4/d;->b(Landroid/content/Context;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v1, Lkotlin/jvm/internal/l0;

    .line 22
    .line 23
    invoke-direct {v1}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lt4/d;->a()Lz4/b;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-class v3, Lf7/b;

    .line 31
    .line 32
    invoke-interface {v2, v3}, Lz4/b;->getService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iput-object v2, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 37
    .line 38
    new-instance v2, Lt4/b;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-direct {v2, v1, p0, v0, v3}, Lt4/b;-><init>(Lkotlin/jvm/internal/l0;Lcom/onesignal/NotificationOpenedActivityHMS;Landroid/content/Intent;Li9/e;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v2}, Lcom/onesignal/common/threading/b;->suspendifyBlocking(Ls9/c;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/onesignal/NotificationOpenedActivityHMS;->a()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 1

    .line 1
    const-string v0, "intent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/onesignal/NotificationOpenedActivityHMS;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
