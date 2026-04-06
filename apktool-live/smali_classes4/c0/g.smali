.class public abstract Lc0/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Ld0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "ty"

    .line 2
    .line 3
    const-string v1, "d"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Ld0/c;->m([Ljava/lang/String;)Ld0/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lc0/g;->a:Ld0/c;

    .line 14
    .line 15
    return-void
.end method

.method public static a(Ld0/e;Lr/i;)Lz/c;
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/16 v2, 0x64

    .line 6
    .line 7
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0}, Ld0/e;->b()V

    .line 12
    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    move v4, v3

    .line 16
    :goto_0
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    const/4 v6, 0x1

    .line 21
    const/4 v7, 0x0

    .line 22
    if-eqz v5, :cond_2

    .line 23
    .line 24
    sget-object v5, Lc0/g;->a:Ld0/c;

    .line 25
    .line 26
    invoke-virtual {v0, v5}, Ld0/e;->l(Ld0/c;)I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_1

    .line 31
    .line 32
    if-eq v5, v6, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move-object v5, v7

    .line 52
    :goto_1
    if-nez v5, :cond_3

    .line 53
    .line 54
    return-object v7

    .line 55
    :cond_3
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    const/4 v10, 0x5

    .line 60
    const/4 v11, 0x4

    .line 61
    const/4 v12, 0x3

    .line 62
    const/4 v13, 0x0

    .line 63
    sparse-switch v8, :sswitch_data_0

    .line 64
    .line 65
    .line 66
    :goto_2
    const/4 v8, -0x1

    .line 67
    goto/16 :goto_3

    .line 68
    .line 69
    :sswitch_0
    const-string v8, "tr"

    .line 70
    .line 71
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-nez v8, :cond_4

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    const/16 v8, 0xd

    .line 79
    .line 80
    goto/16 :goto_3

    .line 81
    .line 82
    :sswitch_1
    const-string v8, "tm"

    .line 83
    .line 84
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    if-nez v8, :cond_5

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    const/16 v8, 0xc

    .line 92
    .line 93
    goto/16 :goto_3

    .line 94
    .line 95
    :sswitch_2
    const-string v8, "st"

    .line 96
    .line 97
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    if-nez v8, :cond_6

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_6
    const/16 v8, 0xb

    .line 105
    .line 106
    goto/16 :goto_3

    .line 107
    .line 108
    :sswitch_3
    const-string v8, "sr"

    .line 109
    .line 110
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    if-nez v8, :cond_7

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_7
    const/16 v8, 0xa

    .line 118
    .line 119
    goto/16 :goto_3

    .line 120
    .line 121
    :sswitch_4
    const-string v8, "sh"

    .line 122
    .line 123
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    if-nez v8, :cond_8

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_8
    const/16 v8, 0x9

    .line 131
    .line 132
    goto/16 :goto_3

    .line 133
    .line 134
    :sswitch_5
    const-string v8, "rp"

    .line 135
    .line 136
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v8

    .line 140
    if-nez v8, :cond_9

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_9
    const/16 v8, 0x8

    .line 144
    .line 145
    goto/16 :goto_3

    .line 146
    .line 147
    :sswitch_6
    const-string v8, "rd"

    .line 148
    .line 149
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    if-nez v8, :cond_a

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_a
    const/4 v8, 0x7

    .line 157
    goto :goto_3

    .line 158
    :sswitch_7
    const-string v8, "rc"

    .line 159
    .line 160
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    if-nez v8, :cond_b

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_b
    const/4 v8, 0x6

    .line 168
    goto :goto_3

    .line 169
    :sswitch_8
    const-string v8, "mm"

    .line 170
    .line 171
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    if-nez v8, :cond_c

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_c
    move v8, v10

    .line 179
    goto :goto_3

    .line 180
    :sswitch_9
    const-string v8, "gs"

    .line 181
    .line 182
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v8

    .line 186
    if-nez v8, :cond_d

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_d
    move v8, v11

    .line 190
    goto :goto_3

    .line 191
    :sswitch_a
    const-string v8, "gr"

    .line 192
    .line 193
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v8

    .line 197
    if-nez v8, :cond_e

    .line 198
    .line 199
    goto/16 :goto_2

    .line 200
    .line 201
    :cond_e
    move v8, v12

    .line 202
    goto :goto_3

    .line 203
    :sswitch_b
    const-string v8, "gf"

    .line 204
    .line 205
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v8

    .line 209
    if-nez v8, :cond_f

    .line 210
    .line 211
    goto/16 :goto_2

    .line 212
    .line 213
    :cond_f
    move v8, v3

    .line 214
    goto :goto_3

    .line 215
    :sswitch_c
    const-string v8, "fl"

    .line 216
    .line 217
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v8

    .line 221
    if-nez v8, :cond_10

    .line 222
    .line 223
    goto/16 :goto_2

    .line 224
    .line 225
    :cond_10
    move v8, v6

    .line 226
    goto :goto_3

    .line 227
    :sswitch_d
    const-string v8, "el"

    .line 228
    .line 229
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v8

    .line 233
    if-nez v8, :cond_11

    .line 234
    .line 235
    goto/16 :goto_2

    .line 236
    .line 237
    :cond_11
    move v8, v13

    .line 238
    :goto_3
    const-string v14, "o"

    .line 239
    .line 240
    const-string v15, "g"

    .line 241
    .line 242
    const-string v7, "d"

    .line 243
    .line 244
    const/high16 v9, 0x3f800000    # 1.0f

    .line 245
    .line 246
    sget-object v18, Lz/g;->k:Lz/g;

    .line 247
    .line 248
    sget-object v19, Lz/g;->j:Lz/g;

    .line 249
    .line 250
    const/16 v20, 0x0

    .line 251
    .line 252
    packed-switch v8, :pswitch_data_0

    .line 253
    .line 254
    .line 255
    const-string v1, "Unknown shape type "

    .line 256
    .line 257
    invoke-virtual {v1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-static {v1}, Le0/e;->b(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    :goto_4
    const/4 v7, 0x0

    .line 265
    goto/16 :goto_25

    .line 266
    .line 267
    :pswitch_0
    invoke-static/range {p0 .. p1}, Lc0/c;->c(Ld0/e;Lr/i;)Ly/n;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    goto/16 :goto_25

    .line 272
    .line 273
    :pswitch_1
    sget-object v2, Lc0/e0;->a:Ld0/c;

    .line 274
    .line 275
    move/from16 v23, v13

    .line 276
    .line 277
    const/16 v18, 0x0

    .line 278
    .line 279
    const/16 v19, 0x0

    .line 280
    .line 281
    const/16 v20, 0x0

    .line 282
    .line 283
    const/16 v21, 0x0

    .line 284
    .line 285
    const/16 v22, 0x0

    .line 286
    .line 287
    :goto_5
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    if-eqz v2, :cond_1a

    .line 292
    .line 293
    sget-object v2, Lc0/e0;->a:Ld0/c;

    .line 294
    .line 295
    invoke-virtual {v0, v2}, Ld0/e;->l(Ld0/c;)I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-eqz v2, :cond_19

    .line 300
    .line 301
    if-eq v2, v6, :cond_18

    .line 302
    .line 303
    if-eq v2, v3, :cond_17

    .line 304
    .line 305
    if-eq v2, v12, :cond_16

    .line 306
    .line 307
    if-eq v2, v11, :cond_13

    .line 308
    .line 309
    if-eq v2, v10, :cond_12

    .line 310
    .line 311
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 312
    .line 313
    .line 314
    goto :goto_5

    .line 315
    :cond_12
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 316
    .line 317
    .line 318
    move-result v23

    .line 319
    goto :goto_5

    .line 320
    :cond_13
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    if-eq v2, v6, :cond_15

    .line 325
    .line 326
    if-ne v2, v3, :cond_14

    .line 327
    .line 328
    sget-object v2, Lz/y;->k:Lz/y;

    .line 329
    .line 330
    :goto_6
    move-object/from16 v19, v2

    .line 331
    .line 332
    goto :goto_5

    .line 333
    :cond_14
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 334
    .line 335
    const-string v1, "Unknown trim path type "

    .line 336
    .line 337
    invoke-static {v2, v1}, La5/a;->h(ILjava/lang/String;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    throw v0

    .line 345
    :cond_15
    sget-object v2, Lz/y;->j:Lz/y;

    .line 346
    .line 347
    goto :goto_6

    .line 348
    :cond_16
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v18

    .line 352
    goto :goto_5

    .line 353
    :cond_17
    invoke-static {v0, v1, v13}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 354
    .line 355
    .line 356
    move-result-object v22

    .line 357
    goto :goto_5

    .line 358
    :cond_18
    invoke-static {v0, v1, v13}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 359
    .line 360
    .line 361
    move-result-object v21

    .line 362
    goto :goto_5

    .line 363
    :cond_19
    invoke-static {v0, v1, v13}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 364
    .line 365
    .line 366
    move-result-object v20

    .line 367
    goto :goto_5

    .line 368
    :cond_1a
    new-instance v17, Lz/z;

    .line 369
    .line 370
    invoke-direct/range {v17 .. v23}, Lz/z;-><init>(Ljava/lang/String;Lz/y;Ly/b;Ly/b;Ly/b;Z)V

    .line 371
    .line 372
    .line 373
    :goto_7
    move-object/from16 v7, v17

    .line 374
    .line 375
    goto/16 :goto_25

    .line 376
    .line 377
    :pswitch_2
    sget-object v4, Lc0/d0;->a:Ld0/c;

    .line 378
    .line 379
    new-instance v4, Ljava/util/ArrayList;

    .line 380
    .line 381
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 382
    .line 383
    .line 384
    move/from16 v31, v13

    .line 385
    .line 386
    move/from16 v30, v20

    .line 387
    .line 388
    const/4 v5, 0x0

    .line 389
    const/4 v8, 0x0

    .line 390
    const/4 v9, 0x0

    .line 391
    const/16 v22, 0x0

    .line 392
    .line 393
    const/16 v23, 0x0

    .line 394
    .line 395
    const/16 v25, 0x0

    .line 396
    .line 397
    const/16 v27, 0x0

    .line 398
    .line 399
    :cond_1b
    :goto_8
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 400
    .line 401
    .line 402
    move-result v10

    .line 403
    if-eqz v10, :cond_23

    .line 404
    .line 405
    sget-object v10, Lc0/d0;->a:Ld0/c;

    .line 406
    .line 407
    invoke-virtual {v0, v10}, Ld0/e;->l(Ld0/c;)I

    .line 408
    .line 409
    .line 410
    move-result v10

    .line 411
    packed-switch v10, :pswitch_data_1

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 415
    .line 416
    .line 417
    goto :goto_8

    .line 418
    :pswitch_3
    invoke-virtual {v0}, Ld0/e;->a()V

    .line 419
    .line 420
    .line 421
    :goto_9
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 422
    .line 423
    .line 424
    move-result v10

    .line 425
    if-eqz v10, :cond_22

    .line 426
    .line 427
    invoke-virtual {v0}, Ld0/e;->b()V

    .line 428
    .line 429
    .line 430
    const/4 v10, 0x0

    .line 431
    const/4 v11, 0x0

    .line 432
    :goto_a
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 433
    .line 434
    .line 435
    move-result v12

    .line 436
    if-eqz v12, :cond_1e

    .line 437
    .line 438
    sget-object v12, Lc0/d0;->b:Ld0/c;

    .line 439
    .line 440
    invoke-virtual {v0, v12}, Ld0/e;->l(Ld0/c;)I

    .line 441
    .line 442
    .line 443
    move-result v12

    .line 444
    if-eqz v12, :cond_1d

    .line 445
    .line 446
    if-eq v12, v6, :cond_1c

    .line 447
    .line 448
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 452
    .line 453
    .line 454
    goto :goto_a

    .line 455
    :cond_1c
    invoke-static {v0, v1, v6}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 456
    .line 457
    .line 458
    move-result-object v11

    .line 459
    goto :goto_a

    .line 460
    :cond_1d
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v10

    .line 464
    goto :goto_a

    .line 465
    :cond_1e
    invoke-virtual {v0}, Ld0/e;->d()V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 469
    .line 470
    .line 471
    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    .line 472
    .line 473
    .line 474
    move-result v12

    .line 475
    sparse-switch v12, :sswitch_data_1

    .line 476
    .line 477
    .line 478
    :goto_b
    const/4 v10, -0x1

    .line 479
    goto :goto_c

    .line 480
    :sswitch_e
    invoke-virtual {v10, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v10

    .line 484
    if-nez v10, :cond_1f

    .line 485
    .line 486
    goto :goto_b

    .line 487
    :cond_1f
    move v10, v3

    .line 488
    goto :goto_c

    .line 489
    :sswitch_f
    invoke-virtual {v10, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v10

    .line 493
    if-nez v10, :cond_20

    .line 494
    .line 495
    goto :goto_b

    .line 496
    :cond_20
    move v10, v6

    .line 497
    goto :goto_c

    .line 498
    :sswitch_10
    invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v10

    .line 502
    if-nez v10, :cond_21

    .line 503
    .line 504
    goto :goto_b

    .line 505
    :cond_21
    move v10, v13

    .line 506
    :goto_c
    packed-switch v10, :pswitch_data_2

    .line 507
    .line 508
    .line 509
    goto :goto_9

    .line 510
    :pswitch_4
    move-object/from16 v23, v11

    .line 511
    .line 512
    goto :goto_9

    .line 513
    :pswitch_5
    iput-boolean v6, v1, Lr/i;->o:Z

    .line 514
    .line 515
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    goto :goto_9

    .line 519
    :cond_22
    invoke-virtual {v0}, Ld0/e;->c()V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 523
    .line 524
    .line 525
    move-result v10

    .line 526
    if-ne v10, v6, :cond_1b

    .line 527
    .line 528
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v10

    .line 532
    check-cast v10, Ly/b;

    .line 533
    .line 534
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 535
    .line 536
    .line 537
    goto/16 :goto_8

    .line 538
    .line 539
    :pswitch_6
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 540
    .line 541
    .line 542
    move-result v31

    .line 543
    goto/16 :goto_8

    .line 544
    .line 545
    :pswitch_7
    invoke-virtual {v0}, Ld0/e;->g()D

    .line 546
    .line 547
    .line 548
    move-result-wide v10

    .line 549
    double-to-float v10, v10

    .line 550
    move/from16 v30, v10

    .line 551
    .line 552
    goto/16 :goto_8

    .line 553
    .line 554
    :pswitch_8
    invoke-static {}, Lz/w;->values()[Lz/w;

    .line 555
    .line 556
    .line 557
    move-result-object v9

    .line 558
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 559
    .line 560
    .line 561
    move-result v10

    .line 562
    sub-int/2addr v10, v6

    .line 563
    aget-object v9, v9, v10

    .line 564
    .line 565
    goto/16 :goto_8

    .line 566
    .line 567
    :pswitch_9
    invoke-static {}, Lz/v;->values()[Lz/v;

    .line 568
    .line 569
    .line 570
    move-result-object v8

    .line 571
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 572
    .line 573
    .line 574
    move-result v10

    .line 575
    sub-int/2addr v10, v6

    .line 576
    aget-object v8, v8, v10

    .line 577
    .line 578
    goto/16 :goto_8

    .line 579
    .line 580
    :pswitch_a
    invoke-static/range {p0 .. p1}, Lea/f0;->O(Ld0/d;Lr/i;)Ly/d;

    .line 581
    .line 582
    .line 583
    move-result-object v5

    .line 584
    goto/16 :goto_8

    .line 585
    .line 586
    :pswitch_b
    invoke-static {v0, v1, v6}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 587
    .line 588
    .line 589
    move-result-object v27

    .line 590
    goto/16 :goto_8

    .line 591
    .line 592
    :pswitch_c
    invoke-static/range {p0 .. p1}, Lea/f0;->M(Ld0/e;Lr/i;)Ly/a;

    .line 593
    .line 594
    .line 595
    move-result-object v25

    .line 596
    goto/16 :goto_8

    .line 597
    .line 598
    :pswitch_d
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v22

    .line 602
    goto/16 :goto_8

    .line 603
    .line 604
    :cond_23
    if-nez v5, :cond_24

    .line 605
    .line 606
    new-instance v5, Ly/d;

    .line 607
    .line 608
    new-instance v1, Lf0/a;

    .line 609
    .line 610
    invoke-direct {v1, v2}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 611
    .line 612
    .line 613
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 614
    .line 615
    .line 616
    move-result-object v1

    .line 617
    invoke-direct {v5, v1}, Ly/d;-><init>(Ljava/util/List;)V

    .line 618
    .line 619
    .line 620
    :cond_24
    move-object/from16 v26, v5

    .line 621
    .line 622
    if-nez v8, :cond_25

    .line 623
    .line 624
    sget-object v8, Lz/v;->j:Lz/v;

    .line 625
    .line 626
    :cond_25
    move-object/from16 v28, v8

    .line 627
    .line 628
    if-nez v9, :cond_26

    .line 629
    .line 630
    sget-object v9, Lz/w;->j:Lz/w;

    .line 631
    .line 632
    :cond_26
    move-object/from16 v29, v9

    .line 633
    .line 634
    new-instance v21, Lz/x;

    .line 635
    .line 636
    move-object/from16 v24, v4

    .line 637
    .line 638
    invoke-direct/range {v21 .. v31}, Lz/x;-><init>(Ljava/lang/String;Ly/b;Ljava/util/List;Ly/a;Ly/d;Ly/b;Lz/v;Lz/w;FZ)V

    .line 639
    .line 640
    .line 641
    :goto_d
    move-object/from16 v7, v21

    .line 642
    .line 643
    goto/16 :goto_25

    .line 644
    .line 645
    :pswitch_e
    sget-object v2, Lc0/v;->a:Ld0/c;

    .line 646
    .line 647
    if-ne v4, v12, :cond_27

    .line 648
    .line 649
    move v2, v6

    .line 650
    goto :goto_e

    .line 651
    :cond_27
    move v2, v13

    .line 652
    :goto_e
    move/from16 v28, v2

    .line 653
    .line 654
    move/from16 v27, v13

    .line 655
    .line 656
    const/16 v18, 0x0

    .line 657
    .line 658
    const/16 v19, 0x0

    .line 659
    .line 660
    const/16 v20, 0x0

    .line 661
    .line 662
    const/16 v21, 0x0

    .line 663
    .line 664
    const/16 v22, 0x0

    .line 665
    .line 666
    const/16 v23, 0x0

    .line 667
    .line 668
    const/16 v24, 0x0

    .line 669
    .line 670
    const/16 v25, 0x0

    .line 671
    .line 672
    const/16 v26, 0x0

    .line 673
    .line 674
    :goto_f
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 675
    .line 676
    .line 677
    move-result v2

    .line 678
    if-eqz v2, :cond_2b

    .line 679
    .line 680
    sget-object v2, Lc0/v;->a:Ld0/c;

    .line 681
    .line 682
    invoke-virtual {v0, v2}, Ld0/e;->l(Ld0/c;)I

    .line 683
    .line 684
    .line 685
    move-result v2

    .line 686
    packed-switch v2, :pswitch_data_3

    .line 687
    .line 688
    .line 689
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 690
    .line 691
    .line 692
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 693
    .line 694
    .line 695
    goto :goto_f

    .line 696
    :pswitch_f
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 697
    .line 698
    .line 699
    move-result v2

    .line 700
    if-ne v2, v12, :cond_28

    .line 701
    .line 702
    move/from16 v28, v6

    .line 703
    .line 704
    goto :goto_f

    .line 705
    :cond_28
    move/from16 v28, v13

    .line 706
    .line 707
    goto :goto_f

    .line 708
    :pswitch_10
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 709
    .line 710
    .line 711
    move-result v27

    .line 712
    goto :goto_f

    .line 713
    :pswitch_11
    invoke-static {v0, v1, v13}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 714
    .line 715
    .line 716
    move-result-object v25

    .line 717
    goto :goto_f

    .line 718
    :pswitch_12
    invoke-static {v0, v1, v6}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 719
    .line 720
    .line 721
    move-result-object v23

    .line 722
    goto :goto_f

    .line 723
    :pswitch_13
    invoke-static {v0, v1, v13}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 724
    .line 725
    .line 726
    move-result-object v26

    .line 727
    goto :goto_f

    .line 728
    :pswitch_14
    invoke-static {v0, v1, v6}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 729
    .line 730
    .line 731
    move-result-object v24

    .line 732
    goto :goto_f

    .line 733
    :pswitch_15
    invoke-static {v0, v1, v13}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 734
    .line 735
    .line 736
    move-result-object v22

    .line 737
    goto :goto_f

    .line 738
    :pswitch_16
    invoke-static/range {p0 .. p1}, Lc0/a;->b(Ld0/e;Lr/i;)Ly/o;

    .line 739
    .line 740
    .line 741
    move-result-object v21

    .line 742
    goto :goto_f

    .line 743
    :pswitch_17
    invoke-static {v0, v1, v13}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 744
    .line 745
    .line 746
    move-result-object v20

    .line 747
    goto :goto_f

    .line 748
    :pswitch_18
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 749
    .line 750
    .line 751
    move-result v2

    .line 752
    invoke-static {}, Lz/m;->values()[Lz/m;

    .line 753
    .line 754
    .line 755
    move-result-object v3

    .line 756
    array-length v4, v3

    .line 757
    move v5, v13

    .line 758
    :goto_10
    if-ge v5, v4, :cond_2a

    .line 759
    .line 760
    aget-object v7, v3, v5

    .line 761
    .line 762
    iget v8, v7, Lz/m;->j:I

    .line 763
    .line 764
    if-ne v8, v2, :cond_29

    .line 765
    .line 766
    move-object/from16 v19, v7

    .line 767
    .line 768
    goto :goto_f

    .line 769
    :cond_29
    add-int/lit8 v5, v5, 0x1

    .line 770
    .line 771
    goto :goto_10

    .line 772
    :cond_2a
    const/16 v19, 0x0

    .line 773
    .line 774
    goto :goto_f

    .line 775
    :pswitch_19
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 776
    .line 777
    .line 778
    move-result-object v18

    .line 779
    goto :goto_f

    .line 780
    :cond_2b
    new-instance v17, Lz/n;

    .line 781
    .line 782
    invoke-direct/range {v17 .. v28}, Lz/n;-><init>(Ljava/lang/String;Lz/m;Ly/b;Ly/o;Ly/b;Ly/b;Ly/b;Ly/b;Ly/b;ZZ)V

    .line 783
    .line 784
    .line 785
    goto/16 :goto_7

    .line 786
    .line 787
    :pswitch_1a
    sget-object v2, Lc0/c0;->a:Ld0/c;

    .line 788
    .line 789
    move v4, v13

    .line 790
    move v5, v4

    .line 791
    const/4 v2, 0x0

    .line 792
    const/4 v7, 0x0

    .line 793
    :goto_11
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 794
    .line 795
    .line 796
    move-result v8

    .line 797
    if-eqz v8, :cond_30

    .line 798
    .line 799
    sget-object v8, Lc0/c0;->a:Ld0/c;

    .line 800
    .line 801
    invoke-virtual {v0, v8}, Ld0/e;->l(Ld0/c;)I

    .line 802
    .line 803
    .line 804
    move-result v8

    .line 805
    if-eqz v8, :cond_2f

    .line 806
    .line 807
    if-eq v8, v6, :cond_2e

    .line 808
    .line 809
    if-eq v8, v3, :cond_2d

    .line 810
    .line 811
    if-eq v8, v12, :cond_2c

    .line 812
    .line 813
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 814
    .line 815
    .line 816
    goto :goto_11

    .line 817
    :cond_2c
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 818
    .line 819
    .line 820
    move-result v5

    .line 821
    goto :goto_11

    .line 822
    :cond_2d
    new-instance v2, Ly/h;

    .line 823
    .line 824
    invoke-static {}, Le0/l;->c()F

    .line 825
    .line 826
    .line 827
    move-result v8

    .line 828
    sget-object v9, Lc0/z;->a:Lc0/z;

    .line 829
    .line 830
    invoke-static {v0, v1, v8, v9, v13}, Lc0/r;->a(Ld0/d;Lr/i;FLc0/f0;Z)Ljava/util/ArrayList;

    .line 831
    .line 832
    .line 833
    move-result-object v8

    .line 834
    invoke-direct {v2, v8}, Ly/h;-><init>(Ljava/util/List;)V

    .line 835
    .line 836
    .line 837
    goto :goto_11

    .line 838
    :cond_2e
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 839
    .line 840
    .line 841
    move-result v4

    .line 842
    goto :goto_11

    .line 843
    :cond_2f
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 844
    .line 845
    .line 846
    move-result-object v7

    .line 847
    goto :goto_11

    .line 848
    :cond_30
    new-instance v1, Lz/u;

    .line 849
    .line 850
    invoke-direct {v1, v7, v4, v2, v5}, Lz/u;-><init>(Ljava/lang/String;ILy/h;Z)V

    .line 851
    .line 852
    .line 853
    :goto_12
    move-object v7, v1

    .line 854
    goto/16 :goto_25

    .line 855
    .line 856
    :pswitch_1b
    sget-object v2, Lc0/x;->a:Ld0/c;

    .line 857
    .line 858
    move/from16 v22, v13

    .line 859
    .line 860
    const/16 v18, 0x0

    .line 861
    .line 862
    const/16 v19, 0x0

    .line 863
    .line 864
    const/16 v20, 0x0

    .line 865
    .line 866
    const/16 v21, 0x0

    .line 867
    .line 868
    :goto_13
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 869
    .line 870
    .line 871
    move-result v2

    .line 872
    if-eqz v2, :cond_36

    .line 873
    .line 874
    sget-object v2, Lc0/x;->a:Ld0/c;

    .line 875
    .line 876
    invoke-virtual {v0, v2}, Ld0/e;->l(Ld0/c;)I

    .line 877
    .line 878
    .line 879
    move-result v2

    .line 880
    if-eqz v2, :cond_35

    .line 881
    .line 882
    if-eq v2, v6, :cond_34

    .line 883
    .line 884
    if-eq v2, v3, :cond_33

    .line 885
    .line 886
    if-eq v2, v12, :cond_32

    .line 887
    .line 888
    if-eq v2, v11, :cond_31

    .line 889
    .line 890
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 891
    .line 892
    .line 893
    goto :goto_13

    .line 894
    :cond_31
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 895
    .line 896
    .line 897
    move-result v22

    .line 898
    goto :goto_13

    .line 899
    :cond_32
    invoke-static/range {p0 .. p1}, Lc0/c;->c(Ld0/e;Lr/i;)Ly/n;

    .line 900
    .line 901
    .line 902
    move-result-object v21

    .line 903
    goto :goto_13

    .line 904
    :cond_33
    invoke-static {v0, v1, v13}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 905
    .line 906
    .line 907
    move-result-object v20

    .line 908
    goto :goto_13

    .line 909
    :cond_34
    invoke-static {v0, v1, v13}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 910
    .line 911
    .line 912
    move-result-object v19

    .line 913
    goto :goto_13

    .line 914
    :cond_35
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 915
    .line 916
    .line 917
    move-result-object v18

    .line 918
    goto :goto_13

    .line 919
    :cond_36
    new-instance v17, Lz/p;

    .line 920
    .line 921
    invoke-direct/range {v17 .. v22}, Lz/p;-><init>(Ljava/lang/String;Ly/b;Ly/b;Ly/n;Z)V

    .line 922
    .line 923
    .line 924
    goto/16 :goto_7

    .line 925
    .line 926
    :pswitch_1c
    sget-object v2, Lc0/y;->a:Ld0/c;

    .line 927
    .line 928
    const/4 v2, 0x0

    .line 929
    const/4 v4, 0x0

    .line 930
    :goto_14
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 931
    .line 932
    .line 933
    move-result v5

    .line 934
    if-eqz v5, :cond_3a

    .line 935
    .line 936
    sget-object v5, Lc0/y;->a:Ld0/c;

    .line 937
    .line 938
    invoke-virtual {v0, v5}, Ld0/e;->l(Ld0/c;)I

    .line 939
    .line 940
    .line 941
    move-result v5

    .line 942
    if-eqz v5, :cond_39

    .line 943
    .line 944
    if-eq v5, v6, :cond_38

    .line 945
    .line 946
    if-eq v5, v3, :cond_37

    .line 947
    .line 948
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 949
    .line 950
    .line 951
    goto :goto_14

    .line 952
    :cond_37
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 953
    .line 954
    .line 955
    move-result v13

    .line 956
    goto :goto_14

    .line 957
    :cond_38
    invoke-static {v0, v1, v6}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 958
    .line 959
    .line 960
    move-result-object v4

    .line 961
    goto :goto_14

    .line 962
    :cond_39
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v2

    .line 966
    goto :goto_14

    .line 967
    :cond_3a
    if-eqz v13, :cond_3b

    .line 968
    .line 969
    goto/16 :goto_4

    .line 970
    .line 971
    :cond_3b
    new-instance v7, Lz/q;

    .line 972
    .line 973
    invoke-direct {v7, v2, v4}, Lz/q;-><init>(Ljava/lang/String;Ly/o;)V

    .line 974
    .line 975
    .line 976
    goto/16 :goto_25

    .line 977
    .line 978
    :pswitch_1d
    sget-object v2, Lc0/w;->a:Ld0/c;

    .line 979
    .line 980
    move/from16 v22, v13

    .line 981
    .line 982
    const/16 v18, 0x0

    .line 983
    .line 984
    const/16 v19, 0x0

    .line 985
    .line 986
    const/16 v20, 0x0

    .line 987
    .line 988
    const/16 v21, 0x0

    .line 989
    .line 990
    :goto_15
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 991
    .line 992
    .line 993
    move-result v2

    .line 994
    if-eqz v2, :cond_41

    .line 995
    .line 996
    sget-object v2, Lc0/w;->a:Ld0/c;

    .line 997
    .line 998
    invoke-virtual {v0, v2}, Ld0/e;->l(Ld0/c;)I

    .line 999
    .line 1000
    .line 1001
    move-result v2

    .line 1002
    if-eqz v2, :cond_40

    .line 1003
    .line 1004
    if-eq v2, v6, :cond_3f

    .line 1005
    .line 1006
    if-eq v2, v3, :cond_3e

    .line 1007
    .line 1008
    if-eq v2, v12, :cond_3d

    .line 1009
    .line 1010
    if-eq v2, v11, :cond_3c

    .line 1011
    .line 1012
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1013
    .line 1014
    .line 1015
    goto :goto_15

    .line 1016
    :cond_3c
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 1017
    .line 1018
    .line 1019
    move-result v22

    .line 1020
    goto :goto_15

    .line 1021
    :cond_3d
    invoke-static {v0, v1, v6}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v21

    .line 1025
    goto :goto_15

    .line 1026
    :cond_3e
    invoke-static/range {p0 .. p1}, Lea/f0;->Q(Ld0/e;Lr/i;)Ly/f;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v20

    .line 1030
    goto :goto_15

    .line 1031
    :cond_3f
    invoke-static/range {p0 .. p1}, Lc0/a;->b(Ld0/e;Lr/i;)Ly/o;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v19

    .line 1035
    goto :goto_15

    .line 1036
    :cond_40
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v18

    .line 1040
    goto :goto_15

    .line 1041
    :cond_41
    new-instance v17, Lz/o;

    .line 1042
    .line 1043
    invoke-direct/range {v17 .. v22}, Lz/o;-><init>(Ljava/lang/String;Ly/o;Ly/o;Ly/b;Z)V

    .line 1044
    .line 1045
    .line 1046
    goto/16 :goto_7

    .line 1047
    .line 1048
    :pswitch_1e
    sget-object v2, Lc0/u;->a:Ld0/c;

    .line 1049
    .line 1050
    const/4 v2, 0x0

    .line 1051
    const/4 v7, 0x0

    .line 1052
    :goto_16
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1053
    .line 1054
    .line 1055
    move-result v4

    .line 1056
    if-eqz v4, :cond_4a

    .line 1057
    .line 1058
    sget-object v4, Lc0/u;->a:Ld0/c;

    .line 1059
    .line 1060
    invoke-virtual {v0, v4}, Ld0/e;->l(Ld0/c;)I

    .line 1061
    .line 1062
    .line 1063
    move-result v4

    .line 1064
    if-eqz v4, :cond_49

    .line 1065
    .line 1066
    if-eq v4, v6, :cond_43

    .line 1067
    .line 1068
    if-eq v4, v3, :cond_42

    .line 1069
    .line 1070
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 1071
    .line 1072
    .line 1073
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1074
    .line 1075
    .line 1076
    goto :goto_16

    .line 1077
    :cond_42
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 1078
    .line 1079
    .line 1080
    move-result v13

    .line 1081
    goto :goto_16

    .line 1082
    :cond_43
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1083
    .line 1084
    .line 1085
    move-result v2

    .line 1086
    sget-object v4, Lz/k;->j:Lz/k;

    .line 1087
    .line 1088
    if-eq v2, v6, :cond_44

    .line 1089
    .line 1090
    if-eq v2, v3, :cond_48

    .line 1091
    .line 1092
    if-eq v2, v12, :cond_47

    .line 1093
    .line 1094
    if-eq v2, v11, :cond_46

    .line 1095
    .line 1096
    if-eq v2, v10, :cond_45

    .line 1097
    .line 1098
    :cond_44
    move-object v2, v4

    .line 1099
    goto :goto_16

    .line 1100
    :cond_45
    sget-object v2, Lz/k;->n:Lz/k;

    .line 1101
    .line 1102
    goto :goto_16

    .line 1103
    :cond_46
    sget-object v2, Lz/k;->m:Lz/k;

    .line 1104
    .line 1105
    goto :goto_16

    .line 1106
    :cond_47
    sget-object v2, Lz/k;->l:Lz/k;

    .line 1107
    .line 1108
    goto :goto_16

    .line 1109
    :cond_48
    sget-object v2, Lz/k;->k:Lz/k;

    .line 1110
    .line 1111
    goto :goto_16

    .line 1112
    :cond_49
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v7

    .line 1116
    goto :goto_16

    .line 1117
    :cond_4a
    new-instance v3, Lz/l;

    .line 1118
    .line 1119
    invoke-direct {v3, v7, v2, v13}, Lz/l;-><init>(Ljava/lang/String;Lz/k;Z)V

    .line 1120
    .line 1121
    .line 1122
    const-string v2, "Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove()."

    .line 1123
    .line 1124
    invoke-virtual {v1, v2}, Lr/i;->a(Ljava/lang/String;)V

    .line 1125
    .line 1126
    .line 1127
    move-object v7, v3

    .line 1128
    goto/16 :goto_25

    .line 1129
    .line 1130
    :pswitch_1f
    sget-object v3, Lc0/o;->a:Ld0/c;

    .line 1131
    .line 1132
    new-instance v3, Ljava/util/ArrayList;

    .line 1133
    .line 1134
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 1135
    .line 1136
    .line 1137
    move/from16 v34, v13

    .line 1138
    .line 1139
    move/from16 v31, v20

    .line 1140
    .line 1141
    const/4 v4, 0x0

    .line 1142
    const/16 v22, 0x0

    .line 1143
    .line 1144
    const/16 v23, 0x0

    .line 1145
    .line 1146
    const/16 v24, 0x0

    .line 1147
    .line 1148
    const/16 v26, 0x0

    .line 1149
    .line 1150
    const/16 v27, 0x0

    .line 1151
    .line 1152
    const/16 v28, 0x0

    .line 1153
    .line 1154
    const/16 v29, 0x0

    .line 1155
    .line 1156
    const/16 v30, 0x0

    .line 1157
    .line 1158
    const/16 v33, 0x0

    .line 1159
    .line 1160
    :cond_4b
    :goto_17
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1161
    .line 1162
    .line 1163
    move-result v5

    .line 1164
    if-eqz v5, :cond_57

    .line 1165
    .line 1166
    sget-object v5, Lc0/o;->a:Ld0/c;

    .line 1167
    .line 1168
    invoke-virtual {v0, v5}, Ld0/e;->l(Ld0/c;)I

    .line 1169
    .line 1170
    .line 1171
    move-result v5

    .line 1172
    packed-switch v5, :pswitch_data_4

    .line 1173
    .line 1174
    .line 1175
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 1176
    .line 1177
    .line 1178
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1179
    .line 1180
    .line 1181
    goto :goto_17

    .line 1182
    :pswitch_20
    invoke-virtual {v0}, Ld0/e;->a()V

    .line 1183
    .line 1184
    .line 1185
    :cond_4c
    :goto_18
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1186
    .line 1187
    .line 1188
    move-result v5

    .line 1189
    if-eqz v5, :cond_52

    .line 1190
    .line 1191
    invoke-virtual {v0}, Ld0/e;->b()V

    .line 1192
    .line 1193
    .line 1194
    const/4 v5, 0x0

    .line 1195
    const/4 v8, 0x0

    .line 1196
    :goto_19
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1197
    .line 1198
    .line 1199
    move-result v10

    .line 1200
    if-eqz v10, :cond_4f

    .line 1201
    .line 1202
    sget-object v10, Lc0/o;->c:Ld0/c;

    .line 1203
    .line 1204
    invoke-virtual {v0, v10}, Ld0/e;->l(Ld0/c;)I

    .line 1205
    .line 1206
    .line 1207
    move-result v10

    .line 1208
    if-eqz v10, :cond_4e

    .line 1209
    .line 1210
    if-eq v10, v6, :cond_4d

    .line 1211
    .line 1212
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 1213
    .line 1214
    .line 1215
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1216
    .line 1217
    .line 1218
    goto :goto_19

    .line 1219
    :cond_4d
    invoke-static {v0, v1, v6}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v8

    .line 1223
    goto :goto_19

    .line 1224
    :cond_4e
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v5

    .line 1228
    goto :goto_19

    .line 1229
    :cond_4f
    invoke-virtual {v0}, Ld0/e;->d()V

    .line 1230
    .line 1231
    .line 1232
    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1233
    .line 1234
    .line 1235
    move-result v10

    .line 1236
    if-eqz v10, :cond_50

    .line 1237
    .line 1238
    move-object/from16 v33, v8

    .line 1239
    .line 1240
    goto :goto_18

    .line 1241
    :cond_50
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1242
    .line 1243
    .line 1244
    move-result v10

    .line 1245
    if-nez v10, :cond_51

    .line 1246
    .line 1247
    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1248
    .line 1249
    .line 1250
    move-result v5

    .line 1251
    if-eqz v5, :cond_4c

    .line 1252
    .line 1253
    :cond_51
    iput-boolean v6, v1, Lr/i;->o:Z

    .line 1254
    .line 1255
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1256
    .line 1257
    .line 1258
    goto :goto_18

    .line 1259
    :cond_52
    invoke-virtual {v0}, Ld0/e;->c()V

    .line 1260
    .line 1261
    .line 1262
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1263
    .line 1264
    .line 1265
    move-result v5

    .line 1266
    if-ne v5, v6, :cond_4b

    .line 1267
    .line 1268
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1269
    .line 1270
    .line 1271
    move-result-object v5

    .line 1272
    check-cast v5, Ly/b;

    .line 1273
    .line 1274
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1275
    .line 1276
    .line 1277
    goto :goto_17

    .line 1278
    :pswitch_21
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 1279
    .line 1280
    .line 1281
    move-result v34

    .line 1282
    goto :goto_17

    .line 1283
    :pswitch_22
    invoke-virtual {v0}, Ld0/e;->g()D

    .line 1284
    .line 1285
    .line 1286
    move-result-wide v10

    .line 1287
    double-to-float v5, v10

    .line 1288
    move/from16 v31, v5

    .line 1289
    .line 1290
    goto/16 :goto_17

    .line 1291
    .line 1292
    :pswitch_23
    invoke-static {}, Lz/w;->values()[Lz/w;

    .line 1293
    .line 1294
    .line 1295
    move-result-object v5

    .line 1296
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1297
    .line 1298
    .line 1299
    move-result v8

    .line 1300
    sub-int/2addr v8, v6

    .line 1301
    aget-object v30, v5, v8

    .line 1302
    .line 1303
    goto/16 :goto_17

    .line 1304
    .line 1305
    :pswitch_24
    invoke-static {}, Lz/v;->values()[Lz/v;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v5

    .line 1309
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1310
    .line 1311
    .line 1312
    move-result v8

    .line 1313
    sub-int/2addr v8, v6

    .line 1314
    aget-object v29, v5, v8

    .line 1315
    .line 1316
    goto/16 :goto_17

    .line 1317
    .line 1318
    :pswitch_25
    invoke-static {v0, v1, v6}, Lea/f0;->N(Ld0/d;Lr/i;Z)Ly/b;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v28

    .line 1322
    goto/16 :goto_17

    .line 1323
    .line 1324
    :pswitch_26
    invoke-static/range {p0 .. p1}, Lea/f0;->Q(Ld0/e;Lr/i;)Ly/f;

    .line 1325
    .line 1326
    .line 1327
    move-result-object v27

    .line 1328
    goto/16 :goto_17

    .line 1329
    .line 1330
    :pswitch_27
    invoke-static/range {p0 .. p1}, Lea/f0;->Q(Ld0/e;Lr/i;)Ly/f;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v26

    .line 1334
    goto/16 :goto_17

    .line 1335
    .line 1336
    :pswitch_28
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1337
    .line 1338
    .line 1339
    move-result v5

    .line 1340
    if-ne v5, v6, :cond_53

    .line 1341
    .line 1342
    move-object/from16 v23, v19

    .line 1343
    .line 1344
    goto/16 :goto_17

    .line 1345
    .line 1346
    :cond_53
    move-object/from16 v23, v18

    .line 1347
    .line 1348
    goto/16 :goto_17

    .line 1349
    .line 1350
    :pswitch_29
    invoke-static/range {p0 .. p1}, Lea/f0;->O(Ld0/d;Lr/i;)Ly/d;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v4

    .line 1354
    goto/16 :goto_17

    .line 1355
    .line 1356
    :pswitch_2a
    invoke-virtual {v0}, Ld0/e;->b()V

    .line 1357
    .line 1358
    .line 1359
    const/4 v5, -0x1

    .line 1360
    :goto_1a
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1361
    .line 1362
    .line 1363
    move-result v8

    .line 1364
    if-eqz v8, :cond_56

    .line 1365
    .line 1366
    sget-object v8, Lc0/o;->b:Ld0/c;

    .line 1367
    .line 1368
    invoke-virtual {v0, v8}, Ld0/e;->l(Ld0/c;)I

    .line 1369
    .line 1370
    .line 1371
    move-result v8

    .line 1372
    if-eqz v8, :cond_55

    .line 1373
    .line 1374
    if-eq v8, v6, :cond_54

    .line 1375
    .line 1376
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 1377
    .line 1378
    .line 1379
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1380
    .line 1381
    .line 1382
    goto :goto_1a

    .line 1383
    :cond_54
    new-instance v8, Ly/c;

    .line 1384
    .line 1385
    new-instance v10, Lc0/m;

    .line 1386
    .line 1387
    invoke-direct {v10, v5}, Lc0/m;-><init>(I)V

    .line 1388
    .line 1389
    .line 1390
    invoke-static {v0, v1, v9, v10, v13}, Lc0/r;->a(Ld0/d;Lr/i;FLc0/f0;Z)Ljava/util/ArrayList;

    .line 1391
    .line 1392
    .line 1393
    move-result-object v10

    .line 1394
    invoke-direct {v8, v10}, Ly/c;-><init>(Ljava/util/List;)V

    .line 1395
    .line 1396
    .line 1397
    move-object/from16 v24, v8

    .line 1398
    .line 1399
    goto :goto_1a

    .line 1400
    :cond_55
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1401
    .line 1402
    .line 1403
    move-result v5

    .line 1404
    goto :goto_1a

    .line 1405
    :cond_56
    invoke-virtual {v0}, Ld0/e;->d()V

    .line 1406
    .line 1407
    .line 1408
    goto/16 :goto_17

    .line 1409
    .line 1410
    :pswitch_2b
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 1411
    .line 1412
    .line 1413
    move-result-object v22

    .line 1414
    goto/16 :goto_17

    .line 1415
    .line 1416
    :cond_57
    if-nez v4, :cond_58

    .line 1417
    .line 1418
    new-instance v4, Ly/d;

    .line 1419
    .line 1420
    new-instance v1, Lf0/a;

    .line 1421
    .line 1422
    invoke-direct {v1, v2}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 1423
    .line 1424
    .line 1425
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v1

    .line 1429
    invoke-direct {v4, v1}, Ly/d;-><init>(Ljava/util/List;)V

    .line 1430
    .line 1431
    .line 1432
    :cond_58
    move-object/from16 v25, v4

    .line 1433
    .line 1434
    new-instance v21, Lz/f;

    .line 1435
    .line 1436
    move-object/from16 v32, v3

    .line 1437
    .line 1438
    invoke-direct/range {v21 .. v34}, Lz/f;-><init>(Ljava/lang/String;Lz/g;Ly/c;Ly/d;Ly/f;Ly/f;Ly/b;Lz/v;Lz/w;FLjava/util/List;Ly/b;Z)V

    .line 1439
    .line 1440
    .line 1441
    goto/16 :goto_d

    .line 1442
    .line 1443
    :pswitch_2c
    sget-object v2, Lc0/b0;->a:Ld0/c;

    .line 1444
    .line 1445
    new-instance v2, Ljava/util/ArrayList;

    .line 1446
    .line 1447
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1448
    .line 1449
    .line 1450
    const/4 v7, 0x0

    .line 1451
    :goto_1b
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1452
    .line 1453
    .line 1454
    move-result v4

    .line 1455
    if-eqz v4, :cond_5e

    .line 1456
    .line 1457
    sget-object v4, Lc0/b0;->a:Ld0/c;

    .line 1458
    .line 1459
    invoke-virtual {v0, v4}, Ld0/e;->l(Ld0/c;)I

    .line 1460
    .line 1461
    .line 1462
    move-result v4

    .line 1463
    if-eqz v4, :cond_5d

    .line 1464
    .line 1465
    if-eq v4, v6, :cond_5c

    .line 1466
    .line 1467
    if-eq v4, v3, :cond_59

    .line 1468
    .line 1469
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1470
    .line 1471
    .line 1472
    goto :goto_1b

    .line 1473
    :cond_59
    invoke-virtual {v0}, Ld0/e;->a()V

    .line 1474
    .line 1475
    .line 1476
    :cond_5a
    :goto_1c
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1477
    .line 1478
    .line 1479
    move-result v4

    .line 1480
    if-eqz v4, :cond_5b

    .line 1481
    .line 1482
    invoke-static/range {p0 .. p1}, Lc0/g;->a(Ld0/e;Lr/i;)Lz/c;

    .line 1483
    .line 1484
    .line 1485
    move-result-object v4

    .line 1486
    if-eqz v4, :cond_5a

    .line 1487
    .line 1488
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1489
    .line 1490
    .line 1491
    goto :goto_1c

    .line 1492
    :cond_5b
    invoke-virtual {v0}, Ld0/e;->c()V

    .line 1493
    .line 1494
    .line 1495
    goto :goto_1b

    .line 1496
    :cond_5c
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 1497
    .line 1498
    .line 1499
    move-result v13

    .line 1500
    goto :goto_1b

    .line 1501
    :cond_5d
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 1502
    .line 1503
    .line 1504
    move-result-object v7

    .line 1505
    goto :goto_1b

    .line 1506
    :cond_5e
    new-instance v1, Lz/t;

    .line 1507
    .line 1508
    invoke-direct {v1, v7, v2, v13}, Lz/t;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    .line 1509
    .line 1510
    .line 1511
    goto/16 :goto_12

    .line 1512
    .line 1513
    :pswitch_2d
    sget-object v3, Lc0/n;->a:Ld0/c;

    .line 1514
    .line 1515
    sget-object v3, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    .line 1516
    .line 1517
    move-object/from16 v23, v3

    .line 1518
    .line 1519
    move/from16 v30, v13

    .line 1520
    .line 1521
    const/4 v7, 0x0

    .line 1522
    const/16 v21, 0x0

    .line 1523
    .line 1524
    const/16 v22, 0x0

    .line 1525
    .line 1526
    const/16 v24, 0x0

    .line 1527
    .line 1528
    const/16 v26, 0x0

    .line 1529
    .line 1530
    const/16 v27, 0x0

    .line 1531
    .line 1532
    :goto_1d
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1533
    .line 1534
    .line 1535
    move-result v3

    .line 1536
    if-eqz v3, :cond_64

    .line 1537
    .line 1538
    sget-object v3, Lc0/n;->a:Ld0/c;

    .line 1539
    .line 1540
    invoke-virtual {v0, v3}, Ld0/e;->l(Ld0/c;)I

    .line 1541
    .line 1542
    .line 1543
    move-result v3

    .line 1544
    packed-switch v3, :pswitch_data_5

    .line 1545
    .line 1546
    .line 1547
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 1548
    .line 1549
    .line 1550
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1551
    .line 1552
    .line 1553
    goto :goto_1d

    .line 1554
    :pswitch_2e
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 1555
    .line 1556
    .line 1557
    move-result v30

    .line 1558
    goto :goto_1d

    .line 1559
    :pswitch_2f
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1560
    .line 1561
    .line 1562
    move-result v3

    .line 1563
    if-ne v3, v6, :cond_5f

    .line 1564
    .line 1565
    sget-object v3, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    .line 1566
    .line 1567
    :goto_1e
    move-object/from16 v23, v3

    .line 1568
    .line 1569
    goto :goto_1d

    .line 1570
    :cond_5f
    sget-object v3, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    .line 1571
    .line 1572
    goto :goto_1e

    .line 1573
    :pswitch_30
    invoke-static/range {p0 .. p1}, Lea/f0;->Q(Ld0/e;Lr/i;)Ly/f;

    .line 1574
    .line 1575
    .line 1576
    move-result-object v27

    .line 1577
    goto :goto_1d

    .line 1578
    :pswitch_31
    invoke-static/range {p0 .. p1}, Lea/f0;->Q(Ld0/e;Lr/i;)Ly/f;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v26

    .line 1582
    goto :goto_1d

    .line 1583
    :pswitch_32
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1584
    .line 1585
    .line 1586
    move-result v3

    .line 1587
    if-ne v3, v6, :cond_60

    .line 1588
    .line 1589
    move-object/from16 v22, v19

    .line 1590
    .line 1591
    goto :goto_1d

    .line 1592
    :cond_60
    move-object/from16 v22, v18

    .line 1593
    .line 1594
    goto :goto_1d

    .line 1595
    :pswitch_33
    invoke-static/range {p0 .. p1}, Lea/f0;->O(Ld0/d;Lr/i;)Ly/d;

    .line 1596
    .line 1597
    .line 1598
    move-result-object v7

    .line 1599
    goto :goto_1d

    .line 1600
    :pswitch_34
    invoke-virtual {v0}, Ld0/e;->b()V

    .line 1601
    .line 1602
    .line 1603
    const/4 v3, -0x1

    .line 1604
    :goto_1f
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1605
    .line 1606
    .line 1607
    move-result v4

    .line 1608
    if-eqz v4, :cond_63

    .line 1609
    .line 1610
    sget-object v4, Lc0/n;->b:Ld0/c;

    .line 1611
    .line 1612
    invoke-virtual {v0, v4}, Ld0/e;->l(Ld0/c;)I

    .line 1613
    .line 1614
    .line 1615
    move-result v4

    .line 1616
    if-eqz v4, :cond_62

    .line 1617
    .line 1618
    if-eq v4, v6, :cond_61

    .line 1619
    .line 1620
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 1621
    .line 1622
    .line 1623
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1624
    .line 1625
    .line 1626
    goto :goto_1f

    .line 1627
    :cond_61
    new-instance v4, Ly/c;

    .line 1628
    .line 1629
    new-instance v5, Lc0/m;

    .line 1630
    .line 1631
    invoke-direct {v5, v3}, Lc0/m;-><init>(I)V

    .line 1632
    .line 1633
    .line 1634
    invoke-static {v0, v1, v9, v5, v13}, Lc0/r;->a(Ld0/d;Lr/i;FLc0/f0;Z)Ljava/util/ArrayList;

    .line 1635
    .line 1636
    .line 1637
    move-result-object v5

    .line 1638
    invoke-direct {v4, v5}, Ly/c;-><init>(Ljava/util/List;)V

    .line 1639
    .line 1640
    .line 1641
    move-object/from16 v24, v4

    .line 1642
    .line 1643
    goto :goto_1f

    .line 1644
    :cond_62
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1645
    .line 1646
    .line 1647
    move-result v3

    .line 1648
    goto :goto_1f

    .line 1649
    :cond_63
    invoke-virtual {v0}, Ld0/e;->d()V

    .line 1650
    .line 1651
    .line 1652
    goto :goto_1d

    .line 1653
    :pswitch_35
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 1654
    .line 1655
    .line 1656
    move-result-object v21

    .line 1657
    goto :goto_1d

    .line 1658
    :cond_64
    if-nez v7, :cond_65

    .line 1659
    .line 1660
    new-instance v7, Ly/d;

    .line 1661
    .line 1662
    new-instance v1, Lf0/a;

    .line 1663
    .line 1664
    invoke-direct {v1, v2}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 1665
    .line 1666
    .line 1667
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 1668
    .line 1669
    .line 1670
    move-result-object v1

    .line 1671
    invoke-direct {v7, v1}, Ly/d;-><init>(Ljava/util/List;)V

    .line 1672
    .line 1673
    .line 1674
    :cond_65
    move-object/from16 v25, v7

    .line 1675
    .line 1676
    new-instance v20, Lz/e;

    .line 1677
    .line 1678
    const/16 v28, 0x0

    .line 1679
    .line 1680
    const/16 v29, 0x0

    .line 1681
    .line 1682
    invoke-direct/range {v20 .. v30}, Lz/e;-><init>(Ljava/lang/String;Lz/g;Landroid/graphics/Path$FillType;Ly/c;Ly/d;Ly/f;Ly/f;Ly/b;Ly/b;Z)V

    .line 1683
    .line 1684
    .line 1685
    move-object/from16 v7, v20

    .line 1686
    .line 1687
    goto/16 :goto_25

    .line 1688
    .line 1689
    :pswitch_36
    sget-object v4, Lc0/a0;->a:Ld0/c;

    .line 1690
    .line 1691
    move v4, v6

    .line 1692
    move v15, v13

    .line 1693
    move/from16 v19, v15

    .line 1694
    .line 1695
    const/4 v7, 0x0

    .line 1696
    const/4 v14, 0x0

    .line 1697
    const/16 v17, 0x0

    .line 1698
    .line 1699
    :goto_20
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1700
    .line 1701
    .line 1702
    move-result v5

    .line 1703
    if-eqz v5, :cond_6c

    .line 1704
    .line 1705
    sget-object v5, Lc0/a0;->a:Ld0/c;

    .line 1706
    .line 1707
    invoke-virtual {v0, v5}, Ld0/e;->l(Ld0/c;)I

    .line 1708
    .line 1709
    .line 1710
    move-result v5

    .line 1711
    if-eqz v5, :cond_6b

    .line 1712
    .line 1713
    if-eq v5, v6, :cond_6a

    .line 1714
    .line 1715
    if-eq v5, v3, :cond_69

    .line 1716
    .line 1717
    if-eq v5, v12, :cond_68

    .line 1718
    .line 1719
    if-eq v5, v11, :cond_67

    .line 1720
    .line 1721
    if-eq v5, v10, :cond_66

    .line 1722
    .line 1723
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 1724
    .line 1725
    .line 1726
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1727
    .line 1728
    .line 1729
    goto :goto_20

    .line 1730
    :cond_66
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 1731
    .line 1732
    .line 1733
    move-result v19

    .line 1734
    goto :goto_20

    .line 1735
    :cond_67
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1736
    .line 1737
    .line 1738
    move-result v4

    .line 1739
    goto :goto_20

    .line 1740
    :cond_68
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 1741
    .line 1742
    .line 1743
    move-result v15

    .line 1744
    goto :goto_20

    .line 1745
    :cond_69
    invoke-static/range {p0 .. p1}, Lea/f0;->O(Ld0/d;Lr/i;)Ly/d;

    .line 1746
    .line 1747
    .line 1748
    move-result-object v7

    .line 1749
    goto :goto_20

    .line 1750
    :cond_6a
    invoke-static/range {p0 .. p1}, Lea/f0;->M(Ld0/e;Lr/i;)Ly/a;

    .line 1751
    .line 1752
    .line 1753
    move-result-object v17

    .line 1754
    goto :goto_20

    .line 1755
    :cond_6b
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 1756
    .line 1757
    .line 1758
    move-result-object v14

    .line 1759
    goto :goto_20

    .line 1760
    :cond_6c
    if-nez v7, :cond_6d

    .line 1761
    .line 1762
    new-instance v7, Ly/d;

    .line 1763
    .line 1764
    new-instance v1, Lf0/a;

    .line 1765
    .line 1766
    invoke-direct {v1, v2}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 1767
    .line 1768
    .line 1769
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v1

    .line 1773
    invoke-direct {v7, v1}, Ly/d;-><init>(Ljava/util/List;)V

    .line 1774
    .line 1775
    .line 1776
    :cond_6d
    move-object/from16 v18, v7

    .line 1777
    .line 1778
    if-ne v4, v6, :cond_6e

    .line 1779
    .line 1780
    sget-object v1, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    .line 1781
    .line 1782
    :goto_21
    move-object/from16 v16, v1

    .line 1783
    .line 1784
    goto :goto_22

    .line 1785
    :cond_6e
    sget-object v1, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    .line 1786
    .line 1787
    goto :goto_21

    .line 1788
    :goto_22
    new-instance v13, Lz/s;

    .line 1789
    .line 1790
    invoke-direct/range {v13 .. v19}, Lz/s;-><init>(Ljava/lang/String;ZLandroid/graphics/Path$FillType;Ly/a;Ly/d;Z)V

    .line 1791
    .line 1792
    .line 1793
    move-object v7, v13

    .line 1794
    goto :goto_25

    .line 1795
    :pswitch_37
    sget-object v2, Lc0/e;->a:Ld0/c;

    .line 1796
    .line 1797
    if-ne v4, v12, :cond_6f

    .line 1798
    .line 1799
    move v2, v6

    .line 1800
    goto :goto_23

    .line 1801
    :cond_6f
    move v2, v13

    .line 1802
    :goto_23
    move/from16 v21, v2

    .line 1803
    .line 1804
    move/from16 v22, v13

    .line 1805
    .line 1806
    const/16 v18, 0x0

    .line 1807
    .line 1808
    const/16 v19, 0x0

    .line 1809
    .line 1810
    const/16 v20, 0x0

    .line 1811
    .line 1812
    :goto_24
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1813
    .line 1814
    .line 1815
    move-result v2

    .line 1816
    if-eqz v2, :cond_76

    .line 1817
    .line 1818
    sget-object v2, Lc0/e;->a:Ld0/c;

    .line 1819
    .line 1820
    invoke-virtual {v0, v2}, Ld0/e;->l(Ld0/c;)I

    .line 1821
    .line 1822
    .line 1823
    move-result v2

    .line 1824
    if-eqz v2, :cond_75

    .line 1825
    .line 1826
    if-eq v2, v6, :cond_74

    .line 1827
    .line 1828
    if-eq v2, v3, :cond_73

    .line 1829
    .line 1830
    if-eq v2, v12, :cond_72

    .line 1831
    .line 1832
    if-eq v2, v11, :cond_70

    .line 1833
    .line 1834
    invoke-virtual {v0}, Ld0/e;->m()V

    .line 1835
    .line 1836
    .line 1837
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1838
    .line 1839
    .line 1840
    goto :goto_24

    .line 1841
    :cond_70
    invoke-virtual {v0}, Ld0/e;->h()I

    .line 1842
    .line 1843
    .line 1844
    move-result v2

    .line 1845
    if-ne v2, v12, :cond_71

    .line 1846
    .line 1847
    move/from16 v21, v6

    .line 1848
    .line 1849
    goto :goto_24

    .line 1850
    :cond_71
    move/from16 v21, v13

    .line 1851
    .line 1852
    goto :goto_24

    .line 1853
    :cond_72
    invoke-virtual {v0}, Ld0/e;->f()Z

    .line 1854
    .line 1855
    .line 1856
    move-result v22

    .line 1857
    goto :goto_24

    .line 1858
    :cond_73
    invoke-static/range {p0 .. p1}, Lea/f0;->Q(Ld0/e;Lr/i;)Ly/f;

    .line 1859
    .line 1860
    .line 1861
    move-result-object v20

    .line 1862
    goto :goto_24

    .line 1863
    :cond_74
    invoke-static/range {p0 .. p1}, Lc0/a;->b(Ld0/e;Lr/i;)Ly/o;

    .line 1864
    .line 1865
    .line 1866
    move-result-object v19

    .line 1867
    goto :goto_24

    .line 1868
    :cond_75
    invoke-virtual {v0}, Ld0/e;->i()Ljava/lang/String;

    .line 1869
    .line 1870
    .line 1871
    move-result-object v18

    .line 1872
    goto :goto_24

    .line 1873
    :cond_76
    new-instance v17, Lz/b;

    .line 1874
    .line 1875
    invoke-direct/range {v17 .. v22}, Lz/b;-><init>(Ljava/lang/String;Ly/o;Ly/f;ZZ)V

    .line 1876
    .line 1877
    .line 1878
    goto/16 :goto_7

    .line 1879
    .line 1880
    :goto_25
    invoke-virtual {v0}, Ld0/e;->e()Z

    .line 1881
    .line 1882
    .line 1883
    move-result v1

    .line 1884
    if-eqz v1, :cond_77

    .line 1885
    .line 1886
    invoke-virtual {v0}, Ld0/e;->n()V

    .line 1887
    .line 1888
    .line 1889
    goto :goto_25

    .line 1890
    :cond_77
    invoke-virtual {v0}, Ld0/e;->d()V

    .line 1891
    .line 1892
    .line 1893
    return-object v7

    .line 1894
    nop

    .line 1895
    :sswitch_data_0
    .sparse-switch
        0xca7 -> :sswitch_d
        0xcc6 -> :sswitch_c
        0xcdf -> :sswitch_b
        0xceb -> :sswitch_a
        0xcec -> :sswitch_9
        0xda0 -> :sswitch_8
        0xe31 -> :sswitch_7
        0xe32 -> :sswitch_6
        0xe3e -> :sswitch_5
        0xe55 -> :sswitch_4
        0xe5f -> :sswitch_3
        0xe61 -> :sswitch_2
        0xe79 -> :sswitch_1
        0xe7e -> :sswitch_0
    .end sparse-switch

    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_37
        :pswitch_36
        :pswitch_2d
        :pswitch_2c
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_e
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_3
    .end packed-switch

    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    :sswitch_data_1
    .sparse-switch
        0x64 -> :sswitch_10
        0x67 -> :sswitch_f
        0x6f -> :sswitch_e
    .end sparse-switch

    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_5
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
    .end packed-switch

    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    :pswitch_data_4
    .packed-switch 0x0
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
    .end packed-switch

    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    :pswitch_data_5
    .packed-switch 0x0
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
    .end packed-switch
.end method
