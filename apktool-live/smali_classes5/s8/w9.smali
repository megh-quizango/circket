.class public final Ls8/w9;
.super Lo8/p;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;


# instance fields
.field public final p:Lg8/p;

.field public final q:Lk8/n;

.field public final r:I

.field public final s:Li8/a;

.field public t:Li8/b;

.field public final u:Ljava/util/concurrent/atomic/AtomicReference;

.field public final v:Ljava/util/ArrayList;

.field public final w:Ljava/util/concurrent/atomic/AtomicLong;

.field public final x:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lz8/e;Lg8/p;Lk8/n;I)V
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
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Ls8/w9;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    .line 16
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Ls8/w9;->w:Ljava/util/concurrent/atomic/AtomicLong;

    .line 22
    .line 23
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Ls8/w9;->x:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 29
    .line 30
    iput-object p2, p0, Ls8/w9;->p:Lg8/p;

    .line 31
    .line 32
    iput-object p3, p0, Ls8/w9;->q:Lk8/n;

    .line 33
    .line 34
    iput p4, p0, Ls8/w9;->r:I

    .line 35
    .line 36
    new-instance p2, Li8/a;

    .line 37
    .line 38
    invoke-direct {p2}, Li8/a;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Ls8/w9;->s:Li8/a;

    .line 42
    .line 43
    new-instance p2, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p2, p0, Ls8/w9;->v:Ljava/util/ArrayList;

    .line 49
    .line 50
    const-wide/16 p2, 0x1

    .line 51
    .line 52
    invoke-virtual {p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicLong;->lazySet(J)V

    .line 53
    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Ls8/w9;->x:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Ls8/w9;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Ls8/w9;->w:Ljava/util/concurrent/atomic/AtomicLong;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    const-wide/16 v2, 0x0

    .line 23
    .line 24
    cmp-long v0, v0, v2

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Ls8/w9;->t:Li8/b;

    .line 29
    .line 30
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final l0(Lg8/r;Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onComplete()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lo8/p;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Ls8/w9;->q0()V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Ls8/w9;->w:Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    const-wide/16 v2, 0x0

    .line 25
    .line 26
    cmp-long v0, v0, v2

    .line 27
    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Ls8/w9;->s:Li8/a;

    .line 31
    .line 32
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 36
    .line 37
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lo8/p;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iput-object p1, p0, Lo8/p;->o:Ljava/lang/Throwable;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Ls8/w9;->q0()V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Ls8/w9;->w:Ljava/util/concurrent/atomic/AtomicLong;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    const-wide/16 v2, 0x0

    .line 30
    .line 31
    cmp-long v0, v0, v2

    .line 32
    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    iget-object v0, p0, Ls8/w9;->s:Li8/a;

    .line 36
    .line 37
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 41
    .line 42
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 4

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
    iget-object v0, p0, Ls8/w9;->v:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    check-cast v3, Lc9/f;

    .line 23
    .line 24
    invoke-virtual {v3, p1}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, -0x1

    .line 29
    iget-object v0, p0, Lo8/p;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 39
    .line 40
    invoke-interface {v0, p1}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    :goto_1
    return-void

    .line 50
    :cond_2
    invoke-virtual {p0}, Ls8/w9;->q0()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/w9;->t:Li8/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    iput-object p1, p0, Ls8/w9;->t:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Lo8/p;->k:Lg8/r;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Ls8/w9;->x:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p1, Ls8/e0;

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-direct {p1, p0, v0}, Ls8/e0;-><init>(Lo8/p;I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Ls8/w9;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    iget-object v0, p0, Ls8/w9;->p:Lg8/p;

    .line 41
    .line 42
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    :cond_3
    :goto_0
    return-void
.end method

.method public final q0()V
    .locals 9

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
    iget-object v2, p0, Ls8/w9;->v:Ljava/util/ArrayList;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    move v4, v3

    .line 11
    :cond_0
    :goto_0
    iget-boolean v5, p0, Lo8/p;->n:Z

    .line 12
    .line 13
    invoke-virtual {v0}, Lu8/b;->poll()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    const/4 v7, 0x0

    .line 18
    if-nez v6, :cond_1

    .line 19
    .line 20
    move v8, v3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v8, v7

    .line 23
    :goto_1
    if-eqz v5, :cond_4

    .line 24
    .line 25
    if-eqz v8, :cond_4

    .line 26
    .line 27
    iget-object v0, p0, Ls8/w9;->s:Li8/a;

    .line 28
    .line 29
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Ls8/w9;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 33
    .line 34
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lo8/p;->o:Ljava/lang/Throwable;

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    :goto_2
    if-ge v7, v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    add-int/lit8 v7, v7, 0x1

    .line 52
    .line 53
    check-cast v3, Lc9/f;

    .line 54
    .line 55
    invoke-virtual {v3, v0}, Lc9/f;->onError(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    :goto_3
    if-ge v7, v0, :cond_3

    .line 64
    .line 65
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    add-int/lit8 v7, v7, 0x1

    .line 70
    .line 71
    check-cast v1, Lc9/f;

    .line 72
    .line 73
    invoke-virtual {v1}, Lc9/f;->onComplete()V

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_4
    if-eqz v8, :cond_5

    .line 82
    .line 83
    neg-int v4, v4

    .line 84
    iget-object v5, p0, Lo8/p;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 85
    .line 86
    invoke-virtual {v5, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_0

    .line 91
    .line 92
    return-void

    .line 93
    :cond_5
    instance-of v5, v6, Ls8/x9;

    .line 94
    .line 95
    if-eqz v5, :cond_8

    .line 96
    .line 97
    check-cast v6, Ls8/x9;

    .line 98
    .line 99
    iget-object v5, v6, Ls8/x9;->a:Lc9/f;

    .line 100
    .line 101
    if-eqz v5, :cond_6

    .line 102
    .line 103
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-eqz v5, :cond_0

    .line 108
    .line 109
    iget-object v5, v6, Ls8/x9;->a:Lc9/f;

    .line 110
    .line 111
    invoke-virtual {v5}, Lc9/f;->onComplete()V

    .line 112
    .line 113
    .line 114
    iget-object v5, p0, Ls8/w9;->w:Ljava/util/concurrent/atomic/AtomicLong;

    .line 115
    .line 116
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 117
    .line 118
    .line 119
    move-result-wide v5

    .line 120
    const-wide/16 v7, 0x0

    .line 121
    .line 122
    cmp-long v5, v5, v7

    .line 123
    .line 124
    if-nez v5, :cond_0

    .line 125
    .line 126
    iget-object v0, p0, Ls8/w9;->s:Li8/a;

    .line 127
    .line 128
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Ls8/w9;->u:Ljava/util/concurrent/atomic/AtomicReference;

    .line 132
    .line 133
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_6
    iget-object v5, p0, Ls8/w9;->x:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 138
    .line 139
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    if-eqz v5, :cond_7

    .line 144
    .line 145
    goto/16 :goto_0

    .line 146
    .line 147
    :cond_7
    iget v5, p0, Ls8/w9;->r:I

    .line 148
    .line 149
    new-instance v7, Lc9/f;

    .line 150
    .line 151
    invoke-direct {v7, v5}, Lc9/f;-><init>(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    invoke-interface {v1, v7}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    :try_start_0
    iget-object v5, p0, Ls8/w9;->q:Lk8/n;

    .line 161
    .line 162
    iget-object v6, v6, Ls8/x9;->b:Ljava/lang/Object;

    .line 163
    .line 164
    invoke-interface {v5, v6}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    const-string v6, "The ObservableSource supplied is null"

    .line 169
    .line 170
    invoke-static {v5, v6}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    check-cast v5, Lg8/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 174
    .line 175
    new-instance v6, Ls8/v9;

    .line 176
    .line 177
    invoke-direct {v6, p0, v7}, Ls8/v9;-><init>(Ls8/w9;Lc9/f;)V

    .line 178
    .line 179
    .line 180
    iget-object v7, p0, Ls8/w9;->s:Li8/a;

    .line 181
    .line 182
    invoke-virtual {v7, v6}, Li8/a;->a(Li8/b;)Z

    .line 183
    .line 184
    .line 185
    move-result v7

    .line 186
    if-eqz v7, :cond_0

    .line 187
    .line 188
    iget-object v7, p0, Ls8/w9;->w:Ljava/util/concurrent/atomic/AtomicLong;

    .line 189
    .line 190
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 191
    .line 192
    .line 193
    invoke-interface {v5, v6}, Lg8/p;->subscribe(Lg8/r;)V

    .line 194
    .line 195
    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :catchall_0
    move-exception v5

    .line 199
    invoke-static {v5}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 200
    .line 201
    .line 202
    iget-object v6, p0, Ls8/w9;->x:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 203
    .line 204
    invoke-virtual {v6, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 205
    .line 206
    .line 207
    invoke-interface {v1, v5}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 208
    .line 209
    .line 210
    goto/16 :goto_0

    .line 211
    .line 212
    :cond_8
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 213
    .line 214
    .line 215
    move-result v5

    .line 216
    :goto_4
    if-ge v7, v5, :cond_0

    .line 217
    .line 218
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v8

    .line 222
    add-int/lit8 v7, v7, 0x1

    .line 223
    .line 224
    check-cast v8, Lc9/f;

    .line 225
    .line 226
    invoke-virtual {v8, v6}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    goto :goto_4
.end method
