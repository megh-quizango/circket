.class public final Lcom/personal/sdk/u;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:Lcom/personal/sdk/a0;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/a0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/u;->j:Lcom/personal/sdk/a0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object p1, p0, Lcom/personal/sdk/u;->j:Lcom/personal/sdk/a0;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/personal/sdk/a0;->o:Lcom/personal/sdk/BaseSplashActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 24
    .line 25
    .line 26
    iget-object v1, p1, Lcom/personal/sdk/a0;->o:Lcom/personal/sdk/BaseSplashActivity;

    .line 27
    .line 28
    iget-object v2, p1, Lcom/personal/sdk/a0;->k:Landroid/app/Activity;

    .line 29
    .line 30
    iget-object v3, p1, Lcom/personal/sdk/a0;->j:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v4, v1, Lcom/personal/sdk/BaseSplashActivity;->versionName:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v5, p1, Lcom/personal/sdk/a0;->n:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v6, p1, Lcom/personal/sdk/a0;->l:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v7, p1, Lcom/personal/sdk/a0;->m:Lcom/personal/sdk/getDataListner;

    .line 39
    .line 40
    invoke-virtual/range {v1 .. v7}, Lcom/personal/sdk/BaseSplashActivity;->ADSinit(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void

    .line 44
    :cond_1
    new-instance p1, Landroid/content/Intent;

    .line 45
    .line 46
    const-string v0, "android.settings.SETTINGS"

    .line 47
    .line 48
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->launchSomeActivity:Landroidx/activity/result/ActivityResultLauncher;

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Landroidx/activity/result/ActivityResultLauncher;->launch(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
