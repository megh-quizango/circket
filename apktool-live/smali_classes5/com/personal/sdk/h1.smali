.class public final Lcom/personal/sdk/h1;
.super Lcom/google/android/gms/ads/rewarded/RewardedAdLoadCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/h1;->a:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/gms/ads/rewarded/RewardedAdLoadCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAdFailedToLoad(Lcom/google/android/gms/ads/LoadAdError;)V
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
    iget-object p1, p0, Lcom/personal/sdk/h1;->a:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->access$2000(Landroid/app/Activity;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onAdLoaded(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/google/android/gms/ads/rewarded/RewardedAd;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/personal/sdk/h1;->a:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/personal/sdk/FlowManage;->isDismissInterstitialAdDialog(Landroid/app/Activity;)V

    .line 6
    .line 7
    .line 8
    sput-object p1, Lcom/personal/sdk/FlowManage;->rewardedAd:Lcom/google/android/gms/ads/rewarded/RewardedAd;

    .line 9
    .line 10
    new-instance p1, Lcom/google/android/gms/ads/rewarded/ServerSideVerificationOptions$Builder;

    .line 11
    .line 12
    invoke-direct {p1}, Lcom/google/android/gms/ads/rewarded/ServerSideVerificationOptions$Builder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "SAMPLE_CUSTOM_DATA_STRING"

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Lcom/google/android/gms/ads/rewarded/ServerSideVerificationOptions$Builder;->setCustomData(Ljava/lang/String;)Lcom/google/android/gms/ads/rewarded/ServerSideVerificationOptions$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/google/android/gms/ads/rewarded/ServerSideVerificationOptions$Builder;->build()Lcom/google/android/gms/ads/rewarded/ServerSideVerificationOptions;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object v1, Lcom/personal/sdk/FlowManage;->rewardedAd:Lcom/google/android/gms/ads/rewarded/RewardedAd;

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Lcom/google/android/gms/ads/rewarded/RewardedAd;->setServerSideVerificationOptions(Lcom/google/android/gms/ads/rewarded/ServerSideVerificationOptions;)V

    .line 28
    .line 29
    .line 30
    sget-object p1, Lcom/personal/sdk/FlowManage;->rewardedAd:Lcom/google/android/gms/ads/rewarded/RewardedAd;

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 36
    .line 37
    sget-object p1, Lcom/personal/sdk/FlowManage;->rewardedAd:Lcom/google/android/gms/ads/rewarded/RewardedAd;

    .line 38
    .line 39
    new-instance v1, Lcom/personal/sdk/d1;

    .line 40
    .line 41
    invoke-direct {v1}, Lcom/personal/sdk/d1;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0, v1}, Lcom/google/android/gms/ads/rewarded/RewardedAd;->show(Landroid/app/Activity;Lcom/google/android/gms/ads/OnUserEarnedRewardListener;)V

    .line 45
    .line 46
    .line 47
    sget-object p1, Lcom/personal/sdk/FlowManage;->rewardedAd:Lcom/google/android/gms/ads/rewarded/RewardedAd;

    .line 48
    .line 49
    new-instance v0, Lcom/personal/sdk/f1;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Lcom/personal/sdk/f1;-><init>(Lcom/personal/sdk/h1;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Lcom/google/android/gms/ads/rewarded/RewardedAd;->setFullScreenContentCallback(Lcom/google/android/gms/ads/FullScreenContentCallback;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    const/4 p1, 0x0

    .line 59
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 60
    .line 61
    invoke-static {v0}, Lcom/personal/sdk/FlowManage;->access$2000(Landroid/app/Activity;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
