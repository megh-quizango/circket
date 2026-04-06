.class public Ls0/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj0/l;


# instance fields
.field public final a:Ls0/s;


# direct methods
.method public constructor <init>(Ls0/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls0/h;->a:Ls0/s;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lj0/j;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget-object p1, p0, Ls0/h;->a:Ls0/s;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1
.end method

.method public final b(Ljava/lang/Object;IILj0/j;)Ll0/i0;
    .locals 6

    .line 1
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    new-instance v1, Ll0/h;

    .line 4
    .line 5
    iget-object v0, p0, Ls0/h;->a:Ls0/s;

    .line 6
    .line 7
    iget-object v2, v0, Ls0/s;->d:Ljava/util/List;

    .line 8
    .line 9
    iget-object v3, v0, Ls0/s;->c:Lm0/b;

    .line 10
    .line 11
    const/16 v4, 0xe

    .line 12
    .line 13
    invoke-direct {v1, p1, v2, v3, v4}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    sget-object v5, Ls0/s;->k:Lb4/c;

    .line 17
    .line 18
    move v2, p2

    .line 19
    move v3, p3

    .line 20
    move-object v4, p4

    .line 21
    invoke-virtual/range {v0 .. v5}, Ls0/s;->a(Ll0/h;IILj0/j;Ls0/r;)Ls0/f;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
