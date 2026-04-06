.class public final Lva/c0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lva/a;

.field public final b:Z

.field public final c:Z

.field public d:I


# direct methods
.method public constructor <init>(Lua/g;Lva/a;)V
    .locals 1

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "lexer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lva/c0;->a:Lva/a;

    .line 15
    .line 16
    iget-boolean p2, p1, Lua/g;->c:Z

    .line 17
    .line 18
    iput-boolean p2, p0, Lva/c0;->b:Z

    .line 19
    .line 20
    iget-boolean p1, p1, Lua/g;->n:Z

    .line 21
    .line 22
    iput-boolean p1, p0, Lva/c0;->c:Z

    .line 23
    .line 24
    return-void
.end method

.method public static final a(Lva/c0;Ld9/c;Lk9/a;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lva/c0;->a:Lva/a;

    .line 2
    .line 3
    instance-of v1, p2, Lva/b0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, p2

    .line 8
    check-cast v1, Lva/b0;

    .line 9
    .line 10
    iget v2, v1, Lva/b0;->p:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lva/b0;->p:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lva/b0;

    .line 23
    .line 24
    invoke-direct {v1, p0, p2}, Lva/b0;-><init>(Lva/c0;Lk9/a;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p2, v1, Lva/b0;->n:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lj9/a;->j:Lj9/a;

    .line 30
    .line 31
    iget v3, v1, Lva/b0;->p:I

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x6

    .line 36
    const/4 v7, 0x7

    .line 37
    const/4 v8, 0x4

    .line 38
    const/4 v9, 0x1

    .line 39
    if-eqz v3, :cond_4

    .line 40
    .line 41
    if-ne v3, v9, :cond_3

    .line 42
    .line 43
    iget-object p0, v1, Lva/b0;->m:Ljava/lang/String;

    .line 44
    .line 45
    iget-object p1, v1, Lva/b0;->l:Ljava/util/LinkedHashMap;

    .line 46
    .line 47
    iget-object v0, v1, Lva/b0;->k:Lva/c0;

    .line 48
    .line 49
    iget-object v3, v1, Lva/b0;->j:Ld9/c;

    .line 50
    .line 51
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    check-cast p2, Lua/i;

    .line 55
    .line 56
    invoke-interface {p1, p0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    iget-object p0, v0, Lva/c0;->a:Lva/a;

    .line 60
    .line 61
    invoke-virtual {p0}, Lva/a;->e()B

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-eq p0, v8, :cond_2

    .line 66
    .line 67
    if-ne p0, v7, :cond_1

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_1
    iget-object p0, v0, Lva/c0;->a:Lva/a;

    .line 71
    .line 72
    const-string p1, "Expected end of the object or comma"

    .line 73
    .line 74
    invoke-static {p0, p1, v4, v5, v6}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 75
    .line 76
    .line 77
    throw v5

    .line 78
    :cond_2
    move p2, p0

    .line 79
    move-object p0, v0

    .line 80
    move-object v0, p1

    .line 81
    move-object p1, v3

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 84
    .line 85
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 86
    .line 87
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p0

    .line 91
    :cond_4
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v6}, Lva/a;->f(B)B

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    invoke-virtual {v0}, Lva/a;->s()B

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-eq v3, v8, :cond_a

    .line 103
    .line 104
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 105
    .line 106
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 107
    .line 108
    .line 109
    :goto_1
    iget-object v3, p0, Lva/c0;->a:Lva/a;

    .line 110
    .line 111
    invoke-virtual {v3}, Lva/a;->b()Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_6

    .line 116
    .line 117
    iget-boolean p2, p0, Lva/c0;->b:Z

    .line 118
    .line 119
    if-eqz p2, :cond_5

    .line 120
    .line 121
    invoke-virtual {v3}, Lva/a;->j()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    goto :goto_2

    .line 126
    :cond_5
    invoke-virtual {v3}, Lva/a;->i()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    :goto_2
    const/4 v4, 0x5

    .line 131
    invoke-virtual {v3, v4}, Lva/a;->f(B)B

    .line 132
    .line 133
    .line 134
    iput-object p1, v1, Lva/b0;->j:Ld9/c;

    .line 135
    .line 136
    iput-object p0, v1, Lva/b0;->k:Lva/c0;

    .line 137
    .line 138
    iput-object v0, v1, Lva/b0;->l:Ljava/util/LinkedHashMap;

    .line 139
    .line 140
    iput-object p2, v1, Lva/b0;->m:Ljava/lang/String;

    .line 141
    .line 142
    iput v9, v1, Lva/b0;->p:I

    .line 143
    .line 144
    invoke-virtual {p1, v1}, Ld9/c;->a(Lva/b0;)V

    .line 145
    .line 146
    .line 147
    return-object v2

    .line 148
    :cond_6
    move-object p1, v0

    .line 149
    move-object v0, p0

    .line 150
    move p0, p2

    .line 151
    :goto_3
    iget-object p2, v0, Lva/c0;->a:Lva/a;

    .line 152
    .line 153
    if-ne p0, v6, :cond_7

    .line 154
    .line 155
    invoke-virtual {p2, v7}, Lva/a;->f(B)B

    .line 156
    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_7
    if-ne p0, v8, :cond_9

    .line 160
    .line 161
    iget-boolean p0, v0, Lva/c0;->c:Z

    .line 162
    .line 163
    if-eqz p0, :cond_8

    .line 164
    .line 165
    invoke-virtual {p2, v7}, Lva/a;->f(B)B

    .line 166
    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_8
    const-string p0, "object"

    .line 170
    .line 171
    invoke-static {p2, p0}, Lp9/a;->x(Lva/a;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw v5

    .line 175
    :cond_9
    :goto_4
    new-instance p0, Lua/t;

    .line 176
    .line 177
    invoke-direct {p0, p1}, Lua/t;-><init>(Ljava/util/Map;)V

    .line 178
    .line 179
    .line 180
    return-object p0

    .line 181
    :cond_a
    const-string p0, "Unexpected leading comma"

    .line 182
    .line 183
    invoke-static {v0, p0, v4, v5, v6}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 184
    .line 185
    .line 186
    throw v5
.end method


# virtual methods
.method public final b()Lua/i;
    .locals 9

    .line 1
    iget-object v0, p0, Lva/c0;->a:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->s()B

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v2}, Lva/c0;->d(Z)Lua/w;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v3}, Lva/c0;->d(Z)Lua/w;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :cond_1
    const/4 v4, 0x6

    .line 24
    const/4 v5, 0x0

    .line 25
    if-ne v1, v4, :cond_10

    .line 26
    .line 27
    iget v1, p0, Lva/c0;->d:I

    .line 28
    .line 29
    add-int/2addr v1, v2

    .line 30
    iput v1, p0, Lva/c0;->d:I

    .line 31
    .line 32
    const/16 v2, 0xc8

    .line 33
    .line 34
    if-ne v1, v2, :cond_7

    .line 35
    .line 36
    new-instance v0, Ld9/a;

    .line 37
    .line 38
    new-instance v1, Lva/a0;

    .line 39
    .line 40
    invoke-direct {v1, p0, v5}, Lva/a0;-><init>(Lva/c0;Li9/e;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v0, v1}, Ld9/a;-><init>(Ls9/f;)V

    .line 44
    .line 45
    .line 46
    sget-object v1, Ld9/b;->a:Lj9/a;

    .line 47
    .line 48
    const-string v1, "<this>"

    .line 49
    .line 50
    new-instance v2, Ld9/d;

    .line 51
    .line 52
    iget-object v0, v0, Ld9/a;->a:Ls9/f;

    .line 53
    .line 54
    sget-object v3, Ld9/r0;->a:Ld9/r0;

    .line 55
    .line 56
    invoke-direct {v2, v0, v3}, Ld9/d;-><init>(Ls9/f;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_0
    iget-object v0, v2, Ld9/d;->m:Ljava/lang/Object;

    .line 60
    .line 61
    iget-object v3, v2, Ld9/d;->l:Li9/e;

    .line 62
    .line 63
    if-nez v3, :cond_3

    .line 64
    .line 65
    invoke-static {v0}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    check-cast v0, Lua/i;

    .line 69
    .line 70
    goto/16 :goto_6

    .line 71
    .line 72
    :cond_3
    sget-object v4, Ld9/b;->a:Lj9/a;

    .line 73
    .line 74
    sget v5, Ld9/u;->j:I

    .line 75
    .line 76
    invoke-static {v4, v0}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-eqz v5, :cond_6

    .line 81
    .line 82
    :try_start_0
    iget-object v0, v2, Ld9/d;->j:Ls9/f;

    .line 83
    .line 84
    iget-object v4, v2, Ld9/d;->k:Ljava/lang/Object;

    .line 85
    .line 86
    instance-of v5, v0, Lk9/a;

    .line 87
    .line 88
    const/4 v6, 0x3

    .line 89
    if-nez v5, :cond_5

    .line 90
    .line 91
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v3}, Li9/e;->getContext()Li9/j;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    sget-object v7, Li9/k;->j:Li9/k;

    .line 99
    .line 100
    if-ne v5, v7, :cond_4

    .line 101
    .line 102
    new-instance v5, Lj9/d;

    .line 103
    .line 104
    invoke-direct {v5, v3}, Lj9/d;-><init>(Li9/e;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    new-instance v7, Lj9/e;

    .line 109
    .line 110
    invoke-direct {v7, v3, v5}, Lj9/e;-><init>(Li9/e;Li9/j;)V

    .line 111
    .line 112
    .line 113
    move-object v5, v7

    .line 114
    :goto_1
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p0;->d(ILjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v0, v2, v4, v5}, Ls9/f;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    goto :goto_2

    .line 122
    :cond_5
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p0;->d(ILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-interface {v0, v2, v4, v3}, Ls9/f;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 129
    :goto_2
    sget-object v4, Lj9/a;->j:Lj9/a;

    .line 130
    .line 131
    if-eq v0, v4, :cond_2

    .line 132
    .line 133
    invoke-interface {v3, v0}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :catchall_0
    move-exception v0

    .line 138
    sget v4, Ld9/u;->j:I

    .line 139
    .line 140
    invoke-static {v0}, Lcom/bumptech/glide/d;->D(Ljava/lang/Throwable;)Ld9/t;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-interface {v3, v0}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_6
    iput-object v4, v2, Ld9/d;->m:Ljava/lang/Object;

    .line 149
    .line 150
    invoke-interface {v3, v0}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_7
    invoke-virtual {v0, v4}, Lva/a;->f(B)B

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    invoke-virtual {v0}, Lva/a;->s()B

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    const/4 v6, 0x4

    .line 163
    if-eq v2, v6, :cond_f

    .line 164
    .line 165
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 166
    .line 167
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 168
    .line 169
    .line 170
    :cond_8
    invoke-virtual {v0}, Lva/a;->b()Z

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    const/4 v8, 0x7

    .line 175
    if-eqz v7, :cond_b

    .line 176
    .line 177
    iget-boolean v1, p0, Lva/c0;->b:Z

    .line 178
    .line 179
    if-eqz v1, :cond_9

    .line 180
    .line 181
    invoke-virtual {v0}, Lva/a;->j()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    goto :goto_3

    .line 186
    :cond_9
    invoke-virtual {v0}, Lva/a;->i()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    :goto_3
    const/4 v7, 0x5

    .line 191
    invoke-virtual {v0, v7}, Lva/a;->f(B)B

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0}, Lva/c0;->b()Lua/i;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    invoke-interface {v2, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0}, Lva/a;->e()B

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    if-eq v1, v6, :cond_8

    .line 206
    .line 207
    if-ne v1, v8, :cond_a

    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_a
    const-string v1, "Expected end of the object or comma"

    .line 211
    .line 212
    invoke-static {v0, v1, v3, v5, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 213
    .line 214
    .line 215
    throw v5

    .line 216
    :cond_b
    :goto_4
    if-ne v1, v4, :cond_c

    .line 217
    .line 218
    invoke-virtual {v0, v8}, Lva/a;->f(B)B

    .line 219
    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_c
    if-ne v1, v6, :cond_e

    .line 223
    .line 224
    iget-boolean v1, p0, Lva/c0;->c:Z

    .line 225
    .line 226
    if-eqz v1, :cond_d

    .line 227
    .line 228
    invoke-virtual {v0, v8}, Lva/a;->f(B)B

    .line 229
    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_d
    const-string v1, "object"

    .line 233
    .line 234
    invoke-static {v0, v1}, Lp9/a;->x(Lva/a;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw v5

    .line 238
    :cond_e
    :goto_5
    new-instance v0, Lua/t;

    .line 239
    .line 240
    invoke-direct {v0, v2}, Lua/t;-><init>(Ljava/util/Map;)V

    .line 241
    .line 242
    .line 243
    :goto_6
    iget v1, p0, Lva/c0;->d:I

    .line 244
    .line 245
    add-int/lit8 v1, v1, -0x1

    .line 246
    .line 247
    iput v1, p0, Lva/c0;->d:I

    .line 248
    .line 249
    return-object v0

    .line 250
    :cond_f
    const-string v1, "Unexpected leading comma"

    .line 251
    .line 252
    invoke-static {v0, v1, v3, v5, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 253
    .line 254
    .line 255
    throw v5

    .line 256
    :cond_10
    const/16 v2, 0x8

    .line 257
    .line 258
    if-ne v1, v2, :cond_11

    .line 259
    .line 260
    invoke-virtual {p0}, Lva/c0;->c()Lua/c;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    return-object v0

    .line 265
    :cond_11
    invoke-static {v1}, Lpa/e;->O(B)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    const-string v2, "Cannot read Json element because of unexpected "

    .line 270
    .line 271
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-static {v0, v1, v3, v5, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 276
    .line 277
    .line 278
    throw v5
.end method

.method public final c()Lua/c;
    .locals 8

    .line 1
    iget-object v0, p0, Lva/c0;->a:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->e()B

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Lva/a;->s()B

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x4

    .line 14
    if-eq v2, v5, :cond_7

    .line 15
    .line 16
    new-instance v2, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lva/a;->b()Z

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    const/16 v7, 0x9

    .line 26
    .line 27
    if-eqz v6, :cond_3

    .line 28
    .line 29
    invoke-virtual {p0}, Lva/c0;->b()Lua/i;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lva/a;->e()B

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eq v1, v5, :cond_0

    .line 41
    .line 42
    if-ne v1, v7, :cond_1

    .line 43
    .line 44
    const/4 v6, 0x1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v6, v3

    .line 47
    :goto_1
    iget v7, v0, Lva/a;->a:I

    .line 48
    .line 49
    if-eqz v6, :cond_2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const-string v1, "Expected end of the array or comma"

    .line 53
    .line 54
    invoke-static {v0, v1, v7, v4, v5}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    throw v4

    .line 58
    :cond_3
    const/16 v3, 0x8

    .line 59
    .line 60
    if-ne v1, v3, :cond_4

    .line 61
    .line 62
    invoke-virtual {v0, v7}, Lva/a;->f(B)B

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    if-ne v1, v5, :cond_6

    .line 67
    .line 68
    iget-boolean v1, p0, Lva/c0;->c:Z

    .line 69
    .line 70
    if-eqz v1, :cond_5

    .line 71
    .line 72
    invoke-virtual {v0, v7}, Lva/a;->f(B)B

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_5
    const-string v1, "array"

    .line 77
    .line 78
    invoke-static {v0, v1}, Lp9/a;->x(Lva/a;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v4

    .line 82
    :cond_6
    :goto_2
    new-instance v0, Lua/c;

    .line 83
    .line 84
    invoke-direct {v0, v2}, Lua/c;-><init>(Ljava/util/List;)V

    .line 85
    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_7
    const-string v1, "Unexpected leading comma"

    .line 89
    .line 90
    const/4 v2, 0x6

    .line 91
    invoke-static {v0, v1, v3, v4, v2}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 92
    .line 93
    .line 94
    throw v4
.end method

.method public final d(Z)Lua/w;
    .locals 7

    .line 1
    iget-boolean v0, p0, Lva/c0;->b:Z

    .line 2
    .line 3
    iget-object v1, p0, Lva/c0;->a:Lva/a;

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {v1}, Lva/a;->i()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    move-object v2, v0

    .line 15
    goto :goto_2

    .line 16
    :cond_1
    :goto_1
    invoke-virtual {v1}, Lva/a;->j()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :goto_2
    if-nez p1, :cond_2

    .line 22
    .line 23
    const-string v0, "null"

    .line 24
    .line 25
    invoke-static {v2, v0}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    sget-object p1, Lua/r;->INSTANCE:Lua/r;

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_2
    new-instance v1, Lua/n;

    .line 35
    .line 36
    const/4 v5, 0x4

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    move v3, p1

    .line 40
    invoke-direct/range {v1 .. v6}, Lua/n;-><init>(Ljava/lang/Object;ZLra/p;ILkotlin/jvm/internal/k;)V

    .line 41
    .line 42
    .line 43
    return-object v1
.end method
