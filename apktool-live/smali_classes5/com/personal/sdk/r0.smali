.class public final Lcom/personal/sdk/r0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static a:Z = false

.field public static b:Z = false

.field public static c:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Landroid/app/Activity;Lcom/personal/sdk/u0;)V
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
    if-eqz v0, :cond_4

    .line 21
    .line 22
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AppOpen_Status:Ljava/lang/String;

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
    if-eqz v0, :cond_4

    .line 33
    .line 34
    sget-boolean v0, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 35
    .line 36
    if-nez v0, :cond_4

    .line 37
    .line 38
    sget-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 39
    .line 40
    if-nez v0, :cond_4

    .line 41
    .line 42
    sget-boolean v0, Lcom/personal/sdk/MyFileApp;->isShowDeviceSetting:Z

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    sget-boolean v0, Lcom/personal/sdk/r0;->b:Z

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    sget-object v0, Lcom/personal/sdk/MyFileApp;->appOpenAd:Lcom/google/android/gms/ads/appopen/AppOpenAd;

    .line 53
    .line 54
    const/4 v2, 0x1

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    new-instance v0, Ljava/util/Date;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 63
    .line 64
    .line 65
    move-result-wide v3

    .line 66
    sget-wide v5, Lcom/personal/sdk/r0;->c:J

    .line 67
    .line 68
    sub-long/2addr v3, v5

    .line 69
    const-wide/32 v5, 0xdbba00

    .line 70
    .line 71
    .line 72
    cmp-long v0, v3, v5

    .line 73
    .line 74
    if-gez v0, :cond_3

    .line 75
    .line 76
    sget-object v0, Lcom/personal/sdk/MyFileApp;->appOpenAd:Lcom/google/android/gms/ads/appopen/AppOpenAd;

    .line 77
    .line 78
    new-instance v1, Lcom/personal/sdk/o0;

    .line 79
    .line 80
    invoke-direct {v1, p0, p1}, Lcom/personal/sdk/o0;-><init>(Landroid/app/Activity;Lcom/personal/sdk/u0;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/appopen/AppOpenAd;->setFullScreenContentCallback(Lcom/google/android/gms/ads/FullScreenContentCallback;)V

    .line 84
    .line 85
    .line 86
    sput-boolean v2, Lcom/personal/sdk/r0;->b:Z

    .line 87
    .line 88
    sget-object p1, Lcom/personal/sdk/MyFileApp;->appOpenAd:Lcom/google/android/gms/ads/appopen/AppOpenAd;

    .line 89
    .line 90
    invoke-virtual {p1, p0}, Lcom/google/android/gms/ads/appopen/AppOpenAd;->show(Landroid/app/Activity;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    invoke-static {p0}, Lcom/personal/sdk/r0;->b(Landroid/content/Context;)V

    .line 98
    .line 99
    .line 100
    sget-object p1, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-ne p1, v2, :cond_4

    .line 111
    .line 112
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    .line 113
    .line 114
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-ne p1, v2, :cond_4

    .line 123
    .line 124
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAppOpenStatus:Ljava/lang/String;

    .line 125
    .line 126
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-ne p1, v2, :cond_4

    .line 135
    .line 136
    sget-object p1, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 137
    .line 138
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-eqz p1, :cond_4

    .line 143
    .line 144
    sget-boolean p1, Lcom/personal/sdk/MyFileApp;->visibleCustomView:Z

    .line 145
    .line 146
    if-nez p1, :cond_4

    .line 147
    .line 148
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomViewSplash()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-eqz p1, :cond_4

    .line 153
    .line 154
    invoke-static {p0, p1, v2}, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->newIntent(Landroid/app/Activity;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 155
    .line 156
    .line 157
    :cond_4
    :goto_0
    return-void

    .line 158
    :catch_0
    move-exception p0

    .line 159
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 160
    .line 161
    .line 162
    return-void
.end method

.method public static b(Landroid/content/Context;)V
    .locals 6

    .line 1
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_1

    .line 8
    .line 9
    :cond_0
    sget-object v0, Lcom/personal/sdk/MyFileApp;->appOpenAd:Lcom/google/android/gms/ads/appopen/AppOpenAd;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AppOpen_Status:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AppOpen_Status:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/4 v2, 0x2

    .line 51
    if-eq v0, v2, :cond_4

    .line 52
    .line 53
    sget-boolean v0, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 54
    .line 55
    if-nez v0, :cond_4

    .line 56
    .line 57
    sget-boolean v0, Lcom/personal/sdk/MyFileApp;->isShowDeviceSetting:Z

    .line 58
    .line 59
    if-nez v0, :cond_4

    .line 60
    .line 61
    sget-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 62
    .line 63
    if-nez v0, :cond_4

    .line 64
    .line 65
    sget-boolean v0, Lcom/personal/sdk/r0;->a:Z

    .line 66
    .line 67
    if-nez v0, :cond_4

    .line 68
    .line 69
    sget-object v0, Lcom/personal/sdk/MyFileApp;->appOpenAd:Lcom/google/android/gms/ads/appopen/AppOpenAd;

    .line 70
    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    new-instance v0, Ljava/util/Date;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 79
    .line 80
    .line 81
    move-result-wide v2

    .line 82
    sget-wide v4, Lcom/personal/sdk/r0;->c:J

    .line 83
    .line 84
    sub-long/2addr v2, v4

    .line 85
    const-wide/32 v4, 0xdbba00

    .line 86
    .line 87
    .line 88
    cmp-long v0, v2, v4

    .line 89
    .line 90
    if-gez v0, :cond_2

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    const-string v1, ""

    .line 100
    .line 101
    if-eqz v0, :cond_3

    .line 102
    .line 103
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AdMob_AppOpen:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    goto :goto_0

    .line 110
    :cond_3
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AdMob_AppOpen1:Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    :goto_0
    const/4 v1, 0x1

    .line 117
    sput-boolean v1, Lcom/personal/sdk/r0;->a:Z

    .line 118
    .line 119
    new-instance v1, Lcom/google/android/gms/ads/AdRequest$Builder;

    .line 120
    .line 121
    invoke-direct {v1}, Lcom/google/android/gms/ads/AdRequest$Builder;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/google/android/gms/ads/AdRequest$Builder;->build()Lcom/google/android/gms/ads/AdRequest;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    new-instance v2, Lcom/personal/sdk/i0;

    .line 129
    .line 130
    invoke-direct {v2}, Lcom/personal/sdk/i0;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-static {p0, v0, v1, v2}, Lcom/google/android/gms/ads/appopen/AppOpenAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/appopen/AppOpenAd$AppOpenAdLoadCallback;)V

    .line 134
    .line 135
    .line 136
    :cond_4
    :goto_1
    return-void
.end method
