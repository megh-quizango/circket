.class public final Lea/t1;
.super Li9/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lea/i1;


# static fields
.field public static final j:Lea/t1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lea/t1;

    .line 2
    .line 3
    sget-object v1, Lea/h1;->j:Lea/h1;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Li9/a;-><init>(Li9/i;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lea/t1;->j:Lea/t1;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Lea/n1;)Lea/o;
    .locals 0

    .line 1
    sget-object p1, Lea/u1;->j:Lea/u1;

    .line 2
    .line 3
    return-object p1
.end method

.method public final c(Ls9/c;)Lea/r0;
    .locals 0

    .line 1
    sget-object p1, Lea/u1;->j:Lea/u1;

    .line 2
    .line 3
    return-object p1
.end method

.method public final cancel(Ljava/util/concurrent/CancellationException;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d()Ljava/util/concurrent/CancellationException;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "This job is always active"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final i(ZZLea/l1;)Lea/r0;
    .locals 0

    .line 1
    sget-object p1, Lea/u1;->j:Lea/u1;

    .line 2
    .line 3
    return-object p1
.end method

.method public final isActive()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final isCancelled()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final j(Li9/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "This job is always active"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public final start()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NonCancellable"

    .line 2
    .line 3
    return-object v0
.end method
