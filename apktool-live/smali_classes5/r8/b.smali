.class public final Lr8/b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final j:Lg8/c;

.field public final k:Lk8/n;

.field public final l:Lx8/f;

.field public final m:Lx8/c;

.field public final n:Lr8/a;

.field public final o:I

.field public p:Ln8/f;

.field public q:Li8/b;

.field public volatile r:Z

.field public volatile s:Z

.field public volatile t:Z


# direct methods
.method public constructor <init>(Lg8/c;Lk8/n;Lx8/f;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr8/b;->j:Lg8/c;

    .line 5
    .line 6
    iput-object p2, p0, Lr8/b;->k:Lk8/n;

    .line 7
    .line 8
    iput-object p3, p0, Lr8/b;->l:Lx8/f;

    .line 9
    .line 10
    iput p4, p0, Lr8/b;->o:I

    .line 11
    .line 12
    new-instance p1, Lx8/c;

    .line 13
    .line 14
    invoke-direct {p1}, Lx8/c;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lr8/b;->m:Lx8/c;

    .line 18
    .line 19
    new-instance p1, Lr8/a;

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-direct {p1, p0, p2}, Lr8/a;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lr8/b;->n:Lr8/a;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_3

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lr8/b;->m:Lx8/c;

    .line 10
    .line 11
    iget-object v1, p0, Lr8/b;->l:Lx8/f;

    .line 12
    .line 13
    :cond_1
    iget-boolean v2, p0, Lr8/b;->t:Z

    .line 14
    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lr8/b;->p:Ln8/f;

    .line 18
    .line 19
    invoke-interface {v0}, Ln8/f;->clear()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_2
    iget-boolean v2, p0, Lr8/b;->r:Z

    .line 24
    .line 25
    if-nez v2, :cond_7

    .line 26
    .line 27
    sget-object v2, Lx8/f;->k:Lx8/f;

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    if-ne v1, v2, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    iput-boolean v3, p0, Lr8/b;->t:Z

    .line 39
    .line 40
    iget-object v1, p0, Lr8/b;->p:Ln8/f;

    .line 41
    .line 42
    invoke-interface {v1}, Ln8/f;->clear()V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Lr8/b;->j:Lg8/c;

    .line 50
    .line 51
    invoke-interface {v1, v0}, Lg8/c;->onError(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    iget-boolean v2, p0, Lr8/b;->s:Z

    .line 56
    .line 57
    :try_start_0
    iget-object v4, p0, Lr8/b;->p:Ln8/f;

    .line 58
    .line 59
    invoke-interface {v4}, Ln8/f;->poll()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    if-eqz v4, :cond_4

    .line 64
    .line 65
    iget-object v5, p0, Lr8/b;->k:Lk8/n;

    .line 66
    .line 67
    invoke-interface {v5, v4}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    const-string v5, "The mapper returned a null CompletableSource"

    .line 72
    .line 73
    invoke-static {v4, v5}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast v4, Lg8/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    const/4 v5, 0x0

    .line 79
    goto :goto_0

    .line 80
    :catchall_0
    move-exception v1

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    const/4 v4, 0x0

    .line 83
    move v5, v3

    .line 84
    :goto_0
    if-eqz v2, :cond_6

    .line 85
    .line 86
    if-eqz v5, :cond_6

    .line 87
    .line 88
    iput-boolean v3, p0, Lr8/b;->t:Z

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-eqz v0, :cond_5

    .line 98
    .line 99
    iget-object v1, p0, Lr8/b;->j:Lg8/c;

    .line 100
    .line 101
    invoke-interface {v1, v0}, Lg8/c;->onError(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_5
    iget-object v0, p0, Lr8/b;->j:Lg8/c;

    .line 106
    .line 107
    invoke-interface {v0}, Lg8/c;->onComplete()V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_6
    if-nez v5, :cond_7

    .line 112
    .line 113
    iput-boolean v3, p0, Lr8/b;->r:Z

    .line 114
    .line 115
    iget-object v2, p0, Lr8/b;->n:Lr8/a;

    .line 116
    .line 117
    check-cast v4, Lg8/b;

    .line 118
    .line 119
    invoke-virtual {v4, v2}, Lg8/b;->b(Lg8/c;)V

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :goto_1
    invoke-static {v1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 124
    .line 125
    .line 126
    iput-boolean v3, p0, Lr8/b;->t:Z

    .line 127
    .line 128
    iget-object v2, p0, Lr8/b;->p:Ln8/f;

    .line 129
    .line 130
    invoke-interface {v2}, Ln8/f;->clear()V

    .line 131
    .line 132
    .line 133
    iget-object v2, p0, Lr8/b;->q:Li8/b;

    .line 134
    .line 135
    invoke-interface {v2}, Li8/b;->dispose()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    invoke-static {v0, v1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 142
    .line 143
    .line 144
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    iget-object v1, p0, Lr8/b;->j:Lg8/c;

    .line 149
    .line 150
    invoke-interface {v1, v0}, Lg8/c;->onError(Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_7
    :goto_2
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-nez v2, :cond_1

    .line 159
    .line 160
    :goto_3
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lr8/b;->t:Z

    .line 3
    .line 4
    iget-object v0, p0, Lr8/b;->q:Li8/b;

    .line 5
    .line 6
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lr8/b;->n:Lr8/a;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lr8/b;->p:Ln8/f;

    .line 24
    .line 25
    invoke-interface {v0}, Ln8/f;->clear()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lr8/b;->s:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lr8/b;->a()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr8/b;->m:Lx8/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-object p1, p0, Lr8/b;->l:Lx8/f;

    .line 13
    .line 14
    sget-object v0, Lx8/f;->j:Lx8/f;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne p1, v0, :cond_2

    .line 18
    .line 19
    iput-boolean v1, p0, Lr8/b;->t:Z

    .line 20
    .line 21
    iget-object p1, p0, Lr8/b;->n:Lr8/a;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lr8/b;->m:Lx8/c;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    sget-object v0, Lx8/h;->a:Lx8/g;

    .line 39
    .line 40
    if-eq p1, v0, :cond_0

    .line 41
    .line 42
    iget-object v0, p0, Lr8/b;->j:Lg8/c;

    .line 43
    .line 44
    invoke-interface {v0, p1}, Lg8/c;->onError(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_1

    .line 52
    .line 53
    iget-object p1, p0, Lr8/b;->p:Ln8/f;

    .line 54
    .line 55
    invoke-interface {p1}, Ln8/f;->clear()V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void

    .line 59
    :cond_2
    iput-boolean v1, p0, Lr8/b;->s:Z

    .line 60
    .line 61
    invoke-virtual {p0}, Lr8/b;->a()V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_3
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lr8/b;->p:Ln8/f;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lr8/b;->a()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr8/b;->q:Li8/b;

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
    iput-object p1, p0, Lr8/b;->q:Li8/b;

    .line 10
    .line 11
    instance-of v0, p1, Ln8/b;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p1, Ln8/b;

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    invoke-interface {p1, v0}, Ln8/c;->b(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x1

    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    iput-object p1, p0, Lr8/b;->p:Ln8/f;

    .line 26
    .line 27
    iput-boolean v1, p0, Lr8/b;->s:Z

    .line 28
    .line 29
    iget-object p1, p0, Lr8/b;->j:Lg8/c;

    .line 30
    .line 31
    invoke-interface {p1, p0}, Lg8/c;->onSubscribe(Li8/b;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lr8/b;->a()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    const/4 v1, 0x2

    .line 39
    if-ne v0, v1, :cond_1

    .line 40
    .line 41
    iput-object p1, p0, Lr8/b;->p:Ln8/f;

    .line 42
    .line 43
    iget-object p1, p0, Lr8/b;->j:Lg8/c;

    .line 44
    .line 45
    invoke-interface {p1, p0}, Lg8/c;->onSubscribe(Li8/b;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    new-instance p1, Lu8/d;

    .line 50
    .line 51
    iget v0, p0, Lr8/b;->o:I

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lu8/d;-><init>(I)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lr8/b;->p:Ln8/f;

    .line 57
    .line 58
    iget-object p1, p0, Lr8/b;->j:Lg8/c;

    .line 59
    .line 60
    invoke-interface {p1, p0}, Lg8/c;->onSubscribe(Li8/b;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method
