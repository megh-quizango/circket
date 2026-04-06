.class public Lcom/personal/sdk/MyFileApp;
.super Landroid/app/Application;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;
.implements Landroidx/lifecycle/LifecycleObserver;


# static fields
.field public static appOpenAd:Lcom/google/android/gms/ads/appopen/AppOpenAd; = null

.field public static isActivityPausedAfter:Z = false

.field public static isInterstitialAdsShowing:Z = false

.field public static isShowDeviceSetting:Z = false

.field public static isSplashAppOpenIsShowing:Z = true

.field public static visibleCustomView:Z = false


# instance fields
.field private appOpenAdManager:Lcom/personal/sdk/r0;

.field private currentActivity:Landroid/app/Activity;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/MyFileApp;->currentActivity:Landroid/app/Activity;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isActivityPausedAfter:Z

    .line 5
    .line 6
    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .locals 0
    .param p1    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .locals 0
    .param p1    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->isActivityPausedAfter:Z

    .line 3
    .line 4
    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/MyFileApp;->currentActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/personal/sdk/MyFileApp;->appOpenAdManager:Lcom/personal/sdk/r0;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-boolean v0, Lcom/personal/sdk/MyFileApp;->visibleCustomView:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-boolean v0, Lcom/personal/sdk/MyFileApp;->isActivityPausedAfter:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Lcom/personal/sdk/l0;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/personal/sdk/l0;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v0}, Lcom/personal/sdk/r0;->a(Landroid/app/Activity;Lcom/personal/sdk/u0;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    sget-boolean v0, Lcom/personal/sdk/r0;->b:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lcom/personal/sdk/MyFileApp;->currentActivity:Landroid/app/Activity;

    .line 6
    .line 7
    :cond_0
    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .locals 0
    .param p1    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public onAppBackgrounded()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/OnLifecycleEvent;
        value = .enum Landroidx/lifecycle/Lifecycle$Event;->ON_STOP:Landroidx/lifecycle/Lifecycle$Event;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isActivityPausedAfter:Z

    .line 3
    .line 4
    return-void
.end method

.method public onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lt4/d;->a:Ld9/w;

    .line 5
    .line 6
    invoke-virtual {v0}, Ld9/w;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lt4/a;

    .line 11
    .line 12
    invoke-interface {v1}, Lt4/a;->getDebug()Ls5/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Ls5/c;->VERBOSE:Ls5/c;

    .line 17
    .line 18
    invoke-interface {v1, v2}, Ls5/a;->setLogLevel(Ls5/c;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ld9/w;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lt4/a;

    .line 26
    .line 27
    const-string v1, "f65b6959-9c1b-4f77-9e05-f0083b88a92f"

    .line 28
    .line 29
    invoke-interface {v0, p0, v1}, Lt4/a;->initWithContext(Landroid/content/Context;Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    invoke-static {p0}, Lcom/personal/sdk/Ad_SharedPref;->init(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Lcom/personal/sdk/f0;

    .line 39
    .line 40
    invoke-direct {v0}, Lcom/personal/sdk/f0;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v0}, Lcom/google/android/gms/ads/MobileAds;->initialize(Landroid/content/Context;Lcom/google/android/gms/ads/initialization/OnInitializationCompleteListener;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p0}, Lcom/facebook/ads/AudienceNetworkAds;->initialize(Landroid/content/Context;)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Landroidx/lifecycle/ProcessLifecycleOwner;->get()Landroidx/lifecycle/LifecycleOwner;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0, p0}, Landroidx/lifecycle/Lifecycle;->addObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 58
    .line 59
    .line 60
    new-instance v0, Lcom/personal/sdk/r0;

    .line 61
    .line 62
    invoke-direct {v0}, Lcom/personal/sdk/r0;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, Lcom/personal/sdk/MyFileApp;->appOpenAdManager:Lcom/personal/sdk/r0;

    .line 66
    .line 67
    return-void
.end method

.method public showAdIfAvailable(Landroid/app/Activity;Lcom/personal/sdk/u0;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lcom/personal/sdk/u0;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/personal/sdk/MyFileApp;->appOpenAdManager:Lcom/personal/sdk/r0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2}, Lcom/personal/sdk/r0;->a(Landroid/app/Activity;Lcom/personal/sdk/u0;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
