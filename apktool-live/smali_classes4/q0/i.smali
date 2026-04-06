.class public Lq0/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/d0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq0/i$a;
    }
.end annotation


# instance fields
.field public final a:Lp0/d0;


# direct methods
.method public constructor <init>(Lp0/d0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/d0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/i;->a:Lp0/d0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/net/URL;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1
.end method

.method public final b(Ljava/lang/Object;IILj0/j;)Lp0/c0;
    .locals 1

    .line 1
    check-cast p1, Ljava/net/URL;

    .line 2
    .line 3
    new-instance v0, Lp0/s;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Lp0/s;-><init>(Ljava/net/URL;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lq0/i;->a:Lp0/d0;

    .line 9
    .line 10
    invoke-interface {p1, v0, p2, p3, p4}, Lp0/d0;->b(Ljava/lang/Object;IILj0/j;)Lp0/c0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
