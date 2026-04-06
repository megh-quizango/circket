.class public final Ls8/ca;
.super Lo8/p;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;


# instance fields
.field public volatile A:Z

.field public final B:Ll8/g;

.field public final p:J

.field public final q:Ljava/util/concurrent/TimeUnit;

.field public final r:Lg8/v;

.field public final s:I

.field public final t:Z

.field public final u:J

.field public final v:Lg8/v$a;

.field public w:J

.field public x:J

.field public y:Li8/b;

.field public z:Lc9/f;


# direct methods
.method public constructor <init>(Lz8/e;JLjava/util/concurrent/TimeUnit;Lg8/v;IJZ)V
    .locals 1

    .line 1
    new-instance v0, Lu8/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lu8/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lo8/p;-><init>(Lg8/r;Ln8/e;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Ll8/g;

    .line 10
    .line 11
    invoke-direct {p1}, Ll8/g;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Ls8/ca;->B:Ll8/g;

    .line 15
    .line 16
    iput-wide p2, p0, Ls8/ca;->p:J

    .line 17
    .line 18
    iput-object p4, p0, Ls8/ca;->q:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    iput-object p5, p0, Ls8/ca;->r:Lg8/v;

    .line 21
    .line 22
    iput p6, p0, Ls8/ca;->s:I

    .line 23
    .line 24
    iput-wide p7, p0, Ls8/ca;->u:J

    .line 25
    .line 26
    iput-boolean p9, p0, Ls8/ca;->t:Z

    .line 27
    .line 28
    if-eqz p9, :cond_0

    .line 29
    .line 30
    invoke-virtual {p5}, Lg8/v;->b()Lg8/v$a;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Ls8/ca;->v:Lg8/v$a;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    iput-object p1, p0, Ls8/ca;->v:Lg8/v$a;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo8/p;->m:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Ls8/ca;->q0()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 14
    .line 15
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lo8/p;->o:Ljava/lang/Throwable;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 5
    .line 6
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Ls8/ca;->q0()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Ls8/ca;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {p0}, Lo8/p;->n0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, Ls8/ca;->z:Lc9/f;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-wide v1, p0, Ls8/ca;->w:J

    .line 18
    .line 19
    const-wide/16 v3, 0x1

    .line 20
    .line 21
    add-long/2addr v1, v3

    .line 22
    iget-wide v5, p0, Ls8/ca;->u:J

    .line 23
    .line 24
    cmp-long p1, v1, v5

    .line 25
    .line 26
    if-ltz p1, :cond_1

    .line 27
    .line 28
    iget-wide v1, p0, Ls8/ca;->x:J

    .line 29
    .line 30
    add-long/2addr v1, v3

    .line 31
    iput-wide v1, p0, Ls8/ca;->x:J

    .line 32
    .line 33
    const-wide/16 v1, 0x0

    .line 34
    .line 35
    iput-wide v1, p0, Ls8/ca;->w:J

    .line 36
    .line 37
    invoke-virtual {v0}, Lc9/f;->onComplete()V

    .line 38
    .line 39
    .line 40
    iget p1, p0, Ls8/ca;->s:I

    .line 41
    .line 42
    new-instance v0, Lc9/f;

    .line 43
    .line 44
    invoke-direct {v0, p1}, Lc9/f;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Ls8/ca;->z:Lc9/f;

    .line 48
    .line 49
    iget-object p1, p0, Lo8/p;->k:Lg8/r;

    .line 50
    .line 51
    invoke-interface {p1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-boolean p1, p0, Ls8/ca;->t:Z

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    iget-object p1, p0, Ls8/ca;->B:Ll8/g;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Li8/b;

    .line 65
    .line 66
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Ls8/ca;->v:Lg8/v$a;

    .line 70
    .line 71
    new-instance v1, Ls8/ba;

    .line 72
    .line 73
    iget-wide v2, p0, Ls8/ca;->x:J

    .line 74
    .line 75
    invoke-direct {v1, v2, v3, p0}, Ls8/ba;-><init>(JLs8/ca;)V

    .line 76
    .line 77
    .line 78
    iget-wide v2, p0, Ls8/ca;->p:J

    .line 79
    .line 80
    iget-object v6, p0, Ls8/ca;->q:Ljava/util/concurrent/TimeUnit;

    .line 81
    .line 82
    move-wide v4, v2

    .line 83
    invoke-virtual/range {v0 .. v6}, Lg8/v$a;->c(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iget-object v0, p0, Ls8/ca;->B:Ll8/g;

    .line 88
    .line 89
    invoke-static {v0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    iput-wide v1, p0, Ls8/ca;->w:J

    .line 94
    .line 95
    :cond_2
    :goto_0
    const/4 p1, -0x1

    .line 96
    iget-object v0, p0, Lo8/p;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 97
    .line 98
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-nez p1, :cond_4

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 106
    .line 107
    invoke-interface {v0, p1}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-nez p1, :cond_4

    .line 115
    .line 116
    :goto_1
    return-void

    .line 117
    :cond_4
    invoke-virtual {p0}, Ls8/ca;->q0()V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 9

    .line 1
    iget-object v0, p0, Ls8/ca;->y:Li8/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iput-object p1, p0, Ls8/ca;->y:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Lo8/p;->k:Lg8/r;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p0, Lo8/p;->m:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget v0, p0, Ls8/ca;->s:I

    .line 22
    .line 23
    new-instance v1, Lc9/f;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lc9/f;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Ls8/ca;->z:Lc9/f;

    .line 29
    .line 30
    invoke-interface {p1, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Ls8/ba;

    .line 34
    .line 35
    iget-wide v0, p0, Ls8/ca;->x:J

    .line 36
    .line 37
    invoke-direct {v3, v0, v1, p0}, Ls8/ba;-><init>(JLs8/ca;)V

    .line 38
    .line 39
    .line 40
    iget-boolean p1, p0, Ls8/ca;->t:Z

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    iget-object v2, p0, Ls8/ca;->v:Lg8/v$a;

    .line 45
    .line 46
    iget-wide v4, p0, Ls8/ca;->p:J

    .line 47
    .line 48
    iget-object v8, p0, Ls8/ca;->q:Ljava/util/concurrent/TimeUnit;

    .line 49
    .line 50
    move-wide v6, v4

    .line 51
    invoke-virtual/range {v2 .. v8}, Lg8/v$a;->c(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object v2, p0, Ls8/ca;->r:Lg8/v;

    .line 57
    .line 58
    iget-wide v4, p0, Ls8/ca;->p:J

    .line 59
    .line 60
    iget-object v8, p0, Ls8/ca;->q:Ljava/util/concurrent/TimeUnit;

    .line 61
    .line 62
    move-wide v6, v4

    .line 63
    invoke-virtual/range {v2 .. v8}, Lg8/v;->e(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    :goto_0
    iget-object v0, p0, Ls8/ca;->B:Ll8/g;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {v0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_1
    return-void
.end method

.method public final q0()V
    .locals 13

    .line 1
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 2
    .line 3
    check-cast v0, Lu8/b;

    .line 4
    .line 5
    iget-object v1, p0, Lo8/p;->k:Lg8/r;

    .line 6
    .line 7
    iget-object v2, p0, Ls8/ca;->z:Lc9/f;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    move v4, v3

    .line 11
    :cond_0
    :goto_0
    iget-boolean v5, p0, Ls8/ca;->A:Z

    .line 12
    .line 13
    if-eqz v5, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Ls8/ca;->y:Li8/b;

    .line 16
    .line 17
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lu8/b;->clear()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Ls8/ca;->B:Ll8/g;

    .line 24
    .line 25
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ls8/ca;->v:Lg8/v$a;

    .line 29
    .line 30
    if-eqz v0, :cond_6

    .line 31
    .line 32
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-boolean v5, p0, Lo8/p;->n:Z

    .line 37
    .line 38
    invoke-virtual {v0}, Lu8/b;->poll()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    if-nez v6, :cond_2

    .line 43
    .line 44
    move v7, v3

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const/4 v7, 0x0

    .line 47
    :goto_1
    instance-of v8, v6, Ls8/ba;

    .line 48
    .line 49
    if-eqz v5, :cond_5

    .line 50
    .line 51
    if-nez v7, :cond_3

    .line 52
    .line 53
    if-eqz v8, :cond_5

    .line 54
    .line 55
    :cond_3
    const/4 v1, 0x0

    .line 56
    iput-object v1, p0, Ls8/ca;->z:Lc9/f;

    .line 57
    .line 58
    invoke-virtual {v0}, Lu8/b;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lo8/p;->o:Ljava/lang/Throwable;

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {v2, v0}, Lc9/f;->onError(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_4
    invoke-virtual {v2}, Lc9/f;->onComplete()V

    .line 70
    .line 71
    .line 72
    :goto_2
    iget-object v0, p0, Ls8/ca;->B:Ll8/g;

    .line 73
    .line 74
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Ls8/ca;->v:Lg8/v$a;

    .line 78
    .line 79
    if-eqz v0, :cond_6

    .line 80
    .line 81
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_5
    if-eqz v7, :cond_7

    .line 86
    .line 87
    neg-int v4, v4

    .line 88
    iget-object v5, p0, Lo8/p;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 89
    .line 90
    invoke-virtual {v5, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-nez v4, :cond_0

    .line 95
    .line 96
    :cond_6
    return-void

    .line 97
    :cond_7
    const-wide/16 v9, 0x0

    .line 98
    .line 99
    if-eqz v8, :cond_a

    .line 100
    .line 101
    check-cast v6, Ls8/ba;

    .line 102
    .line 103
    iget-boolean v5, p0, Ls8/ca;->t:Z

    .line 104
    .line 105
    if-eqz v5, :cond_8

    .line 106
    .line 107
    iget-wide v7, p0, Ls8/ca;->x:J

    .line 108
    .line 109
    iget-wide v5, v6, Ls8/ba;->j:J

    .line 110
    .line 111
    cmp-long v5, v7, v5

    .line 112
    .line 113
    if-nez v5, :cond_0

    .line 114
    .line 115
    :cond_8
    invoke-virtual {v2}, Lc9/f;->onComplete()V

    .line 116
    .line 117
    .line 118
    iput-wide v9, p0, Ls8/ca;->w:J

    .line 119
    .line 120
    iget v2, p0, Ls8/ca;->s:I

    .line 121
    .line 122
    new-instance v5, Lc9/f;

    .line 123
    .line 124
    invoke-direct {v5, v2}, Lc9/f;-><init>(I)V

    .line 125
    .line 126
    .line 127
    iput-object v5, p0, Ls8/ca;->z:Lc9/f;

    .line 128
    .line 129
    invoke-interface {v1, v5}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_9
    :goto_3
    move-object v2, v5

    .line 133
    goto :goto_0

    .line 134
    :cond_a
    invoke-virtual {v2, v6}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    iget-wide v5, p0, Ls8/ca;->w:J

    .line 138
    .line 139
    const-wide/16 v7, 0x1

    .line 140
    .line 141
    add-long/2addr v5, v7

    .line 142
    iget-wide v11, p0, Ls8/ca;->u:J

    .line 143
    .line 144
    cmp-long v11, v5, v11

    .line 145
    .line 146
    if-ltz v11, :cond_b

    .line 147
    .line 148
    iget-wide v5, p0, Ls8/ca;->x:J

    .line 149
    .line 150
    add-long/2addr v5, v7

    .line 151
    iput-wide v5, p0, Ls8/ca;->x:J

    .line 152
    .line 153
    iput-wide v9, p0, Ls8/ca;->w:J

    .line 154
    .line 155
    invoke-virtual {v2}, Lc9/f;->onComplete()V

    .line 156
    .line 157
    .line 158
    iget v2, p0, Ls8/ca;->s:I

    .line 159
    .line 160
    new-instance v5, Lc9/f;

    .line 161
    .line 162
    invoke-direct {v5, v2}, Lc9/f;-><init>(I)V

    .line 163
    .line 164
    .line 165
    iput-object v5, p0, Ls8/ca;->z:Lc9/f;

    .line 166
    .line 167
    iget-object v2, p0, Lo8/p;->k:Lg8/r;

    .line 168
    .line 169
    invoke-interface {v2, v5}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    iget-boolean v2, p0, Ls8/ca;->t:Z

    .line 173
    .line 174
    if-eqz v2, :cond_9

    .line 175
    .line 176
    iget-object v2, p0, Ls8/ca;->B:Ll8/g;

    .line 177
    .line 178
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    check-cast v2, Li8/b;

    .line 183
    .line 184
    invoke-interface {v2}, Li8/b;->dispose()V

    .line 185
    .line 186
    .line 187
    iget-object v6, p0, Ls8/ca;->v:Lg8/v$a;

    .line 188
    .line 189
    new-instance v7, Ls8/ba;

    .line 190
    .line 191
    iget-wide v8, p0, Ls8/ca;->x:J

    .line 192
    .line 193
    invoke-direct {v7, v8, v9, p0}, Ls8/ba;-><init>(JLs8/ca;)V

    .line 194
    .line 195
    .line 196
    iget-wide v8, p0, Ls8/ca;->p:J

    .line 197
    .line 198
    iget-object v12, p0, Ls8/ca;->q:Ljava/util/concurrent/TimeUnit;

    .line 199
    .line 200
    move-wide v10, v8

    .line 201
    invoke-virtual/range {v6 .. v12}, Lg8/v$a;->c(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    iget-object v7, p0, Ls8/ca;->B:Ll8/g;

    .line 206
    .line 207
    invoke-virtual {v7, v2, v6}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    if-nez v2, :cond_9

    .line 212
    .line 213
    invoke-interface {v6}, Li8/b;->dispose()V

    .line 214
    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_b
    iput-wide v5, p0, Ls8/ca;->w:J

    .line 218
    .line 219
    goto/16 :goto_0
.end method
