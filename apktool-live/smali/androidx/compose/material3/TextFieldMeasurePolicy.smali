.class final Landroidx/compose/material3/TextFieldMeasurePolicy;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/compose/ui/layout/MeasurePolicy;


# instance fields
.field private final animationProgress:F

.field private final paddingValues:Landroidx/compose/foundation/layout/PaddingValues;

.field private final singleLine:Z


# direct methods
.method public constructor <init>(ZFLandroidx/compose/foundation/layout/PaddingValues;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/TextFieldMeasurePolicy;->singleLine:Z

    .line 5
    .line 6
    iput p2, p0, Landroidx/compose/material3/TextFieldMeasurePolicy;->animationProgress:F

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/compose/material3/TextFieldMeasurePolicy;->paddingValues:Landroidx/compose/foundation/layout/PaddingValues;

    .line 9
    .line 10
    return-void
.end method

.method public static final synthetic access$getAnimationProgress$p(Landroidx/compose/material3/TextFieldMeasurePolicy;)F
    .locals 0

    .line 1
    iget p0, p0, Landroidx/compose/material3/TextFieldMeasurePolicy;->animationProgress:F

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$getPaddingValues$p(Landroidx/compose/material3/TextFieldMeasurePolicy;)Landroidx/compose/foundation/layout/PaddingValues;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/material3/TextFieldMeasurePolicy;->paddingValues:Landroidx/compose/foundation/layout/PaddingValues;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSingleLine$p(Landroidx/compose/material3/TextFieldMeasurePolicy;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/compose/material3/TextFieldMeasurePolicy;->singleLine:Z

    .line 2
    .line 3
    return p0
.end method

.method private final intrinsicHeight(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILs9/e;)I
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/IntrinsicMeasureScope;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/IntrinsicMeasurable;",
            ">;I",
            "Ls9/e;",
            ")I"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v5, 0x0

    .line 12
    :goto_0
    if-ge v5, v3, :cond_1

    .line 13
    .line 14
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v7

    .line 18
    move-object v8, v7

    .line 19
    check-cast v8, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 20
    .line 21
    invoke-static {v8}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    const-string v9, "Leading"

    .line 26
    .line 27
    invoke-static {v8, v9}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    if-eqz v8, :cond_0

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v7, 0x0

    .line 38
    :goto_1
    check-cast v7, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 39
    .line 40
    const v3, 0x7fffffff

    .line 41
    .line 42
    .line 43
    if-eqz v7, :cond_2

    .line 44
    .line 45
    invoke-interface {v7, v3}, Landroidx/compose/ui/layout/IntrinsicMeasurable;->maxIntrinsicWidth(I)I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    move/from16 v8, p3

    .line 50
    .line 51
    invoke-static {v8, v5}, Landroidx/compose/material3/TextFieldKt;->access$substractConstraintSafely(II)I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    invoke-interface {v2, v7, v9}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    check-cast v7, Ljava/lang/Number;

    .line 64
    .line 65
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    move v9, v7

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    move/from16 v8, p3

    .line 72
    .line 73
    move v5, v8

    .line 74
    const/4 v9, 0x0

    .line 75
    :goto_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    const/4 v10, 0x0

    .line 80
    :goto_3
    if-ge v10, v7, :cond_4

    .line 81
    .line 82
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v11

    .line 86
    move-object v12, v11

    .line 87
    check-cast v12, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 88
    .line 89
    invoke-static {v12}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v12

    .line 93
    const-string v13, "Trailing"

    .line 94
    .line 95
    invoke-static {v12, v13}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v12

    .line 99
    if-eqz v12, :cond_3

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_4
    const/4 v11, 0x0

    .line 106
    :goto_4
    check-cast v11, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 107
    .line 108
    if-eqz v11, :cond_5

    .line 109
    .line 110
    invoke-interface {v11, v3}, Landroidx/compose/ui/layout/IntrinsicMeasurable;->maxIntrinsicWidth(I)I

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    invoke-static {v5, v7}, Landroidx/compose/material3/TextFieldKt;->access$substractConstraintSafely(II)I

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    invoke-interface {v2, v11, v7}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    check-cast v7, Ljava/lang/Number;

    .line 127
    .line 128
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    move v10, v7

    .line 133
    goto :goto_5

    .line 134
    :cond_5
    const/4 v10, 0x0

    .line 135
    :goto_5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    const/4 v11, 0x0

    .line 140
    :goto_6
    if-ge v11, v7, :cond_7

    .line 141
    .line 142
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    move-object v13, v12

    .line 147
    check-cast v13, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 148
    .line 149
    invoke-static {v13}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    const-string v14, "Label"

    .line 154
    .line 155
    invoke-static {v13, v14}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v13

    .line 159
    if-eqz v13, :cond_6

    .line 160
    .line 161
    goto :goto_7

    .line 162
    :cond_6
    add-int/lit8 v11, v11, 0x1

    .line 163
    .line 164
    goto :goto_6

    .line 165
    :cond_7
    const/4 v12, 0x0

    .line 166
    :goto_7
    check-cast v12, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 167
    .line 168
    if-eqz v12, :cond_8

    .line 169
    .line 170
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v7

    .line 174
    invoke-interface {v2, v12, v7}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    check-cast v7, Ljava/lang/Number;

    .line 179
    .line 180
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 181
    .line 182
    .line 183
    move-result v7

    .line 184
    goto :goto_8

    .line 185
    :cond_8
    const/4 v7, 0x0

    .line 186
    :goto_8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 187
    .line 188
    .line 189
    move-result v11

    .line 190
    const/4 v12, 0x0

    .line 191
    :goto_9
    if-ge v12, v11, :cond_a

    .line 192
    .line 193
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v13

    .line 197
    move-object v14, v13

    .line 198
    check-cast v14, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 199
    .line 200
    invoke-static {v14}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v14

    .line 204
    const-string v15, "Prefix"

    .line 205
    .line 206
    invoke-static {v14, v15}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v14

    .line 210
    if-eqz v14, :cond_9

    .line 211
    .line 212
    goto :goto_a

    .line 213
    :cond_9
    add-int/lit8 v12, v12, 0x1

    .line 214
    .line 215
    goto :goto_9

    .line 216
    :cond_a
    const/4 v13, 0x0

    .line 217
    :goto_a
    check-cast v13, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 218
    .line 219
    if-eqz v13, :cond_b

    .line 220
    .line 221
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 222
    .line 223
    .line 224
    move-result-object v11

    .line 225
    invoke-interface {v2, v13, v11}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v11

    .line 229
    check-cast v11, Ljava/lang/Number;

    .line 230
    .line 231
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 232
    .line 233
    .line 234
    move-result v11

    .line 235
    invoke-interface {v13, v3}, Landroidx/compose/ui/layout/IntrinsicMeasurable;->maxIntrinsicWidth(I)I

    .line 236
    .line 237
    .line 238
    move-result v12

    .line 239
    invoke-static {v5, v12}, Landroidx/compose/material3/TextFieldKt;->access$substractConstraintSafely(II)I

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    goto :goto_b

    .line 244
    :cond_b
    const/4 v11, 0x0

    .line 245
    :goto_b
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 246
    .line 247
    .line 248
    move-result v12

    .line 249
    const/4 v13, 0x0

    .line 250
    :goto_c
    if-ge v13, v12, :cond_d

    .line 251
    .line 252
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v14

    .line 256
    move-object v15, v14

    .line 257
    check-cast v15, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 258
    .line 259
    invoke-static {v15}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v15

    .line 263
    const-string v4, "Suffix"

    .line 264
    .line 265
    invoke-static {v15, v4}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v4

    .line 269
    if-eqz v4, :cond_c

    .line 270
    .line 271
    goto :goto_d

    .line 272
    :cond_c
    add-int/lit8 v13, v13, 0x1

    .line 273
    .line 274
    goto :goto_c

    .line 275
    :cond_d
    const/4 v14, 0x0

    .line 276
    :goto_d
    check-cast v14, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 277
    .line 278
    if-eqz v14, :cond_e

    .line 279
    .line 280
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    invoke-interface {v2, v14, v4}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v4

    .line 288
    check-cast v4, Ljava/lang/Number;

    .line 289
    .line 290
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 291
    .line 292
    .line 293
    move-result v4

    .line 294
    invoke-interface {v14, v3}, Landroidx/compose/ui/layout/IntrinsicMeasurable;->maxIntrinsicWidth(I)I

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    invoke-static {v5, v3}, Landroidx/compose/material3/TextFieldKt;->access$substractConstraintSafely(II)I

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    move v12, v4

    .line 303
    goto :goto_e

    .line 304
    :cond_e
    const/4 v12, 0x0

    .line 305
    :goto_e
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    const/4 v4, 0x0

    .line 310
    :goto_f
    if-ge v4, v3, :cond_16

    .line 311
    .line 312
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v13

    .line 316
    move-object v14, v13

    .line 317
    check-cast v14, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 318
    .line 319
    invoke-static {v14}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v14

    .line 323
    const-string v15, "TextField"

    .line 324
    .line 325
    invoke-static {v14, v15}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v14

    .line 329
    if-eqz v14, :cond_15

    .line 330
    .line 331
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    invoke-interface {v2, v13, v3}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    check-cast v3, Ljava/lang/Number;

    .line 340
    .line 341
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 342
    .line 343
    .line 344
    move-result v3

    .line 345
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 346
    .line 347
    .line 348
    move-result v4

    .line 349
    const/4 v13, 0x0

    .line 350
    :goto_10
    if-ge v13, v4, :cond_10

    .line 351
    .line 352
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v14

    .line 356
    move-object v15, v14

    .line 357
    check-cast v15, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 358
    .line 359
    invoke-static {v15}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v15

    .line 363
    const-string v6, "Hint"

    .line 364
    .line 365
    invoke-static {v15, v6}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v6

    .line 369
    if-eqz v6, :cond_f

    .line 370
    .line 371
    goto :goto_11

    .line 372
    :cond_f
    add-int/lit8 v13, v13, 0x1

    .line 373
    .line 374
    goto :goto_10

    .line 375
    :cond_10
    const/4 v14, 0x0

    .line 376
    :goto_11
    check-cast v14, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 377
    .line 378
    if-eqz v14, :cond_11

    .line 379
    .line 380
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    invoke-interface {v2, v14, v4}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    check-cast v4, Ljava/lang/Number;

    .line 389
    .line 390
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 391
    .line 392
    .line 393
    move-result v4

    .line 394
    move v13, v4

    .line 395
    goto :goto_12

    .line 396
    :cond_11
    const/4 v13, 0x0

    .line 397
    :goto_12
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 398
    .line 399
    .line 400
    move-result v4

    .line 401
    const/4 v5, 0x0

    .line 402
    :goto_13
    if-ge v5, v4, :cond_13

    .line 403
    .line 404
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v6

    .line 408
    move-object v14, v6

    .line 409
    check-cast v14, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 410
    .line 411
    invoke-static {v14}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v14

    .line 415
    const-string v15, "Supporting"

    .line 416
    .line 417
    invoke-static {v14, v15}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v14

    .line 421
    if-eqz v14, :cond_12

    .line 422
    .line 423
    goto :goto_14

    .line 424
    :cond_12
    add-int/lit8 v5, v5, 0x1

    .line 425
    .line 426
    goto :goto_13

    .line 427
    :cond_13
    const/4 v6, 0x0

    .line 428
    :goto_14
    check-cast v6, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 429
    .line 430
    if-eqz v6, :cond_14

    .line 431
    .line 432
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    invoke-interface {v2, v6, v1}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    check-cast v1, Ljava/lang/Number;

    .line 441
    .line 442
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 443
    .line 444
    .line 445
    move-result v4

    .line 446
    move v14, v4

    .line 447
    goto :goto_15

    .line 448
    :cond_14
    const/4 v14, 0x0

    .line 449
    :goto_15
    iget v15, v0, Landroidx/compose/material3/TextFieldMeasurePolicy;->animationProgress:F

    .line 450
    .line 451
    invoke-static {}, Landroidx/compose/material3/internal/TextFieldImplKt;->getZeroConstraints()J

    .line 452
    .line 453
    .line 454
    move-result-wide v16

    .line 455
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/unit/Density;->getDensity()F

    .line 456
    .line 457
    .line 458
    move-result v18

    .line 459
    iget-object v1, v0, Landroidx/compose/material3/TextFieldMeasurePolicy;->paddingValues:Landroidx/compose/foundation/layout/PaddingValues;

    .line 460
    .line 461
    move-object/from16 v19, v1

    .line 462
    .line 463
    move v8, v7

    .line 464
    move v7, v3

    .line 465
    invoke-static/range {v7 .. v19}, Landroidx/compose/material3/TextFieldKt;->access$calculateHeight-mKXJcVc(IIIIIIIIFJFLandroidx/compose/foundation/layout/PaddingValues;)I

    .line 466
    .line 467
    .line 468
    move-result v1

    .line 469
    return v1

    .line 470
    :cond_15
    add-int/lit8 v4, v4, 0x1

    .line 471
    .line 472
    goto/16 :goto_f

    .line 473
    .line 474
    :cond_16
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 475
    .line 476
    const-string v2, "Collection contains no element matching the predicate."

    .line 477
    .line 478
    invoke-direct {v1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    throw v1
.end method

.method private final intrinsicWidth(Ljava/util/List;ILs9/e;)I
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/IntrinsicMeasurable;",
            ">;I",
            "Ls9/e;",
            ")I"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    if-ge v4, v2, :cond_13

    .line 12
    .line 13
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    move-object v6, v5

    .line 18
    check-cast v6, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 19
    .line 20
    invoke-static {v6}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    const-string v7, "TextField"

    .line 25
    .line 26
    invoke-static {v6, v7}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    if-eqz v6, :cond_12

    .line 31
    .line 32
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v1, v5, v2}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/lang/Number;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    move v4, v3

    .line 51
    :goto_1
    const/4 v5, 0x0

    .line 52
    if-ge v4, v2, :cond_1

    .line 53
    .line 54
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    move-object v7, v6

    .line 59
    check-cast v7, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 60
    .line 61
    invoke-static {v7}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    const-string v9, "Label"

    .line 66
    .line 67
    invoke-static {v7, v9}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    if-eqz v7, :cond_0

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    move-object v6, v5

    .line 78
    :goto_2
    check-cast v6, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 79
    .line 80
    if-eqz v6, :cond_2

    .line 81
    .line 82
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-interface {v1, v6, v2}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Ljava/lang/Number;

    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    move v9, v2

    .line 97
    goto :goto_3

    .line 98
    :cond_2
    move v9, v3

    .line 99
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    move v4, v3

    .line 104
    :goto_4
    if-ge v4, v2, :cond_4

    .line 105
    .line 106
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    move-object v7, v6

    .line 111
    check-cast v7, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 112
    .line 113
    invoke-static {v7}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    const-string v10, "Trailing"

    .line 118
    .line 119
    invoke-static {v7, v10}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    if-eqz v7, :cond_3

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_4
    move-object v6, v5

    .line 130
    :goto_5
    check-cast v6, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 131
    .line 132
    if-eqz v6, :cond_5

    .line 133
    .line 134
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-interface {v1, v6, v2}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    check-cast v2, Ljava/lang/Number;

    .line 143
    .line 144
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    goto :goto_6

    .line 149
    :cond_5
    move v2, v3

    .line 150
    :goto_6
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    move v6, v3

    .line 155
    :goto_7
    if-ge v6, v4, :cond_7

    .line 156
    .line 157
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    move-object v10, v7

    .line 162
    check-cast v10, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 163
    .line 164
    invoke-static {v10}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    const-string v11, "Prefix"

    .line 169
    .line 170
    invoke-static {v10, v11}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v10

    .line 174
    if-eqz v10, :cond_6

    .line 175
    .line 176
    goto :goto_8

    .line 177
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 178
    .line 179
    goto :goto_7

    .line 180
    :cond_7
    move-object v7, v5

    .line 181
    :goto_8
    check-cast v7, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 182
    .line 183
    if-eqz v7, :cond_8

    .line 184
    .line 185
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    invoke-interface {v1, v7, v4}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    check-cast v4, Ljava/lang/Number;

    .line 194
    .line 195
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    move v6, v4

    .line 200
    goto :goto_9

    .line 201
    :cond_8
    move v6, v3

    .line 202
    :goto_9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    move v7, v3

    .line 207
    :goto_a
    if-ge v7, v4, :cond_a

    .line 208
    .line 209
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v10

    .line 213
    move-object v11, v10

    .line 214
    check-cast v11, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 215
    .line 216
    invoke-static {v11}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v11

    .line 220
    const-string v12, "Suffix"

    .line 221
    .line 222
    invoke-static {v11, v12}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v11

    .line 226
    if-eqz v11, :cond_9

    .line 227
    .line 228
    goto :goto_b

    .line 229
    :cond_9
    add-int/lit8 v7, v7, 0x1

    .line 230
    .line 231
    goto :goto_a

    .line 232
    :cond_a
    move-object v10, v5

    .line 233
    :goto_b
    check-cast v10, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 234
    .line 235
    if-eqz v10, :cond_b

    .line 236
    .line 237
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    invoke-interface {v1, v10, v4}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    check-cast v4, Ljava/lang/Number;

    .line 246
    .line 247
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    move v7, v4

    .line 252
    goto :goto_c

    .line 253
    :cond_b
    move v7, v3

    .line 254
    :goto_c
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    move v10, v3

    .line 259
    :goto_d
    if-ge v10, v4, :cond_d

    .line 260
    .line 261
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v11

    .line 265
    move-object v12, v11

    .line 266
    check-cast v12, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 267
    .line 268
    invoke-static {v12}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v12

    .line 272
    const-string v13, "Leading"

    .line 273
    .line 274
    invoke-static {v12, v13}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v12

    .line 278
    if-eqz v12, :cond_c

    .line 279
    .line 280
    goto :goto_e

    .line 281
    :cond_c
    add-int/lit8 v10, v10, 0x1

    .line 282
    .line 283
    goto :goto_d

    .line 284
    :cond_d
    move-object v11, v5

    .line 285
    :goto_e
    check-cast v11, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 286
    .line 287
    if-eqz v11, :cond_e

    .line 288
    .line 289
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 290
    .line 291
    .line 292
    move-result-object v4

    .line 293
    invoke-interface {v1, v11, v4}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v4

    .line 297
    check-cast v4, Ljava/lang/Number;

    .line 298
    .line 299
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 300
    .line 301
    .line 302
    move-result v4

    .line 303
    goto :goto_f

    .line 304
    :cond_e
    move v4, v3

    .line 305
    :goto_f
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 306
    .line 307
    .line 308
    move-result v10

    .line 309
    move v11, v3

    .line 310
    :goto_10
    if-ge v11, v10, :cond_10

    .line 311
    .line 312
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v12

    .line 316
    move-object v13, v12

    .line 317
    check-cast v13, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 318
    .line 319
    invoke-static {v13}, Landroidx/compose/material3/internal/TextFieldImplKt;->getLayoutId(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v13

    .line 323
    const-string v14, "Hint"

    .line 324
    .line 325
    invoke-static {v13, v14}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v13

    .line 329
    if-eqz v13, :cond_f

    .line 330
    .line 331
    move-object v5, v12

    .line 332
    goto :goto_11

    .line 333
    :cond_f
    add-int/lit8 v11, v11, 0x1

    .line 334
    .line 335
    goto :goto_10

    .line 336
    :cond_10
    :goto_11
    check-cast v5, Landroidx/compose/ui/layout/IntrinsicMeasurable;

    .line 337
    .line 338
    if-eqz v5, :cond_11

    .line 339
    .line 340
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-interface {v1, v5, v0}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    check-cast v0, Ljava/lang/Number;

    .line 349
    .line 350
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 351
    .line 352
    .line 353
    move-result v3

    .line 354
    :cond_11
    move v10, v3

    .line 355
    invoke-static {}, Landroidx/compose/material3/internal/TextFieldImplKt;->getZeroConstraints()J

    .line 356
    .line 357
    .line 358
    move-result-wide v11

    .line 359
    move v5, v2

    .line 360
    invoke-static/range {v4 .. v12}, Landroidx/compose/material3/TextFieldKt;->access$calculateWidth-yeHjK3Y(IIIIIIIJ)I

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    return v0

    .line 365
    :cond_12
    add-int/lit8 v4, v4, 0x1

    .line 366
    .line 367
    goto/16 :goto_0

    .line 368
    .line 369
    :cond_13
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 370
    .line 371
    const-string v1, "Collection contains no element matching the predicate."

    .line 372
    .line 373
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    throw v0
.end method


# virtual methods
.method public maxIntrinsicHeight(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/IntrinsicMeasureScope;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/IntrinsicMeasurable;",
            ">;I)I"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/compose/material3/TextFieldMeasurePolicy$maxIntrinsicHeight$1;->INSTANCE:Landroidx/compose/material3/TextFieldMeasurePolicy$maxIntrinsicHeight$1;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/compose/material3/TextFieldMeasurePolicy;->intrinsicHeight(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILs9/e;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public maxIntrinsicWidth(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/IntrinsicMeasureScope;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/IntrinsicMeasurable;",
            ">;I)I"
        }
    .end annotation

    .line 1
    sget-object p1, Landroidx/compose/material3/TextFieldMeasurePolicy$maxIntrinsicWidth$1;->INSTANCE:Landroidx/compose/material3/TextFieldMeasurePolicy$maxIntrinsicWidth$1;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p1}, Landroidx/compose/material3/TextFieldMeasurePolicy;->intrinsicWidth(Ljava/util/List;ILs9/e;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public measure-3p2s80s(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;
    .locals 39
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/MeasureScope;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/Measurable;",
            ">;J)",
            "Landroidx/compose/ui/layout/MeasureResult;"
        }
    .end annotation

    .line 1
    move-object/from16 v12, p0

    .line 2
    .line 3
    move-object/from16 v14, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    iget-object v1, v12, Landroidx/compose/material3/TextFieldMeasurePolicy;->paddingValues:Landroidx/compose/foundation/layout/PaddingValues;

    .line 8
    .line 9
    invoke-interface {v1}, Landroidx/compose/foundation/layout/PaddingValues;->calculateTopPadding-D9Ej5fM()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {v14, v1}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 14
    .line 15
    .line 16
    move-result v13

    .line 17
    iget-object v1, v12, Landroidx/compose/material3/TextFieldMeasurePolicy;->paddingValues:Landroidx/compose/foundation/layout/PaddingValues;

    .line 18
    .line 19
    invoke-interface {v1}, Landroidx/compose/foundation/layout/PaddingValues;->calculateBottomPadding-D9Ej5fM()F

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-interface {v14, v1}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/16 v8, 0xa

    .line 28
    .line 29
    const/4 v9, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    move-wide/from16 v2, p3

    .line 35
    .line 36
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/unit/Constraints;->copy-Zbe2FdA$default(JIIIIILjava/lang/Object;)J

    .line 37
    .line 38
    .line 39
    move-result-wide v4

    .line 40
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x0

    .line 45
    move v6, v3

    .line 46
    :goto_0
    if-ge v6, v2, :cond_1

    .line 47
    .line 48
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    move-object v9, v8

    .line 53
    check-cast v9, Landroidx/compose/ui/layout/Measurable;

    .line 54
    .line 55
    invoke-static {v9}, Landroidx/compose/ui/layout/LayoutIdKt;->getLayoutId(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    const-string v10, "Leading"

    .line 60
    .line 61
    invoke-static {v9, v10}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    if-eqz v9, :cond_0

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    const/4 v8, 0x0

    .line 72
    :goto_1
    check-cast v8, Landroidx/compose/ui/layout/Measurable;

    .line 73
    .line 74
    if-eqz v8, :cond_2

    .line 75
    .line 76
    invoke-interface {v8, v4, v5}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    move-object v6, v2

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    const/4 v6, 0x0

    .line 83
    :goto_2
    invoke-static {v6}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-static {v6}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    invoke-static {v3, v8}, Ljava/lang/Math;->max(II)I

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    move v10, v3

    .line 100
    :goto_3
    if-ge v10, v9, :cond_4

    .line 101
    .line 102
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v11

    .line 106
    move-object v15, v11

    .line 107
    check-cast v15, Landroidx/compose/ui/layout/Measurable;

    .line 108
    .line 109
    invoke-static {v15}, Landroidx/compose/ui/layout/LayoutIdKt;->getLayoutId(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v15

    .line 113
    const-string v3, "Trailing"

    .line 114
    .line 115
    invoke-static {v15, v3}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-eqz v3, :cond_3

    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 123
    .line 124
    const/4 v3, 0x0

    .line 125
    goto :goto_3

    .line 126
    :cond_4
    const/4 v11, 0x0

    .line 127
    :goto_4
    check-cast v11, Landroidx/compose/ui/layout/Measurable;

    .line 128
    .line 129
    if-eqz v11, :cond_5

    .line 130
    .line 131
    neg-int v3, v2

    .line 132
    const/16 v19, 0x2

    .line 133
    .line 134
    const/16 v20, 0x0

    .line 135
    .line 136
    const/16 v18, 0x0

    .line 137
    .line 138
    move/from16 v17, v3

    .line 139
    .line 140
    move-wide v15, v4

    .line 141
    invoke-static/range {v15 .. v20}, Landroidx/compose/ui/unit/ConstraintsKt;->offset-NN6Ew-U$default(JIIILjava/lang/Object;)J

    .line 142
    .line 143
    .line 144
    move-result-wide v3

    .line 145
    invoke-interface {v11, v3, v4}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    goto :goto_5

    .line 150
    :cond_5
    move-wide v15, v4

    .line 151
    const/4 v3, 0x0

    .line 152
    :goto_5
    invoke-static {v3}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    add-int/2addr v4, v2

    .line 157
    invoke-static {v3}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    invoke-static {v8, v2}, Ljava/lang/Math;->max(II)I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    const/4 v8, 0x0

    .line 170
    :goto_6
    if-ge v8, v5, :cond_7

    .line 171
    .line 172
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    move-object v10, v9

    .line 177
    check-cast v10, Landroidx/compose/ui/layout/Measurable;

    .line 178
    .line 179
    invoke-static {v10}, Landroidx/compose/ui/layout/LayoutIdKt;->getLayoutId(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v10

    .line 183
    const-string v11, "Prefix"

    .line 184
    .line 185
    invoke-static {v10, v11}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v10

    .line 189
    if-eqz v10, :cond_6

    .line 190
    .line 191
    goto :goto_7

    .line 192
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_7
    const/4 v9, 0x0

    .line 196
    :goto_7
    check-cast v9, Landroidx/compose/ui/layout/Measurable;

    .line 197
    .line 198
    if-eqz v9, :cond_8

    .line 199
    .line 200
    neg-int v5, v4

    .line 201
    const/16 v19, 0x2

    .line 202
    .line 203
    const/16 v20, 0x0

    .line 204
    .line 205
    const/16 v18, 0x0

    .line 206
    .line 207
    move/from16 v17, v5

    .line 208
    .line 209
    invoke-static/range {v15 .. v20}, Landroidx/compose/ui/unit/ConstraintsKt;->offset-NN6Ew-U$default(JIIILjava/lang/Object;)J

    .line 210
    .line 211
    .line 212
    move-result-wide v10

    .line 213
    invoke-interface {v9, v10, v11}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    move-object v8, v5

    .line 218
    goto :goto_8

    .line 219
    :cond_8
    const/4 v8, 0x0

    .line 220
    :goto_8
    invoke-static {v8}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    add-int/2addr v5, v4

    .line 225
    invoke-static {v8}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    const/4 v9, 0x0

    .line 238
    :goto_9
    if-ge v9, v4, :cond_a

    .line 239
    .line 240
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v10

    .line 244
    move-object v11, v10

    .line 245
    check-cast v11, Landroidx/compose/ui/layout/Measurable;

    .line 246
    .line 247
    invoke-static {v11}, Landroidx/compose/ui/layout/LayoutIdKt;->getLayoutId(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v11

    .line 251
    const-string v7, "Suffix"

    .line 252
    .line 253
    invoke-static {v11, v7}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v7

    .line 257
    if-eqz v7, :cond_9

    .line 258
    .line 259
    goto :goto_a

    .line 260
    :cond_9
    add-int/lit8 v9, v9, 0x1

    .line 261
    .line 262
    goto :goto_9

    .line 263
    :cond_a
    const/4 v10, 0x0

    .line 264
    :goto_a
    check-cast v10, Landroidx/compose/ui/layout/Measurable;

    .line 265
    .line 266
    if-eqz v10, :cond_b

    .line 267
    .line 268
    neg-int v4, v5

    .line 269
    const/16 v19, 0x2

    .line 270
    .line 271
    const/16 v20, 0x0

    .line 272
    .line 273
    const/16 v18, 0x0

    .line 274
    .line 275
    move-object v7, v3

    .line 276
    move/from16 v17, v4

    .line 277
    .line 278
    invoke-static/range {v15 .. v20}, Landroidx/compose/ui/unit/ConstraintsKt;->offset-NN6Ew-U$default(JIIILjava/lang/Object;)J

    .line 279
    .line 280
    .line 281
    move-result-wide v3

    .line 282
    move v11, v5

    .line 283
    move-object v9, v6

    .line 284
    move-wide v5, v15

    .line 285
    invoke-interface {v10, v3, v4}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    goto :goto_b

    .line 290
    :cond_b
    move-object v7, v3

    .line 291
    move v11, v5

    .line 292
    move-object v9, v6

    .line 293
    move-wide v5, v15

    .line 294
    const/4 v3, 0x0

    .line 295
    :goto_b
    invoke-static {v3}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 296
    .line 297
    .line 298
    move-result v4

    .line 299
    add-int/2addr v4, v11

    .line 300
    invoke-static {v3}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 301
    .line 302
    .line 303
    move-result v10

    .line 304
    invoke-static {v2, v10}, Ljava/lang/Math;->max(II)I

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    neg-int v10, v1

    .line 309
    neg-int v4, v4

    .line 310
    invoke-static {v5, v6, v4, v10}, Landroidx/compose/ui/unit/ConstraintsKt;->offset-NN6Ew-U(JII)J

    .line 311
    .line 312
    .line 313
    move-result-wide v10

    .line 314
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 315
    .line 316
    .line 317
    move-result v15

    .line 318
    move/from16 v23, v1

    .line 319
    .line 320
    const/4 v1, 0x0

    .line 321
    :goto_c
    if-ge v1, v15, :cond_d

    .line 322
    .line 323
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v16

    .line 327
    move-object/from16 v17, v16

    .line 328
    .line 329
    check-cast v17, Landroidx/compose/ui/layout/Measurable;

    .line 330
    .line 331
    move/from16 v18, v1

    .line 332
    .line 333
    invoke-static/range {v17 .. v17}, Landroidx/compose/ui/layout/LayoutIdKt;->getLayoutId(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    move-object/from16 v28, v3

    .line 338
    .line 339
    const-string v3, "Label"

    .line 340
    .line 341
    invoke-static {v1, v3}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    if-eqz v1, :cond_c

    .line 346
    .line 347
    goto :goto_d

    .line 348
    :cond_c
    add-int/lit8 v1, v18, 0x1

    .line 349
    .line 350
    move-object/from16 v3, v28

    .line 351
    .line 352
    goto :goto_c

    .line 353
    :cond_d
    move-object/from16 v28, v3

    .line 354
    .line 355
    const/16 v16, 0x0

    .line 356
    .line 357
    :goto_d
    move-object/from16 v1, v16

    .line 358
    .line 359
    check-cast v1, Landroidx/compose/ui/layout/Measurable;

    .line 360
    .line 361
    if-eqz v1, :cond_e

    .line 362
    .line 363
    invoke-interface {v1, v10, v11}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    goto :goto_e

    .line 368
    :cond_e
    const/4 v1, 0x0

    .line 369
    :goto_e
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    const/4 v10, 0x0

    .line 374
    :goto_f
    if-ge v10, v3, :cond_10

    .line 375
    .line 376
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v11

    .line 380
    move-object v15, v11

    .line 381
    check-cast v15, Landroidx/compose/ui/layout/Measurable;

    .line 382
    .line 383
    invoke-static {v15}, Landroidx/compose/ui/layout/LayoutIdKt;->getLayoutId(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v15

    .line 387
    move-object/from16 v29, v1

    .line 388
    .line 389
    const-string v1, "Supporting"

    .line 390
    .line 391
    invoke-static {v15, v1}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v1

    .line 395
    if-eqz v1, :cond_f

    .line 396
    .line 397
    goto :goto_10

    .line 398
    :cond_f
    add-int/lit8 v10, v10, 0x1

    .line 399
    .line 400
    move-object/from16 v1, v29

    .line 401
    .line 402
    goto :goto_f

    .line 403
    :cond_10
    move-object/from16 v29, v1

    .line 404
    .line 405
    const/4 v11, 0x0

    .line 406
    :goto_10
    check-cast v11, Landroidx/compose/ui/layout/Measurable;

    .line 407
    .line 408
    if-eqz v11, :cond_11

    .line 409
    .line 410
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/Constraints;->getMinWidth-impl(J)I

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    invoke-interface {v11, v1}, Landroidx/compose/ui/layout/IntrinsicMeasurable;->minIntrinsicHeight(I)I

    .line 415
    .line 416
    .line 417
    move-result v1

    .line 418
    goto :goto_11

    .line 419
    :cond_11
    const/4 v1, 0x0

    .line 420
    :goto_11
    invoke-static/range {v29 .. v29}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    add-int/2addr v3, v13

    .line 425
    const/16 v21, 0xb

    .line 426
    .line 427
    const/16 v22, 0x0

    .line 428
    .line 429
    const/16 v17, 0x0

    .line 430
    .line 431
    const/16 v18, 0x0

    .line 432
    .line 433
    const/16 v19, 0x0

    .line 434
    .line 435
    const/16 v20, 0x0

    .line 436
    .line 437
    move-wide/from16 v15, p3

    .line 438
    .line 439
    move-wide/from16 v25, v5

    .line 440
    .line 441
    invoke-static/range {v15 .. v22}, Landroidx/compose/ui/unit/Constraints;->copy-Zbe2FdA$default(JIIIIILjava/lang/Object;)J

    .line 442
    .line 443
    .line 444
    move-result-wide v5

    .line 445
    neg-int v10, v3

    .line 446
    sub-int v10, v10, v23

    .line 447
    .line 448
    sub-int/2addr v10, v1

    .line 449
    invoke-static {v5, v6, v4, v10}, Landroidx/compose/ui/unit/ConstraintsKt;->offset-NN6Ew-U(JII)J

    .line 450
    .line 451
    .line 452
    move-result-wide v4

    .line 453
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 454
    .line 455
    .line 456
    move-result v1

    .line 457
    const/4 v6, 0x0

    .line 458
    :goto_12
    const-string v10, "Collection contains no element matching the predicate."

    .line 459
    .line 460
    if-ge v6, v1, :cond_1b

    .line 461
    .line 462
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v15

    .line 466
    check-cast v15, Landroidx/compose/ui/layout/Measurable;

    .line 467
    .line 468
    move/from16 v16, v1

    .line 469
    .line 470
    invoke-static {v15}, Landroidx/compose/ui/layout/LayoutIdKt;->getLayoutId(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v1

    .line 474
    move/from16 v27, v3

    .line 475
    .line 476
    const-string v3, "TextField"

    .line 477
    .line 478
    invoke-static {v1, v3}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    if-eqz v1, :cond_1a

    .line 483
    .line 484
    invoke-interface {v15, v4, v5}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    const/16 v21, 0xe

    .line 489
    .line 490
    const/16 v22, 0x0

    .line 491
    .line 492
    const/16 v17, 0x0

    .line 493
    .line 494
    const/16 v18, 0x0

    .line 495
    .line 496
    const/16 v19, 0x0

    .line 497
    .line 498
    const/16 v20, 0x0

    .line 499
    .line 500
    move-wide v15, v4

    .line 501
    invoke-static/range {v15 .. v22}, Landroidx/compose/ui/unit/Constraints;->copy-Zbe2FdA$default(JIIIIILjava/lang/Object;)J

    .line 502
    .line 503
    .line 504
    move-result-wide v3

    .line 505
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 506
    .line 507
    .line 508
    move-result v5

    .line 509
    const/4 v6, 0x0

    .line 510
    :goto_13
    if-ge v6, v5, :cond_13

    .line 511
    .line 512
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v15

    .line 516
    move-object/from16 v16, v15

    .line 517
    .line 518
    check-cast v16, Landroidx/compose/ui/layout/Measurable;

    .line 519
    .line 520
    move-object/from16 v30, v1

    .line 521
    .line 522
    invoke-static/range {v16 .. v16}, Landroidx/compose/ui/layout/LayoutIdKt;->getLayoutId(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v1

    .line 526
    move/from16 v16, v5

    .line 527
    .line 528
    const-string v5, "Hint"

    .line 529
    .line 530
    invoke-static {v1, v5}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 531
    .line 532
    .line 533
    move-result v1

    .line 534
    if-eqz v1, :cond_12

    .line 535
    .line 536
    goto :goto_14

    .line 537
    :cond_12
    add-int/lit8 v6, v6, 0x1

    .line 538
    .line 539
    move/from16 v5, v16

    .line 540
    .line 541
    move-object/from16 v1, v30

    .line 542
    .line 543
    goto :goto_13

    .line 544
    :cond_13
    move-object/from16 v30, v1

    .line 545
    .line 546
    const/4 v15, 0x0

    .line 547
    :goto_14
    check-cast v15, Landroidx/compose/ui/layout/Measurable;

    .line 548
    .line 549
    if-eqz v15, :cond_14

    .line 550
    .line 551
    invoke-interface {v15, v3, v4}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 552
    .line 553
    .line 554
    move-result-object v1

    .line 555
    move-object v5, v1

    .line 556
    goto :goto_15

    .line 557
    :cond_14
    const/4 v5, 0x0

    .line 558
    :goto_15
    invoke-static/range {v30 .. v30}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 559
    .line 560
    .line 561
    move-result v1

    .line 562
    invoke-static {v5}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 563
    .line 564
    .line 565
    move-result v3

    .line 566
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 567
    .line 568
    .line 569
    move-result v1

    .line 570
    add-int v1, v1, v27

    .line 571
    .line 572
    add-int v1, v1, v23

    .line 573
    .line 574
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 575
    .line 576
    .line 577
    move-result v1

    .line 578
    invoke-static {v9}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 579
    .line 580
    .line 581
    move-result v15

    .line 582
    invoke-static {v7}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 583
    .line 584
    .line 585
    move-result v16

    .line 586
    invoke-static {v8}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 587
    .line 588
    .line 589
    move-result v17

    .line 590
    invoke-static/range {v28 .. v28}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 591
    .line 592
    .line 593
    move-result v18

    .line 594
    invoke-virtual/range {v30 .. v30}, Landroidx/compose/ui/layout/Placeable;->getWidth()I

    .line 595
    .line 596
    .line 597
    move-result v19

    .line 598
    invoke-static/range {v29 .. v29}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 599
    .line 600
    .line 601
    move-result v20

    .line 602
    invoke-static {v5}, Landroidx/compose/material3/internal/TextFieldImplKt;->widthOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 603
    .line 604
    .line 605
    move-result v21

    .line 606
    move-wide/from16 v22, p3

    .line 607
    .line 608
    invoke-static/range {v15 .. v23}, Landroidx/compose/material3/TextFieldKt;->access$calculateWidth-yeHjK3Y(IIIIIIIJ)I

    .line 609
    .line 610
    .line 611
    move-result v2

    .line 612
    neg-int v1, v1

    .line 613
    const/16 v19, 0x1

    .line 614
    .line 615
    const/16 v20, 0x0

    .line 616
    .line 617
    const/16 v17, 0x0

    .line 618
    .line 619
    move/from16 v18, v1

    .line 620
    .line 621
    move-wide/from16 v15, v25

    .line 622
    .line 623
    invoke-static/range {v15 .. v20}, Landroidx/compose/ui/unit/ConstraintsKt;->offset-NN6Ew-U$default(JIIILjava/lang/Object;)J

    .line 624
    .line 625
    .line 626
    move-result-wide v31

    .line 627
    const/16 v37, 0x9

    .line 628
    .line 629
    const/16 v38, 0x0

    .line 630
    .line 631
    const/16 v33, 0x0

    .line 632
    .line 633
    const/16 v35, 0x0

    .line 634
    .line 635
    const/16 v36, 0x0

    .line 636
    .line 637
    move/from16 v34, v2

    .line 638
    .line 639
    invoke-static/range {v31 .. v38}, Landroidx/compose/ui/unit/Constraints;->copy-Zbe2FdA$default(JIIIIILjava/lang/Object;)J

    .line 640
    .line 641
    .line 642
    move-result-wide v1

    .line 643
    move/from16 v3, v34

    .line 644
    .line 645
    if-eqz v11, :cond_15

    .line 646
    .line 647
    invoke-interface {v11, v1, v2}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    move-object v11, v1

    .line 652
    goto :goto_16

    .line 653
    :cond_15
    const/4 v11, 0x0

    .line 654
    :goto_16
    invoke-static {v11}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 655
    .line 656
    .line 657
    move-result v1

    .line 658
    invoke-virtual/range {v30 .. v30}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 659
    .line 660
    .line 661
    move-result v15

    .line 662
    invoke-static/range {v29 .. v29}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 663
    .line 664
    .line 665
    move-result v16

    .line 666
    invoke-static {v9}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 667
    .line 668
    .line 669
    move-result v17

    .line 670
    invoke-static {v7}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 671
    .line 672
    .line 673
    move-result v18

    .line 674
    invoke-static {v8}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 675
    .line 676
    .line 677
    move-result v19

    .line 678
    invoke-static/range {v28 .. v28}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 679
    .line 680
    .line 681
    move-result v20

    .line 682
    invoke-static {v5}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 683
    .line 684
    .line 685
    move-result v21

    .line 686
    invoke-static {v11}, Landroidx/compose/material3/internal/TextFieldImplKt;->heightOrZero(Landroidx/compose/ui/layout/Placeable;)I

    .line 687
    .line 688
    .line 689
    move-result v22

    .line 690
    iget v2, v12, Landroidx/compose/material3/TextFieldMeasurePolicy;->animationProgress:F

    .line 691
    .line 692
    invoke-interface {v14}, Landroidx/compose/ui/unit/Density;->getDensity()F

    .line 693
    .line 694
    .line 695
    move-result v26

    .line 696
    iget-object v4, v12, Landroidx/compose/material3/TextFieldMeasurePolicy;->paddingValues:Landroidx/compose/foundation/layout/PaddingValues;

    .line 697
    .line 698
    move-wide/from16 v24, p3

    .line 699
    .line 700
    move/from16 v23, v2

    .line 701
    .line 702
    move-object/from16 v27, v4

    .line 703
    .line 704
    invoke-static/range {v15 .. v27}, Landroidx/compose/material3/TextFieldKt;->access$calculateHeight-mKXJcVc(IIIIIIIIFJFLandroidx/compose/foundation/layout/PaddingValues;)I

    .line 705
    .line 706
    .line 707
    move-result v2

    .line 708
    sub-int v1, v2, v1

    .line 709
    .line 710
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 711
    .line 712
    .line 713
    move-result v4

    .line 714
    const/4 v6, 0x0

    .line 715
    :goto_17
    if-ge v6, v4, :cond_19

    .line 716
    .line 717
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v15

    .line 721
    check-cast v15, Landroidx/compose/ui/layout/Measurable;

    .line 722
    .line 723
    invoke-static {v15}, Landroidx/compose/ui/layout/LayoutIdKt;->getLayoutId(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    move/from16 p3, v2

    .line 728
    .line 729
    const-string v2, "Container"

    .line 730
    .line 731
    invoke-static {v0, v2}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 732
    .line 733
    .line 734
    move-result v0

    .line 735
    if-eqz v0, :cond_18

    .line 736
    .line 737
    const v0, 0x7fffffff

    .line 738
    .line 739
    .line 740
    if-eq v3, v0, :cond_16

    .line 741
    .line 742
    move v2, v3

    .line 743
    goto :goto_18

    .line 744
    :cond_16
    const/4 v2, 0x0

    .line 745
    :goto_18
    if-eq v1, v0, :cond_17

    .line 746
    .line 747
    move v0, v1

    .line 748
    goto :goto_19

    .line 749
    :cond_17
    const/4 v0, 0x0

    .line 750
    :goto_19
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/unit/ConstraintsKt;->Constraints(IIII)J

    .line 751
    .line 752
    .line 753
    move-result-wide v0

    .line 754
    invoke-interface {v15, v0, v1}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 755
    .line 756
    .line 757
    move-result-object v10

    .line 758
    new-instance v0, Landroidx/compose/material3/TextFieldMeasurePolicy$measure$1;

    .line 759
    .line 760
    move v2, v3

    .line 761
    move-object v6, v9

    .line 762
    move-object/from16 v9, v28

    .line 763
    .line 764
    move-object/from16 v1, v29

    .line 765
    .line 766
    move-object/from16 v4, v30

    .line 767
    .line 768
    move/from16 v3, p3

    .line 769
    .line 770
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material3/TextFieldMeasurePolicy$measure$1;-><init>(Landroidx/compose/ui/layout/Placeable;IILandroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/material3/TextFieldMeasurePolicy;ILandroidx/compose/ui/layout/MeasureScope;)V

    .line 771
    .line 772
    .line 773
    move v1, v2

    .line 774
    move v2, v3

    .line 775
    const/4 v5, 0x4

    .line 776
    const/4 v6, 0x0

    .line 777
    const/4 v3, 0x0

    .line 778
    move-object v4, v0

    .line 779
    move-object/from16 v0, p1

    .line 780
    .line 781
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/MeasureScope;->layout$default(Landroidx/compose/ui/layout/MeasureScope;IILjava/util/Map;Ls9/c;ILjava/lang/Object;)Landroidx/compose/ui/layout/MeasureResult;

    .line 782
    .line 783
    .line 784
    move-result-object v0

    .line 785
    return-object v0

    .line 786
    :cond_18
    move v2, v3

    .line 787
    move/from16 v3, p3

    .line 788
    .line 789
    add-int/lit8 v6, v6, 0x1

    .line 790
    .line 791
    move v0, v3

    .line 792
    move v3, v2

    .line 793
    move v2, v0

    .line 794
    move-object/from16 v12, p0

    .line 795
    .line 796
    move-object/from16 v14, p1

    .line 797
    .line 798
    move-object/from16 v0, p2

    .line 799
    .line 800
    goto :goto_17

    .line 801
    :cond_19
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 802
    .line 803
    invoke-direct {v0, v10}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 804
    .line 805
    .line 806
    throw v0

    .line 807
    :cond_1a
    move-wide v0, v4

    .line 808
    add-int/lit8 v6, v6, 0x1

    .line 809
    .line 810
    move-object/from16 v12, p0

    .line 811
    .line 812
    move-object/from16 v14, p1

    .line 813
    .line 814
    move/from16 v1, v16

    .line 815
    .line 816
    move/from16 v3, v27

    .line 817
    .line 818
    move-object/from16 v0, p2

    .line 819
    .line 820
    goto/16 :goto_12

    .line 821
    .line 822
    :cond_1b
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 823
    .line 824
    invoke-direct {v0, v10}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 825
    .line 826
    .line 827
    throw v0
.end method

.method public minIntrinsicHeight(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/IntrinsicMeasureScope;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/IntrinsicMeasurable;",
            ">;I)I"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/compose/material3/TextFieldMeasurePolicy$minIntrinsicHeight$1;->INSTANCE:Landroidx/compose/material3/TextFieldMeasurePolicy$minIntrinsicHeight$1;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/compose/material3/TextFieldMeasurePolicy;->intrinsicHeight(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILs9/e;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public minIntrinsicWidth(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/IntrinsicMeasureScope;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/IntrinsicMeasurable;",
            ">;I)I"
        }
    .end annotation

    .line 1
    sget-object p1, Landroidx/compose/material3/TextFieldMeasurePolicy$minIntrinsicWidth$1;->INSTANCE:Landroidx/compose/material3/TextFieldMeasurePolicy$minIntrinsicWidth$1;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p1}, Landroidx/compose/material3/TextFieldMeasurePolicy;->intrinsicWidth(Ljava/util/List;ILs9/e;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
