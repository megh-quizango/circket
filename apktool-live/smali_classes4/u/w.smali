.class public Lu/w;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Landroid/graphics/Matrix;

.field public final b:Landroid/graphics/Matrix;

.field public final c:Landroid/graphics/Matrix;

.field public final d:Landroid/graphics/Matrix;

.field public final e:[F

.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:F

.field public k:Z

.field public l:Lu/e;

.field public m:Lu/e;

.field public n:Lu/e;

.field public o:Lu/e;

.field public p:Lu/e;

.field public q:Lu/i;

.field public r:Lu/i;

.field public s:Lu/i;

.field public t:Lu/i;

.field public u:Lu/i;

.field public v:Lu/e;

.field public w:Lu/e;

.field public final x:Z


# direct methods
.method public constructor <init>(Ly/n;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Matrix;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lu/w;->a:Landroid/graphics/Matrix;

    .line 10
    .line 11
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 12
    .line 13
    iput v0, p0, Lu/w;->f:F

    .line 14
    .line 15
    iput v0, p0, Lu/w;->g:F

    .line 16
    .line 17
    iput v0, p0, Lu/w;->h:F

    .line 18
    .line 19
    const/high16 v0, 0x3f800000    # 1.0f

    .line 20
    .line 21
    iput v0, p0, Lu/w;->i:F

    .line 22
    .line 23
    iput v0, p0, Lu/w;->j:F

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lu/w;->k:Z

    .line 27
    .line 28
    iget-object v0, p1, Ly/n;->a:Ly/e;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    move-object v0, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v0}, Ly/e;->a()Lu/e;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :goto_0
    iput-object v0, p0, Lu/w;->l:Lu/e;

    .line 40
    .line 41
    iget-object v0, p1, Ly/n;->b:Ly/o;

    .line 42
    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    move-object v0, v1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-interface {v0}, Ly/o;->a()Lu/e;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_1
    iput-object v0, p0, Lu/w;->m:Lu/e;

    .line 52
    .line 53
    iget-object v0, p1, Ly/n;->c:Ly/g;

    .line 54
    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    move-object v0, v1

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    invoke-virtual {v0}, Ly/g;->a()Lu/e;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :goto_2
    iput-object v0, p0, Lu/w;->n:Lu/e;

    .line 64
    .line 65
    iget-object v0, p1, Ly/n;->d:Ly/b;

    .line 66
    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    move-object v0, v1

    .line 70
    goto :goto_3

    .line 71
    :cond_3
    invoke-virtual {v0}, Ly/b;->e()Lu/i;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :goto_3
    iput-object v0, p0, Lu/w;->o:Lu/e;

    .line 76
    .line 77
    iget-object v0, p1, Ly/n;->f:Ly/b;

    .line 78
    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    move-object v0, v1

    .line 82
    goto :goto_4

    .line 83
    :cond_4
    invoke-virtual {v0}, Ly/b;->e()Lu/i;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    :goto_4
    iput-object v0, p0, Lu/w;->q:Lu/i;

    .line 88
    .line 89
    iget-boolean v0, p1, Ly/n;->m:Z

    .line 90
    .line 91
    iput-boolean v0, p0, Lu/w;->x:Z

    .line 92
    .line 93
    iget-object v0, p1, Ly/n;->h:Ly/b;

    .line 94
    .line 95
    if-nez v0, :cond_5

    .line 96
    .line 97
    move-object v0, v1

    .line 98
    goto :goto_5

    .line 99
    :cond_5
    invoke-virtual {v0}, Ly/b;->e()Lu/i;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    :goto_5
    iput-object v0, p0, Lu/w;->s:Lu/i;

    .line 104
    .line 105
    iget-object v0, p1, Ly/n;->i:Ly/b;

    .line 106
    .line 107
    if-nez v0, :cond_6

    .line 108
    .line 109
    move-object v0, v1

    .line 110
    goto :goto_6

    .line 111
    :cond_6
    invoke-virtual {v0}, Ly/b;->e()Lu/i;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    :goto_6
    iput-object v0, p0, Lu/w;->t:Lu/i;

    .line 116
    .line 117
    iget-object v0, p1, Ly/n;->j:Ly/b;

    .line 118
    .line 119
    if-nez v0, :cond_7

    .line 120
    .line 121
    move-object v0, v1

    .line 122
    goto :goto_7

    .line 123
    :cond_7
    invoke-virtual {v0}, Ly/b;->e()Lu/i;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    :goto_7
    iput-object v0, p0, Lu/w;->u:Lu/i;

    .line 128
    .line 129
    iget-object v0, p0, Lu/w;->q:Lu/i;

    .line 130
    .line 131
    if-eqz v0, :cond_8

    .line 132
    .line 133
    new-instance v0, Landroid/graphics/Matrix;

    .line 134
    .line 135
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 136
    .line 137
    .line 138
    iput-object v0, p0, Lu/w;->b:Landroid/graphics/Matrix;

    .line 139
    .line 140
    new-instance v0, Landroid/graphics/Matrix;

    .line 141
    .line 142
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 143
    .line 144
    .line 145
    iput-object v0, p0, Lu/w;->c:Landroid/graphics/Matrix;

    .line 146
    .line 147
    new-instance v0, Landroid/graphics/Matrix;

    .line 148
    .line 149
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 150
    .line 151
    .line 152
    iput-object v0, p0, Lu/w;->d:Landroid/graphics/Matrix;

    .line 153
    .line 154
    const/16 v0, 0x9

    .line 155
    .line 156
    new-array v0, v0, [F

    .line 157
    .line 158
    iput-object v0, p0, Lu/w;->e:[F

    .line 159
    .line 160
    goto :goto_8

    .line 161
    :cond_8
    iput-object v1, p0, Lu/w;->b:Landroid/graphics/Matrix;

    .line 162
    .line 163
    iput-object v1, p0, Lu/w;->c:Landroid/graphics/Matrix;

    .line 164
    .line 165
    iput-object v1, p0, Lu/w;->d:Landroid/graphics/Matrix;

    .line 166
    .line 167
    iput-object v1, p0, Lu/w;->e:[F

    .line 168
    .line 169
    :goto_8
    iget-object v0, p1, Ly/n;->g:Ly/b;

    .line 170
    .line 171
    if-nez v0, :cond_9

    .line 172
    .line 173
    move-object v0, v1

    .line 174
    goto :goto_9

    .line 175
    :cond_9
    invoke-virtual {v0}, Ly/b;->e()Lu/i;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    :goto_9
    iput-object v0, p0, Lu/w;->r:Lu/i;

    .line 180
    .line 181
    iget-object v0, p1, Ly/n;->e:Ly/d;

    .line 182
    .line 183
    if-eqz v0, :cond_a

    .line 184
    .line 185
    invoke-virtual {v0}, Ly/d;->a()Lu/e;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iput-object v0, p0, Lu/w;->p:Lu/e;

    .line 190
    .line 191
    :cond_a
    iget-object v0, p1, Ly/n;->k:Ly/b;

    .line 192
    .line 193
    if-eqz v0, :cond_b

    .line 194
    .line 195
    invoke-virtual {v0}, Ly/b;->e()Lu/i;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iput-object v0, p0, Lu/w;->v:Lu/e;

    .line 200
    .line 201
    goto :goto_a

    .line 202
    :cond_b
    iput-object v1, p0, Lu/w;->v:Lu/e;

    .line 203
    .line 204
    :goto_a
    iget-object p1, p1, Ly/n;->l:Ly/b;

    .line 205
    .line 206
    if-eqz p1, :cond_c

    .line 207
    .line 208
    invoke-virtual {p1}, Ly/b;->e()Lu/i;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    iput-object p1, p0, Lu/w;->w:Lu/e;

    .line 213
    .line 214
    return-void

    .line 215
    :cond_c
    iput-object v1, p0, Lu/w;->w:Lu/e;

    .line 216
    .line 217
    return-void
.end method


# virtual methods
.method public final a(La0/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lu/w;->p:Lu/e;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lu/w;->v:Lu/e;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lu/w;->w:Lu/e;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lu/w;->l:Lu/e;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lu/w;->m:Lu/e;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lu/w;->n:Lu/e;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lu/w;->o:Lu/e;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lu/w;->q:Lu/i;

    .line 37
    .line 38
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lu/w;->r:Lu/i;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lu/w;->s:Lu/i;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lu/w;->t:Lu/i;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lu/w;->u:Lu/i;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final b(Lu/a;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lu/w;->p:Lu/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lu/w;->v:Lu/e;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lu/w;->w:Lu/e;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 20
    .line 21
    .line 22
    :cond_2
    iget-object v0, p0, Lu/w;->l:Lu/e;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 27
    .line 28
    .line 29
    :cond_3
    iget-object v0, p0, Lu/w;->m:Lu/e;

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 34
    .line 35
    .line 36
    :cond_4
    iget-object v0, p0, Lu/w;->n:Lu/e;

    .line 37
    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 41
    .line 42
    .line 43
    :cond_5
    iget-object v0, p0, Lu/w;->o:Lu/e;

    .line 44
    .line 45
    if-eqz v0, :cond_6

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 48
    .line 49
    .line 50
    :cond_6
    iget-object v0, p0, Lu/w;->q:Lu/i;

    .line 51
    .line 52
    if-eqz v0, :cond_7

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 55
    .line 56
    .line 57
    :cond_7
    iget-object v0, p0, Lu/w;->r:Lu/i;

    .line 58
    .line 59
    if-eqz v0, :cond_8

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 62
    .line 63
    .line 64
    :cond_8
    iget-object v0, p0, Lu/w;->s:Lu/i;

    .line 65
    .line 66
    if-eqz v0, :cond_9

    .line 67
    .line 68
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lu/w;->s:Lu/i;

    .line 72
    .line 73
    new-instance v1, Lu/v;

    .line 74
    .line 75
    const/4 v2, 0x0

    .line 76
    invoke-direct {v1, p0, v2}, Lu/v;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1}, Lu/e;->a(Lu/a;)V

    .line 80
    .line 81
    .line 82
    :cond_9
    iget-object v0, p0, Lu/w;->t:Lu/i;

    .line 83
    .line 84
    if-eqz v0, :cond_a

    .line 85
    .line 86
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lu/w;->t:Lu/i;

    .line 90
    .line 91
    new-instance v1, Lu/v;

    .line 92
    .line 93
    const/4 v2, 0x1

    .line 94
    invoke-direct {v1, p0, v2}, Lu/v;-><init>(Ljava/lang/Object;I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1}, Lu/e;->a(Lu/a;)V

    .line 98
    .line 99
    .line 100
    :cond_a
    iget-object v0, p0, Lu/w;->u:Lu/i;

    .line 101
    .line 102
    if-eqz v0, :cond_b

    .line 103
    .line 104
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lu/w;->u:Lu/i;

    .line 108
    .line 109
    new-instance v0, Lu/v;

    .line 110
    .line 111
    const/4 v1, 0x2

    .line 112
    invoke-direct {v0, p0, v1}, Lu/v;-><init>(Ljava/lang/Object;I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, v0}, Lu/e;->a(Lu/a;)V

    .line 116
    .line 117
    .line 118
    :cond_b
    return-void
.end method

.method public final c(Lf0/c;Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/high16 v0, 0x42c80000    # 100.0f

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lr/a0;->a:Landroid/graphics/PointF;

    .line 13
    .line 14
    if-ne p2, v2, :cond_1

    .line 15
    .line 16
    iget-object p2, p0, Lu/w;->l:Lu/e;

    .line 17
    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    new-instance p2, Lu/x;

    .line 21
    .line 22
    new-instance v0, Landroid/graphics/PointF;

    .line 23
    .line 24
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-direct {p2, p1, v0}, Lu/x;-><init>(Lf0/c;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, Lu/w;->l:Lu/e;

    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :cond_0
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :cond_1
    sget-object v2, Lr/a0;->b:Landroid/graphics/PointF;

    .line 40
    .line 41
    if-ne p2, v2, :cond_3

    .line 42
    .line 43
    iget-object p2, p0, Lu/w;->m:Lu/e;

    .line 44
    .line 45
    if-nez p2, :cond_2

    .line 46
    .line 47
    new-instance p2, Lu/x;

    .line 48
    .line 49
    new-instance v0, Landroid/graphics/PointF;

    .line 50
    .line 51
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-direct {p2, p1, v0}, Lu/x;-><init>(Lf0/c;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object p2, p0, Lu/w;->m:Lu/e;

    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :cond_2
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_3
    sget-object v2, Lr/a0;->c:Ljava/lang/Float;

    .line 67
    .line 68
    if-ne p2, v2, :cond_4

    .line 69
    .line 70
    iget-object v2, p0, Lu/w;->m:Lu/e;

    .line 71
    .line 72
    instance-of v3, v2, Lu/s;

    .line 73
    .line 74
    if-eqz v3, :cond_4

    .line 75
    .line 76
    check-cast v2, Lu/s;

    .line 77
    .line 78
    iput-object p1, v2, Lu/s;->m:Lf0/c;

    .line 79
    .line 80
    goto/16 :goto_0

    .line 81
    .line 82
    :cond_4
    sget-object v2, Lr/a0;->d:Ljava/lang/Float;

    .line 83
    .line 84
    if-ne p2, v2, :cond_5

    .line 85
    .line 86
    iget-object v2, p0, Lu/w;->m:Lu/e;

    .line 87
    .line 88
    instance-of v3, v2, Lu/s;

    .line 89
    .line 90
    if-eqz v3, :cond_5

    .line 91
    .line 92
    check-cast v2, Lu/s;

    .line 93
    .line 94
    iput-object p1, v2, Lu/s;->n:Lf0/c;

    .line 95
    .line 96
    goto/16 :goto_0

    .line 97
    .line 98
    :cond_5
    sget-object v2, Lr/a0;->j:Lf0/d;

    .line 99
    .line 100
    if-ne p2, v2, :cond_7

    .line 101
    .line 102
    iget-object p2, p0, Lu/w;->n:Lu/e;

    .line 103
    .line 104
    if-nez p2, :cond_6

    .line 105
    .line 106
    new-instance p2, Lu/x;

    .line 107
    .line 108
    new-instance v0, Lf0/d;

    .line 109
    .line 110
    invoke-direct {v0}, Lf0/d;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-direct {p2, p1, v0}, Lu/x;-><init>(Lf0/c;Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iput-object p2, p0, Lu/w;->n:Lu/e;

    .line 117
    .line 118
    goto/16 :goto_0

    .line 119
    .line 120
    :cond_6
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 121
    .line 122
    .line 123
    goto/16 :goto_0

    .line 124
    .line 125
    :cond_7
    sget-object v2, Lr/a0;->k:Ljava/lang/Float;

    .line 126
    .line 127
    if-ne p2, v2, :cond_9

    .line 128
    .line 129
    iget-object p2, p0, Lu/w;->o:Lu/e;

    .line 130
    .line 131
    if-nez p2, :cond_8

    .line 132
    .line 133
    new-instance p2, Lu/x;

    .line 134
    .line 135
    invoke-direct {p2, p1, v1}, Lu/x;-><init>(Lf0/c;Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    iput-object p2, p0, Lu/w;->o:Lu/e;

    .line 139
    .line 140
    goto/16 :goto_0

    .line 141
    .line 142
    :cond_8
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 143
    .line 144
    .line 145
    goto/16 :goto_0

    .line 146
    .line 147
    :cond_9
    const/4 v2, 0x3

    .line 148
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    if-ne p2, v2, :cond_b

    .line 153
    .line 154
    iget-object p2, p0, Lu/w;->p:Lu/e;

    .line 155
    .line 156
    if-nez p2, :cond_a

    .line 157
    .line 158
    new-instance p2, Lu/x;

    .line 159
    .line 160
    const/16 v0, 0x64

    .line 161
    .line 162
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-direct {p2, p1, v0}, Lu/x;-><init>(Lf0/c;Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    iput-object p2, p0, Lu/w;->p:Lu/e;

    .line 170
    .line 171
    goto/16 :goto_0

    .line 172
    .line 173
    :cond_a
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 174
    .line 175
    .line 176
    goto/16 :goto_0

    .line 177
    .line 178
    :cond_b
    sget-object v2, Lr/a0;->A:Ljava/lang/Float;

    .line 179
    .line 180
    if-ne p2, v2, :cond_d

    .line 181
    .line 182
    iget-object p2, p0, Lu/w;->v:Lu/e;

    .line 183
    .line 184
    if-nez p2, :cond_c

    .line 185
    .line 186
    new-instance p2, Lu/x;

    .line 187
    .line 188
    invoke-direct {p2, p1, v0}, Lu/x;-><init>(Lf0/c;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    iput-object p2, p0, Lu/w;->v:Lu/e;

    .line 192
    .line 193
    goto/16 :goto_0

    .line 194
    .line 195
    :cond_c
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 196
    .line 197
    .line 198
    goto/16 :goto_0

    .line 199
    .line 200
    :cond_d
    sget-object v2, Lr/a0;->B:Ljava/lang/Float;

    .line 201
    .line 202
    if-ne p2, v2, :cond_f

    .line 203
    .line 204
    iget-object p2, p0, Lu/w;->w:Lu/e;

    .line 205
    .line 206
    if-nez p2, :cond_e

    .line 207
    .line 208
    new-instance p2, Lu/x;

    .line 209
    .line 210
    invoke-direct {p2, p1, v0}, Lu/x;-><init>(Lf0/c;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    iput-object p2, p0, Lu/w;->w:Lu/e;

    .line 214
    .line 215
    goto/16 :goto_0

    .line 216
    .line 217
    :cond_e
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_0

    .line 221
    .line 222
    :cond_f
    sget-object v0, Lr/a0;->o:Ljava/lang/Float;

    .line 223
    .line 224
    if-ne p2, v0, :cond_11

    .line 225
    .line 226
    iget-object p2, p0, Lu/w;->q:Lu/i;

    .line 227
    .line 228
    if-nez p2, :cond_10

    .line 229
    .line 230
    new-instance p2, Lu/i;

    .line 231
    .line 232
    new-instance v0, Lf0/a;

    .line 233
    .line 234
    invoke-direct {v0, v1}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-direct {p2, v0}, Lu/i;-><init>(Ljava/util/List;)V

    .line 242
    .line 243
    .line 244
    iput-object p2, p0, Lu/w;->q:Lu/i;

    .line 245
    .line 246
    :cond_10
    iget-object p2, p0, Lu/w;->q:Lu/i;

    .line 247
    .line 248
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 249
    .line 250
    .line 251
    goto/16 :goto_0

    .line 252
    .line 253
    :cond_11
    sget-object v0, Lr/a0;->p:Ljava/lang/Float;

    .line 254
    .line 255
    if-ne p2, v0, :cond_13

    .line 256
    .line 257
    iget-object p2, p0, Lu/w;->r:Lu/i;

    .line 258
    .line 259
    if-nez p2, :cond_12

    .line 260
    .line 261
    new-instance p2, Lu/i;

    .line 262
    .line 263
    new-instance v0, Lf0/a;

    .line 264
    .line 265
    invoke-direct {v0, v1}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-direct {p2, v0}, Lu/i;-><init>(Ljava/util/List;)V

    .line 273
    .line 274
    .line 275
    iput-object p2, p0, Lu/w;->r:Lu/i;

    .line 276
    .line 277
    :cond_12
    iget-object p2, p0, Lu/w;->r:Lu/i;

    .line 278
    .line 279
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 280
    .line 281
    .line 282
    goto :goto_0

    .line 283
    :cond_13
    sget-object v0, Lr/a0;->l:Ljava/lang/Float;

    .line 284
    .line 285
    if-ne p2, v0, :cond_15

    .line 286
    .line 287
    iget-object p2, p0, Lu/w;->s:Lu/i;

    .line 288
    .line 289
    if-nez p2, :cond_14

    .line 290
    .line 291
    new-instance p2, Lu/i;

    .line 292
    .line 293
    new-instance v0, Lf0/a;

    .line 294
    .line 295
    invoke-direct {v0, v1}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 296
    .line 297
    .line 298
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-direct {p2, v0}, Lu/i;-><init>(Ljava/util/List;)V

    .line 303
    .line 304
    .line 305
    iput-object p2, p0, Lu/w;->s:Lu/i;

    .line 306
    .line 307
    :cond_14
    iget-object p2, p0, Lu/w;->s:Lu/i;

    .line 308
    .line 309
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 310
    .line 311
    .line 312
    goto :goto_0

    .line 313
    :cond_15
    sget-object v0, Lr/a0;->m:Ljava/lang/Float;

    .line 314
    .line 315
    if-ne p2, v0, :cond_17

    .line 316
    .line 317
    iget-object p2, p0, Lu/w;->t:Lu/i;

    .line 318
    .line 319
    if-nez p2, :cond_16

    .line 320
    .line 321
    new-instance p2, Lu/i;

    .line 322
    .line 323
    new-instance v0, Lf0/a;

    .line 324
    .line 325
    invoke-direct {v0, v1}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-direct {p2, v0}, Lu/i;-><init>(Ljava/util/List;)V

    .line 333
    .line 334
    .line 335
    iput-object p2, p0, Lu/w;->t:Lu/i;

    .line 336
    .line 337
    :cond_16
    iget-object p2, p0, Lu/w;->t:Lu/i;

    .line 338
    .line 339
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 340
    .line 341
    .line 342
    goto :goto_0

    .line 343
    :cond_17
    sget-object v0, Lr/a0;->n:Ljava/lang/Float;

    .line 344
    .line 345
    if-ne p2, v0, :cond_19

    .line 346
    .line 347
    iget-object p2, p0, Lu/w;->u:Lu/i;

    .line 348
    .line 349
    if-nez p2, :cond_18

    .line 350
    .line 351
    new-instance p2, Lu/i;

    .line 352
    .line 353
    new-instance v0, Lf0/a;

    .line 354
    .line 355
    invoke-direct {v0, v1}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-direct {p2, v0}, Lu/i;-><init>(Ljava/util/List;)V

    .line 363
    .line 364
    .line 365
    iput-object p2, p0, Lu/w;->u:Lu/i;

    .line 366
    .line 367
    :cond_18
    iget-object p2, p0, Lu/w;->u:Lu/i;

    .line 368
    .line 369
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 370
    .line 371
    .line 372
    :goto_0
    const/4 p1, 0x1

    .line 373
    return p1

    .line 374
    :cond_19
    const/4 p1, 0x0

    .line 375
    return p1
.end method

.method public final d()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0x9

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lu/w;->e:[F

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput v2, v1, v0

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void
.end method

.method public final e()Landroid/graphics/Matrix;
    .locals 14

    .line 1
    iget-object v0, p0, Lu/w;->a:Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lu/w;->s:Lu/i;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/high16 v3, 0x3f800000    # 1.0f

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Lu/i;->m()F

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    cmpl-float v1, v1, v4

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    :cond_0
    iget-object v1, p0, Lu/w;->t:Lu/i;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, Lu/i;->m()F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    cmpl-float v1, v1, v4

    .line 31
    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    :cond_1
    iget-object v1, p0, Lu/w;->u:Lu/i;

    .line 35
    .line 36
    if-eqz v1, :cond_17

    .line 37
    .line 38
    invoke-virtual {v1}, Lu/i;->m()F

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    cmpl-float v1, v1, v4

    .line 43
    .line 44
    if-eqz v1, :cond_17

    .line 45
    .line 46
    :cond_2
    iget-object v1, p0, Lu/w;->s:Lu/i;

    .line 47
    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1}, Lu/i;->m()F

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    goto :goto_0

    .line 55
    :cond_3
    move v1, v4

    .line 56
    :goto_0
    iget-object v5, p0, Lu/w;->t:Lu/i;

    .line 57
    .line 58
    if-eqz v5, :cond_4

    .line 59
    .line 60
    invoke-virtual {v5}, Lu/i;->m()F

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    move v5, v4

    .line 66
    :goto_1
    iget-object v6, p0, Lu/w;->u:Lu/i;

    .line 67
    .line 68
    if-eqz v6, :cond_5

    .line 69
    .line 70
    invoke-virtual {v6}, Lu/i;->m()F

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    goto :goto_2

    .line 75
    :cond_5
    move v6, v4

    .line 76
    :goto_2
    iget-boolean v7, p0, Lu/w;->k:Z

    .line 77
    .line 78
    if-nez v7, :cond_6

    .line 79
    .line 80
    iget v7, p0, Lu/w;->f:F

    .line 81
    .line 82
    cmpl-float v7, v1, v7

    .line 83
    .line 84
    if-nez v7, :cond_6

    .line 85
    .line 86
    iget v7, p0, Lu/w;->g:F

    .line 87
    .line 88
    cmpl-float v7, v5, v7

    .line 89
    .line 90
    if-nez v7, :cond_6

    .line 91
    .line 92
    iget v7, p0, Lu/w;->h:F

    .line 93
    .line 94
    cmpl-float v7, v6, v7

    .line 95
    .line 96
    if-eqz v7, :cond_9

    .line 97
    .line 98
    :cond_6
    iput v1, p0, Lu/w;->f:F

    .line 99
    .line 100
    iput v5, p0, Lu/w;->g:F

    .line 101
    .line 102
    iput v6, p0, Lu/w;->h:F

    .line 103
    .line 104
    cmpl-float v7, v1, v4

    .line 105
    .line 106
    if-eqz v7, :cond_7

    .line 107
    .line 108
    float-to-double v7, v1

    .line 109
    invoke-static {v7, v8}, Ljava/lang/Math;->toRadians(D)D

    .line 110
    .line 111
    .line 112
    move-result-wide v7

    .line 113
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 114
    .line 115
    .line 116
    move-result-wide v7

    .line 117
    double-to-float v7, v7

    .line 118
    iput v7, p0, Lu/w;->i:F

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_7
    iput v3, p0, Lu/w;->i:F

    .line 122
    .line 123
    :goto_3
    cmpl-float v7, v5, v4

    .line 124
    .line 125
    if-eqz v7, :cond_8

    .line 126
    .line 127
    float-to-double v7, v5

    .line 128
    invoke-static {v7, v8}, Ljava/lang/Math;->toRadians(D)D

    .line 129
    .line 130
    .line 131
    move-result-wide v7

    .line 132
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 133
    .line 134
    .line 135
    move-result-wide v7

    .line 136
    double-to-float v7, v7

    .line 137
    iput v7, p0, Lu/w;->j:F

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_8
    iput v3, p0, Lu/w;->j:F

    .line 141
    .line 142
    :goto_4
    iput-boolean v2, p0, Lu/w;->k:Z

    .line 143
    .line 144
    :cond_9
    iget-object v2, p0, Lu/w;->l:Lu/e;

    .line 145
    .line 146
    const/4 v7, 0x0

    .line 147
    if-nez v2, :cond_a

    .line 148
    .line 149
    move-object v2, v7

    .line 150
    goto :goto_5

    .line 151
    :cond_a
    invoke-virtual {v2}, Lu/e;->f()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    check-cast v2, Landroid/graphics/PointF;

    .line 156
    .line 157
    :goto_5
    iget-object v8, p0, Lu/w;->m:Lu/e;

    .line 158
    .line 159
    if-nez v8, :cond_b

    .line 160
    .line 161
    move-object v8, v7

    .line 162
    goto :goto_6

    .line 163
    :cond_b
    invoke-virtual {v8}, Lu/e;->f()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    check-cast v8, Landroid/graphics/PointF;

    .line 168
    .line 169
    :goto_6
    iget-object v9, p0, Lu/w;->n:Lu/e;

    .line 170
    .line 171
    if-nez v9, :cond_c

    .line 172
    .line 173
    goto :goto_7

    .line 174
    :cond_c
    invoke-virtual {v9}, Lu/e;->f()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    check-cast v7, Lf0/d;

    .line 179
    .line 180
    :goto_7
    if-eqz v7, :cond_d

    .line 181
    .line 182
    iget v9, v7, Lf0/d;->a:F

    .line 183
    .line 184
    goto :goto_8

    .line 185
    :cond_d
    move v9, v3

    .line 186
    :goto_8
    if-eqz v7, :cond_e

    .line 187
    .line 188
    iget v7, v7, Lf0/d;->b:F

    .line 189
    .line 190
    goto :goto_9

    .line 191
    :cond_e
    move v7, v3

    .line 192
    :goto_9
    iget v10, p0, Lu/w;->i:F

    .line 193
    .line 194
    iget v11, p0, Lu/w;->j:F

    .line 195
    .line 196
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 197
    .line 198
    .line 199
    if-eqz v8, :cond_10

    .line 200
    .line 201
    iget v12, v8, Landroid/graphics/PointF;->x:F

    .line 202
    .line 203
    cmpl-float v13, v12, v4

    .line 204
    .line 205
    if-nez v13, :cond_f

    .line 206
    .line 207
    iget v13, v8, Landroid/graphics/PointF;->y:F

    .line 208
    .line 209
    cmpl-float v13, v13, v4

    .line 210
    .line 211
    if-eqz v13, :cond_10

    .line 212
    .line 213
    :cond_f
    iget v8, v8, Landroid/graphics/PointF;->y:F

    .line 214
    .line 215
    invoke-virtual {v0, v12, v8}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 216
    .line 217
    .line 218
    :cond_10
    cmpl-float v8, v6, v4

    .line 219
    .line 220
    if-eqz v8, :cond_11

    .line 221
    .line 222
    invoke-virtual {v0, v6}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 223
    .line 224
    .line 225
    :cond_11
    cmpl-float v5, v5, v4

    .line 226
    .line 227
    if-eqz v5, :cond_12

    .line 228
    .line 229
    invoke-virtual {v0, v11, v3}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 230
    .line 231
    .line 232
    :cond_12
    cmpl-float v1, v1, v4

    .line 233
    .line 234
    if-eqz v1, :cond_13

    .line 235
    .line 236
    invoke-virtual {v0, v3, v10}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 237
    .line 238
    .line 239
    :cond_13
    cmpl-float v1, v9, v3

    .line 240
    .line 241
    if-nez v1, :cond_14

    .line 242
    .line 243
    cmpl-float v1, v7, v3

    .line 244
    .line 245
    if-eqz v1, :cond_15

    .line 246
    .line 247
    :cond_14
    invoke-virtual {v0, v9, v7}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 248
    .line 249
    .line 250
    :cond_15
    if-eqz v2, :cond_23

    .line 251
    .line 252
    iget v1, v2, Landroid/graphics/PointF;->x:F

    .line 253
    .line 254
    cmpl-float v3, v1, v4

    .line 255
    .line 256
    if-nez v3, :cond_16

    .line 257
    .line 258
    iget v3, v2, Landroid/graphics/PointF;->y:F

    .line 259
    .line 260
    cmpl-float v3, v3, v4

    .line 261
    .line 262
    if-eqz v3, :cond_23

    .line 263
    .line 264
    :cond_16
    neg-float v1, v1

    .line 265
    iget v2, v2, Landroid/graphics/PointF;->y:F

    .line 266
    .line 267
    neg-float v2, v2

    .line 268
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 269
    .line 270
    .line 271
    return-object v0

    .line 272
    :cond_17
    iget-object v1, p0, Lu/w;->m:Lu/e;

    .line 273
    .line 274
    if-eqz v1, :cond_19

    .line 275
    .line 276
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    check-cast v5, Landroid/graphics/PointF;

    .line 281
    .line 282
    if-eqz v5, :cond_19

    .line 283
    .line 284
    iget v6, v5, Landroid/graphics/PointF;->x:F

    .line 285
    .line 286
    cmpl-float v7, v6, v4

    .line 287
    .line 288
    if-nez v7, :cond_18

    .line 289
    .line 290
    iget v7, v5, Landroid/graphics/PointF;->y:F

    .line 291
    .line 292
    cmpl-float v7, v7, v4

    .line 293
    .line 294
    if-eqz v7, :cond_19

    .line 295
    .line 296
    :cond_18
    iget v5, v5, Landroid/graphics/PointF;->y:F

    .line 297
    .line 298
    invoke-virtual {v0, v6, v5}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 299
    .line 300
    .line 301
    :cond_19
    iget-boolean v5, p0, Lu/w;->x:Z

    .line 302
    .line 303
    if-eqz v5, :cond_1a

    .line 304
    .line 305
    if-eqz v1, :cond_1c

    .line 306
    .line 307
    iget v5, v1, Lu/e;->d:F

    .line 308
    .line 309
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    check-cast v6, Landroid/graphics/PointF;

    .line 314
    .line 315
    iget v7, v6, Landroid/graphics/PointF;->x:F

    .line 316
    .line 317
    iget v6, v6, Landroid/graphics/PointF;->y:F

    .line 318
    .line 319
    const v8, 0x38d1b717    # 1.0E-4f

    .line 320
    .line 321
    .line 322
    add-float/2addr v8, v5

    .line 323
    invoke-virtual {v1, v8}, Lu/e;->j(F)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v8

    .line 330
    check-cast v8, Landroid/graphics/PointF;

    .line 331
    .line 332
    invoke-virtual {v1, v5}, Lu/e;->j(F)V

    .line 333
    .line 334
    .line 335
    iget v1, v8, Landroid/graphics/PointF;->y:F

    .line 336
    .line 337
    sub-float/2addr v1, v6

    .line 338
    float-to-double v5, v1

    .line 339
    iget v1, v8, Landroid/graphics/PointF;->x:F

    .line 340
    .line 341
    sub-float/2addr v1, v7

    .line 342
    float-to-double v7, v1

    .line 343
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->atan2(DD)D

    .line 344
    .line 345
    .line 346
    move-result-wide v5

    .line 347
    invoke-static {v5, v6}, Ljava/lang/Math;->toDegrees(D)D

    .line 348
    .line 349
    .line 350
    move-result-wide v5

    .line 351
    double-to-float v1, v5

    .line 352
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 353
    .line 354
    .line 355
    goto :goto_b

    .line 356
    :cond_1a
    iget-object v1, p0, Lu/w;->o:Lu/e;

    .line 357
    .line 358
    if-eqz v1, :cond_1c

    .line 359
    .line 360
    instance-of v5, v1, Lu/x;

    .line 361
    .line 362
    if-eqz v5, :cond_1b

    .line 363
    .line 364
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    check-cast v1, Ljava/lang/Float;

    .line 369
    .line 370
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    goto :goto_a

    .line 375
    :cond_1b
    check-cast v1, Lu/i;

    .line 376
    .line 377
    invoke-virtual {v1}, Lu/i;->m()F

    .line 378
    .line 379
    .line 380
    move-result v1

    .line 381
    :goto_a
    cmpl-float v5, v1, v4

    .line 382
    .line 383
    if-eqz v5, :cond_1c

    .line 384
    .line 385
    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 386
    .line 387
    .line 388
    :cond_1c
    :goto_b
    iget-object v1, p0, Lu/w;->q:Lu/i;

    .line 389
    .line 390
    if-eqz v1, :cond_1f

    .line 391
    .line 392
    iget-object v5, p0, Lu/w;->r:Lu/i;

    .line 393
    .line 394
    const/high16 v6, 0x42b40000    # 90.0f

    .line 395
    .line 396
    if-nez v5, :cond_1d

    .line 397
    .line 398
    move v5, v4

    .line 399
    goto :goto_c

    .line 400
    :cond_1d
    invoke-virtual {v5}, Lu/i;->m()F

    .line 401
    .line 402
    .line 403
    move-result v5

    .line 404
    neg-float v5, v5

    .line 405
    add-float/2addr v5, v6

    .line 406
    float-to-double v7, v5

    .line 407
    invoke-static {v7, v8}, Ljava/lang/Math;->toRadians(D)D

    .line 408
    .line 409
    .line 410
    move-result-wide v7

    .line 411
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 412
    .line 413
    .line 414
    move-result-wide v7

    .line 415
    double-to-float v5, v7

    .line 416
    :goto_c
    iget-object v7, p0, Lu/w;->r:Lu/i;

    .line 417
    .line 418
    if-nez v7, :cond_1e

    .line 419
    .line 420
    move v6, v3

    .line 421
    goto :goto_d

    .line 422
    :cond_1e
    invoke-virtual {v7}, Lu/i;->m()F

    .line 423
    .line 424
    .line 425
    move-result v7

    .line 426
    neg-float v7, v7

    .line 427
    add-float/2addr v7, v6

    .line 428
    float-to-double v6, v7

    .line 429
    invoke-static {v6, v7}, Ljava/lang/Math;->toRadians(D)D

    .line 430
    .line 431
    .line 432
    move-result-wide v6

    .line 433
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 434
    .line 435
    .line 436
    move-result-wide v6

    .line 437
    double-to-float v6, v6

    .line 438
    :goto_d
    invoke-virtual {v1}, Lu/i;->m()F

    .line 439
    .line 440
    .line 441
    move-result v1

    .line 442
    float-to-double v7, v1

    .line 443
    invoke-static {v7, v8}, Ljava/lang/Math;->toRadians(D)D

    .line 444
    .line 445
    .line 446
    move-result-wide v7

    .line 447
    invoke-static {v7, v8}, Ljava/lang/Math;->tan(D)D

    .line 448
    .line 449
    .line 450
    move-result-wide v7

    .line 451
    double-to-float v1, v7

    .line 452
    invoke-virtual {p0}, Lu/w;->d()V

    .line 453
    .line 454
    .line 455
    iget-object v7, p0, Lu/w;->e:[F

    .line 456
    .line 457
    aput v5, v7, v2

    .line 458
    .line 459
    const/4 v8, 0x1

    .line 460
    aput v6, v7, v8

    .line 461
    .line 462
    neg-float v9, v6

    .line 463
    const/4 v10, 0x3

    .line 464
    aput v9, v7, v10

    .line 465
    .line 466
    const/4 v11, 0x4

    .line 467
    aput v5, v7, v11

    .line 468
    .line 469
    const/16 v12, 0x8

    .line 470
    .line 471
    aput v3, v7, v12

    .line 472
    .line 473
    iget-object v13, p0, Lu/w;->b:Landroid/graphics/Matrix;

    .line 474
    .line 475
    invoke-virtual {v13, v7}, Landroid/graphics/Matrix;->setValues([F)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {p0}, Lu/w;->d()V

    .line 479
    .line 480
    .line 481
    aput v3, v7, v2

    .line 482
    .line 483
    aput v1, v7, v10

    .line 484
    .line 485
    aput v3, v7, v11

    .line 486
    .line 487
    aput v3, v7, v12

    .line 488
    .line 489
    iget-object v1, p0, Lu/w;->c:Landroid/graphics/Matrix;

    .line 490
    .line 491
    invoke-virtual {v1, v7}, Landroid/graphics/Matrix;->setValues([F)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {p0}, Lu/w;->d()V

    .line 495
    .line 496
    .line 497
    aput v5, v7, v2

    .line 498
    .line 499
    aput v9, v7, v8

    .line 500
    .line 501
    aput v6, v7, v10

    .line 502
    .line 503
    aput v5, v7, v11

    .line 504
    .line 505
    aput v3, v7, v12

    .line 506
    .line 507
    iget-object v2, p0, Lu/w;->d:Landroid/graphics/Matrix;

    .line 508
    .line 509
    invoke-virtual {v2, v7}, Landroid/graphics/Matrix;->setValues([F)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v1, v13}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 513
    .line 514
    .line 515
    invoke-virtual {v2, v1}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 516
    .line 517
    .line 518
    invoke-virtual {v0, v2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 519
    .line 520
    .line 521
    :cond_1f
    iget-object v1, p0, Lu/w;->n:Lu/e;

    .line 522
    .line 523
    if-eqz v1, :cond_21

    .line 524
    .line 525
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    check-cast v1, Lf0/d;

    .line 530
    .line 531
    if-eqz v1, :cond_21

    .line 532
    .line 533
    iget v2, v1, Lf0/d;->a:F

    .line 534
    .line 535
    cmpl-float v5, v2, v3

    .line 536
    .line 537
    if-nez v5, :cond_20

    .line 538
    .line 539
    iget v5, v1, Lf0/d;->b:F

    .line 540
    .line 541
    cmpl-float v3, v5, v3

    .line 542
    .line 543
    if-eqz v3, :cond_21

    .line 544
    .line 545
    :cond_20
    iget v1, v1, Lf0/d;->b:F

    .line 546
    .line 547
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 548
    .line 549
    .line 550
    :cond_21
    iget-object v1, p0, Lu/w;->l:Lu/e;

    .line 551
    .line 552
    if-eqz v1, :cond_23

    .line 553
    .line 554
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v1

    .line 558
    check-cast v1, Landroid/graphics/PointF;

    .line 559
    .line 560
    if-eqz v1, :cond_23

    .line 561
    .line 562
    iget v2, v1, Landroid/graphics/PointF;->x:F

    .line 563
    .line 564
    cmpl-float v3, v2, v4

    .line 565
    .line 566
    if-nez v3, :cond_22

    .line 567
    .line 568
    iget v3, v1, Landroid/graphics/PointF;->y:F

    .line 569
    .line 570
    cmpl-float v3, v3, v4

    .line 571
    .line 572
    if-eqz v3, :cond_23

    .line 573
    .line 574
    :cond_22
    neg-float v2, v2

    .line 575
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 576
    .line 577
    neg-float v1, v1

    .line 578
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 579
    .line 580
    .line 581
    :cond_23
    return-object v0
.end method

.method public final f(F)Landroid/graphics/Matrix;
    .locals 12

    .line 1
    iget-object v0, p0, Lu/w;->m:Lu/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move-object v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Lu/e;->f()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/graphics/PointF;

    .line 13
    .line 14
    :goto_0
    iget-object v2, p0, Lu/w;->n:Lu/e;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move-object v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v2}, Lu/e;->f()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lf0/d;

    .line 25
    .line 26
    :goto_1
    iget-object v3, p0, Lu/w;->l:Lu/e;

    .line 27
    .line 28
    if-nez v3, :cond_2

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_2
    invoke-virtual {v3}, Lu/e;->f()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroid/graphics/PointF;

    .line 36
    .line 37
    :goto_2
    iget-object v3, p0, Lu/w;->a:Landroid/graphics/Matrix;

    .line 38
    .line 39
    invoke-virtual {v3}, Landroid/graphics/Matrix;->reset()V

    .line 40
    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    iget v4, v0, Landroid/graphics/PointF;->x:F

    .line 45
    .line 46
    mul-float/2addr v4, p1

    .line 47
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 48
    .line 49
    mul-float/2addr v0, p1

    .line 50
    invoke-virtual {v3, v4, v0}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object v0, p0, Lu/w;->s:Lu/i;

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    invoke-virtual {v0}, Lu/i;->m()F

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    mul-float/2addr v0, p1

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    move v0, v4

    .line 65
    :goto_3
    iget-object v5, p0, Lu/w;->t:Lu/i;

    .line 66
    .line 67
    if-eqz v5, :cond_5

    .line 68
    .line 69
    invoke-virtual {v5}, Lu/i;->m()F

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    mul-float/2addr v5, p1

    .line 74
    goto :goto_4

    .line 75
    :cond_5
    move v5, v4

    .line 76
    :goto_4
    iget-object v6, p0, Lu/w;->u:Lu/i;

    .line 77
    .line 78
    if-eqz v6, :cond_6

    .line 79
    .line 80
    invoke-virtual {v6}, Lu/i;->m()F

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    mul-float/2addr v6, p1

    .line 85
    goto :goto_5

    .line 86
    :cond_6
    move v6, v4

    .line 87
    :goto_5
    cmpl-float v7, v0, v4

    .line 88
    .line 89
    if-nez v7, :cond_a

    .line 90
    .line 91
    cmpl-float v8, v5, v4

    .line 92
    .line 93
    if-nez v8, :cond_a

    .line 94
    .line 95
    cmpl-float v8, v6, v4

    .line 96
    .line 97
    if-eqz v8, :cond_7

    .line 98
    .line 99
    goto :goto_8

    .line 100
    :cond_7
    iget-object v0, p0, Lu/w;->o:Lu/e;

    .line 101
    .line 102
    if-eqz v0, :cond_11

    .line 103
    .line 104
    invoke-virtual {v0}, Lu/e;->f()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Ljava/lang/Float;

    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    mul-float/2addr v0, p1

    .line 115
    if-nez v1, :cond_8

    .line 116
    .line 117
    move v5, v4

    .line 118
    goto :goto_6

    .line 119
    :cond_8
    iget v5, v1, Landroid/graphics/PointF;->x:F

    .line 120
    .line 121
    :goto_6
    if-nez v1, :cond_9

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_9
    iget v4, v1, Landroid/graphics/PointF;->y:F

    .line 125
    .line 126
    :goto_7
    invoke-virtual {v3, v0, v5, v4}, Landroid/graphics/Matrix;->preRotate(FFF)Z

    .line 127
    .line 128
    .line 129
    goto :goto_d

    .line 130
    :cond_a
    :goto_8
    const/high16 v8, 0x3f800000    # 1.0f

    .line 131
    .line 132
    if-eqz v7, :cond_b

    .line 133
    .line 134
    float-to-double v9, v0

    .line 135
    invoke-static {v9, v10}, Ljava/lang/Math;->toRadians(D)D

    .line 136
    .line 137
    .line 138
    move-result-wide v9

    .line 139
    invoke-static {v9, v10}, Ljava/lang/Math;->cos(D)D

    .line 140
    .line 141
    .line 142
    move-result-wide v9

    .line 143
    double-to-float v0, v9

    .line 144
    goto :goto_9

    .line 145
    :cond_b
    move v0, v8

    .line 146
    :goto_9
    cmpl-float v9, v5, v4

    .line 147
    .line 148
    if-eqz v9, :cond_c

    .line 149
    .line 150
    float-to-double v10, v5

    .line 151
    invoke-static {v10, v11}, Ljava/lang/Math;->toRadians(D)D

    .line 152
    .line 153
    .line 154
    move-result-wide v10

    .line 155
    invoke-static {v10, v11}, Ljava/lang/Math;->cos(D)D

    .line 156
    .line 157
    .line 158
    move-result-wide v10

    .line 159
    double-to-float v5, v10

    .line 160
    goto :goto_a

    .line 161
    :cond_c
    move v5, v8

    .line 162
    :goto_a
    cmpl-float v10, v6, v4

    .line 163
    .line 164
    if-eqz v10, :cond_f

    .line 165
    .line 166
    if-nez v1, :cond_d

    .line 167
    .line 168
    move v10, v4

    .line 169
    goto :goto_b

    .line 170
    :cond_d
    iget v10, v1, Landroid/graphics/PointF;->x:F

    .line 171
    .line 172
    :goto_b
    if-nez v1, :cond_e

    .line 173
    .line 174
    goto :goto_c

    .line 175
    :cond_e
    iget v4, v1, Landroid/graphics/PointF;->y:F

    .line 176
    .line 177
    :goto_c
    invoke-virtual {v3, v6, v10, v4}, Landroid/graphics/Matrix;->preRotate(FFF)Z

    .line 178
    .line 179
    .line 180
    :cond_f
    if-eqz v9, :cond_10

    .line 181
    .line 182
    invoke-virtual {v3, v5, v8}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 183
    .line 184
    .line 185
    :cond_10
    if-eqz v7, :cond_11

    .line 186
    .line 187
    invoke-virtual {v3, v8, v0}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 188
    .line 189
    .line 190
    :cond_11
    :goto_d
    if-eqz v2, :cond_12

    .line 191
    .line 192
    iget v0, v2, Lf0/d;->a:F

    .line 193
    .line 194
    float-to-double v0, v0

    .line 195
    float-to-double v4, p1

    .line 196
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 197
    .line 198
    .line 199
    move-result-wide v0

    .line 200
    double-to-float p1, v0

    .line 201
    iget v0, v2, Lf0/d;->b:F

    .line 202
    .line 203
    float-to-double v0, v0

    .line 204
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 205
    .line 206
    .line 207
    move-result-wide v0

    .line 208
    double-to-float v0, v0

    .line 209
    invoke-virtual {v3, p1, v0}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 210
    .line 211
    .line 212
    :cond_12
    return-object v3
.end method
