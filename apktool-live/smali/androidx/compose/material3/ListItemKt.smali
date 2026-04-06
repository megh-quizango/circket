.class public final Landroidx/compose/material3/ListItemKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final LeadingContentEndPadding:F

.field private static final ListItemEndPadding:F

.field private static final ListItemStartPadding:F

.field private static final ListItemThreeLineVerticalPadding:F

.field private static final ListItemVerticalPadding:F

.field private static final TrailingContentStartPadding:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x8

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
    sput v0, Landroidx/compose/material3/ListItemKt;->ListItemVerticalPadding:F

    .line 9
    .line 10
    const/16 v0, 0xc

    .line 11
    .line 12
    int-to-float v0, v0

    .line 13
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sput v0, Landroidx/compose/material3/ListItemKt;->ListItemThreeLineVerticalPadding:F

    .line 18
    .line 19
    const/16 v0, 0x10

    .line 20
    .line 21
    int-to-float v0, v0

    .line 22
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    sput v1, Landroidx/compose/material3/ListItemKt;->ListItemStartPadding:F

    .line 27
    .line 28
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    sput v1, Landroidx/compose/material3/ListItemKt;->ListItemEndPadding:F

    .line 33
    .line 34
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    sput v1, Landroidx/compose/material3/ListItemKt;->LeadingContentEndPadding:F

    .line 39
    .line 40
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    sput v0, Landroidx/compose/material3/ListItemKt;->TrailingContentStartPadding:F

    .line 45
    .line 46
    return-void
.end method

.method public static final ListItem-HXNGIdc(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/material3/ListItemColors;FFLandroidx/compose/runtime/Composer;II)V
    .locals 36
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/e;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
            "Landroidx/compose/material3/ListItemColors;",
            "FF",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v10, p10

    .line 4
    .line 5
    move/from16 v11, p11

    .line 6
    .line 7
    const v0, -0x62360673

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p9

    .line 11
    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v3, v11, 0x1

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    or-int/lit8 v3, v10, 0x6

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v3, v10, 0x6

    .line 24
    .line 25
    if-nez v3, :cond_2

    .line 26
    .line 27
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    const/4 v3, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v3, 0x2

    .line 36
    :goto_0
    or-int/2addr v3, v10

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v3, v10

    .line 39
    :goto_1
    and-int/lit8 v4, v11, 0x2

    .line 40
    .line 41
    if-eqz v4, :cond_4

    .line 42
    .line 43
    or-int/lit8 v3, v3, 0x30

    .line 44
    .line 45
    :cond_3
    move-object/from16 v5, p1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v5, v10, 0x30

    .line 49
    .line 50
    if-nez v5, :cond_3

    .line 51
    .line 52
    move-object/from16 v5, p1

    .line 53
    .line 54
    invoke-interface {v2, v5}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-eqz v6, :cond_5

    .line 59
    .line 60
    const/16 v6, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v6, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v3, v6

    .line 66
    :goto_3
    and-int/lit8 v6, v11, 0x4

    .line 67
    .line 68
    if-eqz v6, :cond_7

    .line 69
    .line 70
    or-int/lit16 v3, v3, 0x180

    .line 71
    .line 72
    :cond_6
    move-object/from16 v7, p2

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v7, v10, 0x180

    .line 76
    .line 77
    if-nez v7, :cond_6

    .line 78
    .line 79
    move-object/from16 v7, p2

    .line 80
    .line 81
    invoke-interface {v2, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    if-eqz v8, :cond_8

    .line 86
    .line 87
    const/16 v8, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v8, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v3, v8

    .line 93
    :goto_5
    and-int/lit8 v8, v11, 0x8

    .line 94
    .line 95
    if-eqz v8, :cond_a

    .line 96
    .line 97
    or-int/lit16 v3, v3, 0xc00

    .line 98
    .line 99
    :cond_9
    move-object/from16 v9, p3

    .line 100
    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v9, v10, 0xc00

    .line 103
    .line 104
    if-nez v9, :cond_9

    .line 105
    .line 106
    move-object/from16 v9, p3

    .line 107
    .line 108
    invoke-interface {v2, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v12

    .line 112
    if-eqz v12, :cond_b

    .line 113
    .line 114
    const/16 v12, 0x800

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v12, 0x400

    .line 118
    .line 119
    :goto_6
    or-int/2addr v3, v12

    .line 120
    :goto_7
    and-int/lit8 v12, v11, 0x10

    .line 121
    .line 122
    if-eqz v12, :cond_d

    .line 123
    .line 124
    or-int/lit16 v3, v3, 0x6000

    .line 125
    .line 126
    :cond_c
    move-object/from16 v13, p4

    .line 127
    .line 128
    goto :goto_9

    .line 129
    :cond_d
    and-int/lit16 v13, v10, 0x6000

    .line 130
    .line 131
    if-nez v13, :cond_c

    .line 132
    .line 133
    move-object/from16 v13, p4

    .line 134
    .line 135
    invoke-interface {v2, v13}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v14

    .line 139
    if-eqz v14, :cond_e

    .line 140
    .line 141
    const/16 v14, 0x4000

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_e
    const/16 v14, 0x2000

    .line 145
    .line 146
    :goto_8
    or-int/2addr v3, v14

    .line 147
    :goto_9
    and-int/lit8 v14, v11, 0x20

    .line 148
    .line 149
    const/high16 v15, 0x30000

    .line 150
    .line 151
    if-eqz v14, :cond_10

    .line 152
    .line 153
    or-int/2addr v3, v15

    .line 154
    :cond_f
    move-object/from16 v15, p5

    .line 155
    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v15, v10

    .line 158
    if-nez v15, :cond_f

    .line 159
    .line 160
    move-object/from16 v15, p5

    .line 161
    .line 162
    invoke-interface {v2, v15}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v16

    .line 166
    if-eqz v16, :cond_11

    .line 167
    .line 168
    const/high16 v16, 0x20000

    .line 169
    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v16, 0x10000

    .line 172
    .line 173
    :goto_a
    or-int v3, v3, v16

    .line 174
    .line 175
    :goto_b
    const/high16 v16, 0x180000

    .line 176
    .line 177
    and-int v16, v10, v16

    .line 178
    .line 179
    if-nez v16, :cond_13

    .line 180
    .line 181
    and-int/lit8 v16, v11, 0x40

    .line 182
    .line 183
    move-object/from16 v0, p6

    .line 184
    .line 185
    if-nez v16, :cond_12

    .line 186
    .line 187
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v16

    .line 191
    if-eqz v16, :cond_12

    .line 192
    .line 193
    const/high16 v16, 0x100000

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_12
    const/high16 v16, 0x80000

    .line 197
    .line 198
    :goto_c
    or-int v3, v3, v16

    .line 199
    .line 200
    goto :goto_d

    .line 201
    :cond_13
    move-object/from16 v0, p6

    .line 202
    .line 203
    :goto_d
    and-int/lit16 v13, v11, 0x80

    .line 204
    .line 205
    const/high16 v34, 0xc00000

    .line 206
    .line 207
    if-eqz v13, :cond_15

    .line 208
    .line 209
    or-int v3, v3, v34

    .line 210
    .line 211
    :cond_14
    move/from16 v16, v13

    .line 212
    .line 213
    move/from16 v13, p7

    .line 214
    .line 215
    goto :goto_f

    .line 216
    :cond_15
    and-int v16, v10, v34

    .line 217
    .line 218
    if-nez v16, :cond_14

    .line 219
    .line 220
    move/from16 v16, v13

    .line 221
    .line 222
    move/from16 v13, p7

    .line 223
    .line 224
    invoke-interface {v2, v13}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 225
    .line 226
    .line 227
    move-result v17

    .line 228
    if-eqz v17, :cond_16

    .line 229
    .line 230
    const/high16 v17, 0x800000

    .line 231
    .line 232
    goto :goto_e

    .line 233
    :cond_16
    const/high16 v17, 0x400000

    .line 234
    .line 235
    :goto_e
    or-int v3, v3, v17

    .line 236
    .line 237
    :goto_f
    and-int/lit16 v13, v11, 0x100

    .line 238
    .line 239
    const/high16 v17, 0x6000000

    .line 240
    .line 241
    if-eqz v13, :cond_18

    .line 242
    .line 243
    or-int v3, v3, v17

    .line 244
    .line 245
    :cond_17
    move/from16 v17, v13

    .line 246
    .line 247
    move/from16 v13, p8

    .line 248
    .line 249
    goto :goto_11

    .line 250
    :cond_18
    and-int v17, v10, v17

    .line 251
    .line 252
    if-nez v17, :cond_17

    .line 253
    .line 254
    move/from16 v17, v13

    .line 255
    .line 256
    move/from16 v13, p8

    .line 257
    .line 258
    invoke-interface {v2, v13}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 259
    .line 260
    .line 261
    move-result v18

    .line 262
    if-eqz v18, :cond_19

    .line 263
    .line 264
    const/high16 v18, 0x4000000

    .line 265
    .line 266
    goto :goto_10

    .line 267
    :cond_19
    const/high16 v18, 0x2000000

    .line 268
    .line 269
    :goto_10
    or-int v3, v3, v18

    .line 270
    .line 271
    :goto_11
    const v18, 0x2492493

    .line 272
    .line 273
    .line 274
    and-int v0, v3, v18

    .line 275
    .line 276
    move-object/from16 v31, v2

    .line 277
    .line 278
    const v2, 0x2492492

    .line 279
    .line 280
    .line 281
    if-ne v0, v2, :cond_1b

    .line 282
    .line 283
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-nez v0, :cond_1a

    .line 288
    .line 289
    goto :goto_12

    .line 290
    :cond_1a
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 291
    .line 292
    .line 293
    move/from16 v8, p7

    .line 294
    .line 295
    move-object v2, v5

    .line 296
    move-object v3, v7

    .line 297
    move-object v4, v9

    .line 298
    move v9, v13

    .line 299
    move-object v6, v15

    .line 300
    move-object/from16 v5, p4

    .line 301
    .line 302
    move-object/from16 v7, p6

    .line 303
    .line 304
    goto/16 :goto_1e

    .line 305
    .line 306
    :cond_1b
    :goto_12
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 307
    .line 308
    .line 309
    and-int/lit8 v0, v10, 0x1

    .line 310
    .line 311
    const v2, -0x380001

    .line 312
    .line 313
    .line 314
    const/16 v35, 0x0

    .line 315
    .line 316
    if-eqz v0, :cond_1e

    .line 317
    .line 318
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-eqz v0, :cond_1c

    .line 323
    .line 324
    goto :goto_13

    .line 325
    :cond_1c
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 326
    .line 327
    .line 328
    and-int/lit8 v0, v11, 0x40

    .line 329
    .line 330
    if-eqz v0, :cond_1d

    .line 331
    .line 332
    and-int/2addr v3, v2

    .line 333
    :cond_1d
    move-object/from16 v0, p4

    .line 334
    .line 335
    move-object/from16 v2, p6

    .line 336
    .line 337
    move/from16 v18, p7

    .line 338
    .line 339
    move/from16 v19, v13

    .line 340
    .line 341
    move-object v4, v15

    .line 342
    move-object/from16 v13, v31

    .line 343
    .line 344
    goto/16 :goto_19

    .line 345
    .line 346
    :cond_1e
    :goto_13
    if-eqz v4, :cond_1f

    .line 347
    .line 348
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 349
    .line 350
    move-object v5, v0

    .line 351
    :cond_1f
    if-eqz v6, :cond_20

    .line 352
    .line 353
    move-object/from16 v7, v35

    .line 354
    .line 355
    :cond_20
    if-eqz v8, :cond_21

    .line 356
    .line 357
    move-object/from16 v9, v35

    .line 358
    .line 359
    :cond_21
    if-eqz v12, :cond_22

    .line 360
    .line 361
    move-object/from16 v0, v35

    .line 362
    .line 363
    goto :goto_14

    .line 364
    :cond_22
    move-object/from16 v0, p4

    .line 365
    .line 366
    :goto_14
    if-eqz v14, :cond_23

    .line 367
    .line 368
    move-object/from16 v4, v35

    .line 369
    .line 370
    goto :goto_15

    .line 371
    :cond_23
    move-object v4, v15

    .line 372
    :goto_15
    and-int/lit8 v6, v11, 0x40

    .line 373
    .line 374
    if-eqz v6, :cond_24

    .line 375
    .line 376
    sget-object v12, Landroidx/compose/material3/ListItemDefaults;->INSTANCE:Landroidx/compose/material3/ListItemDefaults;

    .line 377
    .line 378
    const/high16 v32, 0x30000000

    .line 379
    .line 380
    const/16 v33, 0x1ff

    .line 381
    .line 382
    const-wide/16 v13, 0x0

    .line 383
    .line 384
    move/from16 v6, v16

    .line 385
    .line 386
    const-wide/16 v15, 0x0

    .line 387
    .line 388
    move/from16 v8, v17

    .line 389
    .line 390
    const-wide/16 v17, 0x0

    .line 391
    .line 392
    const-wide/16 v19, 0x0

    .line 393
    .line 394
    const-wide/16 v21, 0x0

    .line 395
    .line 396
    const-wide/16 v23, 0x0

    .line 397
    .line 398
    const-wide/16 v25, 0x0

    .line 399
    .line 400
    const-wide/16 v27, 0x0

    .line 401
    .line 402
    const-wide/16 v29, 0x0

    .line 403
    .line 404
    invoke-virtual/range {v12 .. v33}, Landroidx/compose/material3/ListItemDefaults;->colors-J08w3-E(JJJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ListItemColors;

    .line 405
    .line 406
    .line 407
    move-result-object v12

    .line 408
    move-object/from16 v13, v31

    .line 409
    .line 410
    and-int/2addr v3, v2

    .line 411
    goto :goto_16

    .line 412
    :cond_24
    move/from16 v6, v16

    .line 413
    .line 414
    move/from16 v8, v17

    .line 415
    .line 416
    move-object/from16 v13, v31

    .line 417
    .line 418
    move-object/from16 v12, p6

    .line 419
    .line 420
    :goto_16
    if-eqz v6, :cond_25

    .line 421
    .line 422
    sget-object v2, Landroidx/compose/material3/ListItemDefaults;->INSTANCE:Landroidx/compose/material3/ListItemDefaults;

    .line 423
    .line 424
    invoke-virtual {v2}, Landroidx/compose/material3/ListItemDefaults;->getElevation-D9Ej5fM()F

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    goto :goto_17

    .line 429
    :cond_25
    move/from16 v2, p7

    .line 430
    .line 431
    :goto_17
    if-eqz v8, :cond_26

    .line 432
    .line 433
    sget-object v6, Landroidx/compose/material3/ListItemDefaults;->INSTANCE:Landroidx/compose/material3/ListItemDefaults;

    .line 434
    .line 435
    invoke-virtual {v6}, Landroidx/compose/material3/ListItemDefaults;->getElevation-D9Ej5fM()F

    .line 436
    .line 437
    .line 438
    move-result v6

    .line 439
    move/from16 v18, v2

    .line 440
    .line 441
    move/from16 v19, v6

    .line 442
    .line 443
    :goto_18
    move-object v2, v12

    .line 444
    goto :goto_19

    .line 445
    :cond_26
    move/from16 v19, p8

    .line 446
    .line 447
    move/from16 v18, v2

    .line 448
    .line 449
    goto :goto_18

    .line 450
    :goto_19
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 451
    .line 452
    .line 453
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 454
    .line 455
    .line 456
    move-result v6

    .line 457
    if-eqz v6, :cond_27

    .line 458
    .line 459
    const/4 v6, -0x1

    .line 460
    const-string v8, "androidx.compose.material3.ListItem (ListItem.kt:103)"

    .line 461
    .line 462
    const v12, -0x62360673

    .line 463
    .line 464
    .line 465
    invoke-static {v12, v3, v6, v8}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 466
    .line 467
    .line 468
    :cond_27
    new-instance v6, Landroidx/compose/material3/ListItemKt$ListItem$decoratedHeadlineContent$1;

    .line 469
    .line 470
    invoke-direct {v6, v2, v1}, Landroidx/compose/material3/ListItemKt$ListItem$decoratedHeadlineContent$1;-><init>(Landroidx/compose/material3/ListItemColors;Ls9/e;)V

    .line 471
    .line 472
    .line 473
    const v8, -0x180919eb

    .line 474
    .line 475
    .line 476
    const/4 v12, 0x1

    .line 477
    const/16 v14, 0x36

    .line 478
    .line 479
    invoke-static {v8, v12, v6, v13, v14}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 480
    .line 481
    .line 482
    move-result-object v6

    .line 483
    const v8, 0x61cf38fc

    .line 484
    .line 485
    .line 486
    invoke-interface {v13, v8}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 487
    .line 488
    .line 489
    if-nez v9, :cond_28

    .line 490
    .line 491
    move-object/from16 v8, v35

    .line 492
    .line 493
    goto :goto_1a

    .line 494
    :cond_28
    new-instance v8, Landroidx/compose/material3/ListItemKt$ListItem$decoratedSupportingContent$1$1;

    .line 495
    .line 496
    invoke-direct {v8, v2, v9}, Landroidx/compose/material3/ListItemKt$ListItem$decoratedSupportingContent$1$1;-><init>(Landroidx/compose/material3/ListItemColors;Ls9/e;)V

    .line 497
    .line 498
    .line 499
    const v15, -0x3cd9175b

    .line 500
    .line 501
    .line 502
    invoke-static {v15, v12, v8, v13, v14}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 503
    .line 504
    .line 505
    move-result-object v8

    .line 506
    :goto_1a
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 507
    .line 508
    .line 509
    const v15, 0x61cf60f4

    .line 510
    .line 511
    .line 512
    invoke-interface {v13, v15}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 513
    .line 514
    .line 515
    if-nez v7, :cond_29

    .line 516
    .line 517
    move-object/from16 v1, v35

    .line 518
    .line 519
    goto :goto_1b

    .line 520
    :cond_29
    new-instance v15, Landroidx/compose/material3/ListItemKt$ListItem$decoratedOverlineContent$1$1;

    .line 521
    .line 522
    invoke-direct {v15, v2, v7}, Landroidx/compose/material3/ListItemKt$ListItem$decoratedOverlineContent$1$1;-><init>(Landroidx/compose/material3/ListItemColors;Ls9/e;)V

    .line 523
    .line 524
    .line 525
    const v1, -0x2d907290

    .line 526
    .line 527
    .line 528
    invoke-static {v1, v12, v15, v13, v14}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 529
    .line 530
    .line 531
    move-result-object v1

    .line 532
    :goto_1b
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 533
    .line 534
    .line 535
    const v15, 0x61cf881e

    .line 536
    .line 537
    .line 538
    invoke-interface {v13, v15}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 539
    .line 540
    .line 541
    if-nez v0, :cond_2a

    .line 542
    .line 543
    move-object/from16 p7, v0

    .line 544
    .line 545
    move-object/from16 v0, v35

    .line 546
    .line 547
    goto :goto_1c

    .line 548
    :cond_2a
    new-instance v15, Landroidx/compose/material3/ListItemKt$ListItem$decoratedLeadingContent$1$1;

    .line 549
    .line 550
    invoke-direct {v15, v2, v0}, Landroidx/compose/material3/ListItemKt$ListItem$decoratedLeadingContent$1$1;-><init>(Landroidx/compose/material3/ListItemColors;Ls9/e;)V

    .line 551
    .line 552
    .line 553
    move-object/from16 p7, v0

    .line 554
    .line 555
    const v0, 0x537a1310

    .line 556
    .line 557
    .line 558
    invoke-static {v0, v12, v15, v13, v14}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    :goto_1c
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 563
    .line 564
    .line 565
    const v15, 0x61cfbc91

    .line 566
    .line 567
    .line 568
    invoke-interface {v13, v15}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 569
    .line 570
    .line 571
    if-nez v4, :cond_2b

    .line 572
    .line 573
    move-object/from16 p2, v0

    .line 574
    .line 575
    goto :goto_1d

    .line 576
    :cond_2b
    new-instance v15, Landroidx/compose/material3/ListItemKt$ListItem$decoratedTrailingContent$1$1;

    .line 577
    .line 578
    invoke-direct {v15, v2, v4}, Landroidx/compose/material3/ListItemKt$ListItem$decoratedTrailingContent$1$1;-><init>(Landroidx/compose/material3/ListItemColors;Ls9/e;)V

    .line 579
    .line 580
    .line 581
    move-object/from16 p2, v0

    .line 582
    .line 583
    const v0, 0x5a23f69c

    .line 584
    .line 585
    .line 586
    invoke-static {v0, v12, v15, v13, v14}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 587
    .line 588
    .line 589
    move-result-object v35

    .line 590
    :goto_1d
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 591
    .line 592
    .line 593
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 594
    .line 595
    sget-object v15, Landroidx/compose/material3/ListItemKt$ListItem$1;->INSTANCE:Landroidx/compose/material3/ListItemKt$ListItem$1;

    .line 596
    .line 597
    invoke-static {v0, v12, v15}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->semantics(Landroidx/compose/ui/Modifier;ZLs9/c;)Landroidx/compose/ui/Modifier;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    invoke-interface {v0, v5}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    sget-object v15, Landroidx/compose/material3/ListItemDefaults;->INSTANCE:Landroidx/compose/material3/ListItemDefaults;

    .line 606
    .line 607
    const/4 v14, 0x6

    .line 608
    invoke-virtual {v15, v13, v14}, Landroidx/compose/material3/ListItemDefaults;->getShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 609
    .line 610
    .line 611
    move-result-object v14

    .line 612
    move-object/from16 v16, v14

    .line 613
    .line 614
    invoke-virtual {v2}, Landroidx/compose/material3/ListItemColors;->containerColor-0d7_KjU$material3_release()J

    .line 615
    .line 616
    .line 617
    move-result-wide v14

    .line 618
    move-object/from16 v20, v16

    .line 619
    .line 620
    invoke-virtual {v2, v12}, Landroidx/compose/material3/ListItemColors;->headlineColor-vNxB06k$material3_release(Z)J

    .line 621
    .line 622
    .line 623
    move-result-wide v16

    .line 624
    new-instance v21, Landroidx/compose/material3/ListItemKt$ListItem$2;

    .line 625
    .line 626
    move-object/from16 p5, v1

    .line 627
    .line 628
    move-object/from16 p4, v6

    .line 629
    .line 630
    move-object/from16 p6, v8

    .line 631
    .line 632
    move-object/from16 p1, v21

    .line 633
    .line 634
    move-object/from16 p3, v35

    .line 635
    .line 636
    invoke-direct/range {p1 .. p6}, Landroidx/compose/material3/ListItemKt$ListItem$2;-><init>(Ls9/e;Ls9/e;Ls9/e;Ls9/e;Ls9/e;)V

    .line 637
    .line 638
    .line 639
    move-object/from16 v1, p1

    .line 640
    .line 641
    const v6, 0x598fb5a8

    .line 642
    .line 643
    .line 644
    const/16 v8, 0x36

    .line 645
    .line 646
    invoke-static {v6, v12, v1, v13, v8}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 647
    .line 648
    .line 649
    move-result-object v21

    .line 650
    shr-int/lit8 v1, v3, 0x9

    .line 651
    .line 652
    const v3, 0xe000

    .line 653
    .line 654
    .line 655
    and-int/2addr v3, v1

    .line 656
    or-int v3, v3, v34

    .line 657
    .line 658
    const/high16 v6, 0x70000

    .line 659
    .line 660
    and-int/2addr v1, v6

    .line 661
    or-int v23, v3, v1

    .line 662
    .line 663
    const/16 v24, 0x40

    .line 664
    .line 665
    move-object/from16 v31, v13

    .line 666
    .line 667
    move-object/from16 v13, v20

    .line 668
    .line 669
    const/16 v20, 0x0

    .line 670
    .line 671
    move-object v12, v0

    .line 672
    move-object/from16 v22, v31

    .line 673
    .line 674
    invoke-static/range {v12 .. v24}, Landroidx/compose/material3/SurfaceKt;->Surface-T9BRK9s(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 675
    .line 676
    .line 677
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 678
    .line 679
    .line 680
    move-result v0

    .line 681
    if-eqz v0, :cond_2c

    .line 682
    .line 683
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 684
    .line 685
    .line 686
    :cond_2c
    move-object v6, v4

    .line 687
    move-object v3, v7

    .line 688
    move-object v4, v9

    .line 689
    move/from16 v8, v18

    .line 690
    .line 691
    move/from16 v9, v19

    .line 692
    .line 693
    move-object v7, v2

    .line 694
    move-object v2, v5

    .line 695
    move-object/from16 v5, p7

    .line 696
    .line 697
    :goto_1e
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 698
    .line 699
    .line 700
    move-result-object v12

    .line 701
    if-eqz v12, :cond_2d

    .line 702
    .line 703
    new-instance v0, Landroidx/compose/material3/ListItemKt$ListItem$3;

    .line 704
    .line 705
    move-object/from16 v1, p0

    .line 706
    .line 707
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/ListItemKt$ListItem$3;-><init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/material3/ListItemColors;FFII)V

    .line 708
    .line 709
    .line 710
    invoke-interface {v12, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 711
    .line 712
    .line 713
    :cond_2d
    return-void
.end method

.method private static final ListItemLayout(Ls9/e;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/runtime/Composer;I)V
    .locals 17
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[_][_][_][_][_]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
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
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move/from16 v6, p6

    .line 12
    .line 13
    const v0, 0x7a53914d

    .line 14
    .line 15
    .line 16
    move-object/from16 v7, p5

    .line 17
    .line 18
    invoke-interface {v7, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    and-int/lit8 v8, v6, 0x6

    .line 23
    .line 24
    const/4 v10, 0x4

    .line 25
    if-nez v8, :cond_1

    .line 26
    .line 27
    invoke-interface {v7, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    if-eqz v8, :cond_0

    .line 32
    .line 33
    move v8, v10

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v8, 0x2

    .line 36
    :goto_0
    or-int/2addr v8, v6

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v8, v6

    .line 39
    :goto_1
    and-int/lit8 v11, v6, 0x30

    .line 40
    .line 41
    if-nez v11, :cond_3

    .line 42
    .line 43
    invoke-interface {v7, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v11

    .line 47
    if-eqz v11, :cond_2

    .line 48
    .line 49
    const/16 v11, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v11, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v8, v11

    .line 55
    :cond_3
    and-int/lit16 v11, v6, 0x180

    .line 56
    .line 57
    if-nez v11, :cond_5

    .line 58
    .line 59
    invoke-interface {v7, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v11

    .line 63
    if-eqz v11, :cond_4

    .line 64
    .line 65
    const/16 v11, 0x100

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/16 v11, 0x80

    .line 69
    .line 70
    :goto_3
    or-int/2addr v8, v11

    .line 71
    :cond_5
    and-int/lit16 v11, v6, 0xc00

    .line 72
    .line 73
    if-nez v11, :cond_7

    .line 74
    .line 75
    invoke-interface {v7, v4}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v11

    .line 79
    if-eqz v11, :cond_6

    .line 80
    .line 81
    const/16 v11, 0x800

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    const/16 v11, 0x400

    .line 85
    .line 86
    :goto_4
    or-int/2addr v8, v11

    .line 87
    :cond_7
    and-int/lit16 v11, v6, 0x6000

    .line 88
    .line 89
    if-nez v11, :cond_9

    .line 90
    .line 91
    invoke-interface {v7, v5}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v11

    .line 95
    if-eqz v11, :cond_8

    .line 96
    .line 97
    const/16 v11, 0x4000

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/16 v11, 0x2000

    .line 101
    .line 102
    :goto_5
    or-int/2addr v8, v11

    .line 103
    :cond_9
    and-int/lit16 v11, v8, 0x2493

    .line 104
    .line 105
    const/16 v12, 0x2492

    .line 106
    .line 107
    if-ne v11, v12, :cond_b

    .line 108
    .line 109
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    if-nez v11, :cond_a

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_a
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_c

    .line 120
    .line 121
    :cond_b
    :goto_6
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    if-eqz v11, :cond_c

    .line 126
    .line 127
    const/4 v11, -0x1

    .line 128
    const-string v12, "androidx.compose.material3.ListItemLayout (ListItem.kt:180)"

    .line 129
    .line 130
    invoke-static {v0, v8, v11, v12}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 131
    .line 132
    .line 133
    :cond_c
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    sget-object v8, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 138
    .line 139
    invoke-virtual {v8}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v11

    .line 143
    if-ne v0, v11, :cond_d

    .line 144
    .line 145
    new-instance v0, Landroidx/compose/material3/ListItemMeasurePolicy;

    .line 146
    .line 147
    invoke-direct {v0}, Landroidx/compose/material3/ListItemMeasurePolicy;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-interface {v7, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    :cond_d
    check-cast v0, Landroidx/compose/material3/ListItemMeasurePolicy;

    .line 154
    .line 155
    if-nez v4, :cond_e

    .line 156
    .line 157
    sget-object v11, Landroidx/compose/material3/ComposableSingletons$ListItemKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$ListItemKt;

    .line 158
    .line 159
    invoke-virtual {v11}, Landroidx/compose/material3/ComposableSingletons$ListItemKt;->getLambda-1$material3_release()Ls9/e;

    .line 160
    .line 161
    .line 162
    move-result-object v11

    .line 163
    goto :goto_7

    .line 164
    :cond_e
    move-object v11, v4

    .line 165
    :goto_7
    if-nez v5, :cond_f

    .line 166
    .line 167
    sget-object v12, Landroidx/compose/material3/ComposableSingletons$ListItemKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$ListItemKt;

    .line 168
    .line 169
    invoke-virtual {v12}, Landroidx/compose/material3/ComposableSingletons$ListItemKt;->getLambda-2$material3_release()Ls9/e;

    .line 170
    .line 171
    .line 172
    move-result-object v12

    .line 173
    goto :goto_8

    .line 174
    :cond_f
    move-object v12, v5

    .line 175
    :goto_8
    if-nez v1, :cond_10

    .line 176
    .line 177
    sget-object v13, Landroidx/compose/material3/ComposableSingletons$ListItemKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$ListItemKt;

    .line 178
    .line 179
    invoke-virtual {v13}, Landroidx/compose/material3/ComposableSingletons$ListItemKt;->getLambda-3$material3_release()Ls9/e;

    .line 180
    .line 181
    .line 182
    move-result-object v13

    .line 183
    goto :goto_9

    .line 184
    :cond_10
    move-object v13, v1

    .line 185
    :goto_9
    if-nez v2, :cond_11

    .line 186
    .line 187
    sget-object v14, Landroidx/compose/material3/ComposableSingletons$ListItemKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$ListItemKt;

    .line 188
    .line 189
    invoke-virtual {v14}, Landroidx/compose/material3/ComposableSingletons$ListItemKt;->getLambda-4$material3_release()Ls9/e;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    goto :goto_a

    .line 194
    :cond_11
    move-object v14, v2

    .line 195
    :goto_a
    const/4 v15, 0x5

    .line 196
    new-array v15, v15, [Ls9/e;

    .line 197
    .line 198
    const/16 p5, 0x2

    .line 199
    .line 200
    const/4 v9, 0x0

    .line 201
    aput-object v3, v15, v9

    .line 202
    .line 203
    const/16 v16, 0x1

    .line 204
    .line 205
    aput-object v11, v15, v16

    .line 206
    .line 207
    aput-object v12, v15, p5

    .line 208
    .line 209
    const/4 v11, 0x3

    .line 210
    aput-object v13, v15, v11

    .line 211
    .line 212
    aput-object v14, v15, v10

    .line 213
    .line 214
    invoke-static {v15}, Le9/d0;->i([Ljava/lang/Object;)Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object v10

    .line 218
    sget-object v11, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 219
    .line 220
    invoke-static {v10}, Landroidx/compose/ui/layout/LayoutKt;->combineAsVirtualLayouts(Ljava/util/List;)Ls9/e;

    .line 221
    .line 222
    .line 223
    move-result-object v10

    .line 224
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v12

    .line 228
    invoke-virtual {v8}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v8

    .line 232
    if-ne v12, v8, :cond_12

    .line 233
    .line 234
    invoke-static {v0}, Landroidx/compose/ui/layout/MultiContentMeasurePolicyKt;->createMeasurePolicy(Landroidx/compose/ui/layout/MultiContentMeasurePolicy;)Landroidx/compose/ui/layout/MeasurePolicy;

    .line 235
    .line 236
    .line 237
    move-result-object v12

    .line 238
    invoke-interface {v7, v12}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    :cond_12
    check-cast v12, Landroidx/compose/ui/layout/MeasurePolicy;

    .line 242
    .line 243
    invoke-static {v7, v9}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    invoke-static {v7, v11}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 252
    .line 253
    .line 254
    move-result-object v11

    .line 255
    sget-object v13, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    .line 256
    .line 257
    invoke-virtual {v13}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Ls9/a;

    .line 258
    .line 259
    .line 260
    move-result-object v14

    .line 261
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    .line 262
    .line 263
    .line 264
    move-result-object v15

    .line 265
    if-nez v15, :cond_13

    .line 266
    .line 267
    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 268
    .line 269
    .line 270
    :cond_13
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 271
    .line 272
    .line 273
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 274
    .line 275
    .line 276
    move-result v15

    .line 277
    if-eqz v15, :cond_14

    .line 278
    .line 279
    invoke-interface {v7, v14}, Landroidx/compose/runtime/Composer;->createNode(Ls9/a;)V

    .line 280
    .line 281
    .line 282
    goto :goto_b

    .line 283
    :cond_14
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 284
    .line 285
    .line 286
    :goto_b
    invoke-static {v7}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    .line 287
    .line 288
    .line 289
    move-result-object v14

    .line 290
    invoke-static {v13, v14, v12, v14, v8}, La5/a;->v(Landroidx/compose/ui/node/ComposeUiNode$Companion;Landroidx/compose/runtime/Composer;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;Landroidx/compose/runtime/CompositionLocalMap;)Ls9/e;

    .line 291
    .line 292
    .line 293
    move-result-object v8

    .line 294
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 295
    .line 296
    .line 297
    move-result v12

    .line 298
    if-nez v12, :cond_15

    .line 299
    .line 300
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v12

    .line 304
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 305
    .line 306
    .line 307
    move-result-object v15

    .line 308
    invoke-static {v12, v15}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v12

    .line 312
    if-nez v12, :cond_16

    .line 313
    .line 314
    :cond_15
    invoke-static {v8, v0, v14, v0}, La5/a;->z(Ls9/e;ILandroidx/compose/runtime/Composer;I)V

    .line 315
    .line 316
    .line 317
    :cond_16
    invoke-virtual {v13}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Ls9/e;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-static {v14, v11, v0}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Ls9/e;)V

    .line 322
    .line 323
    .line 324
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-interface {v10, v7, v0}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 332
    .line 333
    .line 334
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    if-eqz v0, :cond_17

    .line 339
    .line 340
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 341
    .line 342
    .line 343
    :cond_17
    :goto_c
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 344
    .line 345
    .line 346
    move-result-object v7

    .line 347
    if-eqz v7, :cond_18

    .line 348
    .line 349
    new-instance v0, Landroidx/compose/material3/ListItemKt$ListItemLayout$1;

    .line 350
    .line 351
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/ListItemKt$ListItemLayout$1;-><init>(Ls9/e;Ls9/e;Ls9/e;Ls9/e;Ls9/e;I)V

    .line 352
    .line 353
    .line 354
    invoke-interface {v7, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 355
    .line 356
    .line 357
    :cond_18
    return-void
.end method

.method private static final ProvideTextStyleFromToken-3J-VO9M(JLandroidx/compose/material3/tokens/TypographyKeyTokens;Ls9/e;Landroidx/compose/runtime/Composer;I)V
    .locals 7
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/material3/tokens/TypographyKeyTokens;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x4396f9b3

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p4, p5, 0x6

    .line 9
    .line 10
    if-nez p4, :cond_1

    .line 11
    .line 12
    invoke-interface {v5, p0, p1}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 13
    .line 14
    .line 15
    move-result p4

    .line 16
    if-eqz p4, :cond_0

    .line 17
    .line 18
    const/4 p4, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p4, 0x2

    .line 21
    :goto_0
    or-int/2addr p4, p5

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p4, p5

    .line 24
    :goto_1
    and-int/lit8 v1, p5, 0x30

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-interface {v5, p2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr p4, v1

    .line 40
    :cond_3
    and-int/lit16 v1, p5, 0x180

    .line 41
    .line 42
    if-nez v1, :cond_5

    .line 43
    .line 44
    invoke-interface {v5, p3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    const/16 v1, 0x100

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v1, 0x80

    .line 54
    .line 55
    :goto_3
    or-int/2addr p4, v1

    .line 56
    :cond_5
    and-int/lit16 v1, p4, 0x93

    .line 57
    .line 58
    const/16 v2, 0x92

    .line 59
    .line 60
    if-ne v1, v2, :cond_7

    .line 61
    .line 62
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_6

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_6
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 70
    .line 71
    .line 72
    move-wide v1, p0

    .line 73
    move-object p4, p3

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    :goto_4
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_8

    .line 80
    .line 81
    const/4 v1, -0x1

    .line 82
    const-string v2, "androidx.compose.material3.ProvideTextStyleFromToken (ListItem.kt:657)"

    .line 83
    .line 84
    invoke-static {v0, p4, v1, v2}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_8
    shr-int/lit8 v0, p4, 0x3

    .line 88
    .line 89
    and-int/lit8 v0, v0, 0xe

    .line 90
    .line 91
    invoke-static {p2, v5, v0}, Landroidx/compose/material3/TypographyKt;->getValue(Landroidx/compose/material3/tokens/TypographyKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    and-int/lit16 v6, p4, 0x38e

    .line 96
    .line 97
    move-wide v1, p0

    .line 98
    move-object v4, p3

    .line 99
    invoke-static/range {v1 .. v6}, Landroidx/compose/material3/internal/ProvideContentColorTextStyleKt;->ProvideContentColorTextStyle-3J-VO9M(JLandroidx/compose/ui/text/TextStyle;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 100
    .line 101
    .line 102
    move-object p4, v4

    .line 103
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-eqz p0, :cond_9

    .line 108
    .line 109
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 110
    .line 111
    .line 112
    :cond_9
    :goto_5
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-eqz v0, :cond_a

    .line 117
    .line 118
    new-instance p0, Landroidx/compose/material3/ListItemKt$ProvideTextStyleFromToken$1;

    .line 119
    .line 120
    move-object p3, p2

    .line 121
    move-wide p1, v1

    .line 122
    invoke-direct/range {p0 .. p5}, Landroidx/compose/material3/ListItemKt$ProvideTextStyleFromToken$1;-><init>(JLandroidx/compose/material3/tokens/TypographyKeyTokens;Ls9/e;I)V

    .line 123
    .line 124
    .line 125
    invoke-interface {v0, p0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 126
    .line 127
    .line 128
    :cond_a
    return-void
.end method

.method public static final synthetic access$ListItemLayout(Ls9/e;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/runtime/Composer;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/ListItemKt;->ListItemLayout(Ls9/e;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$ProvideTextStyleFromToken-3J-VO9M(JLandroidx/compose/material3/tokens/TypographyKeyTokens;Ls9/e;Landroidx/compose/runtime/Composer;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/ListItemKt;->ProvideTextStyleFromToken-3J-VO9M(JLandroidx/compose/material3/tokens/TypographyKeyTokens;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$calculateHeight-N4Jib3Y(Landroidx/compose/ui/layout/IntrinsicMeasureScope;IIIIIIIJ)I
    .locals 0

    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/ListItemKt;->calculateHeight-N4Jib3Y(Landroidx/compose/ui/layout/IntrinsicMeasureScope;IIIIIIIJ)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$calculateWidth-yeHjK3Y(Landroidx/compose/ui/layout/IntrinsicMeasureScope;IIIIIIJ)I
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/ListItemKt;->calculateWidth-yeHjK3Y(Landroidx/compose/ui/layout/IntrinsicMeasureScope;IIIIIIJ)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$isSupportingMultilineHeuristic(Landroidx/compose/ui/unit/Density;I)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ListItemKt;->isSupportingMultilineHeuristic(Landroidx/compose/ui/unit/Density;I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$place(Landroidx/compose/ui/layout/MeasureScope;IILandroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;ZIII)Landroidx/compose/ui/layout/MeasureResult;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/ListItemKt;->place(Landroidx/compose/ui/layout/MeasureScope;IILandroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;ZIII)Landroidx/compose/ui/layout/MeasureResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$subtractConstraintSafely(II)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ListItemKt;->subtractConstraintSafely(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$verticalPadding-yh95HIg(I)F
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ListItemKt;->verticalPadding-yh95HIg(I)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final calculateHeight-N4Jib3Y(Landroidx/compose/ui/layout/IntrinsicMeasureScope;IIIIIIIJ)I
    .locals 2

    .line 1
    sget-object v0, Landroidx/compose/material3/ListItemType;->Companion:Landroidx/compose/material3/ListItemType$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/ListItemType$Companion;->getOneLine-AlXitO8()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {p6, v1}, Landroidx/compose/material3/ListItemType;->equals-impl0(II)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    sget-object p6, Landroidx/compose/material3/tokens/ListTokens;->INSTANCE:Landroidx/compose/material3/tokens/ListTokens;

    .line 14
    .line 15
    invoke-virtual {p6}, Landroidx/compose/material3/tokens/ListTokens;->getListItemOneLineContainerHeight-D9Ej5fM()F

    .line 16
    .line 17
    .line 18
    move-result p6

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/material3/ListItemType$Companion;->getTwoLine-AlXitO8()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {p6, v0}, Landroidx/compose/material3/ListItemType;->equals-impl0(II)Z

    .line 25
    .line 26
    .line 27
    move-result p6

    .line 28
    if-eqz p6, :cond_1

    .line 29
    .line 30
    sget-object p6, Landroidx/compose/material3/tokens/ListTokens;->INSTANCE:Landroidx/compose/material3/tokens/ListTokens;

    .line 31
    .line 32
    invoke-virtual {p6}, Landroidx/compose/material3/tokens/ListTokens;->getListItemTwoLineContainerHeight-D9Ej5fM()F

    .line 33
    .line 34
    .line 35
    move-result p6

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object p6, Landroidx/compose/material3/tokens/ListTokens;->INSTANCE:Landroidx/compose/material3/tokens/ListTokens;

    .line 38
    .line 39
    invoke-virtual {p6}, Landroidx/compose/material3/tokens/ListTokens;->getListItemThreeLineContainerHeight-D9Ej5fM()F

    .line 40
    .line 41
    .line 42
    move-result p6

    .line 43
    :goto_0
    invoke-static {p8, p9}, Landroidx/compose/ui/unit/Constraints;->getMinHeight-impl(J)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-interface {p0, p6}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    add-int/2addr p3, p4

    .line 56
    add-int/2addr p3, p5

    .line 57
    invoke-static {p3, p2}, Ljava/lang/Math;->max(II)I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    add-int/2addr p1, p7

    .line 66
    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    invoke-static {p8, p9}, Landroidx/compose/ui/unit/Constraints;->getMaxHeight-impl(J)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-le p0, p1, :cond_2

    .line 75
    .line 76
    return p1

    .line 77
    :cond_2
    return p0
.end method

.method private static final calculateWidth-yeHjK3Y(Landroidx/compose/ui/layout/IntrinsicMeasureScope;IIIIIIJ)I
    .locals 0

    .line 1
    invoke-static {p7, p8}, Landroidx/compose/ui/unit/Constraints;->getHasBoundedWidth-impl(J)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p7, p8}, Landroidx/compose/ui/unit/Constraints;->getMaxWidth-impl(J)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-static {p4, p5}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    invoke-static {p3, p0}, Ljava/lang/Math;->max(II)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p6, p1, p0, p2}, La5/a;->c(IIII)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method public static final getLeadingContentEndPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ListItemKt;->LeadingContentEndPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic getLeadingContentEndPadding$annotations()V
    .locals 0
    .annotation build Landroidx/annotation/VisibleForTesting;
    .end annotation

    .line 1
    return-void
.end method

.method public static final getListItemEndPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ListItemKt;->ListItemEndPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic getListItemEndPadding$annotations()V
    .locals 0
    .annotation build Landroidx/annotation/VisibleForTesting;
    .end annotation

    .line 1
    return-void
.end method

.method public static final getListItemStartPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ListItemKt;->ListItemStartPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic getListItemStartPadding$annotations()V
    .locals 0
    .annotation build Landroidx/annotation/VisibleForTesting;
    .end annotation

    .line 1
    return-void
.end method

.method public static final getListItemThreeLineVerticalPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ListItemKt;->ListItemThreeLineVerticalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic getListItemThreeLineVerticalPadding$annotations()V
    .locals 0
    .annotation build Landroidx/annotation/VisibleForTesting;
    .end annotation

    .line 1
    return-void
.end method

.method public static final getListItemVerticalPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ListItemKt;->ListItemVerticalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic getListItemVerticalPadding$annotations()V
    .locals 0
    .annotation build Landroidx/annotation/VisibleForTesting;
    .end annotation

    .line 1
    return-void
.end method

.method public static final getTrailingContentStartPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ListItemKt;->TrailingContentStartPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic getTrailingContentStartPadding$annotations()V
    .locals 0
    .annotation build Landroidx/annotation/VisibleForTesting;
    .end annotation

    .line 1
    return-void
.end method

.method private static final isSupportingMultilineHeuristic(Landroidx/compose/ui/unit/Density;I)Z
    .locals 2

    .line 1
    const/16 v0, 0x1e

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/compose/ui/unit/TextUnitKt;->getSp(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-interface {p0, v0, v1}, Landroidx/compose/ui/unit/Density;->roundToPx--R2X_6o(J)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-le p1, p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private static final place(Landroidx/compose/ui/layout/MeasureScope;IILandroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;ZIII)Landroidx/compose/ui/layout/MeasureResult;
    .locals 12

    .line 1
    new-instance v0, Landroidx/compose/material3/ListItemKt$place$1;

    .line 2
    .line 3
    move v10, p1

    .line 4
    move v9, p2

    .line 5
    move-object v1, p3

    .line 6
    move-object/from16 v2, p4

    .line 7
    .line 8
    move-object/from16 v6, p5

    .line 9
    .line 10
    move-object/from16 v7, p6

    .line 11
    .line 12
    move-object/from16 v8, p7

    .line 13
    .line 14
    move/from16 v4, p8

    .line 15
    .line 16
    move/from16 v3, p9

    .line 17
    .line 18
    move/from16 v11, p10

    .line 19
    .line 20
    move/from16 v5, p11

    .line 21
    .line 22
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/ListItemKt$place$1;-><init>(Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;IZILandroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;III)V

    .line 23
    .line 24
    .line 25
    const/4 p3, 0x4

    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x0

    .line 28
    move/from16 p4, p1

    .line 29
    .line 30
    move/from16 p5, p2

    .line 31
    .line 32
    move/from16 p8, p3

    .line 33
    .line 34
    move-object/from16 p7, v0

    .line 35
    .line 36
    move-object/from16 p9, v1

    .line 37
    .line 38
    move-object/from16 p6, v2

    .line 39
    .line 40
    move-object p3, p0

    .line 41
    invoke-static/range {p3 .. p9}, Landroidx/compose/ui/layout/MeasureScope;->layout$default(Landroidx/compose/ui/layout/MeasureScope;IILjava/util/Map;Ls9/c;ILjava/lang/Object;)Landroidx/compose/ui/layout/MeasureResult;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method private static final subtractConstraintSafely(II)I
    .locals 1

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    return p0

    .line 7
    :cond_0
    sub-int/2addr p0, p1

    .line 8
    return p0
.end method

.method private static final verticalPadding-yh95HIg(I)F
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/material3/ListItemType;->Companion:Landroidx/compose/material3/ListItemType$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/ListItemType$Companion;->getThreeLine-AlXitO8()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {p0, v0}, Landroidx/compose/material3/ListItemType;->equals-impl0(II)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    sget p0, Landroidx/compose/material3/ListItemKt;->ListItemThreeLineVerticalPadding:F

    .line 14
    .line 15
    return p0

    .line 16
    :cond_0
    sget p0, Landroidx/compose/material3/ListItemKt;->ListItemVerticalPadding:F

    .line 17
    .line 18
    return p0
.end method
