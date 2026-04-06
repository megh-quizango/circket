.class public Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;
    }
.end annotation


# static fields
.field public static final synthetic r:I


# instance fields
.field public j:Landroidx/recyclerview/widget/RecyclerView;

.field public k:Ljava/util/ArrayList;

.field public l:Ljava/lang/String;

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
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->l:Ljava/lang/String;

    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->p:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 1

    .line 1
    new-instance v0, Ln4/j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ln4/j;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialBackView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 7
    .line 8
    .line 9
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
    const/16 v2, 0x1b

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
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->activity_select_tournament:I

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
    new-instance v0, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->k:Ljava/util/ArrayList;

    .line 101
    .line 102
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->rvList:I

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 109
    .line 110
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 111
    .line 112
    new-instance v1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 113
    .line 114
    const/4 v3, 0x2

    .line 115
    invoke-direct {v1, p0, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 119
    .line 120
    .line 121
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Cricket_Tournament:Ljava/lang/String;

    .line 122
    .line 123
    const-string v1, ""

    .line 124
    .line 125
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    const/4 v3, 0x0

    .line 134
    if-nez v1, :cond_1

    .line 135
    .line 136
    const-string v1, ","

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    move v1, v3

    .line 147
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-ge v1, v4, :cond_0

    .line 152
    .line 153
    new-instance v4, Lp4/d;

    .line 154
    .line 155
    invoke-direct {v4}, Lp4/d;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    check-cast v5, Ljava/lang/String;

    .line 163
    .line 164
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    iput-object v5, v4, Lp4/d;->b:Ljava/lang/String;

    .line 169
    .line 170
    iput-boolean v3, v4, Lp4/d;->c:Z

    .line 171
    .line 172
    iget-object v5, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->k:Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    add-int/lit8 v1, v1, 0x1

    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_0
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;

    .line 181
    .line 182
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->k:Ljava/util/ArrayList;

    .line 183
    .line 184
    new-instance v4, Ln4/j;

    .line 185
    .line 186
    invoke-direct {v4, p0}, Ln4/j;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;)V

    .line 187
    .line 188
    .line 189
    invoke-direct {v0, p0, p0, v1, v4}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;Landroid/app/Activity;Ljava/util/List;Ln4/k;)V

    .line 190
    .line 191
    .line 192
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 193
    .line 194
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 195
    .line 196
    .line 197
    :cond_1
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivContinueBtn:I

    .line 198
    .line 199
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    new-instance v1, Lb4/a;

    .line 204
    .line 205
    const/4 v4, 0x5

    .line 206
    invoke-direct {v1, p0, v4}, Lb4/a;-><init>(Ljava/lang/Object;I)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 210
    .line 211
    .line 212
    new-instance v0, Ljava/util/ArrayList;

    .line 213
    .line 214
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 215
    .line 216
    .line 217
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 218
    .line 219
    new-instance v0, Ljava/util/ArrayList;

    .line 220
    .line 221
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 222
    .line 223
    .line 224
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->n:Ljava/util/ArrayList;

    .line 225
    .line 226
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 227
    .line 228
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    check-cast v0, Landroid/widget/ImageView;

    .line 233
    .line 234
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->o:Landroid/widget/ImageView;

    .line 235
    .line 236
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 237
    .line 238
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 243
    .line 244
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->q:Landroid/widget/RelativeLayout;

    .line 245
    .line 246
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 247
    .line 248
    invoke-static {v0, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    const/4 v1, 0x4

    .line 257
    if-ne v0, p1, :cond_5

    .line 258
    .line 259
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 260
    .line 261
    if-eqz p1, :cond_5

    .line 262
    .line 263
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    if-nez p1, :cond_5

    .line 268
    .line 269
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->q:Landroid/widget/RelativeLayout;

    .line 270
    .line 271
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 272
    .line 273
    .line 274
    :cond_2
    :goto_1
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 275
    .line 276
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 277
    .line 278
    .line 279
    move-result p1

    .line 280
    if-ge p1, v1, :cond_4

    .line 281
    .line 282
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 283
    .line 284
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    move v4, v3

    .line 289
    :cond_3
    if-ge v4, v0, :cond_2

    .line 290
    .line 291
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v5

    .line 295
    add-int/lit8 v4, v4, 0x1

    .line 296
    .line 297
    check-cast v5, Lcom/personal/sdk/AnimationViewModel;

    .line 298
    .line 299
    iget-object v6, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 300
    .line 301
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    iget-object v5, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 305
    .line 306
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 307
    .line 308
    .line 309
    move-result v5

    .line 310
    if-lt v5, v1, :cond_3

    .line 311
    .line 312
    goto :goto_1

    .line 313
    :cond_4
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 314
    .line 315
    invoke-static {p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 316
    .line 317
    .line 318
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->n:Ljava/util/ArrayList;

    .line 319
    .line 320
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 321
    .line 322
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 323
    .line 324
    .line 325
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 334
    .line 335
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 340
    .line 341
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->o:Landroid/widget/ImageView;

    .line 350
    .line 351
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 352
    .line 353
    .line 354
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->o:Landroid/widget/ImageView;

    .line 355
    .line 356
    new-instance v0, Lb4/b;

    .line 357
    .line 358
    const/4 v1, 0x5

    .line 359
    invoke-direct {v0, p0, v1, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 363
    .line 364
    .line 365
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->n:Ljava/util/ArrayList;

    .line 366
    .line 367
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    return-void

    .line 371
    :cond_5
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->q:Landroid/widget/RelativeLayout;

    .line 372
    .line 373
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 374
    .line 375
    .line 376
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
