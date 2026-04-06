.class public final Ls8/o;
.super Lg8/w;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln8/a;


# instance fields
.field public final a:Lg8/p;

.field public final b:Lk8/o;


# direct methods
.method public constructor <init>(Lg8/p;Lk8/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/o;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/o;->a:Lg8/p;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/o;->b:Lk8/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Lg8/l;
    .locals 3

    .line 1
    new-instance v0, Ls8/m;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/o;->a:Lg8/p;

    .line 4
    .line 5
    iget-object v2, p0, Ls8/o;->b:Lk8/o;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ls8/m;-><init>(Lg8/p;Lk8/o;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final c(Lg8/x;)V
    .locals 3

    .line 1
    new-instance v0, Ls8/n;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/o;->b:Lk8/o;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, p1, v1, v2}, Ls8/n;-><init>(Lg8/x;Lk8/o;I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Ls8/o;->a:Lg8/p;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
