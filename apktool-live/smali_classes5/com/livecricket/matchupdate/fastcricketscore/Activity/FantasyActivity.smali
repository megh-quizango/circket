.class public Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic r:I


# instance fields
.field public j:Landroidx/recyclerview/widget/RecyclerView;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/ProgressBar;

.field public m:Ljava/util/ArrayList;

.field public n:Ljava/util/ArrayList;

.field public o:Landroid/widget/ImageView;

.field public p:J

.field public q:Landroid/widget/RelativeLayout;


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
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->p:J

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
    const/16 v1, 0xb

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
    .locals 6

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
    const/4 v2, 0x5

    .line 54
    invoke-direct {v1, p0, v2}, Lq/a;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 58
    .line 59
    .line 60
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->don_activity_fantasy:I

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 63
    .line 64
    .line 65
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Extra_App_Ads:Ljava/lang/String;

    .line 66
    .line 67
    const-string v1, ""

    .line 68
    .line 69
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v1, "3"

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    const/16 v1, 0x8

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    if-eqz v0, :cond_0

    .line 83
    .line 84
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->frame_banner:I

    .line 85
    .line 86
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 91
    .line 92
    .line 93
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBannerAd:I

    .line 98
    .line 99
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Lcom/facebook/ads/NativeAdLayout;

    .line 104
    .line 105
    invoke-virtual {v0, p0, v3}, Lcom/personal/sdk/FlowManage;->showBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_0
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->frame_banner:I

    .line 110
    .line 111
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 116
    .line 117
    .line 118
    :goto_0
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivBack:I

    .line 119
    .line 120
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    new-instance v3, Lb4/a;

    .line 125
    .line 126
    const/16 v4, 0x9

    .line 127
    .line 128
    invoke-direct {v3, p0, v4}, Lb4/a;-><init>(Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 132
    .line 133
    .line 134
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->predictionRecyclerView:I

    .line 135
    .line 136
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 141
    .line 142
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 143
    .line 144
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->placeHolder:I

    .line 145
    .line 146
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Landroid/widget/TextView;

    .line 151
    .line 152
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->k:Landroid/widget/TextView;

    .line 153
    .line 154
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->progress_circular:I

    .line 155
    .line 156
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Landroid/widget/ProgressBar;

    .line 161
    .line 162
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->l:Landroid/widget/ProgressBar;

    .line 163
    .line 164
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 165
    .line 166
    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 167
    .line 168
    invoke-direct {v3, p0, p1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->l:Landroid/widget/ProgressBar;

    .line 175
    .line 176
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 177
    .line 178
    .line 179
    :try_start_0
    invoke-static {}, Lcom/livecricket/matchupdate/fastcricketscore/Service/ApiServicesFantasy;->getPrediction()Lg8/l;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    new-instance v3, Lz3/a;

    .line 184
    .line 185
    invoke-direct {v3, p0}, Lz3/a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, v3}, Lg8/l;->subscribeWith(Lg8/r;)Lg8/r;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :catch_0
    move-exception v0

    .line 193
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->l:Landroid/widget/ProgressBar;

    .line 197
    .line 198
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 199
    .line 200
    .line 201
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->k:Landroid/widget/TextView;

    .line 202
    .line 203
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 204
    .line 205
    .line 206
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 207
    .line 208
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 209
    .line 210
    .line 211
    :goto_1
    new-instance v0, Ljava/util/ArrayList;

    .line 212
    .line 213
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 214
    .line 215
    .line 216
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 217
    .line 218
    new-instance v0, Ljava/util/ArrayList;

    .line 219
    .line 220
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 221
    .line 222
    .line 223
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->n:Ljava/util/ArrayList;

    .line 224
    .line 225
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 226
    .line 227
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    check-cast v0, Landroid/widget/ImageView;

    .line 232
    .line 233
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->o:Landroid/widget/ImageView;

    .line 234
    .line 235
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 236
    .line 237
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 242
    .line 243
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->q:Landroid/widget/RelativeLayout;

    .line 244
    .line 245
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 246
    .line 247
    invoke-static {v0, v2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    const/4 v1, 0x4

    .line 256
    if-ne v0, p1, :cond_4

    .line 257
    .line 258
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 259
    .line 260
    if-eqz p1, :cond_4

    .line 261
    .line 262
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 263
    .line 264
    .line 265
    move-result p1

    .line 266
    if-nez p1, :cond_4

    .line 267
    .line 268
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->q:Landroid/widget/RelativeLayout;

    .line 269
    .line 270
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 271
    .line 272
    .line 273
    :cond_1
    :goto_2
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 274
    .line 275
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 276
    .line 277
    .line 278
    move-result p1

    .line 279
    if-ge p1, v1, :cond_3

    .line 280
    .line 281
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 282
    .line 283
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    move v3, v2

    .line 288
    :cond_2
    if-ge v3, v0, :cond_1

    .line 289
    .line 290
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    add-int/lit8 v3, v3, 0x1

    .line 295
    .line 296
    check-cast v4, Lcom/personal/sdk/AnimationViewModel;

    .line 297
    .line 298
    iget-object v5, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 299
    .line 300
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    iget-object v4, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 304
    .line 305
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 306
    .line 307
    .line 308
    move-result v4

    .line 309
    if-lt v4, v1, :cond_2

    .line 310
    .line 311
    goto :goto_2

    .line 312
    :cond_3
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 313
    .line 314
    invoke-static {p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 315
    .line 316
    .line 317
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->n:Ljava/util/ArrayList;

    .line 318
    .line 319
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 320
    .line 321
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 333
    .line 334
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 339
    .line 340
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->o:Landroid/widget/ImageView;

    .line 349
    .line 350
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 351
    .line 352
    .line 353
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->o:Landroid/widget/ImageView;

    .line 354
    .line 355
    new-instance v0, Lb4/b;

    .line 356
    .line 357
    const/4 v1, 0x6

    .line 358
    invoke-direct {v0, p0, v1, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 362
    .line 363
    .line 364
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->n:Ljava/util/ArrayList;

    .line 365
    .line 366
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    goto :goto_3

    .line 370
    :cond_4
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->q:Landroid/widget/RelativeLayout;

    .line 371
    .line 372
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 373
    .line 374
    .line 375
    :goto_3
    return-void
.end method

.method public final onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Extra_App_Ads:Ljava/lang/String;

    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "3"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->frame_banner:I

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBannerAd:I

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/facebook/ads/NativeAdLayout;

    .line 41
    .line 42
    invoke-virtual {v0, p0, v1}, Lcom/personal/sdk/FlowManage;->showOnResumeBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->frame_banner:I

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/16 v1, 0x8

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
