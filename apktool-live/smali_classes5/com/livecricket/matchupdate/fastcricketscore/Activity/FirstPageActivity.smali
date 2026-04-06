.class public final Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic o:I


# instance fields
.field public j:Ljava/util/ArrayList;

.field public k:Ljava/util/ArrayList;

.field public l:Landroid/widget/ImageView;

.field public m:J

.field public n:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->m:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 2

    .line 1
    new-instance v0, Lo3/x;

    .line 2
    .line 3
    const/16 v1, 0x12

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialBackView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 9

    .line 1
    invoke-super/range {p0 .. p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/high16 v2, -0x80000000

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/high16 v2, 0x4000000

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Landroid/view/Window;->clearFlags(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->status_bar_color:I

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    new-instance v3, Lq/a;

    .line 52
    .line 53
    const/4 v4, 0x6

    .line 54
    invoke-direct {v3, p0, v4}, Lq/a;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 58
    .line 59
    .line 60
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->activity_start:I

    .line 61
    .line 62
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 63
    .line 64
    .line 65
    new-instance v2, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 71
    .line 72
    new-instance v2, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->k:Ljava/util/ArrayList;

    .line 78
    .line 79
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 80
    .line 81
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Landroid/widget/ImageView;

    .line 86
    .line 87
    iput-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->l:Landroid/widget/ImageView;

    .line 88
    .line 89
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 90
    .line 91
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 96
    .line 97
    iput-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->n:Landroid/widget/RelativeLayout;

    .line 98
    .line 99
    sget-object v2, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 100
    .line 101
    const/4 v3, 0x0

    .line 102
    invoke-static {v2, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    const/4 v4, 0x4

    .line 111
    if-ne v2, v0, :cond_3

    .line 112
    .line 113
    sget-object v2, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 114
    .line 115
    if-eqz v2, :cond_3

    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-nez v2, :cond_3

    .line 122
    .line 123
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->n:Landroid/widget/RelativeLayout;

    .line 124
    .line 125
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 126
    .line 127
    .line 128
    :cond_0
    :goto_0
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-ge v2, v4, :cond_2

    .line 135
    .line 136
    sget-object v2, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    move v6, v3

    .line 143
    :cond_1
    if-ge v6, v5, :cond_0

    .line 144
    .line 145
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    add-int/lit8 v6, v6, 0x1

    .line 150
    .line 151
    check-cast v7, Lcom/personal/sdk/AnimationViewModel;

    .line 152
    .line 153
    iget-object v8, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 154
    .line 155
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    iget-object v7, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    if-lt v7, v4, :cond_1

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_2
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-static {v2}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 170
    .line 171
    .line 172
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->k:Ljava/util/ArrayList;

    .line 173
    .line 174
    iget-object v4, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 175
    .line 176
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-static {v2}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    iget-object v4, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    check-cast v4, Lcom/personal/sdk/AnimationViewModel;

    .line 194
    .line 195
    invoke-virtual {v4}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    invoke-virtual {v2, v4}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    iget-object v4, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->l:Landroid/widget/ImageView;

    .line 204
    .line 205
    invoke-virtual {v2, v4}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 206
    .line 207
    .line 208
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->l:Landroid/widget/ImageView;

    .line 209
    .line 210
    new-instance v4, Lb4/b;

    .line 211
    .line 212
    const/4 v5, 0x7

    .line 213
    invoke-direct {v4, p0, v5, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v2, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 217
    .line 218
    .line 219
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->k:Ljava/util/ArrayList;

    .line 220
    .line 221
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    goto :goto_1

    .line 225
    :cond_3
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->n:Landroid/widget/RelativeLayout;

    .line 226
    .line 227
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 228
    .line 229
    .line 230
    :goto_1
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_Fantasy_Screen:Ljava/lang/String;

    .line 231
    .line 232
    const-string v4, "0"

    .line 233
    .line 234
    invoke-static {v2, v4}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    const-string v5, "1"

    .line 239
    .line 240
    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    const/16 v6, 0x8

    .line 245
    .line 246
    if-eqz v2, :cond_4

    .line 247
    .line 248
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivFantasy:I

    .line 249
    .line 250
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 255
    .line 256
    .line 257
    goto :goto_2

    .line 258
    :cond_4
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivFantasy:I

    .line 259
    .line 260
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 265
    .line 266
    .line 267
    :goto_2
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_Live_Streaming_Status:Ljava/lang/String;

    .line 268
    .line 269
    invoke-static {v2, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-lt v2, v0, :cond_5

    .line 278
    .line 279
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->liveTv:I

    .line 280
    .line 281
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 286
    .line 287
    .line 288
    goto :goto_3

    .line 289
    :cond_5
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->liveTv:I

    .line 290
    .line 291
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 296
    .line 297
    .line 298
    :goto_3
    sget-object v2, Lcom/personal/sdk/AdConstValue;->App_Live_Streaming_Status:Ljava/lang/String;

    .line 299
    .line 300
    invoke-static {v2, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    if-lt v2, v0, :cond_6

    .line 309
    .line 310
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_Fantasy_Screen:Ljava/lang/String;

    .line 311
    .line 312
    invoke-static {v0, v4}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    invoke-virtual {v0, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    if-eqz v0, :cond_6

    .line 321
    .line 322
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ad_main2:I

    .line 323
    .line 324
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 329
    .line 330
    .line 331
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBottomBanner:I

    .line 332
    .line 333
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 338
    .line 339
    .line 340
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBottomNative:I

    .line 341
    .line 342
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 347
    .line 348
    .line 349
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container2:I

    .line 354
    .line 355
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 360
    .line 361
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img2:I

    .line 362
    .line 363
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    check-cast v3, Landroid/widget/ImageView;

    .line 368
    .line 369
    const/4 v4, 0x0

    .line 370
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 371
    .line 372
    move-object v1, p0

    .line 373
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 374
    .line 375
    .line 376
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBannerAd:I

    .line 381
    .line 382
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 387
    .line 388
    invoke-virtual {v0, p0, v2}, Lcom/personal/sdk/FlowManage;->showBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 389
    .line 390
    .line 391
    goto :goto_4

    .line 392
    :cond_6
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ad_main2:I

    .line 393
    .line 394
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 399
    .line 400
    .line 401
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBottomBanner:I

    .line 402
    .line 403
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 408
    .line 409
    .line 410
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBottomNative:I

    .line 411
    .line 412
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 417
    .line 418
    .line 419
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 424
    .line 425
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 430
    .line 431
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 432
    .line 433
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 434
    .line 435
    .line 436
    move-result-object v3

    .line 437
    check-cast v3, Landroid/widget/ImageView;

    .line 438
    .line 439
    const/4 v4, 0x0

    .line 440
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 441
    .line 442
    move-object v1, p0

    .line 443
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 444
    .line 445
    .line 446
    :goto_4
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->liveTv:I

    .line 447
    .line 448
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    new-instance v2, Lz3/b;

    .line 453
    .line 454
    const/4 v3, 0x0

    .line 455
    invoke-direct {v2, p0, v3}, Lz3/b;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;I)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 459
    .line 460
    .line 461
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->livescore:I

    .line 462
    .line 463
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    new-instance v2, Lz3/b;

    .line 468
    .line 469
    const/4 v3, 0x1

    .line 470
    invoke-direct {v2, p0, v3}, Lz3/b;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;I)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 474
    .line 475
    .line 476
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivFantasy:I

    .line 477
    .line 478
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    new-instance v2, Lz3/b;

    .line 483
    .line 484
    const/4 v3, 0x2

    .line 485
    invoke-direct {v2, p0, v3}, Lz3/b;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;I)V

    .line 486
    .line 487
    .line 488
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 489
    .line 490
    .line 491
    return-void
.end method

.method public final onResume()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_Live_Streaming_Status:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v3, 0x1

    .line 16
    const/16 v4, 0x8

    .line 17
    .line 18
    if-lt v0, v3, :cond_0

    .line 19
    .line 20
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_Fantasy_Screen:Ljava/lang/String;

    .line 21
    .line 22
    const-string v3, "0"

    .line 23
    .line 24
    invoke-static {v0, v3}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v3, "1"

    .line 29
    .line 30
    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ad_main2:I

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBottomBanner:I

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBottomNative:I

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container2:I

    .line 68
    .line 69
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 74
    .line 75
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img2:I

    .line 76
    .line 77
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Landroid/widget/ImageView;

    .line 82
    .line 83
    const/4 v4, 0x0

    .line 84
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 85
    .line 86
    move-object v1, p0

    .line 87
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showOnResumeNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 88
    .line 89
    .line 90
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBannerAd:I

    .line 95
    .line 96
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 101
    .line 102
    invoke-virtual {v0, p0, v2}, Lcom/personal/sdk/FlowManage;->showOnResumeBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_0
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ad_main2:I

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 113
    .line 114
    .line 115
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBottomBanner:I

    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 122
    .line 123
    .line 124
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBottomNative:I

    .line 125
    .line 126
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 131
    .line 132
    .line 133
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 138
    .line 139
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 144
    .line 145
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 146
    .line 147
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Landroid/widget/ImageView;

    .line 152
    .line 153
    const/4 v4, 0x0

    .line 154
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 155
    .line 156
    move-object v1, p0

    .line 157
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showOnResumeNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 158
    .line 159
    .line 160
    return-void
.end method
