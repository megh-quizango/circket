.class public final Lcom/personal/sdk/a0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lretrofit2/Callback;


# instance fields
.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Landroid/app/Activity;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Lcom/personal/sdk/getDataListner;

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:Lcom/personal/sdk/BaseSplashActivity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/personal/sdk/BaseSplashActivity;Lcom/personal/sdk/getDataListner;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/personal/sdk/a0;->o:Lcom/personal/sdk/BaseSplashActivity;

    .line 2
    .line 3
    iput-object p4, p0, Lcom/personal/sdk/a0;->j:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/personal/sdk/a0;->k:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/personal/sdk/a0;->l:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p3, p0, Lcom/personal/sdk/a0;->m:Lcom/personal/sdk/getDataListner;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/personal/sdk/a0;->n:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/personal/sdk/a0;->o:Lcom/personal/sdk/BaseSplashActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isNetworkAvailable(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    iget-object v0, p0, Lcom/personal/sdk/a0;->k:Landroid/app/Activity;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    new-instance p2, Landroid/app/Dialog;

    .line 13
    .line 14
    invoke-direct {p2, v0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    sput-object p2, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 18
    .line 19
    invoke-virtual {p2, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget p2, Lcom/personal/sdk/R$layout;->ad_no_internet_retry_layout:I

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    sget-object p2, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 34
    .line 35
    invoke-virtual {p2, p1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    sget p2, Lcom/personal/sdk/R$id;->retry_buttton:I

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, Landroid/widget/Button;

    .line 45
    .line 46
    sget v0, Lcom/personal/sdk/R$id;->iv_close:I

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Landroid/widget/ImageView;

    .line 53
    .line 54
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 57
    .line 58
    .line 59
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->dialog:Landroid/app/Dialog;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/4 v2, -0x1

    .line 66
    const/4 v3, -0x2

    .line 67
    invoke-virtual {v0, v2, v3}, Landroid/view/Window;->setLayout(II)V

    .line 68
    .line 69
    .line 70
    new-instance v2, Landroid/graphics/drawable/ColorDrawable;

    .line 71
    .line 72
    invoke-direct {v2, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v2}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Lcom/personal/sdk/u;

    .line 79
    .line 80
    invoke-direct {v0, p0}, Lcom/personal/sdk/u;-><init>(Lcom/personal/sdk/a0;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    new-instance p2, Lcom/personal/sdk/x;

    .line 87
    .line 88
    invoke-direct {p2, p0}, Lcom/personal/sdk/x;-><init>(Lcom/personal/sdk/a0;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_0
    iget-object p1, p0, Lcom/personal/sdk/a0;->m:Lcom/personal/sdk/getDataListner;

    .line 96
    .line 97
    invoke-static {v0, v1, p1}, Lcom/personal/sdk/BaseSplashActivity;->MoveToNext(Landroid/app/Activity;ZLcom/personal/sdk/getDataListner;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public final onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 9

    .line 1
    const-string p1, ""

    .line 2
    .line 3
    const-string v0, "app_adShowStatus"

    .line 4
    .line 5
    const-string v1, "app_versionCode"

    .line 6
    .line 7
    const-string v2, "app_updateAppDialogStatus"

    .line 8
    .line 9
    iget-object v3, p0, Lcom/personal/sdk/a0;->o:Lcom/personal/sdk/BaseSplashActivity;

    .line 10
    .line 11
    const-string v4, "https://play.google.com/store/apps/details?id="

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    :try_start_0
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    check-cast v6, Lcom/google/gson/JsonObject;

    .line 19
    .line 20
    const-string v7, "status"

    .line 21
    .line 22
    invoke-virtual {v6, v7}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    invoke-virtual {v6}, Lcom/google/gson/JsonElement;->getAsBoolean()Z

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    invoke-static {v3, v6}, Lcom/personal/sdk/BaseSplashActivity;->access$102(Lcom/personal/sdk/BaseSplashActivity;Z)Z

    .line 31
    .line 32
    .line 33
    new-instance v6, Lorg/json/JSONObject;

    .line 34
    .line 35
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    check-cast p2, Lcom/google/gson/JsonObject;

    .line 40
    .line 41
    const-string v7, "data"

    .line 42
    .line 43
    invoke-virtual {p2, v7}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p2}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-direct {v6, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result p2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    const-string v7, "0"

    .line 63
    .line 64
    if-eqz p2, :cond_0

    .line 65
    .line 66
    move-object p2, v7

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    :try_start_1
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    :goto_0
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    sput p2, Lcom/personal/sdk/FlowManage;->app_updateAppDialogStatus:I

    .line 77
    .line 78
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-eqz p2, :cond_1

    .line 87
    .line 88
    move-object p2, v7

    .line 89
    goto :goto_1

    .line 90
    :cond_1
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    :goto_1
    sput-object p2, Lcom/personal/sdk/FlowManage;->app_versionCode:Ljava/lang/String;

    .line 95
    .line 96
    sget p2, Lcom/personal/sdk/FlowManage;->app_updateAppDialogStatus:I
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 97
    .line 98
    const/4 v1, 0x1

    .line 99
    iget-object v2, p0, Lcom/personal/sdk/a0;->k:Landroid/app/Activity;

    .line 100
    .line 101
    if-ne p2, v1, :cond_2

    .line 102
    .line 103
    :try_start_2
    iget-object p2, p0, Lcom/personal/sdk/a0;->j:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    sget-object v8, Lcom/personal/sdk/FlowManage;->app_versionCode:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {v3, p2, v8}, Lcom/personal/sdk/BaseSplashActivity;->access$200(Lcom/personal/sdk/BaseSplashActivity;ILjava/lang/String;)Z

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    if-eqz p2, :cond_2

    .line 116
    .line 117
    invoke-static {v3}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    new-instance v0, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {p2, v0, v3}, Lcom/personal/sdk/FlowManage;->showUpdateDialog(Ljava/lang/String;Landroid/app/Activity;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :catch_0
    move-exception p2

    .line 142
    goto/16 :goto_3

    .line 143
    .line 144
    :cond_2
    sget-object p2, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-eqz v4, :cond_3

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_3
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    :goto_2
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 170
    .line 171
    .line 172
    sget-object p2, Lcom/personal/sdk/AdConstValue;->app_adLiveMode:Ljava/lang/String;

    .line 173
    .line 174
    const-string v0, "app_adLiveMode"

    .line 175
    .line 176
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 189
    .line 190
    .line 191
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_LaunchScreen:Ljava/lang/String;

    .line 192
    .line 193
    const-string v0, "App_LaunchScreen"

    .line 194
    .line 195
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 208
    .line 209
    .line 210
    sget-object p2, Lcom/personal/sdk/AdConstValue;->AppOpen_Status:Ljava/lang/String;

    .line 211
    .line 212
    const-string v0, "AppOpen_Status"

    .line 213
    .line 214
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 227
    .line 228
    .line 229
    sget-object p2, Lcom/personal/sdk/AdConstValue;->AppOpen_Splash_Setting:Ljava/lang/String;

    .line 230
    .line 231
    const-string v0, "AppOpen_Splash_Setting"

    .line 232
    .line 233
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 246
    .line 247
    .line 248
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Forward_Inter_Status:Ljava/lang/String;

    .line 249
    .line 250
    const-string v0, "Forward_Inter_Status"

    .line 251
    .line 252
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 265
    .line 266
    .line 267
    sget-object p2, Lcom/personal/sdk/AdConstValue;->ForwardClick:Ljava/lang/String;

    .line 268
    .line 269
    const-string v0, "ForwardClick"

    .line 270
    .line 271
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 284
    .line 285
    .line 286
    sget-object p2, Lcom/personal/sdk/AdConstValue;->ForwardTimer:Ljava/lang/String;

    .line 287
    .line 288
    const-string v0, "ForwardTimer"

    .line 289
    .line 290
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 303
    .line 304
    .line 305
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Back_Inter_Status:Ljava/lang/String;

    .line 306
    .line 307
    const-string v0, "Back_Inter_Status"

    .line 308
    .line 309
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 322
    .line 323
    .line 324
    sget-object p2, Lcom/personal/sdk/AdConstValue;->BackClick:Ljava/lang/String;

    .line 325
    .line 326
    const-string v0, "BackClick"

    .line 327
    .line 328
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 341
    .line 342
    .line 343
    sget-object p2, Lcom/personal/sdk/AdConstValue;->BackTimer:Ljava/lang/String;

    .line 344
    .line 345
    const-string v0, "BackTimer"

    .line 346
    .line 347
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 360
    .line 361
    .line 362
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_CustomAdFrontClick:Ljava/lang/String;

    .line 363
    .line 364
    const-string v0, "App_CustomAdFrontClick"

    .line 365
    .line 366
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 371
    .line 372
    .line 373
    move-result v0

    .line 374
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 379
    .line 380
    .line 381
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_CustomAdBackClick:Ljava/lang/String;

    .line 382
    .line 383
    const-string v0, "App_CustomAdBackClick"

    .line 384
    .line 385
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 398
    .line 399
    .line 400
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Native_Rectangle_Status:Ljava/lang/String;

    .line 401
    .line 402
    const-string v0, "Native_Rectangle_Status"

    .line 403
    .line 404
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 409
    .line 410
    .line 411
    move-result v0

    .line 412
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 417
    .line 418
    .line 419
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 420
    .line 421
    const-string v0, "Native_Status"

    .line 422
    .line 423
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 436
    .line 437
    .line 438
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Native_Timer:Ljava/lang/String;

    .line 439
    .line 440
    const-string v0, "Native_Timer"

    .line 441
    .line 442
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 455
    .line 456
    .line 457
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 458
    .line 459
    const-string v0, "Banner_Status"

    .line 460
    .line 461
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 466
    .line 467
    .line 468
    move-result v0

    .line 469
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 474
    .line 475
    .line 476
    sget-object p2, Lcom/personal/sdk/AdConstValue;->PrivacyPolicy_URL:Ljava/lang/String;

    .line 477
    .line 478
    const-string v0, "PrivacyPolicy_URL"

    .line 479
    .line 480
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    sget-object p2, Lcom/personal/sdk/AdConstValue;->RatingDialog_Count:Ljava/lang/String;

    .line 488
    .line 489
    const-string v0, "RatingDialog_Count"

    .line 490
    .line 491
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 496
    .line 497
    .line 498
    move-result v0

    .line 499
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 504
    .line 505
    .line 506
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Native_Banner_OnCreate_Resume_Status:Ljava/lang/String;

    .line 507
    .line 508
    const-string v0, "Native_Banner_OnCreate_Resume_Status"

    .line 509
    .line 510
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 515
    .line 516
    .line 517
    move-result v0

    .line 518
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 523
    .line 524
    .line 525
    sget-object p2, Lcom/personal/sdk/AdConstValue;->app_nativeBGColor:Ljava/lang/String;

    .line 526
    .line 527
    const-string v0, "app_nativeBGColor"

    .line 528
    .line 529
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    sget-object p2, Lcom/personal/sdk/AdConstValue;->app_nativeTitleColor:Ljava/lang/String;

    .line 537
    .line 538
    const-string v0, "app_nativeTitleColor"

    .line 539
    .line 540
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    sget-object p2, Lcom/personal/sdk/AdConstValue;->app_nativeDisColor:Ljava/lang/String;

    .line 548
    .line 549
    const-string v0, "app_nativeDisColor"

    .line 550
    .line 551
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    sget-object p2, Lcom/personal/sdk/AdConstValue;->app_nativeButtonColor:Ljava/lang/String;

    .line 559
    .line 560
    const-string v0, "app_nativeButtonColor"

    .line 561
    .line 562
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object v0

    .line 566
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    sget-object p2, Lcom/personal/sdk/AdConstValue;->app_nativeButtonTextColor:Ljava/lang/String;

    .line 570
    .line 571
    const-string v0, "app_nativeButtonTextColor"

    .line 572
    .line 573
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    sget-object p2, Lcom/personal/sdk/AdConstValue;->app_spaceBoxColor:Ljava/lang/String;

    .line 581
    .line 582
    const-string v0, "app_spaceBoxColor"

    .line 583
    .line 584
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 589
    .line 590
    .line 591
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_Screen:Ljava/lang/String;

    .line 592
    .line 593
    const-string v0, "App_Screen"

    .line 594
    .line 595
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_CustomAdStatus:Ljava/lang/String;

    .line 603
    .line 604
    const-string v0, "app_customAdStatus"

    .line 605
    .line 606
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 611
    .line 612
    .line 613
    move-result v0

    .line 614
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 619
    .line 620
    .line 621
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_CustomAppOpenStatus:Ljava/lang/String;

    .line 622
    .line 623
    const-string v0, "app_customAppOpenStatus"

    .line 624
    .line 625
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 630
    .line 631
    .line 632
    move-result v0

    .line 633
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 638
    .line 639
    .line 640
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_CustomInterstitialStatus:Ljava/lang/String;

    .line 641
    .line 642
    const-string v0, "app_customInterstitialStatus"

    .line 643
    .line 644
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object v0

    .line 648
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 649
    .line 650
    .line 651
    move-result v0

    .line 652
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 653
    .line 654
    .line 655
    move-result-object v0

    .line 656
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 657
    .line 658
    .line 659
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_CustomNativeBannerStatus:Ljava/lang/String;

    .line 660
    .line 661
    const-string v0, "app_customNativeBannerStatus"

    .line 662
    .line 663
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 668
    .line 669
    .line 670
    move-result v0

    .line 671
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 672
    .line 673
    .line 674
    move-result-object v0

    .line 675
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 676
    .line 677
    .line 678
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Native_Button_Status:Ljava/lang/String;

    .line 679
    .line 680
    const-string v0, "Native_Button_Status"

    .line 681
    .line 682
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v0

    .line 686
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 687
    .line 688
    .line 689
    move-result v0

    .line 690
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 695
    .line 696
    .line 697
    sget-object p2, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 698
    .line 699
    const-string v0, "animationAdStatus"

    .line 700
    .line 701
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 706
    .line 707
    .line 708
    move-result v0

    .line 709
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 710
    .line 711
    .line 712
    move-result-object v0

    .line 713
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 714
    .line 715
    .line 716
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_RedirectStatus:Ljava/lang/String;

    .line 717
    .line 718
    const-string v0, "app_redirectStatus"

    .line 719
    .line 720
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 721
    .line 722
    .line 723
    move-result-object v0

    .line 724
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 725
    .line 726
    .line 727
    move-result v0

    .line 728
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 729
    .line 730
    .line 731
    move-result-object v0

    .line 732
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 733
    .line 734
    .line 735
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Redirect_Skip:Ljava/lang/String;

    .line 736
    .line 737
    const-string v0, "Redirect_Skip"

    .line 738
    .line 739
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v0

    .line 743
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 744
    .line 745
    .line 746
    move-result v0

    .line 747
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 748
    .line 749
    .line 750
    move-result-object v0

    .line 751
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 752
    .line 753
    .line 754
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_MyAppCustAdStatus:Ljava/lang/String;

    .line 755
    .line 756
    const-string v0, "app_myAppCustAdStatus"

    .line 757
    .line 758
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 763
    .line 764
    .line 765
    move-result v0

    .line 766
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 767
    .line 768
    .line 769
    move-result-object v0

    .line 770
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 771
    .line 772
    .line 773
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Review_Status:Ljava/lang/String;

    .line 774
    .line 775
    const-string v0, "Review_Status"

    .line 776
    .line 777
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v0

    .line 781
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 782
    .line 783
    .line 784
    move-result v0

    .line 785
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 786
    .line 787
    .line 788
    move-result-object v0

    .line 789
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 790
    .line 791
    .line 792
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Exit_Dialog_Ads_Status:Ljava/lang/String;

    .line 793
    .line 794
    const-string v0, "Exit_Dialog_Ads_Status"

    .line 795
    .line 796
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 801
    .line 802
    .line 803
    move-result v0

    .line 804
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 805
    .line 806
    .line 807
    move-result-object v0

    .line 808
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 809
    .line 810
    .line 811
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Qureca_Inter_Redirect:Ljava/lang/String;

    .line 812
    .line 813
    const-string v0, "Qureca_Inter_Redirect"

    .line 814
    .line 815
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 816
    .line 817
    .line 818
    move-result-object v0

    .line 819
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 820
    .line 821
    .line 822
    move-result v0

    .line 823
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 824
    .line 825
    .line 826
    move-result-object v0

    .line 827
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 828
    .line 829
    .line 830
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Qureca_AppOpen_Redirect:Ljava/lang/String;

    .line 831
    .line 832
    const-string v0, "Qureca_AppOpen_Redirect"

    .line 833
    .line 834
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 839
    .line 840
    .line 841
    move-result v0

    .line 842
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 843
    .line 844
    .line 845
    move-result-object v0

    .line 846
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 847
    .line 848
    .line 849
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Qureca_Link_Showing:Ljava/lang/String;

    .line 850
    .line 851
    const-string v0, "Qureca_Link_Showing"

    .line 852
    .line 853
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object v0

    .line 857
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 858
    .line 859
    .line 860
    move-result v0

    .line 861
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 862
    .line 863
    .line 864
    move-result-object v0

    .line 865
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 866
    .line 867
    .line 868
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Qureca_WebView_Redirect:Ljava/lang/String;

    .line 869
    .line 870
    const-string v0, "Qureca_WebView_Redirect"

    .line 871
    .line 872
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v0

    .line 876
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 877
    .line 878
    .line 879
    move-result v0

    .line 880
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 881
    .line 882
    .line 883
    move-result-object v0

    .line 884
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 885
    .line 886
    .line 887
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Qureca_Background_Color:Ljava/lang/String;

    .line 888
    .line 889
    const-string v0, "Qureca_Background_Color"

    .line 890
    .line 891
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 892
    .line 893
    .line 894
    move-result-object v0

    .line 895
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 896
    .line 897
    .line 898
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Qureca_Text_Color:Ljava/lang/String;

    .line 899
    .line 900
    const-string v0, "Qureca_Text_Color"

    .line 901
    .line 902
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 903
    .line 904
    .line 905
    move-result-object v0

    .line 906
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 907
    .line 908
    .line 909
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Qureca_Countdown:Ljava/lang/String;

    .line 910
    .line 911
    const-string v0, "Qureca_Countdown"

    .line 912
    .line 913
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 914
    .line 915
    .line 916
    move-result-object v0

    .line 917
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 918
    .line 919
    .line 920
    move-result v0

    .line 921
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 926
    .line 927
    .line 928
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Qureca_Toolbar_Color:Ljava/lang/String;

    .line 929
    .line 930
    const-string v0, "Qureca_Toolbar_Color"

    .line 931
    .line 932
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 933
    .line 934
    .line 935
    move-result-object v0

    .line 936
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 937
    .line 938
    .line 939
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Qureca_PageShowCount:Ljava/lang/String;

    .line 940
    .line 941
    const-string v0, "Qureca_PageShowCount"

    .line 942
    .line 943
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 944
    .line 945
    .line 946
    move-result-object v0

    .line 947
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 948
    .line 949
    .line 950
    move-result v0

    .line 951
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 952
    .line 953
    .line 954
    move-result-object v0

    .line 955
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 956
    .line 957
    .line 958
    sget-object p2, Lcom/personal/sdk/AdConstValue;->FirebaseRemoteConfigStatus:Ljava/lang/String;

    .line 959
    .line 960
    const-string v0, "FirebaseRemoteConfigStatus"

    .line 961
    .line 962
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v0

    .line 966
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 967
    .line 968
    .line 969
    move-result v0

    .line 970
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 971
    .line 972
    .line 973
    move-result-object v0

    .line 974
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 975
    .line 976
    .line 977
    sget-object p2, Lcom/personal/sdk/AdConstValue;->AdmobType:Ljava/lang/String;

    .line 978
    .line 979
    const-string v0, "AdmobType"

    .line 980
    .line 981
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 982
    .line 983
    .line 984
    move-result-object v0

    .line 985
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 986
    .line 987
    .line 988
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Facebook_On_Off:Ljava/lang/String;

    .line 989
    .line 990
    const-string v0, "Facebook_On_Off"

    .line 991
    .line 992
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 993
    .line 994
    .line 995
    move-result-object v0

    .line 996
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 997
    .line 998
    .line 999
    move-result v0

    .line 1000
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v0

    .line 1004
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1005
    .line 1006
    .line 1007
    sget-object p2, Lcom/personal/sdk/AdConstValue;->FacebookFailToAdmob:Ljava/lang/String;

    .line 1008
    .line 1009
    const-string v0, "FacebookFailToAdmob"

    .line 1010
    .line 1011
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v0

    .line 1015
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1016
    .line 1017
    .line 1018
    move-result v0

    .line 1019
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v0

    .line 1023
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1024
    .line 1025
    .line 1026
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Reward_Video_Status:Ljava/lang/String;

    .line 1027
    .line 1028
    const-string v0, "Reward_Video_Status"

    .line 1029
    .line 1030
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v0

    .line 1034
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1035
    .line 1036
    .line 1037
    move-result v0

    .line 1038
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v0

    .line 1042
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1043
    .line 1044
    .line 1045
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Collapsible_Banner_Status:Ljava/lang/String;

    .line 1046
    .line 1047
    const-string v0, "Collapsible_Banner_Status"

    .line 1048
    .line 1049
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v0

    .line 1053
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1054
    .line 1055
    .line 1056
    move-result v0

    .line 1057
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v0

    .line 1061
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1062
    .line 1063
    .line 1064
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Extra_Screen_Status:Ljava/lang/String;

    .line 1065
    .line 1066
    const-string v0, "Extra_Screen_Status"

    .line 1067
    .line 1068
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v0

    .line 1072
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1073
    .line 1074
    .line 1075
    move-result v0

    .line 1076
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v0

    .line 1080
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1081
    .line 1082
    .line 1083
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Cricket_Players:Ljava/lang/String;

    .line 1084
    .line 1085
    const-string v0, "Cricket_Players"

    .line 1086
    .line 1087
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v0

    .line 1091
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1092
    .line 1093
    .line 1094
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Cricket_Tournament:Ljava/lang/String;

    .line 1095
    .line 1096
    const-string v0, "Cricket_Tournament"

    .line 1097
    .line 1098
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v0

    .line 1102
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1103
    .line 1104
    .line 1105
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Extra_App_Ads:Ljava/lang/String;

    .line 1106
    .line 1107
    const-string v0, "Extra_App_Ads"

    .line 1108
    .line 1109
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v0

    .line 1113
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1114
    .line 1115
    .line 1116
    sget-object p2, Lcom/personal/sdk/AdConstValue;->Start_Screen_Status:Ljava/lang/String;

    .line 1117
    .line 1118
    const-string v0, "Start_Screen_Status"

    .line 1119
    .line 1120
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v0

    .line 1124
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1125
    .line 1126
    .line 1127
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_Fantasy_Screen:Ljava/lang/String;

    .line 1128
    .line 1129
    const-string v0, "App_Fantasy_Screen"

    .line 1130
    .line 1131
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v0

    .line 1135
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1136
    .line 1137
    .line 1138
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_Fantasy_Base_Url:Ljava/lang/String;

    .line 1139
    .line 1140
    const-string v0, "App_Fantasy_Base_Url"

    .line 1141
    .line 1142
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v0

    .line 1146
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1147
    .line 1148
    .line 1149
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_Not_Streaming_Status:Ljava/lang/String;

    .line 1150
    .line 1151
    const-string v0, "App_Not_Streaming_Status"

    .line 1152
    .line 1153
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v0

    .line 1157
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1158
    .line 1159
    .line 1160
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_Live_Streaming_Status:Ljava/lang/String;

    .line 1161
    .line 1162
    const-string v0, "App_Live_Streaming_Status"

    .line 1163
    .line 1164
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v0

    .line 1168
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1169
    .line 1170
    .line 1171
    move-result v0

    .line 1172
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v0

    .line 1176
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1177
    .line 1178
    .line 1179
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_Live_Streaming_Api:Ljava/lang/String;

    .line 1180
    .line 1181
    const-string v0, "App_Live_Streaming_Api"

    .line 1182
    .line 1183
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v0

    .line 1187
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1188
    .line 1189
    .line 1190
    sget-object p2, Lcom/personal/sdk/AdConstValue;->App_Live_Streaming_Api_Name:Ljava/lang/String;

    .line 1191
    .line 1192
    const-string v0, "App_Live_Streaming_Api_Name"

    .line 1193
    .line 1194
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v0

    .line 1198
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1199
    .line 1200
    .line 1201
    sget-object p2, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_Status:Ljava/lang/String;

    .line 1202
    .line 1203
    const-string v0, "InApp_Purchase_Status"

    .line 1204
    .line 1205
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v0

    .line 1209
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1210
    .line 1211
    .line 1212
    sget-object p2, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_Product_Id:Ljava/lang/String;

    .line 1213
    .line 1214
    const-string v0, "InApp_Purchase_Product_Id"

    .line 1215
    .line 1216
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v0

    .line 1220
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1221
    .line 1222
    .line 1223
    sget-object p2, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_AdsShow_Status:Ljava/lang/String;

    .line 1224
    .line 1225
    const-string v0, "InApp_Purchase_AdsShow_Status"

    .line 1226
    .line 1227
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v0

    .line 1231
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1232
    .line 1233
    .line 1234
    sget-object p2, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_Amount:Ljava/lang/String;

    .line 1235
    .line 1236
    const-string v0, "InApp_Purchase_Amount"

    .line 1237
    .line 1238
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v0

    .line 1242
    invoke-static {p2, v0}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1243
    .line 1244
    .line 1245
    sget-object p2, Lcom/personal/sdk/AdConstValue;->FirebaseRemoteConfigStatus:Ljava/lang/String;

    .line 1246
    .line 1247
    invoke-static {p2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 1248
    .line 1249
    .line 1250
    move-result-object p2

    .line 1251
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 1252
    .line 1253
    .line 1254
    move-result p2
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 1255
    iget-object v0, p0, Lcom/personal/sdk/a0;->m:Lcom/personal/sdk/getDataListner;

    .line 1256
    .line 1257
    if-ne p2, v1, :cond_4

    .line 1258
    .line 1259
    :try_start_3
    iget-object p2, p0, Lcom/personal/sdk/a0;->l:Ljava/lang/String;

    .line 1260
    .line 1261
    invoke-static {v3, v2, p2, v6, v0}, Lcom/personal/sdk/BaseSplashActivity;->access$300(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Ljava/lang/String;Lorg/json/JSONObject;Lcom/personal/sdk/getDataListner;)V

    .line 1262
    .line 1263
    .line 1264
    return-void

    .line 1265
    :cond_4
    sget-object p2, Lcom/personal/sdk/AdConstValue;->AdmobType:Ljava/lang/String;

    .line 1266
    .line 1267
    invoke-static {p2, p1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1268
    .line 1269
    .line 1270
    move-result-object p2

    .line 1271
    invoke-static {v3, v2, v6, p2, v0}, Lcom/personal/sdk/BaseSplashActivity;->access$400(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Lorg/json/JSONObject;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0

    .line 1272
    .line 1273
    .line 1274
    return-void

    .line 1275
    :goto_3
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 1276
    .line 1277
    .line 1278
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1279
    .line 1280
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1281
    .line 1282
    .line 1283
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1284
    .line 1285
    .line 1286
    move-result-object p1

    .line 1287
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1288
    .line 1289
    .line 1290
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object p1

    .line 1294
    invoke-static {v3, p1, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 1295
    .line 1296
    .line 1297
    move-result-object p1

    .line 1298
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 1299
    .line 1300
    .line 1301
    return-void
.end method
