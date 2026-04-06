.class public final Lcom/personal/sdk/o;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Lcom/personal/sdk/getDataListner;

.field public final synthetic o:Lcom/personal/sdk/BaseSplashActivity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/personal/sdk/BaseSplashActivity;Lcom/personal/sdk/getDataListner;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/personal/sdk/o;->o:Lcom/personal/sdk/BaseSplashActivity;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/personal/sdk/o;->j:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/personal/sdk/o;->k:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/personal/sdk/o;->l:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p6, p0, Lcom/personal/sdk/o;->m:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p3, p0, Lcom/personal/sdk/o;->n:Lcom/personal/sdk/getDataListner;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/personal/sdk/o;->o:Lcom/personal/sdk/BaseSplashActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    sget-object p1, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    sget-object p1, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 22
    .line 23
    .line 24
    iget-object v3, v0, Lcom/personal/sdk/BaseSplashActivity;->versionName:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v5, p0, Lcom/personal/sdk/o;->m:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v6, p0, Lcom/personal/sdk/o;->n:Lcom/personal/sdk/getDataListner;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/personal/sdk/o;->j:Landroid/app/Activity;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/personal/sdk/o;->k:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v4, p0, Lcom/personal/sdk/o;->l:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual/range {v0 .. v6}, Lcom/personal/sdk/BaseSplashActivity;->ADSinit(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void

    .line 40
    :cond_1
    new-instance p1, Landroid/content/Intent;

    .line 41
    .line 42
    const-string v0, "android.settings.SETTINGS"

    .line 43
    .line 44
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->launchSomeActivity:Landroidx/activity/result/ActivityResultLauncher;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Landroidx/activity/result/ActivityResultLauncher;->launch(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method
