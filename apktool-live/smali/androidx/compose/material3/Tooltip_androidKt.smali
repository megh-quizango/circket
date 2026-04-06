.class public final Landroidx/compose/material3/Tooltip_androidKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final PlainTooltip-7QI4Sbk(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;JJFFLs9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 28
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/TooltipScope;",
            "Landroidx/compose/ui/Modifier;",
            "J",
            "Landroidx/compose/ui/graphics/Shape;",
            "JJFF",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v12, p11

    .line 4
    .line 5
    move/from16 v13, p13

    .line 6
    .line 7
    move/from16 v14, p14

    .line 8
    .line 9
    const v0, 0x53de2e14

    .line 10
    .line 11
    .line 12
    move-object/from16 v2, p12

    .line 13
    .line 14
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/high16 v3, -0x80000000

    .line 19
    .line 20
    and-int/2addr v3, v14

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    or-int/lit8 v3, v13, 0x6

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    and-int/lit8 v3, v13, 0x6

    .line 27
    .line 28
    if-nez v3, :cond_3

    .line 29
    .line 30
    and-int/lit8 v3, v13, 0x8

    .line 31
    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    :goto_0
    if-eqz v3, :cond_2

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const/4 v3, 0x2

    .line 48
    :goto_1
    or-int/2addr v3, v13

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    move v3, v13

    .line 51
    :goto_2
    and-int/lit8 v4, v14, 0x1

    .line 52
    .line 53
    if-eqz v4, :cond_5

    .line 54
    .line 55
    or-int/lit8 v3, v3, 0x30

    .line 56
    .line 57
    :cond_4
    move-object/from16 v5, p1

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_5
    and-int/lit8 v5, v13, 0x30

    .line 61
    .line 62
    if-nez v5, :cond_4

    .line 63
    .line 64
    move-object/from16 v5, p1

    .line 65
    .line 66
    invoke-interface {v2, v5}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-eqz v6, :cond_6

    .line 71
    .line 72
    const/16 v6, 0x20

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_6
    const/16 v6, 0x10

    .line 76
    .line 77
    :goto_3
    or-int/2addr v3, v6

    .line 78
    :goto_4
    and-int/lit16 v6, v13, 0x180

    .line 79
    .line 80
    if-nez v6, :cond_8

    .line 81
    .line 82
    and-int/lit8 v6, v14, 0x2

    .line 83
    .line 84
    move-wide/from16 v8, p2

    .line 85
    .line 86
    if-nez v6, :cond_7

    .line 87
    .line 88
    invoke-interface {v2, v8, v9}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_7

    .line 93
    .line 94
    const/16 v6, 0x100

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_7
    const/16 v6, 0x80

    .line 98
    .line 99
    :goto_5
    or-int/2addr v3, v6

    .line 100
    goto :goto_6

    .line 101
    :cond_8
    move-wide/from16 v8, p2

    .line 102
    .line 103
    :goto_6
    and-int/lit16 v6, v13, 0xc00

    .line 104
    .line 105
    if-nez v6, :cond_b

    .line 106
    .line 107
    and-int/lit8 v6, v14, 0x4

    .line 108
    .line 109
    if-nez v6, :cond_9

    .line 110
    .line 111
    move-object/from16 v6, p4

    .line 112
    .line 113
    invoke-interface {v2, v6}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v10

    .line 117
    if-eqz v10, :cond_a

    .line 118
    .line 119
    const/16 v10, 0x800

    .line 120
    .line 121
    goto :goto_7

    .line 122
    :cond_9
    move-object/from16 v6, p4

    .line 123
    .line 124
    :cond_a
    const/16 v10, 0x400

    .line 125
    .line 126
    :goto_7
    or-int/2addr v3, v10

    .line 127
    goto :goto_8

    .line 128
    :cond_b
    move-object/from16 v6, p4

    .line 129
    .line 130
    :goto_8
    and-int/lit16 v10, v13, 0x6000

    .line 131
    .line 132
    if-nez v10, :cond_e

    .line 133
    .line 134
    and-int/lit8 v10, v14, 0x8

    .line 135
    .line 136
    if-nez v10, :cond_c

    .line 137
    .line 138
    move-wide/from16 v10, p5

    .line 139
    .line 140
    invoke-interface {v2, v10, v11}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 141
    .line 142
    .line 143
    move-result v15

    .line 144
    if-eqz v15, :cond_d

    .line 145
    .line 146
    const/16 v15, 0x4000

    .line 147
    .line 148
    goto :goto_9

    .line 149
    :cond_c
    move-wide/from16 v10, p5

    .line 150
    .line 151
    :cond_d
    const/16 v15, 0x2000

    .line 152
    .line 153
    :goto_9
    or-int/2addr v3, v15

    .line 154
    goto :goto_a

    .line 155
    :cond_e
    move-wide/from16 v10, p5

    .line 156
    .line 157
    :goto_a
    const/high16 v15, 0x30000

    .line 158
    .line 159
    and-int v16, v13, v15

    .line 160
    .line 161
    move/from16 p12, v15

    .line 162
    .line 163
    if-nez v16, :cond_10

    .line 164
    .line 165
    and-int/lit8 v16, v14, 0x10

    .line 166
    .line 167
    move-wide/from16 v7, p7

    .line 168
    .line 169
    if-nez v16, :cond_f

    .line 170
    .line 171
    invoke-interface {v2, v7, v8}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    if-eqz v9, :cond_f

    .line 176
    .line 177
    const/high16 v9, 0x20000

    .line 178
    .line 179
    goto :goto_b

    .line 180
    :cond_f
    const/high16 v9, 0x10000

    .line 181
    .line 182
    :goto_b
    or-int/2addr v3, v9

    .line 183
    goto :goto_c

    .line 184
    :cond_10
    move-wide/from16 v7, p7

    .line 185
    .line 186
    :goto_c
    and-int/lit8 v9, v14, 0x20

    .line 187
    .line 188
    const/high16 v17, 0x180000

    .line 189
    .line 190
    if-eqz v9, :cond_11

    .line 191
    .line 192
    or-int v3, v3, v17

    .line 193
    .line 194
    move/from16 v15, p9

    .line 195
    .line 196
    goto :goto_e

    .line 197
    :cond_11
    and-int v17, v13, v17

    .line 198
    .line 199
    move/from16 v15, p9

    .line 200
    .line 201
    if-nez v17, :cond_13

    .line 202
    .line 203
    invoke-interface {v2, v15}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 204
    .line 205
    .line 206
    move-result v18

    .line 207
    if-eqz v18, :cond_12

    .line 208
    .line 209
    const/high16 v18, 0x100000

    .line 210
    .line 211
    goto :goto_d

    .line 212
    :cond_12
    const/high16 v18, 0x80000

    .line 213
    .line 214
    :goto_d
    or-int v3, v3, v18

    .line 215
    .line 216
    :cond_13
    :goto_e
    and-int/lit8 v18, v14, 0x40

    .line 217
    .line 218
    const/high16 v19, 0xc00000

    .line 219
    .line 220
    if-eqz v18, :cond_14

    .line 221
    .line 222
    or-int v3, v3, v19

    .line 223
    .line 224
    move/from16 v0, p10

    .line 225
    .line 226
    goto :goto_10

    .line 227
    :cond_14
    and-int v20, v13, v19

    .line 228
    .line 229
    move/from16 v0, p10

    .line 230
    .line 231
    if-nez v20, :cond_16

    .line 232
    .line 233
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 234
    .line 235
    .line 236
    move-result v21

    .line 237
    if-eqz v21, :cond_15

    .line 238
    .line 239
    const/high16 v21, 0x800000

    .line 240
    .line 241
    goto :goto_f

    .line 242
    :cond_15
    const/high16 v21, 0x400000

    .line 243
    .line 244
    :goto_f
    or-int v3, v3, v21

    .line 245
    .line 246
    :cond_16
    :goto_10
    and-int/lit16 v0, v14, 0x80

    .line 247
    .line 248
    const/high16 v21, 0x6000000

    .line 249
    .line 250
    if-eqz v0, :cond_17

    .line 251
    .line 252
    or-int v3, v3, v21

    .line 253
    .line 254
    goto :goto_12

    .line 255
    :cond_17
    and-int v0, v13, v21

    .line 256
    .line 257
    if-nez v0, :cond_19

    .line 258
    .line 259
    invoke-interface {v2, v12}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-eqz v0, :cond_18

    .line 264
    .line 265
    const/high16 v0, 0x4000000

    .line 266
    .line 267
    goto :goto_11

    .line 268
    :cond_18
    const/high16 v0, 0x2000000

    .line 269
    .line 270
    :goto_11
    or-int/2addr v3, v0

    .line 271
    :cond_19
    :goto_12
    const v0, 0x2492493

    .line 272
    .line 273
    .line 274
    and-int/2addr v0, v3

    .line 275
    move/from16 v21, v4

    .line 276
    .line 277
    const v4, 0x2492492

    .line 278
    .line 279
    .line 280
    if-ne v0, v4, :cond_1b

    .line 281
    .line 282
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-nez v0, :cond_1a

    .line 287
    .line 288
    goto :goto_13

    .line 289
    :cond_1a
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 290
    .line 291
    .line 292
    move-wide/from16 v3, p2

    .line 293
    .line 294
    move-object/from16 v25, v2

    .line 295
    .line 296
    move-object v2, v5

    .line 297
    move-object v5, v6

    .line 298
    move-wide v8, v7

    .line 299
    move-wide v6, v10

    .line 300
    move v10, v15

    .line 301
    move/from16 v11, p10

    .line 302
    .line 303
    goto/16 :goto_1f

    .line 304
    .line 305
    :cond_1b
    :goto_13
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 306
    .line 307
    .line 308
    and-int/lit8 v0, v13, 0x1

    .line 309
    .line 310
    const v22, -0xe001

    .line 311
    .line 312
    .line 313
    const v23, -0x70001

    .line 314
    .line 315
    .line 316
    if-eqz v0, :cond_21

    .line 317
    .line 318
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-eqz v0, :cond_1c

    .line 323
    .line 324
    goto :goto_14

    .line 325
    :cond_1c
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 326
    .line 327
    .line 328
    and-int/lit8 v0, v14, 0x2

    .line 329
    .line 330
    if-eqz v0, :cond_1d

    .line 331
    .line 332
    and-int/lit16 v3, v3, -0x381

    .line 333
    .line 334
    :cond_1d
    and-int/lit8 v0, v14, 0x4

    .line 335
    .line 336
    if-eqz v0, :cond_1e

    .line 337
    .line 338
    and-int/lit16 v3, v3, -0x1c01

    .line 339
    .line 340
    :cond_1e
    and-int/lit8 v0, v14, 0x8

    .line 341
    .line 342
    if-eqz v0, :cond_1f

    .line 343
    .line 344
    and-int v3, v3, v22

    .line 345
    .line 346
    :cond_1f
    and-int/lit8 v0, v14, 0x10

    .line 347
    .line 348
    if-eqz v0, :cond_20

    .line 349
    .line 350
    and-int v3, v3, v23

    .line 351
    .line 352
    :cond_20
    move/from16 v22, p10

    .line 353
    .line 354
    move-object/from16 v16, v6

    .line 355
    .line 356
    move/from16 v21, v15

    .line 357
    .line 358
    const/4 v0, 0x0

    .line 359
    const/16 v9, 0x100

    .line 360
    .line 361
    move v6, v3

    .line 362
    move-wide/from16 v3, p2

    .line 363
    .line 364
    goto/16 :goto_18

    .line 365
    .line 366
    :cond_21
    :goto_14
    if-eqz v21, :cond_22

    .line 367
    .line 368
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 369
    .line 370
    move-object v5, v0

    .line 371
    :cond_22
    and-int/lit8 v0, v14, 0x2

    .line 372
    .line 373
    if-eqz v0, :cond_23

    .line 374
    .line 375
    sget-object v0, Landroidx/compose/ui/unit/DpSize;->Companion:Landroidx/compose/ui/unit/DpSize$Companion;

    .line 376
    .line 377
    invoke-virtual {v0}, Landroidx/compose/ui/unit/DpSize$Companion;->getUnspecified-MYxV2XQ()J

    .line 378
    .line 379
    .line 380
    move-result-wide v24

    .line 381
    and-int/lit16 v3, v3, -0x381

    .line 382
    .line 383
    goto :goto_15

    .line 384
    :cond_23
    move-wide/from16 v24, p2

    .line 385
    .line 386
    :goto_15
    and-int/lit8 v0, v14, 0x4

    .line 387
    .line 388
    const/4 v4, 0x6

    .line 389
    if-eqz v0, :cond_24

    .line 390
    .line 391
    sget-object v0, Landroidx/compose/material3/TooltipDefaults;->INSTANCE:Landroidx/compose/material3/TooltipDefaults;

    .line 392
    .line 393
    invoke-virtual {v0, v2, v4}, Landroidx/compose/material3/TooltipDefaults;->getPlainTooltipContainerShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    and-int/lit16 v3, v3, -0x1c01

    .line 398
    .line 399
    move-object v6, v0

    .line 400
    :cond_24
    and-int/lit8 v0, v14, 0x8

    .line 401
    .line 402
    if-eqz v0, :cond_25

    .line 403
    .line 404
    sget-object v0, Landroidx/compose/material3/TooltipDefaults;->INSTANCE:Landroidx/compose/material3/TooltipDefaults;

    .line 405
    .line 406
    invoke-virtual {v0, v2, v4}, Landroidx/compose/material3/TooltipDefaults;->getPlainTooltipContentColor(Landroidx/compose/runtime/Composer;I)J

    .line 407
    .line 408
    .line 409
    move-result-wide v10

    .line 410
    and-int v3, v3, v22

    .line 411
    .line 412
    :cond_25
    and-int/lit8 v0, v14, 0x10

    .line 413
    .line 414
    if-eqz v0, :cond_26

    .line 415
    .line 416
    sget-object v0, Landroidx/compose/material3/TooltipDefaults;->INSTANCE:Landroidx/compose/material3/TooltipDefaults;

    .line 417
    .line 418
    invoke-virtual {v0, v2, v4}, Landroidx/compose/material3/TooltipDefaults;->getPlainTooltipContainerColor(Landroidx/compose/runtime/Composer;I)J

    .line 419
    .line 420
    .line 421
    move-result-wide v7

    .line 422
    and-int v0, v3, v23

    .line 423
    .line 424
    move v3, v0

    .line 425
    :cond_26
    const/4 v0, 0x0

    .line 426
    if-eqz v9, :cond_27

    .line 427
    .line 428
    int-to-float v4, v0

    .line 429
    invoke-static {v4}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 430
    .line 431
    .line 432
    move-result v4

    .line 433
    goto :goto_16

    .line 434
    :cond_27
    move v4, v15

    .line 435
    :goto_16
    if-eqz v18, :cond_28

    .line 436
    .line 437
    int-to-float v9, v0

    .line 438
    invoke-static {v9}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 439
    .line 440
    .line 441
    move-result v9

    .line 442
    move/from16 v21, v4

    .line 443
    .line 444
    move-object/from16 v16, v6

    .line 445
    .line 446
    move/from16 v22, v9

    .line 447
    .line 448
    :goto_17
    const/16 v9, 0x100

    .line 449
    .line 450
    move v6, v3

    .line 451
    move-wide/from16 v3, v24

    .line 452
    .line 453
    goto :goto_18

    .line 454
    :cond_28
    move/from16 v22, p10

    .line 455
    .line 456
    move/from16 v21, v4

    .line 457
    .line 458
    move-object/from16 v16, v6

    .line 459
    .line 460
    goto :goto_17

    .line 461
    :goto_18
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 462
    .line 463
    .line 464
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 465
    .line 466
    .line 467
    move-result v15

    .line 468
    if-eqz v15, :cond_29

    .line 469
    .line 470
    const/4 v15, -0x1

    .line 471
    const-string v0, "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:73)"

    .line 472
    .line 473
    const v9, 0x53de2e14

    .line 474
    .line 475
    .line 476
    invoke-static {v9, v6, v15, v0}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 477
    .line 478
    .line 479
    :cond_29
    const v0, -0x13e6272f

    .line 480
    .line 481
    .line 482
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 483
    .line 484
    .line 485
    const-wide v23, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    cmp-long v0, v3, v23

    .line 491
    .line 492
    if-eqz v0, :cond_2a

    .line 493
    .line 494
    const/4 v0, 0x1

    .line 495
    goto :goto_19

    .line 496
    :cond_2a
    const/4 v0, 0x0

    .line 497
    :goto_19
    if-eqz v0, :cond_33

    .line 498
    .line 499
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalDensity()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    check-cast v0, Landroidx/compose/ui/unit/Density;

    .line 508
    .line 509
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalConfiguration()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 510
    .line 511
    .line 512
    move-result-object v15

    .line 513
    invoke-interface {v2, v15}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v15

    .line 517
    check-cast v15, Landroid/content/res/Configuration;

    .line 518
    .line 519
    sget-object v9, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 520
    .line 521
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result v20

    .line 525
    invoke-interface {v2, v15}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    move-result v23

    .line 529
    or-int v20, v20, v23

    .line 530
    .line 531
    const/high16 v23, 0x70000

    .line 532
    .line 533
    and-int v23, v6, v23

    .line 534
    .line 535
    move-object/from16 p2, v0

    .line 536
    .line 537
    xor-int v0, v23, p12

    .line 538
    .line 539
    const/high16 v13, 0x20000

    .line 540
    .line 541
    if-le v0, v13, :cond_2b

    .line 542
    .line 543
    invoke-interface {v2, v7, v8}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 544
    .line 545
    .line 546
    move-result v0

    .line 547
    if-nez v0, :cond_2c

    .line 548
    .line 549
    :cond_2b
    and-int v0, v6, p12

    .line 550
    .line 551
    if-ne v0, v13, :cond_2d

    .line 552
    .line 553
    :cond_2c
    const/4 v0, 0x1

    .line 554
    goto :goto_1a

    .line 555
    :cond_2d
    const/4 v0, 0x0

    .line 556
    :goto_1a
    or-int v0, v20, v0

    .line 557
    .line 558
    and-int/lit16 v13, v6, 0x380

    .line 559
    .line 560
    xor-int/lit16 v13, v13, 0x180

    .line 561
    .line 562
    move/from16 p3, v0

    .line 563
    .line 564
    const/16 v0, 0x100

    .line 565
    .line 566
    if-le v13, v0, :cond_2e

    .line 567
    .line 568
    invoke-interface {v2, v3, v4}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 569
    .line 570
    .line 571
    move-result v13

    .line 572
    if-nez v13, :cond_2f

    .line 573
    .line 574
    :cond_2e
    and-int/lit16 v13, v6, 0x180

    .line 575
    .line 576
    if-ne v13, v0, :cond_30

    .line 577
    .line 578
    :cond_2f
    const/16 v18, 0x1

    .line 579
    .line 580
    goto :goto_1b

    .line 581
    :cond_30
    const/16 v18, 0x0

    .line 582
    .line 583
    :goto_1b
    or-int v0, p3, v18

    .line 584
    .line 585
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v13

    .line 589
    if-nez v0, :cond_32

    .line 590
    .line 591
    sget-object v0, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 592
    .line 593
    invoke-virtual {v0}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    if-ne v13, v0, :cond_31

    .line 598
    .line 599
    goto :goto_1c

    .line 600
    :cond_31
    move-wide/from16 v17, v7

    .line 601
    .line 602
    goto :goto_1d

    .line 603
    :cond_32
    :goto_1c
    new-instance v0, Landroidx/compose/material3/Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1;

    .line 604
    .line 605
    move-object/from16 p1, v0

    .line 606
    .line 607
    move-wide/from16 p6, v3

    .line 608
    .line 609
    move-wide/from16 p4, v7

    .line 610
    .line 611
    move-object/from16 p3, v15

    .line 612
    .line 613
    invoke-direct/range {p1 .. p7}, Landroidx/compose/material3/Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1;-><init>(Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JJ)V

    .line 614
    .line 615
    .line 616
    move-object/from16 v13, p1

    .line 617
    .line 618
    move-wide/from16 v17, p4

    .line 619
    .line 620
    invoke-interface {v2, v13}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 621
    .line 622
    .line 623
    :goto_1d
    check-cast v13, Ls9/e;

    .line 624
    .line 625
    invoke-interface {v1, v9, v13}, Landroidx/compose/material3/TooltipScope;->drawCaret(Landroidx/compose/ui/Modifier;Ls9/e;)Landroidx/compose/ui/Modifier;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    invoke-interface {v0, v5}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    move-object v15, v0

    .line 634
    goto :goto_1e

    .line 635
    :cond_33
    move-wide/from16 v17, v7

    .line 636
    .line 637
    move-object v15, v5

    .line 638
    :goto_1e
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 639
    .line 640
    .line 641
    new-instance v0, Landroidx/compose/material3/Tooltip_androidKt$PlainTooltip$1;

    .line 642
    .line 643
    invoke-direct {v0, v10, v11, v12}, Landroidx/compose/material3/Tooltip_androidKt$PlainTooltip$1;-><init>(JLs9/e;)V

    .line 644
    .line 645
    .line 646
    const/16 v7, 0x36

    .line 647
    .line 648
    const v8, 0x553dda6f

    .line 649
    .line 650
    .line 651
    const/4 v9, 0x1

    .line 652
    invoke-static {v8, v9, v0, v2, v7}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 653
    .line 654
    .line 655
    move-result-object v24

    .line 656
    shr-int/lit8 v0, v6, 0x6

    .line 657
    .line 658
    and-int/lit8 v7, v0, 0x70

    .line 659
    .line 660
    or-int v7, v7, v19

    .line 661
    .line 662
    shr-int/lit8 v6, v6, 0x9

    .line 663
    .line 664
    and-int/lit16 v6, v6, 0x380

    .line 665
    .line 666
    or-int/2addr v6, v7

    .line 667
    const v7, 0xe000

    .line 668
    .line 669
    .line 670
    and-int/2addr v7, v0

    .line 671
    or-int/2addr v6, v7

    .line 672
    const/high16 v7, 0x70000

    .line 673
    .line 674
    and-int/2addr v0, v7

    .line 675
    or-int v26, v6, v0

    .line 676
    .line 677
    const/16 v27, 0x48

    .line 678
    .line 679
    const-wide/16 v19, 0x0

    .line 680
    .line 681
    const/16 v23, 0x0

    .line 682
    .line 683
    move-object/from16 v25, v2

    .line 684
    .line 685
    invoke-static/range {v15 .. v27}, Landroidx/compose/material3/SurfaceKt;->Surface-T9BRK9s(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 686
    .line 687
    .line 688
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 689
    .line 690
    .line 691
    move-result v0

    .line 692
    if-eqz v0, :cond_34

    .line 693
    .line 694
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 695
    .line 696
    .line 697
    :cond_34
    move-object v2, v5

    .line 698
    move-wide v6, v10

    .line 699
    move-object/from16 v5, v16

    .line 700
    .line 701
    move-wide/from16 v8, v17

    .line 702
    .line 703
    move/from16 v10, v21

    .line 704
    .line 705
    move/from16 v11, v22

    .line 706
    .line 707
    :goto_1f
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 708
    .line 709
    .line 710
    move-result-object v15

    .line 711
    if-eqz v15, :cond_35

    .line 712
    .line 713
    new-instance v0, Landroidx/compose/material3/Tooltip_androidKt$PlainTooltip$2;

    .line 714
    .line 715
    move/from16 v13, p13

    .line 716
    .line 717
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material3/Tooltip_androidKt$PlainTooltip$2;-><init>(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;JJFFLs9/e;II)V

    .line 718
    .line 719
    .line 720
    invoke-interface {v15, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 721
    .line 722
    .line 723
    :cond_35
    return-void
.end method

.method public static final RichTooltip-yDvdmqw(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;JLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/RichTooltipColors;FFLs9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 29
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/TooltipScope;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/e;",
            "J",
            "Landroidx/compose/ui/graphics/Shape;",
            "Landroidx/compose/material3/RichTooltipColors;",
            "FF",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v11, p10

    .line 4
    .line 5
    move/from16 v12, p12

    .line 6
    .line 7
    move/from16 v13, p13

    .line 8
    .line 9
    const v0, 0x6f4f19c9

    .line 10
    .line 11
    .line 12
    move-object/from16 v2, p11

    .line 13
    .line 14
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/high16 v3, -0x80000000

    .line 19
    .line 20
    and-int/2addr v3, v13

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    or-int/lit8 v3, v12, 0x6

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    and-int/lit8 v3, v12, 0x6

    .line 27
    .line 28
    if-nez v3, :cond_3

    .line 29
    .line 30
    and-int/lit8 v3, v12, 0x8

    .line 31
    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    :goto_0
    if-eqz v3, :cond_2

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const/4 v3, 0x2

    .line 48
    :goto_1
    or-int/2addr v3, v12

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    move v3, v12

    .line 51
    :goto_2
    and-int/lit8 v4, v13, 0x1

    .line 52
    .line 53
    if-eqz v4, :cond_5

    .line 54
    .line 55
    or-int/lit8 v3, v3, 0x30

    .line 56
    .line 57
    :cond_4
    move-object/from16 v5, p1

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_5
    and-int/lit8 v5, v12, 0x30

    .line 61
    .line 62
    if-nez v5, :cond_4

    .line 63
    .line 64
    move-object/from16 v5, p1

    .line 65
    .line 66
    invoke-interface {v2, v5}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-eqz v6, :cond_6

    .line 71
    .line 72
    const/16 v6, 0x20

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_6
    const/16 v6, 0x10

    .line 76
    .line 77
    :goto_3
    or-int/2addr v3, v6

    .line 78
    :goto_4
    and-int/lit8 v6, v13, 0x2

    .line 79
    .line 80
    if-eqz v6, :cond_8

    .line 81
    .line 82
    or-int/lit16 v3, v3, 0x180

    .line 83
    .line 84
    :cond_7
    move-object/from16 v7, p2

    .line 85
    .line 86
    goto :goto_6

    .line 87
    :cond_8
    and-int/lit16 v7, v12, 0x180

    .line 88
    .line 89
    if-nez v7, :cond_7

    .line 90
    .line 91
    move-object/from16 v7, p2

    .line 92
    .line 93
    invoke-interface {v2, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    if-eqz v8, :cond_9

    .line 98
    .line 99
    const/16 v8, 0x100

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_9
    const/16 v8, 0x80

    .line 103
    .line 104
    :goto_5
    or-int/2addr v3, v8

    .line 105
    :goto_6
    and-int/lit8 v8, v13, 0x4

    .line 106
    .line 107
    if-eqz v8, :cond_b

    .line 108
    .line 109
    or-int/lit16 v3, v3, 0xc00

    .line 110
    .line 111
    :cond_a
    move-object/from16 v9, p3

    .line 112
    .line 113
    goto :goto_8

    .line 114
    :cond_b
    and-int/lit16 v9, v12, 0xc00

    .line 115
    .line 116
    if-nez v9, :cond_a

    .line 117
    .line 118
    move-object/from16 v9, p3

    .line 119
    .line 120
    invoke-interface {v2, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v10

    .line 124
    if-eqz v10, :cond_c

    .line 125
    .line 126
    const/16 v10, 0x800

    .line 127
    .line 128
    goto :goto_7

    .line 129
    :cond_c
    const/16 v10, 0x400

    .line 130
    .line 131
    :goto_7
    or-int/2addr v3, v10

    .line 132
    :goto_8
    and-int/lit16 v10, v12, 0x6000

    .line 133
    .line 134
    if-nez v10, :cond_e

    .line 135
    .line 136
    and-int/lit8 v10, v13, 0x8

    .line 137
    .line 138
    move-wide/from16 v14, p4

    .line 139
    .line 140
    if-nez v10, :cond_d

    .line 141
    .line 142
    invoke-interface {v2, v14, v15}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 143
    .line 144
    .line 145
    move-result v10

    .line 146
    if-eqz v10, :cond_d

    .line 147
    .line 148
    const/16 v10, 0x4000

    .line 149
    .line 150
    goto :goto_9

    .line 151
    :cond_d
    const/16 v10, 0x2000

    .line 152
    .line 153
    :goto_9
    or-int/2addr v3, v10

    .line 154
    goto :goto_a

    .line 155
    :cond_e
    move-wide/from16 v14, p4

    .line 156
    .line 157
    :goto_a
    const/high16 v10, 0x30000

    .line 158
    .line 159
    and-int/2addr v10, v12

    .line 160
    if-nez v10, :cond_11

    .line 161
    .line 162
    and-int/lit8 v10, v13, 0x10

    .line 163
    .line 164
    if-nez v10, :cond_f

    .line 165
    .line 166
    move-object/from16 v10, p6

    .line 167
    .line 168
    invoke-interface {v2, v10}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v16

    .line 172
    if-eqz v16, :cond_10

    .line 173
    .line 174
    const/high16 v16, 0x20000

    .line 175
    .line 176
    goto :goto_b

    .line 177
    :cond_f
    move-object/from16 v10, p6

    .line 178
    .line 179
    :cond_10
    const/high16 v16, 0x10000

    .line 180
    .line 181
    :goto_b
    or-int v3, v3, v16

    .line 182
    .line 183
    goto :goto_c

    .line 184
    :cond_11
    move-object/from16 v10, p6

    .line 185
    .line 186
    :goto_c
    const/high16 v16, 0x180000

    .line 187
    .line 188
    and-int v16, v12, v16

    .line 189
    .line 190
    if-nez v16, :cond_13

    .line 191
    .line 192
    and-int/lit8 v16, v13, 0x20

    .line 193
    .line 194
    move-object/from16 v0, p7

    .line 195
    .line 196
    if-nez v16, :cond_12

    .line 197
    .line 198
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v17

    .line 202
    if-eqz v17, :cond_12

    .line 203
    .line 204
    const/high16 v17, 0x100000

    .line 205
    .line 206
    goto :goto_d

    .line 207
    :cond_12
    const/high16 v17, 0x80000

    .line 208
    .line 209
    :goto_d
    or-int v3, v3, v17

    .line 210
    .line 211
    goto :goto_e

    .line 212
    :cond_13
    move-object/from16 v0, p7

    .line 213
    .line 214
    :goto_e
    and-int/lit8 v17, v13, 0x40

    .line 215
    .line 216
    const/high16 v18, 0xc00000

    .line 217
    .line 218
    if-eqz v17, :cond_14

    .line 219
    .line 220
    or-int v3, v3, v18

    .line 221
    .line 222
    move/from16 v0, p8

    .line 223
    .line 224
    goto :goto_10

    .line 225
    :cond_14
    and-int v19, v12, v18

    .line 226
    .line 227
    move/from16 v0, p8

    .line 228
    .line 229
    if-nez v19, :cond_16

    .line 230
    .line 231
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 232
    .line 233
    .line 234
    move-result v19

    .line 235
    if-eqz v19, :cond_15

    .line 236
    .line 237
    const/high16 v19, 0x800000

    .line 238
    .line 239
    goto :goto_f

    .line 240
    :cond_15
    const/high16 v19, 0x400000

    .line 241
    .line 242
    :goto_f
    or-int v3, v3, v19

    .line 243
    .line 244
    :cond_16
    :goto_10
    and-int/lit16 v0, v13, 0x80

    .line 245
    .line 246
    const/high16 v19, 0x6000000

    .line 247
    .line 248
    if-eqz v0, :cond_18

    .line 249
    .line 250
    or-int v3, v3, v19

    .line 251
    .line 252
    :cond_17
    move/from16 v19, v0

    .line 253
    .line 254
    move/from16 v0, p9

    .line 255
    .line 256
    goto :goto_12

    .line 257
    :cond_18
    and-int v19, v12, v19

    .line 258
    .line 259
    if-nez v19, :cond_17

    .line 260
    .line 261
    move/from16 v19, v0

    .line 262
    .line 263
    move/from16 v0, p9

    .line 264
    .line 265
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 266
    .line 267
    .line 268
    move-result v20

    .line 269
    if-eqz v20, :cond_19

    .line 270
    .line 271
    const/high16 v20, 0x4000000

    .line 272
    .line 273
    goto :goto_11

    .line 274
    :cond_19
    const/high16 v20, 0x2000000

    .line 275
    .line 276
    :goto_11
    or-int v3, v3, v20

    .line 277
    .line 278
    :goto_12
    and-int/lit16 v0, v13, 0x100

    .line 279
    .line 280
    const/high16 v20, 0x30000000

    .line 281
    .line 282
    if-eqz v0, :cond_1a

    .line 283
    .line 284
    or-int v3, v3, v20

    .line 285
    .line 286
    goto :goto_14

    .line 287
    :cond_1a
    and-int v0, v12, v20

    .line 288
    .line 289
    if-nez v0, :cond_1c

    .line 290
    .line 291
    invoke-interface {v2, v11}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    if-eqz v0, :cond_1b

    .line 296
    .line 297
    const/high16 v0, 0x20000000

    .line 298
    .line 299
    goto :goto_13

    .line 300
    :cond_1b
    const/high16 v0, 0x10000000

    .line 301
    .line 302
    :goto_13
    or-int/2addr v3, v0

    .line 303
    :cond_1c
    :goto_14
    const v0, 0x12492493

    .line 304
    .line 305
    .line 306
    and-int/2addr v0, v3

    .line 307
    move/from16 v20, v3

    .line 308
    .line 309
    const v3, 0x12492492

    .line 310
    .line 311
    .line 312
    if-ne v0, v3, :cond_1e

    .line 313
    .line 314
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    if-nez v0, :cond_1d

    .line 319
    .line 320
    goto :goto_15

    .line 321
    :cond_1d
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 322
    .line 323
    .line 324
    move-object/from16 v8, p7

    .line 325
    .line 326
    move-object/from16 v24, v2

    .line 327
    .line 328
    move-object v2, v5

    .line 329
    move-object v3, v7

    .line 330
    move-object v4, v9

    .line 331
    move-object v7, v10

    .line 332
    move-wide v5, v14

    .line 333
    move/from16 v9, p8

    .line 334
    .line 335
    move/from16 v10, p9

    .line 336
    .line 337
    goto/16 :goto_1f

    .line 338
    .line 339
    :cond_1e
    :goto_15
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 340
    .line 341
    .line 342
    and-int/lit8 v0, v12, 0x1

    .line 343
    .line 344
    const v21, -0x70001

    .line 345
    .line 346
    .line 347
    const v22, -0xe001

    .line 348
    .line 349
    .line 350
    const v23, -0x380001

    .line 351
    .line 352
    .line 353
    const/4 v3, 0x6

    .line 354
    if-eqz v0, :cond_23

    .line 355
    .line 356
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 357
    .line 358
    .line 359
    move-result v0

    .line 360
    if-eqz v0, :cond_1f

    .line 361
    .line 362
    goto :goto_16

    .line 363
    :cond_1f
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 364
    .line 365
    .line 366
    and-int/lit8 v0, v13, 0x8

    .line 367
    .line 368
    if-eqz v0, :cond_20

    .line 369
    .line 370
    and-int v0, v20, v22

    .line 371
    .line 372
    move/from16 v20, v0

    .line 373
    .line 374
    :cond_20
    and-int/lit8 v0, v13, 0x10

    .line 375
    .line 376
    if-eqz v0, :cond_21

    .line 377
    .line 378
    and-int v20, v20, v21

    .line 379
    .line 380
    :cond_21
    and-int/lit8 v0, v13, 0x20

    .line 381
    .line 382
    if-eqz v0, :cond_22

    .line 383
    .line 384
    and-int v20, v20, v23

    .line 385
    .line 386
    :cond_22
    move-object/from16 v0, p7

    .line 387
    .line 388
    move/from16 v21, p9

    .line 389
    .line 390
    move/from16 v4, v20

    .line 391
    .line 392
    move/from16 v20, p8

    .line 393
    .line 394
    goto/16 :goto_19

    .line 395
    .line 396
    :cond_23
    :goto_16
    if-eqz v4, :cond_24

    .line 397
    .line 398
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 399
    .line 400
    move-object v5, v0

    .line 401
    :cond_24
    const/4 v0, 0x0

    .line 402
    if-eqz v6, :cond_25

    .line 403
    .line 404
    move-object v7, v0

    .line 405
    :cond_25
    if-eqz v8, :cond_26

    .line 406
    .line 407
    move-object v9, v0

    .line 408
    :cond_26
    and-int/lit8 v0, v13, 0x8

    .line 409
    .line 410
    if-eqz v0, :cond_27

    .line 411
    .line 412
    sget-object v0, Landroidx/compose/ui/unit/DpSize;->Companion:Landroidx/compose/ui/unit/DpSize$Companion;

    .line 413
    .line 414
    invoke-virtual {v0}, Landroidx/compose/ui/unit/DpSize$Companion;->getUnspecified-MYxV2XQ()J

    .line 415
    .line 416
    .line 417
    move-result-wide v14

    .line 418
    and-int v0, v20, v22

    .line 419
    .line 420
    move/from16 v20, v0

    .line 421
    .line 422
    :cond_27
    and-int/lit8 v0, v13, 0x10

    .line 423
    .line 424
    if-eqz v0, :cond_28

    .line 425
    .line 426
    sget-object v0, Landroidx/compose/material3/TooltipDefaults;->INSTANCE:Landroidx/compose/material3/TooltipDefaults;

    .line 427
    .line 428
    invoke-virtual {v0, v2, v3}, Landroidx/compose/material3/TooltipDefaults;->getRichTooltipContainerShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    and-int v20, v20, v21

    .line 433
    .line 434
    move-object v10, v0

    .line 435
    :cond_28
    and-int/lit8 v0, v13, 0x20

    .line 436
    .line 437
    if-eqz v0, :cond_29

    .line 438
    .line 439
    sget-object v0, Landroidx/compose/material3/TooltipDefaults;->INSTANCE:Landroidx/compose/material3/TooltipDefaults;

    .line 440
    .line 441
    invoke-virtual {v0, v2, v3}, Landroidx/compose/material3/TooltipDefaults;->richTooltipColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/RichTooltipColors;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    and-int v4, v20, v23

    .line 446
    .line 447
    move/from16 v20, v4

    .line 448
    .line 449
    goto :goto_17

    .line 450
    :cond_29
    move-object/from16 v0, p7

    .line 451
    .line 452
    :goto_17
    if-eqz v17, :cond_2a

    .line 453
    .line 454
    sget-object v4, Landroidx/compose/material3/tokens/ElevationTokens;->INSTANCE:Landroidx/compose/material3/tokens/ElevationTokens;

    .line 455
    .line 456
    invoke-virtual {v4}, Landroidx/compose/material3/tokens/ElevationTokens;->getLevel0-D9Ej5fM()F

    .line 457
    .line 458
    .line 459
    move-result v4

    .line 460
    goto :goto_18

    .line 461
    :cond_2a
    move/from16 v4, p8

    .line 462
    .line 463
    :goto_18
    if-eqz v19, :cond_2b

    .line 464
    .line 465
    sget-object v6, Landroidx/compose/material3/tokens/RichTooltipTokens;->INSTANCE:Landroidx/compose/material3/tokens/RichTooltipTokens;

    .line 466
    .line 467
    invoke-virtual {v6}, Landroidx/compose/material3/tokens/RichTooltipTokens;->getContainerElevation-D9Ej5fM()F

    .line 468
    .line 469
    .line 470
    move-result v6

    .line 471
    move/from16 v21, v20

    .line 472
    .line 473
    move/from16 v20, v4

    .line 474
    .line 475
    move/from16 v4, v21

    .line 476
    .line 477
    move/from16 v21, v6

    .line 478
    .line 479
    goto :goto_19

    .line 480
    :cond_2b
    move/from16 v21, v20

    .line 481
    .line 482
    move/from16 v20, v4

    .line 483
    .line 484
    move/from16 v4, v21

    .line 485
    .line 486
    move/from16 v21, p9

    .line 487
    .line 488
    :goto_19
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 489
    .line 490
    .line 491
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 492
    .line 493
    .line 494
    move-result v6

    .line 495
    if-eqz v6, :cond_2c

    .line 496
    .line 497
    const/4 v6, -0x1

    .line 498
    const-string v8, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)"

    .line 499
    .line 500
    const v3, 0x6f4f19c9

    .line 501
    .line 502
    .line 503
    invoke-static {v3, v4, v6, v8}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 504
    .line 505
    .line 506
    :cond_2c
    invoke-static {}, Landroidx/compose/material3/SurfaceKt;->getLocalAbsoluteTonalElevation()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 507
    .line 508
    .line 509
    move-result-object v3

    .line 510
    invoke-interface {v2, v3}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    check-cast v3, Landroidx/compose/ui/unit/Dp;

    .line 515
    .line 516
    invoke-virtual {v3}, Landroidx/compose/ui/unit/Dp;->unbox-impl()F

    .line 517
    .line 518
    .line 519
    move-result v3

    .line 520
    add-float v3, v3, v20

    .line 521
    .line 522
    invoke-static {v3}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 523
    .line 524
    .line 525
    move-result v3

    .line 526
    sget-object v6, Landroidx/compose/material3/MaterialTheme;->INSTANCE:Landroidx/compose/material3/MaterialTheme;

    .line 527
    .line 528
    const/4 v8, 0x6

    .line 529
    invoke-virtual {v6, v2, v8}, Landroidx/compose/material3/MaterialTheme;->getColorScheme(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;

    .line 530
    .line 531
    .line 532
    move-result-object v6

    .line 533
    invoke-virtual {v0}, Landroidx/compose/material3/RichTooltipColors;->getContainerColor-0d7_KjU()J

    .line 534
    .line 535
    .line 536
    move-result-wide v16

    .line 537
    const/4 v8, 0x0

    .line 538
    move-object/from16 p5, v2

    .line 539
    .line 540
    move/from16 p4, v3

    .line 541
    .line 542
    move-object/from16 p1, v6

    .line 543
    .line 544
    move/from16 p6, v8

    .line 545
    .line 546
    move-wide/from16 p2, v16

    .line 547
    .line 548
    invoke-static/range {p1 .. p6}, Landroidx/compose/material3/ColorSchemeKt;->applyTonalElevation-RFCenO8(Landroidx/compose/material3/ColorScheme;JFLandroidx/compose/runtime/Composer;I)J

    .line 549
    .line 550
    .line 551
    move-result-wide v2

    .line 552
    move-object/from16 v6, p5

    .line 553
    .line 554
    const v8, 0x57c853b7

    .line 555
    .line 556
    .line 557
    invoke-interface {v6, v8}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 558
    .line 559
    .line 560
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    cmp-long v8, v14, v16

    .line 566
    .line 567
    move/from16 p1, v8

    .line 568
    .line 569
    if-eqz p1, :cond_2d

    .line 570
    .line 571
    const/16 v16, 0x1

    .line 572
    .line 573
    goto :goto_1a

    .line 574
    :cond_2d
    const/16 v16, 0x0

    .line 575
    .line 576
    :goto_1a
    if-eqz v16, :cond_33

    .line 577
    .line 578
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalDensity()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 579
    .line 580
    .line 581
    move-result-object v8

    .line 582
    invoke-interface {v6, v8}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v8

    .line 586
    check-cast v8, Landroidx/compose/ui/unit/Density;

    .line 587
    .line 588
    move-object/from16 p9, v10

    .line 589
    .line 590
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalConfiguration()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 591
    .line 592
    .line 593
    move-result-object v10

    .line 594
    invoke-interface {v6, v10}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v10

    .line 598
    check-cast v10, Landroid/content/res/Configuration;

    .line 599
    .line 600
    sget-object v12, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 601
    .line 602
    invoke-interface {v6, v8}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 603
    .line 604
    .line 605
    move-result v16

    .line 606
    invoke-interface {v6, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 607
    .line 608
    .line 609
    move-result v17

    .line 610
    or-int v16, v16, v17

    .line 611
    .line 612
    invoke-interface {v6, v2, v3}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 613
    .line 614
    .line 615
    move-result v17

    .line 616
    or-int v16, v16, v17

    .line 617
    .line 618
    const v17, 0xe000

    .line 619
    .line 620
    .line 621
    move-wide/from16 p4, v2

    .line 622
    .line 623
    and-int v2, v4, v17

    .line 624
    .line 625
    xor-int/lit16 v2, v2, 0x6000

    .line 626
    .line 627
    const/16 v3, 0x4000

    .line 628
    .line 629
    if-le v2, v3, :cond_2e

    .line 630
    .line 631
    invoke-interface {v6, v14, v15}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 632
    .line 633
    .line 634
    move-result v2

    .line 635
    if-nez v2, :cond_2f

    .line 636
    .line 637
    :cond_2e
    and-int/lit16 v2, v4, 0x6000

    .line 638
    .line 639
    if-ne v2, v3, :cond_30

    .line 640
    .line 641
    :cond_2f
    const/4 v2, 0x1

    .line 642
    goto :goto_1b

    .line 643
    :cond_30
    const/4 v2, 0x0

    .line 644
    :goto_1b
    or-int v2, v16, v2

    .line 645
    .line 646
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v3

    .line 650
    if-nez v2, :cond_32

    .line 651
    .line 652
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 653
    .line 654
    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v2

    .line 658
    if-ne v3, v2, :cond_31

    .line 659
    .line 660
    goto :goto_1c

    .line 661
    :cond_31
    move-wide/from16 v27, v14

    .line 662
    .line 663
    goto :goto_1d

    .line 664
    :cond_32
    :goto_1c
    new-instance v2, Landroidx/compose/material3/Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1;

    .line 665
    .line 666
    move-object/from16 p1, v2

    .line 667
    .line 668
    move-object/from16 p2, v8

    .line 669
    .line 670
    move-object/from16 p3, v10

    .line 671
    .line 672
    move-wide/from16 p6, v14

    .line 673
    .line 674
    invoke-direct/range {p1 .. p7}, Landroidx/compose/material3/Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1;-><init>(Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JJ)V

    .line 675
    .line 676
    .line 677
    move-object/from16 v3, p1

    .line 678
    .line 679
    move-wide/from16 v27, p6

    .line 680
    .line 681
    invoke-interface {v6, v3}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 682
    .line 683
    .line 684
    :goto_1d
    check-cast v3, Ls9/e;

    .line 685
    .line 686
    invoke-interface {v1, v12, v3}, Landroidx/compose/material3/TooltipScope;->drawCaret(Landroidx/compose/ui/Modifier;Ls9/e;)Landroidx/compose/ui/Modifier;

    .line 687
    .line 688
    .line 689
    move-result-object v2

    .line 690
    invoke-interface {v2, v5}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 691
    .line 692
    .line 693
    move-result-object v2

    .line 694
    goto :goto_1e

    .line 695
    :cond_33
    move-object/from16 p9, v10

    .line 696
    .line 697
    move-wide/from16 v27, v14

    .line 698
    .line 699
    move-object v2, v5

    .line 700
    :goto_1e
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 701
    .line 702
    .line 703
    invoke-static {}, Landroidx/compose/material3/TooltipKt;->getTooltipMinWidth()F

    .line 704
    .line 705
    .line 706
    move-result v3

    .line 707
    invoke-static {}, Landroidx/compose/material3/TooltipKt;->getRichTooltipMaxWidth()F

    .line 708
    .line 709
    .line 710
    move-result v8

    .line 711
    invoke-static {}, Landroidx/compose/material3/TooltipKt;->getTooltipMinHeight()F

    .line 712
    .line 713
    .line 714
    move-result v10

    .line 715
    const/16 v12, 0x8

    .line 716
    .line 717
    const/4 v14, 0x0

    .line 718
    const/4 v15, 0x0

    .line 719
    move-object/from16 p1, v2

    .line 720
    .line 721
    move/from16 p2, v3

    .line 722
    .line 723
    move/from16 p4, v8

    .line 724
    .line 725
    move/from16 p3, v10

    .line 726
    .line 727
    move/from16 p6, v12

    .line 728
    .line 729
    move-object/from16 p7, v14

    .line 730
    .line 731
    move/from16 p5, v15

    .line 732
    .line 733
    invoke-static/range {p1 .. p7}, Landroidx/compose/foundation/layout/SizeKt;->sizeIn-qDBjuR0$default(Landroidx/compose/ui/Modifier;FFFFILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 734
    .line 735
    .line 736
    move-result-object v14

    .line 737
    invoke-virtual {v0}, Landroidx/compose/material3/RichTooltipColors;->getContainerColor-0d7_KjU()J

    .line 738
    .line 739
    .line 740
    move-result-wide v16

    .line 741
    new-instance v2, Landroidx/compose/material3/Tooltip_androidKt$RichTooltip$1;

    .line 742
    .line 743
    invoke-direct {v2, v7, v9, v0, v11}, Landroidx/compose/material3/Tooltip_androidKt$RichTooltip$1;-><init>(Ls9/e;Ls9/e;Landroidx/compose/material3/RichTooltipColors;Ls9/e;)V

    .line 744
    .line 745
    .line 746
    const/16 v3, 0x36

    .line 747
    .line 748
    const v8, 0x12e979ce

    .line 749
    .line 750
    .line 751
    const/4 v10, 0x1

    .line 752
    invoke-static {v8, v10, v2, v6, v3}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 753
    .line 754
    .line 755
    move-result-object v23

    .line 756
    shr-int/lit8 v2, v4, 0xc

    .line 757
    .line 758
    and-int/lit8 v2, v2, 0x70

    .line 759
    .line 760
    or-int v2, v2, v18

    .line 761
    .line 762
    shr-int/lit8 v3, v4, 0x9

    .line 763
    .line 764
    const v4, 0xe000

    .line 765
    .line 766
    .line 767
    and-int/2addr v4, v3

    .line 768
    or-int/2addr v2, v4

    .line 769
    const/high16 v4, 0x70000

    .line 770
    .line 771
    and-int/2addr v3, v4

    .line 772
    or-int v25, v2, v3

    .line 773
    .line 774
    const/16 v26, 0x48

    .line 775
    .line 776
    const-wide/16 v18, 0x0

    .line 777
    .line 778
    const/16 v22, 0x0

    .line 779
    .line 780
    move-object/from16 v15, p9

    .line 781
    .line 782
    move-object/from16 v24, v6

    .line 783
    .line 784
    invoke-static/range {v14 .. v26}, Landroidx/compose/material3/SurfaceKt;->Surface-T9BRK9s(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 785
    .line 786
    .line 787
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 788
    .line 789
    .line 790
    move-result v2

    .line 791
    if-eqz v2, :cond_34

    .line 792
    .line 793
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 794
    .line 795
    .line 796
    :cond_34
    move-object v8, v0

    .line 797
    move-object v2, v5

    .line 798
    move-object/from16 v24, v6

    .line 799
    .line 800
    move-object v3, v7

    .line 801
    move-object v4, v9

    .line 802
    move-object v7, v15

    .line 803
    move/from16 v9, v20

    .line 804
    .line 805
    move/from16 v10, v21

    .line 806
    .line 807
    move-wide/from16 v5, v27

    .line 808
    .line 809
    :goto_1f
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 810
    .line 811
    .line 812
    move-result-object v14

    .line 813
    if-eqz v14, :cond_35

    .line 814
    .line 815
    new-instance v0, Landroidx/compose/material3/Tooltip_androidKt$RichTooltip$2;

    .line 816
    .line 817
    move/from16 v12, p12

    .line 818
    .line 819
    invoke-direct/range {v0 .. v13}, Landroidx/compose/material3/Tooltip_androidKt$RichTooltip$2;-><init>(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;JLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/RichTooltipColors;FFLs9/e;II)V

    .line 820
    .line 821
    .line 822
    invoke-interface {v14, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 823
    .line 824
    .line 825
    :cond_35
    return-void
.end method

.method public static final synthetic access$drawCaretWithPath-JKu-mZY(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/material3/CaretType;Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JJLandroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/draw/DrawResult;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/Tooltip_androidKt;->drawCaretWithPath-JKu-mZY(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/material3/CaretType;Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JJLandroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/draw/DrawResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final drawCaretWithPath-JKu-mZY(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/material3/CaretType;Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JJLandroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/draw/DrawResult;
    .locals 17
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p8

    .line 4
    .line 5
    invoke-static {}, Landroidx/compose/ui/graphics/AndroidPath_androidKt;->Path()Landroidx/compose/ui/graphics/Path;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v1, :cond_8

    .line 10
    .line 11
    invoke-static/range {p6 .. p7}, Landroidx/compose/ui/unit/DpSize;->getHeight-D9Ej5fM(J)F

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-interface {v0, v3}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-static/range {p6 .. p7}, Landroidx/compose/ui/unit/DpSize;->getWidth-D9Ej5fM(J)F

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    invoke-interface {v0, v4}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    move-object/from16 v5, p3

    .line 28
    .line 29
    iget v5, v5, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 30
    .line 31
    int-to-float v5, v5

    .line 32
    invoke-static {v5}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    invoke-interface {v0, v5}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    invoke-static {}, Landroidx/compose/material3/TooltipKt;->getSpacingBetweenTooltipAndAnchor()F

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    invoke-interface {v0, v6}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-static {v1}, Landroidx/compose/ui/layout/LayoutCoordinatesKt;->boundsInWindow(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/geometry/Rect;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {v6}, Landroidx/compose/ui/geometry/Rect;->getLeft()F

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    invoke-virtual {v6}, Landroidx/compose/ui/geometry/Rect;->getRight()F

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    invoke-virtual {v6}, Landroidx/compose/ui/geometry/Rect;->getTop()F

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    add-float v9, v8, v7

    .line 65
    .line 66
    const/4 v10, 0x2

    .line 67
    int-to-float v11, v10

    .line 68
    div-float/2addr v9, v11

    .line 69
    sub-float v12, v8, v7

    .line 70
    .line 71
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/draw/CacheDrawScope;->getSize-NH-jbRc()J

    .line 72
    .line 73
    .line 74
    move-result-wide v13

    .line 75
    invoke-static {v13, v14}, Landroidx/compose/ui/geometry/Size;->getWidth-impl(J)F

    .line 76
    .line 77
    .line 78
    move-result v13

    .line 79
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/draw/CacheDrawScope;->getSize-NH-jbRc()J

    .line 80
    .line 81
    .line 82
    move-result-wide v14

    .line 83
    invoke-static {v14, v15}, Landroidx/compose/ui/geometry/Size;->getHeight-impl(J)F

    .line 84
    .line 85
    .line 86
    move-result v14

    .line 87
    sub-float/2addr v6, v14

    .line 88
    int-to-float v0, v0

    .line 89
    sub-float/2addr v6, v0

    .line 90
    const/4 v0, 0x0

    .line 91
    cmpg-float v6, v6, v0

    .line 92
    .line 93
    if-gez v6, :cond_0

    .line 94
    .line 95
    const/4 v6, 0x1

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    const/4 v6, 0x0

    .line 98
    :goto_0
    if-eqz v6, :cond_1

    .line 99
    .line 100
    move v14, v0

    .line 101
    :cond_1
    sget-object v15, Landroidx/compose/material3/CaretType;->Plain:Landroidx/compose/material3/CaretType;

    .line 102
    .line 103
    move/from16 p2, v10

    .line 104
    .line 105
    move-object/from16 v10, p1

    .line 106
    .line 107
    if-ne v10, v15, :cond_3

    .line 108
    .line 109
    div-float v8, v13, v11

    .line 110
    .line 111
    add-float/2addr v8, v9

    .line 112
    int-to-float v5, v5

    .line 113
    cmpl-float v8, v8, v5

    .line 114
    .line 115
    if-lez v8, :cond_2

    .line 116
    .line 117
    sub-float/2addr v5, v9

    .line 118
    sub-float/2addr v13, v5

    .line 119
    invoke-static {v13, v14}, Landroidx/compose/ui/geometry/OffsetKt;->Offset(FF)J

    .line 120
    .line 121
    .line 122
    move-result-wide v7

    .line 123
    goto :goto_1

    .line 124
    :cond_2
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/draw/CacheDrawScope;->getSize-NH-jbRc()J

    .line 125
    .line 126
    .line 127
    move-result-wide v15

    .line 128
    invoke-static/range {v15 .. v16}, Landroidx/compose/ui/geometry/Size;->getWidth-impl(J)F

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    div-float/2addr v5, v11

    .line 133
    div-float/2addr v12, v11

    .line 134
    sub-float/2addr v5, v12

    .line 135
    sub-float/2addr v7, v5

    .line 136
    invoke-static {v7, v0}, Ljava/lang/Math;->max(FF)F

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    sub-float/2addr v9, v0

    .line 141
    invoke-static {v9, v14}, Landroidx/compose/ui/geometry/OffsetKt;->Offset(FF)J

    .line 142
    .line 143
    .line 144
    move-result-wide v7

    .line 145
    goto :goto_1

    .line 146
    :cond_3
    sub-float v10, v9, v7

    .line 147
    .line 148
    invoke-static {v10, v14}, Landroidx/compose/ui/geometry/OffsetKt;->Offset(FF)J

    .line 149
    .line 150
    .line 151
    move-result-wide v15

    .line 152
    add-float v10, v7, v13

    .line 153
    .line 154
    int-to-float v5, v5

    .line 155
    cmpl-float v10, v10, v5

    .line 156
    .line 157
    if-lez v10, :cond_6

    .line 158
    .line 159
    sub-float v10, v8, v13

    .line 160
    .line 161
    sub-float v15, v9, v10

    .line 162
    .line 163
    invoke-static {v15, v14}, Landroidx/compose/ui/geometry/OffsetKt;->Offset(FF)J

    .line 164
    .line 165
    .line 166
    move-result-wide v15

    .line 167
    cmpg-float v10, v10, v0

    .line 168
    .line 169
    if-gez v10, :cond_6

    .line 170
    .line 171
    div-float v10, v13, v11

    .line 172
    .line 173
    sub-float/2addr v7, v10

    .line 174
    div-float/2addr v12, v11

    .line 175
    add-float/2addr v7, v12

    .line 176
    cmpg-float v0, v7, v0

    .line 177
    .line 178
    if-gtz v0, :cond_4

    .line 179
    .line 180
    invoke-static {v9, v14}, Landroidx/compose/ui/geometry/OffsetKt;->Offset(FF)J

    .line 181
    .line 182
    .line 183
    move-result-wide v7

    .line 184
    goto :goto_1

    .line 185
    :cond_4
    add-float/2addr v8, v10

    .line 186
    sub-float/2addr v8, v12

    .line 187
    cmpl-float v0, v8, v5

    .line 188
    .line 189
    if-ltz v0, :cond_5

    .line 190
    .line 191
    sub-float/2addr v5, v9

    .line 192
    sub-float/2addr v13, v5

    .line 193
    invoke-static {v13, v14}, Landroidx/compose/ui/geometry/OffsetKt;->Offset(FF)J

    .line 194
    .line 195
    .line 196
    move-result-wide v7

    .line 197
    goto :goto_1

    .line 198
    :cond_5
    invoke-static {v10, v14}, Landroidx/compose/ui/geometry/OffsetKt;->Offset(FF)J

    .line 199
    .line 200
    .line 201
    move-result-wide v7

    .line 202
    goto :goto_1

    .line 203
    :cond_6
    move-wide v7, v15

    .line 204
    :goto_1
    if-eqz v6, :cond_7

    .line 205
    .line 206
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    invoke-interface {v2, v0, v5}, Landroidx/compose/ui/graphics/Path;->moveTo(FF)V

    .line 215
    .line 216
    .line 217
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    div-int/lit8 v4, v4, 0x2

    .line 222
    .line 223
    int-to-float v4, v4

    .line 224
    add-float/2addr v0, v4

    .line 225
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    invoke-interface {v2, v0, v5}, Landroidx/compose/ui/graphics/Path;->lineTo(FF)V

    .line 230
    .line 231
    .line 232
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    int-to-float v3, v3

    .line 241
    sub-float/2addr v5, v3

    .line 242
    invoke-interface {v2, v0, v5}, Landroidx/compose/ui/graphics/Path;->lineTo(FF)V

    .line 243
    .line 244
    .line 245
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    sub-float/2addr v0, v4

    .line 250
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    invoke-interface {v2, v0, v3}, Landroidx/compose/ui/graphics/Path;->lineTo(FF)V

    .line 255
    .line 256
    .line 257
    invoke-interface {v2}, Landroidx/compose/ui/graphics/Path;->close()V

    .line 258
    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_7
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    .line 266
    .line 267
    .line 268
    move-result v5

    .line 269
    invoke-interface {v2, v0, v5}, Landroidx/compose/ui/graphics/Path;->moveTo(FF)V

    .line 270
    .line 271
    .line 272
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    div-int/lit8 v4, v4, 0x2

    .line 277
    .line 278
    int-to-float v4, v4

    .line 279
    add-float/2addr v0, v4

    .line 280
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    .line 281
    .line 282
    .line 283
    move-result v5

    .line 284
    invoke-interface {v2, v0, v5}, Landroidx/compose/ui/graphics/Path;->lineTo(FF)V

    .line 285
    .line 286
    .line 287
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    int-to-float v3, v3

    .line 296
    add-float/2addr v5, v3

    .line 297
    invoke-interface {v2, v0, v5}, Landroidx/compose/ui/graphics/Path;->lineTo(FF)V

    .line 298
    .line 299
    .line 300
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    sub-float/2addr v0, v4

    .line 305
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    invoke-interface {v2, v0, v3}, Landroidx/compose/ui/graphics/Path;->lineTo(FF)V

    .line 310
    .line 311
    .line 312
    invoke-interface {v2}, Landroidx/compose/ui/graphics/Path;->close()V

    .line 313
    .line 314
    .line 315
    :cond_8
    :goto_2
    new-instance v0, Landroidx/compose/material3/Tooltip_androidKt$drawCaretWithPath$4;

    .line 316
    .line 317
    move-wide/from16 v3, p4

    .line 318
    .line 319
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/compose/material3/Tooltip_androidKt$drawCaretWithPath$4;-><init>(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/graphics/Path;J)V

    .line 320
    .line 321
    .line 322
    move-object/from16 v1, p0

    .line 323
    .line 324
    invoke-virtual {v1, v0}, Landroidx/compose/ui/draw/CacheDrawScope;->onDrawWithContent(Ls9/c;)Landroidx/compose/ui/draw/DrawResult;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    return-object v0
.end method
