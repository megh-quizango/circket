.class public final Landroidx/compose/material3/ScaffoldKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final FabSpacing:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput v0, Landroidx/compose/material3/ScaffoldKt;->FabSpacing:F

    .line 9
    .line 10
    return-void
.end method

.method public static final Scaffold-TvnljyQ(Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;Ls9/e;Ls9/e;IJJLandroidx/compose/foundation/layout/WindowInsets;Ls9/f;Landroidx/compose/runtime/Composer;II)V
    .locals 28
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[_][_][_][_][_]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
            "IJJ",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Ls9/f;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v13, p13

    .line 2
    .line 3
    move/from16 v14, p14

    .line 4
    .line 5
    const v0, -0x48b06cf1

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p12

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v14, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v3, v13, 0x6

    .line 19
    .line 20
    move v4, v3

    .line 21
    move-object/from16 v3, p0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v3, v13, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_2

    .line 27
    .line 28
    move-object/from16 v3, p0

    .line 29
    .line 30
    invoke-interface {v1, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    const/4 v4, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v4, 0x2

    .line 39
    :goto_0
    or-int/2addr v4, v13

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v3, p0

    .line 42
    .line 43
    move v4, v13

    .line 44
    :goto_1
    and-int/lit8 v5, v14, 0x2

    .line 45
    .line 46
    if-eqz v5, :cond_4

    .line 47
    .line 48
    or-int/lit8 v4, v4, 0x30

    .line 49
    .line 50
    :cond_3
    move-object/from16 v6, p1

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    and-int/lit8 v6, v13, 0x30

    .line 54
    .line 55
    if-nez v6, :cond_3

    .line 56
    .line 57
    move-object/from16 v6, p1

    .line 58
    .line 59
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_5

    .line 64
    .line 65
    const/16 v7, 0x20

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const/16 v7, 0x10

    .line 69
    .line 70
    :goto_2
    or-int/2addr v4, v7

    .line 71
    :goto_3
    and-int/lit8 v7, v14, 0x4

    .line 72
    .line 73
    if-eqz v7, :cond_7

    .line 74
    .line 75
    or-int/lit16 v4, v4, 0x180

    .line 76
    .line 77
    :cond_6
    move-object/from16 v8, p2

    .line 78
    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v8, v13, 0x180

    .line 81
    .line 82
    if-nez v8, :cond_6

    .line 83
    .line 84
    move-object/from16 v8, p2

    .line 85
    .line 86
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    if-eqz v9, :cond_8

    .line 91
    .line 92
    const/16 v9, 0x100

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v9, 0x80

    .line 96
    .line 97
    :goto_4
    or-int/2addr v4, v9

    .line 98
    :goto_5
    and-int/lit8 v9, v14, 0x8

    .line 99
    .line 100
    if-eqz v9, :cond_a

    .line 101
    .line 102
    or-int/lit16 v4, v4, 0xc00

    .line 103
    .line 104
    :cond_9
    move-object/from16 v10, p3

    .line 105
    .line 106
    goto :goto_7

    .line 107
    :cond_a
    and-int/lit16 v10, v13, 0xc00

    .line 108
    .line 109
    if-nez v10, :cond_9

    .line 110
    .line 111
    move-object/from16 v10, p3

    .line 112
    .line 113
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v11

    .line 117
    if-eqz v11, :cond_b

    .line 118
    .line 119
    const/16 v11, 0x800

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_b
    const/16 v11, 0x400

    .line 123
    .line 124
    :goto_6
    or-int/2addr v4, v11

    .line 125
    :goto_7
    and-int/lit8 v11, v14, 0x10

    .line 126
    .line 127
    if-eqz v11, :cond_d

    .line 128
    .line 129
    or-int/lit16 v4, v4, 0x6000

    .line 130
    .line 131
    :cond_c
    move-object/from16 v12, p4

    .line 132
    .line 133
    goto :goto_9

    .line 134
    :cond_d
    and-int/lit16 v12, v13, 0x6000

    .line 135
    .line 136
    if-nez v12, :cond_c

    .line 137
    .line 138
    move-object/from16 v12, p4

    .line 139
    .line 140
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v15

    .line 144
    if-eqz v15, :cond_e

    .line 145
    .line 146
    const/16 v15, 0x4000

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_e
    const/16 v15, 0x2000

    .line 150
    .line 151
    :goto_8
    or-int/2addr v4, v15

    .line 152
    :goto_9
    and-int/lit8 v15, v14, 0x20

    .line 153
    .line 154
    const/high16 v16, 0x30000

    .line 155
    .line 156
    if-eqz v15, :cond_f

    .line 157
    .line 158
    or-int v4, v4, v16

    .line 159
    .line 160
    move/from16 v0, p5

    .line 161
    .line 162
    goto :goto_b

    .line 163
    :cond_f
    and-int v16, v13, v16

    .line 164
    .line 165
    move/from16 v0, p5

    .line 166
    .line 167
    if-nez v16, :cond_11

    .line 168
    .line 169
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(I)Z

    .line 170
    .line 171
    .line 172
    move-result v17

    .line 173
    if-eqz v17, :cond_10

    .line 174
    .line 175
    const/high16 v17, 0x20000

    .line 176
    .line 177
    goto :goto_a

    .line 178
    :cond_10
    const/high16 v17, 0x10000

    .line 179
    .line 180
    :goto_a
    or-int v4, v4, v17

    .line 181
    .line 182
    :cond_11
    :goto_b
    const/high16 v17, 0x180000

    .line 183
    .line 184
    and-int v17, v13, v17

    .line 185
    .line 186
    if-nez v17, :cond_13

    .line 187
    .line 188
    and-int/lit8 v17, v14, 0x40

    .line 189
    .line 190
    move/from16 p12, v2

    .line 191
    .line 192
    move-wide/from16 v2, p6

    .line 193
    .line 194
    if-nez v17, :cond_12

    .line 195
    .line 196
    invoke-interface {v1, v2, v3}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 197
    .line 198
    .line 199
    move-result v17

    .line 200
    if-eqz v17, :cond_12

    .line 201
    .line 202
    const/high16 v17, 0x100000

    .line 203
    .line 204
    goto :goto_c

    .line 205
    :cond_12
    const/high16 v17, 0x80000

    .line 206
    .line 207
    :goto_c
    or-int v4, v4, v17

    .line 208
    .line 209
    goto :goto_d

    .line 210
    :cond_13
    move/from16 p12, v2

    .line 211
    .line 212
    move-wide/from16 v2, p6

    .line 213
    .line 214
    :goto_d
    const/high16 v17, 0xc00000

    .line 215
    .line 216
    and-int v18, v13, v17

    .line 217
    .line 218
    if-nez v18, :cond_15

    .line 219
    .line 220
    and-int/lit16 v0, v14, 0x80

    .line 221
    .line 222
    move-wide/from16 v2, p8

    .line 223
    .line 224
    if-nez v0, :cond_14

    .line 225
    .line 226
    invoke-interface {v1, v2, v3}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_14

    .line 231
    .line 232
    const/high16 v0, 0x800000

    .line 233
    .line 234
    goto :goto_e

    .line 235
    :cond_14
    const/high16 v0, 0x400000

    .line 236
    .line 237
    :goto_e
    or-int/2addr v4, v0

    .line 238
    goto :goto_f

    .line 239
    :cond_15
    move-wide/from16 v2, p8

    .line 240
    .line 241
    :goto_f
    const/high16 v0, 0x6000000

    .line 242
    .line 243
    and-int v18, v13, v0

    .line 244
    .line 245
    move/from16 v19, v0

    .line 246
    .line 247
    if-nez v18, :cond_18

    .line 248
    .line 249
    and-int/lit16 v0, v14, 0x100

    .line 250
    .line 251
    if-nez v0, :cond_16

    .line 252
    .line 253
    move-object/from16 v0, p10

    .line 254
    .line 255
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v20

    .line 259
    if-eqz v20, :cond_17

    .line 260
    .line 261
    const/high16 v20, 0x4000000

    .line 262
    .line 263
    goto :goto_10

    .line 264
    :cond_16
    move-object/from16 v0, p10

    .line 265
    .line 266
    :cond_17
    const/high16 v20, 0x2000000

    .line 267
    .line 268
    :goto_10
    or-int v4, v4, v20

    .line 269
    .line 270
    goto :goto_11

    .line 271
    :cond_18
    move-object/from16 v0, p10

    .line 272
    .line 273
    :goto_11
    and-int/lit16 v0, v14, 0x200

    .line 274
    .line 275
    const/high16 v20, 0x30000000

    .line 276
    .line 277
    if-eqz v0, :cond_1a

    .line 278
    .line 279
    or-int v4, v4, v20

    .line 280
    .line 281
    :cond_19
    move-object/from16 v0, p11

    .line 282
    .line 283
    goto :goto_13

    .line 284
    :cond_1a
    and-int v0, v13, v20

    .line 285
    .line 286
    if-nez v0, :cond_19

    .line 287
    .line 288
    move-object/from16 v0, p11

    .line 289
    .line 290
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v20

    .line 294
    if-eqz v20, :cond_1b

    .line 295
    .line 296
    const/high16 v20, 0x20000000

    .line 297
    .line 298
    goto :goto_12

    .line 299
    :cond_1b
    const/high16 v20, 0x10000000

    .line 300
    .line 301
    :goto_12
    or-int v4, v4, v20

    .line 302
    .line 303
    :goto_13
    const v20, 0x12492493

    .line 304
    .line 305
    .line 306
    and-int v0, v4, v20

    .line 307
    .line 308
    const v2, 0x12492492

    .line 309
    .line 310
    .line 311
    if-ne v0, v2, :cond_1d

    .line 312
    .line 313
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-nez v0, :cond_1c

    .line 318
    .line 319
    goto :goto_14

    .line 320
    :cond_1c
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 321
    .line 322
    .line 323
    move-object/from16 v11, p10

    .line 324
    .line 325
    move-object/from16 v25, v1

    .line 326
    .line 327
    move-object v2, v6

    .line 328
    move-object v3, v8

    .line 329
    move-object v4, v10

    .line 330
    move-object v5, v12

    .line 331
    move-object/from16 v1, p0

    .line 332
    .line 333
    move/from16 v6, p5

    .line 334
    .line 335
    move-wide/from16 v7, p6

    .line 336
    .line 337
    move-wide/from16 v9, p8

    .line 338
    .line 339
    goto/16 :goto_23

    .line 340
    .line 341
    :cond_1d
    :goto_14
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 342
    .line 343
    .line 344
    and-int/lit8 v0, v13, 0x1

    .line 345
    .line 346
    const v2, -0xe000001

    .line 347
    .line 348
    .line 349
    const v3, -0x1c00001

    .line 350
    .line 351
    .line 352
    const v20, -0x380001

    .line 353
    .line 354
    .line 355
    if-eqz v0, :cond_22

    .line 356
    .line 357
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    if-eqz v0, :cond_1e

    .line 362
    .line 363
    goto :goto_15

    .line 364
    :cond_1e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 365
    .line 366
    .line 367
    and-int/lit8 v0, v14, 0x40

    .line 368
    .line 369
    if-eqz v0, :cond_1f

    .line 370
    .line 371
    and-int v4, v4, v20

    .line 372
    .line 373
    :cond_1f
    and-int/lit16 v0, v14, 0x80

    .line 374
    .line 375
    if-eqz v0, :cond_20

    .line 376
    .line 377
    and-int/2addr v4, v3

    .line 378
    :cond_20
    and-int/lit16 v0, v14, 0x100

    .line 379
    .line 380
    if-eqz v0, :cond_21

    .line 381
    .line 382
    and-int/2addr v4, v2

    .line 383
    :cond_21
    move-object/from16 v0, p0

    .line 384
    .line 385
    move/from16 v9, p5

    .line 386
    .line 387
    move-wide/from16 v2, p6

    .line 388
    .line 389
    move-object/from16 v11, p10

    .line 390
    .line 391
    move-object v5, v6

    .line 392
    move-object v6, v8

    .line 393
    move-object v7, v10

    .line 394
    move-object v8, v12

    .line 395
    move/from16 v10, v19

    .line 396
    .line 397
    move-wide/from16 v19, p8

    .line 398
    .line 399
    goto/16 :goto_1f

    .line 400
    .line 401
    :cond_22
    :goto_15
    if-eqz p12, :cond_23

    .line 402
    .line 403
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 404
    .line 405
    goto :goto_16

    .line 406
    :cond_23
    move-object/from16 v0, p0

    .line 407
    .line 408
    :goto_16
    if-eqz v5, :cond_24

    .line 409
    .line 410
    sget-object v5, Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;

    .line 411
    .line 412
    invoke-virtual {v5}, Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;->getLambda-1$material3_release()Ls9/e;

    .line 413
    .line 414
    .line 415
    move-result-object v5

    .line 416
    goto :goto_17

    .line 417
    :cond_24
    move-object v5, v6

    .line 418
    :goto_17
    if-eqz v7, :cond_25

    .line 419
    .line 420
    sget-object v6, Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;

    .line 421
    .line 422
    invoke-virtual {v6}, Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;->getLambda-2$material3_release()Ls9/e;

    .line 423
    .line 424
    .line 425
    move-result-object v6

    .line 426
    goto :goto_18

    .line 427
    :cond_25
    move-object v6, v8

    .line 428
    :goto_18
    if-eqz v9, :cond_26

    .line 429
    .line 430
    sget-object v7, Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;

    .line 431
    .line 432
    invoke-virtual {v7}, Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;->getLambda-3$material3_release()Ls9/e;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    goto :goto_19

    .line 437
    :cond_26
    move-object v7, v10

    .line 438
    :goto_19
    if-eqz v11, :cond_27

    .line 439
    .line 440
    sget-object v8, Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;

    .line 441
    .line 442
    invoke-virtual {v8}, Landroidx/compose/material3/ComposableSingletons$ScaffoldKt;->getLambda-4$material3_release()Ls9/e;

    .line 443
    .line 444
    .line 445
    move-result-object v8

    .line 446
    goto :goto_1a

    .line 447
    :cond_27
    move-object v8, v12

    .line 448
    :goto_1a
    if-eqz v15, :cond_28

    .line 449
    .line 450
    sget-object v9, Landroidx/compose/material3/FabPosition;->Companion:Landroidx/compose/material3/FabPosition$Companion;

    .line 451
    .line 452
    invoke-virtual {v9}, Landroidx/compose/material3/FabPosition$Companion;->getEnd-ERTFSPs()I

    .line 453
    .line 454
    .line 455
    move-result v9

    .line 456
    goto :goto_1b

    .line 457
    :cond_28
    move/from16 v9, p5

    .line 458
    .line 459
    :goto_1b
    and-int/lit8 v10, v14, 0x40

    .line 460
    .line 461
    const/4 v11, 0x6

    .line 462
    if-eqz v10, :cond_29

    .line 463
    .line 464
    sget-object v10, Landroidx/compose/material3/MaterialTheme;->INSTANCE:Landroidx/compose/material3/MaterialTheme;

    .line 465
    .line 466
    invoke-virtual {v10, v1, v11}, Landroidx/compose/material3/MaterialTheme;->getColorScheme(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;

    .line 467
    .line 468
    .line 469
    move-result-object v10

    .line 470
    invoke-virtual {v10}, Landroidx/compose/material3/ColorScheme;->getBackground-0d7_KjU()J

    .line 471
    .line 472
    .line 473
    move-result-wide v21

    .line 474
    and-int v4, v4, v20

    .line 475
    .line 476
    move v10, v2

    .line 477
    move/from16 p12, v3

    .line 478
    .line 479
    move-wide/from16 v2, v21

    .line 480
    .line 481
    goto :goto_1c

    .line 482
    :cond_29
    move v10, v2

    .line 483
    move/from16 p12, v3

    .line 484
    .line 485
    move-wide/from16 v2, p6

    .line 486
    .line 487
    :goto_1c
    and-int/lit16 v12, v14, 0x80

    .line 488
    .line 489
    if-eqz v12, :cond_2a

    .line 490
    .line 491
    shr-int/lit8 v12, v4, 0x12

    .line 492
    .line 493
    and-int/lit8 v12, v12, 0xe

    .line 494
    .line 495
    invoke-static {v2, v3, v1, v12}, Landroidx/compose/material3/ColorSchemeKt;->contentColorFor-ek8zF_U(JLandroidx/compose/runtime/Composer;I)J

    .line 496
    .line 497
    .line 498
    move-result-wide v20

    .line 499
    and-int v4, v4, p12

    .line 500
    .line 501
    goto :goto_1d

    .line 502
    :cond_2a
    move-wide/from16 v20, p8

    .line 503
    .line 504
    :goto_1d
    and-int/lit16 v12, v14, 0x100

    .line 505
    .line 506
    if-eqz v12, :cond_2b

    .line 507
    .line 508
    sget-object v12, Landroidx/compose/material3/ScaffoldDefaults;->INSTANCE:Landroidx/compose/material3/ScaffoldDefaults;

    .line 509
    .line 510
    invoke-virtual {v12, v1, v11}, Landroidx/compose/material3/ScaffoldDefaults;->getContentWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 511
    .line 512
    .line 513
    move-result-object v11

    .line 514
    and-int/2addr v4, v10

    .line 515
    :goto_1e
    move/from16 v10, v19

    .line 516
    .line 517
    move-wide/from16 v19, v20

    .line 518
    .line 519
    goto :goto_1f

    .line 520
    :cond_2b
    move-object/from16 v11, p10

    .line 521
    .line 522
    goto :goto_1e

    .line 523
    :goto_1f
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 524
    .line 525
    .line 526
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 527
    .line 528
    .line 529
    move-result v12

    .line 530
    if-eqz v12, :cond_2c

    .line 531
    .line 532
    const/4 v12, -0x1

    .line 533
    const-string v15, "androidx.compose.material3.Scaffold (Scaffold.kt:94)"

    .line 534
    .line 535
    move/from16 p0, v10

    .line 536
    .line 537
    const v10, -0x48b06cf1

    .line 538
    .line 539
    .line 540
    invoke-static {v10, v4, v12, v15}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 541
    .line 542
    .line 543
    goto :goto_20

    .line 544
    :cond_2c
    move/from16 p0, v10

    .line 545
    .line 546
    :goto_20
    const/high16 v10, 0xe000000

    .line 547
    .line 548
    and-int/2addr v10, v4

    .line 549
    xor-int v10, v10, p0

    .line 550
    .line 551
    const/high16 v15, 0x4000000

    .line 552
    .line 553
    if-le v10, v15, :cond_2d

    .line 554
    .line 555
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 556
    .line 557
    .line 558
    move-result v16

    .line 559
    if-nez v16, :cond_2e

    .line 560
    .line 561
    :cond_2d
    and-int v12, v4, p0

    .line 562
    .line 563
    if-ne v12, v15, :cond_2f

    .line 564
    .line 565
    :cond_2e
    const/4 v12, 0x1

    .line 566
    goto :goto_21

    .line 567
    :cond_2f
    const/4 v12, 0x0

    .line 568
    :goto_21
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v15

    .line 572
    if-nez v12, :cond_30

    .line 573
    .line 574
    sget-object v12, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 575
    .line 576
    invoke-virtual {v12}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move-result-object v12

    .line 580
    if-ne v15, v12, :cond_31

    .line 581
    .line 582
    :cond_30
    new-instance v15, Landroidx/compose/material3/internal/MutableWindowInsets;

    .line 583
    .line 584
    invoke-direct {v15, v11}, Landroidx/compose/material3/internal/MutableWindowInsets;-><init>(Landroidx/compose/foundation/layout/WindowInsets;)V

    .line 585
    .line 586
    .line 587
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 588
    .line 589
    .line 590
    :cond_31
    check-cast v15, Landroidx/compose/material3/internal/MutableWindowInsets;

    .line 591
    .line 592
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    move-result v12

    .line 596
    move-wide/from16 p9, v2

    .line 597
    .line 598
    const/high16 v2, 0x4000000

    .line 599
    .line 600
    if-le v10, v2, :cond_32

    .line 601
    .line 602
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 603
    .line 604
    .line 605
    move-result v3

    .line 606
    if-nez v3, :cond_33

    .line 607
    .line 608
    :cond_32
    and-int v3, v4, p0

    .line 609
    .line 610
    if-ne v3, v2, :cond_34

    .line 611
    .line 612
    :cond_33
    const/4 v2, 0x1

    .line 613
    goto :goto_22

    .line 614
    :cond_34
    const/4 v2, 0x0

    .line 615
    :goto_22
    or-int/2addr v2, v12

    .line 616
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v3

    .line 620
    if-nez v2, :cond_35

    .line 621
    .line 622
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 623
    .line 624
    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 625
    .line 626
    .line 627
    move-result-object v2

    .line 628
    if-ne v3, v2, :cond_36

    .line 629
    .line 630
    :cond_35
    new-instance v3, Landroidx/compose/material3/ScaffoldKt$Scaffold$1$1;

    .line 631
    .line 632
    invoke-direct {v3, v15, v11}, Landroidx/compose/material3/ScaffoldKt$Scaffold$1$1;-><init>(Landroidx/compose/material3/internal/MutableWindowInsets;Landroidx/compose/foundation/layout/WindowInsets;)V

    .line 633
    .line 634
    .line 635
    invoke-interface {v1, v3}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 636
    .line 637
    .line 638
    :cond_36
    check-cast v3, Ls9/c;

    .line 639
    .line 640
    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/WindowInsetsPaddingKt;->onConsumedWindowInsetsChanged(Landroidx/compose/ui/Modifier;Ls9/c;)Landroidx/compose/ui/Modifier;

    .line 641
    .line 642
    .line 643
    move-result-object v2

    .line 644
    new-instance v3, Landroidx/compose/material3/ScaffoldKt$Scaffold$2;

    .line 645
    .line 646
    move-object/from16 p3, p11

    .line 647
    .line 648
    move-object/from16 p0, v3

    .line 649
    .line 650
    move-object/from16 p2, v5

    .line 651
    .line 652
    move-object/from16 p7, v6

    .line 653
    .line 654
    move-object/from16 p4, v7

    .line 655
    .line 656
    move-object/from16 p5, v8

    .line 657
    .line 658
    move/from16 p1, v9

    .line 659
    .line 660
    move-object/from16 p6, v15

    .line 661
    .line 662
    invoke-direct/range {p0 .. p7}, Landroidx/compose/material3/ScaffoldKt$Scaffold$2;-><init>(ILs9/e;Ls9/f;Ls9/e;Ls9/e;Landroidx/compose/material3/internal/MutableWindowInsets;Ls9/e;)V

    .line 663
    .line 664
    .line 665
    const/16 v10, 0x36

    .line 666
    .line 667
    const v12, -0x75f846d6

    .line 668
    .line 669
    .line 670
    const/4 v15, 0x1

    .line 671
    invoke-static {v12, v15, v3, v1, v10}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 672
    .line 673
    .line 674
    move-result-object v24

    .line 675
    shr-int/lit8 v3, v4, 0xc

    .line 676
    .line 677
    and-int/lit16 v4, v3, 0x380

    .line 678
    .line 679
    or-int v4, v4, v17

    .line 680
    .line 681
    and-int/lit16 v3, v3, 0x1c00

    .line 682
    .line 683
    or-int v26, v4, v3

    .line 684
    .line 685
    const/16 v27, 0x72

    .line 686
    .line 687
    const/16 v16, 0x0

    .line 688
    .line 689
    const/16 v21, 0x0

    .line 690
    .line 691
    const/16 v22, 0x0

    .line 692
    .line 693
    const/16 v23, 0x0

    .line 694
    .line 695
    move-wide/from16 v17, p9

    .line 696
    .line 697
    move-object/from16 v25, v1

    .line 698
    .line 699
    move-object v15, v2

    .line 700
    invoke-static/range {v15 .. v27}, Landroidx/compose/material3/SurfaceKt;->Surface-T9BRK9s(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 701
    .line 702
    .line 703
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 704
    .line 705
    .line 706
    move-result v1

    .line 707
    if-eqz v1, :cond_37

    .line 708
    .line 709
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 710
    .line 711
    .line 712
    :cond_37
    move-object v1, v0

    .line 713
    move-object v2, v5

    .line 714
    move-object v3, v6

    .line 715
    move-object v4, v7

    .line 716
    move-object v5, v8

    .line 717
    move v6, v9

    .line 718
    move-wide/from16 v7, v17

    .line 719
    .line 720
    move-wide/from16 v9, v19

    .line 721
    .line 722
    :goto_23
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 723
    .line 724
    .line 725
    move-result-object v15

    .line 726
    if-eqz v15, :cond_38

    .line 727
    .line 728
    new-instance v0, Landroidx/compose/material3/ScaffoldKt$Scaffold$3;

    .line 729
    .line 730
    move-object/from16 v12, p11

    .line 731
    .line 732
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material3/ScaffoldKt$Scaffold$3;-><init>(Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;Ls9/e;Ls9/e;IJJLandroidx/compose/foundation/layout/WindowInsets;Ls9/f;II)V

    .line 733
    .line 734
    .line 735
    invoke-interface {v15, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 736
    .line 737
    .line 738
    :cond_38
    return-void
.end method

.method private static final ScaffoldLayout-FMILGgc(ILs9/e;Ls9/f;Ls9/e;Ls9/e;Landroidx/compose/foundation/layout/WindowInsets;Ls9/e;Landroidx/compose/runtime/Composer;I)V
    .locals 18
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[_][_][_][_][_]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ls9/e;",
            "Ls9/f;",
            "Ls9/e;",
            "Ls9/e;",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "I)V"
        }
    .end annotation

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const v0, -0x3a252186

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p7

    .line 7
    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, v8, 0x6

    .line 13
    .line 14
    move/from16 v13, p0

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(I)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v8

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v8

    .line 30
    :goto_1
    and-int/lit8 v4, v8, 0x30

    .line 31
    .line 32
    const/16 v5, 0x20

    .line 33
    .line 34
    move-object/from16 v10, p1

    .line 35
    .line 36
    if-nez v4, :cond_3

    .line 37
    .line 38
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    move v4, v5

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v4, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v2, v4

    .line 49
    :cond_3
    and-int/lit16 v4, v8, 0x180

    .line 50
    .line 51
    if-nez v4, :cond_5

    .line 52
    .line 53
    move-object/from16 v4, p2

    .line 54
    .line 55
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_4

    .line 60
    .line 61
    const/16 v7, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v7, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v2, v7

    .line 67
    goto :goto_4

    .line 68
    :cond_5
    move-object/from16 v4, p2

    .line 69
    .line 70
    :goto_4
    and-int/lit16 v7, v8, 0xc00

    .line 71
    .line 72
    const/16 v9, 0x800

    .line 73
    .line 74
    move-object/from16 v11, p3

    .line 75
    .line 76
    if-nez v7, :cond_7

    .line 77
    .line 78
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-eqz v7, :cond_6

    .line 83
    .line 84
    move v7, v9

    .line 85
    goto :goto_5

    .line 86
    :cond_6
    const/16 v7, 0x400

    .line 87
    .line 88
    :goto_5
    or-int/2addr v2, v7

    .line 89
    :cond_7
    and-int/lit16 v7, v8, 0x6000

    .line 90
    .line 91
    if-nez v7, :cond_9

    .line 92
    .line 93
    move-object/from16 v7, p4

    .line 94
    .line 95
    invoke-interface {v1, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v14

    .line 99
    if-eqz v14, :cond_8

    .line 100
    .line 101
    const/16 v14, 0x4000

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_8
    const/16 v14, 0x2000

    .line 105
    .line 106
    :goto_6
    or-int/2addr v2, v14

    .line 107
    goto :goto_7

    .line 108
    :cond_9
    move-object/from16 v7, p4

    .line 109
    .line 110
    :goto_7
    const/high16 v14, 0x30000

    .line 111
    .line 112
    and-int/2addr v14, v8

    .line 113
    const/high16 v15, 0x20000

    .line 114
    .line 115
    if-nez v14, :cond_b

    .line 116
    .line 117
    move-object/from16 v14, p5

    .line 118
    .line 119
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v16

    .line 123
    if-eqz v16, :cond_a

    .line 124
    .line 125
    move/from16 v16, v15

    .line 126
    .line 127
    goto :goto_8

    .line 128
    :cond_a
    const/high16 v16, 0x10000

    .line 129
    .line 130
    :goto_8
    or-int v2, v2, v16

    .line 131
    .line 132
    goto :goto_9

    .line 133
    :cond_b
    move-object/from16 v14, p5

    .line 134
    .line 135
    :goto_9
    const/high16 v16, 0x180000

    .line 136
    .line 137
    and-int v16, v8, v16

    .line 138
    .line 139
    move-object/from16 v6, p6

    .line 140
    .line 141
    if-nez v16, :cond_d

    .line 142
    .line 143
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v17

    .line 147
    if-eqz v17, :cond_c

    .line 148
    .line 149
    const/high16 v17, 0x100000

    .line 150
    .line 151
    goto :goto_a

    .line 152
    :cond_c
    const/high16 v17, 0x80000

    .line 153
    .line 154
    :goto_a
    or-int v2, v2, v17

    .line 155
    .line 156
    :cond_d
    const v17, 0x92493

    .line 157
    .line 158
    .line 159
    and-int v3, v2, v17

    .line 160
    .line 161
    const v12, 0x92492

    .line 162
    .line 163
    .line 164
    if-ne v3, v12, :cond_f

    .line 165
    .line 166
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    if-nez v3, :cond_e

    .line 171
    .line 172
    goto :goto_b

    .line 173
    :cond_e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 174
    .line 175
    .line 176
    goto/16 :goto_15

    .line 177
    .line 178
    :cond_f
    :goto_b
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_10

    .line 183
    .line 184
    const/4 v3, -0x1

    .line 185
    const-string v12, "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:138)"

    .line 186
    .line 187
    invoke-static {v0, v2, v3, v12}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 188
    .line 189
    .line 190
    :cond_10
    and-int/lit8 v0, v2, 0x70

    .line 191
    .line 192
    const/4 v3, 0x0

    .line 193
    const/4 v12, 0x1

    .line 194
    if-ne v0, v5, :cond_11

    .line 195
    .line 196
    move v0, v12

    .line 197
    goto :goto_c

    .line 198
    :cond_11
    move v0, v3

    .line 199
    :goto_c
    and-int/lit16 v5, v2, 0x1c00

    .line 200
    .line 201
    if-ne v5, v9, :cond_12

    .line 202
    .line 203
    move v5, v12

    .line 204
    goto :goto_d

    .line 205
    :cond_12
    move v5, v3

    .line 206
    :goto_d
    or-int/2addr v0, v5

    .line 207
    const/high16 v5, 0x70000

    .line 208
    .line 209
    and-int/2addr v5, v2

    .line 210
    if-ne v5, v15, :cond_13

    .line 211
    .line 212
    move v5, v12

    .line 213
    goto :goto_e

    .line 214
    :cond_13
    move v5, v3

    .line 215
    :goto_e
    or-int/2addr v0, v5

    .line 216
    const v5, 0xe000

    .line 217
    .line 218
    .line 219
    and-int/2addr v5, v2

    .line 220
    const/16 v9, 0x4000

    .line 221
    .line 222
    if-ne v5, v9, :cond_14

    .line 223
    .line 224
    move v5, v12

    .line 225
    goto :goto_f

    .line 226
    :cond_14
    move v5, v3

    .line 227
    :goto_f
    or-int/2addr v0, v5

    .line 228
    and-int/lit8 v5, v2, 0xe

    .line 229
    .line 230
    const/4 v9, 0x4

    .line 231
    if-ne v5, v9, :cond_15

    .line 232
    .line 233
    move v5, v12

    .line 234
    goto :goto_10

    .line 235
    :cond_15
    move v5, v3

    .line 236
    :goto_10
    or-int/2addr v0, v5

    .line 237
    const/high16 v5, 0x380000

    .line 238
    .line 239
    and-int/2addr v5, v2

    .line 240
    const/high16 v9, 0x100000

    .line 241
    .line 242
    if-ne v5, v9, :cond_16

    .line 243
    .line 244
    move v5, v12

    .line 245
    goto :goto_11

    .line 246
    :cond_16
    move v5, v3

    .line 247
    :goto_11
    or-int/2addr v0, v5

    .line 248
    and-int/lit16 v2, v2, 0x380

    .line 249
    .line 250
    const/16 v5, 0x100

    .line 251
    .line 252
    if-ne v2, v5, :cond_17

    .line 253
    .line 254
    move v2, v12

    .line 255
    goto :goto_12

    .line 256
    :cond_17
    move v2, v3

    .line 257
    :goto_12
    or-int/2addr v0, v2

    .line 258
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    if-nez v0, :cond_19

    .line 263
    .line 264
    sget-object v0, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 265
    .line 266
    invoke-virtual {v0}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    if-ne v2, v0, :cond_18

    .line 271
    .line 272
    goto :goto_13

    .line 273
    :cond_18
    move v0, v12

    .line 274
    goto :goto_14

    .line 275
    :cond_19
    :goto_13
    new-instance v9, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;

    .line 276
    .line 277
    move-object/from16 v16, v4

    .line 278
    .line 279
    move-object v15, v6

    .line 280
    move v0, v12

    .line 281
    move-object v12, v7

    .line 282
    invoke-direct/range {v9 .. v16}, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;-><init>(Ls9/e;Ls9/e;Ls9/e;ILandroidx/compose/foundation/layout/WindowInsets;Ls9/e;Ls9/f;)V

    .line 283
    .line 284
    .line 285
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    move-object v2, v9

    .line 289
    :goto_14
    check-cast v2, Ls9/e;

    .line 290
    .line 291
    const/4 v4, 0x0

    .line 292
    invoke-static {v4, v2, v1, v3, v0}, Landroidx/compose/ui/layout/SubcomposeLayoutKt;->SubcomposeLayout(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 293
    .line 294
    .line 295
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    if-eqz v0, :cond_1a

    .line 300
    .line 301
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 302
    .line 303
    .line 304
    :cond_1a
    :goto_15
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 305
    .line 306
    .line 307
    move-result-object v9

    .line 308
    if-eqz v9, :cond_1b

    .line 309
    .line 310
    new-instance v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$2;

    .line 311
    .line 312
    move/from16 v1, p0

    .line 313
    .line 314
    move-object/from16 v2, p1

    .line 315
    .line 316
    move-object/from16 v3, p2

    .line 317
    .line 318
    move-object/from16 v4, p3

    .line 319
    .line 320
    move-object/from16 v5, p4

    .line 321
    .line 322
    move-object/from16 v6, p5

    .line 323
    .line 324
    move-object/from16 v7, p6

    .line 325
    .line 326
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$2;-><init>(ILs9/e;Ls9/f;Ls9/e;Ls9/e;Landroidx/compose/foundation/layout/WindowInsets;Ls9/e;I)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v9, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 330
    .line 331
    .line 332
    :cond_1b
    return-void
.end method

.method public static final synthetic access$ScaffoldLayout-FMILGgc(ILs9/e;Ls9/f;Ls9/e;Ls9/e;Landroidx/compose/foundation/layout/WindowInsets;Ls9/e;Landroidx/compose/runtime/Composer;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/ScaffoldKt;->ScaffoldLayout-FMILGgc(ILs9/e;Ls9/f;Ls9/e;Ls9/e;Landroidx/compose/foundation/layout/WindowInsets;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getFabSpacing$p()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ScaffoldKt;->FabSpacing:F

    .line 2
    .line 3
    return v0
.end method
