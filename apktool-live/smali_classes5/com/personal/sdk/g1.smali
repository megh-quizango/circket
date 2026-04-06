.class public final Lcom/personal/sdk/g1;
.super Lcom/google/android/gms/ads/AdListener;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Lcom/facebook/ads/NativeAdLayout;

.field public final synthetic l:Landroid/widget/ImageView;

.field public final synthetic m:Z

.field public final synthetic n:I

.field public final synthetic o:Lcom/personal/sdk/FlowManage;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/g1;->o:Lcom/personal/sdk/FlowManage;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/g1;->j:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/g1;->k:Lcom/facebook/ads/NativeAdLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/g1;->l:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/personal/sdk/g1;->m:Z

    .line 10
    .line 11
    iput p6, p0, Lcom/personal/sdk/g1;->n:I

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/google/android/gms/ads/AdListener;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onAdFailedToLoad(Lcom/google/android/gms/ads/LoadAdError;)V
    .locals 11

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 3
    .line 4
    const-string v0, "failed"

    .line 5
    .line 6
    sput-object v0, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 10
    .line 11
    sget-object v0, Lcom/personal/sdk/AdConstValue;->FacebookFailToAdmob:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, p1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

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
    const/4 v0, 0x1

    .line 22
    iget-boolean v1, p0, Lcom/personal/sdk/g1;->m:Z

    .line 23
    .line 24
    iget-object v2, p0, Lcom/personal/sdk/g1;->l:Landroid/widget/ImageView;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/personal/sdk/g1;->k:Lcom/facebook/ads/NativeAdLayout;

    .line 27
    .line 28
    iget-object v4, p0, Lcom/personal/sdk/g1;->j:Landroid/app/Activity;

    .line 29
    .line 30
    if-ne p1, v0, :cond_0

    .line 31
    .line 32
    iget p1, p0, Lcom/personal/sdk/g1;->n:I

    .line 33
    .line 34
    invoke-static {v4, v3, v2, v1, p1}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    sget p1, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 39
    .line 40
    iget v10, p0, Lcom/personal/sdk/g1;->n:I

    .line 41
    .line 42
    if-ne v10, p1, :cond_1

    .line 43
    .line 44
    iget-object v8, p0, Lcom/personal/sdk/g1;->l:Landroid/widget/ImageView;

    .line 45
    .line 46
    iget-boolean v9, p0, Lcom/personal/sdk/g1;->m:Z

    .line 47
    .line 48
    iget-object v5, p0, Lcom/personal/sdk/g1;->o:Lcom/personal/sdk/FlowManage;

    .line 49
    .line 50
    iget-object v6, p0, Lcom/personal/sdk/g1;->j:Landroid/app/Activity;

    .line 51
    .line 52
    iget-object v7, p0, Lcom/personal/sdk/g1;->k:Lcom/facebook/ads/NativeAdLayout;

    .line 53
    .line 54
    invoke-static/range {v5 .. v10}, Lcom/personal/sdk/FlowManage;->access$1100(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    sget p1, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 59
    .line 60
    if-ne v10, p1, :cond_2

    .line 61
    .line 62
    iget-object v8, p0, Lcom/personal/sdk/g1;->l:Landroid/widget/ImageView;

    .line 63
    .line 64
    iget-boolean v9, p0, Lcom/personal/sdk/g1;->m:Z

    .line 65
    .line 66
    iget-object v5, p0, Lcom/personal/sdk/g1;->o:Lcom/personal/sdk/FlowManage;

    .line 67
    .line 68
    iget-object v6, p0, Lcom/personal/sdk/g1;->j:Landroid/app/Activity;

    .line 69
    .line 70
    iget-object v7, p0, Lcom/personal/sdk/g1;->k:Lcom/facebook/ads/NativeAdLayout;

    .line 71
    .line 72
    invoke-static/range {v5 .. v10}, Lcom/personal/sdk/FlowManage;->access$1200(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_2
    sget p1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 77
    .line 78
    if-ne v10, p1, :cond_3

    .line 79
    .line 80
    iget-object p1, p0, Lcom/personal/sdk/g1;->o:Lcom/personal/sdk/FlowManage;

    .line 81
    .line 82
    invoke-static {p1, v4, v3}, Lcom/personal/sdk/FlowManage;->access$200(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_3
    invoke-static {v4, v3, v2, v1, v10}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 87
    .line 88
    .line 89
    return-void
.end method
