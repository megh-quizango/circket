.class public final Ls8/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Iterable;


# instance fields
.field public final j:Lg8/p;

.field public final k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lg8/p;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/h;->j:Lg8/p;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/h;->k:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, Ls8/g;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/h;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0}, Lz8/b;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, v0, Ls8/g;->k:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v1, p0, Ls8/h;->j:Lg8/p;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ls8/f;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Ls8/f;-><init>(Ls8/g;)V

    .line 18
    .line 19
    .line 20
    return-object v1
.end method
