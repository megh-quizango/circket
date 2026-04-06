.class public final Lcom/personal/sdk/c;
.super Lcom/google/android/gms/ads/FullScreenContentCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lcom/personal/sdk/f;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/c;->a:Lcom/personal/sdk/f;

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
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/personal/sdk/c;->a:Lcom/personal/sdk/f;

    .line 5
    .line 6
    iget-object v1, v0, Lcom/personal/sdk/f;->a:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-static {v1}, Lcom/personal/sdk/r0;->b(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, Lcom/personal/sdk/f;->a:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onAdFailedToShowFullScreenContent(Lcom/google/android/gms/ads/AdError;)V
    .locals 3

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
    iget-object v1, p0, Lcom/personal/sdk/c;->a:Lcom/personal/sdk/f;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-ne p1, v2, :cond_2

    .line 16
    .line 17
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-ne p1, v2, :cond_1

    .line 28
    .line 29
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomInterstitialStatus:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-ne p1, v2, :cond_1

    .line 40
    .line 41
    sget-object p1, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomView()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_0

    .line 54
    .line 55
    sput-boolean v2, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 56
    .line 57
    iget-object v0, v1, Lcom/personal/sdk/f;->a:Landroid/app/Activity;

    .line 58
    .line 59
    iget-object v1, v1, Lcom/personal/sdk/f;->b:Lcom/personal/sdk/getDataListner;

    .line 60
    .line 61
    invoke-static {v0, v1, p1}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->newIntent(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 66
    .line 67
    iget-object p1, v1, Lcom/personal/sdk/f;->a:Landroid/app/Activity;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 74
    .line 75
    iget-object p1, v1, Lcom/personal/sdk/f;->a:Landroid/app/Activity;

    .line 76
    .line 77
    invoke-static {p1}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    iget-object p1, v1, Lcom/personal/sdk/f;->a:Landroid/app/Activity;

    .line 82
    .line 83
    iget-object v0, v1, Lcom/personal/sdk/f;->b:Lcom/personal/sdk/getDataListner;

    .line 84
    .line 85
    invoke-static {p1, v0}, Lcom/personal/sdk/BaseSplashActivity;->access$800(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final onAdShowedFullScreenContent()V
    .locals 0

    .line 1
    return-void
.end method
