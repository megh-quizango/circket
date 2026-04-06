.class public final Ls8/r2;
.super Lg8/w;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln8/a;


# instance fields
.field public final a:Lg8/p;

.field public final b:J

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lg8/p;JLjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "J",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/r2;->a:Lg8/p;

    .line 5
    .line 6
    iput-wide p2, p0, Ls8/r2;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Ls8/r2;->c:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lg8/l;
    .locals 6

    .line 1
    new-instance v0, Ls8/n2;

    .line 2
    .line 3
    iget-object v4, p0, Ls8/r2;->c:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    iget-object v1, p0, Ls8/r2;->a:Lg8/p;

    .line 7
    .line 8
    iget-wide v2, p0, Ls8/r2;->b:J

    .line 9
    .line 10
    invoke-direct/range {v0 .. v5}, Ls8/n2;-><init>(Lg8/p;JLjava/lang/Object;Z)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final c(Lg8/x;)V
    .locals 4

    .line 1
    new-instance v0, Ls8/q2;

    .line 2
    .line 3
    iget-wide v1, p0, Ls8/r2;->b:J

    .line 4
    .line 5
    iget-object v3, p0, Ls8/r2;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2, v3}, Ls8/q2;-><init>(Lg8/x;JLjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Ls8/r2;->a:Lg8/p;

    .line 11
    .line 12
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
