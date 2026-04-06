.class public final synthetic Landroidx/compose/runtime/k;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/runtime/k;->j:I

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Landroidx/compose/runtime/k;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lokhttp3/internal/cache/DiskLruCache;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lokhttp3/internal/cache/DiskLruCache$Editor;

    .line 13
    .line 14
    check-cast p1, Ljava/io/IOException;

    .line 15
    .line 16
    invoke-static {v0, v1, p1}, Lokhttp3/internal/cache/DiskLruCache$Editor;->a(Lokhttp3/internal/cache/DiskLruCache;Lokhttp3/internal/cache/DiskLruCache$Editor;Ljava/io/IOException;)Ld9/r0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :pswitch_0
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lna/b;

    .line 24
    .line 25
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Lna/b$a;

    .line 28
    .line 29
    check-cast p1, Ljava/lang/Throwable;

    .line 30
    .line 31
    iget-object p1, v1, Lna/b$a;->k:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lna/b;->f(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_1
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Lfa/d;

    .line 42
    .line 43
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, Lfa/c;

    .line 46
    .line 47
    check-cast p1, Ljava/lang/Throwable;

    .line 48
    .line 49
    iget-object p1, v0, Lfa/d;->j:Landroid/os/Handler;

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 52
    .line 53
    .line 54
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_2
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Lpa/b;

    .line 60
    .line 61
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v1, Landroidx/savedstate/serialization/SavedStateConfiguration;

    .line 64
    .line 65
    check-cast p1, Landroid/os/Bundle;

    .line 66
    .line 67
    invoke-static {v0, v1, p1}, Landroidx/compose/runtime/saveable/serialization/SerializableSaverKt;->a(Lpa/b;Landroidx/savedstate/serialization/SavedStateConfiguration;Landroid/os/Bundle;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :pswitch_3
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Landroidx/compose/ui/text/input/EditCommand;

    .line 75
    .line 76
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v1, Landroidx/compose/ui/text/input/EditProcessor;

    .line 79
    .line 80
    check-cast p1, Landroidx/compose/ui/text/input/EditCommand;

    .line 81
    .line 82
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/text/input/EditProcessor;->a(Landroidx/compose/ui/text/input/EditCommand;Landroidx/compose/ui/text/input/EditProcessor;Landroidx/compose/ui/text/input/EditCommand;)Ljava/lang/CharSequence;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    return-object p1

    .line 87
    :pswitch_4
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v0, Landroidx/compose/ui/text/font/TypefaceRequestCache;

    .line 90
    .line 91
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v1, Landroidx/compose/ui/text/font/TypefaceRequest;

    .line 94
    .line 95
    check-cast p1, Landroidx/compose/ui/text/font/TypefaceResult;

    .line 96
    .line 97
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/text/font/TypefaceRequestCache;->a(Landroidx/compose/ui/text/font/TypefaceRequestCache;Landroidx/compose/ui/text/font/TypefaceRequest;Landroidx/compose/ui/text/font/TypefaceResult;)Ld9/r0;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :pswitch_5
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Landroidx/compose/ui/text/font/FontFamilyResolverImpl;

    .line 105
    .line 106
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v1, Landroidx/compose/ui/text/font/TypefaceRequest;

    .line 109
    .line 110
    check-cast p1, Ls9/c;

    .line 111
    .line 112
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/text/font/FontFamilyResolverImpl;->a(Landroidx/compose/ui/text/font/FontFamilyResolverImpl;Landroidx/compose/ui/text/font/TypefaceRequest;Ls9/c;)Landroidx/compose/ui/text/font/TypefaceResult;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1

    .line 117
    :pswitch_6
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, Landroid/os/Parcel;

    .line 120
    .line 121
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v1, Ljava/lang/ClassLoader;

    .line 124
    .line 125
    check-cast p1, Ljava/lang/Integer;

    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    invoke-static {v0, v1, p1}, Landroidx/compose/runtime/snapshots/SnapshotStateList$Companion$CREATOR$1;->a(Landroid/os/Parcel;Ljava/lang/ClassLoader;I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    return-object p1

    .line 136
    :pswitch_7
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v0, Landroidx/compose/runtime/changelist/Operations;

    .line 139
    .line 140
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v1, Ljava/lang/String;

    .line 143
    .line 144
    invoke-static {v0, v1, p1}, Landroidx/compose/runtime/changelist/Operations;->a(Landroidx/compose/runtime/changelist/Operations;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    return-object p1

    .line 149
    :pswitch_8
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v0, Landroidx/compose/runtime/ControlledComposition;

    .line 152
    .line 153
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v1, Landroidx/collection/MutableScatterSet;

    .line 156
    .line 157
    invoke-static {v0, v1, p1}, Landroidx/compose/runtime/Recomposer;->b(Landroidx/compose/runtime/ControlledComposition;Landroidx/collection/MutableScatterSet;Ljava/lang/Object;)Ld9/r0;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    return-object p1

    .line 162
    :pswitch_9
    iget-object v0, p0, Landroidx/compose/runtime/k;->k:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v0, Landroidx/compose/runtime/Recomposer;

    .line 165
    .line 166
    iget-object v1, p0, Landroidx/compose/runtime/k;->l:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v1, Ljava/lang/Throwable;

    .line 169
    .line 170
    check-cast p1, Ljava/lang/Throwable;

    .line 171
    .line 172
    invoke-static {v0, v1, p1}, Landroidx/compose/runtime/Recomposer;->c(Landroidx/compose/runtime/Recomposer;Ljava/lang/Throwable;Ljava/lang/Throwable;)Ld9/r0;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    return-object p1

    .line 177
    :pswitch_data_0
    .packed-switch 0x0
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
