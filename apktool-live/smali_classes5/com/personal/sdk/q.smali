.class public final Lcom/personal/sdk/q;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/facebook/ads/AdListener;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/facebook/ads/NativeAdLayout;

.field public final synthetic c:Landroid/widget/ImageView;

.field public final synthetic d:Z

.field public final synthetic e:I

.field public final synthetic f:Lcom/facebook/ads/AdView;

.field public final synthetic g:Lcom/personal/sdk/FlowManage;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZILcom/facebook/ads/AdView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/q;->g:Lcom/personal/sdk/FlowManage;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/q;->a:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/q;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/q;->c:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/personal/sdk/q;->d:Z

    .line 10
    .line 11
    iput p6, p0, Lcom/personal/sdk/q;->e:I

    .line 12
    .line 13
    iput-object p7, p0, Lcom/personal/sdk/q;->f:Lcom/facebook/ads/AdView;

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
    .locals 1

    .line 1
    const/4 p1, 0x1

    .line 2
    sput-boolean p1, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/personal/sdk/q;->f:Lcom/facebook/ads/AdView;

    .line 5
    .line 6
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iget-object v0, p0, Lcom/personal/sdk/q;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    const-string p1, "showing"

    .line 15
    .line 16
    sput-object p1, Lcom/personal/sdk/FlowManage;->isFbMidRectangleLoading:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 19
    .line 20
    .line 21
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 28
    .line 29
    return-void
.end method

.method public final onError(Lcom/facebook/ads/Ad;Lcom/facebook/ads/AdError;)V
    .locals 6

    .line 1
    const/4 p1, 0x1

    .line 2
    sput-boolean p1, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 3
    .line 4
    const-string p2, "Error"

    .line 5
    .line 6
    sput-object p2, Lcom/personal/sdk/FlowManage;->isFbMidRectangleLoading:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    sput-object p2, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 10
    .line 11
    sget-object p2, Lcom/personal/sdk/AdConstValue;->FacebookFailToAdmob:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-ne p2, p1, :cond_0

    .line 23
    .line 24
    iget-boolean v4, p0, Lcom/personal/sdk/q;->d:Z

    .line 25
    .line 26
    iget v5, p0, Lcom/personal/sdk/q;->e:I

    .line 27
    .line 28
    iget-object v0, p0, Lcom/personal/sdk/q;->g:Lcom/personal/sdk/FlowManage;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/personal/sdk/q;->a:Landroid/app/Activity;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/personal/sdk/q;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 33
    .line 34
    iget-object v3, p0, Lcom/personal/sdk/q;->c:Landroid/widget/ImageView;

    .line 35
    .line 36
    invoke-static/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->access$300(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-boolean p1, p0, Lcom/personal/sdk/q;->d:Z

    .line 41
    .line 42
    iget p2, p0, Lcom/personal/sdk/q;->e:I

    .line 43
    .line 44
    iget-object v0, p0, Lcom/personal/sdk/q;->a:Landroid/app/Activity;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/personal/sdk/q;->b:Lcom/facebook/ads/NativeAdLayout;

    .line 47
    .line 48
    iget-object v2, p0, Lcom/personal/sdk/q;->c:Landroid/widget/ImageView;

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
