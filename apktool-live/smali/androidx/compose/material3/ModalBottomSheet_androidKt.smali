.class public final Landroidx/compose/material3/ModalBottomSheet_androidKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/ModalBottomSheet_androidKt$WhenMappings;
    }
.end annotation


# direct methods
.method public static final synthetic ModalBottomSheet-dYc4hso(Ls9/a;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SheetState;FLandroidx/compose/ui/graphics/Shape;JJFJLs9/e;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/ModalBottomSheetProperties;Ls9/f;Landroidx/compose/runtime/Composer;III)V
    .locals 30
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Ld9/e;
    .end annotation

    .line 1
    move/from16 v0, p17

    .line 2
    .line 3
    move/from16 v1, p18

    .line 4
    .line 5
    move/from16 v2, p19

    .line 6
    .line 7
    const v3, 0x385187de

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p16

    .line 11
    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    and-int/lit8 v5, v2, 0x1

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    or-int/lit8 v5, v0, 0x6

    .line 21
    .line 22
    move v8, v5

    .line 23
    move-object/from16 v5, p0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v5, v0, 0x6

    .line 27
    .line 28
    if-nez v5, :cond_2

    .line 29
    .line 30
    move-object/from16 v5, p0

    .line 31
    .line 32
    invoke-interface {v4, v5}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    if-eqz v8, :cond_1

    .line 37
    .line 38
    const/4 v8, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v8, 0x2

    .line 41
    :goto_0
    or-int/2addr v8, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object/from16 v5, p0

    .line 44
    .line 45
    move v8, v0

    .line 46
    :goto_1
    and-int/lit8 v9, v2, 0x2

    .line 47
    .line 48
    if-eqz v9, :cond_4

    .line 49
    .line 50
    or-int/lit8 v8, v8, 0x30

    .line 51
    .line 52
    :cond_3
    move-object/from16 v12, p1

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_4
    and-int/lit8 v12, v0, 0x30

    .line 56
    .line 57
    if-nez v12, :cond_3

    .line 58
    .line 59
    move-object/from16 v12, p1

    .line 60
    .line 61
    invoke-interface {v4, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v13

    .line 65
    if-eqz v13, :cond_5

    .line 66
    .line 67
    const/16 v13, 0x20

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_5
    const/16 v13, 0x10

    .line 71
    .line 72
    :goto_2
    or-int/2addr v8, v13

    .line 73
    :goto_3
    and-int/lit16 v13, v0, 0x180

    .line 74
    .line 75
    if-nez v13, :cond_8

    .line 76
    .line 77
    and-int/lit8 v13, v2, 0x4

    .line 78
    .line 79
    if-nez v13, :cond_6

    .line 80
    .line 81
    move-object/from16 v13, p2

    .line 82
    .line 83
    invoke-interface {v4, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v16

    .line 87
    if-eqz v16, :cond_7

    .line 88
    .line 89
    const/16 v16, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_6
    move-object/from16 v13, p2

    .line 93
    .line 94
    :cond_7
    const/16 v16, 0x80

    .line 95
    .line 96
    :goto_4
    or-int v8, v8, v16

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    move-object/from16 v13, p2

    .line 100
    .line 101
    :goto_5
    and-int/lit8 v16, v2, 0x8

    .line 102
    .line 103
    if-eqz v16, :cond_a

    .line 104
    .line 105
    or-int/lit16 v8, v8, 0xc00

    .line 106
    .line 107
    :cond_9
    move/from16 v6, p3

    .line 108
    .line 109
    goto :goto_7

    .line 110
    :cond_a
    and-int/lit16 v6, v0, 0xc00

    .line 111
    .line 112
    if-nez v6, :cond_9

    .line 113
    .line 114
    move/from16 v6, p3

    .line 115
    .line 116
    invoke-interface {v4, v6}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 117
    .line 118
    .line 119
    move-result v17

    .line 120
    if-eqz v17, :cond_b

    .line 121
    .line 122
    const/16 v17, 0x800

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_b
    const/16 v17, 0x400

    .line 126
    .line 127
    :goto_6
    or-int v8, v8, v17

    .line 128
    .line 129
    :goto_7
    and-int/lit16 v7, v0, 0x6000

    .line 130
    .line 131
    if-nez v7, :cond_e

    .line 132
    .line 133
    and-int/lit8 v7, v2, 0x10

    .line 134
    .line 135
    if-nez v7, :cond_c

    .line 136
    .line 137
    move-object/from16 v7, p4

    .line 138
    .line 139
    invoke-interface {v4, v7}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v18

    .line 143
    if-eqz v18, :cond_d

    .line 144
    .line 145
    const/16 v18, 0x4000

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_c
    move-object/from16 v7, p4

    .line 149
    .line 150
    :cond_d
    const/16 v18, 0x2000

    .line 151
    .line 152
    :goto_8
    or-int v8, v8, v18

    .line 153
    .line 154
    goto :goto_9

    .line 155
    :cond_e
    move-object/from16 v7, p4

    .line 156
    .line 157
    :goto_9
    const/high16 v18, 0x30000

    .line 158
    .line 159
    and-int v18, v0, v18

    .line 160
    .line 161
    if-nez v18, :cond_10

    .line 162
    .line 163
    and-int/lit8 v18, v2, 0x20

    .line 164
    .line 165
    move-wide/from16 v10, p5

    .line 166
    .line 167
    if-nez v18, :cond_f

    .line 168
    .line 169
    invoke-interface {v4, v10, v11}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 170
    .line 171
    .line 172
    move-result v20

    .line 173
    if-eqz v20, :cond_f

    .line 174
    .line 175
    const/high16 v20, 0x20000

    .line 176
    .line 177
    goto :goto_a

    .line 178
    :cond_f
    const/high16 v20, 0x10000

    .line 179
    .line 180
    :goto_a
    or-int v8, v8, v20

    .line 181
    .line 182
    goto :goto_b

    .line 183
    :cond_10
    move-wide/from16 v10, p5

    .line 184
    .line 185
    :goto_b
    const/high16 v20, 0x180000

    .line 186
    .line 187
    and-int v20, v0, v20

    .line 188
    .line 189
    if-nez v20, :cond_12

    .line 190
    .line 191
    and-int/lit8 v20, v2, 0x40

    .line 192
    .line 193
    move-wide/from16 v14, p7

    .line 194
    .line 195
    if-nez v20, :cond_11

    .line 196
    .line 197
    invoke-interface {v4, v14, v15}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 198
    .line 199
    .line 200
    move-result v22

    .line 201
    if-eqz v22, :cond_11

    .line 202
    .line 203
    const/high16 v22, 0x100000

    .line 204
    .line 205
    goto :goto_c

    .line 206
    :cond_11
    const/high16 v22, 0x80000

    .line 207
    .line 208
    :goto_c
    or-int v8, v8, v22

    .line 209
    .line 210
    goto :goto_d

    .line 211
    :cond_12
    move-wide/from16 v14, p7

    .line 212
    .line 213
    :goto_d
    and-int/lit16 v3, v2, 0x80

    .line 214
    .line 215
    const/high16 v23, 0xc00000

    .line 216
    .line 217
    if-eqz v3, :cond_13

    .line 218
    .line 219
    or-int v8, v8, v23

    .line 220
    .line 221
    move/from16 v0, p9

    .line 222
    .line 223
    goto :goto_f

    .line 224
    :cond_13
    and-int v23, v0, v23

    .line 225
    .line 226
    move/from16 v0, p9

    .line 227
    .line 228
    if-nez v23, :cond_15

    .line 229
    .line 230
    invoke-interface {v4, v0}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 231
    .line 232
    .line 233
    move-result v23

    .line 234
    if-eqz v23, :cond_14

    .line 235
    .line 236
    const/high16 v23, 0x800000

    .line 237
    .line 238
    goto :goto_e

    .line 239
    :cond_14
    const/high16 v23, 0x400000

    .line 240
    .line 241
    :goto_e
    or-int v8, v8, v23

    .line 242
    .line 243
    :cond_15
    :goto_f
    const/high16 v23, 0x6000000

    .line 244
    .line 245
    and-int v23, p17, v23

    .line 246
    .line 247
    if-nez v23, :cond_17

    .line 248
    .line 249
    and-int/lit16 v0, v2, 0x100

    .line 250
    .line 251
    move-wide/from16 v5, p10

    .line 252
    .line 253
    if-nez v0, :cond_16

    .line 254
    .line 255
    invoke-interface {v4, v5, v6}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_16

    .line 260
    .line 261
    const/high16 v0, 0x4000000

    .line 262
    .line 263
    goto :goto_10

    .line 264
    :cond_16
    const/high16 v0, 0x2000000

    .line 265
    .line 266
    :goto_10
    or-int/2addr v8, v0

    .line 267
    goto :goto_11

    .line 268
    :cond_17
    move-wide/from16 v5, p10

    .line 269
    .line 270
    :goto_11
    and-int/lit16 v0, v2, 0x200

    .line 271
    .line 272
    const/high16 v23, 0x30000000

    .line 273
    .line 274
    if-eqz v0, :cond_19

    .line 275
    .line 276
    or-int v8, v8, v23

    .line 277
    .line 278
    :cond_18
    move/from16 v23, v0

    .line 279
    .line 280
    move-object/from16 v0, p12

    .line 281
    .line 282
    goto :goto_13

    .line 283
    :cond_19
    and-int v23, p17, v23

    .line 284
    .line 285
    if-nez v23, :cond_18

    .line 286
    .line 287
    move/from16 v23, v0

    .line 288
    .line 289
    move-object/from16 v0, p12

    .line 290
    .line 291
    invoke-interface {v4, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v24

    .line 295
    if-eqz v24, :cond_1a

    .line 296
    .line 297
    const/high16 v24, 0x20000000

    .line 298
    .line 299
    goto :goto_12

    .line 300
    :cond_1a
    const/high16 v24, 0x10000000

    .line 301
    .line 302
    :goto_12
    or-int v8, v8, v24

    .line 303
    .line 304
    :goto_13
    and-int/lit8 v24, v1, 0x6

    .line 305
    .line 306
    if-nez v24, :cond_1d

    .line 307
    .line 308
    and-int/lit16 v0, v2, 0x400

    .line 309
    .line 310
    if-nez v0, :cond_1b

    .line 311
    .line 312
    move-object/from16 v0, p13

    .line 313
    .line 314
    invoke-interface {v4, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v24

    .line 318
    if-eqz v24, :cond_1c

    .line 319
    .line 320
    const/16 v17, 0x4

    .line 321
    .line 322
    goto :goto_14

    .line 323
    :cond_1b
    move-object/from16 v0, p13

    .line 324
    .line 325
    :cond_1c
    const/16 v17, 0x2

    .line 326
    .line 327
    :goto_14
    or-int v17, v1, v17

    .line 328
    .line 329
    goto :goto_15

    .line 330
    :cond_1d
    move-object/from16 v0, p13

    .line 331
    .line 332
    move/from16 v17, v1

    .line 333
    .line 334
    :goto_15
    and-int/lit16 v0, v2, 0x800

    .line 335
    .line 336
    if-eqz v0, :cond_1e

    .line 337
    .line 338
    or-int/lit8 v17, v17, 0x30

    .line 339
    .line 340
    move/from16 v24, v0

    .line 341
    .line 342
    :goto_16
    move/from16 v0, v17

    .line 343
    .line 344
    goto :goto_18

    .line 345
    :cond_1e
    and-int/lit8 v24, v1, 0x30

    .line 346
    .line 347
    if-nez v24, :cond_20

    .line 348
    .line 349
    move/from16 v24, v0

    .line 350
    .line 351
    move-object/from16 v0, p14

    .line 352
    .line 353
    invoke-interface {v4, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v25

    .line 357
    if-eqz v25, :cond_1f

    .line 358
    .line 359
    const/16 v18, 0x20

    .line 360
    .line 361
    goto :goto_17

    .line 362
    :cond_1f
    const/16 v18, 0x10

    .line 363
    .line 364
    :goto_17
    or-int v17, v17, v18

    .line 365
    .line 366
    goto :goto_16

    .line 367
    :cond_20
    move/from16 v24, v0

    .line 368
    .line 369
    move-object/from16 v0, p14

    .line 370
    .line 371
    goto :goto_16

    .line 372
    :goto_18
    move/from16 v17, v3

    .line 373
    .line 374
    and-int/lit16 v3, v2, 0x1000

    .line 375
    .line 376
    if-eqz v3, :cond_22

    .line 377
    .line 378
    or-int/lit16 v0, v0, 0x180

    .line 379
    .line 380
    :cond_21
    move-object/from16 v3, p15

    .line 381
    .line 382
    goto :goto_1a

    .line 383
    :cond_22
    and-int/lit16 v3, v1, 0x180

    .line 384
    .line 385
    if-nez v3, :cond_21

    .line 386
    .line 387
    move-object/from16 v3, p15

    .line 388
    .line 389
    invoke-interface {v4, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v18

    .line 393
    if-eqz v18, :cond_23

    .line 394
    .line 395
    const/16 v20, 0x100

    .line 396
    .line 397
    goto :goto_19

    .line 398
    :cond_23
    const/16 v20, 0x80

    .line 399
    .line 400
    :goto_19
    or-int v0, v0, v20

    .line 401
    .line 402
    :goto_1a
    const v18, 0x12492493

    .line 403
    .line 404
    .line 405
    and-int v1, v8, v18

    .line 406
    .line 407
    const v3, 0x12492492

    .line 408
    .line 409
    .line 410
    if-ne v1, v3, :cond_25

    .line 411
    .line 412
    and-int/lit16 v1, v0, 0x93

    .line 413
    .line 414
    const/16 v3, 0x92

    .line 415
    .line 416
    if-ne v1, v3, :cond_25

    .line 417
    .line 418
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 419
    .line 420
    .line 421
    move-result v1

    .line 422
    if-nez v1, :cond_24

    .line 423
    .line 424
    goto :goto_1b

    .line 425
    :cond_24
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 426
    .line 427
    .line 428
    move-object/from16 v20, v4

    .line 429
    .line 430
    move-object v2, v12

    .line 431
    move-object v3, v13

    .line 432
    move-wide v8, v14

    .line 433
    move/from16 v4, p3

    .line 434
    .line 435
    move-object/from16 v13, p12

    .line 436
    .line 437
    move-object/from16 v14, p13

    .line 438
    .line 439
    move-object/from16 v15, p14

    .line 440
    .line 441
    move-wide/from16 v27, v10

    .line 442
    .line 443
    move/from16 v10, p9

    .line 444
    .line 445
    move-wide v11, v5

    .line 446
    move-object v5, v7

    .line 447
    move-wide/from16 v6, v27

    .line 448
    .line 449
    goto/16 :goto_25

    .line 450
    .line 451
    :cond_25
    :goto_1b
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 452
    .line 453
    .line 454
    and-int/lit8 v1, p17, 0x1

    .line 455
    .line 456
    const v3, -0x380001

    .line 457
    .line 458
    .line 459
    const v18, -0x70001

    .line 460
    .line 461
    .line 462
    const v19, -0xe001

    .line 463
    .line 464
    .line 465
    if-eqz v1, :cond_2d

    .line 466
    .line 467
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 468
    .line 469
    .line 470
    move-result v1

    .line 471
    if-eqz v1, :cond_26

    .line 472
    .line 473
    goto :goto_1c

    .line 474
    :cond_26
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 475
    .line 476
    .line 477
    and-int/lit8 v1, v2, 0x4

    .line 478
    .line 479
    if-eqz v1, :cond_27

    .line 480
    .line 481
    and-int/lit16 v8, v8, -0x381

    .line 482
    .line 483
    :cond_27
    and-int/lit8 v1, v2, 0x10

    .line 484
    .line 485
    if-eqz v1, :cond_28

    .line 486
    .line 487
    and-int v8, v8, v19

    .line 488
    .line 489
    :cond_28
    and-int/lit8 v1, v2, 0x20

    .line 490
    .line 491
    if-eqz v1, :cond_29

    .line 492
    .line 493
    and-int v8, v8, v18

    .line 494
    .line 495
    :cond_29
    and-int/lit8 v1, v2, 0x40

    .line 496
    .line 497
    if-eqz v1, :cond_2a

    .line 498
    .line 499
    and-int/2addr v8, v3

    .line 500
    :cond_2a
    and-int/lit16 v1, v2, 0x100

    .line 501
    .line 502
    if-eqz v1, :cond_2b

    .line 503
    .line 504
    const v1, -0xe000001

    .line 505
    .line 506
    .line 507
    and-int/2addr v8, v1

    .line 508
    :cond_2b
    and-int/lit16 v1, v2, 0x400

    .line 509
    .line 510
    if-eqz v1, :cond_2c

    .line 511
    .line 512
    and-int/lit8 v0, v0, -0xf

    .line 513
    .line 514
    :cond_2c
    move-object/from16 v16, p12

    .line 515
    .line 516
    move-object/from16 v18, p14

    .line 517
    .line 518
    move v1, v0

    .line 519
    move v3, v8

    .line 520
    move-wide v9, v10

    .line 521
    move-object/from16 v0, p13

    .line 522
    .line 523
    move-object v8, v7

    .line 524
    move/from16 v7, p3

    .line 525
    .line 526
    move-object/from16 v27, v13

    .line 527
    .line 528
    move/from16 v13, p9

    .line 529
    .line 530
    move-wide/from16 v28, v5

    .line 531
    .line 532
    move-object v5, v12

    .line 533
    move-object/from16 v6, v27

    .line 534
    .line 535
    move-wide v11, v14

    .line 536
    move-wide/from16 v14, v28

    .line 537
    .line 538
    goto/16 :goto_23

    .line 539
    .line 540
    :cond_2d
    :goto_1c
    if-eqz v9, :cond_2e

    .line 541
    .line 542
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 543
    .line 544
    move-object v12, v1

    .line 545
    :cond_2e
    and-int/lit8 v1, v2, 0x4

    .line 546
    .line 547
    const/4 v9, 0x0

    .line 548
    if-eqz v1, :cond_2f

    .line 549
    .line 550
    const/4 v1, 0x0

    .line 551
    const/4 v13, 0x3

    .line 552
    invoke-static {v9, v1, v4, v9, v13}, Landroidx/compose/material3/ModalBottomSheetKt;->rememberModalBottomSheetState(ZLs9/c;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SheetState;

    .line 553
    .line 554
    .line 555
    move-result-object v1

    .line 556
    and-int/lit16 v8, v8, -0x381

    .line 557
    .line 558
    move-object v13, v1

    .line 559
    :cond_2f
    if-eqz v16, :cond_30

    .line 560
    .line 561
    sget-object v1, Landroidx/compose/material3/BottomSheetDefaults;->INSTANCE:Landroidx/compose/material3/BottomSheetDefaults;

    .line 562
    .line 563
    invoke-virtual {v1}, Landroidx/compose/material3/BottomSheetDefaults;->getSheetMaxWidth-D9Ej5fM()F

    .line 564
    .line 565
    .line 566
    move-result v1

    .line 567
    goto :goto_1d

    .line 568
    :cond_30
    move/from16 v1, p3

    .line 569
    .line 570
    :goto_1d
    and-int/lit8 v16, v2, 0x10

    .line 571
    .line 572
    move/from16 p16, v3

    .line 573
    .line 574
    const/4 v3, 0x6

    .line 575
    if-eqz v16, :cond_31

    .line 576
    .line 577
    sget-object v7, Landroidx/compose/material3/BottomSheetDefaults;->INSTANCE:Landroidx/compose/material3/BottomSheetDefaults;

    .line 578
    .line 579
    invoke-virtual {v7, v4, v3}, Landroidx/compose/material3/BottomSheetDefaults;->getExpandedShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 580
    .line 581
    .line 582
    move-result-object v7

    .line 583
    and-int v8, v8, v19

    .line 584
    .line 585
    :cond_31
    and-int/lit8 v16, v2, 0x20

    .line 586
    .line 587
    if-eqz v16, :cond_32

    .line 588
    .line 589
    sget-object v10, Landroidx/compose/material3/BottomSheetDefaults;->INSTANCE:Landroidx/compose/material3/BottomSheetDefaults;

    .line 590
    .line 591
    invoke-virtual {v10, v4, v3}, Landroidx/compose/material3/BottomSheetDefaults;->getContainerColor(Landroidx/compose/runtime/Composer;I)J

    .line 592
    .line 593
    .line 594
    move-result-wide v10

    .line 595
    and-int v8, v8, v18

    .line 596
    .line 597
    :cond_32
    and-int/lit8 v16, v2, 0x40

    .line 598
    .line 599
    if-eqz v16, :cond_33

    .line 600
    .line 601
    shr-int/lit8 v14, v8, 0xf

    .line 602
    .line 603
    and-int/lit8 v14, v14, 0xe

    .line 604
    .line 605
    invoke-static {v10, v11, v4, v14}, Landroidx/compose/material3/ColorSchemeKt;->contentColorFor-ek8zF_U(JLandroidx/compose/runtime/Composer;I)J

    .line 606
    .line 607
    .line 608
    move-result-wide v14

    .line 609
    and-int v8, v8, p16

    .line 610
    .line 611
    :cond_33
    if-eqz v17, :cond_34

    .line 612
    .line 613
    int-to-float v9, v9

    .line 614
    invoke-static {v9}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 615
    .line 616
    .line 617
    move-result v9

    .line 618
    goto :goto_1e

    .line 619
    :cond_34
    move/from16 v9, p9

    .line 620
    .line 621
    :goto_1e
    and-int/lit16 v3, v2, 0x100

    .line 622
    .line 623
    if-eqz v3, :cond_35

    .line 624
    .line 625
    sget-object v3, Landroidx/compose/material3/BottomSheetDefaults;->INSTANCE:Landroidx/compose/material3/BottomSheetDefaults;

    .line 626
    .line 627
    const/4 v5, 0x6

    .line 628
    invoke-virtual {v3, v4, v5}, Landroidx/compose/material3/BottomSheetDefaults;->getScrimColor(Landroidx/compose/runtime/Composer;I)J

    .line 629
    .line 630
    .line 631
    move-result-wide v16

    .line 632
    const v3, -0xe000001

    .line 633
    .line 634
    .line 635
    and-int/2addr v3, v8

    .line 636
    move v8, v3

    .line 637
    goto :goto_1f

    .line 638
    :cond_35
    move-wide/from16 v16, v5

    .line 639
    .line 640
    :goto_1f
    if-eqz v23, :cond_36

    .line 641
    .line 642
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$ModalBottomSheet_androidKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$ModalBottomSheet_androidKt;

    .line 643
    .line 644
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$ModalBottomSheet_androidKt;->getLambda-1$material3_release()Ls9/e;

    .line 645
    .line 646
    .line 647
    move-result-object v3

    .line 648
    goto :goto_20

    .line 649
    :cond_36
    move-object/from16 v3, p12

    .line 650
    .line 651
    :goto_20
    and-int/lit16 v5, v2, 0x400

    .line 652
    .line 653
    if-eqz v5, :cond_37

    .line 654
    .line 655
    sget-object v5, Landroidx/compose/material3/BottomSheetDefaults;->INSTANCE:Landroidx/compose/material3/BottomSheetDefaults;

    .line 656
    .line 657
    const/4 v6, 0x6

    .line 658
    invoke-virtual {v5, v4, v6}, Landroidx/compose/material3/BottomSheetDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 659
    .line 660
    .line 661
    move-result-object v5

    .line 662
    and-int/lit8 v0, v0, -0xf

    .line 663
    .line 664
    goto :goto_21

    .line 665
    :cond_37
    move-object/from16 v5, p13

    .line 666
    .line 667
    :goto_21
    if-eqz v24, :cond_38

    .line 668
    .line 669
    sget-object v6, Landroidx/compose/material3/ModalBottomSheetDefaults;->INSTANCE:Landroidx/compose/material3/ModalBottomSheetDefaults;

    .line 670
    .line 671
    invoke-virtual {v6}, Landroidx/compose/material3/ModalBottomSheetDefaults;->getProperties()Landroidx/compose/material3/ModalBottomSheetProperties;

    .line 672
    .line 673
    .line 674
    move-result-object v6

    .line 675
    move-object/from16 v18, v6

    .line 676
    .line 677
    :goto_22
    move-object v6, v13

    .line 678
    move v13, v9

    .line 679
    move-wide v9, v10

    .line 680
    move/from16 v27, v1

    .line 681
    .line 682
    move v1, v0

    .line 683
    move-object v0, v5

    .line 684
    move-object v5, v12

    .line 685
    move-wide v11, v14

    .line 686
    move-wide/from16 v14, v16

    .line 687
    .line 688
    move-object/from16 v16, v3

    .line 689
    .line 690
    move v3, v8

    .line 691
    move-object v8, v7

    .line 692
    move/from16 v7, v27

    .line 693
    .line 694
    goto :goto_23

    .line 695
    :cond_38
    move-object/from16 v18, p14

    .line 696
    .line 697
    goto :goto_22

    .line 698
    :goto_23
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 699
    .line 700
    .line 701
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 702
    .line 703
    .line 704
    move-result v17

    .line 705
    if-eqz v17, :cond_39

    .line 706
    .line 707
    const-string v2, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)"

    .line 708
    .line 709
    move-object/from16 v20, v4

    .line 710
    .line 711
    const v4, 0x385187de

    .line 712
    .line 713
    .line 714
    invoke-static {v4, v3, v1, v2}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 715
    .line 716
    .line 717
    goto :goto_24

    .line 718
    :cond_39
    move-object/from16 v20, v4

    .line 719
    .line 720
    :goto_24
    new-instance v2, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheet$1;

    .line 721
    .line 722
    invoke-direct {v2, v0}, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheet$1;-><init>(Landroidx/compose/foundation/layout/WindowInsets;)V

    .line 723
    .line 724
    .line 725
    const v4, 0x7ffffffe

    .line 726
    .line 727
    .line 728
    and-int v21, v3, v4

    .line 729
    .line 730
    and-int/lit16 v1, v1, 0x3f0

    .line 731
    .line 732
    const/16 v23, 0x0

    .line 733
    .line 734
    move-object/from16 v4, p0

    .line 735
    .line 736
    move-object/from16 v19, p15

    .line 737
    .line 738
    move/from16 v22, v1

    .line 739
    .line 740
    move-object/from16 v17, v2

    .line 741
    .line 742
    invoke-static/range {v4 .. v23}, Landroidx/compose/material3/ModalBottomSheetKt;->ModalBottomSheet-dYc4hso(Ls9/a;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SheetState;FLandroidx/compose/ui/graphics/Shape;JJFJLs9/e;Ls9/e;Landroidx/compose/material3/ModalBottomSheetProperties;Ls9/f;Landroidx/compose/runtime/Composer;III)V

    .line 743
    .line 744
    .line 745
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 746
    .line 747
    .line 748
    move-result v1

    .line 749
    if-eqz v1, :cond_3a

    .line 750
    .line 751
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 752
    .line 753
    .line 754
    :cond_3a
    move-object v2, v5

    .line 755
    move-object v3, v6

    .line 756
    move v4, v7

    .line 757
    move-object v5, v8

    .line 758
    move-wide v6, v9

    .line 759
    move-wide v8, v11

    .line 760
    move v10, v13

    .line 761
    move-wide v11, v14

    .line 762
    move-object/from16 v13, v16

    .line 763
    .line 764
    move-object/from16 v15, v18

    .line 765
    .line 766
    move-object v14, v0

    .line 767
    :goto_25
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 768
    .line 769
    .line 770
    move-result-object v0

    .line 771
    if-eqz v0, :cond_3b

    .line 772
    .line 773
    move-object v1, v0

    .line 774
    new-instance v0, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheet$2;

    .line 775
    .line 776
    move-object/from16 v16, p15

    .line 777
    .line 778
    move/from16 v17, p17

    .line 779
    .line 780
    move/from16 v18, p18

    .line 781
    .line 782
    move/from16 v19, p19

    .line 783
    .line 784
    move-object/from16 v26, v1

    .line 785
    .line 786
    move-object/from16 v1, p0

    .line 787
    .line 788
    invoke-direct/range {v0 .. v19}, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheet$2;-><init>(Ls9/a;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SheetState;FLandroidx/compose/ui/graphics/Shape;JJFJLs9/e;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/ModalBottomSheetProperties;Ls9/f;III)V

    .line 789
    .line 790
    .line 791
    move-object/from16 v1, v26

    .line 792
    .line 793
    invoke-interface {v1, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 794
    .line 795
    .line 796
    :cond_3b
    return-void
.end method

.method public static final ModalBottomSheetDialog(Ls9/a;Landroidx/compose/material3/ModalBottomSheetProperties;Landroidx/compose/animation/core/Animatable;Ls9/e;Landroidx/compose/runtime/Composer;I)V
    .locals 23
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            "Landroidx/compose/material3/ModalBottomSheetProperties;",
            "Landroidx/compose/animation/core/Animatable<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/AnimationVector1D;",
            ">;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v10, p3

    .line 8
    .line 9
    move/from16 v11, p5

    .line 10
    .line 11
    const v0, 0x4acd0b82    # 6718913.0f

    .line 12
    .line 13
    .line 14
    move-object/from16 v4, p4

    .line 15
    .line 16
    invoke-interface {v4, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    and-int/lit8 v5, v11, 0x6

    .line 21
    .line 22
    if-nez v5, :cond_1

    .line 23
    .line 24
    invoke-interface {v4, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_0

    .line 29
    .line 30
    const/4 v5, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v5, 0x2

    .line 33
    :goto_0
    or-int/2addr v5, v11

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v5, v11

    .line 36
    :goto_1
    and-int/lit8 v7, v11, 0x30

    .line 37
    .line 38
    if-nez v7, :cond_3

    .line 39
    .line 40
    invoke-interface {v4, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-eqz v7, :cond_2

    .line 45
    .line 46
    const/16 v7, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v7, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v5, v7

    .line 52
    :cond_3
    and-int/lit16 v7, v11, 0x180

    .line 53
    .line 54
    if-nez v7, :cond_6

    .line 55
    .line 56
    and-int/lit16 v7, v11, 0x200

    .line 57
    .line 58
    if-nez v7, :cond_4

    .line 59
    .line 60
    invoke-interface {v4, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    invoke-interface {v4, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    :goto_3
    if-eqz v7, :cond_5

    .line 70
    .line 71
    const/16 v7, 0x100

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    const/16 v7, 0x80

    .line 75
    .line 76
    :goto_4
    or-int/2addr v5, v7

    .line 77
    :cond_6
    and-int/lit16 v7, v11, 0xc00

    .line 78
    .line 79
    if-nez v7, :cond_8

    .line 80
    .line 81
    invoke-interface {v4, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_7

    .line 86
    .line 87
    const/16 v7, 0x800

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    const/16 v7, 0x400

    .line 91
    .line 92
    :goto_5
    or-int/2addr v5, v7

    .line 93
    :cond_8
    and-int/lit16 v7, v5, 0x493

    .line 94
    .line 95
    const/16 v9, 0x492

    .line 96
    .line 97
    if-ne v7, v9, :cond_a

    .line 98
    .line 99
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-nez v7, :cond_9

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_9
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 107
    .line 108
    .line 109
    move-object v13, v4

    .line 110
    goto/16 :goto_b

    .line 111
    .line 112
    :cond_a
    :goto_6
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    if-eqz v7, :cond_b

    .line 117
    .line 118
    const/4 v7, -0x1

    .line 119
    const-string v9, "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:272)"

    .line 120
    .line 121
    invoke-static {v0, v5, v7, v9}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_b
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalView()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-interface {v4, v0}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Landroid/view/View;

    .line 133
    .line 134
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalDensity()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    invoke-interface {v4, v7}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    check-cast v7, Landroidx/compose/ui/unit/Density;

    .line 143
    .line 144
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalLayoutDirection()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    invoke-interface {v4, v9}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    check-cast v9, Landroidx/compose/ui/unit/LayoutDirection;

    .line 153
    .line 154
    const/4 v12, 0x0

    .line 155
    invoke-static {v4, v12}, Landroidx/compose/runtime/ComposablesKt;->rememberCompositionContext(Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/CompositionContext;

    .line 156
    .line 157
    .line 158
    move-result-object v13

    .line 159
    shr-int/lit8 v14, v5, 0x9

    .line 160
    .line 161
    and-int/lit8 v14, v14, 0xe

    .line 162
    .line 163
    invoke-static {v10, v4, v14}, Landroidx/compose/runtime/SnapshotStateKt;->rememberUpdatedState(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 164
    .line 165
    .line 166
    move-result-object v14

    .line 167
    move v15, v12

    .line 168
    new-array v12, v15, [Ljava/lang/Object;

    .line 169
    .line 170
    move/from16 v16, v15

    .line 171
    .line 172
    sget-object v15, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialogId$1;->INSTANCE:Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialogId$1;

    .line 173
    .line 174
    const/16 v17, 0xc00

    .line 175
    .line 176
    const/16 v18, 0x6

    .line 177
    .line 178
    move-object/from16 v19, v13

    .line 179
    .line 180
    const/4 v13, 0x0

    .line 181
    move-object/from16 v20, v14

    .line 182
    .line 183
    const/4 v14, 0x0

    .line 184
    move/from16 v21, v16

    .line 185
    .line 186
    move-object/from16 v16, v4

    .line 187
    .line 188
    move/from16 v4, v21

    .line 189
    .line 190
    move-object/from16 v21, v19

    .line 191
    .line 192
    move-object/from16 v22, v20

    .line 193
    .line 194
    invoke-static/range {v12 .. v18}, Landroidx/compose/runtime/saveable/RememberSaveableKt;->rememberSaveable([Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Ljava/lang/String;Ls9/a;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v12

    .line 198
    move-object/from16 v13, v16

    .line 199
    .line 200
    check-cast v12, Ljava/util/UUID;

    .line 201
    .line 202
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v14

    .line 206
    sget-object v15, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 207
    .line 208
    invoke-virtual {v15}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    if-ne v14, v6, :cond_c

    .line 213
    .line 214
    sget-object v6, Li9/k;->j:Li9/k;

    .line 215
    .line 216
    invoke-static {v6, v13}, Landroidx/compose/runtime/EffectsKt;->createCompositionCoroutineScope(Li9/j;Landroidx/compose/runtime/Composer;)Lea/c0;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    invoke-static {v6, v13}, La5/a;->e(Lea/c0;Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    .line 221
    .line 222
    .line 223
    move-result-object v14

    .line 224
    :cond_c
    check-cast v14, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;

    .line 225
    .line 226
    invoke-virtual {v14}, Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;->getCoroutineScope()Lea/c0;

    .line 227
    .line 228
    .line 229
    move-result-object v6

    .line 230
    move-object v14, v9

    .line 231
    invoke-static {v13, v4}, Landroidx/compose/foundation/DarkThemeKt;->isSystemInDarkTheme(Landroidx/compose/runtime/Composer;I)Z

    .line 232
    .line 233
    .line 234
    move-result v9

    .line 235
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v16

    .line 239
    invoke-interface {v13, v7}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v17

    .line 243
    or-int v16, v16, v17

    .line 244
    .line 245
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    const/4 v10, 0x1

    .line 250
    if-nez v16, :cond_d

    .line 251
    .line 252
    invoke-virtual {v15}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v8

    .line 256
    if-ne v4, v8, :cond_e

    .line 257
    .line 258
    :cond_d
    move-object v3, v0

    .line 259
    goto :goto_7

    .line 260
    :cond_e
    move-object v0, v4

    .line 261
    move v12, v5

    .line 262
    move-object v4, v14

    .line 263
    const/4 v14, 0x0

    .line 264
    goto :goto_8

    .line 265
    :goto_7
    new-instance v0, Landroidx/compose/material3/ModalBottomSheetDialogWrapper;

    .line 266
    .line 267
    move-object v8, v6

    .line 268
    move-object v6, v12

    .line 269
    move-object v4, v14

    .line 270
    const/4 v14, 0x0

    .line 271
    move v12, v5

    .line 272
    move-object v5, v7

    .line 273
    move-object/from16 v7, p2

    .line 274
    .line 275
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/ModalBottomSheetDialogWrapper;-><init>(Ls9/a;Landroidx/compose/material3/ModalBottomSheetProperties;Landroid/view/View;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Ljava/util/UUID;Landroidx/compose/animation/core/Animatable;Lea/c0;Z)V

    .line 276
    .line 277
    .line 278
    new-instance v3, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1;

    .line 279
    .line 280
    move-object/from16 v5, v22

    .line 281
    .line 282
    invoke-direct {v3, v5}, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1;-><init>(Landroidx/compose/runtime/State;)V

    .line 283
    .line 284
    .line 285
    const v5, -0x5d0a5e91

    .line 286
    .line 287
    .line 288
    invoke-static {v5, v10, v3}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->composableLambdaInstance(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    move-object/from16 v5, v21

    .line 293
    .line 294
    invoke-virtual {v0, v5, v3}, Landroidx/compose/material3/ModalBottomSheetDialogWrapper;->setContent(Landroidx/compose/runtime/CompositionContext;Ls9/e;)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    :goto_8
    check-cast v0, Landroidx/compose/material3/ModalBottomSheetDialogWrapper;

    .line 301
    .line 302
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    if-nez v3, :cond_f

    .line 311
    .line 312
    invoke-virtual {v15}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    if-ne v5, v3, :cond_10

    .line 317
    .line 318
    :cond_f
    new-instance v5, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$1$1;

    .line 319
    .line 320
    invoke-direct {v5, v0}, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$1$1;-><init>(Landroidx/compose/material3/ModalBottomSheetDialogWrapper;)V

    .line 321
    .line 322
    .line 323
    invoke-interface {v13, v5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    :cond_10
    check-cast v5, Ls9/c;

    .line 327
    .line 328
    invoke-static {v0, v5, v13, v14}, Landroidx/compose/runtime/EffectsKt;->DisposableEffect(Ljava/lang/Object;Ls9/c;Landroidx/compose/runtime/Composer;I)V

    .line 329
    .line 330
    .line 331
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    and-int/lit8 v5, v12, 0xe

    .line 336
    .line 337
    const/4 v6, 0x4

    .line 338
    if-ne v5, v6, :cond_11

    .line 339
    .line 340
    move v5, v10

    .line 341
    goto :goto_9

    .line 342
    :cond_11
    move v5, v14

    .line 343
    :goto_9
    or-int/2addr v3, v5

    .line 344
    and-int/lit8 v5, v12, 0x70

    .line 345
    .line 346
    const/16 v6, 0x20

    .line 347
    .line 348
    if-ne v5, v6, :cond_12

    .line 349
    .line 350
    move v12, v10

    .line 351
    goto :goto_a

    .line 352
    :cond_12
    move v12, v14

    .line 353
    :goto_a
    or-int/2addr v3, v12

    .line 354
    invoke-interface {v13, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v5

    .line 358
    or-int/2addr v3, v5

    .line 359
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v5

    .line 363
    if-nez v3, :cond_13

    .line 364
    .line 365
    invoke-virtual {v15}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    if-ne v5, v3, :cond_14

    .line 370
    .line 371
    :cond_13
    new-instance v5, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$2$1;

    .line 372
    .line 373
    invoke-direct {v5, v0, v1, v2, v4}, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$2$1;-><init>(Landroidx/compose/material3/ModalBottomSheetDialogWrapper;Ls9/a;Landroidx/compose/material3/ModalBottomSheetProperties;Landroidx/compose/ui/unit/LayoutDirection;)V

    .line 374
    .line 375
    .line 376
    invoke-interface {v13, v5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    :cond_14
    check-cast v5, Ls9/a;

    .line 380
    .line 381
    invoke-static {v5, v13, v14}, Landroidx/compose/runtime/EffectsKt;->SideEffect(Ls9/a;Landroidx/compose/runtime/Composer;I)V

    .line 382
    .line 383
    .line 384
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 385
    .line 386
    .line 387
    move-result v0

    .line 388
    if-eqz v0, :cond_15

    .line 389
    .line 390
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 391
    .line 392
    .line 393
    :cond_15
    :goto_b
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 394
    .line 395
    .line 396
    move-result-object v6

    .line 397
    if-eqz v6, :cond_16

    .line 398
    .line 399
    new-instance v0, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$3;

    .line 400
    .line 401
    move-object/from16 v3, p2

    .line 402
    .line 403
    move-object/from16 v4, p3

    .line 404
    .line 405
    move v5, v11

    .line 406
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/ModalBottomSheet_androidKt$ModalBottomSheetDialog$3;-><init>(Ls9/a;Landroidx/compose/material3/ModalBottomSheetProperties;Landroidx/compose/animation/core/Animatable;Ls9/e;I)V

    .line 407
    .line 408
    .line 409
    invoke-interface {v6, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 410
    .line 411
    .line 412
    :cond_16
    return-void
.end method

.method private static final ModalBottomSheetDialog$lambda$0(Landroidx/compose/runtime/State;)Ls9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/State<",
            "+",
            "Ls9/e;",
            ">;)",
            "Ls9/e;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ls9/e;

    .line 6
    .line 7
    return-object p0
.end method

.method public static final synthetic access$ModalBottomSheetDialog$lambda$0(Landroidx/compose/runtime/State;)Ls9/e;
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ModalBottomSheet_androidKt;->ModalBottomSheetDialog$lambda$0(Landroidx/compose/runtime/State;)Ls9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$shouldApplySecureFlag(Landroidx/compose/ui/window/SecureFlagPolicy;Z)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ModalBottomSheet_androidKt;->shouldApplySecureFlag(Landroidx/compose/ui/window/SecureFlagPolicy;Z)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final isFlagSecureEnabled(Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    instance-of v0, p0, Landroid/view/WindowManager$LayoutParams;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p0, Landroid/view/WindowManager$LayoutParams;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    const/4 v0, 0x0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    iget p0, p0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 21
    .line 22
    and-int/lit16 p0, p0, 0x2000

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    return v0
.end method

.method private static final shouldApplySecureFlag(Landroidx/compose/ui/window/SecureFlagPolicy;Z)Z
    .locals 2

    .line 1
    sget-object v0, Landroidx/compose/material3/ModalBottomSheet_androidKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq p0, v1, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p0, v0, :cond_0

    .line 17
    .line 18
    return p1

    .line 19
    :cond_0
    new-instance p0, Ld9/o;

    .line 20
    .line 21
    invoke-direct {p0}, Ld9/o;-><init>()V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    return v0

    .line 26
    :cond_2
    const/4 p0, 0x0

    .line 27
    return p0
.end method
