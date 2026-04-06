.class public Lt1/j;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lo1/e;

.field public final c:Lu1/d;

.field public final d:Lt1/n;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Lv1/c;

.field public final g:Lw1/a;

.field public final h:Lw1/a;

.field public final i:Lu1/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lo1/e;Lu1/d;Lt1/n;Ljava/util/concurrent/Executor;Lv1/c;Lw1/a;Lw1/a;Lu1/c;)V
    .locals 0
    .annotation runtime Ljavax/inject/Inject;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt1/j;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lt1/j;->b:Lo1/e;

    .line 7
    .line 8
    iput-object p3, p0, Lt1/j;->c:Lu1/d;

    .line 9
    .line 10
    iput-object p4, p0, Lt1/j;->d:Lt1/n;

    .line 11
    .line 12
    iput-object p5, p0, Lt1/j;->e:Ljava/util/concurrent/Executor;

    .line 13
    .line 14
    iput-object p6, p0, Lt1/j;->f:Lv1/c;

    .line 15
    .line 16
    iput-object p7, p0, Lt1/j;->g:Lw1/a;

    .line 17
    .line 18
    iput-object p8, p0, Lt1/j;->h:Lw1/a;

    .line 19
    .line 20
    iput-object p9, p0, Lt1/j;->i:Lu1/c;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(Ln1/x;I)V
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    invoke-virtual {v3}, Ln1/x;->a()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v2, v1, Lt1/j;->b:Lo1/e;

    .line 10
    .line 11
    check-cast v2, Lo1/k;

    .line 12
    .line 13
    invoke-virtual {v2, v0}, Lo1/k;->a(Ljava/lang/String;)Lo1/m;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v0, Lo1/c;

    .line 18
    .line 19
    const/4 v6, 0x1

    .line 20
    const-wide/16 v4, 0x0

    .line 21
    .line 22
    invoke-direct {v0, v6, v4, v5}, Lo1/c;-><init>(IJ)V

    .line 23
    .line 24
    .line 25
    move-wide v7, v4

    .line 26
    :goto_0
    new-instance v0, Lt1/g;

    .line 27
    .line 28
    const/4 v9, 0x0

    .line 29
    invoke-direct {v0, v1, v3, v9}, Lt1/g;-><init>(Lt1/j;Ln1/x;I)V

    .line 30
    .line 31
    .line 32
    iget-object v10, v1, Lt1/j;->f:Lv1/c;

    .line 33
    .line 34
    check-cast v10, Lu1/o;

    .line 35
    .line 36
    invoke-virtual {v10, v0}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_2c

    .line 47
    .line 48
    new-instance v0, Lt1/g;

    .line 49
    .line 50
    invoke-direct {v0, v1, v3, v6}, Lt1/g;-><init>(Lt1/j;Ln1/x;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v10, v0}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    move-object v11, v0

    .line 58
    check-cast v11, Ljava/lang/Iterable;

    .line 59
    .line 60
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_0

    .line 69
    .line 70
    return-void

    .line 71
    :cond_0
    const/4 v0, 0x3

    .line 72
    const-wide/16 v13, -0x1

    .line 73
    .line 74
    if-nez v2, :cond_1

    .line 75
    .line 76
    const-string v7, "Uploader"

    .line 77
    .line 78
    const-string v8, "Unknown backend for %s, deleting event batch for it..."

    .line 79
    .line 80
    invoke-static {v7, v8, v3}, Lpa/e;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    new-instance v7, Lo1/c;

    .line 84
    .line 85
    invoke-direct {v7, v0, v13, v14}, Lo1/c;-><init>(IJ)V

    .line 86
    .line 87
    .line 88
    move-object/from16 v20, v2

    .line 89
    .line 90
    move-wide/from16 v21, v4

    .line 91
    .line 92
    :goto_1
    const/4 v3, 0x2

    .line 93
    goto/16 :goto_16

    .line 94
    .line 95
    :cond_1
    new-instance v7, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v16

    .line 108
    if-eqz v16, :cond_2

    .line 109
    .line 110
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v16

    .line 114
    check-cast v16, Lu1/l;

    .line 115
    .line 116
    invoke-virtual/range {v16 .. v16}, Lu1/l;->a()Ln1/r;

    .line 117
    .line 118
    .line 119
    move-result-object v12

    .line 120
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_2
    invoke-virtual {v3}, Ln1/x;->b()[B

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    if-eqz v8, :cond_3

    .line 129
    .line 130
    move v8, v6

    .line 131
    goto :goto_3

    .line 132
    :cond_3
    move v8, v9

    .line 133
    :goto_3
    const-string v12, "proto"

    .line 134
    .line 135
    if-eqz v8, :cond_4

    .line 136
    .line 137
    iget-object v8, v1, Lt1/j;->i:Lu1/c;

    .line 138
    .line 139
    invoke-static {v8}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    new-instance v15, Lt1/i;

    .line 143
    .line 144
    invoke-direct {v15, v8, v9}, Lt1/i;-><init>(Ljava/lang/Object;I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v10, v15}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    check-cast v8, Lq1/b;

    .line 152
    .line 153
    new-instance v15, Ln1/i;

    .line 154
    .line 155
    invoke-direct {v15}, Ln1/r$a;-><init>()V

    .line 156
    .line 157
    .line 158
    new-instance v6, Ljava/util/HashMap;

    .line 159
    .line 160
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 161
    .line 162
    .line 163
    iput-object v6, v15, Ln1/i;->f:Ljava/util/HashMap;

    .line 164
    .line 165
    iget-object v6, v1, Lt1/j;->g:Lw1/a;

    .line 166
    .line 167
    invoke-interface {v6}, Lw1/a;->a()J

    .line 168
    .line 169
    .line 170
    move-result-wide v18

    .line 171
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    iput-object v6, v15, Ln1/i;->d:Ljava/lang/Long;

    .line 176
    .line 177
    iget-object v6, v1, Lt1/j;->h:Lw1/a;

    .line 178
    .line 179
    invoke-interface {v6}, Lw1/a;->a()J

    .line 180
    .line 181
    .line 182
    move-result-wide v18

    .line 183
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    iput-object v6, v15, Ln1/i;->e:Ljava/lang/Long;

    .line 188
    .line 189
    const-string v6, "GDT_CLIENT_METRICS"

    .line 190
    .line 191
    iput-object v6, v15, Ln1/i;->a:Ljava/lang/String;

    .line 192
    .line 193
    new-instance v6, Ln1/q;

    .line 194
    .line 195
    new-instance v0, Lk1/c;

    .line 196
    .line 197
    invoke-direct {v0, v12}, Lk1/c;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    sget-object v13, Ln1/u;->a:Lcom/google/firebase/encoders/proto/ProtobufEncoder;

    .line 204
    .line 205
    invoke-virtual {v13, v8}, Lcom/google/firebase/encoders/proto/ProtobufEncoder;->encode(Ljava/lang/Object;)[B

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    invoke-direct {v6, v0, v8}, Ln1/q;-><init>(Lk1/c;[B)V

    .line 210
    .line 211
    .line 212
    iput-object v6, v15, Ln1/i;->c:Ln1/q;

    .line 213
    .line 214
    invoke-virtual {v15}, Ln1/i;->c()Ln1/j;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    move-object v6, v2

    .line 219
    check-cast v6, Ll1/c;

    .line 220
    .line 221
    invoke-virtual {v6, v0}, Ll1/c;->a(Ln1/r;)Ln1/r;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    :cond_4
    new-instance v0, Lo1/a;

    .line 229
    .line 230
    invoke-direct {v0}, Lo1/f$a;-><init>()V

    .line 231
    .line 232
    .line 233
    iput-object v7, v0, Lo1/a;->a:Ljava/util/ArrayList;

    .line 234
    .line 235
    invoke-virtual {v3}, Ln1/x;->b()[B

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    iput-object v6, v0, Lo1/a;->b:[B

    .line 240
    .line 241
    iget-object v6, v0, Lo1/a;->a:Ljava/util/ArrayList;

    .line 242
    .line 243
    const-string v7, ""

    .line 244
    .line 245
    if-nez v6, :cond_5

    .line 246
    .line 247
    const-string v6, " events"

    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_5
    move-object v6, v7

    .line 251
    :goto_4
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 252
    .line 253
    .line 254
    move-result v8

    .line 255
    const-string v13, "Missing required properties:"

    .line 256
    .line 257
    if-eqz v8, :cond_2b

    .line 258
    .line 259
    new-instance v6, Lo1/b;

    .line 260
    .line 261
    iget-object v8, v0, Lo1/a;->a:Ljava/util/ArrayList;

    .line 262
    .line 263
    iget-object v0, v0, Lo1/a;->b:[B

    .line 264
    .line 265
    invoke-direct {v6, v8, v0}, Lo1/b;-><init>(Ljava/lang/Iterable;[B)V

    .line 266
    .line 267
    .line 268
    move-object v0, v2

    .line 269
    check-cast v0, Ll1/c;

    .line 270
    .line 271
    new-instance v8, Ljava/util/HashMap;

    .line 272
    .line 273
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 274
    .line 275
    .line 276
    iget-object v14, v6, Lo1/b;->a:Ljava/lang/Iterable;

    .line 277
    .line 278
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 279
    .line 280
    .line 281
    move-result-object v14

    .line 282
    :goto_5
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 283
    .line 284
    .line 285
    move-result v15

    .line 286
    if-eqz v15, :cond_7

    .line 287
    .line 288
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v15

    .line 292
    check-cast v15, Ln1/r;

    .line 293
    .line 294
    invoke-virtual {v15}, Ln1/r;->k()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v9

    .line 298
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v20

    .line 302
    if-nez v20, :cond_6

    .line 303
    .line 304
    new-instance v1, Ljava/util/ArrayList;

    .line 305
    .line 306
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v1, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    invoke-virtual {v8, v9, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_6
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    check-cast v1, Ljava/util/List;

    .line 321
    .line 322
    invoke-interface {v1, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    :goto_6
    const/4 v9, 0x0

    .line 326
    move-object/from16 v1, p0

    .line 327
    .line 328
    goto :goto_5

    .line 329
    :cond_7
    new-instance v1, Ljava/util/ArrayList;

    .line 330
    .line 331
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v8}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 335
    .line 336
    .line 337
    move-result-object v8

    .line 338
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 339
    .line 340
    .line 341
    move-result-object v8

    .line 342
    :goto_7
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 343
    .line 344
    .line 345
    move-result v9

    .line 346
    const-string v15, "CctTransportBackend"

    .line 347
    .line 348
    if-eqz v9, :cond_1a

    .line 349
    .line 350
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v9

    .line 354
    check-cast v9, Ljava/util/Map$Entry;

    .line 355
    .line 356
    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v20

    .line 360
    move-object/from16 v14, v20

    .line 361
    .line 362
    check-cast v14, Ljava/util/List;

    .line 363
    .line 364
    move-object/from16 v20, v2

    .line 365
    .line 366
    const/4 v2, 0x0

    .line 367
    invoke-interface {v14, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v14

    .line 371
    check-cast v14, Ln1/r;

    .line 372
    .line 373
    new-instance v2, Lm1/b0;

    .line 374
    .line 375
    invoke-direct {v2}, Lm1/p0$a;-><init>()V

    .line 376
    .line 377
    .line 378
    sget-object v3, Lm1/u0;->j:Lm1/u0;

    .line 379
    .line 380
    iput-object v3, v2, Lm1/b0;->g:Lm1/u0;

    .line 381
    .line 382
    iget-object v3, v0, Ll1/c;->f:Lw1/a;

    .line 383
    .line 384
    invoke-interface {v3}, Lw1/a;->a()J

    .line 385
    .line 386
    .line 387
    move-result-wide v21

    .line 388
    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    iput-object v3, v2, Lm1/b0;->a:Ljava/lang/Long;

    .line 393
    .line 394
    iget-object v3, v0, Ll1/c;->e:Lw1/a;

    .line 395
    .line 396
    invoke-interface {v3}, Lw1/a;->a()J

    .line 397
    .line 398
    .line 399
    move-result-wide v21

    .line 400
    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    iput-object v3, v2, Lm1/b0;->b:Ljava/lang/Long;

    .line 405
    .line 406
    new-instance v3, Lm1/p;

    .line 407
    .line 408
    invoke-direct {v3}, Lm1/h0$a;-><init>()V

    .line 409
    .line 410
    .line 411
    move-wide/from16 v21, v4

    .line 412
    .line 413
    sget-object v4, Lm1/i0;->j:Lm1/i0;

    .line 414
    .line 415
    iput-object v4, v3, Lm1/p;->a:Lm1/i0;

    .line 416
    .line 417
    new-instance v4, Lm1/m;

    .line 418
    .line 419
    invoke-direct {v4}, Lm1/a$a;-><init>()V

    .line 420
    .line 421
    .line 422
    const-string v5, "sdk-version"

    .line 423
    .line 424
    invoke-virtual {v14, v5}, Ln1/r;->h(Ljava/lang/String;)I

    .line 425
    .line 426
    .line 427
    move-result v5

    .line 428
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 429
    .line 430
    .line 431
    move-result-object v5

    .line 432
    iput-object v5, v4, Lm1/m;->a:Ljava/lang/Integer;

    .line 433
    .line 434
    const-string v5, "model"

    .line 435
    .line 436
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v5

    .line 440
    iput-object v5, v4, Lm1/m;->b:Ljava/lang/String;

    .line 441
    .line 442
    const-string v5, "hardware"

    .line 443
    .line 444
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v5

    .line 448
    iput-object v5, v4, Lm1/m;->c:Ljava/lang/String;

    .line 449
    .line 450
    const-string v5, "device"

    .line 451
    .line 452
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    iput-object v5, v4, Lm1/m;->d:Ljava/lang/String;

    .line 457
    .line 458
    const-string v5, "product"

    .line 459
    .line 460
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v5

    .line 464
    iput-object v5, v4, Lm1/m;->e:Ljava/lang/String;

    .line 465
    .line 466
    const-string v5, "os-uild"

    .line 467
    .line 468
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v5

    .line 472
    iput-object v5, v4, Lm1/m;->f:Ljava/lang/String;

    .line 473
    .line 474
    const-string v5, "manufacturer"

    .line 475
    .line 476
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v5

    .line 480
    iput-object v5, v4, Lm1/m;->g:Ljava/lang/String;

    .line 481
    .line 482
    const-string v5, "fingerprint"

    .line 483
    .line 484
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v5

    .line 488
    iput-object v5, v4, Lm1/m;->h:Ljava/lang/String;

    .line 489
    .line 490
    const-string v5, "country"

    .line 491
    .line 492
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v5

    .line 496
    iput-object v5, v4, Lm1/m;->j:Ljava/lang/String;

    .line 497
    .line 498
    const-string v5, "locale"

    .line 499
    .line 500
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v5

    .line 504
    iput-object v5, v4, Lm1/m;->i:Ljava/lang/String;

    .line 505
    .line 506
    const-string v5, "mcc_mnc"

    .line 507
    .line 508
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v5

    .line 512
    iput-object v5, v4, Lm1/m;->k:Ljava/lang/String;

    .line 513
    .line 514
    const-string v5, "application_build"

    .line 515
    .line 516
    invoke-virtual {v14, v5}, Ln1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v35

    .line 520
    new-instance v23, Lm1/n;

    .line 521
    .line 522
    iget-object v5, v4, Lm1/m;->a:Ljava/lang/Integer;

    .line 523
    .line 524
    iget-object v14, v4, Lm1/m;->b:Ljava/lang/String;

    .line 525
    .line 526
    move-object/from16 v24, v5

    .line 527
    .line 528
    iget-object v5, v4, Lm1/m;->c:Ljava/lang/String;

    .line 529
    .line 530
    move-object/from16 v26, v5

    .line 531
    .line 532
    iget-object v5, v4, Lm1/m;->d:Ljava/lang/String;

    .line 533
    .line 534
    move-object/from16 v27, v5

    .line 535
    .line 536
    iget-object v5, v4, Lm1/m;->e:Ljava/lang/String;

    .line 537
    .line 538
    move-object/from16 v28, v5

    .line 539
    .line 540
    iget-object v5, v4, Lm1/m;->f:Ljava/lang/String;

    .line 541
    .line 542
    move-object/from16 v29, v5

    .line 543
    .line 544
    iget-object v5, v4, Lm1/m;->g:Ljava/lang/String;

    .line 545
    .line 546
    move-object/from16 v30, v5

    .line 547
    .line 548
    iget-object v5, v4, Lm1/m;->h:Ljava/lang/String;

    .line 549
    .line 550
    move-object/from16 v31, v5

    .line 551
    .line 552
    iget-object v5, v4, Lm1/m;->i:Ljava/lang/String;

    .line 553
    .line 554
    move-object/from16 v32, v5

    .line 555
    .line 556
    iget-object v5, v4, Lm1/m;->j:Ljava/lang/String;

    .line 557
    .line 558
    iget-object v4, v4, Lm1/m;->k:Ljava/lang/String;

    .line 559
    .line 560
    move-object/from16 v34, v4

    .line 561
    .line 562
    move-object/from16 v33, v5

    .line 563
    .line 564
    move-object/from16 v25, v14

    .line 565
    .line 566
    invoke-direct/range {v23 .. v35}, Lm1/n;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    move-object/from16 v4, v23

    .line 570
    .line 571
    new-instance v5, Lm1/q;

    .line 572
    .line 573
    iget-object v3, v3, Lm1/p;->a:Lm1/i0;

    .line 574
    .line 575
    invoke-direct {v5, v3, v4}, Lm1/q;-><init>(Lm1/i0;Lm1/n;)V

    .line 576
    .line 577
    .line 578
    iput-object v5, v2, Lm1/b0;->c:Lm1/q;

    .line 579
    .line 580
    :try_start_0
    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 581
    .line 582
    .line 583
    move-result-object v3

    .line 584
    check-cast v3, Ljava/lang/String;

    .line 585
    .line 586
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 587
    .line 588
    .line 589
    move-result v3

    .line 590
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    iput-object v3, v2, Lm1/b0;->d:Ljava/lang/Integer;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 595
    .line 596
    goto :goto_8

    .line 597
    :catch_0
    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    check-cast v3, Ljava/lang/String;

    .line 602
    .line 603
    iput-object v3, v2, Lm1/b0;->e:Ljava/lang/String;

    .line 604
    .line 605
    :goto_8
    new-instance v3, Ljava/util/ArrayList;

    .line 606
    .line 607
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 608
    .line 609
    .line 610
    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v4

    .line 614
    check-cast v4, Ljava/util/List;

    .line 615
    .line 616
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 617
    .line 618
    .line 619
    move-result-object v4

    .line 620
    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 621
    .line 622
    .line 623
    move-result v5

    .line 624
    if-eqz v5, :cond_16

    .line 625
    .line 626
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v5

    .line 630
    check-cast v5, Ln1/r;

    .line 631
    .line 632
    invoke-virtual {v5}, Ln1/r;->d()Ln1/q;

    .line 633
    .line 634
    .line 635
    move-result-object v9

    .line 636
    iget-object v14, v9, Ln1/q;->a:Lk1/c;

    .line 637
    .line 638
    iget-object v9, v9, Ln1/q;->b:[B

    .line 639
    .line 640
    move-object/from16 v23, v4

    .line 641
    .line 642
    new-instance v4, Lk1/c;

    .line 643
    .line 644
    invoke-direct {v4, v12}, Lk1/c;-><init>(Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v14, v4}, Lk1/c;->equals(Ljava/lang/Object;)Z

    .line 648
    .line 649
    .line 650
    move-result v4

    .line 651
    if-eqz v4, :cond_8

    .line 652
    .line 653
    new-instance v4, Lm1/z;

    .line 654
    .line 655
    invoke-direct {v4}, Lm1/o0$a;-><init>()V

    .line 656
    .line 657
    .line 658
    iput-object v9, v4, Lm1/z;->e:[B

    .line 659
    .line 660
    move-object/from16 v24, v7

    .line 661
    .line 662
    goto :goto_a

    .line 663
    :cond_8
    new-instance v4, Lk1/c;

    .line 664
    .line 665
    move-object/from16 v24, v7

    .line 666
    .line 667
    const-string v7, "json"

    .line 668
    .line 669
    invoke-direct {v4, v7}, Lk1/c;-><init>(Ljava/lang/String;)V

    .line 670
    .line 671
    .line 672
    invoke-virtual {v14, v4}, Lk1/c;->equals(Ljava/lang/Object;)Z

    .line 673
    .line 674
    .line 675
    move-result v4

    .line 676
    if-eqz v4, :cond_15

    .line 677
    .line 678
    new-instance v4, Ljava/lang/String;

    .line 679
    .line 680
    const-string v7, "UTF-8"

    .line 681
    .line 682
    invoke-static {v7}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 683
    .line 684
    .line 685
    move-result-object v7

    .line 686
    invoke-direct {v4, v9, v7}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 687
    .line 688
    .line 689
    new-instance v7, Lm1/z;

    .line 690
    .line 691
    invoke-direct {v7}, Lm1/o0$a;-><init>()V

    .line 692
    .line 693
    .line 694
    iput-object v4, v7, Lm1/z;->f:Ljava/lang/String;

    .line 695
    .line 696
    move-object v4, v7

    .line 697
    :goto_a
    invoke-virtual {v5}, Ln1/r;->e()J

    .line 698
    .line 699
    .line 700
    move-result-wide v25

    .line 701
    invoke-static/range {v25 .. v26}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 702
    .line 703
    .line 704
    move-result-object v7

    .line 705
    iput-object v7, v4, Lm1/z;->a:Ljava/lang/Long;

    .line 706
    .line 707
    invoke-virtual {v5}, Ln1/r;->l()J

    .line 708
    .line 709
    .line 710
    move-result-wide v25

    .line 711
    invoke-static/range {v25 .. v26}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 712
    .line 713
    .line 714
    move-result-object v7

    .line 715
    iput-object v7, v4, Lm1/z;->d:Ljava/lang/Long;

    .line 716
    .line 717
    const-string v7, "tz-offset"

    .line 718
    .line 719
    invoke-virtual {v5}, Ln1/r;->b()Ljava/util/Map;

    .line 720
    .line 721
    .line 722
    move-result-object v9

    .line 723
    invoke-interface {v9, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v7

    .line 727
    check-cast v7, Ljava/lang/String;

    .line 728
    .line 729
    if-nez v7, :cond_9

    .line 730
    .line 731
    const-wide/16 v25, 0x0

    .line 732
    .line 733
    goto :goto_b

    .line 734
    :cond_9
    invoke-static {v7}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 735
    .line 736
    .line 737
    move-result-object v7

    .line 738
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 739
    .line 740
    .line 741
    move-result-wide v25

    .line 742
    :goto_b
    invoke-static/range {v25 .. v26}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 743
    .line 744
    .line 745
    move-result-object v7

    .line 746
    iput-object v7, v4, Lm1/z;->g:Ljava/lang/Long;

    .line 747
    .line 748
    new-instance v7, Lm1/e0;

    .line 749
    .line 750
    invoke-direct {v7}, Lm1/r0$a;-><init>()V

    .line 751
    .line 752
    .line 753
    const-string v9, "net-type"

    .line 754
    .line 755
    invoke-virtual {v5, v9}, Ln1/r;->h(Ljava/lang/String;)I

    .line 756
    .line 757
    .line 758
    move-result v9

    .line 759
    sget-object v14, Lm1/t0;->j:Landroid/util/SparseArray;

    .line 760
    .line 761
    invoke-virtual {v14, v9}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 762
    .line 763
    .line 764
    move-result-object v9

    .line 765
    check-cast v9, Lm1/t0;

    .line 766
    .line 767
    iput-object v9, v7, Lm1/e0;->a:Lm1/t0;

    .line 768
    .line 769
    const-string v9, "mobile-subtype"

    .line 770
    .line 771
    invoke-virtual {v5, v9}, Ln1/r;->h(Ljava/lang/String;)I

    .line 772
    .line 773
    .line 774
    move-result v9

    .line 775
    sget-object v14, Lm1/s0;->j:Landroid/util/SparseArray;

    .line 776
    .line 777
    invoke-virtual {v14, v9}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 778
    .line 779
    .line 780
    move-result-object v9

    .line 781
    check-cast v9, Lm1/s0;

    .line 782
    .line 783
    new-instance v14, Lm1/f0;

    .line 784
    .line 785
    iget-object v7, v7, Lm1/e0;->a:Lm1/t0;

    .line 786
    .line 787
    invoke-direct {v14, v7, v9}, Lm1/f0;-><init>(Lm1/t0;Lm1/s0;)V

    .line 788
    .line 789
    .line 790
    iput-object v14, v4, Lm1/z;->h:Lm1/f0;

    .line 791
    .line 792
    invoke-virtual {v5}, Ln1/r;->c()Ljava/lang/Integer;

    .line 793
    .line 794
    .line 795
    move-result-object v7

    .line 796
    if-eqz v7, :cond_a

    .line 797
    .line 798
    invoke-virtual {v5}, Ln1/r;->c()Ljava/lang/Integer;

    .line 799
    .line 800
    .line 801
    move-result-object v7

    .line 802
    iput-object v7, v4, Lm1/z;->b:Ljava/lang/Integer;

    .line 803
    .line 804
    :cond_a
    invoke-virtual {v5}, Ln1/r;->i()Ljava/lang/Integer;

    .line 805
    .line 806
    .line 807
    move-result-object v7

    .line 808
    if-eqz v7, :cond_b

    .line 809
    .line 810
    new-instance v7, Lm1/r;

    .line 811
    .line 812
    invoke-direct {v7}, Lm1/j0$a;-><init>()V

    .line 813
    .line 814
    .line 815
    new-instance v7, Lm1/x;

    .line 816
    .line 817
    invoke-direct {v7}, Lm1/n0$a;-><init>()V

    .line 818
    .line 819
    .line 820
    new-instance v7, Lm1/v;

    .line 821
    .line 822
    invoke-direct {v7}, Lm1/m0$a;-><init>()V

    .line 823
    .line 824
    .line 825
    invoke-virtual {v5}, Ln1/r;->i()Ljava/lang/Integer;

    .line 826
    .line 827
    .line 828
    move-result-object v7

    .line 829
    new-instance v9, Lm1/w;

    .line 830
    .line 831
    invoke-direct {v9, v7}, Lm1/w;-><init>(Ljava/lang/Integer;)V

    .line 832
    .line 833
    .line 834
    new-instance v7, Lm1/y;

    .line 835
    .line 836
    invoke-direct {v7, v9}, Lm1/y;-><init>(Lm1/w;)V

    .line 837
    .line 838
    .line 839
    sget-object v9, Lm1/k0;->j:Lm1/k0;

    .line 840
    .line 841
    new-instance v9, Lm1/s;

    .line 842
    .line 843
    invoke-direct {v9, v7}, Lm1/s;-><init>(Lm1/y;)V

    .line 844
    .line 845
    .line 846
    iput-object v9, v4, Lm1/z;->c:Lm1/s;

    .line 847
    .line 848
    :cond_b
    invoke-virtual {v5}, Ln1/r;->f()[B

    .line 849
    .line 850
    .line 851
    move-result-object v7

    .line 852
    if-nez v7, :cond_c

    .line 853
    .line 854
    invoke-virtual {v5}, Ln1/r;->g()[B

    .line 855
    .line 856
    .line 857
    move-result-object v7

    .line 858
    if-eqz v7, :cond_f

    .line 859
    .line 860
    :cond_c
    new-instance v7, Lm1/t;

    .line 861
    .line 862
    invoke-direct {v7}, Lm1/l0$a;-><init>()V

    .line 863
    .line 864
    .line 865
    invoke-virtual {v5}, Ln1/r;->f()[B

    .line 866
    .line 867
    .line 868
    move-result-object v9

    .line 869
    if-eqz v9, :cond_d

    .line 870
    .line 871
    invoke-virtual {v5}, Ln1/r;->f()[B

    .line 872
    .line 873
    .line 874
    move-result-object v9

    .line 875
    iput-object v9, v7, Lm1/t;->a:[B

    .line 876
    .line 877
    :cond_d
    invoke-virtual {v5}, Ln1/r;->g()[B

    .line 878
    .line 879
    .line 880
    move-result-object v9

    .line 881
    if-eqz v9, :cond_e

    .line 882
    .line 883
    invoke-virtual {v5}, Ln1/r;->g()[B

    .line 884
    .line 885
    .line 886
    move-result-object v5

    .line 887
    iput-object v5, v7, Lm1/t;->b:[B

    .line 888
    .line 889
    :cond_e
    new-instance v5, Lm1/u;

    .line 890
    .line 891
    iget-object v9, v7, Lm1/t;->a:[B

    .line 892
    .line 893
    iget-object v7, v7, Lm1/t;->b:[B

    .line 894
    .line 895
    invoke-direct {v5, v9, v7}, Lm1/u;-><init>([B[B)V

    .line 896
    .line 897
    .line 898
    iput-object v5, v4, Lm1/z;->i:Lm1/u;

    .line 899
    .line 900
    :cond_f
    iget-object v5, v4, Lm1/z;->a:Ljava/lang/Long;

    .line 901
    .line 902
    if-nez v5, :cond_10

    .line 903
    .line 904
    const-string v5, " eventTimeMs"

    .line 905
    .line 906
    goto :goto_c

    .line 907
    :cond_10
    move-object/from16 v5, v24

    .line 908
    .line 909
    :goto_c
    iget-object v7, v4, Lm1/z;->d:Ljava/lang/Long;

    .line 910
    .line 911
    if-nez v7, :cond_11

    .line 912
    .line 913
    const-string v7, " eventUptimeMs"

    .line 914
    .line 915
    invoke-virtual {v5, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 916
    .line 917
    .line 918
    move-result-object v5

    .line 919
    :cond_11
    iget-object v7, v4, Lm1/z;->g:Ljava/lang/Long;

    .line 920
    .line 921
    if-nez v7, :cond_12

    .line 922
    .line 923
    const-string v7, " timezoneOffsetSeconds"

    .line 924
    .line 925
    invoke-static {v5, v7}, Landroidx/compose/foundation/b;->s(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 926
    .line 927
    .line 928
    move-result-object v5

    .line 929
    :cond_12
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 930
    .line 931
    .line 932
    move-result v7

    .line 933
    if-eqz v7, :cond_14

    .line 934
    .line 935
    new-instance v25, Lm1/a0;

    .line 936
    .line 937
    iget-object v5, v4, Lm1/z;->a:Ljava/lang/Long;

    .line 938
    .line 939
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 940
    .line 941
    .line 942
    move-result-wide v26

    .line 943
    iget-object v5, v4, Lm1/z;->b:Ljava/lang/Integer;

    .line 944
    .line 945
    iget-object v7, v4, Lm1/z;->c:Lm1/s;

    .line 946
    .line 947
    iget-object v9, v4, Lm1/z;->d:Ljava/lang/Long;

    .line 948
    .line 949
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 950
    .line 951
    .line 952
    move-result-wide v30

    .line 953
    iget-object v9, v4, Lm1/z;->e:[B

    .line 954
    .line 955
    iget-object v14, v4, Lm1/z;->f:Ljava/lang/String;

    .line 956
    .line 957
    move-object/from16 v28, v5

    .line 958
    .line 959
    iget-object v5, v4, Lm1/z;->g:Ljava/lang/Long;

    .line 960
    .line 961
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 962
    .line 963
    .line 964
    move-result-wide v34

    .line 965
    iget-object v5, v4, Lm1/z;->h:Lm1/f0;

    .line 966
    .line 967
    iget-object v4, v4, Lm1/z;->i:Lm1/u;

    .line 968
    .line 969
    move-object/from16 v37, v4

    .line 970
    .line 971
    move-object/from16 v36, v5

    .line 972
    .line 973
    move-object/from16 v29, v7

    .line 974
    .line 975
    move-object/from16 v32, v9

    .line 976
    .line 977
    move-object/from16 v33, v14

    .line 978
    .line 979
    invoke-direct/range {v25 .. v37}, Lm1/a0;-><init>(JLjava/lang/Integer;Lm1/j0;J[BLjava/lang/String;JLm1/r0;Lm1/l0;)V

    .line 980
    .line 981
    .line 982
    move-object/from16 v4, v25

    .line 983
    .line 984
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 985
    .line 986
    .line 987
    :cond_13
    :goto_d
    move-object/from16 v4, v23

    .line 988
    .line 989
    move-object/from16 v7, v24

    .line 990
    .line 991
    goto/16 :goto_9

    .line 992
    .line 993
    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 994
    .line 995
    invoke-virtual {v13, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 996
    .line 997
    .line 998
    move-result-object v1

    .line 999
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1000
    .line 1001
    .line 1002
    throw v0

    .line 1003
    :cond_15
    invoke-static {v15}, Lpa/e;->E(Ljava/lang/String;)Ljava/lang/String;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v4

    .line 1007
    const/4 v5, 0x5

    .line 1008
    invoke-static {v4, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1009
    .line 1010
    .line 1011
    move-result v7

    .line 1012
    if-eqz v7, :cond_13

    .line 1013
    .line 1014
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1015
    .line 1016
    const-string v9, "Received event of unsupported encoding "

    .line 1017
    .line 1018
    invoke-direct {v7, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1019
    .line 1020
    .line 1021
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1022
    .line 1023
    .line 1024
    const-string v9, ". Skipping..."

    .line 1025
    .line 1026
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1027
    .line 1028
    .line 1029
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v7

    .line 1033
    invoke-static {v4, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1034
    .line 1035
    .line 1036
    goto :goto_d

    .line 1037
    :cond_16
    move-object/from16 v24, v7

    .line 1038
    .line 1039
    iput-object v3, v2, Lm1/b0;->f:Ljava/util/ArrayList;

    .line 1040
    .line 1041
    iget-object v3, v2, Lm1/b0;->a:Ljava/lang/Long;

    .line 1042
    .line 1043
    if-nez v3, :cond_17

    .line 1044
    .line 1045
    const-string v3, " requestTimeMs"

    .line 1046
    .line 1047
    goto :goto_e

    .line 1048
    :cond_17
    move-object/from16 v3, v24

    .line 1049
    .line 1050
    :goto_e
    iget-object v4, v2, Lm1/b0;->b:Ljava/lang/Long;

    .line 1051
    .line 1052
    if-nez v4, :cond_18

    .line 1053
    .line 1054
    const-string v4, " requestUptimeMs"

    .line 1055
    .line 1056
    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v3

    .line 1060
    :cond_18
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 1061
    .line 1062
    .line 1063
    move-result v4

    .line 1064
    if-eqz v4, :cond_19

    .line 1065
    .line 1066
    new-instance v25, Lm1/c0;

    .line 1067
    .line 1068
    iget-object v3, v2, Lm1/b0;->a:Ljava/lang/Long;

    .line 1069
    .line 1070
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 1071
    .line 1072
    .line 1073
    move-result-wide v26

    .line 1074
    iget-object v3, v2, Lm1/b0;->b:Ljava/lang/Long;

    .line 1075
    .line 1076
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 1077
    .line 1078
    .line 1079
    move-result-wide v28

    .line 1080
    iget-object v3, v2, Lm1/b0;->c:Lm1/q;

    .line 1081
    .line 1082
    iget-object v4, v2, Lm1/b0;->d:Ljava/lang/Integer;

    .line 1083
    .line 1084
    iget-object v5, v2, Lm1/b0;->e:Ljava/lang/String;

    .line 1085
    .line 1086
    iget-object v7, v2, Lm1/b0;->f:Ljava/util/ArrayList;

    .line 1087
    .line 1088
    iget-object v2, v2, Lm1/b0;->g:Lm1/u0;

    .line 1089
    .line 1090
    move-object/from16 v34, v2

    .line 1091
    .line 1092
    move-object/from16 v30, v3

    .line 1093
    .line 1094
    move-object/from16 v31, v4

    .line 1095
    .line 1096
    move-object/from16 v32, v5

    .line 1097
    .line 1098
    move-object/from16 v33, v7

    .line 1099
    .line 1100
    invoke-direct/range {v25 .. v34}, Lm1/c0;-><init>(JJLm1/h0;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lm1/u0;)V

    .line 1101
    .line 1102
    .line 1103
    move-object/from16 v2, v25

    .line 1104
    .line 1105
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1106
    .line 1107
    .line 1108
    move-object/from16 v3, p1

    .line 1109
    .line 1110
    move-object/from16 v2, v20

    .line 1111
    .line 1112
    move-wide/from16 v4, v21

    .line 1113
    .line 1114
    move-object/from16 v7, v24

    .line 1115
    .line 1116
    goto/16 :goto_7

    .line 1117
    .line 1118
    :cond_19
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1119
    .line 1120
    invoke-virtual {v13, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v1

    .line 1124
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1125
    .line 1126
    .line 1127
    throw v0

    .line 1128
    :cond_1a
    move-object/from16 v20, v2

    .line 1129
    .line 1130
    move-wide/from16 v21, v4

    .line 1131
    .line 1132
    const/4 v5, 0x5

    .line 1133
    new-instance v2, Lm1/o;

    .line 1134
    .line 1135
    invoke-direct {v2, v1}, Lm1/o;-><init>(Ljava/util/ArrayList;)V

    .line 1136
    .line 1137
    .line 1138
    iget-object v1, v0, Ll1/c;->d:Ljava/net/URL;

    .line 1139
    .line 1140
    const/4 v3, 0x0

    .line 1141
    iget-object v4, v6, Lo1/b;->b:[B

    .line 1142
    .line 1143
    if-eqz v4, :cond_1d

    .line 1144
    .line 1145
    :try_start_1
    invoke-static {v4}, Ll1/a;->a([B)Ll1/a;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v4

    .line 1149
    iget-object v6, v4, Ll1/a;->b:Ljava/lang/String;

    .line 1150
    .line 1151
    if-eqz v6, :cond_1b

    .line 1152
    .line 1153
    goto :goto_f

    .line 1154
    :cond_1b
    move-object v6, v3

    .line 1155
    :goto_f
    iget-object v4, v4, Ll1/a;->a:Ljava/lang/String;

    .line 1156
    .line 1157
    if-eqz v4, :cond_1c

    .line 1158
    .line 1159
    invoke-static {v4}, Ll1/c;->b(Ljava/lang/String;)Ljava/net/URL;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 1163
    :cond_1c
    :goto_10
    const/4 v4, 0x3

    .line 1164
    goto :goto_12

    .line 1165
    :catch_1
    new-instance v0, Lo1/c;

    .line 1166
    .line 1167
    const-wide/16 v1, -0x1

    .line 1168
    .line 1169
    const/4 v4, 0x3

    .line 1170
    invoke-direct {v0, v4, v1, v2}, Lo1/c;-><init>(IJ)V

    .line 1171
    .line 1172
    .line 1173
    :goto_11
    move-object v7, v0

    .line 1174
    goto/16 :goto_1

    .line 1175
    .line 1176
    :cond_1d
    move-object v6, v3

    .line 1177
    goto :goto_10

    .line 1178
    :goto_12
    :try_start_2
    new-instance v7, Ll0/h;

    .line 1179
    .line 1180
    invoke-direct {v7, v1, v2, v6, v4}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1181
    .line 1182
    .line 1183
    new-instance v1, Landroidx/activity/compose/b;

    .line 1184
    .line 1185
    const/16 v2, 0x1a

    .line 1186
    .line 1187
    invoke-direct {v1, v0, v2}, Landroidx/activity/compose/b;-><init>(Ljava/lang/Object;I)V

    .line 1188
    .line 1189
    .line 1190
    move v14, v5

    .line 1191
    :cond_1e
    invoke-virtual {v1, v7}, Landroidx/activity/compose/b;->b(Ll0/h;)Ll1/b;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v0

    .line 1195
    iget-object v2, v0, Ll1/b;->b:Ljava/net/URL;

    .line 1196
    .line 1197
    if-eqz v2, :cond_1f

    .line 1198
    .line 1199
    const-string v4, "Following redirect to: %s"

    .line 1200
    .line 1201
    invoke-static {v15, v4, v2}, Lpa/e;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1202
    .line 1203
    .line 1204
    new-instance v4, Ll0/h;

    .line 1205
    .line 1206
    iget-object v5, v7, Ll0/h;->l:Ljava/lang/Object;

    .line 1207
    .line 1208
    check-cast v5, Lm1/o;

    .line 1209
    .line 1210
    iget-object v6, v7, Ll0/h;->m:Ljava/lang/Object;

    .line 1211
    .line 1212
    check-cast v6, Ljava/lang/String;

    .line 1213
    .line 1214
    const/4 v7, 0x3

    .line 1215
    invoke-direct {v4, v2, v5, v6, v7}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1216
    .line 1217
    .line 1218
    move-object v7, v4

    .line 1219
    goto :goto_13

    .line 1220
    :cond_1f
    move-object v7, v3

    .line 1221
    :goto_13
    if-eqz v7, :cond_20

    .line 1222
    .line 1223
    add-int/lit8 v14, v14, -0x1

    .line 1224
    .line 1225
    const/4 v2, 0x1

    .line 1226
    if-ge v14, v2, :cond_1e

    .line 1227
    .line 1228
    :cond_20
    iget v1, v0, Ll1/b;->a:I

    .line 1229
    .line 1230
    const/16 v2, 0xc8

    .line 1231
    .line 1232
    if-ne v1, v2, :cond_21

    .line 1233
    .line 1234
    iget-wide v0, v0, Ll1/b;->c:J

    .line 1235
    .line 1236
    new-instance v2, Lo1/c;

    .line 1237
    .line 1238
    const/4 v3, 0x1

    .line 1239
    invoke-direct {v2, v3, v0, v1}, Lo1/c;-><init>(IJ)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 1240
    .line 1241
    .line 1242
    move-object v7, v2

    .line 1243
    goto/16 :goto_1

    .line 1244
    .line 1245
    :catch_2
    move-exception v0

    .line 1246
    goto :goto_15

    .line 1247
    :cond_21
    const/16 v0, 0x1f4

    .line 1248
    .line 1249
    if-ge v1, v0, :cond_22

    .line 1250
    .line 1251
    const/16 v0, 0x194

    .line 1252
    .line 1253
    if-ne v1, v0, :cond_23

    .line 1254
    .line 1255
    :cond_22
    const-wide/16 v1, -0x1

    .line 1256
    .line 1257
    goto :goto_14

    .line 1258
    :cond_23
    const/16 v0, 0x190

    .line 1259
    .line 1260
    if-ne v1, v0, :cond_24

    .line 1261
    .line 1262
    :try_start_3
    new-instance v0, Lo1/c;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    .line 1263
    .line 1264
    const-wide/16 v1, -0x1

    .line 1265
    .line 1266
    const/4 v3, 0x4

    .line 1267
    :try_start_4
    invoke-direct {v0, v3, v1, v2}, Lo1/c;-><init>(IJ)V

    .line 1268
    .line 1269
    .line 1270
    goto :goto_11

    .line 1271
    :catch_3
    move-exception v0

    .line 1272
    const-wide/16 v1, -0x1

    .line 1273
    .line 1274
    goto :goto_15

    .line 1275
    :cond_24
    const-wide/16 v1, -0x1

    .line 1276
    .line 1277
    new-instance v0, Lo1/c;

    .line 1278
    .line 1279
    const/4 v4, 0x3

    .line 1280
    invoke-direct {v0, v4, v1, v2}, Lo1/c;-><init>(IJ)V

    .line 1281
    .line 1282
    .line 1283
    goto :goto_11

    .line 1284
    :goto_14
    new-instance v0, Lo1/c;

    .line 1285
    .line 1286
    const/4 v3, 0x2

    .line 1287
    invoke-direct {v0, v3, v1, v2}, Lo1/c;-><init>(IJ)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 1288
    .line 1289
    .line 1290
    goto :goto_11

    .line 1291
    :goto_15
    const-string v1, "Could not make request to the backend"

    .line 1292
    .line 1293
    invoke-static {v15, v1, v0}, Lpa/e;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 1294
    .line 1295
    .line 1296
    new-instance v0, Lo1/c;

    .line 1297
    .line 1298
    const-wide/16 v1, -0x1

    .line 1299
    .line 1300
    const/4 v3, 0x2

    .line 1301
    invoke-direct {v0, v3, v1, v2}, Lo1/c;-><init>(IJ)V

    .line 1302
    .line 1303
    .line 1304
    move-object v7, v0

    .line 1305
    :goto_16
    iget v0, v7, Lo1/c;->a:I

    .line 1306
    .line 1307
    if-ne v0, v3, :cond_25

    .line 1308
    .line 1309
    new-instance v0, Lcom/google/firebase/crashlytics/internal/a;

    .line 1310
    .line 1311
    move-object/from16 v1, p0

    .line 1312
    .line 1313
    move-object/from16 v3, p1

    .line 1314
    .line 1315
    move-object v2, v11

    .line 1316
    move-wide/from16 v4, v21

    .line 1317
    .line 1318
    invoke-direct/range {v0 .. v5}, Lcom/google/firebase/crashlytics/internal/a;-><init>(Lt1/j;Ljava/lang/Iterable;Ln1/x;J)V

    .line 1319
    .line 1320
    .line 1321
    invoke-virtual {v10, v0}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 1322
    .line 1323
    .line 1324
    iget-object v0, v1, Lt1/j;->d:Lt1/n;

    .line 1325
    .line 1326
    const/4 v2, 0x1

    .line 1327
    add-int/lit8 v4, p2, 0x1

    .line 1328
    .line 1329
    invoke-interface {v0, v3, v4, v2}, Lt1/n;->a(Ln1/x;IZ)V

    .line 1330
    .line 1331
    .line 1332
    return-void

    .line 1333
    :cond_25
    const/4 v2, 0x1

    .line 1334
    move-object/from16 v1, p0

    .line 1335
    .line 1336
    move-object/from16 v3, p1

    .line 1337
    .line 1338
    move-object v6, v11

    .line 1339
    move-wide/from16 v4, v21

    .line 1340
    .line 1341
    new-instance v8, Landroidx/media3/exoplayer/analytics/a;

    .line 1342
    .line 1343
    const/16 v9, 0x11

    .line 1344
    .line 1345
    invoke-direct {v8, v9, v1, v6}, Landroidx/media3/exoplayer/analytics/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1346
    .line 1347
    .line 1348
    invoke-virtual {v10, v8}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 1349
    .line 1350
    .line 1351
    if-ne v0, v2, :cond_28

    .line 1352
    .line 1353
    iget-wide v6, v7, Lo1/c;->b:J

    .line 1354
    .line 1355
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 1356
    .line 1357
    .line 1358
    move-result-wide v4

    .line 1359
    invoke-virtual {v3}, Ln1/x;->b()[B

    .line 1360
    .line 1361
    .line 1362
    move-result-object v0

    .line 1363
    if-eqz v0, :cond_26

    .line 1364
    .line 1365
    const/4 v9, 0x1

    .line 1366
    goto :goto_17

    .line 1367
    :cond_26
    const/4 v9, 0x0

    .line 1368
    :goto_17
    if-eqz v9, :cond_27

    .line 1369
    .line 1370
    new-instance v0, Landroidx/activity/compose/b;

    .line 1371
    .line 1372
    const/16 v2, 0x1d

    .line 1373
    .line 1374
    invoke-direct {v0, v1, v2}, Landroidx/activity/compose/b;-><init>(Ljava/lang/Object;I)V

    .line 1375
    .line 1376
    .line 1377
    invoke-virtual {v10, v0}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 1378
    .line 1379
    .line 1380
    :cond_27
    const/16 v17, 0x1

    .line 1381
    .line 1382
    goto :goto_19

    .line 1383
    :cond_28
    const/4 v2, 0x4

    .line 1384
    if-ne v0, v2, :cond_27

    .line 1385
    .line 1386
    new-instance v0, Ljava/util/HashMap;

    .line 1387
    .line 1388
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 1389
    .line 1390
    .line 1391
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v2

    .line 1395
    :goto_18
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1396
    .line 1397
    .line 1398
    move-result v6

    .line 1399
    if-eqz v6, :cond_2a

    .line 1400
    .line 1401
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v6

    .line 1405
    check-cast v6, Lu1/l;

    .line 1406
    .line 1407
    invoke-virtual {v6}, Lu1/l;->a()Ln1/r;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v6

    .line 1411
    invoke-virtual {v6}, Ln1/r;->k()Ljava/lang/String;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v6

    .line 1415
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 1416
    .line 1417
    .line 1418
    move-result v7

    .line 1419
    if-nez v7, :cond_29

    .line 1420
    .line 1421
    const/16 v17, 0x1

    .line 1422
    .line 1423
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v7

    .line 1427
    invoke-virtual {v0, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1428
    .line 1429
    .line 1430
    goto :goto_18

    .line 1431
    :cond_29
    const/16 v17, 0x1

    .line 1432
    .line 1433
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v7

    .line 1437
    check-cast v7, Ljava/lang/Integer;

    .line 1438
    .line 1439
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 1440
    .line 1441
    .line 1442
    move-result v7

    .line 1443
    add-int/lit8 v7, v7, 0x1

    .line 1444
    .line 1445
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v7

    .line 1449
    invoke-virtual {v0, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1450
    .line 1451
    .line 1452
    goto :goto_18

    .line 1453
    :cond_2a
    const/16 v17, 0x1

    .line 1454
    .line 1455
    new-instance v2, Landroidx/media3/exoplayer/analytics/a;

    .line 1456
    .line 1457
    const/16 v6, 0x12

    .line 1458
    .line 1459
    invoke-direct {v2, v6, v1, v0}, Landroidx/media3/exoplayer/analytics/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1460
    .line 1461
    .line 1462
    invoke-virtual {v10, v2}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 1463
    .line 1464
    .line 1465
    :goto_19
    move/from16 v6, v17

    .line 1466
    .line 1467
    move-object/from16 v2, v20

    .line 1468
    .line 1469
    const-wide/16 v7, 0x0

    .line 1470
    .line 1471
    goto/16 :goto_0

    .line 1472
    .line 1473
    :cond_2b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1474
    .line 1475
    invoke-virtual {v13, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v2

    .line 1479
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1480
    .line 1481
    .line 1482
    throw v0

    .line 1483
    :cond_2c
    new-instance v0, Landroidx/media3/exoplayer/analytics/w;

    .line 1484
    .line 1485
    invoke-direct {v0, v1, v3, v4, v5}, Landroidx/media3/exoplayer/analytics/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 1486
    .line 1487
    .line 1488
    invoke-virtual {v10, v0}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 1489
    .line 1490
    .line 1491
    return-void
.end method
