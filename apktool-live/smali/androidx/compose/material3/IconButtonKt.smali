.class public final Landroidx/compose/material3/IconButtonKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final FilledIconButton(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 26
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Landroidx/compose/ui/graphics/Shape;",
            "Landroidx/compose/material3/IconButtonColors;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p6

    .line 2
    .line 3
    move/from16 v8, p8

    .line 4
    .line 5
    const v0, 0x5f0da61b

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p7

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, p9, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v2, v8, 0x6

    .line 19
    .line 20
    move-object/from16 v9, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 24
    .line 25
    move-object/from16 v9, p0

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v8

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v8

    .line 41
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 42
    .line 43
    if-eqz v3, :cond_4

    .line 44
    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 46
    .line 47
    :cond_3
    move-object/from16 v4, p1

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 51
    .line 52
    if-nez v4, :cond_3

    .line 53
    .line 54
    move-object/from16 v4, p1

    .line 55
    .line 56
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_5

    .line 61
    .line 62
    const/16 v5, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const/16 v5, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v2, v5

    .line 68
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 69
    .line 70
    if-eqz v5, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move/from16 v6, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 78
    .line 79
    if-nez v6, :cond_6

    .line 80
    .line 81
    move/from16 v6, p2

    .line 82
    .line 83
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    if-eqz v10, :cond_8

    .line 88
    .line 89
    const/16 v10, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v10, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v10

    .line 95
    :goto_5
    and-int/lit16 v10, v8, 0xc00

    .line 96
    .line 97
    if-nez v10, :cond_b

    .line 98
    .line 99
    and-int/lit8 v10, p9, 0x8

    .line 100
    .line 101
    if-nez v10, :cond_9

    .line 102
    .line 103
    move-object/from16 v10, p3

    .line 104
    .line 105
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v11

    .line 109
    if-eqz v11, :cond_a

    .line 110
    .line 111
    const/16 v11, 0x800

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_9
    move-object/from16 v10, p3

    .line 115
    .line 116
    :cond_a
    const/16 v11, 0x400

    .line 117
    .line 118
    :goto_6
    or-int/2addr v2, v11

    .line 119
    goto :goto_7

    .line 120
    :cond_b
    move-object/from16 v10, p3

    .line 121
    .line 122
    :goto_7
    and-int/lit16 v11, v8, 0x6000

    .line 123
    .line 124
    if-nez v11, :cond_e

    .line 125
    .line 126
    and-int/lit8 v11, p9, 0x10

    .line 127
    .line 128
    if-nez v11, :cond_c

    .line 129
    .line 130
    move-object/from16 v11, p4

    .line 131
    .line 132
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    if-eqz v12, :cond_d

    .line 137
    .line 138
    const/16 v12, 0x4000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v11, p4

    .line 142
    .line 143
    :cond_d
    const/16 v12, 0x2000

    .line 144
    .line 145
    :goto_8
    or-int/2addr v2, v12

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v11, p4

    .line 148
    .line 149
    :goto_9
    and-int/lit8 v12, p9, 0x20

    .line 150
    .line 151
    const/high16 v13, 0x30000

    .line 152
    .line 153
    if-eqz v12, :cond_10

    .line 154
    .line 155
    or-int/2addr v2, v13

    .line 156
    :cond_f
    move-object/from16 v13, p5

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v13, v8

    .line 160
    if-nez v13, :cond_f

    .line 161
    .line 162
    move-object/from16 v13, p5

    .line 163
    .line 164
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v14

    .line 168
    if-eqz v14, :cond_11

    .line 169
    .line 170
    const/high16 v14, 0x20000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v14, 0x10000

    .line 174
    .line 175
    :goto_a
    or-int/2addr v2, v14

    .line 176
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 177
    .line 178
    const/high16 v15, 0x180000

    .line 179
    .line 180
    if-eqz v14, :cond_12

    .line 181
    .line 182
    or-int/2addr v2, v15

    .line 183
    goto :goto_d

    .line 184
    :cond_12
    and-int v14, v8, v15

    .line 185
    .line 186
    if-nez v14, :cond_14

    .line 187
    .line 188
    invoke-interface {v1, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v14

    .line 192
    if-eqz v14, :cond_13

    .line 193
    .line 194
    const/high16 v14, 0x100000

    .line 195
    .line 196
    goto :goto_c

    .line 197
    :cond_13
    const/high16 v14, 0x80000

    .line 198
    .line 199
    :goto_c
    or-int/2addr v2, v14

    .line 200
    :cond_14
    :goto_d
    const v14, 0x92493

    .line 201
    .line 202
    .line 203
    and-int/2addr v14, v2

    .line 204
    const v15, 0x92492

    .line 205
    .line 206
    .line 207
    if-ne v14, v15, :cond_16

    .line 208
    .line 209
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 210
    .line 211
    .line 212
    move-result v14

    .line 213
    if-nez v14, :cond_15

    .line 214
    .line 215
    goto :goto_e

    .line 216
    :cond_15
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 217
    .line 218
    .line 219
    move-object/from16 v22, v1

    .line 220
    .line 221
    move-object v2, v4

    .line 222
    move v3, v6

    .line 223
    move-object v4, v10

    .line 224
    move-object v5, v11

    .line 225
    move-object v6, v13

    .line 226
    goto/16 :goto_13

    .line 227
    .line 228
    :cond_16
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 229
    .line 230
    .line 231
    and-int/lit8 v14, v8, 0x1

    .line 232
    .line 233
    const v16, -0xe001

    .line 234
    .line 235
    .line 236
    const/4 v15, 0x1

    .line 237
    if-eqz v14, :cond_1a

    .line 238
    .line 239
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 240
    .line 241
    .line 242
    move-result v14

    .line 243
    if-eqz v14, :cond_17

    .line 244
    .line 245
    goto :goto_10

    .line 246
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 247
    .line 248
    .line 249
    and-int/lit8 v3, p9, 0x8

    .line 250
    .line 251
    if-eqz v3, :cond_18

    .line 252
    .line 253
    and-int/lit16 v2, v2, -0x1c01

    .line 254
    .line 255
    :cond_18
    and-int/lit8 v3, p9, 0x10

    .line 256
    .line 257
    if-eqz v3, :cond_19

    .line 258
    .line 259
    and-int v2, v2, v16

    .line 260
    .line 261
    :cond_19
    move-object v3, v4

    .line 262
    move-object v12, v10

    .line 263
    move-object/from16 v20, v13

    .line 264
    .line 265
    move v4, v2

    .line 266
    move-object v2, v11

    .line 267
    :goto_f
    move v11, v6

    .line 268
    goto :goto_12

    .line 269
    :cond_1a
    :goto_10
    if-eqz v3, :cond_1b

    .line 270
    .line 271
    sget-object v3, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 272
    .line 273
    goto :goto_11

    .line 274
    :cond_1b
    move-object v3, v4

    .line 275
    :goto_11
    if-eqz v5, :cond_1c

    .line 276
    .line 277
    move v6, v15

    .line 278
    :cond_1c
    and-int/lit8 v4, p9, 0x8

    .line 279
    .line 280
    const/4 v5, 0x6

    .line 281
    if-eqz v4, :cond_1d

    .line 282
    .line 283
    sget-object v4, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 284
    .line 285
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/IconButtonDefaults;->getFilledShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 286
    .line 287
    .line 288
    move-result-object v4

    .line 289
    and-int/lit16 v2, v2, -0x1c01

    .line 290
    .line 291
    move-object v10, v4

    .line 292
    :cond_1d
    and-int/lit8 v4, p9, 0x10

    .line 293
    .line 294
    if-eqz v4, :cond_1e

    .line 295
    .line 296
    sget-object v4, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 297
    .line 298
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/IconButtonDefaults;->filledIconButtonColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    and-int v2, v2, v16

    .line 303
    .line 304
    move-object v11, v4

    .line 305
    :cond_1e
    move v4, v2

    .line 306
    if-eqz v12, :cond_1f

    .line 307
    .line 308
    move-object v12, v10

    .line 309
    move-object v2, v11

    .line 310
    const/16 v20, 0x0

    .line 311
    .line 312
    goto :goto_f

    .line 313
    :cond_1f
    move-object v12, v10

    .line 314
    move-object v2, v11

    .line 315
    move-object/from16 v20, v13

    .line 316
    .line 317
    goto :goto_f

    .line 318
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 319
    .line 320
    .line 321
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 322
    .line 323
    .line 324
    move-result v5

    .line 325
    if-eqz v5, :cond_20

    .line 326
    .line 327
    const/4 v5, -0x1

    .line 328
    const-string v6, "androidx.compose.material3.FilledIconButton (IconButton.kt:222)"

    .line 329
    .line 330
    invoke-static {v0, v4, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 331
    .line 332
    .line 333
    :cond_20
    const/4 v0, 0x0

    .line 334
    sget-object v5, Landroidx/compose/material3/IconButtonKt$FilledIconButton$1;->INSTANCE:Landroidx/compose/material3/IconButtonKt$FilledIconButton$1;

    .line 335
    .line 336
    const/4 v6, 0x0

    .line 337
    invoke-static {v3, v0, v5, v15, v6}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->semantics$default(Landroidx/compose/ui/Modifier;ZLs9/c;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 338
    .line 339
    .line 340
    move-result-object v10

    .line 341
    invoke-virtual {v2, v11}, Landroidx/compose/material3/IconButtonColors;->containerColor-vNxB06k$material3_release(Z)J

    .line 342
    .line 343
    .line 344
    move-result-wide v13

    .line 345
    invoke-virtual {v2, v11}, Landroidx/compose/material3/IconButtonColors;->contentColor-vNxB06k$material3_release(Z)J

    .line 346
    .line 347
    .line 348
    move-result-wide v5

    .line 349
    new-instance v0, Landroidx/compose/material3/IconButtonKt$FilledIconButton$2;

    .line 350
    .line 351
    invoke-direct {v0, v7}, Landroidx/compose/material3/IconButtonKt$FilledIconButton$2;-><init>(Ls9/e;)V

    .line 352
    .line 353
    .line 354
    move-object/from16 p1, v2

    .line 355
    .line 356
    const/16 v2, 0x36

    .line 357
    .line 358
    move-object/from16 p2, v3

    .line 359
    .line 360
    const v3, -0x5d053b10

    .line 361
    .line 362
    .line 363
    invoke-static {v3, v15, v0, v1, v2}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 364
    .line 365
    .line 366
    move-result-object v21

    .line 367
    and-int/lit16 v0, v4, 0x1f8e

    .line 368
    .line 369
    shl-int/lit8 v2, v4, 0xc

    .line 370
    .line 371
    const/high16 v3, 0x70000000

    .line 372
    .line 373
    and-int/2addr v2, v3

    .line 374
    or-int v23, v0, v2

    .line 375
    .line 376
    const/16 v24, 0x6

    .line 377
    .line 378
    const/16 v25, 0x1c0

    .line 379
    .line 380
    const/16 v17, 0x0

    .line 381
    .line 382
    const/16 v18, 0x0

    .line 383
    .line 384
    const/16 v19, 0x0

    .line 385
    .line 386
    move-object/from16 v22, v1

    .line 387
    .line 388
    move-wide v15, v5

    .line 389
    invoke-static/range {v9 .. v25}, Landroidx/compose/material3/SurfaceKt;->Surface-o_FOJdg(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;III)V

    .line 390
    .line 391
    .line 392
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    if-eqz v0, :cond_21

    .line 397
    .line 398
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 399
    .line 400
    .line 401
    :cond_21
    move-object/from16 v5, p1

    .line 402
    .line 403
    move-object/from16 v2, p2

    .line 404
    .line 405
    move v3, v11

    .line 406
    move-object v4, v12

    .line 407
    move-object/from16 v6, v20

    .line 408
    .line 409
    :goto_13
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 410
    .line 411
    .line 412
    move-result-object v10

    .line 413
    if-eqz v10, :cond_22

    .line 414
    .line 415
    new-instance v0, Landroidx/compose/material3/IconButtonKt$FilledIconButton$3;

    .line 416
    .line 417
    move-object/from16 v1, p0

    .line 418
    .line 419
    move/from16 v9, p9

    .line 420
    .line 421
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/IconButtonKt$FilledIconButton$3;-><init>(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;II)V

    .line 422
    .line 423
    .line 424
    invoke-interface {v10, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 425
    .line 426
    .line 427
    :cond_22
    return-void
.end method

.method public static final FilledIconToggleButton(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconToggleButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 23
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ls9/c;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Landroidx/compose/ui/graphics/Shape;",
            "Landroidx/compose/material3/IconToggleButtonColors;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p7

    .line 4
    .line 5
    move/from16 v2, p9

    .line 6
    .line 7
    move/from16 v3, p10

    .line 8
    .line 9
    const v4, -0x65d0e660

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p8

    .line 13
    .line 14
    invoke-interface {v5, v4}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 15
    .line 16
    .line 17
    move-result-object v14

    .line 18
    and-int/lit8 v5, v3, 0x1

    .line 19
    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    or-int/lit8 v5, v2, 0x6

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v5, v2, 0x6

    .line 26
    .line 27
    if-nez v5, :cond_2

    .line 28
    .line 29
    invoke-interface {v14, v0}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v5, 0x2

    .line 38
    :goto_0
    or-int/2addr v5, v2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v5, v2

    .line 41
    :goto_1
    and-int/lit8 v6, v3, 0x2

    .line 42
    .line 43
    if-eqz v6, :cond_4

    .line 44
    .line 45
    or-int/lit8 v5, v5, 0x30

    .line 46
    .line 47
    :cond_3
    move-object/from16 v6, p1

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    and-int/lit8 v6, v2, 0x30

    .line 51
    .line 52
    if-nez v6, :cond_3

    .line 53
    .line 54
    move-object/from16 v6, p1

    .line 55
    .line 56
    invoke-interface {v14, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_5

    .line 61
    .line 62
    const/16 v7, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const/16 v7, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v5, v7

    .line 68
    :goto_3
    and-int/lit8 v7, v3, 0x4

    .line 69
    .line 70
    if-eqz v7, :cond_7

    .line 71
    .line 72
    or-int/lit16 v5, v5, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v8, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v8, v2, 0x180

    .line 78
    .line 79
    if-nez v8, :cond_6

    .line 80
    .line 81
    move-object/from16 v8, p2

    .line 82
    .line 83
    invoke-interface {v14, v8}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_8

    .line 88
    .line 89
    const/16 v9, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v9, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v5, v9

    .line 95
    :goto_5
    and-int/lit8 v9, v3, 0x8

    .line 96
    .line 97
    if-eqz v9, :cond_a

    .line 98
    .line 99
    or-int/lit16 v5, v5, 0xc00

    .line 100
    .line 101
    :cond_9
    move/from16 v10, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v10, v2, 0xc00

    .line 105
    .line 106
    if-nez v10, :cond_9

    .line 107
    .line 108
    move/from16 v10, p3

    .line 109
    .line 110
    invoke-interface {v14, v10}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 111
    .line 112
    .line 113
    move-result v11

    .line 114
    if-eqz v11, :cond_b

    .line 115
    .line 116
    const/16 v11, 0x800

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v11, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v5, v11

    .line 122
    :goto_7
    and-int/lit16 v11, v2, 0x6000

    .line 123
    .line 124
    if-nez v11, :cond_e

    .line 125
    .line 126
    and-int/lit8 v11, v3, 0x10

    .line 127
    .line 128
    if-nez v11, :cond_c

    .line 129
    .line 130
    move-object/from16 v11, p4

    .line 131
    .line 132
    invoke-interface {v14, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    if-eqz v12, :cond_d

    .line 137
    .line 138
    const/16 v12, 0x4000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v11, p4

    .line 142
    .line 143
    :cond_d
    const/16 v12, 0x2000

    .line 144
    .line 145
    :goto_8
    or-int/2addr v5, v12

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v11, p4

    .line 148
    .line 149
    :goto_9
    const/high16 v12, 0x30000

    .line 150
    .line 151
    and-int/2addr v12, v2

    .line 152
    if-nez v12, :cond_11

    .line 153
    .line 154
    and-int/lit8 v12, v3, 0x20

    .line 155
    .line 156
    if-nez v12, :cond_f

    .line 157
    .line 158
    move-object/from16 v12, p5

    .line 159
    .line 160
    invoke-interface {v14, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v13

    .line 164
    if-eqz v13, :cond_10

    .line 165
    .line 166
    const/high16 v13, 0x20000

    .line 167
    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move-object/from16 v12, p5

    .line 170
    .line 171
    :cond_10
    const/high16 v13, 0x10000

    .line 172
    .line 173
    :goto_a
    or-int/2addr v5, v13

    .line 174
    goto :goto_b

    .line 175
    :cond_11
    move-object/from16 v12, p5

    .line 176
    .line 177
    :goto_b
    and-int/lit8 v13, v3, 0x40

    .line 178
    .line 179
    const/high16 v15, 0x180000

    .line 180
    .line 181
    if-eqz v13, :cond_13

    .line 182
    .line 183
    or-int/2addr v5, v15

    .line 184
    :cond_12
    move-object/from16 v15, p6

    .line 185
    .line 186
    goto :goto_d

    .line 187
    :cond_13
    and-int/2addr v15, v2

    .line 188
    if-nez v15, :cond_12

    .line 189
    .line 190
    move-object/from16 v15, p6

    .line 191
    .line 192
    invoke-interface {v14, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v16

    .line 196
    if-eqz v16, :cond_14

    .line 197
    .line 198
    const/high16 v16, 0x100000

    .line 199
    .line 200
    goto :goto_c

    .line 201
    :cond_14
    const/high16 v16, 0x80000

    .line 202
    .line 203
    :goto_c
    or-int v5, v5, v16

    .line 204
    .line 205
    :goto_d
    and-int/lit16 v4, v3, 0x80

    .line 206
    .line 207
    const/high16 v17, 0xc00000

    .line 208
    .line 209
    if-eqz v4, :cond_15

    .line 210
    .line 211
    or-int v5, v5, v17

    .line 212
    .line 213
    goto :goto_f

    .line 214
    :cond_15
    and-int v4, v2, v17

    .line 215
    .line 216
    if-nez v4, :cond_17

    .line 217
    .line 218
    invoke-interface {v14, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    if-eqz v4, :cond_16

    .line 223
    .line 224
    const/high16 v4, 0x800000

    .line 225
    .line 226
    goto :goto_e

    .line 227
    :cond_16
    const/high16 v4, 0x400000

    .line 228
    .line 229
    :goto_e
    or-int/2addr v5, v4

    .line 230
    :cond_17
    :goto_f
    const v4, 0x492493

    .line 231
    .line 232
    .line 233
    and-int/2addr v4, v5

    .line 234
    const v2, 0x492492

    .line 235
    .line 236
    .line 237
    if-ne v4, v2, :cond_19

    .line 238
    .line 239
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-nez v2, :cond_18

    .line 244
    .line 245
    goto :goto_10

    .line 246
    :cond_18
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 247
    .line 248
    .line 249
    move-object v3, v8

    .line 250
    move v4, v10

    .line 251
    move-object v5, v11

    .line 252
    move-object v6, v12

    .line 253
    move-object v7, v15

    .line 254
    goto/16 :goto_13

    .line 255
    .line 256
    :cond_19
    :goto_10
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 257
    .line 258
    .line 259
    and-int/lit8 v2, p9, 0x1

    .line 260
    .line 261
    const v17, -0x70001

    .line 262
    .line 263
    .line 264
    const v18, -0xe001

    .line 265
    .line 266
    .line 267
    const/4 v4, 0x1

    .line 268
    if-eqz v2, :cond_1d

    .line 269
    .line 270
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-eqz v2, :cond_1a

    .line 275
    .line 276
    goto :goto_11

    .line 277
    :cond_1a
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 278
    .line 279
    .line 280
    and-int/lit8 v2, v3, 0x10

    .line 281
    .line 282
    if-eqz v2, :cond_1b

    .line 283
    .line 284
    and-int v5, v5, v18

    .line 285
    .line 286
    :cond_1b
    and-int/lit8 v2, v3, 0x20

    .line 287
    .line 288
    if-eqz v2, :cond_1c

    .line 289
    .line 290
    and-int v5, v5, v17

    .line 291
    .line 292
    :cond_1c
    move v7, v5

    .line 293
    move-object v2, v8

    .line 294
    move v3, v10

    .line 295
    move-object v5, v12

    .line 296
    move-object v12, v15

    .line 297
    goto :goto_12

    .line 298
    :cond_1d
    :goto_11
    if-eqz v7, :cond_1e

    .line 299
    .line 300
    sget-object v2, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 301
    .line 302
    move-object v8, v2

    .line 303
    :cond_1e
    if-eqz v9, :cond_1f

    .line 304
    .line 305
    move v10, v4

    .line 306
    :cond_1f
    and-int/lit8 v2, v3, 0x10

    .line 307
    .line 308
    const/4 v7, 0x6

    .line 309
    if-eqz v2, :cond_20

    .line 310
    .line 311
    sget-object v2, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 312
    .line 313
    invoke-virtual {v2, v14, v7}, Landroidx/compose/material3/IconButtonDefaults;->getFilledShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    and-int v5, v5, v18

    .line 318
    .line 319
    move-object v11, v2

    .line 320
    :cond_20
    and-int/lit8 v2, v3, 0x20

    .line 321
    .line 322
    if-eqz v2, :cond_21

    .line 323
    .line 324
    sget-object v2, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 325
    .line 326
    invoke-virtual {v2, v14, v7}, Landroidx/compose/material3/IconButtonDefaults;->filledIconToggleButtonColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconToggleButtonColors;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    and-int v5, v5, v17

    .line 331
    .line 332
    move-object v12, v2

    .line 333
    :cond_21
    if-eqz v13, :cond_1c

    .line 334
    .line 335
    move v7, v5

    .line 336
    move-object v2, v8

    .line 337
    move v3, v10

    .line 338
    move-object v5, v12

    .line 339
    const/4 v12, 0x0

    .line 340
    :goto_12
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 341
    .line 342
    .line 343
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 344
    .line 345
    .line 346
    move-result v8

    .line 347
    if-eqz v8, :cond_22

    .line 348
    .line 349
    const/4 v8, -0x1

    .line 350
    const-string v9, "androidx.compose.material3.FilledIconToggleButton (IconButton.kt:354)"

    .line 351
    .line 352
    const v10, -0x65d0e660

    .line 353
    .line 354
    .line 355
    invoke-static {v10, v7, v8, v9}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 356
    .line 357
    .line 358
    :cond_22
    const/4 v8, 0x0

    .line 359
    sget-object v9, Landroidx/compose/material3/IconButtonKt$FilledIconToggleButton$1;->INSTANCE:Landroidx/compose/material3/IconButtonKt$FilledIconToggleButton$1;

    .line 360
    .line 361
    const/4 v10, 0x0

    .line 362
    invoke-static {v2, v8, v9, v4, v10}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->semantics$default(Landroidx/compose/ui/Modifier;ZLs9/c;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    shr-int/lit8 v9, v7, 0x9

    .line 367
    .line 368
    and-int/lit8 v10, v9, 0xe

    .line 369
    .line 370
    shl-int/lit8 v13, v7, 0x3

    .line 371
    .line 372
    and-int/lit8 v13, v13, 0x70

    .line 373
    .line 374
    or-int/2addr v10, v13

    .line 375
    and-int/lit16 v9, v9, 0x380

    .line 376
    .line 377
    or-int/2addr v9, v10

    .line 378
    invoke-virtual {v5, v3, v0, v14, v9}, Landroidx/compose/material3/IconToggleButtonColors;->containerColor$material3_release(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 379
    .line 380
    .line 381
    move-result-object v10

    .line 382
    invoke-interface {v10}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v10

    .line 386
    check-cast v10, Landroidx/compose/ui/graphics/Color;

    .line 387
    .line 388
    invoke-virtual {v10}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 389
    .line 390
    .line 391
    move-result-wide v15

    .line 392
    invoke-virtual {v5, v3, v0, v14, v9}, Landroidx/compose/material3/IconToggleButtonColors;->contentColor$material3_release(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 393
    .line 394
    .line 395
    move-result-object v9

    .line 396
    invoke-interface {v9}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v9

    .line 400
    check-cast v9, Landroidx/compose/ui/graphics/Color;

    .line 401
    .line 402
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 403
    .line 404
    .line 405
    move-result-wide v9

    .line 406
    new-instance v13, Landroidx/compose/material3/IconButtonKt$FilledIconToggleButton$2;

    .line 407
    .line 408
    invoke-direct {v13, v1}, Landroidx/compose/material3/IconButtonKt$FilledIconToggleButton$2;-><init>(Ls9/e;)V

    .line 409
    .line 410
    .line 411
    const/16 v0, 0x36

    .line 412
    .line 413
    const v1, 0x49a9e7b6

    .line 414
    .line 415
    .line 416
    invoke-static {v1, v4, v13, v14, v0}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 417
    .line 418
    .line 419
    move-result-object v13

    .line 420
    const v0, 0xfc7e

    .line 421
    .line 422
    .line 423
    and-int/2addr v0, v7

    .line 424
    shr-int/lit8 v1, v7, 0x12

    .line 425
    .line 426
    and-int/lit8 v1, v1, 0xe

    .line 427
    .line 428
    or-int/lit8 v1, v1, 0x30

    .line 429
    .line 430
    const/16 v17, 0x380

    .line 431
    .line 432
    move-object v4, v2

    .line 433
    move-object v2, v8

    .line 434
    move-wide v7, v9

    .line 435
    const/4 v9, 0x0

    .line 436
    const/4 v10, 0x0

    .line 437
    move-object/from16 v18, v4

    .line 438
    .line 439
    move-object v4, v11

    .line 440
    const/4 v11, 0x0

    .line 441
    move-object/from16 v19, v5

    .line 442
    .line 443
    move/from16 v20, v0

    .line 444
    .line 445
    move/from16 v0, p0

    .line 446
    .line 447
    move-wide/from16 v21, v15

    .line 448
    .line 449
    move/from16 v15, v20

    .line 450
    .line 451
    move/from16 v16, v1

    .line 452
    .line 453
    move-object v1, v6

    .line 454
    move-wide/from16 v5, v21

    .line 455
    .line 456
    invoke-static/range {v0 .. v17}, Landroidx/compose/material3/SurfaceKt;->Surface-d85dljk(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;III)V

    .line 457
    .line 458
    .line 459
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 460
    .line 461
    .line 462
    move-result v0

    .line 463
    if-eqz v0, :cond_23

    .line 464
    .line 465
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 466
    .line 467
    .line 468
    :cond_23
    move-object v5, v4

    .line 469
    move-object v7, v12

    .line 470
    move-object/from16 v6, v19

    .line 471
    .line 472
    move v4, v3

    .line 473
    move-object/from16 v3, v18

    .line 474
    .line 475
    :goto_13
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 476
    .line 477
    .line 478
    move-result-object v11

    .line 479
    if-eqz v11, :cond_24

    .line 480
    .line 481
    new-instance v0, Landroidx/compose/material3/IconButtonKt$FilledIconToggleButton$3;

    .line 482
    .line 483
    move/from16 v1, p0

    .line 484
    .line 485
    move-object/from16 v2, p1

    .line 486
    .line 487
    move-object/from16 v8, p7

    .line 488
    .line 489
    move/from16 v9, p9

    .line 490
    .line 491
    move/from16 v10, p10

    .line 492
    .line 493
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/IconButtonKt$FilledIconToggleButton$3;-><init>(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconToggleButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;II)V

    .line 494
    .line 495
    .line 496
    invoke-interface {v11, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 497
    .line 498
    .line 499
    :cond_24
    return-void
.end method

.method public static final FilledTonalIconButton(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 26
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Landroidx/compose/ui/graphics/Shape;",
            "Landroidx/compose/material3/IconButtonColors;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p6

    .line 2
    .line 3
    move/from16 v8, p8

    .line 4
    .line 5
    const v0, -0x2eb9f0e7

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p7

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, p9, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v2, v8, 0x6

    .line 19
    .line 20
    move-object/from16 v9, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 24
    .line 25
    move-object/from16 v9, p0

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v8

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v8

    .line 41
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 42
    .line 43
    if-eqz v3, :cond_4

    .line 44
    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 46
    .line 47
    :cond_3
    move-object/from16 v4, p1

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 51
    .line 52
    if-nez v4, :cond_3

    .line 53
    .line 54
    move-object/from16 v4, p1

    .line 55
    .line 56
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_5

    .line 61
    .line 62
    const/16 v5, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const/16 v5, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v2, v5

    .line 68
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 69
    .line 70
    if-eqz v5, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move/from16 v6, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 78
    .line 79
    if-nez v6, :cond_6

    .line 80
    .line 81
    move/from16 v6, p2

    .line 82
    .line 83
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    if-eqz v10, :cond_8

    .line 88
    .line 89
    const/16 v10, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v10, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v10

    .line 95
    :goto_5
    and-int/lit16 v10, v8, 0xc00

    .line 96
    .line 97
    if-nez v10, :cond_b

    .line 98
    .line 99
    and-int/lit8 v10, p9, 0x8

    .line 100
    .line 101
    if-nez v10, :cond_9

    .line 102
    .line 103
    move-object/from16 v10, p3

    .line 104
    .line 105
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v11

    .line 109
    if-eqz v11, :cond_a

    .line 110
    .line 111
    const/16 v11, 0x800

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_9
    move-object/from16 v10, p3

    .line 115
    .line 116
    :cond_a
    const/16 v11, 0x400

    .line 117
    .line 118
    :goto_6
    or-int/2addr v2, v11

    .line 119
    goto :goto_7

    .line 120
    :cond_b
    move-object/from16 v10, p3

    .line 121
    .line 122
    :goto_7
    and-int/lit16 v11, v8, 0x6000

    .line 123
    .line 124
    if-nez v11, :cond_e

    .line 125
    .line 126
    and-int/lit8 v11, p9, 0x10

    .line 127
    .line 128
    if-nez v11, :cond_c

    .line 129
    .line 130
    move-object/from16 v11, p4

    .line 131
    .line 132
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    if-eqz v12, :cond_d

    .line 137
    .line 138
    const/16 v12, 0x4000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v11, p4

    .line 142
    .line 143
    :cond_d
    const/16 v12, 0x2000

    .line 144
    .line 145
    :goto_8
    or-int/2addr v2, v12

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v11, p4

    .line 148
    .line 149
    :goto_9
    and-int/lit8 v12, p9, 0x20

    .line 150
    .line 151
    const/high16 v13, 0x30000

    .line 152
    .line 153
    if-eqz v12, :cond_10

    .line 154
    .line 155
    or-int/2addr v2, v13

    .line 156
    :cond_f
    move-object/from16 v13, p5

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v13, v8

    .line 160
    if-nez v13, :cond_f

    .line 161
    .line 162
    move-object/from16 v13, p5

    .line 163
    .line 164
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v14

    .line 168
    if-eqz v14, :cond_11

    .line 169
    .line 170
    const/high16 v14, 0x20000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v14, 0x10000

    .line 174
    .line 175
    :goto_a
    or-int/2addr v2, v14

    .line 176
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 177
    .line 178
    const/high16 v15, 0x180000

    .line 179
    .line 180
    if-eqz v14, :cond_12

    .line 181
    .line 182
    or-int/2addr v2, v15

    .line 183
    goto :goto_d

    .line 184
    :cond_12
    and-int v14, v8, v15

    .line 185
    .line 186
    if-nez v14, :cond_14

    .line 187
    .line 188
    invoke-interface {v1, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v14

    .line 192
    if-eqz v14, :cond_13

    .line 193
    .line 194
    const/high16 v14, 0x100000

    .line 195
    .line 196
    goto :goto_c

    .line 197
    :cond_13
    const/high16 v14, 0x80000

    .line 198
    .line 199
    :goto_c
    or-int/2addr v2, v14

    .line 200
    :cond_14
    :goto_d
    const v14, 0x92493

    .line 201
    .line 202
    .line 203
    and-int/2addr v14, v2

    .line 204
    const v15, 0x92492

    .line 205
    .line 206
    .line 207
    if-ne v14, v15, :cond_16

    .line 208
    .line 209
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 210
    .line 211
    .line 212
    move-result v14

    .line 213
    if-nez v14, :cond_15

    .line 214
    .line 215
    goto :goto_e

    .line 216
    :cond_15
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 217
    .line 218
    .line 219
    move-object/from16 v22, v1

    .line 220
    .line 221
    move-object v2, v4

    .line 222
    move v3, v6

    .line 223
    move-object v4, v10

    .line 224
    move-object v5, v11

    .line 225
    move-object v6, v13

    .line 226
    goto/16 :goto_13

    .line 227
    .line 228
    :cond_16
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 229
    .line 230
    .line 231
    and-int/lit8 v14, v8, 0x1

    .line 232
    .line 233
    const v16, -0xe001

    .line 234
    .line 235
    .line 236
    const/4 v15, 0x1

    .line 237
    if-eqz v14, :cond_1a

    .line 238
    .line 239
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 240
    .line 241
    .line 242
    move-result v14

    .line 243
    if-eqz v14, :cond_17

    .line 244
    .line 245
    goto :goto_10

    .line 246
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 247
    .line 248
    .line 249
    and-int/lit8 v3, p9, 0x8

    .line 250
    .line 251
    if-eqz v3, :cond_18

    .line 252
    .line 253
    and-int/lit16 v2, v2, -0x1c01

    .line 254
    .line 255
    :cond_18
    and-int/lit8 v3, p9, 0x10

    .line 256
    .line 257
    if-eqz v3, :cond_19

    .line 258
    .line 259
    and-int v2, v2, v16

    .line 260
    .line 261
    :cond_19
    move-object v3, v4

    .line 262
    move-object v12, v10

    .line 263
    move-object/from16 v20, v13

    .line 264
    .line 265
    move v4, v2

    .line 266
    move-object v2, v11

    .line 267
    :goto_f
    move v11, v6

    .line 268
    goto :goto_12

    .line 269
    :cond_1a
    :goto_10
    if-eqz v3, :cond_1b

    .line 270
    .line 271
    sget-object v3, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 272
    .line 273
    goto :goto_11

    .line 274
    :cond_1b
    move-object v3, v4

    .line 275
    :goto_11
    if-eqz v5, :cond_1c

    .line 276
    .line 277
    move v6, v15

    .line 278
    :cond_1c
    and-int/lit8 v4, p9, 0x8

    .line 279
    .line 280
    const/4 v5, 0x6

    .line 281
    if-eqz v4, :cond_1d

    .line 282
    .line 283
    sget-object v4, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 284
    .line 285
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/IconButtonDefaults;->getFilledShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 286
    .line 287
    .line 288
    move-result-object v4

    .line 289
    and-int/lit16 v2, v2, -0x1c01

    .line 290
    .line 291
    move-object v10, v4

    .line 292
    :cond_1d
    and-int/lit8 v4, p9, 0x10

    .line 293
    .line 294
    if-eqz v4, :cond_1e

    .line 295
    .line 296
    sget-object v4, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 297
    .line 298
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/IconButtonDefaults;->filledTonalIconButtonColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    and-int v2, v2, v16

    .line 303
    .line 304
    move-object v11, v4

    .line 305
    :cond_1e
    move v4, v2

    .line 306
    if-eqz v12, :cond_1f

    .line 307
    .line 308
    move-object v12, v10

    .line 309
    move-object v2, v11

    .line 310
    const/16 v20, 0x0

    .line 311
    .line 312
    goto :goto_f

    .line 313
    :cond_1f
    move-object v12, v10

    .line 314
    move-object v2, v11

    .line 315
    move-object/from16 v20, v13

    .line 316
    .line 317
    goto :goto_f

    .line 318
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 319
    .line 320
    .line 321
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 322
    .line 323
    .line 324
    move-result v5

    .line 325
    if-eqz v5, :cond_20

    .line 326
    .line 327
    const/4 v5, -0x1

    .line 328
    const-string v6, "androidx.compose.material3.FilledTonalIconButton (IconButton.kt:289)"

    .line 329
    .line 330
    invoke-static {v0, v4, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 331
    .line 332
    .line 333
    :cond_20
    const/4 v0, 0x0

    .line 334
    sget-object v5, Landroidx/compose/material3/IconButtonKt$FilledTonalIconButton$1;->INSTANCE:Landroidx/compose/material3/IconButtonKt$FilledTonalIconButton$1;

    .line 335
    .line 336
    const/4 v6, 0x0

    .line 337
    invoke-static {v3, v0, v5, v15, v6}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->semantics$default(Landroidx/compose/ui/Modifier;ZLs9/c;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 338
    .line 339
    .line 340
    move-result-object v10

    .line 341
    invoke-virtual {v2, v11}, Landroidx/compose/material3/IconButtonColors;->containerColor-vNxB06k$material3_release(Z)J

    .line 342
    .line 343
    .line 344
    move-result-wide v13

    .line 345
    invoke-virtual {v2, v11}, Landroidx/compose/material3/IconButtonColors;->contentColor-vNxB06k$material3_release(Z)J

    .line 346
    .line 347
    .line 348
    move-result-wide v5

    .line 349
    new-instance v0, Landroidx/compose/material3/IconButtonKt$FilledTonalIconButton$2;

    .line 350
    .line 351
    invoke-direct {v0, v7}, Landroidx/compose/material3/IconButtonKt$FilledTonalIconButton$2;-><init>(Ls9/e;)V

    .line 352
    .line 353
    .line 354
    move-object/from16 p1, v2

    .line 355
    .line 356
    const/16 v2, 0x36

    .line 357
    .line 358
    move-object/from16 p2, v3

    .line 359
    .line 360
    const v3, -0x69ac129c

    .line 361
    .line 362
    .line 363
    invoke-static {v3, v15, v0, v1, v2}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 364
    .line 365
    .line 366
    move-result-object v21

    .line 367
    and-int/lit16 v0, v4, 0x1f8e

    .line 368
    .line 369
    shl-int/lit8 v2, v4, 0xc

    .line 370
    .line 371
    const/high16 v3, 0x70000000

    .line 372
    .line 373
    and-int/2addr v2, v3

    .line 374
    or-int v23, v0, v2

    .line 375
    .line 376
    const/16 v24, 0x6

    .line 377
    .line 378
    const/16 v25, 0x1c0

    .line 379
    .line 380
    const/16 v17, 0x0

    .line 381
    .line 382
    const/16 v18, 0x0

    .line 383
    .line 384
    const/16 v19, 0x0

    .line 385
    .line 386
    move-object/from16 v22, v1

    .line 387
    .line 388
    move-wide v15, v5

    .line 389
    invoke-static/range {v9 .. v25}, Landroidx/compose/material3/SurfaceKt;->Surface-o_FOJdg(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;III)V

    .line 390
    .line 391
    .line 392
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    if-eqz v0, :cond_21

    .line 397
    .line 398
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 399
    .line 400
    .line 401
    :cond_21
    move-object/from16 v5, p1

    .line 402
    .line 403
    move-object/from16 v2, p2

    .line 404
    .line 405
    move v3, v11

    .line 406
    move-object v4, v12

    .line 407
    move-object/from16 v6, v20

    .line 408
    .line 409
    :goto_13
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 410
    .line 411
    .line 412
    move-result-object v10

    .line 413
    if-eqz v10, :cond_22

    .line 414
    .line 415
    new-instance v0, Landroidx/compose/material3/IconButtonKt$FilledTonalIconButton$3;

    .line 416
    .line 417
    move-object/from16 v1, p0

    .line 418
    .line 419
    move/from16 v9, p9

    .line 420
    .line 421
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/IconButtonKt$FilledTonalIconButton$3;-><init>(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;II)V

    .line 422
    .line 423
    .line 424
    invoke-interface {v10, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 425
    .line 426
    .line 427
    :cond_22
    return-void
.end method

.method public static final FilledTonalIconToggleButton(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconToggleButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 23
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ls9/c;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Landroidx/compose/ui/graphics/Shape;",
            "Landroidx/compose/material3/IconToggleButtonColors;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p7

    .line 4
    .line 5
    move/from16 v2, p9

    .line 6
    .line 7
    move/from16 v3, p10

    .line 8
    .line 9
    const v4, 0x63e7179e

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p8

    .line 13
    .line 14
    invoke-interface {v5, v4}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 15
    .line 16
    .line 17
    move-result-object v14

    .line 18
    and-int/lit8 v5, v3, 0x1

    .line 19
    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    or-int/lit8 v5, v2, 0x6

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v5, v2, 0x6

    .line 26
    .line 27
    if-nez v5, :cond_2

    .line 28
    .line 29
    invoke-interface {v14, v0}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v5, 0x2

    .line 38
    :goto_0
    or-int/2addr v5, v2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v5, v2

    .line 41
    :goto_1
    and-int/lit8 v6, v3, 0x2

    .line 42
    .line 43
    if-eqz v6, :cond_4

    .line 44
    .line 45
    or-int/lit8 v5, v5, 0x30

    .line 46
    .line 47
    :cond_3
    move-object/from16 v6, p1

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    and-int/lit8 v6, v2, 0x30

    .line 51
    .line 52
    if-nez v6, :cond_3

    .line 53
    .line 54
    move-object/from16 v6, p1

    .line 55
    .line 56
    invoke-interface {v14, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_5

    .line 61
    .line 62
    const/16 v7, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const/16 v7, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v5, v7

    .line 68
    :goto_3
    and-int/lit8 v7, v3, 0x4

    .line 69
    .line 70
    if-eqz v7, :cond_7

    .line 71
    .line 72
    or-int/lit16 v5, v5, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v8, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v8, v2, 0x180

    .line 78
    .line 79
    if-nez v8, :cond_6

    .line 80
    .line 81
    move-object/from16 v8, p2

    .line 82
    .line 83
    invoke-interface {v14, v8}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_8

    .line 88
    .line 89
    const/16 v9, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v9, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v5, v9

    .line 95
    :goto_5
    and-int/lit8 v9, v3, 0x8

    .line 96
    .line 97
    if-eqz v9, :cond_a

    .line 98
    .line 99
    or-int/lit16 v5, v5, 0xc00

    .line 100
    .line 101
    :cond_9
    move/from16 v10, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v10, v2, 0xc00

    .line 105
    .line 106
    if-nez v10, :cond_9

    .line 107
    .line 108
    move/from16 v10, p3

    .line 109
    .line 110
    invoke-interface {v14, v10}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 111
    .line 112
    .line 113
    move-result v11

    .line 114
    if-eqz v11, :cond_b

    .line 115
    .line 116
    const/16 v11, 0x800

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v11, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v5, v11

    .line 122
    :goto_7
    and-int/lit16 v11, v2, 0x6000

    .line 123
    .line 124
    if-nez v11, :cond_e

    .line 125
    .line 126
    and-int/lit8 v11, v3, 0x10

    .line 127
    .line 128
    if-nez v11, :cond_c

    .line 129
    .line 130
    move-object/from16 v11, p4

    .line 131
    .line 132
    invoke-interface {v14, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    if-eqz v12, :cond_d

    .line 137
    .line 138
    const/16 v12, 0x4000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v11, p4

    .line 142
    .line 143
    :cond_d
    const/16 v12, 0x2000

    .line 144
    .line 145
    :goto_8
    or-int/2addr v5, v12

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v11, p4

    .line 148
    .line 149
    :goto_9
    const/high16 v12, 0x30000

    .line 150
    .line 151
    and-int/2addr v12, v2

    .line 152
    if-nez v12, :cond_11

    .line 153
    .line 154
    and-int/lit8 v12, v3, 0x20

    .line 155
    .line 156
    if-nez v12, :cond_f

    .line 157
    .line 158
    move-object/from16 v12, p5

    .line 159
    .line 160
    invoke-interface {v14, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v13

    .line 164
    if-eqz v13, :cond_10

    .line 165
    .line 166
    const/high16 v13, 0x20000

    .line 167
    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move-object/from16 v12, p5

    .line 170
    .line 171
    :cond_10
    const/high16 v13, 0x10000

    .line 172
    .line 173
    :goto_a
    or-int/2addr v5, v13

    .line 174
    goto :goto_b

    .line 175
    :cond_11
    move-object/from16 v12, p5

    .line 176
    .line 177
    :goto_b
    and-int/lit8 v13, v3, 0x40

    .line 178
    .line 179
    const/high16 v15, 0x180000

    .line 180
    .line 181
    if-eqz v13, :cond_13

    .line 182
    .line 183
    or-int/2addr v5, v15

    .line 184
    :cond_12
    move-object/from16 v15, p6

    .line 185
    .line 186
    goto :goto_d

    .line 187
    :cond_13
    and-int/2addr v15, v2

    .line 188
    if-nez v15, :cond_12

    .line 189
    .line 190
    move-object/from16 v15, p6

    .line 191
    .line 192
    invoke-interface {v14, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v16

    .line 196
    if-eqz v16, :cond_14

    .line 197
    .line 198
    const/high16 v16, 0x100000

    .line 199
    .line 200
    goto :goto_c

    .line 201
    :cond_14
    const/high16 v16, 0x80000

    .line 202
    .line 203
    :goto_c
    or-int v5, v5, v16

    .line 204
    .line 205
    :goto_d
    and-int/lit16 v4, v3, 0x80

    .line 206
    .line 207
    const/high16 v17, 0xc00000

    .line 208
    .line 209
    if-eqz v4, :cond_15

    .line 210
    .line 211
    or-int v5, v5, v17

    .line 212
    .line 213
    goto :goto_f

    .line 214
    :cond_15
    and-int v4, v2, v17

    .line 215
    .line 216
    if-nez v4, :cond_17

    .line 217
    .line 218
    invoke-interface {v14, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    if-eqz v4, :cond_16

    .line 223
    .line 224
    const/high16 v4, 0x800000

    .line 225
    .line 226
    goto :goto_e

    .line 227
    :cond_16
    const/high16 v4, 0x400000

    .line 228
    .line 229
    :goto_e
    or-int/2addr v5, v4

    .line 230
    :cond_17
    :goto_f
    const v4, 0x492493

    .line 231
    .line 232
    .line 233
    and-int/2addr v4, v5

    .line 234
    const v2, 0x492492

    .line 235
    .line 236
    .line 237
    if-ne v4, v2, :cond_19

    .line 238
    .line 239
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-nez v2, :cond_18

    .line 244
    .line 245
    goto :goto_10

    .line 246
    :cond_18
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 247
    .line 248
    .line 249
    move-object v3, v8

    .line 250
    move v4, v10

    .line 251
    move-object v5, v11

    .line 252
    move-object v6, v12

    .line 253
    move-object v7, v15

    .line 254
    goto/16 :goto_13

    .line 255
    .line 256
    :cond_19
    :goto_10
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 257
    .line 258
    .line 259
    and-int/lit8 v2, p9, 0x1

    .line 260
    .line 261
    const v17, -0x70001

    .line 262
    .line 263
    .line 264
    const v18, -0xe001

    .line 265
    .line 266
    .line 267
    const/4 v4, 0x1

    .line 268
    if-eqz v2, :cond_1d

    .line 269
    .line 270
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-eqz v2, :cond_1a

    .line 275
    .line 276
    goto :goto_11

    .line 277
    :cond_1a
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 278
    .line 279
    .line 280
    and-int/lit8 v2, v3, 0x10

    .line 281
    .line 282
    if-eqz v2, :cond_1b

    .line 283
    .line 284
    and-int v5, v5, v18

    .line 285
    .line 286
    :cond_1b
    and-int/lit8 v2, v3, 0x20

    .line 287
    .line 288
    if-eqz v2, :cond_1c

    .line 289
    .line 290
    and-int v5, v5, v17

    .line 291
    .line 292
    :cond_1c
    move v7, v5

    .line 293
    move-object v2, v8

    .line 294
    move v3, v10

    .line 295
    move-object v5, v12

    .line 296
    move-object v12, v15

    .line 297
    goto :goto_12

    .line 298
    :cond_1d
    :goto_11
    if-eqz v7, :cond_1e

    .line 299
    .line 300
    sget-object v2, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 301
    .line 302
    move-object v8, v2

    .line 303
    :cond_1e
    if-eqz v9, :cond_1f

    .line 304
    .line 305
    move v10, v4

    .line 306
    :cond_1f
    and-int/lit8 v2, v3, 0x10

    .line 307
    .line 308
    const/4 v7, 0x6

    .line 309
    if-eqz v2, :cond_20

    .line 310
    .line 311
    sget-object v2, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 312
    .line 313
    invoke-virtual {v2, v14, v7}, Landroidx/compose/material3/IconButtonDefaults;->getFilledShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    and-int v5, v5, v18

    .line 318
    .line 319
    move-object v11, v2

    .line 320
    :cond_20
    and-int/lit8 v2, v3, 0x20

    .line 321
    .line 322
    if-eqz v2, :cond_21

    .line 323
    .line 324
    sget-object v2, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 325
    .line 326
    invoke-virtual {v2, v14, v7}, Landroidx/compose/material3/IconButtonDefaults;->filledTonalIconToggleButtonColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconToggleButtonColors;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    and-int v5, v5, v17

    .line 331
    .line 332
    move-object v12, v2

    .line 333
    :cond_21
    if-eqz v13, :cond_1c

    .line 334
    .line 335
    move v7, v5

    .line 336
    move-object v2, v8

    .line 337
    move v3, v10

    .line 338
    move-object v5, v12

    .line 339
    const/4 v12, 0x0

    .line 340
    :goto_12
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 341
    .line 342
    .line 343
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 344
    .line 345
    .line 346
    move-result v8

    .line 347
    if-eqz v8, :cond_22

    .line 348
    .line 349
    const/4 v8, -0x1

    .line 350
    const-string v9, "androidx.compose.material3.FilledTonalIconToggleButton (IconButton.kt:425)"

    .line 351
    .line 352
    const v10, 0x63e7179e

    .line 353
    .line 354
    .line 355
    invoke-static {v10, v7, v8, v9}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 356
    .line 357
    .line 358
    :cond_22
    const/4 v8, 0x0

    .line 359
    sget-object v9, Landroidx/compose/material3/IconButtonKt$FilledTonalIconToggleButton$1;->INSTANCE:Landroidx/compose/material3/IconButtonKt$FilledTonalIconToggleButton$1;

    .line 360
    .line 361
    const/4 v10, 0x0

    .line 362
    invoke-static {v2, v8, v9, v4, v10}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->semantics$default(Landroidx/compose/ui/Modifier;ZLs9/c;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    shr-int/lit8 v9, v7, 0x9

    .line 367
    .line 368
    and-int/lit8 v10, v9, 0xe

    .line 369
    .line 370
    shl-int/lit8 v13, v7, 0x3

    .line 371
    .line 372
    and-int/lit8 v13, v13, 0x70

    .line 373
    .line 374
    or-int/2addr v10, v13

    .line 375
    and-int/lit16 v9, v9, 0x380

    .line 376
    .line 377
    or-int/2addr v9, v10

    .line 378
    invoke-virtual {v5, v3, v0, v14, v9}, Landroidx/compose/material3/IconToggleButtonColors;->containerColor$material3_release(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 379
    .line 380
    .line 381
    move-result-object v10

    .line 382
    invoke-interface {v10}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v10

    .line 386
    check-cast v10, Landroidx/compose/ui/graphics/Color;

    .line 387
    .line 388
    invoke-virtual {v10}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 389
    .line 390
    .line 391
    move-result-wide v15

    .line 392
    invoke-virtual {v5, v3, v0, v14, v9}, Landroidx/compose/material3/IconToggleButtonColors;->contentColor$material3_release(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 393
    .line 394
    .line 395
    move-result-object v9

    .line 396
    invoke-interface {v9}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v9

    .line 400
    check-cast v9, Landroidx/compose/ui/graphics/Color;

    .line 401
    .line 402
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 403
    .line 404
    .line 405
    move-result-wide v9

    .line 406
    new-instance v13, Landroidx/compose/material3/IconButtonKt$FilledTonalIconToggleButton$2;

    .line 407
    .line 408
    invoke-direct {v13, v1}, Landroidx/compose/material3/IconButtonKt$FilledTonalIconToggleButton$2;-><init>(Ls9/e;)V

    .line 409
    .line 410
    .line 411
    const/16 v0, 0x36

    .line 412
    .line 413
    const v1, -0x37858b8

    .line 414
    .line 415
    .line 416
    invoke-static {v1, v4, v13, v14, v0}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 417
    .line 418
    .line 419
    move-result-object v13

    .line 420
    const v0, 0xfc7e

    .line 421
    .line 422
    .line 423
    and-int/2addr v0, v7

    .line 424
    shr-int/lit8 v1, v7, 0x12

    .line 425
    .line 426
    and-int/lit8 v1, v1, 0xe

    .line 427
    .line 428
    or-int/lit8 v1, v1, 0x30

    .line 429
    .line 430
    const/16 v17, 0x380

    .line 431
    .line 432
    move-object v4, v2

    .line 433
    move-object v2, v8

    .line 434
    move-wide v7, v9

    .line 435
    const/4 v9, 0x0

    .line 436
    const/4 v10, 0x0

    .line 437
    move-object/from16 v18, v4

    .line 438
    .line 439
    move-object v4, v11

    .line 440
    const/4 v11, 0x0

    .line 441
    move-object/from16 v19, v5

    .line 442
    .line 443
    move/from16 v20, v0

    .line 444
    .line 445
    move/from16 v0, p0

    .line 446
    .line 447
    move-wide/from16 v21, v15

    .line 448
    .line 449
    move/from16 v15, v20

    .line 450
    .line 451
    move/from16 v16, v1

    .line 452
    .line 453
    move-object v1, v6

    .line 454
    move-wide/from16 v5, v21

    .line 455
    .line 456
    invoke-static/range {v0 .. v17}, Landroidx/compose/material3/SurfaceKt;->Surface-d85dljk(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;III)V

    .line 457
    .line 458
    .line 459
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 460
    .line 461
    .line 462
    move-result v0

    .line 463
    if-eqz v0, :cond_23

    .line 464
    .line 465
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 466
    .line 467
    .line 468
    :cond_23
    move-object v5, v4

    .line 469
    move-object v7, v12

    .line 470
    move-object/from16 v6, v19

    .line 471
    .line 472
    move v4, v3

    .line 473
    move-object/from16 v3, v18

    .line 474
    .line 475
    :goto_13
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 476
    .line 477
    .line 478
    move-result-object v11

    .line 479
    if-eqz v11, :cond_24

    .line 480
    .line 481
    new-instance v0, Landroidx/compose/material3/IconButtonKt$FilledTonalIconToggleButton$3;

    .line 482
    .line 483
    move/from16 v1, p0

    .line 484
    .line 485
    move-object/from16 v2, p1

    .line 486
    .line 487
    move-object/from16 v8, p7

    .line 488
    .line 489
    move/from16 v9, p9

    .line 490
    .line 491
    move/from16 v10, p10

    .line 492
    .line 493
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/IconButtonKt$FilledTonalIconToggleButton$3;-><init>(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconToggleButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;II)V

    .line 494
    .line 495
    .line 496
    invoke-interface {v11, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 497
    .line 498
    .line 499
    :cond_24
    return-void
.end method

.method public static final IconButton(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;II)V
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
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Landroidx/compose/material3/IconButtonColors;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p5

    .line 2
    .line 3
    move/from16 v7, p7

    .line 4
    .line 5
    const v0, -0x441f35f2

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p6

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    and-int/lit8 v1, p8, 0x1

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    or-int/lit8 v1, v7, 0x6

    .line 20
    .line 21
    move v3, v1

    .line 22
    move-object/from16 v1, p0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v1, v7, 0x6

    .line 26
    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    move-object/from16 v1, p0

    .line 30
    .line 31
    invoke-interface {v12, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    const/4 v3, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move v3, v2

    .line 40
    :goto_0
    or-int/2addr v3, v7

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move-object/from16 v1, p0

    .line 43
    .line 44
    move v3, v7

    .line 45
    :goto_1
    and-int/lit8 v4, p8, 0x2

    .line 46
    .line 47
    if-eqz v4, :cond_4

    .line 48
    .line 49
    or-int/lit8 v3, v3, 0x30

    .line 50
    .line 51
    :cond_3
    move-object/from16 v5, p1

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    and-int/lit8 v5, v7, 0x30

    .line 55
    .line 56
    if-nez v5, :cond_3

    .line 57
    .line 58
    move-object/from16 v5, p1

    .line 59
    .line 60
    invoke-interface {v12, v5}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    if-eqz v8, :cond_5

    .line 65
    .line 66
    const/16 v8, 0x20

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_5
    const/16 v8, 0x10

    .line 70
    .line 71
    :goto_2
    or-int/2addr v3, v8

    .line 72
    :goto_3
    and-int/lit8 v8, p8, 0x4

    .line 73
    .line 74
    if-eqz v8, :cond_7

    .line 75
    .line 76
    or-int/lit16 v3, v3, 0x180

    .line 77
    .line 78
    :cond_6
    move/from16 v9, p2

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_7
    and-int/lit16 v9, v7, 0x180

    .line 82
    .line 83
    if-nez v9, :cond_6

    .line 84
    .line 85
    move/from16 v9, p2

    .line 86
    .line 87
    invoke-interface {v12, v9}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    if-eqz v10, :cond_8

    .line 92
    .line 93
    const/16 v10, 0x100

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_8
    const/16 v10, 0x80

    .line 97
    .line 98
    :goto_4
    or-int/2addr v3, v10

    .line 99
    :goto_5
    and-int/lit16 v10, v7, 0xc00

    .line 100
    .line 101
    if-nez v10, :cond_b

    .line 102
    .line 103
    and-int/lit8 v10, p8, 0x8

    .line 104
    .line 105
    if-nez v10, :cond_9

    .line 106
    .line 107
    move-object/from16 v10, p3

    .line 108
    .line 109
    invoke-interface {v12, v10}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    if-eqz v11, :cond_a

    .line 114
    .line 115
    const/16 v11, 0x800

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_9
    move-object/from16 v10, p3

    .line 119
    .line 120
    :cond_a
    const/16 v11, 0x400

    .line 121
    .line 122
    :goto_6
    or-int/2addr v3, v11

    .line 123
    goto :goto_7

    .line 124
    :cond_b
    move-object/from16 v10, p3

    .line 125
    .line 126
    :goto_7
    and-int/lit8 v11, p8, 0x10

    .line 127
    .line 128
    if-eqz v11, :cond_d

    .line 129
    .line 130
    or-int/lit16 v3, v3, 0x6000

    .line 131
    .line 132
    :cond_c
    move-object/from16 v13, p4

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_d
    and-int/lit16 v13, v7, 0x6000

    .line 136
    .line 137
    if-nez v13, :cond_c

    .line 138
    .line 139
    move-object/from16 v13, p4

    .line 140
    .line 141
    invoke-interface {v12, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v14

    .line 145
    if-eqz v14, :cond_e

    .line 146
    .line 147
    const/16 v14, 0x4000

    .line 148
    .line 149
    goto :goto_8

    .line 150
    :cond_e
    const/16 v14, 0x2000

    .line 151
    .line 152
    :goto_8
    or-int/2addr v3, v14

    .line 153
    :goto_9
    and-int/lit8 v14, p8, 0x20

    .line 154
    .line 155
    const/high16 v15, 0x30000

    .line 156
    .line 157
    if-eqz v14, :cond_f

    .line 158
    .line 159
    or-int/2addr v3, v15

    .line 160
    goto :goto_b

    .line 161
    :cond_f
    and-int v14, v7, v15

    .line 162
    .line 163
    if-nez v14, :cond_11

    .line 164
    .line 165
    invoke-interface {v12, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v14

    .line 169
    if-eqz v14, :cond_10

    .line 170
    .line 171
    const/high16 v14, 0x20000

    .line 172
    .line 173
    goto :goto_a

    .line 174
    :cond_10
    const/high16 v14, 0x10000

    .line 175
    .line 176
    :goto_a
    or-int/2addr v3, v14

    .line 177
    :cond_11
    :goto_b
    const v14, 0x12493

    .line 178
    .line 179
    .line 180
    and-int/2addr v14, v3

    .line 181
    const v15, 0x12492

    .line 182
    .line 183
    .line 184
    if-ne v14, v15, :cond_13

    .line 185
    .line 186
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 187
    .line 188
    .line 189
    move-result v14

    .line 190
    if-nez v14, :cond_12

    .line 191
    .line 192
    goto :goto_d

    .line 193
    :cond_12
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 194
    .line 195
    .line 196
    move-object v2, v5

    .line 197
    move-object v4, v10

    .line 198
    move-object v5, v13

    .line 199
    :goto_c
    move v3, v9

    .line 200
    goto/16 :goto_13

    .line 201
    .line 202
    :cond_13
    :goto_d
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 203
    .line 204
    .line 205
    and-int/lit8 v14, v7, 0x1

    .line 206
    .line 207
    const/4 v15, 0x6

    .line 208
    if-eqz v14, :cond_16

    .line 209
    .line 210
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 211
    .line 212
    .line 213
    move-result v14

    .line 214
    if-eqz v14, :cond_14

    .line 215
    .line 216
    goto :goto_f

    .line 217
    :cond_14
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 218
    .line 219
    .line 220
    and-int/lit8 v4, p8, 0x8

    .line 221
    .line 222
    if-eqz v4, :cond_15

    .line 223
    .line 224
    and-int/lit16 v3, v3, -0x1c01

    .line 225
    .line 226
    :cond_15
    move v8, v3

    .line 227
    move-object v4, v5

    .line 228
    :goto_e
    move v3, v9

    .line 229
    move-object v5, v10

    .line 230
    move-object/from16 v16, v13

    .line 231
    .line 232
    goto :goto_11

    .line 233
    :cond_16
    :goto_f
    if-eqz v4, :cond_17

    .line 234
    .line 235
    sget-object v4, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 236
    .line 237
    goto :goto_10

    .line 238
    :cond_17
    move-object v4, v5

    .line 239
    :goto_10
    if-eqz v8, :cond_18

    .line 240
    .line 241
    const/4 v5, 0x1

    .line 242
    move v9, v5

    .line 243
    :cond_18
    and-int/lit8 v5, p8, 0x8

    .line 244
    .line 245
    if-eqz v5, :cond_19

    .line 246
    .line 247
    sget-object v5, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 248
    .line 249
    invoke-virtual {v5, v12, v15}, Landroidx/compose/material3/IconButtonDefaults;->iconButtonColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    and-int/lit16 v3, v3, -0x1c01

    .line 254
    .line 255
    move-object v10, v5

    .line 256
    :cond_19
    if-eqz v11, :cond_1a

    .line 257
    .line 258
    const/4 v5, 0x0

    .line 259
    move v8, v3

    .line 260
    move-object/from16 v16, v5

    .line 261
    .line 262
    move v3, v9

    .line 263
    move-object v5, v10

    .line 264
    goto :goto_11

    .line 265
    :cond_1a
    move v8, v3

    .line 266
    goto :goto_e

    .line 267
    :goto_11
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 268
    .line 269
    .line 270
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 271
    .line 272
    .line 273
    move-result v9

    .line 274
    if-eqz v9, :cond_1b

    .line 275
    .line 276
    const/4 v9, -0x1

    .line 277
    const-string v10, "androidx.compose.material3.IconButton (IconButton.kt:88)"

    .line 278
    .line 279
    invoke-static {v0, v8, v9, v10}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 280
    .line 281
    .line 282
    :cond_1b
    invoke-static {v4}, Landroidx/compose/material3/InteractiveComponentSizeKt;->minimumInteractiveComponentSize(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    sget-object v9, Landroidx/compose/material3/tokens/IconButtonTokens;->INSTANCE:Landroidx/compose/material3/tokens/IconButtonTokens;

    .line 287
    .line 288
    invoke-virtual {v9}, Landroidx/compose/material3/tokens/IconButtonTokens;->getStateLayerSize-D9Ej5fM()F

    .line 289
    .line 290
    .line 291
    move-result v10

    .line 292
    invoke-static {v0, v10}, Landroidx/compose/foundation/layout/SizeKt;->size-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {v9}, Landroidx/compose/material3/tokens/IconButtonTokens;->getStateLayerShape()Landroidx/compose/material3/tokens/ShapeKeyTokens;

    .line 297
    .line 298
    .line 299
    move-result-object v10

    .line 300
    invoke-static {v10, v12, v15}, Landroidx/compose/material3/ShapesKt;->getValue(Landroidx/compose/material3/tokens/ShapeKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 301
    .line 302
    .line 303
    move-result-object v10

    .line 304
    invoke-static {v0, v10}, Landroidx/compose/ui/draw/ClipKt;->clip(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;

    .line 305
    .line 306
    .line 307
    move-result-object v17

    .line 308
    invoke-virtual {v5, v3}, Landroidx/compose/material3/IconButtonColors;->containerColor-vNxB06k$material3_release(Z)J

    .line 309
    .line 310
    .line 311
    move-result-wide v18

    .line 312
    const/16 v21, 0x2

    .line 313
    .line 314
    const/16 v22, 0x0

    .line 315
    .line 316
    const/16 v20, 0x0

    .line 317
    .line 318
    invoke-static/range {v17 .. v22}, Landroidx/compose/foundation/BackgroundKt;->background-bw27NRU$default(Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    sget-object v10, Landroidx/compose/ui/semantics/Role;->Companion:Landroidx/compose/ui/semantics/Role$Companion;

    .line 323
    .line 324
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/Role$Companion;->getButton-o7Vup1c()I

    .line 325
    .line 326
    .line 327
    move-result v15

    .line 328
    invoke-virtual {v9}, Landroidx/compose/material3/tokens/IconButtonTokens;->getStateLayerSize-D9Ej5fM()F

    .line 329
    .line 330
    .line 331
    move-result v9

    .line 332
    int-to-float v2, v2

    .line 333
    div-float/2addr v9, v2

    .line 334
    invoke-static {v9}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 335
    .line 336
    .line 337
    move-result v9

    .line 338
    const/16 v13, 0x36

    .line 339
    .line 340
    const/4 v14, 0x4

    .line 341
    move v2, v8

    .line 342
    const/4 v8, 0x0

    .line 343
    const-wide/16 v10, 0x0

    .line 344
    .line 345
    invoke-static/range {v8 .. v14}, Landroidx/compose/material3/RippleKt;->rippleOrFallbackImplementation-9IZ8Weo(ZFJLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/Indication;

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    invoke-static {v15}, Landroidx/compose/ui/semantics/Role;->box-impl(I)Landroidx/compose/ui/semantics/Role;

    .line 350
    .line 351
    .line 352
    move-result-object v18

    .line 353
    const/16 v20, 0x8

    .line 354
    .line 355
    const/16 v21, 0x0

    .line 356
    .line 357
    const/16 v17, 0x0

    .line 358
    .line 359
    move-object v13, v0

    .line 360
    move-object/from16 v19, v1

    .line 361
    .line 362
    move-object v15, v8

    .line 363
    move-object/from16 v14, v16

    .line 364
    .line 365
    move/from16 v16, v3

    .line 366
    .line 367
    invoke-static/range {v13 .. v21}, Landroidx/compose/foundation/ClickableKt;->clickable-O2vRcR0$default(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Ls9/a;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    move/from16 v9, v16

    .line 372
    .line 373
    sget-object v1, Landroidx/compose/ui/Alignment;->Companion:Landroidx/compose/ui/Alignment$Companion;

    .line 374
    .line 375
    invoke-virtual {v1}, Landroidx/compose/ui/Alignment$Companion;->getCenter()Landroidx/compose/ui/Alignment;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    const/4 v3, 0x0

    .line 380
    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/BoxKt;->maybeCachedBoxMeasurePolicy(Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    invoke-static {v12, v3}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    .line 385
    .line 386
    .line 387
    move-result v3

    .line 388
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    .line 389
    .line 390
    .line 391
    move-result-object v8

    .line 392
    invoke-static {v12, v0}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    sget-object v10, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    .line 397
    .line 398
    invoke-virtual {v10}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Ls9/a;

    .line 399
    .line 400
    .line 401
    move-result-object v11

    .line 402
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    .line 403
    .line 404
    .line 405
    move-result-object v13

    .line 406
    if-nez v13, :cond_1c

    .line 407
    .line 408
    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 409
    .line 410
    .line 411
    :cond_1c
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 412
    .line 413
    .line 414
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 415
    .line 416
    .line 417
    move-result v13

    .line 418
    if-eqz v13, :cond_1d

    .line 419
    .line 420
    invoke-interface {v12, v11}, Landroidx/compose/runtime/Composer;->createNode(Ls9/a;)V

    .line 421
    .line 422
    .line 423
    goto :goto_12

    .line 424
    :cond_1d
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 425
    .line 426
    .line 427
    :goto_12
    invoke-static {v12}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    .line 428
    .line 429
    .line 430
    move-result-object v11

    .line 431
    invoke-static {v10, v11, v1, v11, v8}, La5/a;->v(Landroidx/compose/ui/node/ComposeUiNode$Companion;Landroidx/compose/runtime/Composer;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;Landroidx/compose/runtime/CompositionLocalMap;)Ls9/e;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    invoke-interface {v11}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 436
    .line 437
    .line 438
    move-result v8

    .line 439
    if-nez v8, :cond_1e

    .line 440
    .line 441
    invoke-interface {v11}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v8

    .line 445
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 446
    .line 447
    .line 448
    move-result-object v13

    .line 449
    invoke-static {v8, v13}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v8

    .line 453
    if-nez v8, :cond_1f

    .line 454
    .line 455
    :cond_1e
    invoke-static {v1, v3, v11, v3}, La5/a;->z(Ls9/e;ILandroidx/compose/runtime/Composer;I)V

    .line 456
    .line 457
    .line 458
    :cond_1f
    invoke-virtual {v10}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Ls9/e;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    invoke-static {v11, v0, v1}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Ls9/e;)V

    .line 463
    .line 464
    .line 465
    sget-object v0, Landroidx/compose/foundation/layout/BoxScopeInstance;->INSTANCE:Landroidx/compose/foundation/layout/BoxScopeInstance;

    .line 466
    .line 467
    invoke-virtual {v5, v9}, Landroidx/compose/material3/IconButtonColors;->contentColor-vNxB06k$material3_release(Z)J

    .line 468
    .line 469
    .line 470
    move-result-wide v0

    .line 471
    invoke-static {}, Landroidx/compose/material3/ContentColorKt;->getLocalContentColor()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 472
    .line 473
    .line 474
    move-result-object v3

    .line 475
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/Color;->box-impl(J)Landroidx/compose/ui/graphics/Color;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    invoke-virtual {v3, v0}, Landroidx/compose/runtime/ProvidableCompositionLocal;->provides(Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    sget v1, Landroidx/compose/runtime/ProvidedValue;->$stable:I

    .line 484
    .line 485
    shr-int/lit8 v2, v2, 0xc

    .line 486
    .line 487
    and-int/lit8 v2, v2, 0x70

    .line 488
    .line 489
    or-int/2addr v1, v2

    .line 490
    invoke-static {v0, v6, v12, v1}, Landroidx/compose/runtime/CompositionLocalKt;->CompositionLocalProvider(Landroidx/compose/runtime/ProvidedValue;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 491
    .line 492
    .line 493
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 494
    .line 495
    .line 496
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 497
    .line 498
    .line 499
    move-result v0

    .line 500
    if-eqz v0, :cond_20

    .line 501
    .line 502
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 503
    .line 504
    .line 505
    :cond_20
    move-object v2, v4

    .line 506
    move-object v4, v5

    .line 507
    move-object v5, v14

    .line 508
    goto/16 :goto_c

    .line 509
    .line 510
    :goto_13
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 511
    .line 512
    .line 513
    move-result-object v9

    .line 514
    if-eqz v9, :cond_21

    .line 515
    .line 516
    new-instance v0, Landroidx/compose/material3/IconButtonKt$IconButton$2;

    .line 517
    .line 518
    move-object/from16 v1, p0

    .line 519
    .line 520
    move/from16 v8, p8

    .line 521
    .line 522
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/IconButtonKt$IconButton$2;-><init>(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;II)V

    .line 523
    .line 524
    .line 525
    invoke-interface {v9, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 526
    .line 527
    .line 528
    :cond_21
    return-void
.end method

.method public static final IconToggleButton(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconToggleButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 23
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ls9/c;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Landroidx/compose/material3/IconToggleButtonColors;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p6

    .line 4
    .line 5
    move/from16 v8, p8

    .line 6
    .line 7
    const v0, 0x2947a793

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p7

    .line 11
    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 13
    .line 14
    .line 15
    move-result-object v13

    .line 16
    and-int/lit8 v2, p9, 0x1

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    or-int/lit8 v2, v8, 0x6

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v13, v1}, Landroidx/compose/runtime/Composer;->changed(Z)Z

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
    and-int/lit8 v4, p9, 0x2

    .line 40
    .line 41
    if-eqz v4, :cond_3

    .line 42
    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 44
    .line 45
    move-object/from16 v6, p1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v4, v8, 0x30

    .line 49
    .line 50
    move-object/from16 v6, p1

    .line 51
    .line 52
    if-nez v4, :cond_5

    .line 53
    .line 54
    invoke-interface {v13, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 59
    .line 60
    const/16 v4, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v4, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v2, v4

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v4, p9, 0x4

    .line 67
    .line 68
    if-eqz v4, :cond_7

    .line 69
    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 71
    .line 72
    :cond_6
    move-object/from16 v5, p2

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v5, v8, 0x180

    .line 76
    .line 77
    if-nez v5, :cond_6

    .line 78
    .line 79
    move-object/from16 v5, p2

    .line 80
    .line 81
    invoke-interface {v13, v5}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    if-eqz v9, :cond_8

    .line 86
    .line 87
    const/16 v9, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v9, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v2, v9

    .line 93
    :goto_5
    and-int/lit8 v9, p9, 0x8

    .line 94
    .line 95
    if-eqz v9, :cond_a

    .line 96
    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 98
    .line 99
    :cond_9
    move/from16 v10, p3

    .line 100
    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v10, v8, 0xc00

    .line 103
    .line 104
    if-nez v10, :cond_9

    .line 105
    .line 106
    move/from16 v10, p3

    .line 107
    .line 108
    invoke-interface {v13, v10}, Landroidx/compose/runtime/Composer;->changed(Z)Z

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
    and-int/lit16 v11, v8, 0x6000

    .line 121
    .line 122
    if-nez v11, :cond_e

    .line 123
    .line 124
    and-int/lit8 v11, p9, 0x10

    .line 125
    .line 126
    if-nez v11, :cond_c

    .line 127
    .line 128
    move-object/from16 v11, p4

    .line 129
    .line 130
    invoke-interface {v13, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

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
    move-object/from16 v11, p4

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
    move-object/from16 v11, p4

    .line 146
    .line 147
    :goto_9
    and-int/lit8 v12, p9, 0x20

    .line 148
    .line 149
    const/high16 v14, 0x30000

    .line 150
    .line 151
    if-eqz v12, :cond_10

    .line 152
    .line 153
    or-int/2addr v2, v14

    .line 154
    :cond_f
    move-object/from16 v14, p5

    .line 155
    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v14, v8

    .line 158
    if-nez v14, :cond_f

    .line 159
    .line 160
    move-object/from16 v14, p5

    .line 161
    .line 162
    invoke-interface {v13, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v15

    .line 166
    if-eqz v15, :cond_11

    .line 167
    .line 168
    const/high16 v15, 0x20000

    .line 169
    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v15, 0x10000

    .line 172
    .line 173
    :goto_a
    or-int/2addr v2, v15

    .line 174
    :goto_b
    and-int/lit8 v15, p9, 0x40

    .line 175
    .line 176
    const/high16 v16, 0x180000

    .line 177
    .line 178
    if-eqz v15, :cond_12

    .line 179
    .line 180
    or-int v2, v2, v16

    .line 181
    .line 182
    goto :goto_d

    .line 183
    :cond_12
    and-int v15, v8, v16

    .line 184
    .line 185
    if-nez v15, :cond_14

    .line 186
    .line 187
    invoke-interface {v13, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v15

    .line 191
    if-eqz v15, :cond_13

    .line 192
    .line 193
    const/high16 v15, 0x100000

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_13
    const/high16 v15, 0x80000

    .line 197
    .line 198
    :goto_c
    or-int/2addr v2, v15

    .line 199
    :cond_14
    :goto_d
    const v15, 0x92493

    .line 200
    .line 201
    .line 202
    and-int/2addr v15, v2

    .line 203
    const v3, 0x92492

    .line 204
    .line 205
    .line 206
    if-ne v15, v3, :cond_16

    .line 207
    .line 208
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    if-nez v3, :cond_15

    .line 213
    .line 214
    goto :goto_f

    .line 215
    :cond_15
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 216
    .line 217
    .line 218
    move-object v3, v5

    .line 219
    move v4, v10

    .line 220
    move-object v6, v14

    .line 221
    :goto_e
    move-object v5, v11

    .line 222
    goto/16 :goto_15

    .line 223
    .line 224
    :cond_16
    :goto_f
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 225
    .line 226
    .line 227
    and-int/lit8 v3, v8, 0x1

    .line 228
    .line 229
    const v16, -0xe001

    .line 230
    .line 231
    .line 232
    const/4 v15, 0x6

    .line 233
    if-eqz v3, :cond_19

    .line 234
    .line 235
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    if-eqz v3, :cond_17

    .line 240
    .line 241
    goto :goto_11

    .line 242
    :cond_17
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 243
    .line 244
    .line 245
    and-int/lit8 v3, p9, 0x10

    .line 246
    .line 247
    if-eqz v3, :cond_18

    .line 248
    .line 249
    and-int v2, v2, v16

    .line 250
    .line 251
    :cond_18
    move-object/from16 v16, v5

    .line 252
    .line 253
    move v4, v10

    .line 254
    move-object v3, v14

    .line 255
    move v5, v2

    .line 256
    :goto_10
    move-object v2, v11

    .line 257
    goto :goto_13

    .line 258
    :cond_19
    :goto_11
    if-eqz v4, :cond_1a

    .line 259
    .line 260
    sget-object v3, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 261
    .line 262
    goto :goto_12

    .line 263
    :cond_1a
    move-object v3, v5

    .line 264
    :goto_12
    if-eqz v9, :cond_1b

    .line 265
    .line 266
    const/4 v4, 0x1

    .line 267
    move v10, v4

    .line 268
    :cond_1b
    and-int/lit8 v4, p9, 0x10

    .line 269
    .line 270
    if-eqz v4, :cond_1c

    .line 271
    .line 272
    sget-object v4, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 273
    .line 274
    invoke-virtual {v4, v13, v15}, Landroidx/compose/material3/IconButtonDefaults;->iconToggleButtonColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconToggleButtonColors;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    and-int v2, v2, v16

    .line 279
    .line 280
    move-object v11, v4

    .line 281
    :cond_1c
    if-eqz v12, :cond_1d

    .line 282
    .line 283
    const/4 v4, 0x0

    .line 284
    move v5, v2

    .line 285
    move-object/from16 v16, v3

    .line 286
    .line 287
    move-object v3, v4

    .line 288
    move v4, v10

    .line 289
    goto :goto_10

    .line 290
    :cond_1d
    move v5, v2

    .line 291
    move-object/from16 v16, v3

    .line 292
    .line 293
    move v4, v10

    .line 294
    move-object v2, v11

    .line 295
    move-object v3, v14

    .line 296
    :goto_13
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 297
    .line 298
    .line 299
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 300
    .line 301
    .line 302
    move-result v9

    .line 303
    if-eqz v9, :cond_1e

    .line 304
    .line 305
    const/4 v9, -0x1

    .line 306
    const-string v10, "androidx.compose.material3.IconToggleButton (IconButton.kt:153)"

    .line 307
    .line 308
    invoke-static {v0, v5, v9, v10}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 309
    .line 310
    .line 311
    :cond_1e
    invoke-static/range {v16 .. v16}, Landroidx/compose/material3/InteractiveComponentSizeKt;->minimumInteractiveComponentSize(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    sget-object v9, Landroidx/compose/material3/tokens/IconButtonTokens;->INSTANCE:Landroidx/compose/material3/tokens/IconButtonTokens;

    .line 316
    .line 317
    invoke-virtual {v9}, Landroidx/compose/material3/tokens/IconButtonTokens;->getStateLayerSize-D9Ej5fM()F

    .line 318
    .line 319
    .line 320
    move-result v10

    .line 321
    invoke-static {v0, v10}, Landroidx/compose/foundation/layout/SizeKt;->size-3ABfNKs(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-virtual {v9}, Landroidx/compose/material3/tokens/IconButtonTokens;->getStateLayerShape()Landroidx/compose/material3/tokens/ShapeKeyTokens;

    .line 326
    .line 327
    .line 328
    move-result-object v10

    .line 329
    invoke-static {v10, v13, v15}, Landroidx/compose/material3/ShapesKt;->getValue(Landroidx/compose/material3/tokens/ShapeKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 330
    .line 331
    .line 332
    move-result-object v10

    .line 333
    invoke-static {v0, v10}, Landroidx/compose/ui/draw/ClipKt;->clip(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;

    .line 334
    .line 335
    .line 336
    move-result-object v17

    .line 337
    shr-int/lit8 v0, v5, 0x9

    .line 338
    .line 339
    and-int/lit8 v0, v0, 0xe

    .line 340
    .line 341
    shl-int/lit8 v10, v5, 0x3

    .line 342
    .line 343
    and-int/lit8 v10, v10, 0x70

    .line 344
    .line 345
    or-int/2addr v0, v10

    .line 346
    shr-int/lit8 v10, v5, 0x6

    .line 347
    .line 348
    and-int/lit16 v10, v10, 0x380

    .line 349
    .line 350
    or-int/2addr v0, v10

    .line 351
    invoke-virtual {v2, v4, v1, v13, v0}, Landroidx/compose/material3/IconToggleButtonColors;->containerColor$material3_release(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 352
    .line 353
    .line 354
    move-result-object v10

    .line 355
    invoke-interface {v10}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v10

    .line 359
    check-cast v10, Landroidx/compose/ui/graphics/Color;

    .line 360
    .line 361
    invoke-virtual {v10}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 362
    .line 363
    .line 364
    move-result-wide v18

    .line 365
    const/16 v21, 0x2

    .line 366
    .line 367
    const/16 v22, 0x0

    .line 368
    .line 369
    const/16 v20, 0x0

    .line 370
    .line 371
    invoke-static/range {v17 .. v22}, Landroidx/compose/foundation/BackgroundKt;->background-bw27NRU$default(Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 372
    .line 373
    .line 374
    move-result-object v17

    .line 375
    sget-object v10, Landroidx/compose/ui/semantics/Role;->Companion:Landroidx/compose/ui/semantics/Role$Companion;

    .line 376
    .line 377
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/Role$Companion;->getCheckbox-o7Vup1c()I

    .line 378
    .line 379
    .line 380
    move-result v18

    .line 381
    invoke-virtual {v9}, Landroidx/compose/material3/tokens/IconButtonTokens;->getStateLayerSize-D9Ej5fM()F

    .line 382
    .line 383
    .line 384
    move-result v9

    .line 385
    const/4 v10, 0x2

    .line 386
    int-to-float v10, v10

    .line 387
    div-float/2addr v9, v10

    .line 388
    invoke-static {v9}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 389
    .line 390
    .line 391
    move-result v10

    .line 392
    const/16 v14, 0x36

    .line 393
    .line 394
    const/4 v15, 0x4

    .line 395
    const/4 v9, 0x0

    .line 396
    const-wide/16 v11, 0x0

    .line 397
    .line 398
    invoke-static/range {v9 .. v15}, Landroidx/compose/material3/RippleKt;->rippleOrFallbackImplementation-9IZ8Weo(ZFJLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/Indication;

    .line 399
    .line 400
    .line 401
    move-result-object v9

    .line 402
    invoke-static/range {v18 .. v18}, Landroidx/compose/ui/semantics/Role;->box-impl(I)Landroidx/compose/ui/semantics/Role;

    .line 403
    .line 404
    .line 405
    move-result-object v10

    .line 406
    move-object v11, v2

    .line 407
    move-object v2, v3

    .line 408
    move-object v3, v9

    .line 409
    move v9, v5

    .line 410
    move-object v5, v10

    .line 411
    move v10, v0

    .line 412
    move-object/from16 v0, v17

    .line 413
    .line 414
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/ToggleableKt;->toggleable-O2vRcR0(Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;ZLandroidx/compose/ui/semantics/Role;Ls9/c;)Landroidx/compose/ui/Modifier;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    sget-object v3, Landroidx/compose/ui/Alignment;->Companion:Landroidx/compose/ui/Alignment$Companion;

    .line 419
    .line 420
    invoke-virtual {v3}, Landroidx/compose/ui/Alignment$Companion;->getCenter()Landroidx/compose/ui/Alignment;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    const/4 v5, 0x0

    .line 425
    invoke-static {v3, v5}, Landroidx/compose/foundation/layout/BoxKt;->maybeCachedBoxMeasurePolicy(Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;

    .line 426
    .line 427
    .line 428
    move-result-object v3

    .line 429
    invoke-static {v13, v5}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    .line 430
    .line 431
    .line 432
    move-result v5

    .line 433
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    .line 434
    .line 435
    .line 436
    move-result-object v6

    .line 437
    invoke-static {v13, v0}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    sget-object v12, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    .line 442
    .line 443
    invoke-virtual {v12}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Ls9/a;

    .line 444
    .line 445
    .line 446
    move-result-object v14

    .line 447
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    .line 448
    .line 449
    .line 450
    move-result-object v15

    .line 451
    if-nez v15, :cond_1f

    .line 452
    .line 453
    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 454
    .line 455
    .line 456
    :cond_1f
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 457
    .line 458
    .line 459
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 460
    .line 461
    .line 462
    move-result v15

    .line 463
    if-eqz v15, :cond_20

    .line 464
    .line 465
    invoke-interface {v13, v14}, Landroidx/compose/runtime/Composer;->createNode(Ls9/a;)V

    .line 466
    .line 467
    .line 468
    goto :goto_14

    .line 469
    :cond_20
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 470
    .line 471
    .line 472
    :goto_14
    invoke-static {v13}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    .line 473
    .line 474
    .line 475
    move-result-object v14

    .line 476
    invoke-static {v12, v14, v3, v14, v6}, La5/a;->v(Landroidx/compose/ui/node/ComposeUiNode$Companion;Landroidx/compose/runtime/Composer;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;Landroidx/compose/runtime/CompositionLocalMap;)Ls9/e;

    .line 477
    .line 478
    .line 479
    move-result-object v3

    .line 480
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 481
    .line 482
    .line 483
    move-result v6

    .line 484
    if-nez v6, :cond_21

    .line 485
    .line 486
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v6

    .line 490
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 491
    .line 492
    .line 493
    move-result-object v15

    .line 494
    invoke-static {v6, v15}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    move-result v6

    .line 498
    if-nez v6, :cond_22

    .line 499
    .line 500
    :cond_21
    invoke-static {v3, v5, v14, v5}, La5/a;->z(Ls9/e;ILandroidx/compose/runtime/Composer;I)V

    .line 501
    .line 502
    .line 503
    :cond_22
    invoke-virtual {v12}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Ls9/e;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    invoke-static {v14, v0, v3}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Ls9/e;)V

    .line 508
    .line 509
    .line 510
    sget-object v0, Landroidx/compose/foundation/layout/BoxScopeInstance;->INSTANCE:Landroidx/compose/foundation/layout/BoxScopeInstance;

    .line 511
    .line 512
    invoke-virtual {v11, v4, v1, v13, v10}, Landroidx/compose/material3/IconToggleButtonColors;->contentColor$material3_release(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    invoke-interface {v0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    check-cast v0, Landroidx/compose/ui/graphics/Color;

    .line 521
    .line 522
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 523
    .line 524
    .line 525
    move-result-wide v5

    .line 526
    invoke-static {}, Landroidx/compose/material3/ContentColorKt;->getLocalContentColor()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    invoke-static {v5, v6}, Landroidx/compose/ui/graphics/Color;->box-impl(J)Landroidx/compose/ui/graphics/Color;

    .line 531
    .line 532
    .line 533
    move-result-object v3

    .line 534
    invoke-virtual {v0, v3}, Landroidx/compose/runtime/ProvidableCompositionLocal;->provides(Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    sget v3, Landroidx/compose/runtime/ProvidedValue;->$stable:I

    .line 539
    .line 540
    shr-int/lit8 v5, v9, 0xf

    .line 541
    .line 542
    and-int/lit8 v5, v5, 0x70

    .line 543
    .line 544
    or-int/2addr v3, v5

    .line 545
    invoke-static {v0, v7, v13, v3}, Landroidx/compose/runtime/CompositionLocalKt;->CompositionLocalProvider(Landroidx/compose/runtime/ProvidedValue;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 546
    .line 547
    .line 548
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 549
    .line 550
    .line 551
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 552
    .line 553
    .line 554
    move-result v0

    .line 555
    if-eqz v0, :cond_23

    .line 556
    .line 557
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 558
    .line 559
    .line 560
    :cond_23
    move-object v6, v2

    .line 561
    move-object/from16 v3, v16

    .line 562
    .line 563
    goto/16 :goto_e

    .line 564
    .line 565
    :goto_15
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 566
    .line 567
    .line 568
    move-result-object v10

    .line 569
    if-eqz v10, :cond_24

    .line 570
    .line 571
    new-instance v0, Landroidx/compose/material3/IconButtonKt$IconToggleButton$2;

    .line 572
    .line 573
    move-object/from16 v2, p1

    .line 574
    .line 575
    move/from16 v9, p9

    .line 576
    .line 577
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/IconButtonKt$IconToggleButton$2;-><init>(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconToggleButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;II)V

    .line 578
    .line 579
    .line 580
    invoke-interface {v10, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 581
    .line 582
    .line 583
    :cond_24
    return-void
.end method

.method public static final OutlinedIconButton(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 28
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Landroidx/compose/ui/graphics/Shape;",
            "Landroidx/compose/material3/IconButtonColors;",
            "Landroidx/compose/foundation/BorderStroke;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v8, p7

    .line 2
    .line 3
    move/from16 v9, p9

    .line 4
    .line 5
    move/from16 v10, p10

    .line 6
    .line 7
    const v0, -0x681b0c11

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p8

    .line 11
    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    and-int/lit8 v2, v10, 0x1

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    or-int/lit8 v2, v9, 0x6

    .line 21
    .line 22
    move-object/from16 v11, p0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v2, v9, 0x6

    .line 26
    .line 27
    move-object/from16 v11, p0

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v9

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v2, v9

    .line 43
    :goto_1
    and-int/lit8 v3, v10, 0x2

    .line 44
    .line 45
    if-eqz v3, :cond_4

    .line 46
    .line 47
    or-int/lit8 v2, v2, 0x30

    .line 48
    .line 49
    :cond_3
    move-object/from16 v4, p1

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    and-int/lit8 v4, v9, 0x30

    .line 53
    .line 54
    if-nez v4, :cond_3

    .line 55
    .line 56
    move-object/from16 v4, p1

    .line 57
    .line 58
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_5

    .line 63
    .line 64
    const/16 v5, 0x20

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_5
    const/16 v5, 0x10

    .line 68
    .line 69
    :goto_2
    or-int/2addr v2, v5

    .line 70
    :goto_3
    and-int/lit8 v5, v10, 0x4

    .line 71
    .line 72
    if-eqz v5, :cond_7

    .line 73
    .line 74
    or-int/lit16 v2, v2, 0x180

    .line 75
    .line 76
    :cond_6
    move/from16 v6, p2

    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_7
    and-int/lit16 v6, v9, 0x180

    .line 80
    .line 81
    if-nez v6, :cond_6

    .line 82
    .line 83
    move/from16 v6, p2

    .line 84
    .line 85
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    if-eqz v7, :cond_8

    .line 90
    .line 91
    const/16 v7, 0x100

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_8
    const/16 v7, 0x80

    .line 95
    .line 96
    :goto_4
    or-int/2addr v2, v7

    .line 97
    :goto_5
    and-int/lit16 v7, v9, 0xc00

    .line 98
    .line 99
    if-nez v7, :cond_b

    .line 100
    .line 101
    and-int/lit8 v7, v10, 0x8

    .line 102
    .line 103
    if-nez v7, :cond_9

    .line 104
    .line 105
    move-object/from16 v7, p3

    .line 106
    .line 107
    invoke-interface {v1, v7}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v12

    .line 111
    if-eqz v12, :cond_a

    .line 112
    .line 113
    const/16 v12, 0x800

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_9
    move-object/from16 v7, p3

    .line 117
    .line 118
    :cond_a
    const/16 v12, 0x400

    .line 119
    .line 120
    :goto_6
    or-int/2addr v2, v12

    .line 121
    goto :goto_7

    .line 122
    :cond_b
    move-object/from16 v7, p3

    .line 123
    .line 124
    :goto_7
    and-int/lit16 v12, v9, 0x6000

    .line 125
    .line 126
    if-nez v12, :cond_e

    .line 127
    .line 128
    and-int/lit8 v12, v10, 0x10

    .line 129
    .line 130
    if-nez v12, :cond_c

    .line 131
    .line 132
    move-object/from16 v12, p4

    .line 133
    .line 134
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v13

    .line 138
    if-eqz v13, :cond_d

    .line 139
    .line 140
    const/16 v13, 0x4000

    .line 141
    .line 142
    goto :goto_8

    .line 143
    :cond_c
    move-object/from16 v12, p4

    .line 144
    .line 145
    :cond_d
    const/16 v13, 0x2000

    .line 146
    .line 147
    :goto_8
    or-int/2addr v2, v13

    .line 148
    goto :goto_9

    .line 149
    :cond_e
    move-object/from16 v12, p4

    .line 150
    .line 151
    :goto_9
    const/high16 v13, 0x30000

    .line 152
    .line 153
    and-int/2addr v13, v9

    .line 154
    if-nez v13, :cond_11

    .line 155
    .line 156
    and-int/lit8 v13, v10, 0x20

    .line 157
    .line 158
    if-nez v13, :cond_f

    .line 159
    .line 160
    move-object/from16 v13, p5

    .line 161
    .line 162
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v14

    .line 166
    if-eqz v14, :cond_10

    .line 167
    .line 168
    const/high16 v14, 0x20000

    .line 169
    .line 170
    goto :goto_a

    .line 171
    :cond_f
    move-object/from16 v13, p5

    .line 172
    .line 173
    :cond_10
    const/high16 v14, 0x10000

    .line 174
    .line 175
    :goto_a
    or-int/2addr v2, v14

    .line 176
    goto :goto_b

    .line 177
    :cond_11
    move-object/from16 v13, p5

    .line 178
    .line 179
    :goto_b
    and-int/lit8 v14, v10, 0x40

    .line 180
    .line 181
    const/high16 v15, 0x180000

    .line 182
    .line 183
    if-eqz v14, :cond_13

    .line 184
    .line 185
    or-int/2addr v2, v15

    .line 186
    :cond_12
    move-object/from16 v15, p6

    .line 187
    .line 188
    goto :goto_d

    .line 189
    :cond_13
    and-int/2addr v15, v9

    .line 190
    if-nez v15, :cond_12

    .line 191
    .line 192
    move-object/from16 v15, p6

    .line 193
    .line 194
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v16

    .line 198
    if-eqz v16, :cond_14

    .line 199
    .line 200
    const/high16 v16, 0x100000

    .line 201
    .line 202
    goto :goto_c

    .line 203
    :cond_14
    const/high16 v16, 0x80000

    .line 204
    .line 205
    :goto_c
    or-int v2, v2, v16

    .line 206
    .line 207
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 208
    .line 209
    const/high16 v17, 0xc00000

    .line 210
    .line 211
    if-eqz v0, :cond_15

    .line 212
    .line 213
    or-int v2, v2, v17

    .line 214
    .line 215
    goto :goto_f

    .line 216
    :cond_15
    and-int v0, v9, v17

    .line 217
    .line 218
    if-nez v0, :cond_17

    .line 219
    .line 220
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    if-eqz v0, :cond_16

    .line 225
    .line 226
    const/high16 v0, 0x800000

    .line 227
    .line 228
    goto :goto_e

    .line 229
    :cond_16
    const/high16 v0, 0x400000

    .line 230
    .line 231
    :goto_e
    or-int/2addr v2, v0

    .line 232
    :cond_17
    :goto_f
    const v0, 0x492493

    .line 233
    .line 234
    .line 235
    and-int/2addr v0, v2

    .line 236
    move/from16 p8, v3

    .line 237
    .line 238
    const v3, 0x492492

    .line 239
    .line 240
    .line 241
    if-ne v0, v3, :cond_19

    .line 242
    .line 243
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    if-nez v0, :cond_18

    .line 248
    .line 249
    goto :goto_10

    .line 250
    :cond_18
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 251
    .line 252
    .line 253
    move-object/from16 v24, v1

    .line 254
    .line 255
    move-object v2, v4

    .line 256
    move v3, v6

    .line 257
    move-object v4, v7

    .line 258
    move-object v5, v12

    .line 259
    move-object v6, v13

    .line 260
    move-object v7, v15

    .line 261
    goto/16 :goto_15

    .line 262
    .line 263
    :cond_19
    :goto_10
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 264
    .line 265
    .line 266
    and-int/lit8 v0, v9, 0x1

    .line 267
    .line 268
    const v17, -0x70001

    .line 269
    .line 270
    .line 271
    const v18, -0xe001

    .line 272
    .line 273
    .line 274
    const/4 v3, 0x1

    .line 275
    if-eqz v0, :cond_1e

    .line 276
    .line 277
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_1a

    .line 282
    .line 283
    goto :goto_11

    .line 284
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 285
    .line 286
    .line 287
    and-int/lit8 v0, v10, 0x8

    .line 288
    .line 289
    if-eqz v0, :cond_1b

    .line 290
    .line 291
    and-int/lit16 v2, v2, -0x1c01

    .line 292
    .line 293
    :cond_1b
    and-int/lit8 v0, v10, 0x10

    .line 294
    .line 295
    if-eqz v0, :cond_1c

    .line 296
    .line 297
    and-int v2, v2, v18

    .line 298
    .line 299
    :cond_1c
    and-int/lit8 v0, v10, 0x20

    .line 300
    .line 301
    if-eqz v0, :cond_1d

    .line 302
    .line 303
    and-int v2, v2, v17

    .line 304
    .line 305
    :cond_1d
    move-object v0, v4

    .line 306
    move-object v14, v7

    .line 307
    move-object/from16 v21, v13

    .line 308
    .line 309
    move-object/from16 v22, v15

    .line 310
    .line 311
    move v4, v2

    .line 312
    move v13, v6

    .line 313
    move-object v2, v12

    .line 314
    goto :goto_14

    .line 315
    :cond_1e
    :goto_11
    if-eqz p8, :cond_1f

    .line 316
    .line 317
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 318
    .line 319
    goto :goto_12

    .line 320
    :cond_1f
    move-object v0, v4

    .line 321
    :goto_12
    if-eqz v5, :cond_20

    .line 322
    .line 323
    move v6, v3

    .line 324
    :cond_20
    and-int/lit8 v4, v10, 0x8

    .line 325
    .line 326
    const/4 v5, 0x6

    .line 327
    if-eqz v4, :cond_21

    .line 328
    .line 329
    sget-object v4, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 330
    .line 331
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/IconButtonDefaults;->getOutlinedShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    and-int/lit16 v2, v2, -0x1c01

    .line 336
    .line 337
    move-object v7, v4

    .line 338
    :cond_21
    and-int/lit8 v4, v10, 0x10

    .line 339
    .line 340
    if-eqz v4, :cond_22

    .line 341
    .line 342
    sget-object v4, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 343
    .line 344
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/IconButtonDefaults;->outlinedIconButtonColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    and-int v2, v2, v18

    .line 349
    .line 350
    move-object v12, v4

    .line 351
    :cond_22
    and-int/lit8 v4, v10, 0x20

    .line 352
    .line 353
    if-eqz v4, :cond_23

    .line 354
    .line 355
    sget-object v4, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 356
    .line 357
    shr-int/lit8 v5, v2, 0x6

    .line 358
    .line 359
    and-int/lit8 v5, v5, 0xe

    .line 360
    .line 361
    or-int/lit8 v5, v5, 0x30

    .line 362
    .line 363
    invoke-virtual {v4, v6, v1, v5}, Landroidx/compose/material3/IconButtonDefaults;->outlinedIconButtonBorder(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    and-int v2, v2, v17

    .line 368
    .line 369
    move-object v13, v4

    .line 370
    :cond_23
    move v4, v2

    .line 371
    if-eqz v14, :cond_24

    .line 372
    .line 373
    move-object v14, v7

    .line 374
    move-object v2, v12

    .line 375
    move-object/from16 v21, v13

    .line 376
    .line 377
    const/16 v22, 0x0

    .line 378
    .line 379
    :goto_13
    move v13, v6

    .line 380
    goto :goto_14

    .line 381
    :cond_24
    move-object v14, v7

    .line 382
    move-object v2, v12

    .line 383
    move-object/from16 v21, v13

    .line 384
    .line 385
    move-object/from16 v22, v15

    .line 386
    .line 387
    goto :goto_13

    .line 388
    :goto_14
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 389
    .line 390
    .line 391
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 392
    .line 393
    .line 394
    move-result v5

    .line 395
    if-eqz v5, :cond_25

    .line 396
    .line 397
    const/4 v5, -0x1

    .line 398
    const-string v6, "androidx.compose.material3.OutlinedIconButton (IconButton.kt:497)"

    .line 399
    .line 400
    const v7, -0x681b0c11

    .line 401
    .line 402
    .line 403
    invoke-static {v7, v4, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 404
    .line 405
    .line 406
    :cond_25
    const/4 v5, 0x0

    .line 407
    sget-object v6, Landroidx/compose/material3/IconButtonKt$OutlinedIconButton$1;->INSTANCE:Landroidx/compose/material3/IconButtonKt$OutlinedIconButton$1;

    .line 408
    .line 409
    const/4 v7, 0x0

    .line 410
    invoke-static {v0, v5, v6, v3, v7}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->semantics$default(Landroidx/compose/ui/Modifier;ZLs9/c;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 411
    .line 412
    .line 413
    move-result-object v12

    .line 414
    invoke-virtual {v2, v13}, Landroidx/compose/material3/IconButtonColors;->containerColor-vNxB06k$material3_release(Z)J

    .line 415
    .line 416
    .line 417
    move-result-wide v15

    .line 418
    invoke-virtual {v2, v13}, Landroidx/compose/material3/IconButtonColors;->contentColor-vNxB06k$material3_release(Z)J

    .line 419
    .line 420
    .line 421
    move-result-wide v17

    .line 422
    new-instance v5, Landroidx/compose/material3/IconButtonKt$OutlinedIconButton$2;

    .line 423
    .line 424
    invoke-direct {v5, v8}, Landroidx/compose/material3/IconButtonKt$OutlinedIconButton$2;-><init>(Ls9/e;)V

    .line 425
    .line 426
    .line 427
    const/16 v6, 0x36

    .line 428
    .line 429
    const v7, 0x22b5b07a    # 4.9247E-18f

    .line 430
    .line 431
    .line 432
    invoke-static {v7, v3, v5, v1, v6}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 433
    .line 434
    .line 435
    move-result-object v23

    .line 436
    and-int/lit16 v3, v4, 0x1f8e

    .line 437
    .line 438
    shl-int/lit8 v4, v4, 0x9

    .line 439
    .line 440
    const/high16 v5, 0xe000000

    .line 441
    .line 442
    and-int/2addr v5, v4

    .line 443
    or-int/2addr v3, v5

    .line 444
    const/high16 v5, 0x70000000

    .line 445
    .line 446
    and-int/2addr v4, v5

    .line 447
    or-int v25, v3, v4

    .line 448
    .line 449
    const/16 v26, 0x6

    .line 450
    .line 451
    const/16 v27, 0xc0

    .line 452
    .line 453
    const/16 v19, 0x0

    .line 454
    .line 455
    const/16 v20, 0x0

    .line 456
    .line 457
    move-object/from16 v24, v1

    .line 458
    .line 459
    invoke-static/range {v11 .. v27}, Landroidx/compose/material3/SurfaceKt;->Surface-o_FOJdg(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;III)V

    .line 460
    .line 461
    .line 462
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 463
    .line 464
    .line 465
    move-result v1

    .line 466
    if-eqz v1, :cond_26

    .line 467
    .line 468
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 469
    .line 470
    .line 471
    :cond_26
    move-object v5, v2

    .line 472
    move v3, v13

    .line 473
    move-object v4, v14

    .line 474
    move-object/from16 v6, v21

    .line 475
    .line 476
    move-object/from16 v7, v22

    .line 477
    .line 478
    move-object v2, v0

    .line 479
    :goto_15
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 480
    .line 481
    .line 482
    move-result-object v11

    .line 483
    if-eqz v11, :cond_27

    .line 484
    .line 485
    new-instance v0, Landroidx/compose/material3/IconButtonKt$OutlinedIconButton$3;

    .line 486
    .line 487
    move-object/from16 v1, p0

    .line 488
    .line 489
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/IconButtonKt$OutlinedIconButton$3;-><init>(Ls9/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;II)V

    .line 490
    .line 491
    .line 492
    invoke-interface {v11, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 493
    .line 494
    .line 495
    :cond_27
    return-void
.end method

.method public static final OutlinedIconToggleButton(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconToggleButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 22
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ls9/c;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Landroidx/compose/ui/graphics/Shape;",
            "Landroidx/compose/material3/IconToggleButtonColors;",
            "Landroidx/compose/foundation/BorderStroke;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p8

    .line 4
    .line 5
    move/from16 v2, p10

    .line 6
    .line 7
    move/from16 v3, p11

    .line 8
    .line 9
    const v4, 0x57a2e08a

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p9

    .line 13
    .line 14
    invoke-interface {v5, v4}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 15
    .line 16
    .line 17
    move-result-object v14

    .line 18
    and-int/lit8 v5, v3, 0x1

    .line 19
    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    or-int/lit8 v5, v2, 0x6

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v5, v2, 0x6

    .line 26
    .line 27
    if-nez v5, :cond_2

    .line 28
    .line 29
    invoke-interface {v14, v0}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v5, 0x2

    .line 38
    :goto_0
    or-int/2addr v5, v2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v5, v2

    .line 41
    :goto_1
    and-int/lit8 v6, v3, 0x2

    .line 42
    .line 43
    if-eqz v6, :cond_4

    .line 44
    .line 45
    or-int/lit8 v5, v5, 0x30

    .line 46
    .line 47
    :cond_3
    move-object/from16 v6, p1

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    and-int/lit8 v6, v2, 0x30

    .line 51
    .line 52
    if-nez v6, :cond_3

    .line 53
    .line 54
    move-object/from16 v6, p1

    .line 55
    .line 56
    invoke-interface {v14, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_5

    .line 61
    .line 62
    const/16 v7, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const/16 v7, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v5, v7

    .line 68
    :goto_3
    and-int/lit8 v7, v3, 0x4

    .line 69
    .line 70
    if-eqz v7, :cond_7

    .line 71
    .line 72
    or-int/lit16 v5, v5, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v8, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v8, v2, 0x180

    .line 78
    .line 79
    if-nez v8, :cond_6

    .line 80
    .line 81
    move-object/from16 v8, p2

    .line 82
    .line 83
    invoke-interface {v14, v8}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_8

    .line 88
    .line 89
    const/16 v9, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v9, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v5, v9

    .line 95
    :goto_5
    and-int/lit8 v9, v3, 0x8

    .line 96
    .line 97
    if-eqz v9, :cond_a

    .line 98
    .line 99
    or-int/lit16 v5, v5, 0xc00

    .line 100
    .line 101
    :cond_9
    move/from16 v10, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v10, v2, 0xc00

    .line 105
    .line 106
    if-nez v10, :cond_9

    .line 107
    .line 108
    move/from16 v10, p3

    .line 109
    .line 110
    invoke-interface {v14, v10}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 111
    .line 112
    .line 113
    move-result v11

    .line 114
    if-eqz v11, :cond_b

    .line 115
    .line 116
    const/16 v11, 0x800

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v11, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v5, v11

    .line 122
    :goto_7
    and-int/lit16 v11, v2, 0x6000

    .line 123
    .line 124
    if-nez v11, :cond_e

    .line 125
    .line 126
    and-int/lit8 v11, v3, 0x10

    .line 127
    .line 128
    if-nez v11, :cond_c

    .line 129
    .line 130
    move-object/from16 v11, p4

    .line 131
    .line 132
    invoke-interface {v14, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    if-eqz v12, :cond_d

    .line 137
    .line 138
    const/16 v12, 0x4000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v11, p4

    .line 142
    .line 143
    :cond_d
    const/16 v12, 0x2000

    .line 144
    .line 145
    :goto_8
    or-int/2addr v5, v12

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v11, p4

    .line 148
    .line 149
    :goto_9
    const/high16 v12, 0x30000

    .line 150
    .line 151
    and-int/2addr v12, v2

    .line 152
    if-nez v12, :cond_11

    .line 153
    .line 154
    and-int/lit8 v12, v3, 0x20

    .line 155
    .line 156
    if-nez v12, :cond_f

    .line 157
    .line 158
    move-object/from16 v12, p5

    .line 159
    .line 160
    invoke-interface {v14, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v13

    .line 164
    if-eqz v13, :cond_10

    .line 165
    .line 166
    const/high16 v13, 0x20000

    .line 167
    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move-object/from16 v12, p5

    .line 170
    .line 171
    :cond_10
    const/high16 v13, 0x10000

    .line 172
    .line 173
    :goto_a
    or-int/2addr v5, v13

    .line 174
    goto :goto_b

    .line 175
    :cond_11
    move-object/from16 v12, p5

    .line 176
    .line 177
    :goto_b
    const/high16 v13, 0x180000

    .line 178
    .line 179
    and-int/2addr v13, v2

    .line 180
    if-nez v13, :cond_14

    .line 181
    .line 182
    and-int/lit8 v13, v3, 0x40

    .line 183
    .line 184
    if-nez v13, :cond_12

    .line 185
    .line 186
    move-object/from16 v13, p6

    .line 187
    .line 188
    invoke-interface {v14, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v15

    .line 192
    if-eqz v15, :cond_13

    .line 193
    .line 194
    const/high16 v15, 0x100000

    .line 195
    .line 196
    goto :goto_c

    .line 197
    :cond_12
    move-object/from16 v13, p6

    .line 198
    .line 199
    :cond_13
    const/high16 v15, 0x80000

    .line 200
    .line 201
    :goto_c
    or-int/2addr v5, v15

    .line 202
    goto :goto_d

    .line 203
    :cond_14
    move-object/from16 v13, p6

    .line 204
    .line 205
    :goto_d
    and-int/lit16 v15, v3, 0x80

    .line 206
    .line 207
    const/high16 v16, 0xc00000

    .line 208
    .line 209
    if-eqz v15, :cond_15

    .line 210
    .line 211
    or-int v5, v5, v16

    .line 212
    .line 213
    move-object/from16 v4, p7

    .line 214
    .line 215
    goto :goto_f

    .line 216
    :cond_15
    and-int v16, v2, v16

    .line 217
    .line 218
    move-object/from16 v4, p7

    .line 219
    .line 220
    if-nez v16, :cond_17

    .line 221
    .line 222
    invoke-interface {v14, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v17

    .line 226
    if-eqz v17, :cond_16

    .line 227
    .line 228
    const/high16 v17, 0x800000

    .line 229
    .line 230
    goto :goto_e

    .line 231
    :cond_16
    const/high16 v17, 0x400000

    .line 232
    .line 233
    :goto_e
    or-int v5, v5, v17

    .line 234
    .line 235
    :cond_17
    :goto_f
    and-int/lit16 v2, v3, 0x100

    .line 236
    .line 237
    const/high16 v17, 0x6000000

    .line 238
    .line 239
    if-eqz v2, :cond_18

    .line 240
    .line 241
    or-int v5, v5, v17

    .line 242
    .line 243
    goto :goto_11

    .line 244
    :cond_18
    and-int v2, p10, v17

    .line 245
    .line 246
    if-nez v2, :cond_1a

    .line 247
    .line 248
    invoke-interface {v14, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    if-eqz v2, :cond_19

    .line 253
    .line 254
    const/high16 v2, 0x4000000

    .line 255
    .line 256
    goto :goto_10

    .line 257
    :cond_19
    const/high16 v2, 0x2000000

    .line 258
    .line 259
    :goto_10
    or-int/2addr v5, v2

    .line 260
    :cond_1a
    :goto_11
    const v2, 0x2492493

    .line 261
    .line 262
    .line 263
    and-int/2addr v2, v5

    .line 264
    const v3, 0x2492492

    .line 265
    .line 266
    .line 267
    if-ne v2, v3, :cond_1c

    .line 268
    .line 269
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    if-nez v2, :cond_1b

    .line 274
    .line 275
    goto :goto_12

    .line 276
    :cond_1b
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 277
    .line 278
    .line 279
    move-object v3, v8

    .line 280
    move-object v5, v11

    .line 281
    move-object v6, v12

    .line 282
    move-object v7, v13

    .line 283
    move-object v8, v4

    .line 284
    move v4, v10

    .line 285
    goto/16 :goto_15

    .line 286
    .line 287
    :cond_1c
    :goto_12
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 288
    .line 289
    .line 290
    and-int/lit8 v2, p10, 0x1

    .line 291
    .line 292
    const v17, -0x70001

    .line 293
    .line 294
    .line 295
    const v18, -0xe001

    .line 296
    .line 297
    .line 298
    const p9, -0x380001

    .line 299
    .line 300
    .line 301
    const/4 v3, 0x1

    .line 302
    if-eqz v2, :cond_21

    .line 303
    .line 304
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    if-eqz v2, :cond_1d

    .line 309
    .line 310
    goto :goto_13

    .line 311
    :cond_1d
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 312
    .line 313
    .line 314
    and-int/lit8 v2, p11, 0x10

    .line 315
    .line 316
    if-eqz v2, :cond_1e

    .line 317
    .line 318
    and-int v5, v5, v18

    .line 319
    .line 320
    :cond_1e
    and-int/lit8 v2, p11, 0x20

    .line 321
    .line 322
    if-eqz v2, :cond_1f

    .line 323
    .line 324
    and-int v5, v5, v17

    .line 325
    .line 326
    :cond_1f
    and-int/lit8 v2, p11, 0x40

    .line 327
    .line 328
    if-eqz v2, :cond_20

    .line 329
    .line 330
    and-int v5, v5, p9

    .line 331
    .line 332
    :cond_20
    move v7, v5

    .line 333
    move-object v2, v8

    .line 334
    move-object v5, v12

    .line 335
    move-object v12, v4

    .line 336
    move-object v4, v11

    .line 337
    move-object v11, v13

    .line 338
    goto :goto_14

    .line 339
    :cond_21
    :goto_13
    if-eqz v7, :cond_22

    .line 340
    .line 341
    sget-object v2, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 342
    .line 343
    move-object v8, v2

    .line 344
    :cond_22
    if-eqz v9, :cond_23

    .line 345
    .line 346
    move v10, v3

    .line 347
    :cond_23
    and-int/lit8 v2, p11, 0x10

    .line 348
    .line 349
    const/4 v7, 0x6

    .line 350
    if-eqz v2, :cond_24

    .line 351
    .line 352
    sget-object v2, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 353
    .line 354
    invoke-virtual {v2, v14, v7}, Landroidx/compose/material3/IconButtonDefaults;->getOutlinedShape(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    and-int v5, v5, v18

    .line 359
    .line 360
    move-object v11, v2

    .line 361
    :cond_24
    and-int/lit8 v2, p11, 0x20

    .line 362
    .line 363
    if-eqz v2, :cond_25

    .line 364
    .line 365
    sget-object v2, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 366
    .line 367
    invoke-virtual {v2, v14, v7}, Landroidx/compose/material3/IconButtonDefaults;->outlinedIconToggleButtonColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconToggleButtonColors;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    and-int v5, v5, v17

    .line 372
    .line 373
    move-object v12, v2

    .line 374
    :cond_25
    and-int/lit8 v2, p11, 0x40

    .line 375
    .line 376
    if-eqz v2, :cond_26

    .line 377
    .line 378
    sget-object v2, Landroidx/compose/material3/IconButtonDefaults;->INSTANCE:Landroidx/compose/material3/IconButtonDefaults;

    .line 379
    .line 380
    shr-int/lit8 v7, v5, 0x9

    .line 381
    .line 382
    and-int/lit8 v7, v7, 0xe

    .line 383
    .line 384
    or-int/lit16 v7, v7, 0x180

    .line 385
    .line 386
    shl-int/lit8 v9, v5, 0x3

    .line 387
    .line 388
    and-int/lit8 v9, v9, 0x70

    .line 389
    .line 390
    or-int/2addr v7, v9

    .line 391
    invoke-virtual {v2, v10, v0, v14, v7}, Landroidx/compose/material3/IconButtonDefaults;->outlinedIconToggleButtonBorder(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    and-int v5, v5, p9

    .line 396
    .line 397
    move-object v13, v2

    .line 398
    :cond_26
    if-eqz v15, :cond_20

    .line 399
    .line 400
    const/4 v2, 0x0

    .line 401
    move v7, v5

    .line 402
    move-object v4, v11

    .line 403
    move-object v5, v12

    .line 404
    move-object v11, v13

    .line 405
    move-object v12, v2

    .line 406
    move-object v2, v8

    .line 407
    :goto_14
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 408
    .line 409
    .line 410
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 411
    .line 412
    .line 413
    move-result v8

    .line 414
    if-eqz v8, :cond_27

    .line 415
    .line 416
    const/4 v8, -0x1

    .line 417
    const-string v9, "androidx.compose.material3.OutlinedIconToggleButton (IconButton.kt:561)"

    .line 418
    .line 419
    const v13, 0x57a2e08a

    .line 420
    .line 421
    .line 422
    invoke-static {v13, v7, v8, v9}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 423
    .line 424
    .line 425
    :cond_27
    sget-object v8, Landroidx/compose/material3/IconButtonKt$OutlinedIconToggleButton$1;->INSTANCE:Landroidx/compose/material3/IconButtonKt$OutlinedIconToggleButton$1;

    .line 426
    .line 427
    const/4 v9, 0x0

    .line 428
    const/4 v13, 0x0

    .line 429
    invoke-static {v2, v13, v8, v3, v9}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->semantics$default(Landroidx/compose/ui/Modifier;ZLs9/c;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 430
    .line 431
    .line 432
    move-result-object v8

    .line 433
    shr-int/lit8 v9, v7, 0x9

    .line 434
    .line 435
    and-int/lit8 v13, v9, 0xe

    .line 436
    .line 437
    shl-int/lit8 v15, v7, 0x3

    .line 438
    .line 439
    and-int/lit8 v15, v15, 0x70

    .line 440
    .line 441
    or-int/2addr v13, v15

    .line 442
    and-int/lit16 v9, v9, 0x380

    .line 443
    .line 444
    or-int/2addr v9, v13

    .line 445
    invoke-virtual {v5, v10, v0, v14, v9}, Landroidx/compose/material3/IconToggleButtonColors;->containerColor$material3_release(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 446
    .line 447
    .line 448
    move-result-object v13

    .line 449
    invoke-interface {v13}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v13

    .line 453
    check-cast v13, Landroidx/compose/ui/graphics/Color;

    .line 454
    .line 455
    invoke-virtual {v13}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 456
    .line 457
    .line 458
    move-result-wide v15

    .line 459
    invoke-virtual {v5, v10, v0, v14, v9}, Landroidx/compose/material3/IconToggleButtonColors;->contentColor$material3_release(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;

    .line 460
    .line 461
    .line 462
    move-result-object v9

    .line 463
    invoke-interface {v9}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v9

    .line 467
    check-cast v9, Landroidx/compose/ui/graphics/Color;

    .line 468
    .line 469
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 470
    .line 471
    .line 472
    move-result-wide v17

    .line 473
    new-instance v9, Landroidx/compose/material3/IconButtonKt$OutlinedIconToggleButton$2;

    .line 474
    .line 475
    invoke-direct {v9, v1}, Landroidx/compose/material3/IconButtonKt$OutlinedIconToggleButton$2;-><init>(Ls9/e;)V

    .line 476
    .line 477
    .line 478
    const/16 v13, 0x36

    .line 479
    .line 480
    const v0, 0x47fb63b4

    .line 481
    .line 482
    .line 483
    invoke-static {v0, v3, v9, v14, v13}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 484
    .line 485
    .line 486
    move-result-object v13

    .line 487
    const v0, 0xfc7e

    .line 488
    .line 489
    .line 490
    and-int/2addr v0, v7

    .line 491
    const/high16 v3, 0x70000000

    .line 492
    .line 493
    shl-int/lit8 v9, v7, 0x9

    .line 494
    .line 495
    and-int/2addr v3, v9

    .line 496
    or-int/2addr v0, v3

    .line 497
    shr-int/lit8 v3, v7, 0x15

    .line 498
    .line 499
    and-int/lit8 v3, v3, 0xe

    .line 500
    .line 501
    or-int/lit8 v3, v3, 0x30

    .line 502
    .line 503
    move-object v9, v2

    .line 504
    move-object v2, v8

    .line 505
    move-wide/from16 v7, v17

    .line 506
    .line 507
    const/16 v17, 0x180

    .line 508
    .line 509
    move-object/from16 v18, v9

    .line 510
    .line 511
    const/4 v9, 0x0

    .line 512
    move-wide/from16 v20, v15

    .line 513
    .line 514
    move-object v15, v5

    .line 515
    move-wide/from16 v5, v20

    .line 516
    .line 517
    move/from16 v16, v3

    .line 518
    .line 519
    move v3, v10

    .line 520
    const/4 v10, 0x0

    .line 521
    move-object/from16 v1, p1

    .line 522
    .line 523
    move-object/from16 v19, v15

    .line 524
    .line 525
    move v15, v0

    .line 526
    move/from16 v0, p0

    .line 527
    .line 528
    invoke-static/range {v0 .. v17}, Landroidx/compose/material3/SurfaceKt;->Surface-d85dljk(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;Landroidx/compose/runtime/Composer;III)V

    .line 529
    .line 530
    .line 531
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 532
    .line 533
    .line 534
    move-result v0

    .line 535
    if-eqz v0, :cond_28

    .line 536
    .line 537
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 538
    .line 539
    .line 540
    :cond_28
    move-object v5, v4

    .line 541
    move-object v7, v11

    .line 542
    move-object v8, v12

    .line 543
    move-object/from16 v6, v19

    .line 544
    .line 545
    move v4, v3

    .line 546
    move-object/from16 v3, v18

    .line 547
    .line 548
    :goto_15
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 549
    .line 550
    .line 551
    move-result-object v12

    .line 552
    if-eqz v12, :cond_29

    .line 553
    .line 554
    new-instance v0, Landroidx/compose/material3/IconButtonKt$OutlinedIconToggleButton$3;

    .line 555
    .line 556
    move/from16 v1, p0

    .line 557
    .line 558
    move-object/from16 v2, p1

    .line 559
    .line 560
    move-object/from16 v9, p8

    .line 561
    .line 562
    move/from16 v10, p10

    .line 563
    .line 564
    move/from16 v11, p11

    .line 565
    .line 566
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/IconButtonKt$OutlinedIconToggleButton$3;-><init>(ZLs9/c;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/IconToggleButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ls9/e;II)V

    .line 567
    .line 568
    .line 569
    invoke-interface {v12, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 570
    .line 571
    .line 572
    :cond_29
    return-void
.end method
