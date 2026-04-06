.class public final Lcom/personal/sdk/o1;
.super Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/o1;->a:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAdFailedToLoad(Lcom/google/android/gms/ads/LoadAdError;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/personal/sdk/o1;->a:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->access$1400(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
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
    iget-object v0, p0, Lcom/personal/sdk/o1;->a:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/personal/sdk/FlowManage;->isDismissInterstitialAdDialog(Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->show(Landroid/app/Activity;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lcom/personal/sdk/m1;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/personal/sdk/m1;-><init>(Lcom/personal/sdk/o1;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->setFullScreenContentCallback(Lcom/google/android/gms/ads/FullScreenContentCallback;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
