.class public final enum Ls5/c;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls5/c$a;
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Ll9/a;

.field private static final synthetic $VALUES:[Ls5/c;

.field public static final Companion:Ls5/c$a;

.field public static final enum DEBUG:Ls5/c;

.field public static final enum ERROR:Ls5/c;

.field public static final enum FATAL:Ls5/c;

.field public static final enum INFO:Ls5/c;

.field public static final enum NONE:Ls5/c;

.field public static final enum VERBOSE:Ls5/c;

.field public static final enum WARN:Ls5/c;


# direct methods
.method private static final synthetic $values()[Ls5/c;
    .locals 7

    .line 1
    sget-object v0, Ls5/c;->NONE:Ls5/c;

    .line 2
    .line 3
    sget-object v1, Ls5/c;->FATAL:Ls5/c;

    .line 4
    .line 5
    sget-object v2, Ls5/c;->ERROR:Ls5/c;

    .line 6
    .line 7
    sget-object v3, Ls5/c;->WARN:Ls5/c;

    .line 8
    .line 9
    sget-object v4, Ls5/c;->INFO:Ls5/c;

    .line 10
    .line 11
    sget-object v5, Ls5/c;->DEBUG:Ls5/c;

    .line 12
    .line 13
    sget-object v6, Ls5/c;->VERBOSE:Ls5/c;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ls5/c;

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
    new-instance v0, Ls5/c;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ls5/c;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ls5/c;->NONE:Ls5/c;

    .line 10
    .line 11
    new-instance v0, Ls5/c;

    .line 12
    .line 13
    const-string v1, "FATAL"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ls5/c;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Ls5/c;->FATAL:Ls5/c;

    .line 20
    .line 21
    new-instance v0, Ls5/c;

    .line 22
    .line 23
    const-string v1, "ERROR"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ls5/c;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Ls5/c;->ERROR:Ls5/c;

    .line 30
    .line 31
    new-instance v0, Ls5/c;

    .line 32
    .line 33
    const-string v1, "WARN"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ls5/c;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Ls5/c;->WARN:Ls5/c;

    .line 40
    .line 41
    new-instance v0, Ls5/c;

    .line 42
    .line 43
    const-string v1, "INFO"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ls5/c;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Ls5/c;->INFO:Ls5/c;

    .line 50
    .line 51
    new-instance v0, Ls5/c;

    .line 52
    .line 53
    const-string v1, "DEBUG"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ls5/c;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Ls5/c;->DEBUG:Ls5/c;

    .line 60
    .line 61
    new-instance v0, Ls5/c;

    .line 62
    .line 63
    const-string v1, "VERBOSE"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ls5/c;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Ls5/c;->VERBOSE:Ls5/c;

    .line 70
    .line 71
    invoke-static {}, Ls5/c;->$values()[Ls5/c;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Ls5/c;->$VALUES:[Ls5/c;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/bumptech/glide/d;->E([Ljava/lang/Enum;)Ll9/b;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Ls5/c;->$ENTRIES:Ll9/a;

    .line 82
    .line 83
    new-instance v0, Ls5/c$a;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-direct {v0, v1}, Ls5/c$a;-><init>(Lkotlin/jvm/internal/k;)V

    .line 87
    .line 88
    .line 89
    sput-object v0, Ls5/c;->Companion:Ls5/c$a;

    .line 90
    .line 91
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

.method public static final fromInt(I)Ls5/c;
    .locals 1

    .line 1
    sget-object v0, Ls5/c;->Companion:Ls5/c$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ls5/c$a;->fromInt(I)Ls5/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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
    sget-object v0, Ls5/c;->$ENTRIES:Ll9/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ls5/c;
    .locals 1

    .line 1
    const-class v0, Ls5/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ls5/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ls5/c;
    .locals 1

    .line 1
    sget-object v0, Ls5/c;->$VALUES:[Ls5/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ls5/c;

    .line 8
    .line 9
    return-object v0
.end method
