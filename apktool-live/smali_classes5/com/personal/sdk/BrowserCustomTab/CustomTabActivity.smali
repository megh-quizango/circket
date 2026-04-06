.class public Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;
.super Landroid/app/Activity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final REFRESH_ACTION:Ljava/lang/String; = "CustomTabActivity.action_refresh"


# instance fields
.field private browseUrl:Ljava/lang/String;

.field private isMoveToNext:Z

.field private redirectReceiver:Landroid/content/BroadcastReceiver;

.field private shouldCloseCustomTab:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->shouldCloseCustomTab:Z

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->browseUrl:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->isMoveToNext:Z

    .line 13
    .line 14
    return-void
.end method

.method private unregisterAndFinish()V
    .locals 4

    .line 1
    :try_start_0
    invoke-static {p0}, Landroidx/localbroadcastmanager/content/LocalBroadcastManager;->getInstance(Landroid/content/Context;)Landroidx/localbroadcastmanager/content/LocalBroadcastManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->redirectReceiver:Landroid/content/BroadcastReceiver;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroidx/localbroadcastmanager/content/LocalBroadcastManager;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 8
    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->isMoveToNext:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    sput v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 16
    .line 17
    iput-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->isMoveToNext:Z

    .line 18
    .line 19
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 20
    .line 21
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 22
    .line 23
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->visibleCustomView:Z

    .line 24
    .line 25
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/personal/sdk/MyCallback;->callbackCall()V

    .line 31
    .line 32
    .line 33
    sput-object v1, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception v0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-static {p0}, Lcom/personal/sdk/r0;->b(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 46
    .line 47
    invoke-interface {v0}, Lcom/personal/sdk/getDataListner;->onSuccess()Lcom/personal/sdk/MyCallback;

    .line 48
    .line 49
    .line 50
    sput-object v1, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomView()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 54
    .line 55
    .line 56
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    const-string v1, "browseUrl"

    .line 58
    .line 59
    const-class v2, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    :try_start_1
    new-instance v3, Landroid/content/Intent;

    .line 64
    .line 65
    invoke-direct {v3, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v3, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 81
    .line 82
    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 83
    .line 84
    .line 85
    iget-object v2, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->browseUrl:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 99
    .line 100
    .line 101
    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const-string v0, "com.android.chrome"

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v4, "browseUrl"

    .line 27
    .line 28
    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->browseUrl:Ljava/lang/String;

    .line 33
    .line 34
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Qureca_PageShowCount:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v1, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Qureca_PageShowCount:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {v1, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    sget v4, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 57
    .line 58
    if-ne v1, v4, :cond_0

    .line 59
    .line 60
    sput v3, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 61
    .line 62
    iput-boolean v2, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->isMoveToNext:Z

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catch_0
    move-exception p1

    .line 66
    goto/16 :goto_2

    .line 67
    .line 68
    :cond_0
    add-int/2addr v4, v2

    .line 69
    sput v4, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 70
    .line 71
    iput-boolean v3, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->isMoveToNext:Z

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    sput v3, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 75
    .line 76
    iput-boolean v2, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->isMoveToNext:Z

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    sput v3, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 80
    .line 81
    iput-boolean v2, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->isMoveToNext:Z

    .line 82
    .line 83
    :goto_0
    sget-object v1, Lcom/personal/sdk/BrowserCustomTab/RedirectActivity;->CUSTOM_TAB_REDIRECT_ACTION:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_3

    .line 98
    .line 99
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_3
    if-nez p1, :cond_5

    .line 104
    .line 105
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z

    .line 106
    .line 107
    .line 108
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    const/high16 v2, 0x10000000

    .line 110
    .line 111
    const-string v4, "66bb6a"

    .line 112
    .line 113
    const-string v5, "#"

    .line 114
    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    :try_start_1
    new-instance p1, Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 118
    .line 119
    invoke-direct {p1}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;-><init>()V

    .line 120
    .line 121
    .line 122
    new-instance v6, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    sget-object v5, Lcom/personal/sdk/AdConstValue;->Qureca_Toolbar_Color:Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {v5, v4}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    invoke-virtual {p1, v4}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setToolbarColor(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->build()Landroidx/browser/customtabs/CustomTabsIntent;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    iget-object v4, p1, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    .line 152
    .line 153
    invoke-virtual {v4, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 154
    .line 155
    .line 156
    iget-object v0, p1, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    .line 157
    .line 158
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->browseUrl:Ljava/lang/String;

    .line 162
    .line 163
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {p1, p0, v0}, Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_4
    new-instance p1, Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 172
    .line 173
    invoke-direct {p1}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;-><init>()V

    .line 174
    .line 175
    .line 176
    new-instance v0, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    sget-object v5, Lcom/personal/sdk/AdConstValue;->Qureca_Toolbar_Color:Ljava/lang/String;

    .line 182
    .line 183
    invoke-static {v5, v4}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    invoke-virtual {p1, v0}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->setToolbarColor(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1}, Landroidx/browser/customtabs/CustomTabsIntent$Builder;->build()Landroidx/browser/customtabs/CustomTabsIntent;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    iget-object v0, p1, Landroidx/browser/customtabs/CustomTabsIntent;->intent:Landroid/content/Intent;

    .line 206
    .line 207
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 208
    .line 209
    .line 210
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->browseUrl:Ljava/lang/String;

    .line 211
    .line 212
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {p1, p0, v0}, Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V

    .line 217
    .line 218
    .line 219
    :goto_1
    iput-boolean v3, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->shouldCloseCustomTab:Z

    .line 220
    .line 221
    new-instance p1, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity$1;

    .line 222
    .line 223
    invoke-direct {p1, p0}, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity$1;-><init>(Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;)V

    .line 224
    .line 225
    .line 226
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->redirectReceiver:Landroid/content/BroadcastReceiver;

    .line 227
    .line 228
    invoke-static {p0}, Landroidx/localbroadcastmanager/content/LocalBroadcastManager;->getInstance(Landroid/content/Context;)Landroidx/localbroadcastmanager/content/LocalBroadcastManager;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->redirectReceiver:Landroid/content/BroadcastReceiver;

    .line 233
    .line 234
    new-instance v2, Landroid/content/IntentFilter;

    .line 235
    .line 236
    invoke-direct {v2, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1, v0, v2}, Landroidx/localbroadcastmanager/content/LocalBroadcastManager;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 240
    .line 241
    .line 242
    :cond_5
    return-void

    .line 243
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 244
    .line 245
    .line 246
    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->REFRESH_ACTION:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance p1, Landroid/content/Intent;

    .line 17
    .line 18
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/RedirectActivity;->DESTROY_ACTION:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Landroidx/localbroadcastmanager/content/LocalBroadcastManager;->getInstance(Landroid/content/Context;)Landroidx/localbroadcastmanager/content/LocalBroadcastManager;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Landroidx/localbroadcastmanager/content/LocalBroadcastManager;->sendBroadcast(Landroid/content/Intent;)Z

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->unregisterAndFinish()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    move-exception p1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/RedirectActivity;->CUSTOM_TAB_REDIRECT_ACTION:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->unregisterAndFinish()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void

    .line 52
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->shouldCloseCustomTab:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->unregisterAndFinish()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->shouldCloseCustomTab:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    return-void

    .line 18
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
