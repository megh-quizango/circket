.class public final Ls8/z0;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/n;

.field public final l:Lx8/f;

.field public final m:I

.field public final n:I


# direct methods
.method public constructor <init>(Lg8/p;Lk8/n;Lx8/f;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/n;",
            "Lx8/f;",
            "II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/z0;->k:Lk8/n;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/z0;->l:Lx8/f;

    .line 7
    .line 8
    iput p4, p0, Ls8/z0;->m:I

    .line 9
    .line 10
    iput p5, p0, Ls8/z0;->n:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/y0;

    .line 6
    .line 7
    iget v3, p0, Ls8/z0;->n:I

    .line 8
    .line 9
    iget-object v6, p0, Ls8/z0;->l:Lx8/f;

    .line 10
    .line 11
    iget v2, p0, Ls8/z0;->m:I

    .line 12
    .line 13
    iget-object v5, p0, Ls8/z0;->k:Lk8/n;

    .line 14
    .line 15
    move-object v4, p1

    .line 16
    invoke-direct/range {v1 .. v6}, Ls8/y0;-><init>(IILg8/r;Lk8/n;Lx8/f;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
