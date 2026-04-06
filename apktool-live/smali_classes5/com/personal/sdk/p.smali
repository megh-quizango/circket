.class public final Lcom/personal/sdk/p;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/facebook/ads/AdListener;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/facebook/ads/NativeAdLayout;

.field public final synthetic c:Lcom/facebook/ads/AdView;

.field public final synthetic d:Lcom/personal/sdk/FlowManage;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Lcom/facebook/ads/AdView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/p;->d:Lcom/personal/sdk/FlowManage;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/p;->a:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/p;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/p;->c:Lcom/facebook/ads/AdView;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onAdClicked(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAdLoaded(Lcom/facebook/ads/Ad;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/personal/sdk/p;->c:Lcom/facebook/ads/AdView;

    .line 2
    .line 3
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iget-object v0, p0, Lcom/personal/sdk/p;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    const-string p1, "showing"

    .line 12
    .line 13
    sput-object p1, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 16
    .line 17
    .line 18
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 25
    .line 26
    return-void
.end method

.method public final onError(Lcom/facebook/ads/Ad;Lcom/facebook/ads/AdError;)V
    .locals 4

    .line 1
    const-string p1, "Error"

    .line 2
    .line 3
    sput-object p1, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 7
    .line 8
    sget-object p2, Lcom/personal/sdk/AdConstValue;->FacebookFailToAdmob:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    const/4 v1, 0x1

    .line 20
    iget-object v2, p0, Lcom/personal/sdk/p;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/personal/sdk/p;->a:Landroid/app/Activity;

    .line 23
    .line 24
    if-ne p2, v1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lcom/personal/sdk/p;->d:Lcom/personal/sdk/FlowManage;

    .line 27
    .line 28
    invoke-static {p1, v3, v2}, Lcom/personal/sdk/FlowManage;->access$000(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    sget p2, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 33
    .line 34
    invoke-static {v3, v2, p1, v0, p2}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final onLoggingImpression(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    return-void
.end method
