.class public final enum La0/d;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final enum j:La0/d;

.field public static final enum k:La0/d;

.field public static final enum l:La0/d;

.field public static final synthetic m:[La0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, La0/d;

    .line 2
    .line 3
    const-string v1, "PRE_COMP"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, La0/d;->j:La0/d;

    .line 10
    .line 11
    new-instance v1, La0/d;

    .line 12
    .line 13
    const-string v2, "SOLID"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    new-instance v2, La0/d;

    .line 20
    .line 21
    const-string v3, "IMAGE"

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    sput-object v2, La0/d;->k:La0/d;

    .line 28
    .line 29
    new-instance v3, La0/d;

    .line 30
    .line 31
    const-string v4, "NULL"

    .line 32
    .line 33
    const/4 v5, 0x3

    .line 34
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    new-instance v4, La0/d;

    .line 38
    .line 39
    const-string v5, "SHAPE"

    .line 40
    .line 41
    const/4 v6, 0x4

    .line 42
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    new-instance v5, La0/d;

    .line 46
    .line 47
    const-string v6, "TEXT"

    .line 48
    .line 49
    const/4 v7, 0x5

    .line 50
    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    new-instance v6, La0/d;

    .line 54
    .line 55
    const-string v7, "UNKNOWN"

    .line 56
    .line 57
    const/4 v8, 0x6

    .line 58
    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    .line 60
    .line 61
    sput-object v6, La0/d;->l:La0/d;

    .line 62
    .line 63
    filled-new-array/range {v0 .. v6}, [La0/d;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, La0/d;->m:[La0/d;

    .line 68
    .line 69
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)La0/d;
    .locals 1

    .line 1
    const-class v0, La0/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, La0/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[La0/d;
    .locals 1

    .line 1
    sget-object v0, La0/d;->m:[La0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, [La0/d;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [La0/d;

    .line 8
    .line 9
    return-object v0
.end method
