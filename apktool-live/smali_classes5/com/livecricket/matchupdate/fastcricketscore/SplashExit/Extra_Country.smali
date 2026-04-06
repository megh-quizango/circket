.class public Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->l:Ljava/lang/String;

    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->p:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 2

    .line 1
    new-instance v0, Ln4/a;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1}, Ln4/a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialBackView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 8
    .line 9
    .line 10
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
    const/16 v2, 0x16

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
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->activity_country:I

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
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->rvList:I

    .line 96
    .line 97
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 102
    .line 103
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 104
    .line 105
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    invoke-direct {v1, p0, p1, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 112
    .line 113
    .line 114
    new-instance v0, Ljava/util/ArrayList;

    .line 115
    .line 116
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 117
    .line 118
    .line 119
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 120
    .line 121
    new-instance v0, Lp4/d;

    .line 122
    .line 123
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 124
    .line 125
    .line 126
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_usa:I

    .line 127
    .line 128
    iput v1, v0, Lp4/d;->a:I

    .line 129
    .line 130
    const-string v1, "USA"

    .line 131
    .line 132
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 133
    .line 134
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 135
    .line 136
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    new-instance v0, Lp4/d;

    .line 142
    .line 143
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 144
    .line 145
    .line 146
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_germany:I

    .line 147
    .line 148
    iput v1, v0, Lp4/d;->a:I

    .line 149
    .line 150
    const-string v1, "Germany"

    .line 151
    .line 152
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 153
    .line 154
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 155
    .line 156
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    new-instance v0, Lp4/d;

    .line 162
    .line 163
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 164
    .line 165
    .line 166
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_india:I

    .line 167
    .line 168
    iput v1, v0, Lp4/d;->a:I

    .line 169
    .line 170
    const-string v1, "India"

    .line 171
    .line 172
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 173
    .line 174
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 175
    .line 176
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 177
    .line 178
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    new-instance v0, Lp4/d;

    .line 182
    .line 183
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 184
    .line 185
    .line 186
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_france:I

    .line 187
    .line 188
    iput v1, v0, Lp4/d;->a:I

    .line 189
    .line 190
    const-string v1, "France"

    .line 191
    .line 192
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 193
    .line 194
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 195
    .line 196
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 197
    .line 198
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    new-instance v0, Lp4/d;

    .line 202
    .line 203
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 204
    .line 205
    .line 206
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_russia:I

    .line 207
    .line 208
    iput v1, v0, Lp4/d;->a:I

    .line 209
    .line 210
    const-string v1, "Russia"

    .line 211
    .line 212
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 213
    .line 214
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 215
    .line 216
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 217
    .line 218
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    new-instance v0, Lp4/d;

    .line 222
    .line 223
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 224
    .line 225
    .line 226
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_china:I

    .line 227
    .line 228
    iput v1, v0, Lp4/d;->a:I

    .line 229
    .line 230
    const-string v1, "China"

    .line 231
    .line 232
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 233
    .line 234
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 235
    .line 236
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 237
    .line 238
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    new-instance v0, Lp4/d;

    .line 242
    .line 243
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 244
    .line 245
    .line 246
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_japan:I

    .line 247
    .line 248
    iput v1, v0, Lp4/d;->a:I

    .line 249
    .line 250
    const-string v1, "Japan"

    .line 251
    .line 252
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 253
    .line 254
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 255
    .line 256
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 257
    .line 258
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    new-instance v0, Lp4/d;

    .line 262
    .line 263
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 264
    .line 265
    .line 266
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_spain:I

    .line 267
    .line 268
    iput v1, v0, Lp4/d;->a:I

    .line 269
    .line 270
    const-string v1, "Spain"

    .line 271
    .line 272
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 273
    .line 274
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 275
    .line 276
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 277
    .line 278
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    new-instance v0, Lp4/d;

    .line 282
    .line 283
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 284
    .line 285
    .line 286
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_perish:I

    .line 287
    .line 288
    iput v1, v0, Lp4/d;->a:I

    .line 289
    .line 290
    const-string v1, "Perish"

    .line 291
    .line 292
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 293
    .line 294
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 295
    .line 296
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 297
    .line 298
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    new-instance v0, Lp4/d;

    .line 302
    .line 303
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 304
    .line 305
    .line 306
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_portugal:I

    .line 307
    .line 308
    iput v1, v0, Lp4/d;->a:I

    .line 309
    .line 310
    const-string v1, "Portugal"

    .line 311
    .line 312
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 313
    .line 314
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 315
    .line 316
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 317
    .line 318
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    new-instance v0, Lp4/d;

    .line 322
    .line 323
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 324
    .line 325
    .line 326
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_turki:I

    .line 327
    .line 328
    iput v1, v0, Lp4/d;->a:I

    .line 329
    .line 330
    const-string v1, "Turki"

    .line 331
    .line 332
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 333
    .line 334
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 335
    .line 336
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 337
    .line 338
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    new-instance v0, Lp4/d;

    .line 342
    .line 343
    invoke-direct {v0}, Lp4/d;-><init>()V

    .line 344
    .line 345
    .line 346
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ic_korea:I

    .line 347
    .line 348
    iput v1, v0, Lp4/d;->a:I

    .line 349
    .line 350
    const-string v1, "Korea"

    .line 351
    .line 352
    iput-object v1, v0, Lp4/d;->b:Ljava/lang/String;

    .line 353
    .line 354
    iput-boolean v3, v0, Lp4/d;->c:Z

    .line 355
    .line 356
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 357
    .line 358
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    new-instance v0, Lo4/d;

    .line 362
    .line 363
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->k:Ljava/util/ArrayList;

    .line 364
    .line 365
    new-instance v4, Ln4/a;

    .line 366
    .line 367
    invoke-direct {v4, p0, v5}, Ln4/a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;I)V

    .line 368
    .line 369
    .line 370
    invoke-direct {v0, p0, v1, v4}, Lo4/d;-><init>(Landroid/app/Activity;Ljava/util/ArrayList;Lo4/c;)V

    .line 371
    .line 372
    .line 373
    iget-object v1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 374
    .line 375
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 376
    .line 377
    .line 378
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivContinueBtn:I

    .line 379
    .line 380
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    new-instance v1, Lb4/a;

    .line 385
    .line 386
    const/4 v4, 0x2

    .line 387
    invoke-direct {v1, p0, v4}, Lb4/a;-><init>(Ljava/lang/Object;I)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 391
    .line 392
    .line 393
    new-instance v0, Ljava/util/ArrayList;

    .line 394
    .line 395
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 396
    .line 397
    .line 398
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 399
    .line 400
    new-instance v0, Ljava/util/ArrayList;

    .line 401
    .line 402
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 403
    .line 404
    .line 405
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->n:Ljava/util/ArrayList;

    .line 406
    .line 407
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 408
    .line 409
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    check-cast v0, Landroid/widget/ImageView;

    .line 414
    .line 415
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->o:Landroid/widget/ImageView;

    .line 416
    .line 417
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 418
    .line 419
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 424
    .line 425
    iput-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->q:Landroid/widget/RelativeLayout;

    .line 426
    .line 427
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 428
    .line 429
    invoke-static {v0, v3}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    const/4 v1, 0x4

    .line 438
    if-ne v0, p1, :cond_3

    .line 439
    .line 440
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 441
    .line 442
    if-eqz p1, :cond_3

    .line 443
    .line 444
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 445
    .line 446
    .line 447
    move-result p1

    .line 448
    if-nez p1, :cond_3

    .line 449
    .line 450
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->q:Landroid/widget/RelativeLayout;

    .line 451
    .line 452
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 453
    .line 454
    .line 455
    :cond_0
    :goto_0
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 456
    .line 457
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 458
    .line 459
    .line 460
    move-result p1

    .line 461
    if-ge p1, v1, :cond_2

    .line 462
    .line 463
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 464
    .line 465
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 466
    .line 467
    .line 468
    move-result v0

    .line 469
    move v4, v3

    .line 470
    :cond_1
    if-ge v4, v0, :cond_0

    .line 471
    .line 472
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v5

    .line 476
    add-int/lit8 v4, v4, 0x1

    .line 477
    .line 478
    check-cast v5, Lcom/personal/sdk/AnimationViewModel;

    .line 479
    .line 480
    iget-object v6, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 481
    .line 482
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 483
    .line 484
    .line 485
    iget-object v5, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 486
    .line 487
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 488
    .line 489
    .line 490
    move-result v5

    .line 491
    if-lt v5, v1, :cond_1

    .line 492
    .line 493
    goto :goto_0

    .line 494
    :cond_2
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 495
    .line 496
    invoke-static {p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 497
    .line 498
    .line 499
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->n:Ljava/util/ArrayList;

    .line 500
    .line 501
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 502
    .line 503
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 504
    .line 505
    .line 506
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 507
    .line 508
    .line 509
    move-result-object p1

    .line 510
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 511
    .line 512
    .line 513
    move-result-object p1

    .line 514
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 515
    .line 516
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 521
    .line 522
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 527
    .line 528
    .line 529
    move-result-object p1

    .line 530
    iget-object v0, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->o:Landroid/widget/ImageView;

    .line 531
    .line 532
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 533
    .line 534
    .line 535
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->o:Landroid/widget/ImageView;

    .line 536
    .line 537
    new-instance v0, Lb4/b;

    .line 538
    .line 539
    const/4 v1, 0x3

    .line 540
    invoke-direct {v0, p0, v1, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 544
    .line 545
    .line 546
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->n:Ljava/util/ArrayList;

    .line 547
    .line 548
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    return-void

    .line 552
    :cond_3
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->q:Landroid/widget/RelativeLayout;

    .line 553
    .line 554
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 555
    .line 556
    .line 557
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
