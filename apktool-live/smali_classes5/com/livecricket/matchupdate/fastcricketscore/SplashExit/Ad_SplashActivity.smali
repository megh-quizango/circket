.class public Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;
.super Lcom/personal/sdk/BaseSplashActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/personal/sdk/BaseSplashActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private gotoHome()V
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, Lcom/personal/sdk/AdConstValue;->IsAppPurchase:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-static {v2, v3}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const-string v5, ""

    .line 18
    .line 19
    const-string v6, "1"

    .line 20
    .line 21
    const-string v7, "0"

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    sget-object v2, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_AdsShow_Status:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    sget-object v1, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v4}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 40
    .line 41
    .line 42
    sget-object v1, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {v1, v4}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 45
    .line 46
    .line 47
    sget-object v1, Lcom/personal/sdk/AdConstValue;->App_MyAppCustAdStatus:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v1, v4}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 50
    .line 51
    .line 52
    sget-object v1, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_Status:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v1, v7}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sget-object v1, Lcom/personal/sdk/AdConstValue;->App_Screen:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v1, v7}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Exit_Dialog_Ads_Status:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {v1, v4}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 65
    .line 66
    .line 67
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Extra_Screen_Status:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v1, v4}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    sget-object v2, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_AdsShow_Status:Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {v2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v2, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_1

    .line 84
    .line 85
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_Screen:Ljava/lang/String;

    .line 86
    .line 87
    const-string v4, "123"

    .line 88
    .line 89
    invoke-static {v2, v4}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Exit_Dialog_Ads_Status:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v2, v1}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 95
    .line 96
    .line 97
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Extra_Screen_Status:Ljava/lang/String;

    .line 98
    .line 99
    invoke-static {v2, v1}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 100
    .line 101
    .line 102
    :cond_1
    :goto_0
    sget-object v1, Lcom/personal/sdk/AdConstValue;->App_Screen:Ljava/lang/String;

    .line 103
    .line 104
    invoke-static {v1, v7}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_2

    .line 113
    .line 114
    sget-object v1, Lcom/personal/sdk/AdConstValue;->isCheckPrivacy:Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {v1, v3}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_2

    .line 121
    .line 122
    new-instance v0, Landroid/content/Intent;

    .line 123
    .line 124
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 125
    .line 126
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_2
    sget-object v1, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_Status:Ljava/lang/String;

    .line 134
    .line 135
    invoke-static {v1, v7}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v1, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    const-string v2, "2"

    .line 144
    .line 145
    if-eqz v1, :cond_3

    .line 146
    .line 147
    new-instance v0, Landroid/content/Intent;

    .line 148
    .line 149
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 150
    .line 151
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 152
    .line 153
    .line 154
    const-string v1, "isActivityFinishToBack"

    .line 155
    .line 156
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_3
    sget-object v1, Lcom/personal/sdk/AdConstValue;->App_Screen:Ljava/lang/String;

    .line 165
    .line 166
    invoke-static {v1, v7}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_4

    .line 175
    .line 176
    new-instance v0, Landroid/content/Intent;

    .line 177
    .line 178
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;

    .line 179
    .line 180
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 184
    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_4
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Extra_Screen_Status:Ljava/lang/String;

    .line 188
    .line 189
    invoke-static {v1, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    if-ne v1, v0, :cond_5

    .line 198
    .line 199
    new-instance v0, Landroid/content/Intent;

    .line 200
    .line 201
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;

    .line 202
    .line 203
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_5
    new-instance v0, Landroid/content/Intent;

    .line 211
    .line 212
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 213
    .line 214
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 218
    .line 219
    .line 220
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 221
    .line 222
    .line 223
    return-void
.end method

.method private synthetic lambda$onCreate$0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static synthetic r(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;->lambda$onCreate$0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic s(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;->gotoHome()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getCurrentVersionCode()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v0, v2, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v0, v0, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    return v0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 19
    .line 20
    .line 21
    return v1
.end method

.method public getCurrentVersionName()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 19
    .line 20
    .line 21
    const-string v0, ""

    .line 22
    .line 23
    return-object v0
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Lcom/personal/sdk/BaseSplashActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Landroid/app/Activity;->requestWindowFeature(I)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/16 v1, 0x400

    .line 13
    .line 14
    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setFlags(II)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Landroidx/compose/material/ripple/a;

    .line 29
    .line 30
    const/16 v1, 0x15

    .line 31
    .line 32
    invoke-direct {v0, p0, v1}, Landroidx/compose/material/ripple/a;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 36
    .line 37
    .line 38
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ad_activity_splash:I

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->init(Landroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;->getCurrentVersionCode()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;->getCurrentVersionName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$string;->firebase_remote_appId:I

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    new-instance v6, La4/g;

    .line 73
    .line 74
    const/16 p1, 0x13

    .line 75
    .line 76
    invoke-direct {v6, p0, p1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    move-object v1, p0

    .line 80
    move-object v0, p0

    .line 81
    invoke-virtual/range {v0 .. v6}, Lcom/personal/sdk/BaseSplashActivity;->ADSinit(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public setLocale(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/Locale;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/Locale;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Ljava/util/Locale;->setDefault(Ljava/util/Locale;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroid/content/res/Configuration;

    .line 10
    .line 11
    invoke-direct {p1}, Landroid/content/res/Configuration;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, p1, v1}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
