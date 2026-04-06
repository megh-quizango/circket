.class public final enum Lua/a;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final enum j:Lua/a;

.field public static final enum k:Lua/a;

.field public static final synthetic l:[Lua/a;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lua/a;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lua/a;->j:Lua/a;

    .line 10
    .line 11
    new-instance v1, Lua/a;

    .line 12
    .line 13
    const-string v2, "ALL_JSON_OBJECTS"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lua/a;

    .line 20
    .line 21
    const-string v3, "POLYMORPHIC"

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    sput-object v2, Lua/a;->k:Lua/a;

    .line 28
    .line 29
    filled-new-array {v0, v1, v2}, [Lua/a;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lua/a;->l:[Lua/a;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/bumptech/glide/d;->E([Ljava/lang/Enum;)Ll9/b;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lua/a;
    .locals 1

    .line 1
    const-class v0, Lua/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lua/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lua/a;
    .locals 1

    .line 1
    sget-object v0, Lua/a;->l:[Lua/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lua/a;

    .line 8
    .line 9
    return-object v0
.end method
