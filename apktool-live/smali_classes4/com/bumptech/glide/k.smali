.class public abstract Lcom/bumptech/glide/k;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static a(Lcom/bumptech/glide/c;Ljava/util/ArrayList;)Lcom/bumptech/glide/j;
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/bumptech/glide/c;->j:Lm0/d;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/bumptech/glide/c;->m:Lm0/b;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/bumptech/glide/c;->l:Lcom/bumptech/glide/f;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v0, v0, Lcom/bumptech/glide/f;->h:Lcom/bumptech/glide/h;

    .line 14
    .line 15
    new-instance v4, Lcom/bumptech/glide/j;

    .line 16
    .line 17
    invoke-direct {v4}, Lcom/bumptech/glide/j;-><init>()V

    .line 18
    .line 19
    .line 20
    const-class v5, Li0/b;

    .line 21
    .line 22
    const-string v6, "BitmapDrawable"

    .line 23
    .line 24
    const-class v7, Ljava/lang/String;

    .line 25
    .line 26
    const-string v8, "legacy_append"

    .line 27
    .line 28
    const-class v9, Lw0/c;

    .line 29
    .line 30
    const-string v10, "Animation"

    .line 31
    .line 32
    const-class v11, [B

    .line 33
    .line 34
    const-class v12, Ljava/lang/Integer;

    .line 35
    .line 36
    const-class v13, Landroid/graphics/drawable/BitmapDrawable;

    .line 37
    .line 38
    const-class v14, Landroid/os/ParcelFileDescriptor;

    .line 39
    .line 40
    const-string v15, "Bitmap"

    .line 41
    .line 42
    move-object/from16 p0, v11

    .line 43
    .line 44
    const-class v11, Ljava/io/File;

    .line 45
    .line 46
    move-object/from16 v16, v7

    .line 47
    .line 48
    const-class v7, Landroid/content/res/AssetFileDescriptor;

    .line 49
    .line 50
    move-object/from16 v17, v12

    .line 51
    .line 52
    const-class v12, Ljava/nio/ByteBuffer;

    .line 53
    .line 54
    move-object/from16 v18, v11

    .line 55
    .line 56
    const-class v11, Landroid/graphics/drawable/Drawable;

    .line 57
    .line 58
    move-object/from16 v19, v8

    .line 59
    .line 60
    const-class v8, Landroid/graphics/Bitmap;

    .line 61
    .line 62
    move-object/from16 v20, v5

    .line 63
    .line 64
    const-class v5, Landroid/net/Uri;

    .line 65
    .line 66
    move-object/from16 v21, v5

    .line 67
    .line 68
    const-class v5, Ljava/io/InputStream;

    .line 69
    .line 70
    move-object/from16 v22, v9

    .line 71
    .line 72
    new-instance v9, Ls0/o;

    .line 73
    .line 74
    invoke-direct {v9}, Ls0/o;-><init>()V

    .line 75
    .line 76
    .line 77
    move-object/from16 v23, v6

    .line 78
    .line 79
    iget-object v6, v4, Lcom/bumptech/glide/j;->g:La1/c;

    .line 80
    .line 81
    monitor-enter v6

    .line 82
    move-object/from16 v24, v13

    .line 83
    .line 84
    :try_start_0
    iget-object v13, v6, La1/c;->a:Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-virtual {v13, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 87
    .line 88
    .line 89
    monitor-exit v6

    .line 90
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 91
    .line 92
    const/16 v9, 0x1b

    .line 93
    .line 94
    if-lt v6, v9, :cond_0

    .line 95
    .line 96
    new-instance v9, Ls0/w;

    .line 97
    .line 98
    invoke-direct {v9}, Ls0/w;-><init>()V

    .line 99
    .line 100
    .line 101
    iget-object v13, v4, Lcom/bumptech/glide/j;->g:La1/c;

    .line 102
    .line 103
    monitor-enter v13

    .line 104
    move-object/from16 v25, v7

    .line 105
    .line 106
    :try_start_1
    iget-object v7, v13, La1/c;->a:Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    .line 110
    .line 111
    monitor-exit v13

    .line 112
    goto :goto_0

    .line 113
    :catchall_0
    move-exception v0

    .line 114
    :try_start_2
    monitor-exit v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 115
    throw v0

    .line 116
    :cond_0
    move-object/from16 v25, v7

    .line 117
    .line 118
    :goto_0
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    invoke-virtual {v4}, Lcom/bumptech/glide/j;->e()Ljava/util/ArrayList;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    new-instance v13, Lw0/a;

    .line 127
    .line 128
    invoke-direct {v13, v3, v9, v1, v2}, Lw0/a;-><init>(Landroid/content/Context;Ljava/util/List;Lm0/d;Lm0/b;)V

    .line 129
    .line 130
    .line 131
    move-object/from16 v26, v13

    .line 132
    .line 133
    new-instance v13, Ls0/o0;

    .line 134
    .line 135
    move-object/from16 v27, v7

    .line 136
    .line 137
    new-instance v7, Ls0/m0;

    .line 138
    .line 139
    move-object/from16 v28, v14

    .line 140
    .line 141
    const/4 v14, 0x3

    .line 142
    invoke-direct {v7, v14}, Ls0/m0;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-direct {v13, v1, v7}, Ls0/o0;-><init>(Lm0/d;Ls0/m0;)V

    .line 146
    .line 147
    .line 148
    new-instance v7, Ls0/s;

    .line 149
    .line 150
    invoke-virtual {v4}, Lcom/bumptech/glide/j;->e()Ljava/util/ArrayList;

    .line 151
    .line 152
    .line 153
    move-result-object v14

    .line 154
    move-object/from16 v29, v13

    .line 155
    .line 156
    invoke-virtual/range {v27 .. v27}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 157
    .line 158
    .line 159
    move-result-object v13

    .line 160
    invoke-direct {v7, v14, v13, v1, v2}, Ls0/s;-><init>(Ljava/util/List;Landroid/util/DisplayMetrics;Lm0/d;Lm0/b;)V

    .line 161
    .line 162
    .line 163
    const/16 v13, 0x1c

    .line 164
    .line 165
    if-lt v6, v13, :cond_1

    .line 166
    .line 167
    const-class v14, Lcom/bumptech/glide/d;

    .line 168
    .line 169
    iget-object v13, v0, Lcom/bumptech/glide/h;->a:Ljava/util/Map;

    .line 170
    .line 171
    invoke-interface {v13, v14}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v13

    .line 175
    if-eqz v13, :cond_1

    .line 176
    .line 177
    new-instance v13, Ls0/c0;

    .line 178
    .line 179
    invoke-direct {v13}, Ls0/c0;-><init>()V

    .line 180
    .line 181
    .line 182
    new-instance v14, Ls0/i;

    .line 183
    .line 184
    invoke-direct {v14}, Ls0/i;-><init>()V

    .line 185
    .line 186
    .line 187
    :goto_1
    move-object/from16 v30, v0

    .line 188
    .line 189
    const/16 v0, 0x1c

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_1
    new-instance v14, Ls0/h;

    .line 193
    .line 194
    invoke-direct {v14, v7}, Ls0/h;-><init>(Ls0/s;)V

    .line 195
    .line 196
    .line 197
    new-instance v13, Ls0/h0;

    .line 198
    .line 199
    invoke-direct {v13, v7, v2}, Ls0/h0;-><init>(Ls0/s;Lm0/b;)V

    .line 200
    .line 201
    .line 202
    goto :goto_1

    .line 203
    :goto_2
    if-lt v6, v0, :cond_2

    .line 204
    .line 205
    new-instance v0, Lu0/a;

    .line 206
    .line 207
    move/from16 v31, v6

    .line 208
    .line 209
    new-instance v6, Ly0/l;

    .line 210
    .line 211
    invoke-direct {v6, v9, v2}, Ly0/l;-><init>(Ljava/util/ArrayList;Lm0/b;)V

    .line 212
    .line 213
    .line 214
    move-object/from16 v32, v1

    .line 215
    .line 216
    const/4 v1, 0x1

    .line 217
    invoke-direct {v0, v6, v1}, Lu0/a;-><init>(Ly0/l;I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4, v10, v5, v11, v0}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 221
    .line 222
    .line 223
    new-instance v0, Lu0/a;

    .line 224
    .line 225
    new-instance v1, Ly0/l;

    .line 226
    .line 227
    invoke-direct {v1, v9, v2}, Ly0/l;-><init>(Ljava/util/ArrayList;Lm0/b;)V

    .line 228
    .line 229
    .line 230
    const/4 v6, 0x0

    .line 231
    invoke-direct {v0, v1, v6}, Lu0/a;-><init>(Ly0/l;I)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v4, v10, v12, v11, v0}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 235
    .line 236
    .line 237
    goto :goto_3

    .line 238
    :cond_2
    move-object/from16 v32, v1

    .line 239
    .line 240
    move/from16 v31, v6

    .line 241
    .line 242
    :goto_3
    new-instance v0, Lu0/d;

    .line 243
    .line 244
    invoke-direct {v0, v3}, Lu0/d;-><init>(Landroid/content/Context;)V

    .line 245
    .line 246
    .line 247
    new-instance v1, Ls0/c;

    .line 248
    .line 249
    invoke-direct {v1, v2}, Ls0/c;-><init>(Lm0/b;)V

    .line 250
    .line 251
    .line 252
    new-instance v6, Lx0/a;

    .line 253
    .line 254
    invoke-direct {v6}, Lx0/a;-><init>()V

    .line 255
    .line 256
    .line 257
    move-object/from16 v33, v6

    .line 258
    .line 259
    new-instance v6, Lx0/d;

    .line 260
    .line 261
    invoke-direct {v6}, Lx0/d;-><init>()V

    .line 262
    .line 263
    .line 264
    move-object/from16 v34, v6

    .line 265
    .line 266
    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    move-object/from16 v35, v6

    .line 271
    .line 272
    new-instance v6, Lp0/g;

    .line 273
    .line 274
    invoke-direct {v6}, Lp0/g;-><init>()V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v4, v12, v6}, Lcom/bumptech/glide/j;->a(Ljava/lang/Class;Lj0/c;)V

    .line 278
    .line 279
    .line 280
    new-instance v6, Lp0/n0;

    .line 281
    .line 282
    invoke-direct {v6, v2}, Lp0/n0;-><init>(Lm0/b;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v4, v5, v6}, Lcom/bumptech/glide/j;->a(Ljava/lang/Class;Lj0/c;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v4, v15, v12, v8, v14}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v4, v15, v5, v8, v13}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 292
    .line 293
    .line 294
    const-string v6, "robolectric"

    .line 295
    .line 296
    move-object/from16 v36, v3

    .line 297
    .line 298
    sget-object v3, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 299
    .line 300
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v6

    .line 304
    if-nez v6, :cond_3

    .line 305
    .line 306
    new-instance v6, Ls0/e0;

    .line 307
    .line 308
    invoke-direct {v6, v7}, Ls0/e0;-><init>(Ls0/s;)V

    .line 309
    .line 310
    .line 311
    move-object/from16 v7, v28

    .line 312
    .line 313
    invoke-virtual {v4, v15, v7, v8, v6}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 314
    .line 315
    .line 316
    goto :goto_4

    .line 317
    :cond_3
    move-object/from16 v7, v28

    .line 318
    .line 319
    :goto_4
    new-instance v6, Ls0/o0;

    .line 320
    .line 321
    move-object/from16 v28, v3

    .line 322
    .line 323
    new-instance v3, Ls0/m0;

    .line 324
    .line 325
    move-object/from16 v37, v0

    .line 326
    .line 327
    const/4 v0, 0x0

    .line 328
    invoke-direct {v3, v0}, Ls0/m0;-><init>(I)V

    .line 329
    .line 330
    .line 331
    move-object/from16 v0, v32

    .line 332
    .line 333
    invoke-direct {v6, v0, v3}, Ls0/o0;-><init>(Lm0/d;Ls0/m0;)V

    .line 334
    .line 335
    .line 336
    move-object/from16 v3, v25

    .line 337
    .line 338
    invoke-virtual {v4, v15, v3, v8, v6}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 339
    .line 340
    .line 341
    move-object/from16 v6, v29

    .line 342
    .line 343
    invoke-virtual {v4, v15, v7, v8, v6}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 344
    .line 345
    .line 346
    sget-object v3, Lp0/p0$a;->j:Lp0/p0$a;

    .line 347
    .line 348
    invoke-virtual {v4, v8, v8, v3}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 349
    .line 350
    .line 351
    move-object/from16 v29, v11

    .line 352
    .line 353
    new-instance v11, Ls0/l0;

    .line 354
    .line 355
    invoke-direct {v11}, Ls0/l0;-><init>()V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v4, v15, v8, v8, v11}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v4, v8, v1}, Lcom/bumptech/glide/j;->b(Ljava/lang/Class;Lj0/m;)V

    .line 362
    .line 363
    .line 364
    new-instance v11, Ls0/a;

    .line 365
    .line 366
    move-object/from16 v32, v8

    .line 367
    .line 368
    move-object/from16 v8, v27

    .line 369
    .line 370
    invoke-direct {v11, v8, v14}, Ls0/a;-><init>(Landroid/content/res/Resources;Lj0/l;)V

    .line 371
    .line 372
    .line 373
    move-object/from16 v14, v23

    .line 374
    .line 375
    move-object/from16 v23, v15

    .line 376
    .line 377
    move-object/from16 v15, v24

    .line 378
    .line 379
    invoke-virtual {v4, v14, v12, v15, v11}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 380
    .line 381
    .line 382
    new-instance v11, Ls0/a;

    .line 383
    .line 384
    invoke-direct {v11, v8, v13}, Ls0/a;-><init>(Landroid/content/res/Resources;Lj0/l;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v4, v14, v5, v15, v11}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 388
    .line 389
    .line 390
    new-instance v11, Ls0/a;

    .line 391
    .line 392
    invoke-direct {v11, v8, v6}, Ls0/a;-><init>(Landroid/content/res/Resources;Lj0/l;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v4, v14, v7, v15, v11}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 396
    .line 397
    .line 398
    new-instance v6, Ls0/b;

    .line 399
    .line 400
    invoke-direct {v6, v0, v1}, Ls0/b;-><init>(Lm0/d;Lj0/m;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v4, v15, v6}, Lcom/bumptech/glide/j;->b(Ljava/lang/Class;Lj0/m;)V

    .line 404
    .line 405
    .line 406
    new-instance v1, Lw0/l;

    .line 407
    .line 408
    move-object/from16 v6, v26

    .line 409
    .line 410
    invoke-direct {v1, v9, v6, v2}, Lw0/l;-><init>(Ljava/util/List;Lj0/l;Lm0/b;)V

    .line 411
    .line 412
    .line 413
    move-object/from16 v9, v22

    .line 414
    .line 415
    invoke-virtual {v4, v10, v5, v9, v1}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v4, v10, v12, v9, v6}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 419
    .line 420
    .line 421
    new-instance v1, Lw0/d;

    .line 422
    .line 423
    invoke-direct {v1}, Lw0/d;-><init>()V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v4, v9, v1}, Lcom/bumptech/glide/j;->b(Ljava/lang/Class;Lj0/m;)V

    .line 427
    .line 428
    .line 429
    move-object/from16 v1, v20

    .line 430
    .line 431
    invoke-virtual {v4, v1, v1, v3}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 432
    .line 433
    .line 434
    new-instance v6, Lw0/j;

    .line 435
    .line 436
    invoke-direct {v6, v0}, Lw0/j;-><init>(Lm0/d;)V

    .line 437
    .line 438
    .line 439
    move-object/from16 v10, v23

    .line 440
    .line 441
    move-object/from16 v11, v32

    .line 442
    .line 443
    invoke-virtual {v4, v10, v1, v11, v6}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 444
    .line 445
    .line 446
    move-object/from16 v1, v19

    .line 447
    .line 448
    move-object/from16 v10, v21

    .line 449
    .line 450
    move-object/from16 v6, v29

    .line 451
    .line 452
    move-object/from16 v13, v37

    .line 453
    .line 454
    invoke-virtual {v4, v1, v10, v6, v13}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 455
    .line 456
    .line 457
    new-instance v14, Ls0/g0;

    .line 458
    .line 459
    invoke-direct {v14, v13, v0}, Ls0/g0;-><init>(Lu0/d;Lm0/d;)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v4, v1, v10, v11, v14}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 463
    .line 464
    .line 465
    new-instance v13, Lt0/a$a;

    .line 466
    .line 467
    invoke-direct {v13}, Lt0/a$a;-><init>()V

    .line 468
    .line 469
    .line 470
    invoke-virtual {v4, v13}, Lcom/bumptech/glide/j;->h(Lcom/bumptech/glide/load/data/f;)V

    .line 471
    .line 472
    .line 473
    new-instance v13, Lp0/i$a;

    .line 474
    .line 475
    invoke-direct {v13}, Lp0/i$a;-><init>()V

    .line 476
    .line 477
    .line 478
    move-object/from16 v14, v18

    .line 479
    .line 480
    invoke-virtual {v4, v14, v12, v13}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 481
    .line 482
    .line 483
    new-instance v13, Lp0/o$c;

    .line 484
    .line 485
    invoke-direct {v13}, Lp0/o$c;-><init>()V

    .line 486
    .line 487
    .line 488
    invoke-virtual {v4, v14, v5, v13}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 489
    .line 490
    .line 491
    new-instance v13, Lv0/a;

    .line 492
    .line 493
    invoke-direct {v13}, Lv0/a;-><init>()V

    .line 494
    .line 495
    .line 496
    invoke-virtual {v4, v1, v14, v14, v13}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 497
    .line 498
    .line 499
    new-instance v13, Lp0/o$b;

    .line 500
    .line 501
    invoke-direct {v13}, Lp0/o$b;-><init>()V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v4, v14, v7, v13}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v4, v14, v14, v3}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 508
    .line 509
    .line 510
    new-instance v13, Lcom/bumptech/glide/load/data/o$a;

    .line 511
    .line 512
    invoke-direct {v13, v2}, Lcom/bumptech/glide/load/data/o$a;-><init>(Lm0/b;)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v4, v13}, Lcom/bumptech/glide/j;->h(Lcom/bumptech/glide/load/data/f;)V

    .line 516
    .line 517
    .line 518
    const-string v2, "robolectric"

    .line 519
    .line 520
    move-object/from16 v13, v28

    .line 521
    .line 522
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    if-nez v2, :cond_4

    .line 527
    .line 528
    new-instance v2, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder$a;

    .line 529
    .line 530
    invoke-direct {v2}, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder$a;-><init>()V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v4, v2}, Lcom/bumptech/glide/j;->h(Lcom/bumptech/glide/load/data/f;)V

    .line 534
    .line 535
    .line 536
    :cond_4
    new-instance v2, Ln1/n;

    .line 537
    .line 538
    const/4 v13, 0x3

    .line 539
    move-object/from16 v22, v9

    .line 540
    .line 541
    move-object/from16 v9, v36

    .line 542
    .line 543
    invoke-direct {v2, v9, v13}, Ln1/n;-><init>(Landroid/content/Context;I)V

    .line 544
    .line 545
    .line 546
    new-instance v13, Ln1/n;

    .line 547
    .line 548
    move-object/from16 v32, v0

    .line 549
    .line 550
    const/4 v0, 0x1

    .line 551
    invoke-direct {v13, v9, v0}, Ln1/n;-><init>(Landroid/content/Context;I)V

    .line 552
    .line 553
    .line 554
    new-instance v0, Ln1/n;

    .line 555
    .line 556
    move-object/from16 v18, v11

    .line 557
    .line 558
    const/4 v11, 0x2

    .line 559
    invoke-direct {v0, v9, v11}, Ln1/n;-><init>(Landroid/content/Context;I)V

    .line 560
    .line 561
    .line 562
    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 563
    .line 564
    invoke-virtual {v4, v11, v5, v2}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 565
    .line 566
    .line 567
    move-object/from16 v24, v15

    .line 568
    .line 569
    move-object/from16 v15, v17

    .line 570
    .line 571
    invoke-virtual {v4, v15, v5, v2}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 572
    .line 573
    .line 574
    move-object/from16 v2, v25

    .line 575
    .line 576
    invoke-virtual {v4, v11, v2, v13}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v4, v15, v2, v13}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v4, v11, v6, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v4, v15, v6, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 586
    .line 587
    .line 588
    new-instance v0, Ln1/n;

    .line 589
    .line 590
    const/4 v13, 0x5

    .line 591
    invoke-direct {v0, v9, v13}, Ln1/n;-><init>(Landroid/content/Context;I)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v4, v10, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 595
    .line 596
    .line 597
    new-instance v0, Ln1/n;

    .line 598
    .line 599
    const/4 v13, 0x4

    .line 600
    invoke-direct {v0, v9, v13}, Ln1/n;-><init>(Landroid/content/Context;I)V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v4, v10, v2, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 604
    .line 605
    .line 606
    new-instance v0, Lp0/m0$c;

    .line 607
    .line 608
    invoke-direct {v0, v8}, Lp0/m0$c;-><init>(Landroid/content/res/Resources;)V

    .line 609
    .line 610
    .line 611
    new-instance v13, Lp0/m0$a;

    .line 612
    .line 613
    invoke-direct {v13, v8}, Lp0/m0$a;-><init>(Landroid/content/res/Resources;)V

    .line 614
    .line 615
    .line 616
    move-object/from16 v19, v1

    .line 617
    .line 618
    new-instance v1, Lp0/m0$b;

    .line 619
    .line 620
    invoke-direct {v1, v8}, Lp0/m0$b;-><init>(Landroid/content/res/Resources;)V

    .line 621
    .line 622
    .line 623
    invoke-virtual {v4, v15, v10, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 624
    .line 625
    .line 626
    invoke-virtual {v4, v11, v10, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {v4, v15, v2, v13}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v4, v11, v2, v13}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v4, v15, v5, v1}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 636
    .line 637
    .line 638
    invoke-virtual {v4, v11, v5, v1}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 639
    .line 640
    .line 641
    new-instance v0, Lp0/l$a;

    .line 642
    .line 643
    invoke-direct {v0}, Lp0/l$a;-><init>()V

    .line 644
    .line 645
    .line 646
    move-object/from16 v1, v16

    .line 647
    .line 648
    invoke-virtual {v4, v1, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 649
    .line 650
    .line 651
    new-instance v0, Lp0/l$a;

    .line 652
    .line 653
    invoke-direct {v0}, Lp0/l$a;-><init>()V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v4, v10, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 657
    .line 658
    .line 659
    new-instance v0, Lp0/o0$c;

    .line 660
    .line 661
    invoke-direct {v0}, Lp0/o0$c;-><init>()V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v4, v1, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 665
    .line 666
    .line 667
    new-instance v0, Lp0/o0$b;

    .line 668
    .line 669
    invoke-direct {v0}, Lp0/o0$b;-><init>()V

    .line 670
    .line 671
    .line 672
    invoke-virtual {v4, v1, v7, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 673
    .line 674
    .line 675
    new-instance v0, Lp0/o0$a;

    .line 676
    .line 677
    invoke-direct {v0}, Lp0/o0$a;-><init>()V

    .line 678
    .line 679
    .line 680
    invoke-virtual {v4, v1, v2, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 681
    .line 682
    .line 683
    new-instance v0, Lp0/b$b;

    .line 684
    .line 685
    invoke-virtual {v9}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 686
    .line 687
    .line 688
    move-result-object v1

    .line 689
    invoke-direct {v0, v1}, Lp0/b$b;-><init>(Landroid/content/res/AssetManager;)V

    .line 690
    .line 691
    .line 692
    invoke-virtual {v4, v10, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 693
    .line 694
    .line 695
    new-instance v0, Lp0/b$a;

    .line 696
    .line 697
    invoke-virtual {v9}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 698
    .line 699
    .line 700
    move-result-object v1

    .line 701
    invoke-direct {v0, v1}, Lp0/b$a;-><init>(Landroid/content/res/AssetManager;)V

    .line 702
    .line 703
    .line 704
    invoke-virtual {v4, v10, v2, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 705
    .line 706
    .line 707
    new-instance v0, Lq0/b$a;

    .line 708
    .line 709
    invoke-direct {v0, v9}, Lq0/b$a;-><init>(Landroid/content/Context;)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v4, v10, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 713
    .line 714
    .line 715
    new-instance v0, Lq0/c$a;

    .line 716
    .line 717
    invoke-direct {v0, v9}, Lq0/c$a;-><init>(Landroid/content/Context;)V

    .line 718
    .line 719
    .line 720
    invoke-virtual {v4, v10, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 721
    .line 722
    .line 723
    const/16 v0, 0x1d

    .line 724
    .line 725
    move/from16 v1, v31

    .line 726
    .line 727
    if-lt v1, v0, :cond_5

    .line 728
    .line 729
    new-instance v0, Lq0/f;

    .line 730
    .line 731
    invoke-direct {v0, v9}, Lq0/f;-><init>(Landroid/content/Context;)V

    .line 732
    .line 733
    .line 734
    invoke-virtual {v4, v10, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 735
    .line 736
    .line 737
    new-instance v0, Lq0/e;

    .line 738
    .line 739
    invoke-direct {v0, v9}, Lq0/e;-><init>(Landroid/content/Context;)V

    .line 740
    .line 741
    .line 742
    invoke-virtual {v4, v10, v7, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 743
    .line 744
    .line 745
    :cond_5
    const-class v0, Lcom/bumptech/glide/e$c;

    .line 746
    .line 747
    move-object/from16 v1, v30

    .line 748
    .line 749
    iget-object v1, v1, Lcom/bumptech/glide/h;->a:Ljava/util/Map;

    .line 750
    .line 751
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 752
    .line 753
    .line 754
    move-result v0

    .line 755
    new-instance v1, Lp0/q0$c;

    .line 756
    .line 757
    move-object/from16 v11, v35

    .line 758
    .line 759
    invoke-direct {v1, v11, v0}, Lp0/q0$c;-><init>(Landroid/content/ContentResolver;Z)V

    .line 760
    .line 761
    .line 762
    invoke-virtual {v4, v10, v5, v1}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 763
    .line 764
    .line 765
    new-instance v1, Lp0/q0$b;

    .line 766
    .line 767
    invoke-direct {v1, v11, v0}, Lp0/q0$b;-><init>(Landroid/content/ContentResolver;Z)V

    .line 768
    .line 769
    .line 770
    invoke-virtual {v4, v10, v7, v1}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 771
    .line 772
    .line 773
    new-instance v1, Lp0/q0$a;

    .line 774
    .line 775
    invoke-direct {v1, v11, v0}, Lp0/q0$a;-><init>(Landroid/content/ContentResolver;Z)V

    .line 776
    .line 777
    .line 778
    invoke-virtual {v4, v10, v2, v1}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 779
    .line 780
    .line 781
    new-instance v0, Lp0/s0$a;

    .line 782
    .line 783
    invoke-direct {v0}, Lp0/s0$a;-><init>()V

    .line 784
    .line 785
    .line 786
    invoke-virtual {v4, v10, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 787
    .line 788
    .line 789
    const-class v0, Ljava/net/URL;

    .line 790
    .line 791
    new-instance v1, Lq0/i$a;

    .line 792
    .line 793
    invoke-direct {v1}, Lq0/i$a;-><init>()V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v4, v0, v5, v1}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 797
    .line 798
    .line 799
    new-instance v0, Lp0/x$a;

    .line 800
    .line 801
    invoke-direct {v0, v9}, Lp0/x$a;-><init>(Landroid/content/Context;)V

    .line 802
    .line 803
    .line 804
    invoke-virtual {v4, v10, v14, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 805
    .line 806
    .line 807
    const-class v0, Lp0/s;

    .line 808
    .line 809
    new-instance v1, Lq0/a$a;

    .line 810
    .line 811
    invoke-direct {v1}, Lq0/a$a;-><init>()V

    .line 812
    .line 813
    .line 814
    invoke-virtual {v4, v0, v5, v1}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 815
    .line 816
    .line 817
    new-instance v0, Lp0/d$a;

    .line 818
    .line 819
    invoke-direct {v0}, Lp0/d$a;-><init>()V

    .line 820
    .line 821
    .line 822
    move-object/from16 v1, p0

    .line 823
    .line 824
    invoke-virtual {v4, v1, v12, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 825
    .line 826
    .line 827
    new-instance v0, Lp0/d$b;

    .line 828
    .line 829
    invoke-direct {v0}, Lp0/d$b;-><init>()V

    .line 830
    .line 831
    .line 832
    invoke-virtual {v4, v1, v5, v0}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 833
    .line 834
    .line 835
    invoke-virtual {v4, v10, v10, v3}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 836
    .line 837
    .line 838
    invoke-virtual {v4, v6, v6, v3}, Lcom/bumptech/glide/j;->c(Ljava/lang/Class;Ljava/lang/Class;Lp0/e0;)V

    .line 839
    .line 840
    .line 841
    new-instance v0, Lu0/e;

    .line 842
    .line 843
    invoke-direct {v0}, Lu0/e;-><init>()V

    .line 844
    .line 845
    .line 846
    move-object/from16 v2, v19

    .line 847
    .line 848
    invoke-virtual {v4, v2, v6, v6, v0}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 849
    .line 850
    .line 851
    new-instance v0, Lx0/b;

    .line 852
    .line 853
    invoke-direct {v0, v8}, Lx0/b;-><init>(Landroid/content/res/Resources;)V

    .line 854
    .line 855
    .line 856
    move-object/from16 v11, v18

    .line 857
    .line 858
    move-object/from16 v15, v24

    .line 859
    .line 860
    invoke-virtual {v4, v11, v15, v0}, Lcom/bumptech/glide/j;->i(Ljava/lang/Class;Ljava/lang/Class;Lx0/e;)V

    .line 861
    .line 862
    .line 863
    move-object/from16 v0, v33

    .line 864
    .line 865
    invoke-virtual {v4, v11, v1, v0}, Lcom/bumptech/glide/j;->i(Ljava/lang/Class;Ljava/lang/Class;Lx0/e;)V

    .line 866
    .line 867
    .line 868
    new-instance v2, Lx0/c;

    .line 869
    .line 870
    move-object/from16 v3, v32

    .line 871
    .line 872
    move-object/from16 v5, v34

    .line 873
    .line 874
    invoke-direct {v2, v3, v0, v5}, Lx0/c;-><init>(Lm0/d;Lx0/e;Lx0/e;)V

    .line 875
    .line 876
    .line 877
    invoke-virtual {v4, v6, v1, v2}, Lcom/bumptech/glide/j;->i(Ljava/lang/Class;Ljava/lang/Class;Lx0/e;)V

    .line 878
    .line 879
    .line 880
    move-object/from16 v9, v22

    .line 881
    .line 882
    invoke-virtual {v4, v9, v1, v5}, Lcom/bumptech/glide/j;->i(Ljava/lang/Class;Ljava/lang/Class;Lx0/e;)V

    .line 883
    .line 884
    .line 885
    new-instance v0, Ls0/o0;

    .line 886
    .line 887
    new-instance v1, Ls0/m0;

    .line 888
    .line 889
    const/4 v2, 0x1

    .line 890
    invoke-direct {v1, v2}, Ls0/m0;-><init>(I)V

    .line 891
    .line 892
    .line 893
    invoke-direct {v0, v3, v1}, Ls0/o0;-><init>(Lm0/d;Ls0/m0;)V

    .line 894
    .line 895
    .line 896
    const-class v1, Ljava/nio/ByteBuffer;

    .line 897
    .line 898
    const-string v2, "legacy_append"

    .line 899
    .line 900
    invoke-virtual {v4, v2, v1, v11, v0}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 901
    .line 902
    .line 903
    new-instance v1, Ls0/a;

    .line 904
    .line 905
    invoke-direct {v1, v8, v0}, Ls0/a;-><init>(Landroid/content/res/Resources;Lj0/l;)V

    .line 906
    .line 907
    .line 908
    const-class v0, Ljava/nio/ByteBuffer;

    .line 909
    .line 910
    const-string v2, "legacy_append"

    .line 911
    .line 912
    invoke-virtual {v4, v2, v0, v15, v1}, Lcom/bumptech/glide/j;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lj0/l;)V

    .line 913
    .line 914
    .line 915
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 920
    .line 921
    .line 922
    move-result v1

    .line 923
    if-nez v1, :cond_6

    .line 924
    .line 925
    return-object v4

    .line 926
    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 927
    .line 928
    .line 929
    move-result-object v0

    .line 930
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 931
    .line 932
    .line 933
    new-instance v0, Ljava/lang/ClassCastException;

    .line 934
    .line 935
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 936
    .line 937
    .line 938
    throw v0

    .line 939
    :catchall_1
    move-exception v0

    .line 940
    :try_start_3
    monitor-exit v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 941
    throw v0
.end method
