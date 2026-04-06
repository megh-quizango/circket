.class public final Lcom/personal/sdk/a;
.super Lcom/google/android/gms/ads/FullScreenContentCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lcom/personal/sdk/d;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/a;->a:Lcom/personal/sdk/d;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/gms/ads/FullScreenContentCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAdDismissedFullScreenContent()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isFrontAdsTimerStart()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onAdFailedToShowFullScreenContent(Lcom/google/android/gms/ads/AdError;)V
    .locals 2

    .line 1
    sget-object p1, Lcom/personal/sdk/AdConstValue;->FacebookFailToAdmob:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x1

    .line 13
    iget-object v1, p0, Lcom/personal/sdk/a;->a:Lcom/personal/sdk/d;

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    iget-object p1, v1, Lcom/personal/sdk/d;->a:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isDismissInterstitialAdDialog(Landroid/app/Activity;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, v1, Lcom/personal/sdk/d;->a:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isFrontAdsTimerStart()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object p1, v1, Lcom/personal/sdk/d;->a:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->access$1500(Landroid/app/Activity;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final onAdShowedFullScreenContent()V
    .locals 0

    .line 1
    return-void
.end method
