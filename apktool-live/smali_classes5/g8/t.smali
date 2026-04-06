.class public final Lg8/t;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:Ljava/lang/Runnable;

.field public final k:Lg8/v$a;

.field public volatile l:Z


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;Lg8/v$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg8/t;->j:Ljava/lang/Runnable;

    .line 5
    .line 6
    iput-object p2, p0, Lg8/t;->k:Lg8/v$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lg8/t;->l:Z

    .line 3
    .line 4
    iget-object v0, p0, Lg8/t;->k:Lg8/v$a;

    .line 5
    .line 6
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final run()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lg8/t;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    iget-object v0, p0, Lg8/t;->j:Ljava/lang/Runnable;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lg8/t;->k:Lg8/v$a;

    .line 16
    .line 17
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    throw v0

    .line 25
    :cond_0
    return-void
.end method
