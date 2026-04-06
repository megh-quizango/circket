.class public final synthetic Landroidx/compose/ui/text/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:J

.field public final synthetic k:[F

.field public final synthetic l:Lkotlin/jvm/internal/j0;

.field public final synthetic m:Lkotlin/jvm/internal/i0;


# direct methods
.method public synthetic constructor <init>(J[FLkotlin/jvm/internal/j0;Lkotlin/jvm/internal/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Landroidx/compose/ui/text/b;->j:J

    .line 5
    .line 6
    iput-object p3, p0, Landroidx/compose/ui/text/b;->k:[F

    .line 7
    .line 8
    iput-object p4, p0, Landroidx/compose/ui/text/b;->l:Lkotlin/jvm/internal/j0;

    .line 9
    .line 10
    iput-object p5, p0, Landroidx/compose/ui/text/b;->m:Lkotlin/jvm/internal/i0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v4, p0, Landroidx/compose/ui/text/b;->m:Lkotlin/jvm/internal/i0;

    .line 2
    .line 3
    move-object v5, p1

    .line 4
    check-cast v5, Landroidx/compose/ui/text/ParagraphInfo;

    .line 5
    .line 6
    iget-wide v0, p0, Landroidx/compose/ui/text/b;->j:J

    .line 7
    .line 8
    iget-object v2, p0, Landroidx/compose/ui/text/b;->k:[F

    .line 9
    .line 10
    iget-object v3, p0, Landroidx/compose/ui/text/b;->l:Lkotlin/jvm/internal/j0;

    .line 11
    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/text/MultiParagraph;->a(J[FLkotlin/jvm/internal/j0;Lkotlin/jvm/internal/i0;Landroidx/compose/ui/text/ParagraphInfo;)Ld9/r0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
