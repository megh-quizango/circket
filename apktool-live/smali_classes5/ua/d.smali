.class public final Lua/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lra/p;


# static fields
.field public static final b:Lua/d;

.field public static final c:Ljava/lang/String;


# instance fields
.field public final synthetic a:Lta/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lua/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lua/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lua/d;->b:Lua/d;

    .line 7
    .line 8
    const-string v0, "kotlinx.serialization.json.JsonArray"

    .line 9
    .line 10
    sput-object v0, Lua/d;->c:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lua/k;->a:Lua/k;

    .line 5
    .line 6
    invoke-static {v0}, Lqa/a;->b(Lpa/b;)Lta/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, Lta/e;->b:Lta/d;

    .line 11
    .line 12
    iput-object v0, p0, Lua/d;->a:Lta/d;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    return v0
.end method

.method public final c(Ljava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lta/h0;->c(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final d()I
    .locals 1

    .line 1
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    return v0
.end method

.method public final e(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final f(I)Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lta/h0;->f(I)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    sget-object p1, Le9/p0;->j:Le9/p0;

    .line 7
    .line 8
    return-object p1
.end method

.method public final g(I)Lra/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lta/h0;->g(I)Lra/p;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, Le9/p0;->j:Le9/p0;

    .line 7
    .line 8
    return-object v0
.end method

.method public final getKind()Lra/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lra/w;->a:Lra/w;

    .line 7
    .line 8
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lua/d;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lta/h0;->i(I)Z

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method public final isInline()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lua/d;->a:Lta/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    return v0
.end method
