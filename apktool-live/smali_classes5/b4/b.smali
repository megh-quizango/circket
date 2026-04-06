.class public final Lb4/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILandroid/app/Activity;)V
    .locals 0

    .line 1
    iput p2, p0, Lb4/b;->j:I

    .line 2
    .line 3
    iput-object p3, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p1, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget p1, p0, Lb4/b;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 11
    .line 12
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;

    .line 13
    .line 14
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;->q:J

    .line 15
    .line 16
    sub-long/2addr v0, v2

    .line 17
    const-wide/16 v2, 0x3e8

    .line 18
    .line 19
    cmp-long v0, v0, v2

    .line 20
    .line 21
    if-gez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;->q:J

    .line 29
    .line 30
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;->n:Ljava/util/ArrayList;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v2, "http"

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;

    .line 54
    .line 55
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;->n:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    new-instance v0, Landroid/content/Intent;

    .line 72
    .line 73
    new-instance v2, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v3, "market://details?id="

    .line 76
    .line 77
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;->n:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const-string v2, "android.intent.action.VIEW"

    .line 104
    .line 105
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 109
    .line 110
    .line 111
    :goto_0
    return-void

    .line 112
    :pswitch_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 113
    .line 114
    .line 115
    move-result-wide v0

    .line 116
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 117
    .line 118
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;

    .line 119
    .line 120
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->r:J

    .line 121
    .line 122
    sub-long/2addr v0, v2

    .line 123
    const-wide/16 v2, 0x3e8

    .line 124
    .line 125
    cmp-long v0, v0, v2

    .line 126
    .line 127
    if-gez v0, :cond_2

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 131
    .line 132
    .line 133
    move-result-wide v0

    .line 134
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->r:J

    .line 135
    .line 136
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 144
    .line 145
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const-string v2, "http"

    .line 150
    .line 151
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_3

    .line 156
    .line 157
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;

    .line 160
    .line 161
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 168
    .line 169
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_3
    new-instance v0, Landroid/content/Intent;

    .line 178
    .line 179
    new-instance v2, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    const-string v3, "market://details?id="

    .line 182
    .line 183
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->o:Ljava/util/ArrayList;

    .line 187
    .line 188
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 193
    .line 194
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    const-string v2, "android.intent.action.VIEW"

    .line 210
    .line 211
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 215
    .line 216
    .line 217
    :goto_1
    return-void

    .line 218
    :pswitch_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 219
    .line 220
    .line 221
    move-result-wide v0

    .line 222
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 223
    .line 224
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;

    .line 225
    .line 226
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->p:J

    .line 227
    .line 228
    sub-long/2addr v0, v2

    .line 229
    const-wide/16 v2, 0x3e8

    .line 230
    .line 231
    cmp-long v0, v0, v2

    .line 232
    .line 233
    if-gez v0, :cond_4

    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 237
    .line 238
    .line 239
    move-result-wide v0

    .line 240
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->p:J

    .line 241
    .line 242
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 243
    .line 244
    const/4 v1, 0x0

    .line 245
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 250
    .line 251
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    const-string v2, "http"

    .line 256
    .line 257
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-eqz v0, :cond_5

    .line 262
    .line 263
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;

    .line 266
    .line 267
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 268
    .line 269
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 274
    .line 275
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    goto :goto_2

    .line 283
    :cond_5
    new-instance v0, Landroid/content/Intent;

    .line 284
    .line 285
    new-instance v2, Ljava/lang/StringBuilder;

    .line 286
    .line 287
    const-string v3, "market://details?id="

    .line 288
    .line 289
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->r:Ljava/util/ArrayList;

    .line 293
    .line 294
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 299
    .line 300
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    const-string v2, "android.intent.action.VIEW"

    .line 316
    .line 317
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 321
    .line 322
    .line 323
    :goto_2
    return-void

    .line 324
    :pswitch_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 325
    .line 326
    .line 327
    move-result-wide v0

    .line 328
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 329
    .line 330
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 331
    .line 332
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->c0:J

    .line 333
    .line 334
    sub-long/2addr v0, v2

    .line 335
    const-wide/16 v2, 0x3e8

    .line 336
    .line 337
    cmp-long v0, v0, v2

    .line 338
    .line 339
    if-gez v0, :cond_6

    .line 340
    .line 341
    goto :goto_3

    .line 342
    :cond_6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 343
    .line 344
    .line 345
    move-result-wide v0

    .line 346
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->c0:J

    .line 347
    .line 348
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 349
    .line 350
    const/4 v1, 0x0

    .line 351
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 356
    .line 357
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    const-string v2, "http"

    .line 362
    .line 363
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 364
    .line 365
    .line 366
    move-result v0

    .line 367
    if-eqz v0, :cond_7

    .line 368
    .line 369
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 370
    .line 371
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 372
    .line 373
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 374
    .line 375
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object p1

    .line 379
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 380
    .line 381
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    goto :goto_3

    .line 389
    :cond_7
    new-instance v0, Landroid/content/Intent;

    .line 390
    .line 391
    new-instance v2, Ljava/lang/StringBuilder;

    .line 392
    .line 393
    const-string v3, "market://details?id="

    .line 394
    .line 395
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 399
    .line 400
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 405
    .line 406
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    const-string v2, "android.intent.action.VIEW"

    .line 422
    .line 423
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 427
    .line 428
    .line 429
    :goto_3
    return-void

    .line 430
    :pswitch_3
    iget-object p1, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 431
    .line 432
    check-cast p1, Landroid/app/Dialog;

    .line 433
    .line 434
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 435
    .line 436
    .line 437
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 438
    .line 439
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 440
    .line 441
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 442
    .line 443
    .line 444
    return-void

    .line 445
    :pswitch_4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 446
    .line 447
    .line 448
    move-result-wide v0

    .line 449
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 450
    .line 451
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 452
    .line 453
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->m:J

    .line 454
    .line 455
    sub-long/2addr v0, v2

    .line 456
    const-wide/16 v2, 0x3e8

    .line 457
    .line 458
    cmp-long v0, v0, v2

    .line 459
    .line 460
    if-gez v0, :cond_8

    .line 461
    .line 462
    goto :goto_4

    .line 463
    :cond_8
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 464
    .line 465
    .line 466
    move-result-wide v0

    .line 467
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->m:J

    .line 468
    .line 469
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 470
    .line 471
    const/4 v1, 0x0

    .line 472
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 477
    .line 478
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    const-string v2, "http"

    .line 483
    .line 484
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    if-eqz v0, :cond_9

    .line 489
    .line 490
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 491
    .line 492
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 493
    .line 494
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 495
    .line 496
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object p1

    .line 500
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 501
    .line 502
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object p1

    .line 506
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    goto :goto_4

    .line 510
    :cond_9
    new-instance v0, Landroid/content/Intent;

    .line 511
    .line 512
    new-instance v2, Ljava/lang/StringBuilder;

    .line 513
    .line 514
    const-string v3, "market://details?id="

    .line 515
    .line 516
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->j:Ljava/util/ArrayList;

    .line 520
    .line 521
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object v1

    .line 525
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 526
    .line 527
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 528
    .line 529
    .line 530
    move-result-object v1

    .line 531
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v1

    .line 538
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 539
    .line 540
    .line 541
    move-result-object v1

    .line 542
    const-string v2, "android.intent.action.VIEW"

    .line 543
    .line 544
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 548
    .line 549
    .line 550
    :goto_4
    return-void

    .line 551
    :pswitch_5
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 552
    .line 553
    .line 554
    move-result-wide v0

    .line 555
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 556
    .line 557
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;

    .line 558
    .line 559
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->p:J

    .line 560
    .line 561
    sub-long/2addr v0, v2

    .line 562
    const-wide/16 v2, 0x3e8

    .line 563
    .line 564
    cmp-long v0, v0, v2

    .line 565
    .line 566
    if-gez v0, :cond_a

    .line 567
    .line 568
    goto :goto_5

    .line 569
    :cond_a
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 570
    .line 571
    .line 572
    move-result-wide v0

    .line 573
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->p:J

    .line 574
    .line 575
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 576
    .line 577
    const/4 v1, 0x0

    .line 578
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 583
    .line 584
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    const-string v2, "http"

    .line 589
    .line 590
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 591
    .line 592
    .line 593
    move-result v0

    .line 594
    if-eqz v0, :cond_b

    .line 595
    .line 596
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 597
    .line 598
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;

    .line 599
    .line 600
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 601
    .line 602
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 603
    .line 604
    .line 605
    move-result-object p1

    .line 606
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 607
    .line 608
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object p1

    .line 612
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 613
    .line 614
    .line 615
    goto :goto_5

    .line 616
    :cond_b
    new-instance v0, Landroid/content/Intent;

    .line 617
    .line 618
    new-instance v2, Ljava/lang/StringBuilder;

    .line 619
    .line 620
    const-string v3, "market://details?id="

    .line 621
    .line 622
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 623
    .line 624
    .line 625
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->m:Ljava/util/ArrayList;

    .line 626
    .line 627
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    move-result-object v1

    .line 631
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 632
    .line 633
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 634
    .line 635
    .line 636
    move-result-object v1

    .line 637
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 638
    .line 639
    .line 640
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v1

    .line 644
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 645
    .line 646
    .line 647
    move-result-object v1

    .line 648
    const-string v2, "android.intent.action.VIEW"

    .line 649
    .line 650
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 654
    .line 655
    .line 656
    :goto_5
    return-void

    .line 657
    :pswitch_6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 658
    .line 659
    .line 660
    move-result-wide v0

    .line 661
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 662
    .line 663
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;

    .line 664
    .line 665
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->p:J

    .line 666
    .line 667
    sub-long/2addr v0, v2

    .line 668
    const-wide/16 v2, 0x3e8

    .line 669
    .line 670
    cmp-long v0, v0, v2

    .line 671
    .line 672
    if-gez v0, :cond_c

    .line 673
    .line 674
    goto :goto_6

    .line 675
    :cond_c
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 676
    .line 677
    .line 678
    move-result-wide v0

    .line 679
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->p:J

    .line 680
    .line 681
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 682
    .line 683
    const/4 v1, 0x0

    .line 684
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object v0

    .line 688
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 689
    .line 690
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    const-string v2, "http"

    .line 695
    .line 696
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 697
    .line 698
    .line 699
    move-result v0

    .line 700
    if-eqz v0, :cond_d

    .line 701
    .line 702
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 703
    .line 704
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;

    .line 705
    .line 706
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 707
    .line 708
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object p1

    .line 712
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 713
    .line 714
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 715
    .line 716
    .line 717
    move-result-object p1

    .line 718
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 719
    .line 720
    .line 721
    goto :goto_6

    .line 722
    :cond_d
    new-instance v0, Landroid/content/Intent;

    .line 723
    .line 724
    new-instance v2, Ljava/lang/StringBuilder;

    .line 725
    .line 726
    const-string v3, "market://details?id="

    .line 727
    .line 728
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 729
    .line 730
    .line 731
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->m:Ljava/util/ArrayList;

    .line 732
    .line 733
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v1

    .line 737
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 738
    .line 739
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v1

    .line 743
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 744
    .line 745
    .line 746
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 747
    .line 748
    .line 749
    move-result-object v1

    .line 750
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 751
    .line 752
    .line 753
    move-result-object v1

    .line 754
    const-string v2, "android.intent.action.VIEW"

    .line 755
    .line 756
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 757
    .line 758
    .line 759
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 760
    .line 761
    .line 762
    :goto_6
    return-void

    .line 763
    :pswitch_7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 764
    .line 765
    .line 766
    move-result-wide v0

    .line 767
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 768
    .line 769
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;

    .line 770
    .line 771
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;->p:J

    .line 772
    .line 773
    sub-long/2addr v0, v2

    .line 774
    const-wide/16 v2, 0x3e8

    .line 775
    .line 776
    cmp-long v0, v0, v2

    .line 777
    .line 778
    if-gez v0, :cond_e

    .line 779
    .line 780
    goto :goto_7

    .line 781
    :cond_e
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 782
    .line 783
    .line 784
    move-result-wide v0

    .line 785
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;->p:J

    .line 786
    .line 787
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;->m:Ljava/util/ArrayList;

    .line 788
    .line 789
    const/4 v1, 0x0

    .line 790
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 791
    .line 792
    .line 793
    move-result-object v0

    .line 794
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 795
    .line 796
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    const-string v2, "http"

    .line 801
    .line 802
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 803
    .line 804
    .line 805
    move-result v0

    .line 806
    if-eqz v0, :cond_f

    .line 807
    .line 808
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 809
    .line 810
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;

    .line 811
    .line 812
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;->m:Ljava/util/ArrayList;

    .line 813
    .line 814
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 815
    .line 816
    .line 817
    move-result-object p1

    .line 818
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 819
    .line 820
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 821
    .line 822
    .line 823
    move-result-object p1

    .line 824
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 825
    .line 826
    .line 827
    goto :goto_7

    .line 828
    :cond_f
    new-instance v0, Landroid/content/Intent;

    .line 829
    .line 830
    new-instance v2, Ljava/lang/StringBuilder;

    .line 831
    .line 832
    const-string v3, "market://details?id="

    .line 833
    .line 834
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 835
    .line 836
    .line 837
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;->m:Ljava/util/ArrayList;

    .line 838
    .line 839
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 840
    .line 841
    .line 842
    move-result-object v1

    .line 843
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 844
    .line 845
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v1

    .line 849
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 850
    .line 851
    .line 852
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 853
    .line 854
    .line 855
    move-result-object v1

    .line 856
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    const-string v2, "android.intent.action.VIEW"

    .line 861
    .line 862
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 863
    .line 864
    .line 865
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 866
    .line 867
    .line 868
    :goto_7
    return-void

    .line 869
    :pswitch_8
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 870
    .line 871
    .line 872
    move-result-wide v0

    .line 873
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 874
    .line 875
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;

    .line 876
    .line 877
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->p:J

    .line 878
    .line 879
    sub-long/2addr v0, v2

    .line 880
    const-wide/16 v2, 0x3e8

    .line 881
    .line 882
    cmp-long v0, v0, v2

    .line 883
    .line 884
    if-gez v0, :cond_10

    .line 885
    .line 886
    goto :goto_8

    .line 887
    :cond_10
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 888
    .line 889
    .line 890
    move-result-wide v0

    .line 891
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->p:J

    .line 892
    .line 893
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 894
    .line 895
    const/4 v1, 0x0

    .line 896
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 897
    .line 898
    .line 899
    move-result-object v0

    .line 900
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 901
    .line 902
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 903
    .line 904
    .line 905
    move-result-object v0

    .line 906
    const-string v2, "http"

    .line 907
    .line 908
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 909
    .line 910
    .line 911
    move-result v0

    .line 912
    if-eqz v0, :cond_11

    .line 913
    .line 914
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 915
    .line 916
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;

    .line 917
    .line 918
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 919
    .line 920
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 921
    .line 922
    .line 923
    move-result-object p1

    .line 924
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 925
    .line 926
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 927
    .line 928
    .line 929
    move-result-object p1

    .line 930
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 931
    .line 932
    .line 933
    goto :goto_8

    .line 934
    :cond_11
    new-instance v0, Landroid/content/Intent;

    .line 935
    .line 936
    new-instance v2, Ljava/lang/StringBuilder;

    .line 937
    .line 938
    const-string v3, "market://details?id="

    .line 939
    .line 940
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 941
    .line 942
    .line 943
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->m:Ljava/util/ArrayList;

    .line 944
    .line 945
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 946
    .line 947
    .line 948
    move-result-object v1

    .line 949
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 950
    .line 951
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 952
    .line 953
    .line 954
    move-result-object v1

    .line 955
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 956
    .line 957
    .line 958
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 959
    .line 960
    .line 961
    move-result-object v1

    .line 962
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 963
    .line 964
    .line 965
    move-result-object v1

    .line 966
    const-string v2, "android.intent.action.VIEW"

    .line 967
    .line 968
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 969
    .line 970
    .line 971
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 972
    .line 973
    .line 974
    :goto_8
    return-void

    .line 975
    :pswitch_9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 976
    .line 977
    .line 978
    move-result-wide v0

    .line 979
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 980
    .line 981
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;

    .line 982
    .line 983
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->m:J

    .line 984
    .line 985
    sub-long/2addr v0, v2

    .line 986
    const-wide/16 v2, 0x3e8

    .line 987
    .line 988
    cmp-long v0, v0, v2

    .line 989
    .line 990
    if-gez v0, :cond_12

    .line 991
    .line 992
    goto :goto_9

    .line 993
    :cond_12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 994
    .line 995
    .line 996
    move-result-wide v0

    .line 997
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->m:J

    .line 998
    .line 999
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 1000
    .line 1001
    const/4 v1, 0x0

    .line 1002
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v0

    .line 1006
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 1007
    .line 1008
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v0

    .line 1012
    const-string v2, "http"

    .line 1013
    .line 1014
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 1015
    .line 1016
    .line 1017
    move-result v0

    .line 1018
    if-eqz v0, :cond_13

    .line 1019
    .line 1020
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 1021
    .line 1022
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;

    .line 1023
    .line 1024
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 1025
    .line 1026
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1027
    .line 1028
    .line 1029
    move-result-object p1

    .line 1030
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 1031
    .line 1032
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 1033
    .line 1034
    .line 1035
    move-result-object p1

    .line 1036
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 1037
    .line 1038
    .line 1039
    goto :goto_9

    .line 1040
    :cond_13
    new-instance v0, Landroid/content/Intent;

    .line 1041
    .line 1042
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1043
    .line 1044
    const-string v3, "market://details?id="

    .line 1045
    .line 1046
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1047
    .line 1048
    .line 1049
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 1050
    .line 1051
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v1

    .line 1055
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 1056
    .line 1057
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v1

    .line 1061
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1062
    .line 1063
    .line 1064
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v1

    .line 1068
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v1

    .line 1072
    const-string v2, "android.intent.action.VIEW"

    .line 1073
    .line 1074
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 1075
    .line 1076
    .line 1077
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 1078
    .line 1079
    .line 1080
    :goto_9
    return-void

    .line 1081
    :pswitch_a
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1082
    .line 1083
    .line 1084
    move-result-wide v0

    .line 1085
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 1086
    .line 1087
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;

    .line 1088
    .line 1089
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->m:J

    .line 1090
    .line 1091
    sub-long/2addr v0, v2

    .line 1092
    const-wide/16 v2, 0x3e8

    .line 1093
    .line 1094
    cmp-long v0, v0, v2

    .line 1095
    .line 1096
    if-gez v0, :cond_14

    .line 1097
    .line 1098
    goto :goto_a

    .line 1099
    :cond_14
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1100
    .line 1101
    .line 1102
    move-result-wide v0

    .line 1103
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->m:J

    .line 1104
    .line 1105
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 1106
    .line 1107
    const/4 v1, 0x0

    .line 1108
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1109
    .line 1110
    .line 1111
    move-result-object v0

    .line 1112
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 1113
    .line 1114
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v0

    .line 1118
    const-string v2, "http"

    .line 1119
    .line 1120
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 1121
    .line 1122
    .line 1123
    move-result v0

    .line 1124
    if-eqz v0, :cond_15

    .line 1125
    .line 1126
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 1127
    .line 1128
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;

    .line 1129
    .line 1130
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 1131
    .line 1132
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1133
    .line 1134
    .line 1135
    move-result-object p1

    .line 1136
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 1137
    .line 1138
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 1139
    .line 1140
    .line 1141
    move-result-object p1

    .line 1142
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 1143
    .line 1144
    .line 1145
    goto :goto_a

    .line 1146
    :cond_15
    new-instance v0, Landroid/content/Intent;

    .line 1147
    .line 1148
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1149
    .line 1150
    const-string v3, "market://details?id="

    .line 1151
    .line 1152
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1153
    .line 1154
    .line 1155
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 1156
    .line 1157
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v1

    .line 1161
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 1162
    .line 1163
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v1

    .line 1167
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1168
    .line 1169
    .line 1170
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v1

    .line 1174
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v1

    .line 1178
    const-string v2, "android.intent.action.VIEW"

    .line 1179
    .line 1180
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 1181
    .line 1182
    .line 1183
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 1184
    .line 1185
    .line 1186
    :goto_a
    return-void

    .line 1187
    :pswitch_b
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1188
    .line 1189
    .line 1190
    move-result-wide v0

    .line 1191
    iget-object p1, p0, Lb4/b;->l:Landroid/app/Activity;

    .line 1192
    .line 1193
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 1194
    .line 1195
    iget-wide v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->x:J

    .line 1196
    .line 1197
    sub-long/2addr v0, v2

    .line 1198
    const-wide/16 v2, 0x3e8

    .line 1199
    .line 1200
    cmp-long v0, v0, v2

    .line 1201
    .line 1202
    if-gez v0, :cond_16

    .line 1203
    .line 1204
    goto :goto_b

    .line 1205
    :cond_16
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1206
    .line 1207
    .line 1208
    move-result-wide v0

    .line 1209
    iput-wide v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->x:J

    .line 1210
    .line 1211
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 1212
    .line 1213
    const/4 v1, 0x0

    .line 1214
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v0

    .line 1218
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 1219
    .line 1220
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 1221
    .line 1222
    .line 1223
    move-result-object v0

    .line 1224
    const-string v2, "http"

    .line 1225
    .line 1226
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 1227
    .line 1228
    .line 1229
    move-result v0

    .line 1230
    if-eqz v0, :cond_17

    .line 1231
    .line 1232
    iget-object v0, p0, Lb4/b;->k:Ljava/lang/Object;

    .line 1233
    .line 1234
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 1235
    .line 1236
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 1237
    .line 1238
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1239
    .line 1240
    .line 1241
    move-result-object p1

    .line 1242
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 1243
    .line 1244
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 1245
    .line 1246
    .line 1247
    move-result-object p1

    .line 1248
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 1249
    .line 1250
    .line 1251
    goto :goto_b

    .line 1252
    :cond_17
    new-instance v0, Landroid/content/Intent;

    .line 1253
    .line 1254
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1255
    .line 1256
    const-string v3, "market://details?id="

    .line 1257
    .line 1258
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1259
    .line 1260
    .line 1261
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 1262
    .line 1263
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v1

    .line 1267
    check-cast v1, Lcom/personal/sdk/AnimationViewModel;

    .line 1268
    .line 1269
    invoke-virtual {v1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v1

    .line 1273
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1274
    .line 1275
    .line 1276
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v1

    .line 1280
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v1

    .line 1284
    const-string v2, "android.intent.action.VIEW"

    .line 1285
    .line 1286
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 1287
    .line 1288
    .line 1289
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 1290
    .line 1291
    .line 1292
    :goto_b
    return-void

    .line 1293
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
