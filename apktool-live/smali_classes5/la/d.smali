.class public final Lla/d;
.super Lla/g;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final k:Lla/d;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lla/d;

    .line 2
    .line 3
    sget v1, Lla/k;->c:I

    .line 4
    .line 5
    sget v2, Lla/k;->d:I

    .line 6
    .line 7
    sget-wide v3, Lla/k;->e:J

    .line 8
    .line 9
    sget-object v5, Lla/k;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct/range {v0 .. v5}, Lla/g;-><init>(IIJLjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lla/d;->k:Lla/d;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Dispatchers.Default cannot be closed"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final limitedParallelism(ILjava/lang/String;)Lea/y;
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/bumptech/glide/d;->w(I)V

    .line 2
    .line 3
    .line 4
    sget v0, Lla/k;->c:I

    .line 5
    .line 6
    if-lt p1, v0, :cond_1

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    new-instance p1, Lja/r;

    .line 11
    .line 12
    invoke-direct {p1, p0, p2}, Lja/r;-><init>(Lea/y;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    return-object p0

    .line 17
    :cond_1
    invoke-super {p0, p1, p2}, Lea/y;->limitedParallelism(ILjava/lang/String;)Lea/y;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Dispatchers.Default"

    .line 2
    .line 3
    return-object v0
.end method
