.class public Lha/y0;
.super Lia/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/u0;
.implements Lha/j;
.implements Lia/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lha/y0$a;
    }
.end annotation


# instance fields
.field public final n:I

.field public final o:I

.field public final p:Lga/a;

.field public q:[Ljava/lang/Object;

.field public r:J

.field public s:J

.field public t:I

.field public u:I


# direct methods
.method public constructor <init>(IILga/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lia/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lha/y0;->n:I

    .line 5
    .line 6
    iput p2, p0, Lha/y0;->o:I

    .line 7
    .line 8
    iput-object p3, p0, Lha/y0;->p:Lga/a;

    .line 9
    .line 10
    return-void
.end method

.method public static k(Lha/y0;Lha/k;Li9/e;)V
    .locals 8

    .line 1
    instance-of v0, p2, Lha/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lha/z0;

    .line 7
    .line 8
    iget v1, v0, Lha/z0;->p:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lha/z0;->p:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lha/z0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lha/z0;-><init>(Lha/y0;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lha/z0;->n:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lha/z0;->p:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, Lha/z0;->m:Lea/i1;

    .line 43
    .line 44
    iget-object p1, v0, Lha/z0;->l:Lha/b1;

    .line 45
    .line 46
    iget-object v2, v0, Lha/z0;->k:Lha/k;

    .line 47
    .line 48
    iget-object v5, v0, Lha/z0;->j:Lha/y0;

    .line 49
    .line 50
    :goto_1
    :try_start_0
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_0
    move-exception p0

    .line 55
    goto/16 :goto_7

    .line 56
    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    iget-object p0, v0, Lha/z0;->m:Lea/i1;

    .line 66
    .line 67
    iget-object p1, v0, Lha/z0;->l:Lha/b1;

    .line 68
    .line 69
    iget-object v2, v0, Lha/z0;->k:Lha/k;

    .line 70
    .line 71
    iget-object v5, v0, Lha/z0;->j:Lha/y0;

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :goto_2
    move-object p2, v2

    .line 75
    move-object v2, p0

    .line 76
    move-object p0, v5

    .line 77
    goto :goto_4

    .line 78
    :cond_3
    iget-object p1, v0, Lha/z0;->l:Lha/b1;

    .line 79
    .line 80
    iget-object p0, v0, Lha/z0;->k:Lha/k;

    .line 81
    .line 82
    iget-object v2, v0, Lha/z0;->j:Lha/y0;

    .line 83
    .line 84
    :try_start_1
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 85
    .line 86
    .line 87
    move-object p2, p0

    .line 88
    move-object p0, v2

    .line 89
    goto :goto_3

    .line 90
    :catchall_1
    move-exception p0

    .line 91
    move-object v5, v2

    .line 92
    goto/16 :goto_7

    .line 93
    .line 94
    :cond_4
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lia/b;->d()Lia/d;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    check-cast p2, Lha/b1;

    .line 102
    .line 103
    :try_start_2
    instance-of v2, p1, Lha/r1;

    .line 104
    .line 105
    if-eqz v2, :cond_5

    .line 106
    .line 107
    move-object v2, p1

    .line 108
    check-cast v2, Lha/r1;

    .line 109
    .line 110
    iput-object p0, v0, Lha/z0;->j:Lha/y0;

    .line 111
    .line 112
    iput-object p1, v0, Lha/z0;->k:Lha/k;

    .line 113
    .line 114
    iput-object p2, v0, Lha/z0;->l:Lha/b1;

    .line 115
    .line 116
    iput v5, v0, Lha/z0;->p:I

    .line 117
    .line 118
    invoke-virtual {v2, v0}, Lha/r1;->b(Lk9/c;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 122
    if-ne v2, v1, :cond_5

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :catchall_2
    move-exception p1

    .line 126
    move-object v5, p0

    .line 127
    move-object p0, p1

    .line 128
    move-object p1, p2

    .line 129
    goto :goto_7

    .line 130
    :cond_5
    move-object v7, p2

    .line 131
    move-object p2, p1

    .line 132
    move-object p1, v7

    .line 133
    :goto_3
    :try_start_3
    invoke-interface {v0}, Li9/e;->getContext()Li9/j;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    sget-object v5, Lea/h1;->j:Lea/h1;

    .line 138
    .line 139
    invoke-interface {v2, v5}, Li9/j;->get(Li9/i;)Li9/h;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    check-cast v2, Lea/i1;

    .line 144
    .line 145
    :cond_6
    :goto_4
    invoke-virtual {p0, p1}, Lha/y0;->t(Lha/b1;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    sget-object v6, Lha/a1;->a:Lja/x;

    .line 150
    .line 151
    if-ne v5, v6, :cond_7

    .line 152
    .line 153
    iput-object p0, v0, Lha/z0;->j:Lha/y0;

    .line 154
    .line 155
    iput-object p2, v0, Lha/z0;->k:Lha/k;

    .line 156
    .line 157
    iput-object p1, v0, Lha/z0;->l:Lha/b1;

    .line 158
    .line 159
    iput-object v2, v0, Lha/z0;->m:Lea/i1;

    .line 160
    .line 161
    iput v4, v0, Lha/z0;->p:I

    .line 162
    .line 163
    invoke-virtual {p0, p1, v0}, Lha/y0;->i(Lha/b1;Lha/z0;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    if-ne v5, v1, :cond_6

    .line 168
    .line 169
    goto :goto_6

    .line 170
    :catchall_3
    move-exception p2

    .line 171
    move-object v5, p0

    .line 172
    move-object p0, p2

    .line 173
    goto :goto_7

    .line 174
    :cond_7
    if-eqz v2, :cond_9

    .line 175
    .line 176
    invoke-interface {v2}, Lea/i1;->isActive()Z

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    if-eqz v6, :cond_8

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_8
    invoke-interface {v2}, Lea/i1;->d()Ljava/util/concurrent/CancellationException;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    throw p2

    .line 188
    :cond_9
    :goto_5
    iput-object p0, v0, Lha/z0;->j:Lha/y0;

    .line 189
    .line 190
    iput-object p2, v0, Lha/z0;->k:Lha/k;

    .line 191
    .line 192
    iput-object p1, v0, Lha/z0;->l:Lha/b1;

    .line 193
    .line 194
    iput-object v2, v0, Lha/z0;->m:Lea/i1;

    .line 195
    .line 196
    iput v3, v0, Lha/z0;->p:I

    .line 197
    .line 198
    invoke-interface {p2, v5, v0}, Lha/k;->emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 202
    if-ne v5, v1, :cond_6

    .line 203
    .line 204
    :goto_6
    return-void

    .line 205
    :goto_7
    invoke-virtual {v5, p1}, Lia/b;->g(Lia/d;)V

    .line 206
    .line 207
    .line 208
    throw p0
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    sget-object v0, Lia/c;->a:[Li9/e;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, Lha/y0;->r(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lha/y0;->n([Li9/e;)[Li9/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    move p1, v1

    .line 20
    :goto_0
    monitor-exit p0

    .line 21
    array-length v2, v0

    .line 22
    :goto_1
    if-ge v1, v2, :cond_2

    .line 23
    .line 24
    aget-object v3, v0, v1

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    sget v4, Ld9/u;->j:I

    .line 29
    .line 30
    sget-object v4, Ld9/r0;->a:Ld9/r0;

    .line 31
    .line 32
    invoke-interface {v3, v4}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    return p1

    .line 39
    :goto_2
    monitor-exit p0

    .line 40
    throw p1
.end method

.method public final b(Li9/j;ILga/a;)Lha/j;
    .locals 1

    .line 1
    sget-object v0, Lha/a1;->a:Lja/x;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x3

    .line 6
    if-ne p2, v0, :cond_1

    .line 7
    .line 8
    :cond_0
    sget-object v0, Lga/a;->j:Lga/a;

    .line 9
    .line 10
    if-ne p3, v0, :cond_1

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance v0, Lia/h;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1, p2, p3}, Lia/h;-><init>(Lha/j;Li9/j;ILga/a;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final c()V
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    iget v2, p0, Lha/y0;->t:I

    .line 7
    .line 8
    int-to-long v2, v2

    .line 9
    add-long v5, v0, v2

    .line 10
    .line 11
    iget-wide v7, p0, Lha/y0;->s:J

    .line 12
    .line 13
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iget v2, p0, Lha/y0;->t:I

    .line 18
    .line 19
    int-to-long v2, v2

    .line 20
    add-long v9, v0, v2

    .line 21
    .line 22
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    iget v2, p0, Lha/y0;->t:I

    .line 27
    .line 28
    int-to-long v2, v2

    .line 29
    add-long/2addr v0, v2

    .line 30
    iget v2, p0, Lha/y0;->u:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    .line 32
    int-to-long v2, v2

    .line 33
    add-long v11, v0, v2

    .line 34
    .line 35
    move-object v4, p0

    .line 36
    :try_start_1
    invoke-virtual/range {v4 .. v12}, Lha/y0;->u(JJJJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto :goto_0

    .line 43
    :catchall_1
    move-exception v0

    .line 44
    move-object v4, p0

    .line 45
    :goto_0
    monitor-exit p0

    .line 46
    throw v0
.end method

.method public final collect(Lha/k;Li9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lha/y0;->k(Lha/y0;Lha/k;Li9/e;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lj9/a;->j:Lj9/a;

    .line 5
    .line 6
    return-object p1
.end method

.method public final e()Lia/d;
    .locals 1

    .line 1
    new-instance v0, Lha/b1;

    .line 2
    .line 3
    invoke-direct {v0}, Lha/b1;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-virtual {p0, p1}, Lha/y0;->a(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance v5, Lea/k;

    .line 11
    .line 12
    invoke-static {p2}, Lj9/f;->b(Li9/e;)Li9/e;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const/4 v6, 0x1

    .line 17
    invoke-direct {v5, p2, v6}, Lea/k;-><init>(Li9/e;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v5}, Lea/k;->u()V

    .line 21
    .line 22
    .line 23
    sget-object p2, Lia/c;->a:[Li9/e;

    .line 24
    .line 25
    monitor-enter p0

    .line 26
    :try_start_0
    invoke-virtual {p0, p1}, Lha/y0;->r(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    :try_start_1
    sget p1, Ld9/u;->j:I

    .line 33
    .line 34
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 35
    .line 36
    invoke-virtual {v5, p1}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p2}, Lha/y0;->n([Li9/e;)[Li9/e;

    .line 40
    .line 41
    .line 42
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    const/4 p2, 0x0

    .line 44
    move-object v1, p0

    .line 45
    goto :goto_2

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object p1, v0

    .line 48
    move-object v1, p0

    .line 49
    goto :goto_5

    .line 50
    :cond_1
    :try_start_2
    new-instance v0, Lha/y0$a;

    .line 51
    .line 52
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 53
    .line 54
    .line 55
    move-result-wide v1

    .line 56
    iget v3, p0, Lha/y0;->t:I

    .line 57
    .line 58
    iget v4, p0, Lha/y0;->u:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 59
    .line 60
    add-int/2addr v3, v4

    .line 61
    int-to-long v3, v3

    .line 62
    add-long v2, v1, v3

    .line 63
    .line 64
    move-object v1, p0

    .line 65
    move-object v4, p1

    .line 66
    :try_start_3
    invoke-direct/range {v0 .. v5}, Lha/y0$a;-><init>(Lha/y0;JLjava/lang/Object;Li9/e;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lha/y0;->m(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget p1, v1, Lha/y0;->u:I

    .line 73
    .line 74
    add-int/2addr p1, v6

    .line 75
    iput p1, v1, Lha/y0;->u:I

    .line 76
    .line 77
    iget p1, v1, Lha/y0;->o:I

    .line 78
    .line 79
    if-nez p1, :cond_2

    .line 80
    .line 81
    invoke-virtual {p0, p2}, Lha/y0;->n([Li9/e;)[Li9/e;

    .line 82
    .line 83
    .line 84
    move-result-object p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 85
    goto :goto_1

    .line 86
    :catchall_1
    move-exception v0

    .line 87
    :goto_0
    move-object p1, v0

    .line 88
    goto :goto_5

    .line 89
    :cond_2
    :goto_1
    move-object p1, p2

    .line 90
    move-object p2, v0

    .line 91
    :goto_2
    monitor-exit p0

    .line 92
    if-eqz p2, :cond_3

    .line 93
    .line 94
    new-instance v0, Lea/s0;

    .line 95
    .line 96
    invoke-direct {v0, p2}, Lea/s0;-><init>(Lea/r0;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5, v0}, Lea/k;->w(Lea/v1;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    array-length p2, p1

    .line 103
    const/4 v0, 0x0

    .line 104
    :goto_3
    if-ge v0, p2, :cond_5

    .line 105
    .line 106
    aget-object v2, p1, v0

    .line 107
    .line 108
    if-eqz v2, :cond_4

    .line 109
    .line 110
    sget v3, Ld9/u;->j:I

    .line 111
    .line 112
    sget-object v3, Ld9/r0;->a:Ld9/r0;

    .line 113
    .line 114
    invoke-interface {v2, v3}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_5
    invoke-virtual {v5}, Lea/k;->t()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 125
    .line 126
    if-ne p1, p2, :cond_6

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_6
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 130
    .line 131
    :goto_4
    if-ne p1, p2, :cond_7

    .line 132
    .line 133
    return-object p1

    .line 134
    :cond_7
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 135
    .line 136
    return-object p1

    .line 137
    :catchall_2
    move-exception v0

    .line 138
    move-object v1, p0

    .line 139
    goto :goto_0

    .line 140
    :goto_5
    monitor-exit p0

    .line 141
    throw p1
.end method

.method public final f()[Lia/d;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [Lha/b1;

    .line 3
    .line 4
    return-object v0
.end method

.method public final i(Lha/b1;Lha/z0;)Ljava/lang/Object;
    .locals 5

    .line 1
    new-instance v0, Lea/k;

    .line 2
    .line 3
    invoke-static {p2}, Lj9/f;->b(Li9/e;)Li9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p2, v1}, Lea/k;-><init>(Li9/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lea/k;->u()V

    .line 12
    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    invoke-virtual {p0, p1}, Lha/y0;->s(Lha/b1;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    const-wide/16 v3, 0x0

    .line 20
    .line 21
    cmp-long p2, v1, v3

    .line 22
    .line 23
    if-gez p2, :cond_0

    .line 24
    .line 25
    iput-object v0, p1, Lha/b1;->b:Lea/k;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    sget p1, Ld9/u;->j:I

    .line 31
    .line 32
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Lea/k;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    :goto_0
    monitor-exit p0

    .line 38
    invoke-virtual {v0}, Lea/k;->t()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 43
    .line 44
    if-ne p1, p2, :cond_1

    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_1
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 48
    .line 49
    return-object p1

    .line 50
    :goto_1
    monitor-exit p0

    .line 51
    throw p1
.end method

.method public final j()V
    .locals 8

    .line 1
    iget v0, p0, Lha/y0;->o:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lha/y0;->u:I

    .line 7
    .line 8
    if-gt v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object v0, p0, Lha/y0;->q:[Ljava/lang/Object;

    .line 12
    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget v2, p0, Lha/y0;->u:I

    .line 17
    .line 18
    if-lez v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    iget v4, p0, Lha/y0;->t:I

    .line 25
    .line 26
    iget v5, p0, Lha/y0;->u:I

    .line 27
    .line 28
    add-int/2addr v4, v5

    .line 29
    int-to-long v6, v4

    .line 30
    add-long/2addr v2, v6

    .line 31
    const-wide/16 v6, 0x1

    .line 32
    .line 33
    sub-long/2addr v2, v6

    .line 34
    long-to-int v2, v2

    .line 35
    array-length v3, v0

    .line 36
    sub-int/2addr v3, v1

    .line 37
    and-int/2addr v2, v3

    .line 38
    aget-object v2, v0, v2

    .line 39
    .line 40
    sget-object v3, Lha/a1;->a:Lja/x;

    .line 41
    .line 42
    if-ne v2, v3, :cond_1

    .line 43
    .line 44
    add-int/lit8 v5, v5, -0x1

    .line 45
    .line 46
    iput v5, p0, Lha/y0;->u:I

    .line 47
    .line 48
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    iget v4, p0, Lha/y0;->t:I

    .line 53
    .line 54
    iget v5, p0, Lha/y0;->u:I

    .line 55
    .line 56
    add-int/2addr v4, v5

    .line 57
    int-to-long v4, v4

    .line 58
    add-long/2addr v2, v4

    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-static {v0, v2, v3, v4}, Lha/a1;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    :goto_1
    return-void
.end method

.method public final l()V
    .locals 10

    .line 1
    iget-object v0, p0, Lha/y0;->q:[Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v0, v1, v2, v3}, Lha/a1;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget v0, p0, Lha/y0;->t:I

    .line 15
    .line 16
    add-int/lit8 v0, v0, -0x1

    .line 17
    .line 18
    iput v0, p0, Lha/y0;->t:I

    .line 19
    .line 20
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    const-wide/16 v2, 0x1

    .line 25
    .line 26
    add-long/2addr v0, v2

    .line 27
    iget-wide v2, p0, Lha/y0;->r:J

    .line 28
    .line 29
    cmp-long v2, v2, v0

    .line 30
    .line 31
    if-gez v2, :cond_0

    .line 32
    .line 33
    iput-wide v0, p0, Lha/y0;->r:J

    .line 34
    .line 35
    :cond_0
    iget-wide v2, p0, Lha/y0;->s:J

    .line 36
    .line 37
    cmp-long v2, v2, v0

    .line 38
    .line 39
    if-gez v2, :cond_3

    .line 40
    .line 41
    iget v2, p0, Lia/b;->k:I

    .line 42
    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    iget-object v2, p0, Lia/b;->j:[Lia/d;

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    array-length v3, v2

    .line 50
    const/4 v4, 0x0

    .line 51
    :goto_0
    if-ge v4, v3, :cond_2

    .line 52
    .line 53
    aget-object v5, v2, v4

    .line 54
    .line 55
    if-eqz v5, :cond_1

    .line 56
    .line 57
    check-cast v5, Lha/b1;

    .line 58
    .line 59
    iget-wide v6, v5, Lha/b1;->a:J

    .line 60
    .line 61
    const-wide/16 v8, 0x0

    .line 62
    .line 63
    cmp-long v8, v6, v8

    .line 64
    .line 65
    if-ltz v8, :cond_1

    .line 66
    .line 67
    cmp-long v6, v6, v0

    .line 68
    .line 69
    if-gez v6, :cond_1

    .line 70
    .line 71
    iput-wide v0, v5, Lha/b1;->a:J

    .line 72
    .line 73
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    iput-wide v0, p0, Lha/y0;->s:J

    .line 77
    .line 78
    :cond_3
    return-void
.end method

.method public final m(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget v0, p0, Lha/y0;->t:I

    .line 2
    .line 3
    iget v1, p0, Lha/y0;->u:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    iget-object v1, p0, Lha/y0;->q:[Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {p0, v3, v2, v1}, Lha/y0;->q(II[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    array-length v3, v1

    .line 19
    if-lt v0, v3, :cond_1

    .line 20
    .line 21
    array-length v3, v1

    .line 22
    mul-int/2addr v3, v2

    .line 23
    invoke-virtual {p0, v0, v3, v1}, Lha/y0;->q(II[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    int-to-long v4, v0

    .line 32
    add-long/2addr v2, v4

    .line 33
    invoke-static {v1, v2, v3, p1}, Lha/a1;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final n([Li9/e;)[Li9/e;
    .locals 10

    .line 1
    array-length v0, p1

    .line 2
    iget v1, p0, Lia/b;->k:I

    .line 3
    .line 4
    if-eqz v1, :cond_3

    .line 5
    .line 6
    iget-object v1, p0, Lia/b;->j:[Lia/d;

    .line 7
    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_3

    .line 13
    .line 14
    aget-object v4, v1, v3

    .line 15
    .line 16
    if-eqz v4, :cond_2

    .line 17
    .line 18
    check-cast v4, Lha/b1;

    .line 19
    .line 20
    iget-object v5, v4, Lha/b1;->b:Lea/k;

    .line 21
    .line 22
    if-nez v5, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    invoke-virtual {p0, v4}, Lha/y0;->s(Lha/b1;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v6

    .line 29
    const-wide/16 v8, 0x0

    .line 30
    .line 31
    cmp-long v6, v6, v8

    .line 32
    .line 33
    if-ltz v6, :cond_2

    .line 34
    .line 35
    array-length v6, p1

    .line 36
    if-lt v0, v6, :cond_1

    .line 37
    .line 38
    array-length v6, p1

    .line 39
    const/4 v7, 0x2

    .line 40
    mul-int/2addr v6, v7

    .line 41
    invoke-static {v7, v6}, Ljava/lang/Math;->max(II)I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    invoke-static {p1, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v6, "copyOf(...)"

    .line 50
    .line 51
    invoke-static {p1, v6}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    move-object v6, p1

    .line 55
    check-cast v6, [Li9/e;

    .line 56
    .line 57
    add-int/lit8 v7, v0, 0x1

    .line 58
    .line 59
    aput-object v5, v6, v0

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    iput-object v0, v4, Lha/b1;->b:Lea/k;

    .line 63
    .line 64
    move v0, v7

    .line 65
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    check-cast p1, [Li9/e;

    .line 69
    .line 70
    return-object p1
.end method

.method public final o()J
    .locals 4

    .line 1
    iget-wide v0, p0, Lha/y0;->s:J

    .line 2
    .line 3
    iget-wide v2, p0, Lha/y0;->r:J

    .line 4
    .line 5
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final p()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lha/y0;->q:[Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, Lha/y0;->r:J

    .line 7
    .line 8
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    iget v5, p0, Lha/y0;->t:I

    .line 13
    .line 14
    int-to-long v5, v5

    .line 15
    add-long/2addr v3, v5

    .line 16
    iget-wide v5, p0, Lha/y0;->r:J

    .line 17
    .line 18
    sub-long/2addr v3, v5

    .line 19
    long-to-int v3, v3

    .line 20
    int-to-long v3, v3

    .line 21
    add-long/2addr v1, v3

    .line 22
    const-wide/16 v3, 0x1

    .line 23
    .line 24
    sub-long/2addr v1, v3

    .line 25
    sget-object v3, Lha/a1;->a:Lja/x;

    .line 26
    .line 27
    long-to-int v1, v1

    .line 28
    array-length v2, v0

    .line 29
    add-int/lit8 v2, v2, -0x1

    .line 30
    .line 31
    and-int/2addr v1, v2

    .line 32
    aget-object v0, v0, v1

    .line 33
    .line 34
    return-object v0
.end method

.method public final q(II[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 7

    .line 1
    if-lez p2, :cond_2

    .line 2
    .line 3
    new-array p2, p2, [Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lha/y0;->q:[Ljava/lang/Object;

    .line 6
    .line 7
    if-nez p3, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, p1, :cond_1

    .line 16
    .line 17
    int-to-long v3, v2

    .line 18
    add-long/2addr v3, v0

    .line 19
    long-to-int v5, v3

    .line 20
    array-length v6, p3

    .line 21
    add-int/lit8 v6, v6, -0x1

    .line 22
    .line 23
    and-int/2addr v5, v6

    .line 24
    aget-object v5, p3, v5

    .line 25
    .line 26
    invoke-static {p2, v3, v4, v5}, Lha/a1;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :goto_1
    return-object p2

    .line 33
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string p2, "Buffer size overflow"

    .line 36
    .line 37
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p1
.end method

.method public final r(Ljava/lang/Object;)Z
    .locals 12

    .line 1
    iget v1, p0, Lia/b;->k:I

    .line 2
    .line 3
    iget v2, p0, Lha/y0;->n:I

    .line 4
    .line 5
    const/4 v9, 0x1

    .line 6
    if-nez v1, :cond_2

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :cond_0
    invoke-virtual/range {p0 .. p1}, Lha/y0;->m(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget v1, p0, Lha/y0;->t:I

    .line 16
    .line 17
    add-int/2addr v1, v9

    .line 18
    iput v1, p0, Lha/y0;->t:I

    .line 19
    .line 20
    if-le v1, v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lha/y0;->l()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 26
    .line 27
    .line 28
    move-result-wide v1

    .line 29
    iget v3, p0, Lha/y0;->t:I

    .line 30
    .line 31
    int-to-long v3, v3

    .line 32
    add-long/2addr v1, v3

    .line 33
    iput-wide v1, p0, Lha/y0;->s:J

    .line 34
    .line 35
    return v9

    .line 36
    :cond_2
    iget v1, p0, Lha/y0;->t:I

    .line 37
    .line 38
    iget v3, p0, Lha/y0;->o:I

    .line 39
    .line 40
    if-lt v1, v3, :cond_5

    .line 41
    .line 42
    iget-wide v4, p0, Lha/y0;->s:J

    .line 43
    .line 44
    iget-wide v6, p0, Lha/y0;->r:J

    .line 45
    .line 46
    cmp-long v1, v4, v6

    .line 47
    .line 48
    if-gtz v1, :cond_5

    .line 49
    .line 50
    iget-object v1, p0, Lha/y0;->p:Lga/a;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_4

    .line 57
    .line 58
    if-eq v1, v9, :cond_5

    .line 59
    .line 60
    const/4 v2, 0x2

    .line 61
    if-ne v1, v2, :cond_3

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    new-instance v1, Ld9/o;

    .line 65
    .line 66
    invoke-direct {v1}, Ld9/o;-><init>()V

    .line 67
    .line 68
    .line 69
    throw v1

    .line 70
    :cond_4
    const/4 v1, 0x0

    .line 71
    return v1

    .line 72
    :cond_5
    invoke-virtual/range {p0 .. p1}, Lha/y0;->m(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget v1, p0, Lha/y0;->t:I

    .line 76
    .line 77
    add-int/2addr v1, v9

    .line 78
    iput v1, p0, Lha/y0;->t:I

    .line 79
    .line 80
    if-le v1, v3, :cond_6

    .line 81
    .line 82
    invoke-virtual {p0}, Lha/y0;->l()V

    .line 83
    .line 84
    .line 85
    :cond_6
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 86
    .line 87
    .line 88
    move-result-wide v3

    .line 89
    iget v1, p0, Lha/y0;->t:I

    .line 90
    .line 91
    int-to-long v5, v1

    .line 92
    add-long/2addr v3, v5

    .line 93
    iget-wide v5, p0, Lha/y0;->r:J

    .line 94
    .line 95
    sub-long/2addr v3, v5

    .line 96
    long-to-int v1, v3

    .line 97
    if-le v1, v2, :cond_7

    .line 98
    .line 99
    const-wide/16 v1, 0x1

    .line 100
    .line 101
    add-long/2addr v1, v5

    .line 102
    iget-wide v3, p0, Lha/y0;->s:J

    .line 103
    .line 104
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 105
    .line 106
    .line 107
    move-result-wide v5

    .line 108
    iget v7, p0, Lha/y0;->t:I

    .line 109
    .line 110
    int-to-long v7, v7

    .line 111
    add-long/2addr v5, v7

    .line 112
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 113
    .line 114
    .line 115
    move-result-wide v7

    .line 116
    iget v10, p0, Lha/y0;->t:I

    .line 117
    .line 118
    int-to-long v10, v10

    .line 119
    add-long/2addr v7, v10

    .line 120
    iget v10, p0, Lha/y0;->u:I

    .line 121
    .line 122
    int-to-long v10, v10

    .line 123
    add-long/2addr v7, v10

    .line 124
    move-object v0, p0

    .line 125
    invoke-virtual/range {v0 .. v8}, Lha/y0;->u(JJJJ)V

    .line 126
    .line 127
    .line 128
    :cond_7
    :goto_0
    return v9
.end method

.method public final s(Lha/b1;)J
    .locals 6

    .line 1
    iget-wide v0, p1, Lha/b1;->a:J

    .line 2
    .line 3
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    iget p1, p0, Lha/y0;->t:I

    .line 8
    .line 9
    int-to-long v4, p1

    .line 10
    add-long/2addr v2, v4

    .line 11
    cmp-long p1, v0, v2

    .line 12
    .line 13
    if-gez p1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget p1, p0, Lha/y0;->o:I

    .line 17
    .line 18
    if-lez p1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    cmp-long p1, v0, v2

    .line 26
    .line 27
    if-lez p1, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget p1, p0, Lha/y0;->u:I

    .line 31
    .line 32
    if-nez p1, :cond_3

    .line 33
    .line 34
    :goto_0
    const-wide/16 v0, -0x1

    .line 35
    .line 36
    :cond_3
    :goto_1
    return-wide v0
.end method

.method public final t(Lha/b1;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lia/c;->a:[Li9/e;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, Lha/y0;->s(Lha/b1;)J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    cmp-long v3, v1, v3

    .line 11
    .line 12
    if-gez v3, :cond_0

    .line 13
    .line 14
    sget-object p1, Lha/a1;->a:Lja/x;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    iget-wide v3, p1, Lha/b1;->a:J

    .line 20
    .line 21
    iget-object v0, p0, Lha/y0;->q:[Ljava/lang/Object;

    .line 22
    .line 23
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object v5, Lha/a1;->a:Lja/x;

    .line 27
    .line 28
    long-to-int v5, v1

    .line 29
    array-length v6, v0

    .line 30
    add-int/lit8 v6, v6, -0x1

    .line 31
    .line 32
    and-int/2addr v5, v6

    .line 33
    aget-object v0, v0, v5

    .line 34
    .line 35
    instance-of v5, v0, Lha/y0$a;

    .line 36
    .line 37
    if-eqz v5, :cond_1

    .line 38
    .line 39
    check-cast v0, Lha/y0$a;

    .line 40
    .line 41
    iget-object v0, v0, Lha/y0$a;->l:Ljava/lang/Object;

    .line 42
    .line 43
    :cond_1
    const-wide/16 v5, 0x1

    .line 44
    .line 45
    add-long/2addr v1, v5

    .line 46
    iput-wide v1, p1, Lha/b1;->a:J

    .line 47
    .line 48
    invoke-virtual {p0, v3, v4}, Lha/y0;->v(J)[Li9/e;

    .line 49
    .line 50
    .line 51
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    move-object v7, v0

    .line 53
    move-object v0, p1

    .line 54
    move-object p1, v7

    .line 55
    :goto_0
    monitor-exit p0

    .line 56
    array-length v1, v0

    .line 57
    const/4 v2, 0x0

    .line 58
    :goto_1
    if-ge v2, v1, :cond_3

    .line 59
    .line 60
    aget-object v3, v0, v2

    .line 61
    .line 62
    if-eqz v3, :cond_2

    .line 63
    .line 64
    sget v4, Ld9/u;->j:I

    .line 65
    .line 66
    sget-object v4, Ld9/r0;->a:Ld9/r0;

    .line 67
    .line 68
    invoke-interface {v3, v4}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    return-object p1

    .line 75
    :goto_2
    monitor-exit p0

    .line 76
    throw p1
.end method

.method public final u(JJJJ)V
    .locals 6

    .line 1
    invoke-static {p3, p4, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lha/y0;->o()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    :goto_0
    cmp-long v4, v2, v0

    .line 10
    .line 11
    if-gez v4, :cond_0

    .line 12
    .line 13
    iget-object v4, p0, Lha/y0;->q:[Ljava/lang/Object;

    .line 14
    .line 15
    invoke-static {v4}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    invoke-static {v4, v2, v3, v5}, Lha/a1;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const-wide/16 v4, 0x1

    .line 23
    .line 24
    add-long/2addr v2, v4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iput-wide p1, p0, Lha/y0;->r:J

    .line 27
    .line 28
    iput-wide p3, p0, Lha/y0;->s:J

    .line 29
    .line 30
    sub-long p1, p5, v0

    .line 31
    .line 32
    long-to-int p1, p1

    .line 33
    iput p1, p0, Lha/y0;->t:I

    .line 34
    .line 35
    sub-long/2addr p7, p5

    .line 36
    long-to-int p1, p7

    .line 37
    iput p1, p0, Lha/y0;->u:I

    .line 38
    .line 39
    return-void
.end method

.method public final v(J)[Li9/e;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v1, v0, Lha/y0;->s:J

    .line 4
    .line 5
    cmp-long v1, p1, v1

    .line 6
    .line 7
    sget-object v2, Lia/c;->a:[Li9/e;

    .line 8
    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {v0}, Lha/y0;->o()J

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    iget v1, v0, Lha/y0;->t:I

    .line 17
    .line 18
    int-to-long v5, v1

    .line 19
    add-long/2addr v5, v3

    .line 20
    iget v1, v0, Lha/y0;->o:I

    .line 21
    .line 22
    const-wide/16 v7, 0x1

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    iget v9, v0, Lha/y0;->u:I

    .line 27
    .line 28
    if-lez v9, :cond_1

    .line 29
    .line 30
    add-long/2addr v5, v7

    .line 31
    :cond_1
    iget v9, v0, Lia/b;->k:I

    .line 32
    .line 33
    const/4 v10, 0x0

    .line 34
    if-eqz v9, :cond_3

    .line 35
    .line 36
    iget-object v9, v0, Lia/b;->j:[Lia/d;

    .line 37
    .line 38
    if-eqz v9, :cond_3

    .line 39
    .line 40
    array-length v11, v9

    .line 41
    move v12, v10

    .line 42
    :goto_0
    if-ge v12, v11, :cond_3

    .line 43
    .line 44
    aget-object v13, v9, v12

    .line 45
    .line 46
    if-eqz v13, :cond_2

    .line 47
    .line 48
    check-cast v13, Lha/b1;

    .line 49
    .line 50
    iget-wide v13, v13, Lha/b1;->a:J

    .line 51
    .line 52
    const-wide/16 v15, 0x0

    .line 53
    .line 54
    cmp-long v15, v13, v15

    .line 55
    .line 56
    if-ltz v15, :cond_2

    .line 57
    .line 58
    cmp-long v15, v13, v5

    .line 59
    .line 60
    if-gez v15, :cond_2

    .line 61
    .line 62
    move-wide v5, v13

    .line 63
    :cond_2
    add-int/lit8 v12, v12, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    iget-wide v11, v0, Lha/y0;->s:J

    .line 67
    .line 68
    cmp-long v9, v5, v11

    .line 69
    .line 70
    if-gtz v9, :cond_4

    .line 71
    .line 72
    :goto_1
    return-object v2

    .line 73
    :cond_4
    invoke-virtual {v0}, Lha/y0;->o()J

    .line 74
    .line 75
    .line 76
    move-result-wide v11

    .line 77
    iget v9, v0, Lha/y0;->t:I

    .line 78
    .line 79
    int-to-long v13, v9

    .line 80
    add-long/2addr v11, v13

    .line 81
    iget v9, v0, Lia/b;->k:I

    .line 82
    .line 83
    if-lez v9, :cond_5

    .line 84
    .line 85
    sub-long v13, v11, v5

    .line 86
    .line 87
    long-to-int v9, v13

    .line 88
    iget v13, v0, Lha/y0;->u:I

    .line 89
    .line 90
    sub-int v9, v1, v9

    .line 91
    .line 92
    invoke-static {v13, v9}, Ljava/lang/Math;->min(II)I

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    goto :goto_2

    .line 97
    :cond_5
    iget v9, v0, Lha/y0;->u:I

    .line 98
    .line 99
    :goto_2
    iget v13, v0, Lha/y0;->u:I

    .line 100
    .line 101
    int-to-long v13, v13

    .line 102
    add-long/2addr v13, v11

    .line 103
    if-lez v9, :cond_9

    .line 104
    .line 105
    new-array v2, v9, [Li9/e;

    .line 106
    .line 107
    iget-object v15, v0, Lha/y0;->q:[Ljava/lang/Object;

    .line 108
    .line 109
    invoke-static {v15}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    move-wide/from16 p1, v7

    .line 113
    .line 114
    move-wide v7, v11

    .line 115
    :goto_3
    cmp-long v16, v11, v13

    .line 116
    .line 117
    if-gez v16, :cond_8

    .line 118
    .line 119
    move/from16 v16, v1

    .line 120
    .line 121
    long-to-int v1, v11

    .line 122
    move/from16 v17, v1

    .line 123
    .line 124
    array-length v1, v15

    .line 125
    add-int/lit8 v1, v1, -0x1

    .line 126
    .line 127
    and-int v1, v17, v1

    .line 128
    .line 129
    aget-object v1, v15, v1

    .line 130
    .line 131
    move-object/from16 v17, v2

    .line 132
    .line 133
    sget-object v2, Lha/a1;->a:Lja/x;

    .line 134
    .line 135
    move-wide/from16 v18, v3

    .line 136
    .line 137
    if-eq v1, v2, :cond_7

    .line 138
    .line 139
    const-string v3, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter"

    .line 140
    .line 141
    invoke-static {v1, v3}, Lkotlin/jvm/internal/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    check-cast v1, Lha/y0$a;

    .line 145
    .line 146
    add-int/lit8 v3, v10, 0x1

    .line 147
    .line 148
    iget-object v4, v1, Lha/y0$a;->m:Li9/e;

    .line 149
    .line 150
    aput-object v4, v17, v10

    .line 151
    .line 152
    invoke-static {v15, v11, v12, v2}, Lha/a1;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iget-object v1, v1, Lha/y0$a;->l:Ljava/lang/Object;

    .line 156
    .line 157
    invoke-static {v15, v7, v8, v1}, Lha/a1;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    add-long v1, v7, p1

    .line 161
    .line 162
    if-ge v3, v9, :cond_6

    .line 163
    .line 164
    move-wide v7, v1

    .line 165
    move v10, v3

    .line 166
    goto :goto_5

    .line 167
    :cond_6
    move-wide v11, v1

    .line 168
    :goto_4
    move-object/from16 v9, v17

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_7
    :goto_5
    add-long v11, v11, p1

    .line 172
    .line 173
    move/from16 v1, v16

    .line 174
    .line 175
    move-object/from16 v2, v17

    .line 176
    .line 177
    move-wide/from16 v3, v18

    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_8
    move/from16 v16, v1

    .line 181
    .line 182
    move-object/from16 v17, v2

    .line 183
    .line 184
    move-wide/from16 v18, v3

    .line 185
    .line 186
    move-wide v11, v7

    .line 187
    goto :goto_4

    .line 188
    :cond_9
    move/from16 v16, v1

    .line 189
    .line 190
    move-wide/from16 v18, v3

    .line 191
    .line 192
    move-wide/from16 p1, v7

    .line 193
    .line 194
    move-object v9, v2

    .line 195
    :goto_6
    sub-long v1, v11, v18

    .line 196
    .line 197
    long-to-int v1, v1

    .line 198
    iget v2, v0, Lia/b;->k:I

    .line 199
    .line 200
    if-nez v2, :cond_a

    .line 201
    .line 202
    move-wide v3, v11

    .line 203
    goto :goto_7

    .line 204
    :cond_a
    move-wide v3, v5

    .line 205
    :goto_7
    iget-wide v5, v0, Lha/y0;->r:J

    .line 206
    .line 207
    iget v2, v0, Lha/y0;->n:I

    .line 208
    .line 209
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    int-to-long v1, v1

    .line 214
    sub-long v1, v11, v1

    .line 215
    .line 216
    invoke-static {v5, v6, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 217
    .line 218
    .line 219
    move-result-wide v1

    .line 220
    if-nez v16, :cond_b

    .line 221
    .line 222
    cmp-long v5, v1, v13

    .line 223
    .line 224
    if-gez v5, :cond_b

    .line 225
    .line 226
    iget-object v5, v0, Lha/y0;->q:[Ljava/lang/Object;

    .line 227
    .line 228
    invoke-static {v5}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    long-to-int v6, v1

    .line 232
    array-length v7, v5

    .line 233
    add-int/lit8 v7, v7, -0x1

    .line 234
    .line 235
    and-int/2addr v6, v7

    .line 236
    aget-object v5, v5, v6

    .line 237
    .line 238
    sget-object v6, Lha/a1;->a:Lja/x;

    .line 239
    .line 240
    invoke-static {v5, v6}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    if-eqz v5, :cond_b

    .line 245
    .line 246
    add-long v11, v11, p1

    .line 247
    .line 248
    add-long v1, v1, p1

    .line 249
    .line 250
    :cond_b
    move-wide v5, v11

    .line 251
    move-wide v7, v13

    .line 252
    invoke-virtual/range {v0 .. v8}, Lha/y0;->u(JJJJ)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0}, Lha/y0;->j()V

    .line 256
    .line 257
    .line 258
    array-length v1, v9

    .line 259
    if-nez v1, :cond_c

    .line 260
    .line 261
    return-object v9

    .line 262
    :cond_c
    invoke-virtual {v0, v9}, Lha/y0;->n([Li9/e;)[Li9/e;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    return-object v1
.end method
