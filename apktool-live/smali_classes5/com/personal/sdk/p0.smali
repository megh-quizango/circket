.class public final Lcom/personal/sdk/p0;
.super Lcom/google/android/gms/ads/FullScreenContentCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lcom/personal/sdk/s0;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/s0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/p0;->a:Lcom/personal/sdk/s0;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/gms/ads/FullScreenContentCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAdDismissedFullScreenContent()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/personal/sdk/p0;->a:Lcom/personal/sdk/s0;

    .line 5
    .line 6
    iget-object v1, v0, Lcom/personal/sdk/s0;->a:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-static {v1}, Lcom/personal/sdk/r0;->b(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, Lcom/personal/sdk/s0;->a:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onAdFailedToShowFullScreenContent(Lcom/google/android/gms/ads/AdError;)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/personal/sdk/p0;->a:Lcom/personal/sdk/s0;

    .line 5
    .line 6
    iget-object v0, p1, Lcom/personal/sdk/s0;->a:Landroid/app/Activity;

    .line 7
    .line 8
    iget-object p1, p1, Lcom/personal/sdk/s0;->b:Lcom/personal/sdk/getDataListner;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lcom/personal/sdk/BaseSplashActivity;->access$600(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onAdShowedFullScreenContent()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 3
    .line 4
    return-void
.end method
