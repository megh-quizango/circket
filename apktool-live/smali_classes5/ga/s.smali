.class public Lga/s;
.super Lga/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final u:Lga/a;


# direct methods
.method public constructor <init>(ILga/a;Ls9/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lga/a;",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p3}, Lga/c;-><init>(ILs9/c;)V

    .line 3
    iput-object p2, p0, Lga/s;->u:Lga/a;

    .line 4
    sget-object p3, Lga/a;->j:Lga/a;

    if-eq p2, p3, :cond_1

    const/4 p2, 0x1

    if-lt p1, p2, :cond_0

    return-void

    .line 5
    :cond_0
    const-string p2, "Buffered channel capacity must be at least 1, but "

    const-string p3, " was specified"

    .line 6
    invoke-static {p1, p2, p3}, Landroidx/compose/foundation/b;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 7
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 8
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "This implementation does not support suspension for senders, use "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-class p2, Lga/c;

    invoke-static {p2}, Lkotlin/jvm/internal/m0;->a(Ljava/lang/Class;)Lkotlin/jvm/internal/j;

    move-result-object p2

    invoke-virtual {p2}, Lkotlin/jvm/internal/j;->c()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " instead"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 9
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public synthetic constructor <init>(ILga/a;Ls9/c;ILkotlin/jvm/internal/k;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lga/s;-><init>(ILga/a;Ls9/c;)V

    return-void
.end method


# virtual methods
.method public final H(Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lga/s;->u:Lga/a;

    .line 4
    .line 5
    sget-object v2, Lga/a;->l:Lga/a;

    .line 6
    .line 7
    sget-object v8, Ld9/r0;->a:Ld9/r0;

    .line 8
    .line 9
    const/4 v9, 0x0

    .line 10
    if-ne v1, v2, :cond_4

    .line 11
    .line 12
    invoke-super/range {p0 .. p1}, Lga/c;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Lga/n;->b:Lga/l;

    .line 17
    .line 18
    instance-of v2, v1, Lga/m;

    .line 19
    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    instance-of v2, v1, Lga/k;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    if-eqz p2, :cond_2

    .line 28
    .line 29
    iget-object v1, v0, Lga/c;->k:Ls9/c;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    move-object/from16 v3, p1

    .line 34
    .line 35
    invoke-static {v1, v3, v9}, Lea/f0;->j(Ls9/c;Ljava/lang/Object;Lja/d0;)Lja/d0;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    throw v1

    .line 43
    :cond_2
    :goto_0
    sget-object v1, Lga/n;->b:Lga/l;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    return-object v8

    .line 49
    :cond_3
    :goto_1
    return-object v1

    .line 50
    :cond_4
    move-object/from16 v3, p1

    .line 51
    .line 52
    sget-object v6, Lga/f;->d:Lja/x;

    .line 53
    .line 54
    sget-object v1, Lga/c;->p:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lga/o;

    .line 61
    .line 62
    :goto_2
    sget-object v2, Lga/c;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 63
    .line 64
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    const-wide v10, 0xfffffffffffffffL

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    and-long/2addr v10, v4

    .line 74
    const/4 v2, 0x0

    .line 75
    invoke-virtual {v0, v4, v5, v2}, Lga/c;->w(JZ)Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    sget v12, Lga/f;->b:I

    .line 80
    .line 81
    int-to-long v13, v12

    .line 82
    div-long v4, v10, v13

    .line 83
    .line 84
    move-wide v15, v10

    .line 85
    rem-long v9, v15, v13

    .line 86
    .line 87
    long-to-int v2, v9

    .line 88
    iget-wide v9, v1, Lja/v;->l:J

    .line 89
    .line 90
    cmp-long v9, v9, v4

    .line 91
    .line 92
    if-eqz v9, :cond_8

    .line 93
    .line 94
    invoke-static {v0, v4, v5, v1}, Lga/c;->a(Lga/c;JLga/o;)Lga/o;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-nez v4, :cond_7

    .line 99
    .line 100
    if-eqz v7, :cond_6

    .line 101
    .line 102
    :cond_5
    :goto_3
    sget-object v1, Lga/n;->b:Lga/l;

    .line 103
    .line 104
    invoke-virtual {v0}, Lga/c;->t()Ljava/lang/Throwable;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-static {v2}, Lga/l;->a(Ljava/lang/Throwable;)Lga/k;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    return-object v1

    .line 116
    :cond_6
    :goto_4
    const/4 v9, 0x0

    .line 117
    goto :goto_2

    .line 118
    :cond_7
    move-object v1, v4

    .line 119
    :cond_8
    move-wide v4, v15

    .line 120
    invoke-static/range {v0 .. v7}, Lga/c;->c(Lga/c;Lga/o;ILjava/lang/Object;JLjava/lang/Object;Z)I

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    move-wide v15, v4

    .line 125
    if-eqz v9, :cond_11

    .line 126
    .line 127
    const/4 v3, 0x1

    .line 128
    if-eq v9, v3, :cond_10

    .line 129
    .line 130
    const/4 v3, 0x2

    .line 131
    if-eq v9, v3, :cond_c

    .line 132
    .line 133
    const/4 v2, 0x3

    .line 134
    if-eq v9, v2, :cond_b

    .line 135
    .line 136
    const/4 v2, 0x4

    .line 137
    if-eq v9, v2, :cond_a

    .line 138
    .line 139
    const/4 v2, 0x5

    .line 140
    if-eq v9, v2, :cond_9

    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_9
    invoke-virtual {v1}, Lja/b;->b()V

    .line 144
    .line 145
    .line 146
    :goto_5
    move-object/from16 v3, p1

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_a
    sget-object v2, Lga/c;->m:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 150
    .line 151
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    .line 152
    .line 153
    .line 154
    move-result-wide v2

    .line 155
    cmp-long v2, v15, v2

    .line 156
    .line 157
    if-gez v2, :cond_5

    .line 158
    .line 159
    invoke-virtual {v1}, Lja/b;->b()V

    .line 160
    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_b
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 164
    .line 165
    const-string v2, "unexpected"

    .line 166
    .line 167
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw v1

    .line 171
    :cond_c
    if-eqz v7, :cond_d

    .line 172
    .line 173
    invoke-virtual {v1}, Lja/v;->i()V

    .line 174
    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_d
    instance-of v3, v6, Lea/l2;

    .line 178
    .line 179
    if-eqz v3, :cond_e

    .line 180
    .line 181
    move-object v9, v6

    .line 182
    check-cast v9, Lea/l2;

    .line 183
    .line 184
    goto :goto_6

    .line 185
    :cond_e
    const/4 v9, 0x0

    .line 186
    :goto_6
    if-eqz v9, :cond_f

    .line 187
    .line 188
    add-int v3, v2, v12

    .line 189
    .line 190
    invoke-interface {v9, v1, v3}, Lea/l2;->b(Lja/v;I)V

    .line 191
    .line 192
    .line 193
    :cond_f
    iget-wide v3, v1, Lja/v;->l:J

    .line 194
    .line 195
    mul-long/2addr v3, v13

    .line 196
    int-to-long v1, v2

    .line 197
    add-long/2addr v3, v1

    .line 198
    invoke-virtual {v0, v3, v4}, Lga/c;->m(J)V

    .line 199
    .line 200
    .line 201
    sget-object v1, Lga/n;->b:Lga/l;

    .line 202
    .line 203
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    return-object v8

    .line 207
    :cond_10
    sget-object v1, Lga/n;->b:Lga/l;

    .line 208
    .line 209
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    return-object v8

    .line 213
    :cond_11
    invoke-virtual {v1}, Lja/b;->b()V

    .line 214
    .line 215
    .line 216
    sget-object v1, Lga/n;->b:Lga/l;

    .line 217
    .line 218
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    .line 220
    .line 221
    return-object v8
.end method

.method public final e(Li9/e;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p2, p1}, Lga/s;->H(Ljava/lang/Object;Z)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    instance-of p1, p1, Lga/k;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    sget-object p1, Lga/n;->b:Lga/l;

    .line 11
    .line 12
    iget-object p1, p0, Lga/c;->k:Ls9/c;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {p1, p2, v0}, Lea/f0;->j(Ls9/c;Ljava/lang/Object;Lja/d0;)Lja/d0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lga/c;->t()Ljava/lang/Throwable;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p1, p2}, Ld9/g;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_0
    invoke-virtual {p0}, Lga/c;->t()Ljava/lang/Throwable;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    throw p1

    .line 36
    :cond_1
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 37
    .line 38
    return-object p1
.end method

.method public final h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lga/s;->H(Ljava/lang/Object;Z)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final x()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lga/s;->u:Lga/a;

    .line 2
    .line 3
    sget-object v1, Lga/a;->k:Lga/a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method
