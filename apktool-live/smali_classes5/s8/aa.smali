.class public final Ls8/aa;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Ljava/util/concurrent/Callable;

.field public final l:I


# direct methods
.method public constructor <init>(Lg8/p;Ljava/util/concurrent/Callable;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lg8/p;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/aa;->k:Ljava/util/concurrent/Callable;

    .line 5
    .line 6
    iput p3, p0, Ls8/aa;->l:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 3

    .line 1
    new-instance v0, Ls8/z9;

    .line 2
    .line 3
    iget v1, p0, Ls8/aa;->l:I

    .line 4
    .line 5
    iget-object v2, p0, Ls8/aa;->k:Ljava/util/concurrent/Callable;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Ls8/z9;-><init>(Lg8/r;ILjava/util/concurrent/Callable;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lg8/p;

    .line 13
    .line 14
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
