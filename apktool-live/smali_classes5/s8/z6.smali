.class public final Ls8/z6;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/o;

.field public final l:J


# direct methods
.method public constructor <init>(Lg8/l;JLk8/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;J",
            "Lk8/o;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Ls8/z6;->k:Lk8/o;

    .line 5
    .line 6
    iput-wide p2, p0, Ls8/z6;->l:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    new-instance v5, Ll8/g;

    .line 2
    .line 3
    invoke-direct {v5}, Ll8/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v5}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ls8/y6;

    .line 10
    .line 11
    iget-object v1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v6, v1

    .line 14
    check-cast v6, Lg8/p;

    .line 15
    .line 16
    iget-wide v2, p0, Ls8/z6;->l:J

    .line 17
    .line 18
    iget-object v4, p0, Ls8/z6;->k:Lk8/o;

    .line 19
    .line 20
    move-object v1, p1

    .line 21
    invoke-direct/range {v0 .. v6}, Ls8/y6;-><init>(Lg8/r;JLk8/o;Ll8/g;Lg8/p;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ls8/y6;->a()V

    .line 25
    .line 26
    .line 27
    return-void
.end method
