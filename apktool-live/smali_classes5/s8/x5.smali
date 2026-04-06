.class public final Ls8/x5;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;
.implements Lk8/f;


# instance fields
.field public final j:Ls8/z5;

.field public k:Ll8/g;

.field public l:J

.field public m:Z

.field public n:Z


# direct methods
.method public constructor <init>(Ls8/z5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/x5;->j:Ls8/z5;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Li8/b;

    .line 2
    .line 3
    invoke-static {p0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/x5;->j:Ls8/z5;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-boolean v1, p0, Ls8/x5;->n:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Ls8/x5;->j:Ls8/z5;

    .line 14
    .line 15
    iget-object v1, v1, Ls8/z5;->j:Ly8/a;

    .line 16
    .line 17
    check-cast v1, Ll8/f;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Ll8/f;->a(Li8/b;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw p1
.end method

.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/x5;->j:Ls8/z5;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ls8/z5;->e(Ls8/x5;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
