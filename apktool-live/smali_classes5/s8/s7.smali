.class public final Ls8/s7;
.super Lg8/h;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lg8/p;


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
    invoke-direct {p0}, Lg8/h;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/s7;->a:Lg8/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lg8/i;)V
    .locals 1

    .line 1
    new-instance v0, Ls8/x1;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ls8/x1;-><init>(Lg8/i;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ls8/s7;->a:Lg8/p;

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
