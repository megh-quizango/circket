.class public final Lcom/personal/sdk/c0;
.super Lcom/google/android/gms/ads/AdListener;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroid/app/Activity;

.field public final synthetic l:Lcom/facebook/ads/NativeAdLayout;

.field public final synthetic m:Landroid/widget/ImageView;

.field public final synthetic n:Z

.field public final synthetic o:Lcom/google/android/gms/ads/AdView;

.field public final synthetic p:Lcom/personal/sdk/FlowManage;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/FlowManage;ILandroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZLcom/google/android/gms/ads/AdView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/c0;->p:Lcom/personal/sdk/FlowManage;

    .line 2
    .line 3
    iput p2, p0, Lcom/personal/sdk/c0;->j:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/c0;->k:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/c0;->l:Lcom/facebook/ads/NativeAdLayout;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/personal/sdk/c0;->m:Landroid/widget/ImageView;

    .line 10
    .line 11
    iput-boolean p6, p0, Lcom/personal/sdk/c0;->n:Z

    .line 12
    .line 13
    iput-object p7, p0, Lcom/personal/sdk/c0;->o:Lcom/google/android/gms/ads/AdView;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/google/android/gms/ads/AdListener;-><init>()V

    .line 16
    .line 17
    .line 18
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
    .locals 12

    .line 1
    const/4 p1, 0x1

    .line 2
    sput-boolean p1, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 3
    .line 4
    const-string v0, "failed"

    .line 5
    .line 6
    sput-object v0, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 7
    .line 8
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iget v2, p0, Lcom/personal/sdk/c0;->j:I

    .line 12
    .line 13
    if-ne v2, v0, :cond_0

    .line 14
    .line 15
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 19
    .line 20
    if-ne v2, v0, :cond_1

    .line 21
    .line 22
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 26
    .line 27
    if-ne v2, v0, :cond_2

    .line 28
    .line 29
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 33
    .line 34
    :goto_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->FacebookFailToAdmob:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-boolean v1, p0, Lcom/personal/sdk/c0;->n:Z

    .line 46
    .line 47
    iget-object v3, p0, Lcom/personal/sdk/c0;->m:Landroid/widget/ImageView;

    .line 48
    .line 49
    iget-object v4, p0, Lcom/personal/sdk/c0;->l:Lcom/facebook/ads/NativeAdLayout;

    .line 50
    .line 51
    iget-object v5, p0, Lcom/personal/sdk/c0;->k:Landroid/app/Activity;

    .line 52
    .line 53
    if-ne v0, p1, :cond_3

    .line 54
    .line 55
    invoke-static {v5, v4, v3, v1, v2}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_3
    sget p1, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 60
    .line 61
    iget v11, p0, Lcom/personal/sdk/c0;->j:I

    .line 62
    .line 63
    if-ne v11, p1, :cond_4

    .line 64
    .line 65
    iget-object v9, p0, Lcom/personal/sdk/c0;->m:Landroid/widget/ImageView;

    .line 66
    .line 67
    iget-boolean v10, p0, Lcom/personal/sdk/c0;->n:Z

    .line 68
    .line 69
    iget-object v6, p0, Lcom/personal/sdk/c0;->p:Lcom/personal/sdk/FlowManage;

    .line 70
    .line 71
    iget-object v7, p0, Lcom/personal/sdk/c0;->k:Landroid/app/Activity;

    .line 72
    .line 73
    iget-object v8, p0, Lcom/personal/sdk/c0;->l:Lcom/facebook/ads/NativeAdLayout;

    .line 74
    .line 75
    invoke-static/range {v6 .. v11}, Lcom/personal/sdk/FlowManage;->access$700(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_4
    sget p1, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 80
    .line 81
    if-ne v11, p1, :cond_5

    .line 82
    .line 83
    iget-object v9, p0, Lcom/personal/sdk/c0;->m:Landroid/widget/ImageView;

    .line 84
    .line 85
    iget-boolean v10, p0, Lcom/personal/sdk/c0;->n:Z

    .line 86
    .line 87
    iget-object v6, p0, Lcom/personal/sdk/c0;->p:Lcom/personal/sdk/FlowManage;

    .line 88
    .line 89
    iget-object v7, p0, Lcom/personal/sdk/c0;->k:Landroid/app/Activity;

    .line 90
    .line 91
    iget-object v8, p0, Lcom/personal/sdk/c0;->l:Lcom/facebook/ads/NativeAdLayout;

    .line 92
    .line 93
    invoke-static/range {v6 .. v11}, Lcom/personal/sdk/FlowManage;->access$800(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_5
    sget p1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 98
    .line 99
    if-ne v11, p1, :cond_6

    .line 100
    .line 101
    iget-object p1, p0, Lcom/personal/sdk/c0;->p:Lcom/personal/sdk/FlowManage;

    .line 102
    .line 103
    invoke-static {p1, v5, v4}, Lcom/personal/sdk/FlowManage;->access$200(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_6
    invoke-static {v5, v4, v3, v1, v11}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public final onAdImpression()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAdLoaded()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 3
    .line 4
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 5
    .line 6
    iget-object v1, p0, Lcom/personal/sdk/c0;->o:Lcom/google/android/gms/ads/AdView;

    .line 7
    .line 8
    iget v2, p0, Lcom/personal/sdk/c0;->j:I

    .line 9
    .line 10
    if-ne v2, v0, :cond_0

    .line 11
    .line 12
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 16
    .line 17
    if-ne v2, v0, :cond_1

    .line 18
    .line 19
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 23
    .line 24
    if-ne v2, v0, :cond_2

    .line 25
    .line 26
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 30
    .line 31
    :goto_0
    iget-object v0, p0, Lcom/personal/sdk/c0;->m:Landroid/widget/ImageView;

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    const/16 v3, 0x8

    .line 36
    .line 37
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    :cond_3
    const/4 v0, 0x0

    .line 41
    iget-object v3, p0, Lcom/personal/sdk/c0;->l:Lcom/facebook/ads/NativeAdLayout;

    .line 42
    .line 43
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 47
    .line 48
    .line 49
    const-string v0, "showing"

    .line 50
    .line 51
    sput-object v0, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v3, v1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    if-ne v2, v0, :cond_4

    .line 60
    .line 61
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 62
    .line 63
    return-void

    .line 64
    :cond_4
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 65
    .line 66
    if-ne v2, v0, :cond_5

    .line 67
    .line 68
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 69
    .line 70
    return-void

    .line 71
    :cond_5
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 72
    .line 73
    if-ne v2, v0, :cond_6

    .line 74
    .line 75
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 76
    .line 77
    return-void

    .line 78
    :cond_6
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 79
    .line 80
    return-void
.end method

.method public final onAdOpened()V
    .locals 0

    .line 1
    return-void
.end method
