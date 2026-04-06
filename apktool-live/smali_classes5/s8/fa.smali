.class public final Ls8/fa;
.super Lo8/p;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;
.implements Ljava/lang/Runnable;


# instance fields
.field public final p:J

.field public final q:J

.field public final r:Ljava/util/concurrent/TimeUnit;

.field public final s:Lg8/v$a;

.field public final t:I

.field public final u:Ljava/util/LinkedList;

.field public v:Li8/b;

.field public volatile w:Z


# direct methods
.method public constructor <init>(Lz8/e;JJLjava/util/concurrent/TimeUnit;Lg8/v$a;I)V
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
    iput-wide p2, p0, Ls8/fa;->p:J

    .line 10
    .line 11
    iput-wide p4, p0, Ls8/fa;->q:J

    .line 12
    .line 13
    iput-object p6, p0, Ls8/fa;->r:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    iput-object p7, p0, Ls8/fa;->s:Lg8/v$a;

    .line 16
    .line 17
    iput p8, p0, Ls8/fa;->t:I

    .line 18
    .line 19
    new-instance p1, Ljava/util/LinkedList;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Ls8/fa;->u:Ljava/util/LinkedList;

    .line 25
    .line 26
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
    invoke-virtual {p0}, Ls8/fa;->q0()V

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
    invoke-virtual {p0}, Ls8/fa;->q0()V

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
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo8/p;->n0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Ls8/fa;->u:Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lc9/f;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, -0x1

    .line 30
    iget-object v0, p0, Lo8/p;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 40
    .line 41
    invoke-interface {v0, p1}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    :goto_1
    return-void

    .line 51
    :cond_2
    invoke-virtual {p0}, Ls8/fa;->q0()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 11

    .line 1
    iget-object v0, p0, Ls8/fa;->v:Li8/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iput-object p1, p0, Ls8/fa;->v:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Lo8/p;->k:Lg8/r;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    iget-boolean p1, p0, Lo8/p;->m:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget p1, p0, Ls8/fa;->t:I

    .line 22
    .line 23
    new-instance v0, Lc9/f;

    .line 24
    .line 25
    invoke-direct {v0, p1}, Lc9/f;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Ls8/fa;->u:Ljava/util/LinkedList;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lo8/p;->k:Lg8/r;

    .line 34
    .line 35
    invoke-interface {p1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ls8/fa;->s:Lg8/v$a;

    .line 39
    .line 40
    new-instance v1, Lu3/z;

    .line 41
    .line 42
    const/4 v2, 0x4

    .line 43
    invoke-direct {v1, v2, p0, v0}, Lu3/z;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-wide v2, p0, Ls8/fa;->p:J

    .line 47
    .line 48
    iget-object v0, p0, Ls8/fa;->r:Ljava/util/concurrent/TimeUnit;

    .line 49
    .line 50
    invoke-virtual {p1, v1, v2, v3, v0}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 51
    .line 52
    .line 53
    iget-object v4, p0, Ls8/fa;->s:Lg8/v$a;

    .line 54
    .line 55
    iget-wide v6, p0, Ls8/fa;->q:J

    .line 56
    .line 57
    iget-object v10, p0, Ls8/fa;->r:Ljava/util/concurrent/TimeUnit;

    .line 58
    .line 59
    move-wide v8, v6

    .line 60
    move-object v5, p0

    .line 61
    invoke-virtual/range {v4 .. v10}, Lg8/v$a;->c(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 62
    .line 63
    .line 64
    :cond_1
    :goto_0
    return-void
.end method

.method public final q0()V
    .locals 10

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
    iget-object v2, p0, Ls8/fa;->u:Ljava/util/LinkedList;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    move v4, v3

    .line 11
    :cond_0
    :goto_0
    iget-boolean v5, p0, Ls8/fa;->w:Z

    .line 12
    .line 13
    if-eqz v5, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Ls8/fa;->v:Li8/b;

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
    invoke-virtual {v2}, Ljava/util/LinkedList;->clear()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Ls8/fa;->s:Lg8/v$a;

    .line 27
    .line 28
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-boolean v5, p0, Lo8/p;->n:Z

    .line 33
    .line 34
    invoke-virtual {v0}, Lu8/b;->poll()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    if-nez v6, :cond_2

    .line 39
    .line 40
    move v7, v3

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const/4 v7, 0x0

    .line 43
    :goto_1
    instance-of v8, v6, Ls8/ea;

    .line 44
    .line 45
    if-eqz v5, :cond_6

    .line 46
    .line 47
    if-nez v7, :cond_3

    .line 48
    .line 49
    if-eqz v8, :cond_6

    .line 50
    .line 51
    :cond_3
    invoke-virtual {v0}, Lu8/b;->clear()V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lo8/p;->o:Ljava/lang/Throwable;

    .line 55
    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_5

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    check-cast v3, Lc9/f;

    .line 73
    .line 74
    invoke-virtual {v3, v0}, Lc9/f;->onError(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_5

    .line 87
    .line 88
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Lc9/f;

    .line 93
    .line 94
    invoke-virtual {v1}, Lc9/f;->onComplete()V

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_5
    invoke-virtual {v2}, Ljava/util/LinkedList;->clear()V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Ls8/fa;->s:Lg8/v$a;

    .line 102
    .line 103
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_6
    if-eqz v7, :cond_7

    .line 108
    .line 109
    neg-int v4, v4

    .line 110
    iget-object v5, p0, Lo8/p;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 111
    .line 112
    invoke-virtual {v5, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-nez v4, :cond_0

    .line 117
    .line 118
    return-void

    .line 119
    :cond_7
    if-eqz v8, :cond_a

    .line 120
    .line 121
    check-cast v6, Ls8/ea;

    .line 122
    .line 123
    iget-boolean v5, v6, Ls8/ea;->b:Z

    .line 124
    .line 125
    if-eqz v5, :cond_9

    .line 126
    .line 127
    iget-boolean v5, p0, Lo8/p;->m:Z

    .line 128
    .line 129
    if-eqz v5, :cond_8

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_8
    iget v5, p0, Ls8/fa;->t:I

    .line 133
    .line 134
    new-instance v6, Lc9/f;

    .line 135
    .line 136
    invoke-direct {v6, v5}, Lc9/f;-><init>(I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2, v6}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    invoke-interface {v1, v6}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    iget-object v5, p0, Ls8/fa;->s:Lg8/v$a;

    .line 146
    .line 147
    new-instance v7, Lu3/z;

    .line 148
    .line 149
    const/4 v8, 0x4

    .line 150
    invoke-direct {v7, v8, p0, v6}, Lu3/z;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iget-wide v8, p0, Ls8/fa;->p:J

    .line 154
    .line 155
    iget-object v6, p0, Ls8/fa;->r:Ljava/util/concurrent/TimeUnit;

    .line 156
    .line 157
    invoke-virtual {v5, v7, v8, v9, v6}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 158
    .line 159
    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :cond_9
    iget-object v5, v6, Ls8/ea;->a:Lc9/f;

    .line 163
    .line 164
    invoke-virtual {v2, v5}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    iget-object v5, v6, Ls8/ea;->a:Lc9/f;

    .line 168
    .line 169
    invoke-virtual {v5}, Lc9/f;->onComplete()V

    .line 170
    .line 171
    .line 172
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    if-eqz v5, :cond_0

    .line 177
    .line 178
    iget-boolean v5, p0, Lo8/p;->m:Z

    .line 179
    .line 180
    if-eqz v5, :cond_0

    .line 181
    .line 182
    iput-boolean v3, p0, Ls8/fa;->w:Z

    .line 183
    .line 184
    goto/16 :goto_0

    .line 185
    .line 186
    :cond_a
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 191
    .line 192
    .line 193
    move-result v7

    .line 194
    if-eqz v7, :cond_0

    .line 195
    .line 196
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v7

    .line 200
    check-cast v7, Lc9/f;

    .line 201
    .line 202
    invoke-virtual {v7, v6}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    goto :goto_4
.end method

.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Ls8/fa;->t:I

    .line 2
    .line 3
    new-instance v1, Lc9/f;

    .line 4
    .line 5
    invoke-direct {v1, v0}, Lc9/f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ls8/ea;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-direct {v0, v1, v2}, Ls8/ea;-><init>(Lc9/f;Z)V

    .line 12
    .line 13
    .line 14
    iget-boolean v1, p0, Lo8/p;->m:Z

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, Lo8/p;->l:Ln8/e;

    .line 19
    .line 20
    invoke-interface {v1, v0}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Ls8/fa;->q0()V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method
