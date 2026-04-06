.class public final enum Lz8/f;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# static fields
.field public static final enum j:Lz8/f;

.field public static final synthetic k:[Lz8/f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lz8/f;

    .line 2
    .line 3
    const-string v1, "INSTANCE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lz8/f;->j:Lz8/f;

    .line 10
    .line 11
    filled-new-array {v0}, [Lz8/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lz8/f;->k:[Lz8/f;

    .line 16
    .line 17
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lz8/f;
    .locals 1

    .line 1
    const-class v0, Lz8/f;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lz8/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lz8/f;
    .locals 1

    .line 1
    sget-object v0, Lz8/f;->k:[Lz8/f;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lz8/f;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lz8/f;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final onComplete()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 0

    .line 1
    return-void
.end method
