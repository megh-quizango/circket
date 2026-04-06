.class public final Ls8/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Iterable;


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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/e;->j:Lg8/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, Ls8/d;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/d;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ls8/e;->j:Lg8/p;

    .line 7
    .line 8
    invoke-static {v1}, Lg8/l;->wrap(Lg8/p;)Lg8/l;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lg8/l;->materialize()Lg8/l;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1, v0}, Lg8/l;->subscribe(Lg8/r;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
