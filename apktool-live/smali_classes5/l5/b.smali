.class public final enum Ll5/b;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final synthetic $ENTRIES:Ll9/a;

.field private static final synthetic $VALUES:[Ll5/b;

.field public static final enum FAIL_CONFLICT:Ll5/b;

.field public static final enum FAIL_NORETRY:Ll5/b;

.field public static final enum FAIL_PAUSE_OPREPO:Ll5/b;

.field public static final enum FAIL_RETRY:Ll5/b;

.field public static final enum FAIL_UNAUTHORIZED:Ll5/b;

.field public static final enum SUCCESS:Ll5/b;

.field public static final enum SUCCESS_STARTING_ONLY:Ll5/b;


# direct methods
.method private static final synthetic $values()[Ll5/b;
    .locals 7

    .line 1
    sget-object v0, Ll5/b;->SUCCESS:Ll5/b;

    .line 2
    .line 3
    sget-object v1, Ll5/b;->SUCCESS_STARTING_ONLY:Ll5/b;

    .line 4
    .line 5
    sget-object v2, Ll5/b;->FAIL_RETRY:Ll5/b;

    .line 6
    .line 7
    sget-object v3, Ll5/b;->FAIL_NORETRY:Ll5/b;

    .line 8
    .line 9
    sget-object v4, Ll5/b;->FAIL_UNAUTHORIZED:Ll5/b;

    .line 10
    .line 11
    sget-object v5, Ll5/b;->FAIL_CONFLICT:Ll5/b;

    .line 12
    .line 13
    sget-object v6, Ll5/b;->FAIL_PAUSE_OPREPO:Ll5/b;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ll5/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ll5/b;

    .line 2
    .line 3
    const-string v1, "SUCCESS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ll5/b;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ll5/b;->SUCCESS:Ll5/b;

    .line 10
    .line 11
    new-instance v0, Ll5/b;

    .line 12
    .line 13
    const-string v1, "SUCCESS_STARTING_ONLY"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ll5/b;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Ll5/b;->SUCCESS_STARTING_ONLY:Ll5/b;

    .line 20
    .line 21
    new-instance v0, Ll5/b;

    .line 22
    .line 23
    const-string v1, "FAIL_RETRY"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ll5/b;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Ll5/b;->FAIL_RETRY:Ll5/b;

    .line 30
    .line 31
    new-instance v0, Ll5/b;

    .line 32
    .line 33
    const-string v1, "FAIL_NORETRY"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ll5/b;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Ll5/b;->FAIL_NORETRY:Ll5/b;

    .line 40
    .line 41
    new-instance v0, Ll5/b;

    .line 42
    .line 43
    const-string v1, "FAIL_UNAUTHORIZED"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ll5/b;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Ll5/b;->FAIL_UNAUTHORIZED:Ll5/b;

    .line 50
    .line 51
    new-instance v0, Ll5/b;

    .line 52
    .line 53
    const-string v1, "FAIL_CONFLICT"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ll5/b;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Ll5/b;->FAIL_CONFLICT:Ll5/b;

    .line 60
    .line 61
    new-instance v0, Ll5/b;

    .line 62
    .line 63
    const-string v1, "FAIL_PAUSE_OPREPO"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ll5/b;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Ll5/b;->FAIL_PAUSE_OPREPO:Ll5/b;

    .line 70
    .line 71
    invoke-static {}, Ll5/b;->$values()[Ll5/b;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Ll5/b;->$VALUES:[Ll5/b;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/bumptech/glide/d;->E([Ljava/lang/Enum;)Ll9/b;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Ll5/b;->$ENTRIES:Ll9/a;

    .line 82
    .line 83
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getEntries()Ll9/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ll9/a;"
        }
    .end annotation

    .line 1
    sget-object v0, Ll5/b;->$ENTRIES:Ll9/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ll5/b;
    .locals 1

    .line 1
    const-class v0, Ll5/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ll5/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ll5/b;
    .locals 1

    .line 1
    sget-object v0, Ll5/b;->$VALUES:[Ll5/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ll5/b;

    .line 8
    .line 9
    return-object v0
.end method
