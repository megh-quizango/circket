.class public final enum Lx8/l;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final enum j:Lx8/l;

.field public static final synthetic k:[Lx8/l;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lx8/l;

    .line 2
    .line 3
    const-string v1, "COMPLETE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lx8/l;->j:Lx8/l;

    .line 10
    .line 11
    filled-new-array {v0}, [Lx8/l;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lx8/l;->k:[Lx8/l;

    .line 16
    .line 17
    return-void
.end method

.method public static a(Lg8/r;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    sget-object v0, Lx8/l;->j:Lx8/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    invoke-interface {p0}, Lg8/r;->onComplete()V

    .line 7
    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    instance-of v0, p1, Lx8/k;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    check-cast p1, Lx8/k;

    .line 15
    .line 16
    iget-object p1, p1, Lx8/k;->j:Ljava/lang/Throwable;

    .line 17
    .line 18
    invoke-interface {p0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    instance-of v0, p1, Lx8/j;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    check-cast p1, Lx8/j;

    .line 28
    .line 29
    iget-object p1, p1, Lx8/j;->j:Li8/b;

    .line 30
    .line 31
    invoke-interface {p0, p1}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 32
    .line 33
    .line 34
    return v1

    .line 35
    :cond_2
    invoke-interface {p0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return v1
.end method

.method public static valueOf(Ljava/lang/String;)Lx8/l;
    .locals 1

    .line 1
    const-class v0, Lx8/l;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lx8/l;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lx8/l;
    .locals 1

    .line 1
    sget-object v0, Lx8/l;->k:[Lx8/l;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lx8/l;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lx8/l;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NotificationLite.Complete"

    .line 2
    .line 3
    return-object v0
.end method
