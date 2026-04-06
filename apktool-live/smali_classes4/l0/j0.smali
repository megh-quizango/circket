.class public final Ll0/j0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ll0/j;
.implements Lcom/bumptech/glide/load/data/d;


# instance fields
.field public final j:Ll0/m;

.field public final k:Ll0/k;

.field public l:I

.field public m:I

.field public n:Lj0/g;

.field public o:Ljava/util/List;

.field public p:I

.field public volatile q:Lp0/c0;

.field public r:Ljava/io/File;

.field public s:Ll0/k0;


# direct methods
.method public constructor <init>(Ll0/k;Ll0/m;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Ll0/j0;->m:I

    .line 6
    .line 7
    iput-object p1, p0, Ll0/j0;->k:Ll0/k;

    .line 8
    .line 9
    iput-object p2, p0, Ll0/j0;->j:Ll0/m;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "Failed to find any load path from "

    .line 4
    .line 5
    iget-object v2, v1, Ll0/j0;->k:Ll0/k;

    .line 6
    .line 7
    invoke-virtual {v2}, Ll0/k;->a()Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    const/16 v17, 0x0

    .line 18
    .line 19
    goto/16 :goto_5

    .line 20
    .line 21
    :cond_0
    iget-object v3, v1, Ll0/j0;->k:Ll0/k;

    .line 22
    .line 23
    iget-object v5, v3, Ll0/k;->c:Lcom/bumptech/glide/f;

    .line 24
    .line 25
    invoke-virtual {v5}, Lcom/bumptech/glide/f;->a()Lcom/bumptech/glide/j;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    iget-object v6, v3, Ll0/k;->d:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    iget-object v7, v3, Ll0/k;->g:Ljava/lang/Class;

    .line 36
    .line 37
    iget-object v3, v3, Ll0/k;->k:Ljava/lang/Class;

    .line 38
    .line 39
    iget-object v8, v5, Lcom/bumptech/glide/j;->h:La1/e;

    .line 40
    .line 41
    iget-object v9, v8, La1/e;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 42
    .line 43
    const/4 v10, 0x0

    .line 44
    invoke-virtual {v9, v10}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    check-cast v9, Lf1/o;

    .line 49
    .line 50
    if-nez v9, :cond_1

    .line 51
    .line 52
    new-instance v9, Lf1/o;

    .line 53
    .line 54
    invoke-direct {v9, v6, v7, v3}, Lf1/o;-><init>(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iput-object v6, v9, Lf1/o;->a:Ljava/lang/Class;

    .line 59
    .line 60
    iput-object v7, v9, Lf1/o;->b:Ljava/lang/Class;

    .line 61
    .line 62
    iput-object v3, v9, Lf1/o;->c:Ljava/lang/Class;

    .line 63
    .line 64
    :goto_0
    iget-object v11, v8, La1/e;->b:Landroidx/collection/ArrayMap;

    .line 65
    .line 66
    monitor-enter v11

    .line 67
    :try_start_0
    iget-object v12, v8, La1/e;->b:Landroidx/collection/ArrayMap;

    .line 68
    .line 69
    invoke-virtual {v12, v9}, Landroidx/collection/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v12

    .line 73
    check-cast v12, Ljava/util/List;

    .line 74
    .line 75
    monitor-exit v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 76
    iget-object v8, v8, La1/e;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 77
    .line 78
    invoke-virtual {v8, v9}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    if-nez v12, :cond_5

    .line 82
    .line 83
    new-instance v12, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    iget-object v8, v5, Lcom/bumptech/glide/j;->a:Lp0/g0;

    .line 89
    .line 90
    monitor-enter v8

    .line 91
    :try_start_1
    iget-object v9, v8, Lp0/g0;->a:Lp0/k0;

    .line 92
    .line 93
    invoke-virtual {v9, v6}, Lp0/k0;->d(Ljava/lang/Class;)Ljava/util/ArrayList;

    .line 94
    .line 95
    .line 96
    move-result-object v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 97
    monitor-exit v8

    .line 98
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    const/4 v11, 0x0

    .line 103
    :cond_2
    if-ge v11, v8, :cond_4

    .line 104
    .line 105
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v13

    .line 109
    add-int/lit8 v11, v11, 0x1

    .line 110
    .line 111
    check-cast v13, Ljava/lang/Class;

    .line 112
    .line 113
    iget-object v14, v5, Lcom/bumptech/glide/j;->c:La1/f;

    .line 114
    .line 115
    invoke-virtual {v14, v13, v7}, La1/f;->b(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/ArrayList;

    .line 116
    .line 117
    .line 118
    move-result-object v13

    .line 119
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 120
    .line 121
    .line 122
    move-result v14

    .line 123
    const/4 v15, 0x0

    .line 124
    :goto_1
    if-ge v15, v14, :cond_2

    .line 125
    .line 126
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v16

    .line 130
    add-int/lit8 v15, v15, 0x1

    .line 131
    .line 132
    const/16 v17, 0x0

    .line 133
    .line 134
    move-object/from16 v4, v16

    .line 135
    .line 136
    check-cast v4, Ljava/lang/Class;

    .line 137
    .line 138
    iget-object v10, v5, Lcom/bumptech/glide/j;->f:Lx0/g;

    .line 139
    .line 140
    invoke-virtual {v10, v4, v3}, Lx0/g;->a(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/ArrayList;

    .line 141
    .line 142
    .line 143
    move-result-object v10

    .line 144
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 145
    .line 146
    .line 147
    move-result v10

    .line 148
    if-nez v10, :cond_3

    .line 149
    .line 150
    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    if-nez v10, :cond_3

    .line 155
    .line 156
    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    :cond_3
    const/4 v10, 0x0

    .line 160
    goto :goto_1

    .line 161
    :cond_4
    const/16 v17, 0x0

    .line 162
    .line 163
    iget-object v4, v5, Lcom/bumptech/glide/j;->h:La1/e;

    .line 164
    .line 165
    invoke-static {v12}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    iget-object v9, v4, La1/e;->b:Landroidx/collection/ArrayMap;

    .line 170
    .line 171
    monitor-enter v9

    .line 172
    :try_start_2
    iget-object v4, v4, La1/e;->b:Landroidx/collection/ArrayMap;

    .line 173
    .line 174
    new-instance v8, Lf1/o;

    .line 175
    .line 176
    invoke-direct {v8, v6, v7, v3}, Lf1/o;-><init>(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v8, v5}, Landroidx/collection/SimpleArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    monitor-exit v9

    .line 183
    goto :goto_2

    .line 184
    :catchall_0
    move-exception v0

    .line 185
    monitor-exit v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 186
    throw v0

    .line 187
    :catchall_1
    move-exception v0

    .line 188
    :try_start_3
    monitor-exit v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 189
    throw v0

    .line 190
    :cond_5
    const/16 v17, 0x0

    .line 191
    .line 192
    :goto_2
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-eqz v3, :cond_7

    .line 197
    .line 198
    const-class v2, Ljava/io/File;

    .line 199
    .line 200
    iget-object v3, v1, Ll0/j0;->k:Ll0/k;

    .line 201
    .line 202
    iget-object v3, v3, Ll0/k;->k:Ljava/lang/Class;

    .line 203
    .line 204
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_6

    .line 209
    .line 210
    goto/16 :goto_5

    .line 211
    .line 212
    :cond_6
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 213
    .line 214
    new-instance v3, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    iget-object v0, v1, Ll0/j0;->k:Ll0/k;

    .line 220
    .line 221
    iget-object v0, v0, Ll0/k;->d:Ljava/lang/Object;

    .line 222
    .line 223
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string v0, " to "

    .line 231
    .line 232
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    iget-object v0, v1, Ll0/j0;->k:Ll0/k;

    .line 236
    .line 237
    iget-object v0, v0, Ll0/k;->k:Ljava/lang/Class;

    .line 238
    .line 239
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw v2

    .line 250
    :cond_7
    :goto_3
    iget-object v0, v1, Ll0/j0;->o:Ljava/util/List;

    .line 251
    .line 252
    const/4 v3, 0x1

    .line 253
    if-eqz v0, :cond_a

    .line 254
    .line 255
    iget v4, v1, Ll0/j0;->p:I

    .line 256
    .line 257
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-ge v4, v0, :cond_a

    .line 262
    .line 263
    const/4 v0, 0x0

    .line 264
    iput-object v0, v1, Ll0/j0;->q:Lp0/c0;

    .line 265
    .line 266
    move/from16 v4, v17

    .line 267
    .line 268
    :cond_8
    :goto_4
    if-nez v4, :cond_9

    .line 269
    .line 270
    iget v0, v1, Ll0/j0;->p:I

    .line 271
    .line 272
    iget-object v2, v1, Ll0/j0;->o:Ljava/util/List;

    .line 273
    .line 274
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    if-ge v0, v2, :cond_9

    .line 279
    .line 280
    iget-object v0, v1, Ll0/j0;->o:Ljava/util/List;

    .line 281
    .line 282
    iget v2, v1, Ll0/j0;->p:I

    .line 283
    .line 284
    add-int/lit8 v5, v2, 0x1

    .line 285
    .line 286
    iput v5, v1, Ll0/j0;->p:I

    .line 287
    .line 288
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    check-cast v0, Lp0/d0;

    .line 293
    .line 294
    iget-object v2, v1, Ll0/j0;->r:Ljava/io/File;

    .line 295
    .line 296
    iget-object v5, v1, Ll0/j0;->k:Ll0/k;

    .line 297
    .line 298
    iget v6, v5, Ll0/k;->e:I

    .line 299
    .line 300
    iget v7, v5, Ll0/k;->f:I

    .line 301
    .line 302
    iget-object v5, v5, Ll0/k;->i:Lj0/j;

    .line 303
    .line 304
    invoke-interface {v0, v2, v6, v7, v5}, Lp0/d0;->b(Ljava/lang/Object;IILj0/j;)Lp0/c0;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    iput-object v0, v1, Ll0/j0;->q:Lp0/c0;

    .line 309
    .line 310
    iget-object v0, v1, Ll0/j0;->q:Lp0/c0;

    .line 311
    .line 312
    if-eqz v0, :cond_8

    .line 313
    .line 314
    iget-object v0, v1, Ll0/j0;->k:Ll0/k;

    .line 315
    .line 316
    iget-object v2, v1, Ll0/j0;->q:Lp0/c0;

    .line 317
    .line 318
    iget-object v2, v2, Lp0/c0;->c:Lcom/bumptech/glide/load/data/e;

    .line 319
    .line 320
    invoke-interface {v2}, Lcom/bumptech/glide/load/data/e;->a()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    invoke-virtual {v0, v2}, Ll0/k;->c(Ljava/lang/Class;)Ll0/g0;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    if-eqz v0, :cond_8

    .line 329
    .line 330
    iget-object v0, v1, Ll0/j0;->q:Lp0/c0;

    .line 331
    .line 332
    iget-object v0, v0, Lp0/c0;->c:Lcom/bumptech/glide/load/data/e;

    .line 333
    .line 334
    iget-object v2, v1, Ll0/j0;->k:Ll0/k;

    .line 335
    .line 336
    iget-object v2, v2, Ll0/k;->o:Lcom/bumptech/glide/i;

    .line 337
    .line 338
    invoke-interface {v0, v2, v1}, Lcom/bumptech/glide/load/data/e;->e(Lcom/bumptech/glide/i;Lcom/bumptech/glide/load/data/d;)V

    .line 339
    .line 340
    .line 341
    move v4, v3

    .line 342
    goto :goto_4

    .line 343
    :cond_9
    return v4

    .line 344
    :cond_a
    const/4 v0, 0x0

    .line 345
    iget v4, v1, Ll0/j0;->m:I

    .line 346
    .line 347
    add-int/2addr v4, v3

    .line 348
    iput v4, v1, Ll0/j0;->m:I

    .line 349
    .line 350
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 351
    .line 352
    .line 353
    move-result v5

    .line 354
    if-lt v4, v5, :cond_c

    .line 355
    .line 356
    iget v4, v1, Ll0/j0;->l:I

    .line 357
    .line 358
    add-int/2addr v4, v3

    .line 359
    iput v4, v1, Ll0/j0;->l:I

    .line 360
    .line 361
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    if-lt v4, v3, :cond_b

    .line 366
    .line 367
    :goto_5
    return v17

    .line 368
    :cond_b
    move/from16 v3, v17

    .line 369
    .line 370
    iput v3, v1, Ll0/j0;->m:I

    .line 371
    .line 372
    :cond_c
    iget v3, v1, Ll0/j0;->l:I

    .line 373
    .line 374
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    move-object/from16 v20, v3

    .line 379
    .line 380
    check-cast v20, Lj0/g;

    .line 381
    .line 382
    iget v3, v1, Ll0/j0;->m:I

    .line 383
    .line 384
    invoke-interface {v12, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    check-cast v3, Ljava/lang/Class;

    .line 389
    .line 390
    iget-object v4, v1, Ll0/j0;->k:Ll0/k;

    .line 391
    .line 392
    invoke-virtual {v4, v3}, Ll0/k;->e(Ljava/lang/Class;)Lj0/n;

    .line 393
    .line 394
    .line 395
    move-result-object v24

    .line 396
    new-instance v18, Ll0/k0;

    .line 397
    .line 398
    iget-object v4, v1, Ll0/j0;->k:Ll0/k;

    .line 399
    .line 400
    iget-object v5, v4, Ll0/k;->c:Lcom/bumptech/glide/f;

    .line 401
    .line 402
    iget-object v5, v5, Lcom/bumptech/glide/f;->a:Lm0/b;

    .line 403
    .line 404
    iget-object v6, v4, Ll0/k;->n:Lj0/g;

    .line 405
    .line 406
    iget v7, v4, Ll0/k;->e:I

    .line 407
    .line 408
    iget v8, v4, Ll0/k;->f:I

    .line 409
    .line 410
    iget-object v9, v4, Ll0/k;->i:Lj0/j;

    .line 411
    .line 412
    move-object/from16 v25, v3

    .line 413
    .line 414
    move-object/from16 v19, v5

    .line 415
    .line 416
    move-object/from16 v21, v6

    .line 417
    .line 418
    move/from16 v22, v7

    .line 419
    .line 420
    move/from16 v23, v8

    .line 421
    .line 422
    move-object/from16 v26, v9

    .line 423
    .line 424
    invoke-direct/range {v18 .. v26}, Ll0/k0;-><init>(Lm0/b;Lj0/g;Lj0/g;IILj0/n;Ljava/lang/Class;Lj0/j;)V

    .line 425
    .line 426
    .line 427
    move-object/from16 v5, v18

    .line 428
    .line 429
    move-object/from16 v3, v20

    .line 430
    .line 431
    iput-object v5, v1, Ll0/j0;->s:Ll0/k0;

    .line 432
    .line 433
    iget-object v4, v4, Ll0/k;->h:Lf1/i;

    .line 434
    .line 435
    invoke-virtual {v4}, Lf1/i;->a()Ln0/b;

    .line 436
    .line 437
    .line 438
    move-result-object v4

    .line 439
    iget-object v5, v1, Ll0/j0;->s:Ll0/k0;

    .line 440
    .line 441
    invoke-interface {v4, v5}, Ln0/b;->a(Lj0/g;)Ljava/io/File;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    iput-object v4, v1, Ll0/j0;->r:Ljava/io/File;

    .line 446
    .line 447
    if-eqz v4, :cond_d

    .line 448
    .line 449
    iput-object v3, v1, Ll0/j0;->n:Lj0/g;

    .line 450
    .line 451
    iget-object v3, v1, Ll0/j0;->k:Ll0/k;

    .line 452
    .line 453
    iget-object v3, v3, Ll0/k;->c:Lcom/bumptech/glide/f;

    .line 454
    .line 455
    invoke-virtual {v3}, Lcom/bumptech/glide/f;->a()Lcom/bumptech/glide/j;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    invoke-virtual {v3, v4}, Lcom/bumptech/glide/j;->f(Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v3

    .line 463
    iput-object v3, v1, Ll0/j0;->o:Ljava/util/List;

    .line 464
    .line 465
    const/4 v3, 0x0

    .line 466
    iput v3, v1, Ll0/j0;->p:I

    .line 467
    .line 468
    goto :goto_6

    .line 469
    :cond_d
    const/4 v3, 0x0

    .line 470
    :goto_6
    move/from16 v17, v3

    .line 471
    .line 472
    goto/16 :goto_3

    .line 473
    .line 474
    :catchall_2
    move-exception v0

    .line 475
    :try_start_4
    monitor-exit v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 476
    throw v0
.end method

.method public final c(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ll0/j0;->j:Ll0/m;

    .line 2
    .line 3
    iget-object v1, p0, Ll0/j0;->s:Ll0/k0;

    .line 4
    .line 5
    iget-object v2, p0, Ll0/j0;->q:Lp0/c0;

    .line 6
    .line 7
    iget-object v2, v2, Lp0/c0;->c:Lcom/bumptech/glide/load/data/e;

    .line 8
    .line 9
    sget-object v3, Lj0/a;->m:Lj0/a;

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1, v2, v3}, Ll0/m;->a(Lj0/g;Ljava/lang/Exception;Lcom/bumptech/glide/load/data/e;Lj0/a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Ll0/j0;->q:Lp0/c0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lp0/c0;->c:Lcom/bumptech/glide/load/data/e;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/bumptech/glide/load/data/e;->cancel()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final f(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Ll0/j0;->j:Ll0/m;

    .line 2
    .line 3
    iget-object v1, p0, Ll0/j0;->n:Lj0/g;

    .line 4
    .line 5
    iget-object v2, p0, Ll0/j0;->q:Lp0/c0;

    .line 6
    .line 7
    iget-object v3, v2, Lp0/c0;->c:Lcom/bumptech/glide/load/data/e;

    .line 8
    .line 9
    sget-object v4, Lj0/a;->m:Lj0/a;

    .line 10
    .line 11
    iget-object v5, p0, Ll0/j0;->s:Ll0/k0;

    .line 12
    .line 13
    move-object v2, p1

    .line 14
    invoke-virtual/range {v0 .. v5}, Ll0/m;->c(Lj0/g;Ljava/lang/Object;Lcom/bumptech/glide/load/data/e;Lj0/a;Lj0/g;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
