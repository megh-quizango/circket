.class public final Lcom/personal/sdk/f1;
.super Lcom/google/android/gms/ads/FullScreenContentCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lcom/personal/sdk/h1;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/h1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/f1;->a:Lcom/personal/sdk/h1;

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
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    sput-object p1, Lcom/personal/sdk/FlowManage;->rewardedAd:Lcom/google/android/gms/ads/rewarded/RewardedAd;

    .line 6
    .line 7
    iget-object p1, p0, Lcom/personal/sdk/f1;->a:Lcom/personal/sdk/h1;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/personal/sdk/h1;->a:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->access$2000(Landroid/app/Activity;)V

    .line 12
    .line 13
    .line 14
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
