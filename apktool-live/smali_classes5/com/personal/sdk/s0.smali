.class public final Lcom/personal/sdk/s0;
.super Lcom/google/android/gms/ads/appopen/AppOpenAd$AppOpenAdLoadCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/personal/sdk/getDataListner;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/s0;->a:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/s0;->b:Lcom/personal/sdk/getDataListner;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/google/android/gms/ads/appopen/AppOpenAd$AppOpenAdLoadCallback;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAdFailedToLoad(Lcom/google/android/gms/ads/LoadAdError;)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/personal/sdk/s0;->a:Landroid/app/Activity;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/personal/sdk/s0;->b:Lcom/personal/sdk/getDataListner;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/personal/sdk/BaseSplashActivity;->access$600(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onAdLoaded(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/google/android/gms/ads/appopen/AppOpenAd;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/personal/sdk/s0;->a:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/google/android/gms/ads/appopen/AppOpenAd;->show(Landroid/app/Activity;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/personal/sdk/p0;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/personal/sdk/p0;-><init>(Lcom/personal/sdk/s0;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/google/android/gms/ads/appopen/AppOpenAd;->setFullScreenContentCallback(Lcom/google/android/gms/ads/FullScreenContentCallback;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
