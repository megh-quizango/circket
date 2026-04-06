.class public final Lv8/b;
.super Lg8/v$a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Ll8/e;

.field public final k:Li8/a;

.field public final l:Ll8/e;

.field public final m:Lv8/d;

.field public volatile n:Z


# direct methods
.method public constructor <init>(Lv8/d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lg8/v$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv8/b;->m:Lv8/d;

    .line 5
    .line 6
    new-instance p1, Ll8/e;

    .line 7
    .line 8
    invoke-direct {p1}, Ll8/e;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lv8/b;->j:Ll8/e;

    .line 12
    .line 13
    new-instance v0, Li8/a;

    .line 14
    .line 15
    invoke-direct {v0}, Li8/a;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lv8/b;->k:Li8/a;

    .line 19
    .line 20
    new-instance v1, Ll8/e;

    .line 21
    .line 22
    invoke-direct {v1}, Ll8/e;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lv8/b;->l:Ll8/e;

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ll8/e;->a(Li8/b;)Z

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ll8/e;->a(Li8/b;)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;
    .locals 6

    .line 1
    iget-boolean v0, p0, Lv8/b;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Ll8/d;->j:Ll8/d;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p0, Lv8/b;->m:Lv8/d;

    .line 9
    .line 10
    iget-object v5, p0, Lv8/b;->k:Li8/a;

    .line 11
    .line 12
    move-object v1, p1

    .line 13
    move-wide v2, p2

    .line 14
    move-object v4, p4

    .line 15
    invoke-virtual/range {v0 .. v5}, Lv8/l;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;Ll8/b;)Lv8/p;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final b(Ls8/d5;)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lv8/b;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lv8/b;->m:Lv8/d;

    .line 7
    .line 8
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iget-object v6, p0, Lv8/b;->j:Ll8/e;

    .line 11
    .line 12
    const-wide/16 v3, 0x0

    .line 13
    .line 14
    move-object v2, p1

    .line 15
    invoke-virtual/range {v1 .. v6}, Lv8/l;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;Ll8/b;)Lv8/p;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lv8/b;->n:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lv8/b;->n:Z

    .line 7
    .line 8
    iget-object v0, p0, Lv8/b;->l:Ll8/e;

    .line 9
    .line 10
    invoke-virtual {v0}, Ll8/e;->dispose()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
