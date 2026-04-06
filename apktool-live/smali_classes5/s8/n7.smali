.class public final Ls8/n7;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lk8/d;

.field public final l:Ll8/a;

.field public final m:Lg8/p;

.field public final n:Lg8/p;

.field public volatile o:Z

.field public p:Ljava/lang/Object;

.field public q:Ljava/lang/Object;

.field public final r:Ljava/lang/Object;

.field public final s:[Lg8/r;


# direct methods
.method public constructor <init>(Lg8/r;ILg8/p;Lg8/p;Lk8/d;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ls8/n7;->j:I

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    iput-object p1, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 3
    iput-object p3, p0, Ls8/n7;->m:Lg8/p;

    .line 4
    iput-object p4, p0, Ls8/n7;->n:Lg8/p;

    .line 5
    iput-object p5, p0, Ls8/n7;->k:Lk8/d;

    const/4 p1, 0x2

    .line 6
    new-array p3, p1, [Ls8/o7;

    .line 7
    iput-object p3, p0, Ls8/n7;->s:[Lg8/r;

    .line 8
    new-instance p4, Ls8/o7;

    const/4 p5, 0x0

    invoke-direct {p4, p0, p5, p2}, Ls8/o7;-><init>(Ls8/n7;II)V

    aput-object p4, p3, p5

    .line 9
    new-instance p4, Ls8/o7;

    const/4 p5, 0x1

    invoke-direct {p4, p0, p5, p2}, Ls8/o7;-><init>(Ls8/n7;II)V

    aput-object p4, p3, p5

    .line 10
    new-instance p2, Ll8/a;

    invoke-direct {p2, p1}, Ll8/a;-><init>(I)V

    iput-object p2, p0, Ls8/n7;->l:Ll8/a;

    return-void
.end method

.method public constructor <init>(Lg8/x;ILg8/p;Lg8/p;Lk8/d;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ls8/n7;->j:I

    .line 11
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 12
    iput-object p1, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 13
    iput-object p3, p0, Ls8/n7;->m:Lg8/p;

    .line 14
    iput-object p4, p0, Ls8/n7;->n:Lg8/p;

    .line 15
    iput-object p5, p0, Ls8/n7;->k:Lk8/d;

    const/4 p1, 0x2

    .line 16
    new-array p3, p1, [Ls8/o7;

    .line 17
    iput-object p3, p0, Ls8/n7;->s:[Lg8/r;

    .line 18
    new-instance p4, Ls8/o7;

    const/4 p5, 0x0

    const/4 v0, 0x0

    invoke-direct {p4, p0, v0, p2, p5}, Ls8/o7;-><init>(Ls8/n7;IIB)V

    aput-object p4, p3, v0

    .line 19
    new-instance p4, Ls8/o7;

    const/4 v0, 0x1

    invoke-direct {p4, p0, v0, p2, p5}, Ls8/o7;-><init>(Ls8/n7;IIB)V

    aput-object p4, p3, v0

    .line 20
    new-instance p2, Ll8/a;

    invoke-direct {p2, p1}, Ll8/a;-><init>(I)V

    iput-object p2, p0, Ls8/n7;->l:Ll8/a;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 12

    .line 1
    iget v0, p0, Ls8/n7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_3

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Ls8/n7;->s:[Lg8/r;

    .line 15
    .line 16
    check-cast v0, [Ls8/o7;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aget-object v2, v0, v1

    .line 20
    .line 21
    iget-object v3, v2, Ls8/o7;->k:Lu8/d;

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    aget-object v0, v0, v4

    .line 25
    .line 26
    iget-object v5, v0, Ls8/o7;->k:Lu8/d;

    .line 27
    .line 28
    move v6, v4

    .line 29
    :cond_1
    iget-boolean v7, p0, Ls8/n7;->o:Z

    .line 30
    .line 31
    if-eqz v7, :cond_2

    .line 32
    .line 33
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_2
    iget-boolean v7, v2, Ls8/o7;->m:Z

    .line 42
    .line 43
    if-eqz v7, :cond_3

    .line 44
    .line 45
    iget-object v8, v2, Ls8/o7;->n:Ljava/lang/Throwable;

    .line 46
    .line 47
    if-eqz v8, :cond_3

    .line 48
    .line 49
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 50
    .line 51
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Lg8/x;

    .line 60
    .line 61
    invoke-interface {v0, v8}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_3
    iget-boolean v8, v0, Ls8/o7;->m:Z

    .line 67
    .line 68
    if-eqz v8, :cond_4

    .line 69
    .line 70
    iget-object v9, v0, Ls8/o7;->n:Ljava/lang/Throwable;

    .line 71
    .line 72
    if-eqz v9, :cond_4

    .line 73
    .line 74
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 75
    .line 76
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lg8/x;

    .line 85
    .line 86
    invoke-interface {v0, v9}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_3

    .line 90
    .line 91
    :cond_4
    iget-object v9, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 92
    .line 93
    if-nez v9, :cond_5

    .line 94
    .line 95
    invoke-virtual {v3}, Lu8/d;->poll()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    iput-object v9, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 100
    .line 101
    :cond_5
    iget-object v9, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 102
    .line 103
    if-nez v9, :cond_6

    .line 104
    .line 105
    move v9, v4

    .line 106
    goto :goto_0

    .line 107
    :cond_6
    move v9, v1

    .line 108
    :goto_0
    iget-object v10, p0, Ls8/n7;->q:Ljava/lang/Object;

    .line 109
    .line 110
    if-nez v10, :cond_7

    .line 111
    .line 112
    invoke-virtual {v5}, Lu8/d;->poll()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    iput-object v10, p0, Ls8/n7;->q:Ljava/lang/Object;

    .line 117
    .line 118
    :cond_7
    iget-object v10, p0, Ls8/n7;->q:Ljava/lang/Object;

    .line 119
    .line 120
    if-nez v10, :cond_8

    .line 121
    .line 122
    move v11, v4

    .line 123
    goto :goto_1

    .line 124
    :cond_8
    move v11, v1

    .line 125
    :goto_1
    if-eqz v7, :cond_9

    .line 126
    .line 127
    if-eqz v8, :cond_9

    .line 128
    .line 129
    if-eqz v9, :cond_9

    .line 130
    .line 131
    if-eqz v11, :cond_9

    .line 132
    .line 133
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Lg8/x;

    .line 136
    .line 137
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 138
    .line 139
    invoke-interface {v0, v1}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_9
    if-eqz v7, :cond_a

    .line 144
    .line 145
    if-eqz v8, :cond_a

    .line 146
    .line 147
    if-eq v9, v11, :cond_a

    .line 148
    .line 149
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 150
    .line 151
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v0, Lg8/x;

    .line 160
    .line 161
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 162
    .line 163
    invoke-interface {v0, v1}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_a
    if-nez v9, :cond_c

    .line 168
    .line 169
    if-nez v11, :cond_c

    .line 170
    .line 171
    :try_start_0
    iget-object v7, p0, Ls8/n7;->k:Lk8/d;

    .line 172
    .line 173
    iget-object v8, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast v7, Lb4/c;

    .line 176
    .line 177
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    invoke-static {v8, v10}, Lm8/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 184
    if-nez v7, :cond_b

    .line 185
    .line 186
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 187
    .line 188
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v0, Lg8/x;

    .line 197
    .line 198
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 199
    .line 200
    invoke-interface {v0, v1}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    goto :goto_3

    .line 204
    :cond_b
    const/4 v7, 0x0

    .line 205
    iput-object v7, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 206
    .line 207
    iput-object v7, p0, Ls8/n7;->q:Ljava/lang/Object;

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :catchall_0
    move-exception v0

    .line 211
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 212
    .line 213
    .line 214
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 215
    .line 216
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 220
    .line 221
    .line 222
    iget-object v1, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v1, Lg8/x;

    .line 225
    .line 226
    invoke-interface {v1, v0}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 227
    .line 228
    .line 229
    goto :goto_3

    .line 230
    :cond_c
    :goto_2
    if-nez v9, :cond_d

    .line 231
    .line 232
    if-eqz v11, :cond_1

    .line 233
    .line 234
    :cond_d
    neg-int v6, v6

    .line 235
    invoke-virtual {p0, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 236
    .line 237
    .line 238
    move-result v6

    .line 239
    if-nez v6, :cond_1

    .line 240
    .line 241
    :goto_3
    return-void

    .line 242
    :pswitch_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_e

    .line 247
    .line 248
    goto/16 :goto_7

    .line 249
    .line 250
    :cond_e
    iget-object v0, p0, Ls8/n7;->s:[Lg8/r;

    .line 251
    .line 252
    check-cast v0, [Ls8/o7;

    .line 253
    .line 254
    const/4 v1, 0x0

    .line 255
    aget-object v2, v0, v1

    .line 256
    .line 257
    iget-object v3, v2, Ls8/o7;->k:Lu8/d;

    .line 258
    .line 259
    const/4 v4, 0x1

    .line 260
    aget-object v0, v0, v4

    .line 261
    .line 262
    iget-object v5, v0, Ls8/o7;->k:Lu8/d;

    .line 263
    .line 264
    move v6, v4

    .line 265
    :cond_f
    iget-boolean v7, p0, Ls8/n7;->o:Z

    .line 266
    .line 267
    if-eqz v7, :cond_10

    .line 268
    .line 269
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 273
    .line 274
    .line 275
    goto/16 :goto_7

    .line 276
    .line 277
    :cond_10
    iget-boolean v7, v2, Ls8/o7;->m:Z

    .line 278
    .line 279
    if-eqz v7, :cond_11

    .line 280
    .line 281
    iget-object v8, v2, Ls8/o7;->n:Ljava/lang/Throwable;

    .line 282
    .line 283
    if-eqz v8, :cond_11

    .line 284
    .line 285
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 286
    .line 287
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 291
    .line 292
    .line 293
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 294
    .line 295
    check-cast v0, Lg8/r;

    .line 296
    .line 297
    invoke-interface {v0, v8}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 298
    .line 299
    .line 300
    goto/16 :goto_7

    .line 301
    .line 302
    :cond_11
    iget-boolean v8, v0, Ls8/o7;->m:Z

    .line 303
    .line 304
    if-eqz v8, :cond_12

    .line 305
    .line 306
    iget-object v9, v0, Ls8/o7;->n:Ljava/lang/Throwable;

    .line 307
    .line 308
    if-eqz v9, :cond_12

    .line 309
    .line 310
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 311
    .line 312
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 316
    .line 317
    .line 318
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 319
    .line 320
    check-cast v0, Lg8/r;

    .line 321
    .line 322
    invoke-interface {v0, v9}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 323
    .line 324
    .line 325
    goto/16 :goto_7

    .line 326
    .line 327
    :cond_12
    iget-object v9, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 328
    .line 329
    if-nez v9, :cond_13

    .line 330
    .line 331
    invoke-virtual {v3}, Lu8/d;->poll()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    iput-object v9, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 336
    .line 337
    :cond_13
    iget-object v9, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 338
    .line 339
    if-nez v9, :cond_14

    .line 340
    .line 341
    move v9, v4

    .line 342
    goto :goto_4

    .line 343
    :cond_14
    move v9, v1

    .line 344
    :goto_4
    iget-object v10, p0, Ls8/n7;->q:Ljava/lang/Object;

    .line 345
    .line 346
    if-nez v10, :cond_15

    .line 347
    .line 348
    invoke-virtual {v5}, Lu8/d;->poll()Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v10

    .line 352
    iput-object v10, p0, Ls8/n7;->q:Ljava/lang/Object;

    .line 353
    .line 354
    :cond_15
    iget-object v10, p0, Ls8/n7;->q:Ljava/lang/Object;

    .line 355
    .line 356
    if-nez v10, :cond_16

    .line 357
    .line 358
    move v11, v4

    .line 359
    goto :goto_5

    .line 360
    :cond_16
    move v11, v1

    .line 361
    :goto_5
    if-eqz v7, :cond_17

    .line 362
    .line 363
    if-eqz v8, :cond_17

    .line 364
    .line 365
    if-eqz v9, :cond_17

    .line 366
    .line 367
    if-eqz v11, :cond_17

    .line 368
    .line 369
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 370
    .line 371
    check-cast v0, Lg8/r;

    .line 372
    .line 373
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 374
    .line 375
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 379
    .line 380
    check-cast v0, Lg8/r;

    .line 381
    .line 382
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 383
    .line 384
    .line 385
    goto/16 :goto_7

    .line 386
    .line 387
    :cond_17
    if-eqz v7, :cond_18

    .line 388
    .line 389
    if-eqz v8, :cond_18

    .line 390
    .line 391
    if-eq v9, v11, :cond_18

    .line 392
    .line 393
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 394
    .line 395
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 399
    .line 400
    .line 401
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v0, Lg8/r;

    .line 404
    .line 405
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 406
    .line 407
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 411
    .line 412
    check-cast v0, Lg8/r;

    .line 413
    .line 414
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 415
    .line 416
    .line 417
    goto :goto_7

    .line 418
    :cond_18
    if-nez v9, :cond_1a

    .line 419
    .line 420
    if-nez v11, :cond_1a

    .line 421
    .line 422
    :try_start_1
    iget-object v7, p0, Ls8/n7;->k:Lk8/d;

    .line 423
    .line 424
    iget-object v8, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 425
    .line 426
    check-cast v7, Lb4/c;

    .line 427
    .line 428
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 429
    .line 430
    .line 431
    invoke-static {v8, v10}, Lm8/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 435
    if-nez v7, :cond_19

    .line 436
    .line 437
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 438
    .line 439
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 443
    .line 444
    .line 445
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 446
    .line 447
    check-cast v0, Lg8/r;

    .line 448
    .line 449
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 450
    .line 451
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 452
    .line 453
    .line 454
    iget-object v0, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 455
    .line 456
    check-cast v0, Lg8/r;

    .line 457
    .line 458
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 459
    .line 460
    .line 461
    goto :goto_7

    .line 462
    :cond_19
    const/4 v7, 0x0

    .line 463
    iput-object v7, p0, Ls8/n7;->p:Ljava/lang/Object;

    .line 464
    .line 465
    iput-object v7, p0, Ls8/n7;->q:Ljava/lang/Object;

    .line 466
    .line 467
    goto :goto_6

    .line 468
    :catchall_1
    move-exception v0

    .line 469
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 470
    .line 471
    .line 472
    iput-boolean v4, p0, Ls8/n7;->o:Z

    .line 473
    .line 474
    invoke-virtual {v3}, Lu8/d;->clear()V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v5}, Lu8/d;->clear()V

    .line 478
    .line 479
    .line 480
    iget-object v1, p0, Ls8/n7;->r:Ljava/lang/Object;

    .line 481
    .line 482
    check-cast v1, Lg8/r;

    .line 483
    .line 484
    invoke-interface {v1, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 485
    .line 486
    .line 487
    goto :goto_7

    .line 488
    :cond_1a
    :goto_6
    if-nez v9, :cond_1b

    .line 489
    .line 490
    if-eqz v11, :cond_f

    .line 491
    .line 492
    :cond_1b
    neg-int v6, v6

    .line 493
    invoke-virtual {p0, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 494
    .line 495
    .line 496
    move-result v6

    .line 497
    if-nez v6, :cond_f

    .line 498
    .line 499
    :goto_7
    return-void

    .line 500
    nop

    .line 501
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final dispose()V
    .locals 3

    .line 1
    iget v0, p0, Ls8/n7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/n7;->o:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Ls8/n7;->o:Z

    .line 12
    .line 13
    iget-object v1, p0, Ls8/n7;->l:Ll8/a;

    .line 14
    .line 15
    invoke-virtual {v1}, Ll8/a;->dispose()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Ls8/n7;->s:[Lg8/r;

    .line 25
    .line 26
    check-cast v1, [Ls8/o7;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    aget-object v2, v1, v2

    .line 30
    .line 31
    iget-object v2, v2, Ls8/o7;->k:Lu8/d;

    .line 32
    .line 33
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 34
    .line 35
    .line 36
    aget-object v0, v1, v0

    .line 37
    .line 38
    iget-object v0, v0, Ls8/o7;->k:Lu8/d;

    .line 39
    .line 40
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void

    .line 44
    :pswitch_0
    iget-boolean v0, p0, Ls8/n7;->o:Z

    .line 45
    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    iput-boolean v0, p0, Ls8/n7;->o:Z

    .line 50
    .line 51
    iget-object v1, p0, Ls8/n7;->l:Ll8/a;

    .line 52
    .line 53
    invoke-virtual {v1}, Ll8/a;->dispose()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_1

    .line 61
    .line 62
    iget-object v1, p0, Ls8/n7;->s:[Lg8/r;

    .line 63
    .line 64
    check-cast v1, [Ls8/o7;

    .line 65
    .line 66
    const/4 v2, 0x0

    .line 67
    aget-object v2, v1, v2

    .line 68
    .line 69
    iget-object v2, v2, Ls8/o7;->k:Lu8/d;

    .line 70
    .line 71
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 72
    .line 73
    .line 74
    aget-object v0, v1, v0

    .line 75
    .line 76
    iget-object v0, v0, Ls8/o7;->k:Lu8/d;

    .line 77
    .line 78
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
