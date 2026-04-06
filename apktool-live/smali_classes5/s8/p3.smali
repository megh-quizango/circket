.class public final Ls8/p3;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lza/a;


# direct methods
.method public constructor <init>(Lza/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lza/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/p3;->j:Lza/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 1

    .line 1
    new-instance v0, Ls8/o3;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ls8/o3;-><init>(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ls8/p3;->j:Lza/a;

    .line 7
    .line 8
    check-cast p1, Lg8/f;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lg8/f;->a(Lg8/g;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
