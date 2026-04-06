.class public final Lr8/d;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public final l:Lk8/n;

.field public final m:Lx8/c;

.field public final n:Lu8/d;

.field public final o:Lx8/f;

.field public p:Li8/b;

.field public volatile q:Z

.field public volatile r:Z

.field public s:Ljava/lang/Object;

.field public volatile t:I

.field public final u:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(IILg8/r;Lk8/n;Lx8/f;)V
    .locals 0

    .line 1
    iput p2, p0, Lr8/d;->j:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p3, p0, Lr8/d;->k:Lg8/r;

    .line 10
    .line 11
    iput-object p4, p0, Lr8/d;->l:Lk8/n;

    .line 12
    .line 13
    iput-object p5, p0, Lr8/d;->o:Lx8/f;

    .line 14
    .line 15
    new-instance p2, Lx8/c;

    .line 16
    .line 17
    invoke-direct {p2}, Lx8/c;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lr8/d;->m:Lx8/c;

    .line 21
    .line 22
    new-instance p2, Lr8/a;

    .line 23
    .line 24
    const/4 p3, 0x1

    .line 25
    invoke-direct {p2, p0, p3}, Lr8/a;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Lr8/d;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    .line 30
    new-instance p2, Lu8/d;

    .line 31
    .line 32
    invoke-direct {p2, p1}, Lu8/d;-><init>(I)V

    .line 33
    .line 34
    .line 35
    iput-object p2, p0, Lr8/d;->n:Lu8/d;

    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_0
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p3, p0, Lr8/d;->k:Lg8/r;

    .line 42
    .line 43
    iput-object p4, p0, Lr8/d;->l:Lk8/n;

    .line 44
    .line 45
    iput-object p5, p0, Lr8/d;->o:Lx8/f;

    .line 46
    .line 47
    new-instance p2, Lx8/c;

    .line 48
    .line 49
    invoke-direct {p2}, Lx8/c;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p2, p0, Lr8/d;->m:Lx8/c;

    .line 53
    .line 54
    new-instance p2, Lr8/a;

    .line 55
    .line 56
    const/4 p3, 0x2

    .line 57
    invoke-direct {p2, p0, p3}, Lr8/a;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 58
    .line 59
    .line 60
    iput-object p2, p0, Lr8/d;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 61
    .line 62
    new-instance p2, Lu8/d;

    .line 63
    .line 64
    invoke-direct {p2, p1}, Lu8/d;-><init>(I)V

    .line 65
    .line 66
    .line 67
    iput-object p2, p0, Lr8/d;->n:Lu8/d;

    .line 68
    .line 69
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a()V
    .locals 10

    .line 1
    iget v0, p0, Lr8/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_2

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lr8/d;->k:Lg8/r;

    .line 15
    .line 16
    iget-object v1, p0, Lr8/d;->o:Lx8/f;

    .line 17
    .line 18
    iget-object v2, p0, Lr8/d;->n:Lu8/d;

    .line 19
    .line 20
    iget-object v3, p0, Lr8/d;->m:Lx8/c;

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    move v5, v4

    .line 24
    :cond_1
    :goto_0
    iget-boolean v6, p0, Lr8/d;->r:Z

    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    if-eqz v6, :cond_2

    .line 28
    .line 29
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 30
    .line 31
    .line 32
    iput-object v7, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 33
    .line 34
    goto/16 :goto_1

    .line 35
    .line 36
    :cond_2
    iget v6, p0, Lr8/d;->t:I

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v8

    .line 42
    if-eqz v8, :cond_4

    .line 43
    .line 44
    sget-object v8, Lx8/f;->j:Lx8/f;

    .line 45
    .line 46
    if-eq v1, v8, :cond_3

    .line 47
    .line 48
    sget-object v8, Lx8/f;->k:Lx8/f;

    .line 49
    .line 50
    if-ne v1, v8, :cond_4

    .line 51
    .line 52
    if-nez v6, :cond_4

    .line 53
    .line 54
    :cond_3
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 55
    .line 56
    .line 57
    iput-object v7, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 58
    .line 59
    invoke-static {v3}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/4 v8, 0x0

    .line 68
    if-nez v6, :cond_9

    .line 69
    .line 70
    iget-boolean v6, p0, Lr8/d;->q:Z

    .line 71
    .line 72
    invoke-virtual {v2}, Lu8/d;->poll()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    if-nez v7, :cond_5

    .line 77
    .line 78
    move v8, v4

    .line 79
    :cond_5
    if-eqz v6, :cond_7

    .line 80
    .line 81
    if-eqz v8, :cond_7

    .line 82
    .line 83
    invoke-static {v3}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    if-nez v1, :cond_6

    .line 88
    .line 89
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_6
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_7
    if-eqz v8, :cond_8

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_8
    :try_start_0
    iget-object v6, p0, Lr8/d;->l:Lk8/n;

    .line 101
    .line 102
    invoke-interface {v6, v7}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    const-string v7, "The mapper returned a null SingleSource"

    .line 107
    .line 108
    invoke-static {v6, v7}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    check-cast v6, Lg8/y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 112
    .line 113
    iput v4, p0, Lr8/d;->t:I

    .line 114
    .line 115
    iget-object v7, p0, Lr8/d;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 116
    .line 117
    check-cast v7, Lr8/a;

    .line 118
    .line 119
    check-cast v6, Lg8/w;

    .line 120
    .line 121
    invoke-virtual {v6, v7}, Lg8/w;->b(Lg8/x;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :catchall_0
    move-exception v1

    .line 126
    invoke-static {v1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    iget-object v4, p0, Lr8/d;->p:Li8/b;

    .line 130
    .line 131
    invoke-interface {v4}, Li8/b;->dispose()V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 135
    .line 136
    .line 137
    invoke-static {v3, v1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 138
    .line 139
    .line 140
    invoke-static {v3}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_9
    const/4 v9, 0x2

    .line 149
    if-ne v6, v9, :cond_a

    .line 150
    .line 151
    iget-object v6, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 152
    .line 153
    iput-object v7, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 154
    .line 155
    invoke-interface {v0, v6}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    iput v8, p0, Lr8/d;->t:I

    .line 159
    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :cond_a
    :goto_1
    neg-int v5, v5

    .line 163
    invoke-virtual {p0, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    if-nez v5, :cond_1

    .line 168
    .line 169
    :goto_2
    return-void

    .line 170
    :pswitch_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-eqz v0, :cond_b

    .line 175
    .line 176
    goto/16 :goto_5

    .line 177
    .line 178
    :cond_b
    iget-object v0, p0, Lr8/d;->k:Lg8/r;

    .line 179
    .line 180
    iget-object v1, p0, Lr8/d;->o:Lx8/f;

    .line 181
    .line 182
    iget-object v2, p0, Lr8/d;->n:Lu8/d;

    .line 183
    .line 184
    iget-object v3, p0, Lr8/d;->m:Lx8/c;

    .line 185
    .line 186
    const/4 v4, 0x1

    .line 187
    move v5, v4

    .line 188
    :cond_c
    :goto_3
    iget-boolean v6, p0, Lr8/d;->r:Z

    .line 189
    .line 190
    const/4 v7, 0x0

    .line 191
    if-eqz v6, :cond_d

    .line 192
    .line 193
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 194
    .line 195
    .line 196
    iput-object v7, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 197
    .line 198
    goto/16 :goto_4

    .line 199
    .line 200
    :cond_d
    iget v6, p0, Lr8/d;->t:I

    .line 201
    .line 202
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v8

    .line 206
    if-eqz v8, :cond_f

    .line 207
    .line 208
    sget-object v8, Lx8/f;->j:Lx8/f;

    .line 209
    .line 210
    if-eq v1, v8, :cond_e

    .line 211
    .line 212
    sget-object v8, Lx8/f;->k:Lx8/f;

    .line 213
    .line 214
    if-ne v1, v8, :cond_f

    .line 215
    .line 216
    if-nez v6, :cond_f

    .line 217
    .line 218
    :cond_e
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 219
    .line 220
    .line 221
    iput-object v7, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 222
    .line 223
    invoke-static {v3}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_f
    const/4 v8, 0x0

    .line 232
    if-nez v6, :cond_14

    .line 233
    .line 234
    iget-boolean v6, p0, Lr8/d;->q:Z

    .line 235
    .line 236
    invoke-virtual {v2}, Lu8/d;->poll()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    if-nez v7, :cond_10

    .line 241
    .line 242
    move v8, v4

    .line 243
    :cond_10
    if-eqz v6, :cond_12

    .line 244
    .line 245
    if-eqz v8, :cond_12

    .line 246
    .line 247
    invoke-static {v3}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    if-nez v1, :cond_11

    .line 252
    .line 253
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_11
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 258
    .line 259
    .line 260
    goto :goto_5

    .line 261
    :cond_12
    if-eqz v8, :cond_13

    .line 262
    .line 263
    goto :goto_4

    .line 264
    :cond_13
    :try_start_1
    iget-object v6, p0, Lr8/d;->l:Lk8/n;

    .line 265
    .line 266
    invoke-interface {v6, v7}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    const-string v7, "The mapper returned a null MaybeSource"

    .line 271
    .line 272
    invoke-static {v6, v7}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    check-cast v6, Lg8/j;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 276
    .line 277
    iput v4, p0, Lr8/d;->t:I

    .line 278
    .line 279
    iget-object v7, p0, Lr8/d;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 280
    .line 281
    check-cast v7, Lr8/a;

    .line 282
    .line 283
    check-cast v6, Lg8/h;

    .line 284
    .line 285
    invoke-virtual {v6, v7}, Lg8/h;->b(Lg8/i;)V

    .line 286
    .line 287
    .line 288
    goto :goto_4

    .line 289
    :catchall_1
    move-exception v1

    .line 290
    invoke-static {v1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 291
    .line 292
    .line 293
    iget-object v4, p0, Lr8/d;->p:Li8/b;

    .line 294
    .line 295
    invoke-interface {v4}, Li8/b;->dispose()V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 299
    .line 300
    .line 301
    invoke-static {v3, v1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 302
    .line 303
    .line 304
    invoke-static {v3}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 309
    .line 310
    .line 311
    goto :goto_5

    .line 312
    :cond_14
    const/4 v9, 0x2

    .line 313
    if-ne v6, v9, :cond_15

    .line 314
    .line 315
    iget-object v6, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 316
    .line 317
    iput-object v7, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 318
    .line 319
    invoke-interface {v0, v6}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    iput v8, p0, Lr8/d;->t:I

    .line 323
    .line 324
    goto/16 :goto_3

    .line 325
    .line 326
    :cond_15
    :goto_4
    neg-int v5, v5

    .line 327
    invoke-virtual {p0, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 328
    .line 329
    .line 330
    move-result v5

    .line 331
    if-nez v5, :cond_c

    .line 332
    .line 333
    :goto_5
    return-void

    .line 334
    nop

    .line 335
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Lr8/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lr8/d;->r:Z

    .line 8
    .line 9
    iget-object v0, p0, Lr8/d;->p:Li8/b;

    .line 10
    .line 11
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lr8/d;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    .line 16
    check-cast v0, Lr8/a;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    iget-object v0, p0, Lr8/d;->n:Lu8/d;

    .line 31
    .line 32
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 37
    .line 38
    :cond_0
    return-void

    .line 39
    :pswitch_0
    const/4 v0, 0x1

    .line 40
    iput-boolean v0, p0, Lr8/d;->r:Z

    .line 41
    .line 42
    iget-object v0, p0, Lr8/d;->p:Li8/b;

    .line 43
    .line 44
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lr8/d;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 48
    .line 49
    check-cast v0, Lr8/a;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_1

    .line 62
    .line 63
    iget-object v0, p0, Lr8/d;->n:Lu8/d;

    .line 64
    .line 65
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 66
    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    iput-object v0, p0, Lr8/d;->s:Ljava/lang/Object;

    .line 70
    .line 71
    :cond_1
    return-void

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget v0, p0, Lr8/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lr8/d;->q:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Lr8/d;->a()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :pswitch_0
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lr8/d;->q:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Lr8/d;->a()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Lr8/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr8/d;->m:Lx8/c;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lr8/d;->o:Lx8/f;

    .line 18
    .line 19
    sget-object v0, Lx8/f;->j:Lx8/f;

    .line 20
    .line 21
    if-ne p1, v0, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lr8/d;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 24
    .line 25
    check-cast p1, Lr8/a;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 31
    .line 32
    .line 33
    :cond_0
    const/4 p1, 0x1

    .line 34
    iput-boolean p1, p0, Lr8/d;->q:Z

    .line 35
    .line 36
    invoke-virtual {p0}, Lr8/d;->a()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void

    .line 44
    :pswitch_0
    iget-object v0, p0, Lr8/d;->m:Lx8/c;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    iget-object p1, p0, Lr8/d;->o:Lx8/f;

    .line 56
    .line 57
    sget-object v0, Lx8/f;->j:Lx8/f;

    .line 58
    .line 59
    if-ne p1, v0, :cond_2

    .line 60
    .line 61
    iget-object p1, p0, Lr8/d;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 62
    .line 63
    check-cast p1, Lr8/a;

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {p1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 69
    .line 70
    .line 71
    :cond_2
    const/4 p1, 0x1

    .line 72
    iput-boolean p1, p0, Lr8/d;->q:Z

    .line 73
    .line 74
    invoke-virtual {p0}, Lr8/d;->a()V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    :goto_1
    return-void

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Lr8/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr8/d;->n:Lu8/d;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lr8/d;->a()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    iget-object v0, p0, Lr8/d;->n:Lu8/d;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lr8/d;->a()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Lr8/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr8/d;->p:Li8/b;

    .line 7
    .line 8
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iput-object p1, p0, Lr8/d;->p:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Lr8/d;->k:Lg8/r;

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Lr8/d;->p:Li8/b;

    .line 23
    .line 24
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iput-object p1, p0, Lr8/d;->p:Li8/b;

    .line 31
    .line 32
    iget-object p1, p0, Lr8/d;->k:Lg8/r;

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
