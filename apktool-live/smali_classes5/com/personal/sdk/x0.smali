.class public final Lcom/personal/sdk/x0;
.super Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/personal/sdk/getDataListner;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/x0;->a:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/x0;->b:Lcom/personal/sdk/getDataListner;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/personal/sdk/x0;->a:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/personal/sdk/x0;->b:Lcom/personal/sdk/getDataListner;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/personal/sdk/BaseSplashActivity;->access$700(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 6
    .line 7
    .line 8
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
    iget-object v0, p0, Lcom/personal/sdk/x0;->a:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->show(Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/personal/sdk/v0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/personal/sdk/v0;-><init>(Lcom/personal/sdk/x0;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->setFullScreenContentCallback(Lcom/google/android/gms/ads/FullScreenContentCallback;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
