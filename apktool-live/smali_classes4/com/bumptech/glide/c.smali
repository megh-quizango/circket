.class public final Lcom/bumptech/glide/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/content/ComponentCallbacks2;


# static fields
.field public static volatile q:Lcom/bumptech/glide/c;

.field public static volatile r:Z


# instance fields
.field public final j:Lm0/d;

.field public final k:Ln0/l;

.field public final l:Lcom/bumptech/glide/f;

.field public final m:Lm0/b;

.field public final n:Ly0/o;

.field public final o:Ly0/d;

.field public final p:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ll0/u;Ln0/l;Lm0/d;Lm0/b;Ly0/o;Ly0/d;ILcom/bumptech/glide/b;Ljava/util/Map;Ljava/util/List;Ljava/util/ArrayList;Lz0/a;Lcom/bumptech/glide/h;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/bumptech/glide/c;->p:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p4, p0, Lcom/bumptech/glide/c;->j:Lm0/d;

    .line 12
    .line 13
    iput-object p5, p0, Lcom/bumptech/glide/c;->m:Lm0/b;

    .line 14
    .line 15
    iput-object p3, p0, Lcom/bumptech/glide/c;->k:Ln0/l;

    .line 16
    .line 17
    iput-object p6, p0, Lcom/bumptech/glide/c;->n:Ly0/o;

    .line 18
    .line 19
    iput-object p7, p0, Lcom/bumptech/glide/c;->o:Ly0/d;

    .line 20
    .line 21
    new-instance p4, Ly0/u;

    .line 22
    .line 23
    invoke-direct {p4, p0, p12, p13}, Ly0/u;-><init>(Lcom/bumptech/glide/c;Ljava/util/ArrayList;Lz0/a;)V

    .line 24
    .line 25
    .line 26
    move-object p3, p5

    .line 27
    new-instance p5, Lc1/f;

    .line 28
    .line 29
    invoke-direct {p5}, Lc1/f;-><init>()V

    .line 30
    .line 31
    .line 32
    move-object p6, p9

    .line 33
    move-object p9, p2

    .line 34
    move-object p2, p1

    .line 35
    new-instance p1, Lcom/bumptech/glide/f;

    .line 36
    .line 37
    move-object p7, p11

    .line 38
    move p11, p8

    .line 39
    move-object p8, p7

    .line 40
    move-object p7, p10

    .line 41
    move-object p10, p14

    .line 42
    invoke-direct/range {p1 .. p11}, Lcom/bumptech/glide/f;-><init>(Landroid/content/Context;Lm0/b;Lf1/j;Lc1/f;Lcom/bumptech/glide/b;Ljava/util/Map;Ljava/util/List;Ll0/u;Lcom/bumptech/glide/h;I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lcom/bumptech/glide/c;->l:Lcom/bumptech/glide/f;

    .line 46
    .line 47
    return-void
.end method

.method public static a(Landroid/content/Context;)Lcom/bumptech/glide/c;
    .locals 4

    .line 1
    sget-object v0, Lcom/bumptech/glide/c;->q:Lcom/bumptech/glide/c;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "Glide"

    .line 10
    .line 11
    :try_start_0
    const-string v2, "com.bumptech.glide.GeneratedAppGlideModuleImpl"

    .line 12
    .line 13
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-class v3, Landroid/content/Context;

    .line 18
    .line 19
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v2, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/bumptech/glide/GeneratedAppGlideModule;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p0

    .line 43
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 46
    .line 47
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    throw v0

    .line 51
    :catch_1
    move-exception p0

    .line 52
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 55
    .line 56
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :catch_2
    move-exception p0

    .line 61
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 64
    .line 65
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    throw v0

    .line 69
    :catch_3
    move-exception p0

    .line 70
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 73
    .line 74
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :catch_4
    const/4 v0, 0x5

    .line 79
    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_0

    .line 84
    .line 85
    const-string v0, "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored"

    .line 86
    .line 87
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    :cond_0
    const/4 v0, 0x0

    .line 91
    :goto_0
    const-class v1, Lcom/bumptech/glide/c;

    .line 92
    .line 93
    monitor-enter v1

    .line 94
    :try_start_1
    sget-object v2, Lcom/bumptech/glide/c;->q:Lcom/bumptech/glide/c;

    .line 95
    .line 96
    if-nez v2, :cond_2

    .line 97
    .line 98
    sget-boolean v2, Lcom/bumptech/glide/c;->r:Z

    .line 99
    .line 100
    if-nez v2, :cond_1

    .line 101
    .line 102
    const/4 v2, 0x1

    .line 103
    sput-boolean v2, Lcom/bumptech/glide/c;->r:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    :try_start_2
    invoke-static {p0, v0}, Lcom/bumptech/glide/c;->c(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    .line 108
    .line 109
    :try_start_3
    sput-boolean v2, Lcom/bumptech/glide/c;->r:Z

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :catchall_0
    move-exception p0

    .line 113
    sput-boolean v2, Lcom/bumptech/glide/c;->r:Z

    .line 114
    .line 115
    throw p0

    .line 116
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 117
    .line 118
    const-string v0, "Glide has been called recursively, this is probably an internal library error!"

    .line 119
    .line 120
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw p0

    .line 124
    :cond_2
    :goto_1
    monitor-exit v1

    .line 125
    goto :goto_2

    .line 126
    :catchall_1
    move-exception p0

    .line 127
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 128
    throw p0

    .line 129
    :cond_3
    :goto_2
    sget-object p0, Lcom/bumptech/glide/c;->q:Lcom/bumptech/glide/c;

    .line 130
    .line 131
    return-object p0
.end method

.method public static b(Landroid/content/Context;)Ly0/o;
    .locals 1

    .line 1
    const-string v0, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."

    .line 2
    .line 3
    invoke-static {p0, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/bumptech/glide/c;->a(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iget-object p0, p0, Lcom/bumptech/glide/c;->n:Ly0/o;

    .line 11
    .line 12
    return-object p0
.end method

.method public static c(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    .locals 24

    .line 1
    new-instance v1, Lcom/bumptech/glide/e;

    .line 2
    .line 3
    invoke-direct {v1}, Lcom/bumptech/glide/e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 11
    .line 12
    new-instance v0, Lz0/c;

    .line 13
    .line 14
    invoke-direct {v0, v3}, Lz0/c;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "Got app info metadata: "

    .line 18
    .line 19
    const-string v4, "ManifestParser"

    .line 20
    .line 21
    const/4 v5, 0x3

    .line 22
    invoke-static {v4, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    if-eqz v6, :cond_0

    .line 27
    .line 28
    const-string v6, "Loading Glide modules"

    .line 29
    .line 30
    invoke-static {v4, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    :cond_0
    new-instance v14, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v7, 0x2

    .line 40
    :try_start_0
    iget-object v0, v0, Lz0/c;->a:Landroid/content/Context;

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/16 v9, 0x80

    .line 51
    .line 52
    invoke-virtual {v8, v0, v9}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_5

    .line 57
    .line 58
    iget-object v8, v0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 59
    .line 60
    if-nez v8, :cond_1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_1
    invoke-static {v4, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_2

    .line 68
    .line 69
    new-instance v8, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v8, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v2, v0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 75
    .line 76
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-static {v4, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :catch_0
    move-exception v0

    .line 88
    goto :goto_3

    .line 89
    :cond_2
    :goto_0
    iget-object v2, v0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 90
    .line 91
    invoke-virtual {v2}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-eqz v8, :cond_4

    .line 104
    .line 105
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    check-cast v8, Ljava/lang/String;

    .line 110
    .line 111
    const-string v9, "GlideModule"

    .line 112
    .line 113
    iget-object v10, v0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 114
    .line 115
    invoke-virtual {v10, v8}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    if-nez v9, :cond_3

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_3
    invoke-static {v8}, Lz0/c;->a(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw v6

    .line 130
    :cond_4
    invoke-static {v4, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_6

    .line 135
    .line 136
    const-string v0, "Finished loading Glide modules"

    .line 137
    .line 138
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_5
    :goto_2
    invoke-static {v4, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-eqz v0, :cond_6

    .line 147
    .line 148
    const-string v0, "Got null app info metadata"

    .line 149
    .line 150
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :goto_3
    const/4 v2, 0x6

    .line 155
    invoke-static {v4, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    if-eqz v2, :cond_6

    .line 160
    .line 161
    const-string v2, "Failed to parse glide modules"

    .line 162
    .line 163
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 164
    .line 165
    .line 166
    :cond_6
    :goto_4
    if-eqz p1, :cond_8

    .line 167
    .line 168
    new-instance v0, Ljava/util/HashSet;

    .line 169
    .line 170
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-nez v0, :cond_8

    .line 178
    .line 179
    new-instance v0, Ljava/util/HashSet;

    .line 180
    .line 181
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-nez v2, :cond_7

    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_7
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    new-instance v0, Ljava/lang/ClassCastException;

    .line 203
    .line 204
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 205
    .line 206
    .line 207
    throw v0

    .line 208
    :cond_8
    :goto_5
    const-string v0, "Glide"

    .line 209
    .line 210
    invoke-static {v0, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_a

    .line 215
    .line 216
    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-nez v2, :cond_9

    .line 225
    .line 226
    goto :goto_6

    .line 227
    :cond_9
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    new-instance v0, Ljava/lang/ClassCastException;

    .line 235
    .line 236
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 237
    .line 238
    .line 239
    throw v0

    .line 240
    :cond_a
    :goto_6
    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-nez v2, :cond_1d

    .line 249
    .line 250
    iget-object v0, v1, Lcom/bumptech/glide/e;->g:Lo0/e;

    .line 251
    .line 252
    const/4 v2, 0x4

    .line 253
    const/4 v4, 0x0

    .line 254
    if-nez v0, :cond_d

    .line 255
    .line 256
    new-instance v0, Lo0/b;

    .line 257
    .line 258
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 259
    .line 260
    .line 261
    sget v5, Lo0/e;->l:I

    .line 262
    .line 263
    if-nez v5, :cond_b

    .line 264
    .line 265
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    invoke-virtual {v5}, Ljava/lang/Runtime;->availableProcessors()I

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    .line 274
    .line 275
    .line 276
    move-result v5

    .line 277
    sput v5, Lo0/e;->l:I

    .line 278
    .line 279
    :cond_b
    sget v16, Lo0/e;->l:I

    .line 280
    .line 281
    const-string v5, "source"

    .line 282
    .line 283
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 284
    .line 285
    .line 286
    move-result v8

    .line 287
    if-nez v8, :cond_c

    .line 288
    .line 289
    new-instance v15, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 290
    .line 291
    sget-object v20, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 292
    .line 293
    new-instance v21, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 294
    .line 295
    invoke-direct/range {v21 .. v21}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 296
    .line 297
    .line 298
    new-instance v8, Lo0/c;

    .line 299
    .line 300
    invoke-direct {v8, v0, v5, v4}, Lo0/c;-><init>(Lo0/b;Ljava/lang/String;Z)V

    .line 301
    .line 302
    .line 303
    const-wide/16 v18, 0x0

    .line 304
    .line 305
    move/from16 v17, v16

    .line 306
    .line 307
    move-object/from16 v22, v8

    .line 308
    .line 309
    invoke-direct/range {v15 .. v22}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 310
    .line 311
    .line 312
    new-instance v0, Lo0/e;

    .line 313
    .line 314
    invoke-direct {v0, v15}, Lo0/e;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 315
    .line 316
    .line 317
    iput-object v0, v1, Lcom/bumptech/glide/e;->g:Lo0/e;

    .line 318
    .line 319
    goto :goto_7

    .line 320
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 321
    .line 322
    const-string v1, "Name must be non-null and non-empty, but given: source"

    .line 323
    .line 324
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    throw v0

    .line 328
    :cond_d
    :goto_7
    iget-object v0, v1, Lcom/bumptech/glide/e;->h:Lo0/e;

    .line 329
    .line 330
    if-nez v0, :cond_f

    .line 331
    .line 332
    sget v0, Lo0/e;->l:I

    .line 333
    .line 334
    new-instance v0, Lo0/b;

    .line 335
    .line 336
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 337
    .line 338
    .line 339
    const-string v5, "disk-cache"

    .line 340
    .line 341
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 342
    .line 343
    .line 344
    move-result v8

    .line 345
    if-nez v8, :cond_e

    .line 346
    .line 347
    new-instance v15, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 348
    .line 349
    sget-object v20, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 350
    .line 351
    new-instance v21, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 352
    .line 353
    invoke-direct/range {v21 .. v21}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 354
    .line 355
    .line 356
    new-instance v8, Lo0/c;

    .line 357
    .line 358
    const/4 v9, 0x1

    .line 359
    invoke-direct {v8, v0, v5, v9}, Lo0/c;-><init>(Lo0/b;Ljava/lang/String;Z)V

    .line 360
    .line 361
    .line 362
    const-wide/16 v18, 0x0

    .line 363
    .line 364
    move/from16 v17, v9

    .line 365
    .line 366
    move-object/from16 v22, v8

    .line 367
    .line 368
    move/from16 v16, v9

    .line 369
    .line 370
    invoke-direct/range {v15 .. v22}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 371
    .line 372
    .line 373
    new-instance v0, Lo0/e;

    .line 374
    .line 375
    invoke-direct {v0, v15}, Lo0/e;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 376
    .line 377
    .line 378
    iput-object v0, v1, Lcom/bumptech/glide/e;->h:Lo0/e;

    .line 379
    .line 380
    goto :goto_8

    .line 381
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 382
    .line 383
    const-string v1, "Name must be non-null and non-empty, but given: disk-cache"

    .line 384
    .line 385
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    throw v0

    .line 389
    :cond_f
    :goto_8
    iget-object v0, v1, Lcom/bumptech/glide/e;->n:Lo0/e;

    .line 390
    .line 391
    if-nez v0, :cond_13

    .line 392
    .line 393
    sget v0, Lo0/e;->l:I

    .line 394
    .line 395
    if-nez v0, :cond_10

    .line 396
    .line 397
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 402
    .line 403
    .line 404
    move-result v0

    .line 405
    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    sput v0, Lo0/e;->l:I

    .line 410
    .line 411
    :cond_10
    sget v0, Lo0/e;->l:I

    .line 412
    .line 413
    const/4 v5, 0x1

    .line 414
    if-lt v0, v2, :cond_11

    .line 415
    .line 416
    move/from16 v16, v7

    .line 417
    .line 418
    goto :goto_9

    .line 419
    :cond_11
    move/from16 v16, v5

    .line 420
    .line 421
    :goto_9
    new-instance v0, Lo0/b;

    .line 422
    .line 423
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 424
    .line 425
    .line 426
    const-string v2, "animation"

    .line 427
    .line 428
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 429
    .line 430
    .line 431
    move-result v7

    .line 432
    if-nez v7, :cond_12

    .line 433
    .line 434
    new-instance v15, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 435
    .line 436
    sget-object v20, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 437
    .line 438
    new-instance v21, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 439
    .line 440
    invoke-direct/range {v21 .. v21}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 441
    .line 442
    .line 443
    new-instance v7, Lo0/c;

    .line 444
    .line 445
    invoke-direct {v7, v0, v2, v5}, Lo0/c;-><init>(Lo0/b;Ljava/lang/String;Z)V

    .line 446
    .line 447
    .line 448
    const-wide/16 v18, 0x0

    .line 449
    .line 450
    move/from16 v17, v16

    .line 451
    .line 452
    move-object/from16 v22, v7

    .line 453
    .line 454
    invoke-direct/range {v15 .. v22}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 455
    .line 456
    .line 457
    new-instance v0, Lo0/e;

    .line 458
    .line 459
    invoke-direct {v0, v15}, Lo0/e;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 460
    .line 461
    .line 462
    iput-object v0, v1, Lcom/bumptech/glide/e;->n:Lo0/e;

    .line 463
    .line 464
    goto :goto_a

    .line 465
    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 466
    .line 467
    const-string v1, "Name must be non-null and non-empty, but given: animation"

    .line 468
    .line 469
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    throw v0

    .line 473
    :cond_13
    :goto_a
    iget-object v0, v1, Lcom/bumptech/glide/e;->j:Ln0/n;

    .line 474
    .line 475
    if-nez v0, :cond_14

    .line 476
    .line 477
    new-instance v0, Ln0/m;

    .line 478
    .line 479
    invoke-direct {v0, v3}, Ln0/m;-><init>(Landroid/content/Context;)V

    .line 480
    .line 481
    .line 482
    new-instance v2, Ln0/n;

    .line 483
    .line 484
    invoke-direct {v2, v0}, Ln0/n;-><init>(Ln0/m;)V

    .line 485
    .line 486
    .line 487
    iput-object v2, v1, Lcom/bumptech/glide/e;->j:Ln0/n;

    .line 488
    .line 489
    :cond_14
    iget-object v0, v1, Lcom/bumptech/glide/e;->k:Ly0/d;

    .line 490
    .line 491
    if-nez v0, :cond_15

    .line 492
    .line 493
    new-instance v0, Ly0/d;

    .line 494
    .line 495
    invoke-direct {v0}, Ly0/d;-><init>()V

    .line 496
    .line 497
    .line 498
    iput-object v0, v1, Lcom/bumptech/glide/e;->k:Ly0/d;

    .line 499
    .line 500
    :cond_15
    iget-object v0, v1, Lcom/bumptech/glide/e;->d:Lm0/d;

    .line 501
    .line 502
    if-nez v0, :cond_17

    .line 503
    .line 504
    iget-object v0, v1, Lcom/bumptech/glide/e;->j:Ln0/n;

    .line 505
    .line 506
    iget v0, v0, Ln0/n;->a:I

    .line 507
    .line 508
    if-lez v0, :cond_16

    .line 509
    .line 510
    new-instance v2, Lm0/l;

    .line 511
    .line 512
    int-to-long v7, v0

    .line 513
    invoke-direct {v2, v7, v8}, Lm0/l;-><init>(J)V

    .line 514
    .line 515
    .line 516
    iput-object v2, v1, Lcom/bumptech/glide/e;->d:Lm0/d;

    .line 517
    .line 518
    goto :goto_b

    .line 519
    :cond_16
    new-instance v0, Lm0/e;

    .line 520
    .line 521
    invoke-direct {v0}, Lm0/e;-><init>()V

    .line 522
    .line 523
    .line 524
    iput-object v0, v1, Lcom/bumptech/glide/e;->d:Lm0/d;

    .line 525
    .line 526
    :cond_17
    :goto_b
    iget-object v0, v1, Lcom/bumptech/glide/e;->e:Lm0/k;

    .line 527
    .line 528
    if-nez v0, :cond_18

    .line 529
    .line 530
    new-instance v0, Lm0/k;

    .line 531
    .line 532
    iget-object v2, v1, Lcom/bumptech/glide/e;->j:Ln0/n;

    .line 533
    .line 534
    iget v2, v2, Ln0/n;->c:I

    .line 535
    .line 536
    invoke-direct {v0, v2}, Lm0/k;-><init>(I)V

    .line 537
    .line 538
    .line 539
    iput-object v0, v1, Lcom/bumptech/glide/e;->e:Lm0/k;

    .line 540
    .line 541
    :cond_18
    iget-object v0, v1, Lcom/bumptech/glide/e;->f:Ln0/k;

    .line 542
    .line 543
    if-nez v0, :cond_19

    .line 544
    .line 545
    new-instance v0, Ln0/k;

    .line 546
    .line 547
    iget-object v2, v1, Lcom/bumptech/glide/e;->j:Ln0/n;

    .line 548
    .line 549
    iget v2, v2, Ln0/n;->b:I

    .line 550
    .line 551
    int-to-long v7, v2

    .line 552
    invoke-direct {v0, v7, v8}, Ln0/k;-><init>(J)V

    .line 553
    .line 554
    .line 555
    iput-object v0, v1, Lcom/bumptech/glide/e;->f:Ln0/k;

    .line 556
    .line 557
    :cond_19
    iget-object v0, v1, Lcom/bumptech/glide/e;->i:Ln0/j;

    .line 558
    .line 559
    if-nez v0, :cond_1a

    .line 560
    .line 561
    new-instance v0, Ln0/j;

    .line 562
    .line 563
    invoke-direct {v0, v3}, Ln0/j;-><init>(Landroid/content/Context;)V

    .line 564
    .line 565
    .line 566
    iput-object v0, v1, Lcom/bumptech/glide/e;->i:Ln0/j;

    .line 567
    .line 568
    :cond_1a
    iget-object v0, v1, Lcom/bumptech/glide/e;->c:Ll0/u;

    .line 569
    .line 570
    if-nez v0, :cond_1b

    .line 571
    .line 572
    new-instance v15, Ll0/u;

    .line 573
    .line 574
    iget-object v0, v1, Lcom/bumptech/glide/e;->f:Ln0/k;

    .line 575
    .line 576
    iget-object v2, v1, Lcom/bumptech/glide/e;->i:Ln0/j;

    .line 577
    .line 578
    iget-object v5, v1, Lcom/bumptech/glide/e;->h:Lo0/e;

    .line 579
    .line 580
    iget-object v7, v1, Lcom/bumptech/glide/e;->g:Lo0/e;

    .line 581
    .line 582
    new-instance v8, Lo0/e;

    .line 583
    .line 584
    new-instance v16, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 585
    .line 586
    sget-wide v19, Lo0/e;->k:J

    .line 587
    .line 588
    sget-object v21, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 589
    .line 590
    new-instance v22, Ljava/util/concurrent/SynchronousQueue;

    .line 591
    .line 592
    invoke-direct/range {v22 .. v22}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    .line 593
    .line 594
    .line 595
    new-instance v9, Lo0/c;

    .line 596
    .line 597
    new-instance v10, Lo0/b;

    .line 598
    .line 599
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 600
    .line 601
    .line 602
    const-string v11, "source-unlimited"

    .line 603
    .line 604
    invoke-direct {v9, v10, v11, v4}, Lo0/c;-><init>(Lo0/b;Ljava/lang/String;Z)V

    .line 605
    .line 606
    .line 607
    const/16 v17, 0x0

    .line 608
    .line 609
    const v18, 0x7fffffff

    .line 610
    .line 611
    .line 612
    move-object/from16 v23, v9

    .line 613
    .line 614
    invoke-direct/range {v16 .. v23}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 615
    .line 616
    .line 617
    move-object/from16 v4, v16

    .line 618
    .line 619
    invoke-direct {v8, v4}, Lo0/e;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 620
    .line 621
    .line 622
    iget-object v4, v1, Lcom/bumptech/glide/e;->n:Lo0/e;

    .line 623
    .line 624
    const/16 v22, 0x0

    .line 625
    .line 626
    move-object/from16 v16, v0

    .line 627
    .line 628
    move-object/from16 v17, v2

    .line 629
    .line 630
    move-object/from16 v21, v4

    .line 631
    .line 632
    move-object/from16 v18, v5

    .line 633
    .line 634
    move-object/from16 v19, v7

    .line 635
    .line 636
    move-object/from16 v20, v8

    .line 637
    .line 638
    invoke-direct/range {v15 .. v22}, Ll0/u;-><init>(Ln0/l;Ln0/a;Lo0/e;Lo0/e;Lo0/e;Lo0/e;Z)V

    .line 639
    .line 640
    .line 641
    iput-object v15, v1, Lcom/bumptech/glide/e;->c:Ll0/u;

    .line 642
    .line 643
    :cond_1b
    iget-object v0, v1, Lcom/bumptech/glide/e;->o:Ljava/util/List;

    .line 644
    .line 645
    if-nez v0, :cond_1c

    .line 646
    .line 647
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 648
    .line 649
    iput-object v0, v1, Lcom/bumptech/glide/e;->o:Ljava/util/List;

    .line 650
    .line 651
    goto :goto_c

    .line 652
    :cond_1c
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 653
    .line 654
    .line 655
    move-result-object v0

    .line 656
    iput-object v0, v1, Lcom/bumptech/glide/e;->o:Ljava/util/List;

    .line 657
    .line 658
    :goto_c
    iget-object v0, v1, Lcom/bumptech/glide/e;->b:Lcom/bumptech/glide/g;

    .line 659
    .line 660
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 661
    .line 662
    .line 663
    new-instance v2, Lcom/bumptech/glide/h;

    .line 664
    .line 665
    invoke-direct {v2, v0}, Lcom/bumptech/glide/h;-><init>(Lcom/bumptech/glide/g;)V

    .line 666
    .line 667
    .line 668
    new-instance v8, Ly0/o;

    .line 669
    .line 670
    invoke-direct {v8, v6}, Ly0/o;-><init>(Ly0/n;)V

    .line 671
    .line 672
    .line 673
    move-object/from16 v16, v2

    .line 674
    .line 675
    new-instance v2, Lcom/bumptech/glide/c;

    .line 676
    .line 677
    iget-object v4, v1, Lcom/bumptech/glide/e;->c:Ll0/u;

    .line 678
    .line 679
    iget-object v5, v1, Lcom/bumptech/glide/e;->f:Ln0/k;

    .line 680
    .line 681
    iget-object v6, v1, Lcom/bumptech/glide/e;->d:Lm0/d;

    .line 682
    .line 683
    iget-object v7, v1, Lcom/bumptech/glide/e;->e:Lm0/k;

    .line 684
    .line 685
    iget-object v9, v1, Lcom/bumptech/glide/e;->k:Ly0/d;

    .line 686
    .line 687
    iget v10, v1, Lcom/bumptech/glide/e;->l:I

    .line 688
    .line 689
    iget-object v11, v1, Lcom/bumptech/glide/e;->m:Lb4/c;

    .line 690
    .line 691
    iget-object v12, v1, Lcom/bumptech/glide/e;->a:Landroidx/collection/ArrayMap;

    .line 692
    .line 693
    iget-object v13, v1, Lcom/bumptech/glide/e;->o:Ljava/util/List;

    .line 694
    .line 695
    move-object/from16 v15, p1

    .line 696
    .line 697
    invoke-direct/range {v2 .. v16}, Lcom/bumptech/glide/c;-><init>(Landroid/content/Context;Ll0/u;Ln0/l;Lm0/d;Lm0/b;Ly0/o;Ly0/d;ILcom/bumptech/glide/b;Ljava/util/Map;Ljava/util/List;Ljava/util/ArrayList;Lz0/a;Lcom/bumptech/glide/h;)V

    .line 698
    .line 699
    .line 700
    invoke-virtual {v3, v2}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 701
    .line 702
    .line 703
    sput-object v2, Lcom/bumptech/glide/c;->q:Lcom/bumptech/glide/c;

    .line 704
    .line 705
    return-void

    .line 706
    :cond_1d
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object v0

    .line 710
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 711
    .line 712
    .line 713
    new-instance v0, Ljava/lang/ClassCastException;

    .line 714
    .line 715
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 716
    .line 717
    .line 718
    throw v0
.end method

.method public static d(Landroid/app/Activity;)Lcom/bumptech/glide/p;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static e(Landroid/content/Context;)Lcom/bumptech/glide/p;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ly0/o;->b(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static f(Landroidx/fragment/app/Fragment;)Lcom/bumptech/glide/p;
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "You cannot start a load on a fragment before it is attached or after it is destroyed"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lf1/q;->a:[C

    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-ne v1, v2, :cond_0

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v1, 0x0

    .line 36
    :goto_0
    if-nez v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {v0, p0}, Ly0/o;->b(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    iget-object v1, v0, Ly0/o;->l:Ly0/g;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-interface {v1, v2}, Ly0/g;->e(Landroidx/fragment/app/FragmentActivity;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-static {v1}, Lcom/bumptech/glide/c;->a(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    iget-object v3, v0, Ly0/o;->m:Ly0/l;

    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isVisible()Z

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    invoke-virtual/range {v3 .. v8}, Ly0/l;->b(Landroid/content/Context;Lcom/bumptech/glide/c;Landroidx/lifecycle/Lifecycle;Landroidx/fragment/app/FragmentManager;Z)Lcom/bumptech/glide/p;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method


# virtual methods
.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onLowMemory()V
    .locals 3

    .line 1
    invoke-static {}, Lf1/q;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/c;->k:Ln0/l;

    .line 5
    .line 6
    check-cast v0, Lf1/m;

    .line 7
    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lf1/m;->e(J)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/bumptech/glide/c;->j:Lm0/d;

    .line 14
    .line 15
    invoke-interface {v0}, Lm0/d;->d()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/bumptech/glide/c;->m:Lm0/b;

    .line 19
    .line 20
    check-cast v0, Lm0/k;

    .line 21
    .line 22
    monitor-enter v0

    .line 23
    const/4 v1, 0x0

    .line 24
    :try_start_0
    invoke-virtual {v0, v1}, Lm0/k;->b(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw v1
.end method

.method public final onTrimMemory(I)V
    .locals 9

    .line 1
    invoke-static {}, Lf1/q;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/c;->p:Ljava/util/ArrayList;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/c;->p:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    move v4, v3

    .line 15
    :goto_0
    if-ge v4, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    add-int/lit8 v4, v4, 0x1

    .line 22
    .line 23
    check-cast v5, Lcom/bumptech/glide/p;

    .line 24
    .line 25
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_3

    .line 31
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    iget-object v0, p0, Lcom/bumptech/glide/c;->k:Ln0/l;

    .line 33
    .line 34
    move-object v1, v0

    .line 35
    check-cast v1, Ln0/k;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    const/16 v0, 0xf

    .line 41
    .line 42
    const/16 v2, 0x14

    .line 43
    .line 44
    const/16 v4, 0x28

    .line 45
    .line 46
    if-lt p1, v4, :cond_1

    .line 47
    .line 48
    const-wide/16 v5, 0x0

    .line 49
    .line 50
    invoke-virtual {v1, v5, v6}, Lf1/m;->e(J)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    if-ge p1, v2, :cond_2

    .line 55
    .line 56
    if-ne p1, v0, :cond_3

    .line 57
    .line 58
    :cond_2
    monitor-enter v1

    .line 59
    :try_start_1
    iget-wide v5, v1, Lf1/m;->b:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 60
    .line 61
    monitor-exit v1

    .line 62
    const-wide/16 v7, 0x2

    .line 63
    .line 64
    div-long/2addr v5, v7

    .line 65
    invoke-virtual {v1, v5, v6}, Lf1/m;->e(J)V

    .line 66
    .line 67
    .line 68
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/bumptech/glide/c;->j:Lm0/d;

    .line 69
    .line 70
    invoke-interface {v1, p1}, Lm0/d;->c(I)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lcom/bumptech/glide/c;->m:Lm0/b;

    .line 74
    .line 75
    move-object v5, v1

    .line 76
    check-cast v5, Lm0/k;

    .line 77
    .line 78
    monitor-enter v5

    .line 79
    if-lt p1, v4, :cond_4

    .line 80
    .line 81
    :try_start_2
    monitor-enter v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 82
    :try_start_3
    invoke-virtual {v5, v3}, Lm0/k;->b(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 83
    .line 84
    .line 85
    :try_start_4
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 86
    goto :goto_2

    .line 87
    :catchall_1
    move-exception p1

    .line 88
    :try_start_5
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 89
    :try_start_6
    throw p1

    .line 90
    :cond_4
    if-ge p1, v2, :cond_5

    .line 91
    .line 92
    if-ne p1, v0, :cond_6

    .line 93
    .line 94
    :cond_5
    iget p1, v5, Lm0/k;->e:I

    .line 95
    .line 96
    div-int/lit8 p1, p1, 0x2

    .line 97
    .line 98
    invoke-virtual {v5, p1}, Lm0/k;->b(I)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 99
    .line 100
    .line 101
    :cond_6
    :goto_2
    monitor-exit v5

    .line 102
    return-void

    .line 103
    :catchall_2
    move-exception p1

    .line 104
    :try_start_7
    monitor-exit v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 105
    throw p1

    .line 106
    :catchall_3
    move-exception p1

    .line 107
    :try_start_8
    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 108
    throw p1

    .line 109
    :goto_3
    :try_start_9
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 110
    throw p1
.end method
