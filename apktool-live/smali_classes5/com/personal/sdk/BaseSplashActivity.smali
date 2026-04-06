.class public Lcom/personal/sdk/BaseSplashActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static dialog:Landroid/app/Dialog;

.field public static launchSomeActivity:Landroidx/activity/result/ActivityResultLauncher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/ActivityResultLauncher<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field

.field public static mmyCallback1:Lcom/personal/sdk/getDataListner;


# instance fields
.field public FirebaseRemoteAppId:Ljava/lang/String;

.field public mactivity:Landroid/app/Activity;

.field private packageName:Ljava/lang/String;

.field private status1:Z

.field public versionCode:Ljava/lang/String;

.field public versionName:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/personal/sdk/BaseSplashActivity;->packageName:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static MoveToNext(Landroid/app/Activity;ZLcom/personal/sdk/getDataListner;)V
    .locals 3

    .line 1
    :try_start_0
    sput-object p2, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 2
    .line 3
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_RedirectStatus:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-ne v0, v2, :cond_0

    .line 16
    .line 17
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 18
    .line 19
    new-instance p1, Landroid/content/Intent;

    .line 20
    .line 21
    const-class p2, Lcom/personal/sdk/MoreApps/AdRedirectActivity;

    .line 22
    .line 23
    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    if-eqz p1, :cond_7

    .line 31
    .line 32
    sget-object p1, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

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
    if-ne p1, v2, :cond_7

    .line 43
    .line 44
    sput-boolean v2, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 45
    .line 46
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_LaunchScreen:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    const/4 v0, 0x2

    .line 57
    if-ne p1, v2, :cond_1

    .line 58
    .line 59
    sget-object p1, Lcom/personal/sdk/AdConstValue;->AppOpen_Status:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-ne p1, v2, :cond_1

    .line 70
    .line 71
    sget-object p1, Lcom/personal/sdk/AdConstValue;->AppOpen_Splash_Setting:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_1

    .line 82
    .line 83
    sget-object p1, Lcom/personal/sdk/AdConstValue;->AppOpen_Splash_Setting:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eq p1, v0, :cond_1

    .line 94
    .line 95
    invoke-static {p0, p2}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowAppOpenAdsFlow(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_1
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_LaunchScreen:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-ne p1, v0, :cond_2

    .line 110
    .line 111
    invoke-static {p0, p2}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowAdmobInterAdsFlow(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_2
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_LaunchScreen:Ljava/lang/String;

    .line 116
    .line 117
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    const/4 v0, 0x3

    .line 126
    if-ne p1, v0, :cond_3

    .line 127
    .line 128
    invoke-static {p0, p2}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowFBInterAds(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_3
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-ne p1, v2, :cond_6

    .line 143
    .line 144
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_CustomAppOpenStatus:Ljava/lang/String;

    .line 145
    .line 146
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-ne p1, v2, :cond_6

    .line 155
    .line 156
    sget-object p1, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 157
    .line 158
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    if-eqz p1, :cond_5

    .line 163
    .line 164
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomViewSplash()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    if-eqz p1, :cond_4

    .line 169
    .line 170
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 171
    .line 172
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 173
    .line 174
    invoke-static {p0, p2, v0, p1}, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->newIntent(Landroid/app/Activity;Ljava/lang/Boolean;Lcom/personal/sdk/getDataListner;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :cond_4
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 179
    .line 180
    invoke-static {p0}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_5
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 185
    .line 186
    invoke-static {p0}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_6
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 191
    .line 192
    invoke-static {p0}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :cond_7
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 197
    .line 198
    invoke-static {p0}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :catch_0
    move-exception p0

    .line 203
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 204
    .line 205
    .line 206
    return-void
.end method

.method public static MySplashCallBack(Landroid/app/Activity;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/personal/sdk/r0;->b(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0}, Lcom/personal/sdk/getDataListner;->onSuccess()Lcom/personal/sdk/MyCallback;

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    sput-object p0, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    :cond_0
    return-void

    .line 15
    :catch_0
    move-exception p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic access$000(Lcom/personal/sdk/BaseSplashActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/personal/sdk/BaseSplashActivity;->packageName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/personal/sdk/BaseSplashActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/personal/sdk/BaseSplashActivity;->status1:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$200(Lcom/personal/sdk/BaseSplashActivity;ILjava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/personal/sdk/BaseSplashActivity;->checkUpdate(ILjava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$300(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Ljava/lang/String;Lorg/json/JSONObject;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/personal/sdk/BaseSplashActivity;->getFirebaseRemoteConfig(Landroid/app/Activity;Ljava/lang/String;Lorg/json/JSONObject;Lcom/personal/sdk/getDataListner;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Lorg/json/JSONObject;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/personal/sdk/BaseSplashActivity;->disPlayAds(Landroid/app/Activity;Lorg/json/JSONObject;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowAppOpenAds1(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowAdmobInterAdsFlow(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowInterAds1(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowFBInterAds(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkUpdate(ILjava/lang/String;)Z
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    if-ge p1, p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :catch_0
    move-exception p1

    .line 10
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method private disPlayAds(Landroid/app/Activity;Lorg/json/JSONObject;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V
    .locals 7

    .line 1
    const-string v0, "/6499/example/banner"

    const-string v1, "ca-app-pub-3940256099942544/9214589741"

    const-string v2, "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID"

    const-string v3, "AdmobType: "

    sput-object p4, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    const/4 v4, 0x0

    .line 2
    :try_start_0
    const-string v5, "==="

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v5, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    sget-object v3, Lcom/personal/sdk/FlowManage;->ADMOB_1:Ljava/lang/String;

    invoke-virtual {p3, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p3

    const/4 v3, 0x1

    if-eqz p3, :cond_0

    .line 4
    sget-object p3, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    invoke-static {p3, v3}, Lcom/personal/sdk/Ad_SharedPref;->putBoolean(Ljava/lang/String;Z)V

    goto :goto_0

    :catch_0
    move-exception p2

    goto/16 :goto_2

    .line 5
    :cond_0
    sget-object p3, Lcom/personal/sdk/AdConstValue;->isAdmobType:Ljava/lang/String;

    invoke-static {p3, v4}, Lcom/personal/sdk/Ad_SharedPref;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    :goto_0
    sput-boolean v3, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 7
    sget-object p3, Lcom/personal/sdk/AdConstValue;->app_adLiveMode:Ljava/lang/String;

    invoke-static {p3, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    if-ne p3, v3, :cond_1

    .line 8
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_AppOpen:Ljava/lang/String;

    const-string v0, "AdMob_AppOpen"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial:Ljava/lang/String;

    const-string v0, "AdMob_Interstitial"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Banner:Ljava/lang/String;

    const-string v0, "AdMob_Banner"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Native:Ljava/lang/String;

    const-string v0, "AdMob_Native"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Rectangle:Ljava/lang/String;

    const-string v0, "AdMob_Rectangle"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Reward_Video:Ljava/lang/String;

    const-string v0, "AdMob_Reward_Video"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_AppOpen1:Ljava/lang/String;

    const-string v0, "AdMob_AppOpen1"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial1:Ljava/lang/String;

    const-string v0, "AdMob_Interstitial1"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Banner1:Ljava/lang/String;

    const-string v0, "AdMob_Banner1"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Native1:Ljava/lang/String;

    const-string v0, "AdMob_Native1"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Rectangle1:Ljava/lang/String;

    const-string v0, "AdMob_Rectangle1"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Reward_Video1:Ljava/lang/String;

    const-string v0, "AdMob_Reward_Video1"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Interstitial:Ljava/lang/String;

    const-string v0, "Facebook_Interstitial"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Banner:Ljava/lang/String;

    const-string v0, "Facebook_Banner"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Native:Ljava/lang/String;

    const-string v0, "Facebook_Native"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Rectangle:Ljava/lang/String;

    const-string v0, "Facebook_Rectangle"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_MediumNative:Ljava/lang/String;

    const-string v0, "Facebook_MediumNative"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Reward_Video:Ljava/lang/String;

    const-string v0, "Facebook_Reward_Video"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 26
    :cond_1
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_AppOpen:Ljava/lang/String;

    const-string v5, "ca-app-pub-3940256099942544/9257395921"

    invoke-static {p3, v5}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial:Ljava/lang/String;

    const-string v5, "ca-app-pub-3940256099942544/1033173712"

    invoke-static {p3, v5}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Banner:Ljava/lang/String;

    invoke-static {p3, v1}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Native:Ljava/lang/String;

    const-string v5, "ca-app-pub-3940256099942544/2247696110"

    invoke-static {p3, v5}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Rectangle:Ljava/lang/String;

    invoke-static {p3, v1}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Reward_Video:Ljava/lang/String;

    const-string v1, "ca-app-pub-3940256099942544/5224354917"

    invoke-static {p3, v1}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_AppOpen1:Ljava/lang/String;

    const-string v1, "/6499/example/app-open"

    invoke-static {p3, v1}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Interstitial1:Ljava/lang/String;

    const-string v1, "/6499/example/interstitial"

    invoke-static {p3, v1}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Banner1:Ljava/lang/String;

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Native1:Ljava/lang/String;

    const-string v1, "/6499/example/native"

    invoke-static {p3, v1}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Rectangle1:Ljava/lang/String;

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AdMob_Reward_Video1:Ljava/lang/String;

    const-string v0, "/6499/example/rewarded"

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Interstitial:Ljava/lang/String;

    invoke-static {p3, v2}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Banner:Ljava/lang/String;

    invoke-static {p3, v2}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Native:Ljava/lang/String;

    invoke-static {p3, v2}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Rectangle:Ljava/lang/String;

    invoke-static {p3, v2}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_MediumNative:Ljava/lang/String;

    invoke-static {p3, v2}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    sget-object p3, Lcom/personal/sdk/AdConstValue;->Facebook_Reward_Video:Ljava/lang/String;

    const-string v0, "VID_HD_16_9_15S_APP_INSTALL#YOUR_PLACEMENT_ID"

    invoke-static {p3, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    :goto_1
    sget-object p3, Lcom/personal/sdk/AdConstValue;->App_RedirectStatus:Ljava/lang/String;

    invoke-static {p3, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    if-ne p3, v3, :cond_2

    .line 45
    const-string p3, "myAppAd"

    invoke-virtual {p2, p3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p3

    .line 46
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    move-result-object v0

    invoke-virtual {v0, p3}, Lcom/personal/sdk/FlowManage;->SetRedirectAppsData(Lorg/json/JSONArray;)V

    .line 47
    :cond_2
    sget-object p3, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    invoke-static {p3, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    if-ne p3, v3, :cond_3

    .line 48
    const-string p3, "app_customAdData"

    invoke-virtual {p2, p3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p3

    .line 49
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    move-result-object v0

    invoke-virtual {v0, p3}, Lcom/personal/sdk/FlowManage;->SetCustomViewData(Lorg/json/JSONArray;)V

    .line 50
    :cond_3
    sget-object p3, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    invoke-static {p3, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    if-ne p3, v3, :cond_4

    .line 51
    const-string p3, "animationAdData"

    invoke-virtual {p2, p3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p3

    .line 52
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    move-result-object v0

    invoke-virtual {v0, p3}, Lcom/personal/sdk/FlowManage;->SetAnimationViewData(Lorg/json/JSONArray;)V

    .line 53
    :cond_4
    sget-object p3, Lcom/personal/sdk/AdConstValue;->App_MyAppCustAdStatus:Ljava/lang/String;

    invoke-static {p3, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    if-ne p3, v3, :cond_5

    .line 54
    const-string p3, "myAppCustomeAd"

    invoke-virtual {p2, p3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p2

    .line 55
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    move-result-object p3

    invoke-virtual {p3, p2}, Lcom/personal/sdk/FlowManage;->SetMoreAppsCustomNativeData(Lorg/json/JSONArray;)V

    .line 56
    :cond_5
    invoke-static {p1, v3, p4}, Lcom/personal/sdk/BaseSplashActivity;->MoveToNext(Landroid/app/Activity;ZLcom/personal/sdk/getDataListner;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 57
    :goto_2
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 58
    invoke-static {p1, v4, p4}, Lcom/personal/sdk/BaseSplashActivity;->MoveToNext(Landroid/app/Activity;ZLcom/personal/sdk/getDataListner;)V

    .line 59
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, ""

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method private getFirebaseRemoteConfig(Landroid/app/Activity;Ljava/lang/String;Lorg/json/JSONObject;Lcom/personal/sdk/getDataListner;)V
    .locals 7

    .line 1
    sput-object p4, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 2
    .line 3
    :try_start_0
    invoke-static {}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->getInstance()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;

    .line 8
    .line 9
    invoke-direct {v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-wide/16 v2, 0xe10

    .line 13
    .line 14
    invoke-virtual {v1, v2, v3}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;->setMinimumFetchIntervalInSeconds(J)Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;->build()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->setConfigSettingsAsync(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings;)Lcom/google/android/gms/tasks/Task;

    .line 23
    .line 24
    .line 25
    sget v1, Lcom/personal/sdk/R$xml;->remote_config_defaults:I

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->setDefaultsAsync(I)Lcom/google/android/gms/tasks/Task;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->fetchAndActivate()Lcom/google/android/gms/tasks/Task;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/personal/sdk/g0;

    .line 35
    .line 36
    invoke-direct {v1, p0, p1, p3, p4}, Lcom/personal/sdk/g0;-><init>(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Lorg/json/JSONObject;Lcom/personal/sdk/getDataListner;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->addOnFailureListener(Lcom/google/android/gms/tasks/OnFailureListener;)Lcom/google/android/gms/tasks/Task;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lcom/personal/sdk/d0;

    .line 44
    .line 45
    move-object v2, p0

    .line 46
    move-object v3, p1

    .line 47
    move-object v5, p2

    .line 48
    move-object v4, p3

    .line 49
    move-object v6, p4

    .line 50
    invoke-direct/range {v1 .. v6}, Lcom/personal/sdk/d0;-><init>(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Lorg/json/JSONObject;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v3, v1}, Lcom/google/android/gms/tasks/Task;->addOnCompleteListener(Landroid/app/Activity;Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :catch_0
    move-exception v0

    .line 58
    move-object p1, v0

    .line 59
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method private static isLoadAndShowAdmobInterAdsFlow(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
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
    invoke-static {p0, p1}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowInterAds(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {p0, p1}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowInterAds1(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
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

.method private static isLoadAndShowAppOpenAds(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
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
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_AppOpen:Ljava/lang/String;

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
    new-instance v2, Lcom/personal/sdk/m0;

    .line 19
    .line 20
    invoke-direct {v2, p0, p1}, Lcom/personal/sdk/m0;-><init>(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, v1, v0, v2}, Lcom/google/android/gms/ads/appopen/AppOpenAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/appopen/AppOpenAd$AppOpenAdLoadCallback;)V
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

.method private static isLoadAndShowAppOpenAds1(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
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
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AdMob_AppOpen1:Ljava/lang/String;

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
    new-instance v2, Lcom/personal/sdk/s0;

    .line 19
    .line 20
    invoke-direct {v2, p0, p1}, Lcom/personal/sdk/s0;-><init>(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, v1, v0, v2}, Lcom/google/android/gms/ads/appopen/AppOpenAd;->load(Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/ads/AdRequest;Lcom/google/android/gms/ads/appopen/AppOpenAd$AppOpenAdLoadCallback;)V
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

.method public static isLoadAndShowAppOpenAdsFlow(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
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
    invoke-static {p0, p1}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowAppOpenAds(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {p0, p1}, Lcom/personal/sdk/BaseSplashActivity;->isLoadAndShowAppOpenAds1(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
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

.method private static isLoadAndShowFBInterAds(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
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
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    new-instance v0, Lcom/facebook/ads/InterstitialAd;

    .line 16
    .line 17
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Facebook_Interstitial:Ljava/lang/String;

    .line 18
    .line 19
    const-string v2, ""

    .line 20
    .line 21
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, p0, v1}, Lcom/facebook/ads/InterstitialAd;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v1, Lcom/personal/sdk/i;

    .line 29
    .line 30
    invoke-direct {v1, p0, p1, v0}, Lcom/personal/sdk/i;-><init>(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;Lcom/facebook/ads/InterstitialAd;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/facebook/ads/InterstitialAd;->buildLoadAdConfig()Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p0, v1}, Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;->withAdListener(Lcom/facebook/ads/InterstitialAdListener;)Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-interface {p0}, Lcom/facebook/ads/InterstitialAd$InterstitialAdLoadConfigBuilder;->build()Lcom/facebook/ads/InterstitialAd$InterstitialLoadAdConfig;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {v0, p0}, Lcom/facebook/ads/InterstitialAd;->loadAd(Lcom/facebook/ads/InterstitialAd$InterstitialLoadAdConfig;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-ne v0, v2, :cond_2

    .line 60
    .line 61
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_CustomInterstitialStatus:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-ne v0, v2, :cond_2

    .line 72
    .line 73
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCustomViewList:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomView()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    sput-boolean v2, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 88
    .line 89
    invoke-static {p0, p1, v0}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->newIntent(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_1
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 94
    .line 95
    invoke-static {p0}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_2
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 100
    .line 101
    invoke-static {p0}, Lcom/personal/sdk/BaseSplashActivity;->MySplashCallBack(Landroid/app/Activity;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :catch_0
    move-exception p0

    .line 106
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method private static isLoadAndShowInterAds(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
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
    new-instance v2, Lcom/personal/sdk/x0;

    .line 19
    .line 20
    invoke-direct {v2, p0, p1}, Lcom/personal/sdk/x0;-><init>(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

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

.method private static isLoadAndShowInterAds1(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V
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
    new-instance v2, Lcom/personal/sdk/f;

    .line 19
    .line 20
    invoke-direct {v2, p0, p1}, Lcom/personal/sdk/f;-><init>(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;)V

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


# virtual methods
.method public ADSinit(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V
    .locals 8

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/BaseSplashActivity;->mactivity:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/BaseSplashActivity;->versionCode:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/BaseSplashActivity;->versionName:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/BaseSplashActivity;->packageName:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/personal/sdk/BaseSplashActivity;->FirebaseRemoteAppId:Ljava/lang/String;

    .line 10
    .line 11
    sput-object p6, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-nez p3, :cond_1

    .line 18
    .line 19
    new-instance p3, Landroid/app/Dialog;

    .line 20
    .line 21
    invoke-direct {p3, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    sput-object p3, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-virtual {p3, v0}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    sget v1, Lcom/personal/sdk/R$layout;->ad_no_internet_retry_layout:I

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {p3, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    sget-object v1, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 42
    .line 43
    invoke-virtual {v1, p3}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    sget v1, Lcom/personal/sdk/R$id;->retry_buttton:I

    .line 47
    .line 48
    invoke-virtual {p3, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    move-object v7, v1

    .line 53
    check-cast v7, Landroid/widget/Button;

    .line 54
    .line 55
    sget v1, Lcom/personal/sdk/R$id;->iv_close:I

    .line 56
    .line 57
    invoke-virtual {p3, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    check-cast p3, Landroid/widget/ImageView;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_0

    .line 68
    .line 69
    sget-object v1, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 70
    .line 71
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :catch_0
    move-exception v0

    .line 76
    move-object p3, v0

    .line 77
    goto :goto_1

    .line 78
    :cond_0
    :goto_0
    sget-object v1, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 79
    .line 80
    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const/4 v2, -0x1

    .line 85
    const/4 v3, -0x2

    .line 86
    invoke-virtual {v1, v2, v3}, Landroid/view/Window;->setLayout(II)V

    .line 87
    .line 88
    .line 89
    new-instance v2, Landroid/graphics/drawable/ColorDrawable;

    .line 90
    .line 91
    invoke-direct {v2, v0}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v2}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, Lcom/personal/sdk/o;

    .line 98
    .line 99
    move-object v2, p0

    .line 100
    move-object v1, p1

    .line 101
    move-object v4, p2

    .line 102
    move-object v5, p4

    .line 103
    move-object v6, p5

    .line 104
    move-object v3, p6

    .line 105
    invoke-direct/range {v0 .. v6}, Lcom/personal/sdk/o;-><init>(Landroid/app/Activity;Lcom/personal/sdk/BaseSplashActivity;Lcom/personal/sdk/getDataListner;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v7, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 109
    .line 110
    .line 111
    new-instance v0, Lcom/personal/sdk/r;

    .line 112
    .line 113
    invoke-direct {v0, p0}, Lcom/personal/sdk/r;-><init>(Lcom/personal/sdk/BaseSplashActivity;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :goto_1
    invoke-virtual {p3}, Ljava/lang/Throwable;->printStackTrace()V

    .line 121
    .line 122
    .line 123
    :cond_1
    :try_start_1
    new-instance p3, Lcom/personal/sdk/AppSecure/SecureText;

    .line 124
    .line 125
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    sget v3, Lcom/personal/sdk/R$string;->word:I

    .line 134
    .line 135
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-direct {p3, v0, v1}, Lcom/personal/sdk/AppSecure/SecureText;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const-string v0, "2EHcYye1Jk97BVU7HTitH5vUlGzEMdQoE5yVxmZ6b0tA3DrevDRM8IwbX20Utr4dTLxwyvjifc8="

    .line 143
    .line 144
    invoke-static {p0, v0}, Lcom/personal/sdk/AppSecure/CryptUtil;->decrypt(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {p3, v0}, Lcom/personal/sdk/AppSecure/SecureText;->EncryptToFinalTransferText(Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {p3, p0, v0}, Lcom/personal/sdk/AppSecure/SecureText;->decrypt(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p3

    .line 156
    invoke-static {p3}, Lcom/personal/sdk/APIClient;->getClient(Ljava/lang/String;)Lretrofit2/Retrofit;

    .line 157
    .line 158
    .line 159
    move-result-object p3

    .line 160
    const-class v0, Lcom/personal/sdk/APIInterface;

    .line 161
    .line 162
    invoke-virtual {p3, v0}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p3

    .line 166
    check-cast p3, Lcom/personal/sdk/APIInterface;

    .line 167
    .line 168
    invoke-interface {p3}, Lcom/personal/sdk/APIInterface;->doCall()Lretrofit2/Call;

    .line 169
    .line 170
    .line 171
    move-result-object p3

    .line 172
    new-instance v0, Lcom/personal/sdk/a0;

    .line 173
    .line 174
    move-object v2, p0

    .line 175
    move-object v1, p1

    .line 176
    move-object v4, p2

    .line 177
    move-object v6, p4

    .line 178
    move-object v5, p5

    .line 179
    move-object v3, p6

    .line 180
    invoke-direct/range {v0 .. v6}, Lcom/personal/sdk/a0;-><init>(Landroid/app/Activity;Lcom/personal/sdk/BaseSplashActivity;Lcom/personal/sdk/getDataListner;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-interface {p3, v0}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 184
    .line 185
    .line 186
    goto :goto_2

    .line 187
    :catch_1
    move-exception v0

    .line 188
    move-object p1, v0

    .line 189
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 190
    .line 191
    .line 192
    new-instance p2, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    const-string p3, ""

    .line 195
    .line 196
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    const/4 p2, 0x1

    .line 211
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 216
    .line 217
    .line 218
    :goto_2
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    new-instance p1, Landroidx/activity/result/contract/ActivityResultContracts$StartActivityForResult;

    .line 5
    .line 6
    invoke-direct {p1}, Landroidx/activity/result/contract/ActivityResultContracts$StartActivityForResult;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/personal/sdk/l;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/personal/sdk/l;-><init>(Lcom/personal/sdk/BaseSplashActivity;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0}, Landroidx/activity/ComponentActivity;->registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sput-object p1, Lcom/personal/sdk/BaseSplashActivity;->launchSomeActivity:Landroidx/activity/result/ActivityResultLauncher;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    return-void

    .line 21
    :catch_0
    move-exception p1

    .line 22
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    return-void
.end method
