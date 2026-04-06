.class public final Landroidx/compose/material3/AppBarKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final BottomAppBarHorizontalPadding:F

.field private static final BottomAppBarVerticalPadding:F

.field private static final FABHorizontalPadding:F

.field private static final FABVerticalPadding:F

.field private static final LargeTitleBottomPadding:F

.field private static final MediumTitleBottomPadding:F

.field private static final TopAppBarHorizontalPadding:F

.field private static final TopAppBarTitleInset:F

.field private static final TopTitleAlphaEasing:Landroidx/compose/animation/core/CubicBezierEasing;


# direct methods
.method static constructor <clinit>()V
    .locals 5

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
    move-result v1

    .line 8
    const/16 v2, 0xc

    .line 9
    .line 10
    int-to-float v2, v2

    .line 11
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    sub-float/2addr v1, v3

    .line 16
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    sput v1, Landroidx/compose/material3/AppBarKt;->BottomAppBarHorizontalPadding:F

    .line 21
    .line 22
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    sub-float/2addr v3, v4

    .line 31
    invoke-static {v3}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    sput v3, Landroidx/compose/material3/AppBarKt;->BottomAppBarVerticalPadding:F

    .line 36
    .line 37
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    sub-float/2addr v4, v1

    .line 42
    invoke-static {v4}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    sput v1, Landroidx/compose/material3/AppBarKt;->FABHorizontalPadding:F

    .line 47
    .line 48
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    sub-float/2addr v1, v3

    .line 53
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    sput v1, Landroidx/compose/material3/AppBarKt;->FABVerticalPadding:F

    .line 58
    .line 59
    new-instance v1, Landroidx/compose/animation/core/CubicBezierEasing;

    .line 60
    .line 61
    const/4 v2, 0x0

    .line 62
    const v3, 0x3e19999a    # 0.15f

    .line 63
    .line 64
    .line 65
    const v4, 0x3f4ccccd    # 0.8f

    .line 66
    .line 67
    .line 68
    invoke-direct {v1, v4, v2, v4, v3}, Landroidx/compose/animation/core/CubicBezierEasing;-><init>(FFFF)V

    .line 69
    .line 70
    .line 71
    sput-object v1, Landroidx/compose/material3/AppBarKt;->TopTitleAlphaEasing:Landroidx/compose/animation/core/CubicBezierEasing;

    .line 72
    .line 73
    const/16 v1, 0x18

    .line 74
    .line 75
    int-to-float v1, v1

    .line 76
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    sput v1, Landroidx/compose/material3/AppBarKt;->MediumTitleBottomPadding:F

    .line 81
    .line 82
    const/16 v1, 0x1c

    .line 83
    .line 84
    int-to-float v1, v1

    .line 85
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    sput v1, Landroidx/compose/material3/AppBarKt;->LargeTitleBottomPadding:F

    .line 90
    .line 91
    const/4 v1, 0x4

    .line 92
    int-to-float v1, v1

    .line 93
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    sput v1, Landroidx/compose/material3/AppBarKt;->TopAppBarHorizontalPadding:F

    .line 98
    .line 99
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    sub-float/2addr v0, v1

    .line 104
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    sput v0, Landroidx/compose/material3/AppBarKt;->TopAppBarTitleInset:F

    .line 109
    .line 110
    return-void
.end method

.method public static final BottomAppBar-1oL4kX8(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Ls9/f;Landroidx/compose/runtime/Composer;II)V
    .locals 24
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/Modifier;",
            "JJF",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Ls9/f;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v10, p10

    .line 2
    .line 3
    const v0, -0x52f3ab6d

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p9

    .line 7
    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p11, 0x1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    or-int/lit8 v3, v10, 0x6

    .line 17
    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v10, 0x6

    .line 23
    .line 24
    if-nez v3, :cond_2

    .line 25
    .line 26
    move-object/from16 v3, p0

    .line 27
    .line 28
    invoke-interface {v1, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v4, v10

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 40
    .line 41
    move v4, v10

    .line 42
    :goto_1
    and-int/lit8 v5, v10, 0x30

    .line 43
    .line 44
    if-nez v5, :cond_5

    .line 45
    .line 46
    and-int/lit8 v5, p11, 0x2

    .line 47
    .line 48
    if-nez v5, :cond_3

    .line 49
    .line 50
    move-wide/from16 v5, p1

    .line 51
    .line 52
    invoke-interface {v1, v5, v6}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    if-eqz v7, :cond_4

    .line 57
    .line 58
    const/16 v7, 0x20

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move-wide/from16 v5, p1

    .line 62
    .line 63
    :cond_4
    const/16 v7, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v4, v7

    .line 66
    goto :goto_3

    .line 67
    :cond_5
    move-wide/from16 v5, p1

    .line 68
    .line 69
    :goto_3
    and-int/lit16 v7, v10, 0x180

    .line 70
    .line 71
    if-nez v7, :cond_8

    .line 72
    .line 73
    and-int/lit8 v7, p11, 0x4

    .line 74
    .line 75
    if-nez v7, :cond_6

    .line 76
    .line 77
    move-wide/from16 v7, p3

    .line 78
    .line 79
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    if-eqz v9, :cond_7

    .line 84
    .line 85
    const/16 v9, 0x100

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move-wide/from16 v7, p3

    .line 89
    .line 90
    :cond_7
    const/16 v9, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v4, v9

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move-wide/from16 v7, p3

    .line 95
    .line 96
    :goto_5
    and-int/lit8 v9, p11, 0x8

    .line 97
    .line 98
    if-eqz v9, :cond_a

    .line 99
    .line 100
    or-int/lit16 v4, v4, 0xc00

    .line 101
    .line 102
    :cond_9
    move/from16 v11, p5

    .line 103
    .line 104
    goto :goto_7

    .line 105
    :cond_a
    and-int/lit16 v11, v10, 0xc00

    .line 106
    .line 107
    if-nez v11, :cond_9

    .line 108
    .line 109
    move/from16 v11, p5

    .line 110
    .line 111
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 112
    .line 113
    .line 114
    move-result v12

    .line 115
    if-eqz v12, :cond_b

    .line 116
    .line 117
    const/16 v12, 0x800

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_b
    const/16 v12, 0x400

    .line 121
    .line 122
    :goto_6
    or-int/2addr v4, v12

    .line 123
    :goto_7
    and-int/lit8 v12, p11, 0x10

    .line 124
    .line 125
    if-eqz v12, :cond_d

    .line 126
    .line 127
    or-int/lit16 v4, v4, 0x6000

    .line 128
    .line 129
    :cond_c
    move-object/from16 v13, p6

    .line 130
    .line 131
    goto :goto_9

    .line 132
    :cond_d
    and-int/lit16 v13, v10, 0x6000

    .line 133
    .line 134
    if-nez v13, :cond_c

    .line 135
    .line 136
    move-object/from16 v13, p6

    .line 137
    .line 138
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v14

    .line 142
    if-eqz v14, :cond_e

    .line 143
    .line 144
    const/16 v14, 0x4000

    .line 145
    .line 146
    goto :goto_8

    .line 147
    :cond_e
    const/16 v14, 0x2000

    .line 148
    .line 149
    :goto_8
    or-int/2addr v4, v14

    .line 150
    :goto_9
    const/high16 v14, 0x30000

    .line 151
    .line 152
    and-int/2addr v14, v10

    .line 153
    if-nez v14, :cond_11

    .line 154
    .line 155
    and-int/lit8 v14, p11, 0x20

    .line 156
    .line 157
    if-nez v14, :cond_f

    .line 158
    .line 159
    move-object/from16 v14, p7

    .line 160
    .line 161
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v15

    .line 165
    if-eqz v15, :cond_10

    .line 166
    .line 167
    const/high16 v15, 0x20000

    .line 168
    .line 169
    goto :goto_a

    .line 170
    :cond_f
    move-object/from16 v14, p7

    .line 171
    .line 172
    :cond_10
    const/high16 v15, 0x10000

    .line 173
    .line 174
    :goto_a
    or-int/2addr v4, v15

    .line 175
    goto :goto_b

    .line 176
    :cond_11
    move-object/from16 v14, p7

    .line 177
    .line 178
    :goto_b
    and-int/lit8 v15, p11, 0x40

    .line 179
    .line 180
    const/high16 v16, 0x180000

    .line 181
    .line 182
    if-eqz v15, :cond_13

    .line 183
    .line 184
    or-int v4, v4, v16

    .line 185
    .line 186
    :cond_12
    move-object/from16 v15, p8

    .line 187
    .line 188
    goto :goto_d

    .line 189
    :cond_13
    and-int v15, v10, v16

    .line 190
    .line 191
    if-nez v15, :cond_12

    .line 192
    .line 193
    move-object/from16 v15, p8

    .line 194
    .line 195
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v17

    .line 199
    if-eqz v17, :cond_14

    .line 200
    .line 201
    const/high16 v17, 0x100000

    .line 202
    .line 203
    goto :goto_c

    .line 204
    :cond_14
    const/high16 v17, 0x80000

    .line 205
    .line 206
    :goto_c
    or-int v4, v4, v17

    .line 207
    .line 208
    :goto_d
    const v17, 0x92493

    .line 209
    .line 210
    .line 211
    and-int v0, v4, v17

    .line 212
    .line 213
    move/from16 p9, v2

    .line 214
    .line 215
    const v2, 0x92492

    .line 216
    .line 217
    .line 218
    if-ne v0, v2, :cond_16

    .line 219
    .line 220
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    if-nez v0, :cond_15

    .line 225
    .line 226
    goto :goto_e

    .line 227
    :cond_15
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 228
    .line 229
    .line 230
    move-object/from16 v21, v1

    .line 231
    .line 232
    move-object v1, v3

    .line 233
    move-wide v2, v5

    .line 234
    move-wide v4, v7

    .line 235
    move v6, v11

    .line 236
    move-object v7, v13

    .line 237
    move-object v8, v14

    .line 238
    goto/16 :goto_12

    .line 239
    .line 240
    :cond_16
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 241
    .line 242
    .line 243
    and-int/lit8 v0, v10, 0x1

    .line 244
    .line 245
    const v2, -0x70001

    .line 246
    .line 247
    .line 248
    if-eqz v0, :cond_1b

    .line 249
    .line 250
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_17

    .line 255
    .line 256
    goto :goto_f

    .line 257
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 258
    .line 259
    .line 260
    and-int/lit8 v0, p11, 0x2

    .line 261
    .line 262
    if-eqz v0, :cond_18

    .line 263
    .line 264
    and-int/lit8 v4, v4, -0x71

    .line 265
    .line 266
    :cond_18
    and-int/lit8 v0, p11, 0x4

    .line 267
    .line 268
    if-eqz v0, :cond_19

    .line 269
    .line 270
    and-int/lit16 v4, v4, -0x381

    .line 271
    .line 272
    :cond_19
    and-int/lit8 v0, p11, 0x20

    .line 273
    .line 274
    if-eqz v0, :cond_1a

    .line 275
    .line 276
    and-int/2addr v4, v2

    .line 277
    :cond_1a
    move-object/from16 v17, v13

    .line 278
    .line 279
    move-object/from16 v18, v14

    .line 280
    .line 281
    move/from16 v0, v16

    .line 282
    .line 283
    const v2, -0x52f3ab6d

    .line 284
    .line 285
    .line 286
    move-wide v12, v5

    .line 287
    move-wide v14, v7

    .line 288
    move/from16 v16, v11

    .line 289
    .line 290
    move-object v11, v3

    .line 291
    goto/16 :goto_11

    .line 292
    .line 293
    :cond_1b
    :goto_f
    if-eqz p9, :cond_1c

    .line 294
    .line 295
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 296
    .line 297
    goto :goto_10

    .line 298
    :cond_1c
    move-object v0, v3

    .line 299
    :goto_10
    and-int/lit8 v3, p11, 0x2

    .line 300
    .line 301
    move/from16 p9, v2

    .line 302
    .line 303
    const/4 v2, 0x6

    .line 304
    if-eqz v3, :cond_1d

    .line 305
    .line 306
    sget-object v3, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 307
    .line 308
    invoke-virtual {v3, v1, v2}, Landroidx/compose/material3/BottomAppBarDefaults;->getContainerColor(Landroidx/compose/runtime/Composer;I)J

    .line 309
    .line 310
    .line 311
    move-result-wide v5

    .line 312
    and-int/lit8 v4, v4, -0x71

    .line 313
    .line 314
    :cond_1d
    and-int/lit8 v3, p11, 0x4

    .line 315
    .line 316
    if-eqz v3, :cond_1e

    .line 317
    .line 318
    shr-int/lit8 v3, v4, 0x3

    .line 319
    .line 320
    and-int/lit8 v3, v3, 0xe

    .line 321
    .line 322
    invoke-static {v5, v6, v1, v3}, Landroidx/compose/material3/ColorSchemeKt;->contentColorFor-ek8zF_U(JLandroidx/compose/runtime/Composer;I)J

    .line 323
    .line 324
    .line 325
    move-result-wide v7

    .line 326
    and-int/lit16 v3, v4, -0x381

    .line 327
    .line 328
    move v4, v3

    .line 329
    :cond_1e
    if-eqz v9, :cond_1f

    .line 330
    .line 331
    sget-object v3, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 332
    .line 333
    invoke-virtual {v3}, Landroidx/compose/material3/BottomAppBarDefaults;->getContainerElevation-D9Ej5fM()F

    .line 334
    .line 335
    .line 336
    move-result v3

    .line 337
    move v11, v3

    .line 338
    :cond_1f
    if-eqz v12, :cond_20

    .line 339
    .line 340
    sget-object v3, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 341
    .line 342
    invoke-virtual {v3}, Landroidx/compose/material3/BottomAppBarDefaults;->getContentPadding()Landroidx/compose/foundation/layout/PaddingValues;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    move-object v13, v3

    .line 347
    :cond_20
    and-int/lit8 v3, p11, 0x20

    .line 348
    .line 349
    if-eqz v3, :cond_21

    .line 350
    .line 351
    sget-object v3, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 352
    .line 353
    invoke-virtual {v3, v1, v2}, Landroidx/compose/material3/BottomAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    and-int v4, v4, p9

    .line 358
    .line 359
    move v12, v11

    .line 360
    move-object v11, v0

    .line 361
    move/from16 v0, v16

    .line 362
    .line 363
    move/from16 v16, v12

    .line 364
    .line 365
    move-object/from16 v18, v2

    .line 366
    .line 367
    move-wide v14, v7

    .line 368
    move-object/from16 v17, v13

    .line 369
    .line 370
    const v2, -0x52f3ab6d

    .line 371
    .line 372
    .line 373
    move-wide v12, v5

    .line 374
    goto :goto_11

    .line 375
    :cond_21
    move v2, v11

    .line 376
    move-object v11, v0

    .line 377
    move/from16 v0, v16

    .line 378
    .line 379
    move/from16 v16, v2

    .line 380
    .line 381
    move-object/from16 v17, v13

    .line 382
    .line 383
    move-object/from16 v18, v14

    .line 384
    .line 385
    const v2, -0x52f3ab6d

    .line 386
    .line 387
    .line 388
    move-wide v12, v5

    .line 389
    move-wide v14, v7

    .line 390
    :goto_11
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 391
    .line 392
    .line 393
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 394
    .line 395
    .line 396
    move-result v3

    .line 397
    if-eqz v3, :cond_22

    .line 398
    .line 399
    const/4 v3, -0x1

    .line 400
    const-string v5, "androidx.compose.material3.BottomAppBar (AppBar.kt:814)"

    .line 401
    .line 402
    invoke-static {v2, v4, v3, v5}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 403
    .line 404
    .line 405
    :cond_22
    and-int/lit8 v2, v4, 0xe

    .line 406
    .line 407
    or-int/2addr v0, v2

    .line 408
    and-int/lit8 v2, v4, 0x70

    .line 409
    .line 410
    or-int/2addr v0, v2

    .line 411
    and-int/lit16 v2, v4, 0x380

    .line 412
    .line 413
    or-int/2addr v0, v2

    .line 414
    and-int/lit16 v2, v4, 0x1c00

    .line 415
    .line 416
    or-int/2addr v0, v2

    .line 417
    const v2, 0xe000

    .line 418
    .line 419
    .line 420
    and-int/2addr v2, v4

    .line 421
    or-int/2addr v0, v2

    .line 422
    const/high16 v2, 0x70000

    .line 423
    .line 424
    and-int/2addr v2, v4

    .line 425
    or-int/2addr v0, v2

    .line 426
    const/high16 v2, 0x1c00000

    .line 427
    .line 428
    shl-int/lit8 v3, v4, 0x3

    .line 429
    .line 430
    and-int/2addr v2, v3

    .line 431
    or-int v22, v0, v2

    .line 432
    .line 433
    const/16 v23, 0x0

    .line 434
    .line 435
    const/16 v19, 0x0

    .line 436
    .line 437
    move-object/from16 v20, p8

    .line 438
    .line 439
    move-object/from16 v21, v1

    .line 440
    .line 441
    invoke-static/range {v11 .. v23}, Landroidx/compose/material3/AppBarKt;->BottomAppBar-e-3WI5M(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/BottomAppBarScrollBehavior;Ls9/f;Landroidx/compose/runtime/Composer;II)V

    .line 442
    .line 443
    .line 444
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 445
    .line 446
    .line 447
    move-result v0

    .line 448
    if-eqz v0, :cond_23

    .line 449
    .line 450
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 451
    .line 452
    .line 453
    :cond_23
    move-object v1, v11

    .line 454
    move-wide v2, v12

    .line 455
    move-wide v4, v14

    .line 456
    move/from16 v6, v16

    .line 457
    .line 458
    move-object/from16 v7, v17

    .line 459
    .line 460
    move-object/from16 v8, v18

    .line 461
    .line 462
    :goto_12
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 463
    .line 464
    .line 465
    move-result-object v12

    .line 466
    if-eqz v12, :cond_24

    .line 467
    .line 468
    new-instance v0, Landroidx/compose/material3/AppBarKt$BottomAppBar$4;

    .line 469
    .line 470
    move-object/from16 v9, p8

    .line 471
    .line 472
    move/from16 v11, p11

    .line 473
    .line 474
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/AppBarKt$BottomAppBar$4;-><init>(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Ls9/f;II)V

    .line 475
    .line 476
    .line 477
    invoke-interface {v12, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 478
    .line 479
    .line 480
    :cond_24
    return-void
.end method

.method public static final BottomAppBar-Snr_uVM(Ls9/f;Landroidx/compose/ui/Modifier;Ls9/e;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/runtime/Composer;II)V
    .locals 27
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/f;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "JJF",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v11, p11

    .line 2
    .line 3
    move/from16 v12, p12

    .line 4
    .line 5
    const v0, 0x7fa857c1

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p10

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v12, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v2, v11, 0x6

    .line 19
    .line 20
    move-object/from16 v13, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v11, 0x6

    .line 24
    .line 25
    move-object/from16 v13, p0

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v11

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v11

    .line 41
    :goto_1
    and-int/lit8 v3, v12, 0x2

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
    and-int/lit8 v4, v11, 0x30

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
    and-int/lit8 v5, v12, 0x4

    .line 69
    .line 70
    if-eqz v5, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v6, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v11, 0x180

    .line 78
    .line 79
    if-nez v6, :cond_6

    .line 80
    .line 81
    move-object/from16 v6, p2

    .line 82
    .line 83
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_8

    .line 88
    .line 89
    const/16 v7, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v7, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v7

    .line 95
    :goto_5
    and-int/lit16 v7, v11, 0xc00

    .line 96
    .line 97
    if-nez v7, :cond_b

    .line 98
    .line 99
    and-int/lit8 v7, v12, 0x8

    .line 100
    .line 101
    if-nez v7, :cond_9

    .line 102
    .line 103
    move-wide/from16 v7, p3

    .line 104
    .line 105
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    if-eqz v9, :cond_a

    .line 110
    .line 111
    const/16 v9, 0x800

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_9
    move-wide/from16 v7, p3

    .line 115
    .line 116
    :cond_a
    const/16 v9, 0x400

    .line 117
    .line 118
    :goto_6
    or-int/2addr v2, v9

    .line 119
    goto :goto_7

    .line 120
    :cond_b
    move-wide/from16 v7, p3

    .line 121
    .line 122
    :goto_7
    and-int/lit16 v9, v11, 0x6000

    .line 123
    .line 124
    if-nez v9, :cond_e

    .line 125
    .line 126
    and-int/lit8 v9, v12, 0x10

    .line 127
    .line 128
    if-nez v9, :cond_c

    .line 129
    .line 130
    move-wide/from16 v9, p5

    .line 131
    .line 132
    invoke-interface {v1, v9, v10}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 133
    .line 134
    .line 135
    move-result v14

    .line 136
    if-eqz v14, :cond_d

    .line 137
    .line 138
    const/16 v14, 0x4000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-wide/from16 v9, p5

    .line 142
    .line 143
    :cond_d
    const/16 v14, 0x2000

    .line 144
    .line 145
    :goto_8
    or-int/2addr v2, v14

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-wide/from16 v9, p5

    .line 148
    .line 149
    :goto_9
    and-int/lit8 v14, v12, 0x20

    .line 150
    .line 151
    const/high16 v15, 0x30000

    .line 152
    .line 153
    if-eqz v14, :cond_10

    .line 154
    .line 155
    or-int/2addr v2, v15

    .line 156
    :cond_f
    move/from16 v15, p7

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v15, v11

    .line 160
    if-nez v15, :cond_f

    .line 161
    .line 162
    move/from16 v15, p7

    .line 163
    .line 164
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 165
    .line 166
    .line 167
    move-result v16

    .line 168
    if-eqz v16, :cond_11

    .line 169
    .line 170
    const/high16 v16, 0x20000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v16, 0x10000

    .line 174
    .line 175
    :goto_a
    or-int v2, v2, v16

    .line 176
    .line 177
    :goto_b
    and-int/lit8 v16, v12, 0x40

    .line 178
    .line 179
    const/high16 v17, 0x180000

    .line 180
    .line 181
    if-eqz v16, :cond_12

    .line 182
    .line 183
    or-int v2, v2, v17

    .line 184
    .line 185
    move-object/from16 v0, p8

    .line 186
    .line 187
    goto :goto_d

    .line 188
    :cond_12
    and-int v17, v11, v17

    .line 189
    .line 190
    move-object/from16 v0, p8

    .line 191
    .line 192
    if-nez v17, :cond_14

    .line 193
    .line 194
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v18

    .line 198
    if-eqz v18, :cond_13

    .line 199
    .line 200
    const/high16 v18, 0x100000

    .line 201
    .line 202
    goto :goto_c

    .line 203
    :cond_13
    const/high16 v18, 0x80000

    .line 204
    .line 205
    :goto_c
    or-int v2, v2, v18

    .line 206
    .line 207
    :cond_14
    :goto_d
    const/high16 v18, 0xc00000

    .line 208
    .line 209
    and-int v18, v11, v18

    .line 210
    .line 211
    if-nez v18, :cond_17

    .line 212
    .line 213
    and-int/lit16 v0, v12, 0x80

    .line 214
    .line 215
    if-nez v0, :cond_15

    .line 216
    .line 217
    move-object/from16 v0, p9

    .line 218
    .line 219
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v18

    .line 223
    if-eqz v18, :cond_16

    .line 224
    .line 225
    const/high16 v18, 0x800000

    .line 226
    .line 227
    goto :goto_e

    .line 228
    :cond_15
    move-object/from16 v0, p9

    .line 229
    .line 230
    :cond_16
    const/high16 v18, 0x400000

    .line 231
    .line 232
    :goto_e
    or-int v2, v2, v18

    .line 233
    .line 234
    goto :goto_f

    .line 235
    :cond_17
    move-object/from16 v0, p9

    .line 236
    .line 237
    :goto_f
    const v18, 0x492493

    .line 238
    .line 239
    .line 240
    and-int v0, v2, v18

    .line 241
    .line 242
    move/from16 p10, v3

    .line 243
    .line 244
    const v3, 0x492492

    .line 245
    .line 246
    .line 247
    if-ne v0, v3, :cond_19

    .line 248
    .line 249
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-nez v0, :cond_18

    .line 254
    .line 255
    goto :goto_10

    .line 256
    :cond_18
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 257
    .line 258
    .line 259
    move-object/from16 v24, v1

    .line 260
    .line 261
    move-object v2, v4

    .line 262
    move-object v3, v6

    .line 263
    move-wide v4, v7

    .line 264
    move-wide v6, v9

    .line 265
    move v8, v15

    .line 266
    move-object/from16 v9, p8

    .line 267
    .line 268
    move-object/from16 v10, p9

    .line 269
    .line 270
    goto/16 :goto_16

    .line 271
    .line 272
    :cond_19
    :goto_10
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 273
    .line 274
    .line 275
    and-int/lit8 v0, v11, 0x1

    .line 276
    .line 277
    const v3, -0x1c00001

    .line 278
    .line 279
    .line 280
    const v18, -0xe001

    .line 281
    .line 282
    .line 283
    if-eqz v0, :cond_1e

    .line 284
    .line 285
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_1a

    .line 290
    .line 291
    goto :goto_13

    .line 292
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 293
    .line 294
    .line 295
    and-int/lit8 v0, v12, 0x8

    .line 296
    .line 297
    if-eqz v0, :cond_1b

    .line 298
    .line 299
    and-int/lit16 v2, v2, -0x1c01

    .line 300
    .line 301
    :cond_1b
    and-int/lit8 v0, v12, 0x10

    .line 302
    .line 303
    if-eqz v0, :cond_1c

    .line 304
    .line 305
    and-int v2, v2, v18

    .line 306
    .line 307
    :cond_1c
    and-int/lit16 v0, v12, 0x80

    .line 308
    .line 309
    if-eqz v0, :cond_1d

    .line 310
    .line 311
    and-int/2addr v2, v3

    .line 312
    :cond_1d
    move-object/from16 v21, p8

    .line 313
    .line 314
    move-object/from16 v22, p9

    .line 315
    .line 316
    :goto_11
    move-object v14, v4

    .line 317
    :goto_12
    move-wide/from16 v16, v7

    .line 318
    .line 319
    move-wide/from16 v18, v9

    .line 320
    .line 321
    move/from16 v20, v15

    .line 322
    .line 323
    const v0, 0x7fa857c1

    .line 324
    .line 325
    .line 326
    move-object v15, v6

    .line 327
    goto :goto_15

    .line 328
    :cond_1e
    :goto_13
    if-eqz p10, :cond_1f

    .line 329
    .line 330
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 331
    .line 332
    move-object v4, v0

    .line 333
    :cond_1f
    if-eqz v5, :cond_20

    .line 334
    .line 335
    const/4 v0, 0x0

    .line 336
    move-object v6, v0

    .line 337
    :cond_20
    and-int/lit8 v0, v12, 0x8

    .line 338
    .line 339
    const/4 v5, 0x6

    .line 340
    if-eqz v0, :cond_21

    .line 341
    .line 342
    sget-object v0, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 343
    .line 344
    invoke-virtual {v0, v1, v5}, Landroidx/compose/material3/BottomAppBarDefaults;->getContainerColor(Landroidx/compose/runtime/Composer;I)J

    .line 345
    .line 346
    .line 347
    move-result-wide v7

    .line 348
    and-int/lit16 v2, v2, -0x1c01

    .line 349
    .line 350
    :cond_21
    and-int/lit8 v0, v12, 0x10

    .line 351
    .line 352
    if-eqz v0, :cond_22

    .line 353
    .line 354
    shr-int/lit8 v0, v2, 0x9

    .line 355
    .line 356
    and-int/lit8 v0, v0, 0xe

    .line 357
    .line 358
    invoke-static {v7, v8, v1, v0}, Landroidx/compose/material3/ColorSchemeKt;->contentColorFor-ek8zF_U(JLandroidx/compose/runtime/Composer;I)J

    .line 359
    .line 360
    .line 361
    move-result-wide v9

    .line 362
    and-int v0, v2, v18

    .line 363
    .line 364
    move v2, v0

    .line 365
    :cond_22
    if-eqz v14, :cond_23

    .line 366
    .line 367
    sget-object v0, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 368
    .line 369
    invoke-virtual {v0}, Landroidx/compose/material3/BottomAppBarDefaults;->getContainerElevation-D9Ej5fM()F

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    move v15, v0

    .line 374
    :cond_23
    if-eqz v16, :cond_24

    .line 375
    .line 376
    sget-object v0, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 377
    .line 378
    invoke-virtual {v0}, Landroidx/compose/material3/BottomAppBarDefaults;->getContentPadding()Landroidx/compose/foundation/layout/PaddingValues;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    goto :goto_14

    .line 383
    :cond_24
    move-object/from16 v0, p8

    .line 384
    .line 385
    :goto_14
    and-int/lit16 v14, v12, 0x80

    .line 386
    .line 387
    if-eqz v14, :cond_25

    .line 388
    .line 389
    sget-object v14, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 390
    .line 391
    invoke-virtual {v14, v1, v5}, Landroidx/compose/material3/BottomAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 392
    .line 393
    .line 394
    move-result-object v5

    .line 395
    and-int/2addr v2, v3

    .line 396
    move-object/from16 v21, v0

    .line 397
    .line 398
    move-object v14, v4

    .line 399
    move-object/from16 v22, v5

    .line 400
    .line 401
    goto :goto_12

    .line 402
    :cond_25
    move-object/from16 v22, p9

    .line 403
    .line 404
    move-object/from16 v21, v0

    .line 405
    .line 406
    goto :goto_11

    .line 407
    :goto_15
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 408
    .line 409
    .line 410
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 411
    .line 412
    .line 413
    move-result v3

    .line 414
    if-eqz v3, :cond_26

    .line 415
    .line 416
    const/4 v3, -0x1

    .line 417
    const-string v4, "androidx.compose.material3.BottomAppBar (AppBar.kt:684)"

    .line 418
    .line 419
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 420
    .line 421
    .line 422
    :cond_26
    and-int/lit8 v0, v2, 0xe

    .line 423
    .line 424
    const/high16 v3, 0x6000000

    .line 425
    .line 426
    or-int/2addr v0, v3

    .line 427
    and-int/lit8 v3, v2, 0x70

    .line 428
    .line 429
    or-int/2addr v0, v3

    .line 430
    and-int/lit16 v3, v2, 0x380

    .line 431
    .line 432
    or-int/2addr v0, v3

    .line 433
    and-int/lit16 v3, v2, 0x1c00

    .line 434
    .line 435
    or-int/2addr v0, v3

    .line 436
    const v3, 0xe000

    .line 437
    .line 438
    .line 439
    and-int/2addr v3, v2

    .line 440
    or-int/2addr v0, v3

    .line 441
    const/high16 v3, 0x70000

    .line 442
    .line 443
    and-int/2addr v3, v2

    .line 444
    or-int/2addr v0, v3

    .line 445
    const/high16 v3, 0x380000

    .line 446
    .line 447
    and-int/2addr v3, v2

    .line 448
    or-int/2addr v0, v3

    .line 449
    const/high16 v3, 0x1c00000

    .line 450
    .line 451
    and-int/2addr v2, v3

    .line 452
    or-int v25, v0, v2

    .line 453
    .line 454
    const/16 v26, 0x0

    .line 455
    .line 456
    const/16 v23, 0x0

    .line 457
    .line 458
    move-object/from16 v24, v1

    .line 459
    .line 460
    invoke-static/range {v13 .. v26}, Landroidx/compose/material3/AppBarKt;->BottomAppBar-qhFBPw4(Ls9/f;Landroidx/compose/ui/Modifier;Ls9/e;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/BottomAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V

    .line 461
    .line 462
    .line 463
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 464
    .line 465
    .line 466
    move-result v0

    .line 467
    if-eqz v0, :cond_27

    .line 468
    .line 469
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 470
    .line 471
    .line 472
    :cond_27
    move-object v2, v14

    .line 473
    move-object v3, v15

    .line 474
    move-wide/from16 v4, v16

    .line 475
    .line 476
    move-wide/from16 v6, v18

    .line 477
    .line 478
    move/from16 v8, v20

    .line 479
    .line 480
    move-object/from16 v9, v21

    .line 481
    .line 482
    move-object/from16 v10, v22

    .line 483
    .line 484
    :goto_16
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 485
    .line 486
    .line 487
    move-result-object v13

    .line 488
    if-eqz v13, :cond_28

    .line 489
    .line 490
    new-instance v0, Landroidx/compose/material3/AppBarKt$BottomAppBar$1;

    .line 491
    .line 492
    move-object/from16 v1, p0

    .line 493
    .line 494
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/AppBarKt$BottomAppBar$1;-><init>(Ls9/f;Landroidx/compose/ui/Modifier;Ls9/e;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;II)V

    .line 495
    .line 496
    .line 497
    invoke-interface {v13, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 498
    .line 499
    .line 500
    :cond_28
    return-void
.end method

.method public static final BottomAppBar-e-3WI5M(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/BottomAppBarScrollBehavior;Ls9/f;Landroidx/compose/runtime/Composer;II)V
    .locals 35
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
            "Landroidx/compose/ui/Modifier;",
            "JJF",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/material3/BottomAppBarScrollBehavior;",
            "Ls9/f;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v10, p9

    .line 2
    .line 3
    move/from16 v11, p11

    .line 4
    .line 5
    move/from16 v12, p12

    .line 6
    .line 7
    const v0, 0x192de775

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p10

    .line 11
    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    and-int/lit8 v2, v12, 0x1

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    or-int/lit8 v3, v11, 0x6

    .line 21
    .line 22
    move v4, v3

    .line 23
    move-object/from16 v3, p0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v3, v11, 0x6

    .line 27
    .line 28
    if-nez v3, :cond_2

    .line 29
    .line 30
    move-object/from16 v3, p0

    .line 31
    .line 32
    invoke-interface {v1, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    const/4 v4, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v4, 0x2

    .line 41
    :goto_0
    or-int/2addr v4, v11

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object/from16 v3, p0

    .line 44
    .line 45
    move v4, v11

    .line 46
    :goto_1
    and-int/lit8 v5, v11, 0x30

    .line 47
    .line 48
    if-nez v5, :cond_5

    .line 49
    .line 50
    and-int/lit8 v5, v12, 0x2

    .line 51
    .line 52
    if-nez v5, :cond_3

    .line 53
    .line 54
    move-wide/from16 v5, p1

    .line 55
    .line 56
    invoke-interface {v1, v5, v6}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_4

    .line 61
    .line 62
    const/16 v7, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    move-wide/from16 v5, p1

    .line 66
    .line 67
    :cond_4
    const/16 v7, 0x10

    .line 68
    .line 69
    :goto_2
    or-int/2addr v4, v7

    .line 70
    goto :goto_3

    .line 71
    :cond_5
    move-wide/from16 v5, p1

    .line 72
    .line 73
    :goto_3
    and-int/lit16 v7, v11, 0x180

    .line 74
    .line 75
    if-nez v7, :cond_8

    .line 76
    .line 77
    and-int/lit8 v7, v12, 0x4

    .line 78
    .line 79
    if-nez v7, :cond_6

    .line 80
    .line 81
    move-wide/from16 v7, p3

    .line 82
    .line 83
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_7

    .line 88
    .line 89
    const/16 v9, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_6
    move-wide/from16 v7, p3

    .line 93
    .line 94
    :cond_7
    const/16 v9, 0x80

    .line 95
    .line 96
    :goto_4
    or-int/2addr v4, v9

    .line 97
    goto :goto_5

    .line 98
    :cond_8
    move-wide/from16 v7, p3

    .line 99
    .line 100
    :goto_5
    and-int/lit8 v9, v12, 0x8

    .line 101
    .line 102
    if-eqz v9, :cond_a

    .line 103
    .line 104
    or-int/lit16 v4, v4, 0xc00

    .line 105
    .line 106
    :cond_9
    move/from16 v13, p5

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_a
    and-int/lit16 v13, v11, 0xc00

    .line 110
    .line 111
    if-nez v13, :cond_9

    .line 112
    .line 113
    move/from16 v13, p5

    .line 114
    .line 115
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 116
    .line 117
    .line 118
    move-result v14

    .line 119
    if-eqz v14, :cond_b

    .line 120
    .line 121
    const/16 v14, 0x800

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_b
    const/16 v14, 0x400

    .line 125
    .line 126
    :goto_6
    or-int/2addr v4, v14

    .line 127
    :goto_7
    and-int/lit8 v14, v12, 0x10

    .line 128
    .line 129
    if-eqz v14, :cond_d

    .line 130
    .line 131
    or-int/lit16 v4, v4, 0x6000

    .line 132
    .line 133
    :cond_c
    move-object/from16 v15, p6

    .line 134
    .line 135
    goto :goto_9

    .line 136
    :cond_d
    and-int/lit16 v15, v11, 0x6000

    .line 137
    .line 138
    if-nez v15, :cond_c

    .line 139
    .line 140
    move-object/from16 v15, p6

    .line 141
    .line 142
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v16

    .line 146
    if-eqz v16, :cond_e

    .line 147
    .line 148
    const/16 v16, 0x4000

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_e
    const/16 v16, 0x2000

    .line 152
    .line 153
    :goto_8
    or-int v4, v4, v16

    .line 154
    .line 155
    :goto_9
    const/high16 v16, 0x30000

    .line 156
    .line 157
    and-int v16, v11, v16

    .line 158
    .line 159
    if-nez v16, :cond_10

    .line 160
    .line 161
    and-int/lit8 v16, v12, 0x20

    .line 162
    .line 163
    move-object/from16 v0, p7

    .line 164
    .line 165
    if-nez v16, :cond_f

    .line 166
    .line 167
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v17

    .line 171
    if-eqz v17, :cond_f

    .line 172
    .line 173
    const/high16 v17, 0x20000

    .line 174
    .line 175
    goto :goto_a

    .line 176
    :cond_f
    const/high16 v17, 0x10000

    .line 177
    .line 178
    :goto_a
    or-int v4, v4, v17

    .line 179
    .line 180
    goto :goto_b

    .line 181
    :cond_10
    move-object/from16 v0, p7

    .line 182
    .line 183
    :goto_b
    and-int/lit8 v17, v12, 0x40

    .line 184
    .line 185
    const/high16 v18, 0x180000

    .line 186
    .line 187
    if-eqz v17, :cond_11

    .line 188
    .line 189
    or-int v4, v4, v18

    .line 190
    .line 191
    move-object/from16 v0, p8

    .line 192
    .line 193
    goto :goto_d

    .line 194
    :cond_11
    and-int v18, v11, v18

    .line 195
    .line 196
    move-object/from16 v0, p8

    .line 197
    .line 198
    if-nez v18, :cond_13

    .line 199
    .line 200
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v18

    .line 204
    if-eqz v18, :cond_12

    .line 205
    .line 206
    const/high16 v18, 0x100000

    .line 207
    .line 208
    goto :goto_c

    .line 209
    :cond_12
    const/high16 v18, 0x80000

    .line 210
    .line 211
    :goto_c
    or-int v4, v4, v18

    .line 212
    .line 213
    :cond_13
    :goto_d
    and-int/lit16 v0, v12, 0x80

    .line 214
    .line 215
    const/high16 v18, 0xc00000

    .line 216
    .line 217
    if-eqz v0, :cond_14

    .line 218
    .line 219
    or-int v4, v4, v18

    .line 220
    .line 221
    goto :goto_f

    .line 222
    :cond_14
    and-int v0, v11, v18

    .line 223
    .line 224
    if-nez v0, :cond_16

    .line 225
    .line 226
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_15

    .line 231
    .line 232
    const/high16 v0, 0x800000

    .line 233
    .line 234
    goto :goto_e

    .line 235
    :cond_15
    const/high16 v0, 0x400000

    .line 236
    .line 237
    :goto_e
    or-int/2addr v4, v0

    .line 238
    :cond_16
    :goto_f
    const v0, 0x492493

    .line 239
    .line 240
    .line 241
    and-int/2addr v0, v4

    .line 242
    move/from16 v19, v2

    .line 243
    .line 244
    const v2, 0x492492

    .line 245
    .line 246
    .line 247
    if-ne v0, v2, :cond_18

    .line 248
    .line 249
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-nez v0, :cond_17

    .line 254
    .line 255
    goto :goto_10

    .line 256
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 257
    .line 258
    .line 259
    move-object/from16 v9, p8

    .line 260
    .line 261
    move-object/from16 v23, v1

    .line 262
    .line 263
    move-object v1, v3

    .line 264
    move-wide v2, v5

    .line 265
    move-wide v4, v7

    .line 266
    move v6, v13

    .line 267
    move-object v7, v15

    .line 268
    move-object/from16 v8, p7

    .line 269
    .line 270
    goto/16 :goto_19

    .line 271
    .line 272
    :cond_18
    :goto_10
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 273
    .line 274
    .line 275
    and-int/lit8 v0, v11, 0x1

    .line 276
    .line 277
    const v20, -0x70001

    .line 278
    .line 279
    .line 280
    const/4 v2, 0x6

    .line 281
    if-eqz v0, :cond_1d

    .line 282
    .line 283
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_19

    .line 288
    .line 289
    goto :goto_11

    .line 290
    :cond_19
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 291
    .line 292
    .line 293
    and-int/lit8 v0, v12, 0x2

    .line 294
    .line 295
    if-eqz v0, :cond_1a

    .line 296
    .line 297
    and-int/lit8 v4, v4, -0x71

    .line 298
    .line 299
    :cond_1a
    and-int/lit8 v0, v12, 0x4

    .line 300
    .line 301
    if-eqz v0, :cond_1b

    .line 302
    .line 303
    and-int/lit16 v4, v4, -0x381

    .line 304
    .line 305
    :cond_1b
    and-int/lit8 v0, v12, 0x20

    .line 306
    .line 307
    if-eqz v0, :cond_1c

    .line 308
    .line 309
    and-int v4, v4, v20

    .line 310
    .line 311
    :cond_1c
    move-wide/from16 v33, v7

    .line 312
    .line 313
    move/from16 v7, v18

    .line 314
    .line 315
    move-wide/from16 v17, v33

    .line 316
    .line 317
    move/from16 v19, v13

    .line 318
    .line 319
    move-object v0, v15

    .line 320
    const v8, 0x192de775

    .line 321
    .line 322
    .line 323
    move-wide v15, v5

    .line 324
    move-object/from16 v5, p8

    .line 325
    .line 326
    move v6, v4

    .line 327
    move-object/from16 v4, p7

    .line 328
    .line 329
    goto/16 :goto_14

    .line 330
    .line 331
    :cond_1d
    :goto_11
    if-eqz v19, :cond_1e

    .line 332
    .line 333
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 334
    .line 335
    move-object v3, v0

    .line 336
    :cond_1e
    and-int/lit8 v0, v12, 0x2

    .line 337
    .line 338
    if-eqz v0, :cond_1f

    .line 339
    .line 340
    sget-object v0, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 341
    .line 342
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material3/BottomAppBarDefaults;->getContainerColor(Landroidx/compose/runtime/Composer;I)J

    .line 343
    .line 344
    .line 345
    move-result-wide v5

    .line 346
    and-int/lit8 v4, v4, -0x71

    .line 347
    .line 348
    :cond_1f
    and-int/lit8 v0, v12, 0x4

    .line 349
    .line 350
    if-eqz v0, :cond_20

    .line 351
    .line 352
    shr-int/lit8 v0, v4, 0x3

    .line 353
    .line 354
    and-int/lit8 v0, v0, 0xe

    .line 355
    .line 356
    invoke-static {v5, v6, v1, v0}, Landroidx/compose/material3/ColorSchemeKt;->contentColorFor-ek8zF_U(JLandroidx/compose/runtime/Composer;I)J

    .line 357
    .line 358
    .line 359
    move-result-wide v7

    .line 360
    and-int/lit16 v4, v4, -0x381

    .line 361
    .line 362
    :cond_20
    if-eqz v9, :cond_21

    .line 363
    .line 364
    sget-object v0, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 365
    .line 366
    invoke-virtual {v0}, Landroidx/compose/material3/BottomAppBarDefaults;->getContainerElevation-D9Ej5fM()F

    .line 367
    .line 368
    .line 369
    move-result v0

    .line 370
    move v13, v0

    .line 371
    :cond_21
    if-eqz v14, :cond_22

    .line 372
    .line 373
    sget-object v0, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 374
    .line 375
    invoke-virtual {v0}, Landroidx/compose/material3/BottomAppBarDefaults;->getContentPadding()Landroidx/compose/foundation/layout/PaddingValues;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    move-object v15, v0

    .line 380
    :cond_22
    and-int/lit8 v0, v12, 0x20

    .line 381
    .line 382
    if-eqz v0, :cond_23

    .line 383
    .line 384
    sget-object v0, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 385
    .line 386
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material3/BottomAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    and-int v4, v4, v20

    .line 391
    .line 392
    goto :goto_12

    .line 393
    :cond_23
    move-object/from16 v0, p7

    .line 394
    .line 395
    :goto_12
    if-eqz v17, :cond_24

    .line 396
    .line 397
    move/from16 v17, v4

    .line 398
    .line 399
    move-object v4, v0

    .line 400
    move-object v0, v15

    .line 401
    move-wide v15, v5

    .line 402
    move/from16 v6, v17

    .line 403
    .line 404
    move-wide/from16 v33, v7

    .line 405
    .line 406
    move/from16 v7, v18

    .line 407
    .line 408
    move-wide/from16 v17, v33

    .line 409
    .line 410
    move/from16 v19, v13

    .line 411
    .line 412
    const/4 v5, 0x0

    .line 413
    :goto_13
    const v8, 0x192de775

    .line 414
    .line 415
    .line 416
    goto :goto_14

    .line 417
    :cond_24
    move/from16 v17, v4

    .line 418
    .line 419
    move-object v4, v0

    .line 420
    move-object v0, v15

    .line 421
    move-wide v15, v5

    .line 422
    move/from16 v6, v17

    .line 423
    .line 424
    move-wide/from16 v33, v7

    .line 425
    .line 426
    move/from16 v7, v18

    .line 427
    .line 428
    move-wide/from16 v17, v33

    .line 429
    .line 430
    move-object/from16 v5, p8

    .line 431
    .line 432
    move/from16 v19, v13

    .line 433
    .line 434
    goto :goto_13

    .line 435
    :goto_14
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 436
    .line 437
    .line 438
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 439
    .line 440
    .line 441
    move-result v9

    .line 442
    if-eqz v9, :cond_25

    .line 443
    .line 444
    const/4 v9, -0x1

    .line 445
    const-string v13, "androidx.compose.material3.BottomAppBar (AppBar.kt:867)"

    .line 446
    .line 447
    invoke-static {v8, v6, v9, v13}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 448
    .line 449
    .line 450
    :cond_25
    const v8, 0x531009c9

    .line 451
    .line 452
    .line 453
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 454
    .line 455
    .line 456
    const/high16 v8, 0x380000

    .line 457
    .line 458
    const/4 v9, 0x0

    .line 459
    const/4 v13, 0x1

    .line 460
    if-eqz v5, :cond_2c

    .line 461
    .line 462
    invoke-interface {v5}, Landroidx/compose/material3/BottomAppBarScrollBehavior;->isPinned()Z

    .line 463
    .line 464
    .line 465
    move-result v14

    .line 466
    if-nez v14, :cond_2c

    .line 467
    .line 468
    sget-object v22, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 469
    .line 470
    sget-object v24, Landroidx/compose/foundation/gestures/Orientation;->Vertical:Landroidx/compose/foundation/gestures/Orientation;

    .line 471
    .line 472
    and-int v14, v6, v8

    .line 473
    .line 474
    move/from16 p0, v7

    .line 475
    .line 476
    const/high16 v7, 0x100000

    .line 477
    .line 478
    if-ne v14, v7, :cond_26

    .line 479
    .line 480
    move v7, v13

    .line 481
    :goto_15
    move/from16 p1, v8

    .line 482
    .line 483
    goto :goto_16

    .line 484
    :cond_26
    move v7, v9

    .line 485
    goto :goto_15

    .line 486
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v8

    .line 490
    if-nez v7, :cond_27

    .line 491
    .line 492
    sget-object v7, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 493
    .line 494
    invoke-virtual {v7}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v7

    .line 498
    if-ne v8, v7, :cond_28

    .line 499
    .line 500
    :cond_27
    new-instance v8, Landroidx/compose/material3/AppBarKt$BottomAppBar$appBarDragModifier$1$1;

    .line 501
    .line 502
    invoke-direct {v8, v5}, Landroidx/compose/material3/AppBarKt$BottomAppBar$appBarDragModifier$1$1;-><init>(Landroidx/compose/material3/BottomAppBarScrollBehavior;)V

    .line 503
    .line 504
    .line 505
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 506
    .line 507
    .line 508
    :cond_28
    check-cast v8, Ls9/c;

    .line 509
    .line 510
    invoke-static {v8, v1, v9}, Landroidx/compose/foundation/gestures/DraggableKt;->rememberDraggableState(Ls9/c;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/DraggableState;

    .line 511
    .line 512
    .line 513
    move-result-object v23

    .line 514
    const/high16 v7, 0x100000

    .line 515
    .line 516
    if-ne v14, v7, :cond_29

    .line 517
    .line 518
    move v7, v13

    .line 519
    goto :goto_17

    .line 520
    :cond_29
    move v7, v9

    .line 521
    :goto_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object v8

    .line 525
    if-nez v7, :cond_2a

    .line 526
    .line 527
    sget-object v7, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 528
    .line 529
    invoke-virtual {v7}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v7

    .line 533
    if-ne v8, v7, :cond_2b

    .line 534
    .line 535
    :cond_2a
    new-instance v8, Landroidx/compose/material3/AppBarKt$BottomAppBar$appBarDragModifier$2$1;

    .line 536
    .line 537
    const/4 v7, 0x0

    .line 538
    invoke-direct {v8, v5, v7}, Landroidx/compose/material3/AppBarKt$BottomAppBar$appBarDragModifier$2$1;-><init>(Landroidx/compose/material3/BottomAppBarScrollBehavior;Li9/e;)V

    .line 539
    .line 540
    .line 541
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 542
    .line 543
    .line 544
    :cond_2b
    move-object/from16 v29, v8

    .line 545
    .line 546
    check-cast v29, Ls9/f;

    .line 547
    .line 548
    const/16 v31, 0xbc

    .line 549
    .line 550
    const/16 v32, 0x0

    .line 551
    .line 552
    const/16 v25, 0x0

    .line 553
    .line 554
    const/16 v26, 0x0

    .line 555
    .line 556
    const/16 v27, 0x0

    .line 557
    .line 558
    const/16 v28, 0x0

    .line 559
    .line 560
    const/16 v30, 0x0

    .line 561
    .line 562
    invoke-static/range {v22 .. v32}, Landroidx/compose/foundation/gestures/DraggableKt;->draggable$default(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/DraggableState;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLs9/f;Ls9/f;ZILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 563
    .line 564
    .line 565
    move-result-object v7

    .line 566
    goto :goto_18

    .line 567
    :cond_2c
    move/from16 p0, v7

    .line 568
    .line 569
    move/from16 p1, v8

    .line 570
    .line 571
    sget-object v7, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 572
    .line 573
    :goto_18
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 574
    .line 575
    .line 576
    sget-object v8, Landroidx/compose/material3/tokens/BottomAppBarTokens;->INSTANCE:Landroidx/compose/material3/tokens/BottomAppBarTokens;

    .line 577
    .line 578
    invoke-virtual {v8}, Landroidx/compose/material3/tokens/BottomAppBarTokens;->getContainerShape()Landroidx/compose/material3/tokens/ShapeKeyTokens;

    .line 579
    .line 580
    .line 581
    move-result-object v8

    .line 582
    invoke-static {v8, v1, v2}, Landroidx/compose/material3/ShapesKt;->getValue(Landroidx/compose/material3/tokens/ShapeKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 583
    .line 584
    .line 585
    move-result-object v14

    .line 586
    and-int v2, v6, p1

    .line 587
    .line 588
    const/high16 v8, 0x100000

    .line 589
    .line 590
    if-ne v2, v8, :cond_2d

    .line 591
    .line 592
    move v9, v13

    .line 593
    :cond_2d
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    if-nez v9, :cond_2e

    .line 598
    .line 599
    sget-object v8, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 600
    .line 601
    invoke-virtual {v8}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    move-result-object v8

    .line 605
    if-ne v2, v8, :cond_2f

    .line 606
    .line 607
    :cond_2e
    new-instance v2, Landroidx/compose/material3/AppBarKt$BottomAppBar$5$1;

    .line 608
    .line 609
    invoke-direct {v2, v5}, Landroidx/compose/material3/AppBarKt$BottomAppBar$5$1;-><init>(Landroidx/compose/material3/BottomAppBarScrollBehavior;)V

    .line 610
    .line 611
    .line 612
    invoke-interface {v1, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 613
    .line 614
    .line 615
    :cond_2f
    check-cast v2, Ls9/f;

    .line 616
    .line 617
    invoke-static {v3, v2}, Landroidx/compose/ui/layout/LayoutModifierKt;->layout(Landroidx/compose/ui/Modifier;Ls9/f;)Landroidx/compose/ui/Modifier;

    .line 618
    .line 619
    .line 620
    move-result-object v2

    .line 621
    invoke-interface {v2, v7}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 622
    .line 623
    .line 624
    move-result-object v2

    .line 625
    new-instance v7, Landroidx/compose/material3/AppBarKt$BottomAppBar$6;

    .line 626
    .line 627
    invoke-direct {v7, v4, v0, v10}, Landroidx/compose/material3/AppBarKt$BottomAppBar$6;-><init>(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/foundation/layout/PaddingValues;Ls9/f;)V

    .line 628
    .line 629
    .line 630
    const/16 v8, 0x36

    .line 631
    .line 632
    const v9, 0x4a177dd0    # 2482036.0f

    .line 633
    .line 634
    .line 635
    invoke-static {v9, v13, v7, v1, v8}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 636
    .line 637
    .line 638
    move-result-object v22

    .line 639
    shl-int/lit8 v6, v6, 0x3

    .line 640
    .line 641
    and-int/lit16 v7, v6, 0x380

    .line 642
    .line 643
    or-int v7, v7, p0

    .line 644
    .line 645
    and-int/lit16 v8, v6, 0x1c00

    .line 646
    .line 647
    or-int/2addr v7, v8

    .line 648
    const v8, 0xe000

    .line 649
    .line 650
    .line 651
    and-int/2addr v6, v8

    .line 652
    or-int v24, v7, v6

    .line 653
    .line 654
    const/16 v25, 0x60

    .line 655
    .line 656
    const/16 v20, 0x0

    .line 657
    .line 658
    const/16 v21, 0x0

    .line 659
    .line 660
    move-object/from16 v23, v1

    .line 661
    .line 662
    move-object v13, v2

    .line 663
    invoke-static/range {v13 .. v25}, Landroidx/compose/material3/SurfaceKt;->Surface-T9BRK9s(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 664
    .line 665
    .line 666
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 667
    .line 668
    .line 669
    move-result v1

    .line 670
    if-eqz v1, :cond_30

    .line 671
    .line 672
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 673
    .line 674
    .line 675
    :cond_30
    move-object v7, v0

    .line 676
    move-object v1, v3

    .line 677
    move-object v8, v4

    .line 678
    move-object v9, v5

    .line 679
    move-wide v2, v15

    .line 680
    move-wide/from16 v4, v17

    .line 681
    .line 682
    move/from16 v6, v19

    .line 683
    .line 684
    :goto_19
    invoke-interface/range {v23 .. v23}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 685
    .line 686
    .line 687
    move-result-object v13

    .line 688
    if-eqz v13, :cond_31

    .line 689
    .line 690
    new-instance v0, Landroidx/compose/material3/AppBarKt$BottomAppBar$7;

    .line 691
    .line 692
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/AppBarKt$BottomAppBar$7;-><init>(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/BottomAppBarScrollBehavior;Ls9/f;II)V

    .line 693
    .line 694
    .line 695
    invoke-interface {v13, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 696
    .line 697
    .line 698
    :cond_31
    return-void
.end method

.method public static final BottomAppBar-qhFBPw4(Ls9/f;Landroidx/compose/ui/Modifier;Ls9/e;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/BottomAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
    .locals 27
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/f;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "JJF",
            "Landroidx/compose/foundation/layout/PaddingValues;",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/material3/BottomAppBarScrollBehavior;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v12, p12

    .line 4
    .line 5
    move/from16 v13, p13

    .line 6
    .line 7
    const v0, -0x3e46f2ff

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p11

    .line 11
    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v3, v13, 0x1

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    or-int/lit8 v3, v12, 0x6

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v3, v12, 0x6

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
    or-int/2addr v3, v12

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v3, v12

    .line 39
    :goto_1
    and-int/lit8 v4, v13, 0x2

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
    and-int/lit8 v5, v12, 0x30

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
    and-int/lit8 v6, v13, 0x4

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
    and-int/lit16 v7, v12, 0x180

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
    and-int/lit16 v8, v12, 0xc00

    .line 94
    .line 95
    if-nez v8, :cond_b

    .line 96
    .line 97
    and-int/lit8 v8, v13, 0x8

    .line 98
    .line 99
    if-nez v8, :cond_9

    .line 100
    .line 101
    move-wide/from16 v8, p3

    .line 102
    .line 103
    invoke-interface {v2, v8, v9}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    if-eqz v10, :cond_a

    .line 108
    .line 109
    const/16 v10, 0x800

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_9
    move-wide/from16 v8, p3

    .line 113
    .line 114
    :cond_a
    const/16 v10, 0x400

    .line 115
    .line 116
    :goto_6
    or-int/2addr v3, v10

    .line 117
    goto :goto_7

    .line 118
    :cond_b
    move-wide/from16 v8, p3

    .line 119
    .line 120
    :goto_7
    and-int/lit16 v10, v12, 0x6000

    .line 121
    .line 122
    if-nez v10, :cond_e

    .line 123
    .line 124
    and-int/lit8 v10, v13, 0x10

    .line 125
    .line 126
    if-nez v10, :cond_c

    .line 127
    .line 128
    move-wide/from16 v10, p5

    .line 129
    .line 130
    invoke-interface {v2, v10, v11}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 131
    .line 132
    .line 133
    move-result v14

    .line 134
    if-eqz v14, :cond_d

    .line 135
    .line 136
    const/16 v14, 0x4000

    .line 137
    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-wide/from16 v10, p5

    .line 140
    .line 141
    :cond_d
    const/16 v14, 0x2000

    .line 142
    .line 143
    :goto_8
    or-int/2addr v3, v14

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-wide/from16 v10, p5

    .line 146
    .line 147
    :goto_9
    and-int/lit8 v14, v13, 0x20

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
    move/from16 v15, p7

    .line 155
    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v15, v12

    .line 158
    if-nez v15, :cond_f

    .line 159
    .line 160
    move/from16 v15, p7

    .line 161
    .line 162
    invoke-interface {v2, v15}, Landroidx/compose/runtime/Composer;->changed(F)Z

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
    and-int/lit8 v16, v13, 0x40

    .line 176
    .line 177
    const/high16 v17, 0x180000

    .line 178
    .line 179
    if-eqz v16, :cond_12

    .line 180
    .line 181
    or-int v3, v3, v17

    .line 182
    .line 183
    move-object/from16 v0, p8

    .line 184
    .line 185
    goto :goto_d

    .line 186
    :cond_12
    and-int v17, v12, v17

    .line 187
    .line 188
    move-object/from16 v0, p8

    .line 189
    .line 190
    if-nez v17, :cond_14

    .line 191
    .line 192
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v18

    .line 196
    if-eqz v18, :cond_13

    .line 197
    .line 198
    const/high16 v18, 0x100000

    .line 199
    .line 200
    goto :goto_c

    .line 201
    :cond_13
    const/high16 v18, 0x80000

    .line 202
    .line 203
    :goto_c
    or-int v3, v3, v18

    .line 204
    .line 205
    :cond_14
    :goto_d
    const/high16 v18, 0xc00000

    .line 206
    .line 207
    and-int v19, v12, v18

    .line 208
    .line 209
    if-nez v19, :cond_17

    .line 210
    .line 211
    and-int/lit16 v0, v13, 0x80

    .line 212
    .line 213
    if-nez v0, :cond_15

    .line 214
    .line 215
    move-object/from16 v0, p9

    .line 216
    .line 217
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v19

    .line 221
    if-eqz v19, :cond_16

    .line 222
    .line 223
    const/high16 v19, 0x800000

    .line 224
    .line 225
    goto :goto_e

    .line 226
    :cond_15
    move-object/from16 v0, p9

    .line 227
    .line 228
    :cond_16
    const/high16 v19, 0x400000

    .line 229
    .line 230
    :goto_e
    or-int v3, v3, v19

    .line 231
    .line 232
    goto :goto_f

    .line 233
    :cond_17
    move-object/from16 v0, p9

    .line 234
    .line 235
    :goto_f
    and-int/lit16 v0, v13, 0x100

    .line 236
    .line 237
    const/high16 v19, 0x6000000

    .line 238
    .line 239
    if-eqz v0, :cond_19

    .line 240
    .line 241
    or-int v3, v3, v19

    .line 242
    .line 243
    :cond_18
    move/from16 v19, v0

    .line 244
    .line 245
    move-object/from16 v0, p10

    .line 246
    .line 247
    goto :goto_11

    .line 248
    :cond_19
    and-int v19, v12, v19

    .line 249
    .line 250
    if-nez v19, :cond_18

    .line 251
    .line 252
    move/from16 v19, v0

    .line 253
    .line 254
    move-object/from16 v0, p10

    .line 255
    .line 256
    invoke-interface {v2, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v20

    .line 260
    if-eqz v20, :cond_1a

    .line 261
    .line 262
    const/high16 v20, 0x4000000

    .line 263
    .line 264
    goto :goto_10

    .line 265
    :cond_1a
    const/high16 v20, 0x2000000

    .line 266
    .line 267
    :goto_10
    or-int v3, v3, v20

    .line 268
    .line 269
    :goto_11
    const v20, 0x2492493

    .line 270
    .line 271
    .line 272
    and-int v0, v3, v20

    .line 273
    .line 274
    move/from16 p11, v4

    .line 275
    .line 276
    const v4, 0x2492492

    .line 277
    .line 278
    .line 279
    if-ne v0, v4, :cond_1c

    .line 280
    .line 281
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-nez v0, :cond_1b

    .line 286
    .line 287
    goto :goto_12

    .line 288
    :cond_1b
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 289
    .line 290
    .line 291
    move-object/from16 v24, v2

    .line 292
    .line 293
    move-object v2, v5

    .line 294
    move-object v3, v7

    .line 295
    move-wide v4, v8

    .line 296
    move-wide v6, v10

    .line 297
    move v8, v15

    .line 298
    move-object/from16 v9, p8

    .line 299
    .line 300
    move-object/from16 v10, p9

    .line 301
    .line 302
    move-object/from16 v11, p10

    .line 303
    .line 304
    goto/16 :goto_19

    .line 305
    .line 306
    :cond_1c
    :goto_12
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 307
    .line 308
    .line 309
    and-int/lit8 v0, v12, 0x1

    .line 310
    .line 311
    const v20, -0xe001

    .line 312
    .line 313
    .line 314
    const v21, -0x1c00001

    .line 315
    .line 316
    .line 317
    const/4 v4, 0x6

    .line 318
    if-eqz v0, :cond_21

    .line 319
    .line 320
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    if-eqz v0, :cond_1d

    .line 325
    .line 326
    goto :goto_13

    .line 327
    :cond_1d
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 328
    .line 329
    .line 330
    and-int/lit8 v0, v13, 0x8

    .line 331
    .line 332
    if-eqz v0, :cond_1e

    .line 333
    .line 334
    and-int/lit16 v3, v3, -0x1c01

    .line 335
    .line 336
    :cond_1e
    and-int/lit8 v0, v13, 0x10

    .line 337
    .line 338
    if-eqz v0, :cond_1f

    .line 339
    .line 340
    and-int v3, v3, v20

    .line 341
    .line 342
    :cond_1f
    and-int/lit16 v0, v13, 0x80

    .line 343
    .line 344
    if-eqz v0, :cond_20

    .line 345
    .line 346
    and-int v3, v3, v21

    .line 347
    .line 348
    :cond_20
    move-object/from16 v20, p8

    .line 349
    .line 350
    move-object/from16 v21, p9

    .line 351
    .line 352
    move-object/from16 v22, p10

    .line 353
    .line 354
    move-object v14, v5

    .line 355
    move/from16 v19, v15

    .line 356
    .line 357
    move/from16 v0, v18

    .line 358
    .line 359
    const v5, -0x3e46f2ff

    .line 360
    .line 361
    .line 362
    move-wide v15, v8

    .line 363
    move-wide/from16 v17, v10

    .line 364
    .line 365
    goto/16 :goto_18

    .line 366
    .line 367
    :cond_21
    :goto_13
    if-eqz p11, :cond_22

    .line 368
    .line 369
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 370
    .line 371
    move-object v5, v0

    .line 372
    :cond_22
    const/4 v0, 0x0

    .line 373
    if-eqz v6, :cond_23

    .line 374
    .line 375
    move-object v7, v0

    .line 376
    :cond_23
    and-int/lit8 v6, v13, 0x8

    .line 377
    .line 378
    if-eqz v6, :cond_24

    .line 379
    .line 380
    sget-object v6, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 381
    .line 382
    invoke-virtual {v6, v2, v4}, Landroidx/compose/material3/BottomAppBarDefaults;->getContainerColor(Landroidx/compose/runtime/Composer;I)J

    .line 383
    .line 384
    .line 385
    move-result-wide v8

    .line 386
    and-int/lit16 v3, v3, -0x1c01

    .line 387
    .line 388
    :cond_24
    and-int/lit8 v6, v13, 0x10

    .line 389
    .line 390
    if-eqz v6, :cond_25

    .line 391
    .line 392
    shr-int/lit8 v6, v3, 0x9

    .line 393
    .line 394
    and-int/lit8 v6, v6, 0xe

    .line 395
    .line 396
    invoke-static {v8, v9, v2, v6}, Landroidx/compose/material3/ColorSchemeKt;->contentColorFor-ek8zF_U(JLandroidx/compose/runtime/Composer;I)J

    .line 397
    .line 398
    .line 399
    move-result-wide v10

    .line 400
    and-int v3, v3, v20

    .line 401
    .line 402
    :cond_25
    if-eqz v14, :cond_26

    .line 403
    .line 404
    sget-object v6, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 405
    .line 406
    invoke-virtual {v6}, Landroidx/compose/material3/BottomAppBarDefaults;->getContainerElevation-D9Ej5fM()F

    .line 407
    .line 408
    .line 409
    move-result v6

    .line 410
    goto :goto_14

    .line 411
    :cond_26
    move v6, v15

    .line 412
    :goto_14
    if-eqz v16, :cond_27

    .line 413
    .line 414
    sget-object v14, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 415
    .line 416
    invoke-virtual {v14}, Landroidx/compose/material3/BottomAppBarDefaults;->getContentPadding()Landroidx/compose/foundation/layout/PaddingValues;

    .line 417
    .line 418
    .line 419
    move-result-object v14

    .line 420
    goto :goto_15

    .line 421
    :cond_27
    move-object/from16 v14, p8

    .line 422
    .line 423
    :goto_15
    and-int/lit16 v15, v13, 0x80

    .line 424
    .line 425
    if-eqz v15, :cond_28

    .line 426
    .line 427
    sget-object v15, Landroidx/compose/material3/BottomAppBarDefaults;->INSTANCE:Landroidx/compose/material3/BottomAppBarDefaults;

    .line 428
    .line 429
    invoke-virtual {v15, v2, v4}, Landroidx/compose/material3/BottomAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 430
    .line 431
    .line 432
    move-result-object v15

    .line 433
    and-int v3, v3, v21

    .line 434
    .line 435
    goto :goto_16

    .line 436
    :cond_28
    move-object/from16 v15, p9

    .line 437
    .line 438
    :goto_16
    if-eqz v19, :cond_29

    .line 439
    .line 440
    move-object/from16 v22, v0

    .line 441
    .line 442
    :goto_17
    move/from16 v19, v6

    .line 443
    .line 444
    move-object/from16 v20, v14

    .line 445
    .line 446
    move-object/from16 v21, v15

    .line 447
    .line 448
    move/from16 v0, v18

    .line 449
    .line 450
    move-object v14, v5

    .line 451
    move-wide v15, v8

    .line 452
    move-wide/from16 v17, v10

    .line 453
    .line 454
    const v5, -0x3e46f2ff

    .line 455
    .line 456
    .line 457
    goto :goto_18

    .line 458
    :cond_29
    move-object/from16 v22, p10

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
    move-result v6

    .line 468
    if-eqz v6, :cond_2a

    .line 469
    .line 470
    const/4 v6, -0x1

    .line 471
    const-string v8, "androidx.compose.material3.BottomAppBar (AppBar.kt:750)"

    .line 472
    .line 473
    invoke-static {v5, v3, v6, v8}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 474
    .line 475
    .line 476
    :cond_2a
    new-instance v5, Landroidx/compose/material3/AppBarKt$BottomAppBar$2;

    .line 477
    .line 478
    invoke-direct {v5, v1, v7}, Landroidx/compose/material3/AppBarKt$BottomAppBar$2;-><init>(Ls9/f;Ls9/e;)V

    .line 479
    .line 480
    .line 481
    const/16 v6, 0x36

    .line 482
    .line 483
    const v8, 0x5d5d49fa

    .line 484
    .line 485
    .line 486
    const/4 v9, 0x1

    .line 487
    invoke-static {v8, v9, v5, v2, v6}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 488
    .line 489
    .line 490
    move-result-object v23

    .line 491
    shr-int/lit8 v5, v3, 0x3

    .line 492
    .line 493
    and-int/lit8 v5, v5, 0xe

    .line 494
    .line 495
    or-int/2addr v0, v5

    .line 496
    shr-int/2addr v3, v4

    .line 497
    and-int/lit8 v4, v3, 0x70

    .line 498
    .line 499
    or-int/2addr v0, v4

    .line 500
    and-int/lit16 v4, v3, 0x380

    .line 501
    .line 502
    or-int/2addr v0, v4

    .line 503
    and-int/lit16 v4, v3, 0x1c00

    .line 504
    .line 505
    or-int/2addr v0, v4

    .line 506
    const v4, 0xe000

    .line 507
    .line 508
    .line 509
    and-int/2addr v4, v3

    .line 510
    or-int/2addr v0, v4

    .line 511
    const/high16 v4, 0x70000

    .line 512
    .line 513
    and-int/2addr v4, v3

    .line 514
    or-int/2addr v0, v4

    .line 515
    const/high16 v4, 0x380000

    .line 516
    .line 517
    and-int/2addr v3, v4

    .line 518
    or-int v25, v0, v3

    .line 519
    .line 520
    const/16 v26, 0x0

    .line 521
    .line 522
    move-object/from16 v24, v2

    .line 523
    .line 524
    invoke-static/range {v14 .. v26}, Landroidx/compose/material3/AppBarKt;->BottomAppBar-e-3WI5M(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/BottomAppBarScrollBehavior;Ls9/f;Landroidx/compose/runtime/Composer;II)V

    .line 525
    .line 526
    .line 527
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 528
    .line 529
    .line 530
    move-result v0

    .line 531
    if-eqz v0, :cond_2b

    .line 532
    .line 533
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 534
    .line 535
    .line 536
    :cond_2b
    move-object v3, v7

    .line 537
    move-object v2, v14

    .line 538
    move-wide v4, v15

    .line 539
    move-wide/from16 v6, v17

    .line 540
    .line 541
    move/from16 v8, v19

    .line 542
    .line 543
    move-object/from16 v9, v20

    .line 544
    .line 545
    move-object/from16 v10, v21

    .line 546
    .line 547
    move-object/from16 v11, v22

    .line 548
    .line 549
    :goto_19
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 550
    .line 551
    .line 552
    move-result-object v14

    .line 553
    if-eqz v14, :cond_2c

    .line 554
    .line 555
    new-instance v0, Landroidx/compose/material3/AppBarKt$BottomAppBar$3;

    .line 556
    .line 557
    invoke-direct/range {v0 .. v13}, Landroidx/compose/material3/AppBarKt$BottomAppBar$3;-><init>(Ls9/f;Landroidx/compose/ui/Modifier;Ls9/e;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/BottomAppBarScrollBehavior;II)V

    .line 558
    .line 559
    .line 560
    invoke-interface {v14, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 561
    .line 562
    .line 563
    :cond_2c
    return-void
.end method

.method public static final BottomAppBarState(FFF)Landroidx/compose/material3/BottomAppBarState;
    .locals 1
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .line 1
    new-instance v0, Landroidx/compose/material3/BottomAppBarStateImpl;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/material3/BottomAppBarStateImpl;-><init>(FFF)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final synthetic CenterAlignedTopAppBar(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
    .locals 20
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Ld9/e;
    .end annotation

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const v0, -0x7f82ebbc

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
    move-object/from16 v9, p0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 22
    .line 23
    move-object/from16 v9, p0

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    if-eqz v3, :cond_4

    .line 42
    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 44
    .line 45
    :cond_3
    move-object/from16 v4, p1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 49
    .line 50
    if-nez v4, :cond_3

    .line 51
    .line 52
    move-object/from16 v4, p1

    .line 53
    .line 54
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_5

    .line 59
    .line 60
    const/16 v5, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v5, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v2, v5

    .line 66
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 67
    .line 68
    if-eqz v5, :cond_7

    .line 69
    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 71
    .line 72
    :cond_6
    move-object/from16 v6, p2

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 76
    .line 77
    if-nez v6, :cond_6

    .line 78
    .line 79
    move-object/from16 v6, p2

    .line 80
    .line 81
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_8

    .line 86
    .line 87
    const/16 v7, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v7, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v2, v7

    .line 93
    :goto_5
    and-int/lit8 v7, p9, 0x8

    .line 94
    .line 95
    if-eqz v7, :cond_a

    .line 96
    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 98
    .line 99
    :cond_9
    move-object/from16 v10, p3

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
    move-object/from16 v10, p3

    .line 107
    .line 108
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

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
    const/high16 v12, 0x30000

    .line 148
    .line 149
    and-int/2addr v12, v8

    .line 150
    if-nez v12, :cond_11

    .line 151
    .line 152
    and-int/lit8 v12, p9, 0x20

    .line 153
    .line 154
    if-nez v12, :cond_f

    .line 155
    .line 156
    move-object/from16 v12, p5

    .line 157
    .line 158
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v13

    .line 162
    if-eqz v13, :cond_10

    .line 163
    .line 164
    const/high16 v13, 0x20000

    .line 165
    .line 166
    goto :goto_a

    .line 167
    :cond_f
    move-object/from16 v12, p5

    .line 168
    .line 169
    :cond_10
    const/high16 v13, 0x10000

    .line 170
    .line 171
    :goto_a
    or-int/2addr v2, v13

    .line 172
    goto :goto_b

    .line 173
    :cond_11
    move-object/from16 v12, p5

    .line 174
    .line 175
    :goto_b
    and-int/lit8 v13, p9, 0x40

    .line 176
    .line 177
    const/high16 v14, 0x180000

    .line 178
    .line 179
    if-eqz v13, :cond_13

    .line 180
    .line 181
    or-int/2addr v2, v14

    .line 182
    :cond_12
    move-object/from16 v14, p6

    .line 183
    .line 184
    goto :goto_d

    .line 185
    :cond_13
    and-int/2addr v14, v8

    .line 186
    if-nez v14, :cond_12

    .line 187
    .line 188
    move-object/from16 v14, p6

    .line 189
    .line 190
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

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
    move-object/from16 v17, v1

    .line 222
    .line 223
    move-object v2, v4

    .line 224
    move-object v3, v6

    .line 225
    move-object v4, v10

    .line 226
    move-object v5, v11

    .line 227
    move-object v6, v12

    .line 228
    move-object v7, v14

    .line 229
    goto/16 :goto_13

    .line 230
    .line 231
    :cond_16
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 232
    .line 233
    .line 234
    and-int/lit8 v0, v8, 0x1

    .line 235
    .line 236
    const v15, -0x70001

    .line 237
    .line 238
    .line 239
    const v17, -0xe001

    .line 240
    .line 241
    .line 242
    if-eqz v0, :cond_1a

    .line 243
    .line 244
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    if-eqz v0, :cond_17

    .line 249
    .line 250
    goto :goto_f

    .line 251
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 252
    .line 253
    .line 254
    and-int/lit8 v0, p9, 0x10

    .line 255
    .line 256
    if-eqz v0, :cond_18

    .line 257
    .line 258
    and-int v2, v2, v17

    .line 259
    .line 260
    :cond_18
    and-int/lit8 v0, p9, 0x20

    .line 261
    .line 262
    if-eqz v0, :cond_19

    .line 263
    .line 264
    and-int/2addr v2, v15

    .line 265
    :cond_19
    move-object v15, v12

    .line 266
    move-object/from16 v16, v14

    .line 267
    .line 268
    const v0, -0x7f82ebbc

    .line 269
    .line 270
    .line 271
    move-object v12, v10

    .line 272
    move-object v14, v11

    .line 273
    move-object v10, v4

    .line 274
    move-object v11, v6

    .line 275
    goto :goto_12

    .line 276
    :cond_1a
    :goto_f
    if-eqz v3, :cond_1b

    .line 277
    .line 278
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 279
    .line 280
    goto :goto_10

    .line 281
    :cond_1b
    move-object v0, v4

    .line 282
    :goto_10
    if-eqz v5, :cond_1c

    .line 283
    .line 284
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 285
    .line 286
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-5$material3_release()Ls9/e;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    move-object v6, v3

    .line 291
    :cond_1c
    if-eqz v7, :cond_1d

    .line 292
    .line 293
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 294
    .line 295
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-6$material3_release()Ls9/f;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    move-object v10, v3

    .line 300
    :cond_1d
    and-int/lit8 v3, p9, 0x10

    .line 301
    .line 302
    const/4 v4, 0x6

    .line 303
    if-eqz v3, :cond_1e

    .line 304
    .line 305
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 306
    .line 307
    invoke-virtual {v3, v1, v4}, Landroidx/compose/material3/TopAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    and-int v2, v2, v17

    .line 312
    .line 313
    move-object v11, v3

    .line 314
    :cond_1e
    and-int/lit8 v3, p9, 0x20

    .line 315
    .line 316
    if-eqz v3, :cond_1f

    .line 317
    .line 318
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 319
    .line 320
    invoke-virtual {v3, v1, v4}, Landroidx/compose/material3/TopAppBarDefaults;->centerAlignedTopAppBarColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    and-int/2addr v2, v15

    .line 325
    move-object v12, v3

    .line 326
    :cond_1f
    if-eqz v13, :cond_20

    .line 327
    .line 328
    const/4 v3, 0x0

    .line 329
    move-object/from16 v16, v3

    .line 330
    .line 331
    move-object v14, v11

    .line 332
    move-object v15, v12

    .line 333
    move-object v11, v6

    .line 334
    move-object v12, v10

    .line 335
    move-object v10, v0

    .line 336
    :goto_11
    const v0, -0x7f82ebbc

    .line 337
    .line 338
    .line 339
    goto :goto_12

    .line 340
    :cond_20
    move-object v15, v12

    .line 341
    move-object/from16 v16, v14

    .line 342
    .line 343
    move-object v12, v10

    .line 344
    move-object v14, v11

    .line 345
    move-object v10, v0

    .line 346
    move-object v11, v6

    .line 347
    goto :goto_11

    .line 348
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 349
    .line 350
    .line 351
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 352
    .line 353
    .line 354
    move-result v3

    .line 355
    if-eqz v3, :cond_21

    .line 356
    .line 357
    const/4 v3, -0x1

    .line 358
    const-string v4, "androidx.compose.material3.CenterAlignedTopAppBar (AppBar.kt:273)"

    .line 359
    .line 360
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 361
    .line 362
    .line 363
    :cond_21
    sget-object v0, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 364
    .line 365
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarDefaults;->getTopAppBarExpandedHeight-D9Ej5fM()F

    .line 366
    .line 367
    .line 368
    move-result v13

    .line 369
    and-int/lit8 v0, v2, 0xe

    .line 370
    .line 371
    or-int/lit16 v0, v0, 0x6000

    .line 372
    .line 373
    and-int/lit8 v3, v2, 0x70

    .line 374
    .line 375
    or-int/2addr v0, v3

    .line 376
    and-int/lit16 v3, v2, 0x380

    .line 377
    .line 378
    or-int/2addr v0, v3

    .line 379
    and-int/lit16 v3, v2, 0x1c00

    .line 380
    .line 381
    or-int/2addr v0, v3

    .line 382
    shl-int/lit8 v2, v2, 0x3

    .line 383
    .line 384
    const/high16 v3, 0x70000

    .line 385
    .line 386
    and-int/2addr v3, v2

    .line 387
    or-int/2addr v0, v3

    .line 388
    const/high16 v3, 0x380000

    .line 389
    .line 390
    and-int/2addr v3, v2

    .line 391
    or-int/2addr v0, v3

    .line 392
    const/high16 v3, 0x1c00000

    .line 393
    .line 394
    and-int/2addr v2, v3

    .line 395
    or-int v18, v0, v2

    .line 396
    .line 397
    const/16 v19, 0x0

    .line 398
    .line 399
    move-object/from16 v17, v1

    .line 400
    .line 401
    invoke-static/range {v9 .. v19}, Landroidx/compose/material3/AppBarKt;->CenterAlignedTopAppBar-GHTll3U(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V

    .line 402
    .line 403
    .line 404
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    if-eqz v0, :cond_22

    .line 409
    .line 410
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 411
    .line 412
    .line 413
    :cond_22
    move-object v2, v10

    .line 414
    move-object v3, v11

    .line 415
    move-object v4, v12

    .line 416
    move-object v5, v14

    .line 417
    move-object v6, v15

    .line 418
    move-object/from16 v7, v16

    .line 419
    .line 420
    :goto_13
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 421
    .line 422
    .line 423
    move-result-object v10

    .line 424
    if-eqz v10, :cond_23

    .line 425
    .line 426
    new-instance v0, Landroidx/compose/material3/AppBarKt$CenterAlignedTopAppBar$1;

    .line 427
    .line 428
    move-object/from16 v1, p0

    .line 429
    .line 430
    move/from16 v9, p9

    .line 431
    .line 432
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/AppBarKt$CenterAlignedTopAppBar$1;-><init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V

    .line 433
    .line 434
    .line 435
    invoke-interface {v10, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 436
    .line 437
    .line 438
    :cond_23
    return-void
.end method

.method public static final CenterAlignedTopAppBar-GHTll3U(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
    .locals 24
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
            "Ls9/e;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/f;",
            "F",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/material3/TopAppBarColors;",
            "Landroidx/compose/material3/TopAppBarScrollBehavior;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v9, p9

    .line 2
    .line 3
    move/from16 v10, p10

    .line 4
    .line 5
    const v0, 0x74683b90

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p8

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v2, v9, 0x6

    .line 19
    .line 20
    move-object/from16 v12, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v9, 0x6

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
    or-int/2addr v2, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v9

    .line 41
    :goto_1
    and-int/lit8 v3, v10, 0x2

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
    and-int/lit8 v4, v9, 0x30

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
    and-int/lit8 v5, v10, 0x4

    .line 69
    .line 70
    if-eqz v5, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v6, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v9, 0x180

    .line 78
    .line 79
    if-nez v6, :cond_6

    .line 80
    .line 81
    move-object/from16 v6, p2

    .line 82
    .line 83
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_8

    .line 88
    .line 89
    const/16 v7, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v7, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v7

    .line 95
    :goto_5
    and-int/lit8 v7, v10, 0x8

    .line 96
    .line 97
    if-eqz v7, :cond_a

    .line 98
    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 100
    .line 101
    :cond_9
    move-object/from16 v8, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v8, v9, 0xc00

    .line 105
    .line 106
    if-nez v8, :cond_9

    .line 107
    .line 108
    move-object/from16 v8, p3

    .line 109
    .line 110
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v11

    .line 122
    :goto_7
    and-int/lit8 v11, v10, 0x10

    .line 123
    .line 124
    if-eqz v11, :cond_d

    .line 125
    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 127
    .line 128
    :cond_c
    move/from16 v13, p4

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v13, v9, 0x6000

    .line 132
    .line 133
    if-nez v13, :cond_c

    .line 134
    .line 135
    move/from16 v13, p4

    .line 136
    .line 137
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 138
    .line 139
    .line 140
    move-result v14

    .line 141
    if-eqz v14, :cond_e

    .line 142
    .line 143
    const/16 v14, 0x4000

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v14, 0x2000

    .line 147
    .line 148
    :goto_8
    or-int/2addr v2, v14

    .line 149
    :goto_9
    const/high16 v14, 0x30000

    .line 150
    .line 151
    and-int/2addr v14, v9

    .line 152
    if-nez v14, :cond_11

    .line 153
    .line 154
    and-int/lit8 v14, v10, 0x20

    .line 155
    .line 156
    if-nez v14, :cond_f

    .line 157
    .line 158
    move-object/from16 v14, p5

    .line 159
    .line 160
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v15

    .line 164
    if-eqz v15, :cond_10

    .line 165
    .line 166
    const/high16 v15, 0x20000

    .line 167
    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move-object/from16 v14, p5

    .line 170
    .line 171
    :cond_10
    const/high16 v15, 0x10000

    .line 172
    .line 173
    :goto_a
    or-int/2addr v2, v15

    .line 174
    goto :goto_b

    .line 175
    :cond_11
    move-object/from16 v14, p5

    .line 176
    .line 177
    :goto_b
    const/high16 v15, 0x180000

    .line 178
    .line 179
    and-int/2addr v15, v9

    .line 180
    if-nez v15, :cond_14

    .line 181
    .line 182
    and-int/lit8 v15, v10, 0x40

    .line 183
    .line 184
    if-nez v15, :cond_12

    .line 185
    .line 186
    move-object/from16 v15, p6

    .line 187
    .line 188
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v16

    .line 192
    if-eqz v16, :cond_13

    .line 193
    .line 194
    const/high16 v16, 0x100000

    .line 195
    .line 196
    goto :goto_c

    .line 197
    :cond_12
    move-object/from16 v15, p6

    .line 198
    .line 199
    :cond_13
    const/high16 v16, 0x80000

    .line 200
    .line 201
    :goto_c
    or-int v2, v2, v16

    .line 202
    .line 203
    goto :goto_d

    .line 204
    :cond_14
    move-object/from16 v15, p6

    .line 205
    .line 206
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 207
    .line 208
    const/high16 v17, 0xc00000

    .line 209
    .line 210
    if-eqz v0, :cond_16

    .line 211
    .line 212
    or-int v2, v2, v17

    .line 213
    .line 214
    :cond_15
    move/from16 v17, v0

    .line 215
    .line 216
    move-object/from16 v0, p7

    .line 217
    .line 218
    goto :goto_f

    .line 219
    :cond_16
    and-int v17, v9, v17

    .line 220
    .line 221
    if-nez v17, :cond_15

    .line 222
    .line 223
    move/from16 v17, v0

    .line 224
    .line 225
    move-object/from16 v0, p7

    .line 226
    .line 227
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v18

    .line 231
    if-eqz v18, :cond_17

    .line 232
    .line 233
    const/high16 v18, 0x800000

    .line 234
    .line 235
    goto :goto_e

    .line 236
    :cond_17
    const/high16 v18, 0x400000

    .line 237
    .line 238
    :goto_e
    or-int v2, v2, v18

    .line 239
    .line 240
    :goto_f
    const v18, 0x492493

    .line 241
    .line 242
    .line 243
    and-int v0, v2, v18

    .line 244
    .line 245
    move/from16 p8, v2

    .line 246
    .line 247
    const v2, 0x492492

    .line 248
    .line 249
    .line 250
    if-ne v0, v2, :cond_19

    .line 251
    .line 252
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-nez v0, :cond_18

    .line 257
    .line 258
    goto :goto_10

    .line 259
    :cond_18
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 260
    .line 261
    .line 262
    move-object/from16 v21, v1

    .line 263
    .line 264
    move-object v2, v4

    .line 265
    move-object v3, v6

    .line 266
    move-object v4, v8

    .line 267
    move v5, v13

    .line 268
    move-object v6, v14

    .line 269
    move-object v7, v15

    .line 270
    move-object/from16 v8, p7

    .line 271
    .line 272
    goto/16 :goto_19

    .line 273
    .line 274
    :cond_19
    :goto_10
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 275
    .line 276
    .line 277
    and-int/lit8 v0, v9, 0x1

    .line 278
    .line 279
    const v18, -0x70001

    .line 280
    .line 281
    .line 282
    const v19, -0x380001

    .line 283
    .line 284
    .line 285
    const/4 v2, 0x6

    .line 286
    if-eqz v0, :cond_1d

    .line 287
    .line 288
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-eqz v0, :cond_1a

    .line 293
    .line 294
    goto :goto_12

    .line 295
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 296
    .line 297
    .line 298
    and-int/lit8 v0, v10, 0x20

    .line 299
    .line 300
    if-eqz v0, :cond_1b

    .line 301
    .line 302
    and-int v0, p8, v18

    .line 303
    .line 304
    goto :goto_11

    .line 305
    :cond_1b
    move/from16 v0, p8

    .line 306
    .line 307
    :goto_11
    and-int/lit8 v3, v10, 0x40

    .line 308
    .line 309
    if-eqz v3, :cond_1c

    .line 310
    .line 311
    and-int v0, v0, v19

    .line 312
    .line 313
    :cond_1c
    move-object/from16 v20, p7

    .line 314
    .line 315
    move-object v11, v4

    .line 316
    move-object/from16 v16, v8

    .line 317
    .line 318
    move-object/from16 v18, v14

    .line 319
    .line 320
    move-object/from16 v19, v15

    .line 321
    .line 322
    const v3, 0x74683b90

    .line 323
    .line 324
    .line 325
    move v4, v0

    .line 326
    move-object v15, v6

    .line 327
    move v0, v13

    .line 328
    goto/16 :goto_16

    .line 329
    .line 330
    :cond_1d
    :goto_12
    if-eqz v3, :cond_1e

    .line 331
    .line 332
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 333
    .line 334
    goto :goto_13

    .line 335
    :cond_1e
    move-object v0, v4

    .line 336
    :goto_13
    if-eqz v5, :cond_1f

    .line 337
    .line 338
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 339
    .line 340
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-7$material3_release()Ls9/e;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    move-object v6, v3

    .line 345
    :cond_1f
    if-eqz v7, :cond_20

    .line 346
    .line 347
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 348
    .line 349
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-8$material3_release()Ls9/f;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    move-object v8, v3

    .line 354
    :cond_20
    if-eqz v11, :cond_21

    .line 355
    .line 356
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 357
    .line 358
    invoke-virtual {v3}, Landroidx/compose/material3/TopAppBarDefaults;->getTopAppBarExpandedHeight-D9Ej5fM()F

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    move v13, v3

    .line 363
    :cond_21
    and-int/lit8 v3, v10, 0x20

    .line 364
    .line 365
    if-eqz v3, :cond_22

    .line 366
    .line 367
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 368
    .line 369
    invoke-virtual {v3, v1, v2}, Landroidx/compose/material3/TopAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    and-int v4, p8, v18

    .line 374
    .line 375
    move-object v14, v3

    .line 376
    goto :goto_14

    .line 377
    :cond_22
    move/from16 v4, p8

    .line 378
    .line 379
    :goto_14
    and-int/lit8 v3, v10, 0x40

    .line 380
    .line 381
    if-eqz v3, :cond_23

    .line 382
    .line 383
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 384
    .line 385
    invoke-virtual {v3, v1, v2}, Landroidx/compose/material3/TopAppBarDefaults;->centerAlignedTopAppBarColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    and-int v4, v4, v19

    .line 390
    .line 391
    move-object v15, v3

    .line 392
    :cond_23
    if-eqz v17, :cond_24

    .line 393
    .line 394
    const/4 v3, 0x0

    .line 395
    move-object v11, v0

    .line 396
    move-object/from16 v20, v3

    .line 397
    .line 398
    :goto_15
    move-object/from16 v16, v8

    .line 399
    .line 400
    move v0, v13

    .line 401
    move-object/from16 v18, v14

    .line 402
    .line 403
    move-object/from16 v19, v15

    .line 404
    .line 405
    const v3, 0x74683b90

    .line 406
    .line 407
    .line 408
    move-object v15, v6

    .line 409
    goto :goto_16

    .line 410
    :cond_24
    move-object/from16 v20, p7

    .line 411
    .line 412
    move-object v11, v0

    .line 413
    goto :goto_15

    .line 414
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 415
    .line 416
    .line 417
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 418
    .line 419
    .line 420
    move-result v5

    .line 421
    if-eqz v5, :cond_25

    .line 422
    .line 423
    const/4 v5, -0x1

    .line 424
    const-string v6, "androidx.compose.material3.CenterAlignedTopAppBar (AppBar.kt:332)"

    .line 425
    .line 426
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 427
    .line 428
    .line 429
    :cond_25
    sget-object v3, Landroidx/compose/material3/tokens/TopAppBarSmallTokens;->INSTANCE:Landroidx/compose/material3/tokens/TopAppBarSmallTokens;

    .line 430
    .line 431
    invoke-virtual {v3}, Landroidx/compose/material3/tokens/TopAppBarSmallTokens;->getHeadlineFont()Landroidx/compose/material3/tokens/TypographyKeyTokens;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    invoke-static {v3, v1, v2}, Landroidx/compose/material3/TypographyKt;->getValue(Landroidx/compose/material3/tokens/TypographyKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;

    .line 436
    .line 437
    .line 438
    move-result-object v13

    .line 439
    sget-object v3, Landroidx/compose/ui/unit/Dp;->Companion:Landroidx/compose/ui/unit/Dp$Companion;

    .line 440
    .line 441
    invoke-virtual {v3}, Landroidx/compose/ui/unit/Dp$Companion;->getUnspecified-D9Ej5fM()F

    .line 442
    .line 443
    .line 444
    move-result v5

    .line 445
    invoke-static {v0, v5}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 446
    .line 447
    .line 448
    move-result v5

    .line 449
    if-nez v5, :cond_27

    .line 450
    .line 451
    invoke-virtual {v3}, Landroidx/compose/ui/unit/Dp$Companion;->getInfinity-D9Ej5fM()F

    .line 452
    .line 453
    .line 454
    move-result v3

    .line 455
    invoke-static {v0, v3}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 456
    .line 457
    .line 458
    move-result v3

    .line 459
    if-eqz v3, :cond_26

    .line 460
    .line 461
    goto :goto_17

    .line 462
    :cond_26
    move/from16 v17, v0

    .line 463
    .line 464
    goto :goto_18

    .line 465
    :cond_27
    :goto_17
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 466
    .line 467
    invoke-virtual {v3}, Landroidx/compose/material3/TopAppBarDefaults;->getTopAppBarExpandedHeight-D9Ej5fM()F

    .line 468
    .line 469
    .line 470
    move-result v3

    .line 471
    move/from16 v17, v3

    .line 472
    .line 473
    :goto_18
    shr-int/lit8 v3, v4, 0x3

    .line 474
    .line 475
    and-int/lit8 v3, v3, 0xe

    .line 476
    .line 477
    or-int/lit16 v3, v3, 0xc00

    .line 478
    .line 479
    shl-int/lit8 v5, v4, 0x3

    .line 480
    .line 481
    and-int/lit8 v5, v5, 0x70

    .line 482
    .line 483
    or-int/2addr v3, v5

    .line 484
    shl-int/lit8 v2, v4, 0x6

    .line 485
    .line 486
    const v4, 0xe000

    .line 487
    .line 488
    .line 489
    and-int/2addr v4, v2

    .line 490
    or-int/2addr v3, v4

    .line 491
    const/high16 v4, 0x70000

    .line 492
    .line 493
    and-int/2addr v4, v2

    .line 494
    or-int/2addr v3, v4

    .line 495
    const/high16 v4, 0x1c00000

    .line 496
    .line 497
    and-int/2addr v4, v2

    .line 498
    or-int/2addr v3, v4

    .line 499
    const/high16 v4, 0xe000000

    .line 500
    .line 501
    and-int/2addr v4, v2

    .line 502
    or-int/2addr v3, v4

    .line 503
    const/high16 v4, 0x70000000

    .line 504
    .line 505
    and-int/2addr v2, v4

    .line 506
    or-int v22, v3, v2

    .line 507
    .line 508
    const/16 v23, 0x0

    .line 509
    .line 510
    const/4 v14, 0x1

    .line 511
    move-object/from16 v21, v1

    .line 512
    .line 513
    invoke-static/range {v11 .. v23}, Landroidx/compose/material3/AppBarKt;->SingleRowTopAppBar-cJHQLPU(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;ZLs9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V

    .line 514
    .line 515
    .line 516
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    if-eqz v1, :cond_28

    .line 521
    .line 522
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 523
    .line 524
    .line 525
    :cond_28
    move v5, v0

    .line 526
    move-object v2, v11

    .line 527
    move-object v3, v15

    .line 528
    move-object/from16 v4, v16

    .line 529
    .line 530
    move-object/from16 v6, v18

    .line 531
    .line 532
    move-object/from16 v7, v19

    .line 533
    .line 534
    move-object/from16 v8, v20

    .line 535
    .line 536
    :goto_19
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 537
    .line 538
    .line 539
    move-result-object v11

    .line 540
    if-eqz v11, :cond_29

    .line 541
    .line 542
    new-instance v0, Landroidx/compose/material3/AppBarKt$CenterAlignedTopAppBar$2;

    .line 543
    .line 544
    move-object/from16 v1, p0

    .line 545
    .line 546
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/AppBarKt$CenterAlignedTopAppBar$2;-><init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V

    .line 547
    .line 548
    .line 549
    invoke-interface {v11, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 550
    .line 551
    .line 552
    :cond_29
    return-void
.end method

.method public static final synthetic LargeTopAppBar(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
    .locals 21
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Ld9/e;
    .end annotation

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const v0, -0x1c48ead0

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
    move-object/from16 v9, p0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 22
    .line 23
    move-object/from16 v9, p0

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    if-eqz v3, :cond_4

    .line 42
    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 44
    .line 45
    :cond_3
    move-object/from16 v4, p1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 49
    .line 50
    if-nez v4, :cond_3

    .line 51
    .line 52
    move-object/from16 v4, p1

    .line 53
    .line 54
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_5

    .line 59
    .line 60
    const/16 v5, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v5, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v2, v5

    .line 66
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 67
    .line 68
    if-eqz v5, :cond_7

    .line 69
    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 71
    .line 72
    :cond_6
    move-object/from16 v6, p2

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 76
    .line 77
    if-nez v6, :cond_6

    .line 78
    .line 79
    move-object/from16 v6, p2

    .line 80
    .line 81
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_8

    .line 86
    .line 87
    const/16 v7, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v7, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v2, v7

    .line 93
    :goto_5
    and-int/lit8 v7, p9, 0x8

    .line 94
    .line 95
    if-eqz v7, :cond_a

    .line 96
    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 98
    .line 99
    :cond_9
    move-object/from16 v10, p3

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
    move-object/from16 v10, p3

    .line 107
    .line 108
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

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
    const/high16 v12, 0x30000

    .line 148
    .line 149
    and-int/2addr v12, v8

    .line 150
    if-nez v12, :cond_11

    .line 151
    .line 152
    and-int/lit8 v12, p9, 0x20

    .line 153
    .line 154
    if-nez v12, :cond_f

    .line 155
    .line 156
    move-object/from16 v12, p5

    .line 157
    .line 158
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v13

    .line 162
    if-eqz v13, :cond_10

    .line 163
    .line 164
    const/high16 v13, 0x20000

    .line 165
    .line 166
    goto :goto_a

    .line 167
    :cond_f
    move-object/from16 v12, p5

    .line 168
    .line 169
    :cond_10
    const/high16 v13, 0x10000

    .line 170
    .line 171
    :goto_a
    or-int/2addr v2, v13

    .line 172
    goto :goto_b

    .line 173
    :cond_11
    move-object/from16 v12, p5

    .line 174
    .line 175
    :goto_b
    and-int/lit8 v13, p9, 0x40

    .line 176
    .line 177
    const/high16 v14, 0x180000

    .line 178
    .line 179
    if-eqz v13, :cond_13

    .line 180
    .line 181
    or-int/2addr v2, v14

    .line 182
    :cond_12
    move-object/from16 v14, p6

    .line 183
    .line 184
    goto :goto_d

    .line 185
    :cond_13
    and-int/2addr v14, v8

    .line 186
    if-nez v14, :cond_12

    .line 187
    .line 188
    move-object/from16 v14, p6

    .line 189
    .line 190
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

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
    move-object/from16 v18, v1

    .line 222
    .line 223
    move-object v2, v4

    .line 224
    move-object v3, v6

    .line 225
    move-object v4, v10

    .line 226
    move-object v5, v11

    .line 227
    move-object v6, v12

    .line 228
    move-object v7, v14

    .line 229
    goto/16 :goto_14

    .line 230
    .line 231
    :cond_16
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 232
    .line 233
    .line 234
    and-int/lit8 v0, v8, 0x1

    .line 235
    .line 236
    const v17, -0xe001

    .line 237
    .line 238
    .line 239
    const p7, -0x70001

    .line 240
    .line 241
    .line 242
    const/4 v15, 0x6

    .line 243
    if-eqz v0, :cond_1a

    .line 244
    .line 245
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-eqz v0, :cond_17

    .line 250
    .line 251
    goto :goto_10

    .line 252
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 253
    .line 254
    .line 255
    and-int/lit8 v0, p9, 0x10

    .line 256
    .line 257
    if-eqz v0, :cond_18

    .line 258
    .line 259
    and-int v2, v2, v17

    .line 260
    .line 261
    :cond_18
    and-int/lit8 v0, p9, 0x20

    .line 262
    .line 263
    if-eqz v0, :cond_19

    .line 264
    .line 265
    and-int v2, v2, p7

    .line 266
    .line 267
    :cond_19
    move-object/from16 v16, v12

    .line 268
    .line 269
    move-object/from16 v17, v14

    .line 270
    .line 271
    move v0, v15

    .line 272
    const v3, -0x1c48ead0

    .line 273
    .line 274
    .line 275
    move-object v12, v10

    .line 276
    move-object v15, v11

    .line 277
    move-object v10, v4

    .line 278
    :goto_f
    move-object v11, v6

    .line 279
    goto :goto_13

    .line 280
    :cond_1a
    :goto_10
    if-eqz v3, :cond_1b

    .line 281
    .line 282
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 283
    .line 284
    goto :goto_11

    .line 285
    :cond_1b
    move-object v0, v4

    .line 286
    :goto_11
    if-eqz v5, :cond_1c

    .line 287
    .line 288
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 289
    .line 290
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-13$material3_release()Ls9/e;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    move-object v6, v3

    .line 295
    :cond_1c
    if-eqz v7, :cond_1d

    .line 296
    .line 297
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 298
    .line 299
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-14$material3_release()Ls9/f;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    move-object v10, v3

    .line 304
    :cond_1d
    and-int/lit8 v3, p9, 0x10

    .line 305
    .line 306
    if-eqz v3, :cond_1e

    .line 307
    .line 308
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 309
    .line 310
    invoke-virtual {v3, v1, v15}, Landroidx/compose/material3/TopAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    and-int v2, v2, v17

    .line 315
    .line 316
    move-object v11, v3

    .line 317
    :cond_1e
    and-int/lit8 v3, p9, 0x20

    .line 318
    .line 319
    if-eqz v3, :cond_1f

    .line 320
    .line 321
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 322
    .line 323
    invoke-virtual {v3, v1, v15}, Landroidx/compose/material3/TopAppBarDefaults;->largeTopAppBarColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    and-int v2, v2, p7

    .line 328
    .line 329
    move-object v12, v3

    .line 330
    :cond_1f
    if-eqz v13, :cond_20

    .line 331
    .line 332
    const/4 v3, 0x0

    .line 333
    move-object/from16 v17, v3

    .line 334
    .line 335
    move-object/from16 v16, v12

    .line 336
    .line 337
    :goto_12
    const v3, -0x1c48ead0

    .line 338
    .line 339
    .line 340
    move-object v12, v10

    .line 341
    move-object v10, v0

    .line 342
    move v0, v15

    .line 343
    move-object v15, v11

    .line 344
    goto :goto_f

    .line 345
    :cond_20
    move-object/from16 v16, v12

    .line 346
    .line 347
    move-object/from16 v17, v14

    .line 348
    .line 349
    goto :goto_12

    .line 350
    :goto_13
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 351
    .line 352
    .line 353
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 354
    .line 355
    .line 356
    move-result v4

    .line 357
    if-eqz v4, :cond_21

    .line 358
    .line 359
    const/4 v4, -0x1

    .line 360
    const-string v5, "androidx.compose.material3.LargeTopAppBar (AppBar.kt:545)"

    .line 361
    .line 362
    invoke-static {v3, v2, v4, v5}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 363
    .line 364
    .line 365
    :cond_21
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 366
    .line 367
    invoke-virtual {v3}, Landroidx/compose/material3/TopAppBarDefaults;->getLargeAppBarCollapsedHeight-D9Ej5fM()F

    .line 368
    .line 369
    .line 370
    move-result v13

    .line 371
    invoke-virtual {v3}, Landroidx/compose/material3/TopAppBarDefaults;->getLargeAppBarExpandedHeight-D9Ej5fM()F

    .line 372
    .line 373
    .line 374
    move-result v14

    .line 375
    and-int/lit8 v3, v2, 0xe

    .line 376
    .line 377
    const v4, 0x36000

    .line 378
    .line 379
    .line 380
    or-int/2addr v3, v4

    .line 381
    and-int/lit8 v4, v2, 0x70

    .line 382
    .line 383
    or-int/2addr v3, v4

    .line 384
    and-int/lit16 v4, v2, 0x380

    .line 385
    .line 386
    or-int/2addr v3, v4

    .line 387
    and-int/lit16 v4, v2, 0x1c00

    .line 388
    .line 389
    or-int/2addr v3, v4

    .line 390
    shl-int/lit8 v0, v2, 0x6

    .line 391
    .line 392
    const/high16 v2, 0x380000

    .line 393
    .line 394
    and-int/2addr v2, v0

    .line 395
    or-int/2addr v2, v3

    .line 396
    const/high16 v3, 0x1c00000

    .line 397
    .line 398
    and-int/2addr v3, v0

    .line 399
    or-int/2addr v2, v3

    .line 400
    const/high16 v3, 0xe000000

    .line 401
    .line 402
    and-int/2addr v0, v3

    .line 403
    or-int v19, v2, v0

    .line 404
    .line 405
    const/16 v20, 0x0

    .line 406
    .line 407
    move-object/from16 v18, v1

    .line 408
    .line 409
    invoke-static/range {v9 .. v20}, Landroidx/compose/material3/AppBarKt;->LargeTopAppBar-oKE7A98(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V

    .line 410
    .line 411
    .line 412
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 413
    .line 414
    .line 415
    move-result v0

    .line 416
    if-eqz v0, :cond_22

    .line 417
    .line 418
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 419
    .line 420
    .line 421
    :cond_22
    move-object v2, v10

    .line 422
    move-object v3, v11

    .line 423
    move-object v4, v12

    .line 424
    move-object v5, v15

    .line 425
    move-object/from16 v6, v16

    .line 426
    .line 427
    move-object/from16 v7, v17

    .line 428
    .line 429
    :goto_14
    invoke-interface/range {v18 .. v18}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 430
    .line 431
    .line 432
    move-result-object v10

    .line 433
    if-eqz v10, :cond_23

    .line 434
    .line 435
    new-instance v0, Landroidx/compose/material3/AppBarKt$LargeTopAppBar$1;

    .line 436
    .line 437
    move-object/from16 v1, p0

    .line 438
    .line 439
    move/from16 v9, p9

    .line 440
    .line 441
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/AppBarKt$LargeTopAppBar$1;-><init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V

    .line 442
    .line 443
    .line 444
    invoke-interface {v10, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 445
    .line 446
    .line 447
    :cond_23
    return-void
.end method

.method public static final LargeTopAppBar-oKE7A98(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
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
            "Ls9/e;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/f;",
            "FF",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/material3/TopAppBarColors;",
            "Landroidx/compose/material3/TopAppBarScrollBehavior;",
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
    const v0, -0x258d1f50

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
    move-object/from16 v13, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v10, 0x6

    .line 24
    .line 25
    move-object/from16 v13, p0

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    and-int/lit8 v4, v10, 0x30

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
    and-int/lit8 v5, v11, 0x4

    .line 69
    .line 70
    if-eqz v5, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v6, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v10, 0x180

    .line 78
    .line 79
    if-nez v6, :cond_6

    .line 80
    .line 81
    move-object/from16 v6, p2

    .line 82
    .line 83
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_8

    .line 88
    .line 89
    const/16 v7, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v7, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v7

    .line 95
    :goto_5
    and-int/lit8 v7, v11, 0x8

    .line 96
    .line 97
    if-eqz v7, :cond_a

    .line 98
    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 100
    .line 101
    :cond_9
    move-object/from16 v8, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v8, v10, 0xc00

    .line 105
    .line 106
    if-nez v8, :cond_9

    .line 107
    .line 108
    move-object/from16 v8, p3

    .line 109
    .line 110
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v9

    .line 114
    if-eqz v9, :cond_b

    .line 115
    .line 116
    const/16 v9, 0x800

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v9, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v2, v9

    .line 122
    :goto_7
    and-int/lit8 v9, v11, 0x10

    .line 123
    .line 124
    if-eqz v9, :cond_d

    .line 125
    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 127
    .line 128
    :cond_c
    move/from16 v12, p4

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v12, v10, 0x6000

    .line 132
    .line 133
    if-nez v12, :cond_c

    .line 134
    .line 135
    move/from16 v12, p4

    .line 136
    .line 137
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 138
    .line 139
    .line 140
    move-result v14

    .line 141
    if-eqz v14, :cond_e

    .line 142
    .line 143
    const/16 v14, 0x4000

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v14, 0x2000

    .line 147
    .line 148
    :goto_8
    or-int/2addr v2, v14

    .line 149
    :goto_9
    and-int/lit8 v14, v11, 0x20

    .line 150
    .line 151
    const/high16 v15, 0x30000

    .line 152
    .line 153
    if-eqz v14, :cond_10

    .line 154
    .line 155
    or-int/2addr v2, v15

    .line 156
    :cond_f
    move/from16 v15, p5

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v15, v10

    .line 160
    if-nez v15, :cond_f

    .line 161
    .line 162
    move/from16 v15, p5

    .line 163
    .line 164
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 165
    .line 166
    .line 167
    move-result v16

    .line 168
    if-eqz v16, :cond_11

    .line 169
    .line 170
    const/high16 v16, 0x20000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v16, 0x10000

    .line 174
    .line 175
    :goto_a
    or-int v2, v2, v16

    .line 176
    .line 177
    :goto_b
    const/high16 v16, 0x180000

    .line 178
    .line 179
    and-int v16, v10, v16

    .line 180
    .line 181
    if-nez v16, :cond_13

    .line 182
    .line 183
    and-int/lit8 v16, v11, 0x40

    .line 184
    .line 185
    move-object/from16 v0, p6

    .line 186
    .line 187
    if-nez v16, :cond_12

    .line 188
    .line 189
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v17

    .line 193
    if-eqz v17, :cond_12

    .line 194
    .line 195
    const/high16 v17, 0x100000

    .line 196
    .line 197
    goto :goto_c

    .line 198
    :cond_12
    const/high16 v17, 0x80000

    .line 199
    .line 200
    :goto_c
    or-int v2, v2, v17

    .line 201
    .line 202
    goto :goto_d

    .line 203
    :cond_13
    move-object/from16 v0, p6

    .line 204
    .line 205
    :goto_d
    const/high16 v17, 0xc00000

    .line 206
    .line 207
    and-int v17, v10, v17

    .line 208
    .line 209
    if-nez v17, :cond_16

    .line 210
    .line 211
    and-int/lit16 v0, v11, 0x80

    .line 212
    .line 213
    if-nez v0, :cond_14

    .line 214
    .line 215
    move-object/from16 v0, p7

    .line 216
    .line 217
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v17

    .line 221
    if-eqz v17, :cond_15

    .line 222
    .line 223
    const/high16 v17, 0x800000

    .line 224
    .line 225
    goto :goto_e

    .line 226
    :cond_14
    move-object/from16 v0, p7

    .line 227
    .line 228
    :cond_15
    const/high16 v17, 0x400000

    .line 229
    .line 230
    :goto_e
    or-int v2, v2, v17

    .line 231
    .line 232
    goto :goto_f

    .line 233
    :cond_16
    move-object/from16 v0, p7

    .line 234
    .line 235
    :goto_f
    and-int/lit16 v0, v11, 0x100

    .line 236
    .line 237
    const/high16 v17, 0x6000000

    .line 238
    .line 239
    if-eqz v0, :cond_18

    .line 240
    .line 241
    or-int v2, v2, v17

    .line 242
    .line 243
    :cond_17
    move/from16 v17, v0

    .line 244
    .line 245
    move-object/from16 v0, p8

    .line 246
    .line 247
    goto :goto_11

    .line 248
    :cond_18
    and-int v17, v10, v17

    .line 249
    .line 250
    if-nez v17, :cond_17

    .line 251
    .line 252
    move/from16 v17, v0

    .line 253
    .line 254
    move-object/from16 v0, p8

    .line 255
    .line 256
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v18

    .line 260
    if-eqz v18, :cond_19

    .line 261
    .line 262
    const/high16 v18, 0x4000000

    .line 263
    .line 264
    goto :goto_10

    .line 265
    :cond_19
    const/high16 v18, 0x2000000

    .line 266
    .line 267
    :goto_10
    or-int v2, v2, v18

    .line 268
    .line 269
    :goto_11
    const v18, 0x2492493

    .line 270
    .line 271
    .line 272
    and-int v0, v2, v18

    .line 273
    .line 274
    move/from16 p9, v2

    .line 275
    .line 276
    const v2, 0x2492492

    .line 277
    .line 278
    .line 279
    if-ne v0, v2, :cond_1b

    .line 280
    .line 281
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-nez v0, :cond_1a

    .line 286
    .line 287
    goto :goto_12

    .line 288
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 289
    .line 290
    .line 291
    move-object/from16 v7, p6

    .line 292
    .line 293
    move-object/from16 v9, p8

    .line 294
    .line 295
    move-object/from16 v25, v1

    .line 296
    .line 297
    move-object v2, v4

    .line 298
    move-object v3, v6

    .line 299
    move-object v4, v8

    .line 300
    move v5, v12

    .line 301
    move v6, v15

    .line 302
    move-object/from16 v8, p7

    .line 303
    .line 304
    goto/16 :goto_1e

    .line 305
    .line 306
    :cond_1b
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 307
    .line 308
    .line 309
    and-int/lit8 v0, v10, 0x1

    .line 310
    .line 311
    const v18, -0x380001

    .line 312
    .line 313
    .line 314
    const v19, -0x1c00001

    .line 315
    .line 316
    .line 317
    const/4 v2, 0x6

    .line 318
    if-eqz v0, :cond_1f

    .line 319
    .line 320
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    if-eqz v0, :cond_1c

    .line 325
    .line 326
    goto :goto_15

    .line 327
    :cond_1c
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 328
    .line 329
    .line 330
    and-int/lit8 v0, v11, 0x40

    .line 331
    .line 332
    if-eqz v0, :cond_1d

    .line 333
    .line 334
    and-int v0, p9, v18

    .line 335
    .line 336
    goto :goto_13

    .line 337
    :cond_1d
    move/from16 v0, p9

    .line 338
    .line 339
    :goto_13
    and-int/lit16 v3, v11, 0x80

    .line 340
    .line 341
    if-eqz v3, :cond_1e

    .line 342
    .line 343
    and-int v0, v0, v19

    .line 344
    .line 345
    :cond_1e
    move-object v3, v4

    .line 346
    move v4, v0

    .line 347
    move v0, v12

    .line 348
    move-object v12, v3

    .line 349
    move-object/from16 v22, p6

    .line 350
    .line 351
    move-object/from16 v23, p7

    .line 352
    .line 353
    move-object/from16 v24, p8

    .line 354
    .line 355
    move-object/from16 v18, v6

    .line 356
    .line 357
    move-object/from16 v19, v8

    .line 358
    .line 359
    :goto_14
    move v3, v15

    .line 360
    goto/16 :goto_19

    .line 361
    .line 362
    :cond_1f
    :goto_15
    if-eqz v3, :cond_20

    .line 363
    .line 364
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 365
    .line 366
    move-object v4, v0

    .line 367
    :cond_20
    if-eqz v5, :cond_21

    .line 368
    .line 369
    sget-object v0, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 370
    .line 371
    invoke-virtual {v0}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-15$material3_release()Ls9/e;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    move-object v6, v0

    .line 376
    :cond_21
    if-eqz v7, :cond_22

    .line 377
    .line 378
    sget-object v0, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 379
    .line 380
    invoke-virtual {v0}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-16$material3_release()Ls9/f;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    move-object v8, v0

    .line 385
    :cond_22
    if-eqz v9, :cond_23

    .line 386
    .line 387
    sget-object v0, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 388
    .line 389
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarDefaults;->getLargeAppBarCollapsedHeight-D9Ej5fM()F

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    move v12, v0

    .line 394
    :cond_23
    if-eqz v14, :cond_24

    .line 395
    .line 396
    sget-object v0, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 397
    .line 398
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarDefaults;->getLargeAppBarExpandedHeight-D9Ej5fM()F

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    move v15, v0

    .line 403
    :cond_24
    and-int/lit8 v0, v11, 0x40

    .line 404
    .line 405
    if-eqz v0, :cond_25

    .line 406
    .line 407
    sget-object v0, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 408
    .line 409
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material3/TopAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    and-int v3, p9, v18

    .line 414
    .line 415
    goto :goto_16

    .line 416
    :cond_25
    move-object/from16 v0, p6

    .line 417
    .line 418
    move/from16 v3, p9

    .line 419
    .line 420
    :goto_16
    and-int/lit16 v5, v11, 0x80

    .line 421
    .line 422
    if-eqz v5, :cond_26

    .line 423
    .line 424
    sget-object v5, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 425
    .line 426
    invoke-virtual {v5, v1, v2}, Landroidx/compose/material3/TopAppBarDefaults;->largeTopAppBarColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;

    .line 427
    .line 428
    .line 429
    move-result-object v5

    .line 430
    and-int v3, v3, v19

    .line 431
    .line 432
    goto :goto_17

    .line 433
    :cond_26
    move-object/from16 v5, p7

    .line 434
    .line 435
    :goto_17
    if-eqz v17, :cond_27

    .line 436
    .line 437
    const/4 v7, 0x0

    .line 438
    move-object/from16 v22, v0

    .line 439
    .line 440
    move-object/from16 v23, v5

    .line 441
    .line 442
    move-object/from16 v18, v6

    .line 443
    .line 444
    move-object/from16 v24, v7

    .line 445
    .line 446
    :goto_18
    move-object/from16 v19, v8

    .line 447
    .line 448
    move v0, v12

    .line 449
    move-object v12, v4

    .line 450
    move v4, v3

    .line 451
    goto :goto_14

    .line 452
    :cond_27
    move-object/from16 v24, p8

    .line 453
    .line 454
    move-object/from16 v22, v0

    .line 455
    .line 456
    move-object/from16 v23, v5

    .line 457
    .line 458
    move-object/from16 v18, v6

    .line 459
    .line 460
    goto :goto_18

    .line 461
    :goto_19
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 462
    .line 463
    .line 464
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    if-eqz v5, :cond_28

    .line 469
    .line 470
    const/4 v5, -0x1

    .line 471
    const-string v6, "androidx.compose.material3.LargeTopAppBar (AppBar.kt:614)"

    .line 472
    .line 473
    const v7, -0x258d1f50

    .line 474
    .line 475
    .line 476
    invoke-static {v7, v4, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 477
    .line 478
    .line 479
    :cond_28
    sget-object v5, Landroidx/compose/material3/tokens/TopAppBarLargeTokens;->INSTANCE:Landroidx/compose/material3/tokens/TopAppBarLargeTokens;

    .line 480
    .line 481
    invoke-virtual {v5}, Landroidx/compose/material3/tokens/TopAppBarLargeTokens;->getHeadlineFont()Landroidx/compose/material3/tokens/TypographyKeyTokens;

    .line 482
    .line 483
    .line 484
    move-result-object v5

    .line 485
    invoke-static {v5, v1, v2}, Landroidx/compose/material3/TypographyKt;->getValue(Landroidx/compose/material3/tokens/TypographyKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;

    .line 486
    .line 487
    .line 488
    move-result-object v14

    .line 489
    sget-object v5, Landroidx/compose/material3/tokens/TopAppBarSmallTokens;->INSTANCE:Landroidx/compose/material3/tokens/TopAppBarSmallTokens;

    .line 490
    .line 491
    invoke-virtual {v5}, Landroidx/compose/material3/tokens/TopAppBarSmallTokens;->getHeadlineFont()Landroidx/compose/material3/tokens/TypographyKeyTokens;

    .line 492
    .line 493
    .line 494
    move-result-object v5

    .line 495
    invoke-static {v5, v1, v2}, Landroidx/compose/material3/TypographyKt;->getValue(Landroidx/compose/material3/tokens/TypographyKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;

    .line 496
    .line 497
    .line 498
    move-result-object v17

    .line 499
    sget v15, Landroidx/compose/material3/AppBarKt;->LargeTitleBottomPadding:F

    .line 500
    .line 501
    sget-object v2, Landroidx/compose/ui/unit/Dp;->Companion:Landroidx/compose/ui/unit/Dp$Companion;

    .line 502
    .line 503
    invoke-virtual {v2}, Landroidx/compose/ui/unit/Dp$Companion;->getUnspecified-D9Ej5fM()F

    .line 504
    .line 505
    .line 506
    move-result v5

    .line 507
    invoke-static {v0, v5}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 508
    .line 509
    .line 510
    move-result v5

    .line 511
    if-nez v5, :cond_2a

    .line 512
    .line 513
    invoke-virtual {v2}, Landroidx/compose/ui/unit/Dp$Companion;->getInfinity-D9Ej5fM()F

    .line 514
    .line 515
    .line 516
    move-result v5

    .line 517
    invoke-static {v0, v5}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 518
    .line 519
    .line 520
    move-result v5

    .line 521
    if-eqz v5, :cond_29

    .line 522
    .line 523
    goto :goto_1a

    .line 524
    :cond_29
    move/from16 v20, v0

    .line 525
    .line 526
    goto :goto_1b

    .line 527
    :cond_2a
    :goto_1a
    sget-object v5, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 528
    .line 529
    invoke-virtual {v5}, Landroidx/compose/material3/TopAppBarDefaults;->getLargeAppBarCollapsedHeight-D9Ej5fM()F

    .line 530
    .line 531
    .line 532
    move-result v5

    .line 533
    move/from16 v20, v5

    .line 534
    .line 535
    :goto_1b
    invoke-virtual {v2}, Landroidx/compose/ui/unit/Dp$Companion;->getUnspecified-D9Ej5fM()F

    .line 536
    .line 537
    .line 538
    move-result v5

    .line 539
    invoke-static {v3, v5}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 540
    .line 541
    .line 542
    move-result v5

    .line 543
    if-nez v5, :cond_2c

    .line 544
    .line 545
    invoke-virtual {v2}, Landroidx/compose/ui/unit/Dp$Companion;->getInfinity-D9Ej5fM()F

    .line 546
    .line 547
    .line 548
    move-result v2

    .line 549
    invoke-static {v3, v2}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    if-eqz v2, :cond_2b

    .line 554
    .line 555
    goto :goto_1c

    .line 556
    :cond_2b
    move/from16 v21, v3

    .line 557
    .line 558
    goto :goto_1d

    .line 559
    :cond_2c
    :goto_1c
    sget-object v2, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 560
    .line 561
    invoke-virtual {v2}, Landroidx/compose/material3/TopAppBarDefaults;->getLargeAppBarExpandedHeight-D9Ej5fM()F

    .line 562
    .line 563
    .line 564
    move-result v2

    .line 565
    move/from16 v21, v2

    .line 566
    .line 567
    :goto_1d
    shr-int/lit8 v2, v4, 0x3

    .line 568
    .line 569
    and-int/lit8 v2, v2, 0xe

    .line 570
    .line 571
    or-int/lit16 v2, v2, 0xc00

    .line 572
    .line 573
    shl-int/lit8 v5, v4, 0x3

    .line 574
    .line 575
    and-int/lit8 v5, v5, 0x70

    .line 576
    .line 577
    or-int/2addr v2, v5

    .line 578
    shl-int/lit8 v5, v4, 0xc

    .line 579
    .line 580
    const v6, 0xe000

    .line 581
    .line 582
    .line 583
    and-int/2addr v6, v5

    .line 584
    or-int/2addr v2, v6

    .line 585
    const/high16 v6, 0x380000

    .line 586
    .line 587
    and-int/2addr v6, v5

    .line 588
    or-int/2addr v2, v6

    .line 589
    const/high16 v6, 0x1c00000

    .line 590
    .line 591
    and-int/2addr v5, v6

    .line 592
    or-int v26, v2, v5

    .line 593
    .line 594
    shr-int/lit8 v2, v4, 0x12

    .line 595
    .line 596
    and-int/lit16 v2, v2, 0x3fe

    .line 597
    .line 598
    const/16 v28, 0x0

    .line 599
    .line 600
    move-object/from16 v16, p0

    .line 601
    .line 602
    move-object/from16 v25, v1

    .line 603
    .line 604
    move/from16 v27, v2

    .line 605
    .line 606
    invoke-static/range {v12 .. v28}, Landroidx/compose/material3/AppBarKt;->TwoRowsTopAppBar-nS6u9G4(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;FLs9/e;Landroidx/compose/ui/text/TextStyle;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;III)V

    .line 607
    .line 608
    .line 609
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 610
    .line 611
    .line 612
    move-result v1

    .line 613
    if-eqz v1, :cond_2d

    .line 614
    .line 615
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 616
    .line 617
    .line 618
    :cond_2d
    move v5, v0

    .line 619
    move v6, v3

    .line 620
    move-object v2, v12

    .line 621
    move-object/from16 v3, v18

    .line 622
    .line 623
    move-object/from16 v4, v19

    .line 624
    .line 625
    move-object/from16 v7, v22

    .line 626
    .line 627
    move-object/from16 v8, v23

    .line 628
    .line 629
    move-object/from16 v9, v24

    .line 630
    .line 631
    :goto_1e
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 632
    .line 633
    .line 634
    move-result-object v12

    .line 635
    if-eqz v12, :cond_2e

    .line 636
    .line 637
    new-instance v0, Landroidx/compose/material3/AppBarKt$LargeTopAppBar$2;

    .line 638
    .line 639
    move-object/from16 v1, p0

    .line 640
    .line 641
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/AppBarKt$LargeTopAppBar$2;-><init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V

    .line 642
    .line 643
    .line 644
    invoke-interface {v12, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 645
    .line 646
    .line 647
    :cond_2e
    return-void
.end method

.method public static final synthetic MediumTopAppBar(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
    .locals 21
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Ld9/e;
    .end annotation

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const v0, 0x6b9c7d86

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
    move-object/from16 v9, p0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 22
    .line 23
    move-object/from16 v9, p0

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    if-eqz v3, :cond_4

    .line 42
    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 44
    .line 45
    :cond_3
    move-object/from16 v4, p1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 49
    .line 50
    if-nez v4, :cond_3

    .line 51
    .line 52
    move-object/from16 v4, p1

    .line 53
    .line 54
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_5

    .line 59
    .line 60
    const/16 v5, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v5, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v2, v5

    .line 66
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 67
    .line 68
    if-eqz v5, :cond_7

    .line 69
    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 71
    .line 72
    :cond_6
    move-object/from16 v6, p2

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 76
    .line 77
    if-nez v6, :cond_6

    .line 78
    .line 79
    move-object/from16 v6, p2

    .line 80
    .line 81
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_8

    .line 86
    .line 87
    const/16 v7, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v7, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v2, v7

    .line 93
    :goto_5
    and-int/lit8 v7, p9, 0x8

    .line 94
    .line 95
    if-eqz v7, :cond_a

    .line 96
    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 98
    .line 99
    :cond_9
    move-object/from16 v10, p3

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
    move-object/from16 v10, p3

    .line 107
    .line 108
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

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
    const/high16 v12, 0x30000

    .line 148
    .line 149
    and-int/2addr v12, v8

    .line 150
    if-nez v12, :cond_11

    .line 151
    .line 152
    and-int/lit8 v12, p9, 0x20

    .line 153
    .line 154
    if-nez v12, :cond_f

    .line 155
    .line 156
    move-object/from16 v12, p5

    .line 157
    .line 158
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v13

    .line 162
    if-eqz v13, :cond_10

    .line 163
    .line 164
    const/high16 v13, 0x20000

    .line 165
    .line 166
    goto :goto_a

    .line 167
    :cond_f
    move-object/from16 v12, p5

    .line 168
    .line 169
    :cond_10
    const/high16 v13, 0x10000

    .line 170
    .line 171
    :goto_a
    or-int/2addr v2, v13

    .line 172
    goto :goto_b

    .line 173
    :cond_11
    move-object/from16 v12, p5

    .line 174
    .line 175
    :goto_b
    and-int/lit8 v13, p9, 0x40

    .line 176
    .line 177
    const/high16 v14, 0x180000

    .line 178
    .line 179
    if-eqz v13, :cond_13

    .line 180
    .line 181
    or-int/2addr v2, v14

    .line 182
    :cond_12
    move-object/from16 v14, p6

    .line 183
    .line 184
    goto :goto_d

    .line 185
    :cond_13
    and-int/2addr v14, v8

    .line 186
    if-nez v14, :cond_12

    .line 187
    .line 188
    move-object/from16 v14, p6

    .line 189
    .line 190
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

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
    move-object/from16 v18, v1

    .line 222
    .line 223
    move-object v2, v4

    .line 224
    move-object v3, v6

    .line 225
    move-object v4, v10

    .line 226
    move-object v5, v11

    .line 227
    move-object v6, v12

    .line 228
    move-object v7, v14

    .line 229
    goto/16 :goto_14

    .line 230
    .line 231
    :cond_16
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 232
    .line 233
    .line 234
    and-int/lit8 v0, v8, 0x1

    .line 235
    .line 236
    const v17, -0xe001

    .line 237
    .line 238
    .line 239
    const p7, -0x70001

    .line 240
    .line 241
    .line 242
    const/4 v15, 0x6

    .line 243
    if-eqz v0, :cond_1a

    .line 244
    .line 245
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-eqz v0, :cond_17

    .line 250
    .line 251
    goto :goto_10

    .line 252
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 253
    .line 254
    .line 255
    and-int/lit8 v0, p9, 0x10

    .line 256
    .line 257
    if-eqz v0, :cond_18

    .line 258
    .line 259
    and-int v2, v2, v17

    .line 260
    .line 261
    :cond_18
    and-int/lit8 v0, p9, 0x20

    .line 262
    .line 263
    if-eqz v0, :cond_19

    .line 264
    .line 265
    and-int v2, v2, p7

    .line 266
    .line 267
    :cond_19
    move-object/from16 v16, v12

    .line 268
    .line 269
    move-object/from16 v17, v14

    .line 270
    .line 271
    move v0, v15

    .line 272
    const v3, 0x6b9c7d86

    .line 273
    .line 274
    .line 275
    move-object v12, v10

    .line 276
    move-object v15, v11

    .line 277
    move-object v10, v4

    .line 278
    :goto_f
    move-object v11, v6

    .line 279
    goto :goto_13

    .line 280
    :cond_1a
    :goto_10
    if-eqz v3, :cond_1b

    .line 281
    .line 282
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 283
    .line 284
    goto :goto_11

    .line 285
    :cond_1b
    move-object v0, v4

    .line 286
    :goto_11
    if-eqz v5, :cond_1c

    .line 287
    .line 288
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 289
    .line 290
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-9$material3_release()Ls9/e;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    move-object v6, v3

    .line 295
    :cond_1c
    if-eqz v7, :cond_1d

    .line 296
    .line 297
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 298
    .line 299
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-10$material3_release()Ls9/f;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    move-object v10, v3

    .line 304
    :cond_1d
    and-int/lit8 v3, p9, 0x10

    .line 305
    .line 306
    if-eqz v3, :cond_1e

    .line 307
    .line 308
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 309
    .line 310
    invoke-virtual {v3, v1, v15}, Landroidx/compose/material3/TopAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    and-int v2, v2, v17

    .line 315
    .line 316
    move-object v11, v3

    .line 317
    :cond_1e
    and-int/lit8 v3, p9, 0x20

    .line 318
    .line 319
    if-eqz v3, :cond_1f

    .line 320
    .line 321
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 322
    .line 323
    invoke-virtual {v3, v1, v15}, Landroidx/compose/material3/TopAppBarDefaults;->mediumTopAppBarColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    and-int v2, v2, p7

    .line 328
    .line 329
    move-object v12, v3

    .line 330
    :cond_1f
    if-eqz v13, :cond_20

    .line 331
    .line 332
    const/4 v3, 0x0

    .line 333
    move-object/from16 v17, v3

    .line 334
    .line 335
    move-object/from16 v16, v12

    .line 336
    .line 337
    :goto_12
    const v3, 0x6b9c7d86

    .line 338
    .line 339
    .line 340
    move-object v12, v10

    .line 341
    move-object v10, v0

    .line 342
    move v0, v15

    .line 343
    move-object v15, v11

    .line 344
    goto :goto_f

    .line 345
    :cond_20
    move-object/from16 v16, v12

    .line 346
    .line 347
    move-object/from16 v17, v14

    .line 348
    .line 349
    goto :goto_12

    .line 350
    :goto_13
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 351
    .line 352
    .line 353
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 354
    .line 355
    .line 356
    move-result v4

    .line 357
    if-eqz v4, :cond_21

    .line 358
    .line 359
    const/4 v4, -0x1

    .line 360
    const-string v5, "androidx.compose.material3.MediumTopAppBar (AppBar.kt:400)"

    .line 361
    .line 362
    invoke-static {v3, v2, v4, v5}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 363
    .line 364
    .line 365
    :cond_21
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 366
    .line 367
    invoke-virtual {v3}, Landroidx/compose/material3/TopAppBarDefaults;->getMediumAppBarCollapsedHeight-D9Ej5fM()F

    .line 368
    .line 369
    .line 370
    move-result v13

    .line 371
    invoke-virtual {v3}, Landroidx/compose/material3/TopAppBarDefaults;->getMediumAppBarExpandedHeight-D9Ej5fM()F

    .line 372
    .line 373
    .line 374
    move-result v14

    .line 375
    and-int/lit8 v3, v2, 0xe

    .line 376
    .line 377
    const v4, 0x36000

    .line 378
    .line 379
    .line 380
    or-int/2addr v3, v4

    .line 381
    and-int/lit8 v4, v2, 0x70

    .line 382
    .line 383
    or-int/2addr v3, v4

    .line 384
    and-int/lit16 v4, v2, 0x380

    .line 385
    .line 386
    or-int/2addr v3, v4

    .line 387
    and-int/lit16 v4, v2, 0x1c00

    .line 388
    .line 389
    or-int/2addr v3, v4

    .line 390
    shl-int/lit8 v0, v2, 0x6

    .line 391
    .line 392
    const/high16 v2, 0x380000

    .line 393
    .line 394
    and-int/2addr v2, v0

    .line 395
    or-int/2addr v2, v3

    .line 396
    const/high16 v3, 0x1c00000

    .line 397
    .line 398
    and-int/2addr v3, v0

    .line 399
    or-int/2addr v2, v3

    .line 400
    const/high16 v3, 0xe000000

    .line 401
    .line 402
    and-int/2addr v0, v3

    .line 403
    or-int v19, v2, v0

    .line 404
    .line 405
    const/16 v20, 0x0

    .line 406
    .line 407
    move-object/from16 v18, v1

    .line 408
    .line 409
    invoke-static/range {v9 .. v20}, Landroidx/compose/material3/AppBarKt;->MediumTopAppBar-oKE7A98(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V

    .line 410
    .line 411
    .line 412
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 413
    .line 414
    .line 415
    move-result v0

    .line 416
    if-eqz v0, :cond_22

    .line 417
    .line 418
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 419
    .line 420
    .line 421
    :cond_22
    move-object v2, v10

    .line 422
    move-object v3, v11

    .line 423
    move-object v4, v12

    .line 424
    move-object v5, v15

    .line 425
    move-object/from16 v6, v16

    .line 426
    .line 427
    move-object/from16 v7, v17

    .line 428
    .line 429
    :goto_14
    invoke-interface/range {v18 .. v18}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 430
    .line 431
    .line 432
    move-result-object v10

    .line 433
    if-eqz v10, :cond_23

    .line 434
    .line 435
    new-instance v0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$1;

    .line 436
    .line 437
    move-object/from16 v1, p0

    .line 438
    .line 439
    move/from16 v9, p9

    .line 440
    .line 441
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$1;-><init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V

    .line 442
    .line 443
    .line 444
    invoke-interface {v10, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 445
    .line 446
    .line 447
    :cond_23
    return-void
.end method

.method public static final MediumTopAppBar-oKE7A98(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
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
            "Ls9/e;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/f;",
            "FF",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/material3/TopAppBarColors;",
            "Landroidx/compose/material3/TopAppBarScrollBehavior;",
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
    const v0, 0x70023086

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
    move-object/from16 v13, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v10, 0x6

    .line 24
    .line 25
    move-object/from16 v13, p0

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    and-int/lit8 v4, v10, 0x30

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
    and-int/lit8 v5, v11, 0x4

    .line 69
    .line 70
    if-eqz v5, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v6, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v10, 0x180

    .line 78
    .line 79
    if-nez v6, :cond_6

    .line 80
    .line 81
    move-object/from16 v6, p2

    .line 82
    .line 83
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_8

    .line 88
    .line 89
    const/16 v7, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v7, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v7

    .line 95
    :goto_5
    and-int/lit8 v7, v11, 0x8

    .line 96
    .line 97
    if-eqz v7, :cond_a

    .line 98
    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 100
    .line 101
    :cond_9
    move-object/from16 v8, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v8, v10, 0xc00

    .line 105
    .line 106
    if-nez v8, :cond_9

    .line 107
    .line 108
    move-object/from16 v8, p3

    .line 109
    .line 110
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v9

    .line 114
    if-eqz v9, :cond_b

    .line 115
    .line 116
    const/16 v9, 0x800

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v9, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v2, v9

    .line 122
    :goto_7
    and-int/lit8 v9, v11, 0x10

    .line 123
    .line 124
    if-eqz v9, :cond_d

    .line 125
    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 127
    .line 128
    :cond_c
    move/from16 v12, p4

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v12, v10, 0x6000

    .line 132
    .line 133
    if-nez v12, :cond_c

    .line 134
    .line 135
    move/from16 v12, p4

    .line 136
    .line 137
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 138
    .line 139
    .line 140
    move-result v14

    .line 141
    if-eqz v14, :cond_e

    .line 142
    .line 143
    const/16 v14, 0x4000

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v14, 0x2000

    .line 147
    .line 148
    :goto_8
    or-int/2addr v2, v14

    .line 149
    :goto_9
    and-int/lit8 v14, v11, 0x20

    .line 150
    .line 151
    const/high16 v15, 0x30000

    .line 152
    .line 153
    if-eqz v14, :cond_10

    .line 154
    .line 155
    or-int/2addr v2, v15

    .line 156
    :cond_f
    move/from16 v15, p5

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v15, v10

    .line 160
    if-nez v15, :cond_f

    .line 161
    .line 162
    move/from16 v15, p5

    .line 163
    .line 164
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 165
    .line 166
    .line 167
    move-result v16

    .line 168
    if-eqz v16, :cond_11

    .line 169
    .line 170
    const/high16 v16, 0x20000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v16, 0x10000

    .line 174
    .line 175
    :goto_a
    or-int v2, v2, v16

    .line 176
    .line 177
    :goto_b
    const/high16 v16, 0x180000

    .line 178
    .line 179
    and-int v16, v10, v16

    .line 180
    .line 181
    if-nez v16, :cond_13

    .line 182
    .line 183
    and-int/lit8 v16, v11, 0x40

    .line 184
    .line 185
    move-object/from16 v0, p6

    .line 186
    .line 187
    if-nez v16, :cond_12

    .line 188
    .line 189
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v17

    .line 193
    if-eqz v17, :cond_12

    .line 194
    .line 195
    const/high16 v17, 0x100000

    .line 196
    .line 197
    goto :goto_c

    .line 198
    :cond_12
    const/high16 v17, 0x80000

    .line 199
    .line 200
    :goto_c
    or-int v2, v2, v17

    .line 201
    .line 202
    goto :goto_d

    .line 203
    :cond_13
    move-object/from16 v0, p6

    .line 204
    .line 205
    :goto_d
    const/high16 v17, 0xc00000

    .line 206
    .line 207
    and-int v17, v10, v17

    .line 208
    .line 209
    if-nez v17, :cond_16

    .line 210
    .line 211
    and-int/lit16 v0, v11, 0x80

    .line 212
    .line 213
    if-nez v0, :cond_14

    .line 214
    .line 215
    move-object/from16 v0, p7

    .line 216
    .line 217
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v17

    .line 221
    if-eqz v17, :cond_15

    .line 222
    .line 223
    const/high16 v17, 0x800000

    .line 224
    .line 225
    goto :goto_e

    .line 226
    :cond_14
    move-object/from16 v0, p7

    .line 227
    .line 228
    :cond_15
    const/high16 v17, 0x400000

    .line 229
    .line 230
    :goto_e
    or-int v2, v2, v17

    .line 231
    .line 232
    goto :goto_f

    .line 233
    :cond_16
    move-object/from16 v0, p7

    .line 234
    .line 235
    :goto_f
    and-int/lit16 v0, v11, 0x100

    .line 236
    .line 237
    const/high16 v17, 0x6000000

    .line 238
    .line 239
    if-eqz v0, :cond_18

    .line 240
    .line 241
    or-int v2, v2, v17

    .line 242
    .line 243
    :cond_17
    move/from16 v17, v0

    .line 244
    .line 245
    move-object/from16 v0, p8

    .line 246
    .line 247
    goto :goto_11

    .line 248
    :cond_18
    and-int v17, v10, v17

    .line 249
    .line 250
    if-nez v17, :cond_17

    .line 251
    .line 252
    move/from16 v17, v0

    .line 253
    .line 254
    move-object/from16 v0, p8

    .line 255
    .line 256
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v18

    .line 260
    if-eqz v18, :cond_19

    .line 261
    .line 262
    const/high16 v18, 0x4000000

    .line 263
    .line 264
    goto :goto_10

    .line 265
    :cond_19
    const/high16 v18, 0x2000000

    .line 266
    .line 267
    :goto_10
    or-int v2, v2, v18

    .line 268
    .line 269
    :goto_11
    const v18, 0x2492493

    .line 270
    .line 271
    .line 272
    and-int v0, v2, v18

    .line 273
    .line 274
    move/from16 p9, v2

    .line 275
    .line 276
    const v2, 0x2492492

    .line 277
    .line 278
    .line 279
    if-ne v0, v2, :cond_1b

    .line 280
    .line 281
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-nez v0, :cond_1a

    .line 286
    .line 287
    goto :goto_12

    .line 288
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 289
    .line 290
    .line 291
    move-object/from16 v7, p6

    .line 292
    .line 293
    move-object/from16 v9, p8

    .line 294
    .line 295
    move-object/from16 v25, v1

    .line 296
    .line 297
    move-object v2, v4

    .line 298
    move-object v3, v6

    .line 299
    move-object v4, v8

    .line 300
    move v5, v12

    .line 301
    move v6, v15

    .line 302
    move-object/from16 v8, p7

    .line 303
    .line 304
    goto/16 :goto_1e

    .line 305
    .line 306
    :cond_1b
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 307
    .line 308
    .line 309
    and-int/lit8 v0, v10, 0x1

    .line 310
    .line 311
    const v18, -0x380001

    .line 312
    .line 313
    .line 314
    const v19, -0x1c00001

    .line 315
    .line 316
    .line 317
    const/4 v2, 0x6

    .line 318
    if-eqz v0, :cond_1f

    .line 319
    .line 320
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    if-eqz v0, :cond_1c

    .line 325
    .line 326
    goto :goto_15

    .line 327
    :cond_1c
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 328
    .line 329
    .line 330
    and-int/lit8 v0, v11, 0x40

    .line 331
    .line 332
    if-eqz v0, :cond_1d

    .line 333
    .line 334
    and-int v0, p9, v18

    .line 335
    .line 336
    goto :goto_13

    .line 337
    :cond_1d
    move/from16 v0, p9

    .line 338
    .line 339
    :goto_13
    and-int/lit16 v3, v11, 0x80

    .line 340
    .line 341
    if-eqz v3, :cond_1e

    .line 342
    .line 343
    and-int v0, v0, v19

    .line 344
    .line 345
    :cond_1e
    move-object v3, v4

    .line 346
    move v4, v0

    .line 347
    move v0, v12

    .line 348
    move-object v12, v3

    .line 349
    move-object/from16 v22, p6

    .line 350
    .line 351
    move-object/from16 v23, p7

    .line 352
    .line 353
    move-object/from16 v24, p8

    .line 354
    .line 355
    move-object/from16 v18, v6

    .line 356
    .line 357
    move-object/from16 v19, v8

    .line 358
    .line 359
    :goto_14
    move v3, v15

    .line 360
    goto/16 :goto_19

    .line 361
    .line 362
    :cond_1f
    :goto_15
    if-eqz v3, :cond_20

    .line 363
    .line 364
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 365
    .line 366
    move-object v4, v0

    .line 367
    :cond_20
    if-eqz v5, :cond_21

    .line 368
    .line 369
    sget-object v0, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 370
    .line 371
    invoke-virtual {v0}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-11$material3_release()Ls9/e;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    move-object v6, v0

    .line 376
    :cond_21
    if-eqz v7, :cond_22

    .line 377
    .line 378
    sget-object v0, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 379
    .line 380
    invoke-virtual {v0}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-12$material3_release()Ls9/f;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    move-object v8, v0

    .line 385
    :cond_22
    if-eqz v9, :cond_23

    .line 386
    .line 387
    sget-object v0, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 388
    .line 389
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarDefaults;->getMediumAppBarCollapsedHeight-D9Ej5fM()F

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    move v12, v0

    .line 394
    :cond_23
    if-eqz v14, :cond_24

    .line 395
    .line 396
    sget-object v0, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 397
    .line 398
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarDefaults;->getMediumAppBarExpandedHeight-D9Ej5fM()F

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    move v15, v0

    .line 403
    :cond_24
    and-int/lit8 v0, v11, 0x40

    .line 404
    .line 405
    if-eqz v0, :cond_25

    .line 406
    .line 407
    sget-object v0, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 408
    .line 409
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material3/TopAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    and-int v3, p9, v18

    .line 414
    .line 415
    goto :goto_16

    .line 416
    :cond_25
    move-object/from16 v0, p6

    .line 417
    .line 418
    move/from16 v3, p9

    .line 419
    .line 420
    :goto_16
    and-int/lit16 v5, v11, 0x80

    .line 421
    .line 422
    if-eqz v5, :cond_26

    .line 423
    .line 424
    sget-object v5, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 425
    .line 426
    invoke-virtual {v5, v1, v2}, Landroidx/compose/material3/TopAppBarDefaults;->mediumTopAppBarColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;

    .line 427
    .line 428
    .line 429
    move-result-object v5

    .line 430
    and-int v3, v3, v19

    .line 431
    .line 432
    goto :goto_17

    .line 433
    :cond_26
    move-object/from16 v5, p7

    .line 434
    .line 435
    :goto_17
    if-eqz v17, :cond_27

    .line 436
    .line 437
    const/4 v7, 0x0

    .line 438
    move-object/from16 v22, v0

    .line 439
    .line 440
    move-object/from16 v23, v5

    .line 441
    .line 442
    move-object/from16 v18, v6

    .line 443
    .line 444
    move-object/from16 v24, v7

    .line 445
    .line 446
    :goto_18
    move-object/from16 v19, v8

    .line 447
    .line 448
    move v0, v12

    .line 449
    move-object v12, v4

    .line 450
    move v4, v3

    .line 451
    goto :goto_14

    .line 452
    :cond_27
    move-object/from16 v24, p8

    .line 453
    .line 454
    move-object/from16 v22, v0

    .line 455
    .line 456
    move-object/from16 v23, v5

    .line 457
    .line 458
    move-object/from16 v18, v6

    .line 459
    .line 460
    goto :goto_18

    .line 461
    :goto_19
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 462
    .line 463
    .line 464
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    if-eqz v5, :cond_28

    .line 469
    .line 470
    const/4 v5, -0x1

    .line 471
    const-string v6, "androidx.compose.material3.MediumTopAppBar (AppBar.kt:469)"

    .line 472
    .line 473
    const v7, 0x70023086

    .line 474
    .line 475
    .line 476
    invoke-static {v7, v4, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 477
    .line 478
    .line 479
    :cond_28
    sget-object v5, Landroidx/compose/material3/tokens/TopAppBarMediumTokens;->INSTANCE:Landroidx/compose/material3/tokens/TopAppBarMediumTokens;

    .line 480
    .line 481
    invoke-virtual {v5}, Landroidx/compose/material3/tokens/TopAppBarMediumTokens;->getHeadlineFont()Landroidx/compose/material3/tokens/TypographyKeyTokens;

    .line 482
    .line 483
    .line 484
    move-result-object v5

    .line 485
    invoke-static {v5, v1, v2}, Landroidx/compose/material3/TypographyKt;->getValue(Landroidx/compose/material3/tokens/TypographyKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;

    .line 486
    .line 487
    .line 488
    move-result-object v14

    .line 489
    sget-object v5, Landroidx/compose/material3/tokens/TopAppBarSmallTokens;->INSTANCE:Landroidx/compose/material3/tokens/TopAppBarSmallTokens;

    .line 490
    .line 491
    invoke-virtual {v5}, Landroidx/compose/material3/tokens/TopAppBarSmallTokens;->getHeadlineFont()Landroidx/compose/material3/tokens/TypographyKeyTokens;

    .line 492
    .line 493
    .line 494
    move-result-object v5

    .line 495
    invoke-static {v5, v1, v2}, Landroidx/compose/material3/TypographyKt;->getValue(Landroidx/compose/material3/tokens/TypographyKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;

    .line 496
    .line 497
    .line 498
    move-result-object v17

    .line 499
    sget v15, Landroidx/compose/material3/AppBarKt;->MediumTitleBottomPadding:F

    .line 500
    .line 501
    sget-object v2, Landroidx/compose/ui/unit/Dp;->Companion:Landroidx/compose/ui/unit/Dp$Companion;

    .line 502
    .line 503
    invoke-virtual {v2}, Landroidx/compose/ui/unit/Dp$Companion;->getUnspecified-D9Ej5fM()F

    .line 504
    .line 505
    .line 506
    move-result v5

    .line 507
    invoke-static {v0, v5}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 508
    .line 509
    .line 510
    move-result v5

    .line 511
    if-nez v5, :cond_2a

    .line 512
    .line 513
    invoke-virtual {v2}, Landroidx/compose/ui/unit/Dp$Companion;->getInfinity-D9Ej5fM()F

    .line 514
    .line 515
    .line 516
    move-result v5

    .line 517
    invoke-static {v0, v5}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 518
    .line 519
    .line 520
    move-result v5

    .line 521
    if-eqz v5, :cond_29

    .line 522
    .line 523
    goto :goto_1a

    .line 524
    :cond_29
    move/from16 v20, v0

    .line 525
    .line 526
    goto :goto_1b

    .line 527
    :cond_2a
    :goto_1a
    sget-object v5, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 528
    .line 529
    invoke-virtual {v5}, Landroidx/compose/material3/TopAppBarDefaults;->getMediumAppBarCollapsedHeight-D9Ej5fM()F

    .line 530
    .line 531
    .line 532
    move-result v5

    .line 533
    move/from16 v20, v5

    .line 534
    .line 535
    :goto_1b
    invoke-virtual {v2}, Landroidx/compose/ui/unit/Dp$Companion;->getUnspecified-D9Ej5fM()F

    .line 536
    .line 537
    .line 538
    move-result v5

    .line 539
    invoke-static {v3, v5}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 540
    .line 541
    .line 542
    move-result v5

    .line 543
    if-nez v5, :cond_2c

    .line 544
    .line 545
    invoke-virtual {v2}, Landroidx/compose/ui/unit/Dp$Companion;->getInfinity-D9Ej5fM()F

    .line 546
    .line 547
    .line 548
    move-result v2

    .line 549
    invoke-static {v3, v2}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    if-eqz v2, :cond_2b

    .line 554
    .line 555
    goto :goto_1c

    .line 556
    :cond_2b
    move/from16 v21, v3

    .line 557
    .line 558
    goto :goto_1d

    .line 559
    :cond_2c
    :goto_1c
    sget-object v2, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 560
    .line 561
    invoke-virtual {v2}, Landroidx/compose/material3/TopAppBarDefaults;->getMediumAppBarExpandedHeight-D9Ej5fM()F

    .line 562
    .line 563
    .line 564
    move-result v2

    .line 565
    move/from16 v21, v2

    .line 566
    .line 567
    :goto_1d
    shr-int/lit8 v2, v4, 0x3

    .line 568
    .line 569
    and-int/lit8 v2, v2, 0xe

    .line 570
    .line 571
    or-int/lit16 v2, v2, 0xc00

    .line 572
    .line 573
    shl-int/lit8 v5, v4, 0x3

    .line 574
    .line 575
    and-int/lit8 v5, v5, 0x70

    .line 576
    .line 577
    or-int/2addr v2, v5

    .line 578
    shl-int/lit8 v5, v4, 0xc

    .line 579
    .line 580
    const v6, 0xe000

    .line 581
    .line 582
    .line 583
    and-int/2addr v6, v5

    .line 584
    or-int/2addr v2, v6

    .line 585
    const/high16 v6, 0x380000

    .line 586
    .line 587
    and-int/2addr v6, v5

    .line 588
    or-int/2addr v2, v6

    .line 589
    const/high16 v6, 0x1c00000

    .line 590
    .line 591
    and-int/2addr v5, v6

    .line 592
    or-int v26, v2, v5

    .line 593
    .line 594
    shr-int/lit8 v2, v4, 0x12

    .line 595
    .line 596
    and-int/lit16 v2, v2, 0x3fe

    .line 597
    .line 598
    const/16 v28, 0x0

    .line 599
    .line 600
    move-object/from16 v16, p0

    .line 601
    .line 602
    move-object/from16 v25, v1

    .line 603
    .line 604
    move/from16 v27, v2

    .line 605
    .line 606
    invoke-static/range {v12 .. v28}, Landroidx/compose/material3/AppBarKt;->TwoRowsTopAppBar-nS6u9G4(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;FLs9/e;Landroidx/compose/ui/text/TextStyle;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;III)V

    .line 607
    .line 608
    .line 609
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 610
    .line 611
    .line 612
    move-result v1

    .line 613
    if-eqz v1, :cond_2d

    .line 614
    .line 615
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 616
    .line 617
    .line 618
    :cond_2d
    move v5, v0

    .line 619
    move v6, v3

    .line 620
    move-object v2, v12

    .line 621
    move-object/from16 v3, v18

    .line 622
    .line 623
    move-object/from16 v4, v19

    .line 624
    .line 625
    move-object/from16 v7, v22

    .line 626
    .line 627
    move-object/from16 v8, v23

    .line 628
    .line 629
    move-object/from16 v9, v24

    .line 630
    .line 631
    :goto_1e
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 632
    .line 633
    .line 634
    move-result-object v12

    .line 635
    if-eqz v12, :cond_2e

    .line 636
    .line 637
    new-instance v0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;

    .line 638
    .line 639
    move-object/from16 v1, p0

    .line 640
    .line 641
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;-><init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V

    .line 642
    .line 643
    .line 644
    invoke-interface {v12, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 645
    .line 646
    .line 647
    :cond_2e
    return-void
.end method

.method private static final SingleRowTopAppBar-cJHQLPU(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;ZLs9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
    .locals 31
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Landroidx/compose/ui/text/TextStyle;",
            "Z",
            "Ls9/e;",
            "Ls9/f;",
            "F",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/material3/TopAppBarColors;",
            "Landroidx/compose/material3/TopAppBarScrollBehavior;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p5

    .line 2
    .line 3
    move/from16 v7, p6

    .line 4
    .line 5
    move-object/from16 v9, p8

    .line 6
    .line 7
    move-object/from16 v10, p9

    .line 8
    .line 9
    move/from16 v0, p11

    .line 10
    .line 11
    move/from16 v1, p12

    .line 12
    .line 13
    const v2, -0x14657adf

    .line 14
    .line 15
    .line 16
    move-object/from16 v3, p10

    .line 17
    .line 18
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    and-int/lit8 v4, v1, 0x1

    .line 23
    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    or-int/lit8 v5, v0, 0x6

    .line 27
    .line 28
    move v8, v5

    .line 29
    move-object/from16 v5, p0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    and-int/lit8 v5, v0, 0x6

    .line 33
    .line 34
    if-nez v5, :cond_2

    .line 35
    .line 36
    move-object/from16 v5, p0

    .line 37
    .line 38
    invoke-interface {v3, v5}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    if-eqz v8, :cond_1

    .line 43
    .line 44
    const/4 v8, 0x4

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v8, 0x2

    .line 47
    :goto_0
    or-int/2addr v8, v0

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move-object/from16 v5, p0

    .line 50
    .line 51
    move v8, v0

    .line 52
    :goto_1
    and-int/lit8 v11, v1, 0x2

    .line 53
    .line 54
    if-eqz v11, :cond_4

    .line 55
    .line 56
    or-int/lit8 v8, v8, 0x30

    .line 57
    .line 58
    :cond_3
    move-object/from16 v11, p1

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    and-int/lit8 v11, v0, 0x30

    .line 62
    .line 63
    if-nez v11, :cond_3

    .line 64
    .line 65
    move-object/from16 v11, p1

    .line 66
    .line 67
    invoke-interface {v3, v11}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v12

    .line 71
    if-eqz v12, :cond_5

    .line 72
    .line 73
    const/16 v12, 0x20

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_5
    const/16 v12, 0x10

    .line 77
    .line 78
    :goto_2
    or-int/2addr v8, v12

    .line 79
    :goto_3
    and-int/lit8 v12, v1, 0x4

    .line 80
    .line 81
    if-eqz v12, :cond_7

    .line 82
    .line 83
    or-int/lit16 v8, v8, 0x180

    .line 84
    .line 85
    :cond_6
    move-object/from16 v12, p2

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_7
    and-int/lit16 v12, v0, 0x180

    .line 89
    .line 90
    if-nez v12, :cond_6

    .line 91
    .line 92
    move-object/from16 v12, p2

    .line 93
    .line 94
    invoke-interface {v3, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v13

    .line 98
    if-eqz v13, :cond_8

    .line 99
    .line 100
    const/16 v13, 0x100

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_8
    const/16 v13, 0x80

    .line 104
    .line 105
    :goto_4
    or-int/2addr v8, v13

    .line 106
    :goto_5
    and-int/lit8 v13, v1, 0x8

    .line 107
    .line 108
    if-eqz v13, :cond_a

    .line 109
    .line 110
    or-int/lit16 v8, v8, 0xc00

    .line 111
    .line 112
    :cond_9
    move/from16 v13, p3

    .line 113
    .line 114
    goto :goto_7

    .line 115
    :cond_a
    and-int/lit16 v13, v0, 0xc00

    .line 116
    .line 117
    if-nez v13, :cond_9

    .line 118
    .line 119
    move/from16 v13, p3

    .line 120
    .line 121
    invoke-interface {v3, v13}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 122
    .line 123
    .line 124
    move-result v14

    .line 125
    if-eqz v14, :cond_b

    .line 126
    .line 127
    const/16 v14, 0x800

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_b
    const/16 v14, 0x400

    .line 131
    .line 132
    :goto_6
    or-int/2addr v8, v14

    .line 133
    :goto_7
    and-int/lit8 v14, v1, 0x10

    .line 134
    .line 135
    if-eqz v14, :cond_d

    .line 136
    .line 137
    or-int/lit16 v8, v8, 0x6000

    .line 138
    .line 139
    :cond_c
    move-object/from16 v14, p4

    .line 140
    .line 141
    goto :goto_9

    .line 142
    :cond_d
    and-int/lit16 v14, v0, 0x6000

    .line 143
    .line 144
    if-nez v14, :cond_c

    .line 145
    .line 146
    move-object/from16 v14, p4

    .line 147
    .line 148
    invoke-interface {v3, v14}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v15

    .line 152
    if-eqz v15, :cond_e

    .line 153
    .line 154
    const/16 v15, 0x4000

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_e
    const/16 v15, 0x2000

    .line 158
    .line 159
    :goto_8
    or-int/2addr v8, v15

    .line 160
    :goto_9
    and-int/lit8 v15, v1, 0x20

    .line 161
    .line 162
    const/high16 v16, 0x30000

    .line 163
    .line 164
    if-eqz v15, :cond_f

    .line 165
    .line 166
    or-int v8, v8, v16

    .line 167
    .line 168
    goto :goto_b

    .line 169
    :cond_f
    and-int v15, v0, v16

    .line 170
    .line 171
    if-nez v15, :cond_11

    .line 172
    .line 173
    invoke-interface {v3, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v15

    .line 177
    if-eqz v15, :cond_10

    .line 178
    .line 179
    const/high16 v15, 0x20000

    .line 180
    .line 181
    goto :goto_a

    .line 182
    :cond_10
    const/high16 v15, 0x10000

    .line 183
    .line 184
    :goto_a
    or-int/2addr v8, v15

    .line 185
    :cond_11
    :goto_b
    and-int/lit8 v15, v1, 0x40

    .line 186
    .line 187
    const/high16 v16, 0x180000

    .line 188
    .line 189
    if-eqz v15, :cond_12

    .line 190
    .line 191
    or-int v8, v8, v16

    .line 192
    .line 193
    goto :goto_d

    .line 194
    :cond_12
    and-int v15, v0, v16

    .line 195
    .line 196
    if-nez v15, :cond_14

    .line 197
    .line 198
    invoke-interface {v3, v7}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 199
    .line 200
    .line 201
    move-result v15

    .line 202
    if-eqz v15, :cond_13

    .line 203
    .line 204
    const/high16 v15, 0x100000

    .line 205
    .line 206
    goto :goto_c

    .line 207
    :cond_13
    const/high16 v15, 0x80000

    .line 208
    .line 209
    :goto_c
    or-int/2addr v8, v15

    .line 210
    :cond_14
    :goto_d
    and-int/lit16 v15, v1, 0x80

    .line 211
    .line 212
    const/high16 v16, 0xc00000

    .line 213
    .line 214
    if-eqz v15, :cond_16

    .line 215
    .line 216
    or-int v8, v8, v16

    .line 217
    .line 218
    :cond_15
    move-object/from16 v15, p7

    .line 219
    .line 220
    goto :goto_f

    .line 221
    :cond_16
    and-int v15, v0, v16

    .line 222
    .line 223
    if-nez v15, :cond_15

    .line 224
    .line 225
    move-object/from16 v15, p7

    .line 226
    .line 227
    invoke-interface {v3, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v16

    .line 231
    if-eqz v16, :cond_17

    .line 232
    .line 233
    const/high16 v16, 0x800000

    .line 234
    .line 235
    goto :goto_e

    .line 236
    :cond_17
    const/high16 v16, 0x400000

    .line 237
    .line 238
    :goto_e
    or-int v8, v8, v16

    .line 239
    .line 240
    :goto_f
    and-int/lit16 v2, v1, 0x100

    .line 241
    .line 242
    const/high16 v17, 0x6000000

    .line 243
    .line 244
    if-eqz v2, :cond_18

    .line 245
    .line 246
    or-int v8, v8, v17

    .line 247
    .line 248
    goto :goto_11

    .line 249
    :cond_18
    and-int v2, v0, v17

    .line 250
    .line 251
    if-nez v2, :cond_1a

    .line 252
    .line 253
    invoke-interface {v3, v9}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v2

    .line 257
    if-eqz v2, :cond_19

    .line 258
    .line 259
    const/high16 v2, 0x4000000

    .line 260
    .line 261
    goto :goto_10

    .line 262
    :cond_19
    const/high16 v2, 0x2000000

    .line 263
    .line 264
    :goto_10
    or-int/2addr v8, v2

    .line 265
    :cond_1a
    :goto_11
    and-int/lit16 v2, v1, 0x200

    .line 266
    .line 267
    const/high16 v17, 0x30000000

    .line 268
    .line 269
    if-eqz v2, :cond_1b

    .line 270
    .line 271
    or-int v8, v8, v17

    .line 272
    .line 273
    goto :goto_13

    .line 274
    :cond_1b
    and-int v2, v0, v17

    .line 275
    .line 276
    if-nez v2, :cond_1d

    .line 277
    .line 278
    invoke-interface {v3, v10}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    if-eqz v2, :cond_1c

    .line 283
    .line 284
    const/high16 v2, 0x20000000

    .line 285
    .line 286
    goto :goto_12

    .line 287
    :cond_1c
    const/high16 v2, 0x10000000

    .line 288
    .line 289
    :goto_12
    or-int/2addr v8, v2

    .line 290
    :cond_1d
    :goto_13
    const v2, 0x12492493

    .line 291
    .line 292
    .line 293
    and-int/2addr v2, v8

    .line 294
    const v14, 0x12492492

    .line 295
    .line 296
    .line 297
    if-ne v2, v14, :cond_20

    .line 298
    .line 299
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    if-nez v2, :cond_1e

    .line 304
    .line 305
    goto :goto_15

    .line 306
    :cond_1e
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 307
    .line 308
    .line 309
    move-object v11, v3

    .line 310
    :cond_1f
    :goto_14
    move-object v1, v5

    .line 311
    goto/16 :goto_1b

    .line 312
    .line 313
    :cond_20
    :goto_15
    if-eqz v4, :cond_21

    .line 314
    .line 315
    sget-object v2, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 316
    .line 317
    move-object v5, v2

    .line 318
    :cond_21
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    if-eqz v2, :cond_22

    .line 323
    .line 324
    const/4 v2, -0x1

    .line 325
    const-string v4, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:1861)"

    .line 326
    .line 327
    const v14, -0x14657adf

    .line 328
    .line 329
    .line 330
    invoke-static {v14, v8, v2, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 331
    .line 332
    .line 333
    :cond_22
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-nez v2, :cond_33

    .line 338
    .line 339
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 340
    .line 341
    cmpg-float v2, v7, v2

    .line 342
    .line 343
    if-nez v2, :cond_23

    .line 344
    .line 345
    const/4 v2, 0x1

    .line 346
    goto :goto_16

    .line 347
    :cond_23
    const/4 v2, 0x0

    .line 348
    :goto_16
    if-nez v2, :cond_33

    .line 349
    .line 350
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalDensity()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    check-cast v2, Landroidx/compose/ui/unit/Density;

    .line 359
    .line 360
    invoke-interface {v2, v7}, Landroidx/compose/ui/unit/Density;->toPx-0680j_4(F)F

    .line 361
    .line 362
    .line 363
    move-result v2

    .line 364
    const/4 v14, 0x0

    .line 365
    cmpg-float v16, v2, v14

    .line 366
    .line 367
    if-gez v16, :cond_24

    .line 368
    .line 369
    move v2, v14

    .line 370
    :cond_24
    const/high16 v16, 0x70000000

    .line 371
    .line 372
    and-int v8, v8, v16

    .line 373
    .line 374
    const/high16 v14, 0x20000000

    .line 375
    .line 376
    if-ne v8, v14, :cond_25

    .line 377
    .line 378
    const/4 v14, 0x1

    .line 379
    goto :goto_17

    .line 380
    :cond_25
    const/4 v14, 0x0

    .line 381
    :goto_17
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 382
    .line 383
    .line 384
    move-result v17

    .line 385
    or-int v14, v14, v17

    .line 386
    .line 387
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    if-nez v14, :cond_26

    .line 392
    .line 393
    sget-object v14, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 394
    .line 395
    invoke-virtual {v14}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v14

    .line 399
    if-ne v4, v14, :cond_27

    .line 400
    .line 401
    :cond_26
    new-instance v4, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$2$1;

    .line 402
    .line 403
    invoke-direct {v4, v10, v2}, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$2$1;-><init>(Landroidx/compose/material3/TopAppBarScrollBehavior;F)V

    .line 404
    .line 405
    .line 406
    invoke-interface {v3, v4}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 407
    .line 408
    .line 409
    :cond_27
    check-cast v4, Ls9/a;

    .line 410
    .line 411
    const/4 v2, 0x0

    .line 412
    invoke-static {v4, v3, v2}, Landroidx/compose/runtime/EffectsKt;->SideEffect(Ls9/a;Landroidx/compose/runtime/Composer;I)V

    .line 413
    .line 414
    .line 415
    const/high16 v14, 0x20000000

    .line 416
    .line 417
    if-ne v8, v14, :cond_28

    .line 418
    .line 419
    const/4 v2, 0x1

    .line 420
    goto :goto_18

    .line 421
    :cond_28
    const/4 v2, 0x0

    .line 422
    :goto_18
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v4

    .line 426
    if-nez v2, :cond_29

    .line 427
    .line 428
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 429
    .line 430
    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    if-ne v4, v2, :cond_2a

    .line 435
    .line 436
    :cond_29
    new-instance v2, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$colorTransitionFraction$2$1;

    .line 437
    .line 438
    invoke-direct {v2, v10}, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$colorTransitionFraction$2$1;-><init>(Landroidx/compose/material3/TopAppBarScrollBehavior;)V

    .line 439
    .line 440
    .line 441
    invoke-static {v2}, Landroidx/compose/runtime/SnapshotStateKt;->derivedStateOf(Ls9/a;)Landroidx/compose/runtime/State;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    invoke-interface {v3, v4}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 446
    .line 447
    .line 448
    :cond_2a
    check-cast v4, Landroidx/compose/runtime/State;

    .line 449
    .line 450
    invoke-static {v4}, Landroidx/compose/material3/AppBarKt;->SingleRowTopAppBar_cJHQLPU$lambda$9(Landroidx/compose/runtime/State;)F

    .line 451
    .line 452
    .line 453
    move-result v2

    .line 454
    invoke-virtual {v9, v2}, Landroidx/compose/material3/TopAppBarColors;->containerColor-vNxB06k$material3_release(F)J

    .line 455
    .line 456
    .line 457
    move-result-wide v17

    .line 458
    const/high16 v2, 0x43c80000    # 400.0f

    .line 459
    .line 460
    const/4 v4, 0x5

    .line 461
    const/4 v14, 0x0

    .line 462
    const/4 v0, 0x0

    .line 463
    invoke-static {v0, v2, v14, v4, v14}, Landroidx/compose/animation/core/AnimationSpecKt;->spring$default(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/SpringSpec;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    move-wide/from16 v11, v17

    .line 468
    .line 469
    const/16 v17, 0x30

    .line 470
    .line 471
    const/16 v18, 0xc

    .line 472
    .line 473
    move-object v2, v14

    .line 474
    const/4 v15, 0x0

    .line 475
    move-object v13, v0

    .line 476
    move-object/from16 v16, v3

    .line 477
    .line 478
    const/4 v0, 0x1

    .line 479
    const/high16 v3, 0x20000000

    .line 480
    .line 481
    invoke-static/range {v11 .. v18}, Landroidx/compose/animation/SingleValueAnimationKt;->animateColorAsState-euL9pac(JLandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Ls9/c;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    move-object/from16 v11, v16

    .line 486
    .line 487
    new-instance v12, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$actionsRow$1;

    .line 488
    .line 489
    invoke-direct {v12, v6}, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$actionsRow$1;-><init>(Ls9/f;)V

    .line 490
    .line 491
    .line 492
    const/16 v13, 0x36

    .line 493
    .line 494
    const v14, 0x51ac10ea

    .line 495
    .line 496
    .line 497
    invoke-static {v14, v0, v12, v11, v13}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 498
    .line 499
    .line 500
    move-result-object v16

    .line 501
    const v12, -0x4724f825

    .line 502
    .line 503
    .line 504
    invoke-interface {v11, v12}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 505
    .line 506
    .line 507
    if-eqz v10, :cond_31

    .line 508
    .line 509
    invoke-interface {v10}, Landroidx/compose/material3/TopAppBarScrollBehavior;->isPinned()Z

    .line 510
    .line 511
    .line 512
    move-result v12

    .line 513
    if-nez v12, :cond_31

    .line 514
    .line 515
    sget-object v20, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 516
    .line 517
    sget-object v22, Landroidx/compose/foundation/gestures/Orientation;->Vertical:Landroidx/compose/foundation/gestures/Orientation;

    .line 518
    .line 519
    if-ne v8, v3, :cond_2b

    .line 520
    .line 521
    move v14, v0

    .line 522
    goto :goto_19

    .line 523
    :cond_2b
    const/4 v14, 0x0

    .line 524
    :goto_19
    invoke-interface {v11}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v12

    .line 528
    if-nez v14, :cond_2c

    .line 529
    .line 530
    sget-object v13, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 531
    .line 532
    invoke-virtual {v13}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v13

    .line 536
    if-ne v12, v13, :cond_2d

    .line 537
    .line 538
    :cond_2c
    new-instance v12, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$appBarDragModifier$1$1;

    .line 539
    .line 540
    invoke-direct {v12, v10}, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$appBarDragModifier$1$1;-><init>(Landroidx/compose/material3/TopAppBarScrollBehavior;)V

    .line 541
    .line 542
    .line 543
    invoke-interface {v11, v12}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    :cond_2d
    check-cast v12, Ls9/c;

    .line 547
    .line 548
    const/4 v13, 0x0

    .line 549
    invoke-static {v12, v11, v13}, Landroidx/compose/foundation/gestures/DraggableKt;->rememberDraggableState(Ls9/c;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/DraggableState;

    .line 550
    .line 551
    .line 552
    move-result-object v21

    .line 553
    if-ne v8, v3, :cond_2e

    .line 554
    .line 555
    move v13, v0

    .line 556
    :cond_2e
    invoke-interface {v11}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    if-nez v13, :cond_2f

    .line 561
    .line 562
    sget-object v8, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 563
    .line 564
    invoke-virtual {v8}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v8

    .line 568
    if-ne v3, v8, :cond_30

    .line 569
    .line 570
    :cond_2f
    new-instance v3, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1;

    .line 571
    .line 572
    invoke-direct {v3, v10, v2}, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1;-><init>(Landroidx/compose/material3/TopAppBarScrollBehavior;Li9/e;)V

    .line 573
    .line 574
    .line 575
    invoke-interface {v11, v3}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 576
    .line 577
    .line 578
    :cond_30
    move-object/from16 v27, v3

    .line 579
    .line 580
    check-cast v27, Ls9/f;

    .line 581
    .line 582
    const/16 v29, 0xbc

    .line 583
    .line 584
    const/16 v30, 0x0

    .line 585
    .line 586
    const/16 v23, 0x0

    .line 587
    .line 588
    const/16 v24, 0x0

    .line 589
    .line 590
    const/16 v25, 0x0

    .line 591
    .line 592
    const/16 v26, 0x0

    .line 593
    .line 594
    const/16 v28, 0x0

    .line 595
    .line 596
    invoke-static/range {v20 .. v30}, Landroidx/compose/foundation/gestures/DraggableKt;->draggable$default(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/DraggableState;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLs9/f;Ls9/f;ZILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 597
    .line 598
    .line 599
    move-result-object v2

    .line 600
    goto :goto_1a

    .line 601
    :cond_31
    sget-object v2, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 602
    .line 603
    :goto_1a
    invoke-interface {v11}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 604
    .line 605
    .line 606
    invoke-interface {v5, v2}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    invoke-static {v4}, Landroidx/compose/material3/AppBarKt;->SingleRowTopAppBar_cJHQLPU$lambda$10(Landroidx/compose/runtime/State;)J

    .line 611
    .line 612
    .line 613
    move-result-wide v3

    .line 614
    new-instance v7, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$3;

    .line 615
    .line 616
    move-object/from16 v12, p1

    .line 617
    .line 618
    move-object/from16 v13, p2

    .line 619
    .line 620
    move/from16 v14, p3

    .line 621
    .line 622
    move-object/from16 v15, p4

    .line 623
    .line 624
    move-object/from16 v8, p7

    .line 625
    .line 626
    move-object v1, v11

    .line 627
    move-object v11, v9

    .line 628
    move/from16 v9, p6

    .line 629
    .line 630
    invoke-direct/range {v7 .. v16}, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$3;-><init>(Landroidx/compose/foundation/layout/WindowInsets;FLandroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/material3/TopAppBarColors;Ls9/e;Landroidx/compose/ui/text/TextStyle;ZLs9/e;Ls9/e;)V

    .line 631
    .line 632
    .line 633
    const/16 v8, 0x36

    .line 634
    .line 635
    const v9, -0x73db1c9a

    .line 636
    .line 637
    .line 638
    invoke-static {v9, v0, v7, v1, v8}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 639
    .line 640
    .line 641
    move-result-object v16

    .line 642
    const/high16 v18, 0xc00000

    .line 643
    .line 644
    const/16 v19, 0x7a

    .line 645
    .line 646
    const/4 v8, 0x0

    .line 647
    const-wide/16 v11, 0x0

    .line 648
    .line 649
    const/4 v13, 0x0

    .line 650
    const/4 v14, 0x0

    .line 651
    const/4 v15, 0x0

    .line 652
    move-object/from16 v17, v1

    .line 653
    .line 654
    move-object v7, v2

    .line 655
    move-wide v9, v3

    .line 656
    invoke-static/range {v7 .. v19}, Landroidx/compose/material3/SurfaceKt;->Surface-T9BRK9s(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 657
    .line 658
    .line 659
    move-object/from16 v11, v17

    .line 660
    .line 661
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 662
    .line 663
    .line 664
    move-result v0

    .line 665
    if-eqz v0, :cond_1f

    .line 666
    .line 667
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 668
    .line 669
    .line 670
    goto/16 :goto_14

    .line 671
    .line 672
    :goto_1b
    invoke-interface {v11}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 673
    .line 674
    .line 675
    move-result-object v13

    .line 676
    if-eqz v13, :cond_32

    .line 677
    .line 678
    new-instance v0, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$4;

    .line 679
    .line 680
    move-object/from16 v2, p1

    .line 681
    .line 682
    move-object/from16 v3, p2

    .line 683
    .line 684
    move/from16 v4, p3

    .line 685
    .line 686
    move-object/from16 v5, p4

    .line 687
    .line 688
    move/from16 v7, p6

    .line 689
    .line 690
    move-object/from16 v8, p7

    .line 691
    .line 692
    move-object/from16 v9, p8

    .line 693
    .line 694
    move-object/from16 v10, p9

    .line 695
    .line 696
    move/from16 v11, p11

    .line 697
    .line 698
    move/from16 v12, p12

    .line 699
    .line 700
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/AppBarKt$SingleRowTopAppBar$4;-><init>(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;ZLs9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V

    .line 701
    .line 702
    .line 703
    invoke-interface {v13, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 704
    .line 705
    .line 706
    :cond_32
    return-void

    .line 707
    :cond_33
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 708
    .line 709
    const-string v1, "The expandedHeight is expected to be specified and finite"

    .line 710
    .line 711
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 712
    .line 713
    .line 714
    throw v0
.end method

.method private static final SingleRowTopAppBar_cJHQLPU$lambda$10(Landroidx/compose/runtime/State;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/State<",
            "Landroidx/compose/ui/graphics/Color;",
            ">;)J"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/Color;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final SingleRowTopAppBar_cJHQLPU$lambda$9(Landroidx/compose/runtime/State;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/State<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final synthetic TopAppBar(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
    .locals 20
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Ld9/e;
    .end annotation

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const v0, 0x71a0a371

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
    move-object/from16 v9, p0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 22
    .line 23
    move-object/from16 v9, p0

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    if-eqz v3, :cond_4

    .line 42
    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 44
    .line 45
    :cond_3
    move-object/from16 v4, p1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v4, v8, 0x30

    .line 49
    .line 50
    if-nez v4, :cond_3

    .line 51
    .line 52
    move-object/from16 v4, p1

    .line 53
    .line 54
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_5

    .line 59
    .line 60
    const/16 v5, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v5, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v2, v5

    .line 66
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 67
    .line 68
    if-eqz v5, :cond_7

    .line 69
    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 71
    .line 72
    :cond_6
    move-object/from16 v6, p2

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v6, v8, 0x180

    .line 76
    .line 77
    if-nez v6, :cond_6

    .line 78
    .line 79
    move-object/from16 v6, p2

    .line 80
    .line 81
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_8

    .line 86
    .line 87
    const/16 v7, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v7, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v2, v7

    .line 93
    :goto_5
    and-int/lit8 v7, p9, 0x8

    .line 94
    .line 95
    if-eqz v7, :cond_a

    .line 96
    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 98
    .line 99
    :cond_9
    move-object/from16 v10, p3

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
    move-object/from16 v10, p3

    .line 107
    .line 108
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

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
    const/high16 v12, 0x30000

    .line 148
    .line 149
    and-int/2addr v12, v8

    .line 150
    if-nez v12, :cond_11

    .line 151
    .line 152
    and-int/lit8 v12, p9, 0x20

    .line 153
    .line 154
    if-nez v12, :cond_f

    .line 155
    .line 156
    move-object/from16 v12, p5

    .line 157
    .line 158
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v13

    .line 162
    if-eqz v13, :cond_10

    .line 163
    .line 164
    const/high16 v13, 0x20000

    .line 165
    .line 166
    goto :goto_a

    .line 167
    :cond_f
    move-object/from16 v12, p5

    .line 168
    .line 169
    :cond_10
    const/high16 v13, 0x10000

    .line 170
    .line 171
    :goto_a
    or-int/2addr v2, v13

    .line 172
    goto :goto_b

    .line 173
    :cond_11
    move-object/from16 v12, p5

    .line 174
    .line 175
    :goto_b
    and-int/lit8 v13, p9, 0x40

    .line 176
    .line 177
    const/high16 v14, 0x180000

    .line 178
    .line 179
    if-eqz v13, :cond_13

    .line 180
    .line 181
    or-int/2addr v2, v14

    .line 182
    :cond_12
    move-object/from16 v14, p6

    .line 183
    .line 184
    goto :goto_d

    .line 185
    :cond_13
    and-int/2addr v14, v8

    .line 186
    if-nez v14, :cond_12

    .line 187
    .line 188
    move-object/from16 v14, p6

    .line 189
    .line 190
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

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
    move-object/from16 v17, v1

    .line 222
    .line 223
    move-object v2, v4

    .line 224
    move-object v3, v6

    .line 225
    move-object v4, v10

    .line 226
    move-object v5, v11

    .line 227
    move-object v6, v12

    .line 228
    move-object v7, v14

    .line 229
    goto/16 :goto_13

    .line 230
    .line 231
    :cond_16
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 232
    .line 233
    .line 234
    and-int/lit8 v0, v8, 0x1

    .line 235
    .line 236
    const v15, -0x70001

    .line 237
    .line 238
    .line 239
    const v17, -0xe001

    .line 240
    .line 241
    .line 242
    if-eqz v0, :cond_1a

    .line 243
    .line 244
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    if-eqz v0, :cond_17

    .line 249
    .line 250
    goto :goto_f

    .line 251
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 252
    .line 253
    .line 254
    and-int/lit8 v0, p9, 0x10

    .line 255
    .line 256
    if-eqz v0, :cond_18

    .line 257
    .line 258
    and-int v2, v2, v17

    .line 259
    .line 260
    :cond_18
    and-int/lit8 v0, p9, 0x20

    .line 261
    .line 262
    if-eqz v0, :cond_19

    .line 263
    .line 264
    and-int/2addr v2, v15

    .line 265
    :cond_19
    move-object v15, v12

    .line 266
    move-object/from16 v16, v14

    .line 267
    .line 268
    const v0, 0x71a0a371

    .line 269
    .line 270
    .line 271
    move-object v12, v10

    .line 272
    move-object v14, v11

    .line 273
    move-object v10, v4

    .line 274
    move-object v11, v6

    .line 275
    goto :goto_12

    .line 276
    :cond_1a
    :goto_f
    if-eqz v3, :cond_1b

    .line 277
    .line 278
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 279
    .line 280
    goto :goto_10

    .line 281
    :cond_1b
    move-object v0, v4

    .line 282
    :goto_10
    if-eqz v5, :cond_1c

    .line 283
    .line 284
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 285
    .line 286
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-1$material3_release()Ls9/e;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    move-object v6, v3

    .line 291
    :cond_1c
    if-eqz v7, :cond_1d

    .line 292
    .line 293
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 294
    .line 295
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-2$material3_release()Ls9/f;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    move-object v10, v3

    .line 300
    :cond_1d
    and-int/lit8 v3, p9, 0x10

    .line 301
    .line 302
    const/4 v4, 0x6

    .line 303
    if-eqz v3, :cond_1e

    .line 304
    .line 305
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 306
    .line 307
    invoke-virtual {v3, v1, v4}, Landroidx/compose/material3/TopAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    and-int v2, v2, v17

    .line 312
    .line 313
    move-object v11, v3

    .line 314
    :cond_1e
    and-int/lit8 v3, p9, 0x20

    .line 315
    .line 316
    if-eqz v3, :cond_1f

    .line 317
    .line 318
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 319
    .line 320
    invoke-virtual {v3, v1, v4}, Landroidx/compose/material3/TopAppBarDefaults;->topAppBarColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    and-int/2addr v2, v15

    .line 325
    move-object v12, v3

    .line 326
    :cond_1f
    if-eqz v13, :cond_20

    .line 327
    .line 328
    const/4 v3, 0x0

    .line 329
    move-object/from16 v16, v3

    .line 330
    .line 331
    move-object v14, v11

    .line 332
    move-object v15, v12

    .line 333
    move-object v11, v6

    .line 334
    move-object v12, v10

    .line 335
    move-object v10, v0

    .line 336
    :goto_11
    const v0, 0x71a0a371

    .line 337
    .line 338
    .line 339
    goto :goto_12

    .line 340
    :cond_20
    move-object v15, v12

    .line 341
    move-object/from16 v16, v14

    .line 342
    .line 343
    move-object v12, v10

    .line 344
    move-object v14, v11

    .line 345
    move-object v10, v0

    .line 346
    move-object v11, v6

    .line 347
    goto :goto_11

    .line 348
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 349
    .line 350
    .line 351
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 352
    .line 353
    .line 354
    move-result v3

    .line 355
    if-eqz v3, :cond_21

    .line 356
    .line 357
    const/4 v3, -0x1

    .line 358
    const-string v4, "androidx.compose.material3.TopAppBar (AppBar.kt:146)"

    .line 359
    .line 360
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 361
    .line 362
    .line 363
    :cond_21
    sget-object v0, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 364
    .line 365
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarDefaults;->getTopAppBarExpandedHeight-D9Ej5fM()F

    .line 366
    .line 367
    .line 368
    move-result v13

    .line 369
    and-int/lit8 v0, v2, 0xe

    .line 370
    .line 371
    or-int/lit16 v0, v0, 0x6000

    .line 372
    .line 373
    and-int/lit8 v3, v2, 0x70

    .line 374
    .line 375
    or-int/2addr v0, v3

    .line 376
    and-int/lit16 v3, v2, 0x380

    .line 377
    .line 378
    or-int/2addr v0, v3

    .line 379
    and-int/lit16 v3, v2, 0x1c00

    .line 380
    .line 381
    or-int/2addr v0, v3

    .line 382
    shl-int/lit8 v2, v2, 0x3

    .line 383
    .line 384
    const/high16 v3, 0x70000

    .line 385
    .line 386
    and-int/2addr v3, v2

    .line 387
    or-int/2addr v0, v3

    .line 388
    const/high16 v3, 0x380000

    .line 389
    .line 390
    and-int/2addr v3, v2

    .line 391
    or-int/2addr v0, v3

    .line 392
    const/high16 v3, 0x1c00000

    .line 393
    .line 394
    and-int/2addr v2, v3

    .line 395
    or-int v18, v0, v2

    .line 396
    .line 397
    const/16 v19, 0x0

    .line 398
    .line 399
    move-object/from16 v17, v1

    .line 400
    .line 401
    invoke-static/range {v9 .. v19}, Landroidx/compose/material3/AppBarKt;->TopAppBar-GHTll3U(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V

    .line 402
    .line 403
    .line 404
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    if-eqz v0, :cond_22

    .line 409
    .line 410
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 411
    .line 412
    .line 413
    :cond_22
    move-object v2, v10

    .line 414
    move-object v3, v11

    .line 415
    move-object v4, v12

    .line 416
    move-object v5, v14

    .line 417
    move-object v6, v15

    .line 418
    move-object/from16 v7, v16

    .line 419
    .line 420
    :goto_13
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 421
    .line 422
    .line 423
    move-result-object v10

    .line 424
    if-eqz v10, :cond_23

    .line 425
    .line 426
    new-instance v0, Landroidx/compose/material3/AppBarKt$TopAppBar$1;

    .line 427
    .line 428
    move-object/from16 v1, p0

    .line 429
    .line 430
    move/from16 v9, p9

    .line 431
    .line 432
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/AppBarKt$TopAppBar$1;-><init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V

    .line 433
    .line 434
    .line 435
    invoke-interface {v10, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 436
    .line 437
    .line 438
    :cond_23
    return-void
.end method

.method public static final TopAppBar-GHTll3U(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
    .locals 24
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
            "Ls9/e;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/f;",
            "F",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/material3/TopAppBarColors;",
            "Landroidx/compose/material3/TopAppBarScrollBehavior;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v9, p9

    .line 2
    .line 3
    move/from16 v10, p10

    .line 4
    .line 5
    const v0, 0xd7ac143

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p8

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v2, v9, 0x6

    .line 19
    .line 20
    move-object/from16 v12, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v9, 0x6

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
    or-int/2addr v2, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v9

    .line 41
    :goto_1
    and-int/lit8 v3, v10, 0x2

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
    and-int/lit8 v4, v9, 0x30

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
    and-int/lit8 v5, v10, 0x4

    .line 69
    .line 70
    if-eqz v5, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v6, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v9, 0x180

    .line 78
    .line 79
    if-nez v6, :cond_6

    .line 80
    .line 81
    move-object/from16 v6, p2

    .line 82
    .line 83
    invoke-interface {v1, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_8

    .line 88
    .line 89
    const/16 v7, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v7, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v7

    .line 95
    :goto_5
    and-int/lit8 v7, v10, 0x8

    .line 96
    .line 97
    if-eqz v7, :cond_a

    .line 98
    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 100
    .line 101
    :cond_9
    move-object/from16 v8, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v8, v9, 0xc00

    .line 105
    .line 106
    if-nez v8, :cond_9

    .line 107
    .line 108
    move-object/from16 v8, p3

    .line 109
    .line 110
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v11

    .line 122
    :goto_7
    and-int/lit8 v11, v10, 0x10

    .line 123
    .line 124
    if-eqz v11, :cond_d

    .line 125
    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 127
    .line 128
    :cond_c
    move/from16 v13, p4

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v13, v9, 0x6000

    .line 132
    .line 133
    if-nez v13, :cond_c

    .line 134
    .line 135
    move/from16 v13, p4

    .line 136
    .line 137
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 138
    .line 139
    .line 140
    move-result v14

    .line 141
    if-eqz v14, :cond_e

    .line 142
    .line 143
    const/16 v14, 0x4000

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v14, 0x2000

    .line 147
    .line 148
    :goto_8
    or-int/2addr v2, v14

    .line 149
    :goto_9
    const/high16 v14, 0x30000

    .line 150
    .line 151
    and-int/2addr v14, v9

    .line 152
    if-nez v14, :cond_11

    .line 153
    .line 154
    and-int/lit8 v14, v10, 0x20

    .line 155
    .line 156
    if-nez v14, :cond_f

    .line 157
    .line 158
    move-object/from16 v14, p5

    .line 159
    .line 160
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v15

    .line 164
    if-eqz v15, :cond_10

    .line 165
    .line 166
    const/high16 v15, 0x20000

    .line 167
    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move-object/from16 v14, p5

    .line 170
    .line 171
    :cond_10
    const/high16 v15, 0x10000

    .line 172
    .line 173
    :goto_a
    or-int/2addr v2, v15

    .line 174
    goto :goto_b

    .line 175
    :cond_11
    move-object/from16 v14, p5

    .line 176
    .line 177
    :goto_b
    const/high16 v15, 0x180000

    .line 178
    .line 179
    and-int/2addr v15, v9

    .line 180
    if-nez v15, :cond_14

    .line 181
    .line 182
    and-int/lit8 v15, v10, 0x40

    .line 183
    .line 184
    if-nez v15, :cond_12

    .line 185
    .line 186
    move-object/from16 v15, p6

    .line 187
    .line 188
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v16

    .line 192
    if-eqz v16, :cond_13

    .line 193
    .line 194
    const/high16 v16, 0x100000

    .line 195
    .line 196
    goto :goto_c

    .line 197
    :cond_12
    move-object/from16 v15, p6

    .line 198
    .line 199
    :cond_13
    const/high16 v16, 0x80000

    .line 200
    .line 201
    :goto_c
    or-int v2, v2, v16

    .line 202
    .line 203
    goto :goto_d

    .line 204
    :cond_14
    move-object/from16 v15, p6

    .line 205
    .line 206
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 207
    .line 208
    const/high16 v17, 0xc00000

    .line 209
    .line 210
    if-eqz v0, :cond_16

    .line 211
    .line 212
    or-int v2, v2, v17

    .line 213
    .line 214
    :cond_15
    move/from16 v17, v0

    .line 215
    .line 216
    move-object/from16 v0, p7

    .line 217
    .line 218
    goto :goto_f

    .line 219
    :cond_16
    and-int v17, v9, v17

    .line 220
    .line 221
    if-nez v17, :cond_15

    .line 222
    .line 223
    move/from16 v17, v0

    .line 224
    .line 225
    move-object/from16 v0, p7

    .line 226
    .line 227
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v18

    .line 231
    if-eqz v18, :cond_17

    .line 232
    .line 233
    const/high16 v18, 0x800000

    .line 234
    .line 235
    goto :goto_e

    .line 236
    :cond_17
    const/high16 v18, 0x400000

    .line 237
    .line 238
    :goto_e
    or-int v2, v2, v18

    .line 239
    .line 240
    :goto_f
    const v18, 0x492493

    .line 241
    .line 242
    .line 243
    and-int v0, v2, v18

    .line 244
    .line 245
    move/from16 p8, v2

    .line 246
    .line 247
    const v2, 0x492492

    .line 248
    .line 249
    .line 250
    if-ne v0, v2, :cond_19

    .line 251
    .line 252
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-nez v0, :cond_18

    .line 257
    .line 258
    goto :goto_10

    .line 259
    :cond_18
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 260
    .line 261
    .line 262
    move-object/from16 v21, v1

    .line 263
    .line 264
    move-object v2, v4

    .line 265
    move-object v3, v6

    .line 266
    move-object v4, v8

    .line 267
    move v5, v13

    .line 268
    move-object v6, v14

    .line 269
    move-object v7, v15

    .line 270
    move-object/from16 v8, p7

    .line 271
    .line 272
    goto/16 :goto_19

    .line 273
    .line 274
    :cond_19
    :goto_10
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 275
    .line 276
    .line 277
    and-int/lit8 v0, v9, 0x1

    .line 278
    .line 279
    const v18, -0x70001

    .line 280
    .line 281
    .line 282
    const v19, -0x380001

    .line 283
    .line 284
    .line 285
    const/4 v2, 0x6

    .line 286
    if-eqz v0, :cond_1d

    .line 287
    .line 288
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-eqz v0, :cond_1a

    .line 293
    .line 294
    goto :goto_12

    .line 295
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 296
    .line 297
    .line 298
    and-int/lit8 v0, v10, 0x20

    .line 299
    .line 300
    if-eqz v0, :cond_1b

    .line 301
    .line 302
    and-int v0, p8, v18

    .line 303
    .line 304
    goto :goto_11

    .line 305
    :cond_1b
    move/from16 v0, p8

    .line 306
    .line 307
    :goto_11
    and-int/lit8 v3, v10, 0x40

    .line 308
    .line 309
    if-eqz v3, :cond_1c

    .line 310
    .line 311
    and-int v0, v0, v19

    .line 312
    .line 313
    :cond_1c
    move-object/from16 v20, p7

    .line 314
    .line 315
    move-object v11, v4

    .line 316
    move-object/from16 v16, v8

    .line 317
    .line 318
    move-object/from16 v18, v14

    .line 319
    .line 320
    move-object/from16 v19, v15

    .line 321
    .line 322
    const v3, 0xd7ac143

    .line 323
    .line 324
    .line 325
    move v4, v0

    .line 326
    move-object v15, v6

    .line 327
    move v0, v13

    .line 328
    goto/16 :goto_16

    .line 329
    .line 330
    :cond_1d
    :goto_12
    if-eqz v3, :cond_1e

    .line 331
    .line 332
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 333
    .line 334
    goto :goto_13

    .line 335
    :cond_1e
    move-object v0, v4

    .line 336
    :goto_13
    if-eqz v5, :cond_1f

    .line 337
    .line 338
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 339
    .line 340
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-3$material3_release()Ls9/e;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    move-object v6, v3

    .line 345
    :cond_1f
    if-eqz v7, :cond_20

    .line 346
    .line 347
    sget-object v3, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->INSTANCE:Landroidx/compose/material3/ComposableSingletons$AppBarKt;

    .line 348
    .line 349
    invoke-virtual {v3}, Landroidx/compose/material3/ComposableSingletons$AppBarKt;->getLambda-4$material3_release()Ls9/f;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    move-object v8, v3

    .line 354
    :cond_20
    if-eqz v11, :cond_21

    .line 355
    .line 356
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 357
    .line 358
    invoke-virtual {v3}, Landroidx/compose/material3/TopAppBarDefaults;->getTopAppBarExpandedHeight-D9Ej5fM()F

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    move v13, v3

    .line 363
    :cond_21
    and-int/lit8 v3, v10, 0x20

    .line 364
    .line 365
    if-eqz v3, :cond_22

    .line 366
    .line 367
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 368
    .line 369
    invoke-virtual {v3, v1, v2}, Landroidx/compose/material3/TopAppBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    and-int v4, p8, v18

    .line 374
    .line 375
    move-object v14, v3

    .line 376
    goto :goto_14

    .line 377
    :cond_22
    move/from16 v4, p8

    .line 378
    .line 379
    :goto_14
    and-int/lit8 v3, v10, 0x40

    .line 380
    .line 381
    if-eqz v3, :cond_23

    .line 382
    .line 383
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 384
    .line 385
    invoke-virtual {v3, v1, v2}, Landroidx/compose/material3/TopAppBarDefaults;->topAppBarColors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    and-int v4, v4, v19

    .line 390
    .line 391
    move-object v15, v3

    .line 392
    :cond_23
    if-eqz v17, :cond_24

    .line 393
    .line 394
    const/4 v3, 0x0

    .line 395
    move-object v11, v0

    .line 396
    move-object/from16 v20, v3

    .line 397
    .line 398
    :goto_15
    move-object/from16 v16, v8

    .line 399
    .line 400
    move v0, v13

    .line 401
    move-object/from16 v18, v14

    .line 402
    .line 403
    move-object/from16 v19, v15

    .line 404
    .line 405
    const v3, 0xd7ac143

    .line 406
    .line 407
    .line 408
    move-object v15, v6

    .line 409
    goto :goto_16

    .line 410
    :cond_24
    move-object/from16 v20, p7

    .line 411
    .line 412
    move-object v11, v0

    .line 413
    goto :goto_15

    .line 414
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 415
    .line 416
    .line 417
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 418
    .line 419
    .line 420
    move-result v5

    .line 421
    if-eqz v5, :cond_25

    .line 422
    .line 423
    const/4 v5, -0x1

    .line 424
    const-string v6, "androidx.compose.material3.TopAppBar (AppBar.kt:208)"

    .line 425
    .line 426
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 427
    .line 428
    .line 429
    :cond_25
    sget-object v3, Landroidx/compose/material3/tokens/TopAppBarSmallTokens;->INSTANCE:Landroidx/compose/material3/tokens/TopAppBarSmallTokens;

    .line 430
    .line 431
    invoke-virtual {v3}, Landroidx/compose/material3/tokens/TopAppBarSmallTokens;->getHeadlineFont()Landroidx/compose/material3/tokens/TypographyKeyTokens;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    invoke-static {v3, v1, v2}, Landroidx/compose/material3/TypographyKt;->getValue(Landroidx/compose/material3/tokens/TypographyKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;

    .line 436
    .line 437
    .line 438
    move-result-object v13

    .line 439
    sget-object v3, Landroidx/compose/ui/unit/Dp;->Companion:Landroidx/compose/ui/unit/Dp$Companion;

    .line 440
    .line 441
    invoke-virtual {v3}, Landroidx/compose/ui/unit/Dp$Companion;->getUnspecified-D9Ej5fM()F

    .line 442
    .line 443
    .line 444
    move-result v5

    .line 445
    invoke-static {v0, v5}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 446
    .line 447
    .line 448
    move-result v5

    .line 449
    if-nez v5, :cond_27

    .line 450
    .line 451
    invoke-virtual {v3}, Landroidx/compose/ui/unit/Dp$Companion;->getInfinity-D9Ej5fM()F

    .line 452
    .line 453
    .line 454
    move-result v3

    .line 455
    invoke-static {v0, v3}, Landroidx/compose/ui/unit/Dp;->equals-impl0(FF)Z

    .line 456
    .line 457
    .line 458
    move-result v3

    .line 459
    if-eqz v3, :cond_26

    .line 460
    .line 461
    goto :goto_17

    .line 462
    :cond_26
    move/from16 v17, v0

    .line 463
    .line 464
    goto :goto_18

    .line 465
    :cond_27
    :goto_17
    sget-object v3, Landroidx/compose/material3/TopAppBarDefaults;->INSTANCE:Landroidx/compose/material3/TopAppBarDefaults;

    .line 466
    .line 467
    invoke-virtual {v3}, Landroidx/compose/material3/TopAppBarDefaults;->getTopAppBarExpandedHeight-D9Ej5fM()F

    .line 468
    .line 469
    .line 470
    move-result v3

    .line 471
    move/from16 v17, v3

    .line 472
    .line 473
    :goto_18
    shr-int/lit8 v3, v4, 0x3

    .line 474
    .line 475
    and-int/lit8 v3, v3, 0xe

    .line 476
    .line 477
    or-int/lit16 v3, v3, 0xc00

    .line 478
    .line 479
    shl-int/lit8 v5, v4, 0x3

    .line 480
    .line 481
    and-int/lit8 v5, v5, 0x70

    .line 482
    .line 483
    or-int/2addr v3, v5

    .line 484
    shl-int/lit8 v2, v4, 0x6

    .line 485
    .line 486
    const v4, 0xe000

    .line 487
    .line 488
    .line 489
    and-int/2addr v4, v2

    .line 490
    or-int/2addr v3, v4

    .line 491
    const/high16 v4, 0x70000

    .line 492
    .line 493
    and-int/2addr v4, v2

    .line 494
    or-int/2addr v3, v4

    .line 495
    const/high16 v4, 0x1c00000

    .line 496
    .line 497
    and-int/2addr v4, v2

    .line 498
    or-int/2addr v3, v4

    .line 499
    const/high16 v4, 0xe000000

    .line 500
    .line 501
    and-int/2addr v4, v2

    .line 502
    or-int/2addr v3, v4

    .line 503
    const/high16 v4, 0x70000000

    .line 504
    .line 505
    and-int/2addr v2, v4

    .line 506
    or-int v22, v3, v2

    .line 507
    .line 508
    const/16 v23, 0x0

    .line 509
    .line 510
    const/4 v14, 0x0

    .line 511
    move-object/from16 v21, v1

    .line 512
    .line 513
    invoke-static/range {v11 .. v23}, Landroidx/compose/material3/AppBarKt;->SingleRowTopAppBar-cJHQLPU(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;ZLs9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V

    .line 514
    .line 515
    .line 516
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    if-eqz v1, :cond_28

    .line 521
    .line 522
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 523
    .line 524
    .line 525
    :cond_28
    move v5, v0

    .line 526
    move-object v2, v11

    .line 527
    move-object v3, v15

    .line 528
    move-object/from16 v4, v16

    .line 529
    .line 530
    move-object/from16 v6, v18

    .line 531
    .line 532
    move-object/from16 v7, v19

    .line 533
    .line 534
    move-object/from16 v8, v20

    .line 535
    .line 536
    :goto_19
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 537
    .line 538
    .line 539
    move-result-object v11

    .line 540
    if-eqz v11, :cond_29

    .line 541
    .line 542
    new-instance v0, Landroidx/compose/material3/AppBarKt$TopAppBar$2;

    .line 543
    .line 544
    move-object/from16 v1, p0

    .line 545
    .line 546
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/AppBarKt$TopAppBar$2;-><init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V

    .line 547
    .line 548
    .line 549
    invoke-interface {v11, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 550
    .line 551
    .line 552
    :cond_29
    return-void
.end method

.method private static final TopAppBarLayout-kXwM9vE(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/ScrolledOffset;JJJLs9/e;Landroidx/compose/ui/text/TextStyle;FLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IZLs9/e;Ls9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 50
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/Modifier;",
            "Landroidx/compose/material3/ScrolledOffset;",
            "JJJ",
            "Ls9/e;",
            "Landroidx/compose/ui/text/TextStyle;",
            "F",
            "Landroidx/compose/foundation/layout/Arrangement$Vertical;",
            "Landroidx/compose/foundation/layout/Arrangement$Horizontal;",
            "IZ",
            "Ls9/e;",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v12, p11

    .line 6
    .line 7
    move-object/from16 v13, p12

    .line 8
    .line 9
    move/from16 v14, p13

    .line 10
    .line 11
    move/from16 v15, p14

    .line 12
    .line 13
    move-object/from16 v0, p15

    .line 14
    .line 15
    move-object/from16 v3, p16

    .line 16
    .line 17
    move/from16 v4, p18

    .line 18
    .line 19
    move/from16 v5, p19

    .line 20
    .line 21
    const v6, -0x2c40c538

    .line 22
    .line 23
    .line 24
    move-object/from16 v7, p17

    .line 25
    .line 26
    invoke-interface {v7, v6}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    and-int/lit8 v8, v4, 0x6

    .line 31
    .line 32
    if-nez v8, :cond_1

    .line 33
    .line 34
    invoke-interface {v7, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    if-eqz v8, :cond_0

    .line 39
    .line 40
    const/4 v8, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v8, 0x2

    .line 43
    :goto_0
    or-int/2addr v8, v4

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v8, v4

    .line 46
    :goto_1
    and-int/lit8 v11, v4, 0x30

    .line 47
    .line 48
    const/16 v16, 0x10

    .line 49
    .line 50
    if-nez v11, :cond_4

    .line 51
    .line 52
    and-int/lit8 v11, v4, 0x40

    .line 53
    .line 54
    if-nez v11, :cond_2

    .line 55
    .line 56
    invoke-interface {v7, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v11

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    invoke-interface {v7, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    :goto_2
    if-eqz v11, :cond_3

    .line 66
    .line 67
    const/16 v11, 0x20

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move/from16 v11, v16

    .line 71
    .line 72
    :goto_3
    or-int/2addr v8, v11

    .line 73
    :cond_4
    and-int/lit16 v11, v4, 0x180

    .line 74
    .line 75
    const/16 v17, 0x80

    .line 76
    .line 77
    const/16 v18, 0x100

    .line 78
    .line 79
    if-nez v11, :cond_6

    .line 80
    .line 81
    move-wide/from16 v10, p2

    .line 82
    .line 83
    invoke-interface {v7, v10, v11}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 84
    .line 85
    .line 86
    move-result v20

    .line 87
    if-eqz v20, :cond_5

    .line 88
    .line 89
    move/from16 v20, v18

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_5
    move/from16 v20, v17

    .line 93
    .line 94
    :goto_4
    or-int v8, v8, v20

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_6
    move-wide/from16 v10, p2

    .line 98
    .line 99
    :goto_5
    and-int/lit16 v9, v4, 0xc00

    .line 100
    .line 101
    const/16 v21, 0x400

    .line 102
    .line 103
    const/16 v22, 0x800

    .line 104
    .line 105
    move/from16 v23, v8

    .line 106
    .line 107
    if-nez v9, :cond_8

    .line 108
    .line 109
    move-wide/from16 v8, p4

    .line 110
    .line 111
    invoke-interface {v7, v8, v9}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 112
    .line 113
    .line 114
    move-result v24

    .line 115
    if-eqz v24, :cond_7

    .line 116
    .line 117
    move/from16 v24, v22

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_7
    move/from16 v24, v21

    .line 121
    .line 122
    :goto_6
    or-int v23, v23, v24

    .line 123
    .line 124
    goto :goto_7

    .line 125
    :cond_8
    move-wide/from16 v8, p4

    .line 126
    .line 127
    :goto_7
    and-int/lit16 v6, v4, 0x6000

    .line 128
    .line 129
    move-wide/from16 v8, p6

    .line 130
    .line 131
    if-nez v6, :cond_a

    .line 132
    .line 133
    invoke-interface {v7, v8, v9}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    if-eqz v6, :cond_9

    .line 138
    .line 139
    const/16 v6, 0x4000

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_9
    const/16 v6, 0x2000

    .line 143
    .line 144
    :goto_8
    or-int v23, v23, v6

    .line 145
    .line 146
    :cond_a
    const/high16 v6, 0x30000

    .line 147
    .line 148
    and-int/2addr v6, v4

    .line 149
    if-nez v6, :cond_c

    .line 150
    .line 151
    move-object/from16 v6, p8

    .line 152
    .line 153
    invoke-interface {v7, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v25

    .line 157
    if-eqz v25, :cond_b

    .line 158
    .line 159
    const/high16 v25, 0x20000

    .line 160
    .line 161
    goto :goto_9

    .line 162
    :cond_b
    const/high16 v25, 0x10000

    .line 163
    .line 164
    :goto_9
    or-int v23, v23, v25

    .line 165
    .line 166
    goto :goto_a

    .line 167
    :cond_c
    move-object/from16 v6, p8

    .line 168
    .line 169
    :goto_a
    const/high16 v25, 0x180000

    .line 170
    .line 171
    and-int v25, v4, v25

    .line 172
    .line 173
    move-object/from16 v4, p9

    .line 174
    .line 175
    if-nez v25, :cond_e

    .line 176
    .line 177
    invoke-interface {v7, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v25

    .line 181
    if-eqz v25, :cond_d

    .line 182
    .line 183
    const/high16 v25, 0x100000

    .line 184
    .line 185
    goto :goto_b

    .line 186
    :cond_d
    const/high16 v25, 0x80000

    .line 187
    .line 188
    :goto_b
    or-int v23, v23, v25

    .line 189
    .line 190
    :cond_e
    const/high16 v25, 0xc00000

    .line 191
    .line 192
    and-int v25, p18, v25

    .line 193
    .line 194
    move/from16 v4, p10

    .line 195
    .line 196
    if-nez v25, :cond_10

    .line 197
    .line 198
    invoke-interface {v7, v4}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 199
    .line 200
    .line 201
    move-result v25

    .line 202
    if-eqz v25, :cond_f

    .line 203
    .line 204
    const/high16 v25, 0x800000

    .line 205
    .line 206
    goto :goto_c

    .line 207
    :cond_f
    const/high16 v25, 0x400000

    .line 208
    .line 209
    :goto_c
    or-int v23, v23, v25

    .line 210
    .line 211
    :cond_10
    const/high16 v25, 0x6000000

    .line 212
    .line 213
    and-int v25, p18, v25

    .line 214
    .line 215
    if-nez v25, :cond_12

    .line 216
    .line 217
    invoke-interface {v7, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v25

    .line 221
    if-eqz v25, :cond_11

    .line 222
    .line 223
    const/high16 v25, 0x4000000

    .line 224
    .line 225
    goto :goto_d

    .line 226
    :cond_11
    const/high16 v25, 0x2000000

    .line 227
    .line 228
    :goto_d
    or-int v23, v23, v25

    .line 229
    .line 230
    :cond_12
    const/high16 v25, 0x30000000

    .line 231
    .line 232
    and-int v25, p18, v25

    .line 233
    .line 234
    if-nez v25, :cond_14

    .line 235
    .line 236
    invoke-interface {v7, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v25

    .line 240
    if-eqz v25, :cond_13

    .line 241
    .line 242
    const/high16 v25, 0x20000000

    .line 243
    .line 244
    goto :goto_e

    .line 245
    :cond_13
    const/high16 v25, 0x10000000

    .line 246
    .line 247
    :goto_e
    or-int v23, v23, v25

    .line 248
    .line 249
    :cond_14
    move/from16 v4, v23

    .line 250
    .line 251
    and-int/lit8 v23, v5, 0x6

    .line 252
    .line 253
    if-nez v23, :cond_16

    .line 254
    .line 255
    invoke-interface {v7, v14}, Landroidx/compose/runtime/Composer;->changed(I)Z

    .line 256
    .line 257
    .line 258
    move-result v23

    .line 259
    if-eqz v23, :cond_15

    .line 260
    .line 261
    const/16 v23, 0x4

    .line 262
    .line 263
    goto :goto_f

    .line 264
    :cond_15
    const/16 v23, 0x2

    .line 265
    .line 266
    :goto_f
    or-int v23, v5, v23

    .line 267
    .line 268
    goto :goto_10

    .line 269
    :cond_16
    move/from16 v23, v5

    .line 270
    .line 271
    :goto_10
    and-int/lit8 v27, v5, 0x30

    .line 272
    .line 273
    if-nez v27, :cond_18

    .line 274
    .line 275
    invoke-interface {v7, v15}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 276
    .line 277
    .line 278
    move-result v27

    .line 279
    if-eqz v27, :cond_17

    .line 280
    .line 281
    const/16 v16, 0x20

    .line 282
    .line 283
    :cond_17
    or-int v23, v23, v16

    .line 284
    .line 285
    :cond_18
    and-int/lit16 v6, v5, 0x180

    .line 286
    .line 287
    if-nez v6, :cond_1a

    .line 288
    .line 289
    invoke-interface {v7, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v6

    .line 293
    if-eqz v6, :cond_19

    .line 294
    .line 295
    move/from16 v17, v18

    .line 296
    .line 297
    :cond_19
    or-int v23, v23, v17

    .line 298
    .line 299
    :cond_1a
    and-int/lit16 v6, v5, 0xc00

    .line 300
    .line 301
    if-nez v6, :cond_1c

    .line 302
    .line 303
    invoke-interface {v7, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v6

    .line 307
    if-eqz v6, :cond_1b

    .line 308
    .line 309
    move/from16 v21, v22

    .line 310
    .line 311
    :cond_1b
    or-int v23, v23, v21

    .line 312
    .line 313
    :cond_1c
    move/from16 v6, v23

    .line 314
    .line 315
    const v16, 0x12492493

    .line 316
    .line 317
    .line 318
    and-int v5, v4, v16

    .line 319
    .line 320
    const v8, 0x12492492

    .line 321
    .line 322
    .line 323
    if-ne v5, v8, :cond_1e

    .line 324
    .line 325
    and-int/lit16 v5, v6, 0x493

    .line 326
    .line 327
    const/16 v8, 0x492

    .line 328
    .line 329
    if-ne v5, v8, :cond_1e

    .line 330
    .line 331
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 332
    .line 333
    .line 334
    move-result v5

    .line 335
    if-nez v5, :cond_1d

    .line 336
    .line 337
    goto :goto_11

    .line 338
    :cond_1d
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 339
    .line 340
    .line 341
    move-object v0, v7

    .line 342
    goto/16 :goto_1d

    .line 343
    .line 344
    :cond_1e
    :goto_11
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 345
    .line 346
    .line 347
    move-result v5

    .line 348
    if-eqz v5, :cond_1f

    .line 349
    .line 350
    const-string v5, "androidx.compose.material3.TopAppBarLayout (AppBar.kt:2134)"

    .line 351
    .line 352
    const v8, -0x2c40c538

    .line 353
    .line 354
    .line 355
    invoke-static {v8, v4, v6, v5}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 356
    .line 357
    .line 358
    :cond_1f
    and-int/lit8 v5, v4, 0x70

    .line 359
    .line 360
    const/16 v8, 0x20

    .line 361
    .line 362
    if-eq v5, v8, :cond_21

    .line 363
    .line 364
    and-int/lit8 v5, v4, 0x40

    .line 365
    .line 366
    if-eqz v5, :cond_20

    .line 367
    .line 368
    invoke-interface {v7, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    if-eqz v5, :cond_20

    .line 373
    .line 374
    goto :goto_12

    .line 375
    :cond_20
    const/4 v5, 0x0

    .line 376
    goto :goto_13

    .line 377
    :cond_21
    :goto_12
    const/4 v5, 0x1

    .line 378
    :goto_13
    const/high16 v8, 0x70000000

    .line 379
    .line 380
    and-int/2addr v8, v4

    .line 381
    const/high16 v9, 0x20000000

    .line 382
    .line 383
    if-ne v8, v9, :cond_22

    .line 384
    .line 385
    const/4 v8, 0x1

    .line 386
    goto :goto_14

    .line 387
    :cond_22
    const/4 v8, 0x0

    .line 388
    :goto_14
    or-int/2addr v5, v8

    .line 389
    const/high16 v8, 0xe000000

    .line 390
    .line 391
    and-int/2addr v8, v4

    .line 392
    const/high16 v9, 0x4000000

    .line 393
    .line 394
    if-ne v8, v9, :cond_23

    .line 395
    .line 396
    const/4 v8, 0x1

    .line 397
    goto :goto_15

    .line 398
    :cond_23
    const/4 v8, 0x0

    .line 399
    :goto_15
    or-int/2addr v5, v8

    .line 400
    and-int/lit8 v8, v6, 0xe

    .line 401
    .line 402
    const/4 v9, 0x4

    .line 403
    if-ne v8, v9, :cond_24

    .line 404
    .line 405
    const/4 v8, 0x1

    .line 406
    goto :goto_16

    .line 407
    :cond_24
    const/4 v8, 0x0

    .line 408
    :goto_16
    or-int/2addr v5, v8

    .line 409
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v8

    .line 413
    if-nez v5, :cond_25

    .line 414
    .line 415
    sget-object v5, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 416
    .line 417
    invoke-virtual {v5}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v5

    .line 421
    if-ne v8, v5, :cond_26

    .line 422
    .line 423
    :cond_25
    new-instance v8, Landroidx/compose/material3/AppBarKt$TopAppBarLayout$2$1;

    .line 424
    .line 425
    invoke-direct {v8, v2, v13, v12, v14}, Landroidx/compose/material3/AppBarKt$TopAppBarLayout$2$1;-><init>(Landroidx/compose/material3/ScrolledOffset;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;I)V

    .line 426
    .line 427
    .line 428
    invoke-interface {v7, v8}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    :cond_26
    check-cast v8, Landroidx/compose/ui/layout/MeasurePolicy;

    .line 432
    .line 433
    const/4 v5, 0x0

    .line 434
    invoke-static {v7, v5}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    .line 435
    .line 436
    .line 437
    move-result v9

    .line 438
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    .line 439
    .line 440
    .line 441
    move-result-object v5

    .line 442
    invoke-static {v7, v1}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 443
    .line 444
    .line 445
    move-result-object v2

    .line 446
    sget-object v1, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    .line 447
    .line 448
    move/from16 v16, v4

    .line 449
    .line 450
    invoke-virtual {v1}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Ls9/a;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    .line 455
    .line 456
    .line 457
    move-result-object v17

    .line 458
    if-nez v17, :cond_27

    .line 459
    .line 460
    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 461
    .line 462
    .line 463
    :cond_27
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 464
    .line 465
    .line 466
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 467
    .line 468
    .line 469
    move-result v17

    .line 470
    if-eqz v17, :cond_28

    .line 471
    .line 472
    invoke-interface {v7, v4}, Landroidx/compose/runtime/Composer;->createNode(Ls9/a;)V

    .line 473
    .line 474
    .line 475
    goto :goto_17

    .line 476
    :cond_28
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 477
    .line 478
    .line 479
    :goto_17
    invoke-static {v7}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    .line 480
    .line 481
    .line 482
    move-result-object v4

    .line 483
    invoke-static {v1, v4, v8, v4, v5}, La5/a;->v(Landroidx/compose/ui/node/ComposeUiNode$Companion;Landroidx/compose/runtime/Composer;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;Landroidx/compose/runtime/CompositionLocalMap;)Ls9/e;

    .line 484
    .line 485
    .line 486
    move-result-object v5

    .line 487
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 488
    .line 489
    .line 490
    move-result v8

    .line 491
    if-nez v8, :cond_29

    .line 492
    .line 493
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v8

    .line 497
    move/from16 v23, v6

    .line 498
    .line 499
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 500
    .line 501
    .line 502
    move-result-object v6

    .line 503
    invoke-static {v8, v6}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    move-result v6

    .line 507
    if-nez v6, :cond_2a

    .line 508
    .line 509
    goto :goto_18

    .line 510
    :cond_29
    move/from16 v23, v6

    .line 511
    .line 512
    :goto_18
    invoke-static {v5, v9, v4, v9}, La5/a;->z(Ls9/e;ILandroidx/compose/runtime/Composer;I)V

    .line 513
    .line 514
    .line 515
    :cond_2a
    invoke-virtual {v1}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Ls9/e;

    .line 516
    .line 517
    .line 518
    move-result-object v5

    .line 519
    invoke-static {v4, v2, v5}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Ls9/e;)V

    .line 520
    .line 521
    .line 522
    sget-object v2, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 523
    .line 524
    const-string v4, "navigationIcon"

    .line 525
    .line 526
    invoke-static {v2, v4}, Landroidx/compose/ui/layout/LayoutIdKt;->layoutId(Landroidx/compose/ui/Modifier;Ljava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 527
    .line 528
    .line 529
    move-result-object v24

    .line 530
    sget v28, Landroidx/compose/material3/AppBarKt;->TopAppBarHorizontalPadding:F

    .line 531
    .line 532
    const/16 v29, 0xe

    .line 533
    .line 534
    const/16 v30, 0x0

    .line 535
    .line 536
    const/16 v26, 0x0

    .line 537
    .line 538
    const/16 v27, 0x0

    .line 539
    .line 540
    move/from16 v25, v28

    .line 541
    .line 542
    const/16 v28, 0x0

    .line 543
    .line 544
    invoke-static/range {v24 .. v30}, Landroidx/compose/foundation/layout/PaddingKt;->padding-qDBjuR0$default(Landroidx/compose/ui/Modifier;FFFFILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 545
    .line 546
    .line 547
    move-result-object v4

    .line 548
    move/from16 v5, v25

    .line 549
    .line 550
    sget-object v6, Landroidx/compose/ui/Alignment;->Companion:Landroidx/compose/ui/Alignment$Companion;

    .line 551
    .line 552
    invoke-virtual {v6}, Landroidx/compose/ui/Alignment$Companion;->getTopStart()Landroidx/compose/ui/Alignment;

    .line 553
    .line 554
    .line 555
    move-result-object v8

    .line 556
    const/4 v9, 0x0

    .line 557
    invoke-static {v8, v9}, Landroidx/compose/foundation/layout/BoxKt;->maybeCachedBoxMeasurePolicy(Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;

    .line 558
    .line 559
    .line 560
    move-result-object v8

    .line 561
    move-object/from16 v24, v6

    .line 562
    .line 563
    invoke-static {v7, v9}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    .line 564
    .line 565
    .line 566
    move-result v6

    .line 567
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    .line 568
    .line 569
    .line 570
    move-result-object v9

    .line 571
    invoke-static {v7, v4}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 572
    .line 573
    .line 574
    move-result-object v4

    .line 575
    invoke-virtual {v1}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Ls9/a;

    .line 576
    .line 577
    .line 578
    move-result-object v10

    .line 579
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    .line 580
    .line 581
    .line 582
    move-result-object v11

    .line 583
    if-nez v11, :cond_2b

    .line 584
    .line 585
    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 586
    .line 587
    .line 588
    :cond_2b
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 589
    .line 590
    .line 591
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 592
    .line 593
    .line 594
    move-result v11

    .line 595
    if-eqz v11, :cond_2c

    .line 596
    .line 597
    invoke-interface {v7, v10}, Landroidx/compose/runtime/Composer;->createNode(Ls9/a;)V

    .line 598
    .line 599
    .line 600
    goto :goto_19

    .line 601
    :cond_2c
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 602
    .line 603
    .line 604
    :goto_19
    invoke-static {v7}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    .line 605
    .line 606
    .line 607
    move-result-object v10

    .line 608
    invoke-static {v1, v10, v8, v10, v9}, La5/a;->v(Landroidx/compose/ui/node/ComposeUiNode$Companion;Landroidx/compose/runtime/Composer;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;Landroidx/compose/runtime/CompositionLocalMap;)Ls9/e;

    .line 609
    .line 610
    .line 611
    move-result-object v8

    .line 612
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 613
    .line 614
    .line 615
    move-result v9

    .line 616
    if-nez v9, :cond_2d

    .line 617
    .line 618
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object v9

    .line 622
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 623
    .line 624
    .line 625
    move-result-object v11

    .line 626
    invoke-static {v9, v11}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 627
    .line 628
    .line 629
    move-result v9

    .line 630
    if-nez v9, :cond_2e

    .line 631
    .line 632
    :cond_2d
    invoke-static {v8, v6, v10, v6}, La5/a;->z(Ls9/e;ILandroidx/compose/runtime/Composer;I)V

    .line 633
    .line 634
    .line 635
    :cond_2e
    invoke-virtual {v1}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Ls9/e;

    .line 636
    .line 637
    .line 638
    move-result-object v6

    .line 639
    invoke-static {v10, v4, v6}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Ls9/e;)V

    .line 640
    .line 641
    .line 642
    sget-object v4, Landroidx/compose/foundation/layout/BoxScopeInstance;->INSTANCE:Landroidx/compose/foundation/layout/BoxScopeInstance;

    .line 643
    .line 644
    invoke-static {}, Landroidx/compose/material3/ContentColorKt;->getLocalContentColor()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 645
    .line 646
    .line 647
    move-result-object v4

    .line 648
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/graphics/Color;->box-impl(J)Landroidx/compose/ui/graphics/Color;

    .line 649
    .line 650
    .line 651
    move-result-object v6

    .line 652
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/ProvidableCompositionLocal;->provides(Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;

    .line 653
    .line 654
    .line 655
    move-result-object v4

    .line 656
    sget v6, Landroidx/compose/runtime/ProvidedValue;->$stable:I

    .line 657
    .line 658
    shr-int/lit8 v8, v23, 0x3

    .line 659
    .line 660
    and-int/lit8 v8, v8, 0x70

    .line 661
    .line 662
    or-int/2addr v8, v6

    .line 663
    invoke-static {v4, v0, v7, v8}, Landroidx/compose/runtime/CompositionLocalKt;->CompositionLocalProvider(Landroidx/compose/runtime/ProvidedValue;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 664
    .line 665
    .line 666
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 667
    .line 668
    .line 669
    const-string v4, "title"

    .line 670
    .line 671
    invoke-static {v2, v4}, Landroidx/compose/ui/layout/LayoutIdKt;->layoutId(Landroidx/compose/ui/Modifier;Ljava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 672
    .line 673
    .line 674
    move-result-object v4

    .line 675
    const/4 v8, 0x0

    .line 676
    const/4 v9, 0x0

    .line 677
    const/4 v10, 0x2

    .line 678
    invoke-static {v4, v5, v8, v10, v9}, Landroidx/compose/foundation/layout/PaddingKt;->padding-VpY3zN4$default(Landroidx/compose/ui/Modifier;FFILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 679
    .line 680
    .line 681
    move-result-object v4

    .line 682
    if-eqz v15, :cond_2f

    .line 683
    .line 684
    sget-object v8, Landroidx/compose/material3/AppBarKt$TopAppBarLayout$1$2;->INSTANCE:Landroidx/compose/material3/AppBarKt$TopAppBarLayout$1$2;

    .line 685
    .line 686
    invoke-static {v2, v8}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->clearAndSetSemantics(Landroidx/compose/ui/Modifier;Ls9/c;)Landroidx/compose/ui/Modifier;

    .line 687
    .line 688
    .line 689
    move-result-object v8

    .line 690
    goto :goto_1a

    .line 691
    :cond_2f
    move-object v8, v2

    .line 692
    :goto_1a
    invoke-interface {v4, v8}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 693
    .line 694
    .line 695
    move-result-object v26

    .line 696
    const v47, 0x1fffb

    .line 697
    .line 698
    .line 699
    const/16 v48, 0x0

    .line 700
    .line 701
    const/16 v27, 0x0

    .line 702
    .line 703
    const/16 v28, 0x0

    .line 704
    .line 705
    const/16 v30, 0x0

    .line 706
    .line 707
    const/16 v31, 0x0

    .line 708
    .line 709
    const/16 v32, 0x0

    .line 710
    .line 711
    const/16 v33, 0x0

    .line 712
    .line 713
    const/16 v34, 0x0

    .line 714
    .line 715
    const/16 v35, 0x0

    .line 716
    .line 717
    const/16 v36, 0x0

    .line 718
    .line 719
    const-wide/16 v37, 0x0

    .line 720
    .line 721
    const/16 v39, 0x0

    .line 722
    .line 723
    const/16 v40, 0x0

    .line 724
    .line 725
    const/16 v41, 0x0

    .line 726
    .line 727
    const-wide/16 v42, 0x0

    .line 728
    .line 729
    const-wide/16 v44, 0x0

    .line 730
    .line 731
    const/16 v46, 0x0

    .line 732
    .line 733
    move/from16 v29, p10

    .line 734
    .line 735
    invoke-static/range {v26 .. v48}, Landroidx/compose/ui/graphics/GraphicsLayerModifierKt;->graphicsLayer-Ap8cVGQ$default(Landroidx/compose/ui/Modifier;FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;JJIILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 736
    .line 737
    .line 738
    move-result-object v4

    .line 739
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/Alignment$Companion;->getTopStart()Landroidx/compose/ui/Alignment;

    .line 740
    .line 741
    .line 742
    move-result-object v8

    .line 743
    const/4 v9, 0x0

    .line 744
    invoke-static {v8, v9}, Landroidx/compose/foundation/layout/BoxKt;->maybeCachedBoxMeasurePolicy(Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;

    .line 745
    .line 746
    .line 747
    move-result-object v8

    .line 748
    invoke-static {v7, v9}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    .line 749
    .line 750
    .line 751
    move-result v10

    .line 752
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    .line 753
    .line 754
    .line 755
    move-result-object v9

    .line 756
    invoke-static {v7, v4}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 757
    .line 758
    .line 759
    move-result-object v4

    .line 760
    invoke-virtual {v1}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Ls9/a;

    .line 761
    .line 762
    .line 763
    move-result-object v11

    .line 764
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    .line 765
    .line 766
    .line 767
    move-result-object v17

    .line 768
    if-nez v17, :cond_30

    .line 769
    .line 770
    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 771
    .line 772
    .line 773
    :cond_30
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 774
    .line 775
    .line 776
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 777
    .line 778
    .line 779
    move-result v17

    .line 780
    if-eqz v17, :cond_31

    .line 781
    .line 782
    invoke-interface {v7, v11}, Landroidx/compose/runtime/Composer;->createNode(Ls9/a;)V

    .line 783
    .line 784
    .line 785
    goto :goto_1b

    .line 786
    :cond_31
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 787
    .line 788
    .line 789
    :goto_1b
    invoke-static {v7}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    .line 790
    .line 791
    .line 792
    move-result-object v11

    .line 793
    invoke-static {v1, v11, v8, v11, v9}, La5/a;->v(Landroidx/compose/ui/node/ComposeUiNode$Companion;Landroidx/compose/runtime/Composer;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;Landroidx/compose/runtime/CompositionLocalMap;)Ls9/e;

    .line 794
    .line 795
    .line 796
    move-result-object v8

    .line 797
    invoke-interface {v11}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 798
    .line 799
    .line 800
    move-result v9

    .line 801
    if-nez v9, :cond_32

    .line 802
    .line 803
    invoke-interface {v11}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 804
    .line 805
    .line 806
    move-result-object v9

    .line 807
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 808
    .line 809
    .line 810
    move-result-object v0

    .line 811
    invoke-static {v9, v0}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 812
    .line 813
    .line 814
    move-result v0

    .line 815
    if-nez v0, :cond_33

    .line 816
    .line 817
    :cond_32
    invoke-static {v8, v10, v11, v10}, La5/a;->z(Ls9/e;ILandroidx/compose/runtime/Composer;I)V

    .line 818
    .line 819
    .line 820
    :cond_33
    invoke-virtual {v1}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Ls9/e;

    .line 821
    .line 822
    .line 823
    move-result-object v0

    .line 824
    invoke-static {v11, v4, v0}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Ls9/e;)V

    .line 825
    .line 826
    .line 827
    shr-int/lit8 v0, v16, 0x9

    .line 828
    .line 829
    and-int/lit8 v4, v0, 0xe

    .line 830
    .line 831
    shr-int/lit8 v8, v16, 0xf

    .line 832
    .line 833
    and-int/lit8 v8, v8, 0x70

    .line 834
    .line 835
    or-int/2addr v4, v8

    .line 836
    and-int/lit16 v0, v0, 0x380

    .line 837
    .line 838
    or-int v21, v4, v0

    .line 839
    .line 840
    move-wide/from16 v16, p4

    .line 841
    .line 842
    move-object/from16 v19, p8

    .line 843
    .line 844
    move-object/from16 v18, p9

    .line 845
    .line 846
    move-object/from16 v20, v7

    .line 847
    .line 848
    invoke-static/range {v16 .. v21}, Landroidx/compose/material3/internal/ProvideContentColorTextStyleKt;->ProvideContentColorTextStyle-3J-VO9M(JLandroidx/compose/ui/text/TextStyle;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 849
    .line 850
    .line 851
    move-object/from16 v0, v20

    .line 852
    .line 853
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 854
    .line 855
    .line 856
    const-string v4, "actionIcons"

    .line 857
    .line 858
    invoke-static {v2, v4}, Landroidx/compose/ui/layout/LayoutIdKt;->layoutId(Landroidx/compose/ui/Modifier;Ljava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 859
    .line 860
    .line 861
    move-result-object v25

    .line 862
    const/16 v30, 0xb

    .line 863
    .line 864
    const/16 v31, 0x0

    .line 865
    .line 866
    const/16 v26, 0x0

    .line 867
    .line 868
    const/16 v27, 0x0

    .line 869
    .line 870
    const/16 v29, 0x0

    .line 871
    .line 872
    move/from16 v28, v5

    .line 873
    .line 874
    invoke-static/range {v25 .. v31}, Landroidx/compose/foundation/layout/PaddingKt;->padding-qDBjuR0$default(Landroidx/compose/ui/Modifier;FFFFILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 875
    .line 876
    .line 877
    move-result-object v2

    .line 878
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/Alignment$Companion;->getTopStart()Landroidx/compose/ui/Alignment;

    .line 879
    .line 880
    .line 881
    move-result-object v4

    .line 882
    const/4 v9, 0x0

    .line 883
    invoke-static {v4, v9}, Landroidx/compose/foundation/layout/BoxKt;->maybeCachedBoxMeasurePolicy(Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;

    .line 884
    .line 885
    .line 886
    move-result-object v4

    .line 887
    invoke-static {v0, v9}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    .line 888
    .line 889
    .line 890
    move-result v5

    .line 891
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    .line 892
    .line 893
    .line 894
    move-result-object v7

    .line 895
    invoke-static {v0, v2}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 896
    .line 897
    .line 898
    move-result-object v2

    .line 899
    invoke-virtual {v1}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Ls9/a;

    .line 900
    .line 901
    .line 902
    move-result-object v8

    .line 903
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    .line 904
    .line 905
    .line 906
    move-result-object v9

    .line 907
    if-nez v9, :cond_34

    .line 908
    .line 909
    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 910
    .line 911
    .line 912
    :cond_34
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 913
    .line 914
    .line 915
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 916
    .line 917
    .line 918
    move-result v9

    .line 919
    if-eqz v9, :cond_35

    .line 920
    .line 921
    invoke-interface {v0, v8}, Landroidx/compose/runtime/Composer;->createNode(Ls9/a;)V

    .line 922
    .line 923
    .line 924
    goto :goto_1c

    .line 925
    :cond_35
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 926
    .line 927
    .line 928
    :goto_1c
    invoke-static {v0}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    .line 929
    .line 930
    .line 931
    move-result-object v8

    .line 932
    invoke-static {v1, v8, v4, v8, v7}, La5/a;->v(Landroidx/compose/ui/node/ComposeUiNode$Companion;Landroidx/compose/runtime/Composer;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;Landroidx/compose/runtime/CompositionLocalMap;)Ls9/e;

    .line 933
    .line 934
    .line 935
    move-result-object v4

    .line 936
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->getInserting()Z

    .line 937
    .line 938
    .line 939
    move-result v7

    .line 940
    if-nez v7, :cond_36

    .line 941
    .line 942
    invoke-interface {v8}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 943
    .line 944
    .line 945
    move-result-object v7

    .line 946
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 947
    .line 948
    .line 949
    move-result-object v9

    .line 950
    invoke-static {v7, v9}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 951
    .line 952
    .line 953
    move-result v7

    .line 954
    if-nez v7, :cond_37

    .line 955
    .line 956
    :cond_36
    invoke-static {v4, v5, v8, v5}, La5/a;->z(Ls9/e;ILandroidx/compose/runtime/Composer;I)V

    .line 957
    .line 958
    .line 959
    :cond_37
    invoke-virtual {v1}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Ls9/e;

    .line 960
    .line 961
    .line 962
    move-result-object v1

    .line 963
    invoke-static {v8, v2, v1}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Ls9/e;)V

    .line 964
    .line 965
    .line 966
    invoke-static {}, Landroidx/compose/material3/ContentColorKt;->getLocalContentColor()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 967
    .line 968
    .line 969
    move-result-object v1

    .line 970
    invoke-static/range {p6 .. p7}, Landroidx/compose/ui/graphics/Color;->box-impl(J)Landroidx/compose/ui/graphics/Color;

    .line 971
    .line 972
    .line 973
    move-result-object v2

    .line 974
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/ProvidableCompositionLocal;->provides(Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;

    .line 975
    .line 976
    .line 977
    move-result-object v1

    .line 978
    shr-int/lit8 v2, v23, 0x6

    .line 979
    .line 980
    and-int/lit8 v2, v2, 0x70

    .line 981
    .line 982
    or-int/2addr v2, v6

    .line 983
    invoke-static {v1, v3, v0, v2}, Landroidx/compose/runtime/CompositionLocalKt;->CompositionLocalProvider(Landroidx/compose/runtime/ProvidedValue;Ls9/e;Landroidx/compose/runtime/Composer;I)V

    .line 984
    .line 985
    .line 986
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 987
    .line 988
    .line 989
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 990
    .line 991
    .line 992
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 993
    .line 994
    .line 995
    move-result v1

    .line 996
    if-eqz v1, :cond_38

    .line 997
    .line 998
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 999
    .line 1000
    .line 1001
    :cond_38
    :goto_1d
    invoke-interface {v0}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v0

    .line 1005
    if-eqz v0, :cond_39

    .line 1006
    .line 1007
    move-object v1, v0

    .line 1008
    new-instance v0, Landroidx/compose/material3/AppBarKt$TopAppBarLayout$3;

    .line 1009
    .line 1010
    move-object/from16 v2, p1

    .line 1011
    .line 1012
    move-wide/from16 v5, p4

    .line 1013
    .line 1014
    move-wide/from16 v7, p6

    .line 1015
    .line 1016
    move-object/from16 v9, p8

    .line 1017
    .line 1018
    move-object/from16 v10, p9

    .line 1019
    .line 1020
    move/from16 v11, p10

    .line 1021
    .line 1022
    move-object/from16 v16, p15

    .line 1023
    .line 1024
    move/from16 v18, p18

    .line 1025
    .line 1026
    move/from16 v19, p19

    .line 1027
    .line 1028
    move-object/from16 v49, v1

    .line 1029
    .line 1030
    move-object/from16 v17, v3

    .line 1031
    .line 1032
    move-object/from16 v1, p0

    .line 1033
    .line 1034
    move-wide/from16 v3, p2

    .line 1035
    .line 1036
    invoke-direct/range {v0 .. v19}, Landroidx/compose/material3/AppBarKt$TopAppBarLayout$3;-><init>(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/ScrolledOffset;JJJLs9/e;Landroidx/compose/ui/text/TextStyle;FLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IZLs9/e;Ls9/e;II)V

    .line 1037
    .line 1038
    .line 1039
    move-object/from16 v1, v49

    .line 1040
    .line 1041
    invoke-interface {v1, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 1042
    .line 1043
    .line 1044
    :cond_39
    return-void
.end method

.method private static final TwoRowsTopAppBar-nS6u9G4(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;FLs9/e;Landroidx/compose/ui/text/TextStyle;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;III)V
    .locals 40
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Landroidx/compose/ui/text/TextStyle;",
            "F",
            "Ls9/e;",
            "Landroidx/compose/ui/text/TextStyle;",
            "Ls9/e;",
            "Ls9/f;",
            "FF",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/material3/TopAppBarColors;",
            "Landroidx/compose/material3/TopAppBarScrollBehavior;",
            "Landroidx/compose/runtime/Composer;",
            "III)V"
        }
    .end annotation

    .line 1
    move/from16 v4, p3

    .line 2
    .line 3
    move-object/from16 v8, p7

    .line 4
    .line 5
    move/from16 v9, p8

    .line 6
    .line 7
    move/from16 v10, p9

    .line 8
    .line 9
    move-object/from16 v12, p11

    .line 10
    .line 11
    move-object/from16 v13, p12

    .line 12
    .line 13
    move/from16 v0, p14

    .line 14
    .line 15
    move/from16 v1, p15

    .line 16
    .line 17
    move/from16 v2, p16

    .line 18
    .line 19
    const v3, 0x45b079a0

    .line 20
    .line 21
    .line 22
    move-object/from16 v5, p13

    .line 23
    .line 24
    invoke-interface {v5, v3}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    and-int/lit8 v6, v2, 0x1

    .line 29
    .line 30
    if-eqz v6, :cond_0

    .line 31
    .line 32
    or-int/lit8 v14, v0, 0x6

    .line 33
    .line 34
    move v15, v14

    .line 35
    move-object/from16 v14, p0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    and-int/lit8 v14, v0, 0x6

    .line 39
    .line 40
    if-nez v14, :cond_2

    .line 41
    .line 42
    move-object/from16 v14, p0

    .line 43
    .line 44
    invoke-interface {v5, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v15

    .line 48
    if-eqz v15, :cond_1

    .line 49
    .line 50
    const/4 v15, 0x4

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 v15, 0x2

    .line 53
    :goto_0
    or-int/2addr v15, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object/from16 v14, p0

    .line 56
    .line 57
    move v15, v0

    .line 58
    :goto_1
    and-int/lit8 v16, v2, 0x2

    .line 59
    .line 60
    const/16 v17, 0x10

    .line 61
    .line 62
    const/16 v18, 0x20

    .line 63
    .line 64
    if-eqz v16, :cond_3

    .line 65
    .line 66
    or-int/lit8 v15, v15, 0x30

    .line 67
    .line 68
    move-object/from16 v7, p1

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    and-int/lit8 v16, v0, 0x30

    .line 72
    .line 73
    move-object/from16 v7, p1

    .line 74
    .line 75
    if-nez v16, :cond_5

    .line 76
    .line 77
    invoke-interface {v5, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v16

    .line 81
    if-eqz v16, :cond_4

    .line 82
    .line 83
    move/from16 v16, v18

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    move/from16 v16, v17

    .line 87
    .line 88
    :goto_2
    or-int v15, v15, v16

    .line 89
    .line 90
    :cond_5
    :goto_3
    and-int/lit8 v16, v2, 0x4

    .line 91
    .line 92
    const/16 v19, 0x80

    .line 93
    .line 94
    if-eqz v16, :cond_7

    .line 95
    .line 96
    or-int/lit16 v15, v15, 0x180

    .line 97
    .line 98
    :cond_6
    move-object/from16 v11, p2

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_7
    and-int/lit16 v11, v0, 0x180

    .line 102
    .line 103
    if-nez v11, :cond_6

    .line 104
    .line 105
    move-object/from16 v11, p2

    .line 106
    .line 107
    invoke-interface {v5, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v21

    .line 111
    if-eqz v21, :cond_8

    .line 112
    .line 113
    const/16 v21, 0x100

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_8
    move/from16 v21, v19

    .line 117
    .line 118
    :goto_4
    or-int v15, v15, v21

    .line 119
    .line 120
    :goto_5
    and-int/lit8 v21, v2, 0x8

    .line 121
    .line 122
    if-eqz v21, :cond_9

    .line 123
    .line 124
    or-int/lit16 v15, v15, 0xc00

    .line 125
    .line 126
    goto :goto_7

    .line 127
    :cond_9
    and-int/lit16 v3, v0, 0xc00

    .line 128
    .line 129
    if-nez v3, :cond_b

    .line 130
    .line 131
    invoke-interface {v5, v4}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_a

    .line 136
    .line 137
    const/16 v3, 0x800

    .line 138
    .line 139
    goto :goto_6

    .line 140
    :cond_a
    const/16 v3, 0x400

    .line 141
    .line 142
    :goto_6
    or-int/2addr v15, v3

    .line 143
    :cond_b
    :goto_7
    and-int/lit8 v3, v2, 0x10

    .line 144
    .line 145
    if-eqz v3, :cond_d

    .line 146
    .line 147
    or-int/lit16 v15, v15, 0x6000

    .line 148
    .line 149
    :cond_c
    move-object/from16 v3, p4

    .line 150
    .line 151
    goto :goto_9

    .line 152
    :cond_d
    and-int/lit16 v3, v0, 0x6000

    .line 153
    .line 154
    if-nez v3, :cond_c

    .line 155
    .line 156
    move-object/from16 v3, p4

    .line 157
    .line 158
    invoke-interface {v5, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v22

    .line 162
    if-eqz v22, :cond_e

    .line 163
    .line 164
    const/16 v22, 0x4000

    .line 165
    .line 166
    goto :goto_8

    .line 167
    :cond_e
    const/16 v22, 0x2000

    .line 168
    .line 169
    :goto_8
    or-int v15, v15, v22

    .line 170
    .line 171
    :goto_9
    and-int/lit8 v22, v2, 0x20

    .line 172
    .line 173
    const/high16 v23, 0x30000

    .line 174
    .line 175
    if-eqz v22, :cond_f

    .line 176
    .line 177
    or-int v15, v15, v23

    .line 178
    .line 179
    move-object/from16 v0, p5

    .line 180
    .line 181
    goto :goto_b

    .line 182
    :cond_f
    and-int v22, v0, v23

    .line 183
    .line 184
    move-object/from16 v0, p5

    .line 185
    .line 186
    if-nez v22, :cond_11

    .line 187
    .line 188
    invoke-interface {v5, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v22

    .line 192
    if-eqz v22, :cond_10

    .line 193
    .line 194
    const/high16 v22, 0x20000

    .line 195
    .line 196
    goto :goto_a

    .line 197
    :cond_10
    const/high16 v22, 0x10000

    .line 198
    .line 199
    :goto_a
    or-int v15, v15, v22

    .line 200
    .line 201
    :cond_11
    :goto_b
    and-int/lit8 v22, v2, 0x40

    .line 202
    .line 203
    const/high16 v23, 0x180000

    .line 204
    .line 205
    if-eqz v22, :cond_12

    .line 206
    .line 207
    or-int v15, v15, v23

    .line 208
    .line 209
    move-object/from16 v0, p6

    .line 210
    .line 211
    goto :goto_d

    .line 212
    :cond_12
    and-int v22, p14, v23

    .line 213
    .line 214
    move-object/from16 v0, p6

    .line 215
    .line 216
    if-nez v22, :cond_14

    .line 217
    .line 218
    invoke-interface {v5, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v22

    .line 222
    if-eqz v22, :cond_13

    .line 223
    .line 224
    const/high16 v22, 0x100000

    .line 225
    .line 226
    goto :goto_c

    .line 227
    :cond_13
    const/high16 v22, 0x80000

    .line 228
    .line 229
    :goto_c
    or-int v15, v15, v22

    .line 230
    .line 231
    :cond_14
    :goto_d
    and-int/lit16 v0, v2, 0x80

    .line 232
    .line 233
    const/high16 v22, 0xc00000

    .line 234
    .line 235
    if-eqz v0, :cond_15

    .line 236
    .line 237
    or-int v15, v15, v22

    .line 238
    .line 239
    goto :goto_f

    .line 240
    :cond_15
    and-int v0, p14, v22

    .line 241
    .line 242
    if-nez v0, :cond_17

    .line 243
    .line 244
    invoke-interface {v5, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    if-eqz v0, :cond_16

    .line 249
    .line 250
    const/high16 v0, 0x800000

    .line 251
    .line 252
    goto :goto_e

    .line 253
    :cond_16
    const/high16 v0, 0x400000

    .line 254
    .line 255
    :goto_e
    or-int/2addr v15, v0

    .line 256
    :cond_17
    :goto_f
    and-int/lit16 v0, v2, 0x100

    .line 257
    .line 258
    const/high16 v22, 0x6000000

    .line 259
    .line 260
    if-eqz v0, :cond_18

    .line 261
    .line 262
    or-int v15, v15, v22

    .line 263
    .line 264
    goto :goto_11

    .line 265
    :cond_18
    and-int v0, p14, v22

    .line 266
    .line 267
    if-nez v0, :cond_1a

    .line 268
    .line 269
    invoke-interface {v5, v9}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    if-eqz v0, :cond_19

    .line 274
    .line 275
    const/high16 v0, 0x4000000

    .line 276
    .line 277
    goto :goto_10

    .line 278
    :cond_19
    const/high16 v0, 0x2000000

    .line 279
    .line 280
    :goto_10
    or-int/2addr v15, v0

    .line 281
    :cond_1a
    :goto_11
    and-int/lit16 v0, v2, 0x200

    .line 282
    .line 283
    const/high16 v22, 0x30000000

    .line 284
    .line 285
    if-eqz v0, :cond_1b

    .line 286
    .line 287
    or-int v15, v15, v22

    .line 288
    .line 289
    goto :goto_13

    .line 290
    :cond_1b
    and-int v0, p14, v22

    .line 291
    .line 292
    if-nez v0, :cond_1d

    .line 293
    .line 294
    invoke-interface {v5, v10}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_1c

    .line 299
    .line 300
    const/high16 v0, 0x20000000

    .line 301
    .line 302
    goto :goto_12

    .line 303
    :cond_1c
    const/high16 v0, 0x10000000

    .line 304
    .line 305
    :goto_12
    or-int/2addr v15, v0

    .line 306
    :cond_1d
    :goto_13
    and-int/lit16 v0, v2, 0x400

    .line 307
    .line 308
    if-eqz v0, :cond_1e

    .line 309
    .line 310
    or-int/lit8 v0, v1, 0x6

    .line 311
    .line 312
    move/from16 v20, v0

    .line 313
    .line 314
    move-object/from16 v0, p10

    .line 315
    .line 316
    goto :goto_15

    .line 317
    :cond_1e
    and-int/lit8 v0, v1, 0x6

    .line 318
    .line 319
    if-nez v0, :cond_20

    .line 320
    .line 321
    move-object/from16 v0, p10

    .line 322
    .line 323
    invoke-interface {v5, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v22

    .line 327
    if-eqz v22, :cond_1f

    .line 328
    .line 329
    const/16 v20, 0x4

    .line 330
    .line 331
    goto :goto_14

    .line 332
    :cond_1f
    const/16 v20, 0x2

    .line 333
    .line 334
    :goto_14
    or-int v20, v1, v20

    .line 335
    .line 336
    goto :goto_15

    .line 337
    :cond_20
    move-object/from16 v0, p10

    .line 338
    .line 339
    move/from16 v20, v1

    .line 340
    .line 341
    :goto_15
    and-int/lit16 v0, v2, 0x800

    .line 342
    .line 343
    if-eqz v0, :cond_22

    .line 344
    .line 345
    or-int/lit8 v20, v20, 0x30

    .line 346
    .line 347
    :cond_21
    :goto_16
    move/from16 v0, v20

    .line 348
    .line 349
    goto :goto_17

    .line 350
    :cond_22
    and-int/lit8 v0, v1, 0x30

    .line 351
    .line 352
    if-nez v0, :cond_21

    .line 353
    .line 354
    invoke-interface {v5, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    if-eqz v0, :cond_23

    .line 359
    .line 360
    move/from16 v17, v18

    .line 361
    .line 362
    :cond_23
    or-int v20, v20, v17

    .line 363
    .line 364
    goto :goto_16

    .line 365
    :goto_17
    and-int/lit16 v3, v2, 0x1000

    .line 366
    .line 367
    if-eqz v3, :cond_24

    .line 368
    .line 369
    or-int/lit16 v0, v0, 0x180

    .line 370
    .line 371
    goto :goto_18

    .line 372
    :cond_24
    and-int/lit16 v3, v1, 0x180

    .line 373
    .line 374
    if-nez v3, :cond_26

    .line 375
    .line 376
    invoke-interface {v5, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v3

    .line 380
    if-eqz v3, :cond_25

    .line 381
    .line 382
    const/16 v19, 0x100

    .line 383
    .line 384
    :cond_25
    or-int v0, v0, v19

    .line 385
    .line 386
    :cond_26
    :goto_18
    const v3, 0x12492493

    .line 387
    .line 388
    .line 389
    and-int/2addr v3, v15

    .line 390
    const v1, 0x12492492

    .line 391
    .line 392
    .line 393
    if-ne v3, v1, :cond_28

    .line 394
    .line 395
    and-int/lit16 v1, v0, 0x93

    .line 396
    .line 397
    const/16 v3, 0x92

    .line 398
    .line 399
    if-ne v1, v3, :cond_28

    .line 400
    .line 401
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 402
    .line 403
    .line 404
    move-result v1

    .line 405
    if-nez v1, :cond_27

    .line 406
    .line 407
    goto :goto_19

    .line 408
    :cond_27
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 409
    .line 410
    .line 411
    move-object/from16 v19, v5

    .line 412
    .line 413
    move-object v1, v14

    .line 414
    goto/16 :goto_23

    .line 415
    .line 416
    :cond_28
    :goto_19
    if-eqz v6, :cond_29

    .line 417
    .line 418
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 419
    .line 420
    goto :goto_1a

    .line 421
    :cond_29
    move-object v1, v14

    .line 422
    :goto_1a
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 423
    .line 424
    .line 425
    move-result v3

    .line 426
    if-eqz v3, :cond_2a

    .line 427
    .line 428
    const-string v3, "androidx.compose.material3.TwoRowsTopAppBar (AppBar.kt:1971)"

    .line 429
    .line 430
    const v6, 0x45b079a0

    .line 431
    .line 432
    .line 433
    invoke-static {v6, v15, v0, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 434
    .line 435
    .line 436
    :cond_2a
    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    .line 437
    .line 438
    .line 439
    move-result v3

    .line 440
    if-nez v3, :cond_3d

    .line 441
    .line 442
    const/high16 v3, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 443
    .line 444
    cmpg-float v6, v9, v3

    .line 445
    .line 446
    if-nez v6, :cond_2b

    .line 447
    .line 448
    const/4 v6, 0x1

    .line 449
    goto :goto_1b

    .line 450
    :cond_2b
    const/4 v6, 0x0

    .line 451
    :goto_1b
    if-nez v6, :cond_3d

    .line 452
    .line 453
    invoke-static {v10}, Ljava/lang/Float;->isNaN(F)Z

    .line 454
    .line 455
    .line 456
    move-result v6

    .line 457
    if-nez v6, :cond_3c

    .line 458
    .line 459
    cmpg-float v3, v10, v3

    .line 460
    .line 461
    if-nez v3, :cond_2c

    .line 462
    .line 463
    const/4 v3, 0x1

    .line 464
    goto :goto_1c

    .line 465
    :cond_2c
    const/4 v3, 0x0

    .line 466
    :goto_1c
    if-nez v3, :cond_3c

    .line 467
    .line 468
    invoke-static {v10, v9}, Landroidx/compose/ui/unit/Dp;->compareTo-0680j_4(FF)I

    .line 469
    .line 470
    .line 471
    move-result v3

    .line 472
    if-ltz v3, :cond_3b

    .line 473
    .line 474
    new-instance v3, Lkotlin/jvm/internal/i0;

    .line 475
    .line 476
    invoke-direct {v3}, Lkotlin/jvm/internal/i0;-><init>()V

    .line 477
    .line 478
    .line 479
    new-instance v6, Lkotlin/jvm/internal/i0;

    .line 480
    .line 481
    invoke-direct {v6}, Lkotlin/jvm/internal/i0;-><init>()V

    .line 482
    .line 483
    .line 484
    new-instance v15, Lkotlin/jvm/internal/j0;

    .line 485
    .line 486
    invoke-direct {v15}, Lkotlin/jvm/internal/j0;-><init>()V

    .line 487
    .line 488
    .line 489
    invoke-static {}, Landroidx/compose/ui/platform/CompositionLocalsKt;->getLocalDensity()Landroidx/compose/runtime/ProvidableCompositionLocal;

    .line 490
    .line 491
    .line 492
    move-result-object v14

    .line 493
    invoke-interface {v5, v14}, Landroidx/compose/runtime/Composer;->consume(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v14

    .line 497
    check-cast v14, Landroidx/compose/ui/unit/Density;

    .line 498
    .line 499
    invoke-interface {v14, v10}, Landroidx/compose/ui/unit/Density;->toPx-0680j_4(F)F

    .line 500
    .line 501
    .line 502
    move-result v2

    .line 503
    iput v2, v3, Lkotlin/jvm/internal/i0;->j:F

    .line 504
    .line 505
    invoke-interface {v14, v9}, Landroidx/compose/ui/unit/Density;->toPx-0680j_4(F)F

    .line 506
    .line 507
    .line 508
    move-result v2

    .line 509
    iput v2, v6, Lkotlin/jvm/internal/i0;->j:F

    .line 510
    .line 511
    invoke-interface {v14, v4}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 512
    .line 513
    .line 514
    move-result v2

    .line 515
    iput v2, v15, Lkotlin/jvm/internal/j0;->j:I

    .line 516
    .line 517
    and-int/lit16 v0, v0, 0x380

    .line 518
    .line 519
    const/16 v2, 0x100

    .line 520
    .line 521
    if-ne v0, v2, :cond_2d

    .line 522
    .line 523
    const/4 v2, 0x1

    .line 524
    goto :goto_1d

    .line 525
    :cond_2d
    const/4 v2, 0x0

    .line 526
    :goto_1d
    iget v14, v6, Lkotlin/jvm/internal/i0;->j:F

    .line 527
    .line 528
    invoke-interface {v5, v14}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 529
    .line 530
    .line 531
    move-result v14

    .line 532
    or-int/2addr v2, v14

    .line 533
    iget v14, v3, Lkotlin/jvm/internal/i0;->j:F

    .line 534
    .line 535
    invoke-interface {v5, v14}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 536
    .line 537
    .line 538
    move-result v14

    .line 539
    or-int/2addr v2, v14

    .line 540
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v14

    .line 544
    if-nez v2, :cond_2e

    .line 545
    .line 546
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 547
    .line 548
    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v2

    .line 552
    if-ne v14, v2, :cond_2f

    .line 553
    .line 554
    :cond_2e
    new-instance v14, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$5$1;

    .line 555
    .line 556
    invoke-direct {v14, v13, v6, v3}, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$5$1;-><init>(Landroidx/compose/material3/TopAppBarScrollBehavior;Lkotlin/jvm/internal/i0;Lkotlin/jvm/internal/i0;)V

    .line 557
    .line 558
    .line 559
    invoke-interface {v5, v14}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 560
    .line 561
    .line 562
    :cond_2f
    check-cast v14, Ls9/a;

    .line 563
    .line 564
    const/4 v2, 0x0

    .line 565
    invoke-static {v14, v5, v2}, Landroidx/compose/runtime/EffectsKt;->SideEffect(Ls9/a;Landroidx/compose/runtime/Composer;I)V

    .line 566
    .line 567
    .line 568
    if-eqz v13, :cond_30

    .line 569
    .line 570
    invoke-interface {v13}, Landroidx/compose/material3/TopAppBarScrollBehavior;->getState()Landroidx/compose/material3/TopAppBarState;

    .line 571
    .line 572
    .line 573
    move-result-object v2

    .line 574
    if-eqz v2, :cond_30

    .line 575
    .line 576
    invoke-virtual {v2}, Landroidx/compose/material3/TopAppBarState;->getCollapsedFraction()F

    .line 577
    .line 578
    .line 579
    move-result v2

    .line 580
    goto :goto_1e

    .line 581
    :cond_30
    const/4 v2, 0x0

    .line 582
    :goto_1e
    invoke-virtual {v12, v2}, Landroidx/compose/material3/TopAppBarColors;->containerColor-vNxB06k$material3_release(F)J

    .line 583
    .line 584
    .line 585
    move-result-wide v26

    .line 586
    new-instance v3, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$actionsRow$1;

    .line 587
    .line 588
    invoke-direct {v3, v8}, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$actionsRow$1;-><init>(Ls9/f;)V

    .line 589
    .line 590
    .line 591
    const/16 v6, 0x36

    .line 592
    .line 593
    const v14, -0x554ac97

    .line 594
    .line 595
    .line 596
    const/4 v4, 0x1

    .line 597
    invoke-static {v14, v4, v3, v5, v6}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 598
    .line 599
    .line 600
    move-result-object v18

    .line 601
    sget-object v3, Landroidx/compose/material3/AppBarKt;->TopTitleAlphaEasing:Landroidx/compose/animation/core/CubicBezierEasing;

    .line 602
    .line 603
    invoke-virtual {v3, v2}, Landroidx/compose/animation/core/CubicBezierEasing;->transform(F)F

    .line 604
    .line 605
    .line 606
    move-result v3

    .line 607
    const/high16 v6, 0x3f800000    # 1.0f

    .line 608
    .line 609
    sub-float v23, v6, v2

    .line 610
    .line 611
    const/high16 v6, 0x3f000000    # 0.5f

    .line 612
    .line 613
    cmpg-float v2, v2, v6

    .line 614
    .line 615
    if-gez v2, :cond_31

    .line 616
    .line 617
    move v2, v4

    .line 618
    goto :goto_1f

    .line 619
    :cond_31
    const/4 v2, 0x0

    .line 620
    :goto_1f
    xor-int/lit8 v25, v2, 0x1

    .line 621
    .line 622
    const v6, 0x61d3bec8

    .line 623
    .line 624
    .line 625
    invoke-interface {v5, v6}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 626
    .line 627
    .line 628
    if-eqz v13, :cond_38

    .line 629
    .line 630
    invoke-interface {v13}, Landroidx/compose/material3/TopAppBarScrollBehavior;->isPinned()Z

    .line 631
    .line 632
    .line 633
    move-result v6

    .line 634
    if-nez v6, :cond_38

    .line 635
    .line 636
    sget-object v28, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 637
    .line 638
    sget-object v30, Landroidx/compose/foundation/gestures/Orientation;->Vertical:Landroidx/compose/foundation/gestures/Orientation;

    .line 639
    .line 640
    const/16 v6, 0x100

    .line 641
    .line 642
    if-ne v0, v6, :cond_32

    .line 643
    .line 644
    move v6, v4

    .line 645
    goto :goto_20

    .line 646
    :cond_32
    const/4 v6, 0x0

    .line 647
    :goto_20
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v14

    .line 651
    if-nez v6, :cond_33

    .line 652
    .line 653
    sget-object v6, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 654
    .line 655
    invoke-virtual {v6}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    move-result-object v6

    .line 659
    if-ne v14, v6, :cond_34

    .line 660
    .line 661
    :cond_33
    new-instance v14, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$appBarDragModifier$1$1;

    .line 662
    .line 663
    invoke-direct {v14, v13}, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$appBarDragModifier$1$1;-><init>(Landroidx/compose/material3/TopAppBarScrollBehavior;)V

    .line 664
    .line 665
    .line 666
    invoke-interface {v5, v14}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 667
    .line 668
    .line 669
    :cond_34
    check-cast v14, Ls9/c;

    .line 670
    .line 671
    const/4 v6, 0x0

    .line 672
    invoke-static {v14, v5, v6}, Landroidx/compose/foundation/gestures/DraggableKt;->rememberDraggableState(Ls9/c;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/DraggableState;

    .line 673
    .line 674
    .line 675
    move-result-object v29

    .line 676
    const/16 v14, 0x100

    .line 677
    .line 678
    if-ne v0, v14, :cond_35

    .line 679
    .line 680
    move v14, v4

    .line 681
    goto :goto_21

    .line 682
    :cond_35
    move v14, v6

    .line 683
    :goto_21
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v0

    .line 687
    if-nez v14, :cond_36

    .line 688
    .line 689
    sget-object v6, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 690
    .line 691
    invoke-virtual {v6}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object v6

    .line 695
    if-ne v0, v6, :cond_37

    .line 696
    .line 697
    :cond_36
    new-instance v0, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1;

    .line 698
    .line 699
    const/4 v6, 0x0

    .line 700
    invoke-direct {v0, v13, v6}, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1;-><init>(Landroidx/compose/material3/TopAppBarScrollBehavior;Li9/e;)V

    .line 701
    .line 702
    .line 703
    invoke-interface {v5, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 704
    .line 705
    .line 706
    :cond_37
    move-object/from16 v35, v0

    .line 707
    .line 708
    check-cast v35, Ls9/f;

    .line 709
    .line 710
    const/16 v37, 0xbc

    .line 711
    .line 712
    const/16 v38, 0x0

    .line 713
    .line 714
    const/16 v31, 0x0

    .line 715
    .line 716
    const/16 v32, 0x0

    .line 717
    .line 718
    const/16 v33, 0x0

    .line 719
    .line 720
    const/16 v34, 0x0

    .line 721
    .line 722
    const/16 v36, 0x0

    .line 723
    .line 724
    invoke-static/range {v28 .. v38}, Landroidx/compose/foundation/gestures/DraggableKt;->draggable$default(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/DraggableState;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLs9/f;Ls9/f;ZILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 725
    .line 726
    .line 727
    move-result-object v0

    .line 728
    goto :goto_22

    .line 729
    :cond_38
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 730
    .line 731
    :goto_22
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 732
    .line 733
    .line 734
    invoke-interface {v1, v0}, Landroidx/compose/ui/Modifier;->then(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    new-instance v9, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$6;

    .line 739
    .line 740
    move-object/from16 v14, p5

    .line 741
    .line 742
    move-object/from16 v17, p6

    .line 743
    .line 744
    move/from16 v16, v2

    .line 745
    .line 746
    move-object/from16 v21, v7

    .line 747
    .line 748
    move/from16 v19, v10

    .line 749
    .line 750
    move-object/from16 v22, v11

    .line 751
    .line 752
    move-object/from16 v20, v13

    .line 753
    .line 754
    move-object/from16 v24, v15

    .line 755
    .line 756
    move-object/from16 v13, p4

    .line 757
    .line 758
    move/from16 v11, p8

    .line 759
    .line 760
    move-object/from16 v10, p10

    .line 761
    .line 762
    move v15, v3

    .line 763
    invoke-direct/range {v9 .. v25}, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$6;-><init>(Landroidx/compose/foundation/layout/WindowInsets;FLandroidx/compose/material3/TopAppBarColors;Ls9/e;Landroidx/compose/ui/text/TextStyle;FZLs9/e;Ls9/e;FLandroidx/compose/material3/TopAppBarScrollBehavior;Ls9/e;Landroidx/compose/ui/text/TextStyle;FLkotlin/jvm/internal/j0;Z)V

    .line 764
    .line 765
    .line 766
    const/16 v2, 0x36

    .line 767
    .line 768
    const v3, -0x5078521b

    .line 769
    .line 770
    .line 771
    invoke-static {v3, v4, v9, v5, v2}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 772
    .line 773
    .line 774
    move-result-object v18

    .line 775
    const/high16 v20, 0xc00000

    .line 776
    .line 777
    const/16 v21, 0x7a

    .line 778
    .line 779
    const/4 v10, 0x0

    .line 780
    const-wide/16 v13, 0x0

    .line 781
    .line 782
    const/4 v15, 0x0

    .line 783
    const/16 v16, 0x0

    .line 784
    .line 785
    const/16 v17, 0x0

    .line 786
    .line 787
    move-object v9, v0

    .line 788
    move-object/from16 v19, v5

    .line 789
    .line 790
    move-wide/from16 v11, v26

    .line 791
    .line 792
    invoke-static/range {v9 .. v21}, Landroidx/compose/material3/SurfaceKt;->Surface-T9BRK9s(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 793
    .line 794
    .line 795
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 796
    .line 797
    .line 798
    move-result v0

    .line 799
    if-eqz v0, :cond_39

    .line 800
    .line 801
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 802
    .line 803
    .line 804
    :cond_39
    :goto_23
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 805
    .line 806
    .line 807
    move-result-object v0

    .line 808
    if-eqz v0, :cond_3a

    .line 809
    .line 810
    move-object v2, v0

    .line 811
    new-instance v0, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$7;

    .line 812
    .line 813
    move-object/from16 v3, p2

    .line 814
    .line 815
    move/from16 v4, p3

    .line 816
    .line 817
    move-object/from16 v5, p4

    .line 818
    .line 819
    move-object/from16 v6, p5

    .line 820
    .line 821
    move-object/from16 v7, p6

    .line 822
    .line 823
    move/from16 v9, p8

    .line 824
    .line 825
    move/from16 v10, p9

    .line 826
    .line 827
    move-object/from16 v11, p10

    .line 828
    .line 829
    move-object/from16 v12, p11

    .line 830
    .line 831
    move-object/from16 v13, p12

    .line 832
    .line 833
    move/from16 v14, p14

    .line 834
    .line 835
    move/from16 v15, p15

    .line 836
    .line 837
    move/from16 v16, p16

    .line 838
    .line 839
    move-object/from16 v39, v2

    .line 840
    .line 841
    move-object/from16 v2, p1

    .line 842
    .line 843
    invoke-direct/range {v0 .. v16}, Landroidx/compose/material3/AppBarKt$TwoRowsTopAppBar$7;-><init>(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;FLs9/e;Landroidx/compose/ui/text/TextStyle;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;III)V

    .line 844
    .line 845
    .line 846
    move-object/from16 v2, v39

    .line 847
    .line 848
    invoke-interface {v2, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 849
    .line 850
    .line 851
    :cond_3a
    return-void

    .line 852
    :cond_3b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 853
    .line 854
    const-string v1, "The expandedHeight is expected to be greater or equal to the collapsedHeight"

    .line 855
    .line 856
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    throw v0

    .line 860
    :cond_3c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 861
    .line 862
    const-string v1, "The expandedHeight is expected to be specified and finite"

    .line 863
    .line 864
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 865
    .line 866
    .line 867
    throw v0

    .line 868
    :cond_3d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 869
    .line 870
    const-string v1, "The collapsedHeight is expected to be specified and finite"

    .line 871
    .line 872
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 873
    .line 874
    .line 875
    throw v0
.end method

.method public static final synthetic access$SingleRowTopAppBar-cJHQLPU(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;ZLs9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/AppBarKt;->SingleRowTopAppBar-cJHQLPU(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;ZLs9/e;Ls9/f;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$TopAppBarLayout-kXwM9vE(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/ScrolledOffset;JJJLs9/e;Landroidx/compose/ui/text/TextStyle;FLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IZLs9/e;Ls9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p19}, Landroidx/compose/material3/AppBarKt;->TopAppBarLayout-kXwM9vE(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/ScrolledOffset;JJJLs9/e;Landroidx/compose/ui/text/TextStyle;FLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IZLs9/e;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$TwoRowsTopAppBar-nS6u9G4(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;FLs9/e;Landroidx/compose/ui/text/TextStyle;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;III)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material3/AppBarKt;->TwoRowsTopAppBar-nS6u9G4(Landroidx/compose/ui/Modifier;Ls9/e;Landroidx/compose/ui/text/TextStyle;FLs9/e;Landroidx/compose/ui/text/TextStyle;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;III)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getBottomAppBarHorizontalPadding$p()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/AppBarKt;->BottomAppBarHorizontalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getFABHorizontalPadding$p()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/AppBarKt;->FABHorizontalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getFABVerticalPadding$p()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/AppBarKt;->FABVerticalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getTopAppBarTitleInset$p()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/AppBarKt;->TopAppBarTitleInset:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$settleAppBar(Landroidx/compose/material3/TopAppBarState;FLandroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Li9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/AppBarKt;->settleAppBar(Landroidx/compose/material3/TopAppBarState;FLandroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Li9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$settleAppBarBottom(Landroidx/compose/material3/BottomAppBarState;FLandroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Li9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/AppBarKt;->settleAppBarBottom(Landroidx/compose/material3/BottomAppBarState;FLandroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Li9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final getBottomAppBarVerticalPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/AppBarKt;->BottomAppBarVerticalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final getTopTitleAlphaEasing()Landroidx/compose/animation/core/CubicBezierEasing;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/material3/AppBarKt;->TopTitleAlphaEasing:Landroidx/compose/animation/core/CubicBezierEasing;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final rememberBottomAppBarState(FFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/BottomAppBarState;
    .locals 8
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const p0, -0x800001

    .line 6
    .line 7
    .line 8
    :cond_0
    and-int/lit8 v0, p5, 0x2

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    move p1, v1

    .line 14
    :cond_1
    const/4 v0, 0x4

    .line 15
    and-int/2addr p5, v0

    .line 16
    if-eqz p5, :cond_2

    .line 17
    .line 18
    move p2, v1

    .line 19
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 20
    .line 21
    .line 22
    move-result p5

    .line 23
    if-eqz p5, :cond_3

    .line 24
    .line 25
    const/4 p5, -0x1

    .line 26
    const-string v1, "androidx.compose.material3.rememberBottomAppBarState (AppBar.kt:1610)"

    .line 27
    .line 28
    const v2, 0x54b0d200

    .line 29
    .line 30
    .line 31
    invoke-static {v2, p4, p5, v1}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_3
    const/4 p5, 0x0

    .line 35
    new-array v1, p5, [Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v2, Landroidx/compose/material3/BottomAppBarState;->Companion:Landroidx/compose/material3/BottomAppBarState$Companion;

    .line 38
    .line 39
    invoke-virtual {v2}, Landroidx/compose/material3/BottomAppBarState$Companion;->getSaver()Landroidx/compose/runtime/saveable/Saver;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    and-int/lit8 v3, p4, 0xe

    .line 44
    .line 45
    xor-int/lit8 v3, v3, 0x6

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    if-le v3, v0, :cond_4

    .line 49
    .line 50
    invoke-interface {p3, p0}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_5

    .line 55
    .line 56
    :cond_4
    and-int/lit8 v3, p4, 0x6

    .line 57
    .line 58
    if-ne v3, v0, :cond_6

    .line 59
    .line 60
    :cond_5
    move v0, v4

    .line 61
    goto :goto_0

    .line 62
    :cond_6
    move v0, p5

    .line 63
    :goto_0
    and-int/lit8 v3, p4, 0x70

    .line 64
    .line 65
    xor-int/lit8 v3, v3, 0x30

    .line 66
    .line 67
    const/16 v5, 0x20

    .line 68
    .line 69
    if-le v3, v5, :cond_7

    .line 70
    .line 71
    invoke-interface {p3, p1}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_8

    .line 76
    .line 77
    :cond_7
    and-int/lit8 v3, p4, 0x30

    .line 78
    .line 79
    if-ne v3, v5, :cond_9

    .line 80
    .line 81
    :cond_8
    move v3, v4

    .line 82
    goto :goto_1

    .line 83
    :cond_9
    move v3, p5

    .line 84
    :goto_1
    or-int/2addr v0, v3

    .line 85
    and-int/lit16 v3, p4, 0x380

    .line 86
    .line 87
    xor-int/lit16 v3, v3, 0x180

    .line 88
    .line 89
    const/16 v5, 0x100

    .line 90
    .line 91
    if-le v3, v5, :cond_a

    .line 92
    .line 93
    invoke-interface {p3, p2}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-nez v3, :cond_b

    .line 98
    .line 99
    :cond_a
    and-int/lit16 p4, p4, 0x180

    .line 100
    .line 101
    if-ne p4, v5, :cond_c

    .line 102
    .line 103
    :cond_b
    move p5, v4

    .line 104
    :cond_c
    or-int p4, v0, p5

    .line 105
    .line 106
    invoke-interface {p3}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p5

    .line 110
    if-nez p4, :cond_d

    .line 111
    .line 112
    sget-object p4, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 113
    .line 114
    invoke-virtual {p4}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p4

    .line 118
    if-ne p5, p4, :cond_e

    .line 119
    .line 120
    :cond_d
    new-instance p5, Landroidx/compose/material3/AppBarKt$rememberBottomAppBarState$1$1;

    .line 121
    .line 122
    invoke-direct {p5, p0, p1, p2}, Landroidx/compose/material3/AppBarKt$rememberBottomAppBarState$1$1;-><init>(FFF)V

    .line 123
    .line 124
    .line 125
    invoke-interface {p3, p5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    :cond_e
    move-object v4, p5

    .line 129
    check-cast v4, Ls9/a;

    .line 130
    .line 131
    const/4 v6, 0x0

    .line 132
    const/4 v7, 0x4

    .line 133
    const/4 v3, 0x0

    .line 134
    move-object v5, p3

    .line 135
    invoke-static/range {v1 .. v7}, Landroidx/compose/runtime/saveable/RememberSaveableKt;->rememberSaveable([Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Ljava/lang/String;Ls9/a;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    check-cast p0, Landroidx/compose/material3/BottomAppBarState;

    .line 140
    .line 141
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_f

    .line 146
    .line 147
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 148
    .line 149
    .line 150
    :cond_f
    return-object p0
.end method

.method public static final rememberTopAppBarState(FFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TopAppBarState;
    .locals 8
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const p0, -0x800001

    .line 6
    .line 7
    .line 8
    :cond_0
    and-int/lit8 v0, p5, 0x2

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    move p1, v1

    .line 14
    :cond_1
    const/4 v0, 0x4

    .line 15
    and-int/2addr p5, v0

    .line 16
    if-eqz p5, :cond_2

    .line 17
    .line 18
    move p2, v1

    .line 19
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 20
    .line 21
    .line 22
    move-result p5

    .line 23
    if-eqz p5, :cond_3

    .line 24
    .line 25
    const/4 p5, -0x1

    .line 26
    const-string v1, "androidx.compose.material3.rememberTopAppBarState (AppBar.kt:1291)"

    .line 27
    .line 28
    const v2, 0x6b67e0a2

    .line 29
    .line 30
    .line 31
    invoke-static {v2, p4, p5, v1}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_3
    const/4 p5, 0x0

    .line 35
    new-array v1, p5, [Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v2, Landroidx/compose/material3/TopAppBarState;->Companion:Landroidx/compose/material3/TopAppBarState$Companion;

    .line 38
    .line 39
    invoke-virtual {v2}, Landroidx/compose/material3/TopAppBarState$Companion;->getSaver()Landroidx/compose/runtime/saveable/Saver;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    and-int/lit8 v3, p4, 0xe

    .line 44
    .line 45
    xor-int/lit8 v3, v3, 0x6

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    if-le v3, v0, :cond_4

    .line 49
    .line 50
    invoke-interface {p3, p0}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_5

    .line 55
    .line 56
    :cond_4
    and-int/lit8 v3, p4, 0x6

    .line 57
    .line 58
    if-ne v3, v0, :cond_6

    .line 59
    .line 60
    :cond_5
    move v0, v4

    .line 61
    goto :goto_0

    .line 62
    :cond_6
    move v0, p5

    .line 63
    :goto_0
    and-int/lit8 v3, p4, 0x70

    .line 64
    .line 65
    xor-int/lit8 v3, v3, 0x30

    .line 66
    .line 67
    const/16 v5, 0x20

    .line 68
    .line 69
    if-le v3, v5, :cond_7

    .line 70
    .line 71
    invoke-interface {p3, p1}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_8

    .line 76
    .line 77
    :cond_7
    and-int/lit8 v3, p4, 0x30

    .line 78
    .line 79
    if-ne v3, v5, :cond_9

    .line 80
    .line 81
    :cond_8
    move v3, v4

    .line 82
    goto :goto_1

    .line 83
    :cond_9
    move v3, p5

    .line 84
    :goto_1
    or-int/2addr v0, v3

    .line 85
    and-int/lit16 v3, p4, 0x380

    .line 86
    .line 87
    xor-int/lit16 v3, v3, 0x180

    .line 88
    .line 89
    const/16 v5, 0x100

    .line 90
    .line 91
    if-le v3, v5, :cond_a

    .line 92
    .line 93
    invoke-interface {p3, p2}, Landroidx/compose/runtime/Composer;->changed(F)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-nez v3, :cond_b

    .line 98
    .line 99
    :cond_a
    and-int/lit16 p4, p4, 0x180

    .line 100
    .line 101
    if-ne p4, v5, :cond_c

    .line 102
    .line 103
    :cond_b
    move p5, v4

    .line 104
    :cond_c
    or-int p4, v0, p5

    .line 105
    .line 106
    invoke-interface {p3}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p5

    .line 110
    if-nez p4, :cond_d

    .line 111
    .line 112
    sget-object p4, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 113
    .line 114
    invoke-virtual {p4}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p4

    .line 118
    if-ne p5, p4, :cond_e

    .line 119
    .line 120
    :cond_d
    new-instance p5, Landroidx/compose/material3/AppBarKt$rememberTopAppBarState$1$1;

    .line 121
    .line 122
    invoke-direct {p5, p0, p1, p2}, Landroidx/compose/material3/AppBarKt$rememberTopAppBarState$1$1;-><init>(FFF)V

    .line 123
    .line 124
    .line 125
    invoke-interface {p3, p5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    :cond_e
    move-object v4, p5

    .line 129
    check-cast v4, Ls9/a;

    .line 130
    .line 131
    const/4 v6, 0x0

    .line 132
    const/4 v7, 0x4

    .line 133
    const/4 v3, 0x0

    .line 134
    move-object v5, p3

    .line 135
    invoke-static/range {v1 .. v7}, Landroidx/compose/runtime/saveable/RememberSaveableKt;->rememberSaveable([Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Ljava/lang/String;Ls9/a;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    check-cast p0, Landroidx/compose/material3/TopAppBarState;

    .line 140
    .line 141
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_f

    .line 146
    .line 147
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 148
    .line 149
    .line 150
    :cond_f
    return-object p0
.end method

.method private static final settleAppBar(Landroidx/compose/material3/TopAppBarState;FLandroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Li9/e;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/TopAppBarState;",
            "F",
            "Landroidx/compose/animation/core/DecayAnimationSpec<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/AnimationSpec<",
            "Ljava/lang/Float;",
            ">;",
            "Li9/e<",
            "-",
            "Landroidx/compose/ui/unit/Velocity;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    instance-of v2, v1, Landroidx/compose/material3/AppBarKt$settleAppBar$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Landroidx/compose/material3/AppBarKt$settleAppBar$1;

    .line 11
    .line 12
    iget v3, v2, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->label:I

    .line 22
    .line 23
    :goto_0
    move-object v7, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Landroidx/compose/material3/AppBarKt$settleAppBar$1;

    .line 26
    .line 27
    invoke-direct {v2, v1}, Landroidx/compose/material3/AppBarKt$settleAppBar$1;-><init>(Li9/e;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lj9/a;->j:Lj9/a;

    .line 34
    .line 35
    iget v3, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->label:I

    .line 36
    .line 37
    const/4 v10, 0x2

    .line 38
    const/4 v4, 0x1

    .line 39
    const/4 v11, 0x0

    .line 40
    if-eqz v3, :cond_3

    .line 41
    .line 42
    if-eq v3, v4, :cond_2

    .line 43
    .line 44
    if-ne v3, v10, :cond_1

    .line 45
    .line 46
    iget-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$0:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Lkotlin/jvm/internal/i0;

    .line 49
    .line 50
    invoke-static {v1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :cond_2
    iget-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$2:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, Lkotlin/jvm/internal/i0;

    .line 66
    .line 67
    iget-object v3, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$1:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v3, Landroidx/compose/animation/core/AnimationSpec;

    .line 70
    .line 71
    iget-object v4, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$0:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v4, Landroidx/compose/material3/TopAppBarState;

    .line 74
    .line 75
    invoke-static {v1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move-object v1, v0

    .line 79
    move-object v12, v3

    .line 80
    move-object v0, v4

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    invoke-static {v1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarState;->getCollapsedFraction()F

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    const v3, 0x3c23d70a    # 0.01f

    .line 90
    .line 91
    .line 92
    cmpg-float v1, v1, v3

    .line 93
    .line 94
    if-ltz v1, :cond_a

    .line 95
    .line 96
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarState;->getCollapsedFraction()F

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    const/high16 v3, 0x3f800000    # 1.0f

    .line 101
    .line 102
    cmpg-float v1, v1, v3

    .line 103
    .line 104
    if-nez v1, :cond_4

    .line 105
    .line 106
    goto/16 :goto_7

    .line 107
    .line 108
    :cond_4
    new-instance v1, Lkotlin/jvm/internal/i0;

    .line 109
    .line 110
    invoke-direct {v1}, Lkotlin/jvm/internal/i0;-><init>()V

    .line 111
    .line 112
    .line 113
    move/from16 v13, p1

    .line 114
    .line 115
    iput v13, v1, Lkotlin/jvm/internal/i0;->j:F

    .line 116
    .line 117
    if-eqz p2, :cond_6

    .line 118
    .line 119
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    cmpl-float v3, v5, v3

    .line 124
    .line 125
    if-lez v3, :cond_6

    .line 126
    .line 127
    new-instance v3, Lkotlin/jvm/internal/i0;

    .line 128
    .line 129
    invoke-direct {v3}, Lkotlin/jvm/internal/i0;-><init>()V

    .line 130
    .line 131
    .line 132
    const/16 v19, 0x1c

    .line 133
    .line 134
    const/16 v20, 0x0

    .line 135
    .line 136
    const/4 v12, 0x0

    .line 137
    const-wide/16 v14, 0x0

    .line 138
    .line 139
    const-wide/16 v16, 0x0

    .line 140
    .line 141
    const/16 v18, 0x0

    .line 142
    .line 143
    invoke-static/range {v12 .. v20}, Landroidx/compose/animation/core/AnimationStateKt;->AnimationState$default(FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/AnimationState;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    new-instance v6, Landroidx/compose/material3/AppBarKt$settleAppBar$2;

    .line 148
    .line 149
    invoke-direct {v6, v3, v0, v1}, Landroidx/compose/material3/AppBarKt$settleAppBar$2;-><init>(Lkotlin/jvm/internal/i0;Landroidx/compose/material3/TopAppBarState;Lkotlin/jvm/internal/i0;)V

    .line 150
    .line 151
    .line 152
    iput-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$0:Ljava/lang/Object;

    .line 153
    .line 154
    move-object/from16 v12, p3

    .line 155
    .line 156
    iput-object v12, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$1:Ljava/lang/Object;

    .line 157
    .line 158
    iput-object v1, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$2:Ljava/lang/Object;

    .line 159
    .line 160
    iput v4, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->label:I

    .line 161
    .line 162
    move-object v3, v5

    .line 163
    const/4 v5, 0x0

    .line 164
    const/4 v8, 0x2

    .line 165
    const/4 v9, 0x0

    .line 166
    move-object/from16 v4, p2

    .line 167
    .line 168
    invoke-static/range {v3 .. v9}, Landroidx/compose/animation/core/SuspendAnimationKt;->animateDecay$default(Landroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/DecayAnimationSpec;ZLs9/c;Li9/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    if-ne v3, v2, :cond_5

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_5
    :goto_2
    move-object v5, v12

    .line 176
    goto :goto_3

    .line 177
    :cond_6
    move-object/from16 v12, p3

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :goto_3
    if-eqz v5, :cond_9

    .line 181
    .line 182
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarState;->getHeightOffset()F

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    cmpg-float v3, v3, v11

    .line 187
    .line 188
    if-gez v3, :cond_9

    .line 189
    .line 190
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarState;->getHeightOffset()F

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarState;->getHeightOffsetLimit()F

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    cmpl-float v3, v3, v4

    .line 199
    .line 200
    if-lez v3, :cond_9

    .line 201
    .line 202
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarState;->getHeightOffset()F

    .line 203
    .line 204
    .line 205
    move-result v12

    .line 206
    const/16 v19, 0x1e

    .line 207
    .line 208
    const/16 v20, 0x0

    .line 209
    .line 210
    const/4 v13, 0x0

    .line 211
    const-wide/16 v14, 0x0

    .line 212
    .line 213
    const-wide/16 v16, 0x0

    .line 214
    .line 215
    const/16 v18, 0x0

    .line 216
    .line 217
    invoke-static/range {v12 .. v20}, Landroidx/compose/animation/core/AnimationStateKt;->AnimationState$default(FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/AnimationState;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarState;->getCollapsedFraction()F

    .line 222
    .line 223
    .line 224
    move-result v4

    .line 225
    const/high16 v6, 0x3f000000    # 0.5f

    .line 226
    .line 227
    cmpg-float v4, v4, v6

    .line 228
    .line 229
    if-gez v4, :cond_7

    .line 230
    .line 231
    move v4, v11

    .line 232
    goto :goto_4

    .line 233
    :cond_7
    invoke-virtual {v0}, Landroidx/compose/material3/TopAppBarState;->getHeightOffsetLimit()F

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    :goto_4
    new-instance v6, Ljava/lang/Float;

    .line 238
    .line 239
    invoke-direct {v6, v4}, Ljava/lang/Float;-><init>(F)V

    .line 240
    .line 241
    .line 242
    new-instance v4, Landroidx/compose/material3/AppBarKt$settleAppBar$3;

    .line 243
    .line 244
    invoke-direct {v4, v0}, Landroidx/compose/material3/AppBarKt$settleAppBar$3;-><init>(Landroidx/compose/material3/TopAppBarState;)V

    .line 245
    .line 246
    .line 247
    iput-object v1, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$0:Ljava/lang/Object;

    .line 248
    .line 249
    const/4 v0, 0x0

    .line 250
    iput-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$1:Ljava/lang/Object;

    .line 251
    .line 252
    iput-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->L$2:Ljava/lang/Object;

    .line 253
    .line 254
    iput v10, v7, Landroidx/compose/material3/AppBarKt$settleAppBar$1;->label:I

    .line 255
    .line 256
    move-object v8, v7

    .line 257
    move-object v7, v4

    .line 258
    move-object v4, v6

    .line 259
    const/4 v6, 0x0

    .line 260
    const/4 v9, 0x4

    .line 261
    const/4 v10, 0x0

    .line 262
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/core/SuspendAnimationKt;->animateTo$default(Landroidx/compose/animation/core/AnimationState;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;ZLs9/c;Li9/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    if-ne v0, v2, :cond_8

    .line 267
    .line 268
    :goto_5
    return-object v2

    .line 269
    :cond_8
    move-object v0, v1

    .line 270
    :goto_6
    move-object v1, v0

    .line 271
    :cond_9
    iget v0, v1, Lkotlin/jvm/internal/i0;->j:F

    .line 272
    .line 273
    invoke-static {v11, v0}, Landroidx/compose/ui/unit/VelocityKt;->Velocity(FF)J

    .line 274
    .line 275
    .line 276
    move-result-wide v0

    .line 277
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/Velocity;->box-impl(J)Landroidx/compose/ui/unit/Velocity;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    return-object v0

    .line 282
    :cond_a
    :goto_7
    sget-object v0, Landroidx/compose/ui/unit/Velocity;->Companion:Landroidx/compose/ui/unit/Velocity$Companion;

    .line 283
    .line 284
    invoke-virtual {v0}, Landroidx/compose/ui/unit/Velocity$Companion;->getZero-9UxMQ8M()J

    .line 285
    .line 286
    .line 287
    move-result-wide v0

    .line 288
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/Velocity;->box-impl(J)Landroidx/compose/ui/unit/Velocity;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    return-object v0
.end method

.method private static final settleAppBarBottom(Landroidx/compose/material3/BottomAppBarState;FLandroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Li9/e;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/BottomAppBarState;",
            "F",
            "Landroidx/compose/animation/core/DecayAnimationSpec<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/AnimationSpec<",
            "Ljava/lang/Float;",
            ">;",
            "Li9/e<",
            "-",
            "Landroidx/compose/ui/unit/Velocity;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    instance-of v2, v1, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;

    .line 11
    .line 12
    iget v3, v2, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->label:I

    .line 22
    .line 23
    :goto_0
    move-object v7, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;

    .line 26
    .line 27
    invoke-direct {v2, v1}, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;-><init>(Li9/e;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lj9/a;->j:Lj9/a;

    .line 34
    .line 35
    iget v3, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->label:I

    .line 36
    .line 37
    const/4 v10, 0x2

    .line 38
    const/4 v4, 0x1

    .line 39
    const/4 v11, 0x0

    .line 40
    if-eqz v3, :cond_3

    .line 41
    .line 42
    if-eq v3, v4, :cond_2

    .line 43
    .line 44
    if-ne v3, v10, :cond_1

    .line 45
    .line 46
    iget-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$0:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Lkotlin/jvm/internal/i0;

    .line 49
    .line 50
    invoke-static {v1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :cond_2
    iget-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$2:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, Lkotlin/jvm/internal/i0;

    .line 66
    .line 67
    iget-object v3, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$1:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v3, Landroidx/compose/animation/core/AnimationSpec;

    .line 70
    .line 71
    iget-object v4, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$0:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v4, Landroidx/compose/material3/BottomAppBarState;

    .line 74
    .line 75
    invoke-static {v1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move-object v1, v0

    .line 79
    move-object v12, v3

    .line 80
    move-object v0, v4

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    invoke-static {v1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v0}, Landroidx/compose/material3/BottomAppBarState;->getCollapsedFraction()F

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    const v3, 0x3c23d70a    # 0.01f

    .line 90
    .line 91
    .line 92
    cmpg-float v1, v1, v3

    .line 93
    .line 94
    if-ltz v1, :cond_a

    .line 95
    .line 96
    invoke-interface {v0}, Landroidx/compose/material3/BottomAppBarState;->getCollapsedFraction()F

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    const/high16 v3, 0x3f800000    # 1.0f

    .line 101
    .line 102
    cmpg-float v1, v1, v3

    .line 103
    .line 104
    if-nez v1, :cond_4

    .line 105
    .line 106
    goto/16 :goto_7

    .line 107
    .line 108
    :cond_4
    new-instance v1, Lkotlin/jvm/internal/i0;

    .line 109
    .line 110
    invoke-direct {v1}, Lkotlin/jvm/internal/i0;-><init>()V

    .line 111
    .line 112
    .line 113
    move/from16 v13, p1

    .line 114
    .line 115
    iput v13, v1, Lkotlin/jvm/internal/i0;->j:F

    .line 116
    .line 117
    if-eqz p2, :cond_6

    .line 118
    .line 119
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    cmpl-float v3, v5, v3

    .line 124
    .line 125
    if-lez v3, :cond_6

    .line 126
    .line 127
    new-instance v3, Lkotlin/jvm/internal/i0;

    .line 128
    .line 129
    invoke-direct {v3}, Lkotlin/jvm/internal/i0;-><init>()V

    .line 130
    .line 131
    .line 132
    const/16 v19, 0x1c

    .line 133
    .line 134
    const/16 v20, 0x0

    .line 135
    .line 136
    const/4 v12, 0x0

    .line 137
    const-wide/16 v14, 0x0

    .line 138
    .line 139
    const-wide/16 v16, 0x0

    .line 140
    .line 141
    const/16 v18, 0x0

    .line 142
    .line 143
    invoke-static/range {v12 .. v20}, Landroidx/compose/animation/core/AnimationStateKt;->AnimationState$default(FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/AnimationState;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    new-instance v6, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$2;

    .line 148
    .line 149
    invoke-direct {v6, v3, v0, v1}, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$2;-><init>(Lkotlin/jvm/internal/i0;Landroidx/compose/material3/BottomAppBarState;Lkotlin/jvm/internal/i0;)V

    .line 150
    .line 151
    .line 152
    iput-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$0:Ljava/lang/Object;

    .line 153
    .line 154
    move-object/from16 v12, p3

    .line 155
    .line 156
    iput-object v12, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$1:Ljava/lang/Object;

    .line 157
    .line 158
    iput-object v1, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$2:Ljava/lang/Object;

    .line 159
    .line 160
    iput v4, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->label:I

    .line 161
    .line 162
    move-object v3, v5

    .line 163
    const/4 v5, 0x0

    .line 164
    const/4 v8, 0x2

    .line 165
    const/4 v9, 0x0

    .line 166
    move-object/from16 v4, p2

    .line 167
    .line 168
    invoke-static/range {v3 .. v9}, Landroidx/compose/animation/core/SuspendAnimationKt;->animateDecay$default(Landroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/DecayAnimationSpec;ZLs9/c;Li9/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    if-ne v3, v2, :cond_5

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_5
    :goto_2
    move-object v5, v12

    .line 176
    goto :goto_3

    .line 177
    :cond_6
    move-object/from16 v12, p3

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :goto_3
    if-eqz v5, :cond_9

    .line 181
    .line 182
    invoke-interface {v0}, Landroidx/compose/material3/BottomAppBarState;->getHeightOffset()F

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    cmpg-float v3, v3, v11

    .line 187
    .line 188
    if-gez v3, :cond_9

    .line 189
    .line 190
    invoke-interface {v0}, Landroidx/compose/material3/BottomAppBarState;->getHeightOffset()F

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    invoke-interface {v0}, Landroidx/compose/material3/BottomAppBarState;->getHeightOffsetLimit()F

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    cmpl-float v3, v3, v4

    .line 199
    .line 200
    if-lez v3, :cond_9

    .line 201
    .line 202
    invoke-interface {v0}, Landroidx/compose/material3/BottomAppBarState;->getHeightOffset()F

    .line 203
    .line 204
    .line 205
    move-result v12

    .line 206
    const/16 v19, 0x1e

    .line 207
    .line 208
    const/16 v20, 0x0

    .line 209
    .line 210
    const/4 v13, 0x0

    .line 211
    const-wide/16 v14, 0x0

    .line 212
    .line 213
    const-wide/16 v16, 0x0

    .line 214
    .line 215
    const/16 v18, 0x0

    .line 216
    .line 217
    invoke-static/range {v12 .. v20}, Landroidx/compose/animation/core/AnimationStateKt;->AnimationState$default(FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/AnimationState;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-interface {v0}, Landroidx/compose/material3/BottomAppBarState;->getCollapsedFraction()F

    .line 222
    .line 223
    .line 224
    move-result v4

    .line 225
    const/high16 v6, 0x3f000000    # 0.5f

    .line 226
    .line 227
    cmpg-float v4, v4, v6

    .line 228
    .line 229
    if-gez v4, :cond_7

    .line 230
    .line 231
    move v4, v11

    .line 232
    goto :goto_4

    .line 233
    :cond_7
    invoke-interface {v0}, Landroidx/compose/material3/BottomAppBarState;->getHeightOffsetLimit()F

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    :goto_4
    new-instance v6, Ljava/lang/Float;

    .line 238
    .line 239
    invoke-direct {v6, v4}, Ljava/lang/Float;-><init>(F)V

    .line 240
    .line 241
    .line 242
    new-instance v4, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$3;

    .line 243
    .line 244
    invoke-direct {v4, v0}, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$3;-><init>(Landroidx/compose/material3/BottomAppBarState;)V

    .line 245
    .line 246
    .line 247
    iput-object v1, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$0:Ljava/lang/Object;

    .line 248
    .line 249
    const/4 v0, 0x0

    .line 250
    iput-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$1:Ljava/lang/Object;

    .line 251
    .line 252
    iput-object v0, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->L$2:Ljava/lang/Object;

    .line 253
    .line 254
    iput v10, v7, Landroidx/compose/material3/AppBarKt$settleAppBarBottom$1;->label:I

    .line 255
    .line 256
    move-object v8, v7

    .line 257
    move-object v7, v4

    .line 258
    move-object v4, v6

    .line 259
    const/4 v6, 0x0

    .line 260
    const/4 v9, 0x4

    .line 261
    const/4 v10, 0x0

    .line 262
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/core/SuspendAnimationKt;->animateTo$default(Landroidx/compose/animation/core/AnimationState;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;ZLs9/c;Li9/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    if-ne v0, v2, :cond_8

    .line 267
    .line 268
    :goto_5
    return-object v2

    .line 269
    :cond_8
    move-object v0, v1

    .line 270
    :goto_6
    move-object v1, v0

    .line 271
    :cond_9
    iget v0, v1, Lkotlin/jvm/internal/i0;->j:F

    .line 272
    .line 273
    invoke-static {v11, v0}, Landroidx/compose/ui/unit/VelocityKt;->Velocity(FF)J

    .line 274
    .line 275
    .line 276
    move-result-wide v0

    .line 277
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/Velocity;->box-impl(J)Landroidx/compose/ui/unit/Velocity;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    return-object v0

    .line 282
    :cond_a
    :goto_7
    sget-object v0, Landroidx/compose/ui/unit/Velocity;->Companion:Landroidx/compose/ui/unit/Velocity$Companion;

    .line 283
    .line 284
    invoke-virtual {v0}, Landroidx/compose/ui/unit/Velocity$Companion;->getZero-9UxMQ8M()J

    .line 285
    .line 286
    .line 287
    move-result-wide v0

    .line 288
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/Velocity;->box-impl(J)Landroidx/compose/ui/unit/Velocity;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    return-object v0
.end method
