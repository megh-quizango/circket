.class public final Lta/r1;
.super Lta/z0;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final c:Lta/r1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lta/r1;

    .line 2
    .line 3
    sget-object v1, Ld9/i0;->k:Ld9/h0;

    .line 4
    .line 5
    const-string v2, "<this>"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lta/s1;->a:Lta/s1;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lta/z0;-><init>(Lpa/b;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lta/r1;->c:Lta/r1;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Object;)I
    .locals 1

    .line 1
    check-cast p1, Ld9/k0;

    .line 2
    .line 3
    iget-object p1, p1, Ld9/k0;->j:[J

    .line 4
    .line 5
    const-string v0, "$this$collectionSize"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    array-length p1, p1

    .line 11
    return p1
.end method

.method public final h(Lsa/c;ILjava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p3, Lta/q1;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lta/z0;->b:Lta/y0;

    .line 9
    .line 10
    invoke-interface {p1, v0, p2}, Lsa/c;->decodeInlineElement(Lra/p;I)Lsa/e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Lsa/e;->decodeLong()J

    .line 15
    .line 16
    .line 17
    move-result-wide p1

    .line 18
    sget-object v0, Ld9/i0;->k:Ld9/h0;

    .line 19
    .line 20
    invoke-static {p3}, Lta/x0;->c(Lta/x0;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p3, Lta/q1;->a:[J

    .line 24
    .line 25
    iget v1, p3, Lta/q1;->b:I

    .line 26
    .line 27
    add-int/lit8 v2, v1, 0x1

    .line 28
    .line 29
    iput v2, p3, Lta/q1;->b:I

    .line 30
    .line 31
    aput-wide p1, v0, v1

    .line 32
    .line 33
    return-void
.end method

.method public final i(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ld9/k0;

    .line 2
    .line 3
    iget-object p1, p1, Ld9/k0;->j:[J

    .line 4
    .line 5
    const-string v0, "$this$toBuilder"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lta/q1;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p1, v1}, Lta/q1;-><init>([JLkotlin/jvm/internal/k;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final l()Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    new-instance v1, Ld9/k0;

    .line 5
    .line 6
    invoke-direct {v1, v0}, Ld9/k0;-><init>([J)V

    .line 7
    .line 8
    .line 9
    return-object v1
.end method

.method public final m(Lsa/d;Ljava/lang/Object;I)V
    .locals 5

    .line 1
    check-cast p2, Ld9/k0;

    .line 2
    .line 3
    iget-object p2, p2, Ld9/k0;->j:[J

    .line 4
    .line 5
    const-string v0, "encoder"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-ge v0, p3, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lta/z0;->b:Lta/y0;

    .line 14
    .line 15
    invoke-interface {p1, v1, v0}, Lsa/d;->encodeInlineElement(Lra/p;I)Lsa/f;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    aget-wide v2, p2, v0

    .line 20
    .line 21
    sget-object v4, Ld9/i0;->k:Ld9/h0;

    .line 22
    .line 23
    invoke-interface {v1, v2, v3}, Lsa/f;->encodeLong(J)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method
