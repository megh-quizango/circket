.class public final synthetic Landroidx/compose/ui/text/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/ui/text/f;->j:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Landroidx/compose/ui/text/f;->j:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, Ld9/r0;->a:Ld9/r0;

    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Ljava/util/Map$Entry;

    .line 10
    .line 11
    sget-object v0, Lua/t;->Companion:Lua/t$a;

    .line 12
    .line 13
    const-string v0, "<destruct>"

    .line 14
    .line 15
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lua/i;

    .line 29
    .line 30
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {v1, v0}, Lva/i0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/16 v0, 0x3a

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string v0, "toString(...)"

    .line 51
    .line 52
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-object p1

    .line 56
    :pswitch_0
    check-cast p1, Lra/a;

    .line 57
    .line 58
    const-string v0, "$this$buildSerialDescriptor"

    .line 59
    .line 60
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    new-instance v0, Landroidx/activity/p;

    .line 64
    .line 65
    const/16 v1, 0xc

    .line 66
    .line 67
    invoke-direct {v0, v1}, Landroidx/activity/p;-><init>(I)V

    .line 68
    .line 69
    .line 70
    new-instance v1, Lua/l;

    .line 71
    .line 72
    invoke-direct {v1, v0}, Lua/l;-><init>(Ls9/a;)V

    .line 73
    .line 74
    .line 75
    const-string v0, "JsonPrimitive"

    .line 76
    .line 77
    invoke-static {p1, v0, v1}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 78
    .line 79
    .line 80
    new-instance v0, Landroidx/activity/p;

    .line 81
    .line 82
    const/16 v1, 0xd

    .line 83
    .line 84
    invoke-direct {v0, v1}, Landroidx/activity/p;-><init>(I)V

    .line 85
    .line 86
    .line 87
    new-instance v1, Lua/l;

    .line 88
    .line 89
    invoke-direct {v1, v0}, Lua/l;-><init>(Ls9/a;)V

    .line 90
    .line 91
    .line 92
    const-string v0, "JsonNull"

    .line 93
    .line 94
    invoke-static {p1, v0, v1}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, Landroidx/activity/p;

    .line 98
    .line 99
    const/16 v1, 0xe

    .line 100
    .line 101
    invoke-direct {v0, v1}, Landroidx/activity/p;-><init>(I)V

    .line 102
    .line 103
    .line 104
    new-instance v1, Lua/l;

    .line 105
    .line 106
    invoke-direct {v1, v0}, Lua/l;-><init>(Ls9/a;)V

    .line 107
    .line 108
    .line 109
    const-string v0, "JsonLiteral"

    .line 110
    .line 111
    invoke-static {p1, v0, v1}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 112
    .line 113
    .line 114
    new-instance v0, Landroidx/activity/p;

    .line 115
    .line 116
    const/16 v1, 0xf

    .line 117
    .line 118
    invoke-direct {v0, v1}, Landroidx/activity/p;-><init>(I)V

    .line 119
    .line 120
    .line 121
    new-instance v1, Lua/l;

    .line 122
    .line 123
    invoke-direct {v1, v0}, Lua/l;-><init>(Ls9/a;)V

    .line 124
    .line 125
    .line 126
    const-string v0, "JsonObject"

    .line 127
    .line 128
    invoke-static {p1, v0, v1}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 129
    .line 130
    .line 131
    new-instance v0, Landroidx/activity/p;

    .line 132
    .line 133
    const/16 v1, 0x10

    .line 134
    .line 135
    invoke-direct {v0, v1}, Landroidx/activity/p;-><init>(I)V

    .line 136
    .line 137
    .line 138
    new-instance v1, Lua/l;

    .line 139
    .line 140
    invoke-direct {v1, v0}, Lua/l;-><init>(Ls9/a;)V

    .line 141
    .line 142
    .line 143
    const-string v0, "JsonArray"

    .line 144
    .line 145
    invoke-static {p1, v0, v1}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 146
    .line 147
    .line 148
    return-object v2

    .line 149
    :pswitch_1
    check-cast p1, Lra/a;

    .line 150
    .line 151
    const-string v0, "<this>"

    .line 152
    .line 153
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    return-object v2

    .line 157
    :pswitch_2
    check-cast p1, Lokio/internal/ZipEntry;

    .line 158
    .line 159
    invoke-static {p1}, Lokio/internal/ZipFilesKt;->b(Lokio/internal/ZipEntry;)Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    return-object p1

    .line 168
    :pswitch_3
    check-cast p1, Lokio/internal/ZipEntry;

    .line 169
    .line 170
    invoke-static {p1}, Lokio/internal/ResourceFileSystem;->a(Lokio/internal/ZipEntry;)Z

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    return-object p1

    .line 179
    :pswitch_4
    check-cast p1, Landroidx/lifecycle/viewmodel/MutableCreationExtras;

    .line 180
    .line 181
    invoke-static {p1}, Landroidx/lifecycle/viewmodel/CreationExtrasKt;->a(Landroidx/lifecycle/viewmodel/MutableCreationExtras;)Ld9/r0;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    :pswitch_5
    return-object p1

    .line 186
    :pswitch_6
    check-cast p1, Li9/h;

    .line 187
    .line 188
    instance-of v0, p1, Lea/z0;

    .line 189
    .line 190
    if-eqz v0, :cond_0

    .line 191
    .line 192
    move-object v1, p1

    .line 193
    check-cast v1, Lea/z0;

    .line 194
    .line 195
    :cond_0
    return-object v1

    .line 196
    :pswitch_7
    check-cast p1, Li9/h;

    .line 197
    .line 198
    instance-of v0, p1, Lea/y;

    .line 199
    .line 200
    if-eqz v0, :cond_1

    .line 201
    .line 202
    move-object v1, p1

    .line 203
    check-cast v1, Lea/y;

    .line 204
    .line 205
    :cond_1
    return-object v1

    .line 206
    :pswitch_8
    check-cast p1, Landroidx/datastore/core/CorruptionException;

    .line 207
    .line 208
    invoke-static {p1}, Lcom/google/firebase/sessions/FirebaseSessionsComponent$MainModule$Companion;->c(Landroidx/datastore/core/CorruptionException;)Lcom/google/firebase/sessions/settings/SessionConfigs;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    return-object p1

    .line 213
    :pswitch_9
    check-cast p1, Ljava/util/List;

    .line 214
    .line 215
    invoke-static {p1}, Landroidx/savedstate/serialization/SavedStateConfiguration_androidKt;->a(Ljava/util/List;)Lpa/b;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    return-object p1

    .line 220
    :pswitch_a
    check-cast p1, Ljava/util/List;

    .line 221
    .line 222
    invoke-static {p1}, Landroidx/savedstate/serialization/SavedStateConfigurationKt;->a(Ljava/util/List;)Lpa/b;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    return-object p1

    .line 227
    :pswitch_b
    invoke-static {p1}, Landroidx/compose/ui/text/input/TextFieldValue;->b(Ljava/lang/Object;)Landroidx/compose/ui/text/input/TextFieldValue;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    return-object p1

    .line 232
    :pswitch_c
    check-cast p1, Landroidx/compose/ui/text/font/TypefaceRequest;

    .line 233
    .line 234
    invoke-static {p1}, Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;->a(Landroidx/compose/ui/text/font/TypefaceRequest;)Ld9/r0;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    return-object p1

    .line 239
    :pswitch_d
    check-cast p1, Landroidx/compose/ui/text/font/TypefaceResult$Immutable;

    .line 240
    .line 241
    invoke-static {p1}, Landroidx/compose/ui/text/font/FontFamilyResolverImpl;->b(Landroidx/compose/ui/text/font/TypefaceResult$Immutable;)Ld9/r0;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    return-object p1

    .line 246
    :pswitch_e
    check-cast p1, Landroidx/compose/ui/text/font/TypefaceResult$Immutable;

    .line 247
    .line 248
    invoke-static {p1}, Landroidx/compose/ui/text/font/FontFamilyResolverImpl;->c(Landroidx/compose/ui/text/font/TypefaceResult$Immutable;)Ld9/r0;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    return-object p1

    .line 253
    :pswitch_f
    invoke-static {p1}, Landroidx/compose/ui/text/Savers_androidKt;->a(Ljava/lang/Object;)Landroidx/compose/ui/text/style/TextMotion;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    return-object p1

    .line 258
    :pswitch_10
    invoke-static {p1}, Landroidx/compose/ui/text/Savers_androidKt;->c(Ljava/lang/Object;)Landroidx/compose/ui/text/style/LineBreak;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    return-object p1

    .line 263
    :pswitch_data_0
    .packed-switch 0x0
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
