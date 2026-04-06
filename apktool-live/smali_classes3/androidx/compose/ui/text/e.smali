.class public final synthetic Landroidx/compose/ui/text/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/ui/text/e;->j:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Landroidx/compose/ui/text/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :pswitch_0
    check-cast p1, Li9/j;

    .line 16
    .line 17
    check-cast p2, Li9/h;

    .line 18
    .line 19
    invoke-interface {p1, p2}, Li9/j;->plus(Li9/j;)Li9/j;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :pswitch_1
    check-cast p1, Li9/j;

    .line 25
    .line 26
    check-cast p2, Li9/h;

    .line 27
    .line 28
    invoke-interface {p1, p2}, Li9/j;->plus(Li9/j;)Li9/j;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    check-cast p2, Li9/h;

    .line 39
    .line 40
    return-object p1

    .line 41
    :pswitch_3
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 42
    .line 43
    check-cast p2, Landroidx/compose/ui/text/input/TextFieldValue;

    .line 44
    .line 45
    invoke-static {p1, p2}, Landroidx/compose/ui/text/input/TextFieldValue;->a(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/input/TextFieldValue;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :pswitch_4
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 51
    .line 52
    check-cast p2, Landroidx/compose/ui/text/style/TextMotion;

    .line 53
    .line 54
    invoke-static {p1, p2}, Landroidx/compose/ui/text/Savers_androidKt;->f(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/style/TextMotion;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1

    .line 59
    :pswitch_5
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 60
    .line 61
    check-cast p2, Landroidx/compose/ui/text/style/LineBreak;

    .line 62
    .line 63
    invoke-static {p1, p2}, Landroidx/compose/ui/text/Savers_androidKt;->b(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/style/LineBreak;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :pswitch_6
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 69
    .line 70
    check-cast p2, Landroidx/compose/ui/text/PlatformParagraphStyle;

    .line 71
    .line 72
    invoke-static {p1, p2}, Landroidx/compose/ui/text/Savers_androidKt;->d(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/PlatformParagraphStyle;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    return-object p1

    .line 77
    :pswitch_7
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 78
    .line 79
    check-cast p2, Landroidx/compose/ui/text/TextLinkStyles;

    .line 80
    .line 81
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->L(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/TextLinkStyles;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    return-object p1

    .line 86
    :pswitch_8
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 87
    .line 88
    check-cast p2, Landroidx/compose/ui/text/SpanStyle;

    .line 89
    .line 90
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->G(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/SpanStyle;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1

    .line 95
    :pswitch_9
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 96
    .line 97
    check-cast p2, Landroidx/compose/ui/text/ParagraphStyle;

    .line 98
    .line 99
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->n(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/ParagraphStyle;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    return-object p1

    .line 104
    :pswitch_a
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 105
    .line 106
    check-cast p2, Landroidx/compose/ui/text/UrlAnnotation;

    .line 107
    .line 108
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->e(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/UrlAnnotation;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    return-object p1

    .line 113
    :pswitch_b
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 114
    .line 115
    check-cast p2, Landroidx/compose/ui/text/VerbatimTtsAnnotation;

    .line 116
    .line 117
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->D(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/VerbatimTtsAnnotation;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    return-object p1

    .line 122
    :pswitch_c
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 123
    .line 124
    check-cast p2, Landroidx/compose/ui/text/LinkAnnotation$Clickable;

    .line 125
    .line 126
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->P(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/LinkAnnotation$Clickable;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    return-object p1

    .line 131
    :pswitch_d
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 132
    .line 133
    check-cast p2, Landroidx/compose/ui/text/AnnotatedString$Range;

    .line 134
    .line 135
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->u(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/AnnotatedString$Range;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    return-object p1

    .line 140
    :pswitch_e
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 141
    .line 142
    check-cast p2, Landroidx/compose/ui/text/style/LineHeightStyle;

    .line 143
    .line 144
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->w(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/style/LineHeightStyle;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    return-object p1

    .line 149
    :pswitch_f
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 150
    .line 151
    check-cast p2, Landroidx/compose/ui/text/intl/Locale;

    .line 152
    .line 153
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->a(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/intl/Locale;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    return-object p1

    .line 158
    :pswitch_10
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 159
    .line 160
    check-cast p2, Landroidx/compose/ui/text/intl/LocaleList;

    .line 161
    .line 162
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->O(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/intl/LocaleList;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    return-object p1

    .line 167
    :pswitch_11
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 168
    .line 169
    check-cast p2, Landroidx/compose/ui/geometry/Offset;

    .line 170
    .line 171
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->j(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/geometry/Offset;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    return-object p1

    .line 176
    :pswitch_12
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 177
    .line 178
    check-cast p2, Landroidx/compose/ui/unit/TextUnit;

    .line 179
    .line 180
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->b(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/unit/TextUnit;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    return-object p1

    .line 185
    :pswitch_13
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 186
    .line 187
    check-cast p2, Landroidx/compose/ui/graphics/Shadow;

    .line 188
    .line 189
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->k(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/graphics/Shadow;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    return-object p1

    .line 194
    :pswitch_14
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 195
    .line 196
    check-cast p2, Landroidx/compose/ui/text/TextRange;

    .line 197
    .line 198
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->E(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/TextRange;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    return-object p1

    .line 203
    :pswitch_15
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 204
    .line 205
    check-cast p2, Ljava/util/List;

    .line 206
    .line 207
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->c(Landroidx/compose/runtime/saveable/SaverScope;Ljava/util/List;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    return-object p1

    .line 212
    :pswitch_16
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 213
    .line 214
    check-cast p2, Landroidx/compose/ui/text/style/BaselineShift;

    .line 215
    .line 216
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->B(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/style/BaselineShift;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    return-object p1

    .line 221
    :pswitch_17
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 222
    .line 223
    check-cast p2, Landroidx/compose/ui/text/LinkAnnotation$Url;

    .line 224
    .line 225
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->A(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/LinkAnnotation$Url;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    return-object p1

    .line 230
    :pswitch_18
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 231
    .line 232
    check-cast p2, Landroidx/compose/ui/text/font/FontWeight;

    .line 233
    .line 234
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->g(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/font/FontWeight;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    return-object p1

    .line 239
    :pswitch_19
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 240
    .line 241
    check-cast p2, Landroidx/compose/ui/text/style/TextIndent;

    .line 242
    .line 243
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->J(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/style/TextIndent;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    return-object p1

    .line 248
    :pswitch_1a
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 249
    .line 250
    check-cast p2, Landroidx/compose/ui/text/style/TextGeometricTransform;

    .line 251
    .line 252
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->Q(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/style/TextGeometricTransform;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    return-object p1

    .line 257
    :pswitch_1b
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 258
    .line 259
    check-cast p2, Landroidx/compose/ui/text/style/TextDecoration;

    .line 260
    .line 261
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->p(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/style/TextDecoration;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    return-object p1

    .line 266
    :pswitch_1c
    check-cast p1, Landroidx/compose/runtime/saveable/SaverScope;

    .line 267
    .line 268
    check-cast p2, Landroidx/compose/ui/text/AnnotatedString;

    .line 269
    .line 270
    invoke-static {p1, p2}, Landroidx/compose/ui/text/SaversKt;->l(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/ui/text/AnnotatedString;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    return-object p1

    .line 275
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
