.class public final Laa/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Laa/h;
.implements Laa/d;


# instance fields
.field public final a:Laa/h;

.field public final b:I


# direct methods
.method public constructor <init>(Laa/h;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Laa/h;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "sequence"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Laa/c;->a:Laa/h;

    .line 10
    .line 11
    iput p2, p0, Laa/c;->b:I

    .line 12
    .line 13
    if-ltz p2, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const-string p1, "count must be non-negative, but was "

    .line 17
    .line 18
    const/16 v0, 0x2e

    .line 19
    .line 20
    invoke-static {p1, p2, v0}, La5/a;->i(Ljava/lang/String;IC)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p2
.end method


# virtual methods
.method public final a(I)Laa/h;
    .locals 2

    .line 1
    iget v0, p0, Laa/c;->b:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    if-gez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Laa/c;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Laa/c;-><init>(Laa/h;I)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance p1, Laa/c;

    .line 13
    .line 14
    iget-object v1, p0, Laa/c;->a:Laa/h;

    .line 15
    .line 16
    invoke-direct {p1, v1, v0}, Laa/c;-><init>(Laa/h;I)V

    .line 17
    .line 18
    .line 19
    return-object p1
.end method

.method public final b(I)Laa/h;
    .locals 3

    .line 1
    iget v0, p0, Laa/c;->b:I

    .line 2
    .line 3
    add-int v1, v0, p1

    .line 4
    .line 5
    if-gez v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Laa/v;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Laa/v;-><init>(Laa/h;I)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance p1, Laa/u;

    .line 14
    .line 15
    iget-object v2, p0, Laa/c;->a:Laa/h;

    .line 16
    .line 17
    invoke-direct {p1, v2, v0, v1}, Laa/u;-><init>(Laa/h;II)V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, Laa/b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Laa/b;-><init>(Laa/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
