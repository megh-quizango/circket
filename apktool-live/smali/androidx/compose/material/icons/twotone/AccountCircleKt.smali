.class public final Landroidx/compose/material/icons/twotone/AccountCircleKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static _accountCircle:Landroidx/compose/ui/graphics/vector/ImageVector;


# direct methods
.method public static final getAccountCircle(Landroidx/compose/material/icons/Icons$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;
    .locals 27

    .line 1
    sget-object v0, Landroidx/compose/material/icons/twotone/AccountCircleKt;->_accountCircle:Landroidx/compose/ui/graphics/vector/ImageVector;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    new-instance v1, Landroidx/compose/ui/graphics/vector/ImageVector$Builder;

    .line 10
    .line 11
    const/high16 v0, 0x41c00000    # 24.0f

    .line 12
    .line 13
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/16 v11, 0x60

    .line 22
    .line 23
    const/4 v12, 0x0

    .line 24
    const/4 v10, 0x0

    .line 25
    const/high16 v5, 0x41c00000    # 24.0f

    .line 26
    .line 27
    const/high16 v6, 0x41c00000    # 24.0f

    .line 28
    .line 29
    const-wide/16 v7, 0x0

    .line 30
    .line 31
    const/4 v9, 0x0

    .line 32
    const-string v2, "TwoTone.AccountCircle"

    .line 33
    .line 34
    invoke-direct/range {v1 .. v12}, Landroidx/compose/ui/graphics/vector/ImageVector$Builder;-><init>(Ljava/lang/String;FFFFJIZILkotlin/jvm/internal/k;)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Landroidx/compose/ui/graphics/vector/VectorKt;->getDefaultFillType()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    new-instance v5, Landroidx/compose/ui/graphics/SolidColor;

    .line 42
    .line 43
    sget-object v0, Landroidx/compose/ui/graphics/Color;->Companion:Landroidx/compose/ui/graphics/Color$Companion;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/Color$Companion;->getBlack-0d7_KjU()J

    .line 46
    .line 47
    .line 48
    move-result-wide v6

    .line 49
    const/4 v2, 0x0

    .line 50
    invoke-direct {v5, v6, v7, v2}, Landroidx/compose/ui/graphics/SolidColor;-><init>(JLkotlin/jvm/internal/k;)V

    .line 51
    .line 52
    .line 53
    sget-object v18, Landroidx/compose/ui/graphics/StrokeCap;->Companion:Landroidx/compose/ui/graphics/StrokeCap$Companion;

    .line 54
    .line 55
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/ui/graphics/StrokeCap$Companion;->getButt-KaPHkGw()I

    .line 56
    .line 57
    .line 58
    move-result v10

    .line 59
    sget-object v19, Landroidx/compose/ui/graphics/StrokeJoin;->Companion:Landroidx/compose/ui/graphics/StrokeJoin$Companion;

    .line 60
    .line 61
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/ui/graphics/StrokeJoin$Companion;->getBevel-LxFBmk8()I

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    const/high16 v2, 0x40800000    # 4.0f

    .line 66
    .line 67
    const/high16 v4, 0x41400000    # 12.0f

    .line 68
    .line 69
    invoke-static {v4, v2}, Lcom/google/android/gms/ads/internal/client/a;->e(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 70
    .line 71
    .line 72
    move-result-object v20

    .line 73
    const/high16 v25, -0x3f000000    # -8.0f

    .line 74
    .line 75
    const/high16 v26, 0x41000000    # 8.0f

    .line 76
    .line 77
    const v21, -0x3f728f5c    # -4.42f

    .line 78
    .line 79
    .line 80
    const/16 v22, 0x0

    .line 81
    .line 82
    const/high16 v23, -0x3f000000    # -8.0f

    .line 83
    .line 84
    const v24, 0x40651eb8    # 3.58f

    .line 85
    .line 86
    .line 87
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 88
    .line 89
    .line 90
    const v25, 0x3fee147b    # 1.86f

    .line 91
    .line 92
    .line 93
    const v26, 0x40a3d70a    # 5.12f

    .line 94
    .line 95
    .line 96
    const/16 v21, 0x0

    .line 97
    .line 98
    const v22, 0x3ff9999a    # 1.95f

    .line 99
    .line 100
    .line 101
    const v23, 0x3f333333    # 0.7f

    .line 102
    .line 103
    .line 104
    const v24, 0x406eb852    # 3.73f

    .line 105
    .line 106
    .line 107
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 108
    .line 109
    .line 110
    const/high16 v25, 0x41400000    # 12.0f

    .line 111
    .line 112
    const/high16 v26, 0x41700000    # 15.0f

    .line 113
    .line 114
    const v21, 0x40f1999a    # 7.55f

    .line 115
    .line 116
    .line 117
    const v22, 0x417ccccd    # 15.8f

    .line 118
    .line 119
    .line 120
    const v23, 0x411ae148    # 9.68f

    .line 121
    .line 122
    .line 123
    const/high16 v24, 0x41700000    # 15.0f

    .line 124
    .line 125
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 126
    .line 127
    .line 128
    move-object/from16 v2, v20

    .line 129
    .line 130
    const v4, 0x408e6666    # 4.45f

    .line 131
    .line 132
    .line 133
    const v6, 0x40c47ae1    # 6.14f

    .line 134
    .line 135
    .line 136
    const v7, 0x4007ae14    # 2.12f

    .line 137
    .line 138
    .line 139
    const v8, 0x3f4ccccd    # 0.8f

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2, v4, v8, v6, v7}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 143
    .line 144
    .line 145
    const/high16 v25, 0x41a00000    # 20.0f

    .line 146
    .line 147
    const/high16 v26, 0x41400000    # 12.0f

    .line 148
    .line 149
    const v21, 0x419a6666    # 19.3f

    .line 150
    .line 151
    .line 152
    const v22, 0x417bae14    # 15.73f

    .line 153
    .line 154
    .line 155
    const/high16 v23, 0x41a00000    # 20.0f

    .line 156
    .line 157
    const v24, 0x415f3333    # 13.95f

    .line 158
    .line 159
    .line 160
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 161
    .line 162
    .line 163
    const/high16 v25, 0x41400000    # 12.0f

    .line 164
    .line 165
    const/high16 v26, 0x40800000    # 4.0f

    .line 166
    .line 167
    const/high16 v21, 0x41a00000    # 20.0f

    .line 168
    .line 169
    const v22, 0x40f28f5c    # 7.58f

    .line 170
    .line 171
    .line 172
    const v23, 0x41835c29    # 16.42f

    .line 173
    .line 174
    .line 175
    const/high16 v24, 0x40800000    # 4.0f

    .line 176
    .line 177
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->close()Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 181
    .line 182
    .line 183
    const/high16 v4, 0x41500000    # 13.0f

    .line 184
    .line 185
    const/high16 v6, 0x41400000    # 12.0f

    .line 186
    .line 187
    invoke-virtual {v2, v6, v4}, Landroidx/compose/ui/graphics/vector/PathBuilder;->moveTo(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 188
    .line 189
    .line 190
    const/high16 v25, -0x3fa00000    # -3.5f

    .line 191
    .line 192
    const/high16 v26, -0x3fa00000    # -3.5f

    .line 193
    .line 194
    const v21, -0x4008f5c3    # -1.93f

    .line 195
    .line 196
    .line 197
    const/16 v22, 0x0

    .line 198
    .line 199
    const/high16 v23, -0x3fa00000    # -3.5f

    .line 200
    .line 201
    const v24, -0x40370a3d    # -1.57f

    .line 202
    .line 203
    .line 204
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 205
    .line 206
    .line 207
    const/high16 v25, 0x41400000    # 12.0f

    .line 208
    .line 209
    const/high16 v26, 0x40c00000    # 6.0f

    .line 210
    .line 211
    const/high16 v21, 0x41080000    # 8.5f

    .line 212
    .line 213
    const v22, 0x40f23d71    # 7.57f

    .line 214
    .line 215
    .line 216
    const v23, 0x41211eb8    # 10.07f

    .line 217
    .line 218
    .line 219
    const/high16 v24, 0x40c00000    # 6.0f

    .line 220
    .line 221
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 222
    .line 223
    .line 224
    const v4, 0x3fc8f5c3    # 1.57f

    .line 225
    .line 226
    .line 227
    const/high16 v6, 0x40600000    # 3.5f

    .line 228
    .line 229
    invoke-virtual {v2, v6, v4, v6, v6}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 230
    .line 231
    .line 232
    const/high16 v26, 0x41500000    # 13.0f

    .line 233
    .line 234
    const/high16 v21, 0x41780000    # 15.5f

    .line 235
    .line 236
    const v22, 0x4136e148    # 11.43f

    .line 237
    .line 238
    .line 239
    const v23, 0x415ee148    # 13.93f

    .line 240
    .line 241
    .line 242
    const/high16 v24, 0x41500000    # 13.0f

    .line 243
    .line 244
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/ui/graphics/vector/PathBuilder;->close()Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/ui/graphics/vector/PathBuilder;->getNodes()Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    const/16 v16, 0x3800

    .line 255
    .line 256
    const/16 v17, 0x0

    .line 257
    .line 258
    const v6, 0x3e99999a    # 0.3f

    .line 259
    .line 260
    .line 261
    const v8, 0x3e99999a    # 0.3f

    .line 262
    .line 263
    .line 264
    const/4 v7, 0x0

    .line 265
    const/high16 v9, 0x3f800000    # 1.0f

    .line 266
    .line 267
    const/high16 v12, 0x3f800000    # 1.0f

    .line 268
    .line 269
    const/4 v13, 0x0

    .line 270
    const/4 v14, 0x0

    .line 271
    const/4 v15, 0x0

    .line 272
    const-string v4, ""

    .line 273
    .line 274
    invoke-static/range {v1 .. v17}, Landroidx/compose/ui/graphics/vector/ImageVector$Builder;->addPath-oIyEayM$default(Landroidx/compose/ui/graphics/vector/ImageVector$Builder;Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Brush;FFIIFFFFILjava/lang/Object;)Landroidx/compose/ui/graphics/vector/ImageVector$Builder;

    .line 275
    .line 276
    .line 277
    invoke-static {}, Landroidx/compose/ui/graphics/vector/VectorKt;->getDefaultFillType()I

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    new-instance v5, Landroidx/compose/ui/graphics/SolidColor;

    .line 282
    .line 283
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/Color$Companion;->getBlack-0d7_KjU()J

    .line 284
    .line 285
    .line 286
    move-result-wide v6

    .line 287
    const/4 v2, 0x0

    .line 288
    invoke-direct {v5, v6, v7, v2}, Landroidx/compose/ui/graphics/SolidColor;-><init>(JLkotlin/jvm/internal/k;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/ui/graphics/StrokeCap$Companion;->getButt-KaPHkGw()I

    .line 292
    .line 293
    .line 294
    move-result v10

    .line 295
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/ui/graphics/StrokeJoin$Companion;->getBevel-LxFBmk8()I

    .line 296
    .line 297
    .line 298
    move-result v11

    .line 299
    const/high16 v2, 0x40000000    # 2.0f

    .line 300
    .line 301
    const/high16 v4, 0x41400000    # 12.0f

    .line 302
    .line 303
    invoke-static {v4, v2}, Lcom/google/android/gms/ads/internal/client/a;->e(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 304
    .line 305
    .line 306
    move-result-object v20

    .line 307
    const/high16 v25, 0x40000000    # 2.0f

    .line 308
    .line 309
    const/high16 v26, 0x41400000    # 12.0f

    .line 310
    .line 311
    const v21, 0x40cf5c29    # 6.48f

    .line 312
    .line 313
    .line 314
    const/high16 v22, 0x40000000    # 2.0f

    .line 315
    .line 316
    const/high16 v23, 0x40000000    # 2.0f

    .line 317
    .line 318
    const v24, 0x40cf5c29    # 6.48f

    .line 319
    .line 320
    .line 321
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 322
    .line 323
    .line 324
    const/high16 v25, 0x41200000    # 10.0f

    .line 325
    .line 326
    const/high16 v26, 0x41200000    # 10.0f

    .line 327
    .line 328
    const/16 v21, 0x0

    .line 329
    .line 330
    const v22, 0x40b0a3d7    # 5.52f

    .line 331
    .line 332
    .line 333
    const v23, 0x408f5c29    # 4.48f

    .line 334
    .line 335
    .line 336
    const/high16 v24, 0x41200000    # 10.0f

    .line 337
    .line 338
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 339
    .line 340
    .line 341
    move-object/from16 v2, v20

    .line 342
    .line 343
    const v4, -0x3f70a3d7    # -4.48f

    .line 344
    .line 345
    .line 346
    const/high16 v6, -0x3ee00000    # -10.0f

    .line 347
    .line 348
    const/high16 v7, 0x41200000    # 10.0f

    .line 349
    .line 350
    invoke-virtual {v2, v7, v4, v7, v6}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 351
    .line 352
    .line 353
    const/high16 v25, 0x41400000    # 12.0f

    .line 354
    .line 355
    const/high16 v26, 0x40000000    # 2.0f

    .line 356
    .line 357
    const/high16 v21, 0x41b00000    # 22.0f

    .line 358
    .line 359
    const v22, 0x40cf5c29    # 6.48f

    .line 360
    .line 361
    .line 362
    const v23, 0x418c28f6    # 17.52f

    .line 363
    .line 364
    .line 365
    const/high16 v24, 0x40000000    # 2.0f

    .line 366
    .line 367
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->close()Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 371
    .line 372
    .line 373
    const/high16 v4, 0x41a00000    # 20.0f

    .line 374
    .line 375
    const/high16 v6, 0x41400000    # 12.0f

    .line 376
    .line 377
    invoke-virtual {v2, v6, v4}, Landroidx/compose/ui/graphics/vector/PathBuilder;->moveTo(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 378
    .line 379
    .line 380
    const v25, -0x3f6b3333    # -4.65f

    .line 381
    .line 382
    .line 383
    const/high16 v26, -0x40400000    # -1.5f

    .line 384
    .line 385
    const v21, -0x402147ae    # -1.74f

    .line 386
    .line 387
    .line 388
    const/16 v22, 0x0

    .line 389
    .line 390
    const v23, -0x3faa3d71    # -3.34f

    .line 391
    .line 392
    .line 393
    const v24, -0x40f0a3d7    # -0.56f

    .line 394
    .line 395
    .line 396
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 397
    .line 398
    .line 399
    const/high16 v25, 0x41400000    # 12.0f

    .line 400
    .line 401
    const/high16 v26, 0x41880000    # 17.0f

    .line 402
    .line 403
    const v21, 0x410a8f5c    # 8.66f

    .line 404
    .line 405
    .line 406
    const v22, 0x418c7ae1    # 17.56f

    .line 407
    .line 408
    .line 409
    const v23, 0x412428f6    # 10.26f

    .line 410
    .line 411
    .line 412
    const/high16 v24, 0x41880000    # 17.0f

    .line 413
    .line 414
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 415
    .line 416
    .line 417
    const v4, 0x3f0f5c29    # 0.56f

    .line 418
    .line 419
    .line 420
    const v6, 0x4094cccd    # 4.65f

    .line 421
    .line 422
    .line 423
    const/high16 v7, 0x3fc00000    # 1.5f

    .line 424
    .line 425
    const v8, 0x4055c28f    # 3.34f

    .line 426
    .line 427
    .line 428
    invoke-virtual {v2, v8, v4, v6, v7}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 429
    .line 430
    .line 431
    const/high16 v26, 0x41a00000    # 20.0f

    .line 432
    .line 433
    const v21, 0x417570a4    # 15.34f

    .line 434
    .line 435
    .line 436
    const v22, 0x419b851f    # 19.44f

    .line 437
    .line 438
    .line 439
    const v23, 0x415bd70a    # 13.74f

    .line 440
    .line 441
    .line 442
    const/high16 v24, 0x41a00000    # 20.0f

    .line 443
    .line 444
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->close()Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 448
    .line 449
    .line 450
    const v4, 0x41911eb8    # 18.14f

    .line 451
    .line 452
    .line 453
    const v6, 0x4188f5c3    # 17.12f

    .line 454
    .line 455
    .line 456
    invoke-virtual {v2, v4, v6}, Landroidx/compose/ui/graphics/vector/PathBuilder;->moveTo(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 457
    .line 458
    .line 459
    const/high16 v26, 0x41700000    # 15.0f

    .line 460
    .line 461
    const v21, 0x4183999a    # 16.45f

    .line 462
    .line 463
    .line 464
    const v22, 0x417ccccd    # 15.8f

    .line 465
    .line 466
    .line 467
    const v23, 0x41651eb8    # 14.32f

    .line 468
    .line 469
    .line 470
    const/high16 v24, 0x41700000    # 15.0f

    .line 471
    .line 472
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 473
    .line 474
    .line 475
    const v4, -0x3f71999a    # -4.45f

    .line 476
    .line 477
    .line 478
    const v6, -0x3f3b851f    # -6.14f

    .line 479
    .line 480
    .line 481
    const v7, 0x4007ae14    # 2.12f

    .line 482
    .line 483
    .line 484
    const v8, 0x3f4ccccd    # 0.8f

    .line 485
    .line 486
    .line 487
    invoke-virtual {v2, v4, v8, v6, v7}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 488
    .line 489
    .line 490
    const/high16 v25, 0x40800000    # 4.0f

    .line 491
    .line 492
    const/high16 v26, 0x41400000    # 12.0f

    .line 493
    .line 494
    const v21, 0x40966666    # 4.7f

    .line 495
    .line 496
    .line 497
    const v22, 0x417bae14    # 15.73f

    .line 498
    .line 499
    .line 500
    const/high16 v23, 0x40800000    # 4.0f

    .line 501
    .line 502
    const v24, 0x415f3333    # 13.95f

    .line 503
    .line 504
    .line 505
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 506
    .line 507
    .line 508
    const/high16 v25, 0x41000000    # 8.0f

    .line 509
    .line 510
    const/high16 v26, -0x3f000000    # -8.0f

    .line 511
    .line 512
    const/16 v21, 0x0

    .line 513
    .line 514
    const v22, -0x3f728f5c    # -4.42f

    .line 515
    .line 516
    .line 517
    const v23, 0x40651eb8    # 3.58f

    .line 518
    .line 519
    .line 520
    const/high16 v24, -0x3f000000    # -8.0f

    .line 521
    .line 522
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 523
    .line 524
    .line 525
    const v4, 0x40651eb8    # 3.58f

    .line 526
    .line 527
    .line 528
    const/high16 v6, 0x41000000    # 8.0f

    .line 529
    .line 530
    invoke-virtual {v2, v6, v4, v6, v6}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 531
    .line 532
    .line 533
    const v25, 0x41911eb8    # 18.14f

    .line 534
    .line 535
    .line 536
    const v26, 0x4188f5c3    # 17.12f

    .line 537
    .line 538
    .line 539
    const/high16 v21, 0x41a00000    # 20.0f

    .line 540
    .line 541
    const v22, 0x415f3333    # 13.95f

    .line 542
    .line 543
    .line 544
    const v23, 0x419a6666    # 19.3f

    .line 545
    .line 546
    .line 547
    const v24, 0x417bae14    # 15.73f

    .line 548
    .line 549
    .line 550
    invoke-virtual/range {v20 .. v26}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/ui/graphics/vector/PathBuilder;->close()Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 554
    .line 555
    .line 556
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/ui/graphics/vector/PathBuilder;->getNodes()Ljava/util/List;

    .line 557
    .line 558
    .line 559
    move-result-object v2

    .line 560
    const/high16 v6, 0x3f800000    # 1.0f

    .line 561
    .line 562
    const/high16 v8, 0x3f800000    # 1.0f

    .line 563
    .line 564
    const/4 v7, 0x0

    .line 565
    const-string v4, ""

    .line 566
    .line 567
    invoke-static/range {v1 .. v17}, Landroidx/compose/ui/graphics/vector/ImageVector$Builder;->addPath-oIyEayM$default(Landroidx/compose/ui/graphics/vector/ImageVector$Builder;Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Brush;FFIIFFFFILjava/lang/Object;)Landroidx/compose/ui/graphics/vector/ImageVector$Builder;

    .line 568
    .line 569
    .line 570
    invoke-static {}, Landroidx/compose/ui/graphics/vector/VectorKt;->getDefaultFillType()I

    .line 571
    .line 572
    .line 573
    move-result v3

    .line 574
    new-instance v5, Landroidx/compose/ui/graphics/SolidColor;

    .line 575
    .line 576
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/Color$Companion;->getBlack-0d7_KjU()J

    .line 577
    .line 578
    .line 579
    move-result-wide v6

    .line 580
    const/4 v0, 0x0

    .line 581
    invoke-direct {v5, v6, v7, v0}, Landroidx/compose/ui/graphics/SolidColor;-><init>(JLkotlin/jvm/internal/k;)V

    .line 582
    .line 583
    .line 584
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/ui/graphics/StrokeCap$Companion;->getButt-KaPHkGw()I

    .line 585
    .line 586
    .line 587
    move-result v10

    .line 588
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/ui/graphics/StrokeJoin$Companion;->getBevel-LxFBmk8()I

    .line 589
    .line 590
    .line 591
    move-result v11

    .line 592
    const v0, 0x40bdc28f    # 5.93f

    .line 593
    .line 594
    .line 595
    const/high16 v2, 0x41400000    # 12.0f

    .line 596
    .line 597
    invoke-static {v2, v0}, Lcom/google/android/gms/ads/internal/client/a;->e(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 598
    .line 599
    .line 600
    move-result-object v12

    .line 601
    const/high16 v17, -0x3fa00000    # -3.5f

    .line 602
    .line 603
    const/high16 v18, 0x40600000    # 3.5f

    .line 604
    .line 605
    const v13, -0x4008f5c3    # -1.93f

    .line 606
    .line 607
    .line 608
    const/high16 v15, -0x3fa00000    # -3.5f

    .line 609
    .line 610
    const v16, 0x3fc8f5c3    # 1.57f

    .line 611
    .line 612
    .line 613
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 614
    .line 615
    .line 616
    const/high16 v17, 0x40600000    # 3.5f

    .line 617
    .line 618
    const/4 v13, 0x0

    .line 619
    const v14, 0x3ff70a3d    # 1.93f

    .line 620
    .line 621
    .line 622
    const v15, 0x3fc8f5c3    # 1.57f

    .line 623
    .line 624
    .line 625
    const/high16 v16, 0x40600000    # 3.5f

    .line 626
    .line 627
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 628
    .line 629
    .line 630
    const v0, -0x40370a3d    # -1.57f

    .line 631
    .line 632
    .line 633
    const/high16 v2, -0x3fa00000    # -3.5f

    .line 634
    .line 635
    const/high16 v4, 0x40600000    # 3.5f

    .line 636
    .line 637
    invoke-virtual {v12, v4, v0, v4, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 638
    .line 639
    .line 640
    const/high16 v17, 0x41400000    # 12.0f

    .line 641
    .line 642
    const v18, 0x40bdc28f    # 5.93f

    .line 643
    .line 644
    .line 645
    const/high16 v13, 0x41780000    # 15.5f

    .line 646
    .line 647
    const/high16 v14, 0x40f00000    # 7.5f

    .line 648
    .line 649
    const v15, 0x415ee148    # 13.93f

    .line 650
    .line 651
    .line 652
    const v16, 0x40bdc28f    # 5.93f

    .line 653
    .line 654
    .line 655
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveTo(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 656
    .line 657
    .line 658
    invoke-virtual {v12}, Landroidx/compose/ui/graphics/vector/PathBuilder;->close()Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 659
    .line 660
    .line 661
    const v0, 0x412ee148    # 10.93f

    .line 662
    .line 663
    .line 664
    const/high16 v2, 0x41400000    # 12.0f

    .line 665
    .line 666
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->moveTo(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 667
    .line 668
    .line 669
    const/high16 v17, -0x40400000    # -1.5f

    .line 670
    .line 671
    const/high16 v18, -0x40400000    # -1.5f

    .line 672
    .line 673
    const v13, -0x40ab851f    # -0.83f

    .line 674
    .line 675
    .line 676
    const/4 v14, 0x0

    .line 677
    const/high16 v15, -0x40400000    # -1.5f

    .line 678
    .line 679
    const v16, -0x40d47ae1    # -0.67f

    .line 680
    .line 681
    .line 682
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 683
    .line 684
    .line 685
    const/high16 v0, -0x40400000    # -1.5f

    .line 686
    .line 687
    const v2, 0x3f2b851f    # 0.67f

    .line 688
    .line 689
    .line 690
    const/high16 v4, 0x3fc00000    # 1.5f

    .line 691
    .line 692
    invoke-virtual {v12, v2, v0, v4, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 693
    .line 694
    .line 695
    const v0, 0x3f2b851f    # 0.67f

    .line 696
    .line 697
    .line 698
    const/high16 v2, 0x3fc00000    # 1.5f

    .line 699
    .line 700
    invoke-virtual {v12, v2, v0, v2, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 701
    .line 702
    .line 703
    const v0, 0x414d47ae    # 12.83f

    .line 704
    .line 705
    .line 706
    const v2, 0x412ee148    # 10.93f

    .line 707
    .line 708
    .line 709
    const/high16 v4, 0x41400000    # 12.0f

    .line 710
    .line 711
    invoke-virtual {v12, v0, v2, v4, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveTo(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 712
    .line 713
    .line 714
    invoke-virtual {v12}, Landroidx/compose/ui/graphics/vector/PathBuilder;->close()Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 715
    .line 716
    .line 717
    invoke-virtual {v12}, Landroidx/compose/ui/graphics/vector/PathBuilder;->getNodes()Ljava/util/List;

    .line 718
    .line 719
    .line 720
    move-result-object v2

    .line 721
    const/16 v16, 0x3800

    .line 722
    .line 723
    const/16 v17, 0x0

    .line 724
    .line 725
    const/high16 v6, 0x3f800000    # 1.0f

    .line 726
    .line 727
    const/4 v7, 0x0

    .line 728
    const/high16 v12, 0x3f800000    # 1.0f

    .line 729
    .line 730
    const/4 v13, 0x0

    .line 731
    const/4 v15, 0x0

    .line 732
    const-string v4, ""

    .line 733
    .line 734
    invoke-static/range {v1 .. v17}, Landroidx/compose/ui/graphics/vector/ImageVector$Builder;->addPath-oIyEayM$default(Landroidx/compose/ui/graphics/vector/ImageVector$Builder;Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Brush;FFIIFFFFILjava/lang/Object;)Landroidx/compose/ui/graphics/vector/ImageVector$Builder;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/vector/ImageVector$Builder;->build()Landroidx/compose/ui/graphics/vector/ImageVector;

    .line 739
    .line 740
    .line 741
    move-result-object v0

    .line 742
    sput-object v0, Landroidx/compose/material/icons/twotone/AccountCircleKt;->_accountCircle:Landroidx/compose/ui/graphics/vector/ImageVector;

    .line 743
    .line 744
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 745
    .line 746
    .line 747
    return-object v0
.end method
