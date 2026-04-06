.class public final Lcom/personal/sdk/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/activity/result/ActivityResultCallback;


# instance fields
.field public final synthetic j:Lcom/personal/sdk/BaseSplashActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/BaseSplashActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/l;->j:Lcom/personal/sdk/BaseSplashActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onActivityResult(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/personal/sdk/l;->j:Lcom/personal/sdk/BaseSplashActivity;

    .line 2
    .line 3
    check-cast p1, Landroidx/activity/result/ActivityResult;

    .line 4
    .line 5
    :try_start_0
    invoke-static {v0}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    sget-object p1, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 24
    .line 25
    .line 26
    iget-object v2, v0, Lcom/personal/sdk/BaseSplashActivity;->versionCode:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v3, v0, Lcom/personal/sdk/BaseSplashActivity;->versionName:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/personal/sdk/BaseSplashActivity;->access$000(Lcom/personal/sdk/BaseSplashActivity;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    iget-object v5, v0, Lcom/personal/sdk/BaseSplashActivity;->FirebaseRemoteAppId:Ljava/lang/String;

    .line 35
    .line 36
    sget-object v6, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 37
    .line 38
    move-object v1, v0

    .line 39
    invoke-virtual/range {v0 .. v6}, Lcom/personal/sdk/BaseSplashActivity;->ADSinit(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    const-string p1, "Check Again internet still not connected.."

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-static {v0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    :catch_0
    :cond_1
    return-void
.end method
