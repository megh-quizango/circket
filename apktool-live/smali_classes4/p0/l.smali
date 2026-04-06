.class public final Lp0/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/d0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp0/l$a;
    }
.end annotation


# instance fields
.field public final a:Lp0/j;


# direct methods
.method public constructor <init>(Lp0/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/l;->a:Lp0/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "data:image"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final b(Ljava/lang/Object;IILj0/j;)Lp0/c0;
    .locals 2

    .line 1
    new-instance p2, Lp0/c0;

    .line 2
    .line 3
    new-instance p3, Le1/d;

    .line 4
    .line 5
    invoke-direct {p3, p1}, Le1/d;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance p4, Lk0/b;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, Lp0/l;->a:Lp0/j;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-direct {p4, p1, v0, v1}, Lk0/b;-><init>(Ljava/lang/Comparable;Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p2, p3, p4}, Lp0/c0;-><init>(Lj0/g;Lcom/bumptech/glide/load/data/e;)V

    .line 21
    .line 22
    .line 23
    return-object p2
.end method
