.class public Lc0/m;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lc0/f0;


# instance fields
.field public a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lc0/m;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ld0/d;F)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p1 .. p1}, Ld0/d;->j()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x1

    .line 13
    const/4 v4, 0x0

    .line 14
    if-ne v2, v3, :cond_0

    .line 15
    .line 16
    move v2, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v2, v4

    .line 19
    :goto_0
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-virtual/range {p1 .. p1}, Ld0/d;->a()V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_1
    invoke-virtual/range {p1 .. p1}, Ld0/d;->e()Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_2

    .line 29
    .line 30
    invoke-virtual/range {p1 .. p1}, Ld0/d;->g()D

    .line 31
    .line 32
    .line 33
    move-result-wide v5

    .line 34
    double-to-float v5, v5

    .line 35
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    const/4 v6, 0x3

    .line 48
    const/4 v7, 0x2

    .line 49
    const/4 v8, 0x4

    .line 50
    if-ne v5, v8, :cond_3

    .line 51
    .line 52
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, Ljava/lang/Float;

    .line 57
    .line 58
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    const/high16 v9, 0x3f800000    # 1.0f

    .line 63
    .line 64
    cmpl-float v5, v5, v9

    .line 65
    .line 66
    if-nez v5, :cond_3

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v1, v4, v5}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    check-cast v5, Ljava/lang/Float;

    .line 88
    .line 89
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Ljava/lang/Float;

    .line 97
    .line 98
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    check-cast v5, Ljava/lang/Float;

    .line 106
    .line 107
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    iput v7, v0, Lc0/m;->a:I

    .line 111
    .line 112
    :cond_3
    if-eqz v2, :cond_4

    .line 113
    .line 114
    invoke-virtual/range {p1 .. p1}, Ld0/d;->c()V

    .line 115
    .line 116
    .line 117
    :cond_4
    iget v2, v0, Lc0/m;->a:I

    .line 118
    .line 119
    const/4 v5, -0x1

    .line 120
    if-ne v2, v5, :cond_5

    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    div-int/2addr v2, v8

    .line 127
    iput v2, v0, Lc0/m;->a:I

    .line 128
    .line 129
    :cond_5
    iget v2, v0, Lc0/m;->a:I

    .line 130
    .line 131
    new-array v5, v2, [F

    .line 132
    .line 133
    new-array v2, v2, [I

    .line 134
    .line 135
    move v9, v4

    .line 136
    move v10, v9

    .line 137
    move v11, v10

    .line 138
    :goto_2
    iget v12, v0, Lc0/m;->a:I

    .line 139
    .line 140
    mul-int/2addr v12, v8

    .line 141
    if-ge v9, v12, :cond_c

    .line 142
    .line 143
    div-int/lit8 v12, v9, 0x4

    .line 144
    .line 145
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v13

    .line 149
    check-cast v13, Ljava/lang/Float;

    .line 150
    .line 151
    invoke-virtual {v13}, Ljava/lang/Float;->floatValue()F

    .line 152
    .line 153
    .line 154
    move-result v13

    .line 155
    float-to-double v13, v13

    .line 156
    rem-int/lit8 v15, v9, 0x4

    .line 157
    .line 158
    if-eqz v15, :cond_9

    .line 159
    .line 160
    const-wide v16, 0x406fe00000000000L    # 255.0

    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    if-eq v15, v3, :cond_8

    .line 166
    .line 167
    if-eq v15, v7, :cond_7

    .line 168
    .line 169
    if-eq v15, v6, :cond_6

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_6
    mul-double v13, v13, v16

    .line 173
    .line 174
    double-to-int v13, v13

    .line 175
    const/16 v14, 0xff

    .line 176
    .line 177
    invoke-static {v14, v10, v11, v13}, Landroid/graphics/Color;->argb(IIII)I

    .line 178
    .line 179
    .line 180
    move-result v13

    .line 181
    aput v13, v2, v12

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_7
    mul-double v13, v13, v16

    .line 185
    .line 186
    double-to-int v11, v13

    .line 187
    :goto_3
    move/from16 p2, v3

    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_8
    mul-double v13, v13, v16

    .line 191
    .line 192
    double-to-int v10, v13

    .line 193
    goto :goto_3

    .line 194
    :cond_9
    if-lez v12, :cond_a

    .line 195
    .line 196
    add-int/lit8 v15, v12, -0x1

    .line 197
    .line 198
    aget v15, v5, v15

    .line 199
    .line 200
    move/from16 p2, v3

    .line 201
    .line 202
    double-to-float v3, v13

    .line 203
    cmpl-float v15, v15, v3

    .line 204
    .line 205
    if-ltz v15, :cond_b

    .line 206
    .line 207
    const v13, 0x3c23d70a    # 0.01f

    .line 208
    .line 209
    .line 210
    add-float/2addr v3, v13

    .line 211
    aput v3, v5, v12

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_a
    move/from16 p2, v3

    .line 215
    .line 216
    :cond_b
    double-to-float v3, v13

    .line 217
    aput v3, v5, v12

    .line 218
    .line 219
    :goto_4
    add-int/lit8 v9, v9, 0x1

    .line 220
    .line 221
    move/from16 v3, p2

    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_c
    move/from16 p2, v3

    .line 225
    .line 226
    new-instance v3, Lz/d;

    .line 227
    .line 228
    invoke-direct {v3, v5, v2}, Lz/d;-><init>([F[I)V

    .line 229
    .line 230
    .line 231
    iget v2, v0, Lc0/m;->a:I

    .line 232
    .line 233
    mul-int/2addr v2, v8

    .line 234
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    if-gt v5, v2, :cond_d

    .line 239
    .line 240
    return-object v3

    .line 241
    :cond_d
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    sub-int/2addr v5, v2

    .line 246
    div-int/2addr v5, v7

    .line 247
    new-array v6, v5, [F

    .line 248
    .line 249
    new-array v8, v5, [F

    .line 250
    .line 251
    move v9, v4

    .line 252
    :goto_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 253
    .line 254
    .line 255
    move-result v10

    .line 256
    if-ge v2, v10, :cond_f

    .line 257
    .line 258
    rem-int/lit8 v10, v2, 0x2

    .line 259
    .line 260
    if-nez v10, :cond_e

    .line 261
    .line 262
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v10

    .line 266
    check-cast v10, Ljava/lang/Float;

    .line 267
    .line 268
    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    .line 269
    .line 270
    .line 271
    move-result v10

    .line 272
    aput v10, v6, v9

    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_e
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v10

    .line 279
    check-cast v10, Ljava/lang/Float;

    .line 280
    .line 281
    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    .line 282
    .line 283
    .line 284
    move-result v10

    .line 285
    aput v10, v8, v9

    .line 286
    .line 287
    add-int/lit8 v9, v9, 0x1

    .line 288
    .line 289
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 290
    .line 291
    goto :goto_5

    .line 292
    :cond_f
    iget-object v1, v3, Lz/d;->a:[F

    .line 293
    .line 294
    array-length v2, v1

    .line 295
    if-nez v2, :cond_10

    .line 296
    .line 297
    move-object v9, v6

    .line 298
    goto :goto_c

    .line 299
    :cond_10
    if-nez v5, :cond_11

    .line 300
    .line 301
    move-object v9, v1

    .line 302
    goto :goto_c

    .line 303
    :cond_11
    array-length v2, v1

    .line 304
    add-int/2addr v2, v5

    .line 305
    new-array v9, v2, [F

    .line 306
    .line 307
    move v10, v4

    .line 308
    move v11, v10

    .line 309
    move v12, v11

    .line 310
    move v13, v12

    .line 311
    :goto_7
    if-ge v10, v2, :cond_18

    .line 312
    .line 313
    array-length v14, v1

    .line 314
    const/high16 v15, 0x7fc00000    # Float.NaN

    .line 315
    .line 316
    if-ge v12, v14, :cond_12

    .line 317
    .line 318
    aget v14, v1, v12

    .line 319
    .line 320
    goto :goto_8

    .line 321
    :cond_12
    move v14, v15

    .line 322
    :goto_8
    if-ge v13, v5, :cond_13

    .line 323
    .line 324
    aget v15, v6, v13

    .line 325
    .line 326
    :cond_13
    invoke-static {v15}, Ljava/lang/Float;->isNaN(F)Z

    .line 327
    .line 328
    .line 329
    move-result v16

    .line 330
    if-nez v16, :cond_17

    .line 331
    .line 332
    cmpg-float v16, v14, v15

    .line 333
    .line 334
    if-gez v16, :cond_14

    .line 335
    .line 336
    goto :goto_a

    .line 337
    :cond_14
    invoke-static {v14}, Ljava/lang/Float;->isNaN(F)Z

    .line 338
    .line 339
    .line 340
    move-result v16

    .line 341
    if-nez v16, :cond_16

    .line 342
    .line 343
    cmpg-float v16, v15, v14

    .line 344
    .line 345
    if-gez v16, :cond_15

    .line 346
    .line 347
    goto :goto_9

    .line 348
    :cond_15
    aput v14, v9, v10

    .line 349
    .line 350
    add-int/lit8 v12, v12, 0x1

    .line 351
    .line 352
    add-int/lit8 v13, v13, 0x1

    .line 353
    .line 354
    add-int/lit8 v11, v11, 0x1

    .line 355
    .line 356
    goto :goto_b

    .line 357
    :cond_16
    :goto_9
    aput v15, v9, v10

    .line 358
    .line 359
    add-int/lit8 v13, v13, 0x1

    .line 360
    .line 361
    goto :goto_b

    .line 362
    :cond_17
    :goto_a
    aput v14, v9, v10

    .line 363
    .line 364
    add-int/lit8 v12, v12, 0x1

    .line 365
    .line 366
    :goto_b
    add-int/lit8 v10, v10, 0x1

    .line 367
    .line 368
    goto :goto_7

    .line 369
    :cond_18
    if-nez v11, :cond_19

    .line 370
    .line 371
    goto :goto_c

    .line 372
    :cond_19
    sub-int/2addr v2, v11

    .line 373
    invoke-static {v9, v2}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 374
    .line 375
    .line 376
    move-result-object v9

    .line 377
    :goto_c
    array-length v2, v9

    .line 378
    new-array v10, v2, [I

    .line 379
    .line 380
    move v11, v4

    .line 381
    :goto_d
    if-ge v11, v2, :cond_27

    .line 382
    .line 383
    aget v12, v9, v11

    .line 384
    .line 385
    invoke-static {v1, v12}, Ljava/util/Arrays;->binarySearch([FF)I

    .line 386
    .line 387
    .line 388
    move-result v13

    .line 389
    invoke-static {v6, v12}, Ljava/util/Arrays;->binarySearch([FF)I

    .line 390
    .line 391
    .line 392
    move-result v14

    .line 393
    const-string v15, "Unreachable code."

    .line 394
    .line 395
    const/high16 v16, 0x437f0000    # 255.0f

    .line 396
    .line 397
    move/from16 v17, v4

    .line 398
    .line 399
    iget-object v4, v3, Lz/d;->b:[I

    .line 400
    .line 401
    if-ltz v13, :cond_20

    .line 402
    .line 403
    if-lez v14, :cond_1a

    .line 404
    .line 405
    goto :goto_13

    .line 406
    :cond_1a
    aget v4, v4, v13

    .line 407
    .line 408
    if-lt v5, v7, :cond_1f

    .line 409
    .line 410
    aget v13, v6, v17

    .line 411
    .line 412
    cmpg-float v13, v12, v13

    .line 413
    .line 414
    if-gtz v13, :cond_1b

    .line 415
    .line 416
    goto :goto_11

    .line 417
    :cond_1b
    move/from16 v13, p2

    .line 418
    .line 419
    :goto_e
    if-ge v13, v5, :cond_1e

    .line 420
    .line 421
    aget v14, v6, v13

    .line 422
    .line 423
    cmpg-float v18, v14, v12

    .line 424
    .line 425
    if-gez v18, :cond_1c

    .line 426
    .line 427
    add-int/lit8 v7, v5, -0x1

    .line 428
    .line 429
    if-eq v13, v7, :cond_1c

    .line 430
    .line 431
    add-int/lit8 v13, v13, 0x1

    .line 432
    .line 433
    const/4 v7, 0x2

    .line 434
    goto :goto_e

    .line 435
    :cond_1c
    if-gtz v18, :cond_1d

    .line 436
    .line 437
    aget v7, v8, v13

    .line 438
    .line 439
    :goto_f
    mul-float v7, v7, v16

    .line 440
    .line 441
    float-to-int v7, v7

    .line 442
    goto :goto_10

    .line 443
    :cond_1d
    add-int/lit8 v7, v13, -0x1

    .line 444
    .line 445
    aget v15, v6, v7

    .line 446
    .line 447
    sub-float/2addr v14, v15

    .line 448
    sub-float/2addr v12, v15

    .line 449
    div-float/2addr v12, v14

    .line 450
    aget v7, v8, v7

    .line 451
    .line 452
    aget v13, v8, v13

    .line 453
    .line 454
    invoke-static {v7, v13, v12}, Le0/i;->f(FFF)F

    .line 455
    .line 456
    .line 457
    move-result v7

    .line 458
    goto :goto_f

    .line 459
    :goto_10
    invoke-static {v4}, Landroid/graphics/Color;->red(I)I

    .line 460
    .line 461
    .line 462
    move-result v12

    .line 463
    invoke-static {v4}, Landroid/graphics/Color;->green(I)I

    .line 464
    .line 465
    .line 466
    move-result v13

    .line 467
    invoke-static {v4}, Landroid/graphics/Color;->blue(I)I

    .line 468
    .line 469
    .line 470
    move-result v4

    .line 471
    invoke-static {v7, v12, v13, v4}, Landroid/graphics/Color;->argb(IIII)I

    .line 472
    .line 473
    .line 474
    move-result v4

    .line 475
    goto :goto_12

    .line 476
    :cond_1e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 477
    .line 478
    invoke-direct {v1, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    throw v1

    .line 482
    :cond_1f
    :goto_11
    aget v7, v8, v17

    .line 483
    .line 484
    mul-float v7, v7, v16

    .line 485
    .line 486
    float-to-int v7, v7

    .line 487
    invoke-static {v4}, Landroid/graphics/Color;->red(I)I

    .line 488
    .line 489
    .line 490
    move-result v12

    .line 491
    invoke-static {v4}, Landroid/graphics/Color;->green(I)I

    .line 492
    .line 493
    .line 494
    move-result v13

    .line 495
    invoke-static {v4}, Landroid/graphics/Color;->blue(I)I

    .line 496
    .line 497
    .line 498
    move-result v4

    .line 499
    invoke-static {v7, v12, v13, v4}, Landroid/graphics/Color;->argb(IIII)I

    .line 500
    .line 501
    .line 502
    move-result v4

    .line 503
    :goto_12
    aput v4, v10, v11

    .line 504
    .line 505
    goto/16 :goto_17

    .line 506
    .line 507
    :cond_20
    :goto_13
    if-gez v14, :cond_21

    .line 508
    .line 509
    add-int/lit8 v14, v14, 0x1

    .line 510
    .line 511
    neg-int v14, v14

    .line 512
    :cond_21
    aget v7, v8, v14

    .line 513
    .line 514
    array-length v13, v4

    .line 515
    const/4 v14, 0x2

    .line 516
    if-lt v13, v14, :cond_26

    .line 517
    .line 518
    aget v13, v1, v17

    .line 519
    .line 520
    cmpl-float v13, v12, v13

    .line 521
    .line 522
    if-nez v13, :cond_22

    .line 523
    .line 524
    goto :goto_15

    .line 525
    :cond_22
    move/from16 v13, p2

    .line 526
    .line 527
    :goto_14
    array-length v14, v1

    .line 528
    if-ge v13, v14, :cond_25

    .line 529
    .line 530
    aget v14, v1, v13

    .line 531
    .line 532
    cmpg-float v18, v14, v12

    .line 533
    .line 534
    if-gez v18, :cond_23

    .line 535
    .line 536
    array-length v0, v1

    .line 537
    add-int/lit8 v0, v0, -0x1

    .line 538
    .line 539
    if-eq v13, v0, :cond_23

    .line 540
    .line 541
    add-int/lit8 v13, v13, 0x1

    .line 542
    .line 543
    move-object/from16 v0, p0

    .line 544
    .line 545
    goto :goto_14

    .line 546
    :cond_23
    array-length v0, v1

    .line 547
    add-int/lit8 v0, v0, -0x1

    .line 548
    .line 549
    if-ne v13, v0, :cond_24

    .line 550
    .line 551
    cmpl-float v0, v12, v14

    .line 552
    .line 553
    if-ltz v0, :cond_24

    .line 554
    .line 555
    mul-float v7, v7, v16

    .line 556
    .line 557
    float-to-int v0, v7

    .line 558
    aget v7, v4, v13

    .line 559
    .line 560
    invoke-static {v7}, Landroid/graphics/Color;->red(I)I

    .line 561
    .line 562
    .line 563
    move-result v7

    .line 564
    aget v12, v4, v13

    .line 565
    .line 566
    invoke-static {v12}, Landroid/graphics/Color;->green(I)I

    .line 567
    .line 568
    .line 569
    move-result v12

    .line 570
    aget v4, v4, v13

    .line 571
    .line 572
    invoke-static {v4}, Landroid/graphics/Color;->blue(I)I

    .line 573
    .line 574
    .line 575
    move-result v4

    .line 576
    invoke-static {v0, v7, v12, v4}, Landroid/graphics/Color;->argb(IIII)I

    .line 577
    .line 578
    .line 579
    move-result v0

    .line 580
    goto :goto_16

    .line 581
    :cond_24
    add-int/lit8 v0, v13, -0x1

    .line 582
    .line 583
    aget v15, v1, v0

    .line 584
    .line 585
    sub-float/2addr v14, v15

    .line 586
    sub-float/2addr v12, v15

    .line 587
    div-float/2addr v12, v14

    .line 588
    aget v13, v4, v13

    .line 589
    .line 590
    aget v0, v4, v0

    .line 591
    .line 592
    invoke-static {v12, v0, v13}, Le0/c;->c(FII)I

    .line 593
    .line 594
    .line 595
    move-result v0

    .line 596
    mul-float v7, v7, v16

    .line 597
    .line 598
    float-to-int v4, v7

    .line 599
    invoke-static {v0}, Landroid/graphics/Color;->red(I)I

    .line 600
    .line 601
    .line 602
    move-result v7

    .line 603
    invoke-static {v0}, Landroid/graphics/Color;->green(I)I

    .line 604
    .line 605
    .line 606
    move-result v12

    .line 607
    invoke-static {v0}, Landroid/graphics/Color;->blue(I)I

    .line 608
    .line 609
    .line 610
    move-result v0

    .line 611
    invoke-static {v4, v7, v12, v0}, Landroid/graphics/Color;->argb(IIII)I

    .line 612
    .line 613
    .line 614
    move-result v0

    .line 615
    goto :goto_16

    .line 616
    :cond_25
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 617
    .line 618
    invoke-direct {v0, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    throw v0

    .line 622
    :cond_26
    :goto_15
    aget v0, v4, v17

    .line 623
    .line 624
    :goto_16
    aput v0, v10, v11

    .line 625
    .line 626
    :goto_17
    add-int/lit8 v11, v11, 0x1

    .line 627
    .line 628
    move-object/from16 v0, p0

    .line 629
    .line 630
    move/from16 v4, v17

    .line 631
    .line 632
    const/4 v7, 0x2

    .line 633
    goto/16 :goto_d

    .line 634
    .line 635
    :cond_27
    new-instance v0, Lz/d;

    .line 636
    .line 637
    invoke-direct {v0, v9, v10}, Lz/d;-><init>([F[I)V

    .line 638
    .line 639
    .line 640
    return-object v0
.end method
