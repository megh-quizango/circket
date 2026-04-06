.class public final Landroidx/compose/foundation/text/BasicSecureTextFieldKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final DefaultObfuscationCharacter:C = '\u2022'

.field private static final LAST_TYPED_CHARACTER_REVEAL_DURATION_MILLIS:J = 0x5dcL


# direct methods
.method public static final BasicSecureTextField-Jb9bMDk(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Ls9/e;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/TextFieldDecorator;ICLandroidx/compose/runtime/Composer;III)V
    .locals 32
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[_]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/TextFieldState;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Landroidx/compose/foundation/text/input/InputTransformation;",
            "Landroidx/compose/ui/text/TextStyle;",
            "Landroidx/compose/foundation/text/KeyboardOptions;",
            "Landroidx/compose/foundation/text/input/KeyboardActionHandler;",
            "Ls9/e;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Landroidx/compose/ui/graphics/Brush;",
            "Landroidx/compose/foundation/text/input/TextFieldDecorator;",
            "IC",
            "Landroidx/compose/runtime/Composer;",
            "III)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p10

    .line 2
    .line 3
    move/from16 v14, p14

    .line 4
    .line 5
    move/from16 v15, p15

    .line 6
    .line 7
    move/from16 v1, p16

    .line 8
    .line 9
    const v2, 0x5367ca89

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p13

    .line 13
    .line 14
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    and-int/lit8 v4, v1, 0x1

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    or-int/lit8 v4, v14, 0x6

    .line 23
    .line 24
    move v7, v4

    .line 25
    move-object/from16 v4, p0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    and-int/lit8 v4, v14, 0x6

    .line 29
    .line 30
    if-nez v4, :cond_2

    .line 31
    .line 32
    move-object/from16 v4, p0

    .line 33
    .line 34
    invoke-interface {v3, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    if-eqz v7, :cond_1

    .line 39
    .line 40
    const/4 v7, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v7, 0x2

    .line 43
    :goto_0
    or-int/2addr v7, v14

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move-object/from16 v4, p0

    .line 46
    .line 47
    move v7, v14

    .line 48
    :goto_1
    and-int/lit8 v8, v1, 0x2

    .line 49
    .line 50
    if-eqz v8, :cond_4

    .line 51
    .line 52
    or-int/lit8 v7, v7, 0x30

    .line 53
    .line 54
    :cond_3
    move-object/from16 v11, p1

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    and-int/lit8 v11, v14, 0x30

    .line 58
    .line 59
    if-nez v11, :cond_3

    .line 60
    .line 61
    move-object/from16 v11, p1

    .line 62
    .line 63
    invoke-interface {v3, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v12

    .line 67
    if-eqz v12, :cond_5

    .line 68
    .line 69
    const/16 v12, 0x20

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_5
    const/16 v12, 0x10

    .line 73
    .line 74
    :goto_2
    or-int/2addr v7, v12

    .line 75
    :goto_3
    and-int/lit8 v12, v1, 0x4

    .line 76
    .line 77
    const/16 v16, 0x100

    .line 78
    .line 79
    if-eqz v12, :cond_7

    .line 80
    .line 81
    or-int/lit16 v7, v7, 0x180

    .line 82
    .line 83
    :cond_6
    move/from16 v5, p2

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_7
    and-int/lit16 v5, v14, 0x180

    .line 87
    .line 88
    if-nez v5, :cond_6

    .line 89
    .line 90
    move/from16 v5, p2

    .line 91
    .line 92
    invoke-interface {v3, v5}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 93
    .line 94
    .line 95
    move-result v17

    .line 96
    if-eqz v17, :cond_8

    .line 97
    .line 98
    move/from16 v17, v16

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_8
    const/16 v17, 0x80

    .line 102
    .line 103
    :goto_4
    or-int v7, v7, v17

    .line 104
    .line 105
    :goto_5
    and-int/lit8 v17, v1, 0x8

    .line 106
    .line 107
    if-eqz v17, :cond_a

    .line 108
    .line 109
    or-int/lit16 v7, v7, 0xc00

    .line 110
    .line 111
    :cond_9
    move-object/from16 v6, p3

    .line 112
    .line 113
    goto :goto_7

    .line 114
    :cond_a
    and-int/lit16 v6, v14, 0xc00

    .line 115
    .line 116
    if-nez v6, :cond_9

    .line 117
    .line 118
    move-object/from16 v6, p3

    .line 119
    .line 120
    invoke-interface {v3, v6}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v19

    .line 124
    if-eqz v19, :cond_b

    .line 125
    .line 126
    const/16 v19, 0x800

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :cond_b
    const/16 v19, 0x400

    .line 130
    .line 131
    :goto_6
    or-int v7, v7, v19

    .line 132
    .line 133
    :goto_7
    and-int/lit8 v19, v1, 0x10

    .line 134
    .line 135
    if-eqz v19, :cond_d

    .line 136
    .line 137
    or-int/lit16 v7, v7, 0x6000

    .line 138
    .line 139
    :cond_c
    move-object/from16 v9, p4

    .line 140
    .line 141
    goto :goto_9

    .line 142
    :cond_d
    and-int/lit16 v9, v14, 0x6000

    .line 143
    .line 144
    if-nez v9, :cond_c

    .line 145
    .line 146
    move-object/from16 v9, p4

    .line 147
    .line 148
    invoke-interface {v3, v9}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v21

    .line 152
    if-eqz v21, :cond_e

    .line 153
    .line 154
    const/16 v21, 0x4000

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_e
    const/16 v21, 0x2000

    .line 158
    .line 159
    :goto_8
    or-int v7, v7, v21

    .line 160
    .line 161
    :goto_9
    and-int/lit8 v21, v1, 0x20

    .line 162
    .line 163
    const/high16 v22, 0x30000

    .line 164
    .line 165
    if-eqz v21, :cond_f

    .line 166
    .line 167
    or-int v7, v7, v22

    .line 168
    .line 169
    move-object/from16 v13, p5

    .line 170
    .line 171
    goto :goto_b

    .line 172
    :cond_f
    and-int v22, v14, v22

    .line 173
    .line 174
    move-object/from16 v13, p5

    .line 175
    .line 176
    if-nez v22, :cond_11

    .line 177
    .line 178
    invoke-interface {v3, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v23

    .line 182
    if-eqz v23, :cond_10

    .line 183
    .line 184
    const/high16 v23, 0x20000

    .line 185
    .line 186
    goto :goto_a

    .line 187
    :cond_10
    const/high16 v23, 0x10000

    .line 188
    .line 189
    :goto_a
    or-int v7, v7, v23

    .line 190
    .line 191
    :cond_11
    :goto_b
    and-int/lit8 v23, v1, 0x40

    .line 192
    .line 193
    const/high16 v24, 0x180000

    .line 194
    .line 195
    if-eqz v23, :cond_12

    .line 196
    .line 197
    or-int v7, v7, v24

    .line 198
    .line 199
    move-object/from16 v10, p6

    .line 200
    .line 201
    goto :goto_d

    .line 202
    :cond_12
    and-int v24, v14, v24

    .line 203
    .line 204
    move-object/from16 v10, p6

    .line 205
    .line 206
    if-nez v24, :cond_14

    .line 207
    .line 208
    invoke-interface {v3, v10}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v25

    .line 212
    if-eqz v25, :cond_13

    .line 213
    .line 214
    const/high16 v25, 0x100000

    .line 215
    .line 216
    goto :goto_c

    .line 217
    :cond_13
    const/high16 v25, 0x80000

    .line 218
    .line 219
    :goto_c
    or-int v7, v7, v25

    .line 220
    .line 221
    :cond_14
    :goto_d
    and-int/lit16 v2, v1, 0x80

    .line 222
    .line 223
    const/high16 v26, 0xc00000

    .line 224
    .line 225
    if-eqz v2, :cond_16

    .line 226
    .line 227
    or-int v7, v7, v26

    .line 228
    .line 229
    :cond_15
    move/from16 v26, v2

    .line 230
    .line 231
    move-object/from16 v2, p7

    .line 232
    .line 233
    goto :goto_f

    .line 234
    :cond_16
    and-int v26, v14, v26

    .line 235
    .line 236
    if-nez v26, :cond_15

    .line 237
    .line 238
    move/from16 v26, v2

    .line 239
    .line 240
    move-object/from16 v2, p7

    .line 241
    .line 242
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v27

    .line 246
    if-eqz v27, :cond_17

    .line 247
    .line 248
    const/high16 v27, 0x800000

    .line 249
    .line 250
    goto :goto_e

    .line 251
    :cond_17
    const/high16 v27, 0x400000

    .line 252
    .line 253
    :goto_e
    or-int v7, v7, v27

    .line 254
    .line 255
    :goto_f
    and-int/lit16 v2, v1, 0x100

    .line 256
    .line 257
    const/high16 v27, 0x6000000

    .line 258
    .line 259
    if-eqz v2, :cond_19

    .line 260
    .line 261
    or-int v7, v7, v27

    .line 262
    .line 263
    :cond_18
    move/from16 v27, v2

    .line 264
    .line 265
    move-object/from16 v2, p8

    .line 266
    .line 267
    goto :goto_11

    .line 268
    :cond_19
    and-int v27, v14, v27

    .line 269
    .line 270
    if-nez v27, :cond_18

    .line 271
    .line 272
    move/from16 v27, v2

    .line 273
    .line 274
    move-object/from16 v2, p8

    .line 275
    .line 276
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v28

    .line 280
    if-eqz v28, :cond_1a

    .line 281
    .line 282
    const/high16 v28, 0x4000000

    .line 283
    .line 284
    goto :goto_10

    .line 285
    :cond_1a
    const/high16 v28, 0x2000000

    .line 286
    .line 287
    :goto_10
    or-int v7, v7, v28

    .line 288
    .line 289
    :goto_11
    and-int/lit16 v2, v1, 0x200

    .line 290
    .line 291
    const/high16 v28, 0x30000000

    .line 292
    .line 293
    if-eqz v2, :cond_1c

    .line 294
    .line 295
    or-int v7, v7, v28

    .line 296
    .line 297
    :cond_1b
    move/from16 v28, v2

    .line 298
    .line 299
    move-object/from16 v2, p9

    .line 300
    .line 301
    goto :goto_13

    .line 302
    :cond_1c
    and-int v28, v14, v28

    .line 303
    .line 304
    if-nez v28, :cond_1b

    .line 305
    .line 306
    move/from16 v28, v2

    .line 307
    .line 308
    move-object/from16 v2, p9

    .line 309
    .line 310
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v29

    .line 314
    if-eqz v29, :cond_1d

    .line 315
    .line 316
    const/high16 v29, 0x20000000

    .line 317
    .line 318
    goto :goto_12

    .line 319
    :cond_1d
    const/high16 v29, 0x10000000

    .line 320
    .line 321
    :goto_12
    or-int v7, v7, v29

    .line 322
    .line 323
    :goto_13
    and-int/lit16 v2, v1, 0x400

    .line 324
    .line 325
    if-eqz v2, :cond_1e

    .line 326
    .line 327
    or-int/lit8 v18, v15, 0x6

    .line 328
    .line 329
    goto :goto_16

    .line 330
    :cond_1e
    and-int/lit8 v29, v15, 0x6

    .line 331
    .line 332
    if-nez v29, :cond_21

    .line 333
    .line 334
    and-int/lit8 v29, v15, 0x8

    .line 335
    .line 336
    if-nez v29, :cond_1f

    .line 337
    .line 338
    invoke-interface {v3, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v29

    .line 342
    goto :goto_14

    .line 343
    :cond_1f
    invoke-interface {v3, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v29

    .line 347
    :goto_14
    if-eqz v29, :cond_20

    .line 348
    .line 349
    const/16 v18, 0x4

    .line 350
    .line 351
    goto :goto_15

    .line 352
    :cond_20
    const/16 v18, 0x2

    .line 353
    .line 354
    :goto_15
    or-int v18, v15, v18

    .line 355
    .line 356
    goto :goto_16

    .line 357
    :cond_21
    move/from16 v18, v15

    .line 358
    .line 359
    :goto_16
    and-int/lit16 v0, v1, 0x800

    .line 360
    .line 361
    if-eqz v0, :cond_22

    .line 362
    .line 363
    or-int/lit8 v18, v18, 0x30

    .line 364
    .line 365
    move/from16 v29, v0

    .line 366
    .line 367
    :goto_17
    move/from16 v0, v18

    .line 368
    .line 369
    goto :goto_19

    .line 370
    :cond_22
    and-int/lit8 v29, v15, 0x30

    .line 371
    .line 372
    if-nez v29, :cond_24

    .line 373
    .line 374
    move/from16 v29, v0

    .line 375
    .line 376
    move/from16 v0, p11

    .line 377
    .line 378
    invoke-interface {v3, v0}, Landroidx/compose/runtime/Composer;->changed(I)Z

    .line 379
    .line 380
    .line 381
    move-result v30

    .line 382
    if-eqz v30, :cond_23

    .line 383
    .line 384
    const/16 v20, 0x20

    .line 385
    .line 386
    goto :goto_18

    .line 387
    :cond_23
    const/16 v20, 0x10

    .line 388
    .line 389
    :goto_18
    or-int v18, v18, v20

    .line 390
    .line 391
    goto :goto_17

    .line 392
    :cond_24
    move/from16 v29, v0

    .line 393
    .line 394
    move/from16 v0, p11

    .line 395
    .line 396
    goto :goto_17

    .line 397
    :goto_19
    move/from16 v18, v2

    .line 398
    .line 399
    and-int/lit16 v2, v1, 0x1000

    .line 400
    .line 401
    if-eqz v2, :cond_25

    .line 402
    .line 403
    or-int/lit16 v0, v0, 0x180

    .line 404
    .line 405
    goto :goto_1b

    .line 406
    :cond_25
    move/from16 v20, v0

    .line 407
    .line 408
    and-int/lit16 v0, v15, 0x180

    .line 409
    .line 410
    if-nez v0, :cond_27

    .line 411
    .line 412
    move/from16 v0, p12

    .line 413
    .line 414
    invoke-interface {v3, v0}, Landroidx/compose/runtime/Composer;->changed(C)Z

    .line 415
    .line 416
    .line 417
    move-result v30

    .line 418
    if-eqz v30, :cond_26

    .line 419
    .line 420
    goto :goto_1a

    .line 421
    :cond_26
    const/16 v16, 0x80

    .line 422
    .line 423
    :goto_1a
    or-int v16, v20, v16

    .line 424
    .line 425
    move/from16 v0, v16

    .line 426
    .line 427
    goto :goto_1b

    .line 428
    :cond_27
    move/from16 v0, p12

    .line 429
    .line 430
    move/from16 v0, v20

    .line 431
    .line 432
    :goto_1b
    const v16, 0x12492493

    .line 433
    .line 434
    .line 435
    and-int v1, v7, v16

    .line 436
    .line 437
    move/from16 v16, v2

    .line 438
    .line 439
    const v2, 0x12492492

    .line 440
    .line 441
    .line 442
    if-ne v1, v2, :cond_29

    .line 443
    .line 444
    and-int/lit16 v1, v0, 0x93

    .line 445
    .line 446
    const/16 v2, 0x92

    .line 447
    .line 448
    if-ne v1, v2, :cond_29

    .line 449
    .line 450
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 451
    .line 452
    .line 453
    move-result v1

    .line 454
    if-nez v1, :cond_28

    .line 455
    .line 456
    goto :goto_1c

    .line 457
    :cond_28
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 458
    .line 459
    .line 460
    move-object/from16 v8, p7

    .line 461
    .line 462
    move/from16 v12, p11

    .line 463
    .line 464
    move-object v0, v3

    .line 465
    move v3, v5

    .line 466
    move-object v4, v6

    .line 467
    move-object v5, v9

    .line 468
    move-object v7, v10

    .line 469
    move-object v2, v11

    .line 470
    move-object v6, v13

    .line 471
    move-object/from16 v9, p8

    .line 472
    .line 473
    move-object/from16 v10, p9

    .line 474
    .line 475
    move-object/from16 v11, p10

    .line 476
    .line 477
    move/from16 v13, p12

    .line 478
    .line 479
    goto/16 :goto_29

    .line 480
    .line 481
    :cond_29
    :goto_1c
    if-eqz v8, :cond_2a

    .line 482
    .line 483
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 484
    .line 485
    goto :goto_1d

    .line 486
    :cond_2a
    move-object v1, v11

    .line 487
    :goto_1d
    if-eqz v12, :cond_2b

    .line 488
    .line 489
    const/4 v5, 0x1

    .line 490
    :cond_2b
    const/4 v8, 0x0

    .line 491
    if-eqz v17, :cond_2c

    .line 492
    .line 493
    move-object v6, v8

    .line 494
    :cond_2c
    if-eqz v19, :cond_2d

    .line 495
    .line 496
    sget-object v9, Landroidx/compose/ui/text/TextStyle;->Companion:Landroidx/compose/ui/text/TextStyle$Companion;

    .line 497
    .line 498
    invoke-virtual {v9}, Landroidx/compose/ui/text/TextStyle$Companion;->getDefault()Landroidx/compose/ui/text/TextStyle;

    .line 499
    .line 500
    .line 501
    move-result-object v9

    .line 502
    :cond_2d
    if-eqz v21, :cond_2e

    .line 503
    .line 504
    sget-object v11, Landroidx/compose/foundation/text/KeyboardOptions;->Companion:Landroidx/compose/foundation/text/KeyboardOptions$Companion;

    .line 505
    .line 506
    invoke-virtual {v11}, Landroidx/compose/foundation/text/KeyboardOptions$Companion;->getSecureTextField$foundation_release()Landroidx/compose/foundation/text/KeyboardOptions;

    .line 507
    .line 508
    .line 509
    move-result-object v11

    .line 510
    goto :goto_1e

    .line 511
    :cond_2e
    move-object v11, v13

    .line 512
    :goto_1e
    if-eqz v23, :cond_2f

    .line 513
    .line 514
    move-object v10, v8

    .line 515
    :cond_2f
    if-eqz v26, :cond_30

    .line 516
    .line 517
    move-object/from16 v26, v8

    .line 518
    .line 519
    goto :goto_1f

    .line 520
    :cond_30
    move-object/from16 v26, p7

    .line 521
    .line 522
    :goto_1f
    if-eqz v27, :cond_31

    .line 523
    .line 524
    move-object/from16 v27, v8

    .line 525
    .line 526
    goto :goto_20

    .line 527
    :cond_31
    move-object/from16 v27, p8

    .line 528
    .line 529
    :goto_20
    if-eqz v28, :cond_32

    .line 530
    .line 531
    new-instance v12, Landroidx/compose/ui/graphics/SolidColor;

    .line 532
    .line 533
    sget-object v13, Landroidx/compose/ui/graphics/Color;->Companion:Landroidx/compose/ui/graphics/Color$Companion;

    .line 534
    .line 535
    move-object/from16 p13, v3

    .line 536
    .line 537
    invoke-virtual {v13}, Landroidx/compose/ui/graphics/Color$Companion;->getBlack-0d7_KjU()J

    .line 538
    .line 539
    .line 540
    move-result-wide v2

    .line 541
    invoke-direct {v12, v2, v3, v8}, Landroidx/compose/ui/graphics/SolidColor;-><init>(JLkotlin/jvm/internal/k;)V

    .line 542
    .line 543
    .line 544
    move-object/from16 v28, v12

    .line 545
    .line 546
    goto :goto_21

    .line 547
    :cond_32
    move-object/from16 p13, v3

    .line 548
    .line 549
    move-object/from16 v28, p9

    .line 550
    .line 551
    :goto_21
    if-eqz v18, :cond_33

    .line 552
    .line 553
    move-object/from16 v30, v8

    .line 554
    .line 555
    goto :goto_22

    .line 556
    :cond_33
    move-object/from16 v30, p10

    .line 557
    .line 558
    :goto_22
    if-eqz v29, :cond_34

    .line 559
    .line 560
    sget-object v2, Landroidx/compose/foundation/text/input/TextObfuscationMode;->Companion:Landroidx/compose/foundation/text/input/TextObfuscationMode$Companion;

    .line 561
    .line 562
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/TextObfuscationMode$Companion;->getRevealLastTyped-vTwcZD0()I

    .line 563
    .line 564
    .line 565
    move-result v2

    .line 566
    goto :goto_23

    .line 567
    :cond_34
    move/from16 v2, p11

    .line 568
    .line 569
    :goto_23
    if-eqz v16, :cond_35

    .line 570
    .line 571
    const/16 v3, 0x2022

    .line 572
    .line 573
    goto :goto_24

    .line 574
    :cond_35
    move/from16 v3, p12

    .line 575
    .line 576
    :goto_24
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 577
    .line 578
    .line 579
    move-result v12

    .line 580
    if-eqz v12, :cond_36

    .line 581
    .line 582
    const-string v12, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)"

    .line 583
    .line 584
    const v13, 0x5367ca89

    .line 585
    .line 586
    .line 587
    invoke-static {v13, v7, v0, v12}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 588
    .line 589
    .line 590
    :cond_36
    invoke-static {v3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 591
    .line 592
    .line 593
    move-result-object v7

    .line 594
    shr-int/lit8 v12, v0, 0x6

    .line 595
    .line 596
    and-int/lit8 v12, v12, 0xe

    .line 597
    .line 598
    move-object/from16 v13, p13

    .line 599
    .line 600
    invoke-static {v7, v13, v12}, Landroidx/compose/runtime/SnapshotStateKt;->rememberUpdatedState(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 601
    .line 602
    .line 603
    move-result-object v7

    .line 604
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    move-result-object v12

    .line 608
    sget-object v16, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 609
    .line 610
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v8

    .line 614
    if-ne v12, v8, :cond_37

    .line 615
    .line 616
    new-instance v12, Landroidx/compose/foundation/text/SecureTextFieldController;

    .line 617
    .line 618
    invoke-direct {v12, v7}, Landroidx/compose/foundation/text/SecureTextFieldController;-><init>(Landroidx/compose/runtime/State;)V

    .line 619
    .line 620
    .line 621
    invoke-interface {v13, v12}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    :cond_37
    check-cast v12, Landroidx/compose/foundation/text/SecureTextFieldController;

    .line 625
    .line 626
    invoke-interface {v13, v12}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 627
    .line 628
    .line 629
    move-result v8

    .line 630
    move/from16 v17, v0

    .line 631
    .line 632
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v0

    .line 636
    if-nez v8, :cond_38

    .line 637
    .line 638
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v8

    .line 642
    if-ne v0, v8, :cond_39

    .line 643
    .line 644
    :cond_38
    new-instance v0, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$1$1;

    .line 645
    .line 646
    const/4 v8, 0x0

    .line 647
    invoke-direct {v0, v12, v8}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$1$1;-><init>(Landroidx/compose/foundation/text/SecureTextFieldController;Li9/e;)V

    .line 648
    .line 649
    .line 650
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 651
    .line 652
    .line 653
    :cond_39
    check-cast v0, Ls9/e;

    .line 654
    .line 655
    const/4 v8, 0x0

    .line 656
    invoke-static {v12, v0, v13, v8}, Landroidx/compose/runtime/EffectsKt;->LaunchedEffect(Ljava/lang/Object;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 657
    .line 658
    .line 659
    sget-object v0, Landroidx/compose/foundation/text/input/TextObfuscationMode;->Companion:Landroidx/compose/foundation/text/input/TextObfuscationMode$Companion;

    .line 660
    .line 661
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/TextObfuscationMode$Companion;->getRevealLastTyped-vTwcZD0()I

    .line 662
    .line 663
    .line 664
    move-result v8

    .line 665
    invoke-static {v2, v8}, Landroidx/compose/foundation/text/input/TextObfuscationMode;->equals-impl0(II)Z

    .line 666
    .line 667
    .line 668
    move-result v8

    .line 669
    move-object/from16 p4, v0

    .line 670
    .line 671
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 672
    .line 673
    .line 674
    move-result-object v0

    .line 675
    invoke-interface {v13, v8}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 676
    .line 677
    .line 678
    move-result v18

    .line 679
    invoke-interface {v13, v12}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 680
    .line 681
    .line 682
    move-result v19

    .line 683
    or-int v18, v18, v19

    .line 684
    .line 685
    move/from16 p5, v3

    .line 686
    .line 687
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v3

    .line 691
    if-nez v18, :cond_3b

    .line 692
    .line 693
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v4

    .line 697
    if-ne v3, v4, :cond_3a

    .line 698
    .line 699
    goto :goto_25

    .line 700
    :cond_3a
    const/4 v4, 0x0

    .line 701
    goto :goto_26

    .line 702
    :cond_3b
    :goto_25
    new-instance v3, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$2$1;

    .line 703
    .line 704
    const/4 v4, 0x0

    .line 705
    invoke-direct {v3, v8, v12, v4}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$2$1;-><init>(ZLandroidx/compose/foundation/text/SecureTextFieldController;Li9/e;)V

    .line 706
    .line 707
    .line 708
    invoke-interface {v13, v3}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 709
    .line 710
    .line 711
    :goto_26
    check-cast v3, Ls9/e;

    .line 712
    .line 713
    const/4 v4, 0x0

    .line 714
    invoke-static {v0, v3, v13, v4}, Landroidx/compose/runtime/EffectsKt;->LaunchedEffect(Ljava/lang/Object;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 715
    .line 716
    .line 717
    and-int/lit8 v0, v17, 0x70

    .line 718
    .line 719
    const/16 v3, 0x20

    .line 720
    .line 721
    if-ne v0, v3, :cond_3c

    .line 722
    .line 723
    const/4 v4, 0x1

    .line 724
    :cond_3c
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object v0

    .line 728
    if-nez v4, :cond_3d

    .line 729
    .line 730
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 731
    .line 732
    .line 733
    move-result-object v3

    .line 734
    if-ne v0, v3, :cond_40

    .line 735
    .line 736
    :cond_3d
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/text/input/TextObfuscationMode$Companion;->getRevealLastTyped-vTwcZD0()I

    .line 737
    .line 738
    .line 739
    move-result v0

    .line 740
    invoke-static {v2, v0}, Landroidx/compose/foundation/text/input/TextObfuscationMode;->equals-impl0(II)Z

    .line 741
    .line 742
    .line 743
    move-result v0

    .line 744
    if-eqz v0, :cond_3e

    .line 745
    .line 746
    invoke-virtual {v12}, Landroidx/compose/foundation/text/SecureTextFieldController;->getCodepointTransformation()Landroidx/compose/foundation/text/input/internal/CodepointTransformation;

    .line 747
    .line 748
    .line 749
    move-result-object v0

    .line 750
    goto :goto_27

    .line 751
    :cond_3e
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/text/input/TextObfuscationMode$Companion;->getHidden-vTwcZD0()I

    .line 752
    .line 753
    .line 754
    move-result v0

    .line 755
    invoke-static {v2, v0}, Landroidx/compose/foundation/text/input/TextObfuscationMode;->equals-impl0(II)Z

    .line 756
    .line 757
    .line 758
    move-result v0

    .line 759
    if-eqz v0, :cond_3f

    .line 760
    .line 761
    new-instance v0, Landroidx/compose/foundation/text/a;

    .line 762
    .line 763
    const/4 v3, 0x0

    .line 764
    invoke-direct {v0, v7, v3}, Landroidx/compose/foundation/text/a;-><init>(Ljava/lang/Object;I)V

    .line 765
    .line 766
    .line 767
    goto :goto_27

    .line 768
    :cond_3f
    const/4 v0, 0x0

    .line 769
    :goto_27
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 770
    .line 771
    .line 772
    :cond_40
    move-object/from16 v29, v0

    .line 773
    .line 774
    check-cast v29, Landroidx/compose/foundation/text/input/internal/CodepointTransformation;

    .line 775
    .line 776
    sget-object v0, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1;->INSTANCE:Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1;

    .line 777
    .line 778
    const/4 v3, 0x1

    .line 779
    invoke-static {v1, v3, v0}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->semantics(Landroidx/compose/ui/Modifier;ZLs9/c;)Landroidx/compose/ui/Modifier;

    .line 780
    .line 781
    .line 782
    move-result-object v0

    .line 783
    if-eqz v8, :cond_41

    .line 784
    .line 785
    invoke-virtual {v12}, Landroidx/compose/foundation/text/SecureTextFieldController;->getFocusChangeModifier()Landroidx/compose/ui/Modifier;

    .line 786
    .line 787
    .line 788
    move-result-object v4

    .line 789
    goto :goto_28

    .line 790
    :cond_41
    sget-object v4, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 791
    .line 792
    :goto_28
    invoke-interface {v0, v4}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 793
    .line 794
    .line 795
    move-result-object v18

    .line 796
    new-instance v16, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$3;

    .line 797
    .line 798
    move-object/from16 v17, p0

    .line 799
    .line 800
    move/from16 v19, v5

    .line 801
    .line 802
    move-object/from16 v21, v6

    .line 803
    .line 804
    move/from16 v20, v8

    .line 805
    .line 806
    move-object/from16 v23, v9

    .line 807
    .line 808
    move-object/from16 v25, v10

    .line 809
    .line 810
    move-object/from16 v24, v11

    .line 811
    .line 812
    move-object/from16 v22, v12

    .line 813
    .line 814
    invoke-direct/range {v16 .. v30}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$3;-><init>(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/SecureTextFieldController;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Ls9/e;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/internal/CodepointTransformation;Landroidx/compose/foundation/text/input/TextFieldDecorator;)V

    .line 815
    .line 816
    .line 817
    move-object/from16 v0, v16

    .line 818
    .line 819
    const/16 v4, 0x36

    .line 820
    .line 821
    const v5, 0x78a39ead

    .line 822
    .line 823
    .line 824
    invoke-static {v5, v3, v0, v13, v4}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    const/4 v3, 0x6

    .line 829
    invoke-static {v0, v13, v3}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt;->DisableCutCopy(Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 830
    .line 831
    .line 832
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 833
    .line 834
    .line 835
    move-result v0

    .line 836
    if-eqz v0, :cond_42

    .line 837
    .line 838
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 839
    .line 840
    .line 841
    :cond_42
    move v12, v2

    .line 842
    move-object v0, v13

    .line 843
    move/from16 v3, v19

    .line 844
    .line 845
    move-object/from16 v4, v21

    .line 846
    .line 847
    move-object/from16 v5, v23

    .line 848
    .line 849
    move-object/from16 v6, v24

    .line 850
    .line 851
    move-object/from16 v7, v25

    .line 852
    .line 853
    move-object/from16 v8, v26

    .line 854
    .line 855
    move-object/from16 v9, v27

    .line 856
    .line 857
    move-object/from16 v10, v28

    .line 858
    .line 859
    move-object/from16 v11, v30

    .line 860
    .line 861
    move/from16 v13, p5

    .line 862
    .line 863
    move-object v2, v1

    .line 864
    :goto_29
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 865
    .line 866
    .line 867
    move-result-object v0

    .line 868
    if-eqz v0, :cond_43

    .line 869
    .line 870
    move-object v1, v0

    .line 871
    new-instance v0, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$4;

    .line 872
    .line 873
    move/from16 v16, p16

    .line 874
    .line 875
    move-object/from16 v31, v1

    .line 876
    .line 877
    move-object/from16 v1, p0

    .line 878
    .line 879
    invoke-direct/range {v0 .. v16}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$BasicSecureTextField$4;-><init>(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Ls9/e;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/TextFieldDecorator;ICIII)V

    .line 880
    .line 881
    .line 882
    move-object/from16 v1, v31

    .line 883
    .line 884
    invoke-interface {v1, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 885
    .line 886
    .line 887
    :cond_43
    return-void
.end method

.method private static final BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(Landroidx/compose/runtime/State;II)I
    .locals 0

    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Character;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Character;->charValue()C

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final DisableCutCopy(Ls9/e;Landroidx/compose/runtime/Composer;I)V
    .locals 5
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x40b4416a

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v1, p2, 0x6

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    invoke-interface {p1, p0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    :goto_0
    or-int/2addr v1, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p2

    .line 25
    :goto_1
    and-int/lit8 v3, v1, 0x3

    .line 26
    .line 27
    if-ne v3, v2, :cond_3

    .line 28
    .line 29
    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 37
    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_3
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_4

    .line 45
    .line 46
    const/4 v2, -0x1

    .line 47
    const-string v3, "androidx.compose.foundation.text.DisableCutCopy (BasicSecureTextField.kt:310)"

    .line 48
    .line 49
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_4
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalTextToolbar()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {p1, v0}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroidx/compose/ui/platform/TextToolbar;

    .line 61
    .line 62
    invoke-interface {p1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-nez v1, :cond_5

    .line 71
    .line 72
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 73
    .line 74
    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    if-ne v2, v1, :cond_6

    .line 79
    .line 80
    :cond_5
    new-instance v2, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1;

    .line 81
    .line 82
    invoke-direct {v2, v0}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1;-><init>(Landroidx/compose/ui/platform/TextToolbar;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p1, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_6
    check-cast v2, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1;

    .line 89
    .line 90
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalTextToolbar()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/ProvidableCompositionLocal;->provides(Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    new-instance v1, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$DisableCutCopy$1;

    .line 99
    .line 100
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$DisableCutCopy$1;-><init>(Ls9/e;)V

    .line 101
    .line 102
    .line 103
    const/16 v2, 0x36

    .line 104
    .line 105
    const v3, -0x565b3caa

    .line 106
    .line 107
    .line 108
    const/4 v4, 0x1

    .line 109
    invoke-static {v3, v4, v1, p1, v2}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    sget v2, Landroidx/compose/runtime/ProvidedValue;->$stable:I

    .line 114
    .line 115
    or-int/lit8 v2, v2, 0x30

    .line 116
    .line 117
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/runtime/CompositionLocalKt;->CompositionLocalProvider(Landroidx/compose/runtime/ProvidedValue;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 118
    .line 119
    .line 120
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_7

    .line 125
    .line 126
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 127
    .line 128
    .line 129
    :cond_7
    :goto_3
    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    if-eqz p1, :cond_8

    .line 134
    .line 135
    new-instance v0, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$DisableCutCopy$2;

    .line 136
    .line 137
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt$DisableCutCopy$2;-><init>(Ls9/e;I)V

    .line 138
    .line 139
    .line 140
    invoke-interface {p1, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 141
    .line 142
    .line 143
    :cond_8
    return-void
.end method

.method public static synthetic a(Landroidx/compose/runtime/State;II)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt;->BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(Landroidx/compose/runtime/State;II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$DisableCutCopy(Ls9/e;Landroidx/compose/runtime/Composer;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt;->DisableCutCopy(Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$then(Landroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/InputTransformation;)Landroidx/compose/foundation/text/input/InputTransformation;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/BasicSecureTextFieldKt;->then(Landroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/InputTransformation;)Landroidx/compose/foundation/text/input/InputTransformation;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final then(Landroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/InputTransformation;)Landroidx/compose/foundation/text/input/InputTransformation;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    if-nez p1, :cond_1

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/InputTransformationKt;->then(Landroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/foundation/text/input/InputTransformation;)Landroidx/compose/foundation/text/input/InputTransformation;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
