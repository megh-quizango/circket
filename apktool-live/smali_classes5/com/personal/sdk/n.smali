.class public final Lcom/personal/sdk/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/facebook/ads/NativeAdListener;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/facebook/ads/NativeAdLayout;

.field public final synthetic c:Landroid/widget/ImageView;

.field public final synthetic d:Z

.field public final synthetic e:I

.field public final synthetic f:Lcom/facebook/ads/NativeBannerAd;

.field public final synthetic g:Lcom/personal/sdk/FlowManage;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZILcom/facebook/ads/NativeBannerAd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/n;->g:Lcom/personal/sdk/FlowManage;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/n;->a:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/n;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/n;->c:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/personal/sdk/n;->d:Z

    .line 10
    .line 11
    iput p6, p0, Lcom/personal/sdk/n;->e:I

    .line 12
    .line 13
    iput-object p7, p0, Lcom/personal/sdk/n;->f:Lcom/facebook/ads/NativeBannerAd;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onAdClicked(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAdLoaded(Lcom/facebook/ads/Ad;)V
    .locals 4

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/personal/sdk/n;->f:Lcom/facebook/ads/NativeBannerAd;

    .line 5
    .line 6
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadNativeMediumFb:Lcom/facebook/ads/NativeBannerAd;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/personal/sdk/n;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/personal/sdk/n;->c:Landroid/widget/ImageView;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/personal/sdk/n;->g:Lcom/personal/sdk/FlowManage;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/personal/sdk/n;->a:Landroid/app/Activity;

    .line 15
    .line 16
    invoke-static {v2, v3, p1, v0, v1}, Lcom/personal/sdk/FlowManage;->access$400(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onError(Lcom/facebook/ads/Ad;Lcom/facebook/ads/AdError;)V
    .locals 6

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 3
    .line 4
    const-string p2, "Error"

    .line 5
    .line 6
    sput-object p2, Lcom/personal/sdk/FlowManage;->isFbNativeMediumLoading:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    sput-object p2, Lcom/personal/sdk/FlowManage;->preloadNativeMediumFb:Lcom/facebook/ads/NativeBannerAd;

    .line 10
    .line 11
    sget-object p2, Lcom/personal/sdk/AdConstValue;->FacebookFailToAdmob:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {p2, p1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 p2, 0x1

    .line 22
    if-ne p1, p2, :cond_0

    .line 23
    .line 24
    iget-boolean v4, p0, Lcom/personal/sdk/n;->d:Z

    .line 25
    .line 26
    iget v5, p0, Lcom/personal/sdk/n;->e:I

    .line 27
    .line 28
    iget-object v0, p0, Lcom/personal/sdk/n;->g:Lcom/personal/sdk/FlowManage;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/personal/sdk/n;->a:Landroid/app/Activity;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/personal/sdk/n;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 33
    .line 34
    iget-object v3, p0, Lcom/personal/sdk/n;->c:Landroid/widget/ImageView;

    .line 35
    .line 36
    invoke-static/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->access$300(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-boolean p1, p0, Lcom/personal/sdk/n;->d:Z

    .line 41
    .line 42
    iget p2, p0, Lcom/personal/sdk/n;->e:I

    .line 43
    .line 44
    iget-object v0, p0, Lcom/personal/sdk/n;->a:Landroid/app/Activity;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/personal/sdk/n;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 47
    .line 48
    iget-object v2, p0, Lcom/personal/sdk/n;->c:Landroid/widget/ImageView;

    .line 49
    .line 50
    invoke-static {v0, v1, v2, p1, p2}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final onLoggingImpression(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onMediaDownloaded(Lcom/facebook/ads/Ad;)V
    .locals 0

    .line 1
    return-void
.end method
