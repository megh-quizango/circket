.class public final Lea/z0$a;
.super Li9/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lea/z0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/k;)V
    .locals 2

    .line 1
    sget-object p1, Lea/y;->Key:Lea/y$a;

    .line 2
    .line 3
    new-instance v0, Landroidx/compose/ui/text/f;

    .line 4
    .line 5
    const/16 v1, 0xa

    .line 6
    .line 7
    invoke-direct {v0, v1}, Landroidx/compose/ui/text/f;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p1, v0}, Li9/b;-><init>(Li9/i;Ls9/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
