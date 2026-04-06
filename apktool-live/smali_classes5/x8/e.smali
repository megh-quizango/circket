.class public final enum Lx8/e;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/g;
.implements Lg8/r;
.implements Lg8/i;
.implements Lg8/x;
.implements Lg8/c;
.implements Lza/b;
.implements Li8/b;


# static fields
.field public static final enum j:Lx8/e;

.field public static final synthetic k:[Lx8/e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lx8/e;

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
    sput-object v0, Lx8/e;->j:Lx8/e;

    .line 10
    .line 11
    filled-new-array {v0}, [Lx8/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lx8/e;->k:[Lx8/e;

    .line 16
    .line 17
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lx8/e;
    .locals 1

    .line 1
    const-class v0, Lx8/e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lx8/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lx8/e;
    .locals 1

    .line 1
    sget-object v0, Lx8/e;->k:[Lx8/e;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lx8/e;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lx8/e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a(Lza/b;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lza/b;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final cancel()V
    .locals 0

    .line 1
    return-void
.end method

.method public final dispose()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onComplete()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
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
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final request(J)V
    .locals 0

    .line 1
    return-void
.end method
