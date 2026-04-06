.class public final Ls8/y0;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;
.implements Lo8/n;


# instance fields
.field public final j:Lg8/r;

.field public final k:Lk8/n;

.field public final l:I

.field public final m:I

.field public final n:Lx8/f;

.field public final o:Lx8/c;

.field public final p:Ljava/util/ArrayDeque;

.field public q:Ln8/f;

.field public r:Li8/b;

.field public volatile s:Z

.field public t:I

.field public volatile u:Z

.field public v:Lo8/m;

.field public w:I


# direct methods
.method public constructor <init>(IILg8/r;Lk8/n;Lx8/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ls8/y0;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p4, p0, Ls8/y0;->k:Lk8/n;

    .line 7
    .line 8
    iput p1, p0, Ls8/y0;->l:I

    .line 9
    .line 10
    iput p2, p0, Ls8/y0;->m:I

    .line 11
    .line 12
    iput-object p5, p0, Ls8/y0;->n:Lx8/f;

    .line 13
    .line 14
    new-instance p1, Lx8/c;

    .line 15
    .line 16
    invoke-direct {p1}, Lx8/c;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Ls8/y0;->o:Lx8/c;

    .line 20
    .line 21
    new-instance p1, Ljava/util/ArrayDeque;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Ls8/y0;->p:Ljava/util/ArrayDeque;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/y0;->v:Lo8/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    :goto_0
    iget-object v0, p0, Ls8/y0;->p:Ljava/util/ArrayDeque;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lo8/m;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 20
    .line 21
    .line 22
    goto :goto_0
.end method

.method public final b()V
    .locals 14

    .line 1
    sget-object v0, Lx8/f;->j:Lx8/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_7

    .line 10
    .line 11
    :cond_0
    iget-object v1, p0, Ls8/y0;->q:Ln8/f;

    .line 12
    .line 13
    iget-object v2, p0, Ls8/y0;->p:Ljava/util/ArrayDeque;

    .line 14
    .line 15
    iget-object v3, p0, Ls8/y0;->j:Lg8/r;

    .line 16
    .line 17
    iget-object v4, p0, Ls8/y0;->n:Lx8/f;

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    move v6, v5

    .line 21
    :cond_1
    :goto_0
    iget v7, p0, Ls8/y0;->w:I

    .line 22
    .line 23
    :goto_1
    iget v8, p0, Ls8/y0;->l:I

    .line 24
    .line 25
    if-eq v7, v8, :cond_5

    .line 26
    .line 27
    iget-boolean v8, p0, Ls8/y0;->u:Z

    .line 28
    .line 29
    if-eqz v8, :cond_2

    .line 30
    .line 31
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    if-ne v4, v0, :cond_3

    .line 39
    .line 40
    iget-object v8, p0, Ls8/y0;->o:Lx8/c;

    .line 41
    .line 42
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    check-cast v8, Ljava/lang/Throwable;

    .line 47
    .line 48
    if-eqz v8, :cond_3

    .line 49
    .line 50
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Ls8/y0;->o:Lx8/c;

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v3, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_3
    :try_start_0
    invoke-interface {v1}, Ln8/f;->poll()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    if-nez v8, :cond_4

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    iget-object v9, p0, Ls8/y0;->k:Lk8/n;

    .line 77
    .line 78
    invoke-interface {v9, v8}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    const-string v9, "The mapper returned a null ObservableSource"

    .line 83
    .line 84
    invoke-static {v8, v9}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    check-cast v8, Lg8/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    new-instance v9, Lo8/m;

    .line 90
    .line 91
    iget v10, p0, Ls8/y0;->m:I

    .line 92
    .line 93
    invoke-direct {v9, p0, v10}, Lo8/m;-><init>(Lo8/n;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v9}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    invoke-interface {v8, v9}, Lg8/p;->subscribe(Lg8/r;)V

    .line 100
    .line 101
    .line 102
    add-int/lit8 v7, v7, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :catchall_0
    move-exception v0

    .line 106
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    iget-object v2, p0, Ls8/y0;->r:Li8/b;

    .line 110
    .line 111
    invoke-interface {v2}, Li8/b;->dispose()V

    .line 112
    .line 113
    .line 114
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 118
    .line 119
    .line 120
    iget-object v1, p0, Ls8/y0;->o:Lx8/c;

    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    invoke-static {v1, v0}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, Ls8/y0;->o:Lx8/c;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-interface {v3, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_5
    :goto_2
    iput v7, p0, Ls8/y0;->w:I

    .line 142
    .line 143
    iget-boolean v7, p0, Ls8/y0;->u:Z

    .line 144
    .line 145
    if-eqz v7, :cond_6

    .line 146
    .line 147
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_6
    if-ne v4, v0, :cond_7

    .line 155
    .line 156
    iget-object v7, p0, Ls8/y0;->o:Lx8/c;

    .line 157
    .line 158
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    check-cast v7, Ljava/lang/Throwable;

    .line 163
    .line 164
    if-eqz v7, :cond_7

    .line 165
    .line 166
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Ls8/y0;->o:Lx8/c;

    .line 173
    .line 174
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-interface {v3, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :cond_7
    iget-object v7, p0, Ls8/y0;->v:Lo8/m;

    .line 186
    .line 187
    const/4 v8, 0x0

    .line 188
    if-nez v7, :cond_d

    .line 189
    .line 190
    sget-object v7, Lx8/f;->k:Lx8/f;

    .line 191
    .line 192
    if-ne v4, v7, :cond_8

    .line 193
    .line 194
    iget-object v7, p0, Ls8/y0;->o:Lx8/c;

    .line 195
    .line 196
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v7

    .line 200
    check-cast v7, Ljava/lang/Throwable;

    .line 201
    .line 202
    if-eqz v7, :cond_8

    .line 203
    .line 204
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 208
    .line 209
    .line 210
    iget-object v0, p0, Ls8/y0;->o:Lx8/c;

    .line 211
    .line 212
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-interface {v3, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :cond_8
    iget-boolean v7, p0, Ls8/y0;->s:Z

    .line 224
    .line 225
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    check-cast v9, Lo8/m;

    .line 230
    .line 231
    if-nez v9, :cond_9

    .line 232
    .line 233
    move v10, v5

    .line 234
    goto :goto_3

    .line 235
    :cond_9
    move v10, v8

    .line 236
    :goto_3
    if-eqz v7, :cond_b

    .line 237
    .line 238
    if-eqz v10, :cond_b

    .line 239
    .line 240
    iget-object v0, p0, Ls8/y0;->o:Lx8/c;

    .line 241
    .line 242
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    check-cast v0, Ljava/lang/Throwable;

    .line 247
    .line 248
    if-eqz v0, :cond_a

    .line 249
    .line 250
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 254
    .line 255
    .line 256
    iget-object v0, p0, Ls8/y0;->o:Lx8/c;

    .line 257
    .line 258
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 259
    .line 260
    .line 261
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-interface {v3, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 266
    .line 267
    .line 268
    goto/16 :goto_7

    .line 269
    .line 270
    :cond_a
    invoke-interface {v3}, Lg8/r;->onComplete()V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_7

    .line 274
    .line 275
    :cond_b
    if-nez v10, :cond_c

    .line 276
    .line 277
    iput-object v9, p0, Ls8/y0;->v:Lo8/m;

    .line 278
    .line 279
    :cond_c
    move-object v7, v9

    .line 280
    :cond_d
    if-eqz v7, :cond_13

    .line 281
    .line 282
    iget-object v9, v7, Lo8/m;->l:Ln8/f;

    .line 283
    .line 284
    :goto_4
    iget-boolean v10, p0, Ls8/y0;->u:Z

    .line 285
    .line 286
    if-eqz v10, :cond_e

    .line 287
    .line 288
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 292
    .line 293
    .line 294
    return-void

    .line 295
    :cond_e
    iget-boolean v10, v7, Lo8/m;->m:Z

    .line 296
    .line 297
    if-ne v4, v0, :cond_f

    .line 298
    .line 299
    iget-object v11, p0, Ls8/y0;->o:Lx8/c;

    .line 300
    .line 301
    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    check-cast v11, Ljava/lang/Throwable;

    .line 306
    .line 307
    if-eqz v11, :cond_f

    .line 308
    .line 309
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 310
    .line 311
    .line 312
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 313
    .line 314
    .line 315
    iget-object v0, p0, Ls8/y0;->o:Lx8/c;

    .line 316
    .line 317
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 318
    .line 319
    .line 320
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-interface {v3, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 325
    .line 326
    .line 327
    return-void

    .line 328
    :cond_f
    const/4 v11, 0x0

    .line 329
    :try_start_1
    invoke-interface {v9}, Ln8/f;->poll()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v12
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 333
    if-nez v12, :cond_10

    .line 334
    .line 335
    move v13, v5

    .line 336
    goto :goto_5

    .line 337
    :cond_10
    move v13, v8

    .line 338
    :goto_5
    if-eqz v10, :cond_11

    .line 339
    .line 340
    if-eqz v13, :cond_11

    .line 341
    .line 342
    iput-object v11, p0, Ls8/y0;->v:Lo8/m;

    .line 343
    .line 344
    iget v7, p0, Ls8/y0;->w:I

    .line 345
    .line 346
    sub-int/2addr v7, v5

    .line 347
    iput v7, p0, Ls8/y0;->w:I

    .line 348
    .line 349
    goto/16 :goto_0

    .line 350
    .line 351
    :cond_11
    if-eqz v13, :cond_12

    .line 352
    .line 353
    goto :goto_6

    .line 354
    :cond_12
    invoke-interface {v3, v12}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    goto :goto_4

    .line 358
    :catchall_1
    move-exception v7

    .line 359
    invoke-static {v7}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 360
    .line 361
    .line 362
    iget-object v8, p0, Ls8/y0;->o:Lx8/c;

    .line 363
    .line 364
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 365
    .line 366
    .line 367
    invoke-static {v8, v7}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 368
    .line 369
    .line 370
    iput-object v11, p0, Ls8/y0;->v:Lo8/m;

    .line 371
    .line 372
    iget v7, p0, Ls8/y0;->w:I

    .line 373
    .line 374
    sub-int/2addr v7, v5

    .line 375
    iput v7, p0, Ls8/y0;->w:I

    .line 376
    .line 377
    goto/16 :goto_0

    .line 378
    .line 379
    :cond_13
    :goto_6
    neg-int v6, v6

    .line 380
    invoke-virtual {p0, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 381
    .line 382
    .line 383
    move-result v6

    .line 384
    if-nez v6, :cond_1

    .line 385
    .line 386
    :goto_7
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls8/y0;->u:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ls8/y0;->u:Z

    .line 8
    .line 9
    iget-object v0, p0, Ls8/y0;->r:Li8/b;

    .line 10
    .line 11
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, Ls8/y0;->q:Ln8/f;

    .line 21
    .line 22
    invoke-interface {v0}, Ln8/f;->clear()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Ls8/y0;->a()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    :cond_2
    :goto_0
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Ls8/y0;->s:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Ls8/y0;->b()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/y0;->o:Lx8/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Ls8/y0;->s:Z

    .line 14
    .line 15
    invoke-virtual {p0}, Ls8/y0;->b()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/y0;->t:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ls8/y0;->q:Ln8/f;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Ls8/y0;->b()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/y0;->r:Li8/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iput-object p1, p0, Ls8/y0;->r:Li8/b;

    .line 10
    .line 11
    instance-of v0, p1, Ln8/b;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p1, Ln8/b;

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    invoke-interface {p1, v0}, Ln8/c;->b(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x1

    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    iput v0, p0, Ls8/y0;->t:I

    .line 26
    .line 27
    iput-object p1, p0, Ls8/y0;->q:Ln8/f;

    .line 28
    .line 29
    iput-boolean v1, p0, Ls8/y0;->s:Z

    .line 30
    .line 31
    iget-object p1, p0, Ls8/y0;->j:Lg8/r;

    .line 32
    .line 33
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Ls8/y0;->b()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    const/4 v1, 0x2

    .line 41
    if-ne v0, v1, :cond_1

    .line 42
    .line 43
    iput v0, p0, Ls8/y0;->t:I

    .line 44
    .line 45
    iput-object p1, p0, Ls8/y0;->q:Ln8/f;

    .line 46
    .line 47
    iget-object p1, p0, Ls8/y0;->j:Lg8/r;

    .line 48
    .line 49
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    new-instance p1, Lu8/d;

    .line 54
    .line 55
    iget v0, p0, Ls8/y0;->m:I

    .line 56
    .line 57
    invoke-direct {p1, v0}, Lu8/d;-><init>(I)V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Ls8/y0;->q:Ln8/f;

    .line 61
    .line 62
    iget-object p1, p0, Ls8/y0;->j:Lg8/r;

    .line 63
    .line 64
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    return-void
.end method
