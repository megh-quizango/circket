.class public Lp0/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/d0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp0/i$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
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
    .locals 1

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
    new-instance p4, Lp0/h;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p4, p1, v0}, Lp0/h;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p2, p3, p4}, Lp0/c0;-><init>(Lj0/g;Lcom/bumptech/glide/load/data/e;)V

    .line 17
    .line 18
    .line 19
    return-object p2
.end method
