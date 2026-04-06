.class public final Lga/c$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lga/j;
.implements Lea/l2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lga/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public j:Ljava/lang/Object;

.field public k:Lea/k;

.field public final synthetic l:Lga/c;


# direct methods
.method public constructor <init>(Lga/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lga/c$a;->l:Lga/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lga/f;->p:Lja/x;

    .line 7
    .line 8
    iput-object p1, p0, Lga/c$a;->j:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lk9/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    iget-object v0, v5, Lga/c$a;->j:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v1, Lga/f;->p:Lja/x;

    .line 6
    .line 7
    const/4 v6, 0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    sget-object v1, Lga/f;->l:Lja/x;

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_6

    .line 15
    .line 16
    :cond_0
    sget-object v0, Lga/c;->q:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 17
    .line 18
    iget-object v7, v5, Lga/c$a;->l:Lga/c;

    .line 19
    .line 20
    invoke-virtual {v0, v7}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lga/o;

    .line 25
    .line 26
    :goto_0
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    sget-object v1, Lga/c;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 30
    .line 31
    invoke-virtual {v1, v7}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    invoke-virtual {v7, v1, v2, v6}, Lga/c;->w(JZ)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v13, 0x0

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    sget-object v0, Lga/f;->l:Lja/x;

    .line 43
    .line 44
    iput-object v0, v5, Lga/c$a;->j:Ljava/lang/Object;

    .line 45
    .line 46
    invoke-virtual {v7}, Lga/c;->q()Ljava/lang/Throwable;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    move v6, v13

    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :cond_1
    sget v1, Lja/w;->a:I

    .line 56
    .line 57
    throw v0

    .line 58
    :cond_2
    sget-object v1, Lga/c;->m:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 59
    .line 60
    invoke-virtual {v1, v7}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 61
    .line 62
    .line 63
    move-result-wide v3

    .line 64
    sget v1, Lga/f;->b:I

    .line 65
    .line 66
    int-to-long v1, v1

    .line 67
    div-long v8, v3, v1

    .line 68
    .line 69
    rem-long v1, v3, v1

    .line 70
    .line 71
    long-to-int v2, v1

    .line 72
    iget-wide v10, v0, Lja/v;->l:J

    .line 73
    .line 74
    cmp-long v1, v10, v8

    .line 75
    .line 76
    if-eqz v1, :cond_3

    .line 77
    .line 78
    invoke-virtual {v7, v8, v9, v0}, Lga/c;->p(JLga/o;)Lga/o;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-nez v1, :cond_4

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    move-object v1, v0

    .line 86
    :cond_4
    const/4 v12, 0x0

    .line 87
    move-object v8, v1

    .line 88
    move v9, v2

    .line 89
    move-wide v10, v3

    .line 90
    invoke-virtual/range {v7 .. v12}, Lga/c;->E(Lga/o;IJLjava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    sget-object v8, Lga/f;->m:Lja/x;

    .line 95
    .line 96
    if-eq v0, v8, :cond_14

    .line 97
    .line 98
    sget-object v9, Lga/f;->o:Lja/x;

    .line 99
    .line 100
    if-ne v0, v9, :cond_6

    .line 101
    .line 102
    invoke-virtual {v7}, Lga/c;->u()J

    .line 103
    .line 104
    .line 105
    move-result-wide v8

    .line 106
    cmp-long v0, v3, v8

    .line 107
    .line 108
    if-gez v0, :cond_5

    .line 109
    .line 110
    invoke-virtual {v1}, Lja/b;->b()V

    .line 111
    .line 112
    .line 113
    :cond_5
    move-object v0, v1

    .line 114
    goto :goto_0

    .line 115
    :cond_6
    sget-object v10, Lga/f;->n:Lja/x;

    .line 116
    .line 117
    if-ne v0, v10, :cond_13

    .line 118
    .line 119
    iget-object v0, v5, Lga/c$a;->l:Lga/c;

    .line 120
    .line 121
    invoke-static/range {p1 .. p1}, Lj9/f;->b(Li9/e;)Li9/e;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    invoke-static {v10}, Lcom/bumptech/glide/d;->O(Li9/e;)Lea/k;

    .line 126
    .line 127
    .line 128
    move-result-object v10

    .line 129
    :try_start_0
    iput-object v10, v5, Lga/c$a;->k:Lea/k;

    .line 130
    .line 131
    invoke-virtual/range {v0 .. v5}, Lga/c;->E(Lga/o;IJLjava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    iget-object v12, v0, Lga/c;->k:Ls9/c;

    .line 136
    .line 137
    if-ne v11, v8, :cond_7

    .line 138
    .line 139
    invoke-virtual {v5, v1, v2}, Lga/c$a;->b(Lja/v;I)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_4

    .line 143
    .line 144
    :catchall_0
    move-exception v0

    .line 145
    goto/16 :goto_5

    .line 146
    .line 147
    :cond_7
    const/4 v8, 0x0

    .line 148
    if-ne v11, v9, :cond_11

    .line 149
    .line 150
    invoke-virtual {v0}, Lga/c;->u()J

    .line 151
    .line 152
    .line 153
    move-result-wide v14

    .line 154
    cmp-long v2, v3, v14

    .line 155
    .line 156
    if-gez v2, :cond_8

    .line 157
    .line 158
    invoke-virtual {v1}, Lja/b;->b()V

    .line 159
    .line 160
    .line 161
    :cond_8
    sget-object v1, Lga/c;->q:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 162
    .line 163
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    check-cast v1, Lga/o;

    .line 168
    .line 169
    :goto_1
    sget-object v2, Lga/c;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 170
    .line 171
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v2

    .line 175
    invoke-virtual {v0, v2, v3, v6}, Lga/c;->w(JZ)Z

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    if-eqz v2, :cond_a

    .line 180
    .line 181
    iget-object v0, v5, Lga/c$a;->k:Lea/k;

    .line 182
    .line 183
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    iput-object v8, v5, Lga/c$a;->k:Lea/k;

    .line 187
    .line 188
    sget-object v1, Lga/f;->l:Lja/x;

    .line 189
    .line 190
    iput-object v1, v5, Lga/c$a;->j:Ljava/lang/Object;

    .line 191
    .line 192
    invoke-virtual {v7}, Lga/c;->q()Ljava/lang/Throwable;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    if-nez v1, :cond_9

    .line 197
    .line 198
    sget v1, Ld9/u;->j:I

    .line 199
    .line 200
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 201
    .line 202
    invoke-virtual {v0, v1}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    goto/16 :goto_4

    .line 206
    .line 207
    :cond_9
    sget v2, Ld9/u;->j:I

    .line 208
    .line 209
    invoke-static {v1}, Lcom/bumptech/glide/d;->D(Ljava/lang/Throwable;)Ld9/t;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {v0, v1}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    goto/16 :goto_4

    .line 217
    .line 218
    :cond_a
    sget-object v2, Lga/c;->m:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 219
    .line 220
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 221
    .line 222
    .line 223
    move-result-wide v3

    .line 224
    sget v2, Lga/f;->b:I

    .line 225
    .line 226
    int-to-long v14, v2

    .line 227
    move-object/from16 v16, v7

    .line 228
    .line 229
    div-long v6, v3, v14

    .line 230
    .line 231
    rem-long v14, v3, v14

    .line 232
    .line 233
    long-to-int v2, v14

    .line 234
    iget-wide v14, v1, Lja/v;->l:J

    .line 235
    .line 236
    cmp-long v11, v14, v6

    .line 237
    .line 238
    if-eqz v11, :cond_d

    .line 239
    .line 240
    invoke-virtual {v0, v6, v7, v1}, Lga/c;->p(JLga/o;)Lga/o;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    if-nez v6, :cond_c

    .line 245
    .line 246
    :cond_b
    :goto_2
    move-object/from16 v7, v16

    .line 247
    .line 248
    const/4 v6, 0x1

    .line 249
    goto :goto_1

    .line 250
    :cond_c
    move-object v1, v6

    .line 251
    :cond_d
    invoke-virtual/range {v0 .. v5}, Lga/c;->E(Lga/o;IJLjava/lang/Object;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v6

    .line 255
    sget-object v7, Lga/f;->m:Lja/x;

    .line 256
    .line 257
    if-ne v6, v7, :cond_e

    .line 258
    .line 259
    invoke-virtual {v5, v1, v2}, Lga/c$a;->b(Lja/v;I)V

    .line 260
    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_e
    sget-object v2, Lga/f;->o:Lja/x;

    .line 264
    .line 265
    if-ne v6, v2, :cond_f

    .line 266
    .line 267
    invoke-virtual {v0}, Lga/c;->u()J

    .line 268
    .line 269
    .line 270
    move-result-wide v6

    .line 271
    cmp-long v2, v3, v6

    .line 272
    .line 273
    if-gez v2, :cond_b

    .line 274
    .line 275
    invoke-virtual {v1}, Lja/b;->b()V

    .line 276
    .line 277
    .line 278
    goto :goto_2

    .line 279
    :cond_f
    sget-object v0, Lga/f;->n:Lja/x;

    .line 280
    .line 281
    if-eq v6, v0, :cond_10

    .line 282
    .line 283
    invoke-virtual {v1}, Lja/b;->b()V

    .line 284
    .line 285
    .line 286
    iput-object v6, v5, Lga/c$a;->j:Ljava/lang/Object;

    .line 287
    .line 288
    iput-object v8, v5, Lga/c$a;->k:Lea/k;

    .line 289
    .line 290
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 291
    .line 292
    if-eqz v12, :cond_12

    .line 293
    .line 294
    new-instance v8, Lga/b;

    .line 295
    .line 296
    invoke-direct {v8, v13, v12, v6}, Lga/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    goto :goto_3

    .line 300
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 301
    .line 302
    const-string v1, "unexpected"

    .line 303
    .line 304
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    throw v0

    .line 308
    :cond_11
    invoke-virtual {v1}, Lja/b;->b()V

    .line 309
    .line 310
    .line 311
    iput-object v11, v5, Lga/c$a;->j:Ljava/lang/Object;

    .line 312
    .line 313
    iput-object v8, v5, Lga/c$a;->k:Lea/k;

    .line 314
    .line 315
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 316
    .line 317
    if-eqz v12, :cond_12

    .line 318
    .line 319
    new-instance v8, Lga/b;

    .line 320
    .line 321
    invoke-direct {v8, v13, v12, v11}, Lga/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    :cond_12
    :goto_3
    invoke-virtual {v10, v0, v8}, Lea/k;->B(Ljava/lang/Object;Ls9/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 325
    .line 326
    .line 327
    :goto_4
    invoke-virtual {v10}, Lea/k;->t()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 332
    .line 333
    return-object v0

    .line 334
    :goto_5
    invoke-virtual {v10}, Lea/k;->A()V

    .line 335
    .line 336
    .line 337
    throw v0

    .line 338
    :cond_13
    invoke-virtual {v1}, Lja/b;->b()V

    .line 339
    .line 340
    .line 341
    iput-object v0, v5, Lga/c$a;->j:Ljava/lang/Object;

    .line 342
    .line 343
    const/4 v6, 0x1

    .line 344
    :goto_6
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    return-object v0

    .line 349
    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 350
    .line 351
    const-string v1, "unreachable"

    .line 352
    .line 353
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    throw v0
.end method

.method public final b(Lja/v;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lga/c$a;->k:Lea/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lea/k;->b(Lja/v;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final c()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lga/c$a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lga/f;->p:Lja/x;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iput-object v1, p0, Lga/c$a;->j:Ljava/lang/Object;

    .line 8
    .line 9
    sget-object v1, Lga/f;->l:Lja/x;

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Lga/c;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 15
    .line 16
    iget-object v0, p0, Lga/c$a;->l:Lga/c;

    .line 17
    .line 18
    invoke-virtual {v0}, Lga/c;->s()Ljava/lang/Throwable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget v1, Lja/w;->a:I

    .line 23
    .line 24
    throw v0

    .line 25
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "`hasNext()` has not been invoked"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0
.end method
