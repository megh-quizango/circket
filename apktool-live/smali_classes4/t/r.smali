.class public Lt/r;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lu/a;
.implements Lt/d;


# instance fields
.field public final a:Lr/w;

.field public final b:Lu/e;

.field public c:Lz/r;


# direct methods
.method public constructor <init>(Lr/w;La0/a;Lz/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt/r;->a:Lr/w;

    .line 5
    .line 6
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object p1, p3, Lz/q;->a:Ly/o;

    .line 10
    .line 11
    invoke-interface {p1}, Ly/o;->a()Lu/e;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lt/r;->b:Lu/e;

    .line 16
    .line 17
    invoke-virtual {p2, p1}, La0/a;->g(Lu/e;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static d(II)I
    .locals 2

    .line 1
    div-int v0, p0, p1

    .line 2
    .line 3
    xor-int v1, p0, p1

    .line 4
    .line 5
    if-gez v1, :cond_0

    .line 6
    .line 7
    mul-int v1, v0, p1

    .line 8
    .line 9
    if-eq v1, p0, :cond_0

    .line 10
    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    :cond_0
    mul-int/2addr v0, p1

    .line 14
    sub-int/2addr p0, v0

    .line 15
    return p0
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lt/r;->a:Lr/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr/w;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    return-void
.end method
