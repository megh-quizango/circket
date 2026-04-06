.class public final Ls8/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Iterable;


# instance fields
.field public final j:Lg8/p;

.field public final k:I


# direct methods
.method public constructor <init>(Lg8/p;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/c;->j:Lg8/p;

    .line 5
    .line 6
    iput p2, p0, Ls8/c;->k:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, Ls8/b;

    .line 2
    .line 3
    iget v1, p0, Ls8/c;->k:I

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ls8/b;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Ls8/c;->j:Lg8/p;

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
