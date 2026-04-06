.class public Lcom/google/android/material/timepicker/s;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/google/android/material/timepicker/n;


# instance fields
.field public final j:Landroid/widget/LinearLayout;

.field public final k:Lcom/google/android/material/timepicker/k;

.field public final l:Lcom/google/android/material/timepicker/p;

.field public final m:Lcom/google/android/material/timepicker/p;

.field public final n:Lcom/google/android/material/timepicker/ChipTextInputComboView;

.field public final o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

.field public final p:Landroid/widget/EditText;

.field public final q:Landroid/widget/EditText;

.field public final r:Lcom/google/android/material/button/MaterialButtonToggleGroup;


# direct methods
.method public constructor <init>(Landroid/widget/LinearLayout;Lcom/google/android/material/timepicker/k;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v5, p2

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v8, Lcom/google/android/material/timepicker/p;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v8, v0, v2}, Lcom/google/android/material/timepicker/p;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iput-object v8, v0, Lcom/google/android/material/timepicker/s;->l:Lcom/google/android/material/timepicker/p;

    .line 17
    .line 18
    new-instance v9, Lcom/google/android/material/timepicker/p;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-direct {v9, v0, v2}, Lcom/google/android/material/timepicker/p;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    iput-object v9, v0, Lcom/google/android/material/timepicker/s;->m:Lcom/google/android/material/timepicker/p;

    .line 25
    .line 26
    iput-object v1, v0, Lcom/google/android/material/timepicker/s;->j:Landroid/widget/LinearLayout;

    .line 27
    .line 28
    iput-object v5, v0, Lcom/google/android/material/timepicker/s;->k:Lcom/google/android/material/timepicker/k;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    sget v2, Lcom/google/android/material/R$id;->material_minute_text_input:I

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    move-object v10, v2

    .line 41
    check-cast v10, Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 42
    .line 43
    iput-object v10, v0, Lcom/google/android/material/timepicker/s;->n:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 44
    .line 45
    sget v2, Lcom/google/android/material/R$id;->material_hour_text_input:I

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    move-object v11, v2

    .line 52
    check-cast v11, Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 53
    .line 54
    iput-object v11, v0, Lcom/google/android/material/timepicker/s;->o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 55
    .line 56
    sget v2, Lcom/google/android/material/R$id;->material_label:I

    .line 57
    .line 58
    invoke-virtual {v10, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iget-object v12, v10, Lcom/google/android/material/timepicker/ChipTextInputComboView;->k:Lcom/google/android/material/textfield/TextInputLayout;

    .line 63
    .line 64
    check-cast v2, Landroid/widget/TextView;

    .line 65
    .line 66
    sget v3, Lcom/google/android/material/R$id;->material_label:I

    .line 67
    .line 68
    invoke-virtual {v11, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iget-object v13, v11, Lcom/google/android/material/timepicker/ChipTextInputComboView;->k:Lcom/google/android/material/textfield/TextInputLayout;

    .line 73
    .line 74
    check-cast v3, Landroid/widget/TextView;

    .line 75
    .line 76
    sget v6, Lcom/google/android/material/R$string;->material_timepicker_minute:I

    .line 77
    .line 78
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    const/4 v6, 0x2

    .line 86
    invoke-virtual {v2, v6}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 87
    .line 88
    .line 89
    sget v2, Lcom/google/android/material/R$string;->material_timepicker_hour:I

    .line 90
    .line 91
    invoke-virtual {v4, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3, v6}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 99
    .line 100
    .line 101
    sget v2, Lcom/google/android/material/R$id;->selection_type:I

    .line 102
    .line 103
    const/16 v3, 0xc

    .line 104
    .line 105
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v10, v2, v3}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setTag(ILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    sget v2, Lcom/google/android/material/R$id;->selection_type:I

    .line 113
    .line 114
    const/16 v3, 0xa

    .line 115
    .line 116
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {v11, v2, v3}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setTag(ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    iget v2, v5, Lcom/google/android/material/timepicker/k;->l:I

    .line 124
    .line 125
    if-nez v2, :cond_0

    .line 126
    .line 127
    sget v2, Lcom/google/android/material/R$id;->material_clock_period_toggle:I

    .line 128
    .line 129
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 134
    .line 135
    iput-object v2, v0, Lcom/google/android/material/timepicker/s;->r:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 136
    .line 137
    new-instance v3, Lcom/google/android/material/timepicker/t;

    .line 138
    .line 139
    const/4 v6, 0x1

    .line 140
    invoke-direct {v3, v0, v6}, Lcom/google/android/material/timepicker/t;-><init>(Ljava/lang/Object;I)V

    .line 141
    .line 142
    .line 143
    iget-object v2, v2, Lcom/google/android/material/button/MaterialButtonToggleGroup;->u:Ljava/util/LinkedHashSet;

    .line 144
    .line 145
    invoke-virtual {v2, v3}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    iget-object v2, v0, Lcom/google/android/material/timepicker/s;->r:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 149
    .line 150
    const/4 v3, 0x0

    .line 151
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/s;->d()V

    .line 155
    .line 156
    .line 157
    :cond_0
    new-instance v2, Lcom/google/android/material/timepicker/u;

    .line 158
    .line 159
    const/4 v3, 0x1

    .line 160
    invoke-direct {v2, v0, v3}, Lcom/google/android/material/timepicker/u;-><init>(Ljava/lang/Object;I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v11, v2}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v10, v2}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 167
    .line 168
    .line 169
    iget-object v2, v5, Lcom/google/android/material/timepicker/k;->k:Lcom/google/android/material/timepicker/i;

    .line 170
    .line 171
    iget-object v3, v11, Lcom/google/android/material/timepicker/ChipTextInputComboView;->l:Landroid/widget/EditText;

    .line 172
    .line 173
    invoke-virtual {v3}, Landroid/widget/TextView;->getFilters()[Landroid/text/InputFilter;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    array-length v7, v6

    .line 178
    add-int/lit8 v7, v7, 0x1

    .line 179
    .line 180
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    check-cast v7, [Landroid/text/InputFilter;

    .line 185
    .line 186
    array-length v6, v6

    .line 187
    aput-object v2, v7, v6

    .line 188
    .line 189
    invoke-virtual {v3, v7}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    .line 190
    .line 191
    .line 192
    iget-object v2, v5, Lcom/google/android/material/timepicker/k;->j:Lcom/google/android/material/timepicker/i;

    .line 193
    .line 194
    iget-object v3, v10, Lcom/google/android/material/timepicker/ChipTextInputComboView;->l:Landroid/widget/EditText;

    .line 195
    .line 196
    invoke-virtual {v3}, Landroid/widget/TextView;->getFilters()[Landroid/text/InputFilter;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    array-length v7, v6

    .line 201
    add-int/lit8 v7, v7, 0x1

    .line 202
    .line 203
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    check-cast v7, [Landroid/text/InputFilter;

    .line 208
    .line 209
    array-length v6, v6

    .line 210
    aput-object v2, v7, v6

    .line 211
    .line 212
    invoke-virtual {v3, v7}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v13}, Lcom/google/android/material/textfield/TextInputLayout;->getEditText()Landroid/widget/EditText;

    .line 216
    .line 217
    .line 218
    move-result-object v14

    .line 219
    iput-object v14, v0, Lcom/google/android/material/timepicker/s;->p:Landroid/widget/EditText;

    .line 220
    .line 221
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    sget v3, Lcom/google/android/material/R$string;->material_timepicker_hour:I

    .line 226
    .line 227
    new-instance v6, Lcom/google/android/material/timepicker/r;

    .line 228
    .line 229
    invoke-direct {v6, v2, v3}, Lcom/google/android/material/timepicker/r;-><init>(Landroid/content/res/Resources;I)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v14, v6}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v12}, Lcom/google/android/material/textfield/TextInputLayout;->getEditText()Landroid/widget/EditText;

    .line 236
    .line 237
    .line 238
    move-result-object v15

    .line 239
    iput-object v15, v0, Lcom/google/android/material/timepicker/s;->q:Landroid/widget/EditText;

    .line 240
    .line 241
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    sget v3, Lcom/google/android/material/R$string;->material_timepicker_minute:I

    .line 246
    .line 247
    new-instance v6, Lcom/google/android/material/timepicker/r;

    .line 248
    .line 249
    invoke-direct {v6, v2, v3}, Lcom/google/android/material/timepicker/r;-><init>(Landroid/content/res/Resources;I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v15, v6}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 253
    .line 254
    .line 255
    new-instance v2, Lcom/google/android/material/timepicker/o;

    .line 256
    .line 257
    invoke-direct {v2, v11, v10, v5}, Lcom/google/android/material/timepicker/o;-><init>(Lcom/google/android/material/timepicker/ChipTextInputComboView;Lcom/google/android/material/timepicker/ChipTextInputComboView;Lcom/google/android/material/timepicker/k;)V

    .line 258
    .line 259
    .line 260
    move-object v3, v2

    .line 261
    new-instance v2, Lcom/google/android/material/timepicker/q;

    .line 262
    .line 263
    move-object v6, v3

    .line 264
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    move-object v5, v4

    .line 269
    sget v4, Lcom/google/android/material/R$string;->material_hour_selection:I

    .line 270
    .line 271
    const/4 v7, 0x0

    .line 272
    move-object/from16 v16, v12

    .line 273
    .line 274
    move-object v12, v6

    .line 275
    move-object/from16 v6, p2

    .line 276
    .line 277
    invoke-direct/range {v2 .. v7}, Lcom/google/android/material/timepicker/q;-><init>(Landroid/content/Context;ILandroid/content/res/Resources;Lcom/google/android/material/timepicker/k;I)V

    .line 278
    .line 279
    .line 280
    iget-object v3, v11, Lcom/google/android/material/timepicker/ChipTextInputComboView;->j:Lcom/google/android/material/chip/Chip;

    .line 281
    .line 282
    invoke-static {v3, v2}, Landroidx/core/view/ViewCompat;->setAccessibilityDelegate(Landroid/view/View;Landroidx/core/view/AccessibilityDelegateCompat;)V

    .line 283
    .line 284
    .line 285
    new-instance v1, Lcom/google/android/material/timepicker/q;

    .line 286
    .line 287
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    sget v3, Lcom/google/android/material/R$string;->material_minute_selection:I

    .line 292
    .line 293
    const/4 v6, 0x1

    .line 294
    move-object v4, v5

    .line 295
    move-object/from16 v5, p2

    .line 296
    .line 297
    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/timepicker/q;-><init>(Landroid/content/Context;ILandroid/content/res/Resources;Lcom/google/android/material/timepicker/k;I)V

    .line 298
    .line 299
    .line 300
    iget-object v2, v10, Lcom/google/android/material/timepicker/ChipTextInputComboView;->j:Lcom/google/android/material/chip/Chip;

    .line 301
    .line 302
    invoke-static {v2, v1}, Landroidx/core/view/ViewCompat;->setAccessibilityDelegate(Landroid/view/View;Landroidx/core/view/AccessibilityDelegateCompat;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v14, v9}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v15, v8}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v0, v5}, Lcom/google/android/material/timepicker/s;->c(Lcom/google/android/material/timepicker/k;)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v13}, Lcom/google/android/material/textfield/TextInputLayout;->getEditText()Landroid/widget/EditText;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual/range {v16 .. v16}, Lcom/google/android/material/textfield/TextInputLayout;->getEditText()Landroid/widget/EditText;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    const v3, 0x10000005

    .line 323
    .line 324
    .line 325
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setImeOptions(I)V

    .line 326
    .line 327
    .line 328
    const v3, 0x10000006

    .line 329
    .line 330
    .line 331
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setImeOptions(I)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v1, v12}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v2, v12}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 341
    .line 342
    .line 343
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/s;->k:Lcom/google/android/material/timepicker/k;

    .line 2
    .line 3
    iput p1, v0, Lcom/google/android/material/timepicker/k;->o:I

    .line 4
    .line 5
    const/16 v0, 0xc

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    move v0, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    iget-object v3, p0, Lcom/google/android/material/timepicker/s;->n:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 15
    .line 16
    invoke-virtual {v3, v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 17
    .line 18
    .line 19
    const/16 v0, 0xa

    .line 20
    .line 21
    if-ne p1, v0, :cond_1

    .line 22
    .line 23
    move v1, v2

    .line 24
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/timepicker/s;->o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/s;->d()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final b()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/s;->k:Lcom/google/android/material/timepicker/k;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/material/timepicker/k;->o:I

    .line 4
    .line 5
    const/16 v2, 0xc

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    move v1, v4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v3

    .line 14
    :goto_0
    iget-object v2, p0, Lcom/google/android/material/timepicker/s;->n:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 17
    .line 18
    .line 19
    iget v0, v0, Lcom/google/android/material/timepicker/k;->o:I

    .line 20
    .line 21
    const/16 v1, 0xa

    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    move v3, v4

    .line 26
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/timepicker/s;->o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 27
    .line 28
    invoke-virtual {v0, v3}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final c(Lcom/google/android/material/timepicker/k;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/s;->p:Landroid/widget/EditText;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/timepicker/s;->m:Lcom/google/android/material/timepicker/p;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/google/android/material/timepicker/s;->q:Landroid/widget/EditText;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/google/android/material/timepicker/s;->l:Lcom/google/android/material/timepicker/p;

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 13
    .line 14
    .line 15
    iget-object v4, p0, Lcom/google/android/material/timepicker/s;->j:Landroid/widget/LinearLayout;

    .line 16
    .line 17
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    iget-object v4, v4, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 26
    .line 27
    iget v5, p1, Lcom/google/android/material/timepicker/k;->n:I

    .line 28
    .line 29
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const-string v6, "%02d"

    .line 38
    .line 39
    invoke-static {v4, v6, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {p1}, Lcom/google/android/material/timepicker/k;->b()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {v4, v6, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object v4, p0, Lcom/google/android/material/timepicker/s;->n:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 60
    .line 61
    iget-object v7, v4, Lcom/google/android/material/timepicker/ChipTextInputComboView;->m:Lcom/google/android/material/timepicker/p;

    .line 62
    .line 63
    iget-object v8, v4, Lcom/google/android/material/timepicker/ChipTextInputComboView;->l:Landroid/widget/EditText;

    .line 64
    .line 65
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    invoke-static {v9, v5, v6}, Lcom/google/android/material/timepicker/k;->a(Landroid/content/res/Resources;Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    iget-object v4, v4, Lcom/google/android/material/timepicker/ChipTextInputComboView;->j:Lcom/google/android/material/chip/Chip;

    .line 74
    .line 75
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-nez v4, :cond_0

    .line 83
    .line 84
    invoke-virtual {v8, v7}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v8, v7}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 91
    .line 92
    .line 93
    :cond_0
    iget-object v4, p0, Lcom/google/android/material/timepicker/s;->o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 94
    .line 95
    iget-object v5, v4, Lcom/google/android/material/timepicker/ChipTextInputComboView;->m:Lcom/google/android/material/timepicker/p;

    .line 96
    .line 97
    iget-object v7, v4, Lcom/google/android/material/timepicker/ChipTextInputComboView;->l:Landroid/widget/EditText;

    .line 98
    .line 99
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    invoke-static {v8, p1, v6}, Lcom/google/android/material/timepicker/k;->a(Landroid/content/res/Resources;Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object v4, v4, Lcom/google/android/material/timepicker/ChipTextInputComboView;->j:Lcom/google/android/material/chip/Chip;

    .line 108
    .line 109
    invoke-virtual {v4, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 110
    .line 111
    .line 112
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-nez v4, :cond_1

    .line 117
    .line 118
    invoke-virtual {v7, v5}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v7, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v7, v5}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 125
    .line 126
    .line 127
    :cond_1
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/s;->d()V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/s;->r:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/timepicker/s;->k:Lcom/google/android/material/timepicker/k;

    .line 7
    .line 8
    iget v1, v1, Lcom/google/android/material/timepicker/k;->p:I

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    sget v1, Lcom/google/android/material/R$id;->material_clock_period_am_button:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    sget v1, Lcom/google/android/material/R$id;->material_clock_period_pm_button:I

    .line 16
    .line 17
    :goto_0
    const/4 v2, 0x1

    .line 18
    invoke-virtual {v0, v1, v2}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->f(IZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final hide()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/s;->j:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-class v3, Landroid/view/inputmethod/InputMethodManager;

    .line 14
    .line 15
    invoke-static {v2, v3}, Landroidx/core/content/ContextCompat;->getSystemService(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroid/view/inputmethod/InputMethodManager;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {v2, v1, v3}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 29
    .line 30
    .line 31
    :cond_0
    const/16 v1, 0x8

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final invalidate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/s;->k:Lcom/google/android/material/timepicker/k;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/s;->c(Lcom/google/android/material/timepicker/k;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final show()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/s;->j:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/timepicker/s;->k:Lcom/google/android/material/timepicker/k;

    .line 8
    .line 9
    iget v0, v0, Lcom/google/android/material/timepicker/k;->o:I

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/s;->a(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
