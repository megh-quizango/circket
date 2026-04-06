.class public final Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final LazyStaggeredGrid-LJWHXA8(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZFFLs9/c;Landroidx/compose/runtime/Composer;III)V
    .locals 27
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableTarget;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;",
            "Landroidx/compose/foundation/gestures/Orientation;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;",
            "Landroidx/compose/ui/Modifier;",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "Z",
            "Landroidx/compose/foundation/gestures/FlingBehavior;",
            "ZFF",
            "Ls9/c;",
            "Landroidx/compose/runtime/Composer;",
            "III)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v12, p10

    .line 6
    .line 7
    move/from16 v13, p12

    .line 8
    .line 9
    move/from16 v14, p14

    .line 10
    .line 11
    const v0, 0x112f08d6

    .line 12
    .line 13
    .line 14
    move-object/from16 v2, p11

    .line 15
    .line 16
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 17
    .line 18
    .line 19
    move-result-object v8

    .line 20
    and-int/lit8 v2, v14, 0x1

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    or-int/lit8 v2, v13, 0x6

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    and-int/lit8 v2, v13, 0x6

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    const/4 v2, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v2, 0x2

    .line 40
    :goto_0
    or-int/2addr v2, v13

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v2, v13

    .line 43
    :goto_1
    and-int/lit8 v6, v14, 0x2

    .line 44
    .line 45
    if-eqz v6, :cond_4

    .line 46
    .line 47
    or-int/lit8 v2, v2, 0x30

    .line 48
    .line 49
    :cond_3
    move-object/from16 v6, p1

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    and-int/lit8 v6, v13, 0x30

    .line 53
    .line 54
    if-nez v6, :cond_3

    .line 55
    .line 56
    move-object/from16 v6, p1

    .line 57
    .line 58
    invoke-interface {v8, v6}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_5

    .line 63
    .line 64
    const/16 v7, 0x20

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_5
    const/16 v7, 0x10

    .line 68
    .line 69
    :goto_2
    or-int/2addr v2, v7

    .line 70
    :goto_3
    and-int/lit8 v7, v14, 0x4

    .line 71
    .line 72
    if-eqz v7, :cond_6

    .line 73
    .line 74
    or-int/lit16 v2, v2, 0x180

    .line 75
    .line 76
    goto :goto_6

    .line 77
    :cond_6
    and-int/lit16 v7, v13, 0x180

    .line 78
    .line 79
    if-nez v7, :cond_9

    .line 80
    .line 81
    and-int/lit16 v7, v13, 0x200

    .line 82
    .line 83
    if-nez v7, :cond_7

    .line 84
    .line 85
    invoke-interface {v8, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    goto :goto_4

    .line 90
    :cond_7
    invoke-interface {v8, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    :goto_4
    if-eqz v7, :cond_8

    .line 95
    .line 96
    const/16 v7, 0x100

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/16 v7, 0x80

    .line 100
    .line 101
    :goto_5
    or-int/2addr v2, v7

    .line 102
    :cond_9
    :goto_6
    and-int/lit8 v7, v14, 0x8

    .line 103
    .line 104
    if-eqz v7, :cond_b

    .line 105
    .line 106
    or-int/lit16 v2, v2, 0xc00

    .line 107
    .line 108
    :cond_a
    move-object/from16 v9, p3

    .line 109
    .line 110
    goto :goto_8

    .line 111
    :cond_b
    and-int/lit16 v9, v13, 0xc00

    .line 112
    .line 113
    if-nez v9, :cond_a

    .line 114
    .line 115
    move-object/from16 v9, p3

    .line 116
    .line 117
    invoke-interface {v8, v9}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    if-eqz v10, :cond_c

    .line 122
    .line 123
    const/16 v10, 0x800

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_c
    const/16 v10, 0x400

    .line 127
    .line 128
    :goto_7
    or-int/2addr v2, v10

    .line 129
    :goto_8
    and-int/lit8 v10, v14, 0x10

    .line 130
    .line 131
    if-eqz v10, :cond_e

    .line 132
    .line 133
    or-int/lit16 v2, v2, 0x6000

    .line 134
    .line 135
    :cond_d
    move-object/from16 v11, p4

    .line 136
    .line 137
    goto :goto_a

    .line 138
    :cond_e
    and-int/lit16 v11, v13, 0x6000

    .line 139
    .line 140
    if-nez v11, :cond_d

    .line 141
    .line 142
    move-object/from16 v11, p4

    .line 143
    .line 144
    invoke-interface {v8, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v15

    .line 148
    if-eqz v15, :cond_f

    .line 149
    .line 150
    const/16 v15, 0x4000

    .line 151
    .line 152
    goto :goto_9

    .line 153
    :cond_f
    const/16 v15, 0x2000

    .line 154
    .line 155
    :goto_9
    or-int/2addr v2, v15

    .line 156
    :goto_a
    and-int/lit8 v15, v14, 0x20

    .line 157
    .line 158
    const/high16 v16, 0x30000

    .line 159
    .line 160
    if-eqz v15, :cond_10

    .line 161
    .line 162
    or-int v2, v2, v16

    .line 163
    .line 164
    move/from16 v4, p5

    .line 165
    .line 166
    goto :goto_c

    .line 167
    :cond_10
    and-int v16, v13, v16

    .line 168
    .line 169
    move/from16 v4, p5

    .line 170
    .line 171
    if-nez v16, :cond_12

    .line 172
    .line 173
    invoke-interface {v8, v4}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 174
    .line 175
    .line 176
    move-result v16

    .line 177
    if-eqz v16, :cond_11

    .line 178
    .line 179
    const/high16 v16, 0x20000

    .line 180
    .line 181
    goto :goto_b

    .line 182
    :cond_11
    const/high16 v16, 0x10000

    .line 183
    .line 184
    :goto_b
    or-int v2, v2, v16

    .line 185
    .line 186
    :cond_12
    :goto_c
    const/high16 v16, 0x180000

    .line 187
    .line 188
    and-int v16, v13, v16

    .line 189
    .line 190
    if-nez v16, :cond_14

    .line 191
    .line 192
    and-int/lit8 v16, v14, 0x40

    .line 193
    .line 194
    move-object/from16 v0, p6

    .line 195
    .line 196
    if-nez v16, :cond_13

    .line 197
    .line 198
    invoke-interface {v8, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v17

    .line 202
    if-eqz v17, :cond_13

    .line 203
    .line 204
    const/high16 v17, 0x100000

    .line 205
    .line 206
    goto :goto_d

    .line 207
    :cond_13
    const/high16 v17, 0x80000

    .line 208
    .line 209
    :goto_d
    or-int v2, v2, v17

    .line 210
    .line 211
    goto :goto_e

    .line 212
    :cond_14
    move-object/from16 v0, p6

    .line 213
    .line 214
    :goto_e
    and-int/lit16 v5, v14, 0x80

    .line 215
    .line 216
    const/high16 v18, 0xc00000

    .line 217
    .line 218
    if-eqz v5, :cond_15

    .line 219
    .line 220
    or-int v2, v2, v18

    .line 221
    .line 222
    move/from16 v0, p7

    .line 223
    .line 224
    goto :goto_10

    .line 225
    :cond_15
    and-int v18, v13, v18

    .line 226
    .line 227
    move/from16 v0, p7

    .line 228
    .line 229
    if-nez v18, :cond_17

    .line 230
    .line 231
    invoke-interface {v8, v0}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 232
    .line 233
    .line 234
    move-result v18

    .line 235
    if-eqz v18, :cond_16

    .line 236
    .line 237
    const/high16 v18, 0x800000

    .line 238
    .line 239
    goto :goto_f

    .line 240
    :cond_16
    const/high16 v18, 0x400000

    .line 241
    .line 242
    :goto_f
    or-int v2, v2, v18

    .line 243
    .line 244
    :cond_17
    :goto_10
    and-int/lit16 v0, v14, 0x100

    .line 245
    .line 246
    const/high16 v18, 0x6000000

    .line 247
    .line 248
    if-eqz v0, :cond_19

    .line 249
    .line 250
    or-int v2, v2, v18

    .line 251
    .line 252
    :cond_18
    move/from16 v18, v0

    .line 253
    .line 254
    move/from16 v0, p8

    .line 255
    .line 256
    goto :goto_12

    .line 257
    :cond_19
    and-int v18, v13, v18

    .line 258
    .line 259
    if-nez v18, :cond_18

    .line 260
    .line 261
    move/from16 v18, v0

    .line 262
    .line 263
    move/from16 v0, p8

    .line 264
    .line 265
    invoke-interface {v8, v0}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 266
    .line 267
    .line 268
    move-result v19

    .line 269
    if-eqz v19, :cond_1a

    .line 270
    .line 271
    const/high16 v19, 0x4000000

    .line 272
    .line 273
    goto :goto_11

    .line 274
    :cond_1a
    const/high16 v19, 0x2000000

    .line 275
    .line 276
    :goto_11
    or-int v2, v2, v19

    .line 277
    .line 278
    :goto_12
    and-int/lit16 v0, v14, 0x200

    .line 279
    .line 280
    const/high16 v19, 0x30000000

    .line 281
    .line 282
    if-eqz v0, :cond_1c

    .line 283
    .line 284
    or-int v2, v2, v19

    .line 285
    .line 286
    :cond_1b
    move/from16 v19, v0

    .line 287
    .line 288
    move/from16 v0, p9

    .line 289
    .line 290
    goto :goto_14

    .line 291
    :cond_1c
    and-int v19, v13, v19

    .line 292
    .line 293
    if-nez v19, :cond_1b

    .line 294
    .line 295
    move/from16 v19, v0

    .line 296
    .line 297
    move/from16 v0, p9

    .line 298
    .line 299
    invoke-interface {v8, v0}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 300
    .line 301
    .line 302
    move-result v20

    .line 303
    if-eqz v20, :cond_1d

    .line 304
    .line 305
    const/high16 v20, 0x20000000

    .line 306
    .line 307
    goto :goto_13

    .line 308
    :cond_1d
    const/high16 v20, 0x10000000

    .line 309
    .line 310
    :goto_13
    or-int v2, v2, v20

    .line 311
    .line 312
    :goto_14
    and-int/lit16 v0, v14, 0x400

    .line 313
    .line 314
    if-eqz v0, :cond_1e

    .line 315
    .line 316
    or-int/lit8 v0, p13, 0x6

    .line 317
    .line 318
    goto :goto_16

    .line 319
    :cond_1e
    and-int/lit8 v0, p13, 0x6

    .line 320
    .line 321
    if-nez v0, :cond_20

    .line 322
    .line 323
    invoke-interface {v8, v12}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    if-eqz v0, :cond_1f

    .line 328
    .line 329
    const/4 v0, 0x4

    .line 330
    goto :goto_15

    .line 331
    :cond_1f
    const/4 v0, 0x2

    .line 332
    :goto_15
    or-int v0, p13, v0

    .line 333
    .line 334
    goto :goto_16

    .line 335
    :cond_20
    move/from16 v0, p13

    .line 336
    .line 337
    :goto_16
    const v20, 0x12492493

    .line 338
    .line 339
    .line 340
    move/from16 p11, v2

    .line 341
    .line 342
    and-int v2, p11, v20

    .line 343
    .line 344
    const v3, 0x12492492

    .line 345
    .line 346
    .line 347
    if-ne v2, v3, :cond_22

    .line 348
    .line 349
    and-int/lit8 v2, v0, 0x3

    .line 350
    .line 351
    const/4 v3, 0x2

    .line 352
    if-ne v2, v3, :cond_22

    .line 353
    .line 354
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 355
    .line 356
    .line 357
    move-result v2

    .line 358
    if-nez v2, :cond_21

    .line 359
    .line 360
    goto :goto_17

    .line 361
    :cond_21
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 362
    .line 363
    .line 364
    move-object/from16 v7, p6

    .line 365
    .line 366
    move/from16 v10, p9

    .line 367
    .line 368
    move v6, v4

    .line 369
    move-object v0, v8

    .line 370
    move-object v4, v9

    .line 371
    move-object v5, v11

    .line 372
    move/from16 v8, p7

    .line 373
    .line 374
    move/from16 v9, p8

    .line 375
    .line 376
    goto/16 :goto_21

    .line 377
    .line 378
    :cond_22
    :goto_17
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 379
    .line 380
    .line 381
    and-int/lit8 v2, v13, 0x1

    .line 382
    .line 383
    const/4 v3, 0x6

    .line 384
    if-eqz v2, :cond_25

    .line 385
    .line 386
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 387
    .line 388
    .line 389
    move-result v2

    .line 390
    if-eqz v2, :cond_23

    .line 391
    .line 392
    goto :goto_19

    .line 393
    :cond_23
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 394
    .line 395
    .line 396
    and-int/lit8 v2, v14, 0x40

    .line 397
    .line 398
    if-eqz v2, :cond_24

    .line 399
    .line 400
    const v2, -0x380001

    .line 401
    .line 402
    .line 403
    and-int v2, p11, v2

    .line 404
    .line 405
    move-object/from16 v17, p6

    .line 406
    .line 407
    move/from16 v18, p7

    .line 408
    .line 409
    move/from16 v5, p8

    .line 410
    .line 411
    move/from16 v6, p9

    .line 412
    .line 413
    move v7, v2

    .line 414
    :goto_18
    move-object v15, v9

    .line 415
    move-object v2, v11

    .line 416
    goto/16 :goto_20

    .line 417
    .line 418
    :cond_24
    move-object/from16 v17, p6

    .line 419
    .line 420
    move/from16 v18, p7

    .line 421
    .line 422
    move/from16 v5, p8

    .line 423
    .line 424
    move/from16 v6, p9

    .line 425
    .line 426
    move/from16 v7, p11

    .line 427
    .line 428
    goto :goto_18

    .line 429
    :cond_25
    :goto_19
    if-eqz v7, :cond_26

    .line 430
    .line 431
    sget-object v2, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 432
    .line 433
    goto :goto_1a

    .line 434
    :cond_26
    move-object v2, v9

    .line 435
    :goto_1a
    const/4 v7, 0x0

    .line 436
    if-eqz v10, :cond_27

    .line 437
    .line 438
    int-to-float v9, v7

    .line 439
    invoke-static {v9}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 440
    .line 441
    .line 442
    move-result v9

    .line 443
    invoke-static {v9}, Landroidx/compose/foundation/layout/PaddingKt;->PaddingValues-0680j_4(F)Landroidx/compose/foundation/layout/PaddingValues;

    .line 444
    .line 445
    .line 446
    move-result-object v9

    .line 447
    goto :goto_1b

    .line 448
    :cond_27
    move-object v9, v11

    .line 449
    :goto_1b
    if-eqz v15, :cond_28

    .line 450
    .line 451
    move v4, v7

    .line 452
    :cond_28
    and-int/lit8 v10, v14, 0x40

    .line 453
    .line 454
    if-eqz v10, :cond_29

    .line 455
    .line 456
    sget-object v10, Landroidx/compose/foundation/gestures/ScrollableDefaults;->INSTANCE:Landroidx/compose/foundation/gestures/ScrollableDefaults;

    .line 457
    .line 458
    invoke-virtual {v10, v8, v3}, Landroidx/compose/foundation/gestures/ScrollableDefaults;->flingBehavior(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/FlingBehavior;

    .line 459
    .line 460
    .line 461
    move-result-object v10

    .line 462
    const v11, -0x380001

    .line 463
    .line 464
    .line 465
    and-int v11, p11, v11

    .line 466
    .line 467
    goto :goto_1c

    .line 468
    :cond_29
    move-object/from16 v10, p6

    .line 469
    .line 470
    move/from16 v11, p11

    .line 471
    .line 472
    :goto_1c
    if-eqz v5, :cond_2a

    .line 473
    .line 474
    const/4 v5, 0x1

    .line 475
    goto :goto_1d

    .line 476
    :cond_2a
    move/from16 v5, p7

    .line 477
    .line 478
    :goto_1d
    if-eqz v18, :cond_2b

    .line 479
    .line 480
    int-to-float v15, v7

    .line 481
    invoke-static {v15}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 482
    .line 483
    .line 484
    move-result v15

    .line 485
    goto :goto_1e

    .line 486
    :cond_2b
    move/from16 v15, p8

    .line 487
    .line 488
    :goto_1e
    if-eqz v19, :cond_2c

    .line 489
    .line 490
    int-to-float v7, v7

    .line 491
    invoke-static {v7}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 492
    .line 493
    .line 494
    move-result v7

    .line 495
    move/from16 v18, v5

    .line 496
    .line 497
    move v6, v7

    .line 498
    :goto_1f
    move-object/from16 v17, v10

    .line 499
    .line 500
    move v7, v11

    .line 501
    move v5, v15

    .line 502
    move-object v15, v2

    .line 503
    move-object v2, v9

    .line 504
    goto :goto_20

    .line 505
    :cond_2c
    move/from16 v6, p9

    .line 506
    .line 507
    move/from16 v18, v5

    .line 508
    .line 509
    goto :goto_1f

    .line 510
    :goto_20
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 511
    .line 512
    .line 513
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 514
    .line 515
    .line 516
    move-result v9

    .line 517
    if-eqz v9, :cond_2d

    .line 518
    .line 519
    const-string v9, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)"

    .line 520
    .line 521
    const v10, 0x112f08d6

    .line 522
    .line 523
    .line 524
    invoke-static {v10, v7, v0, v9}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 525
    .line 526
    .line 527
    :cond_2d
    and-int/lit8 v9, v7, 0xe

    .line 528
    .line 529
    shl-int/lit8 v0, v0, 0x3

    .line 530
    .line 531
    and-int/lit8 v0, v0, 0x70

    .line 532
    .line 533
    or-int/2addr v0, v9

    .line 534
    invoke-static {v1, v12, v8, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderKt;->rememberStaggeredGridItemProviderLambda(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ls9/c;Landroidx/compose/runtime/Composer;I)Ls9/a;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v10

    .line 542
    sget-object v11, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 543
    .line 544
    invoke-virtual {v11}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    move-result-object v11

    .line 548
    if-ne v10, v11, :cond_2e

    .line 549
    .line 550
    sget-object v10, Li9/k;->j:Li9/k;

    .line 551
    .line 552
    invoke-static {v10, v8}, Landroidx/compose/runtime/EffectsKt;->createCompositionCoroutineScope(Li9/j;Landroidx/compose/runtime/Composer;)Lea/c0;

    .line 553
    .line 554
    .line 555
    move-result-object v10

    .line 556
    invoke-static {v10, v8}, La5/a;->e(Lea/c0;Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    .line 557
    .line 558
    .line 559
    move-result-object v10

    .line 560
    :cond_2e
    check-cast v10, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    .line 561
    .line 562
    invoke-virtual {v10}, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;->getCoroutineScope()Lea/c0;

    .line 563
    .line 564
    .line 565
    move-result-object v10

    .line 566
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalGraphicsContext()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 567
    .line 568
    .line 569
    move-result-object v11

    .line 570
    invoke-interface {v8, v11}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v11

    .line 574
    check-cast v11, Landroidx/compose/ui/graphics/GraphicsContext;

    .line 575
    .line 576
    shr-int/lit8 v3, v7, 0x6

    .line 577
    .line 578
    move-object/from16 p3, v0

    .line 579
    .line 580
    and-int/lit16 v0, v3, 0x380

    .line 581
    .line 582
    or-int/2addr v0, v9

    .line 583
    and-int/lit16 v3, v3, 0x1c00

    .line 584
    .line 585
    or-int/2addr v0, v3

    .line 586
    shl-int/lit8 v16, v7, 0x9

    .line 587
    .line 588
    const v19, 0xe000

    .line 589
    .line 590
    .line 591
    and-int v16, v16, v19

    .line 592
    .line 593
    or-int v0, v0, v16

    .line 594
    .line 595
    shr-int/lit8 v16, v7, 0x9

    .line 596
    .line 597
    const/high16 v20, 0x70000

    .line 598
    .line 599
    and-int v21, v16, v20

    .line 600
    .line 601
    or-int v0, v0, v21

    .line 602
    .line 603
    const/high16 v21, 0x380000

    .line 604
    .line 605
    and-int v21, v16, v21

    .line 606
    .line 607
    or-int v0, v0, v21

    .line 608
    .line 609
    shl-int/lit8 v21, v7, 0x12

    .line 610
    .line 611
    const/high16 v22, 0xe000000

    .line 612
    .line 613
    and-int v21, v21, v22

    .line 614
    .line 615
    or-int v0, v0, v21

    .line 616
    .line 617
    move/from16 v22, v3

    .line 618
    .line 619
    move v3, v4

    .line 620
    move/from16 v21, v7

    .line 621
    .line 622
    move v12, v9

    .line 623
    move-object v7, v10

    .line 624
    move-object v9, v11

    .line 625
    const/16 v23, 0x6

    .line 626
    .line 627
    move-object/from16 v4, p1

    .line 628
    .line 629
    move v11, v0

    .line 630
    move-object v0, v1

    .line 631
    move-object v10, v8

    .line 632
    move-object/from16 v8, p2

    .line 633
    .line 634
    move-object/from16 v1, p3

    .line 635
    .line 636
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasurePolicyKt;->rememberStaggeredGridMeasurePolicy-qKj4JfE(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ls9/a;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;FFLea/c0;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/runtime/Composer;I)Ls9/e;

    .line 637
    .line 638
    .line 639
    move-result-object v11

    .line 640
    move-object/from16 v24, v2

    .line 641
    .line 642
    move v4, v3

    .line 643
    move/from16 v25, v5

    .line 644
    .line 645
    move/from16 v26, v6

    .line 646
    .line 647
    move-object v8, v10

    .line 648
    shr-int/lit8 v10, v21, 0xc

    .line 649
    .line 650
    and-int/lit8 v2, v10, 0x70

    .line 651
    .line 652
    or-int/2addr v2, v12

    .line 653
    invoke-static {v0, v4, v8, v2}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSemanticsKt;->rememberLazyStaggeredGridSemanticState(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;

    .line 654
    .line 655
    .line 656
    move-result-object v3

    .line 657
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;->getRemeasurementModifier$foundation_release()Landroidx/compose/ui/layout/RemeasurementModifier;

    .line 658
    .line 659
    .line 660
    move-result-object v2

    .line 661
    invoke-interface {v15, v2}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 662
    .line 663
    .line 664
    move-result-object v2

    .line 665
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;->getAwaitLayoutModifier$foundation_release()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;

    .line 666
    .line 667
    .line 668
    move-result-object v5

    .line 669
    invoke-interface {v2, v5}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 670
    .line 671
    .line 672
    move-result-object v2

    .line 673
    shl-int/lit8 v5, v21, 0x6

    .line 674
    .line 675
    and-int/lit16 v5, v5, 0x1c00

    .line 676
    .line 677
    and-int v6, v16, v19

    .line 678
    .line 679
    or-int/2addr v5, v6

    .line 680
    and-int v6, v21, v20

    .line 681
    .line 682
    or-int/2addr v5, v6

    .line 683
    move-object v6, v2

    .line 684
    move-object v2, v1

    .line 685
    move-object v1, v6

    .line 686
    move v6, v4

    .line 687
    move-object v7, v8

    .line 688
    move-object/from16 v4, p1

    .line 689
    .line 690
    move v8, v5

    .line 691
    move/from16 v5, v18

    .line 692
    .line 693
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsKt;->lazyLayoutSemantics(Landroidx/compose/ui/Modifier;Ls9/a;Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;

    .line 694
    .line 695
    .line 696
    move-result-object v1

    .line 697
    move-object/from16 v16, v2

    .line 698
    .line 699
    move v3, v5

    .line 700
    move v4, v6

    .line 701
    move-object v8, v7

    .line 702
    invoke-static {v0, v8, v12}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridBeyondBoundsModifierKt;->rememberLazyStaggeredGridBeyondBoundsState(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;

    .line 703
    .line 704
    .line 705
    move-result-object v2

    .line 706
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;->getBeyondBoundsInfo$foundation_release()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;

    .line 707
    .line 708
    .line 709
    move-result-object v3

    .line 710
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalLayoutDirection()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 711
    .line 712
    .line 713
    move-result-object v6

    .line 714
    invoke-interface {v8, v6}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 715
    .line 716
    .line 717
    move-result-object v6

    .line 718
    check-cast v6, Landroidx/compose/ui/unit/LayoutDirection;

    .line 719
    .line 720
    sget v7, Landroidx/compose/runtime/collection/MutableVector;->$stable:I

    .line 721
    .line 722
    shl-int/lit8 v7, v7, 0x6

    .line 723
    .line 724
    or-int v7, v7, v22

    .line 725
    .line 726
    shl-int/lit8 v9, v21, 0xc

    .line 727
    .line 728
    and-int v9, v9, v20

    .line 729
    .line 730
    or-int/2addr v7, v9

    .line 731
    shr-int/lit8 v12, v21, 0x3

    .line 732
    .line 733
    const/high16 v9, 0x380000

    .line 734
    .line 735
    and-int/2addr v9, v12

    .line 736
    or-int/2addr v9, v7

    .line 737
    move v7, v5

    .line 738
    move-object v5, v6

    .line 739
    move-object/from16 v6, p1

    .line 740
    .line 741
    invoke-static/range {v1 .. v9}, Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocalKt;->lazyLayoutBeyondBoundsModifier(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;ZLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;

    .line 742
    .line 743
    .line 744
    move-result-object v1

    .line 745
    move v3, v7

    .line 746
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;->getItemAnimator$foundation_release()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;

    .line 747
    .line 748
    .line 749
    move-result-object v2

    .line 750
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;->getModifier()Landroidx/compose/ui/Modifier;

    .line 751
    .line 752
    .line 753
    move-result-object v2

    .line 754
    invoke-interface {v1, v2}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 755
    .line 756
    .line 757
    move-result-object v1

    .line 758
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;->getMutableInteractionSource$foundation_release()Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 759
    .line 760
    .line 761
    move-result-object v6

    .line 762
    shl-int/lit8 v2, v21, 0x3

    .line 763
    .line 764
    and-int/lit16 v2, v2, 0x3f0

    .line 765
    .line 766
    and-int/lit16 v5, v10, 0x1c00

    .line 767
    .line 768
    or-int/2addr v2, v5

    .line 769
    and-int v5, v12, v19

    .line 770
    .line 771
    or-int/2addr v2, v5

    .line 772
    and-int v5, v12, v20

    .line 773
    .line 774
    or-int v9, v2, v5

    .line 775
    .line 776
    const/16 v10, 0x40

    .line 777
    .line 778
    const/4 v7, 0x0

    .line 779
    move-object v2, v1

    .line 780
    move-object v1, v0

    .line 781
    move-object v0, v2

    .line 782
    move-object/from16 v2, p1

    .line 783
    .line 784
    move-object/from16 v5, v17

    .line 785
    .line 786
    invoke-static/range {v0 .. v10}, Landroidx/compose/foundation/ScrollingContainerKt;->scrollingContainer(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;

    .line 787
    .line 788
    .line 789
    move-result-object v0

    .line 790
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;->getPrefetchState$foundation_release()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;

    .line 791
    .line 792
    .line 793
    move-result-object v1

    .line 794
    const/4 v2, 0x0

    .line 795
    const/4 v6, 0x0

    .line 796
    move-object/from16 p4, v0

    .line 797
    .line 798
    move-object/from16 p5, v1

    .line 799
    .line 800
    move/from16 p8, v2

    .line 801
    .line 802
    move/from16 p9, v6

    .line 803
    .line 804
    move-object/from16 p7, v8

    .line 805
    .line 806
    move-object/from16 p6, v11

    .line 807
    .line 808
    move-object/from16 p3, v16

    .line 809
    .line 810
    invoke-static/range {p3 .. p9}, Landroidx/compose/foundation/lazy/layout/LazyLayoutKt;->LazyLayout(Ls9/a;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 811
    .line 812
    .line 813
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 814
    .line 815
    .line 816
    move-result v0

    .line 817
    if-eqz v0, :cond_2f

    .line 818
    .line 819
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 820
    .line 821
    .line 822
    :cond_2f
    move v6, v4

    .line 823
    move-object v7, v5

    .line 824
    move-object v0, v8

    .line 825
    move-object v4, v15

    .line 826
    move-object/from16 v5, v24

    .line 827
    .line 828
    move/from16 v9, v25

    .line 829
    .line 830
    move/from16 v10, v26

    .line 831
    .line 832
    move v8, v3

    .line 833
    :goto_21
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 834
    .line 835
    .line 836
    move-result-object v15

    .line 837
    if-eqz v15, :cond_30

    .line 838
    .line 839
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridKt$LazyStaggeredGrid$1;

    .line 840
    .line 841
    move-object/from16 v1, p0

    .line 842
    .line 843
    move-object/from16 v2, p1

    .line 844
    .line 845
    move-object/from16 v3, p2

    .line 846
    .line 847
    move-object/from16 v11, p10

    .line 848
    .line 849
    move v12, v13

    .line 850
    move/from16 v13, p13

    .line 851
    .line 852
    invoke-direct/range {v0 .. v14}, Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridKt$LazyStaggeredGrid$1;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZFFLs9/c;III)V

    .line 853
    .line 854
    .line 855
    invoke-interface {v15, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 856
    .line 857
    .line 858
    :cond_30
    return-void
.end method
