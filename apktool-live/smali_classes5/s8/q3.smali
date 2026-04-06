.class public final Ls8/q3;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/p;


# direct methods
.method public constructor <init>(Lg8/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/q3;->j:Lg8/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/q3;->j:Lg8/p;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
