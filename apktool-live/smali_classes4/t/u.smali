.class public Lt/u;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lt/d;
.implements Lu/a;


# instance fields
.field public final a:Z

.field public final b:Ljava/util/ArrayList;

.field public final c:Lz/y;

.field public final d:Lu/i;

.field public final e:Lu/i;

.field public final f:Lu/i;


# direct methods
.method public constructor <init>(La0/a;Lz/z;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lt/u;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-boolean v0, p2, Lz/z;->e:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lt/u;->a:Z

    .line 17
    .line 18
    iget-object v0, p2, Lz/z;->a:Lz/y;

    .line 19
    .line 20
    iput-object v0, p0, Lt/u;->c:Lz/y;

    .line 21
    .line 22
    iget-object v0, p2, Lz/z;->b:Ly/b;

    .line 23
    .line 24
    invoke-virtual {v0}, Ly/b;->e()Lu/i;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lt/u;->d:Lu/i;

    .line 29
    .line 30
    iget-object v1, p2, Lz/z;->c:Ly/b;

    .line 31
    .line 32
    invoke-virtual {v1}, Ly/b;->e()Lu/i;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, Lt/u;->e:Lu/i;

    .line 37
    .line 38
    iget-object p2, p2, Lz/z;->d:Ly/b;

    .line 39
    .line 40
    invoke-virtual {p2}, Ly/b;->e()Lu/i;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iput-object p2, p0, Lt/u;->f:Lu/i;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, La0/a;->g(Lu/e;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v1}, La0/a;->g(Lu/e;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, La0/a;->g(Lu/e;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p0}, Lu/e;->a(Lu/a;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p0}, Lu/e;->a(Lu/a;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lt/u;->b:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ge v0, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lu/a;

    .line 15
    .line 16
    invoke-interface {v1}, Lu/a;->a()V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(Lu/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lt/u;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
