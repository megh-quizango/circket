.class public final Landroidx/compose/foundation/lazy/grid/LazyGridKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final LazyGrid(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Ls9/c;Landroidx/compose/runtime/Composer;III)V
    .locals 24
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableTarget;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/Modifier;",
            "Landroidx/compose/foundation/lazy/grid/LazyGridState;",
            "Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "ZZ",
            "Landroidx/compose/foundation/gestures/FlingBehavior;",
            "Z",
            "Landroidx/compose/foundation/layout/Arrangement$Vertical;",
            "Landroidx/compose/foundation/layout/Arrangement$Horizontal;",
            "Ls9/c;",
            "Landroidx/compose/runtime/Composer;",
            "III)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move/from16 v5, p5

    .line 6
    .line 7
    move-object/from16 v12, p10

    .line 8
    .line 9
    move/from16 v13, p12

    .line 10
    .line 11
    move/from16 v14, p14

    .line 12
    .line 13
    const v0, -0x26b96c2e

    .line 14
    .line 15
    .line 16
    move-object/from16 v3, p11

    .line 17
    .line 18
    invoke-interface {v3, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 19
    .line 20
    .line 21
    move-result-object v8

    .line 22
    and-int/lit8 v3, v14, 0x1

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    or-int/lit8 v7, v13, 0x6

    .line 27
    .line 28
    move v9, v7

    .line 29
    move-object/from16 v7, p0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    and-int/lit8 v7, v13, 0x6

    .line 33
    .line 34
    if-nez v7, :cond_2

    .line 35
    .line 36
    move-object/from16 v7, p0

    .line 37
    .line 38
    invoke-interface {v8, v7}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    if-eqz v9, :cond_1

    .line 43
    .line 44
    const/4 v9, 0x4

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v9, 0x2

    .line 47
    :goto_0
    or-int/2addr v9, v13

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move-object/from16 v7, p0

    .line 50
    .line 51
    move v9, v13

    .line 52
    :goto_1
    and-int/lit8 v10, v14, 0x2

    .line 53
    .line 54
    if-eqz v10, :cond_3

    .line 55
    .line 56
    or-int/lit8 v9, v9, 0x30

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_3
    and-int/lit8 v10, v13, 0x30

    .line 60
    .line 61
    if-nez v10, :cond_5

    .line 62
    .line 63
    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    if-eqz v10, :cond_4

    .line 68
    .line 69
    const/16 v10, 0x20

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_4
    const/16 v10, 0x10

    .line 73
    .line 74
    :goto_2
    or-int/2addr v9, v10

    .line 75
    :cond_5
    :goto_3
    and-int/lit8 v10, v14, 0x4

    .line 76
    .line 77
    if-eqz v10, :cond_6

    .line 78
    .line 79
    or-int/lit16 v9, v9, 0x180

    .line 80
    .line 81
    goto :goto_6

    .line 82
    :cond_6
    and-int/lit16 v10, v13, 0x180

    .line 83
    .line 84
    if-nez v10, :cond_9

    .line 85
    .line 86
    and-int/lit16 v10, v13, 0x200

    .line 87
    .line 88
    if-nez v10, :cond_7

    .line 89
    .line 90
    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    goto :goto_4

    .line 95
    :cond_7
    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    :goto_4
    if-eqz v10, :cond_8

    .line 100
    .line 101
    const/16 v10, 0x100

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_8
    const/16 v10, 0x80

    .line 105
    .line 106
    :goto_5
    or-int/2addr v9, v10

    .line 107
    :cond_9
    :goto_6
    and-int/lit8 v10, v14, 0x8

    .line 108
    .line 109
    if-eqz v10, :cond_b

    .line 110
    .line 111
    or-int/lit16 v9, v9, 0xc00

    .line 112
    .line 113
    :cond_a
    move-object/from16 v11, p3

    .line 114
    .line 115
    goto :goto_8

    .line 116
    :cond_b
    and-int/lit16 v11, v13, 0xc00

    .line 117
    .line 118
    if-nez v11, :cond_a

    .line 119
    .line 120
    move-object/from16 v11, p3

    .line 121
    .line 122
    invoke-interface {v8, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v15

    .line 126
    if-eqz v15, :cond_c

    .line 127
    .line 128
    const/16 v15, 0x800

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_c
    const/16 v15, 0x400

    .line 132
    .line 133
    :goto_7
    or-int/2addr v9, v15

    .line 134
    :goto_8
    and-int/lit8 v15, v14, 0x10

    .line 135
    .line 136
    if-eqz v15, :cond_e

    .line 137
    .line 138
    or-int/lit16 v9, v9, 0x6000

    .line 139
    .line 140
    :cond_d
    move/from16 v4, p4

    .line 141
    .line 142
    goto :goto_a

    .line 143
    :cond_e
    and-int/lit16 v4, v13, 0x6000

    .line 144
    .line 145
    if-nez v4, :cond_d

    .line 146
    .line 147
    move/from16 v4, p4

    .line 148
    .line 149
    invoke-interface {v8, v4}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 150
    .line 151
    .line 152
    move-result v16

    .line 153
    if-eqz v16, :cond_f

    .line 154
    .line 155
    const/16 v16, 0x4000

    .line 156
    .line 157
    goto :goto_9

    .line 158
    :cond_f
    const/16 v16, 0x2000

    .line 159
    .line 160
    :goto_9
    or-int v9, v9, v16

    .line 161
    .line 162
    :goto_a
    and-int/lit8 v16, v14, 0x20

    .line 163
    .line 164
    const/high16 v17, 0x30000

    .line 165
    .line 166
    if-eqz v16, :cond_10

    .line 167
    .line 168
    or-int v9, v9, v17

    .line 169
    .line 170
    goto :goto_c

    .line 171
    :cond_10
    and-int v16, v13, v17

    .line 172
    .line 173
    if-nez v16, :cond_12

    .line 174
    .line 175
    invoke-interface {v8, v5}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 176
    .line 177
    .line 178
    move-result v16

    .line 179
    if-eqz v16, :cond_11

    .line 180
    .line 181
    const/high16 v16, 0x20000

    .line 182
    .line 183
    goto :goto_b

    .line 184
    :cond_11
    const/high16 v16, 0x10000

    .line 185
    .line 186
    :goto_b
    or-int v9, v9, v16

    .line 187
    .line 188
    :cond_12
    :goto_c
    const/high16 v16, 0x180000

    .line 189
    .line 190
    and-int v16, v13, v16

    .line 191
    .line 192
    if-nez v16, :cond_14

    .line 193
    .line 194
    and-int/lit8 v16, v14, 0x40

    .line 195
    .line 196
    move-object/from16 v0, p6

    .line 197
    .line 198
    if-nez v16, :cond_13

    .line 199
    .line 200
    invoke-interface {v8, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v17

    .line 204
    if-eqz v17, :cond_13

    .line 205
    .line 206
    const/high16 v17, 0x100000

    .line 207
    .line 208
    goto :goto_d

    .line 209
    :cond_13
    const/high16 v17, 0x80000

    .line 210
    .line 211
    :goto_d
    or-int v9, v9, v17

    .line 212
    .line 213
    goto :goto_e

    .line 214
    :cond_14
    move-object/from16 v0, p6

    .line 215
    .line 216
    :goto_e
    and-int/lit16 v6, v14, 0x80

    .line 217
    .line 218
    const/high16 v18, 0xc00000

    .line 219
    .line 220
    if-eqz v6, :cond_16

    .line 221
    .line 222
    or-int v9, v9, v18

    .line 223
    .line 224
    :cond_15
    move/from16 v6, p7

    .line 225
    .line 226
    goto :goto_10

    .line 227
    :cond_16
    and-int v6, v13, v18

    .line 228
    .line 229
    if-nez v6, :cond_15

    .line 230
    .line 231
    move/from16 v6, p7

    .line 232
    .line 233
    invoke-interface {v8, v6}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 234
    .line 235
    .line 236
    move-result v18

    .line 237
    if-eqz v18, :cond_17

    .line 238
    .line 239
    const/high16 v18, 0x800000

    .line 240
    .line 241
    goto :goto_f

    .line 242
    :cond_17
    const/high16 v18, 0x400000

    .line 243
    .line 244
    :goto_f
    or-int v9, v9, v18

    .line 245
    .line 246
    :goto_10
    and-int/lit16 v0, v14, 0x100

    .line 247
    .line 248
    const/high16 v18, 0x6000000

    .line 249
    .line 250
    if-eqz v0, :cond_19

    .line 251
    .line 252
    or-int v9, v9, v18

    .line 253
    .line 254
    :cond_18
    move-object/from16 v0, p8

    .line 255
    .line 256
    goto :goto_12

    .line 257
    :cond_19
    and-int v0, v13, v18

    .line 258
    .line 259
    if-nez v0, :cond_18

    .line 260
    .line 261
    move-object/from16 v0, p8

    .line 262
    .line 263
    invoke-interface {v8, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v18

    .line 267
    if-eqz v18, :cond_1a

    .line 268
    .line 269
    const/high16 v18, 0x4000000

    .line 270
    .line 271
    goto :goto_11

    .line 272
    :cond_1a
    const/high16 v18, 0x2000000

    .line 273
    .line 274
    :goto_11
    or-int v9, v9, v18

    .line 275
    .line 276
    :goto_12
    and-int/lit16 v0, v14, 0x200

    .line 277
    .line 278
    const/high16 v18, 0x30000000

    .line 279
    .line 280
    if-eqz v0, :cond_1c

    .line 281
    .line 282
    or-int v9, v9, v18

    .line 283
    .line 284
    :cond_1b
    move-object/from16 v0, p9

    .line 285
    .line 286
    goto :goto_14

    .line 287
    :cond_1c
    and-int v0, v13, v18

    .line 288
    .line 289
    if-nez v0, :cond_1b

    .line 290
    .line 291
    move-object/from16 v0, p9

    .line 292
    .line 293
    invoke-interface {v8, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v18

    .line 297
    if-eqz v18, :cond_1d

    .line 298
    .line 299
    const/high16 v18, 0x20000000

    .line 300
    .line 301
    goto :goto_13

    .line 302
    :cond_1d
    const/high16 v18, 0x10000000

    .line 303
    .line 304
    :goto_13
    or-int v9, v9, v18

    .line 305
    .line 306
    :goto_14
    and-int/lit16 v0, v14, 0x400

    .line 307
    .line 308
    if-eqz v0, :cond_1e

    .line 309
    .line 310
    or-int/lit8 v0, p13, 0x6

    .line 311
    .line 312
    goto :goto_16

    .line 313
    :cond_1e
    and-int/lit8 v0, p13, 0x6

    .line 314
    .line 315
    if-nez v0, :cond_20

    .line 316
    .line 317
    invoke-interface {v8, v12}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v0

    .line 321
    if-eqz v0, :cond_1f

    .line 322
    .line 323
    const/4 v0, 0x4

    .line 324
    goto :goto_15

    .line 325
    :cond_1f
    const/4 v0, 0x2

    .line 326
    :goto_15
    or-int v0, p13, v0

    .line 327
    .line 328
    goto :goto_16

    .line 329
    :cond_20
    move/from16 v0, p13

    .line 330
    .line 331
    :goto_16
    const v18, 0x12492493

    .line 332
    .line 333
    .line 334
    and-int v2, v9, v18

    .line 335
    .line 336
    move/from16 p11, v3

    .line 337
    .line 338
    const v3, 0x12492492

    .line 339
    .line 340
    .line 341
    if-ne v2, v3, :cond_22

    .line 342
    .line 343
    and-int/lit8 v2, v0, 0x3

    .line 344
    .line 345
    const/4 v3, 0x2

    .line 346
    if-ne v2, v3, :cond_22

    .line 347
    .line 348
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    if-nez v2, :cond_21

    .line 353
    .line 354
    goto :goto_17

    .line 355
    :cond_21
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 356
    .line 357
    .line 358
    move v5, v4

    .line 359
    move-object v1, v7

    .line 360
    move-object v4, v11

    .line 361
    move-object/from16 v7, p6

    .line 362
    .line 363
    goto/16 :goto_1d

    .line 364
    .line 365
    :cond_22
    :goto_17
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 366
    .line 367
    .line 368
    and-int/lit8 v2, v13, 0x1

    .line 369
    .line 370
    const/4 v3, 0x6

    .line 371
    if-eqz v2, :cond_25

    .line 372
    .line 373
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    if-eqz v2, :cond_23

    .line 378
    .line 379
    goto :goto_18

    .line 380
    :cond_23
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 381
    .line 382
    .line 383
    and-int/lit8 v2, v14, 0x40

    .line 384
    .line 385
    if-eqz v2, :cond_24

    .line 386
    .line 387
    const v2, -0x380001

    .line 388
    .line 389
    .line 390
    and-int/2addr v9, v2

    .line 391
    :cond_24
    move-object/from16 v17, p6

    .line 392
    .line 393
    move-object v15, v7

    .line 394
    move v2, v9

    .line 395
    move v7, v3

    .line 396
    move-object v3, v11

    .line 397
    goto :goto_1b

    .line 398
    :cond_25
    :goto_18
    if-eqz p11, :cond_26

    .line 399
    .line 400
    sget-object v2, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 401
    .line 402
    goto :goto_19

    .line 403
    :cond_26
    move-object v2, v7

    .line 404
    :goto_19
    if-eqz v10, :cond_27

    .line 405
    .line 406
    const/4 v7, 0x0

    .line 407
    int-to-float v7, v7

    .line 408
    invoke-static {v7}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 409
    .line 410
    .line 411
    move-result v7

    .line 412
    invoke-static {v7}, Landroidx/compose/foundation/layout/PaddingKt;->PaddingValues-0680j_4(F)Landroidx/compose/foundation/layout/PaddingValues;

    .line 413
    .line 414
    .line 415
    move-result-object v7

    .line 416
    goto :goto_1a

    .line 417
    :cond_27
    move-object v7, v11

    .line 418
    :goto_1a
    if-eqz v15, :cond_28

    .line 419
    .line 420
    const/4 v4, 0x0

    .line 421
    :cond_28
    and-int/lit8 v10, v14, 0x40

    .line 422
    .line 423
    if-eqz v10, :cond_29

    .line 424
    .line 425
    sget-object v10, Landroidx/compose/foundation/gestures/ScrollableDefaults;->INSTANCE:Landroidx/compose/foundation/gestures/ScrollableDefaults;

    .line 426
    .line 427
    invoke-virtual {v10, v8, v3}, Landroidx/compose/foundation/gestures/ScrollableDefaults;->flingBehavior(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/FlingBehavior;

    .line 428
    .line 429
    .line 430
    move-result-object v10

    .line 431
    const v11, -0x380001

    .line 432
    .line 433
    .line 434
    and-int/2addr v9, v11

    .line 435
    move-object v15, v7

    .line 436
    move v7, v3

    .line 437
    move-object v3, v15

    .line 438
    move-object v15, v2

    .line 439
    move v2, v9

    .line 440
    move-object/from16 v17, v10

    .line 441
    .line 442
    goto :goto_1b

    .line 443
    :cond_29
    move-object v15, v7

    .line 444
    move v7, v3

    .line 445
    move-object v3, v15

    .line 446
    move-object/from16 v17, p6

    .line 447
    .line 448
    move-object v15, v2

    .line 449
    move v2, v9

    .line 450
    :goto_1b
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 451
    .line 452
    .line 453
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 454
    .line 455
    .line 456
    move-result v9

    .line 457
    if-eqz v9, :cond_2a

    .line 458
    .line 459
    const-string v9, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)"

    .line 460
    .line 461
    const v10, -0x26b96c2e

    .line 462
    .line 463
    .line 464
    invoke-static {v10, v2, v0, v9}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 465
    .line 466
    .line 467
    :cond_2a
    shr-int/lit8 v9, v2, 0x3

    .line 468
    .line 469
    and-int/lit8 v10, v9, 0xe

    .line 470
    .line 471
    shl-int/lit8 v0, v0, 0x3

    .line 472
    .line 473
    and-int/lit8 v0, v0, 0x70

    .line 474
    .line 475
    or-int/2addr v0, v10

    .line 476
    invoke-static {v1, v12, v8, v0}, Landroidx/compose/foundation/lazy/grid/LazyGridItemProviderKt;->rememberLazyGridItemProviderLambda(Landroidx/compose/foundation/lazy/grid/LazyGridState;Ls9/c;Landroidx/compose/runtime/Composer;I)Ls9/a;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    shr-int/lit8 v16, v2, 0x9

    .line 481
    .line 482
    and-int/lit8 v11, v16, 0x70

    .line 483
    .line 484
    or-int/2addr v11, v10

    .line 485
    invoke-static {v1, v4, v8, v11}, Landroidx/compose/foundation/lazy/grid/LazySemanticsKt;->rememberLazyGridSemanticState(Landroidx/compose/foundation/lazy/grid/LazyGridState;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;

    .line 486
    .line 487
    .line 488
    move-result-object v18

    .line 489
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v11

    .line 493
    sget-object v19, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 494
    .line 495
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v7

    .line 499
    if-ne v11, v7, :cond_2b

    .line 500
    .line 501
    sget-object v7, Li9/k;->j:Li9/k;

    .line 502
    .line 503
    invoke-static {v7, v8}, Landroidx/compose/runtime/EffectsKt;->createCompositionCoroutineScope(Li9/j;Landroidx/compose/runtime/Composer;)Lea/c0;

    .line 504
    .line 505
    .line 506
    move-result-object v7

    .line 507
    invoke-static {v7, v8}, La5/a;->e(Lea/c0;Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    .line 508
    .line 509
    .line 510
    move-result-object v11

    .line 511
    :cond_2b
    check-cast v11, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    .line 512
    .line 513
    invoke-virtual {v11}, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;->getCoroutineScope()Lea/c0;

    .line 514
    .line 515
    .line 516
    move-result-object v7

    .line 517
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalGraphicsContext()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 518
    .line 519
    .line 520
    move-result-object v11

    .line 521
    invoke-interface {v8, v11}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object v11

    .line 525
    check-cast v11, Landroidx/compose/ui/graphics/GraphicsContext;

    .line 526
    .line 527
    and-int/lit8 v19, v2, 0x70

    .line 528
    .line 529
    const v20, 0xe000

    .line 530
    .line 531
    .line 532
    and-int v20, v2, v20

    .line 533
    .line 534
    const v21, 0x7fff0

    .line 535
    .line 536
    .line 537
    and-int v21, v2, v21

    .line 538
    .line 539
    const/high16 v22, 0x380000

    .line 540
    .line 541
    and-int v22, v16, v22

    .line 542
    .line 543
    or-int v21, v21, v22

    .line 544
    .line 545
    const/high16 v22, 0x1c00000

    .line 546
    .line 547
    and-int v22, v9, v22

    .line 548
    .line 549
    or-int v21, v21, v22

    .line 550
    .line 551
    move-object/from16 v6, p9

    .line 552
    .line 553
    move v12, v9

    .line 554
    move v13, v10

    .line 555
    move-object v9, v11

    .line 556
    move/from16 v11, v21

    .line 557
    .line 558
    const/16 v22, 0x6

    .line 559
    .line 560
    move/from16 v21, v2

    .line 561
    .line 562
    move-object v10, v8

    .line 563
    move-object/from16 v2, p2

    .line 564
    .line 565
    move-object v8, v7

    .line 566
    move-object/from16 v7, p8

    .line 567
    .line 568
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/lazy/grid/LazyGridKt;->rememberLazyGridMeasurePolicy(Ls9/a;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lea/c0;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/runtime/Composer;I)Ls9/e;

    .line 569
    .line 570
    .line 571
    move-result-object v11

    .line 572
    move-object v8, v1

    .line 573
    move-object v1, v0

    .line 574
    move-object v0, v8

    .line 575
    move-object/from16 v23, v3

    .line 576
    .line 577
    move-object v8, v10

    .line 578
    if-eqz p5, :cond_2c

    .line 579
    .line 580
    sget-object v2, Landroidx/compose/foundation/gestures/Orientation;->Vertical:Landroidx/compose/foundation/gestures/Orientation;

    .line 581
    .line 582
    goto :goto_1c

    .line 583
    :cond_2c
    sget-object v2, Landroidx/compose/foundation/gestures/Orientation;->Horizontal:Landroidx/compose/foundation/gestures/Orientation;

    .line 584
    .line 585
    :goto_1c
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/LazyGridState;->getRemeasurementModifier$foundation_release()Landroidx/compose/ui/layout/RemeasurementModifier;

    .line 586
    .line 587
    .line 588
    move-result-object v3

    .line 589
    invoke-interface {v15, v3}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 590
    .line 591
    .line 592
    move-result-object v3

    .line 593
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/LazyGridState;->getAwaitLayoutModifier$foundation_release()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;

    .line 594
    .line 595
    .line 596
    move-result-object v5

    .line 597
    invoke-interface {v3, v5}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    const v5, 0xe000

    .line 602
    .line 603
    .line 604
    and-int v5, v16, v5

    .line 605
    .line 606
    shl-int/lit8 v6, v21, 0x3

    .line 607
    .line 608
    const/high16 v7, 0x70000

    .line 609
    .line 610
    and-int/2addr v6, v7

    .line 611
    or-int/2addr v5, v6

    .line 612
    move v6, v4

    .line 613
    move-object v7, v8

    .line 614
    move-object v4, v2

    .line 615
    move v8, v5

    .line 616
    move/from16 v5, p7

    .line 617
    .line 618
    move-object v2, v1

    .line 619
    move-object v1, v3

    .line 620
    move-object/from16 v3, v18

    .line 621
    .line 622
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsKt;->lazyLayoutSemantics(Landroidx/compose/ui/Modifier;Ls9/a;Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;

    .line 623
    .line 624
    .line 625
    move-result-object v1

    .line 626
    move-object/from16 v16, v2

    .line 627
    .line 628
    move-object v2, v4

    .line 629
    move v4, v6

    .line 630
    move-object v8, v7

    .line 631
    invoke-static {v0, v8, v13}, Landroidx/compose/foundation/lazy/grid/LazyGridBeyondBoundsModifierKt;->rememberLazyGridBeyondBoundsState(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;

    .line 632
    .line 633
    .line 634
    move-result-object v3

    .line 635
    move-object v6, v2

    .line 636
    move-object v2, v3

    .line 637
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/LazyGridState;->getBeyondBoundsInfo$foundation_release()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;

    .line 638
    .line 639
    .line 640
    move-result-object v3

    .line 641
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalLayoutDirection()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 642
    .line 643
    .line 644
    move-result-object v5

    .line 645
    invoke-interface {v8, v5}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v5

    .line 649
    check-cast v5, Landroidx/compose/ui/unit/LayoutDirection;

    .line 650
    .line 651
    sget v7, Landroidx/compose/runtime/collection/MutableVector;->$stable:I

    .line 652
    .line 653
    shl-int/lit8 v7, v7, 0x6

    .line 654
    .line 655
    and-int/lit16 v9, v12, 0x1c00

    .line 656
    .line 657
    or-int/2addr v7, v9

    .line 658
    const/high16 v9, 0x380000

    .line 659
    .line 660
    and-int/2addr v9, v12

    .line 661
    or-int/2addr v9, v7

    .line 662
    move/from16 v7, p7

    .line 663
    .line 664
    invoke-static/range {v1 .. v9}, Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocalKt;->lazyLayoutBeyondBoundsModifier(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;ZLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;

    .line 665
    .line 666
    .line 667
    move-result-object v1

    .line 668
    move-object v2, v6

    .line 669
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/LazyGridState;->getItemAnimator$foundation_release()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;

    .line 670
    .line 671
    .line 672
    move-result-object v3

    .line 673
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;->getModifier()Landroidx/compose/ui/Modifier;

    .line 674
    .line 675
    .line 676
    move-result-object v3

    .line 677
    invoke-interface {v1, v3}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/LazyGridState;->getInternalInteractionSource$foundation_release()Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 682
    .line 683
    .line 684
    move-result-object v6

    .line 685
    shr-int/lit8 v3, v21, 0xc

    .line 686
    .line 687
    and-int/lit16 v3, v3, 0x1c00

    .line 688
    .line 689
    or-int v3, v19, v3

    .line 690
    .line 691
    or-int v3, v3, v20

    .line 692
    .line 693
    const/high16 v5, 0x70000

    .line 694
    .line 695
    and-int/2addr v5, v12

    .line 696
    or-int v9, v3, v5

    .line 697
    .line 698
    const/16 v10, 0x40

    .line 699
    .line 700
    const/4 v7, 0x0

    .line 701
    move-object v3, v1

    .line 702
    move-object v1, v0

    .line 703
    move-object v0, v3

    .line 704
    move/from16 v3, p7

    .line 705
    .line 706
    move-object/from16 v5, v17

    .line 707
    .line 708
    invoke-static/range {v0 .. v10}, Landroidx/compose/foundation/ScrollingContainerKt;->scrollingContainer(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;

    .line 709
    .line 710
    .line 711
    move-result-object v2

    .line 712
    move v0, v4

    .line 713
    move-object v10, v5

    .line 714
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/lazy/grid/LazyGridState;->getPrefetchState$foundation_release()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;

    .line 715
    .line 716
    .line 717
    move-result-object v3

    .line 718
    const/4 v6, 0x0

    .line 719
    const/4 v7, 0x0

    .line 720
    move-object v5, v8

    .line 721
    move-object v4, v11

    .line 722
    move-object/from16 v1, v16

    .line 723
    .line 724
    invoke-static/range {v1 .. v7}, Landroidx/compose/foundation/lazy/layout/LazyLayoutKt;->LazyLayout(Ls9/a;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 725
    .line 726
    .line 727
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 728
    .line 729
    .line 730
    move-result v1

    .line 731
    if-eqz v1, :cond_2d

    .line 732
    .line 733
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 734
    .line 735
    .line 736
    :cond_2d
    move v5, v0

    .line 737
    move-object v7, v10

    .line 738
    move-object v1, v15

    .line 739
    move-object/from16 v4, v23

    .line 740
    .line 741
    :goto_1d
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 742
    .line 743
    .line 744
    move-result-object v15

    .line 745
    if-eqz v15, :cond_2e

    .line 746
    .line 747
    new-instance v0, Landroidx/compose/foundation/lazy/grid/LazyGridKt$LazyGrid$1;

    .line 748
    .line 749
    move-object/from16 v2, p1

    .line 750
    .line 751
    move-object/from16 v3, p2

    .line 752
    .line 753
    move/from16 v6, p5

    .line 754
    .line 755
    move/from16 v8, p7

    .line 756
    .line 757
    move-object/from16 v9, p8

    .line 758
    .line 759
    move-object/from16 v10, p9

    .line 760
    .line 761
    move-object/from16 v11, p10

    .line 762
    .line 763
    move/from16 v12, p12

    .line 764
    .line 765
    move/from16 v13, p13

    .line 766
    .line 767
    invoke-direct/range {v0 .. v14}, Landroidx/compose/foundation/lazy/grid/LazyGridKt$LazyGrid$1;-><init>(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Ls9/c;III)V

    .line 768
    .line 769
    .line 770
    invoke-interface {v15, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 771
    .line 772
    .line 773
    :cond_2e
    return-void
.end method

.method private static final rememberLazyGridMeasurePolicy(Ls9/a;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lea/c0;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/runtime/Composer;I)Ls9/e;
    .locals 17
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            "Landroidx/compose/foundation/lazy/grid/LazyGridState;",
            "Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "ZZ",
            "Landroidx/compose/foundation/layout/Arrangement$Horizontal;",
            "Landroidx/compose/foundation/layout/Arrangement$Vertical;",
            "Lea/c0;",
            "Landroidx/compose/ui/graphics/GraphicsContext;",
            "Landroidx/compose/runtime/Composer;",
            "I)",
            "Ls9/e;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p10

    .line 2
    .line 3
    move/from16 v1, p11

    .line 4
    .line 5
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const-string v3, "androidx.compose.foundation.lazy.grid.rememberLazyGridMeasurePolicy (LazyGrid.kt:161)"

    .line 13
    .line 14
    const v4, -0x5e7a3ec5

    .line 15
    .line 16
    .line 17
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    and-int/lit8 v2, v1, 0x70

    .line 21
    .line 22
    xor-int/lit8 v2, v2, 0x30

    .line 23
    .line 24
    const/16 v3, 0x20

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x1

    .line 28
    move-object/from16 v7, p1

    .line 29
    .line 30
    if-le v2, v3, :cond_1

    .line 31
    .line 32
    invoke-interface {v0, v7}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_2

    .line 37
    .line 38
    :cond_1
    and-int/lit8 v2, v1, 0x30

    .line 39
    .line 40
    if-ne v2, v3, :cond_3

    .line 41
    .line 42
    :cond_2
    move v2, v5

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    move v2, v4

    .line 45
    :goto_0
    and-int/lit16 v3, v1, 0x380

    .line 46
    .line 47
    xor-int/lit16 v3, v3, 0x180

    .line 48
    .line 49
    const/16 v6, 0x100

    .line 50
    .line 51
    move-object/from16 v12, p2

    .line 52
    .line 53
    if-le v3, v6, :cond_4

    .line 54
    .line 55
    invoke-interface {v0, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-nez v3, :cond_5

    .line 60
    .line 61
    :cond_4
    and-int/lit16 v3, v1, 0x180

    .line 62
    .line 63
    if-ne v3, v6, :cond_6

    .line 64
    .line 65
    :cond_5
    move v3, v5

    .line 66
    goto :goto_1

    .line 67
    :cond_6
    move v3, v4

    .line 68
    :goto_1
    or-int/2addr v2, v3

    .line 69
    and-int/lit16 v3, v1, 0x1c00

    .line 70
    .line 71
    xor-int/lit16 v3, v3, 0xc00

    .line 72
    .line 73
    const/16 v6, 0x800

    .line 74
    .line 75
    move-object/from16 v9, p3

    .line 76
    .line 77
    if-le v3, v6, :cond_7

    .line 78
    .line 79
    invoke-interface {v0, v9}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_8

    .line 84
    .line 85
    :cond_7
    and-int/lit16 v3, v1, 0xc00

    .line 86
    .line 87
    if-ne v3, v6, :cond_9

    .line 88
    .line 89
    :cond_8
    move v3, v5

    .line 90
    goto :goto_2

    .line 91
    :cond_9
    move v3, v4

    .line 92
    :goto_2
    or-int/2addr v2, v3

    .line 93
    const v3, 0xe000

    .line 94
    .line 95
    .line 96
    and-int/2addr v3, v1

    .line 97
    xor-int/lit16 v3, v3, 0x6000

    .line 98
    .line 99
    const/16 v6, 0x4000

    .line 100
    .line 101
    move/from16 v10, p4

    .line 102
    .line 103
    if-le v3, v6, :cond_a

    .line 104
    .line 105
    invoke-interface {v0, v10}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-nez v3, :cond_b

    .line 110
    .line 111
    :cond_a
    and-int/lit16 v3, v1, 0x6000

    .line 112
    .line 113
    if-ne v3, v6, :cond_c

    .line 114
    .line 115
    :cond_b
    move v3, v5

    .line 116
    goto :goto_3

    .line 117
    :cond_c
    move v3, v4

    .line 118
    :goto_3
    or-int/2addr v2, v3

    .line 119
    const/high16 v3, 0x70000

    .line 120
    .line 121
    and-int/2addr v3, v1

    .line 122
    const/high16 v6, 0x30000

    .line 123
    .line 124
    xor-int/2addr v3, v6

    .line 125
    const/high16 v8, 0x20000

    .line 126
    .line 127
    if-le v3, v8, :cond_d

    .line 128
    .line 129
    move/from16 v3, p5

    .line 130
    .line 131
    invoke-interface {v0, v3}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    if-nez v11, :cond_e

    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_d
    move/from16 v3, p5

    .line 139
    .line 140
    :goto_4
    and-int/2addr v6, v1

    .line 141
    if-ne v6, v8, :cond_f

    .line 142
    .line 143
    :cond_e
    move v6, v5

    .line 144
    goto :goto_5

    .line 145
    :cond_f
    move v6, v4

    .line 146
    :goto_5
    or-int/2addr v2, v6

    .line 147
    const/high16 v6, 0x380000

    .line 148
    .line 149
    and-int/2addr v6, v1

    .line 150
    const/high16 v8, 0x180000

    .line 151
    .line 152
    xor-int/2addr v6, v8

    .line 153
    const/high16 v11, 0x100000

    .line 154
    .line 155
    move-object/from16 v14, p6

    .line 156
    .line 157
    if-le v6, v11, :cond_10

    .line 158
    .line 159
    invoke-interface {v0, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    if-nez v6, :cond_11

    .line 164
    .line 165
    :cond_10
    and-int v6, v1, v8

    .line 166
    .line 167
    if-ne v6, v11, :cond_12

    .line 168
    .line 169
    :cond_11
    move v6, v5

    .line 170
    goto :goto_6

    .line 171
    :cond_12
    move v6, v4

    .line 172
    :goto_6
    or-int/2addr v2, v6

    .line 173
    const/high16 v6, 0x1c00000

    .line 174
    .line 175
    and-int/2addr v6, v1

    .line 176
    const/high16 v8, 0xc00000

    .line 177
    .line 178
    xor-int/2addr v6, v8

    .line 179
    const/high16 v11, 0x800000

    .line 180
    .line 181
    move-object/from16 v13, p7

    .line 182
    .line 183
    if-le v6, v11, :cond_13

    .line 184
    .line 185
    invoke-interface {v0, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v6

    .line 189
    if-nez v6, :cond_14

    .line 190
    .line 191
    :cond_13
    and-int/2addr v1, v8

    .line 192
    if-ne v1, v11, :cond_15

    .line 193
    .line 194
    :cond_14
    move v4, v5

    .line 195
    :cond_15
    or-int v1, v2, v4

    .line 196
    .line 197
    move-object/from16 v2, p9

    .line 198
    .line 199
    invoke-interface {v0, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    or-int/2addr v1, v4

    .line 204
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    if-nez v1, :cond_16

    .line 209
    .line 210
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 211
    .line 212
    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    if-ne v4, v1, :cond_17

    .line 217
    .line 218
    :cond_16
    new-instance v6, Landroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1;

    .line 219
    .line 220
    move-object/from16 v11, p0

    .line 221
    .line 222
    move-object/from16 v15, p8

    .line 223
    .line 224
    move-object/from16 v16, v2

    .line 225
    .line 226
    move v8, v3

    .line 227
    invoke-direct/range {v6 .. v16}, Landroidx/compose/foundation/lazy/grid/LazyGridKt$rememberLazyGridMeasurePolicy$1$1;-><init>(Landroidx/compose/foundation/lazy/grid/LazyGridState;ZLandroidx/compose/foundation/layout/PaddingValues;ZLs9/a;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lea/c0;Landroidx/compose/ui/graphics/GraphicsContext;)V

    .line 228
    .line 229
    .line 230
    invoke-interface {v0, v6}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    move-object v4, v6

    .line 234
    :cond_17
    check-cast v4, Ls9/e;

    .line 235
    .line 236
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    if-eqz v0, :cond_18

    .line 241
    .line 242
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 243
    .line 244
    .line 245
    :cond_18
    return-object v4
.end method
