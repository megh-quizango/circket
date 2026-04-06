.class final Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;
.super Lk9/i;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/DragGestureDetectorKt;->detectDragGestures(Landroidx/compose/ui/input/pointer/PointerInputScope;Ls9/f;Ls9/c;Ls9/a;Ls9/a;Landroidx/compose/foundation/gestures/Orientation;Ls9/e;Li9/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk9/i;",
        "Ls9/e;"
    }
.end annotation

.annotation runtime Lk9/e;
    c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9"
    f = "DragGestureDetector.kt"
    l = {
        0xf7,
        0xfd,
        0x3cc,
        0x3f6,
        0x401
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $onDrag:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $onDragCancel:Ls9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/a;"
        }
    .end annotation
.end field

.field final synthetic $onDragEnd:Ls9/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/c;"
        }
    .end annotation
.end field

.field final synthetic $onDragStart:Ls9/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/f;"
        }
    .end annotation
.end field

.field final synthetic $orientationLock:Landroidx/compose/foundation/gestures/Orientation;

.field final synthetic $overSlop:Lkotlin/jvm/internal/k0;

.field final synthetic $shouldAwaitTouchSlop:Ls9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/a;"
        }
    .end annotation
.end field

.field F$0:F

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

.field L$6:Ljava/lang/Object;

.field Z$0:Z

.field label:I


# direct methods
.method public constructor <init>(Ls9/a;Lkotlin/jvm/internal/k0;Landroidx/compose/foundation/gestures/Orientation;Ls9/f;Ls9/e;Ls9/a;Ls9/c;Li9/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            "Lkotlin/jvm/internal/k0;",
            "Landroidx/compose/foundation/gestures/Orientation;",
            "Ls9/f;",
            "Ls9/e;",
            "Ls9/a;",
            "Ls9/c;",
            "Li9/e<",
            "-",
            "Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$shouldAwaitTouchSlop:Ls9/a;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$overSlop:Lkotlin/jvm/internal/k0;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$orientationLock:Landroidx/compose/foundation/gestures/Orientation;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDragStart:Ls9/f;

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDrag:Ls9/e;

    .line 10
    .line 11
    iput-object p6, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDragCancel:Ls9/a;

    .line 12
    .line 13
    iput-object p7, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDragEnd:Ls9/c;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lk9/i;-><init>(ILi9/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Li9/e;)Li9/e;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Li9/e<",
            "*>;)",
            "Li9/e<",
            "Ld9/r0;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$shouldAwaitTouchSlop:Ls9/a;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$overSlop:Lkotlin/jvm/internal/k0;

    .line 6
    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$orientationLock:Landroidx/compose/foundation/gestures/Orientation;

    .line 8
    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDragStart:Ls9/f;

    .line 10
    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDrag:Ls9/e;

    .line 12
    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDragCancel:Ls9/a;

    .line 14
    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDragEnd:Ls9/c;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;-><init>(Ls9/a;Lkotlin/jvm/internal/k0;Landroidx/compose/foundation/gestures/Orientation;Ls9/f;Ls9/e;Ls9/a;Ls9/c;Li9/e;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 22
    .line 23
    return-object v0
.end method

.method public final invoke(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Li9/e;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    move-result-object p1

    check-cast p1, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;

    sget-object p2, Ld9/r0;->a:Ld9/r0;

    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    check-cast p2, Li9/e;

    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->invoke(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Li9/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v3, p0

    .line 2
    .line 3
    sget-object v6, Lj9/a;->j:Lj9/a;

    .line 4
    .line 5
    iget v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->label:I

    .line 6
    .line 7
    const/4 v7, 0x5

    .line 8
    const/4 v8, 0x4

    .line 9
    const/4 v9, 0x3

    .line 10
    const/4 v1, 0x2

    .line 11
    const/4 v10, 0x0

    .line 12
    const/4 v11, 0x1

    .line 13
    const/4 v12, 0x0

    .line 14
    if-eqz v0, :cond_5

    .line 15
    .line 16
    if-eq v0, v11, :cond_4

    .line 17
    .line 18
    if-eq v0, v1, :cond_3

    .line 19
    .line 20
    if-eq v0, v9, :cond_2

    .line 21
    .line 22
    if-eq v0, v8, :cond_1

    .line 23
    .line 24
    if-ne v0, v7, :cond_0

    .line 25
    .line 26
    iget-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$4:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lkotlin/jvm/internal/k0;

    .line 29
    .line 30
    iget-object v1, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$3:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    .line 33
    .line 34
    iget-object v2, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$2:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v2, Landroidx/compose/foundation/gestures/Orientation;

    .line 37
    .line 38
    iget-object v4, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$1:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v4, Ls9/e;

    .line 41
    .line 42
    iget-object v5, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v5, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    .line 45
    .line 46
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object/from16 v10, p1

    .line 50
    .line 51
    move v8, v7

    .line 52
    move v9, v11

    .line 53
    move-object v7, v12

    .line 54
    goto/16 :goto_13

    .line 55
    .line 56
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v0

    .line 64
    :cond_1
    iget v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->F$0:F

    .line 65
    .line 66
    iget-object v1, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$6:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v1, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 69
    .line 70
    iget-object v2, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$5:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v2, Landroidx/compose/foundation/gestures/TouchSlopDetector;

    .line 73
    .line 74
    iget-object v4, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$4:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v4, Lkotlin/jvm/internal/k0;

    .line 77
    .line 78
    iget-object v5, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$3:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v5, Lkotlin/jvm/internal/k0;

    .line 81
    .line 82
    iget-object v13, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$2:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v13, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    .line 85
    .line 86
    iget-object v14, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$1:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v14, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 89
    .line 90
    iget-object v15, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v15, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    .line 93
    .line 94
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    move-object v7, v15

    .line 98
    move-object v15, v4

    .line 99
    move-object v4, v7

    .line 100
    move-object v7, v5

    .line 101
    move v9, v8

    .line 102
    move-object v5, v2

    .line 103
    move-object v2, v13

    .line 104
    goto/16 :goto_c

    .line 105
    .line 106
    :cond_2
    iget v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->F$0:F

    .line 107
    .line 108
    iget-object v1, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$5:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v1, Landroidx/compose/foundation/gestures/TouchSlopDetector;

    .line 111
    .line 112
    iget-object v2, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$4:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v2, Lkotlin/jvm/internal/k0;

    .line 115
    .line 116
    iget-object v4, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$3:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v4, Lkotlin/jvm/internal/k0;

    .line 119
    .line 120
    iget-object v5, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$2:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v5, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    .line 123
    .line 124
    iget-object v13, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$1:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v13, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 127
    .line 128
    iget-object v14, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v14, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    .line 131
    .line 132
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    move-object v15, v14

    .line 136
    move-object v14, v4

    .line 137
    move-object v4, v15

    .line 138
    move-object v15, v2

    .line 139
    move-object v2, v5

    .line 140
    move-object v5, v1

    .line 141
    move-object v1, v13

    .line 142
    move-object/from16 v13, p1

    .line 143
    .line 144
    goto/16 :goto_4

    .line 145
    .line 146
    :cond_3
    iget-boolean v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->Z$0:Z

    .line 147
    .line 148
    iget-object v1, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$1:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v1, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 151
    .line 152
    iget-object v2, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v2, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    .line 155
    .line 156
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    move-object v13, v1

    .line 160
    move-object/from16 v1, p1

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_4
    iget-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    .line 166
    .line 167
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    move-object/from16 v2, p1

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_5
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    iget-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v0, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;

    .line 179
    .line 180
    sget-object v2, Landroidx/compose/ui/input/pointer/PointerEventPass;->Initial:Landroidx/compose/ui/input/pointer/PointerEventPass;

    .line 181
    .line 182
    iput-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 183
    .line 184
    iput v11, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->label:I

    .line 185
    .line 186
    invoke-static {v0, v10, v2, v3}, Landroidx/compose/foundation/gestures/TapGestureDetectorKt;->awaitFirstDown(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;ZLandroidx/compose/ui/input/pointer/PointerEventPass;Li9/e;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    if-ne v2, v6, :cond_6

    .line 191
    .line 192
    goto/16 :goto_12

    .line 193
    .line 194
    :cond_6
    :goto_0
    move-object v13, v2

    .line 195
    check-cast v13, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 196
    .line 197
    iget-object v2, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$shouldAwaitTouchSlop:Ls9/a;

    .line 198
    .line 199
    invoke-interface {v2}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    check-cast v2, Ljava/lang/Boolean;

    .line 204
    .line 205
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 206
    .line 207
    .line 208
    move-result v14

    .line 209
    if-nez v14, :cond_7

    .line 210
    .line 211
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/PointerInputChange;->consume()V

    .line 212
    .line 213
    .line 214
    :cond_7
    iput-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 215
    .line 216
    iput-object v13, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$1:Ljava/lang/Object;

    .line 217
    .line 218
    iput-boolean v14, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->Z$0:Z

    .line 219
    .line 220
    iput v1, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->label:I

    .line 221
    .line 222
    const/4 v1, 0x0

    .line 223
    const/4 v2, 0x0

    .line 224
    const/4 v4, 0x2

    .line 225
    const/4 v5, 0x0

    .line 226
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/TapGestureDetectorKt;->awaitFirstDown$default(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;ZLandroidx/compose/ui/input/pointer/PointerEventPass;Li9/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    if-ne v1, v6, :cond_8

    .line 231
    .line 232
    goto/16 :goto_12

    .line 233
    .line 234
    :cond_8
    move-object v2, v0

    .line 235
    move v0, v14

    .line 236
    :goto_1
    check-cast v1, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 237
    .line 238
    iget-object v4, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$overSlop:Lkotlin/jvm/internal/k0;

    .line 239
    .line 240
    sget-object v5, Landroidx/compose/ui/geometry/Offset;->Companion:Landroidx/compose/ui/geometry/Offset$Companion;

    .line 241
    .line 242
    invoke-virtual {v5}, Landroidx/compose/ui/geometry/Offset$Companion;->getZero-F1C5BW0()J

    .line 243
    .line 244
    .line 245
    move-result-wide v14

    .line 246
    iput-wide v14, v4, Lkotlin/jvm/internal/k0;->j:J

    .line 247
    .line 248
    if-eqz v0, :cond_18

    .line 249
    .line 250
    :goto_2
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getId-J3iCeTQ()J

    .line 251
    .line 252
    .line 253
    move-result-wide v4

    .line 254
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getType-T8wyACA()I

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    iget-object v13, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$orientationLock:Landroidx/compose/foundation/gestures/Orientation;

    .line 259
    .line 260
    iget-object v14, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$overSlop:Lkotlin/jvm/internal/k0;

    .line 261
    .line 262
    invoke-interface {v2}, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;->getCurrentEvent()Landroidx/compose/ui/input/pointer/PointerEvent;

    .line 263
    .line 264
    .line 265
    move-result-object v15

    .line 266
    invoke-static {v15, v4, v5}, Landroidx/compose/foundation/gestures/DragGestureDetectorKt;->access$isPointerUp-DmW0f2w(Landroidx/compose/ui/input/pointer/PointerEvent;J)Z

    .line 267
    .line 268
    .line 269
    move-result v15

    .line 270
    if-eqz v15, :cond_9

    .line 271
    .line 272
    move v9, v8

    .line 273
    move-object v13, v12

    .line 274
    goto/16 :goto_d

    .line 275
    .line 276
    :cond_9
    invoke-interface {v2}, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;->getViewConfiguration()Landroidx/compose/ui/platform/ViewConfiguration;

    .line 277
    .line 278
    .line 279
    move-result-object v15

    .line 280
    invoke-static {v15, v0}, Landroidx/compose/foundation/gestures/DragGestureDetectorKt;->pointerSlop-E8SPZFQ(Landroidx/compose/ui/platform/ViewConfiguration;I)F

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    new-instance v15, Lkotlin/jvm/internal/k0;

    .line 285
    .line 286
    invoke-direct {v15}, Lkotlin/jvm/internal/k0;-><init>()V

    .line 287
    .line 288
    .line 289
    iput-wide v4, v15, Lkotlin/jvm/internal/k0;->j:J

    .line 290
    .line 291
    new-instance v4, Landroidx/compose/foundation/gestures/TouchSlopDetector;

    .line 292
    .line 293
    invoke-direct {v4, v13}, Landroidx/compose/foundation/gestures/TouchSlopDetector;-><init>(Landroidx/compose/foundation/gestures/Orientation;)V

    .line 294
    .line 295
    .line 296
    move-object v5, v4

    .line 297
    move-object v4, v2

    .line 298
    :goto_3
    iput-object v4, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 299
    .line 300
    iput-object v1, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$1:Ljava/lang/Object;

    .line 301
    .line 302
    iput-object v2, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$2:Ljava/lang/Object;

    .line 303
    .line 304
    iput-object v14, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$3:Ljava/lang/Object;

    .line 305
    .line 306
    iput-object v15, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$4:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object v5, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$5:Ljava/lang/Object;

    .line 309
    .line 310
    iput-object v12, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$6:Ljava/lang/Object;

    .line 311
    .line 312
    iput v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->F$0:F

    .line 313
    .line 314
    iput v9, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->label:I

    .line 315
    .line 316
    invoke-static {v2, v12, v3, v11, v12}, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;->awaitPointerEvent$default(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerEventPass;Li9/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v13

    .line 320
    if-ne v13, v6, :cond_a

    .line 321
    .line 322
    goto/16 :goto_12

    .line 323
    .line 324
    :cond_a
    :goto_4
    check-cast v13, Landroidx/compose/ui/input/pointer/PointerEvent;

    .line 325
    .line 326
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/PointerEvent;->getChanges()Ljava/util/List;

    .line 327
    .line 328
    .line 329
    move-result-object v9

    .line 330
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 331
    .line 332
    .line 333
    move-result v10

    .line 334
    const/4 v11, 0x0

    .line 335
    :goto_5
    if-ge v11, v10, :cond_c

    .line 336
    .line 337
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v16

    .line 341
    move-object/from16 v17, v16

    .line 342
    .line 343
    check-cast v17, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 344
    .line 345
    move-object/from16 p1, v13

    .line 346
    .line 347
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getId-J3iCeTQ()J

    .line 348
    .line 349
    .line 350
    move-result-wide v12

    .line 351
    iget-wide v7, v15, Lkotlin/jvm/internal/k0;->j:J

    .line 352
    .line 353
    invoke-static {v12, v13, v7, v8}, Landroidx/compose/ui/input/pointer/PointerId;->equals-impl0(JJ)Z

    .line 354
    .line 355
    .line 356
    move-result v7

    .line 357
    if-eqz v7, :cond_b

    .line 358
    .line 359
    goto :goto_6

    .line 360
    :cond_b
    add-int/lit8 v11, v11, 0x1

    .line 361
    .line 362
    move-object/from16 v13, p1

    .line 363
    .line 364
    const/4 v7, 0x5

    .line 365
    const/4 v8, 0x4

    .line 366
    const/4 v12, 0x0

    .line 367
    goto :goto_5

    .line 368
    :cond_c
    move-object/from16 p1, v13

    .line 369
    .line 370
    const/16 v16, 0x0

    .line 371
    .line 372
    :goto_6
    move-object/from16 v7, v16

    .line 373
    .line 374
    check-cast v7, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 375
    .line 376
    if-nez v7, :cond_d

    .line 377
    .line 378
    :goto_7
    move-object v2, v4

    .line 379
    const/4 v9, 0x4

    .line 380
    :goto_8
    const/4 v13, 0x0

    .line 381
    goto/16 :goto_d

    .line 382
    .line 383
    :cond_d
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/PointerInputChange;->isConsumed()Z

    .line 384
    .line 385
    .line 386
    move-result v8

    .line 387
    if-eqz v8, :cond_e

    .line 388
    .line 389
    goto :goto_7

    .line 390
    :cond_e
    invoke-static {v7}, Landroidx/compose/ui/input/pointer/PointerEventKt;->changedToUpIgnoreConsumed(Landroidx/compose/ui/input/pointer/PointerInputChange;)Z

    .line 391
    .line 392
    .line 393
    move-result v8

    .line 394
    if-eqz v8, :cond_12

    .line 395
    .line 396
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/PointerEvent;->getChanges()Ljava/util/List;

    .line 397
    .line 398
    .line 399
    move-result-object v7

    .line 400
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 401
    .line 402
    .line 403
    move-result v8

    .line 404
    const/4 v9, 0x0

    .line 405
    :goto_9
    if-ge v9, v8, :cond_10

    .line 406
    .line 407
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v10

    .line 411
    move-object v11, v10

    .line 412
    check-cast v11, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 413
    .line 414
    invoke-virtual {v11}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getPressed()Z

    .line 415
    .line 416
    .line 417
    move-result v11

    .line 418
    if-eqz v11, :cond_f

    .line 419
    .line 420
    goto :goto_a

    .line 421
    :cond_f
    add-int/lit8 v9, v9, 0x1

    .line 422
    .line 423
    goto :goto_9

    .line 424
    :cond_10
    const/4 v10, 0x0

    .line 425
    :goto_a
    check-cast v10, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 426
    .line 427
    if-nez v10, :cond_11

    .line 428
    .line 429
    goto :goto_7

    .line 430
    :cond_11
    invoke-virtual {v10}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getId-J3iCeTQ()J

    .line 431
    .line 432
    .line 433
    move-result-wide v7

    .line 434
    iput-wide v7, v15, Lkotlin/jvm/internal/k0;->j:J

    .line 435
    .line 436
    goto :goto_b

    .line 437
    :cond_12
    invoke-virtual {v5, v7, v0}, Landroidx/compose/foundation/gestures/TouchSlopDetector;->addPointerInputChange-GcwITfU(Landroidx/compose/ui/input/pointer/PointerInputChange;F)Landroidx/compose/ui/geometry/Offset;

    .line 438
    .line 439
    .line 440
    move-result-object v8

    .line 441
    if-eqz v8, :cond_14

    .line 442
    .line 443
    invoke-virtual {v8}, Landroidx/compose/ui/geometry/Offset;->unbox-impl()J

    .line 444
    .line 445
    .line 446
    move-result-wide v8

    .line 447
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/PointerInputChange;->consume()V

    .line 448
    .line 449
    .line 450
    iput-wide v8, v14, Lkotlin/jvm/internal/k0;->j:J

    .line 451
    .line 452
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/PointerInputChange;->isConsumed()Z

    .line 453
    .line 454
    .line 455
    move-result v8

    .line 456
    if-eqz v8, :cond_13

    .line 457
    .line 458
    move-object v2, v4

    .line 459
    move-object v13, v7

    .line 460
    const/4 v9, 0x4

    .line 461
    goto :goto_d

    .line 462
    :cond_13
    invoke-virtual {v5}, Landroidx/compose/foundation/gestures/TouchSlopDetector;->reset()V

    .line 463
    .line 464
    .line 465
    :goto_b
    const/4 v7, 0x5

    .line 466
    const/4 v8, 0x4

    .line 467
    const/4 v9, 0x3

    .line 468
    const/4 v10, 0x0

    .line 469
    const/4 v11, 0x1

    .line 470
    const/4 v12, 0x0

    .line 471
    goto/16 :goto_3

    .line 472
    .line 473
    :cond_14
    sget-object v8, Landroidx/compose/ui/input/pointer/PointerEventPass;->Final:Landroidx/compose/ui/input/pointer/PointerEventPass;

    .line 474
    .line 475
    iput-object v4, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 476
    .line 477
    iput-object v1, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$1:Ljava/lang/Object;

    .line 478
    .line 479
    iput-object v2, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$2:Ljava/lang/Object;

    .line 480
    .line 481
    iput-object v14, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$3:Ljava/lang/Object;

    .line 482
    .line 483
    iput-object v15, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$4:Ljava/lang/Object;

    .line 484
    .line 485
    iput-object v5, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$5:Ljava/lang/Object;

    .line 486
    .line 487
    iput-object v7, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$6:Ljava/lang/Object;

    .line 488
    .line 489
    iput v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->F$0:F

    .line 490
    .line 491
    const/4 v9, 0x4

    .line 492
    iput v9, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->label:I

    .line 493
    .line 494
    invoke-interface {v2, v8, v3}, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;->awaitPointerEvent(Landroidx/compose/ui/input/pointer/PointerEventPass;Li9/e;)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v8

    .line 498
    if-ne v8, v6, :cond_15

    .line 499
    .line 500
    goto/16 :goto_12

    .line 501
    .line 502
    :cond_15
    move-object/from16 v18, v14

    .line 503
    .line 504
    move-object v14, v1

    .line 505
    move-object v1, v7

    .line 506
    move-object/from16 v7, v18

    .line 507
    .line 508
    :goto_c
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/PointerInputChange;->isConsumed()Z

    .line 509
    .line 510
    .line 511
    move-result v1

    .line 512
    if-eqz v1, :cond_17

    .line 513
    .line 514
    move-object v2, v4

    .line 515
    move-object v1, v14

    .line 516
    goto/16 :goto_8

    .line 517
    .line 518
    :goto_d
    if-eqz v13, :cond_18

    .line 519
    .line 520
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/PointerInputChange;->isConsumed()Z

    .line 521
    .line 522
    .line 523
    move-result v0

    .line 524
    if-eqz v0, :cond_16

    .line 525
    .line 526
    goto :goto_e

    .line 527
    :cond_16
    move v8, v9

    .line 528
    const/4 v7, 0x5

    .line 529
    const/4 v9, 0x3

    .line 530
    const/4 v10, 0x0

    .line 531
    const/4 v11, 0x1

    .line 532
    const/4 v12, 0x0

    .line 533
    goto/16 :goto_2

    .line 534
    .line 535
    :cond_17
    move v8, v9

    .line 536
    move-object v1, v14

    .line 537
    const/4 v9, 0x3

    .line 538
    const/4 v10, 0x0

    .line 539
    const/4 v11, 0x1

    .line 540
    const/4 v12, 0x0

    .line 541
    move-object v14, v7

    .line 542
    const/4 v7, 0x5

    .line 543
    goto/16 :goto_3

    .line 544
    .line 545
    :cond_18
    :goto_e
    if-eqz v13, :cond_2a

    .line 546
    .line 547
    iget-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDragStart:Ls9/f;

    .line 548
    .line 549
    iget-object v4, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$overSlop:Lkotlin/jvm/internal/k0;

    .line 550
    .line 551
    iget-wide v4, v4, Lkotlin/jvm/internal/k0;->j:J

    .line 552
    .line 553
    invoke-static {v4, v5}, Landroidx/compose/ui/geometry/Offset;->box-impl(J)Landroidx/compose/ui/geometry/Offset;

    .line 554
    .line 555
    .line 556
    move-result-object v4

    .line 557
    invoke-interface {v0, v1, v13, v4}, Ls9/f;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    iget-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDrag:Ls9/e;

    .line 561
    .line 562
    iget-object v1, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$overSlop:Lkotlin/jvm/internal/k0;

    .line 563
    .line 564
    iget-wide v4, v1, Lkotlin/jvm/internal/k0;->j:J

    .line 565
    .line 566
    invoke-static {v4, v5}, Landroidx/compose/ui/geometry/Offset;->box-impl(J)Landroidx/compose/ui/geometry/Offset;

    .line 567
    .line 568
    .line 569
    move-result-object v1

    .line 570
    invoke-interface {v0, v13, v1}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    invoke-virtual {v13}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getId-J3iCeTQ()J

    .line 574
    .line 575
    .line 576
    move-result-wide v0

    .line 577
    iget-object v4, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDrag:Ls9/e;

    .line 578
    .line 579
    iget-object v5, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$orientationLock:Landroidx/compose/foundation/gestures/Orientation;

    .line 580
    .line 581
    invoke-interface {v2}, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;->getCurrentEvent()Landroidx/compose/ui/input/pointer/PointerEvent;

    .line 582
    .line 583
    .line 584
    move-result-object v7

    .line 585
    invoke-static {v7, v0, v1}, Landroidx/compose/foundation/gestures/DragGestureDetectorKt;->access$isPointerUp-DmW0f2w(Landroidx/compose/ui/input/pointer/PointerEvent;J)Z

    .line 586
    .line 587
    .line 588
    move-result v7

    .line 589
    if-eqz v7, :cond_19

    .line 590
    .line 591
    :goto_f
    const/4 v12, 0x0

    .line 592
    goto/16 :goto_1b

    .line 593
    .line 594
    :cond_19
    :goto_10
    new-instance v7, Lkotlin/jvm/internal/k0;

    .line 595
    .line 596
    invoke-direct {v7}, Lkotlin/jvm/internal/k0;-><init>()V

    .line 597
    .line 598
    .line 599
    iput-wide v0, v7, Lkotlin/jvm/internal/k0;->j:J

    .line 600
    .line 601
    move-object v1, v2

    .line 602
    move-object v0, v7

    .line 603
    move-object v2, v5

    .line 604
    move-object v5, v1

    .line 605
    :cond_1a
    :goto_11
    iput-object v5, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$0:Ljava/lang/Object;

    .line 606
    .line 607
    iput-object v4, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$1:Ljava/lang/Object;

    .line 608
    .line 609
    iput-object v2, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$2:Ljava/lang/Object;

    .line 610
    .line 611
    iput-object v1, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$3:Ljava/lang/Object;

    .line 612
    .line 613
    iput-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$4:Ljava/lang/Object;

    .line 614
    .line 615
    const/4 v7, 0x0

    .line 616
    iput-object v7, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$5:Ljava/lang/Object;

    .line 617
    .line 618
    iput-object v7, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->L$6:Ljava/lang/Object;

    .line 619
    .line 620
    const/4 v8, 0x5

    .line 621
    iput v8, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->label:I

    .line 622
    .line 623
    const/4 v9, 0x1

    .line 624
    invoke-static {v1, v7, v3, v9, v7}, Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;->awaitPointerEvent$default(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerEventPass;Li9/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 625
    .line 626
    .line 627
    move-result-object v10

    .line 628
    if-ne v10, v6, :cond_1b

    .line 629
    .line 630
    :goto_12
    return-object v6

    .line 631
    :cond_1b
    :goto_13
    check-cast v10, Landroidx/compose/ui/input/pointer/PointerEvent;

    .line 632
    .line 633
    invoke-virtual {v10}, Landroidx/compose/ui/input/pointer/PointerEvent;->getChanges()Ljava/util/List;

    .line 634
    .line 635
    .line 636
    move-result-object v11

    .line 637
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 638
    .line 639
    .line 640
    move-result v12

    .line 641
    const/4 v13, 0x0

    .line 642
    :goto_14
    if-ge v13, v12, :cond_1d

    .line 643
    .line 644
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v14

    .line 648
    move-object v15, v14

    .line 649
    check-cast v15, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 650
    .line 651
    invoke-virtual {v15}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getId-J3iCeTQ()J

    .line 652
    .line 653
    .line 654
    move-result-wide v7

    .line 655
    move-object/from16 p1, v10

    .line 656
    .line 657
    iget-wide v9, v0, Lkotlin/jvm/internal/k0;->j:J

    .line 658
    .line 659
    invoke-static {v7, v8, v9, v10}, Landroidx/compose/ui/input/pointer/PointerId;->equals-impl0(JJ)Z

    .line 660
    .line 661
    .line 662
    move-result v7

    .line 663
    if-eqz v7, :cond_1c

    .line 664
    .line 665
    goto :goto_15

    .line 666
    :cond_1c
    add-int/lit8 v13, v13, 0x1

    .line 667
    .line 668
    move-object/from16 v10, p1

    .line 669
    .line 670
    const/4 v7, 0x0

    .line 671
    const/4 v8, 0x5

    .line 672
    const/4 v9, 0x1

    .line 673
    goto :goto_14

    .line 674
    :cond_1d
    move-object/from16 p1, v10

    .line 675
    .line 676
    const/4 v14, 0x0

    .line 677
    :goto_15
    check-cast v14, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 678
    .line 679
    if-nez v14, :cond_1e

    .line 680
    .line 681
    const/4 v14, 0x0

    .line 682
    goto :goto_1a

    .line 683
    :cond_1e
    invoke-static {v14}, Landroidx/compose/ui/input/pointer/PointerEventKt;->changedToUpIgnoreConsumed(Landroidx/compose/ui/input/pointer/PointerInputChange;)Z

    .line 684
    .line 685
    .line 686
    move-result v7

    .line 687
    if-eqz v7, :cond_22

    .line 688
    .line 689
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/PointerEvent;->getChanges()Ljava/util/List;

    .line 690
    .line 691
    .line 692
    move-result-object v7

    .line 693
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 694
    .line 695
    .line 696
    move-result v8

    .line 697
    const/4 v9, 0x0

    .line 698
    :goto_16
    if-ge v9, v8, :cond_20

    .line 699
    .line 700
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v10

    .line 704
    move-object v11, v10

    .line 705
    check-cast v11, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 706
    .line 707
    invoke-virtual {v11}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getPressed()Z

    .line 708
    .line 709
    .line 710
    move-result v11

    .line 711
    if-eqz v11, :cond_1f

    .line 712
    .line 713
    goto :goto_17

    .line 714
    :cond_1f
    add-int/lit8 v9, v9, 0x1

    .line 715
    .line 716
    goto :goto_16

    .line 717
    :cond_20
    const/4 v10, 0x0

    .line 718
    :goto_17
    check-cast v10, Landroidx/compose/ui/input/pointer/PointerInputChange;

    .line 719
    .line 720
    if-nez v10, :cond_21

    .line 721
    .line 722
    goto :goto_1a

    .line 723
    :cond_21
    invoke-virtual {v10}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getId-J3iCeTQ()J

    .line 724
    .line 725
    .line 726
    move-result-wide v7

    .line 727
    iput-wide v7, v0, Lkotlin/jvm/internal/k0;->j:J

    .line 728
    .line 729
    goto :goto_11

    .line 730
    :cond_22
    invoke-static {v14}, Landroidx/compose/ui/input/pointer/PointerEventKt;->positionChangeIgnoreConsumed(Landroidx/compose/ui/input/pointer/PointerInputChange;)J

    .line 731
    .line 732
    .line 733
    move-result-wide v7

    .line 734
    if-nez v2, :cond_23

    .line 735
    .line 736
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getDistance-impl(J)F

    .line 737
    .line 738
    .line 739
    move-result v7

    .line 740
    goto :goto_18

    .line 741
    :cond_23
    sget-object v9, Landroidx/compose/foundation/gestures/Orientation;->Vertical:Landroidx/compose/foundation/gestures/Orientation;

    .line 742
    .line 743
    if-ne v2, v9, :cond_24

    .line 744
    .line 745
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getY-impl(J)F

    .line 746
    .line 747
    .line 748
    move-result v7

    .line 749
    goto :goto_18

    .line 750
    :cond_24
    invoke-static {v7, v8}, Landroidx/compose/ui/geometry/Offset;->getX-impl(J)F

    .line 751
    .line 752
    .line 753
    move-result v7

    .line 754
    :goto_18
    const/4 v8, 0x0

    .line 755
    cmpg-float v7, v7, v8

    .line 756
    .line 757
    if-nez v7, :cond_25

    .line 758
    .line 759
    const/4 v7, 0x1

    .line 760
    goto :goto_19

    .line 761
    :cond_25
    const/4 v7, 0x0

    .line 762
    :goto_19
    if-nez v7, :cond_1a

    .line 763
    .line 764
    :goto_1a
    if-nez v14, :cond_26

    .line 765
    .line 766
    goto/16 :goto_f

    .line 767
    .line 768
    :cond_26
    invoke-virtual {v14}, Landroidx/compose/ui/input/pointer/PointerInputChange;->isConsumed()Z

    .line 769
    .line 770
    .line 771
    move-result v0

    .line 772
    if-eqz v0, :cond_27

    .line 773
    .line 774
    goto/16 :goto_f

    .line 775
    .line 776
    :cond_27
    invoke-static {v14}, Landroidx/compose/ui/input/pointer/PointerEventKt;->changedToUpIgnoreConsumed(Landroidx/compose/ui/input/pointer/PointerInputChange;)Z

    .line 777
    .line 778
    .line 779
    move-result v0

    .line 780
    if-eqz v0, :cond_29

    .line 781
    .line 782
    move-object v12, v14

    .line 783
    :goto_1b
    if-nez v12, :cond_28

    .line 784
    .line 785
    iget-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDragCancel:Ls9/a;

    .line 786
    .line 787
    invoke-interface {v0}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    goto :goto_1c

    .line 791
    :cond_28
    iget-object v0, v3, Landroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$9;->$onDragEnd:Ls9/c;

    .line 792
    .line 793
    invoke-interface {v0, v12}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 794
    .line 795
    .line 796
    goto :goto_1c

    .line 797
    :cond_29
    invoke-static {v14}, Landroidx/compose/ui/input/pointer/PointerEventKt;->positionChange(Landroidx/compose/ui/input/pointer/PointerInputChange;)J

    .line 798
    .line 799
    .line 800
    move-result-wide v0

    .line 801
    invoke-static {v0, v1}, Landroidx/compose/ui/geometry/Offset;->box-impl(J)Landroidx/compose/ui/geometry/Offset;

    .line 802
    .line 803
    .line 804
    move-result-object v0

    .line 805
    invoke-interface {v4, v14, v0}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 806
    .line 807
    .line 808
    invoke-virtual {v14}, Landroidx/compose/ui/input/pointer/PointerInputChange;->consume()V

    .line 809
    .line 810
    .line 811
    invoke-virtual {v14}, Landroidx/compose/ui/input/pointer/PointerInputChange;->getId-J3iCeTQ()J

    .line 812
    .line 813
    .line 814
    move-result-wide v0

    .line 815
    move-object/from16 v18, v5

    .line 816
    .line 817
    move-object v5, v2

    .line 818
    move-object/from16 v2, v18

    .line 819
    .line 820
    goto/16 :goto_10

    .line 821
    .line 822
    :cond_2a
    :goto_1c
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 823
    .line 824
    return-object v0
.end method
