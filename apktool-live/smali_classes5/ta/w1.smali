.class public final Lta/w1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lpa/b;


# static fields
.field public static final b:Lta/w1;


# instance fields
.field public final synthetic a:Lta/s0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lta/w1;

    .line 2
    .line 3
    invoke-direct {v0}, Lta/w1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lta/w1;->b:Lta/w1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lta/s0;

    .line 5
    .line 6
    const-string v1, "kotlin.Unit"

    .line 7
    .line 8
    sget-object v2, Ld9/r0;->a:Ld9/r0;

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Lta/s0;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lta/w1;->a:Lta/s0;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final deserialize(Lsa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lta/w1;->a:Lta/s0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lta/s0;->deserialize(Lsa/e;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 12
    .line 13
    return-object p1
.end method

.method public final getDescriptor()Lra/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lta/w1;->a:Lta/s0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lta/s0;->getDescriptor()Lra/p;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final serialize(Lsa/f;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Ld9/r0;

    .line 2
    .line 3
    const-string v0, "value"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lta/w1;->a:Lta/s0;

    .line 9
    .line 10
    invoke-virtual {v0, p1, p2}, Lta/s0;->serialize(Lsa/f;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
