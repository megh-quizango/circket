.class public final Landroidx/compose/material/icons/sharp/SettingsKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static _settings:Landroidx/compose/ui/graphics/vector/ImageVector;


# direct methods
.method public static final getSettings(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;
    .locals 19

    .line 1
    sget-object v0, Landroidx/compose/material/icons/sharp/SettingsKt;->_settings:Landroidx/compose/ui/graphics/vector/ImageVector;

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
    const-string v2, "Sharp.Settings"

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
    const/4 v0, 0x0

    .line 50
    invoke-direct {v5, v6, v7, v0}, Landroidx/compose/ui/graphics/SolidColor;-><init>(JLkotlin/jvm/internal/k;)V

    .line 51
    .line 52
    .line 53
    sget-object v0, Landroidx/compose/ui/graphics/StrokeCap;->Companion:Landroidx/compose/ui/graphics/StrokeCap$Companion;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/StrokeCap$Companion;->getButt-KaPHkGw()I

    .line 56
    .line 57
    .line 58
    move-result v10

    .line 59
    sget-object v0, Landroidx/compose/ui/graphics/StrokeJoin;->Companion:Landroidx/compose/ui/graphics/StrokeJoin$Companion;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/StrokeJoin$Companion;->getBevel-LxFBmk8()I

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    const v0, 0x419b851f    # 19.44f

    .line 66
    .line 67
    .line 68
    const v2, 0x414fd70a    # 12.99f

    .line 69
    .line 70
    .line 71
    const v4, 0x3ca3d70a    # 0.02f

    .line 72
    .line 73
    .line 74
    const v6, -0x43dc28f6    # -0.01f

    .line 75
    .line 76
    .line 77
    invoke-static {v0, v2, v6, v4}, Landroidx/compose/ui/graphics/vector/a;->e(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 78
    .line 79
    .line 80
    move-result-object v12

    .line 81
    const v17, 0x3da3d70a    # 0.08f

    .line 82
    .line 83
    .line 84
    const v18, -0x407eb852    # -1.01f

    .line 85
    .line 86
    .line 87
    const v13, 0x3d23d70a    # 0.04f

    .line 88
    .line 89
    .line 90
    const v14, -0x41570a3d    # -0.33f

    .line 91
    .line 92
    .line 93
    const v15, 0x3da3d70a    # 0.08f

    .line 94
    .line 95
    .line 96
    const v16, -0x40d47ae1    # -0.67f

    .line 97
    .line 98
    .line 99
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 100
    .line 101
    .line 102
    const v17, -0x4270a3d7    # -0.07f

    .line 103
    .line 104
    .line 105
    const v18, -0x40828f5c    # -0.99f

    .line 106
    .line 107
    .line 108
    const/4 v13, 0x0

    .line 109
    const v14, -0x4151eb85    # -0.34f

    .line 110
    .line 111
    .line 112
    const v15, -0x430a3d71    # -0.03f

    .line 113
    .line 114
    .line 115
    const v16, -0x40d70a3d    # -0.66f

    .line 116
    .line 117
    .line 118
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 119
    .line 120
    .line 121
    const v0, 0x3ca3d70a    # 0.02f

    .line 122
    .line 123
    .line 124
    const v2, 0x3c23d70a    # 0.01f

    .line 125
    .line 126
    .line 127
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 128
    .line 129
    .line 130
    const v0, -0x400a3d71    # -1.92f

    .line 131
    .line 132
    .line 133
    const v2, 0x401c28f6    # 2.44f

    .line 134
    .line 135
    .line 136
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 137
    .line 138
    .line 139
    const v0, -0x3fe47ae1    # -2.43f

    .line 140
    .line 141
    .line 142
    const v2, -0x3f78f5c3    # -4.22f

    .line 143
    .line 144
    .line 145
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 146
    .line 147
    .line 148
    const v0, -0x3fc851ec    # -2.87f

    .line 149
    .line 150
    .line 151
    const v2, 0x3f947ae1    # 1.16f

    .line 152
    .line 153
    .line 154
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 155
    .line 156
    .line 157
    const v0, 0x3c23d70a    # 0.01f

    .line 158
    .line 159
    .line 160
    invoke-virtual {v12, v0, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 161
    .line 162
    .line 163
    const v17, -0x40251eb8    # -1.71f

    .line 164
    .line 165
    .line 166
    const/high16 v18, -0x40800000    # -1.0f

    .line 167
    .line 168
    const v13, -0x40fae148    # -0.52f

    .line 169
    .line 170
    .line 171
    const v14, -0x41333333    # -0.4f

    .line 172
    .line 173
    .line 174
    const v15, -0x40747ae1    # -1.09f

    .line 175
    .line 176
    .line 177
    const v16, -0x40c28f5c    # -0.74f

    .line 178
    .line 179
    .line 180
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v12, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->horizontalLineToRelative(F)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 184
    .line 185
    .line 186
    const v0, 0x41670a3d    # 14.44f

    .line 187
    .line 188
    .line 189
    const/high16 v2, 0x40000000    # 2.0f

    .line 190
    .line 191
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineTo(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 192
    .line 193
    .line 194
    const v0, 0x41191eb8    # 9.57f

    .line 195
    .line 196
    .line 197
    invoke-virtual {v12, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->horizontalLineTo(F)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 198
    .line 199
    .line 200
    const v0, -0x411eb852    # -0.44f

    .line 201
    .line 202
    .line 203
    const v2, 0x40447ae1    # 3.07f

    .line 204
    .line 205
    .line 206
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 207
    .line 208
    .line 209
    const v0, 0x3c23d70a    # 0.01f

    .line 210
    .line 211
    .line 212
    invoke-virtual {v12, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->horizontalLineToRelative(F)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 213
    .line 214
    .line 215
    const/high16 v18, 0x3f800000    # 1.0f

    .line 216
    .line 217
    const v13, -0x40e147ae    # -0.62f

    .line 218
    .line 219
    .line 220
    const v14, 0x3e851eb8    # 0.26f

    .line 221
    .line 222
    .line 223
    const v15, -0x4067ae14    # -1.19f

    .line 224
    .line 225
    .line 226
    const v16, 0x3f19999a    # 0.6f

    .line 227
    .line 228
    .line 229
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 230
    .line 231
    .line 232
    const v0, -0x43dc28f6    # -0.01f

    .line 233
    .line 234
    .line 235
    const v2, 0x3c23d70a    # 0.01f

    .line 236
    .line 237
    .line 238
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 239
    .line 240
    .line 241
    const v0, -0x3fc7ae14    # -2.88f

    .line 242
    .line 243
    .line 244
    const v2, -0x406a3d71    # -1.17f

    .line 245
    .line 246
    .line 247
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 248
    .line 249
    .line 250
    const v0, -0x3fe3d70a    # -2.44f

    .line 251
    .line 252
    .line 253
    const v2, 0x40870a3d    # 4.22f

    .line 254
    .line 255
    .line 256
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 257
    .line 258
    .line 259
    const v0, 0x3ff5c28f    # 1.92f

    .line 260
    .line 261
    .line 262
    const v2, 0x401c28f6    # 2.44f

    .line 263
    .line 264
    .line 265
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 266
    .line 267
    .line 268
    const v0, -0x435c28f6    # -0.02f

    .line 269
    .line 270
    .line 271
    const v2, 0x3c23d70a    # 0.01f

    .line 272
    .line 273
    .line 274
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 275
    .line 276
    .line 277
    const v17, -0x4270a3d7    # -0.07f

    .line 278
    .line 279
    .line 280
    const v18, 0x3f7d70a4    # 0.99f

    .line 281
    .line 282
    .line 283
    const v13, -0x42dc28f6    # -0.04f

    .line 284
    .line 285
    .line 286
    const v14, 0x3ea8f5c3    # 0.33f

    .line 287
    .line 288
    .line 289
    const v15, -0x4270a3d7    # -0.07f

    .line 290
    .line 291
    .line 292
    const v16, 0x3f266666    # 0.65f

    .line 293
    .line 294
    .line 295
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 296
    .line 297
    .line 298
    const v17, 0x3da3d70a    # 0.08f

    .line 299
    .line 300
    .line 301
    const v18, 0x3f8147ae    # 1.01f

    .line 302
    .line 303
    .line 304
    const/4 v13, 0x0

    .line 305
    const v14, 0x3eae147b    # 0.34f

    .line 306
    .line 307
    .line 308
    const v15, 0x3cf5c28f    # 0.03f

    .line 309
    .line 310
    .line 311
    const v16, 0x3f2e147b    # 0.68f

    .line 312
    .line 313
    .line 314
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 315
    .line 316
    .line 317
    const v2, -0x43dc28f6    # -0.01f

    .line 318
    .line 319
    .line 320
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 321
    .line 322
    .line 323
    const v0, -0x3ff9999a    # -2.1f

    .line 324
    .line 325
    .line 326
    const v2, 0x3fd33333    # 1.65f

    .line 327
    .line 328
    .line 329
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 330
    .line 331
    .line 332
    const v0, 0x3e851eb8    # 0.26f

    .line 333
    .line 334
    .line 335
    const v2, -0x41570a3d    # -0.33f

    .line 336
    .line 337
    .line 338
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 339
    .line 340
    .line 341
    const v0, 0x40866666    # 4.2f

    .line 342
    .line 343
    .line 344
    const v2, 0x401b851f    # 2.43f

    .line 345
    .line 346
    .line 347
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 348
    .line 349
    .line 350
    const v0, -0x406ccccd    # -1.15f

    .line 351
    .line 352
    .line 353
    const v2, 0x403851ec    # 2.88f

    .line 354
    .line 355
    .line 356
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 357
    .line 358
    .line 359
    const v0, -0x42dc28f6    # -0.04f

    .line 360
    .line 361
    .line 362
    const v2, -0x435c28f6    # -0.02f

    .line 363
    .line 364
    .line 365
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 366
    .line 367
    .line 368
    const v17, 0x3fdd70a4    # 1.73f

    .line 369
    .line 370
    .line 371
    const v13, 0x3f07ae14    # 0.53f

    .line 372
    .line 373
    .line 374
    const v14, 0x3ed1eb85    # 0.41f

    .line 375
    .line 376
    .line 377
    const v15, 0x3f8ccccd    # 1.1f

    .line 378
    .line 379
    .line 380
    const/high16 v16, 0x3f400000    # 0.75f

    .line 381
    .line 382
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 383
    .line 384
    .line 385
    const v0, -0x430a3d71    # -0.03f

    .line 386
    .line 387
    .line 388
    invoke-virtual {v12, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->horizontalLineToRelative(F)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 389
    .line 390
    .line 391
    const v0, 0x411947ae    # 9.58f

    .line 392
    .line 393
    .line 394
    const/high16 v2, 0x41b00000    # 22.0f

    .line 395
    .line 396
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineTo(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 397
    .line 398
    .line 399
    const v0, 0x409b3333    # 4.85f

    .line 400
    .line 401
    .line 402
    invoke-virtual {v12, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->horizontalLineToRelative(F)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 403
    .line 404
    .line 405
    const v0, 0x3d75c28f    # 0.06f

    .line 406
    .line 407
    .line 408
    const v2, -0x4128f5c3    # -0.42f

    .line 409
    .line 410
    .line 411
    const v4, 0x3cf5c28f    # 0.03f

    .line 412
    .line 413
    .line 414
    const v6, -0x41c7ae14    # -0.18f

    .line 415
    .line 416
    .line 417
    invoke-virtual {v12, v4, v6, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 418
    .line 419
    .line 420
    const v0, 0x3ec28f5c    # 0.38f

    .line 421
    .line 422
    .line 423
    const v2, -0x3fd66666    # -2.65f

    .line 424
    .line 425
    .line 426
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 427
    .line 428
    .line 429
    const v0, -0x43dc28f6    # -0.01f

    .line 430
    .line 431
    .line 432
    invoke-virtual {v12, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->horizontalLineToRelative(F)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 433
    .line 434
    .line 435
    const v18, -0x407eb852    # -1.01f

    .line 436
    .line 437
    .line 438
    const v13, 0x3f1eb852    # 0.62f

    .line 439
    .line 440
    .line 441
    const v14, -0x417ae148    # -0.26f

    .line 442
    .line 443
    .line 444
    const v15, 0x3f99999a    # 1.2f

    .line 445
    .line 446
    .line 447
    const v16, -0x40e66666    # -0.6f

    .line 448
    .line 449
    .line 450
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 451
    .line 452
    .line 453
    const v0, 0x3d23d70a    # 0.04f

    .line 454
    .line 455
    .line 456
    const v2, -0x435c28f6    # -0.02f

    .line 457
    .line 458
    .line 459
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 460
    .line 461
    .line 462
    const v0, 0x3f933333    # 1.15f

    .line 463
    .line 464
    .line 465
    const v2, 0x403851ec    # 2.88f

    .line 466
    .line 467
    .line 468
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 469
    .line 470
    .line 471
    const v0, -0x3f79999a    # -4.2f

    .line 472
    .line 473
    .line 474
    const v2, 0x401b851f    # 2.43f

    .line 475
    .line 476
    .line 477
    invoke-virtual {v12, v2, v0}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 478
    .line 479
    .line 480
    const v0, -0x420a3d71    # -0.12f

    .line 481
    .line 482
    .line 483
    const v2, -0x417ae148    # -0.26f

    .line 484
    .line 485
    .line 486
    const v4, -0x41570a3d    # -0.33f

    .line 487
    .line 488
    .line 489
    const v6, -0x41f0a3d7    # -0.14f

    .line 490
    .line 491
    .line 492
    invoke-virtual {v12, v6, v0, v4, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 493
    .line 494
    .line 495
    const v0, -0x3ff8f5c3    # -2.11f

    .line 496
    .line 497
    .line 498
    const v2, -0x402b851f    # -1.66f

    .line 499
    .line 500
    .line 501
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->lineToRelative(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 502
    .line 503
    .line 504
    invoke-virtual {v12}, Landroidx/compose/ui/graphics/vector/PathBuilder;->close()Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 505
    .line 506
    .line 507
    const/high16 v0, 0x41400000    # 12.0f

    .line 508
    .line 509
    const/high16 v2, 0x41780000    # 15.5f

    .line 510
    .line 511
    invoke-virtual {v12, v0, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->moveTo(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 512
    .line 513
    .line 514
    const/high16 v17, -0x3fa00000    # -3.5f

    .line 515
    .line 516
    const/high16 v18, -0x3fa00000    # -3.5f

    .line 517
    .line 518
    const v13, -0x4008f5c3    # -1.93f

    .line 519
    .line 520
    .line 521
    const/4 v14, 0x0

    .line 522
    const/high16 v15, -0x3fa00000    # -3.5f

    .line 523
    .line 524
    const v16, -0x40370a3d    # -1.57f

    .line 525
    .line 526
    .line 527
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/ui/graphics/vector/PathBuilder;->curveToRelative(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 528
    .line 529
    .line 530
    const v0, 0x3fc8f5c3    # 1.57f

    .line 531
    .line 532
    .line 533
    const/high16 v2, -0x3fa00000    # -3.5f

    .line 534
    .line 535
    const/high16 v4, 0x40600000    # 3.5f

    .line 536
    .line 537
    invoke-virtual {v12, v0, v2, v4, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 538
    .line 539
    .line 540
    const/high16 v2, 0x40600000    # 3.5f

    .line 541
    .line 542
    invoke-virtual {v12, v2, v0, v2, v2}, Landroidx/compose/ui/graphics/vector/PathBuilder;->reflectiveCurveToRelative(FFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;

    .line 543
    .line 544
    .line 545
    const v0, -0x40370a3d    # -1.57f

    .line 546
    .line 547
    .line 548
    const/high16 v2, -0x3fa00000    # -3.5f

    .line 549
    .line 550
    invoke-static {v12, v0, v4, v2, v4}, Lcom/google/android/gms/ads/internal/client/a;->l(Landroidx/compose/ui/graphics/vector/PathBuilder;FFFF)Ljava/util/List;

    .line 551
    .line 552
    .line 553
    move-result-object v2

    .line 554
    const/16 v16, 0x3800

    .line 555
    .line 556
    const/16 v17, 0x0

    .line 557
    .line 558
    const/high16 v6, 0x3f800000    # 1.0f

    .line 559
    .line 560
    const/high16 v8, 0x3f800000    # 1.0f

    .line 561
    .line 562
    const/4 v7, 0x0

    .line 563
    const/high16 v9, 0x3f800000    # 1.0f

    .line 564
    .line 565
    const/high16 v12, 0x3f800000    # 1.0f

    .line 566
    .line 567
    const/4 v13, 0x0

    .line 568
    const/4 v15, 0x0

    .line 569
    const-string v4, ""

    .line 570
    .line 571
    invoke-static/range {v1 .. v17}, Landroidx/compose/ui/graphics/vector/ImageVector$Builder;->addPath-oIyEayM$default(Landroidx/compose/ui/graphics/vector/ImageVector$Builder;Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Brush;FFIIFFFFILjava/lang/Object;)Landroidx/compose/ui/graphics/vector/ImageVector$Builder;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/vector/ImageVector$Builder;->build()Landroidx/compose/ui/graphics/vector/ImageVector;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    sput-object v0, Landroidx/compose/material/icons/sharp/SettingsKt;->_settings:Landroidx/compose/ui/graphics/vector/ImageVector;

    .line 580
    .line 581
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 582
    .line 583
    .line 584
    return-object v0
.end method
