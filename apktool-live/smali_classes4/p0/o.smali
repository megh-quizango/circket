.class public Lp0/o;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/d0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp0/o$b;,
        Lp0/o$c;,
        Lp0/o$a;
    }
.end annotation


# instance fields
.field public final a:Lp0/q;


# direct methods
.method public constructor <init>(Lp0/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/q;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/o;->a:Lp0/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/io/File;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1
.end method

.method public final b(Ljava/lang/Object;IILj0/j;)Lp0/c0;
    .locals 2

    .line 1
    check-cast p1, Ljava/io/File;

    .line 2
    .line 3
    new-instance p2, Lp0/c0;

    .line 4
    .line 5
    new-instance p3, Le1/d;

    .line 6
    .line 7
    invoke-direct {p3, p1}, Le1/d;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance p4, Lk0/b;

    .line 11
    .line 12
    iget-object v0, p0, Lp0/o;->a:Lp0/q;

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-direct {p4, p1, v0, v1}, Lk0/b;-><init>(Ljava/lang/Comparable;Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p2, p3, p4}, Lp0/c0;-><init>(Lj0/g;Lcom/bumptech/glide/load/data/e;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method
