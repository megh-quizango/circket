.class public final Ll0/m;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ll0/i;
.implements Ljava/lang/Runnable;
.implements Ljava/lang/Comparable;
.implements Lg1/e;


# static fields
.field public static final Q:Lj0/i;


# instance fields
.field public A:J

.field public B:Ljava/lang/Object;

.field public C:Lcom/bumptech/glide/h;

.field public D:Ljava/util/function/Supplier;

.field public E:Ljava/lang/Thread;

.field public F:Lj0/g;

.field public G:Lj0/g;

.field public H:Ljava/lang/Object;

.field public I:Lj0/a;

.field public J:Lcom/bumptech/glide/load/data/e;

.field public volatile K:Ll0/j;

.field public volatile L:Z

.field public volatile M:Z

.field public N:Z

.field public O:I

.field public P:I

.field public final j:Ll0/k;

.field public final k:Ljava/util/ArrayList;

.field public final l:Lg1/h;

.field public final m:Lf1/i;

.field public final n:Landroidx/core/util/Pools$Pool;

.field public final o:Ll0/h;

.field public final p:Ll0/l;

.field public q:Lcom/bumptech/glide/f;

.field public r:Lj0/g;

.field public s:Lcom/bumptech/glide/i;

.field public t:Ll0/a0;

.field public u:I

.field public v:I

.field public w:Ll0/p;

.field public x:Lj0/j;

.field public y:Ll0/y;

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lj0/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, Lj0/i;->e:Lb4/c;

    .line 5
    .line 6
    const-string v3, "glide_thread_priority_override"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lj0/i;-><init>(Ljava/lang/String;Ljava/lang/Object;Lj0/h;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Ll0/m;->Q:Lj0/i;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lf1/i;Lg1/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ll0/k;

    .line 5
    .line 6
    invoke-direct {v0}, Ll0/k;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ll0/m;->j:Ll0/k;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Ll0/m;->k:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Lg1/h;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Ll0/m;->l:Lg1/h;

    .line 24
    .line 25
    new-instance v0, Ll0/h;

    .line 26
    .line 27
    invoke-direct {v0}, Ll0/h;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Ll0/m;->o:Ll0/h;

    .line 31
    .line 32
    new-instance v0, Ll0/l;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Ll0/m;->p:Ll0/l;

    .line 38
    .line 39
    iput-object p1, p0, Ll0/m;->m:Lf1/i;

    .line 40
    .line 41
    iput-object p2, p0, Ll0/m;->n:Landroidx/core/util/Pools$Pool;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final a(Lj0/g;Ljava/lang/Exception;Lcom/bumptech/glide/load/data/e;Lj0/a;)V
    .locals 2

    .line 1
    invoke-interface {p3}, Lcom/bumptech/glide/load/data/e;->b()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ll0/e0;

    .line 5
    .line 6
    const-string v1, "Fetching data failed"

    .line 7
    .line 8
    invoke-direct {v0, v1, p2}, Ll0/e0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p3}, Lcom/bumptech/glide/load/data/e;->a()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p1, v0, Ll0/e0;->k:Lj0/g;

    .line 16
    .line 17
    iput-object p4, v0, Ll0/e0;->l:Lj0/a;

    .line 18
    .line 19
    iput-object p2, v0, Ll0/e0;->m:Ljava/lang/Class;

    .line 20
    .line 21
    iget-object p1, p0, Ll0/m;->k:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object p2, p0, Ll0/m;->E:Ljava/lang/Thread;

    .line 31
    .line 32
    if-eq p1, p2, :cond_0

    .line 33
    .line 34
    const/4 p1, 0x2

    .line 35
    invoke-virtual {p0, p1}, Ll0/m;->l(I)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    invoke-virtual {p0}, Ll0/m;->n()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final b()Lg1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ll0/m;->l:Lg1/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c(Lj0/g;Ljava/lang/Object;Lcom/bumptech/glide/load/data/e;Lj0/a;Lj0/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll0/m;->F:Lj0/g;

    .line 2
    .line 3
    iput-object p2, p0, Ll0/m;->H:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Ll0/m;->J:Lcom/bumptech/glide/load/data/e;

    .line 6
    .line 7
    iput-object p4, p0, Ll0/m;->I:Lj0/a;

    .line 8
    .line 9
    iput-object p5, p0, Ll0/m;->G:Lj0/g;

    .line 10
    .line 11
    iget-object p2, p0, Ll0/m;->j:Ll0/k;

    .line 12
    .line 13
    invoke-virtual {p2}, Ll0/k;->a()Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-eq p1, p2, :cond_0

    .line 23
    .line 24
    const/4 p3, 0x1

    .line 25
    :cond_0
    iput-boolean p3, p0, Ll0/m;->N:Z

    .line 26
    .line 27
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object p2, p0, Ll0/m;->E:Ljava/lang/Thread;

    .line 32
    .line 33
    if-eq p1, p2, :cond_1

    .line 34
    .line 35
    const/4 p1, 0x3

    .line 36
    invoke-virtual {p0, p1}, Ll0/m;->l(I)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-virtual {p0}, Ll0/m;->f()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final compareTo(Ljava/lang/Object;)I
    .locals 2

    .line 1
    check-cast p1, Ll0/m;

    .line 2
    .line 3
    iget-object v0, p0, Ll0/m;->s:Lcom/bumptech/glide/i;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p1, Ll0/m;->s:Lcom/bumptech/glide/i;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget v0, p0, Ll0/m;->z:I

    .line 19
    .line 20
    iget p1, p1, Ll0/m;->z:I

    .line 21
    .line 22
    sub-int/2addr v0, p1

    .line 23
    :cond_0
    return v0
.end method

.method public final d(Lcom/bumptech/glide/load/data/e;Ljava/lang/Object;Lj0/a;)Ll0/i0;
    .locals 5

    .line 1
    const-string v0, "Decoded result "

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    invoke-interface {p1}, Lcom/bumptech/glide/load/data/e;->b()V

    .line 7
    .line 8
    .line 9
    return-object v1

    .line 10
    :cond_0
    :try_start_0
    sget v2, Lf1/k;->b:I

    .line 11
    .line 12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {p0, p2, p3}, Ll0/m;->e(Ljava/lang/Object;Lj0/a;)Ll0/i0;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const-string p3, "DecodeJob"

    .line 21
    .line 22
    const/4 v4, 0x2

    .line 23
    invoke-static {p3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_1

    .line 28
    .line 29
    new-instance p3, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    invoke-virtual {p0, v2, v3, p3, v1}, Ll0/m;->i(JLjava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p2

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_0
    invoke-interface {p1}, Lcom/bumptech/glide/load/data/e;->b()V

    .line 48
    .line 49
    .line 50
    return-object p2

    .line 51
    :goto_1
    invoke-interface {p1}, Lcom/bumptech/glide/load/data/e;->b()V

    .line 52
    .line 53
    .line 54
    throw p2
.end method

.method public final e(Ljava/lang/Object;Lj0/a;)Ll0/i0;
    .locals 8

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Ll0/m;->j:Ll0/k;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ll0/k;->c(Ljava/lang/Class;)Ll0/g0;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v0, p0, Ll0/m;->x:Lj0/j;

    .line 12
    .line 13
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v4, 0x1a

    .line 16
    .line 17
    if-ge v3, v4, :cond_1

    .line 18
    .line 19
    :cond_0
    :goto_0
    move-object v7, v0

    .line 20
    goto :goto_3

    .line 21
    :cond_1
    sget-object v3, Lj0/a;->m:Lj0/a;

    .line 22
    .line 23
    if-eq p2, v3, :cond_3

    .line 24
    .line 25
    iget-boolean v1, v1, Ll0/k;->r:Z

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    const/4 v1, 0x0

    .line 31
    goto :goto_2

    .line 32
    :cond_3
    :goto_1
    const/4 v1, 0x1

    .line 33
    :goto_2
    sget-object v3, Ls0/s;->i:Lj0/i;

    .line 34
    .line 35
    invoke-virtual {v0, v3}, Lj0/j;->c(Lj0/i;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Ljava/lang/Boolean;

    .line 40
    .line 41
    if-eqz v4, :cond_4

    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_0

    .line 48
    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_4
    new-instance v0, Lj0/j;

    .line 53
    .line 54
    invoke-direct {v0}, Lj0/j;-><init>()V

    .line 55
    .line 56
    .line 57
    iget-object v4, p0, Ll0/m;->x:Lj0/j;

    .line 58
    .line 59
    iget-object v4, v4, Lj0/j;->b:Lf1/d;

    .line 60
    .line 61
    iget-object v5, v0, Lj0/j;->b:Lf1/d;

    .line 62
    .line 63
    invoke-virtual {v5, v4}, Lf1/d;->putAll(Landroidx/collection/SimpleArrayMap;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v5, v3, v1}, Lf1/d;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :goto_3
    iget-object v0, p0, Ll0/m;->q:Lcom/bumptech/glide/f;

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/bumptech/glide/f;->a()Lcom/bumptech/glide/j;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/j;->g(Ljava/lang/Object;)Lcom/bumptech/glide/load/data/g;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    :try_start_0
    iget v3, p0, Ll0/m;->u:I

    .line 85
    .line 86
    iget v4, p0, Ll0/m;->v:I

    .line 87
    .line 88
    new-instance v6, Ld0/c;

    .line 89
    .line 90
    const/16 p1, 0x8

    .line 91
    .line 92
    const/4 v0, 0x0

    .line 93
    invoke-direct {v6, p1, p0, v0, p2}, Ld0/c;-><init>(ILjava/lang/Object;ZLjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual/range {v2 .. v7}, Ll0/g0;->a(IILcom/bumptech/glide/load/data/g;Ld0/c;Lj0/j;)Ll0/i0;

    .line 97
    .line 98
    .line 99
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    invoke-interface {v5}, Lcom/bumptech/glide/load/data/g;->b()V

    .line 101
    .line 102
    .line 103
    return-object p1

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    move-object p1, v0

    .line 106
    invoke-interface {v5}, Lcom/bumptech/glide/load/data/g;->b()V

    .line 107
    .line 108
    .line 109
    throw p1
.end method

.method public final f()V
    .locals 13

    .line 1
    const-string v0, "DecodeJob"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v0, "Retrieved data"

    .line 11
    .line 12
    iget-wide v2, p0, Ll0/m;->A:J

    .line 13
    .line 14
    new-instance v4, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v5, "data: "

    .line 17
    .line 18
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v5, p0, Ll0/m;->H:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v5, ", cache key: "

    .line 27
    .line 28
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v5, p0, Ll0/m;->F:Lj0/g;

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v5, ", fetcher: "

    .line 37
    .line 38
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v5, p0, Ll0/m;->J:Lcom/bumptech/glide/load/data/e;

    .line 42
    .line 43
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {p0, v2, v3, v0, v4}, Ll0/m;->i(JLjava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    iget-object v0, p0, Ll0/m;->C:Lcom/bumptech/glide/h;

    .line 54
    .line 55
    const-class v2, Lcom/bumptech/glide/e$b;

    .line 56
    .line 57
    iget-object v0, v0, Lcom/bumptech/glide/h;->a:Ljava/util/Map;

    .line 58
    .line 59
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    const/4 v2, 0x0

    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    iget-object v0, p0, Ll0/m;->D:Ljava/util/function/Supplier;

    .line 67
    .line 68
    if-eqz v0, :cond_1

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    :try_start_0
    invoke-static {}, Landroid/os/Process;->myTid()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    iget-object v3, p0, Ll0/m;->D:Ljava/util/function/Supplier;

    .line 81
    .line 82
    invoke-interface {v3}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-static {v0, v3}, Landroid/os/Process;->setThreadPriority(II)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :catch_0
    move-exception v0

    .line 97
    goto :goto_0

    .line 98
    :catch_1
    move-exception v0

    .line 99
    :goto_0
    iput-object v2, p0, Ll0/m;->D:Ljava/util/function/Supplier;

    .line 100
    .line 101
    const-string v3, "DecodeJob"

    .line 102
    .line 103
    invoke-static {v3, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_1

    .line 108
    .line 109
    const-string v1, "DecodeJob"

    .line 110
    .line 111
    const-string v3, "Failed to set thread priority; using default priority for any subsequent jobs."

    .line 112
    .line 113
    invoke-static {v1, v3, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 114
    .line 115
    .line 116
    :cond_1
    :goto_1
    :try_start_1
    iget-object v0, p0, Ll0/m;->J:Lcom/bumptech/glide/load/data/e;

    .line 117
    .line 118
    iget-object v1, p0, Ll0/m;->H:Ljava/lang/Object;

    .line 119
    .line 120
    iget-object v3, p0, Ll0/m;->I:Lj0/a;

    .line 121
    .line 122
    invoke-virtual {p0, v0, v1, v3}, Ll0/m;->d(Lcom/bumptech/glide/load/data/e;Ljava/lang/Object;Lj0/a;)Ll0/i0;

    .line 123
    .line 124
    .line 125
    move-result-object v0
    :try_end_1
    .catch Ll0/e0; {:try_start_1 .. :try_end_1} :catch_2

    .line 126
    goto :goto_2

    .line 127
    :catch_2
    move-exception v0

    .line 128
    iget-object v1, p0, Ll0/m;->G:Lj0/g;

    .line 129
    .line 130
    iget-object v3, p0, Ll0/m;->I:Lj0/a;

    .line 131
    .line 132
    iput-object v1, v0, Ll0/e0;->k:Lj0/g;

    .line 133
    .line 134
    iput-object v3, v0, Ll0/e0;->l:Lj0/a;

    .line 135
    .line 136
    iput-object v2, v0, Ll0/e0;->m:Ljava/lang/Class;

    .line 137
    .line 138
    iget-object v1, p0, Ll0/m;->k:Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-object v0, v2

    .line 144
    :goto_2
    if-eqz v0, :cond_d

    .line 145
    .line 146
    iget-object v1, p0, Ll0/m;->I:Lj0/a;

    .line 147
    .line 148
    iget-boolean v3, p0, Ll0/m;->N:Z

    .line 149
    .line 150
    instance-of v4, v0, Ll0/f0;

    .line 151
    .line 152
    if-eqz v4, :cond_2

    .line 153
    .line 154
    move-object v4, v0

    .line 155
    check-cast v4, Ll0/f0;

    .line 156
    .line 157
    invoke-interface {v4}, Ll0/f0;->initialize()V

    .line 158
    .line 159
    .line 160
    :cond_2
    iget-object v4, p0, Ll0/m;->o:Ll0/h;

    .line 161
    .line 162
    iget-object v4, v4, Ll0/h;->m:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v4, Ll0/h0;

    .line 165
    .line 166
    const/4 v5, 0x0

    .line 167
    const/4 v6, 0x1

    .line 168
    if-eqz v4, :cond_3

    .line 169
    .line 170
    sget-object v2, Ll0/h0;->n:Lg1/d;

    .line 171
    .line 172
    invoke-virtual {v2}, Lg1/d;->acquire()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    check-cast v2, Ll0/h0;

    .line 177
    .line 178
    iput-boolean v5, v2, Ll0/h0;->m:Z

    .line 179
    .line 180
    iput-boolean v6, v2, Ll0/h0;->l:Z

    .line 181
    .line 182
    iput-object v0, v2, Ll0/h0;->k:Ll0/i0;

    .line 183
    .line 184
    move-object v0, v2

    .line 185
    :cond_3
    iget-object v4, p0, Ll0/m;->C:Lcom/bumptech/glide/h;

    .line 186
    .line 187
    const-class v7, Lcom/bumptech/glide/e$b;

    .line 188
    .line 189
    iget-object v4, v4, Lcom/bumptech/glide/h;->a:Ljava/util/Map;

    .line 190
    .line 191
    invoke-interface {v4, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    if-eqz v4, :cond_4

    .line 196
    .line 197
    invoke-virtual {p0}, Ll0/m;->m()V

    .line 198
    .line 199
    .line 200
    :cond_4
    invoke-virtual {p0}, Ll0/m;->p()V

    .line 201
    .line 202
    .line 203
    iget-object v4, p0, Ll0/m;->y:Ll0/y;

    .line 204
    .line 205
    monitor-enter v4

    .line 206
    :try_start_2
    iput-object v0, v4, Ll0/y;->w:Ll0/i0;

    .line 207
    .line 208
    iput-object v1, v4, Ll0/y;->x:Lj0/a;

    .line 209
    .line 210
    iput-boolean v3, v4, Ll0/y;->E:Z

    .line 211
    .line 212
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 213
    monitor-enter v4

    .line 214
    :try_start_3
    iget-object v0, v4, Ll0/y;->k:Lg1/h;

    .line 215
    .line 216
    invoke-virtual {v0}, Lg1/h;->a()V

    .line 217
    .line 218
    .line 219
    iget-boolean v0, v4, Ll0/y;->D:Z

    .line 220
    .line 221
    if-eqz v0, :cond_5

    .line 222
    .line 223
    iget-object v0, v4, Ll0/y;->w:Ll0/i0;

    .line 224
    .line 225
    invoke-interface {v0}, Ll0/i0;->recycle()V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v4}, Ll0/y;->g()V

    .line 229
    .line 230
    .line 231
    monitor-exit v4

    .line 232
    goto :goto_4

    .line 233
    :catchall_0
    move-exception v0

    .line 234
    goto/16 :goto_7

    .line 235
    .line 236
    :cond_5
    iget-object v0, v4, Ll0/y;->j:Ll0/x;

    .line 237
    .line 238
    iget-object v0, v0, Ll0/x;->j:Ljava/util/ArrayList;

    .line 239
    .line 240
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-nez v0, :cond_c

    .line 245
    .line 246
    iget-boolean v0, v4, Ll0/y;->y:Z

    .line 247
    .line 248
    if-nez v0, :cond_b

    .line 249
    .line 250
    iget-object v0, v4, Ll0/y;->n:Lb4/c;

    .line 251
    .line 252
    iget-object v8, v4, Ll0/y;->w:Ll0/i0;

    .line 253
    .line 254
    iget-boolean v9, v4, Ll0/y;->u:Z

    .line 255
    .line 256
    iget-object v11, v4, Ll0/y;->t:Ll0/a0;

    .line 257
    .line 258
    iget-object v12, v4, Ll0/y;->l:Ll0/b0;

    .line 259
    .line 260
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 261
    .line 262
    .line 263
    new-instance v7, Ll0/c0;

    .line 264
    .line 265
    const/4 v10, 0x1

    .line 266
    invoke-direct/range {v7 .. v12}, Ll0/c0;-><init>(Ll0/i0;ZZLj0/g;Ll0/b0;)V

    .line 267
    .line 268
    .line 269
    iput-object v7, v4, Ll0/y;->B:Ll0/c0;

    .line 270
    .line 271
    iput-boolean v6, v4, Ll0/y;->y:Z

    .line 272
    .line 273
    iget-object v0, v4, Ll0/y;->j:Ll0/x;

    .line 274
    .line 275
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    new-instance v1, Ljava/util/ArrayList;

    .line 279
    .line 280
    iget-object v0, v0, Ll0/x;->j:Ljava/util/ArrayList;

    .line 281
    .line 282
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    add-int/2addr v0, v6

    .line 290
    invoke-virtual {v4, v0}, Ll0/y;->e(I)V

    .line 291
    .line 292
    .line 293
    iget-object v0, v4, Ll0/y;->t:Ll0/a0;

    .line 294
    .line 295
    iget-object v3, v4, Ll0/y;->B:Ll0/c0;

    .line 296
    .line 297
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 298
    iget-object v7, v4, Ll0/y;->o:Ll0/z;

    .line 299
    .line 300
    check-cast v7, Ll0/u;

    .line 301
    .line 302
    invoke-virtual {v7, v4, v0, v3}, Ll0/u;->d(Ll0/y;Lj0/g;Ll0/c0;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    move v3, v5

    .line 310
    :goto_3
    if-ge v3, v0, :cond_6

    .line 311
    .line 312
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    add-int/lit8 v3, v3, 0x1

    .line 317
    .line 318
    check-cast v7, Ll0/w;

    .line 319
    .line 320
    iget-object v8, v7, Ll0/w;->b:Ljava/util/concurrent/Executor;

    .line 321
    .line 322
    new-instance v9, Ll0/v;

    .line 323
    .line 324
    iget-object v7, v7, Ll0/w;->a:Lb1/h;

    .line 325
    .line 326
    const/4 v10, 0x1

    .line 327
    invoke-direct {v9, v4, v7, v10}, Ll0/v;-><init>(Ll0/y;Lb1/h;I)V

    .line 328
    .line 329
    .line 330
    invoke-interface {v8, v9}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 331
    .line 332
    .line 333
    goto :goto_3

    .line 334
    :cond_6
    invoke-virtual {v4}, Ll0/y;->d()V

    .line 335
    .line 336
    .line 337
    :goto_4
    const/4 v0, 0x5

    .line 338
    iput v0, p0, Ll0/m;->O:I

    .line 339
    .line 340
    :try_start_4
    iget-object v1, p0, Ll0/m;->o:Ll0/h;

    .line 341
    .line 342
    iget-object v0, v1, Ll0/h;->m:Ljava/lang/Object;

    .line 343
    .line 344
    check-cast v0, Ll0/h0;

    .line 345
    .line 346
    if-eqz v0, :cond_7

    .line 347
    .line 348
    move v5, v6

    .line 349
    :cond_7
    if-eqz v5, :cond_8

    .line 350
    .line 351
    iget-object v0, p0, Ll0/m;->m:Lf1/i;

    .line 352
    .line 353
    iget-object v3, p0, Ll0/m;->x:Lj0/j;

    .line 354
    .line 355
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 356
    .line 357
    .line 358
    :try_start_5
    invoke-virtual {v0}, Lf1/i;->a()Ln0/b;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    iget-object v4, v1, Ll0/h;->k:Ljava/lang/Object;

    .line 363
    .line 364
    check-cast v4, Lj0/g;

    .line 365
    .line 366
    new-instance v5, Ll0/h;

    .line 367
    .line 368
    iget-object v7, v1, Ll0/h;->l:Ljava/lang/Object;

    .line 369
    .line 370
    check-cast v7, Lj0/m;

    .line 371
    .line 372
    iget-object v8, v1, Ll0/h;->m:Ljava/lang/Object;

    .line 373
    .line 374
    check-cast v8, Ll0/h0;

    .line 375
    .line 376
    const/4 v9, 0x0

    .line 377
    invoke-direct {v5, v7, v8, v3, v9}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 378
    .line 379
    .line 380
    invoke-interface {v0, v4, v5}, Ln0/b;->b(Lj0/g;Ll0/h;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 381
    .line 382
    .line 383
    :try_start_6
    iget-object v0, v1, Ll0/h;->m:Ljava/lang/Object;

    .line 384
    .line 385
    check-cast v0, Ll0/h0;

    .line 386
    .line 387
    invoke-virtual {v0}, Ll0/h0;->c()V

    .line 388
    .line 389
    .line 390
    goto :goto_5

    .line 391
    :catchall_1
    move-exception v0

    .line 392
    iget-object v1, v1, Ll0/h;->m:Ljava/lang/Object;

    .line 393
    .line 394
    check-cast v1, Ll0/h0;

    .line 395
    .line 396
    invoke-virtual {v1}, Ll0/h0;->c()V

    .line 397
    .line 398
    .line 399
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 400
    :catchall_2
    move-exception v0

    .line 401
    goto :goto_6

    .line 402
    :cond_8
    :goto_5
    if-eqz v2, :cond_9

    .line 403
    .line 404
    invoke-virtual {v2}, Ll0/h0;->c()V

    .line 405
    .line 406
    .line 407
    :cond_9
    iget-object v1, p0, Ll0/m;->p:Ll0/l;

    .line 408
    .line 409
    monitor-enter v1

    .line 410
    :try_start_7
    iput-boolean v6, v1, Ll0/l;->b:Z

    .line 411
    .line 412
    invoke-virtual {v1}, Ll0/l;->a()Z

    .line 413
    .line 414
    .line 415
    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 416
    monitor-exit v1

    .line 417
    if-eqz v0, :cond_e

    .line 418
    .line 419
    invoke-virtual {p0}, Ll0/m;->k()V

    .line 420
    .line 421
    .line 422
    goto :goto_8

    .line 423
    :catchall_3
    move-exception v0

    .line 424
    :try_start_8
    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 425
    throw v0

    .line 426
    :goto_6
    if-eqz v2, :cond_a

    .line 427
    .line 428
    invoke-virtual {v2}, Ll0/h0;->c()V

    .line 429
    .line 430
    .line 431
    :cond_a
    throw v0

    .line 432
    :cond_b
    :try_start_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 433
    .line 434
    const-string v1, "Already have resource"

    .line 435
    .line 436
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    throw v0

    .line 440
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 441
    .line 442
    const-string v1, "Received a resource without any callbacks to notify"

    .line 443
    .line 444
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    throw v0

    .line 448
    :goto_7
    monitor-exit v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 449
    throw v0

    .line 450
    :catchall_4
    move-exception v0

    .line 451
    :try_start_a
    monitor-exit v4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 452
    throw v0

    .line 453
    :cond_d
    invoke-virtual {p0}, Ll0/m;->n()V

    .line 454
    .line 455
    .line 456
    :cond_e
    :goto_8
    return-void
.end method

.method public final g()Ll0/j;
    .locals 3

    .line 1
    iget v0, p0, Ll0/m;->O:I

    .line 2
    .line 3
    invoke-static {v0}, Lr/v;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Ll0/m;->j:Ll0/k;

    .line 9
    .line 10
    if-eq v0, v1, :cond_3

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x5

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    return-object v0

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    iget v1, p0, Ll0/m;->O:I

    .line 26
    .line 27
    invoke-static {v1}, Lcom/google/android/gms/ads/internal/client/a;->y(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, "Unrecognized stage: "

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :cond_1
    new-instance v0, Ll0/l0;

    .line 42
    .line 43
    invoke-direct {v0, v2, p0}, Ll0/l0;-><init>(Ll0/k;Ll0/m;)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_2
    new-instance v0, Ll0/f;

    .line 48
    .line 49
    invoke-virtual {v2}, Ll0/k;->a()Ljava/util/ArrayList;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-direct {v0, v1, v2, p0}, Ll0/f;-><init>(Ljava/util/List;Ll0/k;Ll0/i;)V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_3
    new-instance v0, Ll0/j0;

    .line 58
    .line 59
    invoke-direct {v0, v2, p0}, Ll0/j0;-><init>(Ll0/k;Ll0/m;)V

    .line 60
    .line 61
    .line 62
    return-object v0
.end method

.method public final h(I)I
    .locals 4

    .line 1
    invoke-static {p1}, Lr/v;->a(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x3

    .line 10
    if-eq v0, v2, :cond_3

    .line 11
    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    if-eq v0, v3, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/google/android/gms/ads/internal/client/a;->y(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v1, "Unrecognized stage: "

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0

    .line 36
    :cond_1
    :goto_0
    const/4 p1, 0x6

    .line 37
    return p1

    .line 38
    :cond_2
    const/4 p1, 0x4

    .line 39
    return p1

    .line 40
    :cond_3
    iget-object p1, p0, Ll0/m;->w:Ll0/p;

    .line 41
    .line 42
    invoke-virtual {p1}, Ll0/p;->a()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    return v3

    .line 49
    :cond_4
    invoke-virtual {p0, v3}, Ll0/m;->h(I)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    return p1

    .line 54
    :cond_5
    iget-object p1, p0, Ll0/m;->w:Ll0/p;

    .line 55
    .line 56
    invoke-virtual {p1}, Ll0/p;->b()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_6

    .line 61
    .line 62
    return v1

    .line 63
    :cond_6
    invoke-virtual {p0, v1}, Ll0/m;->h(I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    return p1
.end method

.method public final i(JLjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, " in "

    .line 2
    .line 3
    invoke-static {p3, v0}, La5/a;->t(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-static {p1, p2}, Lf1/k;->a(J)D

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, ", load key: "

    .line 15
    .line 16
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Ll0/m;->t:Ll0/a0;

    .line 20
    .line 21
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    if-eqz p4, :cond_0

    .line 25
    .line 26
    const-string p1, ", "

    .line 27
    .line 28
    invoke-virtual {p1, p4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string p1, ""

    .line 34
    .line 35
    :goto_0
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p1, ", thread: "

    .line 39
    .line 40
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const-string p2, "DecodeJob"

    .line 59
    .line 60
    invoke-static {p2, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final j()V
    .locals 9

    .line 1
    iget-object v0, p0, Ll0/m;->C:Lcom/bumptech/glide/h;

    .line 2
    .line 3
    const-class v1, Lcom/bumptech/glide/e$b;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/bumptech/glide/h;->a:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Ll0/m;->m()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Ll0/m;->p()V

    .line 17
    .line 18
    .line 19
    new-instance v0, Ll0/e0;

    .line 20
    .line 21
    const-string v1, "Failed to load resource"

    .line 22
    .line 23
    new-instance v2, Ljava/util/ArrayList;

    .line 24
    .line 25
    iget-object v3, p0, Ll0/m;->k:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Ll0/e0;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Ll0/m;->y:Ll0/y;

    .line 34
    .line 35
    monitor-enter v1

    .line 36
    :try_start_0
    iput-object v0, v1, Ll0/y;->z:Ll0/e0;

    .line 37
    .line 38
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 39
    monitor-enter v1

    .line 40
    :try_start_1
    iget-object v0, v1, Ll0/y;->k:Lg1/h;

    .line 41
    .line 42
    invoke-virtual {v0}, Lg1/h;->a()V

    .line 43
    .line 44
    .line 45
    iget-boolean v0, v1, Ll0/y;->D:Z

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-virtual {v1}, Ll0/y;->g()V

    .line 51
    .line 52
    .line 53
    monitor-exit v1

    .line 54
    goto :goto_1

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    goto :goto_2

    .line 57
    :cond_1
    iget-object v0, v1, Ll0/y;->j:Ll0/x;

    .line 58
    .line 59
    iget-object v0, v0, Ll0/x;->j:Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_5

    .line 66
    .line 67
    iget-boolean v0, v1, Ll0/y;->A:Z

    .line 68
    .line 69
    if-nez v0, :cond_4

    .line 70
    .line 71
    iput-boolean v2, v1, Ll0/y;->A:Z

    .line 72
    .line 73
    iget-object v0, v1, Ll0/y;->t:Ll0/a0;

    .line 74
    .line 75
    iget-object v3, v1, Ll0/y;->j:Ll0/x;

    .line 76
    .line 77
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    new-instance v4, Ljava/util/ArrayList;

    .line 81
    .line 82
    iget-object v3, v3, Ll0/x;->j:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    add-int/2addr v3, v2

    .line 92
    invoke-virtual {v1, v3}, Ll0/y;->e(I)V

    .line 93
    .line 94
    .line 95
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    iget-object v3, v1, Ll0/y;->o:Ll0/z;

    .line 97
    .line 98
    const/4 v5, 0x0

    .line 99
    check-cast v3, Ll0/u;

    .line 100
    .line 101
    invoke-virtual {v3, v1, v0, v5}, Ll0/u;->d(Ll0/y;Lj0/g;Ll0/c0;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    const/4 v3, 0x0

    .line 109
    :goto_0
    if-ge v3, v0, :cond_2

    .line 110
    .line 111
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    add-int/lit8 v3, v3, 0x1

    .line 116
    .line 117
    check-cast v5, Ll0/w;

    .line 118
    .line 119
    iget-object v6, v5, Ll0/w;->b:Ljava/util/concurrent/Executor;

    .line 120
    .line 121
    new-instance v7, Ll0/v;

    .line 122
    .line 123
    iget-object v5, v5, Ll0/w;->a:Lb1/h;

    .line 124
    .line 125
    const/4 v8, 0x0

    .line 126
    invoke-direct {v7, v1, v5, v8}, Ll0/v;-><init>(Ll0/y;Lb1/h;I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v6, v7}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_2
    invoke-virtual {v1}, Ll0/y;->d()V

    .line 134
    .line 135
    .line 136
    :goto_1
    iget-object v0, p0, Ll0/m;->p:Ll0/l;

    .line 137
    .line 138
    monitor-enter v0

    .line 139
    :try_start_2
    iput-boolean v2, v0, Ll0/l;->c:Z

    .line 140
    .line 141
    invoke-virtual {v0}, Ll0/l;->a()Z

    .line 142
    .line 143
    .line 144
    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 145
    monitor-exit v0

    .line 146
    if-eqz v1, :cond_3

    .line 147
    .line 148
    invoke-virtual {p0}, Ll0/m;->k()V

    .line 149
    .line 150
    .line 151
    :cond_3
    return-void

    .line 152
    :catchall_1
    move-exception v1

    .line 153
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 154
    throw v1

    .line 155
    :cond_4
    :try_start_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 156
    .line 157
    const-string v2, "Already failed once"

    .line 158
    .line 159
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw v0

    .line 163
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 164
    .line 165
    const-string v2, "Received an exception without any callbacks to notify"

    .line 166
    .line 167
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw v0

    .line 171
    :goto_2
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 172
    throw v0

    .line 173
    :catchall_2
    move-exception v0

    .line 174
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 175
    throw v0
.end method

.method public final k()V
    .locals 5

    .line 1
    iget-object v0, p0, Ll0/m;->p:Ll0/l;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    iput-boolean v1, v0, Ll0/l;->b:Z

    .line 6
    .line 7
    iput-boolean v1, v0, Ll0/l;->a:Z

    .line 8
    .line 9
    iput-boolean v1, v0, Ll0/l;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    iget-object v0, p0, Ll0/m;->o:Ll0/h;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    iput-object v2, v0, Ll0/h;->k:Ljava/lang/Object;

    .line 16
    .line 17
    iput-object v2, v0, Ll0/h;->l:Ljava/lang/Object;

    .line 18
    .line 19
    iput-object v2, v0, Ll0/h;->m:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v0, p0, Ll0/m;->j:Ll0/k;

    .line 22
    .line 23
    iput-object v2, v0, Ll0/k;->c:Lcom/bumptech/glide/f;

    .line 24
    .line 25
    iput-object v2, v0, Ll0/k;->d:Ljava/lang/Object;

    .line 26
    .line 27
    iput-object v2, v0, Ll0/k;->n:Lj0/g;

    .line 28
    .line 29
    iput-object v2, v0, Ll0/k;->g:Ljava/lang/Class;

    .line 30
    .line 31
    iput-object v2, v0, Ll0/k;->k:Ljava/lang/Class;

    .line 32
    .line 33
    iput-object v2, v0, Ll0/k;->i:Lj0/j;

    .line 34
    .line 35
    iput-object v2, v0, Ll0/k;->o:Lcom/bumptech/glide/i;

    .line 36
    .line 37
    iput-object v2, v0, Ll0/k;->j:Ljava/util/Map;

    .line 38
    .line 39
    iput-object v2, v0, Ll0/k;->p:Ll0/p;

    .line 40
    .line 41
    iget-object v3, v0, Ll0/k;->a:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 44
    .line 45
    .line 46
    iput-boolean v1, v0, Ll0/k;->l:Z

    .line 47
    .line 48
    iget-object v3, v0, Ll0/k;->b:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 51
    .line 52
    .line 53
    iput-boolean v1, v0, Ll0/k;->m:Z

    .line 54
    .line 55
    iput-boolean v1, p0, Ll0/m;->L:Z

    .line 56
    .line 57
    iput-object v2, p0, Ll0/m;->q:Lcom/bumptech/glide/f;

    .line 58
    .line 59
    iput-object v2, p0, Ll0/m;->r:Lj0/g;

    .line 60
    .line 61
    iput-object v2, p0, Ll0/m;->x:Lj0/j;

    .line 62
    .line 63
    iput-object v2, p0, Ll0/m;->s:Lcom/bumptech/glide/i;

    .line 64
    .line 65
    iput-object v2, p0, Ll0/m;->t:Ll0/a0;

    .line 66
    .line 67
    iput-object v2, p0, Ll0/m;->y:Ll0/y;

    .line 68
    .line 69
    iput v1, p0, Ll0/m;->O:I

    .line 70
    .line 71
    iput-object v2, p0, Ll0/m;->K:Ll0/j;

    .line 72
    .line 73
    iput-object v2, p0, Ll0/m;->E:Ljava/lang/Thread;

    .line 74
    .line 75
    iput-object v2, p0, Ll0/m;->F:Lj0/g;

    .line 76
    .line 77
    iput-object v2, p0, Ll0/m;->H:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object v2, p0, Ll0/m;->I:Lj0/a;

    .line 80
    .line 81
    iput-object v2, p0, Ll0/m;->J:Lcom/bumptech/glide/load/data/e;

    .line 82
    .line 83
    const-wide/16 v3, 0x0

    .line 84
    .line 85
    iput-wide v3, p0, Ll0/m;->A:J

    .line 86
    .line 87
    iput-boolean v1, p0, Ll0/m;->M:Z

    .line 88
    .line 89
    iput-object v2, p0, Ll0/m;->B:Ljava/lang/Object;

    .line 90
    .line 91
    iget-object v0, p0, Ll0/m;->k:Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Ll0/m;->n:Landroidx/core/util/Pools$Pool;

    .line 97
    .line 98
    invoke-interface {v0, p0}, Landroidx/core/util/Pools$Pool;->release(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :catchall_0
    move-exception v1

    .line 103
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 104
    throw v1
.end method

.method public final l(I)V
    .locals 1

    .line 1
    iput p1, p0, Ll0/m;->P:I

    .line 2
    .line 3
    iget-object p1, p0, Ll0/m;->y:Ll0/y;

    .line 4
    .line 5
    iget-boolean v0, p1, Ll0/y;->v:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, Ll0/y;->r:Lo0/e;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p1, Ll0/y;->q:Lo0/e;

    .line 13
    .line 14
    :goto_0
    invoke-virtual {p1, p0}, Lo0/e;->execute(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final m()V
    .locals 3

    .line 1
    iget-object v0, p0, Ll0/m;->C:Lcom/bumptech/glide/h;

    .line 2
    .line 3
    const-class v1, Lcom/bumptech/glide/e$b;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/bumptech/glide/h;->a:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Ll0/m;->D:Ljava/util/function/Supplier;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    :try_start_0
    invoke-static {}, Landroid/os/Process;->myTid()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/16 v1, 0x9

    .line 28
    .line 29
    invoke-static {v0, v1}, Landroid/os/Process;->setThreadPriority(II)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catch_0
    move-exception v0

    .line 34
    goto :goto_0

    .line 35
    :catch_1
    move-exception v0

    .line 36
    :goto_0
    const/4 v1, 0x0

    .line 37
    iput-object v1, p0, Ll0/m;->D:Ljava/util/function/Supplier;

    .line 38
    .line 39
    const/4 v1, 0x2

    .line 40
    const-string v2, "DecodeJob"

    .line 41
    .line 42
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    const-string v1, "Failed to set thread priority; using default priority for any subsequent jobs."

    .line 49
    .line 50
    invoke-static {v2, v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void

    .line 54
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v1, "OverrideGlideThreadPriority experiment is not enabled."

    .line 57
    .line 58
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0
.end method

.method public final n()V
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Ll0/m;->E:Ljava/lang/Thread;

    .line 6
    .line 7
    sget v0, Lf1/k;->b:I

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Ll0/m;->A:J

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :cond_0
    iget-boolean v1, p0, Ll0/m;->M:Z

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Ll0/m;->K:Ll0/j;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Ll0/m;->K:Ll0/j;

    .line 25
    .line 26
    invoke-interface {v0}, Ll0/j;->b()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    iget v1, p0, Ll0/m;->O:I

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Ll0/m;->h(I)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    iput v1, p0, Ll0/m;->O:I

    .line 39
    .line 40
    invoke-virtual {p0}, Ll0/m;->g()Ll0/j;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, p0, Ll0/m;->K:Ll0/j;

    .line 45
    .line 46
    iget v1, p0, Ll0/m;->O:I

    .line 47
    .line 48
    const/4 v2, 0x4

    .line 49
    if-ne v1, v2, :cond_0

    .line 50
    .line 51
    const/4 v0, 0x2

    .line 52
    invoke-virtual {p0, v0}, Ll0/m;->l(I)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    iget v1, p0, Ll0/m;->O:I

    .line 57
    .line 58
    const/4 v2, 0x6

    .line 59
    if-eq v1, v2, :cond_2

    .line 60
    .line 61
    iget-boolean v1, p0, Ll0/m;->M:Z

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    :cond_2
    if-nez v0, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0}, Ll0/m;->j()V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public final o()V
    .locals 3

    .line 1
    iget v0, p0, Ll0/m;->P:I

    .line 2
    .line 3
    invoke-static {v0}, Lr/v;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_5

    .line 9
    .line 10
    if-eq v0, v1, :cond_4

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Ll0/m;->f()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    iget v1, p0, Ll0/m;->P:I

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-eq v1, v2, :cond_3

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    if-eq v1, v2, :cond_2

    .line 28
    .line 29
    const/4 v2, 0x3

    .line 30
    if-eq v1, v2, :cond_1

    .line 31
    .line 32
    const-string v1, "null"

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const-string v1, "DECODE_DATA"

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const-string v1, "SWITCH_TO_SOURCE_SERVICE"

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    const-string v1, "INITIALIZE"

    .line 42
    .line 43
    :goto_0
    const-string v2, "Unrecognized run reason: "

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0

    .line 53
    :cond_4
    invoke-virtual {p0}, Ll0/m;->n()V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_5
    invoke-virtual {p0, v1}, Ll0/m;->h(I)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iput v0, p0, Ll0/m;->O:I

    .line 62
    .line 63
    invoke-virtual {p0}, Ll0/m;->g()Ll0/j;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Ll0/m;->K:Ll0/j;

    .line 68
    .line 69
    invoke-virtual {p0}, Ll0/m;->n()V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final p()V
    .locals 3

    .line 1
    iget-object v0, p0, Ll0/m;->l:Lg1/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lg1/h;->a()V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ll0/m;->L:Z

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Ll0/m;->k:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Ll0/m;->k:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/vector/a;->g(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Throwable;

    .line 28
    .line 29
    :goto_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string v2, "Already notified"

    .line 32
    .line 33
    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw v1

    .line 37
    :cond_1
    iput-boolean v1, p0, Ll0/m;->L:Z

    .line 38
    .line 39
    return-void
.end method

.method public final run()V
    .locals 5

    .line 1
    const-string v0, "DecodeJob"

    .line 2
    .line 3
    const-string v1, "DecodeJob threw unexpectedly, isCancelled: "

    .line 4
    .line 5
    iget-object v2, p0, Ll0/m;->J:Lcom/bumptech/glide/load/data/e;

    .line 6
    .line 7
    :try_start_0
    iget-boolean v3, p0, Ll0/m;->M:Z

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ll0/m;->j()V
    :try_end_0
    .catch Ll0/e; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v2}, Lcom/bumptech/glide/load/data/e;->b()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v3

    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Ll0/m;->o()V
    :try_end_1
    .catch Ll0/e; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-interface {v2}, Lcom/bumptech/glide/load/data/e;->b()V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void

    .line 33
    :goto_0
    const/4 v4, 0x3

    .line 34
    :try_start_2
    invoke-static {v0, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    new-instance v4, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-boolean v1, p0, Ll0/m;->M:Z

    .line 46
    .line 47
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, ", stage: "

    .line 51
    .line 52
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget v1, p0, Ll0/m;->O:I

    .line 56
    .line 57
    invoke-static {v1}, Lcom/google/android/gms/ads/internal/client/a;->y(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {v0, v1, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :catchall_1
    move-exception v0

    .line 73
    goto :goto_3

    .line 74
    :cond_2
    :goto_1
    iget v0, p0, Ll0/m;->O:I

    .line 75
    .line 76
    const/4 v1, 0x5

    .line 77
    if-eq v0, v1, :cond_3

    .line 78
    .line 79
    iget-object v0, p0, Ll0/m;->k:Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Ll0/m;->j()V

    .line 85
    .line 86
    .line 87
    :cond_3
    iget-boolean v0, p0, Ll0/m;->M:Z

    .line 88
    .line 89
    if-nez v0, :cond_4

    .line 90
    .line 91
    throw v3

    .line 92
    :cond_4
    throw v3

    .line 93
    :goto_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 94
    :goto_3
    if-eqz v2, :cond_5

    .line 95
    .line 96
    invoke-interface {v2}, Lcom/bumptech/glide/load/data/e;->b()V

    .line 97
    .line 98
    .line 99
    :cond_5
    throw v0
.end method
