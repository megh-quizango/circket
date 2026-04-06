.class public final Ls8/v5;
.super Lg8/w;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lg8/p;

.field public final b:Ljava/lang/Object;

.field public final c:Lk8/c;


# direct methods
.method public constructor <init>(Lg8/p;Ljava/lang/Object;Lk8/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Ljava/lang/Object;",
            "Lk8/c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/v5;->a:Lg8/p;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/v5;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/v5;->c:Lk8/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c(Lg8/x;)V
    .locals 3

    .line 1
    new-instance v0, Ls8/q4;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/v5;->c:Lk8/c;

    .line 4
    .line 5
    iget-object v2, p0, Ls8/v5;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Ls8/q4;-><init>(Lg8/x;Lk8/c;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Ls8/v5;->a:Lg8/p;

    .line 11
    .line 12
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
