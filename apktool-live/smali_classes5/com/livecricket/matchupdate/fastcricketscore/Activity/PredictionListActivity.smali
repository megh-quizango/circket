.class public Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic t:I


# instance fields
.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Landroid/widget/TextView;

.field public m:Landroidx/recyclerview/widget/RecyclerView;

.field public n:Landroid/widget/TextView;

.field public o:Ljava/util/ArrayList;

.field public p:Ljava/util/ArrayList;

.field public q:Landroid/widget/ImageView;

.field public r:J

.field public s:Landroid/widget/RelativeLayout;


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
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->r:J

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
    const/16 v1, 0x14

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
    const/16 v2, 0x9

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
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->don_activity_prediction_list:I

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 64
    .line 65
    .line 66
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Extra_App_Ads:Ljava/lang/String;

    .line 67
    .line 68
    const-string v1, ""

    .line 69
    .line 70
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, "3"

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/16 v1, 0x8

    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    if-eqz v0, :cond_0

    .line 84
    .line 85
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->frame_banner:I

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBannerAd:I

    .line 99
    .line 100
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    check-cast v3, Lcom/facebook/ads/NativeAdLayout;

    .line 105
    .line 106
    invoke-virtual {v0, p0, v3}, Lcom/personal/sdk/FlowManage;->showBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_0
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->frame_banner:I

    .line 111
    .line 112
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    :goto_0
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->img_back:I

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    new-instance v3, Lb4/a;

    .line 126
    .line 127
    const/16 v4, 0xa

    .line 128
    .line 129
    invoke-direct {v3, p0, v4}, Lb4/a;-><init>(Ljava/lang/Object;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const-string v3, "prediction_list"

    .line 140
    .line 141
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->j:Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    const-string v3, "prediction_title"

    .line 152
    .line 153
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->k:Ljava/lang/String;

    .line 158
    .line 159
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->txt_title:I

    .line 160
    .line 161
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Landroid/widget/TextView;

    .line 166
    .line 167
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->l:Landroid/widget/TextView;

    .line 168
    .line 169
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->predictionRecyclerView:I

    .line 170
    .line 171
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 176
    .line 177
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 178
    .line 179
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->placeHolder:I

    .line 180
    .line 181
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Landroid/widget/TextView;

    .line 186
    .line 187
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->n:Landroid/widget/TextView;

    .line 188
    .line 189
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->l:Landroid/widget/TextView;

    .line 190
    .line 191
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->k:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->j:Ljava/lang/String;

    .line 197
    .line 198
    const-string v3, ","

    .line 199
    .line 200
    invoke-virtual {v0, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 205
    .line 206
    new-instance v4, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 207
    .line 208
    invoke-direct {v4, p0, p1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v3, v4}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 212
    .line 213
    .line 214
    array-length v3, v0

    .line 215
    if-eqz v3, :cond_1

    .line 216
    .line 217
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->n:Landroid/widget/TextView;

    .line 218
    .line 219
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 220
    .line 221
    .line 222
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 223
    .line 224
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 225
    .line 226
    .line 227
    new-instance v1, La4/k;

    .line 228
    .line 229
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->k:Ljava/lang/String;

    .line 230
    .line 231
    invoke-direct {v1, p0, v0, v3}, La4/k;-><init>(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    new-instance v0, La4/e;

    .line 235
    .line 236
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 237
    .line 238
    .line 239
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->don_item_facebook_native_ad_outline:I

    .line 240
    .line 241
    iput v3, v0, La4/e;->b:I

    .line 242
    .line 243
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ad_container:I

    .line 244
    .line 245
    iput v3, v0, La4/e;->c:I

    .line 246
    .line 247
    const/4 v3, 0x2

    .line 248
    iput v3, v0, La4/e;->a:I

    .line 249
    .line 250
    new-instance v3, La4/f;

    .line 251
    .line 252
    invoke-direct {v3, v1}, La4/m;-><init>(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 253
    .line 254
    .line 255
    sput-object v0, La4/f;->b:La4/e;

    .line 256
    .line 257
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 258
    .line 259
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 260
    .line 261
    .line 262
    goto :goto_1

    .line 263
    :cond_1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->n:Landroid/widget/TextView;

    .line 264
    .line 265
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 266
    .line 267
    .line 268
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 269
    .line 270
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 271
    .line 272
    .line 273
    :goto_1
    new-instance v0, Ljava/util/ArrayList;

    .line 274
    .line 275
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 276
    .line 277
    .line 278
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 279
    .line 280
    new-instance v0, Ljava/util/ArrayList;

    .line 281
    .line 282
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 283
    .line 284
    .line 285
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->p:Ljava/util/ArrayList;

    .line 286
    .line 287
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 288
    .line 289
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    check-cast v0, Landroid/widget/ImageView;

    .line 294
    .line 295
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->q:Landroid/widget/ImageView;

    .line 296
    .line 297
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 298
    .line 299
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 304
    .line 305
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->s:Landroid/widget/RelativeLayout;

    .line 306
    .line 307
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 308
    .line 309
    invoke-static {v0, v2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    const/4 v1, 0x4

    .line 318
    if-ne v0, p1, :cond_5

    .line 319
    .line 320
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 321
    .line 322
    if-eqz p1, :cond_5

    .line 323
    .line 324
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    if-nez p1, :cond_5

    .line 329
    .line 330
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->s:Landroid/widget/RelativeLayout;

    .line 331
    .line 332
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 333
    .line 334
    .line 335
    :cond_2
    :goto_2
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 336
    .line 337
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 338
    .line 339
    .line 340
    move-result p1

    .line 341
    if-ge p1, v1, :cond_4

    .line 342
    .line 343
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 344
    .line 345
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    move v3, v2

    .line 350
    :cond_3
    if-ge v3, v0, :cond_2

    .line 351
    .line 352
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    add-int/lit8 v3, v3, 0x1

    .line 357
    .line 358
    check-cast v4, Lcom/personal/sdk/AnimationViewModel;

    .line 359
    .line 360
    iget-object v5, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 361
    .line 362
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    iget-object v4, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 366
    .line 367
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 368
    .line 369
    .line 370
    move-result v4

    .line 371
    if-lt v4, v1, :cond_3

    .line 372
    .line 373
    goto :goto_2

    .line 374
    :cond_4
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 375
    .line 376
    invoke-static {p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 377
    .line 378
    .line 379
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->p:Ljava/util/ArrayList;

    .line 380
    .line 381
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 382
    .line 383
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 384
    .line 385
    .line 386
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 391
    .line 392
    .line 393
    move-result-object p1

    .line 394
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 395
    .line 396
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 401
    .line 402
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->q:Landroid/widget/ImageView;

    .line 411
    .line 412
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 413
    .line 414
    .line 415
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->q:Landroid/widget/ImageView;

    .line 416
    .line 417
    new-instance v0, Lb4/b;

    .line 418
    .line 419
    const/16 v1, 0xb

    .line 420
    .line 421
    invoke-direct {v0, p0, v1, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 425
    .line 426
    .line 427
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->p:Ljava/util/ArrayList;

    .line 428
    .line 429
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    return-void

    .line 433
    :cond_5
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->s:Landroid/widget/RelativeLayout;

    .line 434
    .line 435
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 436
    .line 437
    .line 438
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
