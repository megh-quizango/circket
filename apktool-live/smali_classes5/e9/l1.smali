.class public final Le9/l1;
.super Lk9/i;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public j:Ljava/lang/Object;

.field public k:Ljava/util/Iterator;

.field public l:I

.field public m:I

.field public n:I

.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/util/Iterator;


# direct methods
.method public constructor <init>(Ljava/util/Iterator;Li9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le9/l1;->p:Ljava/util/Iterator;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lk9/i;-><init>(ILi9/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Li9/e;)Li9/e;
    .locals 2

    .line 1
    new-instance v0, Le9/l1;

    .line 2
    .line 3
    iget-object v1, p0, Le9/l1;->p:Ljava/util/Iterator;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Le9/l1;-><init>(Ljava/util/Iterator;Li9/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Le9/l1;->o:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Laa/j;

    .line 2
    .line 3
    check-cast p2, Li9/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Le9/l1;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Le9/l1;

    .line 10
    .line 11
    sget-object p2, Ld9/r0;->a:Ld9/r0;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Le9/l1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, Le9/l1;->o:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Laa/j;

    .line 4
    .line 5
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 6
    .line 7
    iget v2, p0, Le9/l1;->n:I

    .line 8
    .line 9
    const/4 v3, 0x3

    .line 10
    const/4 v4, 0x2

    .line 11
    const/4 v5, 0x1

    .line 12
    if-eqz v2, :cond_9

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    if-eq v2, v5, :cond_5

    .line 16
    .line 17
    if-eq v2, v4, :cond_4

    .line 18
    .line 19
    if-eq v2, v3, :cond_3

    .line 20
    .line 21
    const/4 v3, 0x5

    .line 22
    const/4 v4, 0x4

    .line 23
    if-eq v2, v4, :cond_1

    .line 24
    .line 25
    if-ne v2, v3, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Le9/h1;

    .line 30
    .line 31
    :goto_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_4

    .line 35
    .line 36
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_1
    iget v2, p0, Le9/l1;->m:I

    .line 45
    .line 46
    iget v7, p0, Le9/l1;->l:I

    .line 47
    .line 48
    iget-object v8, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v8, Le9/h1;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8}, Le9/h1;->a()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v8}, Le9/a;->size()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-le p1, v5, :cond_2

    .line 63
    .line 64
    iput-object v0, p0, Le9/l1;->o:Ljava/lang/Object;

    .line 65
    .line 66
    iput-object v8, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object v6, p0, Le9/l1;->k:Ljava/util/Iterator;

    .line 69
    .line 70
    iput v7, p0, Le9/l1;->l:I

    .line 71
    .line 72
    iput v2, p0, Le9/l1;->m:I

    .line 73
    .line 74
    iput v4, p0, Le9/l1;->n:I

    .line 75
    .line 76
    invoke-virtual {v0, p0, v8}, Laa/j;->a(Li9/e;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_2
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-nez p1, :cond_f

    .line 85
    .line 86
    iput-object v6, p0, Le9/l1;->o:Ljava/lang/Object;

    .line 87
    .line 88
    iput-object v6, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 89
    .line 90
    iput-object v6, p0, Le9/l1;->k:Ljava/util/Iterator;

    .line 91
    .line 92
    iput v7, p0, Le9/l1;->l:I

    .line 93
    .line 94
    iput v2, p0, Le9/l1;->m:I

    .line 95
    .line 96
    iput v3, p0, Le9/l1;->n:I

    .line 97
    .line 98
    invoke-virtual {v0, p0, v8}, Laa/j;->a(Li9/e;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    return-object v1

    .line 102
    :cond_3
    iget v2, p0, Le9/l1;->m:I

    .line 103
    .line 104
    iget v6, p0, Le9/l1;->l:I

    .line 105
    .line 106
    iget-object v7, p0, Le9/l1;->k:Ljava/util/Iterator;

    .line 107
    .line 108
    iget-object v8, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v8, Le9/h1;

    .line 111
    .line 112
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v8}, Le9/h1;->a()V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_4
    iget-object v0, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, Ljava/util/ArrayList;

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_5
    iget v2, p0, Le9/l1;->m:I

    .line 125
    .line 126
    iget v3, p0, Le9/l1;->l:I

    .line 127
    .line 128
    iget-object v7, p0, Le9/l1;->k:Ljava/util/Iterator;

    .line 129
    .line 130
    iget-object v8, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v8, Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    .line 138
    .line 139
    .line 140
    move p1, v2

    .line 141
    :cond_6
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v9

    .line 145
    if-eqz v9, :cond_8

    .line 146
    .line 147
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    if-lez p1, :cond_7

    .line 152
    .line 153
    add-int/lit8 p1, p1, -0x1

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_7
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    if-ne v9, v4, :cond_6

    .line 164
    .line 165
    iput-object v0, p0, Le9/l1;->o:Ljava/lang/Object;

    .line 166
    .line 167
    iput-object v8, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 168
    .line 169
    iput-object v7, p0, Le9/l1;->k:Ljava/util/Iterator;

    .line 170
    .line 171
    iput v3, p0, Le9/l1;->l:I

    .line 172
    .line 173
    iput v2, p0, Le9/l1;->m:I

    .line 174
    .line 175
    iput v5, p0, Le9/l1;->n:I

    .line 176
    .line 177
    invoke-virtual {v0, p0, v8}, Laa/j;->a(Li9/e;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    sget-object p1, Lj9/a;->j:Lj9/a;

    .line 181
    .line 182
    return-object v1

    .line 183
    :cond_8
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-nez p1, :cond_f

    .line 188
    .line 189
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    if-ne p1, v4, :cond_f

    .line 194
    .line 195
    iput-object v6, p0, Le9/l1;->o:Ljava/lang/Object;

    .line 196
    .line 197
    iput-object v6, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object v6, p0, Le9/l1;->k:Ljava/util/Iterator;

    .line 200
    .line 201
    iput v3, p0, Le9/l1;->l:I

    .line 202
    .line 203
    iput v2, p0, Le9/l1;->m:I

    .line 204
    .line 205
    iput v4, p0, Le9/l1;->n:I

    .line 206
    .line 207
    invoke-virtual {v0, p0, v8}, Laa/j;->a(Li9/e;Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    sget-object p1, Lj9/a;->j:Lj9/a;

    .line 211
    .line 212
    return-object v1

    .line 213
    :cond_9
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    new-instance v8, Le9/h1;

    .line 217
    .line 218
    invoke-direct {v8, v4}, Le9/h1;-><init>(I)V

    .line 219
    .line 220
    .line 221
    const/4 v2, -0x1

    .line 222
    iget-object v7, p0, Le9/l1;->p:Ljava/util/Iterator;

    .line 223
    .line 224
    move v6, v4

    .line 225
    :cond_a
    :goto_2
    iget p1, v8, Le9/h1;->k:I

    .line 226
    .line 227
    iget-object v9, v8, Le9/h1;->j:[Ljava/lang/Object;

    .line 228
    .line 229
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 230
    .line 231
    .line 232
    move-result v10

    .line 233
    if-eqz v10, :cond_f

    .line 234
    .line 235
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v10

    .line 239
    invoke-virtual {v8}, Le9/a;->size()I

    .line 240
    .line 241
    .line 242
    move-result v11

    .line 243
    if-eq v11, p1, :cond_e

    .line 244
    .line 245
    iget v11, v8, Le9/h1;->l:I

    .line 246
    .line 247
    invoke-virtual {v8}, Le9/a;->size()I

    .line 248
    .line 249
    .line 250
    move-result v12

    .line 251
    add-int/2addr v12, v11

    .line 252
    rem-int/2addr v12, p1

    .line 253
    aput-object v10, v9, v12

    .line 254
    .line 255
    invoke-virtual {v8}, Le9/a;->size()I

    .line 256
    .line 257
    .line 258
    move-result v10

    .line 259
    add-int/2addr v10, v5

    .line 260
    iput v10, v8, Le9/h1;->m:I

    .line 261
    .line 262
    invoke-virtual {v8}, Le9/a;->size()I

    .line 263
    .line 264
    .line 265
    move-result v10

    .line 266
    if-ne v10, p1, :cond_a

    .line 267
    .line 268
    invoke-virtual {v8}, Le9/a;->size()I

    .line 269
    .line 270
    .line 271
    move-result v10

    .line 272
    if-ge v10, v4, :cond_d

    .line 273
    .line 274
    shr-int/lit8 v10, p1, 0x1

    .line 275
    .line 276
    add-int/2addr p1, v10

    .line 277
    add-int/2addr p1, v5

    .line 278
    if-le p1, v4, :cond_b

    .line 279
    .line 280
    move p1, v4

    .line 281
    :cond_b
    iget v10, v8, Le9/h1;->l:I

    .line 282
    .line 283
    if-nez v10, :cond_c

    .line 284
    .line 285
    invoke-static {v9, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    const-string v9, "copyOf(...)"

    .line 290
    .line 291
    invoke-static {p1, v9}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    goto :goto_3

    .line 295
    :cond_c
    new-array p1, p1, [Ljava/lang/Object;

    .line 296
    .line 297
    invoke-virtual {v8, p1}, Le9/h1;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object p1

    .line 301
    :goto_3
    new-instance v9, Le9/h1;

    .line 302
    .line 303
    invoke-virtual {v8}, Le9/a;->size()I

    .line 304
    .line 305
    .line 306
    move-result v8

    .line 307
    invoke-direct {v9, p1, v8}, Le9/h1;-><init>([Ljava/lang/Object;I)V

    .line 308
    .line 309
    .line 310
    move-object v8, v9

    .line 311
    goto :goto_2

    .line 312
    :cond_d
    iput-object v0, p0, Le9/l1;->o:Ljava/lang/Object;

    .line 313
    .line 314
    iput-object v8, p0, Le9/l1;->j:Ljava/lang/Object;

    .line 315
    .line 316
    iput-object v7, p0, Le9/l1;->k:Ljava/util/Iterator;

    .line 317
    .line 318
    iput v6, p0, Le9/l1;->l:I

    .line 319
    .line 320
    iput v2, p0, Le9/l1;->m:I

    .line 321
    .line 322
    iput v3, p0, Le9/l1;->n:I

    .line 323
    .line 324
    invoke-virtual {v0, p0, v8}, Laa/j;->a(Li9/e;Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    sget-object p1, Lj9/a;->j:Lj9/a;

    .line 328
    .line 329
    return-object v1

    .line 330
    :cond_e
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 331
    .line 332
    const-string v0, "ring buffer is full"

    .line 333
    .line 334
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    throw p1

    .line 338
    :cond_f
    :goto_4
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 339
    .line 340
    return-object p1
.end method
