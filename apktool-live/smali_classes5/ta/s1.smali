.class public final Lta/s1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lpa/b;


# static fields
.field public static final a:Lta/s1;

.field public static final b:Lta/a0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lta/s1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lta/s1;->a:Lta/s1;

    .line 7
    .line 8
    const-string v0, "kotlin.ULong"

    .line 9
    .line 10
    sget-object v1, Lta/k0;->a:Lta/k0;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lta/u0;->a(Ljava/lang/String;Lpa/b;)Lta/a0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lta/s1;->b:Lta/a0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final deserialize(Lsa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-string v0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lta/s1;->b:Lta/a0;

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lsa/e;->decodeInline(Lra/p;)Lsa/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Lsa/e;->decodeLong()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    new-instance p1, Ld9/i0;

    .line 17
    .line 18
    invoke-direct {p1, v0, v1}, Ld9/i0;-><init>(J)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public final getDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Lta/s1;->b:Lta/a0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final serialize(Lsa/f;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p2, Ld9/i0;

    .line 2
    .line 3
    iget-wide v0, p2, Ld9/i0;->j:J

    .line 4
    .line 5
    sget-object p2, Lta/s1;->b:Lta/a0;

    .line 6
    .line 7
    invoke-interface {p1, p2}, Lsa/f;->encodeInline(Lra/p;)Lsa/f;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1, v0, v1}, Lsa/f;->encodeLong(J)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
