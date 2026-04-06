.class public final Ls8/q1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Ls8/s1;


# direct methods
.method public constructor <init>(Ls8/s1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/q1;->j:Ls8/s1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/q1;->j:Ls8/s1;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, Ls8/s1;->j:Lg8/r;

    .line 4
    .line 5
    invoke-interface {v1}, Lg8/r;->onComplete()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, Ls8/s1;->m:Lg8/v$a;

    .line 9
    .line 10
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    iget-object v0, v0, Ls8/s1;->m:Lg8/v$a;

    .line 16
    .line 17
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 18
    .line 19
    .line 20
    throw v1
.end method
