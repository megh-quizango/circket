.class public final Ls1/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljavax/inject/Provider;


# instance fields
.field public final j:Ljavax/inject/Provider;


# direct methods
.method public constructor <init>(Ljavax/inject/Provider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/inject/Provider<",
            "Lw1/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls1/d;->j:Ljavax/inject/Provider;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Ls1/d;->j:Ljavax/inject/Provider;

    .line 2
    .line 3
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lw1/a;

    .line 8
    .line 9
    new-instance v1, Lt1/e$a;

    .line 10
    .line 11
    invoke-direct {v1}, Lt1/e$a;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lt1/b;

    .line 15
    .line 16
    invoke-direct {v2}, Lt1/e$b$a;-><init>()V

    .line 17
    .line 18
    .line 19
    sget-object v3, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 20
    .line 21
    const-string v4, "Null flags"

    .line 22
    .line 23
    if-eqz v3, :cond_5

    .line 24
    .line 25
    iput-object v3, v2, Lt1/b;->c:Ljava/util/Set;

    .line 26
    .line 27
    const-wide/16 v5, 0x7530

    .line 28
    .line 29
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iput-object v5, v2, Lt1/b;->a:Ljava/lang/Long;

    .line 34
    .line 35
    const-wide/32 v5, 0x5265c00

    .line 36
    .line 37
    .line 38
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    iput-object v5, v2, Lt1/b;->b:Ljava/lang/Long;

    .line 43
    .line 44
    invoke-virtual {v2}, Lt1/b;->a()Lt1/c;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iget-object v6, v1, Lt1/e$a;->b:Ljava/util/HashMap;

    .line 49
    .line 50
    sget-object v7, Lk1/f;->j:Lk1/f;

    .line 51
    .line 52
    invoke-virtual {v6, v7, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    new-instance v2, Lt1/b;

    .line 56
    .line 57
    invoke-direct {v2}, Lt1/e$b$a;-><init>()V

    .line 58
    .line 59
    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    iput-object v3, v2, Lt1/b;->c:Ljava/util/Set;

    .line 63
    .line 64
    const-wide/16 v6, 0x3e8

    .line 65
    .line 66
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    iput-object v6, v2, Lt1/b;->a:Ljava/lang/Long;

    .line 71
    .line 72
    iput-object v5, v2, Lt1/b;->b:Ljava/lang/Long;

    .line 73
    .line 74
    invoke-virtual {v2}, Lt1/b;->a()Lt1/c;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iget-object v6, v1, Lt1/e$a;->b:Ljava/util/HashMap;

    .line 79
    .line 80
    sget-object v7, Lk1/f;->l:Lk1/f;

    .line 81
    .line 82
    invoke-virtual {v6, v7, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    new-instance v2, Lt1/b;

    .line 86
    .line 87
    invoke-direct {v2}, Lt1/e$b$a;-><init>()V

    .line 88
    .line 89
    .line 90
    if-eqz v3, :cond_3

    .line 91
    .line 92
    iput-object v3, v2, Lt1/b;->c:Ljava/util/Set;

    .line 93
    .line 94
    iput-object v5, v2, Lt1/b;->a:Ljava/lang/Long;

    .line 95
    .line 96
    iput-object v5, v2, Lt1/b;->b:Ljava/lang/Long;

    .line 97
    .line 98
    sget-object v3, Lt1/f;->k:Lt1/f;

    .line 99
    .line 100
    filled-new-array {v3}, [Lt1/f;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    new-instance v5, Ljava/util/HashSet;

    .line 105
    .line 106
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-direct {v5, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v5}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    if-eqz v3, :cond_2

    .line 118
    .line 119
    iput-object v3, v2, Lt1/b;->c:Ljava/util/Set;

    .line 120
    .line 121
    invoke-virtual {v2}, Lt1/b;->a()Lt1/c;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    iget-object v3, v1, Lt1/e$a;->b:Ljava/util/HashMap;

    .line 126
    .line 127
    sget-object v4, Lk1/f;->k:Lk1/f;

    .line 128
    .line 129
    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    iput-object v0, v1, Lt1/e$a;->a:Lw1/a;

    .line 133
    .line 134
    if-eqz v0, :cond_1

    .line 135
    .line 136
    iget-object v0, v1, Lt1/e$a;->b:Ljava/util/HashMap;

    .line 137
    .line 138
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    invoke-static {}, Lk1/f;->values()[Lk1/f;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    array-length v2, v2

    .line 151
    if-lt v0, v2, :cond_0

    .line 152
    .line 153
    iget-object v0, v1, Lt1/e$a;->b:Ljava/util/HashMap;

    .line 154
    .line 155
    new-instance v2, Ljava/util/HashMap;

    .line 156
    .line 157
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 158
    .line 159
    .line 160
    iput-object v2, v1, Lt1/e$a;->b:Ljava/util/HashMap;

    .line 161
    .line 162
    iget-object v1, v1, Lt1/e$a;->a:Lw1/a;

    .line 163
    .line 164
    new-instance v2, Lt1/a;

    .line 165
    .line 166
    invoke-direct {v2, v1, v0}, Lt1/a;-><init>(Lw1/a;Ljava/util/Map;)V

    .line 167
    .line 168
    .line 169
    return-object v2

    .line 170
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 171
    .line 172
    const-string v1, "Not all priorities have been configured"

    .line 173
    .line 174
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw v0

    .line 178
    :cond_1
    new-instance v0, Ljava/lang/NullPointerException;

    .line 179
    .line 180
    const-string v1, "missing required property: clock"

    .line 181
    .line 182
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw v0

    .line 186
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    .line 187
    .line 188
    invoke-direct {v0, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw v0

    .line 192
    :cond_3
    new-instance v0, Ljava/lang/NullPointerException;

    .line 193
    .line 194
    invoke-direct {v0, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw v0

    .line 198
    :cond_4
    new-instance v0, Ljava/lang/NullPointerException;

    .line 199
    .line 200
    invoke-direct {v0, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v0

    .line 204
    :cond_5
    new-instance v0, Ljava/lang/NullPointerException;

    .line 205
    .line 206
    invoke-direct {v0, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw v0
.end method
