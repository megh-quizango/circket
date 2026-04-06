.class public final Ls8/c3;
.super Lg8/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln8/a;


# instance fields
.field public final a:Lg8/p;

.field public final b:Lk8/n;

.field public final c:Z


# direct methods
.method public constructor <init>(Lg8/p;Lk8/n;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/n;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/c3;->a:Lg8/p;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/c3;->b:Lk8/n;

    .line 7
    .line 8
    iput-boolean p3, p0, Ls8/c3;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lg8/l;
    .locals 4

    .line 1
    new-instance v0, Ls8/a3;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/c3;->b:Lk8/n;

    .line 4
    .line 5
    iget-boolean v2, p0, Ls8/c3;->c:Z

    .line 6
    .line 7
    iget-object v3, p0, Ls8/c3;->a:Lg8/p;

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2}, Ls8/a3;-><init>(Lg8/p;Lk8/n;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final c(Lg8/c;)V
    .locals 3

    .line 1
    new-instance v0, Ls8/b3;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/c3;->b:Lk8/n;

    .line 4
    .line 5
    iget-boolean v2, p0, Ls8/c3;->c:Z

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Ls8/b3;-><init>(Lg8/c;Lk8/n;Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Ls8/c3;->a:Lg8/p;

    .line 11
    .line 12
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
