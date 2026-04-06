.class public final Lp8/e;
.super Lp8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final l:I

.field public final m:Z

.field public final n:Z

.field public final o:Lk8/a;


# direct methods
.method public constructor <init>(Lg8/f;IZZLk8/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/f;",
            "IZZ",
            "Lk8/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lp8/a;-><init>(Lg8/f;)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lp8/e;->l:I

    .line 5
    .line 6
    iput-boolean p3, p0, Lp8/e;->m:Z

    .line 7
    .line 8
    iput-boolean p4, p0, Lp8/e;->n:Z

    .line 9
    .line 10
    iput-object p5, p0, Lp8/e;->o:Lk8/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final b(Lg8/g;)V
    .locals 6

    .line 1
    new-instance v0, Lp8/d;

    .line 2
    .line 3
    iget-boolean v4, p0, Lp8/e;->n:Z

    .line 4
    .line 5
    iget-object v5, p0, Lp8/e;->o:Lk8/a;

    .line 6
    .line 7
    iget v2, p0, Lp8/e;->l:I

    .line 8
    .line 9
    iget-boolean v3, p0, Lp8/e;->m:Z

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lp8/d;-><init>(Lg8/g;IZZLk8/a;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lp8/a;->k:Lg8/f;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lg8/f;->a(Lg8/g;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
