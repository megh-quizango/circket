.class public final Lea/x1;
.super Lea/m1;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final n:Lea/k;


# direct methods
.method public constructor <init>(Lea/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lea/k;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lea/m1;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lea/x1;->n:Lea/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final j(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lea/m1;->h()Lea/n1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lea/n1;->j:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    instance-of v0, p1, Lea/v;

    .line 12
    .line 13
    iget-object v1, p0, Lea/x1;->n:Lea/k;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    sget v0, Ld9/u;->j:I

    .line 18
    .line 19
    check-cast p1, Lea/v;

    .line 20
    .line 21
    iget-object p1, p1, Lea/v;->a:Ljava/lang/Throwable;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/bumptech/glide/d;->D(Ljava/lang/Throwable;)Ld9/t;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v1, p1}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    sget v0, Ld9/u;->j:I

    .line 32
    .line 33
    invoke-static {p1}, Lea/p1;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v1, p1}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
