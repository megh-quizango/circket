.class public final Lp8/g;
.super Lp8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lk8/f;


# instance fields
.field public final l:Lk8/f;


# direct methods
.method public constructor <init>(Lg8/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/f;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lp8/a;-><init>(Lg8/f;)V

    .line 2
    iput-object p0, p0, Lp8/g;->l:Lk8/f;

    return-void
.end method

.method public constructor <init>(Lg8/f;Lk8/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/f;",
            "Lk8/f;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Lp8/a;-><init>(Lg8/f;)V

    .line 4
    iput-object p2, p0, Lp8/g;->l:Lk8/f;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(Lg8/g;)V
    .locals 2

    .line 1
    new-instance v0, Lp8/f;

    .line 2
    .line 3
    iget-object v1, p0, Lp8/g;->l:Lk8/f;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lp8/f;-><init>(Lg8/g;Lk8/f;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lp8/a;->k:Lg8/f;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lg8/f;->a(Lg8/g;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
