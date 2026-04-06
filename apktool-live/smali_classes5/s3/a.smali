.class public final Ls3/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final f:Lp3/u0;

.field public static final g:Lo3/b;

.field public static final h:Ljava/util/HashMap;

.field public static final i:Ls3/a;

.field public static final j:La4/g;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Lp3/u0;

.field public d:Ljava/lang/String;

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lea/f0;->f0(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lp3/t0;

    .line 12
    .line 13
    invoke-direct {v1}, Lp3/t0;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "charset"

    .line 17
    .line 18
    invoke-static {v2, v0}, Lp3/v;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v3, v1, Lp3/a1;->a:Lp3/a0;

    .line 22
    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lp3/a0;->a()Lp3/a0;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iput-object v3, v1, Lp3/a1;->a:Lp3/a0;

    .line 30
    .line 31
    :cond_0
    invoke-virtual {v3, v2}, Lp3/a0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lp3/m0;

    .line 36
    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    const/4 v3, 0x4

    .line 40
    invoke-static {v3}, Lp3/s0;->i(I)Lp3/p0;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v4, v1, Lp3/a1;->a:Lp3/a0;

    .line 45
    .line 46
    if-nez v4, :cond_1

    .line 47
    .line 48
    invoke-static {}, Lp3/a0;->a()Lp3/a0;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    iput-object v4, v1, Lp3/a1;->a:Lp3/a0;

    .line 53
    .line 54
    :cond_1
    invoke-virtual {v4, v2, v3}, Lp3/a0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    :cond_2
    invoke-virtual {v3, v0}, Lp3/m0;->a(Ljava/lang/Object;)Lp3/m0;

    .line 58
    .line 59
    .line 60
    iget-object v0, v1, Lp3/a1;->a:Lp3/a0;

    .line 61
    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    sget-object v0, Lp3/i0;->p:Lp3/i0;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-virtual {v0}, Lp3/a0;->entrySet()Ljava/util/Set;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    move-object v1, v0

    .line 72
    check-cast v1, Ljava/util/AbstractCollection;

    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_4

    .line 79
    .line 80
    sget-object v0, Lp3/i0;->p:Lp3/i0;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    new-instance v1, Lp3/w0;

    .line 84
    .line 85
    check-cast v0, Lp3/y;

    .line 86
    .line 87
    iget-object v2, v0, Lp3/y;->k:Lp3/a0;

    .line 88
    .line 89
    invoke-virtual {v2}, Lp3/a0;->size()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    invoke-direct {v1, v2}, Lp3/w0;-><init>(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Lp3/y;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const/4 v2, 0x0

    .line 101
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_5

    .line 106
    .line 107
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    check-cast v3, Ljava/util/Map$Entry;

    .line 112
    .line 113
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    check-cast v3, Lp3/p0;

    .line 122
    .line 123
    invoke-virtual {v3}, Lp3/p0;->g()Lp3/k2;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v1, v4, v3}, Lp3/w0;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget v3, v3, Lp3/k2;->m:I

    .line 131
    .line 132
    add-int/2addr v2, v3

    .line 133
    goto :goto_0

    .line 134
    :cond_5
    new-instance v0, Lp3/u0;

    .line 135
    .line 136
    const/4 v3, 0x1

    .line 137
    invoke-virtual {v1, v3}, Lp3/w0;->a(Z)Lp3/p2;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-direct {v0, v1, v2}, Lp3/u0;-><init>(Lp3/p2;I)V

    .line 142
    .line 143
    .line 144
    :goto_1
    sput-object v0, Ls3/a;->f:Lp3/u0;

    .line 145
    .line 146
    sget-object v0, Lo3/c;->m:Lo3/c;

    .line 147
    .line 148
    sget-object v1, Lo3/c;->n:Lo3/c;

    .line 149
    .line 150
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    new-instance v2, Lo3/j;

    .line 154
    .line 155
    invoke-direct {v2, v1}, Lo3/i;-><init>(Lo3/k;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    new-instance v1, Lo3/b;

    .line 162
    .line 163
    invoke-direct {v1, v0, v2}, Lo3/b;-><init>(Lo3/k;Lo3/k;)V

    .line 164
    .line 165
    .line 166
    new-instance v0, Lo3/f;

    .line 167
    .line 168
    const/4 v2, 0x1

    .line 169
    const/16 v3, 0x20

    .line 170
    .line 171
    invoke-direct {v0, v3, v2}, Lo3/f;-><init>(CI)V

    .line 172
    .line 173
    .line 174
    new-instance v2, Lo3/b;

    .line 175
    .line 176
    invoke-direct {v2, v1, v0}, Lo3/b;-><init>(Lo3/k;Lo3/k;)V

    .line 177
    .line 178
    .line 179
    const-string v0, "()<>@,;:\\\"/[]?="

    .line 180
    .line 181
    invoke-static {v0}, Lo3/k;->b(Ljava/lang/String;)Lo3/k;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {v0}, Lo3/k;->d()Lo3/k;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    new-instance v1, Lo3/b;

    .line 190
    .line 191
    invoke-direct {v1, v2, v0}, Lo3/b;-><init>(Lo3/k;Lo3/k;)V

    .line 192
    .line 193
    .line 194
    sput-object v1, Ls3/a;->g:Lo3/b;

    .line 195
    .line 196
    const-string v0, "\"\\\r"

    .line 197
    .line 198
    invoke-static {v0}, Lo3/k;->b(Ljava/lang/String;)Lo3/k;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v0}, Lo3/k;->d()Lo3/k;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    const-string v0, " \t\r\n"

    .line 210
    .line 211
    invoke-static {v0}, Lo3/k;->b(Ljava/lang/String;)Lo3/k;

    .line 212
    .line 213
    .line 214
    new-instance v0, Ljava/util/HashMap;

    .line 215
    .line 216
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 217
    .line 218
    .line 219
    sput-object v0, Ls3/a;->h:Ljava/util/HashMap;

    .line 220
    .line 221
    const-string v0, "*"

    .line 222
    .line 223
    invoke-static {v0, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    const-string v1, "text"

    .line 227
    .line 228
    invoke-static {v1, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    const-string v2, "image"

    .line 232
    .line 233
    invoke-static {v2, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    const-string v3, "audio"

    .line 237
    .line 238
    invoke-static {v3, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    const-string v4, "video"

    .line 242
    .line 243
    invoke-static {v4, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    const-string v5, "application"

    .line 247
    .line 248
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    const-string v6, "font"

    .line 252
    .line 253
    invoke-static {v6, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    const-string v0, "cache-manifest"

    .line 257
    .line 258
    invoke-static {v1, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 259
    .line 260
    .line 261
    const-string v0, "css"

    .line 262
    .line 263
    invoke-static {v1, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 264
    .line 265
    .line 266
    const-string v0, "csv"

    .line 267
    .line 268
    invoke-static {v1, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 269
    .line 270
    .line 271
    const-string v0, "html"

    .line 272
    .line 273
    invoke-static {v1, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 274
    .line 275
    .line 276
    const-string v0, "calendar"

    .line 277
    .line 278
    invoke-static {v1, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 279
    .line 280
    .line 281
    const-string v0, "markdown"

    .line 282
    .line 283
    invoke-static {v1, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 284
    .line 285
    .line 286
    const-string v0, "plain"

    .line 287
    .line 288
    invoke-static {v1, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 289
    .line 290
    .line 291
    const-string v0, "javascript"

    .line 292
    .line 293
    invoke-static {v1, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 294
    .line 295
    .line 296
    const-string v7, "tab-separated-values"

    .line 297
    .line 298
    invoke-static {v1, v7}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 299
    .line 300
    .line 301
    const-string v7, "vcard"

    .line 302
    .line 303
    invoke-static {v1, v7}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 304
    .line 305
    .line 306
    const-string v7, "vnd.wap.wml"

    .line 307
    .line 308
    invoke-static {v1, v7}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 309
    .line 310
    .line 311
    const-string v7, "xml"

    .line 312
    .line 313
    invoke-static {v1, v7}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 314
    .line 315
    .line 316
    const-string v8, "vtt"

    .line 317
    .line 318
    invoke-static {v1, v8}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 319
    .line 320
    .line 321
    const-string v1, "bmp"

    .line 322
    .line 323
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    const-string v1, "x-canon-crw"

    .line 327
    .line 328
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    const-string v1, "gif"

    .line 332
    .line 333
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    const-string v1, "vnd.microsoft.icon"

    .line 337
    .line 338
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    const-string v1, "jpeg"

    .line 342
    .line 343
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    const-string v1, "png"

    .line 347
    .line 348
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    const-string v1, "vnd.adobe.photoshop"

    .line 352
    .line 353
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    const-string v1, "svg+xml"

    .line 357
    .line 358
    invoke-static {v2, v1}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 359
    .line 360
    .line 361
    const-string v1, "tiff"

    .line 362
    .line 363
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    const-string v1, "webp"

    .line 367
    .line 368
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    const-string v1, "heif"

    .line 372
    .line 373
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    const-string v1, "jp2"

    .line 377
    .line 378
    invoke-static {v2, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    const-string v1, "mp4"

    .line 382
    .line 383
    invoke-static {v3, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    const-string v2, "mpeg"

    .line 387
    .line 388
    invoke-static {v3, v2}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    const-string v8, "ogg"

    .line 392
    .line 393
    invoke-static {v3, v8}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    const-string v9, "webm"

    .line 397
    .line 398
    invoke-static {v3, v9}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    const-string v10, "l16"

    .line 402
    .line 403
    invoke-static {v3, v10}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    const-string v10, "l24"

    .line 407
    .line 408
    invoke-static {v3, v10}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    const-string v10, "basic"

    .line 412
    .line 413
    invoke-static {v3, v10}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    const-string v10, "aac"

    .line 417
    .line 418
    invoke-static {v3, v10}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    const-string v10, "vorbis"

    .line 422
    .line 423
    invoke-static {v3, v10}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    const-string v10, "x-ms-wma"

    .line 427
    .line 428
    invoke-static {v3, v10}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    const-string v10, "x-ms-wax"

    .line 432
    .line 433
    invoke-static {v3, v10}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    const-string v10, "vnd.rn-realaudio"

    .line 437
    .line 438
    invoke-static {v3, v10}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    const-string v10, "vnd.wave"

    .line 442
    .line 443
    invoke-static {v3, v10}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    invoke-static {v4, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    invoke-static {v4, v2}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    invoke-static {v4, v8}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    const-string v1, "quicktime"

    .line 456
    .line 457
    invoke-static {v4, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    invoke-static {v4, v9}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    const-string v1, "x-ms-wmv"

    .line 464
    .line 465
    invoke-static {v4, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    const-string v1, "x-flv"

    .line 469
    .line 470
    invoke-static {v4, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    const-string v1, "3gpp"

    .line 474
    .line 475
    invoke-static {v4, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    const-string v1, "3gpp2"

    .line 479
    .line 480
    invoke-static {v4, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    invoke-static {v5, v7}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 484
    .line 485
    .line 486
    const-string v1, "atom+xml"

    .line 487
    .line 488
    invoke-static {v5, v1}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 489
    .line 490
    .line 491
    const-string v1, "x-bzip2"

    .line 492
    .line 493
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    const-string v1, "dart"

    .line 497
    .line 498
    invoke-static {v5, v1}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 499
    .line 500
    .line 501
    const-string v1, "vnd.apple.pkpass"

    .line 502
    .line 503
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    const-string v1, "vnd.ms-fontobject"

    .line 507
    .line 508
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 509
    .line 510
    .line 511
    const-string v1, "epub+zip"

    .line 512
    .line 513
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    const-string v1, "x-www-form-urlencoded"

    .line 517
    .line 518
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    const-string v1, "pkcs12"

    .line 522
    .line 523
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    const-string v1, "binary"

    .line 527
    .line 528
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    const-string v1, "geo+json"

    .line 532
    .line 533
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    const-string v1, "x-gzip"

    .line 537
    .line 538
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    const-string v1, "hal+json"

    .line 542
    .line 543
    invoke-static {v5, v1}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 544
    .line 545
    .line 546
    invoke-static {v5, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 547
    .line 548
    .line 549
    const-string v0, "jose"

    .line 550
    .line 551
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 552
    .line 553
    .line 554
    const-string v0, "jose+json"

    .line 555
    .line 556
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    const-string v0, "json"

    .line 560
    .line 561
    invoke-static {v5, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 562
    .line 563
    .line 564
    move-result-object v0

    .line 565
    sput-object v0, Ls3/a;->i:Ls3/a;

    .line 566
    .line 567
    const-string v0, "jwt"

    .line 568
    .line 569
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    const-string v0, "manifest+json"

    .line 573
    .line 574
    invoke-static {v5, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 575
    .line 576
    .line 577
    const-string v0, "vnd.google-earth.kml+xml"

    .line 578
    .line 579
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    const-string v0, "vnd.google-earth.kmz"

    .line 583
    .line 584
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 585
    .line 586
    .line 587
    const-string v0, "mbox"

    .line 588
    .line 589
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    const-string v0, "x-apple-aspen-config"

    .line 593
    .line 594
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    const-string v0, "vnd.ms-excel"

    .line 598
    .line 599
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    const-string v0, "vnd.ms-outlook"

    .line 603
    .line 604
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 605
    .line 606
    .line 607
    const-string v0, "vnd.ms-powerpoint"

    .line 608
    .line 609
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 610
    .line 611
    .line 612
    const-string v0, "msword"

    .line 613
    .line 614
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    const-string v0, "dash+xml"

    .line 618
    .line 619
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    const-string v0, "wasm"

    .line 623
    .line 624
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    const-string v0, "x-nacl"

    .line 628
    .line 629
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 630
    .line 631
    .line 632
    const-string v0, "x-pnacl"

    .line 633
    .line 634
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    const-string v0, "octet-stream"

    .line 638
    .line 639
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    invoke-static {v5, v8}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 643
    .line 644
    .line 645
    const-string v0, "vnd.openxmlformats-officedocument.wordprocessingml.document"

    .line 646
    .line 647
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    const-string v0, "vnd.openxmlformats-officedocument.presentationml.presentation"

    .line 651
    .line 652
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    const-string v0, "vnd.openxmlformats-officedocument.spreadsheetml.sheet"

    .line 656
    .line 657
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    const-string v0, "vnd.oasis.opendocument.graphics"

    .line 661
    .line 662
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 663
    .line 664
    .line 665
    const-string v0, "vnd.oasis.opendocument.presentation"

    .line 666
    .line 667
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 668
    .line 669
    .line 670
    const-string v0, "vnd.oasis.opendocument.spreadsheet"

    .line 671
    .line 672
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 673
    .line 674
    .line 675
    const-string v0, "vnd.oasis.opendocument.text"

    .line 676
    .line 677
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 678
    .line 679
    .line 680
    const-string v0, "opensearchdescription+xml"

    .line 681
    .line 682
    invoke-static {v5, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 683
    .line 684
    .line 685
    const-string v0, "pdf"

    .line 686
    .line 687
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 688
    .line 689
    .line 690
    const-string v0, "postscript"

    .line 691
    .line 692
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 693
    .line 694
    .line 695
    const-string v0, "protobuf"

    .line 696
    .line 697
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 698
    .line 699
    .line 700
    const-string v0, "rdf+xml"

    .line 701
    .line 702
    invoke-static {v5, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 703
    .line 704
    .line 705
    const-string v0, "rtf"

    .line 706
    .line 707
    invoke-static {v5, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 708
    .line 709
    .line 710
    const-string v0, "font-sfnt"

    .line 711
    .line 712
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 713
    .line 714
    .line 715
    const-string v0, "x-shockwave-flash"

    .line 716
    .line 717
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 718
    .line 719
    .line 720
    const-string v0, "vnd.sketchup.skp"

    .line 721
    .line 722
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 723
    .line 724
    .line 725
    const-string v0, "soap+xml"

    .line 726
    .line 727
    invoke-static {v5, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 728
    .line 729
    .line 730
    const-string v0, "x-tar"

    .line 731
    .line 732
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 733
    .line 734
    .line 735
    const-string v0, "font-woff"

    .line 736
    .line 737
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 738
    .line 739
    .line 740
    const-string v0, "font-woff2"

    .line 741
    .line 742
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 743
    .line 744
    .line 745
    const-string v0, "xhtml+xml"

    .line 746
    .line 747
    invoke-static {v5, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 748
    .line 749
    .line 750
    const-string v0, "xrd+xml"

    .line 751
    .line 752
    invoke-static {v5, v0}, Ls3/a;->b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;

    .line 753
    .line 754
    .line 755
    const-string v0, "zip"

    .line 756
    .line 757
    invoke-static {v5, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 758
    .line 759
    .line 760
    const-string v0, "collection"

    .line 761
    .line 762
    invoke-static {v6, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 763
    .line 764
    .line 765
    const-string v0, "otf"

    .line 766
    .line 767
    invoke-static {v6, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 768
    .line 769
    .line 770
    const-string v0, "sfnt"

    .line 771
    .line 772
    invoke-static {v6, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 773
    .line 774
    .line 775
    const-string v0, "ttf"

    .line 776
    .line 777
    invoke-static {v6, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 778
    .line 779
    .line 780
    const-string v0, "woff"

    .line 781
    .line 782
    invoke-static {v6, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 783
    .line 784
    .line 785
    const-string v0, "woff2"

    .line 786
    .line 787
    invoke-static {v6, v0}, Ls3/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 788
    .line 789
    .line 790
    new-instance v0, Lo3/m;

    .line 791
    .line 792
    const-string v1, "; "

    .line 793
    .line 794
    invoke-direct {v0, v1}, Lo3/m;-><init>(Ljava/lang/String;)V

    .line 795
    .line 796
    .line 797
    new-instance v1, La4/g;

    .line 798
    .line 799
    const/16 v2, 0x1d

    .line 800
    .line 801
    invoke-direct {v1, v0, v2}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 802
    .line 803
    .line 804
    sput-object v1, Ls3/a;->j:La4/g;

    .line 805
    .line 806
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lp3/u0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls3/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Ls3/a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Ls3/a;->c:Lp3/u0;

    .line 9
    .line 10
    return-void
.end method

.method public static a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ls3/a;

    .line 2
    .line 3
    sget-object v1, Lp3/i0;->p:Lp3/i0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Ls3/a;-><init>(Ljava/lang/String;Ljava/lang/String;Lp3/u0;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Ls3/a;->h:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {p0, v0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static b(Ljava/lang/String;Ljava/lang/String;)Ls3/a;
    .locals 2

    .line 1
    new-instance v0, Ls3/a;

    .line 2
    .line 3
    sget-object v1, Ls3/a;->f:Lp3/u0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Ls3/a;-><init>(Ljava/lang/String;Ljava/lang/String;Lp3/u0;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Ls3/a;->h:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {p0, v0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    sget-object p0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    return-object v0
.end method


# virtual methods
.method public final c()Lp3/y1;
    .locals 4

    .line 1
    iget-object v0, p0, Ls3/a;->c:Lp3/u0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp3/u0;->j()Lp3/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/media3/common/b;

    .line 8
    .line 9
    const/16 v2, 0x14

    .line 10
    .line 11
    invoke-direct {v1, v2}, Landroidx/media3/common/b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lo3/x;

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    invoke-direct {v2, v1, v3}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lp3/y1;

    .line 21
    .line 22
    invoke-direct {v1, v0, v2}, Lp3/y1;-><init>(Ljava/util/Map;Lp3/x1;)V

    .line 23
    .line 24
    .line 25
    return-object v1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Ls3/a;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    check-cast p1, Ls3/a;

    .line 9
    .line 10
    iget-object v0, p0, Ls3/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v1, p1, Ls3/a;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Ls3/a;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p1, Ls3/a;->b:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Ls3/a;->c()Lp3/y1;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1}, Ls3/a;->c()Lp3/y1;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v0, p1}, Ljava/util/AbstractMap;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    :goto_0
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    return p1
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Ls3/a;->e:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ls3/a;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0}, Ls3/a;->c()Lp3/y1;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Ls3/a;->a:Ljava/lang/String;

    .line 12
    .line 13
    filled-new-array {v2, v0, v1}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, Ls3/a;->e:I

    .line 22
    .line 23
    :cond_0
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Ls3/a;->d:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Ls3/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const/16 v1, 0x2f

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Ls3/a;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Ls3/a;->c:Lp3/u0;

    .line 26
    .line 27
    invoke-virtual {v1}, Lp3/r;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    const-string v2, "; "

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    new-instance v2, Landroidx/media3/common/b;

    .line 39
    .line 40
    const/16 v3, 0x13

    .line 41
    .line 42
    invoke-direct {v2, v3}, Landroidx/media3/common/b;-><init>(I)V

    .line 43
    .line 44
    .line 45
    new-instance v3, Lo3/x;

    .line 46
    .line 47
    const/4 v4, 0x2

    .line 48
    invoke-direct {v3, v2, v4}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    new-instance v2, Lp3/c2;

    .line 52
    .line 53
    invoke-direct {v2, v1, v3}, Lp3/c2;-><init>(Lp3/p1;Lo3/x;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2}, Lp3/r;->a()Ljava/util/Collection;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    sget-object v2, Ls3/a;->j:La4/g;

    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    :try_start_0
    invoke-virtual {v2, v0, v1}, La4/g;->a(Ljava/lang/StringBuilder;Ljava/util/Iterator;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catch_0
    move-exception v0

    .line 74
    new-instance v1, Ljava/lang/AssertionError;

    .line 75
    .line 76
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    throw v1

    .line 80
    :cond_0
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iput-object v0, p0, Ls3/a;->d:Ljava/lang/String;

    .line 85
    .line 86
    :cond_1
    return-object v0
.end method
