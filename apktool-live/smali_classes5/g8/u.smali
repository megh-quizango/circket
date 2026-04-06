.class public final Lg8/u;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:Ljava/lang/Runnable;

.field public final k:Ll8/g;

.field public final l:J

.field public m:J

.field public n:J

.field public o:J

.field public final synthetic p:Lg8/v$a;


# direct methods
.method public constructor <init>(Lg8/v$a;JLjava/lang/Runnable;JLl8/g;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg8/u;->p:Lg8/v$a;

    .line 5
    .line 6
    iput-object p4, p0, Lg8/u;->j:Ljava/lang/Runnable;

    .line 7
    .line 8
    iput-object p7, p0, Lg8/u;->k:Ll8/g;

    .line 9
    .line 10
    iput-wide p8, p0, Lg8/u;->l:J

    .line 11
    .line 12
    iput-wide p5, p0, Lg8/u;->n:J

    .line 13
    .line 14
    iput-wide p2, p0, Lg8/u;->o:J

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    iget-object v0, p0, Lg8/u;->j:Ljava/lang/Runnable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lg8/u;->k:Ll8/g;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Li8/b;

    .line 13
    .line 14
    invoke-static {v1}, Ll8/c;->b(Li8/b;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    sget-object v1, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 21
    .line 22
    iget-object v2, p0, Lg8/u;->p:Lg8/v$a;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {v1}, Lg8/v;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v3

    .line 31
    sget-wide v5, Lg8/v;->b:J

    .line 32
    .line 33
    add-long v7, v3, v5

    .line 34
    .line 35
    iget-wide v9, p0, Lg8/u;->n:J

    .line 36
    .line 37
    cmp-long v7, v7, v9

    .line 38
    .line 39
    const-wide/16 v11, 0x1

    .line 40
    .line 41
    iget-wide v13, p0, Lg8/u;->l:J

    .line 42
    .line 43
    if-ltz v7, :cond_1

    .line 44
    .line 45
    add-long/2addr v9, v13

    .line 46
    add-long/2addr v9, v5

    .line 47
    cmp-long v5, v3, v9

    .line 48
    .line 49
    if-ltz v5, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-wide v5, p0, Lg8/u;->o:J

    .line 53
    .line 54
    iget-wide v7, p0, Lg8/u;->m:J

    .line 55
    .line 56
    add-long/2addr v7, v11

    .line 57
    iput-wide v7, p0, Lg8/u;->m:J

    .line 58
    .line 59
    mul-long/2addr v7, v13

    .line 60
    add-long/2addr v7, v5

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    :goto_0
    add-long v7, v3, v13

    .line 63
    .line 64
    iget-wide v5, p0, Lg8/u;->m:J

    .line 65
    .line 66
    add-long/2addr v5, v11

    .line 67
    iput-wide v5, p0, Lg8/u;->m:J

    .line 68
    .line 69
    mul-long/2addr v13, v5

    .line 70
    sub-long v5, v7, v13

    .line 71
    .line 72
    iput-wide v5, p0, Lg8/u;->o:J

    .line 73
    .line 74
    :goto_1
    iput-wide v3, p0, Lg8/u;->n:J

    .line 75
    .line 76
    sub-long/2addr v7, v3

    .line 77
    invoke-virtual {v2, p0, v7, v8, v1}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v0, v1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 82
    .line 83
    .line 84
    :cond_2
    return-void
.end method
