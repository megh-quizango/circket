.class public final Lcom/personal/sdk/y0;
.super Lcom/google/android/gms/ads/FullScreenContentCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lcom/personal/sdk/z0;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/y0;->a:Lcom/personal/sdk/z0;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/gms/ads/FullScreenContentCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAdClicked()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAdDismissedFullScreenContent()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    sput-object v0, Lcom/personal/sdk/FlowManage;->rewardedAd:Lcom/google/android/gms/ads/rewarded/RewardedAd;

    .line 6
    .line 7
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onAdFailedToShowFullScreenContent(Lcom/google/android/gms/ads/AdError;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-object p1, Lcom/personal/sdk/FlowManage;->rewardedAd:Lcom/google/android/gms/ads/rewarded/RewardedAd;

    .line 3
    .line 4
    iget-object p1, p0, Lcom/personal/sdk/y0;->a:Lcom/personal/sdk/z0;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/personal/sdk/z0;->a:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->access$1900(Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onAdImpression()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAdShowedFullScreenContent()V
    .locals 0

    .line 1
    return-void
.end method
