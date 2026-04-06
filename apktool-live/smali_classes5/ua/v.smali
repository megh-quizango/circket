.class public final Lua/v;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lpa/b;


# static fields
.field public static final a:Lua/v;

.field public static final b:Lua/u;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lua/v;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lua/v;->a:Lua/v;

    .line 7
    .line 8
    sget-object v0, Lua/u;->b:Lua/u;

    .line 9
    .line 10
    sput-object v0, Lua/v;->b:Lua/u;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final deserialize(Lsa/e;)Ljava/lang/Object;
    .locals 4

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
    new-instance v0, Lua/t;

    .line 10
    .line 11
    sget-object v1, Lta/i1;->a:Lta/i1;

    .line 12
    .line 13
    sget-object v2, Lua/k;->a:Lua/k;

    .line 14
    .line 15
    new-instance v3, Lta/g0;

    .line 16
    .line 17
    invoke-direct {v3, v1, v2}, Lta/g0;-><init>(Lpa/b;Lpa/b;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, p1}, Lta/a;->deserialize(Lsa/e;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/util/Map;

    .line 25
    .line 26
    invoke-direct {v0, p1}, Lua/t;-><init>(Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public final getDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Lua/v;->b:Lua/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public final serialize(Lsa/f;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lua/t;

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
    sget-object v0, Lta/i1;->a:Lta/i1;

    .line 12
    .line 13
    sget-object v1, Lua/k;->a:Lua/k;

    .line 14
    .line 15
    new-instance v2, Lta/g0;

    .line 16
    .line 17
    invoke-direct {v2, v0, v1}, Lta/g0;-><init>(Lpa/b;Lpa/b;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, p1, p2}, Lta/m0;->serialize(Lsa/f;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
