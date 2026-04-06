.class public final Lc9/a;
.super Ljava/util/concurrent/atomic/AtomicBoolean;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public final k:Lc9/b;


# direct methods
.method public constructor <init>(Lg8/r;Lc9/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc9/a;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p2, p0, Lc9/a;->k:Lc9/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lc9/a;->k:Lc9/b;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lc9/b;->d(Lc9/a;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
