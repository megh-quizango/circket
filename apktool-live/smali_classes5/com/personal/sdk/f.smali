.class public final Lcom/personal/sdk/f;
.super Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/personal/sdk/getDataListner;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/f;->a:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/f;->b:Lcom/personal/sdk/getDataListner;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAdFailedToLoad(Lcom/google/android/gms/ads/LoadAdError;)V
    .locals 4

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
    iget-object v1, p0, Lcom/personal/sdk/f;->b:Lcom/personal/sdk/getDataListner;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/personal/sdk/f;->a:Landroid/app/Activity;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-ne p1, v3, :cond_2

    .line 18
    .line 19
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-ne p1, v3, :cond_1

    .line 30
    .line 31
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomInterstitialStatus:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-ne p1, v3, :cond_1

    .line 42
    .line 43
    sget-object p1, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomView()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    sput-boolean v3, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 58
    .line 59
    invoke-static {v2, v1, p1}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->newIntent(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_0
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 64
    .line 65
    invoke-static {v2}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 70
    .line 71
    invoke-static {v2}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    invoke-static {v2, v1}, Lcom/personal/sdk/BaseSplashActivity;->access$800(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final onAdLoaded(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/google/android/gms/ads/interstitial/InterstitialAd;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 5
    .line 6
    iget-object v0, p0, Lcom/personal/sdk/f;->a:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->show(Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/personal/sdk/c;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/personal/sdk/c;-><init>(Lcom/personal/sdk/f;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->setFullScreenContentCallback(Lcom/google/android/gms/ads/FullScreenContentCallback;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
