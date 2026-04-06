.class public final Ls8/r1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:Ljava/lang/Throwable;

.field public final synthetic k:Ls8/s1;


# direct methods
.method public constructor <init>(Ls8/s1;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/r1;->k:Ls8/s1;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/r1;->j:Ljava/lang/Throwable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Ls8/r1;->k:Ls8/s1;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, Ls8/s1;->j:Lg8/r;

    .line 4
    .line 5
    iget-object v2, p0, Ls8/r1;->j:Ljava/lang/Throwable;

    .line 6
    .line 7
    invoke-interface {v1, v2}, Lg8/r;->onError(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    iget-object v0, v0, Ls8/s1;->m:Lg8/v$a;

    .line 11
    .line 12
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    iget-object v0, v0, Ls8/s1;->m:Lg8/v$a;

    .line 18
    .line 19
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 20
    .line 21
    .line 22
    throw v1
.end method
