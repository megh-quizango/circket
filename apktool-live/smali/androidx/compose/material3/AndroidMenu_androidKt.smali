.class public final Landroidx/compose/material3/AndroidMenu_androidKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final DefaultMenuProperties:Landroidx/compose/ui/window/PopupProperties;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Landroidx/compose/ui/window/PopupProperties;

    .line 2
    .line 3
    const/16 v5, 0xe

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/window/PopupProperties;-><init>(ZZZZILkotlin/jvm/internal/k;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Landroidx/compose/material3/AndroidMenu_androidKt;->DefaultMenuProperties:Landroidx/compose/ui/window/PopupProperties;

    .line 14
    .line 15
    return-void
.end method

.method public static final synthetic DropdownMenu-4kj-_NE(ZLs9/a;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Ls9/f;Landroidx/compose/runtime/Composer;II)V
    .locals 28
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Ld9/e;
    .end annotation

    .line 1
    move/from16 v9, p9

    .line 2
    .line 3
    const v0, -0x43d36d5e

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p8

    .line 7
    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p10, 0x1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    or-int/lit8 v2, v9, 0x6

    .line 17
    .line 18
    move/from16 v10, p0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v9, 0x6

    .line 22
    .line 23
    move/from16 v10, p0

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v9

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v9

    .line 39
    :goto_1
    and-int/lit8 v3, p10, 0x2

    .line 40
    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 44
    .line 45
    move-object/from16 v11, p1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 49
    .line 50
    move-object/from16 v11, p1

    .line 51
    .line 52
    if-nez v3, :cond_5

    .line 53
    .line 54
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 59
    .line 60
    const/16 v3, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v3, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v2, v3

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v3, p10, 0x4

    .line 67
    .line 68
    if-eqz v3, :cond_7

    .line 69
    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 71
    .line 72
    :cond_6
    move-object/from16 v4, p2

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v4, v9, 0x180

    .line 76
    .line 77
    if-nez v4, :cond_6

    .line 78
    .line 79
    move-object/from16 v4, p2

    .line 80
    .line 81
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_8

    .line 86
    .line 87
    const/16 v5, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v5, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v2, v5

    .line 93
    :goto_5
    and-int/lit8 v5, p10, 0x8

    .line 94
    .line 95
    if-eqz v5, :cond_a

    .line 96
    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 98
    .line 99
    :cond_9
    move-wide/from16 v6, p3

    .line 100
    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v6, v9, 0xc00

    .line 103
    .line 104
    if-nez v6, :cond_9

    .line 105
    .line 106
    move-wide/from16 v6, p3

    .line 107
    .line 108
    invoke-interface {v1, v6, v7}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-eqz v8, :cond_b

    .line 113
    .line 114
    const/16 v8, 0x800

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v8, 0x400

    .line 118
    .line 119
    :goto_6
    or-int/2addr v2, v8

    .line 120
    :goto_7
    and-int/lit16 v8, v9, 0x6000

    .line 121
    .line 122
    if-nez v8, :cond_e

    .line 123
    .line 124
    and-int/lit8 v8, p10, 0x10

    .line 125
    .line 126
    if-nez v8, :cond_c

    .line 127
    .line 128
    move-object/from16 v8, p5

    .line 129
    .line 130
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v12

    .line 134
    if-eqz v12, :cond_d

    .line 135
    .line 136
    const/16 v12, 0x4000

    .line 137
    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v8, p5

    .line 140
    .line 141
    :cond_d
    const/16 v12, 0x2000

    .line 142
    .line 143
    :goto_8
    or-int/2addr v2, v12

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v8, p5

    .line 146
    .line 147
    :goto_9
    and-int/lit8 v12, p10, 0x20

    .line 148
    .line 149
    const/high16 v13, 0x30000

    .line 150
    .line 151
    if-eqz v12, :cond_10

    .line 152
    .line 153
    or-int/2addr v2, v13

    .line 154
    :cond_f
    move-object/from16 v13, p6

    .line 155
    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v13, v9

    .line 158
    if-nez v13, :cond_f

    .line 159
    .line 160
    move-object/from16 v13, p6

    .line 161
    .line 162
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v14

    .line 166
    if-eqz v14, :cond_11

    .line 167
    .line 168
    const/high16 v14, 0x20000

    .line 169
    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v14, 0x10000

    .line 172
    .line 173
    :goto_a
    or-int/2addr v2, v14

    .line 174
    :goto_b
    and-int/lit8 v14, p10, 0x40

    .line 175
    .line 176
    const/high16 v15, 0x180000

    .line 177
    .line 178
    if-eqz v14, :cond_13

    .line 179
    .line 180
    or-int/2addr v2, v15

    .line 181
    :cond_12
    move-object/from16 v14, p7

    .line 182
    .line 183
    goto :goto_d

    .line 184
    :cond_13
    and-int v14, v9, v15

    .line 185
    .line 186
    if-nez v14, :cond_12

    .line 187
    .line 188
    move-object/from16 v14, p7

    .line 189
    .line 190
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v15

    .line 194
    if-eqz v15, :cond_14

    .line 195
    .line 196
    const/high16 v15, 0x100000

    .line 197
    .line 198
    goto :goto_c

    .line 199
    :cond_14
    const/high16 v15, 0x80000

    .line 200
    .line 201
    :goto_c
    or-int/2addr v2, v15

    .line 202
    :goto_d
    const v15, 0x92493

    .line 203
    .line 204
    .line 205
    and-int/2addr v15, v2

    .line 206
    const v0, 0x92492

    .line 207
    .line 208
    .line 209
    if-ne v15, v0, :cond_16

    .line 210
    .line 211
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-nez v0, :cond_15

    .line 216
    .line 217
    goto :goto_e

    .line 218
    :cond_15
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 219
    .line 220
    .line 221
    move-object/from16 v24, v1

    .line 222
    .line 223
    move-object v3, v4

    .line 224
    move-wide v4, v6

    .line 225
    move-object v6, v8

    .line 226
    move-object v7, v13

    .line 227
    goto/16 :goto_13

    .line 228
    .line 229
    :cond_16
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 230
    .line 231
    .line 232
    and-int/lit8 v0, v9, 0x1

    .line 233
    .line 234
    const v15, -0xe001

    .line 235
    .line 236
    .line 237
    if-eqz v0, :cond_19

    .line 238
    .line 239
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-eqz v0, :cond_17

    .line 244
    .line 245
    goto :goto_10

    .line 246
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 247
    .line 248
    .line 249
    and-int/lit8 v0, p10, 0x10

    .line 250
    .line 251
    if-eqz v0, :cond_18

    .line 252
    .line 253
    and-int/2addr v2, v15

    .line 254
    :cond_18
    move-object v12, v4

    .line 255
    :goto_f
    move-object v15, v8

    .line 256
    move-object/from16 v16, v13

    .line 257
    .line 258
    const v0, -0x43d36d5e

    .line 259
    .line 260
    .line 261
    move-wide v13, v6

    .line 262
    goto :goto_12

    .line 263
    :cond_19
    :goto_10
    if-eqz v3, :cond_1a

    .line 264
    .line 265
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 266
    .line 267
    goto :goto_11

    .line 268
    :cond_1a
    move-object v0, v4

    .line 269
    :goto_11
    const/4 v3, 0x0

    .line 270
    if-eqz v5, :cond_1b

    .line 271
    .line 272
    int-to-float v4, v3

    .line 273
    invoke-static {v4}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 274
    .line 275
    .line 276
    move-result v5

    .line 277
    invoke-static {v4}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 278
    .line 279
    .line 280
    move-result v4

    .line 281
    invoke-static {v5, v4}, Landroidx/compose/ui/unit/DpKt;->DpOffset-YgX7TsA(FF)J

    .line 282
    .line 283
    .line 284
    move-result-wide v4

    .line 285
    move-wide v6, v4

    .line 286
    :cond_1b
    and-int/lit8 v4, p10, 0x10

    .line 287
    .line 288
    if-eqz v4, :cond_1c

    .line 289
    .line 290
    const/4 v4, 0x1

    .line 291
    invoke-static {v3, v1, v3, v4}, Landroidx/compose/foundation/ScrollKt;->rememberScrollState(ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    and-int/2addr v2, v15

    .line 296
    move-object v8, v3

    .line 297
    :cond_1c
    if-eqz v12, :cond_1d

    .line 298
    .line 299
    new-instance v17, Landroidx/compose/ui/window/PopupProperties;

    .line 300
    .line 301
    const/16 v22, 0xe

    .line 302
    .line 303
    const/16 v23, 0x0

    .line 304
    .line 305
    const/16 v18, 0x1

    .line 306
    .line 307
    const/16 v19, 0x0

    .line 308
    .line 309
    const/16 v20, 0x0

    .line 310
    .line 311
    const/16 v21, 0x0

    .line 312
    .line 313
    invoke-direct/range {v17 .. v23}, Landroidx/compose/ui/window/PopupProperties;-><init>(ZZZZILkotlin/jvm/internal/k;)V

    .line 314
    .line 315
    .line 316
    move-object v12, v0

    .line 317
    move-wide v13, v6

    .line 318
    move-object v15, v8

    .line 319
    move-object/from16 v16, v17

    .line 320
    .line 321
    const v0, -0x43d36d5e

    .line 322
    .line 323
    .line 324
    goto :goto_12

    .line 325
    :cond_1d
    move-object v12, v0

    .line 326
    goto :goto_f

    .line 327
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 328
    .line 329
    .line 330
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 331
    .line 332
    .line 333
    move-result v3

    .line 334
    if-eqz v3, :cond_1e

    .line 335
    .line 336
    const/4 v3, -0x1

    .line 337
    const-string v4, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:123)"

    .line 338
    .line 339
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 340
    .line 341
    .line 342
    :cond_1e
    sget-object v0, Landroidx/compose/material3/MenuDefaults;->INSTANCE:Landroidx/compose/material3/MenuDefaults;

    .line 343
    .line 344
    const/4 v3, 0x6

    .line 345
    invoke-virtual {v0, v1, v3}, Landroidx/compose/material3/MenuDefaults;->getShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 346
    .line 347
    .line 348
    move-result-object v17

    .line 349
    invoke-virtual {v0, v1, v3}, Landroidx/compose/material3/MenuDefaults;->getContainerColor(Landroidx/compose/runtime/Composer;I)J

    .line 350
    .line 351
    .line 352
    move-result-wide v18

    .line 353
    invoke-virtual {v0}, Landroidx/compose/material3/MenuDefaults;->getTonalElevation-D9Ej5fM()F

    .line 354
    .line 355
    .line 356
    move-result v20

    .line 357
    invoke-virtual {v0}, Landroidx/compose/material3/MenuDefaults;->getShadowElevation-D9Ej5fM()F

    .line 358
    .line 359
    .line 360
    move-result v21

    .line 361
    and-int/lit8 v0, v2, 0xe

    .line 362
    .line 363
    const/high16 v4, 0x36000000

    .line 364
    .line 365
    or-int/2addr v0, v4

    .line 366
    and-int/lit8 v4, v2, 0x70

    .line 367
    .line 368
    or-int/2addr v0, v4

    .line 369
    and-int/lit16 v4, v2, 0x380

    .line 370
    .line 371
    or-int/2addr v0, v4

    .line 372
    and-int/lit16 v4, v2, 0x1c00

    .line 373
    .line 374
    or-int/2addr v0, v4

    .line 375
    const v4, 0xe000

    .line 376
    .line 377
    .line 378
    and-int/2addr v4, v2

    .line 379
    or-int/2addr v0, v4

    .line 380
    const/high16 v4, 0x70000

    .line 381
    .line 382
    and-int/2addr v4, v2

    .line 383
    or-int v25, v0, v4

    .line 384
    .line 385
    shr-int/lit8 v0, v2, 0xf

    .line 386
    .line 387
    and-int/lit8 v0, v0, 0x70

    .line 388
    .line 389
    or-int/lit8 v26, v0, 0x6

    .line 390
    .line 391
    const/16 v27, 0x0

    .line 392
    .line 393
    const/16 v22, 0x0

    .line 394
    .line 395
    move-object/from16 v23, p7

    .line 396
    .line 397
    move-object/from16 v24, v1

    .line 398
    .line 399
    invoke-static/range {v10 .. v27}, Landroidx/compose/material3/AndroidMenu_androidKt;->DropdownMenu-IlH_yew(ZLs9/a;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Ls9/f;Landroidx/compose/runtime/Composer;III)V

    .line 400
    .line 401
    .line 402
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    if-eqz v0, :cond_1f

    .line 407
    .line 408
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 409
    .line 410
    .line 411
    :cond_1f
    move-object v3, v12

    .line 412
    move-wide v4, v13

    .line 413
    move-object v6, v15

    .line 414
    move-object/from16 v7, v16

    .line 415
    .line 416
    :goto_13
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 417
    .line 418
    .line 419
    move-result-object v11

    .line 420
    if-eqz v11, :cond_20

    .line 421
    .line 422
    new-instance v0, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$3;

    .line 423
    .line 424
    move/from16 v1, p0

    .line 425
    .line 426
    move-object/from16 v2, p1

    .line 427
    .line 428
    move-object/from16 v8, p7

    .line 429
    .line 430
    move/from16 v10, p10

    .line 431
    .line 432
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$3;-><init>(ZLs9/a;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Ls9/f;II)V

    .line 433
    .line 434
    .line 435
    invoke-interface {v11, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 436
    .line 437
    .line 438
    :cond_20
    return-void
.end method

.method public static final synthetic DropdownMenu-ILWXrKs(ZLs9/a;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/window/PopupProperties;Ls9/f;Landroidx/compose/runtime/Composer;II)V
    .locals 27
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Ld9/e;
    .end annotation

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const v0, 0x152639aa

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
    and-int/lit8 v2, p9, 0x1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    or-int/lit8 v2, v8, 0x6

    .line 17
    .line 18
    move/from16 v9, p0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 22
    .line 23
    move/from16 v9, p0

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v8

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v8

    .line 39
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 40
    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 44
    .line 45
    move-object/from16 v10, p1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v3, v8, 0x30

    .line 49
    .line 50
    move-object/from16 v10, p1

    .line 51
    .line 52
    if-nez v3, :cond_5

    .line 53
    .line 54
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 59
    .line 60
    const/16 v3, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v3, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v2, v3

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v3, p9, 0x4

    .line 67
    .line 68
    if-eqz v3, :cond_7

    .line 69
    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 71
    .line 72
    :cond_6
    move-object/from16 v4, p2

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v4, v8, 0x180

    .line 76
    .line 77
    if-nez v4, :cond_6

    .line 78
    .line 79
    move-object/from16 v4, p2

    .line 80
    .line 81
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_8

    .line 86
    .line 87
    const/16 v5, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v5, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v2, v5

    .line 93
    :goto_5
    and-int/lit8 v5, p9, 0x8

    .line 94
    .line 95
    if-eqz v5, :cond_a

    .line 96
    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 98
    .line 99
    :cond_9
    move-wide/from16 v6, p3

    .line 100
    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v6, v8, 0xc00

    .line 103
    .line 104
    if-nez v6, :cond_9

    .line 105
    .line 106
    move-wide/from16 v6, p3

    .line 107
    .line 108
    invoke-interface {v1, v6, v7}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 109
    .line 110
    .line 111
    move-result v11

    .line 112
    if-eqz v11, :cond_b

    .line 113
    .line 114
    const/16 v11, 0x800

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v11, 0x400

    .line 118
    .line 119
    :goto_6
    or-int/2addr v2, v11

    .line 120
    :goto_7
    and-int/lit8 v11, p9, 0x10

    .line 121
    .line 122
    if-eqz v11, :cond_d

    .line 123
    .line 124
    or-int/lit16 v2, v2, 0x6000

    .line 125
    .line 126
    :cond_c
    move-object/from16 v12, p5

    .line 127
    .line 128
    goto :goto_9

    .line 129
    :cond_d
    and-int/lit16 v12, v8, 0x6000

    .line 130
    .line 131
    if-nez v12, :cond_c

    .line 132
    .line 133
    move-object/from16 v12, p5

    .line 134
    .line 135
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v13

    .line 139
    if-eqz v13, :cond_e

    .line 140
    .line 141
    const/16 v13, 0x4000

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_e
    const/16 v13, 0x2000

    .line 145
    .line 146
    :goto_8
    or-int/2addr v2, v13

    .line 147
    :goto_9
    and-int/lit8 v13, p9, 0x20

    .line 148
    .line 149
    const/high16 v14, 0x30000

    .line 150
    .line 151
    if-eqz v13, :cond_10

    .line 152
    .line 153
    or-int/2addr v2, v14

    .line 154
    :cond_f
    move-object/from16 v13, p6

    .line 155
    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int v13, v8, v14

    .line 158
    .line 159
    if-nez v13, :cond_f

    .line 160
    .line 161
    move-object/from16 v13, p6

    .line 162
    .line 163
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v14

    .line 167
    if-eqz v14, :cond_11

    .line 168
    .line 169
    const/high16 v14, 0x20000

    .line 170
    .line 171
    goto :goto_a

    .line 172
    :cond_11
    const/high16 v14, 0x10000

    .line 173
    .line 174
    :goto_a
    or-int/2addr v2, v14

    .line 175
    :goto_b
    const v14, 0x12493

    .line 176
    .line 177
    .line 178
    and-int/2addr v14, v2

    .line 179
    const v15, 0x12492

    .line 180
    .line 181
    .line 182
    if-ne v14, v15, :cond_13

    .line 183
    .line 184
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 185
    .line 186
    .line 187
    move-result v14

    .line 188
    if-nez v14, :cond_12

    .line 189
    .line 190
    goto :goto_c

    .line 191
    :cond_12
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 192
    .line 193
    .line 194
    move-object/from16 v23, v1

    .line 195
    .line 196
    move-object v3, v4

    .line 197
    move-wide v4, v6

    .line 198
    move-object v6, v12

    .line 199
    goto/16 :goto_f

    .line 200
    .line 201
    :cond_13
    :goto_c
    if-eqz v3, :cond_14

    .line 202
    .line 203
    sget-object v3, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 204
    .line 205
    goto :goto_d

    .line 206
    :cond_14
    move-object v3, v4

    .line 207
    :goto_d
    const/4 v4, 0x0

    .line 208
    if-eqz v5, :cond_15

    .line 209
    .line 210
    int-to-float v5, v4

    .line 211
    invoke-static {v5}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    invoke-static {v5}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    invoke-static {v6, v5}, Landroidx/compose/ui/unit/DpKt;->DpOffset-YgX7TsA(FF)J

    .line 220
    .line 221
    .line 222
    move-result-wide v5

    .line 223
    move-wide v6, v5

    .line 224
    :cond_15
    if-eqz v11, :cond_16

    .line 225
    .line 226
    new-instance v14, Landroidx/compose/ui/window/PopupProperties;

    .line 227
    .line 228
    const/16 v19, 0xe

    .line 229
    .line 230
    const/16 v20, 0x0

    .line 231
    .line 232
    const/4 v15, 0x1

    .line 233
    const/16 v16, 0x0

    .line 234
    .line 235
    const/16 v17, 0x0

    .line 236
    .line 237
    const/16 v18, 0x0

    .line 238
    .line 239
    invoke-direct/range {v14 .. v20}, Landroidx/compose/ui/window/PopupProperties;-><init>(ZZZZILkotlin/jvm/internal/k;)V

    .line 240
    .line 241
    .line 242
    move-object v15, v14

    .line 243
    goto :goto_e

    .line 244
    :cond_16
    move-object v15, v12

    .line 245
    :goto_e
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-eqz v5, :cond_17

    .line 250
    .line 251
    const/4 v5, -0x1

    .line 252
    const-string v11, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:158)"

    .line 253
    .line 254
    invoke-static {v0, v2, v5, v11}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 255
    .line 256
    .line 257
    :cond_17
    const/4 v0, 0x1

    .line 258
    invoke-static {v4, v1, v4, v0}, Landroidx/compose/foundation/ScrollKt;->rememberScrollState(ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;

    .line 259
    .line 260
    .line 261
    move-result-object v14

    .line 262
    and-int/lit16 v0, v2, 0x1ffe

    .line 263
    .line 264
    shl-int/lit8 v4, v2, 0x3

    .line 265
    .line 266
    const/high16 v5, 0x70000

    .line 267
    .line 268
    and-int/2addr v4, v5

    .line 269
    or-int v24, v0, v4

    .line 270
    .line 271
    shr-int/lit8 v0, v2, 0xc

    .line 272
    .line 273
    and-int/lit8 v25, v0, 0x70

    .line 274
    .line 275
    const/16 v26, 0x7c0

    .line 276
    .line 277
    const/16 v16, 0x0

    .line 278
    .line 279
    const-wide/16 v17, 0x0

    .line 280
    .line 281
    const/16 v19, 0x0

    .line 282
    .line 283
    const/16 v20, 0x0

    .line 284
    .line 285
    const/16 v21, 0x0

    .line 286
    .line 287
    move-object/from16 v23, v1

    .line 288
    .line 289
    move-object v11, v3

    .line 290
    move-object/from16 v22, v13

    .line 291
    .line 292
    move-wide v12, v6

    .line 293
    invoke-static/range {v9 .. v26}, Landroidx/compose/material3/AndroidMenu_androidKt;->DropdownMenu-IlH_yew(ZLs9/a;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Ls9/f;Landroidx/compose/runtime/Composer;III)V

    .line 294
    .line 295
    .line 296
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-eqz v0, :cond_18

    .line 301
    .line 302
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 303
    .line 304
    .line 305
    :cond_18
    move-object v3, v11

    .line 306
    move-wide v4, v12

    .line 307
    move-object v6, v15

    .line 308
    :goto_f
    invoke-interface/range {v23 .. v23}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    if-eqz v10, :cond_19

    .line 313
    .line 314
    new-instance v0, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$4;

    .line 315
    .line 316
    move/from16 v1, p0

    .line 317
    .line 318
    move-object/from16 v2, p1

    .line 319
    .line 320
    move-object/from16 v7, p6

    .line 321
    .line 322
    move/from16 v9, p9

    .line 323
    .line 324
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$4;-><init>(ZLs9/a;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/window/PopupProperties;Ls9/f;II)V

    .line 325
    .line 326
    .line 327
    invoke-interface {v10, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 328
    .line 329
    .line 330
    :cond_19
    return-void
.end method

.method public static final DropdownMenu-IlH_yew(ZLs9/a;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Ls9/f;Landroidx/compose/runtime/Composer;III)V
    .locals 37
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ls9/a;",
            "Landroidx/compose/ui/Modifier;",
            "J",
            "Landroidx/compose/foundation/ScrollState;",
            "Landroidx/compose/ui/window/PopupProperties;",
            "Landroidx/compose/ui/graphics/Shape;",
            "JFF",
            "Landroidx/compose/foundation/BorderStroke;",
            "Ls9/f;",
            "Landroidx/compose/runtime/Composer;",
            "III)V"
        }
    .end annotation

    .line 1
    move/from16 v15, p15

    .line 2
    .line 3
    move/from16 v0, p17

    .line 4
    .line 5
    const v1, 0x55597dec

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p14

    .line 9
    .line 10
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    and-int/lit8 v3, v0, 0x1

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    or-int/lit8 v3, v15, 0x6

    .line 19
    .line 20
    move v6, v3

    .line 21
    move/from16 v3, p0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v3, v15, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_2

    .line 27
    .line 28
    move/from16 v3, p0

    .line 29
    .line 30
    invoke-interface {v2, v3}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_1

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v6, 0x2

    .line 39
    :goto_0
    or-int/2addr v6, v15

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move/from16 v3, p0

    .line 42
    .line 43
    move v6, v15

    .line 44
    :goto_1
    and-int/lit8 v7, v0, 0x2

    .line 45
    .line 46
    if-eqz v7, :cond_4

    .line 47
    .line 48
    or-int/lit8 v6, v6, 0x30

    .line 49
    .line 50
    :cond_3
    move-object/from16 v7, p1

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    and-int/lit8 v7, v15, 0x30

    .line 54
    .line 55
    if-nez v7, :cond_3

    .line 56
    .line 57
    move-object/from16 v7, p1

    .line 58
    .line 59
    invoke-interface {v2, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v10

    .line 63
    if-eqz v10, :cond_5

    .line 64
    .line 65
    const/16 v10, 0x20

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const/16 v10, 0x10

    .line 69
    .line 70
    :goto_2
    or-int/2addr v6, v10

    .line 71
    :goto_3
    and-int/lit8 v10, v0, 0x4

    .line 72
    .line 73
    if-eqz v10, :cond_7

    .line 74
    .line 75
    or-int/lit16 v6, v6, 0x180

    .line 76
    .line 77
    :cond_6
    move-object/from16 v11, p2

    .line 78
    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v11, v15, 0x180

    .line 81
    .line 82
    if-nez v11, :cond_6

    .line 83
    .line 84
    move-object/from16 v11, p2

    .line 85
    .line 86
    invoke-interface {v2, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    if-eqz v12, :cond_8

    .line 91
    .line 92
    const/16 v12, 0x100

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v12, 0x80

    .line 96
    .line 97
    :goto_4
    or-int/2addr v6, v12

    .line 98
    :goto_5
    and-int/lit8 v12, v0, 0x8

    .line 99
    .line 100
    if-eqz v12, :cond_9

    .line 101
    .line 102
    or-int/lit16 v6, v6, 0xc00

    .line 103
    .line 104
    move-wide/from16 v8, p3

    .line 105
    .line 106
    goto :goto_7

    .line 107
    :cond_9
    and-int/lit16 v14, v15, 0xc00

    .line 108
    .line 109
    move-wide/from16 v8, p3

    .line 110
    .line 111
    if-nez v14, :cond_b

    .line 112
    .line 113
    invoke-interface {v2, v8, v9}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 114
    .line 115
    .line 116
    move-result v16

    .line 117
    if-eqz v16, :cond_a

    .line 118
    .line 119
    const/16 v16, 0x800

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_a
    const/16 v16, 0x400

    .line 123
    .line 124
    :goto_6
    or-int v6, v6, v16

    .line 125
    .line 126
    :cond_b
    :goto_7
    and-int/lit16 v4, v15, 0x6000

    .line 127
    .line 128
    if-nez v4, :cond_e

    .line 129
    .line 130
    and-int/lit8 v4, v0, 0x10

    .line 131
    .line 132
    if-nez v4, :cond_c

    .line 133
    .line 134
    move-object/from16 v4, p5

    .line 135
    .line 136
    invoke-interface {v2, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v17

    .line 140
    if-eqz v17, :cond_d

    .line 141
    .line 142
    const/16 v17, 0x4000

    .line 143
    .line 144
    goto :goto_8

    .line 145
    :cond_c
    move-object/from16 v4, p5

    .line 146
    .line 147
    :cond_d
    const/16 v17, 0x2000

    .line 148
    .line 149
    :goto_8
    or-int v6, v6, v17

    .line 150
    .line 151
    goto :goto_9

    .line 152
    :cond_e
    move-object/from16 v4, p5

    .line 153
    .line 154
    :goto_9
    and-int/lit8 v17, v0, 0x20

    .line 155
    .line 156
    const/high16 v18, 0x30000

    .line 157
    .line 158
    if-eqz v17, :cond_f

    .line 159
    .line 160
    or-int v6, v6, v18

    .line 161
    .line 162
    move-object/from16 v14, p6

    .line 163
    .line 164
    goto :goto_b

    .line 165
    :cond_f
    and-int v18, v15, v18

    .line 166
    .line 167
    move-object/from16 v14, p6

    .line 168
    .line 169
    if-nez v18, :cond_11

    .line 170
    .line 171
    invoke-interface {v2, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v19

    .line 175
    if-eqz v19, :cond_10

    .line 176
    .line 177
    const/high16 v19, 0x20000

    .line 178
    .line 179
    goto :goto_a

    .line 180
    :cond_10
    const/high16 v19, 0x10000

    .line 181
    .line 182
    :goto_a
    or-int v6, v6, v19

    .line 183
    .line 184
    :cond_11
    :goto_b
    const/high16 v19, 0x180000

    .line 185
    .line 186
    and-int v19, v15, v19

    .line 187
    .line 188
    if-nez v19, :cond_13

    .line 189
    .line 190
    and-int/lit8 v19, v0, 0x40

    .line 191
    .line 192
    move-object/from16 v13, p7

    .line 193
    .line 194
    if-nez v19, :cond_12

    .line 195
    .line 196
    invoke-interface {v2, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v20

    .line 200
    if-eqz v20, :cond_12

    .line 201
    .line 202
    const/high16 v20, 0x100000

    .line 203
    .line 204
    goto :goto_c

    .line 205
    :cond_12
    const/high16 v20, 0x80000

    .line 206
    .line 207
    :goto_c
    or-int v6, v6, v20

    .line 208
    .line 209
    goto :goto_d

    .line 210
    :cond_13
    move-object/from16 v13, p7

    .line 211
    .line 212
    :goto_d
    const/high16 v20, 0xc00000

    .line 213
    .line 214
    and-int v20, v15, v20

    .line 215
    .line 216
    if-nez v20, :cond_15

    .line 217
    .line 218
    and-int/lit16 v5, v0, 0x80

    .line 219
    .line 220
    move-wide/from16 v3, p8

    .line 221
    .line 222
    if-nez v5, :cond_14

    .line 223
    .line 224
    invoke-interface {v2, v3, v4}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_14

    .line 229
    .line 230
    const/high16 v5, 0x800000

    .line 231
    .line 232
    goto :goto_e

    .line 233
    :cond_14
    const/high16 v5, 0x400000

    .line 234
    .line 235
    :goto_e
    or-int/2addr v6, v5

    .line 236
    goto :goto_f

    .line 237
    :cond_15
    move-wide/from16 v3, p8

    .line 238
    .line 239
    :goto_f
    and-int/lit16 v5, v0, 0x100

    .line 240
    .line 241
    const/high16 v21, 0x6000000

    .line 242
    .line 243
    if-eqz v5, :cond_16

    .line 244
    .line 245
    or-int v6, v6, v21

    .line 246
    .line 247
    move/from16 v1, p10

    .line 248
    .line 249
    goto :goto_11

    .line 250
    :cond_16
    and-int v21, v15, v21

    .line 251
    .line 252
    move/from16 v1, p10

    .line 253
    .line 254
    if-nez v21, :cond_18

    .line 255
    .line 256
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 257
    .line 258
    .line 259
    move-result v22

    .line 260
    if-eqz v22, :cond_17

    .line 261
    .line 262
    const/high16 v22, 0x4000000

    .line 263
    .line 264
    goto :goto_10

    .line 265
    :cond_17
    const/high16 v22, 0x2000000

    .line 266
    .line 267
    :goto_10
    or-int v6, v6, v22

    .line 268
    .line 269
    :cond_18
    :goto_11
    and-int/lit16 v1, v0, 0x200

    .line 270
    .line 271
    const/high16 v22, 0x30000000

    .line 272
    .line 273
    if-eqz v1, :cond_1a

    .line 274
    .line 275
    or-int v6, v6, v22

    .line 276
    .line 277
    :cond_19
    move/from16 v22, v1

    .line 278
    .line 279
    move/from16 v1, p11

    .line 280
    .line 281
    goto :goto_13

    .line 282
    :cond_1a
    and-int v22, v15, v22

    .line 283
    .line 284
    if-nez v22, :cond_19

    .line 285
    .line 286
    move/from16 v22, v1

    .line 287
    .line 288
    move/from16 v1, p11

    .line 289
    .line 290
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 291
    .line 292
    .line 293
    move-result v23

    .line 294
    if-eqz v23, :cond_1b

    .line 295
    .line 296
    const/high16 v23, 0x20000000

    .line 297
    .line 298
    goto :goto_12

    .line 299
    :cond_1b
    const/high16 v23, 0x10000000

    .line 300
    .line 301
    :goto_12
    or-int v6, v6, v23

    .line 302
    .line 303
    :goto_13
    and-int/lit16 v1, v0, 0x400

    .line 304
    .line 305
    if-eqz v1, :cond_1c

    .line 306
    .line 307
    or-int/lit8 v16, p16, 0x6

    .line 308
    .line 309
    move/from16 v23, v1

    .line 310
    .line 311
    move-object/from16 v1, p12

    .line 312
    .line 313
    goto :goto_15

    .line 314
    :cond_1c
    and-int/lit8 v23, p16, 0x6

    .line 315
    .line 316
    if-nez v23, :cond_1e

    .line 317
    .line 318
    move/from16 v23, v1

    .line 319
    .line 320
    move-object/from16 v1, p12

    .line 321
    .line 322
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v24

    .line 326
    if-eqz v24, :cond_1d

    .line 327
    .line 328
    const/16 v16, 0x4

    .line 329
    .line 330
    goto :goto_14

    .line 331
    :cond_1d
    const/16 v16, 0x2

    .line 332
    .line 333
    :goto_14
    or-int v16, p16, v16

    .line 334
    .line 335
    goto :goto_15

    .line 336
    :cond_1e
    move/from16 v23, v1

    .line 337
    .line 338
    move-object/from16 v1, p12

    .line 339
    .line 340
    move/from16 v16, p16

    .line 341
    .line 342
    :goto_15
    and-int/lit16 v1, v0, 0x800

    .line 343
    .line 344
    if-eqz v1, :cond_1f

    .line 345
    .line 346
    or-int/lit8 v16, v16, 0x30

    .line 347
    .line 348
    :goto_16
    move/from16 v1, v16

    .line 349
    .line 350
    goto :goto_18

    .line 351
    :cond_1f
    and-int/lit8 v1, p16, 0x30

    .line 352
    .line 353
    if-nez v1, :cond_21

    .line 354
    .line 355
    move-object/from16 v1, p13

    .line 356
    .line 357
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v24

    .line 361
    if-eqz v24, :cond_20

    .line 362
    .line 363
    const/16 v18, 0x20

    .line 364
    .line 365
    goto :goto_17

    .line 366
    :cond_20
    const/16 v18, 0x10

    .line 367
    .line 368
    :goto_17
    or-int v16, v16, v18

    .line 369
    .line 370
    goto :goto_16

    .line 371
    :cond_21
    move-object/from16 v1, p13

    .line 372
    .line 373
    goto :goto_16

    .line 374
    :goto_18
    const v16, 0x12492493

    .line 375
    .line 376
    .line 377
    and-int v3, v6, v16

    .line 378
    .line 379
    const v4, 0x12492492

    .line 380
    .line 381
    .line 382
    if-ne v3, v4, :cond_23

    .line 383
    .line 384
    and-int/lit8 v3, v1, 0x13

    .line 385
    .line 386
    const/16 v4, 0x12

    .line 387
    .line 388
    if-ne v3, v4, :cond_23

    .line 389
    .line 390
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 391
    .line 392
    .line 393
    move-result v3

    .line 394
    if-nez v3, :cond_22

    .line 395
    .line 396
    goto :goto_1a

    .line 397
    :cond_22
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 398
    .line 399
    .line 400
    move-object/from16 v6, p5

    .line 401
    .line 402
    move/from16 v12, p11

    .line 403
    .line 404
    move-object v1, v2

    .line 405
    move-wide v4, v8

    .line 406
    move-object v3, v11

    .line 407
    move-object v8, v13

    .line 408
    move-wide/from16 v9, p8

    .line 409
    .line 410
    move/from16 v11, p10

    .line 411
    .line 412
    move-object/from16 v13, p12

    .line 413
    .line 414
    :goto_19
    move-object v7, v14

    .line 415
    goto/16 :goto_26

    .line 416
    .line 417
    :cond_23
    :goto_1a
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 418
    .line 419
    .line 420
    and-int/lit8 v3, v15, 0x1

    .line 421
    .line 422
    const v16, -0xe001

    .line 423
    .line 424
    .line 425
    const p14, -0x380001

    .line 426
    .line 427
    .line 428
    const/4 v4, 0x1

    .line 429
    if-eqz v3, :cond_28

    .line 430
    .line 431
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 432
    .line 433
    .line 434
    move-result v3

    .line 435
    if-eqz v3, :cond_24

    .line 436
    .line 437
    goto :goto_1b

    .line 438
    :cond_24
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 439
    .line 440
    .line 441
    and-int/lit8 v3, v0, 0x10

    .line 442
    .line 443
    if-eqz v3, :cond_25

    .line 444
    .line 445
    and-int v6, v6, v16

    .line 446
    .line 447
    :cond_25
    and-int/lit8 v3, v0, 0x40

    .line 448
    .line 449
    if-eqz v3, :cond_26

    .line 450
    .line 451
    and-int v6, v6, p14

    .line 452
    .line 453
    :cond_26
    and-int/lit16 v3, v0, 0x80

    .line 454
    .line 455
    if-eqz v3, :cond_27

    .line 456
    .line 457
    const v3, -0x1c00001

    .line 458
    .line 459
    .line 460
    and-int/2addr v6, v3

    .line 461
    :cond_27
    move-object/from16 v28, p5

    .line 462
    .line 463
    move-wide/from16 v30, p8

    .line 464
    .line 465
    move/from16 v32, p10

    .line 466
    .line 467
    move/from16 v33, p11

    .line 468
    .line 469
    move-object/from16 v34, p12

    .line 470
    .line 471
    move-object/from16 v25, v11

    .line 472
    .line 473
    move-object/from16 v29, v13

    .line 474
    .line 475
    goto/16 :goto_22

    .line 476
    .line 477
    :cond_28
    :goto_1b
    if-eqz v10, :cond_29

    .line 478
    .line 479
    sget-object v3, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 480
    .line 481
    goto :goto_1c

    .line 482
    :cond_29
    move-object v3, v11

    .line 483
    :goto_1c
    const/4 v10, 0x0

    .line 484
    if-eqz v12, :cond_2a

    .line 485
    .line 486
    int-to-float v8, v10

    .line 487
    invoke-static {v8}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 488
    .line 489
    .line 490
    move-result v9

    .line 491
    invoke-static {v8}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 492
    .line 493
    .line 494
    move-result v8

    .line 495
    invoke-static {v9, v8}, Landroidx/compose/ui/unit/DpKt;->DpOffset-YgX7TsA(FF)J

    .line 496
    .line 497
    .line 498
    move-result-wide v8

    .line 499
    :cond_2a
    and-int/lit8 v11, v0, 0x10

    .line 500
    .line 501
    if-eqz v11, :cond_2b

    .line 502
    .line 503
    invoke-static {v10, v2, v10, v4}, Landroidx/compose/foundation/ScrollKt;->rememberScrollState(ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;

    .line 504
    .line 505
    .line 506
    move-result-object v11

    .line 507
    and-int v6, v6, v16

    .line 508
    .line 509
    goto :goto_1d

    .line 510
    :cond_2b
    move-object/from16 v11, p5

    .line 511
    .line 512
    :goto_1d
    if-eqz v17, :cond_2c

    .line 513
    .line 514
    sget-object v12, Landroidx/compose/material3/AndroidMenu_androidKt;->DefaultMenuProperties:Landroidx/compose/ui/window/PopupProperties;

    .line 515
    .line 516
    move-object v14, v12

    .line 517
    :cond_2c
    and-int/lit8 v12, v0, 0x40

    .line 518
    .line 519
    const/4 v10, 0x6

    .line 520
    if-eqz v12, :cond_2d

    .line 521
    .line 522
    sget-object v12, Landroidx/compose/material3/MenuDefaults;->INSTANCE:Landroidx/compose/material3/MenuDefaults;

    .line 523
    .line 524
    invoke-virtual {v12, v2, v10}, Landroidx/compose/material3/MenuDefaults;->getShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 525
    .line 526
    .line 527
    move-result-object v12

    .line 528
    and-int v6, v6, p14

    .line 529
    .line 530
    goto :goto_1e

    .line 531
    :cond_2d
    move-object v12, v13

    .line 532
    :goto_1e
    and-int/lit16 v13, v0, 0x80

    .line 533
    .line 534
    if-eqz v13, :cond_2e

    .line 535
    .line 536
    sget-object v13, Landroidx/compose/material3/MenuDefaults;->INSTANCE:Landroidx/compose/material3/MenuDefaults;

    .line 537
    .line 538
    invoke-virtual {v13, v2, v10}, Landroidx/compose/material3/MenuDefaults;->getContainerColor(Landroidx/compose/runtime/Composer;I)J

    .line 539
    .line 540
    .line 541
    move-result-wide v16

    .line 542
    const v10, -0x1c00001

    .line 543
    .line 544
    .line 545
    and-int/2addr v6, v10

    .line 546
    goto :goto_1f

    .line 547
    :cond_2e
    move-wide/from16 v16, p8

    .line 548
    .line 549
    :goto_1f
    if-eqz v5, :cond_2f

    .line 550
    .line 551
    sget-object v5, Landroidx/compose/material3/MenuDefaults;->INSTANCE:Landroidx/compose/material3/MenuDefaults;

    .line 552
    .line 553
    invoke-virtual {v5}, Landroidx/compose/material3/MenuDefaults;->getTonalElevation-D9Ej5fM()F

    .line 554
    .line 555
    .line 556
    move-result v5

    .line 557
    goto :goto_20

    .line 558
    :cond_2f
    move/from16 v5, p10

    .line 559
    .line 560
    :goto_20
    if-eqz v22, :cond_30

    .line 561
    .line 562
    sget-object v10, Landroidx/compose/material3/MenuDefaults;->INSTANCE:Landroidx/compose/material3/MenuDefaults;

    .line 563
    .line 564
    invoke-virtual {v10}, Landroidx/compose/material3/MenuDefaults;->getShadowElevation-D9Ej5fM()F

    .line 565
    .line 566
    .line 567
    move-result v10

    .line 568
    goto :goto_21

    .line 569
    :cond_30
    move/from16 v10, p11

    .line 570
    .line 571
    :goto_21
    if-eqz v23, :cond_31

    .line 572
    .line 573
    move-object/from16 v25, v3

    .line 574
    .line 575
    move/from16 v32, v5

    .line 576
    .line 577
    move/from16 v33, v10

    .line 578
    .line 579
    move-object/from16 v28, v11

    .line 580
    .line 581
    move-object/from16 v29, v12

    .line 582
    .line 583
    move-wide/from16 v30, v16

    .line 584
    .line 585
    const/16 v34, 0x0

    .line 586
    .line 587
    goto :goto_22

    .line 588
    :cond_31
    move-object/from16 v34, p12

    .line 589
    .line 590
    move-object/from16 v25, v3

    .line 591
    .line 592
    move/from16 v32, v5

    .line 593
    .line 594
    move/from16 v33, v10

    .line 595
    .line 596
    move-object/from16 v28, v11

    .line 597
    .line 598
    move-object/from16 v29, v12

    .line 599
    .line 600
    move-wide/from16 v30, v16

    .line 601
    .line 602
    :goto_22
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 603
    .line 604
    .line 605
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 606
    .line 607
    .line 608
    move-result v3

    .line 609
    if-eqz v3, :cond_32

    .line 610
    .line 611
    const-string v3, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:54)"

    .line 612
    .line 613
    const v5, 0x55597dec

    .line 614
    .line 615
    .line 616
    invoke-static {v5, v6, v1, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 617
    .line 618
    .line 619
    :cond_32
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    sget-object v3, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 624
    .line 625
    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v5

    .line 629
    if-ne v1, v5, :cond_33

    .line 630
    .line 631
    new-instance v1, Landroidx/compose/animation/core/MutableTransitionState;

    .line 632
    .line 633
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 634
    .line 635
    invoke-direct {v1, v5}, Landroidx/compose/animation/core/MutableTransitionState;-><init>(Ljava/lang/Object;)V

    .line 636
    .line 637
    .line 638
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 639
    .line 640
    .line 641
    :cond_33
    check-cast v1, Landroidx/compose/animation/core/MutableTransitionState;

    .line 642
    .line 643
    invoke-static/range {p0 .. p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 644
    .line 645
    .line 646
    move-result-object v5

    .line 647
    invoke-virtual {v1, v5}, Landroidx/compose/animation/core/MutableTransitionState;->setTargetState(Ljava/lang/Object;)V

    .line 648
    .line 649
    .line 650
    invoke-virtual {v1}, Landroidx/compose/animation/core/MutableTransitionState;->getCurrentState()Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v5

    .line 654
    check-cast v5, Ljava/lang/Boolean;

    .line 655
    .line 656
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 657
    .line 658
    .line 659
    move-result v5

    .line 660
    if-nez v5, :cond_35

    .line 661
    .line 662
    invoke-virtual {v1}, Landroidx/compose/animation/core/MutableTransitionState;->getTargetState()Ljava/lang/Object;

    .line 663
    .line 664
    .line 665
    move-result-object v5

    .line 666
    check-cast v5, Ljava/lang/Boolean;

    .line 667
    .line 668
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 669
    .line 670
    .line 671
    move-result v5

    .line 672
    if-eqz v5, :cond_34

    .line 673
    .line 674
    goto :goto_23

    .line 675
    :cond_34
    move-object v1, v2

    .line 676
    goto/16 :goto_25

    .line 677
    .line 678
    :cond_35
    :goto_23
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 679
    .line 680
    .line 681
    move-result-object v5

    .line 682
    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 683
    .line 684
    .line 685
    move-result-object v10

    .line 686
    if-ne v5, v10, :cond_36

    .line 687
    .line 688
    sget-object v5, Landroidx/compose/ui/graphics/TransformOrigin;->Companion:Landroidx/compose/ui/graphics/TransformOrigin$Companion;

    .line 689
    .line 690
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/TransformOrigin$Companion;->getCenter-SzJe1aQ()J

    .line 691
    .line 692
    .line 693
    move-result-wide v10

    .line 694
    invoke-static {v10, v11}, Landroidx/compose/ui/graphics/TransformOrigin;->box-impl(J)Landroidx/compose/ui/graphics/TransformOrigin;

    .line 695
    .line 696
    .line 697
    move-result-object v5

    .line 698
    const/4 v10, 0x0

    .line 699
    const/4 v11, 0x2

    .line 700
    invoke-static {v5, v10, v11, v10}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    .line 701
    .line 702
    .line 703
    move-result-object v5

    .line 704
    invoke-interface {v2, v5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 705
    .line 706
    .line 707
    :cond_36
    check-cast v5, Landroidx/compose/runtime/MutableState;

    .line 708
    .line 709
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalDensity()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 710
    .line 711
    .line 712
    move-result-object v10

    .line 713
    invoke-interface {v2, v10}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 714
    .line 715
    .line 716
    move-result-object v10

    .line 717
    check-cast v10, Landroidx/compose/ui/unit/Density;

    .line 718
    .line 719
    and-int/lit16 v11, v6, 0x1c00

    .line 720
    .line 721
    const/16 v12, 0x800

    .line 722
    .line 723
    if-ne v11, v12, :cond_37

    .line 724
    .line 725
    move/from16 v24, v4

    .line 726
    .line 727
    goto :goto_24

    .line 728
    :cond_37
    const/16 v24, 0x0

    .line 729
    .line 730
    :goto_24
    invoke-interface {v2, v10}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 731
    .line 732
    .line 733
    move-result v11

    .line 734
    or-int v11, v24, v11

    .line 735
    .line 736
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v12

    .line 740
    if-nez v11, :cond_38

    .line 741
    .line 742
    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v3

    .line 746
    if-ne v12, v3, :cond_39

    .line 747
    .line 748
    :cond_38
    new-instance v3, Landroidx/compose/material3/internal/DropdownMenuPositionProvider;

    .line 749
    .line 750
    new-instance v11, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1;

    .line 751
    .line 752
    invoke-direct {v11, v5}, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1;-><init>(Landroidx/compose/runtime/MutableState;)V

    .line 753
    .line 754
    .line 755
    const/4 v12, 0x4

    .line 756
    const/4 v13, 0x0

    .line 757
    const/16 v16, 0x0

    .line 758
    .line 759
    move-object/from16 p2, v3

    .line 760
    .line 761
    move-wide/from16 p3, v8

    .line 762
    .line 763
    move-object/from16 p5, v10

    .line 764
    .line 765
    move-object/from16 p7, v11

    .line 766
    .line 767
    move/from16 p8, v12

    .line 768
    .line 769
    move-object/from16 p9, v13

    .line 770
    .line 771
    move/from16 p6, v16

    .line 772
    .line 773
    invoke-direct/range {p2 .. p9}, Landroidx/compose/material3/internal/DropdownMenuPositionProvider;-><init>(JLandroidx/compose/ui/unit/Density;ILs9/e;ILkotlin/jvm/internal/k;)V

    .line 774
    .line 775
    .line 776
    move-object/from16 v12, p2

    .line 777
    .line 778
    invoke-interface {v2, v12}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 779
    .line 780
    .line 781
    :cond_39
    check-cast v12, Landroidx/compose/material3/internal/DropdownMenuPositionProvider;

    .line 782
    .line 783
    new-instance v24, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$1;

    .line 784
    .line 785
    move-object/from16 v35, p13

    .line 786
    .line 787
    move-object/from16 v26, v1

    .line 788
    .line 789
    move-object/from16 v27, v5

    .line 790
    .line 791
    invoke-direct/range {v24 .. v35}, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$1;-><init>(Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/runtime/MutableState;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Ls9/f;)V

    .line 792
    .line 793
    .line 794
    move-object/from16 v1, v24

    .line 795
    .line 796
    const/16 v3, 0x36

    .line 797
    .line 798
    const v5, 0x7ec6f865

    .line 799
    .line 800
    .line 801
    invoke-static {v5, v4, v1, v2, v3}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 802
    .line 803
    .line 804
    move-result-object v1

    .line 805
    and-int/lit8 v3, v6, 0x70

    .line 806
    .line 807
    or-int/lit16 v3, v3, 0xc00

    .line 808
    .line 809
    shr-int/lit8 v4, v6, 0x9

    .line 810
    .line 811
    and-int/lit16 v4, v4, 0x380

    .line 812
    .line 813
    or-int/2addr v3, v4

    .line 814
    const/4 v4, 0x0

    .line 815
    move-object/from16 p5, v1

    .line 816
    .line 817
    move-object/from16 p6, v2

    .line 818
    .line 819
    move/from16 p7, v3

    .line 820
    .line 821
    move/from16 p8, v4

    .line 822
    .line 823
    move-object/from16 p3, v7

    .line 824
    .line 825
    move-object/from16 p2, v12

    .line 826
    .line 827
    move-object/from16 p4, v14

    .line 828
    .line 829
    invoke-static/range {p2 .. p8}, Landroidx/compose/ui/window/AndroidPopup_androidKt;->Popup(Landroidx/compose/ui/window/PopupPositionProvider;Ls9/a;Landroidx/compose/ui/window/PopupProperties;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 830
    .line 831
    .line 832
    move-object/from16 v1, p6

    .line 833
    .line 834
    :goto_25
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 835
    .line 836
    .line 837
    move-result v2

    .line 838
    if-eqz v2, :cond_3a

    .line 839
    .line 840
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 841
    .line 842
    .line 843
    :cond_3a
    move-wide v4, v8

    .line 844
    move-object/from16 v3, v25

    .line 845
    .line 846
    move-object/from16 v6, v28

    .line 847
    .line 848
    move-object/from16 v8, v29

    .line 849
    .line 850
    move-wide/from16 v9, v30

    .line 851
    .line 852
    move/from16 v11, v32

    .line 853
    .line 854
    move/from16 v12, v33

    .line 855
    .line 856
    move-object/from16 v13, v34

    .line 857
    .line 858
    goto/16 :goto_19

    .line 859
    .line 860
    :goto_26
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 861
    .line 862
    .line 863
    move-result-object v1

    .line 864
    if-eqz v1, :cond_3b

    .line 865
    .line 866
    new-instance v0, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$2;

    .line 867
    .line 868
    move-object/from16 v2, p1

    .line 869
    .line 870
    move-object/from16 v14, p13

    .line 871
    .line 872
    move/from16 v16, p16

    .line 873
    .line 874
    move/from16 v17, p17

    .line 875
    .line 876
    move-object/from16 v36, v1

    .line 877
    .line 878
    move/from16 v1, p0

    .line 879
    .line 880
    invoke-direct/range {v0 .. v17}, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenu$2;-><init>(ZLs9/a;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Ls9/f;III)V

    .line 881
    .line 882
    .line 883
    move-object v1, v0

    .line 884
    move-object/from16 v0, v36

    .line 885
    .line 886
    invoke-interface {v0, v1}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 887
    .line 888
    .line 889
    :cond_3b
    return-void
.end method

.method public static final DropdownMenuItem(Ls9/e;Ls9/a;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    .locals 23
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/e;",
            "Ls9/a;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/e;",
            "Z",
            "Landroidx/compose/material3/MenuItemColors;",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v10, p10

    .line 2
    .line 3
    move/from16 v11, p11

    .line 4
    .line 5
    const v0, 0x6cdbbe60

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p9

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v11, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v2, v10, 0x6

    .line 19
    .line 20
    move-object/from16 v12, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v10, 0x6

    .line 24
    .line 25
    move-object/from16 v12, p0

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v10

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v10

    .line 41
    :goto_1
    and-int/lit8 v3, v11, 0x2

    .line 42
    .line 43
    if-eqz v3, :cond_3

    .line 44
    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 46
    .line 47
    move-object/from16 v13, p1

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v10, 0x30

    .line 51
    .line 52
    move-object/from16 v13, p1

    .line 53
    .line 54
    if-nez v3, :cond_5

    .line 55
    .line 56
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    const/16 v3, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v3, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v2, v3

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v3, v11, 0x4

    .line 69
    .line 70
    if-eqz v3, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v4, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v4, v10, 0x180

    .line 78
    .line 79
    if-nez v4, :cond_6

    .line 80
    .line 81
    move-object/from16 v4, p2

    .line 82
    .line 83
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_8

    .line 88
    .line 89
    const/16 v5, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v5, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v5

    .line 95
    :goto_5
    and-int/lit8 v5, v11, 0x8

    .line 96
    .line 97
    if-eqz v5, :cond_a

    .line 98
    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 100
    .line 101
    :cond_9
    move-object/from16 v6, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v6, v10, 0xc00

    .line 105
    .line 106
    if-nez v6, :cond_9

    .line 107
    .line 108
    move-object/from16 v6, p3

    .line 109
    .line 110
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_b

    .line 115
    .line 116
    const/16 v7, 0x800

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v7, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v2, v7

    .line 122
    :goto_7
    and-int/lit8 v7, v11, 0x10

    .line 123
    .line 124
    if-eqz v7, :cond_d

    .line 125
    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 127
    .line 128
    :cond_c
    move-object/from16 v8, p4

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v8, v10, 0x6000

    .line 132
    .line 133
    if-nez v8, :cond_c

    .line 134
    .line 135
    move-object/from16 v8, p4

    .line 136
    .line 137
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v9

    .line 141
    if-eqz v9, :cond_e

    .line 142
    .line 143
    const/16 v9, 0x4000

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v9, 0x2000

    .line 147
    .line 148
    :goto_8
    or-int/2addr v2, v9

    .line 149
    :goto_9
    and-int/lit8 v9, v11, 0x20

    .line 150
    .line 151
    const/high16 v14, 0x30000

    .line 152
    .line 153
    if-eqz v9, :cond_10

    .line 154
    .line 155
    or-int/2addr v2, v14

    .line 156
    :cond_f
    move/from16 v14, p5

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v14, v10

    .line 160
    if-nez v14, :cond_f

    .line 161
    .line 162
    move/from16 v14, p5

    .line 163
    .line 164
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 165
    .line 166
    .line 167
    move-result v15

    .line 168
    if-eqz v15, :cond_11

    .line 169
    .line 170
    const/high16 v15, 0x20000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v15, 0x10000

    .line 174
    .line 175
    :goto_a
    or-int/2addr v2, v15

    .line 176
    :goto_b
    const/high16 v15, 0x180000

    .line 177
    .line 178
    and-int/2addr v15, v10

    .line 179
    if-nez v15, :cond_14

    .line 180
    .line 181
    and-int/lit8 v15, v11, 0x40

    .line 182
    .line 183
    if-nez v15, :cond_12

    .line 184
    .line 185
    move-object/from16 v15, p6

    .line 186
    .line 187
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v16

    .line 191
    if-eqz v16, :cond_13

    .line 192
    .line 193
    const/high16 v16, 0x100000

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_12
    move-object/from16 v15, p6

    .line 197
    .line 198
    :cond_13
    const/high16 v16, 0x80000

    .line 199
    .line 200
    :goto_c
    or-int v2, v2, v16

    .line 201
    .line 202
    goto :goto_d

    .line 203
    :cond_14
    move-object/from16 v15, p6

    .line 204
    .line 205
    :goto_d
    and-int/lit16 v0, v11, 0x80

    .line 206
    .line 207
    const/high16 v17, 0xc00000

    .line 208
    .line 209
    if-eqz v0, :cond_16

    .line 210
    .line 211
    or-int v2, v2, v17

    .line 212
    .line 213
    :cond_15
    move/from16 v17, v0

    .line 214
    .line 215
    move-object/from16 v0, p7

    .line 216
    .line 217
    goto :goto_f

    .line 218
    :cond_16
    and-int v17, v10, v17

    .line 219
    .line 220
    if-nez v17, :cond_15

    .line 221
    .line 222
    move/from16 v17, v0

    .line 223
    .line 224
    move-object/from16 v0, p7

    .line 225
    .line 226
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v18

    .line 230
    if-eqz v18, :cond_17

    .line 231
    .line 232
    const/high16 v18, 0x800000

    .line 233
    .line 234
    goto :goto_e

    .line 235
    :cond_17
    const/high16 v18, 0x400000

    .line 236
    .line 237
    :goto_e
    or-int v2, v2, v18

    .line 238
    .line 239
    :goto_f
    and-int/lit16 v0, v11, 0x100

    .line 240
    .line 241
    const/high16 v18, 0x6000000

    .line 242
    .line 243
    if-eqz v0, :cond_19

    .line 244
    .line 245
    or-int v2, v2, v18

    .line 246
    .line 247
    :cond_18
    move/from16 v18, v0

    .line 248
    .line 249
    move-object/from16 v0, p8

    .line 250
    .line 251
    goto :goto_11

    .line 252
    :cond_19
    and-int v18, v10, v18

    .line 253
    .line 254
    if-nez v18, :cond_18

    .line 255
    .line 256
    move/from16 v18, v0

    .line 257
    .line 258
    move-object/from16 v0, p8

    .line 259
    .line 260
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v19

    .line 264
    if-eqz v19, :cond_1a

    .line 265
    .line 266
    const/high16 v19, 0x4000000

    .line 267
    .line 268
    goto :goto_10

    .line 269
    :cond_1a
    const/high16 v19, 0x2000000

    .line 270
    .line 271
    :goto_10
    or-int v2, v2, v19

    .line 272
    .line 273
    :goto_11
    const v19, 0x2492493

    .line 274
    .line 275
    .line 276
    and-int v0, v2, v19

    .line 277
    .line 278
    move/from16 p9, v2

    .line 279
    .line 280
    const v2, 0x2492492

    .line 281
    .line 282
    .line 283
    if-ne v0, v2, :cond_1c

    .line 284
    .line 285
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    if-nez v0, :cond_1b

    .line 290
    .line 291
    goto :goto_12

    .line 292
    :cond_1b
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 293
    .line 294
    .line 295
    move-object/from16 v9, p8

    .line 296
    .line 297
    move-object/from16 v21, v1

    .line 298
    .line 299
    move-object v3, v4

    .line 300
    move-object v4, v6

    .line 301
    move-object v5, v8

    .line 302
    move v6, v14

    .line 303
    move-object v7, v15

    .line 304
    move-object/from16 v8, p7

    .line 305
    .line 306
    goto/16 :goto_19

    .line 307
    .line 308
    :cond_1c
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 309
    .line 310
    .line 311
    and-int/lit8 v0, v10, 0x1

    .line 312
    .line 313
    const v2, -0x380001

    .line 314
    .line 315
    .line 316
    if-eqz v0, :cond_1f

    .line 317
    .line 318
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-eqz v0, :cond_1d

    .line 323
    .line 324
    goto :goto_14

    .line 325
    :cond_1d
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 326
    .line 327
    .line 328
    and-int/lit8 v0, v11, 0x40

    .line 329
    .line 330
    if-eqz v0, :cond_1e

    .line 331
    .line 332
    and-int v2, p9, v2

    .line 333
    .line 334
    move-object/from16 v19, p7

    .line 335
    .line 336
    move-object/from16 v20, p8

    .line 337
    .line 338
    :goto_13
    move-object/from16 v16, v8

    .line 339
    .line 340
    move/from16 v17, v14

    .line 341
    .line 342
    move-object/from16 v18, v15

    .line 343
    .line 344
    const v0, 0x6cdbbe60

    .line 345
    .line 346
    .line 347
    move-object v14, v4

    .line 348
    move-object v15, v6

    .line 349
    goto :goto_18

    .line 350
    :cond_1e
    move-object/from16 v19, p7

    .line 351
    .line 352
    move-object/from16 v20, p8

    .line 353
    .line 354
    move/from16 v2, p9

    .line 355
    .line 356
    goto :goto_13

    .line 357
    :cond_1f
    :goto_14
    if-eqz v3, :cond_20

    .line 358
    .line 359
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 360
    .line 361
    move-object v4, v0

    .line 362
    :cond_20
    const/4 v0, 0x0

    .line 363
    if-eqz v5, :cond_21

    .line 364
    .line 365
    move-object v6, v0

    .line 366
    :cond_21
    if-eqz v7, :cond_22

    .line 367
    .line 368
    move-object v8, v0

    .line 369
    :cond_22
    if-eqz v9, :cond_23

    .line 370
    .line 371
    const/4 v3, 0x1

    .line 372
    move v14, v3

    .line 373
    :cond_23
    and-int/lit8 v3, v11, 0x40

    .line 374
    .line 375
    if-eqz v3, :cond_24

    .line 376
    .line 377
    sget-object v3, Landroidx/compose/material3/MenuDefaults;->INSTANCE:Landroidx/compose/material3/MenuDefaults;

    .line 378
    .line 379
    const/4 v5, 0x6

    .line 380
    invoke-virtual {v3, v1, v5}, Landroidx/compose/material3/MenuDefaults;->itemColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/MenuItemColors;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    and-int v2, p9, v2

    .line 385
    .line 386
    move-object v15, v3

    .line 387
    goto :goto_15

    .line 388
    :cond_24
    move/from16 v2, p9

    .line 389
    .line 390
    :goto_15
    if-eqz v17, :cond_25

    .line 391
    .line 392
    sget-object v3, Landroidx/compose/material3/MenuDefaults;->INSTANCE:Landroidx/compose/material3/MenuDefaults;

    .line 393
    .line 394
    invoke-virtual {v3}, Landroidx/compose/material3/MenuDefaults;->getDropdownMenuItemContentPadding()Landroidx/compose/foundation/layout/PaddingValues;

    .line 395
    .line 396
    .line 397
    move-result-object v3

    .line 398
    goto :goto_16

    .line 399
    :cond_25
    move-object/from16 v3, p7

    .line 400
    .line 401
    :goto_16
    if-eqz v18, :cond_26

    .line 402
    .line 403
    move-object/from16 v20, v0

    .line 404
    .line 405
    :goto_17
    move-object/from16 v19, v3

    .line 406
    .line 407
    goto :goto_13

    .line 408
    :cond_26
    move-object/from16 v20, p8

    .line 409
    .line 410
    goto :goto_17

    .line 411
    :goto_18
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 412
    .line 413
    .line 414
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 415
    .line 416
    .line 417
    move-result v3

    .line 418
    if-eqz v3, :cond_27

    .line 419
    .line 420
    const/4 v3, -0x1

    .line 421
    const-string v4, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:179)"

    .line 422
    .line 423
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 424
    .line 425
    .line 426
    :cond_27
    const v0, 0xffffffe

    .line 427
    .line 428
    .line 429
    and-int v22, v2, v0

    .line 430
    .line 431
    move-object/from16 v21, v1

    .line 432
    .line 433
    invoke-static/range {v12 .. v22}, Landroidx/compose/material3/MenuKt;->DropdownMenuItemContent(Ls9/e;Ls9/a;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;I)V

    .line 434
    .line 435
    .line 436
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    if-eqz v0, :cond_28

    .line 441
    .line 442
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 443
    .line 444
    .line 445
    :cond_28
    move-object v3, v14

    .line 446
    move-object v4, v15

    .line 447
    move-object/from16 v5, v16

    .line 448
    .line 449
    move/from16 v6, v17

    .line 450
    .line 451
    move-object/from16 v7, v18

    .line 452
    .line 453
    move-object/from16 v8, v19

    .line 454
    .line 455
    move-object/from16 v9, v20

    .line 456
    .line 457
    :goto_19
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 458
    .line 459
    .line 460
    move-result-object v12

    .line 461
    if-eqz v12, :cond_29

    .line 462
    .line 463
    new-instance v0, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenuItem$1;

    .line 464
    .line 465
    move-object/from16 v1, p0

    .line 466
    .line 467
    move-object/from16 v2, p1

    .line 468
    .line 469
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/AndroidMenu_androidKt$DropdownMenuItem$1;-><init>(Ls9/e;Ls9/a;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;II)V

    .line 470
    .line 471
    .line 472
    invoke-interface {v12, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 473
    .line 474
    .line 475
    :cond_29
    return-void
.end method

.method public static final getDefaultMenuProperties()Landroidx/compose/ui/window/PopupProperties;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/material3/AndroidMenu_androidKt;->DefaultMenuProperties:Landroidx/compose/ui/window/PopupProperties;

    .line 2
    .line 3
    return-object v0
.end method
