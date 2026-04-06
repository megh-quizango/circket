.class public abstract Lua/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lua/b$a;
    }
.end annotation


# static fields
.field public static final d:Lua/b$a;


# instance fields
.field public final a:Lua/g;

.field public final b:Lwa/d;

.field public final c:Lva/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lua/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lua/b$a;-><init>(Lkotlin/jvm/internal/k;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lua/b;->d:Lua/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lua/g;Lwa/d;Lkotlin/jvm/internal/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lua/b;->a:Lua/g;

    .line 5
    .line 6
    iput-object p2, p0, Lua/b;->b:Lwa/d;

    .line 7
    .line 8
    new-instance p1, Lva/k;

    .line 9
    .line 10
    invoke-direct {p1}, Lva/k;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lua/b;->c:Lva/k;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lpa/a;Ljava/lang/String;)Ljava/lang/Object;
    .locals 7

    .line 1
    const-string v0, "deserializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lua/b;->a:Lua/g;

    .line 7
    .line 8
    iget-boolean v0, v0, Lua/g;->o:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lva/g0;

    .line 13
    .line 14
    invoke-direct {v0, p2}, Lva/g0;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    move-object v4, v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance v0, Lva/h0;

    .line 20
    .line 21
    invoke-direct {v0, p2}, Lva/h0;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :goto_1
    new-instance v1, Lva/d0;

    .line 26
    .line 27
    sget-object v3, Lva/j0;->l:Lva/j0;

    .line 28
    .line 29
    invoke-interface {p1}, Lpa/a;->getDescriptor()Lra/p;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const/4 v6, 0x0

    .line 34
    move-object v2, p0

    .line 35
    invoke-direct/range {v1 .. v6}, Lva/d0;-><init>(Lua/b;Lva/j0;Lva/a;Lra/p;Lva/d0$a;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p1}, Lva/d0;->decodeSerializableValue(Lpa/a;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v4}, Lva/g0;->e()B

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    const/16 v0, 0xa

    .line 47
    .line 48
    if-ne p2, v0, :cond_1

    .line 49
    .line 50
    return-object p1

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string p2, "Expected EOF after parsing, but had "

    .line 54
    .line 55
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget p2, v4, Lva/a;->a:I

    .line 59
    .line 60
    add-int/lit8 p2, p2, -0x1

    .line 61
    .line 62
    iget-object v0, v4, Lva/g0;->e:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v0, p2}, Ljava/lang/String;->charAt(I)C

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p2, " instead"

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    const/4 p2, 0x0

    .line 81
    const/4 v0, 0x6

    .line 82
    const/4 v1, 0x0

    .line 83
    invoke-static {v4, p1, p2, v1, v0}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    throw v1
.end method

.method public final b(Lpa/i;Ljava/lang/Object;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "serializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lva/w;

    .line 7
    .line 8
    invoke-direct {v0}, Lva/w;-><init>()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    new-instance v1, Lva/e0;

    .line 12
    .line 13
    sget-object v2, Lva/j0;->l:Lva/j0;

    .line 14
    .line 15
    sget-object v3, Lva/j0;->q:Ll9/b;

    .line 16
    .line 17
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    new-array v3, v3, [Lua/m;

    .line 22
    .line 23
    invoke-direct {v1, v0, p0, v2, v3}, Lva/e0;-><init>(Lva/l;Lua/b;Lva/j0;[Lua/m;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p1, p2}, Lva/e0;->encodeSerializableValue(Lpa/i;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lva/w;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    invoke-virtual {v0}, Lva/w;->b()V

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    invoke-virtual {v0}, Lva/w;->b()V

    .line 39
    .line 40
    .line 41
    throw p1
.end method
