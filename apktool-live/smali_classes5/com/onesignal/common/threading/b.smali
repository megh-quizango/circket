.class public abstract Lcom/onesignal/common/threading/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final suspendifyBlocking(Ls9/c;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/onesignal/common/threading/b$a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/onesignal/common/threading/b$a;-><init>(Ls9/c;Li9/e;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lea/f0;->V(Ls9/e;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final suspendifyOnMain(Ls9/c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/onesignal/common/threading/b$b;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/onesignal/common/threading/b$b;-><init>(Ls9/c;)V

    .line 9
    .line 10
    .line 11
    const/16 p0, 0x1f

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static {v1, v2, v0, p0}, Lea/f0;->a0(Ljava/lang/String;ILs9/a;I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static final suspendifyOnThread(ILs9/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    const-string v0, "block"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0}, Lcom/onesignal/common/threading/b;->suspendifyOnThread(ILs9/c;Ls9/a;)V

    return-void
.end method

.method public static final suspendifyOnThread(ILs9/c;Ls9/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ls9/c;",
            "Ls9/a;",
            ")V"
        }
    .end annotation

    const-string v0, "block"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/onesignal/common/threading/b$c;

    invoke-direct {v0, p2, p1}, Lcom/onesignal/common/threading/b$c;-><init>(Ls9/a;Ls9/c;)V

    const/16 p1, 0xf

    const/4 p2, 0x0

    invoke-static {p2, p0, v0, p1}, Lea/f0;->a0(Ljava/lang/String;ILs9/a;I)V

    return-void
.end method

.method public static final suspendifyOnThread(Ljava/lang/String;ILs9/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    const-string v0, "name"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/onesignal/common/threading/b$d;

    invoke-direct {v0, p0, p2}, Lcom/onesignal/common/threading/b$d;-><init>(Ljava/lang/String;Ls9/c;)V

    const/4 p2, 0x7

    invoke-static {p0, p1, v0, p2}, Lea/f0;->a0(Ljava/lang/String;ILs9/a;I)V

    return-void
.end method

.method public static synthetic suspendifyOnThread$default(ILs9/c;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p0, -0x1

    .line 1
    :cond_0
    invoke-static {p0, p1}, Lcom/onesignal/common/threading/b;->suspendifyOnThread(ILs9/c;)V

    return-void
.end method

.method public static synthetic suspendifyOnThread$default(ILs9/c;Ls9/a;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    const/4 p0, -0x1

    :cond_0
    and-int/lit8 p3, p3, 0x4

    if-eqz p3, :cond_1

    const/4 p2, 0x0

    .line 2
    :cond_1
    invoke-static {p0, p1, p2}, Lcom/onesignal/common/threading/b;->suspendifyOnThread(ILs9/c;Ls9/a;)V

    return-void
.end method

.method public static synthetic suspendifyOnThread$default(Ljava/lang/String;ILs9/c;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p1, -0x1

    .line 3
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/onesignal/common/threading/b;->suspendifyOnThread(Ljava/lang/String;ILs9/c;)V

    return-void
.end method
