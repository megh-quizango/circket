.class public Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;
.super Landroid/app/Activity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic u:I


# instance fields
.field public j:Landroid/widget/TextView;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/widget/TextView;

.field public q:Landroid/widget/TextView;

.field public r:Landroid/widget/CheckBox;

.field public s:Landroid/widget/LinearLayout;

.field public final t:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finishAffinity()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/high16 v0, 0x4000000

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/Window;->clearFlags(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->status_bar_color:I

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1, v0}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v1, Landroidx/compose/material/ripple/a;

    .line 52
    .line 53
    const/16 v2, 0x19

    .line 54
    .line 55
    invoke-direct {v1, p0, v2}, Landroidx/compose/material/ripple/a;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 59
    .line 60
    .line 61
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->activity_ad_privacy_policy:I

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setContentView(I)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBannerAd:I

    .line 71
    .line 72
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/facebook/ads/NativeAdLayout;

    .line 77
    .line 78
    invoke-virtual {v0, p0, v1}, Lcom/personal/sdk/FlowManage;->showBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, Ln3/h;

    .line 82
    .line 83
    invoke-direct {v0}, Ln3/h;-><init>()V

    .line 84
    .line 85
    .line 86
    new-instance v0, Ln3/i;

    .line 87
    .line 88
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-static {p0}, Lcom/google/android/gms/internal/consent_sdk/zza;->zza(Landroid/content/Context;)Lcom/google/android/gms/internal/consent_sdk/zza;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, Lcom/google/android/gms/internal/consent_sdk/zza;->zzb()Lcom/google/android/gms/internal/consent_sdk/zzj;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    new-instance v2, Ll0/h;

    .line 100
    .line 101
    const/4 v6, 0x6

    .line 102
    const/4 v7, 0x0

    .line 103
    move-object v4, p0

    .line 104
    move-object v3, p0

    .line 105
    invoke-direct/range {v2 .. v7}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 106
    .line 107
    .line 108
    new-instance v1, Lb4/c;

    .line 109
    .line 110
    const/16 v4, 0x1b

    .line 111
    .line 112
    invoke-direct {v1, v4}, Lb4/c;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v5, p0, v0, v2, v1}, Lcom/google/android/gms/internal/consent_sdk/zzj;->requestConsentInfoUpdate(Landroid/app/Activity;Ln3/i;Ln3/f;Ln3/e;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5}, Lcom/google/android/gms/internal/consent_sdk/zzj;->canRequestAds()Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_1

    .line 123
    .line 124
    iget-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 125
    .line 126
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_0

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_0
    invoke-static {p0}, Lcom/google/android/gms/ads/MobileAds;->initialize(Landroid/content/Context;)V

    .line 134
    .line 135
    .line 136
    invoke-static {p0}, Lcom/facebook/ads/AudienceNetworkAds;->initialize(Landroid/content/Context;)V

    .line 137
    .line 138
    .line 139
    :cond_1
    :goto_0
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvCheck:I

    .line 140
    .line 141
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Landroid/widget/TextView;

    .line 146
    .line 147
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->l:Landroid/widget/TextView;

    .line 148
    .line 149
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llCheckBox:I

    .line 150
    .line 151
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Landroid/widget/LinearLayout;

    .line 156
    .line 157
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->s:Landroid/widget/LinearLayout;

    .line 158
    .line 159
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivTextPrivacy:I

    .line 160
    .line 161
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Landroid/widget/TextView;

    .line 166
    .line 167
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->j:Landroid/widget/TextView;

    .line 168
    .line 169
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_agree:I

    .line 170
    .line 171
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Landroid/widget/TextView;

    .line 176
    .line 177
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 178
    .line 179
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->cb_check1:I

    .line 180
    .line 181
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Landroid/widget/CheckBox;

    .line 186
    .line 187
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 188
    .line 189
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvGooglePlayServices:I

    .line 190
    .line 191
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Landroid/widget/TextView;

    .line 196
    .line 197
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->m:Landroid/widget/TextView;

    .line 198
    .line 199
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvAdmob:I

    .line 200
    .line 201
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    check-cast v0, Landroid/widget/TextView;

    .line 206
    .line 207
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->n:Landroid/widget/TextView;

    .line 208
    .line 209
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvFirebase:I

    .line 210
    .line 211
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    check-cast v0, Landroid/widget/TextView;

    .line 216
    .line 217
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->o:Landroid/widget/TextView;

    .line 218
    .line 219
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvFacebook:I

    .line 220
    .line 221
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    check-cast v0, Landroid/widget/TextView;

    .line 226
    .line 227
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->p:Landroid/widget/TextView;

    .line 228
    .line 229
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvOneSignal:I

    .line 230
    .line 231
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    check-cast v0, Landroid/widget/TextView;

    .line 236
    .line 237
    iput-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->q:Landroid/widget/TextView;

    .line 238
    .line 239
    iget-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->j:Landroid/widget/TextView;

    .line 240
    .line 241
    const-string v1, "<u>.Privacy policy</u>"

    .line 242
    .line 243
    invoke-static {v1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isCheckPrivacy:Ljava/lang/String;

    .line 251
    .line 252
    const/4 v1, 0x0

    .line 253
    invoke-static {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_2

    .line 258
    .line 259
    iget-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 260
    .line 261
    invoke-virtual {v0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 262
    .line 263
    .line 264
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->checkbox_filter_tint:I

    .line 265
    .line 266
    invoke-static {p0, p1}, Landroidx/core/content/ContextCompat;->getColorStateList(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    iget-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 271
    .line 272
    invoke-static {v0, p1}, Landroidx/core/widget/CompoundButtonCompat;->setButtonTintList(Landroid/widget/CompoundButton;Landroid/content/res/ColorStateList;)V

    .line 273
    .line 274
    .line 275
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->l:Landroid/widget/TextView;

    .line 276
    .line 277
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->white:I

    .line 282
    .line 283
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 288
    .line 289
    .line 290
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 291
    .line 292
    invoke-virtual {p1, v1}, Landroid/view/View;->setClickable(Z)V

    .line 293
    .line 294
    .line 295
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 296
    .line 297
    invoke-virtual {p1, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 298
    .line 299
    .line 300
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 301
    .line 302
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 303
    .line 304
    .line 305
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 306
    .line 307
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ad_bg_btn_pressed:I

    .line 308
    .line 309
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundResource(I)V

    .line 310
    .line 311
    .line 312
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 313
    .line 314
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->app_color:I

    .line 319
    .line 320
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 325
    .line 326
    .line 327
    goto :goto_1

    .line 328
    :cond_2
    iget-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 329
    .line 330
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 331
    .line 332
    .line 333
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->checkbox_filter_tint:I

    .line 334
    .line 335
    invoke-static {p0, v0}, Landroidx/core/content/ContextCompat;->getColorStateList(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    iget-object v1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 340
    .line 341
    invoke-static {v1, v0}, Landroidx/core/widget/CompoundButtonCompat;->setButtonTintList(Landroid/widget/CompoundButton;Landroid/content/res/ColorStateList;)V

    .line 342
    .line 343
    .line 344
    iget-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->l:Landroid/widget/TextView;

    .line 345
    .line 346
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->white:I

    .line 351
    .line 352
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 357
    .line 358
    .line 359
    iget-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 360
    .line 361
    invoke-virtual {v0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 362
    .line 363
    .line 364
    iget-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 365
    .line 366
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 367
    .line 368
    .line 369
    iget-object v0, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 370
    .line 371
    invoke-virtual {v0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 372
    .line 373
    .line 374
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 375
    .line 376
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ad_bg_btn_normal:I

    .line 377
    .line 378
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundResource(I)V

    .line 379
    .line 380
    .line 381
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 382
    .line 383
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->app_color:I

    .line 388
    .line 389
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 394
    .line 395
    .line 396
    :goto_1
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->j:Landroid/widget/TextView;

    .line 397
    .line 398
    new-instance v0, Ln4/f;

    .line 399
    .line 400
    const/4 v1, 0x0

    .line 401
    invoke-direct {v0, p0, v1}, Ln4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 405
    .line 406
    .line 407
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->r:Landroid/widget/CheckBox;

    .line 408
    .line 409
    new-instance v0, Lj2/a;

    .line 410
    .line 411
    const/4 v1, 0x1

    .line 412
    invoke-direct {v0, p0, v1}, Lj2/a;-><init>(Landroid/view/KeyEvent$Callback;I)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 416
    .line 417
    .line 418
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->m:Landroid/widget/TextView;

    .line 419
    .line 420
    new-instance v0, Ln4/f;

    .line 421
    .line 422
    invoke-direct {v0, p0, v1}, Ln4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;I)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 426
    .line 427
    .line 428
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->n:Landroid/widget/TextView;

    .line 429
    .line 430
    new-instance v0, Ln4/f;

    .line 431
    .line 432
    const/4 v1, 0x2

    .line 433
    invoke-direct {v0, p0, v1}, Ln4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;I)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 437
    .line 438
    .line 439
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->o:Landroid/widget/TextView;

    .line 440
    .line 441
    new-instance v0, Ln4/f;

    .line 442
    .line 443
    const/4 v1, 0x3

    .line 444
    invoke-direct {v0, p0, v1}, Ln4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;I)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 448
    .line 449
    .line 450
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->p:Landroid/widget/TextView;

    .line 451
    .line 452
    new-instance v0, Ln4/f;

    .line 453
    .line 454
    const/4 v1, 0x4

    .line 455
    invoke-direct {v0, p0, v1}, Ln4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;I)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 459
    .line 460
    .line 461
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->q:Landroid/widget/TextView;

    .line 462
    .line 463
    new-instance v0, Ln4/f;

    .line 464
    .line 465
    const/4 v1, 0x5

    .line 466
    invoke-direct {v0, p0, v1}, Ln4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;I)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 470
    .line 471
    .line 472
    iget-object p1, v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->k:Landroid/widget/TextView;

    .line 473
    .line 474
    new-instance v0, Lb4/j;

    .line 475
    .line 476
    invoke-direct {v0, p0, v1}, Lb4/j;-><init>(Ljava/lang/Object;I)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 480
    .line 481
    .line 482
    return-void
.end method

.method public final onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBannerAd:I

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/facebook/ads/NativeAdLayout;

    .line 15
    .line 16
    invoke-virtual {v0, p0, v1}, Lcom/personal/sdk/FlowManage;->showOnResumeBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
