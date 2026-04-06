.class public final Ls8/j0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:Ljava/util/Collection;

.field public final synthetic k:Ls8/k0;


# direct methods
.method public constructor <init>(Ls8/k0;Ljava/util/Collection;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/j0;->k:Ls8/k0;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/j0;->j:Ljava/util/Collection;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Ls8/j0;->k:Ls8/k0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Ls8/j0;->k:Ls8/k0;

    .line 5
    .line 6
    iget-object v1, v1, Ls8/k0;->u:Ljava/util/LinkedList;

    .line 7
    .line 8
    iget-object v2, p0, Ls8/j0;->j:Ljava/util/Collection;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v0, p0, Ls8/j0;->k:Ls8/k0;

    .line 15
    .line 16
    iget-object v1, p0, Ls8/j0;->j:Ljava/util/Collection;

    .line 17
    .line 18
    iget-object v2, v0, Ls8/k0;->t:Lg8/v$a;

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lo8/p;->p0(Ljava/lang/Object;Li8/b;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw v1
.end method
