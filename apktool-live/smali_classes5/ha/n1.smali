.class public final Lha/n1;
.super Lia/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/v0;
.implements Lha/j;
.implements Lia/o;


# static fields
.field public static final synthetic o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _state$volatile:Ljava/lang/Object;

.field public n:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "_state$volatile"

    .line 4
    .line 5
    const-class v2, Lha/n1;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lha/n1;->o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lia/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lha/n1;->_state$volatile:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lha/n1;->i(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method public final b(Li9/j;ILga/a;)Lha/j;
    .locals 1

    .line 1
    sget-object v0, Lha/o1;->a:Lja/x;

    .line 2
    .line 3
    if-ltz p2, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    if-ge p2, v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, -0x2

    .line 10
    if-ne p2, v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lga/a;->k:Lga/a;

    .line 13
    .line 14
    if-ne p3, v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    sget-object v0, Lha/a1;->a:Lja/x;

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    const/4 v0, -0x3

    .line 22
    if-ne p2, v0, :cond_3

    .line 23
    .line 24
    :cond_2
    sget-object v0, Lga/a;->j:Lga/a;

    .line 25
    .line 26
    if-ne p3, v0, :cond_3

    .line 27
    .line 28
    :goto_1
    return-object p0

    .line 29
    :cond_3
    new-instance v0, Lia/h;

    .line 30
    .line 31
    invoke-direct {v0, p0, p1, p2, p3}, Lia/h;-><init>(Lha/j;Li9/j;ILga/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public final c()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "MutableStateFlow.resetReplayCache is not supported"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final collect(Lha/k;Li9/e;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    instance-of v3, v2, Lha/m1;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Lha/m1;

    .line 13
    .line 14
    iget v4, v3, Lha/m1;->q:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lha/m1;->q:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lha/m1;

    .line 27
    .line 28
    invoke-direct {v3, v1, v2}, Lha/m1;-><init>(Lha/n1;Li9/e;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, Lha/m1;->o:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lj9/a;->j:Lj9/a;

    .line 34
    .line 35
    iget v5, v3, Lha/m1;->q:I

    .line 36
    .line 37
    const/4 v7, 0x3

    .line 38
    const/4 v8, 0x2

    .line 39
    const/4 v9, 0x1

    .line 40
    if-eqz v5, :cond_4

    .line 41
    .line 42
    if-eq v5, v9, :cond_3

    .line 43
    .line 44
    if-eq v5, v8, :cond_2

    .line 45
    .line 46
    if-ne v5, v7, :cond_1

    .line 47
    .line 48
    iget-object v0, v3, Lha/m1;->n:Ljava/lang/Object;

    .line 49
    .line 50
    iget-object v5, v3, Lha/m1;->m:Lea/i1;

    .line 51
    .line 52
    iget-object v10, v3, Lha/m1;->l:Lha/p1;

    .line 53
    .line 54
    iget-object v11, v3, Lha/m1;->k:Lha/k;

    .line 55
    .line 56
    iget-object v12, v3, Lha/m1;->j:Lha/n1;

    .line 57
    .line 58
    :try_start_0
    invoke-static {v2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    goto/16 :goto_8

    .line 64
    .line 65
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 66
    .line 67
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 68
    .line 69
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v0

    .line 73
    :cond_2
    iget-object v0, v3, Lha/m1;->n:Ljava/lang/Object;

    .line 74
    .line 75
    iget-object v5, v3, Lha/m1;->m:Lea/i1;

    .line 76
    .line 77
    iget-object v10, v3, Lha/m1;->l:Lha/p1;

    .line 78
    .line 79
    iget-object v11, v3, Lha/m1;->k:Lha/k;

    .line 80
    .line 81
    iget-object v12, v3, Lha/m1;->j:Lha/n1;

    .line 82
    .line 83
    :try_start_1
    invoke-static {v2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    .line 85
    .line 86
    goto/16 :goto_5

    .line 87
    .line 88
    :cond_3
    iget-object v10, v3, Lha/m1;->l:Lha/p1;

    .line 89
    .line 90
    iget-object v0, v3, Lha/m1;->k:Lha/k;

    .line 91
    .line 92
    iget-object v12, v3, Lha/m1;->j:Lha/n1;

    .line 93
    .line 94
    :try_start_2
    invoke-static {v2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    invoke-static {v2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Lia/b;->d()Lia/d;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    move-object v10, v2

    .line 106
    check-cast v10, Lha/p1;

    .line 107
    .line 108
    :try_start_3
    instance-of v2, v0, Lha/r1;

    .line 109
    .line 110
    if-eqz v2, :cond_5

    .line 111
    .line 112
    move-object v2, v0

    .line 113
    check-cast v2, Lha/r1;

    .line 114
    .line 115
    iput-object v1, v3, Lha/m1;->j:Lha/n1;

    .line 116
    .line 117
    iput-object v0, v3, Lha/m1;->k:Lha/k;

    .line 118
    .line 119
    iput-object v10, v3, Lha/m1;->l:Lha/p1;

    .line 120
    .line 121
    iput v9, v3, Lha/m1;->q:I

    .line 122
    .line 123
    invoke-virtual {v2, v3}, Lha/r1;->b(Lk9/c;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 127
    if-ne v2, v4, :cond_5

    .line 128
    .line 129
    goto/16 :goto_7

    .line 130
    .line 131
    :catchall_1
    move-exception v0

    .line 132
    move-object v12, v1

    .line 133
    goto/16 :goto_8

    .line 134
    .line 135
    :cond_5
    move-object v12, v1

    .line 136
    :goto_1
    :try_start_4
    invoke-interface {v3}, Li9/e;->getContext()Li9/j;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    sget-object v5, Lea/h1;->j:Lea/h1;

    .line 141
    .line 142
    invoke-interface {v2, v5}, Li9/j;->get(Li9/i;)Li9/h;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    check-cast v2, Lea/i1;

    .line 147
    .line 148
    move-object v11, v0

    .line 149
    move-object v5, v2

    .line 150
    const/4 v0, 0x0

    .line 151
    :cond_6
    :goto_2
    sget-object v2, Lha/n1;->o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 152
    .line 153
    invoke-virtual {v2, v12}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    if-eqz v5, :cond_8

    .line 158
    .line 159
    invoke-interface {v5}, Lea/i1;->isActive()Z

    .line 160
    .line 161
    .line 162
    move-result v13

    .line 163
    if-eqz v13, :cond_7

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_7
    invoke-interface {v5}, Lea/i1;->d()Ljava/util/concurrent/CancellationException;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    throw v0

    .line 171
    :cond_8
    :goto_3
    if-eqz v0, :cond_9

    .line 172
    .line 173
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v13

    .line 177
    if-nez v13, :cond_c

    .line 178
    .line 179
    :cond_9
    sget-object v0, Lia/r;->a:Lja/x;

    .line 180
    .line 181
    if-ne v2, v0, :cond_a

    .line 182
    .line 183
    const/4 v0, 0x0

    .line 184
    goto :goto_4

    .line 185
    :cond_a
    move-object v0, v2

    .line 186
    :goto_4
    iput-object v12, v3, Lha/m1;->j:Lha/n1;

    .line 187
    .line 188
    iput-object v11, v3, Lha/m1;->k:Lha/k;

    .line 189
    .line 190
    iput-object v10, v3, Lha/m1;->l:Lha/p1;

    .line 191
    .line 192
    iput-object v5, v3, Lha/m1;->m:Lea/i1;

    .line 193
    .line 194
    iput-object v2, v3, Lha/m1;->n:Ljava/lang/Object;

    .line 195
    .line 196
    iput v8, v3, Lha/m1;->q:I

    .line 197
    .line 198
    invoke-interface {v11, v0, v3}, Lha/k;->emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    if-ne v0, v4, :cond_b

    .line 203
    .line 204
    goto :goto_7

    .line 205
    :cond_b
    move-object v0, v2

    .line 206
    :cond_c
    :goto_5
    iget-object v2, v10, Lha/p1;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 207
    .line 208
    sget-object v13, Lha/o1;->a:Lja/x;

    .line 209
    .line 210
    invoke-virtual {v2, v13}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-static {v2}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    sget-object v14, Lha/o1;->b:Lja/x;

    .line 218
    .line 219
    if-ne v2, v14, :cond_d

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_d
    iput-object v12, v3, Lha/m1;->j:Lha/n1;

    .line 223
    .line 224
    iput-object v11, v3, Lha/m1;->k:Lha/k;

    .line 225
    .line 226
    iput-object v10, v3, Lha/m1;->l:Lha/p1;

    .line 227
    .line 228
    iput-object v5, v3, Lha/m1;->m:Lea/i1;

    .line 229
    .line 230
    iput-object v0, v3, Lha/m1;->n:Ljava/lang/Object;

    .line 231
    .line 232
    iput v7, v3, Lha/m1;->q:I

    .line 233
    .line 234
    sget-object v2, Ld9/r0;->a:Ld9/r0;

    .line 235
    .line 236
    new-instance v14, Lea/k;

    .line 237
    .line 238
    invoke-static {v3}, Lj9/f;->b(Li9/e;)Li9/e;

    .line 239
    .line 240
    .line 241
    move-result-object v15

    .line 242
    invoke-direct {v14, v15, v9}, Lea/k;-><init>(Li9/e;I)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v14}, Lea/k;->u()V

    .line 246
    .line 247
    .line 248
    iget-object v15, v10, Lha/p1;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 249
    .line 250
    :cond_e
    invoke-virtual {v15, v13, v14}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v16

    .line 254
    if-eqz v16, :cond_f

    .line 255
    .line 256
    goto :goto_6

    .line 257
    :cond_f
    invoke-virtual {v15}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v6

    .line 261
    if-eq v6, v13, :cond_e

    .line 262
    .line 263
    sget v6, Ld9/u;->j:I

    .line 264
    .line 265
    invoke-virtual {v14, v2}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    :goto_6
    invoke-virtual {v14}, Lea/k;->t()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v6

    .line 272
    sget-object v13, Lj9/a;->j:Lj9/a;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 273
    .line 274
    if-ne v6, v13, :cond_10

    .line 275
    .line 276
    move-object v2, v6

    .line 277
    :cond_10
    if-ne v2, v4, :cond_6

    .line 278
    .line 279
    :goto_7
    return-object v4

    .line 280
    :goto_8
    invoke-virtual {v12, v10}, Lia/b;->g(Lia/d;)V

    .line 281
    .line 282
    .line 283
    throw v0
.end method

.method public final e()Lia/d;
    .locals 1

    .line 1
    new-instance v0, Lha/p1;

    .line 2
    .line 3
    invoke-direct {v0}, Lha/p1;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lha/n1;->i(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 5
    .line 6
    return-object p1
.end method

.method public final f()[Lia/d;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [Lha/p1;

    .line 3
    .line 4
    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lia/r;->a:Lja/x;

    .line 2
    .line 3
    sget-object v1, Lha/n1;->o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 4
    .line 5
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v1, v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_0
    return-object v1
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lia/r;->a:Lja/x;

    .line 4
    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0, p1}, Lha/n1;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final j(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lha/n1;->o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    .line 4
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-static {v1, p1}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return v2

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto/16 :goto_5

    .line 21
    .line 22
    :cond_0
    :try_start_1
    invoke-static {v1, p2}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    const/4 v1, 0x1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return v1

    .line 31
    :cond_1
    :try_start_2
    invoke-virtual {v0, p0, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget p1, p0, Lha/n1;->n:I

    .line 35
    .line 36
    and-int/lit8 p2, p1, 0x1

    .line 37
    .line 38
    if-nez p2, :cond_b

    .line 39
    .line 40
    add-int/2addr p1, v1

    .line 41
    iput p1, p0, Lha/n1;->n:I

    .line 42
    .line 43
    iget-object p2, p0, Lia/b;->j:[Lia/d;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 44
    .line 45
    monitor-exit p0

    .line 46
    :goto_0
    check-cast p2, [Lha/p1;

    .line 47
    .line 48
    if-eqz p2, :cond_9

    .line 49
    .line 50
    array-length v0, p2

    .line 51
    move v3, v2

    .line 52
    :goto_1
    if-ge v3, v0, :cond_9

    .line 53
    .line 54
    aget-object v4, p2, v3

    .line 55
    .line 56
    if-eqz v4, :cond_8

    .line 57
    .line 58
    iget-object v4, v4, Lha/p1;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 59
    .line 60
    :goto_2
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    if-nez v5, :cond_2

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_2
    sget-object v6, Lha/o1;->b:Lja/x;

    .line 68
    .line 69
    if-ne v5, v6, :cond_3

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_3
    sget-object v7, Lha/o1;->a:Lja/x;

    .line 73
    .line 74
    if-ne v5, v7, :cond_6

    .line 75
    .line 76
    :cond_4
    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    if-eqz v7, :cond_5

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_5
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    if-eq v7, v5, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_6
    invoke-virtual {v4, v5, v7}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-eqz v6, :cond_7

    .line 95
    .line 96
    check-cast v5, Lea/k;

    .line 97
    .line 98
    sget v4, Ld9/u;->j:I

    .line 99
    .line 100
    sget-object v4, Ld9/r0;->a:Ld9/r0;

    .line 101
    .line 102
    invoke-virtual {v5, v4}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_7
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    if-eq v6, v5, :cond_6

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_8
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_9
    monitor-enter p0

    .line 117
    :try_start_3
    iget p2, p0, Lha/n1;->n:I

    .line 118
    .line 119
    if-ne p2, p1, :cond_a

    .line 120
    .line 121
    add-int/2addr p1, v1

    .line 122
    iput p1, p0, Lha/n1;->n:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 123
    .line 124
    monitor-exit p0

    .line 125
    return v1

    .line 126
    :catchall_1
    move-exception p1

    .line 127
    goto :goto_4

    .line 128
    :cond_a
    :try_start_4
    iget-object p1, p0, Lia/b;->j:[Lia/d;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 129
    .line 130
    monitor-exit p0

    .line 131
    move v8, p2

    .line 132
    move-object p2, p1

    .line 133
    move p1, v8

    .line 134
    goto :goto_0

    .line 135
    :goto_4
    monitor-exit p0

    .line 136
    throw p1

    .line 137
    :cond_b
    add-int/lit8 p1, p1, 0x2

    .line 138
    .line 139
    :try_start_5
    iput p1, p0, Lha/n1;->n:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 140
    .line 141
    monitor-exit p0

    .line 142
    return v1

    .line 143
    :goto_5
    monitor-exit p0

    .line 144
    throw p1
.end method
