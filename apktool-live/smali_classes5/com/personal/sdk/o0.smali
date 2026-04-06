.class public final Lcom/personal/sdk/o0;
.super Lcom/google/android/gms/ads/FullScreenContentCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lcom/personal/sdk/u0;

.field public final synthetic b:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/personal/sdk/u0;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/personal/sdk/o0;->a:Lcom/personal/sdk/u0;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/personal/sdk/o0;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/google/android/gms/ads/FullScreenContentCallback;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAdDismissedFullScreenContent()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/personal/sdk/MyFileApp;->appOpenAd:Lcom/google/android/gms/ads/appopen/AppOpenAd;

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    sput-boolean v0, Lcom/personal/sdk/r0;->b:Z

    .line 6
    .line 7
    iget-object v0, p0, Lcom/personal/sdk/o0;->a:Lcom/personal/sdk/u0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/personal/sdk/o0;->b:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/personal/sdk/r0;->b(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onAdFailedToShowFullScreenContent(Lcom/google/android/gms/ads/AdError;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-object p1, Lcom/personal/sdk/MyFileApp;->appOpenAd:Lcom/google/android/gms/ads/appopen/AppOpenAd;

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    sput-boolean p1, Lcom/personal/sdk/r0;->b:Z

    .line 6
    .line 7
    iget-object p1, p0, Lcom/personal/sdk/o0;->a:Lcom/personal/sdk/u0;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/personal/sdk/o0;->b:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/personal/sdk/r0;->b(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onAdShowedFullScreenContent()V
    .locals 0

    .line 1
    return-void
.end method
