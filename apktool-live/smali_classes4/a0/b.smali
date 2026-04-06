.class public La0/b;
.super La0/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public D:Lu/e;

.field public final E:Ljava/util/ArrayList;

.field public final F:Landroid/graphics/RectF;

.field public final G:Landroid/graphics/RectF;

.field public final H:Landroid/graphics/RectF;

.field public final I:Le0/j;

.field public final J:Le0/j$a;

.field public K:F

.field public L:Z

.field public final M:Lu/h;


# direct methods
.method public constructor <init>(Lr/w;La0/f;Ljava/util/List;Lr/i;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr/w;",
            "La0/f;",
            "Ljava/util/List<",
            "La0/f;",
            ">;",
            "Lr/i;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, La0/a;-><init>(Lr/w;La0/f;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, La0/b;->E:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Landroid/graphics/RectF;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, La0/b;->F:Landroid/graphics/RectF;

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/RectF;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, La0/b;->G:Landroid/graphics/RectF;

    .line 24
    .line 25
    new-instance v0, Landroid/graphics/RectF;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, La0/b;->H:Landroid/graphics/RectF;

    .line 31
    .line 32
    new-instance v0, Le0/j;

    .line 33
    .line 34
    invoke-direct {v0}, Le0/j;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, La0/b;->I:Le0/j;

    .line 38
    .line 39
    new-instance v0, Le0/j$a;

    .line 40
    .line 41
    invoke-direct {v0}, Le0/j$a;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, La0/b;->J:Le0/j$a;

    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    iput-boolean v0, p0, La0/b;->L:Z

    .line 48
    .line 49
    iget-object p2, p2, La0/f;->s:Ly/b;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    if-eqz p2, :cond_0

    .line 53
    .line 54
    invoke-virtual {p2}, Ly/b;->e()Lu/i;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    iput-object p2, p0, La0/b;->D:Lu/e;

    .line 59
    .line 60
    invoke-virtual {p0, p2}, La0/a;->g(Lu/e;)V

    .line 61
    .line 62
    .line 63
    iget-object p2, p0, La0/b;->D:Lu/e;

    .line 64
    .line 65
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    iput-object v1, p0, La0/b;->D:Lu/e;

    .line 70
    .line 71
    :goto_0
    new-instance p2, Landroidx/collection/LongSparseArray;

    .line 72
    .line 73
    iget-object v2, p4, Lr/i;->j:Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    invoke-direct {p2, v2}, Landroidx/collection/LongSparseArray;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    sub-int/2addr v2, v0

    .line 87
    move-object v3, v1

    .line 88
    :goto_1
    const/4 v4, 0x0

    .line 89
    if-ltz v2, :cond_a

    .line 90
    .line 91
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    check-cast v5, La0/f;

    .line 96
    .line 97
    iget-object v6, v5, La0/f;->e:La0/d;

    .line 98
    .line 99
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    const/4 v7, 0x2

    .line 104
    if-eqz v6, :cond_6

    .line 105
    .line 106
    if-eq v6, v0, :cond_5

    .line 107
    .line 108
    if-eq v6, v7, :cond_4

    .line 109
    .line 110
    const/4 v8, 0x3

    .line 111
    if-eq v6, v8, :cond_3

    .line 112
    .line 113
    const/4 v8, 0x4

    .line 114
    if-eq v6, v8, :cond_2

    .line 115
    .line 116
    const/4 v8, 0x5

    .line 117
    if-eq v6, v8, :cond_1

    .line 118
    .line 119
    new-instance v6, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    const-string v8, "Unknown layer type "

    .line 122
    .line 123
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-object v8, v5, La0/f;->e:La0/d;

    .line 127
    .line 128
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    invoke-static {v6}, Le0/e;->b(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    move-object v6, v1

    .line 139
    goto :goto_2

    .line 140
    :cond_1
    new-instance v6, La0/l;

    .line 141
    .line 142
    invoke-direct {v6, p1, v5}, La0/l;-><init>(Lr/w;La0/f;)V

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_2
    new-instance v6, La0/h;

    .line 147
    .line 148
    invoke-direct {v6, p1, v5, p0, p4}, La0/h;-><init>(Lr/w;La0/f;La0/b;Lr/i;)V

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_3
    new-instance v6, La0/g;

    .line 153
    .line 154
    invoke-direct {v6, p1, v5}, La0/a;-><init>(Lr/w;La0/f;)V

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_4
    new-instance v6, La0/c;

    .line 159
    .line 160
    invoke-direct {v6, p1, v5}, La0/c;-><init>(Lr/w;La0/f;)V

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_5
    new-instance v6, La0/i;

    .line 165
    .line 166
    invoke-direct {v6, p1, v5}, La0/i;-><init>(Lr/w;La0/f;)V

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_6
    new-instance v6, La0/b;

    .line 171
    .line 172
    iget-object v8, v5, La0/f;->g:Ljava/lang/String;

    .line 173
    .line 174
    iget-object v9, p4, Lr/i;->c:Ljava/util/HashMap;

    .line 175
    .line 176
    invoke-virtual {v9, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    check-cast v8, Ljava/util/List;

    .line 181
    .line 182
    invoke-direct {v6, p1, v5, v8, p4}, La0/b;-><init>(Lr/w;La0/f;Ljava/util/List;Lr/i;)V

    .line 183
    .line 184
    .line 185
    :goto_2
    if-nez v6, :cond_7

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_7
    iget-object v8, v6, La0/a;->p:La0/f;

    .line 189
    .line 190
    iget-wide v8, v8, La0/f;->d:J

    .line 191
    .line 192
    invoke-virtual {p2, v8, v9, v6}, Landroidx/collection/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    if-eqz v3, :cond_8

    .line 196
    .line 197
    iput-object v6, v3, La0/a;->s:La0/a;

    .line 198
    .line 199
    move-object v3, v1

    .line 200
    goto :goto_3

    .line 201
    :cond_8
    iget-object v8, p0, La0/b;->E:Ljava/util/ArrayList;

    .line 202
    .line 203
    invoke-virtual {v8, v4, v6}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    iget-object v4, v5, La0/f;->u:La0/e;

    .line 207
    .line 208
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    if-eq v4, v0, :cond_9

    .line 213
    .line 214
    if-eq v4, v7, :cond_9

    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_9
    move-object v3, v6

    .line 218
    :goto_3
    add-int/lit8 v2, v2, -0x1

    .line 219
    .line 220
    goto/16 :goto_1

    .line 221
    .line 222
    :cond_a
    :goto_4
    invoke-virtual {p2}, Landroidx/collection/LongSparseArray;->size()I

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    if-ge v4, p1, :cond_d

    .line 227
    .line 228
    invoke-virtual {p2, v4}, Landroidx/collection/LongSparseArray;->keyAt(I)J

    .line 229
    .line 230
    .line 231
    move-result-wide p3

    .line 232
    invoke-virtual {p2, p3, p4}, Landroidx/collection/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    check-cast p1, La0/a;

    .line 237
    .line 238
    if-nez p1, :cond_b

    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_b
    iget-object p3, p1, La0/a;->p:La0/f;

    .line 242
    .line 243
    iget-wide p3, p3, La0/f;->f:J

    .line 244
    .line 245
    invoke-virtual {p2, p3, p4}, Landroidx/collection/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p3

    .line 249
    check-cast p3, La0/a;

    .line 250
    .line 251
    if-eqz p3, :cond_c

    .line 252
    .line 253
    iput-object p3, p1, La0/a;->t:La0/a;

    .line 254
    .line 255
    :cond_c
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 256
    .line 257
    goto :goto_4

    .line 258
    :cond_d
    iget-object p1, p0, La0/a;->p:La0/f;

    .line 259
    .line 260
    iget-object p1, p1, La0/f;->x:Lc0/i;

    .line 261
    .line 262
    if-eqz p1, :cond_e

    .line 263
    .line 264
    new-instance p2, Lu/h;

    .line 265
    .line 266
    invoke-direct {p2, p0, p0, p1}, Lu/h;-><init>(Lu/a;La0/a;Lc0/i;)V

    .line 267
    .line 268
    .line 269
    iput-object p2, p0, La0/b;->M:Lu/h;

    .line 270
    .line 271
    :cond_e
    return-void
.end method


# virtual methods
.method public final e(Lf0/c;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, La0/a;->e(Lf0/c;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lr/a0;->C:Ljava/lang/Float;

    .line 5
    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    new-instance p2, Lu/x;

    .line 9
    .line 10
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, La0/b;->D:Lu/e;

    .line 14
    .line 15
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, La0/b;->D:Lu/e;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, La0/a;->g(Lu/e;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v0, 0x5

    .line 25
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, La0/b;->M:Lu/h;

    .line 30
    .line 31
    if-ne p2, v0, :cond_1

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object p2, v1, Lu/h;->c:Lu/f;

    .line 36
    .line 37
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    sget-object v0, Lr/a0;->E:Ljava/lang/Float;

    .line 42
    .line 43
    if-ne p2, v0, :cond_2

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-virtual {v1, p1}, Lu/h;->c(Lf0/c;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    sget-object v0, Lr/a0;->F:Ljava/lang/Float;

    .line 52
    .line 53
    if-ne p2, v0, :cond_3

    .line 54
    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    iget-object p2, v1, Lu/h;->e:Lu/i;

    .line 58
    .line 59
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_3
    sget-object v0, Lr/a0;->G:Ljava/lang/Float;

    .line 64
    .line 65
    if-ne p2, v0, :cond_4

    .line 66
    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    iget-object p2, v1, Lu/h;->f:Lu/i;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_4
    sget-object v0, Lr/a0;->H:Ljava/lang/Float;

    .line 76
    .line 77
    if-ne p2, v0, :cond_5

    .line 78
    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    iget-object p2, v1, Lu/h;->g:Lu/i;

    .line 82
    .line 83
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 84
    .line 85
    .line 86
    :cond_5
    return-void
.end method

.method public final f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2, p3}, La0/a;->f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, La0/b;->E:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result p3

    .line 10
    const/4 v0, 0x1

    .line 11
    sub-int/2addr p3, v0

    .line 12
    :goto_0
    if-ltz p3, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, La0/b;->F:Landroid/graphics/RectF;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, La0/a;

    .line 25
    .line 26
    iget-object v3, p0, La0/a;->n:Landroid/graphics/Matrix;

    .line 27
    .line 28
    invoke-virtual {v2, v1, v3, v0}, La0/a;->f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/graphics/RectF;->union(Landroid/graphics/RectF;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 p3, p3, -0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-void
.end method

.method public final j(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v0, La0/b;->I:Le0/j;

    .line 10
    .line 11
    iget-object v5, v0, La0/b;->H:Landroid/graphics/RectF;

    .line 12
    .line 13
    iget-object v6, v0, La0/a;->p:La0/f;

    .line 14
    .line 15
    iget-object v7, v0, La0/a;->o:Lr/w;

    .line 16
    .line 17
    iget-object v8, v0, La0/b;->M:Lu/h;

    .line 18
    .line 19
    iget-object v9, v0, La0/b;->J:Le0/j$a;

    .line 20
    .line 21
    iget-object v10, v0, La0/b;->E:Ljava/util/ArrayList;

    .line 22
    .line 23
    iget-object v11, v0, La0/b;->G:Landroid/graphics/RectF;

    .line 24
    .line 25
    sget-object v12, Lr/d;->a:Lb0/g;

    .line 26
    .line 27
    const/4 v13, 0x1

    .line 28
    if-nez p4, :cond_1

    .line 29
    .line 30
    if-eqz v8, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v14, 0x0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    move v14, v13

    .line 36
    :goto_1
    iget-boolean v15, v7, Lr/w;->D:Z

    .line 37
    .line 38
    const/16 v12, 0xff

    .line 39
    .line 40
    if-eqz v15, :cond_2

    .line 41
    .line 42
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result v15

    .line 46
    if-le v15, v13, :cond_2

    .line 47
    .line 48
    if-ne v3, v12, :cond_3

    .line 49
    .line 50
    :cond_2
    if-eqz v14, :cond_4

    .line 51
    .line 52
    iget-boolean v7, v7, Lr/w;->E:Z

    .line 53
    .line 54
    if-eqz v7, :cond_4

    .line 55
    .line 56
    :cond_3
    move v7, v13

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/4 v7, 0x0

    .line 59
    :goto_2
    if-eqz v7, :cond_5

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_5
    move v12, v3

    .line 63
    :goto_3
    if-eqz v8, :cond_6

    .line 64
    .line 65
    invoke-virtual {v8, v2, v12}, Lu/h;->b(Landroid/graphics/Matrix;I)Le0/b;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    goto :goto_4

    .line 70
    :cond_6
    move-object/from16 v8, p4

    .line 71
    .line 72
    :goto_4
    iget-boolean v14, v0, La0/b;->L:Z

    .line 73
    .line 74
    if-nez v14, :cond_7

    .line 75
    .line 76
    const-string v14, "__container"

    .line 77
    .line 78
    iget-object v15, v6, La0/f;->c:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v14

    .line 84
    if-eqz v14, :cond_7

    .line 85
    .line 86
    invoke-virtual {v11}, Landroid/graphics/RectF;->setEmpty()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    const/4 v14, 0x0

    .line 94
    :goto_5
    if-ge v14, v6, :cond_8

    .line 95
    .line 96
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v15

    .line 100
    add-int/lit8 v14, v14, 0x1

    .line 101
    .line 102
    check-cast v15, La0/a;

    .line 103
    .line 104
    invoke-virtual {v15, v5, v2, v13}, La0/a;->f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v11, v5}, Landroid/graphics/RectF;->union(Landroid/graphics/RectF;)V

    .line 108
    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_7
    iget v5, v6, La0/f;->o:F

    .line 112
    .line 113
    iget v6, v6, La0/f;->p:F

    .line 114
    .line 115
    const/4 v14, 0x0

    .line 116
    invoke-virtual {v11, v14, v14, v5, v6}, Landroid/graphics/RectF;->set(FFFF)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2, v11}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 120
    .line 121
    .line 122
    :cond_8
    if-eqz v7, :cond_b

    .line 123
    .line 124
    const/4 v5, 0x0

    .line 125
    iput-object v5, v9, Le0/j$a;->b:Le0/b;

    .line 126
    .line 127
    iput v3, v9, Le0/j$a;->a:I

    .line 128
    .line 129
    if-eqz v8, :cond_a

    .line 130
    .line 131
    iget v3, v8, Le0/b;->d:I

    .line 132
    .line 133
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-lez v3, :cond_9

    .line 138
    .line 139
    iput-object v8, v9, Le0/j$a;->b:Le0/b;

    .line 140
    .line 141
    goto :goto_6

    .line 142
    :cond_9
    iput-object v5, v9, Le0/j$a;->b:Le0/b;

    .line 143
    .line 144
    :goto_6
    move-object v8, v5

    .line 145
    :cond_a
    invoke-virtual {v4, v1, v11, v9}, Le0/j;->e(Landroid/graphics/Canvas;Landroid/graphics/RectF;Le0/j$a;)Landroid/graphics/Canvas;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    goto :goto_7

    .line 150
    :cond_b
    move-object v3, v1

    .line 151
    :goto_7
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v11}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/RectF;)Z

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    if-eqz v5, :cond_c

    .line 159
    .line 160
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    sub-int/2addr v5, v13

    .line 165
    :goto_8
    if-ltz v5, :cond_c

    .line 166
    .line 167
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    check-cast v6, La0/a;

    .line 172
    .line 173
    invoke-virtual {v6, v3, v2, v12, v8}, La0/a;->c(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V

    .line 174
    .line 175
    .line 176
    add-int/lit8 v5, v5, -0x1

    .line 177
    .line 178
    goto :goto_8

    .line 179
    :cond_c
    if-eqz v7, :cond_d

    .line 180
    .line 181
    invoke-virtual {v4}, Le0/j;->c()V

    .line 182
    .line 183
    .line 184
    :cond_d
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 185
    .line 186
    .line 187
    sget-object v1, Lr/d;->a:Lb0/g;

    .line 188
    .line 189
    return-void
.end method

.method public final o(Lx/f;ILjava/util/ArrayList;Lx/f;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, La0/b;->E:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ge v0, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, La0/a;

    .line 15
    .line 16
    invoke-virtual {v1, p1, p2, p3, p4}, La0/a;->d(Lx/f;ILjava/util/ArrayList;Lx/f;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method public final p(Z)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, La0/a;->p(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, La0/b;->E:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    check-cast v3, La0/a;

    .line 20
    .line 21
    invoke-virtual {v3, p1}, La0/a;->p(Z)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method public final q(F)V
    .locals 5

    .line 1
    iget-object v0, p0, La0/b;->E:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, La0/a;->p:La0/f;

    .line 4
    .line 5
    sget-object v2, Lr/d;->a:Lb0/g;

    .line 6
    .line 7
    iput p1, p0, La0/b;->K:F

    .line 8
    .line 9
    invoke-super {p0, p1}, La0/a;->q(F)V

    .line 10
    .line 11
    .line 12
    iget-object v2, p0, La0/b;->D:Lu/e;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, La0/a;->o:Lr/w;

    .line 17
    .line 18
    iget-object p1, p1, Lr/w;->j:Lr/i;

    .line 19
    .line 20
    iget v3, p1, Lr/i;->m:F

    .line 21
    .line 22
    iget p1, p1, Lr/i;->l:F

    .line 23
    .line 24
    sub-float/2addr v3, p1

    .line 25
    const p1, 0x3c23d70a    # 0.01f

    .line 26
    .line 27
    .line 28
    add-float/2addr v3, p1

    .line 29
    iget-object p1, v1, La0/f;->b:Lr/i;

    .line 30
    .line 31
    iget p1, p1, Lr/i;->l:F

    .line 32
    .line 33
    invoke-virtual {v2}, Lu/e;->f()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Ljava/lang/Float;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    iget-object v4, v1, La0/f;->b:Lr/i;

    .line 44
    .line 45
    iget v4, v4, Lr/i;->n:F

    .line 46
    .line 47
    mul-float/2addr v2, v4

    .line 48
    sub-float/2addr v2, p1

    .line 49
    div-float p1, v2, v3

    .line 50
    .line 51
    :cond_0
    iget-object v2, p0, La0/b;->D:Lu/e;

    .line 52
    .line 53
    if-nez v2, :cond_1

    .line 54
    .line 55
    iget v2, v1, La0/f;->n:F

    .line 56
    .line 57
    iget-object v3, v1, La0/f;->b:Lr/i;

    .line 58
    .line 59
    iget v4, v3, Lr/i;->m:F

    .line 60
    .line 61
    iget v3, v3, Lr/i;->l:F

    .line 62
    .line 63
    sub-float/2addr v4, v3

    .line 64
    div-float/2addr v2, v4

    .line 65
    sub-float/2addr p1, v2

    .line 66
    :cond_1
    iget v2, v1, La0/f;->m:F

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    cmpl-float v2, v2, v3

    .line 70
    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    const-string v2, "__container"

    .line 74
    .line 75
    iget-object v3, v1, La0/f;->c:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_2

    .line 82
    .line 83
    iget v1, v1, La0/f;->m:F

    .line 84
    .line 85
    div-float/2addr p1, v1

    .line 86
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    add-int/lit8 v1, v1, -0x1

    .line 91
    .line 92
    :goto_0
    if-ltz v1, :cond_3

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    check-cast v2, La0/a;

    .line 99
    .line 100
    invoke-virtual {v2, p1}, La0/a;->q(F)V

    .line 101
    .line 102
    .line 103
    add-int/lit8 v1, v1, -0x1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_3
    sget-object p1, Lr/d;->a:Lb0/g;

    .line 107
    .line 108
    return-void
.end method
