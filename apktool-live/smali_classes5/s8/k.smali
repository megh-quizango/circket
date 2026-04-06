.class public final Ls8/k;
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
    iput-object p1, p0, Ls8/k;->j:Lg8/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 3

    .line 1
    new-instance v0, Ls8/j;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/j;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ls8/i;

    .line 7
    .line 8
    iget-object v2, p0, Ls8/k;->j:Lg8/p;

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Ls8/i;-><init>(Lg8/p;Ls8/j;)V

    .line 11
    .line 12
    .line 13
    return-object v1
.end method
