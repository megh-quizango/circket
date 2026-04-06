.class public final Lt8/b;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/y;


# direct methods
.method public constructor <init>(Lg8/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/y;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt8/b;->j:Lg8/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 2

    .line 1
    new-instance v0, Lq8/a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p1, v1}, Lq8/a;-><init>(Lg8/r;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lt8/b;->j:Lg8/y;

    .line 8
    .line 9
    check-cast p1, Lg8/w;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lg8/w;->b(Lg8/x;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
