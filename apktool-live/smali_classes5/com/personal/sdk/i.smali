.class public final Lcom/personal/sdk/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/facebook/ads/InterstitialAdListener;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/personal/sdk/getDataListner;

.field public final synthetic c:Lcom/facebook/ads/InterstitialAd;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;Lcom/facebook/ads/InterstitialAd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/i;->a:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/i;->b:Lcom/personal/sdk/getDataListner;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/i;->c:Lcom/facebook/ads/InterstitialAd;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onAdClicked(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAdLoaded(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/personal/sdk/i;->c:Lcom/facebook/ads/InterstitialAd;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/facebook/ads/InterstitialAd;->show()Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onError(Lcom/facebook/ads/Ad;Lcom/facebook/ads/AdError;)V
    .locals 3

    .line 1
    sget-object p1, Lcom/personal/sdk/AdConstValue;->FacebookFailToAdmob:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-static {p1, p2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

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
    iget-object v0, p0, Lcom/personal/sdk/i;->b:Lcom/personal/sdk/getDataListner;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/personal/sdk/i;->a:Landroid/app/Activity;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    if-ne p1, v2, :cond_0

    .line 18
    .line 19
    invoke-static {v1, v0}, Lcom/personal/sdk/BaseSplashActivity;->access$600(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p1, p2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-ne p1, v2, :cond_2

    .line 34
    .line 35
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomInterstitialStatus:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p1, p2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-ne p1, v2, :cond_2

    .line 46
    .line 47
    sget-object p1, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomView()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    sput-boolean v2, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 62
    .line 63
    invoke-static {v1, v0, p1}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->newIntent(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    sput-boolean p2, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 68
    .line 69
    invoke-static {v1}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    sput-boolean p2, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 74
    .line 75
    invoke-static {v1}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final onInterstitialDismissed(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/personal/sdk/i;->a:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/personal/sdk/r0;->b(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onInterstitialDisplayed(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onLoggingImpression(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    return-void
.end method
