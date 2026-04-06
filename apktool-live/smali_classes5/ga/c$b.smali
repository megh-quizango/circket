.class public final Lga/c$b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lea/l2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lga/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final synthetic j:Lea/k;

.field public final k:Lea/i;


# direct methods
.method public constructor <init>(Lea/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lea/i;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>"

    .line 5
    .line 6
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Lea/k;

    .line 11
    .line 12
    iput-object v0, p0, Lga/c$b;->j:Lea/k;

    .line 13
    .line 14
    iput-object p1, p0, Lga/c$b;->k:Lea/i;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final b(Lja/v;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lga/c$b;->j:Lea/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lea/k;->b(Lja/v;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
