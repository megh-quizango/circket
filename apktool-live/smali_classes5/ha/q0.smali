.class public final Lha/q0;
.super Lk9/j;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public k:I

.field public final synthetic l:Lha/j;

.field public final synthetic m:Lha/n1;

.field public final synthetic n:Ljava/lang/Float;

.field public synthetic o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lha/j;Lha/n1;Ljava/lang/Float;Li9/e;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lha/q0;->j:I

    .line 1
    iput-object p1, p0, Lha/q0;->l:Lha/j;

    iput-object p2, p0, Lha/q0;->m:Lha/n1;

    iput-object p3, p0, Lha/q0;->n:Ljava/lang/Float;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lk9/j;-><init>(ILi9/e;)V

    return-void
.end method

.method public constructor <init>(Lha/k1;Lha/j;Lha/n1;Ljava/lang/Float;Li9/e;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lha/q0;->j:I

    .line 2
    iput-object p1, p0, Lha/q0;->o:Ljava/lang/Object;

    iput-object p2, p0, Lha/q0;->l:Lha/j;

    iput-object p3, p0, Lha/q0;->m:Lha/n1;

    iput-object p4, p0, Lha/q0;->n:Ljava/lang/Float;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lk9/j;-><init>(ILi9/e;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Li9/e;)Li9/e;
    .locals 7

    .line 1
    iget v0, p0, Lha/q0;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v1, Lha/q0;

    .line 7
    .line 8
    iget-object p1, p0, Lha/q0;->o:Ljava/lang/Object;

    .line 9
    .line 10
    move-object v2, p1

    .line 11
    check-cast v2, Lha/k1;

    .line 12
    .line 13
    iget-object v4, p0, Lha/q0;->m:Lha/n1;

    .line 14
    .line 15
    iget-object v5, p0, Lha/q0;->n:Ljava/lang/Float;

    .line 16
    .line 17
    iget-object v3, p0, Lha/q0;->l:Lha/j;

    .line 18
    .line 19
    move-object v6, p2

    .line 20
    invoke-direct/range {v1 .. v6}, Lha/q0;-><init>(Lha/k1;Lha/j;Lha/n1;Ljava/lang/Float;Li9/e;)V

    .line 21
    .line 22
    .line 23
    return-object v1

    .line 24
    :pswitch_0
    move-object v6, p2

    .line 25
    new-instance p2, Lha/q0;

    .line 26
    .line 27
    iget-object v0, p0, Lha/q0;->m:Lha/n1;

    .line 28
    .line 29
    iget-object v1, p0, Lha/q0;->n:Ljava/lang/Float;

    .line 30
    .line 31
    iget-object v2, p0, Lha/q0;->l:Lha/j;

    .line 32
    .line 33
    invoke-direct {p2, v2, v0, v1, v6}, Lha/q0;-><init>(Lha/j;Lha/n1;Ljava/lang/Float;Li9/e;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p2, Lha/q0;->o:Ljava/lang/Object;

    .line 37
    .line 38
    return-object p2

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lha/q0;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lea/c0;

    .line 7
    .line 8
    check-cast p2, Li9/e;

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2}, Lha/q0;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lha/q0;

    .line 15
    .line 16
    sget-object p2, Ld9/r0;->a:Ld9/r0;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lha/q0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :pswitch_0
    check-cast p1, Lha/c1;

    .line 24
    .line 25
    check-cast p2, Li9/e;

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2}, Lha/q0;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lha/q0;

    .line 32
    .line 33
    sget-object p2, Ld9/r0;->a:Ld9/r0;

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Lha/q0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lha/q0;->j:I

    .line 4
    .line 5
    sget-object v2, Ld9/r0;->a:Ld9/r0;

    .line 6
    .line 7
    iget-object v3, v0, Lha/q0;->n:Ljava/lang/Float;

    .line 8
    .line 9
    const-string v4, "call to \'resume\' before \'invoke\' with coroutine"

    .line 10
    .line 11
    iget-object v5, v0, Lha/q0;->m:Lha/n1;

    .line 12
    .line 13
    const/4 v6, 0x2

    .line 14
    iget-object v7, v0, Lha/q0;->l:Lha/j;

    .line 15
    .line 16
    const/4 v8, 0x1

    .line 17
    const/4 v9, 0x0

    .line 18
    packed-switch v1, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Lha/q0;->o:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Lha/k1;

    .line 24
    .line 25
    sget-object v10, Lj9/a;->j:Lj9/a;

    .line 26
    .line 27
    iget v11, v0, Lha/q0;->k:I

    .line 28
    .line 29
    const/4 v12, 0x4

    .line 30
    const/4 v13, 0x3

    .line 31
    if-eqz v11, :cond_3

    .line 32
    .line 33
    if-eq v11, v8, :cond_2

    .line 34
    .line 35
    if-eq v11, v6, :cond_1

    .line 36
    .line 37
    if-eq v11, v13, :cond_2

    .line 38
    .line 39
    if-ne v11, v12, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v1

    .line 48
    :cond_1
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    :goto_0
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_6

    .line 56
    .line 57
    :cond_3
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object v4, Lha/f1;->a:Lha/e1;

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    sget-object v4, Lha/e1;->b:Lha/g1;

    .line 66
    .line 67
    if-ne v1, v4, :cond_4

    .line 68
    .line 69
    iput v8, v0, Lha/q0;->k:I

    .line 70
    .line 71
    invoke-interface {v7, v5, v0}, Lha/j;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    if-ne v1, v10, :cond_a

    .line 76
    .line 77
    goto/16 :goto_5

    .line 78
    .line 79
    :cond_4
    sget-object v4, Lha/e1;->c:Lha/h1;

    .line 80
    .line 81
    if-ne v1, v4, :cond_6

    .line 82
    .line 83
    invoke-virtual {v5}, Lia/b;->h()Lia/x;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    new-instance v3, Lha/p0;

    .line 88
    .line 89
    invoke-direct {v3, v6, v9}, Lk9/j;-><init>(ILi9/e;)V

    .line 90
    .line 91
    .line 92
    iput v6, v0, Lha/q0;->k:I

    .line 93
    .line 94
    invoke-static {v1, v3, v0}, Lha/m;->j(Lha/j;Ls9/e;Li9/e;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-ne v1, v10, :cond_5

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_5
    :goto_1
    iput v13, v0, Lha/q0;->k:I

    .line 102
    .line 103
    invoke-interface {v7, v5, v0}, Lha/j;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    if-ne v1, v10, :cond_a

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_6
    invoke-virtual {v5}, Lia/b;->h()Lia/x;

    .line 111
    .line 112
    .line 113
    move-result-object v15

    .line 114
    new-instance v14, Lha/i1;

    .line 115
    .line 116
    invoke-direct {v14, v1, v9}, Lha/i1;-><init>(Lha/k1;Li9/e;)V

    .line 117
    .line 118
    .line 119
    sget v1, Lha/h0;->a:I

    .line 120
    .line 121
    new-instance v13, Lia/l;

    .line 122
    .line 123
    const/16 v19, 0x1c

    .line 124
    .line 125
    const/16 v20, 0x0

    .line 126
    .line 127
    const/16 v16, 0x0

    .line 128
    .line 129
    const/16 v17, 0x0

    .line 130
    .line 131
    const/16 v18, 0x0

    .line 132
    .line 133
    invoke-direct/range {v13 .. v20}, Lia/l;-><init>(Ls9/f;Lha/j;Li9/j;ILga/a;ILkotlin/jvm/internal/k;)V

    .line 134
    .line 135
    .line 136
    new-instance v1, Lha/j1;

    .line 137
    .line 138
    invoke-direct {v1, v6, v9}, Lk9/j;-><init>(ILi9/e;)V

    .line 139
    .line 140
    .line 141
    new-instance v4, Lha/a0;

    .line 142
    .line 143
    invoke-direct {v4, v13, v1}, Lha/a0;-><init>(Lha/j;Ls9/e;)V

    .line 144
    .line 145
    .line 146
    instance-of v1, v4, Lha/l1;

    .line 147
    .line 148
    sget-object v6, Lha/m;->a:Landroidx/compose/ui/text/f;

    .line 149
    .line 150
    sget-object v8, Lha/m;->b:Landroidx/compose/ui/text/e;

    .line 151
    .line 152
    if-eqz v1, :cond_7

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_7
    new-instance v1, Lha/i;

    .line 156
    .line 157
    invoke-direct {v1, v4, v6, v8}, Lha/i;-><init>(Lha/j;Ls9/c;Ls9/e;)V

    .line 158
    .line 159
    .line 160
    move-object v4, v1

    .line 161
    :goto_2
    nop

    .line 162
    instance-of v1, v4, Lha/l1;

    .line 163
    .line 164
    if-eqz v1, :cond_8

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_8
    instance-of v1, v4, Lha/i;

    .line 168
    .line 169
    if-eqz v1, :cond_9

    .line 170
    .line 171
    move-object v1, v4

    .line 172
    check-cast v1, Lha/i;

    .line 173
    .line 174
    iget-object v11, v1, Lha/i;->k:Ls9/c;

    .line 175
    .line 176
    if-ne v11, v6, :cond_9

    .line 177
    .line 178
    iget-object v11, v1, Lha/i;->l:Ls9/e;

    .line 179
    .line 180
    if-ne v11, v8, :cond_9

    .line 181
    .line 182
    :goto_3
    move-object v4, v1

    .line 183
    goto :goto_4

    .line 184
    :cond_9
    new-instance v1, Lha/i;

    .line 185
    .line 186
    invoke-direct {v1, v4, v6, v8}, Lha/i;-><init>(Lha/j;Ls9/c;Ls9/e;)V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :goto_4
    new-instance v1, Lha/q0;

    .line 191
    .line 192
    invoke-direct {v1, v7, v5, v3, v9}, Lha/q0;-><init>(Lha/j;Lha/n1;Ljava/lang/Float;Li9/e;)V

    .line 193
    .line 194
    .line 195
    iput v12, v0, Lha/q0;->k:I

    .line 196
    .line 197
    invoke-static {v4, v1, v0}, Lha/m;->f(Lha/j;Ls9/e;Li9/e;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    if-ne v1, v10, :cond_a

    .line 202
    .line 203
    :goto_5
    move-object v2, v10

    .line 204
    :cond_a
    :goto_6
    return-object v2

    .line 205
    :pswitch_0
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 206
    .line 207
    iget v10, v0, Lha/q0;->k:I

    .line 208
    .line 209
    if-eqz v10, :cond_c

    .line 210
    .line 211
    if-ne v10, v8, :cond_b

    .line 212
    .line 213
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    goto :goto_7

    .line 217
    :cond_b
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 218
    .line 219
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    throw v1

    .line 223
    :cond_c
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    iget-object v4, v0, Lha/q0;->o:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast v4, Lha/c1;

    .line 229
    .line 230
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 231
    .line 232
    .line 233
    move-result v4

    .line 234
    if-eqz v4, :cond_f

    .line 235
    .line 236
    if-eq v4, v8, :cond_10

    .line 237
    .line 238
    if-ne v4, v6, :cond_e

    .line 239
    .line 240
    sget-object v1, Lha/a1;->a:Lja/x;

    .line 241
    .line 242
    if-eq v3, v1, :cond_d

    .line 243
    .line 244
    invoke-virtual {v5, v3}, Lha/n1;->i(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    goto :goto_7

    .line 248
    :cond_d
    invoke-virtual {v5}, Lha/n1;->c()V

    .line 249
    .line 250
    .line 251
    throw v9

    .line 252
    :cond_e
    new-instance v1, Ld9/o;

    .line 253
    .line 254
    invoke-direct {v1}, Ld9/o;-><init>()V

    .line 255
    .line 256
    .line 257
    throw v1

    .line 258
    :cond_f
    iput v8, v0, Lha/q0;->k:I

    .line 259
    .line 260
    invoke-interface {v7, v5, v0}, Lha/j;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    if-ne v3, v1, :cond_10

    .line 265
    .line 266
    move-object v2, v1

    .line 267
    :cond_10
    :goto_7
    return-object v2

    .line 268
    nop

    .line 269
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
