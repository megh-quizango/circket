.class public final Landroidx/compose/ui/focus/FocusEventModifierNodeKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/focus/FocusEventModifierNodeKt$WhenMappings;
    }
.end annotation


# direct methods
.method public static final getFocusState(Landroidx/compose/ui/focus/FocusEventModifierNode;)Landroidx/compose/ui/focus/FocusState;
    .locals 13

    .line 1
    const/16 v0, 0x400

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-interface {p0}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    move-object v3, v2

    .line 13
    :goto_0
    const/4 v4, 0x4

    .line 14
    const/4 v5, 0x3

    .line 15
    const/4 v6, 0x2

    .line 16
    const/16 v7, 0x10

    .line 17
    .line 18
    const/4 v8, 0x1

    .line 19
    const/4 v9, 0x0

    .line 20
    if-eqz v1, :cond_9

    .line 21
    .line 22
    instance-of v10, v1, Landroidx/compose/ui/focus/FocusTargetNode;

    .line 23
    .line 24
    if-eqz v10, :cond_2

    .line 25
    .line 26
    check-cast v1, Landroidx/compose/ui/focus/FocusTargetNode;

    .line 27
    .line 28
    invoke-virtual {v1}, Landroidx/compose/ui/focus/FocusTargetNode;->getFocusState()Landroidx/compose/ui/focus/FocusStateImpl;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v7, Landroidx/compose/ui/focus/FocusEventModifierNodeKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v9

    .line 38
    aget v7, v7, v9

    .line 39
    .line 40
    if-eq v7, v8, :cond_1

    .line 41
    .line 42
    if-eq v7, v6, :cond_1

    .line 43
    .line 44
    if-eq v7, v5, :cond_1

    .line 45
    .line 46
    if-ne v7, v4, :cond_0

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_0
    new-instance p0, Ld9/o;

    .line 50
    .line 51
    invoke-direct {p0}, Ld9/o;-><init>()V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_1
    return-object v1

    .line 56
    :cond_2
    invoke-virtual {v1}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    and-int/2addr v4, v0

    .line 61
    if-eqz v4, :cond_8

    .line 62
    .line 63
    instance-of v4, v1, Landroidx/compose/ui/node/DelegatingNode;

    .line 64
    .line 65
    if-eqz v4, :cond_8

    .line 66
    .line 67
    move-object v4, v1

    .line 68
    check-cast v4, Landroidx/compose/ui/node/DelegatingNode;

    .line 69
    .line 70
    invoke-virtual {v4}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    move v5, v9

    .line 75
    :goto_1
    if-eqz v4, :cond_7

    .line 76
    .line 77
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    and-int/2addr v6, v0

    .line 82
    if-eqz v6, :cond_6

    .line 83
    .line 84
    add-int/lit8 v5, v5, 0x1

    .line 85
    .line 86
    if-ne v5, v8, :cond_3

    .line 87
    .line 88
    move-object v1, v4

    .line 89
    goto :goto_2

    .line 90
    :cond_3
    if-nez v3, :cond_4

    .line 91
    .line 92
    new-instance v3, Landroidx/compose/runtime/collection/MutableVector;

    .line 93
    .line 94
    new-array v6, v7, [Landroidx/compose/ui/Modifier$Node;

    .line 95
    .line 96
    invoke-direct {v3, v6, v9}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    :cond_4
    if-eqz v1, :cond_5

    .line 100
    .line 101
    invoke-virtual {v3, v1}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-object v1, v2

    .line 105
    :cond_5
    invoke-virtual {v3, v4}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    :cond_6
    :goto_2
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    goto :goto_1

    .line 113
    :cond_7
    if-ne v5, v8, :cond_8

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_8
    :goto_3
    invoke-static {v3}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    goto :goto_0

    .line 121
    :cond_9
    invoke-interface {p0}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v1}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-nez v1, :cond_a

    .line 130
    .line 131
    const-string v1, "visitChildren called on an unattached node"

    .line 132
    .line 133
    invoke-static {v1}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    :cond_a
    new-instance v1, Landroidx/compose/runtime/collection/MutableVector;

    .line 137
    .line 138
    new-array v3, v7, [Landroidx/compose/ui/Modifier$Node;

    .line 139
    .line 140
    invoke-direct {v1, v3, v9}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 141
    .line 142
    .line 143
    invoke-interface {p0}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-virtual {v3}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    if-nez v3, :cond_b

    .line 152
    .line 153
    invoke-interface {p0}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-static {v1, p0, v9}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$addLayoutNodeChildren(Landroidx/compose/runtime/collection/MutableVector;Landroidx/compose/ui/Modifier$Node;Z)V

    .line 158
    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_b
    invoke-virtual {v1, v3}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    :cond_c
    :goto_4
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/MutableVector;->getSize()I

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    if-eqz p0, :cond_18

    .line 169
    .line 170
    invoke-static {v1, v8}, Landroidx/compose/foundation/b;->m(Landroidx/compose/runtime/collection/MutableVector;I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    check-cast p0, Landroidx/compose/ui/Modifier$Node;

    .line 175
    .line 176
    invoke-virtual {p0}, Landroidx/compose/ui/Modifier$Node;->getAggregateChildKindSet$ui_release()I

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    and-int/2addr v3, v0

    .line 181
    if-nez v3, :cond_d

    .line 182
    .line 183
    invoke-static {v1, p0, v9}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$addLayoutNodeChildren(Landroidx/compose/runtime/collection/MutableVector;Landroidx/compose/ui/Modifier$Node;Z)V

    .line 184
    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_d
    :goto_5
    if-eqz p0, :cond_c

    .line 188
    .line 189
    invoke-virtual {p0}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    and-int/2addr v3, v0

    .line 194
    if-eqz v3, :cond_17

    .line 195
    .line 196
    move-object v3, v2

    .line 197
    :goto_6
    if-eqz p0, :cond_c

    .line 198
    .line 199
    instance-of v10, p0, Landroidx/compose/ui/focus/FocusTargetNode;

    .line 200
    .line 201
    if-eqz v10, :cond_10

    .line 202
    .line 203
    check-cast p0, Landroidx/compose/ui/focus/FocusTargetNode;

    .line 204
    .line 205
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusTargetNode;->getFocusState()Landroidx/compose/ui/focus/FocusStateImpl;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    sget-object v10, Landroidx/compose/ui/focus/FocusEventModifierNodeKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 210
    .line 211
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 212
    .line 213
    .line 214
    move-result v11

    .line 215
    aget v10, v10, v11

    .line 216
    .line 217
    if-eq v10, v8, :cond_f

    .line 218
    .line 219
    if-eq v10, v6, :cond_f

    .line 220
    .line 221
    if-eq v10, v5, :cond_f

    .line 222
    .line 223
    if-ne v10, v4, :cond_e

    .line 224
    .line 225
    goto :goto_9

    .line 226
    :cond_e
    new-instance p0, Ld9/o;

    .line 227
    .line 228
    invoke-direct {p0}, Ld9/o;-><init>()V

    .line 229
    .line 230
    .line 231
    throw p0

    .line 232
    :cond_f
    return-object p0

    .line 233
    :cond_10
    invoke-virtual {p0}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 234
    .line 235
    .line 236
    move-result v10

    .line 237
    and-int/2addr v10, v0

    .line 238
    if-eqz v10, :cond_16

    .line 239
    .line 240
    instance-of v10, p0, Landroidx/compose/ui/node/DelegatingNode;

    .line 241
    .line 242
    if-eqz v10, :cond_16

    .line 243
    .line 244
    move-object v10, p0

    .line 245
    check-cast v10, Landroidx/compose/ui/node/DelegatingNode;

    .line 246
    .line 247
    invoke-virtual {v10}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 248
    .line 249
    .line 250
    move-result-object v10

    .line 251
    move v11, v9

    .line 252
    :goto_7
    if-eqz v10, :cond_15

    .line 253
    .line 254
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 255
    .line 256
    .line 257
    move-result v12

    .line 258
    and-int/2addr v12, v0

    .line 259
    if-eqz v12, :cond_14

    .line 260
    .line 261
    add-int/lit8 v11, v11, 0x1

    .line 262
    .line 263
    if-ne v11, v8, :cond_11

    .line 264
    .line 265
    move-object p0, v10

    .line 266
    goto :goto_8

    .line 267
    :cond_11
    if-nez v3, :cond_12

    .line 268
    .line 269
    new-instance v3, Landroidx/compose/runtime/collection/MutableVector;

    .line 270
    .line 271
    new-array v12, v7, [Landroidx/compose/ui/Modifier$Node;

    .line 272
    .line 273
    invoke-direct {v3, v12, v9}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 274
    .line 275
    .line 276
    :cond_12
    if-eqz p0, :cond_13

    .line 277
    .line 278
    invoke-virtual {v3, p0}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-object p0, v2

    .line 282
    :cond_13
    invoke-virtual {v3, v10}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    :cond_14
    :goto_8
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 286
    .line 287
    .line 288
    move-result-object v10

    .line 289
    goto :goto_7

    .line 290
    :cond_15
    if-ne v11, v8, :cond_16

    .line 291
    .line 292
    goto :goto_6

    .line 293
    :cond_16
    :goto_9
    invoke-static {v3}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    goto :goto_6

    .line 298
    :cond_17
    invoke-virtual {p0}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    goto :goto_5

    .line 303
    :cond_18
    sget-object p0, Landroidx/compose/ui/focus/FocusStateImpl;->Inactive:Landroidx/compose/ui/focus/FocusStateImpl;

    .line 304
    .line 305
    return-object p0
.end method

.method public static final invalidateFocusEvent(Landroidx/compose/ui/focus/FocusEventModifierNode;)V
    .locals 1

    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireOwner(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/Owner;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/Owner;->getFocusOwner()Landroidx/compose/ui/focus/FocusOwner;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p0}, Landroidx/compose/ui/focus/FocusOwner;->scheduleInvalidation(Landroidx/compose/ui/focus/FocusEventModifierNode;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
