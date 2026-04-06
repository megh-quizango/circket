.class public final Ls8/q7;
.super Lg8/w;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln8/a;


# instance fields
.field public final a:Lg8/p;

.field public final b:Lg8/p;

.field public final c:Lk8/d;

.field public final d:I


# direct methods
.method public constructor <init>(Lg8/p;Lg8/p;Lk8/d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/d;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/q7;->a:Lg8/p;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/q7;->b:Lg8/p;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/q7;->c:Lk8/d;

    .line 9
    .line 10
    iput p4, p0, Ls8/q7;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Lg8/l;
    .locals 5

    .line 1
    new-instance v0, Ls8/p7;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/q7;->c:Lk8/d;

    .line 4
    .line 5
    iget v2, p0, Ls8/q7;->d:I

    .line 6
    .line 7
    iget-object v3, p0, Ls8/q7;->a:Lg8/p;

    .line 8
    .line 9
    iget-object v4, p0, Ls8/q7;->b:Lg8/p;

    .line 10
    .line 11
    invoke-direct {v0, v3, v4, v1, v2}, Ls8/p7;-><init>(Lg8/p;Lg8/p;Lk8/d;I)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final c(Lg8/x;)V
    .locals 6

    .line 1
    new-instance v0, Ls8/n7;

    .line 2
    .line 3
    iget-object v4, p0, Ls8/q7;->b:Lg8/p;

    .line 4
    .line 5
    iget-object v5, p0, Ls8/q7;->c:Lk8/d;

    .line 6
    .line 7
    iget v2, p0, Ls8/q7;->d:I

    .line 8
    .line 9
    iget-object v3, p0, Ls8/q7;->a:Lg8/p;

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Ls8/n7;-><init>(Lg8/x;ILg8/p;Lg8/p;Lk8/d;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v1, v0}, Lg8/x;->onSubscribe(Li8/b;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, v0, Ls8/n7;->s:[Lg8/r;

    .line 19
    .line 20
    check-cast p1, [Ls8/o7;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    aget-object v1, p1, v1

    .line 24
    .line 25
    iget-object v2, v0, Ls8/n7;->m:Lg8/p;

    .line 26
    .line 27
    invoke-interface {v2, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    aget-object p1, p1, v1

    .line 32
    .line 33
    iget-object v0, v0, Ls8/n7;->n:Lg8/p;

    .line 34
    .line 35
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
