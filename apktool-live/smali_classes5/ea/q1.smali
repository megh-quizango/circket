.class public final Lea/q1;
.super Lea/a2;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final m:Li9/e;


# direct methods
.method public constructor <init>(Li9/j;Ls9/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/j;",
            "Ls9/e;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lea/a2;-><init>(Li9/j;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p2, p0, p0}, Lj9/f;->a(Ls9/e;Li9/e;Li9/e;)Li9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lea/q1;->m:Li9/e;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final T()V
    .locals 2

    .line 1
    iget-object v0, p0, Lea/q1;->m:Li9/e;

    .line 2
    .line 3
    :try_start_0
    invoke-static {v0}, Lj9/f;->b(Li9/e;)Li9/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget v1, Ld9/u;->j:I

    .line 8
    .line 9
    sget-object v1, Ld9/r0;->a:Ld9/r0;

    .line 10
    .line 11
    invoke-static {v0, v1}, Lja/g;->a(Li9/e;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    sget v1, Ld9/u;->j:I

    .line 17
    .line 18
    invoke-static {v0}, Lcom/bumptech/glide/d;->D(Ljava/lang/Throwable;)Ld9/t;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0, v1}, Lea/a;->resumeWith(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method
