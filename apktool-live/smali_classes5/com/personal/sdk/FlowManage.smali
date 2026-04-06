.class public Lcom/personal/sdk/FlowManage;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static ADMOB_1:Ljava/lang/String; = null

.field public static ADMOB_2:Ljava/lang/String; = null

.field public static BackAdsTimerStatus:Z = false

.field public static BackTotalCount:J = 0x0L

.field public static FrontAdsTimerStatus:Z = false

.field public static FrontTotalCount:J = 0x0L

.field public static NATIVE_BIG:I = 0x0

.field public static NATIVE_MEDIUM:I = 0x0

.field public static NATIVE_RECTANGLE:I = 0x0

.field public static NATIVE_SMALL:I = 0x0

.field public static activity:Landroid/app/Activity; = null

.field public static app_updateAppDialogStatus:I = 0x0

.field public static app_versionCode:Ljava/lang/String; = null

.field public static back_custom_inter_in_counter:I = 0x0

.field public static back_inter_in_counter:I = 0x0

.field public static front_custom_inter_in_counter:I = 0x0

.field public static front_inter_in_counter:I = 0x0

.field public static isBackClickCountDone:Z = false

.field public static isBannerLoading:Ljava/lang/String; = null

.field public static isFbBannerLoading:Ljava/lang/String; = null

.field public static isFbBigRectangleLoading:Ljava/lang/String; = null

.field public static isFbMidRectangleLoading:Ljava/lang/String; = null

.field public static isFbNativeLoading:Ljava/lang/String; = null

.field public static isFbNativeMediumLoading:Ljava/lang/String; = null

.field public static isFontClickCountDone:Z = false

.field public static isInterstitialAdDialog:Landroid/app/Dialog; = null

.field public static isNativeHeight:I = 0x0

.field public static isNativeLoading:Ljava/lang/String; = null

.field public static isNativeOrRectangleAdAlternative:Z = true

.field public static isNativeTimerFinish:Z

.field public static isNativeTimerStart:Z

.field public static isRectangleLoading:Ljava/lang/String;

.field private static mInstance:Lcom/personal/sdk/FlowManage;

.field public static mLastClickTime:J

.field public static myAnimationViewList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/personal/sdk/AnimationViewModel;",
            ">;"
        }
    .end annotation
.end field

.field public static myCallback1:Lcom/personal/sdk/MyCallback;

.field public static myCustomViewList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;",
            ">;"
        }
    .end annotation
.end field

.field public static myMoreAppsCustomNativeAdList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/personal/sdk/MoreApps/RedirectAppsModel;",
            ">;"
        }
    .end annotation
.end field

.field public static myRedirectAppsList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/personal/sdk/MoreApps/RedirectAppsModel;",
            ">;"
        }
    .end annotation
.end field

.field public static preloadBanner:Lcom/google/android/gms/ads/AdView;

.field public static preloadBannerFb:Lcom/facebook/ads/AdView;

.field public static preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

.field public static preloadBigRectangleFb:Lcom/facebook/ads/AdView;

.field public static preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

.field public static preloadMidRectangleFb:Lcom/facebook/ads/AdView;

.field public static preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

.field public static preloadNativeFb:Lcom/facebook/ads/NativeAd;

.field public static preloadNativeMediumFb:Lcom/facebook/ads/NativeBannerAd;

.field public static preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

.field public static rewardedAd:Lcom/google/android/gms/ads/rewarded/RewardedAd;

.field private static totalAdInc:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/personal/sdk/FlowManage;->myRedirectAppsList:Ljava/util/ArrayList;

    .line 21
    .line 22
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/personal/sdk/FlowManage;->myMoreAppsCustomNativeAdList:Ljava/util/ArrayList;

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    sput v0, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    sput v1, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    sput v1, Lcom/personal/sdk/FlowManage;->NATIVE_RECTANGLE:I

    .line 37
    .line 38
    const/4 v1, 0x4

    .line 39
    sput v1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    sput v1, Lcom/personal/sdk/FlowManage;->app_updateAppDialogStatus:I

    .line 43
    .line 44
    const-string v2, ""

    .line 45
    .line 46
    sput-object v2, Lcom/personal/sdk/FlowManage;->app_versionCode:Ljava/lang/String;

    .line 47
    .line 48
    const-string v3, "ADMOB_1"

    .line 49
    .line 50
    sput-object v3, Lcom/personal/sdk/FlowManage;->ADMOB_1:Ljava/lang/String;

    .line 51
    .line 52
    const-string v3, "ADMOB_2"

    .line 53
    .line 54
    sput-object v3, Lcom/personal/sdk/FlowManage;->ADMOB_2:Ljava/lang/String;

    .line 55
    .line 56
    const-wide/16 v3, 0x0

    .line 57
    .line 58
    sput-wide v3, Lcom/personal/sdk/FlowManage;->FrontTotalCount:J

    .line 59
    .line 60
    sput-wide v3, Lcom/personal/sdk/FlowManage;->BackTotalCount:J

    .line 61
    .line 62
    sput-boolean v0, Lcom/personal/sdk/FlowManage;->isNativeTimerFinish:Z

    .line 63
    .line 64
    sput-boolean v1, Lcom/personal/sdk/FlowManage;->isNativeTimerStart:Z

    .line 65
    .line 66
    sput-boolean v1, Lcom/personal/sdk/FlowManage;->FrontAdsTimerStatus:Z

    .line 67
    .line 68
    sput-boolean v1, Lcom/personal/sdk/FlowManage;->isFontClickCountDone:Z

    .line 69
    .line 70
    sput-boolean v1, Lcom/personal/sdk/FlowManage;->isBackClickCountDone:Z

    .line 71
    .line 72
    sput-boolean v1, Lcom/personal/sdk/FlowManage;->BackAdsTimerStatus:Z

    .line 73
    .line 74
    sput v1, Lcom/personal/sdk/FlowManage;->front_inter_in_counter:I

    .line 75
    .line 76
    sput v1, Lcom/personal/sdk/FlowManage;->back_inter_in_counter:I

    .line 77
    .line 78
    sput v1, Lcom/personal/sdk/FlowManage;->front_custom_inter_in_counter:I

    .line 79
    .line 80
    sput v1, Lcom/personal/sdk/FlowManage;->back_custom_inter_in_counter:I

    .line 81
    .line 82
    sput-object v2, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 83
    .line 84
    sput-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 85
    .line 86
    sput-object v2, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 90
    .line 91
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 92
    .line 93
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 94
    .line 95
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 96
    .line 97
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 98
    .line 99
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbNativeLoading:Ljava/lang/String;

    .line 100
    .line 101
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbBigRectangleLoading:Ljava/lang/String;

    .line 102
    .line 103
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbMidRectangleLoading:Ljava/lang/String;

    .line 104
    .line 105
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbNativeMediumLoading:Ljava/lang/String;

    .line 106
    .line 107
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 108
    .line 109
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadNativeFb:Lcom/facebook/ads/NativeAd;

    .line 110
    .line 111
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadNativeMediumFb:Lcom/facebook/ads/NativeBannerAd;

    .line 112
    .line 113
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 114
    .line 115
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;

    .line 116
    .line 117
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 118
    .line 119
    const/16 v0, 0x23

    .line 120
    .line 121
    sput v0, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 122
    .line 123
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sput-object p1, Lcom/personal/sdk/FlowManage;->activity:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public static MyCallBackMethod()V
    .locals 1

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/personal/sdk/MyCallback;->callbackCall()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sput-object v0, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    :cond_0
    return-void

    .line 12
    :catch_0
    move-exception v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private PopulateMediumNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V
    .locals 5

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p4, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->unregisterView()V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    sget v0, Lcom/personal/sdk/R$layout;->ad_mid_facebook_native_layout:I

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p4, v0, p3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p4

    .line 26
    check-cast p4, Landroid/widget/LinearLayout;

    .line 27
    .line 28
    invoke-virtual {p3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p3, p4}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    sget v0, Lcom/personal/sdk/R$id;->ad_choices_container:I

    .line 35
    .line 36
    invoke-virtual {p4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/LinearLayout;

    .line 41
    .line 42
    new-instance v2, Lcom/facebook/ads/AdOptionsView;

    .line 43
    .line 44
    invoke-direct {v2, p1, p2, p3}, Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V

    .line 45
    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 53
    .line 54
    .line 55
    :cond_1
    sget p1, Lcom/personal/sdk/R$id;->native_ad_title:I

    .line 56
    .line 57
    invoke-virtual {p4, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Landroid/widget/TextView;

    .line 62
    .line 63
    sget p3, Lcom/personal/sdk/R$id;->native_ad_social_context:I

    .line 64
    .line 65
    invoke-virtual {p4, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    check-cast p3, Landroid/widget/TextView;

    .line 70
    .line 71
    sget v0, Lcom/personal/sdk/R$id;->native_ad_sponsored_label:I

    .line 72
    .line 73
    invoke-virtual {p4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/TextView;

    .line 78
    .line 79
    sget v2, Lcom/personal/sdk/R$id;->native_icon_view:I

    .line 80
    .line 81
    invoke-virtual {p4, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lcom/facebook/ads/MediaView;

    .line 86
    .line 87
    sget v3, Lcom/personal/sdk/R$id;->native_ad_call_to_action:I

    .line 88
    .line 89
    invoke-virtual {p4, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Landroid/widget/Button;

    .line 94
    .line 95
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->getAdCallToAction()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->hasCallToAction()Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-eqz v4, :cond_2

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    const/4 v1, 0x4

    .line 110
    :goto_1
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->getAdvertiserName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->getAdSocialContext()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {p3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->getSponsoredTranslation()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 132
    .line 133
    .line 134
    new-instance p3, Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    invoke-virtual {p3, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2, p4, v2, p3}, Lcom/facebook/ads/NativeBannerAd;->registerViewForInteraction(Landroid/view/View;Lcom/facebook/ads/MediaView;Ljava/util/List;)V

    .line 146
    .line 147
    .line 148
    const-string p1, "showing"

    .line 149
    .line 150
    sput-object p1, Lcom/personal/sdk/FlowManage;->isFbNativeMediumLoading:Ljava/lang/String;

    .line 151
    .line 152
    const/4 p1, 0x0

    .line 153
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadNativeMediumFb:Lcom/facebook/ads/NativeBannerAd;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 154
    .line 155
    return-void

    .line 156
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method private PopulateNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V
    .locals 7

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p4, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->unregisterView()V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    sget v0, Lcom/personal/sdk/R$layout;->ad_big_facebook_native_layout:I

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p4, v0, p3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p4

    .line 26
    check-cast p4, Landroid/widget/LinearLayout;

    .line 27
    .line 28
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget v2, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 39
    .line 40
    sget v3, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 41
    .line 42
    mul-int/2addr v2, v3

    .line 43
    div-int/lit8 v2, v2, 0x64

    .line 44
    .line 45
    const/4 v3, -0x1

    .line 46
    invoke-direct {v0, v3, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p4, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p3, p4}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 56
    .line 57
    .line 58
    sget v0, Lcom/personal/sdk/R$id;->ad_choices_container:I

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/widget/LinearLayout;

    .line 65
    .line 66
    new-instance v2, Lcom/facebook/ads/AdOptionsView;

    .line 67
    .line 68
    invoke-direct {v2, p1, p2, p3}, Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V

    .line 69
    .line 70
    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 77
    .line 78
    .line 79
    :cond_1
    sget p3, Lcom/personal/sdk/R$id;->native_ad_icon:I

    .line 80
    .line 81
    invoke-virtual {p4, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    check-cast p3, Lcom/facebook/ads/MediaView;

    .line 86
    .line 87
    sget v0, Lcom/personal/sdk/R$id;->native_ad_title:I

    .line 88
    .line 89
    invoke-virtual {p4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Landroid/widget/TextView;

    .line 94
    .line 95
    sget v2, Lcom/personal/sdk/R$id;->native_ad_media:I

    .line 96
    .line 97
    invoke-virtual {p4, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Lcom/facebook/ads/MediaView;

    .line 102
    .line 103
    sget v4, Lcom/personal/sdk/R$id;->llMediaView:I

    .line 104
    .line 105
    invoke-virtual {p4, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    check-cast v4, Landroid/widget/LinearLayout;

    .line 110
    .line 111
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    .line 112
    .line 113
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 122
    .line 123
    mul-int/lit8 p1, p1, 0x14

    .line 124
    .line 125
    div-int/lit8 p1, p1, 0x64

    .line 126
    .line 127
    invoke-direct {v5, v3, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v4, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 131
    .line 132
    .line 133
    sget p1, Lcom/personal/sdk/R$id;->native_ad_social_context:I

    .line 134
    .line 135
    invoke-virtual {p4, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    check-cast p1, Landroid/widget/TextView;

    .line 140
    .line 141
    sget v3, Lcom/personal/sdk/R$id;->native_ad_body:I

    .line 142
    .line 143
    invoke-virtual {p4, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    check-cast v3, Landroid/widget/TextView;

    .line 148
    .line 149
    sget v4, Lcom/personal/sdk/R$id;->native_ad_sponsored_label:I

    .line 150
    .line 151
    invoke-virtual {p4, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    check-cast v4, Landroid/widget/TextView;

    .line 156
    .line 157
    sget v5, Lcom/personal/sdk/R$id;->native_ad_call_to_action:I

    .line 158
    .line 159
    invoke-virtual {p4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    check-cast v5, Landroid/widget/Button;

    .line 164
    .line 165
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->getAdvertiserName()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->getAdBodyText()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v6

    .line 176
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->getAdSocialContext()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->hasCallToAction()Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    if-eqz p1, :cond_2

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_2
    const/4 v1, 0x4

    .line 194
    :goto_1
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->getAdCallToAction()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {v5, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p2}, Lcom/facebook/ads/NativeAdBase;->getSponsoredTranslation()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-virtual {v4, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 209
    .line 210
    .line 211
    new-instance p1, Ljava/util/ArrayList;

    .line 212
    .line 213
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    invoke-virtual {p2, p4, v2, p3, p1}, Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/MediaView;Ljava/util/List;)V

    .line 223
    .line 224
    .line 225
    const-string p1, "showing"

    .line 226
    .line 227
    sput-object p1, Lcom/personal/sdk/FlowManage;->isFbNativeLoading:Ljava/lang/String;

    .line 228
    .line 229
    const/4 p1, 0x0

    .line 230
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadNativeFb:Lcom/facebook/ads/NativeAd;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 231
    .line 232
    return-void

    .line 233
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 234
    .line 235
    .line 236
    return-void
.end method

.method public static synthetic access$000(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showAdmobBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showAdmobBannerFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobNativeFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBNativeMediumAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isLoadAndShowAdmobInterAdsFrontFlow(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFrontAdmobInterAd1(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFrontFBInterAd(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isLoadAndShowAdmobInterAdsBackFlow(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showBackAdmobInterAd1(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showBackFBInterAd(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1900(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showRewardedVideoAd1(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showFbBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2000(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showAdmobInterAd(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2100(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFBInterAd(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/personal/sdk/FlowManage;->PopulateMediumNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/personal/sdk/FlowManage;->PopulateNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobRectangleFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBRectangleBigAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBRectangleMediumAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/personal/sdk/FlowManage;Lcom/google/android/gms/ads/nativead/NativeAd;Lcom/google/android/gms/ads/nativead/NativeAdView;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/personal/sdk/FlowManage;->populateNativeAdView(Lcom/google/android/gms/ads/nativead/NativeAd;Lcom/google/android/gms/ads/nativead/NativeAdView;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getAdSize(Landroid/app/Activity;)Lcom/google/android/gms/ads/AdSize;
    .locals 4

    .line 1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Collapsible_Banner_Status:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget v1, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 24
    .line 25
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 26
    .line 27
    const/16 v3, 0x1e

    .line 28
    .line 29
    if-lt v2, v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1}, Landroidx/media3/exoplayer/source/mediaparser/a;->r(Landroid/view/WindowManager;)Landroid/view/WindowMetrics;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1}, Landroidx/media3/exoplayer/source/mediaparser/a;->k(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    :cond_0
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 48
    .line 49
    int-to-float v1, v1

    .line 50
    div-float/2addr v1, v0

    .line 51
    float-to-int v0, v1

    .line 52
    invoke-static {p1, v0}, Lcom/google/android/gms/ads/AdSize;->getCurrentOrientationAnchoredAdaptiveBannerAdSize(Landroid/content/Context;I)Lcom/google/android/gms/ads/AdSize;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_1
    invoke-virtual {p1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    new-instance v1, Landroid/util/DisplayMetrics;

    .line 66
    .line 67
    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 71
    .line 72
    .line 73
    iget v0, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 74
    .line 75
    int-to-float v0, v0

    .line 76
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 77
    .line 78
    div-float/2addr v0, v1

    .line 79
    float-to-int v0, v0

    .line 80
    invoke-static {p1, v0}, Lcom/google/android/gms/ads/AdSize;->getCurrentOrientationAnchoredAdaptiveBannerAdSize(Landroid/content/Context;I)Lcom/google/android/gms/ads/AdSize;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1
.end method

.method private getCustomView(Landroid/app/Activity;Landroid/view/ViewGroup;I)Landroid/view/View;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eq p3, v0, :cond_2

    .line 4
    .line 5
    const/4 p2, 0x2

    .line 6
    if-eq p3, p2, :cond_1

    .line 7
    .line 8
    const/4 p2, 0x4

    .line 9
    if-eq p3, p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget p2, Lcom/personal/sdk/R$layout;->ad_custom_mid_native:I

    .line 16
    .line 17
    invoke-virtual {p1, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget p2, Lcom/personal/sdk/R$layout;->ad_custom_banner:I

    .line 27
    .line 28
    invoke-virtual {p1, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget p2, Lcom/personal/sdk/R$layout;->ad_custom_mid_native:I

    .line 38
    .line 39
    invoke-virtual {p1, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :cond_2
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    sget v0, Lcom/personal/sdk/R$layout;->ad_custom_big_native:I

    .line 49
    .line 50
    invoke-virtual {p3, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 65
    .line 66
    sget v1, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 67
    .line 68
    mul-int/2addr p1, v1

    .line 69
    div-int/lit8 p1, p1, 0x64

    .line 70
    .line 71
    const/4 v1, -0x1

    .line 72
    invoke-direct {v0, v1, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 76
    .line 77
    .line 78
    return-object p3
.end method

.method public static getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;
    .locals 1

    .line 1
    sput-object p0, Lcom/personal/sdk/FlowManage;->activity:Landroid/app/Activity;

    .line 2
    .line 3
    sget-object v0, Lcom/personal/sdk/FlowManage;->mInstance:Lcom/personal/sdk/FlowManage;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/personal/sdk/FlowManage;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/personal/sdk/FlowManage;-><init>(Landroid/app/Activity;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/personal/sdk/FlowManage;->mInstance:Lcom/personal/sdk/FlowManage;

    .line 13
    .line 14
    :cond_0
    sget-object p0, Lcom/personal/sdk/FlowManage;->mInstance:Lcom/personal/sdk/FlowManage;

    .line 15
    .line 16
    return-object p0
.end method

.method public static getMyCustomView()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;
    .locals 2

    .line 1
    sget v0, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 2
    .line 3
    sget-object v1, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    sput v0, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    new-instance v1, Ljava/util/Random;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/util/Random;->nextInt(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    sput v0, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 31
    .line 32
    :goto_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 33
    .line 34
    sget v1, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 41
    .line 42
    sget v1, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 43
    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    sput v1, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 47
    .line 48
    return-object v0
.end method

.method public static getMyCustomViewSplash()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;
    .locals 2

    .line 1
    sget v0, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 2
    .line 3
    sget-object v1, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    sput v0, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    new-instance v1, Ljava/util/Random;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/util/Random;->nextInt(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    sput v0, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 31
    .line 32
    :goto_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 33
    .line 34
    sget v1, Lcom/personal/sdk/FlowManage;->totalAdInc:I

    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 41
    .line 42
    return-object v0
.end method

.method public static getPlayStoreUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "https://play.google.com/store/apps/details?id="

    .line 2
    .line 3
    invoke-static {v0, p0}, La5/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    invoke-virtual {p0, p1, v0}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :catch_0
    return v0
.end method

.method public static isBackAdsTimerStart()V
    .locals 3

    .line 1
    :try_start_0
    sget-boolean v0, Lcom/personal/sdk/FlowManage;->BackAdsTimerStatus:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->BackTimer:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    sput-boolean v0, Lcom/personal/sdk/FlowManage;->BackAdsTimerStatus:Z

    .line 21
    .line 22
    new-instance v0, Lcom/personal/sdk/b0;

    .line 23
    .line 24
    sget-object v2, Lcom/personal/sdk/AdConstValue;->BackTimer:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v2, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    mul-int/lit16 v1, v1, 0x3e8

    .line 35
    .line 36
    int-to-long v1, v1

    .line 37
    invoke-direct {v0, v1, v2}, Lcom/personal/sdk/b0;-><init>(J)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/os/CountDownTimer;->start()Landroid/os/CountDownTimer;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    return-void

    .line 44
    :catch_0
    move-exception v0

    .line 45
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public static isDismissInterstitialAdDialog(Landroid/app/Activity;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object p0, Lcom/personal/sdk/FlowManage;->isInterstitialAdDialog:Landroid/app/Dialog;

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    sget-object p0, Lcom/personal/sdk/FlowManage;->isInterstitialAdDialog:Landroid/app/Dialog;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catch_0
    move-exception p0

    .line 33
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public static isFrontAdsTimerStart()V
    .locals 3

    .line 1
    :try_start_0
    sget-boolean v0, Lcom/personal/sdk/FlowManage;->FrontAdsTimerStatus:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->ForwardTimer:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    sput-boolean v0, Lcom/personal/sdk/FlowManage;->FrontAdsTimerStatus:Z

    .line 21
    .line 22
    new-instance v0, Lcom/personal/sdk/y;

    .line 23
    .line 24
    sget-object v2, Lcom/personal/sdk/AdConstValue;->ForwardTimer:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v2, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    mul-int/lit16 v1, v1, 0x3e8

    .line 35
    .line 36
    int-to-long v1, v1

    .line 37
    invoke-direct {v0, v1, v2}, Lcom/personal/sdk/y;-><init>(J)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/os/CountDownTimer;->start()Landroid/os/CountDownTimer;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    return-void

    .line 44
    :catch_0
    move-exception v0

    .line 45
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private static isLoadAndShowAdmobInterAdsBackFlow(Landroid/app/Activity;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showBackAdmobInterAd(Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showBackAdmobInterAd1(Landroid/app/Activity;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catch_0
    move-exception p0

    .line 22
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private static isLoadAndShowAdmobInterAdsFrontFlow(Landroid/app/Activity;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFrontAdmobInterAd(Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFrontAdmobInterAd1(Landroid/app/Activity;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catch_0
    move-exception p0

    .line 22
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static isNativeAdsTimerCountDown()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-boolean v1, Lcom/personal/sdk/FlowManage;->isNativeTimerStart:Z

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    sput-boolean v1, Lcom/personal/sdk/FlowManage;->isNativeTimerStart:Z

    .line 8
    .line 9
    new-instance v1, Lcom/personal/sdk/e0;

    .line 10
    .line 11
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Native_Timer:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    mul-int/lit16 v2, v2, 0x3e8

    .line 22
    .line 23
    int-to-long v2, v2

    .line 24
    invoke-direct {v1, v2, v3}, Lcom/personal/sdk/e0;-><init>(J)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/os/CountDownTimer;->start()Landroid/os/CountDownTimer;

    .line 28
    .line 29
    .line 30
    :cond_0
    sget-boolean v0, Lcom/personal/sdk/FlowManage;->isNativeTimerFinish:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    :catch_0
    return v0
.end method

.method public static isNetworkAvailable(Landroid/content/Context;)Z
    .locals 1

    .line 1
    const-string v0, "connectivity"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/net/ConnectivityManager;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    return v0
.end method

.method public static isSettingAppOpenShowing()V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AppOpen_Splash_Setting:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AppOpen_Splash_Setting:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eq v0, v2, :cond_0

    .line 26
    .line 27
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isShowDeviceSetting:Z

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    sput-boolean v2, Lcom/personal/sdk/MyFileApp;->isShowDeviceSetting:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    return-void

    .line 33
    :catch_0
    move-exception v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static isShowingInterstitialAdDialog(Landroid/app/Activity;)V
    .locals 3

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->isInterstitialAdDialog:Landroid/app/Dialog;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-instance v0, Landroid/app/Dialog;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lcom/personal/sdk/FlowManage;->isInterstitialAdDialog:Landroid/app/Dialog;

    .line 33
    .line 34
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sget v1, Lcom/personal/sdk/R$layout;->ad_progress_dialog:I

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sget-object v1, Lcom/personal/sdk/FlowManage;->isInterstitialAdDialog:Landroid/app/Dialog;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    sget-object v0, Lcom/personal/sdk/FlowManage;->isInterstitialAdDialog:Landroid/app/Dialog;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 54
    .line 55
    .line 56
    sget-object v0, Lcom/personal/sdk/FlowManage;->isInterstitialAdDialog:Landroid/app/Dialog;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const/4 v2, -0x2

    .line 63
    invoke-virtual {v0, v2, v2}, Landroid/view/Window;->setLayout(II)V

    .line 64
    .line 65
    .line 66
    sget-object v0, Lcom/personal/sdk/FlowManage;->isInterstitialAdDialog:Landroid/app/Dialog;

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    new-instance v2, Landroid/graphics/drawable/ColorDrawable;

    .line 73
    .line 74
    invoke-direct {v2, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v2}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_2

    .line 85
    .line 86
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_2

    .line 91
    .line 92
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_2

    .line 97
    .line 98
    sget-object p0, Lcom/personal/sdk/FlowManage;->isInterstitialAdDialog:Landroid/app/Dialog;

    .line 99
    .line 100
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :catch_0
    move-exception p0

    .line 105
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 106
    .line 107
    .line 108
    :cond_2
    :goto_0
    return-void
.end method

.method public static openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "com.android.chrome"

    .line 2
    .line 3
    :try_start_0
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    const/high16 v2, 0x10000000

    .line 8
    .line 9
    const-string v3, "66bb6a"

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    const-string v5, "#"

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    :try_start_1
    new-instance v1, Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 17
    .line 18
    invoke-direct {v1}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v6, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v5, Lcom/personal/sdk/AdConstValue;->Qureca_Toolbar_Color:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v5, v3}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-virtual {v1, v3}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setToolbarColor(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v4}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setUrlBarHidingEnabled(Z)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v4}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setShowTitle(Z)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 50
    .line 51
    .line 52
    sget v3, Lcom/personal/sdk/R$anim;->fade_in:I

    .line 53
    .line 54
    sget v4, Lcom/personal/sdk/R$anim;->fade_out:I

    .line 55
    .line 56
    invoke-virtual {v1, p0, v3, v4}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setStartAnimations(Landroid/content/Context;II)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 57
    .line 58
    .line 59
    sget v3, Lcom/personal/sdk/R$anim;->fade_in:I

    .line 60
    .line 61
    sget v4, Lcom/personal/sdk/R$anim;->fade_out:I

    .line 62
    .line 63
    invoke-virtual {v1, p0, v3, v4}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setExitAnimations(Landroid/content/Context;II)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->build()Landroidx/browser/customtabs/CustomTabsIntent;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-object v3, v1, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    .line 71
    .line 72
    invoke-virtual {v3, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    iget-object v0, v1, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    .line 76
    .line 77
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 78
    .line 79
    .line 80
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {v1, p0, p1}, Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_0
    new-instance v0, Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 89
    .line 90
    invoke-direct {v0}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;-><init>()V

    .line 91
    .line 92
    .line 93
    new-instance v1, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    sget-object v5, Lcom/personal/sdk/AdConstValue;->Qureca_Toolbar_Color:Ljava/lang/String;

    .line 99
    .line 100
    invoke-static {v5, v3}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-virtual {v0, v1}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setToolbarColor(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v4}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setUrlBarHidingEnabled(Z)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v4}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setShowTitle(Z)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 122
    .line 123
    .line 124
    sget v1, Lcom/personal/sdk/R$anim;->fade_in:I

    .line 125
    .line 126
    sget v3, Lcom/personal/sdk/R$anim;->fade_out:I

    .line 127
    .line 128
    invoke-virtual {v0, p0, v1, v3}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setStartAnimations(Landroid/content/Context;II)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 129
    .line 130
    .line 131
    sget v1, Lcom/personal/sdk/R$anim;->fade_in:I

    .line 132
    .line 133
    sget v3, Lcom/personal/sdk/R$anim;->fade_out:I

    .line 134
    .line 135
    invoke-virtual {v0, p0, v1, v3}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setExitAnimations(Landroid/content/Context;II)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->build()Landroidx/browser/customtabs/CustomTabsIntent;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    iget-object v1, v0, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    .line 143
    .line 144
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 145
    .line 146
    .line 147
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {v0, p0, p1}, Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :catch_0
    move-exception p0

    .line 156
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method private populateNativeAdView(Lcom/google/android/gms/ads/nativead/NativeAd;Lcom/google/android/gms/ads/nativead/NativeAdView;ZI)V
    .locals 9

    .line 1
    const-string v0, "FFFFFF"

    const-string v1, "000000"

    const-string v2, "#"

    :try_start_0
    sget-object v3, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/4 v5, 0x1

    const/16 v6, 0x8

    if-ne v3, v5, :cond_0

    .line 2
    sget v3, Lcom/personal/sdk/R$id;->btnInstall1:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 3
    sget v3, Lcom/personal/sdk/R$id;->btnInstall:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto/16 :goto_9

    :cond_0
    if-eqz p3, :cond_1

    .line 4
    sget v3, Lcom/personal/sdk/R$id;->btnInstall1:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 5
    sget v3, Lcom/personal/sdk/R$id;->btnInstall:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    .line 6
    :cond_1
    sget v3, Lcom/personal/sdk/R$id;->btnInstall1:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 7
    sget v3, Lcom/personal/sdk/R$id;->btnInstall:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 8
    :goto_0
    sget v3, Lcom/personal/sdk/R$id;->ad_call_to_action:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v8, Lcom/personal/sdk/AdConstValue;->app_nativeButtonColor:Ljava/lang/String;

    invoke-static {v8, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    invoke-virtual {v3, v7}, Landroid/view/View;->setBackgroundColor(I)V

    .line 9
    sget v3, Lcom/personal/sdk/R$id;->ad_call_to_action2:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v8, Lcom/personal/sdk/AdConstValue;->app_nativeButtonColor:Ljava/lang/String;

    invoke-static {v8, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    invoke-virtual {v3, v7}, Landroid/view/View;->setBackgroundColor(I)V

    .line 10
    sget v3, Lcom/personal/sdk/R$id;->adText:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v8, Lcom/personal/sdk/AdConstValue;->app_nativeButtonColor:Ljava/lang/String;

    invoke-static {v8, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    invoke-virtual {v3, v7}, Landroid/view/View;->setBackgroundColor(I)V

    .line 11
    sget v3, Lcom/personal/sdk/R$id;->adText:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v8, Lcom/personal/sdk/AdConstValue;->app_nativeButtonTextColor:Ljava/lang/String;

    invoke-static {v8, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    invoke-virtual {v3, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 12
    sget v3, Lcom/personal/sdk/R$id;->ad_call_to_action:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v8, Lcom/personal/sdk/AdConstValue;->app_nativeButtonTextColor:Ljava/lang/String;

    invoke-static {v8, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    invoke-virtual {v3, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 13
    sget v3, Lcom/personal/sdk/R$id;->ad_call_to_action2:I

    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v8, Lcom/personal/sdk/AdConstValue;->app_nativeButtonTextColor:Ljava/lang/String;

    invoke-static {v8, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 14
    sget v0, Lcom/personal/sdk/R$id;->ad_headline:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v7, Lcom/personal/sdk/AdConstValue;->app_nativeTitleColor:Ljava/lang/String;

    invoke-static {v7, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 15
    sget v0, Lcom/personal/sdk/R$id;->ad_body:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v2, Lcom/personal/sdk/AdConstValue;->app_nativeDisColor:Ljava/lang/String;

    invoke-static {v2, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 16
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    if-ne p4, v0, :cond_2

    .line 17
    sget p4, Lcom/personal/sdk/R$id;->ad_media:I

    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    check-cast p4, Lcom/google/android/gms/ads/nativead/MediaView;

    invoke-virtual {p2, p4}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setMediaView(Lcom/google/android/gms/ads/nativead/MediaView;)V

    .line 18
    :cond_2
    sget p4, Lcom/personal/sdk/R$id;->ad_headline:I

    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    invoke-virtual {p2, p4}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setHeadlineView(Landroid/view/View;)V

    .line 19
    sget p4, Lcom/personal/sdk/R$id;->ad_body:I

    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    invoke-virtual {p2, p4}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setBodyView(Landroid/view/View;)V

    .line 20
    sget-object p4, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    invoke-static {p4, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    if-ne p4, v5, :cond_3

    .line 21
    sget p3, Lcom/personal/sdk/R$id;->ad_call_to_action:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setCallToActionView(Landroid/view/View;)V

    goto :goto_1

    :cond_3
    if-eqz p3, :cond_4

    .line 22
    sget p3, Lcom/personal/sdk/R$id;->ad_call_to_action2:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setCallToActionView(Landroid/view/View;)V

    goto :goto_1

    .line 23
    :cond_4
    sget p3, Lcom/personal/sdk/R$id;->ad_call_to_action:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setCallToActionView(Landroid/view/View;)V

    .line 24
    :goto_1
    sget p3, Lcom/personal/sdk/R$id;->ad_app_icon:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setIconView(Landroid/view/View;)V

    .line 25
    sget p3, Lcom/personal/sdk/R$id;->ad_price:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setPriceView(Landroid/view/View;)V

    .line 26
    sget p3, Lcom/personal/sdk/R$id;->ad_stars:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setStarRatingView(Landroid/view/View;)V

    .line 27
    sget p3, Lcom/personal/sdk/R$id;->ad_store:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setStoreView(Landroid/view/View;)V

    .line 28
    sget p3, Lcom/personal/sdk/R$id;->ad_advertiser:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setAdvertiserView(Landroid/view/View;)V

    .line 29
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getHeadlineView()Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getHeadline()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 30
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getMediaView()Lcom/google/android/gms/ads/nativead/MediaView;

    move-result-object p3

    if-eqz p3, :cond_5

    .line 31
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getMediaView()Lcom/google/android/gms/ads/nativead/MediaView;

    move-result-object p3

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getMediaContent()Lcom/google/android/gms/ads/MediaContent;

    move-result-object p4

    invoke-virtual {p3, p4}, Lcom/google/android/gms/ads/nativead/MediaView;->setMediaContent(Lcom/google/android/gms/ads/MediaContent;)V

    .line 32
    :cond_5
    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getBody()Ljava/lang/String;

    move-result-object p3

    const/4 p4, 0x4

    if-nez p3, :cond_6

    .line 33
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getBodyView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, p4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_2

    .line 34
    :cond_6
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getBodyView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 35
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getBodyView()Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getBody()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    :goto_2
    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getCallToAction()Ljava/lang/String;

    move-result-object p3

    if-nez p3, :cond_7

    .line 37
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getCallToActionView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, p4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_3

    .line 38
    :cond_7
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getCallToActionView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 39
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getCallToActionView()Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getCallToAction()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    :goto_3
    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getIcon()Lcom/google/android/gms/ads/nativead/NativeAd$Image;

    move-result-object p3

    if-nez p3, :cond_8

    .line 41
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getIconView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, v6}, Landroid/view/View;->setVisibility(I)V

    goto :goto_4

    .line 42
    :cond_8
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getIconView()Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/ImageView;

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getIcon()Lcom/google/android/gms/ads/nativead/NativeAd$Image;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAd$Image;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 43
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getIconView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 44
    :goto_4
    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getPrice()Ljava/lang/String;

    move-result-object p3

    if-nez p3, :cond_9

    .line 45
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getPriceView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, p4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_5

    .line 46
    :cond_9
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getPriceView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 47
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getPriceView()Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getPrice()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    :goto_5
    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getStore()Ljava/lang/String;

    move-result-object p3

    if-nez p3, :cond_a

    .line 49
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStoreView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, p4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_6

    .line 50
    :cond_a
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStoreView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 51
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStoreView()Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getStore()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    :goto_6
    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getStarRating()Ljava/lang/Double;

    move-result-object p3

    if-nez p3, :cond_b

    .line 53
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, p4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_7

    .line 54
    :cond_b
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/RatingBar;

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getStarRating()Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Double;->floatValue()F

    move-result v0

    invoke-virtual {p3, v0}, Landroid/widget/RatingBar;->setRating(F)V

    .line 55
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 56
    :goto_7
    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getAdvertiser()Ljava/lang/String;

    move-result-object p3

    if-nez p3, :cond_c

    .line 57
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getAdvertiserView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, p4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_8

    .line 58
    :cond_c
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getAdvertiserView()Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getAdvertiser()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 59
    invoke-virtual {p2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getAdvertiserView()Landroid/view/View;

    move-result-object p3

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 60
    :goto_8
    invoke-virtual {p2, p1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setNativeAd(Lcom/google/android/gms/ads/nativead/NativeAd;)V

    .line 61
    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getMediaContent()Lcom/google/android/gms/ads/MediaContent;

    move-result-object p2

    invoke-interface {p2}, Lcom/google/android/gms/ads/MediaContent;->getVideoController()Lcom/google/android/gms/ads/VideoController;

    move-result-object p2

    .line 62
    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getMediaContent()Lcom/google/android/gms/ads/MediaContent;

    move-result-object p3

    if-eqz p3, :cond_d

    invoke-virtual {p1}, Lcom/google/android/gms/ads/nativead/NativeAd;->getMediaContent()Lcom/google/android/gms/ads/MediaContent;

    move-result-object p1

    invoke-interface {p1}, Lcom/google/android/gms/ads/MediaContent;->hasVideoContent()Z

    move-result p1

    if-eqz p1, :cond_d

    .line 63
    new-instance p1, Lcom/personal/sdk/i1;

    invoke-direct {p1}, Lcom/personal/sdk/i1;-><init>()V

    invoke-virtual {p2, p1}, Lcom/google/android/gms/ads/VideoController;->setVideoLifecycleCallbacks(Lcom/google/android/gms/ads/VideoController$VideoLifecycleCallbacks;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_d
    return-void

    .line 64
    :goto_9
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method private showAdmobBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    .locals 2

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showAdmobBannerFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catch_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showAdmobBannerFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private showAdmobBannerFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    .locals 6

    .line 1
    const-string v0, "loading"

    .line 2
    .line 3
    const-string v1, "#"

    .line 4
    .line 5
    :try_start_0
    sget-object v2, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const-string v2, "showing"

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    :try_start_1
    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    sput-object v2, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 30
    .line 31
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 35
    .line 36
    return-void

    .line 37
    :catch_0
    move-exception p1

    .line 38
    goto/16 :goto_1

    .line 39
    .line 40
    :cond_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 50
    .line 51
    .line 52
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 53
    .line 54
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 65
    .line 66
    .line 67
    sput-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 68
    .line 69
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 72
    .line 73
    .line 74
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 75
    .line 76
    return-void

    .line 77
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showAdmobBannerFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_3
    sput-object v0, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sget v2, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_banner:I

    .line 88
    .line 89
    invoke-virtual {v0, v2, p2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Landroid/widget/FrameLayout;

    .line 94
    .line 95
    sget v2, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Landroidx/cardview/widget/CardView;

    .line 102
    .line 103
    new-instance v4, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sget-object v1, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 109
    .line 110
    const-string v5, "000000"

    .line 111
    .line 112
    invoke-static {v1, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    invoke-virtual {v2, v1}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2, v0}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 134
    .line 135
    .line 136
    new-instance v0, Lcom/google/android/gms/ads/AdView;

    .line 137
    .line 138
    invoke-direct {v0, p1}, Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;)V

    .line 139
    .line 140
    .line 141
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_Banner:Ljava/lang/String;

    .line 142
    .line 143
    const-string v2, ""

    .line 144
    .line 145
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/BaseAdView;->setAdUnitId(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-direct {p0, p1}, Lcom/personal/sdk/FlowManage;->getAdSize(Landroid/app/Activity;)Lcom/google/android/gms/ads/AdSize;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Collapsible_Banner_Status:Ljava/lang/String;

    .line 157
    .line 158
    invoke-static {v2, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    const/4 v3, 0x1

    .line 167
    if-ne v2, v3, :cond_4

    .line 168
    .line 169
    new-instance v2, Landroid/os/Bundle;

    .line 170
    .line 171
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 172
    .line 173
    .line 174
    const-string v3, "collapsible"

    .line 175
    .line 176
    const-string v4, "bottom"

    .line 177
    .line 178
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    new-instance v3, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 182
    .line 183
    invoke-direct {v3}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 184
    .line 185
    .line 186
    const-class v4, Lcom/google/ads/mediation/admob/AdMobAdapter;

    .line 187
    .line 188
    invoke-virtual {v3, v4, v2}, Lcom/google/android/gms/ads/AbstractAdRequestBuilder;->addNetworkExtrasBundle(Ljava/lang/Class;Landroid/os/Bundle;)Lcom/google/android/gms/ads/AbstractAdRequestBuilder;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    check-cast v2, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 193
    .line 194
    invoke-virtual {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    goto :goto_0

    .line 199
    :cond_4
    new-instance v2, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 200
    .line 201
    invoke-direct {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/BaseAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v2}, Lcom/google/android/gms/ads/BaseAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V

    .line 212
    .line 213
    .line 214
    new-instance v1, Lcom/personal/sdk/b1;

    .line 215
    .line 216
    invoke-direct {v1, p0, p1, p2, v0}, Lcom/personal/sdk/b1;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Lcom/google/android/gms/ads/AdView;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/BaseAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 224
    .line 225
    .line 226
    return-void
.end method

.method private showAdmobBannerFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    .locals 6

    .line 1
    const-string v0, "loading"

    .line 2
    .line 3
    const-string v1, "#"

    .line 4
    .line 5
    :try_start_0
    sget-object v2, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const-string v2, "showing"

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    :try_start_1
    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    sput-object v2, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 30
    .line 31
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 35
    .line 36
    return-void

    .line 37
    :catch_0
    move-exception p1

    .line 38
    goto/16 :goto_1

    .line 39
    .line 40
    :cond_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 50
    .line 51
    .line 52
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 53
    .line 54
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 65
    .line 66
    .line 67
    sput-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 68
    .line 69
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 72
    .line 73
    .line 74
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 75
    .line 76
    return-void

    .line 77
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showFbBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_3
    sput-object v0, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sget v2, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_banner:I

    .line 88
    .line 89
    invoke-virtual {v0, v2, p2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Landroid/widget/FrameLayout;

    .line 94
    .line 95
    sget v2, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Landroidx/cardview/widget/CardView;

    .line 102
    .line 103
    new-instance v4, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sget-object v1, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 109
    .line 110
    const-string v5, "000000"

    .line 111
    .line 112
    invoke-static {v1, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    invoke-virtual {v2, v1}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2, v0}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 134
    .line 135
    .line 136
    new-instance v0, Lcom/google/android/gms/ads/AdView;

    .line 137
    .line 138
    invoke-direct {v0, p1}, Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;)V

    .line 139
    .line 140
    .line 141
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_Banner1:Ljava/lang/String;

    .line 142
    .line 143
    const-string v2, ""

    .line 144
    .line 145
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/BaseAdView;->setAdUnitId(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-direct {p0, p1}, Lcom/personal/sdk/FlowManage;->getAdSize(Landroid/app/Activity;)Lcom/google/android/gms/ads/AdSize;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Collapsible_Banner_Status:Ljava/lang/String;

    .line 157
    .line 158
    invoke-static {v2, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    const/4 v3, 0x1

    .line 167
    if-ne v2, v3, :cond_4

    .line 168
    .line 169
    new-instance v2, Landroid/os/Bundle;

    .line 170
    .line 171
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 172
    .line 173
    .line 174
    const-string v3, "collapsible"

    .line 175
    .line 176
    const-string v4, "bottom"

    .line 177
    .line 178
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    new-instance v3, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 182
    .line 183
    invoke-direct {v3}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 184
    .line 185
    .line 186
    const-class v4, Lcom/google/ads/mediation/admob/AdMobAdapter;

    .line 187
    .line 188
    invoke-virtual {v3, v4, v2}, Lcom/google/android/gms/ads/AbstractAdRequestBuilder;->addNetworkExtrasBundle(Ljava/lang/Class;Landroid/os/Bundle;)Lcom/google/android/gms/ads/AbstractAdRequestBuilder;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    check-cast v2, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 193
    .line 194
    invoke-virtual {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    goto :goto_0

    .line 199
    :cond_4
    new-instance v2, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 200
    .line 201
    invoke-direct {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/BaseAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v2}, Lcom/google/android/gms/ads/BaseAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V

    .line 212
    .line 213
    .line 214
    new-instance v1, Lcom/personal/sdk/k;

    .line 215
    .line 216
    invoke-direct {v1, p0, p1, p2, v0}, Lcom/personal/sdk/k;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Lcom/google/android/gms/ads/AdView;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/BaseAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 224
    .line 225
    .line 226
    return-void
.end method

.method private static showAdmobInterAd(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    const-string v1, ""

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    :try_start_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial1:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 26
    .line 27
    .line 28
    new-instance v1, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 29
    .line 30
    invoke-direct {v1}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v2, Lcom/personal/sdk/n1;

    .line 38
    .line 39
    invoke-direct {v2, p0}, Lcom/personal/sdk/n1;-><init>(Landroid/app/Activity;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v0, v1, v2}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :catch_0
    move-exception p0

    .line 47
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method private showAdmobNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 4

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Rectangle_Status:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_2

    .line 14
    .line 15
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 16
    .line 17
    if-eq p5, v0, :cond_0

    .line 18
    .line 19
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 20
    .line 21
    if-ne p5, v0, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v0

    .line 25
    move-object p1, v0

    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :cond_0
    :goto_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobRectangleFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobRectangleFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Rectangle_Status:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const/4 v3, 0x2

    .line 55
    if-ne v0, v3, :cond_6

    .line 56
    .line 57
    sget-boolean v0, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 58
    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobNativeFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobNativeFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_4
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobRectangleFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_5
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobRectangleFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_6
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_8

    .line 100
    .line 101
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 102
    .line 103
    if-ne p5, v0, :cond_7

    .line 104
    .line 105
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Rectangle_Status:Ljava/lang/String;

    .line 106
    .line 107
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-ne v0, v2, :cond_7

    .line 116
    .line 117
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobRectangleFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_7
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobNativeFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_8
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 126
    .line 127
    if-ne p5, v0, :cond_9

    .line 128
    .line 129
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Rectangle_Status:Ljava/lang/String;

    .line 130
    .line 131
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-ne v0, v2, :cond_9

    .line 140
    .line 141
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobRectangleFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_9
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobNativeFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method private showAdmobNativeFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 13

    move-object/from16 v4, p3

    move/from16 v6, p5

    .line 1
    const-string v0, "loading"

    :try_start_0
    sget-object v1, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v2, -0x1

    const/16 v3, 0x8

    const/4 v5, 0x0

    const-string v7, "#"

    if-nez v1, :cond_9

    .line 2
    :try_start_1
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isNativeAdsTimerCountDown()Z

    move-result v1

    if-nez v1, :cond_0

    .line 3
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    return-void

    :catch_0
    move-exception v0

    move-object p1, v0

    goto/16 :goto_4

    .line 4
    :cond_0
    sget-object v1, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_8

    .line 5
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    if-ne v6, v1, :cond_1

    .line 6
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    sget v8, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_big_native:I

    invoke-virtual {v1, v8, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    .line 7
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    invoke-virtual {v9}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v9

    iget v9, v9, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v10, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr v9, v10

    div-int/lit8 v9, v9, 0x64

    invoke-direct {v8, v2, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_0

    .line 8
    :cond_1
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    if-ne v6, v1, :cond_2

    .line 9
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    sget v2, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_medium_native:I

    invoke-virtual {v1, v2, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    goto :goto_0

    .line 10
    :cond_2
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    if-ne v6, v1, :cond_3

    .line 11
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    sget v2, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_banner:I

    invoke-virtual {v1, v2, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    goto :goto_0

    .line 12
    :cond_3
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    sget v8, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_big_native:I

    invoke-virtual {v1, v8, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    .line 13
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    invoke-virtual {v9}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v9

    iget v9, v9, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v10, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr v9, v10

    div-int/lit8 v9, v9, 0x64

    invoke-direct {v8, v2, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 14
    :goto_0
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    const/4 v8, 0x1

    if-eqz v2, :cond_6

    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    if-eqz v2, :cond_6

    .line 15
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    invoke-static {v2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v8, :cond_4

    .line 16
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 17
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_4
    if-eqz p4, :cond_5

    .line 18
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 19
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    .line 20
    :cond_5
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 21
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    :cond_6
    :goto_1
    if-eqz v4, :cond_7

    .line 22
    invoke-virtual {v4, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 23
    :cond_7
    sget v2, Lcom/personal/sdk/R$id;->ll_space_card:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroidx/cardview/widget/CardView;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v5, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    const-string v7, "000000"

    invoke-static {v5, v7}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {v2, v3}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 24
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 25
    invoke-virtual {p2, v1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 26
    sput-object v0, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 27
    new-instance v7, Lcom/google/android/gms/ads/AdLoader$Builder;

    sget-object v0, Lcom/personal/sdk/AdConstValue;->AdMob_Native:Ljava/lang/String;

    const-string v1, ""

    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v7, p1, v0}, Lcom/google/android/gms/ads/AdLoader$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 28
    new-instance v0, Lcom/personal/sdk/a1;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move/from16 v5, p4

    invoke-direct/range {v0 .. v6}, Lcom/personal/sdk/a1;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    invoke-virtual {v7, v0}, Lcom/google/android/gms/ads/AdLoader$Builder;->forNativeAd(Lcom/google/android/gms/ads/nativead/NativeAd$OnNativeAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;

    .line 29
    new-instance v0, Lcom/google/android/gms/ads/VideoOptions$Builder;

    invoke-direct {v0}, Lcom/google/android/gms/ads/VideoOptions$Builder;-><init>()V

    invoke-virtual {v0}, Lcom/google/android/gms/ads/VideoOptions$Builder;->build()Lcom/google/android/gms/ads/VideoOptions;

    move-result-object v0

    .line 30
    new-instance v1, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;

    invoke-direct {v1}, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;-><init>()V

    invoke-virtual {v1, v0}, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;->setVideoOptions(Lcom/google/android/gms/ads/VideoOptions;)Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;

    move-result-object v0

    invoke-virtual {v0, v8}, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;->setAdChoicesPlacement(I)Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;->build()Lcom/google/android/gms/ads/nativead/NativeAdOptions;

    move-result-object v0

    .line 31
    invoke-virtual {v7, v0}, Lcom/google/android/gms/ads/AdLoader$Builder;->withNativeAdOptions(Lcom/google/android/gms/ads/nativead/NativeAdOptions;)Lcom/google/android/gms/ads/AdLoader$Builder;

    .line 32
    new-instance v0, Lcom/personal/sdk/c1;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    invoke-direct/range {v0 .. v6}, Lcom/personal/sdk/c1;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    invoke-virtual {v7, v0}, Lcom/google/android/gms/ads/AdLoader$Builder;->withAdListener(Lcom/google/android/gms/ads/AdListener;)Lcom/google/android/gms/ads/AdLoader$Builder;

    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/google/android/gms/ads/AdLoader$Builder;->build()Lcom/google/android/gms/ads/AdLoader;

    move-result-object p1

    .line 34
    new-instance p2, Lcom/google/android/gms/ads/AdRequest$Builder;

    invoke-direct {p2}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    invoke-virtual {p2}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/google/android/gms/ads/AdLoader;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V

    :cond_8
    return-void

    :cond_9
    move/from16 v8, p4

    move v9, v6

    move-object v6, v4

    .line 35
    sput-boolean v5, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 36
    sget-object v10, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const/4 v11, 0x0

    const-string v12, "showing"

    if-eqz v10, :cond_e

    if-eqz v6, :cond_a

    .line 37
    :try_start_2
    invoke-virtual {v6, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 38
    :cond_a
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    if-ne v9, v3, :cond_b

    .line 39
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v3

    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    invoke-virtual {v3, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    .line 40
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v0, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr p1, v0

    div-int/lit8 p1, p1, 0x64

    invoke-direct {v5, v2, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_3

    .line 41
    :cond_b
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    if-ne v9, v3, :cond_c

    .line 42
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    sget v0, Lcom/personal/sdk/R$layout;->ad_layout_admob_medium_native:I

    invoke-virtual {p1, v0, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    :goto_2
    move-object v3, p1

    goto :goto_3

    .line 43
    :cond_c
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    if-ne v9, v3, :cond_d

    .line 44
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    sget v0, Lcom/personal/sdk/R$layout;->ad_layout_admob_small_native:I

    invoke-virtual {p1, v0, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    goto :goto_2

    .line 45
    :cond_d
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v3

    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    invoke-virtual {v3, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    .line 46
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v0, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr p1, v0

    div-int/lit8 p1, p1, 0x64

    invoke-direct {v5, v2, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 47
    :goto_3
    sget p1, Lcom/personal/sdk/R$id;->adview_card:I

    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/cardview/widget/CardView;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v2, Lcom/personal/sdk/AdConstValue;->app_nativeBGColor:Ljava/lang/String;

    const-string v5, "FFFFFF"

    invoke-static {v2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 48
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    sget v0, Lcom/personal/sdk/R$id;->adview:I

    invoke-virtual {v3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/ads/nativead/NativeAdView;

    invoke-direct {p0, p1, v0, v8, v9}, Lcom/personal/sdk/FlowManage;->populateNativeAdView(Lcom/google/android/gms/ads/nativead/NativeAd;Lcom/google/android/gms/ads/nativead/NativeAdView;ZI)V

    .line 49
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 50
    invoke-virtual {p2, v3}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 51
    sput-object v12, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 52
    sput-object v11, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    return-void

    .line 53
    :cond_e
    sget-object v2, Lcom/personal/sdk/FlowManage;->preloadNativeFb:Lcom/facebook/ads/NativeAd;

    if-eqz v2, :cond_f

    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    if-ne v9, v3, :cond_f

    .line 54
    invoke-direct {p0, p1, v2, p2, v6}, Lcom/personal/sdk/FlowManage;->PopulateNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V

    return-void

    .line 55
    :cond_f
    sget-object v2, Lcom/personal/sdk/FlowManage;->preloadNativeMediumFb:Lcom/facebook/ads/NativeBannerAd;

    if-eqz v2, :cond_10

    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    if-ne v9, v3, :cond_10

    .line 56
    invoke-direct {p0, p1, v2, p2, v6}, Lcom/personal/sdk/FlowManage;->PopulateMediumNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V

    return-void

    .line 57
    :cond_10
    sget-object v2, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    if-eqz v2, :cond_11

    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    if-ne v9, v2, :cond_11

    .line 58
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 59
    sput-object v12, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 60
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 61
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 62
    sput-object v11, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    return-void

    .line 63
    :cond_11
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobNativeFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-void

    .line 64
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method private showAdmobNativeFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 13

    move-object/from16 v4, p3

    move/from16 v6, p5

    .line 1
    const-string v0, "loading"

    :try_start_0
    sget-object v1, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v2, -0x1

    const/16 v3, 0x8

    const/4 v5, 0x0

    const-string v7, "#"

    if-nez v1, :cond_9

    .line 2
    :try_start_1
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isNativeAdsTimerCountDown()Z

    move-result v1

    if-nez v1, :cond_0

    .line 3
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    return-void

    :catch_0
    move-exception v0

    move-object p1, v0

    goto/16 :goto_4

    .line 4
    :cond_0
    sget-object v1, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_8

    .line 5
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    if-ne v6, v1, :cond_1

    .line 6
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    sget v8, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_big_native:I

    invoke-virtual {v1, v8, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    .line 7
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    invoke-virtual {v9}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v9

    iget v9, v9, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v10, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr v9, v10

    div-int/lit8 v9, v9, 0x64

    invoke-direct {v8, v2, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_0

    .line 8
    :cond_1
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    if-ne v6, v1, :cond_2

    .line 9
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    sget v2, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_medium_native:I

    invoke-virtual {v1, v2, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    goto :goto_0

    .line 10
    :cond_2
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    if-ne v6, v1, :cond_3

    .line 11
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    sget v2, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_banner:I

    invoke-virtual {v1, v2, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    goto :goto_0

    .line 12
    :cond_3
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    sget v8, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_big_native:I

    invoke-virtual {v1, v8, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    .line 13
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    invoke-virtual {v9}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v9

    iget v9, v9, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v10, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr v9, v10

    div-int/lit8 v9, v9, 0x64

    invoke-direct {v8, v2, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 14
    :goto_0
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    const/4 v8, 0x1

    if-eqz v2, :cond_6

    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    if-eqz v2, :cond_6

    .line 15
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    invoke-static {v2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v8, :cond_4

    .line 16
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 17
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_4
    if-eqz p4, :cond_5

    .line 18
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 19
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    .line 20
    :cond_5
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 21
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    :cond_6
    :goto_1
    if-eqz v4, :cond_7

    .line 22
    invoke-virtual {v4, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 23
    :cond_7
    sget v2, Lcom/personal/sdk/R$id;->ll_space_card:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroidx/cardview/widget/CardView;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v5, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    const-string v7, "000000"

    invoke-static {v5, v7}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {v2, v3}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 24
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 25
    invoke-virtual {p2, v1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 26
    sput-object v0, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 27
    new-instance v7, Lcom/google/android/gms/ads/AdLoader$Builder;

    sget-object v0, Lcom/personal/sdk/AdConstValue;->AdMob_Native1:Ljava/lang/String;

    const-string v1, ""

    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v7, p1, v0}, Lcom/google/android/gms/ads/AdLoader$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 28
    new-instance v0, Lcom/personal/sdk/e1;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move/from16 v5, p4

    invoke-direct/range {v0 .. v6}, Lcom/personal/sdk/e1;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    invoke-virtual {v7, v0}, Lcom/google/android/gms/ads/AdLoader$Builder;->forNativeAd(Lcom/google/android/gms/ads/nativead/NativeAd$OnNativeAdLoadedListener;)Lcom/google/android/gms/ads/AdLoader$Builder;

    .line 29
    new-instance v0, Lcom/google/android/gms/ads/VideoOptions$Builder;

    invoke-direct {v0}, Lcom/google/android/gms/ads/VideoOptions$Builder;-><init>()V

    invoke-virtual {v0}, Lcom/google/android/gms/ads/VideoOptions$Builder;->build()Lcom/google/android/gms/ads/VideoOptions;

    move-result-object v0

    .line 30
    new-instance v1, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;

    invoke-direct {v1}, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;-><init>()V

    invoke-virtual {v1, v0}, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;->setVideoOptions(Lcom/google/android/gms/ads/VideoOptions;)Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;

    move-result-object v0

    invoke-virtual {v0, v8}, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;->setAdChoicesPlacement(I)Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;->build()Lcom/google/android/gms/ads/nativead/NativeAdOptions;

    move-result-object v0

    .line 31
    invoke-virtual {v7, v0}, Lcom/google/android/gms/ads/AdLoader$Builder;->withNativeAdOptions(Lcom/google/android/gms/ads/nativead/NativeAdOptions;)Lcom/google/android/gms/ads/AdLoader$Builder;

    .line 32
    new-instance v0, Lcom/personal/sdk/g1;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    invoke-direct/range {v0 .. v6}, Lcom/personal/sdk/g1;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    invoke-virtual {v7, v0}, Lcom/google/android/gms/ads/AdLoader$Builder;->withAdListener(Lcom/google/android/gms/ads/AdListener;)Lcom/google/android/gms/ads/AdLoader$Builder;

    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/google/android/gms/ads/AdLoader$Builder;->build()Lcom/google/android/gms/ads/AdLoader;

    move-result-object p1

    .line 34
    new-instance p2, Lcom/google/android/gms/ads/AdRequest$Builder;

    invoke-direct {p2}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    invoke-virtual {p2}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/google/android/gms/ads/AdLoader;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V

    :cond_8
    return-void

    :cond_9
    move/from16 v8, p4

    move v9, v6

    move-object v6, v4

    .line 35
    sput-boolean v5, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 36
    sget-object v10, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const/4 v11, 0x0

    const-string v12, "showing"

    if-eqz v10, :cond_e

    if-eqz v6, :cond_a

    .line 37
    :try_start_2
    invoke-virtual {v6, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 38
    :cond_a
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    if-ne v9, v3, :cond_b

    .line 39
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v3

    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    invoke-virtual {v3, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    .line 40
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v0, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr p1, v0

    div-int/lit8 p1, p1, 0x64

    invoke-direct {v5, v2, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_3

    .line 41
    :cond_b
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    if-ne v9, v3, :cond_c

    .line 42
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    sget v0, Lcom/personal/sdk/R$layout;->ad_layout_admob_medium_native:I

    invoke-virtual {p1, v0, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    :goto_2
    move-object v3, p1

    goto :goto_3

    .line 43
    :cond_c
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    if-ne v9, v3, :cond_d

    .line 44
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    sget v0, Lcom/personal/sdk/R$layout;->ad_layout_admob_small_native:I

    invoke-virtual {p1, v0, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    goto :goto_2

    .line 45
    :cond_d
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v3

    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    invoke-virtual {v3, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    .line 46
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v0, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr p1, v0

    div-int/lit8 p1, p1, 0x64

    invoke-direct {v5, v2, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 47
    :goto_3
    sget p1, Lcom/personal/sdk/R$id;->adview_card:I

    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/cardview/widget/CardView;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v2, Lcom/personal/sdk/AdConstValue;->app_nativeBGColor:Ljava/lang/String;

    const-string v5, "FFFFFF"

    invoke-static {v2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 48
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    sget v0, Lcom/personal/sdk/R$id;->adview:I

    invoke-virtual {v3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/ads/nativead/NativeAdView;

    invoke-direct {p0, p1, v0, v8, v9}, Lcom/personal/sdk/FlowManage;->populateNativeAdView(Lcom/google/android/gms/ads/nativead/NativeAd;Lcom/google/android/gms/ads/nativead/NativeAdView;ZI)V

    .line 49
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 50
    invoke-virtual {p2, v3}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 51
    sput-object v12, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 52
    sput-object v11, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    return-void

    .line 53
    :cond_e
    sget-object v2, Lcom/personal/sdk/FlowManage;->preloadNativeFb:Lcom/facebook/ads/NativeAd;

    if-eqz v2, :cond_f

    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    if-ne v9, v3, :cond_f

    .line 54
    invoke-direct {p0, p1, v2, p2, v6}, Lcom/personal/sdk/FlowManage;->PopulateNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V

    return-void

    .line 55
    :cond_f
    sget-object v2, Lcom/personal/sdk/FlowManage;->preloadNativeMediumFb:Lcom/facebook/ads/NativeBannerAd;

    if-eqz v2, :cond_10

    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    if-ne v9, v3, :cond_10

    .line 56
    invoke-direct {p0, p1, v2, p2, v6}, Lcom/personal/sdk/FlowManage;->PopulateMediumNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V

    return-void

    .line 57
    :cond_10
    sget-object v2, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    if-eqz v2, :cond_11

    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    if-ne v9, v2, :cond_11

    .line 58
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 59
    sput-object v12, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 60
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 61
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 62
    sput-object v11, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    return-void

    .line 63
    :cond_11
    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    if-ne v9, v2, :cond_12

    .line 64
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    return-void

    .line 65
    :cond_12
    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    if-ne v9, v2, :cond_13

    .line 66
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBNativeMediumAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    return-void

    .line 67
    :cond_13
    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    if-ne v9, v2, :cond_14

    .line 68
    invoke-direct/range {p0 .. p2}, Lcom/personal/sdk/FlowManage;->showFbBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    return-void

    .line 69
    :cond_14
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-void

    .line 70
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method private showAdmobRectangleFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 10

    .line 1
    const-string v0, "loading"

    .line 2
    .line 3
    const-string v1, "#"

    .line 4
    .line 5
    :try_start_0
    sget-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x1

    .line 12
    const/16 v4, 0x8

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    if-nez v2, :cond_c

    .line 16
    .line 17
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isNativeAdsTimerCountDown()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-static {p1, p2, p3, p4, p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception v0

    .line 28
    move-object p1, v0

    .line 29
    goto/16 :goto_3

    .line 30
    .line 31
    :cond_0
    sget-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_b

    .line 38
    .line 39
    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 40
    .line 41
    if-ne p5, v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_big_native:I

    .line 48
    .line 49
    invoke-virtual {v2, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroid/widget/FrameLayout;

    .line 54
    .line 55
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    iget v7, v7, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 66
    .line 67
    sget v8, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 68
    .line 69
    mul-int/2addr v7, v8

    .line 70
    div-int/lit8 v7, v7, 0x64

    .line 71
    .line 72
    const/4 v8, -0x1

    .line 73
    invoke-direct {v6, v8, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 81
    .line 82
    if-ne p5, v2, :cond_2

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_medium_native:I

    .line 89
    .line 90
    invoke-virtual {v2, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    check-cast v2, Landroid/widget/FrameLayout;

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 98
    .line 99
    if-ne p5, v2, :cond_3

    .line 100
    .line 101
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_banner:I

    .line 106
    .line 107
    invoke-virtual {v2, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Landroid/widget/FrameLayout;

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_medium_native:I

    .line 119
    .line 120
    invoke-virtual {v2, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    check-cast v2, Landroid/widget/FrameLayout;

    .line 125
    .line 126
    :goto_0
    sget v6, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 127
    .line 128
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 133
    .line 134
    if-eqz v6, :cond_6

    .line 135
    .line 136
    sget v6, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 137
    .line 138
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 143
    .line 144
    if-eqz v6, :cond_6

    .line 145
    .line 146
    sget-object v6, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    .line 147
    .line 148
    invoke-static {v6, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-ne v6, v3, :cond_4

    .line 157
    .line 158
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 159
    .line 160
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 165
    .line 166
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 167
    .line 168
    .line 169
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 170
    .line 171
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 176
    .line 177
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_4
    if-eqz p4, :cond_5

    .line 182
    .line 183
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 184
    .line 185
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 190
    .line 191
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 192
    .line 193
    .line 194
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 195
    .line 196
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 201
    .line 202
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_5
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 207
    .line 208
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 213
    .line 214
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 215
    .line 216
    .line 217
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 218
    .line 219
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 224
    .line 225
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 226
    .line 227
    .line 228
    :cond_6
    :goto_1
    if-eqz p3, :cond_7

    .line 229
    .line 230
    invoke-virtual {p3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 231
    .line 232
    .line 233
    :cond_7
    sget v3, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 234
    .line 235
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    check-cast v3, Landroidx/cardview/widget/CardView;

    .line 240
    .line 241
    new-instance v4, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    sget-object v1, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 247
    .line 248
    const-string v5, "000000"

    .line 249
    .line 250
    invoke-static {v1, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    invoke-virtual {v3, v1}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p2, v2}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 272
    .line 273
    .line 274
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 275
    .line 276
    if-ne p5, v1, :cond_8

    .line 277
    .line 278
    sget-object v1, Lcom/google/android/gms/ads/AdSize;->MEDIUM_RECTANGLE:Lcom/google/android/gms/ads/AdSize;

    .line 279
    .line 280
    goto :goto_2

    .line 281
    :cond_8
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 282
    .line 283
    if-ne p5, v1, :cond_9

    .line 284
    .line 285
    sget-object v1, Lcom/google/android/gms/ads/AdSize;->LARGE_BANNER:Lcom/google/android/gms/ads/AdSize;

    .line 286
    .line 287
    goto :goto_2

    .line 288
    :cond_9
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 289
    .line 290
    if-ne p5, v1, :cond_a

    .line 291
    .line 292
    sget-object v1, Lcom/google/android/gms/ads/AdSize;->BANNER:Lcom/google/android/gms/ads/AdSize;

    .line 293
    .line 294
    goto :goto_2

    .line 295
    :cond_a
    sget-object v1, Lcom/google/android/gms/ads/AdSize;->LARGE_BANNER:Lcom/google/android/gms/ads/AdSize;

    .line 296
    .line 297
    :goto_2
    new-instance v9, Lcom/google/android/gms/ads/AdView;

    .line 298
    .line 299
    invoke-direct {v9, p1}, Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;)V

    .line 300
    .line 301
    .line 302
    new-instance v2, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 303
    .line 304
    invoke-direct {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    sget-object v3, Lcom/personal/sdk/AdConstValue;->AdMob_Rectangle:Ljava/lang/String;

    .line 312
    .line 313
    const-string v4, ""

    .line 314
    .line 315
    invoke-static {v3, v4}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    invoke-virtual {v9, v3}, Lcom/google/android/gms/ads/BaseAdView;->setAdUnitId(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v9, v1}, Lcom/google/android/gms/ads/BaseAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V

    .line 323
    .line 324
    .line 325
    sput-object v0, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 326
    .line 327
    invoke-virtual {v9, v2}, Lcom/google/android/gms/ads/BaseAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V

    .line 328
    .line 329
    .line 330
    new-instance v2, Lcom/personal/sdk/z;

    .line 331
    .line 332
    move-object v3, p0

    .line 333
    move-object v5, p1

    .line 334
    move-object v6, p2

    .line 335
    move-object v7, p3

    .line 336
    move v8, p4

    .line 337
    move v4, p5

    .line 338
    invoke-direct/range {v2 .. v9}, Lcom/personal/sdk/z;-><init>(Lcom/personal/sdk/FlowManage;ILandroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZLcom/google/android/gms/ads/AdView;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v9, v2}, Lcom/google/android/gms/ads/BaseAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V

    .line 342
    .line 343
    .line 344
    :cond_b
    return-void

    .line 345
    :cond_c
    sput-boolean v3, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 346
    .line 347
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 348
    .line 349
    const/4 v1, 0x0

    .line 350
    const-string v2, "showing"

    .line 351
    .line 352
    if-ne p5, v0, :cond_e

    .line 353
    .line 354
    :try_start_1
    sget-object v3, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 355
    .line 356
    if-eqz v3, :cond_e

    .line 357
    .line 358
    if-eqz p3, :cond_d

    .line 359
    .line 360
    invoke-virtual {p3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 361
    .line 362
    .line 363
    :cond_d
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 364
    .line 365
    .line 366
    sput-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 367
    .line 368
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 369
    .line 370
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 371
    .line 372
    .line 373
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 374
    .line 375
    return-void

    .line 376
    :cond_e
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 377
    .line 378
    if-ne p5, v3, :cond_10

    .line 379
    .line 380
    sget-object v6, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 381
    .line 382
    if-eqz v6, :cond_10

    .line 383
    .line 384
    if-eqz p3, :cond_f

    .line 385
    .line 386
    invoke-virtual {p3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 387
    .line 388
    .line 389
    :cond_f
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 390
    .line 391
    .line 392
    sput-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 393
    .line 394
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 395
    .line 396
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 397
    .line 398
    .line 399
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 400
    .line 401
    return-void

    .line 402
    :cond_10
    sget v6, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 403
    .line 404
    if-ne p5, v6, :cond_12

    .line 405
    .line 406
    sget-object v6, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 407
    .line 408
    if-eqz v6, :cond_12

    .line 409
    .line 410
    if-eqz p3, :cond_11

    .line 411
    .line 412
    invoke-virtual {p3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 413
    .line 414
    .line 415
    :cond_11
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 416
    .line 417
    .line 418
    sput-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 419
    .line 420
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 421
    .line 422
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 423
    .line 424
    .line 425
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 426
    .line 427
    return-void

    .line 428
    :cond_12
    if-ne p5, v0, :cond_14

    .line 429
    .line 430
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;

    .line 431
    .line 432
    if-eqz v0, :cond_14

    .line 433
    .line 434
    if-eqz p3, :cond_13

    .line 435
    .line 436
    invoke-virtual {p3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 437
    .line 438
    .line 439
    :cond_13
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 440
    .line 441
    .line 442
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbBigRectangleLoading:Ljava/lang/String;

    .line 443
    .line 444
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 445
    .line 446
    .line 447
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;

    .line 448
    .line 449
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 450
    .line 451
    .line 452
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;

    .line 453
    .line 454
    return-void

    .line 455
    :cond_14
    if-ne p5, v3, :cond_16

    .line 456
    .line 457
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 458
    .line 459
    if-eqz v0, :cond_16

    .line 460
    .line 461
    if-eqz p3, :cond_15

    .line 462
    .line 463
    invoke-virtual {p3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 464
    .line 465
    .line 466
    :cond_15
    invoke-virtual {p2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 467
    .line 468
    .line 469
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbMidRectangleLoading:Ljava/lang/String;

    .line 470
    .line 471
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 472
    .line 473
    .line 474
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 475
    .line 476
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 477
    .line 478
    .line 479
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 480
    .line 481
    return-void

    .line 482
    :cond_16
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobRectangleFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 483
    .line 484
    .line 485
    return-void

    .line 486
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 487
    .line 488
    .line 489
    return-void
.end method

.method private showAdmobRectangleFlow1(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 10

    .line 1
    const-string v0, "loading"

    .line 2
    .line 3
    const-string v1, "#"

    .line 4
    .line 5
    :try_start_0
    sget-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x1

    .line 12
    const/16 v4, 0x8

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    if-nez v2, :cond_c

    .line 16
    .line 17
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isNativeAdsTimerCountDown()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-static {p1, p2, p3, p4, p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception v0

    .line 28
    move-object p1, v0

    .line 29
    goto/16 :goto_3

    .line 30
    .line 31
    :cond_0
    sget-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_b

    .line 38
    .line 39
    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 40
    .line 41
    if-ne p5, v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_big_native:I

    .line 48
    .line 49
    invoke-virtual {v2, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroid/widget/FrameLayout;

    .line 54
    .line 55
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    iget v7, v7, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 66
    .line 67
    sget v8, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 68
    .line 69
    mul-int/2addr v7, v8

    .line 70
    div-int/lit8 v7, v7, 0x64

    .line 71
    .line 72
    const/4 v8, -0x1

    .line 73
    invoke-direct {v6, v8, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 81
    .line 82
    if-ne p5, v2, :cond_2

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_medium_native:I

    .line 89
    .line 90
    invoke-virtual {v2, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    check-cast v2, Landroid/widget/FrameLayout;

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    sget v2, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 98
    .line 99
    if-ne p5, v2, :cond_3

    .line 100
    .line 101
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_banner:I

    .line 106
    .line 107
    invoke-virtual {v2, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Landroid/widget/FrameLayout;

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_medium_native:I

    .line 119
    .line 120
    invoke-virtual {v2, v6, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    check-cast v2, Landroid/widget/FrameLayout;

    .line 125
    .line 126
    :goto_0
    sget v6, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 127
    .line 128
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 133
    .line 134
    if-eqz v6, :cond_6

    .line 135
    .line 136
    sget v6, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 137
    .line 138
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 143
    .line 144
    if-eqz v6, :cond_6

    .line 145
    .line 146
    sget-object v6, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    .line 147
    .line 148
    invoke-static {v6, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-ne v6, v3, :cond_4

    .line 157
    .line 158
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 159
    .line 160
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 165
    .line 166
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 167
    .line 168
    .line 169
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 170
    .line 171
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 176
    .line 177
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_4
    if-eqz p4, :cond_5

    .line 182
    .line 183
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 184
    .line 185
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 190
    .line 191
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 192
    .line 193
    .line 194
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 195
    .line 196
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 201
    .line 202
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_5
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 207
    .line 208
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 213
    .line 214
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 215
    .line 216
    .line 217
    sget v3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 218
    .line 219
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 224
    .line 225
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 226
    .line 227
    .line 228
    :cond_6
    :goto_1
    if-eqz p3, :cond_7

    .line 229
    .line 230
    invoke-virtual {p3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 231
    .line 232
    .line 233
    :cond_7
    sget v3, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 234
    .line 235
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    check-cast v3, Landroidx/cardview/widget/CardView;

    .line 240
    .line 241
    new-instance v4, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    sget-object v1, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 247
    .line 248
    const-string v5, "000000"

    .line 249
    .line 250
    invoke-static {v1, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    invoke-virtual {v3, v1}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p2, v2}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 272
    .line 273
    .line 274
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 275
    .line 276
    if-ne p5, v1, :cond_8

    .line 277
    .line 278
    sget-object v1, Lcom/google/android/gms/ads/AdSize;->MEDIUM_RECTANGLE:Lcom/google/android/gms/ads/AdSize;

    .line 279
    .line 280
    goto :goto_2

    .line 281
    :cond_8
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 282
    .line 283
    if-ne p5, v1, :cond_9

    .line 284
    .line 285
    sget-object v1, Lcom/google/android/gms/ads/AdSize;->LARGE_BANNER:Lcom/google/android/gms/ads/AdSize;

    .line 286
    .line 287
    goto :goto_2

    .line 288
    :cond_9
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 289
    .line 290
    if-ne p5, v1, :cond_a

    .line 291
    .line 292
    sget-object v1, Lcom/google/android/gms/ads/AdSize;->BANNER:Lcom/google/android/gms/ads/AdSize;

    .line 293
    .line 294
    goto :goto_2

    .line 295
    :cond_a
    sget-object v1, Lcom/google/android/gms/ads/AdSize;->LARGE_BANNER:Lcom/google/android/gms/ads/AdSize;

    .line 296
    .line 297
    :goto_2
    new-instance v9, Lcom/google/android/gms/ads/AdView;

    .line 298
    .line 299
    invoke-direct {v9, p1}, Lcom/google/android/gms/ads/AdView;-><init>(Landroid/content/Context;)V

    .line 300
    .line 301
    .line 302
    new-instance v2, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 303
    .line 304
    invoke-direct {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v2}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    sget-object v3, Lcom/personal/sdk/AdConstValue;->AdMob_Rectangle1:Ljava/lang/String;

    .line 312
    .line 313
    const-string v4, ""

    .line 314
    .line 315
    invoke-static {v3, v4}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    invoke-virtual {v9, v3}, Lcom/google/android/gms/ads/BaseAdView;->setAdUnitId(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v9, v1}, Lcom/google/android/gms/ads/BaseAdView;->setAdSize(Lcom/google/android/gms/ads/AdSize;)V

    .line 323
    .line 324
    .line 325
    sput-object v0, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 326
    .line 327
    invoke-virtual {v9, v2}, Lcom/google/android/gms/ads/BaseAdView;->loadAd(Lcom/google/android/gms/ads/AdRequest;)V

    .line 328
    .line 329
    .line 330
    new-instance v2, Lcom/personal/sdk/c0;

    .line 331
    .line 332
    move-object v3, p0

    .line 333
    move-object v5, p1

    .line 334
    move-object v6, p2

    .line 335
    move-object v7, p3

    .line 336
    move v8, p4

    .line 337
    move v4, p5

    .line 338
    invoke-direct/range {v2 .. v9}, Lcom/personal/sdk/c0;-><init>(Lcom/personal/sdk/FlowManage;ILandroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZLcom/google/android/gms/ads/AdView;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v9, v2}, Lcom/google/android/gms/ads/BaseAdView;->setAdListener(Lcom/google/android/gms/ads/AdListener;)V

    .line 342
    .line 343
    .line 344
    :cond_b
    return-void

    .line 345
    :cond_c
    move-object v6, p2

    .line 346
    move-object v7, p3

    .line 347
    move v8, p4

    .line 348
    move p2, p5

    .line 349
    sput-boolean v3, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 350
    .line 351
    sget p3, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 352
    .line 353
    const/4 p4, 0x0

    .line 354
    const-string p5, "showing"

    .line 355
    .line 356
    if-ne p2, p3, :cond_e

    .line 357
    .line 358
    :try_start_1
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 359
    .line 360
    if-eqz v0, :cond_e

    .line 361
    .line 362
    if-eqz v7, :cond_d

    .line 363
    .line 364
    invoke-virtual {v7, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 365
    .line 366
    .line 367
    :cond_d
    invoke-virtual {v6}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 368
    .line 369
    .line 370
    sput-object p5, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 371
    .line 372
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 373
    .line 374
    invoke-virtual {v6, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 375
    .line 376
    .line 377
    sput-object p4, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 378
    .line 379
    return-void

    .line 380
    :cond_e
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 381
    .line 382
    if-ne p2, v0, :cond_10

    .line 383
    .line 384
    sget-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 385
    .line 386
    if-eqz v1, :cond_10

    .line 387
    .line 388
    if-eqz v7, :cond_f

    .line 389
    .line 390
    invoke-virtual {v7, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 391
    .line 392
    .line 393
    :cond_f
    invoke-virtual {v6}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 394
    .line 395
    .line 396
    sput-object p5, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 397
    .line 398
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 399
    .line 400
    invoke-virtual {v6, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 401
    .line 402
    .line 403
    sput-object p4, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 404
    .line 405
    return-void

    .line 406
    :cond_10
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 407
    .line 408
    if-ne p2, v1, :cond_12

    .line 409
    .line 410
    sget-object v1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 411
    .line 412
    if-eqz v1, :cond_12

    .line 413
    .line 414
    if-eqz v7, :cond_11

    .line 415
    .line 416
    invoke-virtual {v7, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 417
    .line 418
    .line 419
    :cond_11
    invoke-virtual {v6}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 420
    .line 421
    .line 422
    sput-object p5, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 423
    .line 424
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 425
    .line 426
    invoke-virtual {v6, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 427
    .line 428
    .line 429
    sput-object p4, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 430
    .line 431
    return-void

    .line 432
    :cond_12
    if-ne p2, p3, :cond_14

    .line 433
    .line 434
    sget-object p3, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;

    .line 435
    .line 436
    if-eqz p3, :cond_14

    .line 437
    .line 438
    if-eqz v7, :cond_13

    .line 439
    .line 440
    invoke-virtual {v7, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 441
    .line 442
    .line 443
    :cond_13
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 444
    .line 445
    .line 446
    sput-object p5, Lcom/personal/sdk/FlowManage;->isFbBigRectangleLoading:Ljava/lang/String;

    .line 447
    .line 448
    invoke-virtual {v6}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 449
    .line 450
    .line 451
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;

    .line 452
    .line 453
    invoke-virtual {v6, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 454
    .line 455
    .line 456
    sput-object p4, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;

    .line 457
    .line 458
    return-void

    .line 459
    :cond_14
    if-ne p2, v0, :cond_16

    .line 460
    .line 461
    sget-object p3, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 462
    .line 463
    if-eqz p3, :cond_16

    .line 464
    .line 465
    if-eqz v7, :cond_15

    .line 466
    .line 467
    invoke-virtual {v7, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 468
    .line 469
    .line 470
    :cond_15
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 471
    .line 472
    .line 473
    sput-object p5, Lcom/personal/sdk/FlowManage;->isFbMidRectangleLoading:Ljava/lang/String;

    .line 474
    .line 475
    invoke-virtual {v6}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 476
    .line 477
    .line 478
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 479
    .line 480
    invoke-virtual {v6, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 481
    .line 482
    .line 483
    sput-object p4, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 484
    .line 485
    return-void

    .line 486
    :cond_16
    invoke-static {p1, v6, v7, v8, p2}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 487
    .line 488
    .line 489
    return-void

    .line 490
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 491
    .line 492
    .line 493
    return-void
.end method

.method private static showAdmobRewardVideoAd(Landroid/app/Activity;)V
    .locals 2

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showRewardedVideoAd(Landroid/app/Activity;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showRewardedVideoAd1(Landroid/app/Activity;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception p0

    .line 19
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private static showBackAdmobInterAd(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial:Ljava/lang/String;

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lcom/personal/sdk/m;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/personal/sdk/m;-><init>(Landroid/app/Activity;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, v1, v0, v2}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static showBackAdmobInterAd1(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial1:Ljava/lang/String;

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lcom/personal/sdk/v;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/personal/sdk/v;-><init>(Landroid/app/Activity;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, v1, v0, v2}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static showBackClickFlows(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Back_Inter_Status:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isLoadAndShowAdmobInterAdsBackFlow(Landroid/app/Activity;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Back_Inter_Status:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x2

    .line 30
    if-ne v0, v1, :cond_1

    .line 31
    .line 32
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showBackFBInterAd(Landroid/app/Activity;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catch_0
    move-exception p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method private static showBackFBInterAd(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Facebook_On_Off:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lcom/facebook/ads/InterstitialAd;

    .line 19
    .line 20
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_Interstitial:Ljava/lang/String;

    .line 21
    .line 22
    const-string v2, ""

    .line 23
    .line 24
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {v0, p0, v1}, Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/personal/sdk/g;

    .line 32
    .line 33
    invoke-direct {v1, p0, v0}, Lcom/personal/sdk/g;-><init>(Landroid/app/Activity;Lcom/facebook/ads/InterstitialAd;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/facebook/ads/InterstitialAd;->buildLoadAdConfig()Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {p0, v1}, Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/InterstitialAdListener;)Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-interface {p0}, Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;->build()Lcom/facebook/ads/InterstitialAd$InterstitialLoadAdConfig;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v0, p0}, Lcom/facebook/ads/InterstitialAd;->loadAd(Lcom/facebook/ads/InterstitialAd$InterstitialLoadAdConfig;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isDismissInterstitialAdDialog(Landroid/app/Activity;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isBackAdsTimerStart()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :catch_0
    move-exception p0

    .line 63
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public static showCustomInterAd(Landroid/app/Activity;)V
    .locals 4

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomView()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v2, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x1

    .line 27
    if-ne v2, v3, :cond_0

    .line 28
    .line 29
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_CustomInterstitialStatus:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v2, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-ne v2, v3, :cond_0

    .line 40
    .line 41
    sput-boolean v3, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 42
    .line 43
    sget-object v1, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;

    .line 44
    .line 45
    invoke-static {p0, v1, v0}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->newIntent(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 50
    .line 51
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 56
    .line 57
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catch_0
    move-exception p0

    .line 62
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private showCustomViewNative(Landroid/app/Activity;Landroid/view/ViewGroup;Landroid/widget/ImageView;ZI)V
    .locals 10

    .line 1
    const-string v0, "#"

    .line 2
    .line 3
    :try_start_0
    sget-object v1, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v3, 0x1

    .line 15
    const/16 v4, 0x8

    .line 16
    .line 17
    if-ne v1, v3, :cond_c

    .line 18
    .line 19
    sget-object v1, Lcom/personal/sdk/AdConstValue;->App_CustomNativeBannerStatus:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-ne v1, v3, :cond_c

    .line 30
    .line 31
    sget-object v1, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_c

    .line 38
    .line 39
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomView()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_b

    .line 44
    .line 45
    invoke-direct {p0, p1, p2, p5}, Lcom/personal/sdk/FlowManage;->getCustomView(Landroid/app/Activity;Landroid/view/ViewGroup;I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    sget v6, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 50
    .line 51
    if-ne p5, v6, :cond_0

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    sget v7, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_big_native:I

    .line 58
    .line 59
    invoke-virtual {v6, v7, p2, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    check-cast v6, Landroid/widget/FrameLayout;

    .line 64
    .line 65
    new-instance v7, Landroid/widget/FrameLayout$LayoutParams;

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    invoke-virtual {v8}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    iget v8, v8, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 76
    .line 77
    sget v9, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 78
    .line 79
    mul-int/2addr v8, v9

    .line 80
    div-int/lit8 v8, v8, 0x64

    .line 81
    .line 82
    const/4 v9, -0x1

    .line 83
    invoke-direct {v7, v9, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v6, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catch_0
    move-exception p1

    .line 91
    goto/16 :goto_3

    .line 92
    .line 93
    :cond_0
    sget v6, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 94
    .line 95
    if-ne p5, v6, :cond_1

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    sget v7, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_medium_native:I

    .line 102
    .line 103
    invoke-virtual {v6, v7, p2, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    check-cast v6, Landroid/widget/FrameLayout;

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_1
    sget v6, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 111
    .line 112
    if-ne p5, v6, :cond_2

    .line 113
    .line 114
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    sget v7, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_banner:I

    .line 119
    .line 120
    invoke-virtual {v6, v7, p2, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    check-cast v6, Landroid/widget/FrameLayout;

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_2
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    if-eqz p3, :cond_3

    .line 131
    .line 132
    invoke-virtual {p3, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    :cond_3
    const/4 v6, 0x0

    .line 136
    :goto_0
    if-eqz v6, :cond_d

    .line 137
    .line 138
    if-eqz p3, :cond_4

    .line 139
    .line 140
    invoke-virtual {p3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 141
    .line 142
    .line 143
    :cond_4
    sget p3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 144
    .line 145
    invoke-virtual {v6, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object p3

    .line 149
    check-cast p3, Landroid/widget/RelativeLayout;

    .line 150
    .line 151
    if-eqz p3, :cond_7

    .line 152
    .line 153
    sget p3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 154
    .line 155
    invoke-virtual {v6, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    check-cast p3, Landroid/widget/RelativeLayout;

    .line 160
    .line 161
    if-eqz p3, :cond_7

    .line 162
    .line 163
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    .line 164
    .line 165
    invoke-static {p3, v2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 170
    .line 171
    .line 172
    move-result p3

    .line 173
    if-ne p3, v3, :cond_5

    .line 174
    .line 175
    sget p3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 176
    .line 177
    invoke-virtual {v6, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object p3

    .line 181
    check-cast p3, Landroid/widget/RelativeLayout;

    .line 182
    .line 183
    invoke-virtual {p3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    sget p3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 187
    .line 188
    invoke-virtual {v6, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    check-cast p3, Landroid/widget/RelativeLayout;

    .line 193
    .line 194
    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 195
    .line 196
    .line 197
    goto :goto_1

    .line 198
    :cond_5
    if-eqz p4, :cond_6

    .line 199
    .line 200
    sget p3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 201
    .line 202
    invoke-virtual {v6, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object p3

    .line 206
    check-cast p3, Landroid/widget/RelativeLayout;

    .line 207
    .line 208
    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 209
    .line 210
    .line 211
    sget p3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 212
    .line 213
    invoke-virtual {v6, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 214
    .line 215
    .line 216
    move-result-object p3

    .line 217
    check-cast p3, Landroid/widget/RelativeLayout;

    .line 218
    .line 219
    invoke-virtual {p3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 220
    .line 221
    .line 222
    goto :goto_1

    .line 223
    :cond_6
    sget p3, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 224
    .line 225
    invoke-virtual {v6, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 226
    .line 227
    .line 228
    move-result-object p3

    .line 229
    check-cast p3, Landroid/widget/RelativeLayout;

    .line 230
    .line 231
    invoke-virtual {p3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 232
    .line 233
    .line 234
    sget p3, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 235
    .line 236
    invoke-virtual {v6, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 237
    .line 238
    .line 239
    move-result-object p3

    .line 240
    check-cast p3, Landroid/widget/RelativeLayout;

    .line 241
    .line 242
    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 243
    .line 244
    .line 245
    :cond_7
    :goto_1
    sget p3, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 246
    .line 247
    invoke-virtual {v6, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object p3

    .line 251
    check-cast p3, Landroidx/cardview/widget/CardView;

    .line 252
    .line 253
    new-instance p4, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 259
    .line 260
    const-string v2, "000000"

    .line 261
    .line 262
    invoke-static {v0, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p4

    .line 273
    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 274
    .line 275
    .line 276
    move-result p4

    .line 277
    invoke-virtual {p3, p4}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p2, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 284
    .line 285
    .line 286
    sget p3, Lcom/personal/sdk/R$id;->bannerImg:I

    .line 287
    .line 288
    invoke-virtual {v5, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 289
    .line 290
    .line 291
    move-result-object p3

    .line 292
    check-cast p3, Landroid/widget/ImageView;

    .line 293
    .line 294
    sget p4, Lcom/personal/sdk/R$id;->rv1:I

    .line 295
    .line 296
    invoke-virtual {v5, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 297
    .line 298
    .line 299
    move-result-object p4

    .line 300
    check-cast p4, Landroid/widget/RelativeLayout;

    .line 301
    .line 302
    if-ne p5, v3, :cond_8

    .line 303
    .line 304
    invoke-virtual {v1}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->get_C_native_image()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object p5

    .line 308
    goto :goto_2

    .line 309
    :cond_8
    const/4 v0, 0x2

    .line 310
    if-ne p5, v0, :cond_9

    .line 311
    .line 312
    invoke-virtual {v1}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->get_C_small_native_image()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p5

    .line 316
    goto :goto_2

    .line 317
    :cond_9
    invoke-virtual {v1}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->get_C_banner_image()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object p5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 321
    :goto_2
    :try_start_1
    sget-object v0, Lcom/personal/sdk/FlowManage;->activity:Landroid/app/Activity;

    .line 322
    .line 323
    invoke-static {v0}, Lcom/bumptech/glide/c;->d(Landroid/app/Activity;)Lcom/bumptech/glide/p;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-virtual {v0, p5}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 328
    .line 329
    .line 330
    move-result-object p5

    .line 331
    sget-object v0, Ll0/p;->a:Ll0/o;

    .line 332
    .line 333
    invoke-virtual {p5, v0}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 334
    .line 335
    .line 336
    move-result-object p5

    .line 337
    check-cast p5, Lcom/bumptech/glide/m;

    .line 338
    .line 339
    new-instance v0, Lcom/personal/sdk/n0;

    .line 340
    .line 341
    invoke-direct {v0, p2, p4}, Lcom/personal/sdk/n0;-><init>(Landroid/view/ViewGroup;Landroid/widget/RelativeLayout;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {p5, v0}, Lcom/bumptech/glide/m;->z(Lb1/f;)Lcom/bumptech/glide/m;

    .line 345
    .line 346
    .line 347
    move-result-object p4

    .line 348
    invoke-virtual {p4, p3}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 349
    .line 350
    .line 351
    :catch_1
    :try_start_2
    new-instance p4, Lcom/personal/sdk/q0;

    .line 352
    .line 353
    invoke-direct {p4, v1, p1}, Lcom/personal/sdk/q0;-><init>(Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;Landroid/app/Activity;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {p3, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 360
    .line 361
    .line 362
    move-result p1

    .line 363
    if-lez p1, :cond_a

    .line 364
    .line 365
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 366
    .line 367
    .line 368
    :cond_a
    invoke-virtual {p2, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 369
    .line 370
    .line 371
    goto :goto_4

    .line 372
    :cond_b
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 373
    .line 374
    .line 375
    if-eqz p3, :cond_d

    .line 376
    .line 377
    invoke-virtual {p3, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 378
    .line 379
    .line 380
    return-void

    .line 381
    :cond_c
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 382
    .line 383
    .line 384
    if-eqz p3, :cond_d

    .line 385
    .line 386
    invoke-virtual {p3, v2}, Landroid/widget/ImageView;->setVisibility(I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 387
    .line 388
    .line 389
    return-void

    .line 390
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 391
    .line 392
    .line 393
    :cond_d
    :goto_4
    return-void
.end method

.method private showFBBigNativeFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 11

    .line 1
    const-string v0, "loading"

    .line 2
    .line 3
    :try_start_0
    sget-object v1, Lcom/personal/sdk/FlowManage;->isFbNativeLoading:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    const/4 v2, -0x1

    .line 10
    const/16 v3, 0x8

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const-string v6, "#"

    .line 14
    .line 15
    if-nez v1, :cond_6

    .line 16
    .line 17
    :try_start_1
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isNativeAdsTimerCountDown()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception v0

    .line 28
    move-object p1, v0

    .line 29
    goto/16 :goto_3

    .line 30
    .line 31
    :cond_0
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_On_Off:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v1, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/4 v7, 0x1

    .line 42
    if-ne v1, v7, :cond_5

    .line 43
    .line 44
    sget-object v1, Lcom/personal/sdk/FlowManage;->isFbNativeLoading:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    sget v8, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_big_native:I

    .line 57
    .line 58
    invoke-virtual {v1, v8, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Landroid/widget/FrameLayout;

    .line 63
    .line 64
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    invoke-virtual {v9}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    iget v9, v9, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 75
    .line 76
    sget v10, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 77
    .line 78
    mul-int/2addr v9, v10

    .line 79
    div-int/lit8 v9, v9, 0x64

    .line 80
    .line 81
    invoke-direct {v8, v2, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 85
    .line 86
    .line 87
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 88
    .line 89
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 94
    .line 95
    if-eqz v2, :cond_3

    .line 96
    .line 97
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 104
    .line 105
    if-eqz v2, :cond_3

    .line 106
    .line 107
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    .line 108
    .line 109
    invoke-static {v2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-ne v2, v7, :cond_1

    .line 118
    .line 119
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 126
    .line 127
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 137
    .line 138
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_1
    if-eqz p4, :cond_2

    .line 143
    .line 144
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 145
    .line 146
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 151
    .line 152
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 153
    .line 154
    .line 155
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 162
    .line 163
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 164
    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_2
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 168
    .line 169
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 174
    .line 175
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 176
    .line 177
    .line 178
    sget v2, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 179
    .line 180
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 185
    .line 186
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 187
    .line 188
    .line 189
    :cond_3
    :goto_0
    if-eqz p3, :cond_4

    .line 190
    .line 191
    invoke-virtual {p3, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 192
    .line 193
    .line 194
    :cond_4
    sget v2, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 195
    .line 196
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    check-cast v2, Landroidx/cardview/widget/CardView;

    .line 201
    .line 202
    new-instance v3, Ljava/lang/StringBuilder;

    .line 203
    .line 204
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    sget-object v5, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 208
    .line 209
    const-string v6, "000000"

    .line 210
    .line 211
    invoke-static {v5, v6}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    invoke-virtual {v2, v3}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {p2, v1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 233
    .line 234
    .line 235
    new-instance v7, Lcom/facebook/ads/NativeAd;

    .line 236
    .line 237
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_Native:Ljava/lang/String;

    .line 238
    .line 239
    const-string v2, ""

    .line 240
    .line 241
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-direct {v7, p1, v1}, Lcom/facebook/ads/NativeAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    sput-object v0, Lcom/personal/sdk/FlowManage;->isFbNativeLoading:Ljava/lang/String;

    .line 249
    .line 250
    new-instance v0, Lcom/personal/sdk/t;

    .line 251
    .line 252
    move-object v1, p0

    .line 253
    move-object v2, p1

    .line 254
    move-object v3, p2

    .line 255
    move-object v4, p3

    .line 256
    move v5, p4

    .line 257
    move/from16 v6, p5

    .line 258
    .line 259
    invoke-direct/range {v0 .. v7}, Lcom/personal/sdk/t;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZILcom/facebook/ads/NativeAd;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v7}, Lcom/facebook/ads/NativeAdBase;->buildLoadAdConfig()Lcom/facebook/ads/NativeAdBase$NativeAdLoadConfigBuilder;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    invoke-interface {p1, v0}, Lcom/facebook/ads/NativeAdBase$NativeAdLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/NativeAdListener;)Lcom/facebook/ads/NativeAdBase$NativeAdLoadConfigBuilder;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-interface {p1}, Lcom/facebook/ads/NativeAdBase$NativeAdLoadConfigBuilder;->build()Lcom/facebook/ads/NativeAdBase$NativeLoadAdConfig;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    invoke-virtual {v7, p1}, Lcom/facebook/ads/NativeAdBase;->loadAd(Lcom/facebook/ads/NativeAdBase$NativeLoadAdConfig;)V

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    :cond_5
    move/from16 v9, p5

    .line 279
    .line 280
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 281
    .line 282
    .line 283
    return-void

    .line 284
    :cond_6
    move/from16 v9, p5

    .line 285
    .line 286
    sput-boolean v5, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 287
    .line 288
    sget-object v10, Lcom/personal/sdk/FlowManage;->preloadNativeFb:Lcom/facebook/ads/NativeAd;

    .line 289
    .line 290
    if-eqz v10, :cond_7

    .line 291
    .line 292
    invoke-direct {p0, p1, v10, p2, p3}, Lcom/personal/sdk/FlowManage;->PopulateNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :cond_7
    sget-object v10, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 297
    .line 298
    if-eqz v10, :cond_c

    .line 299
    .line 300
    if-eqz p3, :cond_8

    .line 301
    .line 302
    invoke-virtual {p3, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 303
    .line 304
    .line 305
    :cond_8
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 306
    .line 307
    if-ne v9, v3, :cond_9

    .line 308
    .line 309
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    sget v7, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    .line 314
    .line 315
    invoke-virtual {v3, v7, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    check-cast v3, Landroid/widget/LinearLayout;

    .line 320
    .line 321
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    .line 322
    .line 323
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 332
    .line 333
    sget v0, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 334
    .line 335
    mul-int/2addr p1, v0

    .line 336
    div-int/lit8 p1, p1, 0x64

    .line 337
    .line 338
    invoke-direct {v5, v2, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v3, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 342
    .line 343
    .line 344
    goto :goto_2

    .line 345
    :cond_9
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 346
    .line 347
    if-ne v9, v3, :cond_a

    .line 348
    .line 349
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 350
    .line 351
    .line 352
    move-result-object p1

    .line 353
    sget v0, Lcom/personal/sdk/R$layout;->ad_layout_admob_medium_native:I

    .line 354
    .line 355
    invoke-virtual {p1, v0, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 356
    .line 357
    .line 358
    move-result-object p1

    .line 359
    check-cast p1, Landroid/widget/LinearLayout;

    .line 360
    .line 361
    :goto_1
    move-object v3, p1

    .line 362
    goto :goto_2

    .line 363
    :cond_a
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 364
    .line 365
    if-ne v9, v3, :cond_b

    .line 366
    .line 367
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    sget v0, Lcom/personal/sdk/R$layout;->ad_layout_admob_small_native:I

    .line 372
    .line 373
    invoke-virtual {p1, v0, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    check-cast p1, Landroid/widget/LinearLayout;

    .line 378
    .line 379
    goto :goto_1

    .line 380
    :cond_b
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    sget v7, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    .line 385
    .line 386
    invoke-virtual {v3, v7, p2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 387
    .line 388
    .line 389
    move-result-object v3

    .line 390
    check-cast v3, Landroid/widget/LinearLayout;

    .line 391
    .line 392
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    .line 393
    .line 394
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 399
    .line 400
    .line 401
    move-result-object p1

    .line 402
    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 403
    .line 404
    sget v0, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 405
    .line 406
    mul-int/2addr p1, v0

    .line 407
    div-int/lit8 p1, p1, 0x64

    .line 408
    .line 409
    invoke-direct {v5, v2, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v3, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 413
    .line 414
    .line 415
    :goto_2
    sget p1, Lcom/personal/sdk/R$id;->adview_card:I

    .line 416
    .line 417
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 418
    .line 419
    .line 420
    move-result-object p1

    .line 421
    check-cast p1, Landroidx/cardview/widget/CardView;

    .line 422
    .line 423
    new-instance v0, Ljava/lang/StringBuilder;

    .line 424
    .line 425
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    sget-object v2, Lcom/personal/sdk/AdConstValue;->app_nativeBGColor:Ljava/lang/String;

    .line 429
    .line 430
    const-string v5, "FFFFFF"

    .line 431
    .line 432
    invoke-static {v2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v2

    .line 436
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 437
    .line 438
    .line 439
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 444
    .line 445
    .line 446
    move-result v0

    .line 447
    invoke-virtual {p1, v0}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 448
    .line 449
    .line 450
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 451
    .line 452
    sget v0, Lcom/personal/sdk/R$id;->adview:I

    .line 453
    .line 454
    invoke-virtual {v3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    check-cast v0, Lcom/google/android/gms/ads/nativead/NativeAdView;

    .line 459
    .line 460
    invoke-direct {p0, p1, v0, p4, v9}, Lcom/personal/sdk/FlowManage;->populateNativeAdView(Lcom/google/android/gms/ads/nativead/NativeAd;Lcom/google/android/gms/ads/nativead/NativeAdView;ZI)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 464
    .line 465
    .line 466
    invoke-virtual {p2, v3}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 467
    .line 468
    .line 469
    const-string p1, "showing"

    .line 470
    .line 471
    sput-object p1, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 472
    .line 473
    const/4 p1, 0x0

    .line 474
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 475
    .line 476
    return-void

    .line 477
    :cond_c
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 478
    .line 479
    .line 480
    return-void

    .line 481
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 482
    .line 483
    .line 484
    return-void
.end method

.method private static showFBInterAd(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/facebook/ads/InterstitialAd;

    .line 5
    .line 6
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_Interstitial:Ljava/lang/String;

    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, p0, v1}, Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/personal/sdk/b;

    .line 18
    .line 19
    invoke-direct {v1, p0, v0}, Lcom/personal/sdk/b;-><init>(Landroid/app/Activity;Lcom/facebook/ads/InterstitialAd;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/facebook/ads/InterstitialAd;->buildLoadAdConfig()Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p0, v1}, Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/InterstitialAdListener;)Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;->build()Lcom/facebook/ads/InterstitialAd$InterstitialLoadAdConfig;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v0, p0}, Lcom/facebook/ads/InterstitialAd;->loadAd(Lcom/facebook/ads/InterstitialAd$InterstitialLoadAdConfig;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catch_0
    move-exception p0

    .line 39
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private showFBMediumNativeFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 10

    .line 1
    const-string v0, "loading"

    .line 2
    .line 3
    :try_start_0
    sget-object v1, Lcom/personal/sdk/FlowManage;->isFbNativeMediumLoading:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    const/16 v5, 0x8

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    const-string v7, "#"

    .line 13
    .line 14
    if-nez v1, :cond_6

    .line 15
    .line 16
    :try_start_1
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isNativeAdsTimerCountDown()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catch_0
    move-exception v0

    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :cond_0
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_On_Off:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v1, v6}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v8, 0x1

    .line 40
    if-ne v1, v8, :cond_5

    .line 41
    .line 42
    sget-object v1, Lcom/personal/sdk/FlowManage;->isFbNativeMediumLoading:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_5

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    sget v9, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_medium_native:I

    .line 55
    .line 56
    invoke-virtual {v1, v9, p2, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Landroid/widget/FrameLayout;

    .line 61
    .line 62
    sget v9, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 63
    .line 64
    invoke-virtual {v1, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    check-cast v9, Landroid/widget/RelativeLayout;

    .line 69
    .line 70
    if-eqz v9, :cond_3

    .line 71
    .line 72
    sget v9, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 73
    .line 74
    invoke-virtual {v1, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    check-cast v9, Landroid/widget/RelativeLayout;

    .line 79
    .line 80
    if-eqz v9, :cond_3

    .line 81
    .line 82
    sget-object v9, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v9, v6}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    if-ne v9, v8, :cond_1

    .line 93
    .line 94
    sget v8, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 95
    .line 96
    invoke-virtual {v1, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 101
    .line 102
    invoke-virtual {v8, v6}, Landroid/view/View;->setVisibility(I)V

    .line 103
    .line 104
    .line 105
    sget v6, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 106
    .line 107
    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 112
    .line 113
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    if-eqz p4, :cond_2

    .line 118
    .line 119
    sget v8, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 120
    .line 121
    invoke-virtual {v1, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 126
    .line 127
    invoke-virtual {v8, v5}, Landroid/view/View;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    sget v8, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 131
    .line 132
    invoke-virtual {v1, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 137
    .line 138
    invoke-virtual {v8, v6}, Landroid/view/View;->setVisibility(I)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_2
    sget v8, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 143
    .line 144
    invoke-virtual {v1, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 149
    .line 150
    invoke-virtual {v8, v6}, Landroid/view/View;->setVisibility(I)V

    .line 151
    .line 152
    .line 153
    sget v6, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 154
    .line 155
    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 160
    .line 161
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 162
    .line 163
    .line 164
    :cond_3
    :goto_0
    if-eqz p3, :cond_4

    .line 165
    .line 166
    invoke-virtual {p3, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 167
    .line 168
    .line 169
    :cond_4
    sget v5, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 170
    .line 171
    invoke-virtual {v1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    check-cast v5, Landroidx/cardview/widget/CardView;

    .line 176
    .line 177
    new-instance v6, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    sget-object v7, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 183
    .line 184
    const-string v8, "000000"

    .line 185
    .line 186
    invoke-static {v7, v8}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    invoke-virtual {v5, v6}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p2, v1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 208
    .line 209
    .line 210
    new-instance v7, Lcom/facebook/ads/NativeBannerAd;

    .line 211
    .line 212
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_MediumNative:Ljava/lang/String;

    .line 213
    .line 214
    const-string v5, ""

    .line 215
    .line 216
    invoke-static {v1, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-direct {v7, p1, v1}, Lcom/facebook/ads/NativeBannerAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    sput-object v0, Lcom/personal/sdk/FlowManage;->isFbNativeMediumLoading:Ljava/lang/String;

    .line 224
    .line 225
    new-instance v0, Lcom/personal/sdk/n;

    .line 226
    .line 227
    move-object v1, p0

    .line 228
    move-object v2, p1

    .line 229
    move-object v3, p2

    .line 230
    move-object v4, p3

    .line 231
    move v5, p4

    .line 232
    move v6, p5

    .line 233
    invoke-direct/range {v0 .. v7}, Lcom/personal/sdk/n;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZILcom/facebook/ads/NativeBannerAd;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v7}, Lcom/facebook/ads/NativeAdBase;->buildLoadAdConfig()Lcom/facebook/ads/NativeAdBase$NativeAdLoadConfigBuilder;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-interface {v2, v0}, Lcom/facebook/ads/NativeAdBase$NativeAdLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/NativeAdListener;)Lcom/facebook/ads/NativeAdBase$NativeAdLoadConfigBuilder;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-interface {v0}, Lcom/facebook/ads/NativeAdBase$NativeAdLoadConfigBuilder;->build()Lcom/facebook/ads/NativeAdBase$NativeLoadAdConfig;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {v7, v0}, Lcom/facebook/ads/NativeAdBase;->loadAd(Lcom/facebook/ads/NativeAdBase$NativeLoadAdConfig;)V

    .line 249
    .line 250
    .line 251
    return-void

    .line 252
    :cond_5
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :cond_6
    sput-boolean v6, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 257
    .line 258
    sget-object v9, Lcom/personal/sdk/FlowManage;->preloadNativeMediumFb:Lcom/facebook/ads/NativeBannerAd;

    .line 259
    .line 260
    if-eqz v9, :cond_7

    .line 261
    .line 262
    invoke-direct {p0, p1, v9, p2, p3}, Lcom/personal/sdk/FlowManage;->PopulateMediumNativeAdViewFBInflate(Landroid/app/Activity;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;)V

    .line 263
    .line 264
    .line 265
    return-void

    .line 266
    :cond_7
    sget-object v9, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 267
    .line 268
    if-eqz v9, :cond_c

    .line 269
    .line 270
    if-eqz p3, :cond_8

    .line 271
    .line 272
    invoke-virtual {p3, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 273
    .line 274
    .line 275
    :cond_8
    sget v4, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 276
    .line 277
    const/4 v5, -0x1

    .line 278
    if-ne p5, v4, :cond_9

    .line 279
    .line 280
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    sget v9, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    .line 285
    .line 286
    invoke-virtual {v4, v9, p2, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    check-cast v4, Landroid/widget/LinearLayout;

    .line 291
    .line 292
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    .line 293
    .line 294
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    iget v2, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 303
    .line 304
    sget v9, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 305
    .line 306
    mul-int/2addr v2, v9

    .line 307
    div-int/lit8 v2, v2, 0x64

    .line 308
    .line 309
    invoke-direct {v6, v5, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v4, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 313
    .line 314
    .line 315
    goto :goto_2

    .line 316
    :cond_9
    sget v4, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 317
    .line 318
    if-ne p5, v4, :cond_a

    .line 319
    .line 320
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    sget v4, Lcom/personal/sdk/R$layout;->ad_layout_admob_medium_native:I

    .line 325
    .line 326
    invoke-virtual {v2, v4, p2, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    check-cast v2, Landroid/widget/LinearLayout;

    .line 331
    .line 332
    :goto_1
    move-object v4, v2

    .line 333
    goto :goto_2

    .line 334
    :cond_a
    sget v4, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 335
    .line 336
    if-ne p5, v4, :cond_b

    .line 337
    .line 338
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    sget v4, Lcom/personal/sdk/R$layout;->ad_layout_admob_small_native:I

    .line 343
    .line 344
    invoke-virtual {v2, v4, p2, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    check-cast v2, Landroid/widget/LinearLayout;

    .line 349
    .line 350
    goto :goto_1

    .line 351
    :cond_b
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    sget v9, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    .line 356
    .line 357
    invoke-virtual {v4, v9, p2, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 358
    .line 359
    .line 360
    move-result-object v4

    .line 361
    check-cast v4, Landroid/widget/LinearLayout;

    .line 362
    .line 363
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    .line 364
    .line 365
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    iget v2, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 374
    .line 375
    sget v9, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 376
    .line 377
    mul-int/2addr v2, v9

    .line 378
    div-int/lit8 v2, v2, 0x64

    .line 379
    .line 380
    invoke-direct {v6, v5, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v4, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 384
    .line 385
    .line 386
    :goto_2
    sget v2, Lcom/personal/sdk/R$id;->adview_card:I

    .line 387
    .line 388
    invoke-virtual {v4, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    check-cast v2, Landroidx/cardview/widget/CardView;

    .line 393
    .line 394
    new-instance v5, Ljava/lang/StringBuilder;

    .line 395
    .line 396
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    sget-object v6, Lcom/personal/sdk/AdConstValue;->app_nativeBGColor:Ljava/lang/String;

    .line 400
    .line 401
    const-string v7, "FFFFFF"

    .line 402
    .line 403
    invoke-static {v6, v7}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v6

    .line 407
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 415
    .line 416
    .line 417
    move-result v5

    .line 418
    invoke-virtual {v2, v5}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 419
    .line 420
    .line 421
    sget-object v2, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 422
    .line 423
    sget v5, Lcom/personal/sdk/R$id;->adview:I

    .line 424
    .line 425
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 426
    .line 427
    .line 428
    move-result-object v5

    .line 429
    check-cast v5, Lcom/google/android/gms/ads/nativead/NativeAdView;

    .line 430
    .line 431
    invoke-direct {p0, v2, v5, p4, p5}, Lcom/personal/sdk/FlowManage;->populateNativeAdView(Lcom/google/android/gms/ads/nativead/NativeAd;Lcom/google/android/gms/ads/nativead/NativeAdView;ZI)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 435
    .line 436
    .line 437
    invoke-virtual {p2, v4}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 438
    .line 439
    .line 440
    const-string v0, "showing"

    .line 441
    .line 442
    sput-object v0, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 443
    .line 444
    const/4 v0, 0x0

    .line 445
    sput-object v0, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 446
    .line 447
    return-void

    .line 448
    :cond_c
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 449
    .line 450
    .line 451
    return-void

    .line 452
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 453
    .line 454
    .line 455
    return-void
.end method

.method private showFBNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Rectangle_Status:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBRectangleBigAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception v0

    .line 20
    move-object p1, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Rectangle_Status:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v1, 0x2

    .line 33
    if-ne v0, v1, :cond_2

    .line 34
    .line 35
    sget-boolean v0, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBBigNativeFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBRectangleBigAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBBigNativeFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private showFBNativeMediumAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Rectangle_Status:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBRectangleMediumAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception v0

    .line 20
    move-object p1, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Rectangle_Status:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v1, 0x2

    .line 33
    if-ne v0, v1, :cond_2

    .line 34
    .line 35
    sget-boolean v0, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBMediumNativeFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBRectangleMediumAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBMediumNativeFlow(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private showFBRectangleBigAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 11

    .line 1
    const-string v0, "loading"

    .line 2
    .line 3
    const-string v1, "#"

    .line 4
    .line 5
    :try_start_0
    sget-object v2, Lcom/personal/sdk/FlowManage;->isFbBigRectangleLoading:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v5, 0x1

    .line 12
    const/16 v6, 0x8

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    if-nez v2, :cond_6

    .line 16
    .line 17
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isNativeAdsTimerCountDown()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception v0

    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :cond_0
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Facebook_On_Off:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {v2, v7}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-ne v2, v5, :cond_5

    .line 41
    .line 42
    sget-object v2, Lcom/personal/sdk/FlowManage;->isFbBigRectangleLoading:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_5

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    sget v8, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_big_native:I

    .line 55
    .line 56
    invoke-virtual {v2, v8, p2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Landroid/widget/FrameLayout;

    .line 61
    .line 62
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    invoke-virtual {v9}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    iget v9, v9, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 73
    .line 74
    sget v10, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 75
    .line 76
    mul-int/2addr v9, v10

    .line 77
    div-int/lit8 v9, v9, 0x64

    .line 78
    .line 79
    const/4 v10, -0x1

    .line 80
    invoke-direct {v8, v10, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 84
    .line 85
    .line 86
    sget v8, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 87
    .line 88
    invoke-virtual {v2, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 93
    .line 94
    if-eqz v8, :cond_3

    .line 95
    .line 96
    sget v8, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 97
    .line 98
    invoke-virtual {v2, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 103
    .line 104
    if-eqz v8, :cond_3

    .line 105
    .line 106
    sget-object v8, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {v8, v7}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-ne v8, v5, :cond_1

    .line 117
    .line 118
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 119
    .line 120
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 125
    .line 126
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 127
    .line 128
    .line 129
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 130
    .line 131
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 136
    .line 137
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_1
    if-eqz p4, :cond_2

    .line 142
    .line 143
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 144
    .line 145
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 150
    .line 151
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 152
    .line 153
    .line 154
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 155
    .line 156
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 161
    .line 162
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_2
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 167
    .line 168
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 173
    .line 174
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 175
    .line 176
    .line 177
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 178
    .line 179
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 184
    .line 185
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 186
    .line 187
    .line 188
    :cond_3
    :goto_0
    if-eqz p3, :cond_4

    .line 189
    .line 190
    invoke-virtual {p3, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 191
    .line 192
    .line 193
    :cond_4
    sget v5, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 194
    .line 195
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    check-cast v5, Landroidx/cardview/widget/CardView;

    .line 200
    .line 201
    new-instance v6, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    sget-object v1, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 207
    .line 208
    const-string v7, "000000"

    .line 209
    .line 210
    invoke-static {v1, v7}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    invoke-virtual {v5, v1}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p2, v2}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 232
    .line 233
    .line 234
    new-instance v7, Lcom/facebook/ads/AdView;

    .line 235
    .line 236
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_Rectangle:Ljava/lang/String;

    .line 237
    .line 238
    const-string v2, ""

    .line 239
    .line 240
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    sget-object v2, Lcom/facebook/ads/AdSize;->RECTANGLE_HEIGHT_250:Lcom/facebook/ads/AdSize;

    .line 245
    .line 246
    invoke-direct {v7, p1, v1, v2}, Lcom/facebook/ads/AdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V

    .line 247
    .line 248
    .line 249
    sput-object v0, Lcom/personal/sdk/FlowManage;->isFbBigRectangleLoading:Ljava/lang/String;

    .line 250
    .line 251
    new-instance v0, Lcom/personal/sdk/w;

    .line 252
    .line 253
    move-object v1, p0

    .line 254
    move-object v2, p1

    .line 255
    move-object v3, p2

    .line 256
    move-object v4, p3

    .line 257
    move v5, p4

    .line 258
    move/from16 v6, p5

    .line 259
    .line 260
    invoke-direct/range {v0 .. v7}, Lcom/personal/sdk/w;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZILcom/facebook/ads/AdView;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v7}, Lcom/facebook/ads/AdView;->buildLoadAdConfig()Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-interface {v1, v0}, Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/AdListener;)Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-interface {v0}, Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;->build()Lcom/facebook/ads/AdView$AdViewLoadConfig;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-virtual {v7, v0}, Lcom/facebook/ads/AdView;->loadAd(Lcom/facebook/ads/AdView$AdViewLoadConfig;)V

    .line 276
    .line 277
    .line 278
    :cond_5
    return-void

    .line 279
    :cond_6
    sput-boolean v5, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 280
    .line 281
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 282
    .line 283
    const/4 v1, 0x0

    .line 284
    const-string v2, "showing"

    .line 285
    .line 286
    if-eqz v0, :cond_8

    .line 287
    .line 288
    if-eqz p3, :cond_7

    .line 289
    .line 290
    :try_start_1
    invoke-virtual {p3, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 291
    .line 292
    .line 293
    :cond_7
    invoke-virtual {p2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 294
    .line 295
    .line 296
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbBigRectangleLoading:Ljava/lang/String;

    .line 297
    .line 298
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 299
    .line 300
    .line 301
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;

    .line 302
    .line 303
    invoke-virtual {p2, v0}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 304
    .line 305
    .line 306
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBigRectangleFb:Lcom/facebook/ads/AdView;

    .line 307
    .line 308
    return-void

    .line 309
    :cond_8
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 310
    .line 311
    if-eqz v0, :cond_a

    .line 312
    .line 313
    if-eqz p3, :cond_9

    .line 314
    .line 315
    invoke-virtual {p3, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 316
    .line 317
    .line 318
    :cond_9
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 319
    .line 320
    .line 321
    sput-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 322
    .line 323
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 324
    .line 325
    invoke-virtual {p2, v0}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 326
    .line 327
    .line 328
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadBigRectangle:Lcom/google/android/gms/ads/AdView;

    .line 329
    .line 330
    return-void

    .line 331
    :cond_a
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbBigRectangleLoading:Ljava/lang/String;

    .line 332
    .line 333
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 334
    .line 335
    .line 336
    return-void

    .line 337
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 338
    .line 339
    .line 340
    return-void
.end method

.method private showFBRectangleMediumAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 9

    .line 1
    const-string v0, "loading"

    .line 2
    .line 3
    const-string v1, "#"

    .line 4
    .line 5
    :try_start_0
    sget-object v2, Lcom/personal/sdk/FlowManage;->isFbMidRectangleLoading:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v5, 0x1

    .line 12
    const/16 v6, 0x8

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    if-nez v2, :cond_6

    .line 16
    .line 17
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isNativeAdsTimerCountDown()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception v0

    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :cond_0
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Facebook_On_Off:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {v2, v7}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-ne v2, v5, :cond_5

    .line 41
    .line 42
    sget-object v2, Lcom/personal/sdk/FlowManage;->isFbMidRectangleLoading:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_5

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    sget v8, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_medium_native:I

    .line 55
    .line 56
    invoke-virtual {v2, v8, p2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Landroid/widget/FrameLayout;

    .line 61
    .line 62
    sget v8, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 63
    .line 64
    invoke-virtual {v2, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 69
    .line 70
    if-eqz v8, :cond_3

    .line 71
    .line 72
    sget v8, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 73
    .line 74
    invoke-virtual {v2, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 79
    .line 80
    if-eqz v8, :cond_3

    .line 81
    .line 82
    sget-object v8, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v8, v7}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    if-ne v8, v5, :cond_1

    .line 93
    .line 94
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 95
    .line 96
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 101
    .line 102
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 103
    .line 104
    .line 105
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 106
    .line 107
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 112
    .line 113
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    if-eqz p4, :cond_2

    .line 118
    .line 119
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 120
    .line 121
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 126
    .line 127
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 131
    .line 132
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 137
    .line 138
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_2
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn:I

    .line 143
    .line 144
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 149
    .line 150
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 151
    .line 152
    .line 153
    sget v5, Lcom/personal/sdk/R$id;->rlEffectBtn1:I

    .line 154
    .line 155
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 160
    .line 161
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 162
    .line 163
    .line 164
    :cond_3
    :goto_0
    if-eqz p3, :cond_4

    .line 165
    .line 166
    invoke-virtual {p3, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 167
    .line 168
    .line 169
    :cond_4
    sget v5, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 170
    .line 171
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    check-cast v5, Landroidx/cardview/widget/CardView;

    .line 176
    .line 177
    new-instance v6, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    sget-object v1, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 183
    .line 184
    const-string v7, "000000"

    .line 185
    .line 186
    invoke-static {v1, v7}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    invoke-virtual {v5, v1}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p2, v2}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 208
    .line 209
    .line 210
    new-instance v7, Lcom/facebook/ads/AdView;

    .line 211
    .line 212
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_Rectangle:Ljava/lang/String;

    .line 213
    .line 214
    const-string v2, ""

    .line 215
    .line 216
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    sget-object v2, Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_90:Lcom/facebook/ads/AdSize;

    .line 221
    .line 222
    invoke-direct {v7, p1, v1, v2}, Lcom/facebook/ads/AdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V

    .line 223
    .line 224
    .line 225
    sput-object v0, Lcom/personal/sdk/FlowManage;->isFbMidRectangleLoading:Ljava/lang/String;

    .line 226
    .line 227
    new-instance v0, Lcom/personal/sdk/q;

    .line 228
    .line 229
    move-object v1, p0

    .line 230
    move-object v2, p1

    .line 231
    move-object v3, p2

    .line 232
    move-object v4, p3

    .line 233
    move v5, p4

    .line 234
    move v6, p5

    .line 235
    invoke-direct/range {v0 .. v7}, Lcom/personal/sdk/q;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZILcom/facebook/ads/AdView;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v7}, Lcom/facebook/ads/AdView;->buildLoadAdConfig()Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-interface {v1, v0}, Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/AdListener;)Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-interface {v0}, Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;->build()Lcom/facebook/ads/AdView$AdViewLoadConfig;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v7, v0}, Lcom/facebook/ads/AdView;->loadAd(Lcom/facebook/ads/AdView$AdViewLoadConfig;)V

    .line 251
    .line 252
    .line 253
    :cond_5
    return-void

    .line 254
    :cond_6
    sput-boolean v5, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 255
    .line 256
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 257
    .line 258
    const/4 v1, 0x0

    .line 259
    const-string v2, "showing"

    .line 260
    .line 261
    if-eqz v0, :cond_8

    .line 262
    .line 263
    if-eqz p3, :cond_7

    .line 264
    .line 265
    :try_start_1
    invoke-virtual {p3, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 266
    .line 267
    .line 268
    :cond_7
    invoke-virtual {p2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 269
    .line 270
    .line 271
    sput-object v2, Lcom/personal/sdk/FlowManage;->isFbMidRectangleLoading:Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 274
    .line 275
    .line 276
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 277
    .line 278
    invoke-virtual {p2, v0}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 279
    .line 280
    .line 281
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangleFb:Lcom/facebook/ads/AdView;

    .line 282
    .line 283
    return-void

    .line 284
    :cond_8
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 285
    .line 286
    if-eqz v0, :cond_a

    .line 287
    .line 288
    if-eqz p3, :cond_9

    .line 289
    .line 290
    invoke-virtual {p3, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 291
    .line 292
    .line 293
    :cond_9
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 294
    .line 295
    .line 296
    sput-object v2, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 297
    .line 298
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 299
    .line 300
    invoke-virtual {p2, v0}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 301
    .line 302
    .line 303
    sput-object v1, Lcom/personal/sdk/FlowManage;->preloadMidRectangle:Lcom/google/android/gms/ads/AdView;

    .line 304
    .line 305
    return-void

    .line 306
    :cond_a
    invoke-static/range {p1 .. p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 311
    .line 312
    .line 313
    return-void
.end method

.method private showFbBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    .locals 6

    .line 1
    const-string v0, "loading"

    .line 2
    .line 3
    const-string v1, "#"

    .line 4
    .line 5
    :try_start_0
    sget-object v2, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v2, :cond_3

    .line 14
    .line 15
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    const-string v1, "showing"

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    :try_start_1
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    sput-object v1, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 30
    .line 31
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    sput-object v3, Lcom/personal/sdk/FlowManage;->preloadBannerFb:Lcom/facebook/ads/AdView;

    .line 35
    .line 36
    return-void

    .line 37
    :catch_0
    move-exception p1

    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :cond_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    sput-object v1, Lcom/personal/sdk/FlowManage;->isBannerLoading:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 50
    .line 51
    .line 52
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 53
    .line 54
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    sput-object v3, Lcom/personal/sdk/FlowManage;->preloadBanner:Lcom/google/android/gms/ads/AdView;

    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    sget-object v0, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 65
    .line 66
    .line 67
    sput-object v1, Lcom/personal/sdk/FlowManage;->isRectangleLoading:Ljava/lang/String;

    .line 68
    .line 69
    sget-object p1, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 72
    .line 73
    .line 74
    sput-object v3, Lcom/personal/sdk/FlowManage;->preloadSmallRectangle:Lcom/google/android/gms/ads/AdView;

    .line 75
    .line 76
    return-void

    .line 77
    :cond_2
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 78
    .line 79
    invoke-static {p1, p2, v3, v4, v0}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_3
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Facebook_On_Off:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {v2, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    const/4 v5, 0x1

    .line 94
    if-ne v2, v5, :cond_4

    .line 95
    .line 96
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    sget v3, Lcom/personal/sdk/R$layout;->ad_layout_shimmer_banner:I

    .line 101
    .line 102
    invoke-virtual {v2, v3, p2, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    check-cast v2, Landroid/widget/FrameLayout;

    .line 107
    .line 108
    sget v3, Lcom/personal/sdk/R$id;->ll_space_card:I

    .line 109
    .line 110
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    check-cast v3, Landroidx/cardview/widget/CardView;

    .line 115
    .line 116
    new-instance v4, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sget-object v1, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 122
    .line 123
    const-string v5, "000000"

    .line 124
    .line 125
    invoke-static {v1, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    invoke-virtual {v3, v1}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p2, v2}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 147
    .line 148
    .line 149
    new-instance v1, Lcom/facebook/ads/AdView;

    .line 150
    .line 151
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Facebook_Banner:Ljava/lang/String;

    .line 152
    .line 153
    const-string v3, ""

    .line 154
    .line 155
    invoke-static {v2, v3}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    sget-object v3, Lcom/facebook/ads/AdSize;->BANNER_HEIGHT_50:Lcom/facebook/ads/AdSize;

    .line 160
    .line 161
    invoke-direct {v1, p1, v2, v3}, Lcom/facebook/ads/AdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V

    .line 162
    .line 163
    .line 164
    sput-object v0, Lcom/personal/sdk/FlowManage;->isFbBannerLoading:Ljava/lang/String;

    .line 165
    .line 166
    new-instance v0, Lcom/personal/sdk/p;

    .line 167
    .line 168
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/personal/sdk/p;-><init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Lcom/facebook/ads/AdView;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v1}, Lcom/facebook/ads/AdView;->buildLoadAdConfig()Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-interface {p1, v0}, Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/AdListener;)Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-interface {p1}, Lcom/facebook/ads/AdView$AdViewLoadConfigBuilder;->build()Lcom/facebook/ads/AdView$AdViewLoadConfig;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {v1, p1}, Lcom/facebook/ads/AdView;->loadAd(Lcom/facebook/ads/AdView$AdViewLoadConfig;)V

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :cond_4
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 188
    .line 189
    invoke-static {p1, p2, v3, v4, v0}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 194
    .line 195
    .line 196
    return-void
.end method

.method private static showFbRewardedVideoAd(Landroid/app/Activity;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/facebook/ads/RewardedVideoAd;

    .line 8
    .line 9
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_Reward_Video:Ljava/lang/String;

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, p0, v1}, Lcom/facebook/ads/RewardedVideoAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcom/personal/sdk/j1;

    .line 21
    .line 22
    invoke-direct {v1, p0, v0}, Lcom/personal/sdk/j1;-><init>(Landroid/app/Activity;Lcom/facebook/ads/RewardedVideoAd;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/facebook/ads/RewardedVideoAd;->buildLoadAdConfig()Lcom/facebook/ads/RewardedVideoAd$RewardedVideoAdLoadConfigBuilder;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-interface {p0, v1}, Lcom/facebook/ads/RewardedVideoAd$RewardedVideoAdLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/RewardedVideoAdListener;)Lcom/facebook/ads/RewardedVideoAd$RewardedVideoAdLoadConfigBuilder;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p0}, Lcom/facebook/ads/RewardedVideoAd$RewardedVideoAdLoadConfigBuilder;->build()Lcom/facebook/ads/RewardedVideoAd$RewardedVideoLoadAdConfig;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {v0, p0}, Lcom/facebook/ads/RewardedVideoAd;->loadAd(Lcom/facebook/ads/RewardedVideoAd$RewardedVideoLoadAdConfig;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception p0

    .line 42
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private static showFrontAdmobInterAd(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial:Ljava/lang/String;

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lcom/personal/sdk/o1;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/personal/sdk/o1;-><init>(Landroid/app/Activity;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, v1, v0, v2}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static showFrontAdmobInterAd1(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial1:Ljava/lang/String;

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lcom/personal/sdk/d;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/personal/sdk/d;-><init>(Landroid/app/Activity;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, v1, v0, v2}, Lcom/google/android/gms/ads/interstitial/InterstitialAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/interstitial/InterstitialAdLoadCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static showFrontClickFlows(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Forward_Inter_Status:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isLoadAndShowAdmobInterAdsFrontFlow(Landroid/app/Activity;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Forward_Inter_Status:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x2

    .line 30
    if-ne v0, v1, :cond_1

    .line 31
    .line 32
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFrontFBInterAd(Landroid/app/Activity;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catch_0
    move-exception p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method private static showFrontFBInterAd(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Facebook_On_Off:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lcom/facebook/ads/InterstitialAd;

    .line 19
    .line 20
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_Interstitial:Ljava/lang/String;

    .line 21
    .line 22
    const-string v2, ""

    .line 23
    .line 24
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {v0, p0, v1}, Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/personal/sdk/k1;

    .line 32
    .line 33
    invoke-direct {v1, p0, v0}, Lcom/personal/sdk/k1;-><init>(Landroid/app/Activity;Lcom/facebook/ads/InterstitialAd;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/facebook/ads/InterstitialAd;->buildLoadAdConfig()Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {p0, v1}, Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/InterstitialAdListener;)Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-interface {p0}, Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;->build()Lcom/facebook/ads/InterstitialAd$InterstitialLoadAdConfig;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v0, p0}, Lcom/facebook/ads/InterstitialAd;->loadAd(Lcom/facebook/ads/InterstitialAd$InterstitialLoadAdConfig;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isDismissInterstitialAdDialog(Landroid/app/Activity;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/personal/sdk/FlowManage;->isFrontAdsTimerStart()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :catch_0
    move-exception p0

    .line 63
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public static showInternetDialog(Landroid/app/Activity;)V
    .locals 7

    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/app/Dialog;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    sget v3, Lcom/personal/sdk/R$layout;->ad_no_internet_retry_layout:I

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-virtual {v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    sget v3, Lcom/personal/sdk/R$id;->retry_buttton:I

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Landroid/widget/Button;

    .line 37
    .line 38
    sget v4, Lcom/personal/sdk/R$id;->iv_close:I

    .line 39
    .line 40
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Landroid/widget/ImageView;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const/4 v5, -0x1

    .line 51
    const/4 v6, -0x2

    .line 52
    invoke-virtual {v4, v5, v6}, Landroid/view/Window;->setLayout(II)V

    .line 53
    .line 54
    .line 55
    new-instance v5, Landroid/graphics/drawable/ColorDrawable;

    .line 56
    .line 57
    invoke-direct {v5, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v5}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 61
    .line 62
    .line 63
    new-instance v1, Lcom/personal/sdk/e;

    .line 64
    .line 65
    invoke-direct {v1, p0, v0}, Lcom/personal/sdk/e;-><init>(Landroid/app/Activity;Landroid/app/Dialog;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    .line 70
    .line 71
    new-instance v1, Lcom/personal/sdk/h;

    .line 72
    .line 73
    invoke-direct {v1, v0}, Lcom/personal/sdk/h;-><init>(Landroid/app/Dialog;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_0

    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-nez p0, :cond_0

    .line 90
    .line 91
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    .line 94
    :cond_0
    return-void

    .line 95
    :catch_0
    move-exception p0

    .line 96
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public static showInterstitialBackView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V
    .locals 6

    .line 1
    :try_start_0
    sput-object p1, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object p1, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_c

    .line 25
    .line 26
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Back_Inter_Status:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_1
    sget-object p1, Lcom/personal/sdk/AdConstValue;->BackClick:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_b

    .line 51
    .line 52
    sget-object p1, Lcom/personal/sdk/AdConstValue;->BackTimer:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    const/4 v1, 0x1

    .line 63
    if-eqz p1, :cond_7

    .line 64
    .line 65
    sget-boolean p1, Lcom/personal/sdk/FlowManage;->isBackClickCountDone:Z

    .line 66
    .line 67
    if-nez p1, :cond_3

    .line 68
    .line 69
    sget p1, Lcom/personal/sdk/FlowManage;->back_inter_in_counter:I

    .line 70
    .line 71
    sget-object v2, Lcom/personal/sdk/AdConstValue;->BackClick:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    rem-int/2addr p1, v2

    .line 82
    if-nez p1, :cond_2

    .line 83
    .line 84
    sput-boolean v1, Lcom/personal/sdk/FlowManage;->isBackClickCountDone:Z

    .line 85
    .line 86
    :cond_2
    sget p1, Lcom/personal/sdk/FlowManage;->back_inter_in_counter:I

    .line 87
    .line 88
    add-int/2addr p1, v1

    .line 89
    sput p1, Lcom/personal/sdk/FlowManage;->back_inter_in_counter:I

    .line 90
    .line 91
    :cond_3
    sget-boolean p1, Lcom/personal/sdk/FlowManage;->isBackClickCountDone:Z

    .line 92
    .line 93
    if-eqz p1, :cond_4

    .line 94
    .line 95
    sget-wide v2, Lcom/personal/sdk/FlowManage;->BackTotalCount:J

    .line 96
    .line 97
    const-wide/16 v4, 0x0

    .line 98
    .line 99
    cmp-long p1, v2, v4

    .line 100
    .line 101
    if-nez p1, :cond_4

    .line 102
    .line 103
    sput-boolean v0, Lcom/personal/sdk/FlowManage;->isBackClickCountDone:Z

    .line 104
    .line 105
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showBackClickFlows(Landroid/app/Activity;)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_4
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAdBackClick:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_6

    .line 120
    .line 121
    sget p1, Lcom/personal/sdk/FlowManage;->back_custom_inter_in_counter:I

    .line 122
    .line 123
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_CustomAdBackClick:Ljava/lang/String;

    .line 124
    .line 125
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    rem-int/2addr p1, v0

    .line 134
    if-nez p1, :cond_5

    .line 135
    .line 136
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_5
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 141
    .line 142
    .line 143
    :goto_0
    sget p0, Lcom/personal/sdk/FlowManage;->back_custom_inter_in_counter:I

    .line 144
    .line 145
    add-int/2addr p0, v1

    .line 146
    sput p0, Lcom/personal/sdk/FlowManage;->back_custom_inter_in_counter:I

    .line 147
    .line 148
    return-void

    .line 149
    :cond_6
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_7
    sget p1, Lcom/personal/sdk/FlowManage;->back_inter_in_counter:I

    .line 154
    .line 155
    sget-object v2, Lcom/personal/sdk/AdConstValue;->BackClick:Ljava/lang/String;

    .line 156
    .line 157
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    rem-int/2addr p1, v2

    .line 166
    if-nez p1, :cond_8

    .line 167
    .line 168
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showBackClickFlows(Landroid/app/Activity;)V

    .line 169
    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_8
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAdBackClick:Ljava/lang/String;

    .line 173
    .line 174
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-eqz p1, :cond_a

    .line 183
    .line 184
    sget p1, Lcom/personal/sdk/FlowManage;->back_custom_inter_in_counter:I

    .line 185
    .line 186
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_CustomAdBackClick:Ljava/lang/String;

    .line 187
    .line 188
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    rem-int/2addr p1, v0

    .line 197
    if-nez p1, :cond_9

    .line 198
    .line 199
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V

    .line 200
    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_9
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 204
    .line 205
    .line 206
    :goto_1
    sget p0, Lcom/personal/sdk/FlowManage;->back_custom_inter_in_counter:I

    .line 207
    .line 208
    add-int/2addr p0, v1

    .line 209
    sput p0, Lcom/personal/sdk/FlowManage;->back_custom_inter_in_counter:I

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_a
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 213
    .line 214
    .line 215
    :goto_2
    sget p0, Lcom/personal/sdk/FlowManage;->back_inter_in_counter:I

    .line 216
    .line 217
    add-int/2addr p0, v1

    .line 218
    sput p0, Lcom/personal/sdk/FlowManage;->back_inter_in_counter:I

    .line 219
    .line 220
    return-void

    .line 221
    :cond_b
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showBackClickFlows(Landroid/app/Activity;)V

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :cond_c
    :goto_3
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :catch_0
    move-exception p0

    .line 230
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 231
    .line 232
    .line 233
    return-void
.end method

.method public static showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V
    .locals 6

    .line 1
    :try_start_0
    sput-object p1, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object p1, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_c

    .line 25
    .line 26
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Forward_Inter_Status:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_1
    sget-object p1, Lcom/personal/sdk/AdConstValue;->ForwardClick:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_b

    .line 51
    .line 52
    sget-object p1, Lcom/personal/sdk/AdConstValue;->ForwardTimer:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    const/4 v1, 0x1

    .line 63
    if-eqz p1, :cond_7

    .line 64
    .line 65
    sget-boolean p1, Lcom/personal/sdk/FlowManage;->isFontClickCountDone:Z

    .line 66
    .line 67
    if-nez p1, :cond_3

    .line 68
    .line 69
    sget p1, Lcom/personal/sdk/FlowManage;->front_inter_in_counter:I

    .line 70
    .line 71
    sget-object v2, Lcom/personal/sdk/AdConstValue;->ForwardClick:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    rem-int/2addr p1, v2

    .line 82
    if-nez p1, :cond_2

    .line 83
    .line 84
    sput-boolean v1, Lcom/personal/sdk/FlowManage;->isFontClickCountDone:Z

    .line 85
    .line 86
    :cond_2
    sget p1, Lcom/personal/sdk/FlowManage;->front_inter_in_counter:I

    .line 87
    .line 88
    add-int/2addr p1, v1

    .line 89
    sput p1, Lcom/personal/sdk/FlowManage;->front_inter_in_counter:I

    .line 90
    .line 91
    :cond_3
    sget-boolean p1, Lcom/personal/sdk/FlowManage;->isFontClickCountDone:Z

    .line 92
    .line 93
    if-eqz p1, :cond_4

    .line 94
    .line 95
    sget-wide v2, Lcom/personal/sdk/FlowManage;->FrontTotalCount:J

    .line 96
    .line 97
    const-wide/16 v4, 0x0

    .line 98
    .line 99
    cmp-long p1, v2, v4

    .line 100
    .line 101
    if-nez p1, :cond_4

    .line 102
    .line 103
    sput-boolean v0, Lcom/personal/sdk/FlowManage;->isFontClickCountDone:Z

    .line 104
    .line 105
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFrontClickFlows(Landroid/app/Activity;)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_4
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAdFrontClick:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_6

    .line 120
    .line 121
    sget p1, Lcom/personal/sdk/FlowManage;->front_custom_inter_in_counter:I

    .line 122
    .line 123
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_CustomAdFrontClick:Ljava/lang/String;

    .line 124
    .line 125
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    rem-int/2addr p1, v0

    .line 134
    if-nez p1, :cond_5

    .line 135
    .line 136
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_5
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 141
    .line 142
    .line 143
    :goto_0
    sget p0, Lcom/personal/sdk/FlowManage;->front_custom_inter_in_counter:I

    .line 144
    .line 145
    add-int/2addr p0, v1

    .line 146
    sput p0, Lcom/personal/sdk/FlowManage;->front_custom_inter_in_counter:I

    .line 147
    .line 148
    return-void

    .line 149
    :cond_6
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_7
    sget p1, Lcom/personal/sdk/FlowManage;->front_inter_in_counter:I

    .line 154
    .line 155
    sget-object v2, Lcom/personal/sdk/AdConstValue;->ForwardClick:Ljava/lang/String;

    .line 156
    .line 157
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    rem-int/2addr p1, v2

    .line 166
    if-nez p1, :cond_8

    .line 167
    .line 168
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFrontClickFlows(Landroid/app/Activity;)V

    .line 169
    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_8
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAdFrontClick:Ljava/lang/String;

    .line 173
    .line 174
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-eqz p1, :cond_a

    .line 183
    .line 184
    sget p1, Lcom/personal/sdk/FlowManage;->front_custom_inter_in_counter:I

    .line 185
    .line 186
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_CustomAdFrontClick:Ljava/lang/String;

    .line 187
    .line 188
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    rem-int/2addr p1, v0

    .line 197
    if-nez p1, :cond_9

    .line 198
    .line 199
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V

    .line 200
    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_9
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 204
    .line 205
    .line 206
    :goto_1
    sget p0, Lcom/personal/sdk/FlowManage;->front_custom_inter_in_counter:I

    .line 207
    .line 208
    add-int/2addr p0, v1

    .line 209
    sput p0, Lcom/personal/sdk/FlowManage;->front_custom_inter_in_counter:I

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_a
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V

    .line 213
    .line 214
    .line 215
    :goto_2
    sget p0, Lcom/personal/sdk/FlowManage;->front_inter_in_counter:I

    .line 216
    .line 217
    add-int/2addr p0, v1

    .line 218
    sput p0, Lcom/personal/sdk/FlowManage;->front_inter_in_counter:I

    .line 219
    .line 220
    return-void

    .line 221
    :cond_b
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFrontClickFlows(Landroid/app/Activity;)V

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :cond_c
    :goto_3
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :catch_0
    move-exception p0

    .line 230
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 231
    .line 232
    .line 233
    return-void
.end method

.method public static showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 9

    .line 1
    const-string v0, "FFFFFF"

    const-string v1, "000000"

    const-string v2, "#"

    :try_start_0
    sget-object v3, Lcom/personal/sdk/AdConstValue;->App_MyAppCustAdStatus:Ljava/lang/String;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/4 v5, 0x1

    const/16 v6, 0x8

    if-ne v3, v5, :cond_6

    sget-object v3, Lcom/personal/sdk/FlowManage;->myMoreAppsCustomNativeAdList:Ljava/util/ArrayList;

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_6

    if-eqz p2, :cond_0

    .line 2
    invoke-virtual {p2, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 3
    :cond_0
    sget p2, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    const/4 v3, -0x1

    if-ne p4, p2, :cond_1

    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p2

    sget p4, Lcom/personal/sdk/R$layout;->ad_more_app_big_native_layout:I

    invoke-virtual {p2, p4, p1, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/LinearLayout;

    .line 5
    new-instance p4, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v7

    iget v7, v7, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v8, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr v7, v8

    div-int/lit8 v7, v7, 0x64

    invoke-direct {p4, v3, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p2, p4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_0

    .line 6
    :cond_1
    sget p2, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    if-ne p4, p2, :cond_2

    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p2

    sget p4, Lcom/personal/sdk/R$layout;->ad_more_app_med_native_layout:I

    invoke-virtual {p2, p4, p1, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/LinearLayout;

    goto :goto_0

    .line 8
    :cond_2
    sget p2, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    if-ne p4, p2, :cond_3

    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p2

    sget p4, Lcom/personal/sdk/R$layout;->ad_more_app_small_native_layout:I

    invoke-virtual {p2, p4, p1, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/LinearLayout;

    .line 10
    sget p4, Lcom/personal/sdk/R$id;->btnInstall:I

    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    check-cast p4, Landroid/widget/LinearLayout;

    invoke-virtual {p4, v4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    .line 11
    :cond_3
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p2

    sget p4, Lcom/personal/sdk/R$layout;->ad_more_app_big_native_layout:I

    invoke-virtual {p2, p4, p1, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/LinearLayout;

    .line 12
    new-instance p4, Landroid/widget/FrameLayout$LayoutParams;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v7

    iget v7, v7, Landroid/util/DisplayMetrics;->heightPixels:I

    sget v8, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    mul-int/2addr v7, v8

    div-int/lit8 v7, v7, 0x64

    invoke-direct {p4, v3, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p2, p4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 13
    :goto_0
    sget-object p4, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    invoke-static {p4, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    if-ne p4, v5, :cond_4

    .line 14
    sget p3, Lcom/personal/sdk/R$id;->btnInstall1:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/LinearLayout;

    invoke-virtual {p3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 15
    sget p3, Lcom/personal/sdk/R$id;->btnInstall:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/LinearLayout;

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_4
    if-eqz p3, :cond_5

    .line 16
    sget p3, Lcom/personal/sdk/R$id;->btnInstall1:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/LinearLayout;

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 17
    sget p3, Lcom/personal/sdk/R$id;->btnInstall:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/LinearLayout;

    invoke-virtual {p3, v6}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    .line 18
    :cond_5
    sget p3, Lcom/personal/sdk/R$id;->btnInstall1:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/LinearLayout;

    invoke-virtual {p3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 19
    sget p3, Lcom/personal/sdk/R$id;->btnInstall:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/LinearLayout;

    invoke-virtual {p3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 20
    :goto_1
    sget p3, Lcom/personal/sdk/R$id;->ad_call_to_action:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/personal/sdk/AdConstValue;->app_nativeButtonColor:Ljava/lang/String;

    invoke-static {v3, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p3, p4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 21
    sget p3, Lcom/personal/sdk/R$id;->ad_call_to_action2:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/personal/sdk/AdConstValue;->app_nativeButtonColor:Ljava/lang/String;

    invoke-static {v3, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p3, p4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 22
    sget p3, Lcom/personal/sdk/R$id;->ad_call_to_action:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/personal/sdk/AdConstValue;->app_nativeButtonTextColor:Ljava/lang/String;

    invoke-static {v3, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 23
    sget p3, Lcom/personal/sdk/R$id;->ad_call_to_action2:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/personal/sdk/AdConstValue;->app_nativeButtonTextColor:Ljava/lang/String;

    invoke-static {v3, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 24
    sget p3, Lcom/personal/sdk/R$id;->adText:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/personal/sdk/AdConstValue;->app_nativeButtonColor:Ljava/lang/String;

    invoke-static {v3, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p3, p4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 25
    sget p3, Lcom/personal/sdk/R$id;->adText:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/personal/sdk/AdConstValue;->app_nativeButtonTextColor:Ljava/lang/String;

    invoke-static {v3, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 26
    sget p3, Lcom/personal/sdk/R$id;->adTitle:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/personal/sdk/AdConstValue;->app_nativeTitleColor:Ljava/lang/String;

    invoke-static {v3, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 27
    sget p3, Lcom/personal/sdk/R$id;->adview_card:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroidx/cardview/widget/CardView;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/personal/sdk/AdConstValue;->app_nativeBGColor:Ljava/lang/String;

    invoke-static {v3, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p3, p4}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 28
    sget p3, Lcom/personal/sdk/R$id;->adDic:I

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_nativeDisColor:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p4

    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 29
    new-instance p3, Ljava/util/Random;

    invoke-direct {p3}, Ljava/util/Random;-><init>()V

    .line 30
    sget-object p4, Lcom/personal/sdk/FlowManage;->myMoreAppsCustomNativeAdList:Ljava/util/ArrayList;

    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    move-result p4

    invoke-virtual {p3, p4}, Ljava/util/Random;->nextInt(I)I

    move-result p3

    .line 31
    sget-object p4, Lcom/personal/sdk/FlowManage;->myMoreAppsCustomNativeAdList:Ljava/util/ArrayList;

    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/personal/sdk/MoreApps/RedirectAppsModel;

    .line 32
    sget p4, Lcom/personal/sdk/R$id;->ad_call_to_action:I

    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    check-cast p4, Landroid/widget/TextView;

    invoke-virtual {p3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_custAd_buttonText()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    sget p4, Lcom/personal/sdk/R$id;->ad_call_to_action2:I

    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    check-cast p4, Landroid/widget/TextView;

    invoke-virtual {p3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_custAd_buttonText()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    invoke-static {p0}, Lcom/bumptech/glide/c;->d(Landroid/app/Activity;)Lcom/bumptech/glide/p;

    move-result-object p4

    invoke-virtual {p3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_appLogo()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    move-result-object p4

    sget v0, Lcom/personal/sdk/R$id;->adAppLogo:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    invoke-virtual {p4, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p4

    invoke-static {p4}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    move-result-object p4

    .line 36
    invoke-virtual {p3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_appBanner()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    move-result-object p4

    sget v0, Lcom/personal/sdk/R$id;->ad_media:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    invoke-virtual {p4, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 37
    sget p4, Lcom/personal/sdk/R$id;->adTitle:I

    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    check-cast p4, Landroid/widget/TextView;

    invoke-virtual {p3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_appName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 38
    sget p4, Lcom/personal/sdk/R$id;->adDic:I

    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    check-cast p4, Landroid/widget/TextView;

    invoke-virtual {p3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_appShortDesc()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    invoke-virtual {p3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->getMy_appRatting()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result p4

    .line 40
    sget v0, Lcom/personal/sdk/R$id;->rbAppsRating:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RatingBar;

    invoke-virtual {v0, p4}, Landroid/widget/RatingBar;->setRating(F)V

    .line 41
    sget p4, Lcom/personal/sdk/R$id;->adview_card:I

    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    check-cast p4, Landroidx/cardview/widget/CardView;

    new-instance v0, Lcom/personal/sdk/t0;

    invoke-direct {v0, p3, p0}, Lcom/personal/sdk/t0;-><init>(Lcom/personal/sdk/MoreApps/RedirectAppsModel;Landroid/app/Activity;)V

    invoke-virtual {p4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 43
    invoke-virtual {p1, p2}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    return-void

    .line 44
    :cond_6
    invoke-virtual {p1, v6}, Landroid/view/View;->setVisibility(I)V

    if-eqz p2, :cond_7

    .line 45
    invoke-virtual {p2, v4}, Landroid/widget/ImageView;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_7
    return-void

    :catch_0
    move-exception p0

    .line 46
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method public static showPrivacyPolicyLink(Landroid/content/Context;)V
    .locals 5

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "market://details?id="

    .line 4
    .line 5
    :try_start_0
    sget-object v2, Lcom/personal/sdk/AdConstValue;->PrivacyPolicy_URL:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    sget-object v2, Lcom/personal/sdk/AdConstValue;->PrivacyPolicy_URL:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "http"

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    sget-object v1, Lcom/personal/sdk/AdConstValue;->PrivacyPolicy_URL:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    new-instance v2, Landroid/content/Intent;

    .line 42
    .line 43
    const-string v3, "android.intent.action.VIEW"

    .line 44
    .line 45
    new-instance v4, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sget-object v1, Lcom/personal/sdk/AdConstValue;->PrivacyPolicy_URL:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-direct {v2, v3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    const-string v0, "Privacy policy not frond..!!"

    .line 75
    .line 76
    const/4 v1, 0x0

    .line 77
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :catch_0
    move-exception p0

    .line 86
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method private static showRewardedVideoAd(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_Reward_Video:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lcom/personal/sdk/z0;

    .line 22
    .line 23
    invoke-direct {v2, p0}, Lcom/personal/sdk/z0;-><init>(Landroid/app/Activity;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0, v1, v0, v2}, Lcom/google/android/gms/ads/rewarded/RewardedAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/rewarded/RewardedAdLoadCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catch_0
    move-exception p0

    .line 31
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private static showRewardedVideoAd1(Landroid/app/Activity;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_Reward_Video1:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lcom/personal/sdk/h1;

    .line 22
    .line 23
    invoke-direct {v2, p0}, Lcom/personal/sdk/h1;-><init>(Landroid/app/Activity;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0, v1, v0, v2}, Lcom/google/android/gms/ads/rewarded/RewardedAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/rewarded/RewardedAdLoadCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catch_0
    move-exception p0

    .line 31
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static showRewardedVideoView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V
    .locals 2

    .line 1
    :try_start_0
    sput-object p1, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    const-string p1, "Please check your connection status and try again..."

    .line 11
    .line 12
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    sget-object p1, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_5

    .line 31
    .line 32
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Reward_Video_Status:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Reward_Video_Status:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    const/4 v1, 0x1

    .line 56
    if-ne p1, v1, :cond_2

    .line 57
    .line 58
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showAdmobRewardVideoAd(Landroid/app/Activity;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Reward_Video_Status:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    const/4 v1, 0x2

    .line 73
    if-ne p1, v1, :cond_3

    .line 74
    .line 75
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showFbRewardedVideoAd(Landroid/app/Activity;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Reward_Video_Status:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    const/4 v0, 0x3

    .line 90
    if-ne p1, v0, :cond_4

    .line 91
    .line 92
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showAdmobInterAd(Landroid/app/Activity;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_4
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->showCustomInterAd(Landroid/app/Activity;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_5
    :goto_0
    invoke-static {}, Lcom/personal/sdk/FlowManage;->MyCallBackMethod()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :catch_0
    move-exception p0

    .line 105
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 106
    .line 107
    .line 108
    return-void
.end method


# virtual methods
.method public SetAnimationViewData(Lorg/json/JSONArray;)V
    .locals 4

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    goto :goto_2

    .line 11
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 12
    :goto_1
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ge v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Lcom/personal/sdk/AnimationViewModel;

    .line 23
    .line 24
    invoke-direct {v2}, Lcom/personal/sdk/AnimationViewModel;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v3, "anima_id"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Lcom/personal/sdk/AnimationViewModel;->setAnima_id(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v3, "anima_logourl"

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v3}, Lcom/personal/sdk/AnimationViewModel;->setAnima_logourl(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v3, "anima_name"

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Lcom/personal/sdk/AnimationViewModel;->setAnima_name(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v3, "anima_url"

    .line 55
    .line 56
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v2, v1}, Lcom/personal/sdk/AnimationViewModel;->setAnima_url(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    sget-object v1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    add-int/lit8 v0, v0, 0x1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    return-void

    .line 72
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public SetCustomViewData(Lorg/json/JSONArray;)V
    .locals 4

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    goto :goto_2

    .line 11
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 12
    :goto_1
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ge v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 23
    .line 24
    invoke-direct {v2}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v3, "id"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-virtual {v2, v3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->setC_id(I)V

    .line 34
    .line 35
    .line 36
    const-string v3, "name"

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->setC_name(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v3, "url"

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->setC_url(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v3, "appopen_image"

    .line 55
    .line 56
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v2, v3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->setC_appopen_image(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v3, "interstitial_image"

    .line 64
    .line 65
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v2, v3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->set_C_interstitial_image(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v3, "small_native_image"

    .line 73
    .line 74
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v2, v3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->set_C_small_native_image(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v3, "native_image"

    .line 82
    .line 83
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v2, v3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->set_C_native_image(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const-string v3, "banner_native_image"

    .line 91
    .line 92
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v2, v3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->set_C_banner_image(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string v3, "app_logo"

    .line 100
    .line 101
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v2, v1}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->set_app_logo(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sget-object v1, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 109
    .line 110
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    .line 113
    add-int/lit8 v0, v0, 0x1

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_1
    return-void

    .line 117
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public SetMoreAppsCustomNativeData(Lorg/json/JSONArray;)V
    .locals 4

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myMoreAppsCustomNativeAdList:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    goto :goto_2

    .line 11
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 12
    :goto_1
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ge v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Lcom/personal/sdk/MoreApps/RedirectAppsModel;

    .line 23
    .line 24
    invoke-direct {v2}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v3, "my_custAd_appId"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appId(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v3, "my_custAd_appName"

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appName(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v3, "my_custAd_appPkg"

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appPkg(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v3, "my_custAd_appLogo"

    .line 55
    .line 56
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appLogo(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v3, "my_custAd_appBanner"

    .line 64
    .line 65
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appBanner(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v3, "my_custAd_appShortDesc"

    .line 73
    .line 74
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appShortDesc(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v3, "my_custAd_appRatting"

    .line 82
    .line 83
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appRatting(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const-string v3, "my_custAd_buttonText"

    .line 91
    .line 92
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v2, v1}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_custAd_buttonText(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    sget-object v1, Lcom/personal/sdk/FlowManage;->myMoreAppsCustomNativeAdList:Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    .line 103
    .line 104
    add-int/lit8 v0, v0, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    return-void

    .line 108
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public SetRedirectAppsData(Lorg/json/JSONArray;)V
    .locals 4

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/FlowManage;->myRedirectAppsList:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    goto :goto_2

    .line 11
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 12
    :goto_1
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ge v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Lcom/personal/sdk/MoreApps/RedirectAppsModel;

    .line 23
    .line 24
    invoke-direct {v2}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v3, "my_appId"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appId(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v3, "my_appName"

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appName(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v3, "my_appPkg"

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appPkg(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v3, "my_appLogo"

    .line 55
    .line 56
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appLogo(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v3, "my_appBanner"

    .line 64
    .line 65
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appBanner(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v3, "my_appShortDesc"

    .line 73
    .line 74
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v2, v3}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appShortDesc(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v3, "my_appRatting"

    .line 82
    .line 83
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v2, v1}, Lcom/personal/sdk/MoreApps/RedirectAppsModel;->setMy_appRatting(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sget-object v1, Lcom/personal/sdk/FlowManage;->myRedirectAppsList:Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    add-int/lit8 v0, v0, 0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    return-void

    .line 99
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public showBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    .locals 10

    .line 1
    :try_start_0
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_0

    .line 8
    .line 9
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_6

    .line 21
    .line 22
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_6

    .line 33
    .line 34
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Banner_OnCreate_Resume_Status:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v2, 0x1

    .line 45
    if-ne v0, v2, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-ne v0, v2, :cond_2

    .line 59
    .line 60
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showAdmobBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catch_0
    move-exception v0

    .line 65
    move-object p1, v0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    const/4 v3, 0x2

    .line 78
    if-ne v0, v3, :cond_3

    .line 79
    .line 80
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showFbBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_3
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    const/4 v3, 0x3

    .line 95
    if-ne v0, v3, :cond_4

    .line 96
    .line 97
    sget v9, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 98
    .line 99
    const/4 v7, 0x0

    .line 100
    const/4 v8, 0x0

    .line 101
    move-object v4, p0

    .line 102
    move-object v5, p1

    .line 103
    move-object v6, p2

    .line 104
    invoke-direct/range {v4 .. v9}, Lcom/personal/sdk/FlowManage;->showCustomViewNative(Landroid/app/Activity;Landroid/view/ViewGroup;Landroid/widget/ImageView;ZI)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_4
    move-object v5, p1

    .line 109
    move-object v6, p2

    .line 110
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    const/4 p2, 0x4

    .line 121
    if-ne p1, p2, :cond_5

    .line 122
    .line 123
    sget p1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 124
    .line 125
    const/4 p2, 0x0

    .line 126
    invoke-static {v5, v6, p2, v2, p1}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_5
    if-eqz v6, :cond_6

    .line 131
    .line 132
    const/16 p1, 0x8

    .line 133
    .line 134
    invoke-virtual {v6, p1}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 135
    .line 136
    .line 137
    :cond_6
    :goto_0
    return-void

    .line 138
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 139
    .line 140
    .line 141
    return-void
.end method

.method public showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_0

    .line 8
    .line 9
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_8

    .line 21
    .line 22
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_8

    .line 33
    .line 34
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Banner_OnCreate_Resume_Status:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v2, 0x1

    .line 45
    if-ne v0, v2, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-ne v0, v2, :cond_2

    .line 59
    .line 60
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catch_0
    move-exception v0

    .line 65
    move-object p1, v0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    const/4 v2, 0x2

    .line 78
    if-ne v0, v2, :cond_6

    .line 79
    .line 80
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 81
    .line 82
    if-ne p5, v0, :cond_3

    .line 83
    .line 84
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 89
    .line 90
    if-ne p5, v0, :cond_4

    .line 91
    .line 92
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBNativeMediumAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_4
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 97
    .line 98
    if-ne p5, v0, :cond_5

    .line 99
    .line 100
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showFbBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_5
    invoke-static {p1, p2, p3, p4, p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_6
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    const/4 v1, 0x3

    .line 119
    if-ne v0, v1, :cond_7

    .line 120
    .line 121
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showCustomViewNative(Landroid/app/Activity;Landroid/view/ViewGroup;Landroid/widget/ImageView;ZI)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_7
    invoke-static {p1, p2, p3, p4, p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    .line 127
    .line 128
    :cond_8
    :goto_0
    return-void

    .line 129
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public showOnResumeBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V
    .locals 10

    .line 1
    :try_start_0
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_0

    .line 8
    .line 9
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_6

    .line 21
    .line 22
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_6

    .line 33
    .line 34
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Banner_OnCreate_Resume_Status:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/4 v2, 0x1

    .line 58
    if-ne v0, v2, :cond_2

    .line 59
    .line 60
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showAdmobBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catch_0
    move-exception v0

    .line 65
    move-object p1, v0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    const/4 v3, 0x2

    .line 78
    if-ne v0, v3, :cond_3

    .line 79
    .line 80
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showFbBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_3
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    const/4 v3, 0x3

    .line 95
    if-ne v0, v3, :cond_4

    .line 96
    .line 97
    sget v9, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 98
    .line 99
    const/4 v7, 0x0

    .line 100
    const/4 v8, 0x0

    .line 101
    move-object v4, p0

    .line 102
    move-object v5, p1

    .line 103
    move-object v6, p2

    .line 104
    invoke-direct/range {v4 .. v9}, Lcom/personal/sdk/FlowManage;->showCustomViewNative(Landroid/app/Activity;Landroid/view/ViewGroup;Landroid/widget/ImageView;ZI)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_4
    move-object v5, p1

    .line 109
    move-object v6, p2

    .line 110
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    const/4 p2, 0x4

    .line 121
    if-ne p1, p2, :cond_5

    .line 122
    .line 123
    sget p1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 124
    .line 125
    const/4 p2, 0x0

    .line 126
    invoke-static {v5, v6, p2, v2, p1}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_5
    if-eqz v6, :cond_6

    .line 131
    .line 132
    const/16 p1, 0x8

    .line 133
    .line 134
    invoke-virtual {v6, p1}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 135
    .line 136
    .line 137
    :cond_6
    :goto_0
    return-void

    .line 138
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 139
    .line 140
    .line 141
    return-void
.end method

.method public showOnResumeNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_0

    .line 8
    .line 9
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_8

    .line 21
    .line 22
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_8

    .line 33
    .line 34
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Banner_OnCreate_Resume_Status:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/4 v2, 0x1

    .line 58
    if-ne v0, v2, :cond_2

    .line 59
    .line 60
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showAdmobNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catch_0
    move-exception v0

    .line 65
    move-object p1, v0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    const/4 v2, 0x2

    .line 78
    if-ne v0, v2, :cond_6

    .line 79
    .line 80
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 81
    .line 82
    if-ne p5, v0, :cond_3

    .line 83
    .line 84
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 89
    .line 90
    if-ne p5, v0, :cond_4

    .line 91
    .line 92
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showFBNativeMediumAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_4
    sget v0, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 97
    .line 98
    if-ne p5, v0, :cond_5

    .line 99
    .line 100
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/FlowManage;->showFbBanner(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_5
    invoke-static {p1, p2, p3, p4, p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_6
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    const/4 v1, 0x3

    .line 119
    if-ne v0, v1, :cond_7

    .line 120
    .line 121
    invoke-direct/range {p0 .. p5}, Lcom/personal/sdk/FlowManage;->showCustomViewNative(Landroid/app/Activity;Landroid/view/ViewGroup;Landroid/widget/ImageView;ZI)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_7
    invoke-static {p1, p2, p3, p4, p5}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    .line 127
    .line 128
    :cond_8
    :goto_0
    return-void

    .line 129
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public showUpdateDialog(Ljava/lang/String;Landroid/app/Activity;)V
    .locals 5

    .line 1
    :try_start_0
    new-instance v0, Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    sget v3, Lcom/personal/sdk/R$layout;->ad_update_dialog:I

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-virtual {v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    sget v3, Lcom/personal/sdk/R$id;->update:I

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Landroid/widget/Button;

    .line 31
    .line 32
    sget v4, Lcom/personal/sdk/R$id;->iv_close:I

    .line 33
    .line 34
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroid/widget/ImageView;

    .line 39
    .line 40
    new-instance v4, Lcom/personal/sdk/h0;

    .line 41
    .line 42
    invoke-direct {v4, p2, v0}, Lcom/personal/sdk/h0;-><init>(Landroid/app/Activity;Landroid/app/Dialog;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    new-instance v2, Lcom/personal/sdk/k0;

    .line 49
    .line 50
    invoke-direct {v2, p1, p2}, Lcom/personal/sdk/k0;-><init>(Ljava/lang/String;Landroid/app/Activity;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/app/Dialog;->create()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Landroid/app/Activity;->isFinishing()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-nez p1, :cond_0

    .line 64
    .line 65
    invoke-virtual {p2}, Landroid/app/Activity;->isDestroyed()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-nez p1, :cond_0

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :catch_0
    move-exception p1

    .line 76
    goto :goto_1

    .line 77
    :cond_0
    :goto_0
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const/4 p2, -0x1

    .line 82
    const/4 v0, -0x2

    .line 83
    invoke-virtual {p1, p2, v0}, Landroid/view/Window;->setLayout(II)V

    .line 84
    .line 85
    .line 86
    new-instance p2, Landroid/graphics/drawable/ColorDrawable;

    .line 87
    .line 88
    invoke-direct {p2, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 96
    .line 97
    .line 98
    return-void
.end method
