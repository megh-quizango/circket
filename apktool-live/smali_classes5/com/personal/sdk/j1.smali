.class public final Lcom/personal/sdk/j1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/facebook/ads/RewardedVideoAdListener;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/facebook/ads/RewardedVideoAd;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/facebook/ads/RewardedVideoAd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/j1;->a:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/j1;->b:Lcom/facebook/ads/RewardedVideoAd;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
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
    iget-object p1, p0, Lcom/personal/sdk/j1;->a:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isDismissInterstitialAdDialog(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 8
    .line 9
    iget-object p1, p0, Lcom/personal/sdk/j1;->b:Lcom/facebook/ads/RewardedVideoAd;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/facebook/ads/RewardedVideoAd;->show()Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onError(Lcom/facebook/ads/Ad;Lcom/facebook/ads/AdError;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/personal/sdk/j1;->a:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->access$2100(Landroid/app/Activity;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onLoggingImpression(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onRewardedVideoClosed()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/personal/sdk/j1;->a:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/personal/sdk/FlowManage;->isDismissInterstitialAdDialog(Landroid/app/Activity;)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onRewardedVideoCompleted()V
    .locals 0

    .line 1
    return-void
.end method
