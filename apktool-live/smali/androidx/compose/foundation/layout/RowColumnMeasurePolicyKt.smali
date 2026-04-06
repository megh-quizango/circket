.class public final Landroidx/compose/foundation/layout/RowColumnMeasurePolicyKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final measure(Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;IIIIILandroidx/compose/ui/layout/MeasureScope;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;II[II)Landroidx/compose/ui/layout/MeasureResult;
    .locals 56
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;",
            "IIIII",
            "Landroidx/compose/ui/layout/MeasureScope;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/Measurable;",
            ">;[",
            "Landroidx/compose/ui/layout/Placeable;",
            "II[II)",
            "Landroidx/compose/ui/layout/MeasureResult;"
        }
    .end annotation

    .line 1
    move/from16 v8, p1

    .line 2
    .line 3
    move/from16 v9, p3

    .line 4
    .line 5
    move/from16 v10, p4

    .line 6
    .line 7
    move/from16 v11, p5

    .line 8
    .line 9
    move-object/from16 v12, p7

    .line 10
    .line 11
    move/from16 v13, p10

    .line 12
    .line 13
    int-to-long v14, v11

    .line 14
    sub-int v0, v13, p9

    .line 15
    .line 16
    new-array v1, v0, [I

    .line 17
    .line 18
    const/16 v16, 0x0

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    move/from16 v3, p9

    .line 22
    .line 23
    move-object/from16 v17, v1

    .line 24
    .line 25
    move v4, v2

    .line 26
    move v5, v4

    .line 27
    move v6, v5

    .line 28
    move v7, v6

    .line 29
    move/from16 v18, v7

    .line 30
    .line 31
    move/from16 v1, v16

    .line 32
    .line 33
    :goto_0
    const/16 v19, 0x0

    .line 34
    .line 35
    move/from16 v20, v5

    .line 36
    .line 37
    const v5, 0x7fffffff

    .line 38
    .line 39
    .line 40
    if-ge v3, v13, :cond_b

    .line 41
    .line 42
    invoke-interface {v12, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v21

    .line 46
    move/from16 v22, v1

    .line 47
    .line 48
    move-object/from16 v1, v21

    .line 49
    .line 50
    check-cast v1, Landroidx/compose/ui/layout/Measurable;

    .line 51
    .line 52
    invoke-static {v1}, Landroidx/compose/foundation/layout/RowColumnImplKt;->getRowColumnParentData(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Landroidx/compose/foundation/layout/RowColumnParentData;

    .line 53
    .line 54
    .line 55
    move-result-object v21

    .line 56
    invoke-static/range {v21 .. v21}, Landroidx/compose/foundation/layout/RowColumnImplKt;->getWeight(Landroidx/compose/foundation/layout/RowColumnParentData;)F

    .line 57
    .line 58
    .line 59
    move-result v23

    .line 60
    if-nez v6, :cond_1

    .line 61
    .line 62
    invoke-static/range {v21 .. v21}, Landroidx/compose/foundation/layout/RowColumnImplKt;->isRelative(Landroidx/compose/foundation/layout/RowColumnParentData;)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eqz v6, :cond_0

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_0
    move/from16 v24, v2

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_1
    :goto_1
    const/4 v6, 0x1

    .line 73
    move/from16 v24, v6

    .line 74
    .line 75
    :goto_2
    cmpl-float v6, v23, v16

    .line 76
    .line 77
    if-lez v6, :cond_2

    .line 78
    .line 79
    add-float v1, v22, v23

    .line 80
    .line 81
    add-int/lit8 v4, v4, 0x1

    .line 82
    .line 83
    move/from16 v28, v0

    .line 84
    .line 85
    move/from16 v26, v3

    .line 86
    .line 87
    move/from16 v5, v20

    .line 88
    .line 89
    move-object/from16 v0, p0

    .line 90
    .line 91
    goto/16 :goto_9

    .line 92
    .line 93
    :cond_2
    if-ne v10, v5, :cond_3

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_3
    if-eqz v21, :cond_4

    .line 97
    .line 98
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/foundation/layout/RowColumnParentData;->getFlowLayoutData()Landroidx/compose/foundation/layout/FlowLayoutData;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    if-eqz v6, :cond_4

    .line 103
    .line 104
    invoke-virtual {v6}, Landroidx/compose/foundation/layout/FlowLayoutData;->getFillCrossAxisFraction()F

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    int-to-float v7, v10

    .line 109
    mul-float/2addr v6, v7

    .line 110
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v19

    .line 118
    :cond_4
    :goto_3
    sub-int v21, v9, v20

    .line 119
    .line 120
    aget-object v6, p8, v3

    .line 121
    .line 122
    if-nez v6, :cond_9

    .line 123
    .line 124
    if-eqz v19, :cond_5

    .line 125
    .line 126
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Integer;->intValue()I

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    goto :goto_4

    .line 131
    :cond_5
    move v6, v2

    .line 132
    :goto_4
    if-ne v9, v5, :cond_6

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_6
    if-gez v21, :cond_7

    .line 136
    .line 137
    move v5, v2

    .line 138
    goto :goto_5

    .line 139
    :cond_7
    move/from16 v5, v21

    .line 140
    .line 141
    :goto_5
    if-eqz v19, :cond_8

    .line 142
    .line 143
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Integer;->intValue()I

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    :goto_6
    move/from16 v19, v2

    .line 148
    .line 149
    move v2, v6

    .line 150
    goto :goto_7

    .line 151
    :cond_8
    move v7, v10

    .line 152
    goto :goto_6

    .line 153
    :goto_7
    const/16 v6, 0x10

    .line 154
    .line 155
    move/from16 v23, v4

    .line 156
    .line 157
    move v4, v7

    .line 158
    const/4 v7, 0x0

    .line 159
    move-object/from16 v25, v1

    .line 160
    .line 161
    const/4 v1, 0x0

    .line 162
    move/from16 v26, v3

    .line 163
    .line 164
    move v3, v5

    .line 165
    const/4 v5, 0x0

    .line 166
    move/from16 v28, v0

    .line 167
    .line 168
    move-object/from16 v10, v25

    .line 169
    .line 170
    move-object/from16 v0, p0

    .line 171
    .line 172
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;->createConstraints-xF2OJ5Q$default(Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;IIIIZILjava/lang/Object;)J

    .line 173
    .line 174
    .line 175
    move-result-wide v1

    .line 176
    invoke-interface {v10, v1, v2}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    goto :goto_8

    .line 181
    :cond_9
    move/from16 v28, v0

    .line 182
    .line 183
    move/from16 v26, v3

    .line 184
    .line 185
    move/from16 v23, v4

    .line 186
    .line 187
    move-object/from16 v0, p0

    .line 188
    .line 189
    :goto_8
    invoke-interface {v0, v6}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;->mainAxisSize(Landroidx/compose/ui/layout/Placeable;)I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    invoke-interface {v0, v6}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;->crossAxisSize(Landroidx/compose/ui/layout/Placeable;)I

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    sub-int v3, v26, p9

    .line 198
    .line 199
    aput v1, v17, v3

    .line 200
    .line 201
    sub-int v3, v21, v1

    .line 202
    .line 203
    if-gez v3, :cond_a

    .line 204
    .line 205
    const/4 v3, 0x0

    .line 206
    :cond_a
    invoke-static {v11, v3}, Ljava/lang/Math;->min(II)I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    add-int/2addr v1, v3

    .line 211
    add-int v1, v1, v20

    .line 212
    .line 213
    move/from16 v4, v18

    .line 214
    .line 215
    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    aput-object v6, p8, v26

    .line 220
    .line 221
    move v5, v1

    .line 222
    move/from16 v18, v2

    .line 223
    .line 224
    move v7, v3

    .line 225
    move/from16 v1, v22

    .line 226
    .line 227
    move/from16 v4, v23

    .line 228
    .line 229
    :goto_9
    add-int/lit8 v3, v26, 0x1

    .line 230
    .line 231
    move/from16 v10, p4

    .line 232
    .line 233
    move/from16 v6, v24

    .line 234
    .line 235
    move/from16 v0, v28

    .line 236
    .line 237
    const/4 v2, 0x0

    .line 238
    goto/16 :goto_0

    .line 239
    .line 240
    :cond_b
    move/from16 v28, v0

    .line 241
    .line 242
    move/from16 v22, v1

    .line 243
    .line 244
    move/from16 v23, v4

    .line 245
    .line 246
    move/from16 v4, v18

    .line 247
    .line 248
    move-object/from16 v0, p0

    .line 249
    .line 250
    if-nez v23, :cond_c

    .line 251
    .line 252
    sub-int v5, v20, v7

    .line 253
    .line 254
    move v1, v4

    .line 255
    move/from16 v21, v6

    .line 256
    .line 257
    const/4 v2, 0x0

    .line 258
    const/4 v4, 0x0

    .line 259
    goto/16 :goto_17

    .line 260
    .line 261
    :cond_c
    if-eq v9, v5, :cond_d

    .line 262
    .line 263
    move v7, v9

    .line 264
    goto :goto_a

    .line 265
    :cond_d
    move v7, v8

    .line 266
    :goto_a
    add-int/lit8 v1, v23, -0x1

    .line 267
    .line 268
    int-to-long v1, v1

    .line 269
    mul-long v10, v14, v1

    .line 270
    .line 271
    sub-int v1, v7, v20

    .line 272
    .line 273
    int-to-long v1, v1

    .line 274
    sub-long/2addr v1, v10

    .line 275
    const-wide/16 v24, 0x0

    .line 276
    .line 277
    cmp-long v3, v1, v24

    .line 278
    .line 279
    if-gez v3, :cond_e

    .line 280
    .line 281
    move-wide/from16 v1, v24

    .line 282
    .line 283
    :cond_e
    long-to-float v3, v1

    .line 284
    div-float v3, v3, v22

    .line 285
    .line 286
    move/from16 v5, p9

    .line 287
    .line 288
    move-wide/from16 v24, v1

    .line 289
    .line 290
    move/from16 v21, v6

    .line 291
    .line 292
    :goto_b
    const-string v6, "weightedSize "

    .line 293
    .line 294
    move/from16 v26, v4

    .line 295
    .line 296
    const-string v4, "weightUnitSpace "

    .line 297
    .line 298
    move-object/from16 p5, v6

    .line 299
    .line 300
    const-string v6, "totalWeight "

    .line 301
    .line 302
    move/from16 v29, v3

    .line 303
    .line 304
    const-string v3, "remainingToTarget "

    .line 305
    .line 306
    move-object/from16 v30, v4

    .line 307
    .line 308
    const-string v4, "arrangementSpacingTotal "

    .line 309
    .line 310
    move-object/from16 v31, v6

    .line 311
    .line 312
    const-string v6, "fixedSpace "

    .line 313
    .line 314
    move-wide/from16 v32, v1

    .line 315
    .line 316
    const-string v1, "weightChildrenCount "

    .line 317
    .line 318
    const-string v2, "arrangementSpacingPx "

    .line 319
    .line 320
    move-object/from16 v34, v3

    .line 321
    .line 322
    const-string v3, "targetSpace "

    .line 323
    .line 324
    move-object/from16 v35, v4

    .line 325
    .line 326
    const-string v4, "mainAxisMin "

    .line 327
    .line 328
    if-ge v5, v13, :cond_f

    .line 329
    .line 330
    invoke-interface {v12, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v36

    .line 334
    check-cast v36, Landroidx/compose/ui/layout/Measurable;

    .line 335
    .line 336
    invoke-static/range {v36 .. v36}, Landroidx/compose/foundation/layout/RowColumnImplKt;->getRowColumnParentData(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Landroidx/compose/foundation/layout/RowColumnParentData;

    .line 337
    .line 338
    .line 339
    move-result-object v36

    .line 340
    move/from16 v37, v5

    .line 341
    .line 342
    invoke-static/range {v36 .. v36}, Landroidx/compose/foundation/layout/RowColumnImplKt;->getWeight(Landroidx/compose/foundation/layout/RowColumnParentData;)F

    .line 343
    .line 344
    .line 345
    move-result v5

    .line 346
    mul-float v12, v29, v5

    .line 347
    .line 348
    :try_start_0
    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    .line 349
    .line 350
    .line 351
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 352
    int-to-long v1, v1

    .line 353
    sub-long v24, v24, v1

    .line 354
    .line 355
    add-int/lit8 v5, v37, 0x1

    .line 356
    .line 357
    move-object/from16 v12, p7

    .line 358
    .line 359
    move/from16 v4, v26

    .line 360
    .line 361
    move/from16 v3, v29

    .line 362
    .line 363
    move-wide/from16 v1, v32

    .line 364
    .line 365
    goto :goto_b

    .line 366
    :catch_0
    move-exception v0

    .line 367
    new-instance v13, Ljava/lang/IllegalArgumentException;

    .line 368
    .line 369
    move-object/from16 v16, v0

    .line 370
    .line 371
    const-string v0, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax "

    .line 372
    .line 373
    invoke-static {v9, v8, v0, v4, v3}, La5/a;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 378
    .line 379
    .line 380
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v0, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    move/from16 v3, v20

    .line 387
    .line 388
    move/from16 v2, v23

    .line 389
    .line 390
    invoke-static {v0, v1, v2, v6, v3}, Landroidx/compose/foundation/b;->B(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;I)V

    .line 391
    .line 392
    .line 393
    move-object/from16 v1, v34

    .line 394
    .line 395
    move-object/from16 v2, v35

    .line 396
    .line 397
    invoke-static {v0, v2, v10, v11, v1}, Landroidx/compose/foundation/b;->C(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 398
    .line 399
    .line 400
    move-wide/from16 v1, v32

    .line 401
    .line 402
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    move-object/from16 v1, v31

    .line 406
    .line 407
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    move/from16 v1, v22

    .line 411
    .line 412
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    move-object/from16 v1, v30

    .line 416
    .line 417
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    move/from16 v1, v29

    .line 421
    .line 422
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    const-string v1, "itemWeight "

    .line 426
    .line 427
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    move-object/from16 v5, p5

    .line 434
    .line 435
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    invoke-direct {v13, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    move-object/from16 v0, v16

    .line 449
    .line 450
    invoke-virtual {v13, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    throw v0

    .line 455
    :cond_f
    move/from16 v38, v20

    .line 456
    .line 457
    move/from16 v39, v22

    .line 458
    .line 459
    move/from16 v12, v23

    .line 460
    .line 461
    move-object/from16 v40, v31

    .line 462
    .line 463
    move/from16 v5, p9

    .line 464
    .line 465
    move/from16 v42, v26

    .line 466
    .line 467
    const/16 v41, 0x0

    .line 468
    .line 469
    :goto_c
    if-ge v5, v13, :cond_18

    .line 470
    .line 471
    aget-object v20, p8, v5

    .line 472
    .line 473
    if-nez v20, :cond_17

    .line 474
    .line 475
    move-object/from16 v13, p7

    .line 476
    .line 477
    invoke-interface {v13, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v20

    .line 481
    move/from16 v22, v5

    .line 482
    .line 483
    move-object/from16 v5, v20

    .line 484
    .line 485
    check-cast v5, Landroidx/compose/ui/layout/Measurable;

    .line 486
    .line 487
    invoke-static {v5}, Landroidx/compose/foundation/layout/RowColumnImplKt;->getRowColumnParentData(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Landroidx/compose/foundation/layout/RowColumnParentData;

    .line 488
    .line 489
    .line 490
    move-result-object v20

    .line 491
    move-object/from16 v23, v5

    .line 492
    .line 493
    invoke-static/range {v20 .. v20}, Landroidx/compose/foundation/layout/RowColumnImplKt;->getWeight(Landroidx/compose/foundation/layout/RowColumnParentData;)F

    .line 494
    .line 495
    .line 496
    move-result v5

    .line 497
    move/from16 v26, v5

    .line 498
    .line 499
    const v0, 0x7fffffff

    .line 500
    .line 501
    .line 502
    move/from16 v5, p4

    .line 503
    .line 504
    if-ne v5, v0, :cond_11

    .line 505
    .line 506
    :cond_10
    move-object/from16 v5, v19

    .line 507
    .line 508
    goto :goto_d

    .line 509
    :cond_11
    if-eqz v20, :cond_10

    .line 510
    .line 511
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/foundation/layout/RowColumnParentData;->getFlowLayoutData()Landroidx/compose/foundation/layout/FlowLayoutData;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    if-eqz v0, :cond_10

    .line 516
    .line 517
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/FlowLayoutData;->getFillCrossAxisFraction()F

    .line 518
    .line 519
    .line 520
    move-result v0

    .line 521
    move/from16 v31, v0

    .line 522
    .line 523
    int-to-float v0, v5

    .line 524
    mul-float v0, v0, v31

    .line 525
    .line 526
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    move-object v5, v0

    .line 535
    :goto_d
    cmpl-float v0, v26, v16

    .line 536
    .line 537
    if-lez v0, :cond_16

    .line 538
    .line 539
    move-object/from16 v31, v5

    .line 540
    .line 541
    invoke-static/range {v24 .. v25}, Ljava/lang/Long;->signum(J)I

    .line 542
    .line 543
    .line 544
    move-result v5

    .line 545
    move-object/from16 v36, v1

    .line 546
    .line 547
    int-to-long v0, v5

    .line 548
    sub-long v24, v24, v0

    .line 549
    .line 550
    mul-float v1, v29, v26

    .line 551
    .line 552
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 553
    .line 554
    .line 555
    move-result v0

    .line 556
    add-int/2addr v0, v5

    .line 557
    move/from16 v27, v1

    .line 558
    .line 559
    move/from16 v37, v5

    .line 560
    .line 561
    const/4 v5, 0x0

    .line 562
    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    .line 563
    .line 564
    .line 565
    move-result v1

    .line 566
    :try_start_1
    invoke-static/range {v20 .. v20}, Landroidx/compose/foundation/layout/RowColumnImplKt;->getFill(Landroidx/compose/foundation/layout/RowColumnParentData;)Z

    .line 567
    .line 568
    .line 569
    move-result v0
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_4

    .line 570
    if-eqz v0, :cond_12

    .line 571
    .line 572
    const v0, 0x7fffffff

    .line 573
    .line 574
    .line 575
    if-eq v1, v0, :cond_13

    .line 576
    .line 577
    move-object/from16 v18, v3

    .line 578
    .line 579
    move v3, v1

    .line 580
    goto :goto_e

    .line 581
    :cond_12
    const v0, 0x7fffffff

    .line 582
    .line 583
    .line 584
    :cond_13
    move-object/from16 v18, v3

    .line 585
    .line 586
    move v3, v1

    .line 587
    move v1, v5

    .line 588
    :goto_e
    if-eqz v31, :cond_14

    .line 589
    .line 590
    :try_start_2
    invoke-virtual/range {v31 .. v31}, Ljava/lang/Integer;->intValue()I

    .line 591
    .line 592
    .line 593
    move-result v20
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_1

    .line 594
    move/from16 v55, v20

    .line 595
    .line 596
    move-object/from16 v20, v2

    .line 597
    .line 598
    move/from16 v2, v55

    .line 599
    .line 600
    goto :goto_11

    .line 601
    :catch_1
    move-exception v0

    .line 602
    move-object/from16 v51, p5

    .line 603
    .line 604
    move-object/from16 p5, v6

    .line 605
    .line 606
    move-object/from16 v6, v18

    .line 607
    .line 608
    move/from16 v47, v26

    .line 609
    .line 610
    move/from16 v50, v27

    .line 611
    .line 612
    move-object/from16 v52, v30

    .line 613
    .line 614
    move-object/from16 v48, v31

    .line 615
    .line 616
    move-wide/from16 v45, v32

    .line 617
    .line 618
    move-object/from16 v53, v34

    .line 619
    .line 620
    move-object/from16 v54, v35

    .line 621
    .line 622
    move/from16 v49, v37

    .line 623
    .line 624
    move-wide/from16 v26, v10

    .line 625
    .line 626
    :goto_f
    move-object v11, v2

    .line 627
    :goto_10
    move-object v10, v4

    .line 628
    goto/16 :goto_15

    .line 629
    .line 630
    :cond_14
    move-object/from16 v20, v2

    .line 631
    .line 632
    move v2, v5

    .line 633
    :goto_11
    if-eqz v31, :cond_15

    .line 634
    .line 635
    :try_start_3
    invoke-virtual/range {v31 .. v31}, Ljava/lang/Integer;->intValue()I

    .line 636
    .line 637
    .line 638
    move-result v43
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_2

    .line 639
    :goto_12
    move/from16 v44, v5

    .line 640
    .line 641
    goto :goto_13

    .line 642
    :catch_2
    move-exception v0

    .line 643
    move-object/from16 v51, p5

    .line 644
    .line 645
    move-object/from16 p5, v6

    .line 646
    .line 647
    move-object/from16 v6, v18

    .line 648
    .line 649
    move/from16 v47, v26

    .line 650
    .line 651
    move/from16 v50, v27

    .line 652
    .line 653
    move-object/from16 v52, v30

    .line 654
    .line 655
    move-object/from16 v48, v31

    .line 656
    .line 657
    move-wide/from16 v45, v32

    .line 658
    .line 659
    move-object/from16 v53, v34

    .line 660
    .line 661
    move-object/from16 v54, v35

    .line 662
    .line 663
    move/from16 v49, v37

    .line 664
    .line 665
    move-wide/from16 v26, v10

    .line 666
    .line 667
    move-object/from16 v11, v20

    .line 668
    .line 669
    goto :goto_10

    .line 670
    :cond_15
    move/from16 v43, p4

    .line 671
    .line 672
    goto :goto_12

    .line 673
    :goto_13
    const/4 v5, 0x1

    .line 674
    move-object/from16 v51, p5

    .line 675
    .line 676
    move-object/from16 p5, v6

    .line 677
    .line 678
    move-object/from16 v6, v18

    .line 679
    .line 680
    move-object/from16 v13, v23

    .line 681
    .line 682
    move/from16 v47, v26

    .line 683
    .line 684
    move/from16 v50, v27

    .line 685
    .line 686
    move-object/from16 v52, v30

    .line 687
    .line 688
    move-object/from16 v48, v31

    .line 689
    .line 690
    move-wide/from16 v45, v32

    .line 691
    .line 692
    move-object/from16 v53, v34

    .line 693
    .line 694
    move-object/from16 v54, v35

    .line 695
    .line 696
    move/from16 v49, v37

    .line 697
    .line 698
    move/from16 v18, v0

    .line 699
    .line 700
    move-wide/from16 v26, v10

    .line 701
    .line 702
    move-object/from16 v11, v20

    .line 703
    .line 704
    move-object/from16 v0, p0

    .line 705
    .line 706
    move-object v10, v4

    .line 707
    move/from16 v4, v43

    .line 708
    .line 709
    :try_start_4
    invoke-interface/range {v0 .. v5}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;->createConstraints-xF2OJ5Q(IIIIZ)J

    .line 710
    .line 711
    .line 712
    move-result-wide v1
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_3

    .line 713
    invoke-interface {v13, v1, v2}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 714
    .line 715
    .line 716
    move-result-object v1

    .line 717
    invoke-interface {v0, v1}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;->mainAxisSize(Landroidx/compose/ui/layout/Placeable;)I

    .line 718
    .line 719
    .line 720
    move-result v2

    .line 721
    invoke-interface {v0, v1}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;->crossAxisSize(Landroidx/compose/ui/layout/Placeable;)I

    .line 722
    .line 723
    .line 724
    move-result v3

    .line 725
    sub-int v5, v22, p9

    .line 726
    .line 727
    aput v2, v17, v5

    .line 728
    .line 729
    move/from16 v4, v41

    .line 730
    .line 731
    add-int v41, v4, v2

    .line 732
    .line 733
    move/from16 v2, v42

    .line 734
    .line 735
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 736
    .line 737
    .line 738
    move-result v2

    .line 739
    aput-object v1, p8, v22

    .line 740
    .line 741
    move-object/from16 v13, p5

    .line 742
    .line 743
    move-wide/from16 v32, v45

    .line 744
    .line 745
    move-object/from16 v30, v52

    .line 746
    .line 747
    move-object/from16 v34, v53

    .line 748
    .line 749
    move-object/from16 v35, v54

    .line 750
    .line 751
    move/from16 v42, v2

    .line 752
    .line 753
    :goto_14
    move/from16 v5, v38

    .line 754
    .line 755
    goto/16 :goto_16

    .line 756
    .line 757
    :catch_3
    move-exception v0

    .line 758
    goto :goto_15

    .line 759
    :catch_4
    move-exception v0

    .line 760
    move-object/from16 v51, p5

    .line 761
    .line 762
    move-object/from16 p5, v6

    .line 763
    .line 764
    move/from16 v47, v26

    .line 765
    .line 766
    move/from16 v50, v27

    .line 767
    .line 768
    move-object/from16 v52, v30

    .line 769
    .line 770
    move-object/from16 v48, v31

    .line 771
    .line 772
    move-wide/from16 v45, v32

    .line 773
    .line 774
    move-object/from16 v53, v34

    .line 775
    .line 776
    move-object/from16 v54, v35

    .line 777
    .line 778
    move/from16 v49, v37

    .line 779
    .line 780
    move-object v6, v3

    .line 781
    move-wide/from16 v26, v10

    .line 782
    .line 783
    move v3, v1

    .line 784
    goto/16 :goto_f

    .line 785
    .line 786
    :goto_15
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 787
    .line 788
    const-string v2, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax "

    .line 789
    .line 790
    invoke-static {v9, v8, v2, v10, v6}, La5/a;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 791
    .line 792
    .line 793
    move-result-object v2

    .line 794
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 795
    .line 796
    .line 797
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 798
    .line 799
    .line 800
    invoke-virtual {v2, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 801
    .line 802
    .line 803
    move-object/from16 v13, p5

    .line 804
    .line 805
    move-object/from16 v4, v36

    .line 806
    .line 807
    move/from16 v5, v38

    .line 808
    .line 809
    invoke-static {v2, v4, v12, v13, v5}, Landroidx/compose/foundation/b;->B(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;I)V

    .line 810
    .line 811
    .line 812
    move-wide/from16 v4, v26

    .line 813
    .line 814
    move-object/from16 v6, v53

    .line 815
    .line 816
    move-object/from16 v7, v54

    .line 817
    .line 818
    invoke-static {v2, v7, v4, v5, v6}, Landroidx/compose/foundation/b;->C(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 819
    .line 820
    .line 821
    move-wide/from16 v4, v45

    .line 822
    .line 823
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 824
    .line 825
    .line 826
    move-object/from16 v4, v40

    .line 827
    .line 828
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 829
    .line 830
    .line 831
    move/from16 v4, v39

    .line 832
    .line 833
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 834
    .line 835
    .line 836
    move-object/from16 v4, v52

    .line 837
    .line 838
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 839
    .line 840
    .line 841
    move/from16 v4, v29

    .line 842
    .line 843
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 844
    .line 845
    .line 846
    const-string v4, "weight "

    .line 847
    .line 848
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 849
    .line 850
    .line 851
    move/from16 v4, v47

    .line 852
    .line 853
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 854
    .line 855
    .line 856
    move-object/from16 v4, v51

    .line 857
    .line 858
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 859
    .line 860
    .line 861
    move/from16 v4, v50

    .line 862
    .line 863
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 864
    .line 865
    .line 866
    const-string v4, "crossAxisDesiredSize "

    .line 867
    .line 868
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 869
    .line 870
    .line 871
    move-object/from16 v4, v48

    .line 872
    .line 873
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 874
    .line 875
    .line 876
    const-string v4, "remainderUnit "

    .line 877
    .line 878
    const-string v5, "childMainAxisSize "

    .line 879
    .line 880
    move/from16 v6, v49

    .line 881
    .line 882
    invoke-static {v2, v4, v6, v5, v3}, Landroidx/compose/foundation/b;->v(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object v2

    .line 886
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 887
    .line 888
    .line 889
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 890
    .line 891
    .line 892
    move-result-object v0

    .line 893
    throw v0

    .line 894
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 895
    .line 896
    const-string v1, "All weights <= 0 should have placeables"

    .line 897
    .line 898
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 899
    .line 900
    .line 901
    throw v0

    .line 902
    :cond_17
    move-object/from16 v51, p5

    .line 903
    .line 904
    move-object/from16 v36, v1

    .line 905
    .line 906
    move/from16 v22, v5

    .line 907
    .line 908
    move-object v13, v6

    .line 909
    move-wide/from16 v26, v10

    .line 910
    .line 911
    const v18, 0x7fffffff

    .line 912
    .line 913
    .line 914
    move-object v11, v2

    .line 915
    move-object v6, v3

    .line 916
    move-object v10, v4

    .line 917
    move/from16 v4, v41

    .line 918
    .line 919
    move/from16 v2, v42

    .line 920
    .line 921
    goto/16 :goto_14

    .line 922
    .line 923
    :goto_16
    add-int/lit8 v1, v22, 0x1

    .line 924
    .line 925
    move/from16 v38, v5

    .line 926
    .line 927
    move-object v3, v6

    .line 928
    move-object v4, v10

    .line 929
    move-object v2, v11

    .line 930
    move-object v6, v13

    .line 931
    move-wide/from16 v10, v26

    .line 932
    .line 933
    move-object/from16 p5, v51

    .line 934
    .line 935
    move/from16 v13, p10

    .line 936
    .line 937
    move v5, v1

    .line 938
    move-object/from16 v1, v36

    .line 939
    .line 940
    goto/16 :goto_c

    .line 941
    .line 942
    :cond_18
    move-wide/from16 v26, v10

    .line 943
    .line 944
    move/from16 v5, v38

    .line 945
    .line 946
    move/from16 v4, v41

    .line 947
    .line 948
    move/from16 v2, v42

    .line 949
    .line 950
    int-to-long v3, v4

    .line 951
    add-long v3, v3, v26

    .line 952
    .line 953
    long-to-int v1, v3

    .line 954
    sub-int v3, v9, v5

    .line 955
    .line 956
    const/4 v4, 0x0

    .line 957
    invoke-static {v1, v4, v3}, Ly9/h;->c(III)I

    .line 958
    .line 959
    .line 960
    move-result v1

    .line 961
    move/from16 v55, v2

    .line 962
    .line 963
    move v2, v1

    .line 964
    move/from16 v1, v55

    .line 965
    .line 966
    :goto_17
    if-eqz v21, :cond_1d

    .line 967
    .line 968
    move/from16 v7, p9

    .line 969
    .line 970
    move/from16 v10, p10

    .line 971
    .line 972
    move v3, v4

    .line 973
    move v6, v3

    .line 974
    :goto_18
    if-ge v7, v10, :cond_1e

    .line 975
    .line 976
    aget-object v9, p8, v7

    .line 977
    .line 978
    invoke-static {v9}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 979
    .line 980
    .line 981
    invoke-static {v9}, Landroidx/compose/foundation/layout/RowColumnImplKt;->getRowColumnParentData(Landroidx/compose/ui/layout/Placeable;)Landroidx/compose/foundation/layout/RowColumnParentData;

    .line 982
    .line 983
    .line 984
    move-result-object v11

    .line 985
    invoke-static {v11}, Landroidx/compose/foundation/layout/RowColumnImplKt;->getCrossAxisAlignment(Landroidx/compose/foundation/layout/RowColumnParentData;)Landroidx/compose/foundation/layout/CrossAxisAlignment;

    .line 986
    .line 987
    .line 988
    move-result-object v11

    .line 989
    if-eqz v11, :cond_19

    .line 990
    .line 991
    invoke-virtual {v11, v9}, Landroidx/compose/foundation/layout/CrossAxisAlignment;->calculateAlignmentLinePosition$foundation_layout_release(Landroidx/compose/ui/layout/Placeable;)Ljava/lang/Integer;

    .line 992
    .line 993
    .line 994
    move-result-object v11

    .line 995
    goto :goto_19

    .line 996
    :cond_19
    move-object/from16 v11, v19

    .line 997
    .line 998
    :goto_19
    if-eqz v11, :cond_1c

    .line 999
    .line 1000
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 1001
    .line 1002
    .line 1003
    move-result v12

    .line 1004
    invoke-interface {v0, v9}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;->crossAxisSize(Landroidx/compose/ui/layout/Placeable;)I

    .line 1005
    .line 1006
    .line 1007
    move-result v9

    .line 1008
    const/high16 v13, -0x80000000

    .line 1009
    .line 1010
    if-eq v12, v13, :cond_1a

    .line 1011
    .line 1012
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 1013
    .line 1014
    .line 1015
    move-result v11

    .line 1016
    goto :goto_1a

    .line 1017
    :cond_1a
    move v11, v4

    .line 1018
    :goto_1a
    invoke-static {v3, v11}, Ljava/lang/Math;->max(II)I

    .line 1019
    .line 1020
    .line 1021
    move-result v3

    .line 1022
    if-eq v12, v13, :cond_1b

    .line 1023
    .line 1024
    goto :goto_1b

    .line 1025
    :cond_1b
    move v12, v9

    .line 1026
    :goto_1b
    sub-int/2addr v9, v12

    .line 1027
    invoke-static {v6, v9}, Ljava/lang/Math;->max(II)I

    .line 1028
    .line 1029
    .line 1030
    move-result v6

    .line 1031
    :cond_1c
    add-int/lit8 v7, v7, 0x1

    .line 1032
    .line 1033
    goto :goto_18

    .line 1034
    :cond_1d
    move/from16 v10, p10

    .line 1035
    .line 1036
    move v3, v4

    .line 1037
    move v6, v3

    .line 1038
    :cond_1e
    add-int/2addr v2, v5

    .line 1039
    if-gez v2, :cond_1f

    .line 1040
    .line 1041
    move v2, v4

    .line 1042
    :cond_1f
    invoke-static {v2, v8}, Ljava/lang/Math;->max(II)I

    .line 1043
    .line 1044
    .line 1045
    move-result v5

    .line 1046
    add-int/2addr v6, v3

    .line 1047
    move/from16 v2, p2

    .line 1048
    .line 1049
    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    .line 1050
    .line 1051
    .line 1052
    move-result v2

    .line 1053
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 1054
    .line 1055
    .line 1056
    move-result v6

    .line 1057
    move/from16 v19, v4

    .line 1058
    .line 1059
    move/from16 v1, v28

    .line 1060
    .line 1061
    new-array v4, v1, [I

    .line 1062
    .line 1063
    move/from16 v2, v19

    .line 1064
    .line 1065
    :goto_1c
    if-ge v2, v1, :cond_20

    .line 1066
    .line 1067
    aput v19, v4, v2

    .line 1068
    .line 1069
    add-int/lit8 v2, v2, 0x1

    .line 1070
    .line 1071
    goto :goto_1c

    .line 1072
    :cond_20
    move-object/from16 v2, p6

    .line 1073
    .line 1074
    move-object/from16 v7, v17

    .line 1075
    .line 1076
    invoke-interface {v0, v5, v7, v4, v2}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;->populateMainAxisPositions(I[I[ILandroidx/compose/ui/layout/MeasureScope;)V

    .line 1077
    .line 1078
    .line 1079
    move-object/from16 v1, p8

    .line 1080
    .line 1081
    move/from16 v9, p9

    .line 1082
    .line 1083
    move-object/from16 v7, p11

    .line 1084
    .line 1085
    move/from16 v8, p12

    .line 1086
    .line 1087
    invoke-interface/range {v0 .. v10}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;->placeHelper([Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/MeasureScope;I[III[IIII)Landroidx/compose/ui/layout/MeasureResult;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v0

    .line 1091
    return-object v0
.end method

.method public static synthetic measure$default(Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;IIIIILandroidx/compose/ui/layout/MeasureScope;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;II[IIILjava/lang/Object;)Landroidx/compose/ui/layout/MeasureResult;
    .locals 15

    .line 1
    move/from16 v0, p13

    .line 2
    .line 3
    and-int/lit16 v1, v0, 0x400

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    move-object v13, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object/from16 v13, p11

    .line 11
    .line 12
    :goto_0
    and-int/lit16 v0, v0, 0x800

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    move v14, v0

    .line 18
    :goto_1
    move-object v2, p0

    .line 19
    move/from16 v3, p1

    .line 20
    .line 21
    move/from16 v4, p2

    .line 22
    .line 23
    move/from16 v5, p3

    .line 24
    .line 25
    move/from16 v6, p4

    .line 26
    .line 27
    move/from16 v7, p5

    .line 28
    .line 29
    move-object/from16 v8, p6

    .line 30
    .line 31
    move-object/from16 v9, p7

    .line 32
    .line 33
    move-object/from16 v10, p8

    .line 34
    .line 35
    move/from16 v11, p9

    .line 36
    .line 37
    move/from16 v12, p10

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    move/from16 v14, p12

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :goto_2
    invoke-static/range {v2 .. v14}, Landroidx/compose/foundation/layout/RowColumnMeasurePolicyKt;->measure(Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;IIIIILandroidx/compose/ui/layout/MeasureScope;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;II[II)Landroidx/compose/ui/layout/MeasureResult;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method
