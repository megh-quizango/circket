.class public final Landroidx/compose/foundation/lazy/LazyListKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final LazyList(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Ls9/c;Landroidx/compose/runtime/Composer;III)V
    .locals 29
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableTarget;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/Modifier;",
            "Landroidx/compose/foundation/lazy/LazyListState;",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "ZZ",
            "Landroidx/compose/foundation/gestures/FlingBehavior;",
            "ZI",
            "Landroidx/compose/ui/Alignment$Horizontal;",
            "Landroidx/compose/foundation/layout/Arrangement$Vertical;",
            "Landroidx/compose/ui/Alignment$Vertical;",
            "Landroidx/compose/foundation/layout/Arrangement$Horizontal;",
            "Ls9/c;",
            "Landroidx/compose/runtime/Composer;",
            "III)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move/from16 v5, p4

    .line 6
    .line 7
    move-object/from16 v0, p12

    .line 8
    .line 9
    move/from16 v2, p14

    .line 10
    .line 11
    move/from16 v4, p15

    .line 12
    .line 13
    move/from16 v6, p16

    .line 14
    .line 15
    const v7, 0x25001c13

    .line 16
    .line 17
    .line 18
    move-object/from16 v8, p13

    .line 19
    .line 20
    invoke-interface {v8, v7}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 21
    .line 22
    .line 23
    move-result-object v15

    .line 24
    and-int/lit8 v8, v6, 0x1

    .line 25
    .line 26
    if-eqz v8, :cond_0

    .line 27
    .line 28
    or-int/lit8 v8, v2, 0x6

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    and-int/lit8 v8, v2, 0x6

    .line 32
    .line 33
    if-nez v8, :cond_2

    .line 34
    .line 35
    invoke-interface {v15, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v8

    .line 39
    if-eqz v8, :cond_1

    .line 40
    .line 41
    const/4 v8, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v8, 0x2

    .line 44
    :goto_0
    or-int/2addr v8, v2

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move v8, v2

    .line 47
    :goto_1
    and-int/lit8 v11, v6, 0x2

    .line 48
    .line 49
    if-eqz v11, :cond_3

    .line 50
    .line 51
    or-int/lit8 v8, v8, 0x30

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_3
    and-int/lit8 v11, v2, 0x30

    .line 55
    .line 56
    if-nez v11, :cond_5

    .line 57
    .line 58
    invoke-interface {v15, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v11

    .line 62
    if-eqz v11, :cond_4

    .line 63
    .line 64
    const/16 v11, 0x20

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/16 v11, 0x10

    .line 68
    .line 69
    :goto_2
    or-int/2addr v8, v11

    .line 70
    :cond_5
    :goto_3
    and-int/lit8 v11, v6, 0x4

    .line 71
    .line 72
    const/16 v16, 0x100

    .line 73
    .line 74
    if-eqz v11, :cond_7

    .line 75
    .line 76
    or-int/lit16 v8, v8, 0x180

    .line 77
    .line 78
    :cond_6
    move-object/from16 v11, p2

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_7
    and-int/lit16 v11, v2, 0x180

    .line 82
    .line 83
    if-nez v11, :cond_6

    .line 84
    .line 85
    move-object/from16 v11, p2

    .line 86
    .line 87
    invoke-interface {v15, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v17

    .line 91
    if-eqz v17, :cond_8

    .line 92
    .line 93
    move/from16 v17, v16

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_8
    const/16 v17, 0x80

    .line 97
    .line 98
    :goto_4
    or-int v8, v8, v17

    .line 99
    .line 100
    :goto_5
    and-int/lit8 v17, v6, 0x8

    .line 101
    .line 102
    if-eqz v17, :cond_a

    .line 103
    .line 104
    or-int/lit16 v8, v8, 0xc00

    .line 105
    .line 106
    :cond_9
    move/from16 v9, p3

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_a
    and-int/lit16 v9, v2, 0xc00

    .line 110
    .line 111
    if-nez v9, :cond_9

    .line 112
    .line 113
    move/from16 v9, p3

    .line 114
    .line 115
    invoke-interface {v15, v9}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 116
    .line 117
    .line 118
    move-result v17

    .line 119
    if-eqz v17, :cond_b

    .line 120
    .line 121
    const/16 v17, 0x800

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_b
    const/16 v17, 0x400

    .line 125
    .line 126
    :goto_6
    or-int v8, v8, v17

    .line 127
    .line 128
    :goto_7
    and-int/lit8 v17, v6, 0x10

    .line 129
    .line 130
    if-eqz v17, :cond_c

    .line 131
    .line 132
    or-int/lit16 v8, v8, 0x6000

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_c
    and-int/lit16 v10, v2, 0x6000

    .line 136
    .line 137
    if-nez v10, :cond_e

    .line 138
    .line 139
    invoke-interface {v15, v5}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    if-eqz v10, :cond_d

    .line 144
    .line 145
    const/16 v10, 0x4000

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_d
    const/16 v10, 0x2000

    .line 149
    .line 150
    :goto_8
    or-int/2addr v8, v10

    .line 151
    :cond_e
    :goto_9
    and-int/lit8 v10, v6, 0x20

    .line 152
    .line 153
    const/high16 v18, 0x30000

    .line 154
    .line 155
    if-eqz v10, :cond_10

    .line 156
    .line 157
    or-int v8, v8, v18

    .line 158
    .line 159
    :cond_f
    move-object/from16 v10, p5

    .line 160
    .line 161
    goto :goto_b

    .line 162
    :cond_10
    and-int v10, v2, v18

    .line 163
    .line 164
    if-nez v10, :cond_f

    .line 165
    .line 166
    move-object/from16 v10, p5

    .line 167
    .line 168
    invoke-interface {v15, v10}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v18

    .line 172
    if-eqz v18, :cond_11

    .line 173
    .line 174
    const/high16 v18, 0x20000

    .line 175
    .line 176
    goto :goto_a

    .line 177
    :cond_11
    const/high16 v18, 0x10000

    .line 178
    .line 179
    :goto_a
    or-int v8, v8, v18

    .line 180
    .line 181
    :goto_b
    and-int/lit8 v18, v6, 0x40

    .line 182
    .line 183
    const/high16 v19, 0x180000

    .line 184
    .line 185
    if-eqz v18, :cond_12

    .line 186
    .line 187
    or-int v8, v8, v19

    .line 188
    .line 189
    move/from16 v7, p6

    .line 190
    .line 191
    goto :goto_d

    .line 192
    :cond_12
    and-int v18, v2, v19

    .line 193
    .line 194
    move/from16 v7, p6

    .line 195
    .line 196
    if-nez v18, :cond_14

    .line 197
    .line 198
    invoke-interface {v15, v7}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 199
    .line 200
    .line 201
    move-result v19

    .line 202
    if-eqz v19, :cond_13

    .line 203
    .line 204
    const/high16 v19, 0x100000

    .line 205
    .line 206
    goto :goto_c

    .line 207
    :cond_13
    const/high16 v19, 0x80000

    .line 208
    .line 209
    :goto_c
    or-int v8, v8, v19

    .line 210
    .line 211
    :cond_14
    :goto_d
    and-int/lit16 v12, v6, 0x80

    .line 212
    .line 213
    const/high16 v20, 0xc00000

    .line 214
    .line 215
    if-eqz v12, :cond_15

    .line 216
    .line 217
    or-int v8, v8, v20

    .line 218
    .line 219
    move/from16 v13, p7

    .line 220
    .line 221
    goto :goto_f

    .line 222
    :cond_15
    and-int v20, v2, v20

    .line 223
    .line 224
    move/from16 v13, p7

    .line 225
    .line 226
    if-nez v20, :cond_17

    .line 227
    .line 228
    invoke-interface {v15, v13}, Landroidx/compose/runtime/Composer;->changed(I)Z

    .line 229
    .line 230
    .line 231
    move-result v21

    .line 232
    if-eqz v21, :cond_16

    .line 233
    .line 234
    const/high16 v21, 0x800000

    .line 235
    .line 236
    goto :goto_e

    .line 237
    :cond_16
    const/high16 v21, 0x400000

    .line 238
    .line 239
    :goto_e
    or-int v8, v8, v21

    .line 240
    .line 241
    :cond_17
    :goto_f
    and-int/lit16 v14, v6, 0x100

    .line 242
    .line 243
    const/high16 v22, 0x6000000

    .line 244
    .line 245
    if-eqz v14, :cond_18

    .line 246
    .line 247
    or-int v8, v8, v22

    .line 248
    .line 249
    move-object/from16 v2, p8

    .line 250
    .line 251
    goto :goto_11

    .line 252
    :cond_18
    and-int v22, v2, v22

    .line 253
    .line 254
    move-object/from16 v2, p8

    .line 255
    .line 256
    if-nez v22, :cond_1a

    .line 257
    .line 258
    invoke-interface {v15, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v22

    .line 262
    if-eqz v22, :cond_19

    .line 263
    .line 264
    const/high16 v22, 0x4000000

    .line 265
    .line 266
    goto :goto_10

    .line 267
    :cond_19
    const/high16 v22, 0x2000000

    .line 268
    .line 269
    :goto_10
    or-int v8, v8, v22

    .line 270
    .line 271
    :cond_1a
    :goto_11
    and-int/lit16 v2, v6, 0x200

    .line 272
    .line 273
    const/high16 v22, 0x30000000

    .line 274
    .line 275
    if-eqz v2, :cond_1c

    .line 276
    .line 277
    or-int v8, v8, v22

    .line 278
    .line 279
    :cond_1b
    move/from16 v22, v2

    .line 280
    .line 281
    move-object/from16 v2, p9

    .line 282
    .line 283
    goto :goto_13

    .line 284
    :cond_1c
    and-int v22, p14, v22

    .line 285
    .line 286
    if-nez v22, :cond_1b

    .line 287
    .line 288
    move/from16 v22, v2

    .line 289
    .line 290
    move-object/from16 v2, p9

    .line 291
    .line 292
    invoke-interface {v15, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v23

    .line 296
    if-eqz v23, :cond_1d

    .line 297
    .line 298
    const/high16 v23, 0x20000000

    .line 299
    .line 300
    goto :goto_12

    .line 301
    :cond_1d
    const/high16 v23, 0x10000000

    .line 302
    .line 303
    :goto_12
    or-int v8, v8, v23

    .line 304
    .line 305
    :goto_13
    and-int/lit16 v2, v6, 0x400

    .line 306
    .line 307
    if-eqz v2, :cond_1e

    .line 308
    .line 309
    or-int/lit8 v17, v4, 0x6

    .line 310
    .line 311
    move/from16 v23, v2

    .line 312
    .line 313
    move-object/from16 v2, p10

    .line 314
    .line 315
    goto :goto_15

    .line 316
    :cond_1e
    and-int/lit8 v23, v4, 0x6

    .line 317
    .line 318
    if-nez v23, :cond_20

    .line 319
    .line 320
    move/from16 v23, v2

    .line 321
    .line 322
    move-object/from16 v2, p10

    .line 323
    .line 324
    invoke-interface {v15, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v24

    .line 328
    if-eqz v24, :cond_1f

    .line 329
    .line 330
    const/16 v17, 0x4

    .line 331
    .line 332
    goto :goto_14

    .line 333
    :cond_1f
    const/16 v17, 0x2

    .line 334
    .line 335
    :goto_14
    or-int v17, v4, v17

    .line 336
    .line 337
    goto :goto_15

    .line 338
    :cond_20
    move/from16 v23, v2

    .line 339
    .line 340
    move-object/from16 v2, p10

    .line 341
    .line 342
    move/from16 v17, v4

    .line 343
    .line 344
    :goto_15
    and-int/lit16 v2, v6, 0x800

    .line 345
    .line 346
    if-eqz v2, :cond_21

    .line 347
    .line 348
    or-int/lit8 v17, v17, 0x30

    .line 349
    .line 350
    move/from16 v24, v2

    .line 351
    .line 352
    :goto_16
    move/from16 v2, v17

    .line 353
    .line 354
    goto :goto_18

    .line 355
    :cond_21
    and-int/lit8 v24, v4, 0x30

    .line 356
    .line 357
    if-nez v24, :cond_23

    .line 358
    .line 359
    move/from16 v24, v2

    .line 360
    .line 361
    move-object/from16 v2, p11

    .line 362
    .line 363
    invoke-interface {v15, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v25

    .line 367
    if-eqz v25, :cond_22

    .line 368
    .line 369
    const/16 v19, 0x20

    .line 370
    .line 371
    goto :goto_17

    .line 372
    :cond_22
    const/16 v19, 0x10

    .line 373
    .line 374
    :goto_17
    or-int v17, v17, v19

    .line 375
    .line 376
    goto :goto_16

    .line 377
    :cond_23
    move/from16 v24, v2

    .line 378
    .line 379
    move-object/from16 v2, p11

    .line 380
    .line 381
    goto :goto_16

    .line 382
    :goto_18
    and-int/lit16 v7, v6, 0x1000

    .line 383
    .line 384
    if-eqz v7, :cond_24

    .line 385
    .line 386
    or-int/lit16 v2, v2, 0x180

    .line 387
    .line 388
    goto :goto_1a

    .line 389
    :cond_24
    and-int/lit16 v7, v4, 0x180

    .line 390
    .line 391
    if-nez v7, :cond_26

    .line 392
    .line 393
    invoke-interface {v15, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v7

    .line 397
    if-eqz v7, :cond_25

    .line 398
    .line 399
    goto :goto_19

    .line 400
    :cond_25
    const/16 v16, 0x80

    .line 401
    .line 402
    :goto_19
    or-int v2, v2, v16

    .line 403
    .line 404
    :cond_26
    :goto_1a
    const v7, 0x12492493

    .line 405
    .line 406
    .line 407
    and-int/2addr v7, v8

    .line 408
    const v4, 0x12492492

    .line 409
    .line 410
    .line 411
    if-ne v7, v4, :cond_28

    .line 412
    .line 413
    and-int/lit16 v4, v2, 0x93

    .line 414
    .line 415
    const/16 v7, 0x92

    .line 416
    .line 417
    if-ne v4, v7, :cond_28

    .line 418
    .line 419
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    if-nez v4, :cond_27

    .line 424
    .line 425
    goto :goto_1b

    .line 426
    :cond_27
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 427
    .line 428
    .line 429
    move-object/from16 v9, p8

    .line 430
    .line 431
    move-object/from16 v10, p9

    .line 432
    .line 433
    move-object/from16 v11, p10

    .line 434
    .line 435
    move-object/from16 v12, p11

    .line 436
    .line 437
    move v8, v13

    .line 438
    goto/16 :goto_22

    .line 439
    .line 440
    :cond_28
    :goto_1b
    if-eqz v12, :cond_29

    .line 441
    .line 442
    const/4 v4, 0x0

    .line 443
    move v7, v4

    .line 444
    goto :goto_1c

    .line 445
    :cond_29
    move v7, v13

    .line 446
    :goto_1c
    const/4 v4, 0x0

    .line 447
    if-eqz v14, :cond_2a

    .line 448
    .line 449
    move-object v12, v4

    .line 450
    goto :goto_1d

    .line 451
    :cond_2a
    move-object/from16 v12, p8

    .line 452
    .line 453
    :goto_1d
    if-eqz v22, :cond_2b

    .line 454
    .line 455
    move-object v13, v4

    .line 456
    goto :goto_1e

    .line 457
    :cond_2b
    move-object/from16 v13, p9

    .line 458
    .line 459
    :goto_1e
    if-eqz v23, :cond_2c

    .line 460
    .line 461
    move-object v14, v4

    .line 462
    goto :goto_1f

    .line 463
    :cond_2c
    move-object/from16 v14, p10

    .line 464
    .line 465
    :goto_1f
    if-eqz v24, :cond_2d

    .line 466
    .line 467
    goto :goto_20

    .line 468
    :cond_2d
    move-object/from16 v4, p11

    .line 469
    .line 470
    :goto_20
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 471
    .line 472
    .line 473
    move-result v16

    .line 474
    move-object/from16 p7, v4

    .line 475
    .line 476
    if-eqz v16, :cond_2e

    .line 477
    .line 478
    const-string v4, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)"

    .line 479
    .line 480
    const v6, 0x25001c13

    .line 481
    .line 482
    .line 483
    invoke-static {v6, v8, v2, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 484
    .line 485
    .line 486
    :cond_2e
    shr-int/lit8 v4, v8, 0x3

    .line 487
    .line 488
    and-int/lit8 v18, v4, 0xe

    .line 489
    .line 490
    shr-int/lit8 v4, v2, 0x3

    .line 491
    .line 492
    and-int/lit8 v4, v4, 0x70

    .line 493
    .line 494
    or-int v4, v18, v4

    .line 495
    .line 496
    invoke-static {v3, v0, v15, v4}, Landroidx/compose/foundation/lazy/LazyListItemProviderKt;->rememberLazyListItemProviderLambda(Landroidx/compose/foundation/lazy/LazyListState;Ls9/c;Landroidx/compose/runtime/Composer;I)Ls9/a;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    shr-int/lit8 v6, v8, 0x9

    .line 501
    .line 502
    and-int/lit8 v16, v6, 0x70

    .line 503
    .line 504
    or-int v0, v18, v16

    .line 505
    .line 506
    invoke-static {v3, v5, v15, v0}, Landroidx/compose/foundation/lazy/LazyListSemanticsKt;->rememberLazyListSemanticState(Landroidx/compose/foundation/lazy/LazyListState;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    move-object/from16 p8, v0

    .line 511
    .line 512
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    sget-object v16, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 517
    .line 518
    move/from16 v17, v2

    .line 519
    .line 520
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    if-ne v0, v2, :cond_2f

    .line 525
    .line 526
    sget-object v0, Li9/k;->j:Li9/k;

    .line 527
    .line 528
    invoke-static {v0, v15}, Landroidx/compose/runtime/EffectsKt;->createCompositionCoroutineScope(Li9/j;Landroidx/compose/runtime/Composer;)Lea/c0;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    invoke-static {v0, v15}, La5/a;->e(Lea/c0;Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    :cond_2f
    check-cast v0, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    .line 537
    .line 538
    invoke-virtual {v0}, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;->getCoroutineScope()Lea/c0;

    .line 539
    .line 540
    .line 541
    move-result-object v0

    .line 542
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalGraphicsContext()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 543
    .line 544
    .line 545
    move-result-object v2

    .line 546
    invoke-interface {v15, v2}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v2

    .line 550
    check-cast v2, Landroidx/compose/ui/graphics/GraphicsContext;

    .line 551
    .line 552
    move-object/from16 p9, v0

    .line 553
    .line 554
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalScrollCaptureInProgress()Landroidx/compose/runtime/CompositionLocal;

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    invoke-interface {v15, v0}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    check-cast v0, Ljava/lang/Boolean;

    .line 563
    .line 564
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 565
    .line 566
    .line 567
    move-result v0

    .line 568
    xor-int/lit8 v0, v0, 0x1

    .line 569
    .line 570
    and-int/lit8 v19, v8, 0x70

    .line 571
    .line 572
    move/from16 p10, v0

    .line 573
    .line 574
    and-int/lit16 v0, v8, 0x1c00

    .line 575
    .line 576
    const v16, 0xfff0

    .line 577
    .line 578
    .line 579
    and-int v16, v8, v16

    .line 580
    .line 581
    shr-int/lit8 v20, v8, 0x6

    .line 582
    .line 583
    const/high16 v21, 0x70000

    .line 584
    .line 585
    and-int v22, v20, v21

    .line 586
    .line 587
    or-int v16, v16, v22

    .line 588
    .line 589
    const/high16 v22, 0x380000

    .line 590
    .line 591
    and-int v22, v20, v22

    .line 592
    .line 593
    or-int v16, v16, v22

    .line 594
    .line 595
    shl-int/lit8 v17, v17, 0x15

    .line 596
    .line 597
    const/high16 v22, 0x1c00000

    .line 598
    .line 599
    and-int v22, v17, v22

    .line 600
    .line 601
    or-int v16, v16, v22

    .line 602
    .line 603
    const/high16 v22, 0xe000000

    .line 604
    .line 605
    and-int v17, v17, v22

    .line 606
    .line 607
    or-int v16, v16, v17

    .line 608
    .line 609
    const/high16 v17, 0x70000000

    .line 610
    .line 611
    and-int v17, v8, v17

    .line 612
    .line 613
    or-int v16, v16, v17

    .line 614
    .line 615
    const/16 v17, 0x0

    .line 616
    .line 617
    move-object v10, v13

    .line 618
    move-object v13, v2

    .line 619
    move-object v2, v4

    .line 620
    move-object v4, v11

    .line 621
    move-object v11, v10

    .line 622
    move-object/from16 v10, p7

    .line 623
    .line 624
    move/from16 v23, v0

    .line 625
    .line 626
    move v0, v6

    .line 627
    move/from16 v22, v8

    .line 628
    .line 629
    move-object v8, v12

    .line 630
    move-object/from16 v12, p9

    .line 631
    .line 632
    move v6, v5

    .line 633
    move v5, v9

    .line 634
    move-object v9, v14

    .line 635
    move/from16 v14, p10

    .line 636
    .line 637
    invoke-static/range {v2 .. v17}, Landroidx/compose/foundation/lazy/LazyListKt;->rememberLazyListMeasurePolicy(Ls9/a;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lea/c0;Landroidx/compose/ui/graphics/GraphicsContext;ZLandroidx/compose/runtime/Composer;II)Ls9/e;

    .line 638
    .line 639
    .line 640
    move-result-object v17

    .line 641
    move-object/from16 v24, v8

    .line 642
    .line 643
    move-object/from16 v26, v9

    .line 644
    .line 645
    move-object/from16 v27, v10

    .line 646
    .line 647
    move-object/from16 v25, v11

    .line 648
    .line 649
    move-object v8, v2

    .line 650
    move v2, v7

    .line 651
    if-eqz p4, :cond_30

    .line 652
    .line 653
    sget-object v4, Landroidx/compose/foundation/gestures/Orientation;->Vertical:Landroidx/compose/foundation/gestures/Orientation;

    .line 654
    .line 655
    goto :goto_21

    .line 656
    :cond_30
    sget-object v4, Landroidx/compose/foundation/gestures/Orientation;->Horizontal:Landroidx/compose/foundation/gestures/Orientation;

    .line 657
    .line 658
    :goto_21
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/LazyListState;->getRemeasurementModifier$foundation_release()Landroidx/compose/ui/layout/RemeasurementModifier;

    .line 659
    .line 660
    .line 661
    move-result-object v5

    .line 662
    invoke-interface {v1, v5}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 663
    .line 664
    .line 665
    move-result-object v5

    .line 666
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/LazyListState;->getAwaitLayoutModifier$foundation_release()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;

    .line 667
    .line 668
    .line 669
    move-result-object v6

    .line 670
    invoke-interface {v5, v6}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 671
    .line 672
    .line 673
    move-result-object v5

    .line 674
    const v6, 0xe000

    .line 675
    .line 676
    .line 677
    and-int v6, v20, v6

    .line 678
    .line 679
    shl-int/lit8 v7, v22, 0x6

    .line 680
    .line 681
    and-int v7, v7, v21

    .line 682
    .line 683
    or-int/2addr v6, v7

    .line 684
    move/from16 v13, p3

    .line 685
    .line 686
    move/from16 v12, p6

    .line 687
    .line 688
    move-object/from16 v10, p8

    .line 689
    .line 690
    move-object v11, v4

    .line 691
    move-object v9, v8

    .line 692
    move-object v14, v15

    .line 693
    move-object v8, v5

    .line 694
    move v15, v6

    .line 695
    invoke-static/range {v8 .. v15}, Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsKt;->lazyLayoutSemantics(Landroidx/compose/ui/Modifier;Ls9/a;Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;

    .line 696
    .line 697
    .line 698
    move-result-object v8

    .line 699
    move-object/from16 v20, v9

    .line 700
    .line 701
    move-object v15, v14

    .line 702
    shr-int/lit8 v5, v22, 0x12

    .line 703
    .line 704
    and-int/lit8 v5, v5, 0x70

    .line 705
    .line 706
    or-int v5, v18, v5

    .line 707
    .line 708
    invoke-static {v3, v2, v15, v5}, Landroidx/compose/foundation/lazy/LazyListBeyondBoundsModifierKt;->rememberLazyListBeyondBoundsState(Landroidx/compose/foundation/lazy/LazyListState;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;

    .line 709
    .line 710
    .line 711
    move-result-object v9

    .line 712
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/LazyListState;->getBeyondBoundsInfo$foundation_release()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;

    .line 713
    .line 714
    .line 715
    move-result-object v10

    .line 716
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalLayoutDirection()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 717
    .line 718
    .line 719
    move-result-object v5

    .line 720
    invoke-interface {v15, v5}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v5

    .line 724
    move-object v12, v5

    .line 725
    check-cast v12, Landroidx/compose/ui/unit/LayoutDirection;

    .line 726
    .line 727
    sget v5, Landroidx/compose/runtime/collection/MutableVector;->$stable:I

    .line 728
    .line 729
    shl-int/lit8 v5, v5, 0x6

    .line 730
    .line 731
    or-int v5, v5, v23

    .line 732
    .line 733
    const/high16 v6, 0x380000

    .line 734
    .line 735
    and-int v6, v22, v6

    .line 736
    .line 737
    or-int v16, v5, v6

    .line 738
    .line 739
    move/from16 v11, p3

    .line 740
    .line 741
    move/from16 v14, p6

    .line 742
    .line 743
    move-object v13, v4

    .line 744
    invoke-static/range {v8 .. v16}, Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocalKt;->lazyLayoutBeyondBoundsModifier(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;ZLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;

    .line 745
    .line 746
    .line 747
    move-result-object v4

    .line 748
    move-object v11, v13

    .line 749
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/LazyListState;->getItemAnimator$foundation_release()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;

    .line 750
    .line 751
    .line 752
    move-result-object v5

    .line 753
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;->getModifier()Landroidx/compose/ui/Modifier;

    .line 754
    .line 755
    .line 756
    move-result-object v5

    .line 757
    invoke-interface {v4, v5}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 758
    .line 759
    .line 760
    move-result-object v4

    .line 761
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/LazyListState;->getInternalInteractionSource$foundation_release()Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 762
    .line 763
    .line 764
    move-result-object v8

    .line 765
    and-int/lit16 v0, v0, 0x1c00

    .line 766
    .line 767
    or-int v0, v19, v0

    .line 768
    .line 769
    const v5, 0xe000

    .line 770
    .line 771
    .line 772
    shl-int/lit8 v6, v22, 0x3

    .line 773
    .line 774
    and-int/2addr v5, v6

    .line 775
    or-int/2addr v0, v5

    .line 776
    and-int v5, v22, v21

    .line 777
    .line 778
    or-int/2addr v0, v5

    .line 779
    const/16 v12, 0x40

    .line 780
    .line 781
    const/4 v9, 0x0

    .line 782
    move-object v5, v11

    .line 783
    move v11, v0

    .line 784
    move v0, v2

    .line 785
    move-object v2, v4

    .line 786
    move-object v4, v5

    .line 787
    move/from16 v6, p3

    .line 788
    .line 789
    move-object/from16 v7, p5

    .line 790
    .line 791
    move/from16 v5, p6

    .line 792
    .line 793
    move-object v10, v15

    .line 794
    invoke-static/range {v2 .. v12}, Landroidx/compose/foundation/ScrollingContainerKt;->scrollingContainer(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;

    .line 795
    .line 796
    .line 797
    move-result-object v9

    .line 798
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/lazy/LazyListState;->getPrefetchState$foundation_release()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;

    .line 799
    .line 800
    .line 801
    move-result-object v10

    .line 802
    const/4 v13, 0x0

    .line 803
    const/4 v14, 0x0

    .line 804
    move-object v12, v15

    .line 805
    move-object/from16 v11, v17

    .line 806
    .line 807
    move-object/from16 v8, v20

    .line 808
    .line 809
    invoke-static/range {v8 .. v14}, Landroidx/compose/foundation/lazy/layout/LazyLayoutKt;->LazyLayout(Ls9/a;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 810
    .line 811
    .line 812
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 813
    .line 814
    .line 815
    move-result v2

    .line 816
    if-eqz v2, :cond_31

    .line 817
    .line 818
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 819
    .line 820
    .line 821
    :cond_31
    move v8, v0

    .line 822
    move-object/from16 v9, v24

    .line 823
    .line 824
    move-object/from16 v10, v25

    .line 825
    .line 826
    move-object/from16 v11, v26

    .line 827
    .line 828
    move-object/from16 v12, v27

    .line 829
    .line 830
    :goto_22
    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 831
    .line 832
    .line 833
    move-result-object v0

    .line 834
    if-eqz v0, :cond_32

    .line 835
    .line 836
    move-object v2, v0

    .line 837
    new-instance v0, Landroidx/compose/foundation/lazy/LazyListKt$LazyList$1;

    .line 838
    .line 839
    move-object/from16 v3, p2

    .line 840
    .line 841
    move/from16 v4, p3

    .line 842
    .line 843
    move/from16 v5, p4

    .line 844
    .line 845
    move-object/from16 v6, p5

    .line 846
    .line 847
    move/from16 v7, p6

    .line 848
    .line 849
    move-object/from16 v13, p12

    .line 850
    .line 851
    move/from16 v14, p14

    .line 852
    .line 853
    move/from16 v15, p15

    .line 854
    .line 855
    move/from16 v16, p16

    .line 856
    .line 857
    move-object/from16 v28, v2

    .line 858
    .line 859
    move-object/from16 v2, p1

    .line 860
    .line 861
    invoke-direct/range {v0 .. v16}, Landroidx/compose/foundation/lazy/LazyListKt$LazyList$1;-><init>(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Ls9/c;III)V

    .line 862
    .line 863
    .line 864
    move-object/from16 v2, v28

    .line 865
    .line 866
    invoke-interface {v2, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 867
    .line 868
    .line 869
    :cond_32
    return-void
.end method

.method private static final rememberLazyListMeasurePolicy(Ls9/a;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lea/c0;Landroidx/compose/ui/graphics/GraphicsContext;ZLandroidx/compose/runtime/Composer;II)Ls9/e;
    .locals 21
    .annotation build Landroidx/compose/foundation/ExperimentalFoundationApi;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            "Landroidx/compose/foundation/lazy/LazyListState;",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "ZZI",
            "Landroidx/compose/ui/Alignment$Horizontal;",
            "Landroidx/compose/ui/Alignment$Vertical;",
            "Landroidx/compose/foundation/layout/Arrangement$Horizontal;",
            "Landroidx/compose/foundation/layout/Arrangement$Vertical;",
            "Lea/c0;",
            "Landroidx/compose/ui/graphics/GraphicsContext;",
            "Z",
            "Landroidx/compose/runtime/Composer;",
            "II)",
            "Ls9/e;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p13

    .line 2
    .line 3
    move/from16 v1, p14

    .line 4
    .line 5
    move/from16 v2, p15

    .line 6
    .line 7
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    const v3, 0x758fa0a6

    .line 14
    .line 15
    .line 16
    const-string v4, "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:170)"

    .line 17
    .line 18
    invoke-static {v3, v1, v2, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    and-int/lit8 v3, v1, 0x70

    .line 22
    .line 23
    xor-int/lit8 v3, v3, 0x30

    .line 24
    .line 25
    const/16 v4, 0x20

    .line 26
    .line 27
    const/4 v6, 0x1

    .line 28
    move-object/from16 v8, p1

    .line 29
    .line 30
    if-le v3, v4, :cond_1

    .line 31
    .line 32
    invoke-interface {v0, v8}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_2

    .line 37
    .line 38
    :cond_1
    and-int/lit8 v3, v1, 0x30

    .line 39
    .line 40
    if-ne v3, v4, :cond_3

    .line 41
    .line 42
    :cond_2
    move v3, v6

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    const/4 v3, 0x0

    .line 45
    :goto_0
    and-int/lit16 v4, v1, 0x380

    .line 46
    .line 47
    xor-int/lit16 v4, v4, 0x180

    .line 48
    .line 49
    const/16 v7, 0x100

    .line 50
    .line 51
    move-object/from16 v10, p2

    .line 52
    .line 53
    if-le v4, v7, :cond_4

    .line 54
    .line 55
    invoke-interface {v0, v10}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-nez v4, :cond_5

    .line 60
    .line 61
    :cond_4
    and-int/lit16 v4, v1, 0x180

    .line 62
    .line 63
    if-ne v4, v7, :cond_6

    .line 64
    .line 65
    :cond_5
    move v4, v6

    .line 66
    goto :goto_1

    .line 67
    :cond_6
    const/4 v4, 0x0

    .line 68
    :goto_1
    or-int/2addr v3, v4

    .line 69
    and-int/lit16 v4, v1, 0x1c00

    .line 70
    .line 71
    xor-int/lit16 v4, v4, 0xc00

    .line 72
    .line 73
    const/16 v9, 0x800

    .line 74
    .line 75
    move/from16 v11, p3

    .line 76
    .line 77
    if-le v4, v9, :cond_7

    .line 78
    .line 79
    invoke-interface {v0, v11}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-nez v4, :cond_8

    .line 84
    .line 85
    :cond_7
    and-int/lit16 v4, v1, 0xc00

    .line 86
    .line 87
    if-ne v4, v9, :cond_9

    .line 88
    .line 89
    :cond_8
    move v4, v6

    .line 90
    goto :goto_2

    .line 91
    :cond_9
    const/4 v4, 0x0

    .line 92
    :goto_2
    or-int/2addr v3, v4

    .line 93
    const v4, 0xe000

    .line 94
    .line 95
    .line 96
    and-int/2addr v4, v1

    .line 97
    xor-int/lit16 v4, v4, 0x6000

    .line 98
    .line 99
    const/16 v9, 0x4000

    .line 100
    .line 101
    if-le v4, v9, :cond_a

    .line 102
    .line 103
    move/from16 v4, p4

    .line 104
    .line 105
    invoke-interface {v0, v4}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    if-nez v12, :cond_b

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_a
    move/from16 v4, p4

    .line 113
    .line 114
    :goto_3
    and-int/lit16 v12, v1, 0x6000

    .line 115
    .line 116
    if-ne v12, v9, :cond_c

    .line 117
    .line 118
    :cond_b
    move v9, v6

    .line 119
    goto :goto_4

    .line 120
    :cond_c
    const/4 v9, 0x0

    .line 121
    :goto_4
    or-int/2addr v3, v9

    .line 122
    const/high16 v9, 0x380000

    .line 123
    .line 124
    and-int/2addr v9, v1

    .line 125
    const/high16 v12, 0x180000

    .line 126
    .line 127
    xor-int/2addr v9, v12

    .line 128
    const/high16 v13, 0x100000

    .line 129
    .line 130
    if-le v9, v13, :cond_d

    .line 131
    .line 132
    move-object/from16 v9, p6

    .line 133
    .line 134
    invoke-interface {v0, v9}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v14

    .line 138
    if-nez v14, :cond_e

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_d
    move-object/from16 v9, p6

    .line 142
    .line 143
    :goto_5
    and-int/2addr v12, v1

    .line 144
    if-ne v12, v13, :cond_f

    .line 145
    .line 146
    :cond_e
    move v12, v6

    .line 147
    goto :goto_6

    .line 148
    :cond_f
    const/4 v12, 0x0

    .line 149
    :goto_6
    or-int/2addr v3, v12

    .line 150
    const/high16 v12, 0x1c00000

    .line 151
    .line 152
    and-int/2addr v12, v1

    .line 153
    const/high16 v13, 0xc00000

    .line 154
    .line 155
    xor-int/2addr v12, v13

    .line 156
    const/high16 v14, 0x800000

    .line 157
    .line 158
    if-le v12, v14, :cond_10

    .line 159
    .line 160
    move-object/from16 v12, p7

    .line 161
    .line 162
    invoke-interface {v0, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v15

    .line 166
    if-nez v15, :cond_11

    .line 167
    .line 168
    goto :goto_7

    .line 169
    :cond_10
    move-object/from16 v12, p7

    .line 170
    .line 171
    :goto_7
    and-int/2addr v13, v1

    .line 172
    if-ne v13, v14, :cond_12

    .line 173
    .line 174
    :cond_11
    move v13, v6

    .line 175
    goto :goto_8

    .line 176
    :cond_12
    const/4 v13, 0x0

    .line 177
    :goto_8
    or-int/2addr v3, v13

    .line 178
    const/high16 v13, 0xe000000

    .line 179
    .line 180
    and-int/2addr v13, v1

    .line 181
    const/high16 v14, 0x6000000

    .line 182
    .line 183
    xor-int/2addr v13, v14

    .line 184
    const/high16 v15, 0x4000000

    .line 185
    .line 186
    if-le v13, v15, :cond_13

    .line 187
    .line 188
    move-object/from16 v13, p8

    .line 189
    .line 190
    invoke-interface {v0, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v16

    .line 194
    if-nez v16, :cond_14

    .line 195
    .line 196
    goto :goto_9

    .line 197
    :cond_13
    move-object/from16 v13, p8

    .line 198
    .line 199
    :goto_9
    and-int/2addr v14, v1

    .line 200
    if-ne v14, v15, :cond_15

    .line 201
    .line 202
    :cond_14
    move v14, v6

    .line 203
    goto :goto_a

    .line 204
    :cond_15
    const/4 v14, 0x0

    .line 205
    :goto_a
    or-int/2addr v3, v14

    .line 206
    const/high16 v14, 0x70000000

    .line 207
    .line 208
    and-int/2addr v14, v1

    .line 209
    const/high16 v15, 0x30000000

    .line 210
    .line 211
    xor-int/2addr v14, v15

    .line 212
    const/high16 v5, 0x20000000

    .line 213
    .line 214
    if-le v14, v5, :cond_16

    .line 215
    .line 216
    move-object/from16 v14, p9

    .line 217
    .line 218
    invoke-interface {v0, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v17

    .line 222
    if-nez v17, :cond_17

    .line 223
    .line 224
    goto :goto_b

    .line 225
    :cond_16
    move-object/from16 v14, p9

    .line 226
    .line 227
    :goto_b
    and-int/2addr v1, v15

    .line 228
    if-ne v1, v5, :cond_18

    .line 229
    .line 230
    :cond_17
    move v1, v6

    .line 231
    goto :goto_c

    .line 232
    :cond_18
    const/4 v1, 0x0

    .line 233
    :goto_c
    or-int/2addr v1, v3

    .line 234
    move-object/from16 v3, p11

    .line 235
    .line 236
    invoke-interface {v0, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    or-int/2addr v1, v5

    .line 241
    and-int/lit16 v5, v2, 0x380

    .line 242
    .line 243
    xor-int/lit16 v5, v5, 0x180

    .line 244
    .line 245
    move/from16 v15, p12

    .line 246
    .line 247
    if-le v5, v7, :cond_19

    .line 248
    .line 249
    invoke-interface {v0, v15}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 250
    .line 251
    .line 252
    move-result v5

    .line 253
    if-nez v5, :cond_1a

    .line 254
    .line 255
    :cond_19
    and-int/lit16 v2, v2, 0x180

    .line 256
    .line 257
    if-ne v2, v7, :cond_1b

    .line 258
    .line 259
    :cond_1a
    move v5, v6

    .line 260
    goto :goto_d

    .line 261
    :cond_1b
    const/4 v5, 0x0

    .line 262
    :goto_d
    or-int/2addr v1, v5

    .line 263
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    if-nez v1, :cond_1c

    .line 268
    .line 269
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 270
    .line 271
    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    if-ne v2, v1, :cond_1d

    .line 276
    .line 277
    :cond_1c
    new-instance v7, Landroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1;

    .line 278
    .line 279
    move-object/from16 v16, v14

    .line 280
    .line 281
    move-object v14, v13

    .line 282
    move-object/from16 v13, v16

    .line 283
    .line 284
    move/from16 v16, p5

    .line 285
    .line 286
    move-object/from16 v17, p10

    .line 287
    .line 288
    move-object/from16 v18, v3

    .line 289
    .line 290
    move-object/from16 v19, v9

    .line 291
    .line 292
    move-object/from16 v20, v12

    .line 293
    .line 294
    move-object/from16 v12, p0

    .line 295
    .line 296
    move v9, v4

    .line 297
    invoke-direct/range {v7 .. v20}, Landroidx/compose/foundation/lazy/LazyListKt$rememberLazyListMeasurePolicy$1$1;-><init>(Landroidx/compose/foundation/lazy/LazyListState;ZLandroidx/compose/foundation/layout/PaddingValues;ZLs9/a;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZILea/c0;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;)V

    .line 298
    .line 299
    .line 300
    invoke-interface {v0, v7}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    move-object v2, v7

    .line 304
    :cond_1d
    check-cast v2, Ls9/e;

    .line 305
    .line 306
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    if-eqz v0, :cond_1e

    .line 311
    .line 312
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 313
    .line 314
    .line 315
    :cond_1e
    return-object v2
.end method
