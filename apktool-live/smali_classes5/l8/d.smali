.class public final enum Ll8/d;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln8/b;


# static fields
.field public static final enum j:Ll8/d;

.field public static final enum k:Ll8/d;

.field public static final synthetic l:[Ll8/d;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ll8/d;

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
    sput-object v0, Ll8/d;->j:Ll8/d;

    .line 10
    .line 11
    new-instance v1, Ll8/d;

    .line 12
    .line 13
    const-string v2, "NEVER"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Ll8/d;->k:Ll8/d;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [Ll8/d;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Ll8/d;->l:[Ll8/d;

    .line 26
    .line 27
    return-void
.end method

.method public static a(Lg8/r;)V
    .locals 1

    .line 1
    sget-object v0, Ll8/d;->j:Ll8/d;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lg8/r;->onComplete()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static c(Ljava/lang/Throwable;Lg8/r;)V
    .locals 1

    .line 1
    sget-object v0, Ll8/d;->j:Ll8/d;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ll8/d;
    .locals 1

    .line 1
    const-class v0, Ll8/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ll8/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ll8/d;
    .locals 1

    .line 1
    sget-object v0, Ll8/d;->l:[Ll8/d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ll8/d;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ll8/d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b(I)I
    .locals 0

    .line 1
    const/4 p1, 0x2

    .line 2
    return p1
.end method

.method public final clear()V
    .locals 0

    .line 1
    return-void
.end method

.method public final dispose()V
    .locals 0

    .line 1
    return-void
.end method

.method public final isEmpty()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final offer(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Should not be called!"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public final poll()Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
