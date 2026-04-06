.class public Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic t:I


# instance fields
.field public j:Landroid/widget/ProgressBar;

.field public k:Landroid/widget/ImageView;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/ImageView;

.field public p:J

.field public q:Landroid/widget/RelativeLayout;

.field public r:Ljava/util/ArrayList;

.field public s:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->l:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->m:Ljava/lang/String;

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->p:J

    .line 13
    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 20
    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->s:Ljava/util/ArrayList;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 2

    .line 1
    new-instance v0, Lo3/x;

    .line 2
    .line 3
    const/16 v1, 0x13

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
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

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
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->colorSub:I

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
    new-instance v1, Lq/a;

    .line 52
    .line 53
    const/16 v2, 0x8

    .line 54
    .line 55
    invoke-direct {v1, p0, v2}, Lq/a;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 59
    .line 60
    .line 61
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->activity_no_live_streaming:I

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    move-object v3, v0

    .line 77
    check-cast v3, Lcom/facebook/ads/NativeAdLayout;

    .line 78
    .line 79
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 80
    .line 81
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    move-object v4, v0

    .line 86
    check-cast v4, Landroid/widget/ImageView;

    .line 87
    .line 88
    const/4 v5, 0x0

    .line 89
    sget v6, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 90
    .line 91
    move-object v2, p0

    .line 92
    invoke-virtual/range {v1 .. v6}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 93
    .line 94
    .line 95
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivMoreAppBanner:I

    .line 96
    .line 97
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Landroid/widget/ImageView;

    .line 102
    .line 103
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->k:Landroid/widget/ImageView;

    .line 104
    .line 105
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->probar:I

    .line 106
    .line 107
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Landroid/widget/ProgressBar;

    .line 112
    .line 113
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->j:Landroid/widget/ProgressBar;

    .line 114
    .line 115
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->titlename:I

    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Landroid/widget/TextView;

    .line 122
    .line 123
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->n:Landroid/widget/TextView;

    .line 124
    .line 125
    new-instance v0, Ljava/util/ArrayList;

    .line 126
    .line 127
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 128
    .line 129
    .line 130
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 131
    .line 132
    new-instance v0, Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 135
    .line 136
    .line 137
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->s:Ljava/util/ArrayList;

    .line 138
    .line 139
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 140
    .line 141
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Landroid/widget/ImageView;

    .line 146
    .line 147
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->o:Landroid/widget/ImageView;

    .line 148
    .line 149
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 150
    .line 151
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 156
    .line 157
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->q:Landroid/widget/RelativeLayout;

    .line 158
    .line 159
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 160
    .line 161
    const/4 v1, 0x0

    .line 162
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    const/4 v3, 0x4

    .line 171
    if-ne v0, p1, :cond_3

    .line 172
    .line 173
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 174
    .line 175
    if-eqz p1, :cond_3

    .line 176
    .line 177
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-nez p1, :cond_3

    .line 182
    .line 183
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->q:Landroid/widget/RelativeLayout;

    .line 184
    .line 185
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 186
    .line 187
    .line 188
    :cond_0
    :goto_0
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 189
    .line 190
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    if-ge p1, v3, :cond_2

    .line 195
    .line 196
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 197
    .line 198
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    move v4, v1

    .line 203
    :cond_1
    if-ge v4, v0, :cond_0

    .line 204
    .line 205
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    add-int/lit8 v4, v4, 0x1

    .line 210
    .line 211
    check-cast v5, Lcom/personal/sdk/AnimationViewModel;

    .line 212
    .line 213
    iget-object v6, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 214
    .line 215
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    iget-object v5, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 219
    .line 220
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    if-lt v5, v3, :cond_1

    .line 225
    .line 226
    goto :goto_0

    .line 227
    :cond_2
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 228
    .line 229
    invoke-static {p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 230
    .line 231
    .line 232
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->s:Ljava/util/ArrayList;

    .line 233
    .line 234
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 235
    .line 236
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 254
    .line 255
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->o:Landroid/widget/ImageView;

    .line 264
    .line 265
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 266
    .line 267
    .line 268
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->o:Landroid/widget/ImageView;

    .line 269
    .line 270
    new-instance v0, Lb4/b;

    .line 271
    .line 272
    const/16 v3, 0xa

    .line 273
    .line 274
    invoke-direct {v0, p0, v3, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 278
    .line 279
    .line 280
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->s:Ljava/util/ArrayList;

    .line 281
    .line 282
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    goto :goto_1

    .line 286
    :cond_3
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->q:Landroid/widget/RelativeLayout;

    .line 287
    .line 288
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 289
    .line 290
    .line 291
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    if-eqz p1, :cond_4

    .line 300
    .line 301
    new-instance p1, Ljava/lang/StringBuilder;

    .line 302
    .line 303
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    const-string v1, "league_name"

    .line 315
    .line 316
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    const-string v0, ""

    .line 324
    .line 325
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    iput-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->l:Ljava/lang/String;

    .line 333
    .line 334
    new-instance p1, Ljava/lang/StringBuilder;

    .line 335
    .line 336
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    const-string v3, "league_banner"

    .line 348
    .line 349
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    iput-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->m:Ljava/lang/String;

    .line 364
    .line 365
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->n:Landroid/widget/TextView;

    .line 366
    .line 367
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->l:Ljava/lang/String;

    .line 368
    .line 369
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 370
    .line 371
    .line 372
    :cond_4
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->m:Ljava/lang/String;

    .line 373
    .line 374
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 375
    .line 376
    .line 377
    move-result p1

    .line 378
    if-nez p1, :cond_5

    .line 379
    .line 380
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 381
    .line 382
    .line 383
    move-result-object p1

    .line 384
    invoke-virtual {p1, p0}, Ly0/o;->c(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/p;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->m:Ljava/lang/String;

    .line 389
    .line 390
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 391
    .line 392
    .line 393
    move-result-object p1

    .line 394
    new-instance v0, Lz3/h;

    .line 395
    .line 396
    const/4 v1, 0x1

    .line 397
    invoke-direct {v0, p0, v1}, Lz3/h;-><init>(Landroid/app/Activity;I)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->z(Lb1/f;)Lcom/bumptech/glide/m;

    .line 401
    .line 402
    .line 403
    move-result-object p1

    .line 404
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->k:Landroid/widget/ImageView;

    .line 405
    .line 406
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 407
    .line 408
    .line 409
    goto :goto_2

    .line 410
    :cond_5
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->j:Landroid/widget/ProgressBar;

    .line 411
    .line 412
    const/16 v0, 0x8

    .line 413
    .line 414
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 415
    .line 416
    .line 417
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 418
    .line 419
    .line 420
    move-result-object p1

    .line 421
    invoke-virtual {p1, p0}, Ly0/o;->c(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/p;

    .line 422
    .line 423
    .line 424
    move-result-object p1

    .line 425
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->dk_no_more_banner:I

    .line 426
    .line 427
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 432
    .line 433
    .line 434
    move-result-object p1

    .line 435
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->k:Landroid/widget/ImageView;

    .line 436
    .line 437
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 438
    .line 439
    .line 440
    :goto_2
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_continue:I

    .line 441
    .line 442
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 443
    .line 444
    .line 445
    move-result-object p1

    .line 446
    new-instance v0, Lz3/k;

    .line 447
    .line 448
    const/4 v1, 0x0

    .line 449
    invoke-direct {v0, p0, v1}, Lz3/k;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;I)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 453
    .line 454
    .line 455
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->backapp:I

    .line 456
    .line 457
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 458
    .line 459
    .line 460
    move-result-object p1

    .line 461
    new-instance v0, Lz3/k;

    .line 462
    .line 463
    const/4 v1, 0x1

    .line 464
    invoke-direct {v0, p0, v1}, Lz3/k;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;I)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 468
    .line 469
    .line 470
    return-void
.end method

.method public final onResume()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    move-object v2, v1

    .line 15
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 16
    .line 17
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    move-object v3, v1

    .line 24
    check-cast v3, Landroid/widget/ImageView;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 28
    .line 29
    move-object v1, p0

    .line 30
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showOnResumeNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
