.class public final Lua/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lpa/b;


# static fields
.field public static final a:Lua/e;

.field public static final b:Lua/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lua/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lua/e;->a:Lua/e;

    .line 7
    .line 8
    sget-object v0, Lua/d;->b:Lua/d;

    .line 9
    .line 10
    sput-object v0, Lua/e;->b:Lua/d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final deserialize(Lsa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-string v0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lp9/a;->h(Lsa/e;)Lua/h;

    .line 7
    .line 8
    .line 9
    new-instance v0, Lua/c;

    .line 10
    .line 11
    sget-object v1, Lua/k;->a:Lua/k;

    .line 12
    .line 13
    invoke-static {v1}, Lqa/a;->b(Lpa/b;)Lta/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, p1}, Lta/a;->deserialize(Lsa/e;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/util/List;

    .line 22
    .line 23
    invoke-direct {v0, p1}, Lua/c;-><init>(Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final getDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Lua/e;->b:Lua/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final serialize(Lsa/f;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lua/c;

    .line 2
    .line 3
    const-string v0, "value"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Lp9/a;->f(Lsa/f;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lua/k;->a:Lua/k;

    .line 12
    .line 13
    invoke-static {v0}, Lqa/a;->b(Lpa/b;)Lta/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1, p2}, Lta/p;->serialize(Lsa/f;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
