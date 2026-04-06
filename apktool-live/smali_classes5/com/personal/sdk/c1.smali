.class public final Lcom/personal/sdk/c1;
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
    iput-object p1, p0, Lcom/personal/sdk/c1;->o:Lcom/personal/sdk/FlowManage;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/c1;->j:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/c1;->k:Lcom/facebook/ads/NativeAdLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/c1;->l:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/personal/sdk/c1;->m:Z

    .line 10
    .line 11
    iput p6, p0, Lcom/personal/sdk/c1;->n:I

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
    .locals 6

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 3
    .line 4
    const-string p1, "failed"

    .line 5
    .line 6
    sput-object p1, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 10
    .line 11
    iget-boolean v4, p0, Lcom/personal/sdk/c1;->m:Z

    .line 12
    .line 13
    iget v5, p0, Lcom/personal/sdk/c1;->n:I

    .line 14
    .line 15
    iget-object v0, p0, Lcom/personal/sdk/c1;->o:Lcom/personal/sdk/FlowManage;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/personal/sdk/c1;->j:Landroid/app/Activity;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/personal/sdk/c1;->k:Lcom/facebook/ads/NativeAdLayout;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/personal/sdk/c1;->l:Landroid/widget/ImageView;

    .line 22
    .line 23
    invoke-static/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->access$1000(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
