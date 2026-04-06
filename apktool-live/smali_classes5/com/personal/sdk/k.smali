.class public final Lcom/personal/sdk/k;
.super Lcom/google/android/gms/ads/AdListener;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Lcom/facebook/ads/NativeAdLayout;

.field public final synthetic l:Lcom/google/android/gms/ads/AdView;

.field public final synthetic m:Lcom/personal/sdk/FlowManage;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Lcom/google/android/gms/ads/AdView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/k;->m:Lcom/personal/sdk/FlowManage;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/k;->j:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/k;->k:Lcom/facebook/ads/NativeAdLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/k;->l:Lcom/google/android/gms/ads/AdView;

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/google/android/gms/ads/AdListener;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onAdClicked()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAdClosed()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAdFailedToLoad(Lcom/google/android/gms/ads/LoadAdError;)V
    .locals 5

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 3
    .line 4
    const-string v0, "failed"

    .line 5
    .line 6
    sput-object v0, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 7
    .line 8
    sget-object v0, Lcom/personal/sdk/AdConstValue;->FacebookFailToAdmob:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x1

    .line 20
    iget-object v3, p0, Lcom/personal/sdk/k;->k:Lcom/facebook/ads/NativeAdLayout;

    .line 21
    .line 22
    iget-object v4, p0, Lcom/personal/sdk/k;->j:Landroid/app/Activity;

    .line 23
    .line 24
    if-ne v0, v2, :cond_0

    .line 25
    .line 26
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 27
    .line 28
    invoke-static {v4, v3, p1, v1, v0}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object p1, p0, Lcom/personal/sdk/k;->m:Lcom/personal/sdk/FlowManage;

    .line 33
    .line 34
    invoke-static {p1, v4, v3}, Lcom/personal/sdk/FlowManage;->access$200(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final onAdImpression()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAdLoaded()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/personal/sdk/k;->k:Lcom/facebook/ads/NativeAdLayout;

    .line 3
    .line 4
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/personal/sdk/k;->l:Lcom/google/android/gms/ads/AdView;

    .line 8
    .line 9
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 10
    .line 11
    const-string v2, "showing"

    .line 12
    .line 13
    sput-object v2, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 23
    .line 24
    return-void
.end method

.method public final onAdOpened()V
    .locals 0

    .line 1
    return-void
.end method
