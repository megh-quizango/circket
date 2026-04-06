.class public final synthetic Landroidx/compose/runtime/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/compose/runtime/g;->j:I

    iput-object p3, p0, Landroidx/compose/runtime/g;->m:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/compose/runtime/g;->k:Ljava/lang/Object;

    iput p1, p0, Landroidx/compose/runtime/g;->l:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>([Ljava/lang/Object;ILandroidx/compose/runtime/internal/ComposableLambdaNImpl;)V
    .locals 1

    .line 2
    const/4 v0, 0x4

    iput v0, p0, Landroidx/compose/runtime/g;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/runtime/g;->m:Ljava/lang/Object;

    iput p2, p0, Landroidx/compose/runtime/g;->l:I

    iput-object p3, p0, Landroidx/compose/runtime/g;->k:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Landroidx/compose/runtime/g;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/compose/runtime/g;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, [Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/compose/runtime/g;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroidx/compose/runtime/internal/ComposableLambdaNImpl;

    .line 13
    .line 14
    check-cast p1, Landroidx/compose/runtime/Composer;

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iget v2, p0, Landroidx/compose/runtime/g;->l:I

    .line 23
    .line 24
    invoke-static {v0, v2, v1, p1, p2}, Landroidx/compose/runtime/internal/ComposableLambdaNImpl;->a([Ljava/lang/Object;ILandroidx/compose/runtime/internal/ComposableLambdaNImpl;Landroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :pswitch_0
    iget-object v0, p0, Landroidx/compose/runtime/g;->m:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Landroidx/compose/runtime/internal/ComposableLambdaImpl;

    .line 32
    .line 33
    check-cast p1, Landroidx/compose/runtime/Composer;

    .line 34
    .line 35
    check-cast p2, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    iget-object v1, p0, Landroidx/compose/runtime/g;->k:Ljava/lang/Object;

    .line 42
    .line 43
    iget v2, p0, Landroidx/compose/runtime/g;->l:I

    .line 44
    .line 45
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/runtime/internal/ComposableLambdaImpl;->o(Landroidx/compose/runtime/internal/ComposableLambdaImpl;Ljava/lang/Object;ILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :pswitch_1
    iget-object v0, p0, Landroidx/compose/runtime/g;->m:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Landroidx/compose/runtime/CompositionLocalContext;

    .line 53
    .line 54
    iget-object v1, p0, Landroidx/compose/runtime/g;->k:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v1, Ls9/e;

    .line 57
    .line 58
    check-cast p1, Landroidx/compose/runtime/Composer;

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Integer;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    iget v2, p0, Landroidx/compose/runtime/g;->l:I

    .line 67
    .line 68
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/runtime/CompositionLocalKt;->b(Landroidx/compose/runtime/CompositionLocalContext;Ls9/e;ILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :pswitch_2
    iget-object v0, p0, Landroidx/compose/runtime/g;->m:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, [Landroidx/compose/runtime/ProvidedValue;

    .line 76
    .line 77
    iget-object v1, p0, Landroidx/compose/runtime/g;->k:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v1, Ls9/e;

    .line 80
    .line 81
    check-cast p1, Landroidx/compose/runtime/Composer;

    .line 82
    .line 83
    check-cast p2, Ljava/lang/Integer;

    .line 84
    .line 85
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    iget v2, p0, Landroidx/compose/runtime/g;->l:I

    .line 90
    .line 91
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/runtime/CompositionLocalKt;->c([Landroidx/compose/runtime/ProvidedValue;Ls9/e;ILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    return-object p1

    .line 96
    :pswitch_3
    iget-object v0, p0, Landroidx/compose/runtime/g;->m:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v0, Landroidx/compose/runtime/ProvidedValue;

    .line 99
    .line 100
    iget-object v1, p0, Landroidx/compose/runtime/g;->k:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v1, Ls9/e;

    .line 103
    .line 104
    check-cast p1, Landroidx/compose/runtime/Composer;

    .line 105
    .line 106
    check-cast p2, Ljava/lang/Integer;

    .line 107
    .line 108
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    iget v2, p0, Landroidx/compose/runtime/g;->l:I

    .line 113
    .line 114
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/runtime/CompositionLocalKt;->a(Landroidx/compose/runtime/ProvidedValue;Ls9/e;ILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    return-object p1

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
