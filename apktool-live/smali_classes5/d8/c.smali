.class public final enum Ld8/c;
.super Ljava/lang/Enum;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final enum q:Ld8/c;

.field public static final synthetic r:[Ld8/c;


# instance fields
.field public final j:F

.field public final k:[I

.field public final l:I

.field public final m:I

.field public final n:I

.field public final o:I

.field public final p:I


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, Ld8/c;

    .line 2
    .line 3
    sget-object v4, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->DotsIndicator:[I

    .line 4
    .line 5
    const-string v1, "DotsIndicator"

    .line 6
    .line 7
    invoke-static {v4, v1}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget v5, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->DotsIndicator_dotsColor:I

    .line 11
    .line 12
    sget v6, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->DotsIndicator_dotsSize:I

    .line 13
    .line 14
    sget v7, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->DotsIndicator_dotsSpacing:I

    .line 15
    .line 16
    sget v8, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->DotsIndicator_dotsCornerRadius:I

    .line 17
    .line 18
    sget v9, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->DotsIndicator_dotsClickable:I

    .line 19
    .line 20
    const-string v1, "DEFAULT"

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    const/high16 v3, 0x41000000    # 8.0f

    .line 24
    .line 25
    invoke-direct/range {v0 .. v9}, Ld8/c;-><init>(Ljava/lang/String;IF[IIIIII)V

    .line 26
    .line 27
    .line 28
    sput-object v0, Ld8/c;->q:Ld8/c;

    .line 29
    .line 30
    new-instance v1, Ld8/c;

    .line 31
    .line 32
    sget-object v5, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->SpringDotsIndicator:[I

    .line 33
    .line 34
    const-string v2, "SpringDotsIndicator"

    .line 35
    .line 36
    invoke-static {v5, v2}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget v6, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->SpringDotsIndicator_dotsColor:I

    .line 40
    .line 41
    sget v7, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->SpringDotsIndicator_dotsSize:I

    .line 42
    .line 43
    sget v8, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->SpringDotsIndicator_dotsSpacing:I

    .line 44
    .line 45
    sget v9, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->SpringDotsIndicator_dotsCornerRadius:I

    .line 46
    .line 47
    sget v10, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->SpringDotsIndicator_dotsClickable:I

    .line 48
    .line 49
    const-string v2, "SPRING"

    .line 50
    .line 51
    const/4 v3, 0x1

    .line 52
    const/high16 v4, 0x40800000    # 4.0f

    .line 53
    .line 54
    invoke-direct/range {v1 .. v10}, Ld8/c;-><init>(Ljava/lang/String;IF[IIIIII)V

    .line 55
    .line 56
    .line 57
    new-instance v2, Ld8/c;

    .line 58
    .line 59
    sget-object v6, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->WormDotsIndicator:[I

    .line 60
    .line 61
    const-string v3, "WormDotsIndicator"

    .line 62
    .line 63
    invoke-static {v6, v3}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    sget v7, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->WormDotsIndicator_dotsColor:I

    .line 67
    .line 68
    sget v8, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->WormDotsIndicator_dotsSize:I

    .line 69
    .line 70
    sget v9, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->WormDotsIndicator_dotsSpacing:I

    .line 71
    .line 72
    sget v10, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->WormDotsIndicator_dotsCornerRadius:I

    .line 73
    .line 74
    sget v11, Lcom/tbuonomo/viewpagerdotsindicator/R$styleable;->WormDotsIndicator_dotsClickable:I

    .line 75
    .line 76
    const-string v3, "WORM"

    .line 77
    .line 78
    const/4 v4, 0x2

    .line 79
    const/high16 v5, 0x40800000    # 4.0f

    .line 80
    .line 81
    invoke-direct/range {v2 .. v11}, Ld8/c;-><init>(Ljava/lang/String;IF[IIIIII)V

    .line 82
    .line 83
    .line 84
    filled-new-array {v0, v1, v2}, [Ld8/c;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    sput-object v0, Ld8/c;->r:[Ld8/c;

    .line 89
    .line 90
    invoke-static {v0}, Lcom/bumptech/glide/d;->E([Ljava/lang/Enum;)Ll9/b;

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IF[IIIIII)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Ld8/c;->j:F

    .line 5
    .line 6
    iput-object p4, p0, Ld8/c;->k:[I

    .line 7
    .line 8
    iput p5, p0, Ld8/c;->l:I

    .line 9
    .line 10
    iput p6, p0, Ld8/c;->m:I

    .line 11
    .line 12
    iput p7, p0, Ld8/c;->n:I

    .line 13
    .line 14
    iput p8, p0, Ld8/c;->o:I

    .line 15
    .line 16
    iput p9, p0, Ld8/c;->p:I

    .line 17
    .line 18
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ld8/c;
    .locals 1

    .line 1
    const-class v0, Ld8/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ld8/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ld8/c;
    .locals 1

    .line 1
    sget-object v0, Ld8/c;->r:[Ld8/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ld8/c;

    .line 8
    .line 9
    return-object v0
.end method
