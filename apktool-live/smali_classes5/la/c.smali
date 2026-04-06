.class public final Lla/c;
.super Lea/z0;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Executor;


# static fields
.field public static final j:Lla/c;

.field public static final k:Lea/y;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lla/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lea/z0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lla/c;->j:Lla/c;

    .line 7
    .line 8
    sget-object v0, Lla/l;->j:Lla/l;

    .line 9
    .line 10
    sget v1, Lja/y;->a:I

    .line 11
    .line 12
    const/16 v2, 0x40

    .line 13
    .line 14
    if-ge v2, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v1, v2

    .line 18
    :goto_0
    const/16 v2, 0xc

    .line 19
    .line 20
    const-string v3, "kotlinx.coroutines.io.parallelism"

    .line 21
    .line 22
    invoke-static {v1, v2, v3}, Lea/f0;->Z(IILjava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x2

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-static {v0, v1, v3, v2, v3}, Lea/y;->limitedParallelism$default(Lea/y;ILjava/lang/String;ILjava/lang/Object;)Lea/y;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lla/c;->k:Lea/y;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "Cannot be invoked on Dispatchers.IO"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final dispatch(Li9/j;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    sget-object v0, Lla/c;->k:Lea/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lea/y;->dispatch(Li9/j;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final dispatchYield(Li9/j;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    sget-object v0, Lla/c;->k:Lea/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lea/y;->dispatchYield(Li9/j;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    sget-object v0, Li9/k;->j:Li9/k;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lla/c;->dispatch(Li9/j;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final limitedParallelism(ILjava/lang/String;)Lea/y;
    .locals 1

    .line 1
    sget-object v0, Lla/l;->j:Lla/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lla/l;->limitedParallelism(ILjava/lang/String;)Lea/y;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Dispatchers.IO"

    .line 2
    .line 3
    return-object v0
.end method
