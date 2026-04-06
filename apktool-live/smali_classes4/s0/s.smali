.class public final Ls0/s;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final f:Lj0/i;

.field public static final g:Lj0/i;

.field public static final h:Lj0/i;

.field public static final i:Lj0/i;

.field public static final j:Ljava/util/Set;

.field public static final k:Lb4/c;

.field public static final l:Ljava/util/Set;

.field public static final m:Ljava/util/ArrayDeque;


# instance fields
.field public final a:Lm0/d;

.field public final b:Landroid/util/DisplayMetrics;

.field public final c:Lm0/b;

.field public final d:Ljava/util/List;

.field public final e:Ls0/b0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat"

    .line 2
    .line 3
    sget-object v1, Lj0/b;->l:Lj0/b;

    .line 4
    .line 5
    invoke-static {v1, v0}, Lj0/i;->a(Ljava/lang/Object;Ljava/lang/String;)Lj0/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Ls0/s;->f:Lj0/i;

    .line 10
    .line 11
    new-instance v0, Lj0/i;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    sget-object v2, Lj0/i;->e:Lb4/c;

    .line 15
    .line 16
    const-string v3, "com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace"

    .line 17
    .line 18
    invoke-direct {v0, v3, v1, v2}, Lj0/i;-><init>(Ljava/lang/String;Ljava/lang/Object;Lj0/h;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Ls0/s;->g:Lj0/i;

    .line 22
    .line 23
    sget-object v0, Ls0/q;->a:Ls0/p;

    .line 24
    .line 25
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 26
    .line 27
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize"

    .line 28
    .line 29
    invoke-static {v0, v1}, Lj0/i;->a(Ljava/lang/Object;Ljava/lang/String;)Lj0/i;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sput-object v1, Ls0/s;->h:Lj0/i;

    .line 34
    .line 35
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode"

    .line 36
    .line 37
    invoke-static {v0, v1}, Lj0/i;->a(Ljava/lang/Object;Ljava/lang/String;)Lj0/i;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Ls0/s;->i:Lj0/i;

    .line 42
    .line 43
    new-instance v0, Ljava/util/HashSet;

    .line 44
    .line 45
    const-string v1, "image/vnd.wap.wbmp"

    .line 46
    .line 47
    const-string v2, "image/x-ico"

    .line 48
    .line 49
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sput-object v0, Ls0/s;->j:Ljava/util/Set;

    .line 65
    .line 66
    new-instance v0, Lb4/c;

    .line 67
    .line 68
    const/16 v1, 0x1d

    .line 69
    .line 70
    invoke-direct {v0, v1}, Lb4/c;-><init>(I)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Ls0/s;->k:Lb4/c;

    .line 74
    .line 75
    sget-object v0, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->JPEG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 76
    .line 77
    sget-object v1, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG_A:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 78
    .line 79
    sget-object v2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 80
    .line 81
    invoke-static {v0, v1, v2}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Ls0/s;->l:Ljava/util/Set;

    .line 90
    .line 91
    sget-object v0, Lf1/q;->a:[C

    .line 92
    .line 93
    new-instance v0, Ljava/util/ArrayDeque;

    .line 94
    .line 95
    const/4 v1, 0x0

    .line 96
    invoke-direct {v0, v1}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 97
    .line 98
    .line 99
    sput-object v0, Ls0/s;->m:Ljava/util/ArrayDeque;

    .line 100
    .line 101
    return-void
.end method

.method public constructor <init>(Ljava/util/List;Landroid/util/DisplayMetrics;Lm0/d;Lm0/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lj0/f;",
            ">;",
            "Landroid/util/DisplayMetrics;",
            "Lm0/d;",
            "Lm0/b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ls0/b0;->a()Ls0/b0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Ls0/s;->e:Ls0/b0;

    .line 9
    .line 10
    iput-object p1, p0, Ls0/s;->d:Ljava/util/List;

    .line 11
    .line 12
    const-string p1, "Argument must not be null"

    .line 13
    .line 14
    invoke-static {p2, p1}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Ls0/s;->b:Landroid/util/DisplayMetrics;

    .line 18
    .line 19
    invoke-static {p3, p1}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object p3, p0, Ls0/s;->a:Lm0/d;

    .line 23
    .line 24
    invoke-static {p4, p1}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iput-object p4, p0, Ls0/s;->c:Lm0/b;

    .line 28
    .line 29
    return-void
.end method

.method public static c(Ll0/h;Landroid/graphics/BitmapFactory$Options;Ls0/r;Lm0/d;)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    const-string v0, "Downsampler"

    .line 2
    .line 3
    iget-boolean v1, p1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-interface {p2}, Ls0/r;->e()V

    .line 8
    .line 9
    .line 10
    iget v1, p0, Ll0/h;->j:I

    .line 11
    .line 12
    packed-switch v1, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_0
    iget-object v1, p0, Ll0/h;->k:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lcom/bumptech/glide/load/data/o;

    .line 19
    .line 20
    iget-object v1, v1, Lcom/bumptech/glide/load/data/o;->j:Ls0/f0;

    .line 21
    .line 22
    monitor-enter v1

    .line 23
    :try_start_0
    iget-object v2, v1, Ls0/f0;->j:[B

    .line 24
    .line 25
    array-length v2, v2

    .line 26
    iput v2, v1, Ls0/f0;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    monitor-exit v1

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p0

    .line 33
    :cond_0
    :goto_0
    :pswitch_1
    iget v1, p1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 34
    .line 35
    iget v2, p1, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 36
    .line 37
    iget-object v3, p1, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 38
    .line 39
    sget-object v4, Ls0/j0;->b:Ljava/util/concurrent/locks/Lock;

    .line 40
    .line 41
    invoke-interface {v4}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 42
    .line 43
    .line 44
    :try_start_2
    invoke-virtual {p0, p1}, Ll0/h;->c(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 45
    .line 46
    .line 47
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 48
    invoke-interface {v4}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 49
    .line 50
    .line 51
    return-object p0

    .line 52
    :catch_0
    move-exception v4

    .line 53
    :try_start_3
    new-instance v5, Ljava/io/IOException;

    .line 54
    .line 55
    const-string v6, "Exception decoding bitmap, outWidth: "

    .line 56
    .line 57
    const-string v7, ", outHeight: "

    .line 58
    .line 59
    const-string v8, ", outMimeType: "

    .line 60
    .line 61
    invoke-static {v1, v2, v6, v7, v8}, La5/a;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v2, ", inBitmap: "

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget-object v2, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 74
    .line 75
    invoke-static {v2}, Ls0/s;->d(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-direct {v5, v1, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    const/4 v1, 0x3

    .line 90
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_1

    .line 95
    .line 96
    const-string v1, "Failed to decode with inBitmap, trying again without Bitmap re-use"

    .line 97
    .line 98
    invoke-static {v0, v1, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 99
    .line 100
    .line 101
    :cond_1
    iget-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 102
    .line 103
    if-eqz v0, :cond_2

    .line 104
    .line 105
    :try_start_4
    invoke-interface {p3, v0}, Lm0/d;->b(Landroid/graphics/Bitmap;)V

    .line 106
    .line 107
    .line 108
    const/4 v0, 0x0

    .line 109
    iput-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 110
    .line 111
    invoke-static {p0, p1, p2, p3}, Ls0/s;->c(Ll0/h;Landroid/graphics/BitmapFactory$Options;Ls0/r;Lm0/d;)Landroid/graphics/Bitmap;

    .line 112
    .line 113
    .line 114
    move-result-object p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 115
    sget-object p1, Ls0/j0;->b:Ljava/util/concurrent/locks/Lock;

    .line 116
    .line 117
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 118
    .line 119
    .line 120
    return-object p0

    .line 121
    :catch_1
    :try_start_5
    throw v5

    .line 122
    :cond_2
    throw v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 123
    :catchall_1
    move-exception p0

    .line 124
    sget-object p1, Ls0/j0;->b:Ljava/util/concurrent/locks/Lock;

    .line 125
    .line 126
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 127
    .line 128
    .line 129
    throw p0

    .line 130
    nop

    .line 131
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static d(Landroid/graphics/Bitmap;)Ljava/lang/String;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, " ("

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getAllocationByteCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, ")"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v2, "["

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, "x"

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, "] "

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method public static e(Landroid/graphics/BitmapFactory$Options;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inTempStorage:[B

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 6
    .line 7
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    iput v2, p0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 11
    .line 12
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 13
    .line 14
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 15
    .line 16
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 17
    .line 18
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 19
    .line 20
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    const/16 v4, 0x1a

    .line 23
    .line 24
    if-lt v3, v4, :cond_0

    .line 25
    .line 26
    invoke-static {p0}, Lokhttp3/b;->s(Landroid/graphics/BitmapFactory$Options;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lokhttp3/b;->C(Landroid/graphics/BitmapFactory$Options;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p0}, Lokhttp3/b;->D(Landroid/graphics/BitmapFactory$Options;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 36
    .line 37
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 38
    .line 39
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 42
    .line 43
    iput-boolean v2, p0, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final a(Ll0/h;IILj0/j;Ls0/r;)Ls0/f;
    .locals 14

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    iget-object v2, p0, Ls0/s;->c:Lm0/b;

    .line 4
    .line 5
    const-class v3, [B

    .line 6
    .line 7
    check-cast v2, Lm0/k;

    .line 8
    .line 9
    const/high16 v4, 0x10000

    .line 10
    .line 11
    invoke-virtual {v2, v3, v4}, Lm0/k;->c(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    move-object v12, v2

    .line 16
    check-cast v12, [B

    .line 17
    .line 18
    const-class v2, Ls0/s;

    .line 19
    .line 20
    monitor-enter v2

    .line 21
    :try_start_0
    sget-object v13, Ls0/s;->m:Ljava/util/ArrayDeque;

    .line 22
    .line 23
    monitor-enter v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    :try_start_1
    invoke-virtual {v13}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroid/graphics/BitmapFactory$Options;

    .line 29
    .line 30
    monitor-exit v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    :try_start_2
    new-instance v3, Landroid/graphics/BitmapFactory$Options;

    .line 34
    .line 35
    invoke-direct {v3}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-static {v3}, Ls0/s;->e(Landroid/graphics/BitmapFactory$Options;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto/16 :goto_3

    .line 44
    .line 45
    :cond_0
    :goto_0
    monitor-exit v2

    .line 46
    iput-object v12, v3, Landroid/graphics/BitmapFactory$Options;->inTempStorage:[B

    .line 47
    .line 48
    sget-object v2, Ls0/s;->f:Lj0/i;

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Lj0/j;->c(Lj0/i;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    move-object v5, v2

    .line 55
    check-cast v5, Lj0/b;

    .line 56
    .line 57
    sget-object v2, Ls0/s;->g:Lj0/i;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Lj0/j;->c(Lj0/i;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    move-object v6, v2

    .line 64
    check-cast v6, Lj0/k;

    .line 65
    .line 66
    sget-object v2, Ls0/q;->f:Lj0/i;

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Lj0/j;->c(Lj0/i;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    move-object v4, v2

    .line 73
    check-cast v4, Ls0/q;

    .line 74
    .line 75
    sget-object v2, Ls0/s;->h:Lj0/i;

    .line 76
    .line 77
    invoke-virtual {v0, v2}, Lj0/j;->c(Lj0/i;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    sget-object v2, Ls0/s;->i:Lj0/i;

    .line 88
    .line 89
    invoke-virtual {v0, v2}, Lj0/j;->c(Lj0/i;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    if-eqz v7, :cond_1

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Lj0/j;->c(Lj0/i;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Ljava/lang/Boolean;

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_1

    .line 106
    .line 107
    const/4 v0, 0x1

    .line 108
    :goto_1
    move-object v1, p0

    .line 109
    move-object v2, p1

    .line 110
    move/from16 v8, p2

    .line 111
    .line 112
    move/from16 v9, p3

    .line 113
    .line 114
    move-object/from16 v11, p5

    .line 115
    .line 116
    move v7, v0

    .line 117
    goto :goto_2

    .line 118
    :cond_1
    const/4 v0, 0x0

    .line 119
    goto :goto_1

    .line 120
    :goto_2
    :try_start_3
    invoke-virtual/range {v1 .. v11}, Ls0/s;->b(Ll0/h;Landroid/graphics/BitmapFactory$Options;Ls0/q;Lj0/b;Lj0/k;ZIIZLs0/r;)Landroid/graphics/Bitmap;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget-object v2, p0, Ls0/s;->a:Lm0/d;

    .line 125
    .line 126
    invoke-static {v0, v2}, Ls0/f;->b(Landroid/graphics/Bitmap;Lm0/d;)Ls0/f;

    .line 127
    .line 128
    .line 129
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 130
    invoke-static {v3}, Ls0/s;->e(Landroid/graphics/BitmapFactory$Options;)V

    .line 131
    .line 132
    .line 133
    monitor-enter v13

    .line 134
    :try_start_4
    invoke-virtual {v13, v3}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    monitor-exit v13
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 138
    iget-object v2, p0, Ls0/s;->c:Lm0/b;

    .line 139
    .line 140
    check-cast v2, Lm0/k;

    .line 141
    .line 142
    invoke-virtual {v2, v12}, Lm0/k;->g(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    return-object v0

    .line 146
    :catchall_1
    move-exception v0

    .line 147
    :try_start_5
    monitor-exit v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 148
    throw v0

    .line 149
    :catchall_2
    move-exception v0

    .line 150
    invoke-static {v3}, Ls0/s;->e(Landroid/graphics/BitmapFactory$Options;)V

    .line 151
    .line 152
    .line 153
    sget-object v4, Ls0/s;->m:Ljava/util/ArrayDeque;

    .line 154
    .line 155
    monitor-enter v4

    .line 156
    :try_start_6
    invoke-virtual {v4, v3}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 160
    iget-object v2, p0, Ls0/s;->c:Lm0/b;

    .line 161
    .line 162
    check-cast v2, Lm0/k;

    .line 163
    .line 164
    invoke-virtual {v2, v12}, Lm0/k;->g(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    throw v0

    .line 168
    :catchall_3
    move-exception v0

    .line 169
    :try_start_7
    monitor-exit v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 170
    throw v0

    .line 171
    :catchall_4
    move-exception v0

    .line 172
    :try_start_8
    monitor-exit v13
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 173
    :try_start_9
    throw v0

    .line 174
    :goto_3
    monitor-exit v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 175
    throw v0
.end method

.method public final b(Ll0/h;Landroid/graphics/BitmapFactory$Options;Ls0/q;Lj0/b;Lj0/k;ZIIZLs0/r;)Landroid/graphics/Bitmap;
    .locals 42

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v0, p3

    .line 8
    .line 9
    move/from16 v6, p7

    .line 10
    .line 11
    move/from16 v7, p8

    .line 12
    .line 13
    move-object/from16 v8, p10

    .line 14
    .line 15
    sget v9, Lf1/k;->b:I

    .line 16
    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 18
    .line 19
    .line 20
    move-result-wide v9

    .line 21
    const/4 v11, 0x1

    .line 22
    iput-boolean v11, v3, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 23
    .line 24
    iget-object v12, v1, Ls0/s;->a:Lm0/d;

    .line 25
    .line 26
    invoke-static {v2, v3, v8, v12}, Ls0/s;->c(Ll0/h;Landroid/graphics/BitmapFactory$Options;Ls0/r;Lm0/d;)Landroid/graphics/Bitmap;

    .line 27
    .line 28
    .line 29
    const/4 v13, 0x0

    .line 30
    iput-boolean v13, v3, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 31
    .line 32
    iget v14, v3, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 33
    .line 34
    iget v15, v3, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 35
    .line 36
    filled-new-array {v14, v15}, [I

    .line 37
    .line 38
    .line 39
    move-result-object v14

    .line 40
    aget v15, v14, v13

    .line 41
    .line 42
    aget v14, v14, v11

    .line 43
    .line 44
    iget-object v11, v3, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 45
    .line 46
    const/4 v13, -0x1

    .line 47
    if-eq v15, v13, :cond_1

    .line 48
    .line 49
    if-ne v14, v13, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move/from16 v17, p6

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    :goto_0
    const/16 v17, 0x0

    .line 56
    .line 57
    :goto_1
    iget v13, v2, Ll0/h;->j:I

    .line 58
    .line 59
    const/16 v19, 0x0

    .line 60
    .line 61
    packed-switch v13, :pswitch_data_0

    .line 62
    .line 63
    .line 64
    iget-object v13, v2, Ll0/h;->l:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v13, Ljava/util/List;

    .line 67
    .line 68
    move-wide/from16 v20, v9

    .line 69
    .line 70
    iget-object v9, v2, Ll0/h;->m:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v9, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder;

    .line 73
    .line 74
    iget-object v10, v2, Ll0/h;->k:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v10, Lm0/b;

    .line 77
    .line 78
    move-object/from16 p6, v9

    .line 79
    .line 80
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    move-object/from16 v22, v11

    .line 85
    .line 86
    const/4 v11, 0x0

    .line 87
    :goto_2
    if-ge v11, v9, :cond_4

    .line 88
    .line 89
    invoke-interface {v13, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v23

    .line 93
    move/from16 v24, v9

    .line 94
    .line 95
    move-object/from16 v9, v23

    .line 96
    .line 97
    check-cast v9, Lj0/f;

    .line 98
    .line 99
    move/from16 v23, v11

    .line 100
    .line 101
    :try_start_0
    new-instance v11, Ls0/f0;

    .line 102
    .line 103
    move-object/from16 v25, v13

    .line 104
    .line 105
    new-instance v13, Ljava/io/FileInputStream;

    .line 106
    .line 107
    invoke-virtual/range {p6 .. p6}, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder;->c()Landroid/os/ParcelFileDescriptor;

    .line 108
    .line 109
    .line 110
    move-result-object v26

    .line 111
    invoke-virtual/range {v26 .. v26}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-direct {v13, v5}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 116
    .line 117
    .line 118
    invoke-direct {v11, v13, v10}, Ls0/f0;-><init>(Ljava/io/InputStream;Lm0/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 119
    .line 120
    .line 121
    :try_start_1
    invoke-interface {v9, v11, v10}, Lj0/f;->e(Ljava/io/InputStream;Lm0/b;)I

    .line 122
    .line 123
    .line 124
    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 125
    invoke-virtual {v11}, Ls0/f0;->release()V

    .line 126
    .line 127
    .line 128
    invoke-virtual/range {p6 .. p6}, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder;->c()Landroid/os/ParcelFileDescriptor;

    .line 129
    .line 130
    .line 131
    const/4 v9, -0x1

    .line 132
    if-eq v5, v9, :cond_2

    .line 133
    .line 134
    :goto_3
    move v13, v5

    .line 135
    goto/16 :goto_7

    .line 136
    .line 137
    :cond_2
    add-int/lit8 v11, v23, 0x1

    .line 138
    .line 139
    move/from16 v9, v24

    .line 140
    .line 141
    move-object/from16 v13, v25

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catchall_0
    move-exception v0

    .line 145
    move-object/from16 v19, v11

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :catchall_1
    move-exception v0

    .line 149
    :goto_4
    if-eqz v19, :cond_3

    .line 150
    .line 151
    invoke-virtual/range {v19 .. v19}, Ls0/f0;->release()V

    .line 152
    .line 153
    .line 154
    :cond_3
    invoke-virtual/range {p6 .. p6}, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder;->c()Landroid/os/ParcelFileDescriptor;

    .line 155
    .line 156
    .line 157
    throw v0

    .line 158
    :cond_4
    const/4 v13, -0x1

    .line 159
    goto :goto_7

    .line 160
    :pswitch_0
    move-wide/from16 v20, v9

    .line 161
    .line 162
    move-object/from16 v22, v11

    .line 163
    .line 164
    iget-object v5, v2, Ll0/h;->m:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v5, Ljava/util/List;

    .line 167
    .line 168
    iget-object v9, v2, Ll0/h;->k:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v9, Lcom/bumptech/glide/load/data/o;

    .line 171
    .line 172
    iget-object v9, v9, Lcom/bumptech/glide/load/data/o;->j:Ls0/f0;

    .line 173
    .line 174
    invoke-virtual {v9}, Ls0/f0;->reset()V

    .line 175
    .line 176
    .line 177
    iget-object v10, v2, Ll0/h;->l:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v10, Lm0/b;

    .line 180
    .line 181
    invoke-static {v5, v9, v10}, Lea/f0;->y(Ljava/util/List;Ljava/io/InputStream;Lm0/b;)I

    .line 182
    .line 183
    .line 184
    move-result v13

    .line 185
    goto :goto_7

    .line 186
    :pswitch_1
    move-wide/from16 v20, v9

    .line 187
    .line 188
    move-object/from16 v22, v11

    .line 189
    .line 190
    iget-object v5, v2, Ll0/h;->l:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast v5, Ljava/util/List;

    .line 193
    .line 194
    iget-object v9, v2, Ll0/h;->k:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v9, Ljava/nio/ByteBuffer;

    .line 197
    .line 198
    invoke-static {v9}, Lf1/c;->c(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 199
    .line 200
    .line 201
    move-result-object v9

    .line 202
    iget-object v10, v2, Ll0/h;->m:Ljava/lang/Object;

    .line 203
    .line 204
    check-cast v10, Lm0/b;

    .line 205
    .line 206
    if-nez v9, :cond_6

    .line 207
    .line 208
    :cond_5
    const/4 v10, -0x1

    .line 209
    goto :goto_6

    .line 210
    :cond_6
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 211
    .line 212
    .line 213
    move-result v11

    .line 214
    const/4 v13, 0x0

    .line 215
    :goto_5
    if-ge v13, v11, :cond_5

    .line 216
    .line 217
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v23

    .line 221
    move-object/from16 p6, v5

    .line 222
    .line 223
    move-object/from16 v5, v23

    .line 224
    .line 225
    check-cast v5, Lj0/f;

    .line 226
    .line 227
    :try_start_2
    invoke-interface {v5, v9, v10}, Lj0/f;->a(Ljava/nio/ByteBuffer;Lm0/b;)I

    .line 228
    .line 229
    .line 230
    move-result v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 231
    move-object/from16 v23, v10

    .line 232
    .line 233
    const/4 v10, 0x0

    .line 234
    invoke-virtual {v9, v10}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 235
    .line 236
    .line 237
    move-result-object v16

    .line 238
    check-cast v16, Ljava/nio/ByteBuffer;

    .line 239
    .line 240
    const/4 v10, -0x1

    .line 241
    if-eq v5, v10, :cond_7

    .line 242
    .line 243
    goto :goto_3

    .line 244
    :cond_7
    add-int/lit8 v13, v13, 0x1

    .line 245
    .line 246
    move-object/from16 v5, p6

    .line 247
    .line 248
    move-object/from16 v10, v23

    .line 249
    .line 250
    goto :goto_5

    .line 251
    :catchall_2
    move-exception v0

    .line 252
    const/4 v10, 0x0

    .line 253
    invoke-virtual {v9, v10}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    check-cast v2, Ljava/nio/ByteBuffer;

    .line 258
    .line 259
    throw v0

    .line 260
    :goto_6
    move v13, v10

    .line 261
    :goto_7
    const/16 v5, 0x5a

    .line 262
    .line 263
    packed-switch v13, :pswitch_data_1

    .line 264
    .line 265
    .line 266
    const/4 v10, 0x0

    .line 267
    goto :goto_8

    .line 268
    :pswitch_2
    const/16 v10, 0x10e

    .line 269
    .line 270
    goto :goto_8

    .line 271
    :pswitch_3
    move v10, v5

    .line 272
    goto :goto_8

    .line 273
    :pswitch_4
    const/16 v10, 0xb4

    .line 274
    .line 275
    :goto_8
    packed-switch v13, :pswitch_data_2

    .line 276
    .line 277
    .line 278
    const/4 v11, 0x0

    .line 279
    goto :goto_9

    .line 280
    :pswitch_5
    const/4 v11, 0x1

    .line 281
    :goto_9
    const/high16 v9, -0x80000000

    .line 282
    .line 283
    if-ne v6, v9, :cond_a

    .line 284
    .line 285
    if-eq v10, v5, :cond_9

    .line 286
    .line 287
    const/16 v5, 0x10e

    .line 288
    .line 289
    if-ne v10, v5, :cond_8

    .line 290
    .line 291
    goto :goto_a

    .line 292
    :cond_8
    move/from16 v27, v15

    .line 293
    .line 294
    goto :goto_b

    .line 295
    :cond_9
    const/16 v5, 0x10e

    .line 296
    .line 297
    :goto_a
    move/from16 v27, v14

    .line 298
    .line 299
    goto :goto_b

    .line 300
    :cond_a
    const/16 v5, 0x10e

    .line 301
    .line 302
    move/from16 v27, v6

    .line 303
    .line 304
    :goto_b
    if-ne v7, v9, :cond_d

    .line 305
    .line 306
    const/16 v9, 0x5a

    .line 307
    .line 308
    if-eq v10, v9, :cond_c

    .line 309
    .line 310
    if-ne v10, v5, :cond_b

    .line 311
    .line 312
    goto :goto_c

    .line 313
    :cond_b
    move v5, v14

    .line 314
    goto :goto_d

    .line 315
    :cond_c
    :goto_c
    move v5, v15

    .line 316
    goto :goto_d

    .line 317
    :cond_d
    move v5, v7

    .line 318
    :goto_d
    invoke-virtual {v2}, Ll0/h;->d()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 319
    .line 320
    .line 321
    move-result-object v9

    .line 322
    move/from16 v23, v13

    .line 323
    .line 324
    const-string v13, ", target density: "

    .line 325
    .line 326
    const-string v7, ", density: "

    .line 327
    .line 328
    const/high16 v26, 0x3f800000    # 1.0f

    .line 329
    .line 330
    const-string v6, "x"

    .line 331
    .line 332
    const-string v4, "Downsampler"

    .line 333
    .line 334
    move/from16 v28, v11

    .line 335
    .line 336
    const-string v11, "]"

    .line 337
    .line 338
    if-lez v15, :cond_e

    .line 339
    .line 340
    if-gtz v14, :cond_f

    .line 341
    .line 342
    :cond_e
    move-object v8, v7

    .line 343
    move-object v0, v11

    .line 344
    move-object/from16 p3, v12

    .line 345
    .line 346
    move-object v7, v13

    .line 347
    move/from16 v1, v27

    .line 348
    .line 349
    const/4 v10, 0x3

    .line 350
    goto/16 :goto_1b

    .line 351
    .line 352
    :cond_f
    const/16 v1, 0x5a

    .line 353
    .line 354
    if-eq v10, v1, :cond_11

    .line 355
    .line 356
    const/16 v1, 0x10e

    .line 357
    .line 358
    if-ne v10, v1, :cond_10

    .line 359
    .line 360
    goto :goto_f

    .line 361
    :cond_10
    move-object/from16 v18, v7

    .line 362
    .line 363
    move-object/from16 p6, v11

    .line 364
    .line 365
    move v7, v14

    .line 366
    move v11, v15

    .line 367
    :goto_e
    move/from16 v1, v27

    .line 368
    .line 369
    move-object/from16 v27, v13

    .line 370
    .line 371
    goto :goto_10

    .line 372
    :cond_11
    :goto_f
    move-object/from16 v18, v7

    .line 373
    .line 374
    move-object/from16 p6, v11

    .line 375
    .line 376
    move v11, v14

    .line 377
    move v7, v15

    .line 378
    goto :goto_e

    .line 379
    :goto_10
    invoke-virtual {v0, v11, v7, v1, v5}, Ls0/q;->b(IIII)F

    .line 380
    .line 381
    .line 382
    move-result v13

    .line 383
    const/16 v29, 0x0

    .line 384
    .line 385
    cmpg-float v29, v13, v29

    .line 386
    .line 387
    if-lez v29, :cond_21

    .line 388
    .line 389
    move/from16 v29, v13

    .line 390
    .line 391
    invoke-virtual {v0, v11, v7, v1, v5}, Ls0/q;->a(IIII)I

    .line 392
    .line 393
    .line 394
    move-result v13

    .line 395
    if-eqz v13, :cond_20

    .line 396
    .line 397
    move/from16 v30, v10

    .line 398
    .line 399
    int-to-float v10, v11

    .line 400
    move/from16 p6, v10

    .line 401
    .line 402
    mul-float v10, v29, p6

    .line 403
    .line 404
    move/from16 v31, v11

    .line 405
    .line 406
    float-to-double v10, v10

    .line 407
    const-wide/high16 v32, 0x3fe0000000000000L    # 0.5

    .line 408
    .line 409
    add-double v10, v10, v32

    .line 410
    .line 411
    double-to-int v10, v10

    .line 412
    int-to-float v11, v7

    .line 413
    move/from16 v34, v7

    .line 414
    .line 415
    mul-float v7, v29, v11

    .line 416
    .line 417
    move/from16 v35, v10

    .line 418
    .line 419
    move/from16 v36, v11

    .line 420
    .line 421
    float-to-double v10, v7

    .line 422
    add-double v10, v10, v32

    .line 423
    .line 424
    double-to-int v7, v10

    .line 425
    div-int v11, v31, v35

    .line 426
    .line 427
    div-int v7, v34, v7

    .line 428
    .line 429
    const/4 v10, 0x1

    .line 430
    if-ne v13, v10, :cond_12

    .line 431
    .line 432
    invoke-static {v11, v7}, Ljava/lang/Math;->max(II)I

    .line 433
    .line 434
    .line 435
    move-result v7

    .line 436
    goto :goto_11

    .line 437
    :cond_12
    invoke-static {v11, v7}, Ljava/lang/Math;->min(II)I

    .line 438
    .line 439
    .line 440
    move-result v7

    .line 441
    :goto_11
    invoke-static {v7}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 442
    .line 443
    .line 444
    move-result v7

    .line 445
    invoke-static {v10, v7}, Ljava/lang/Math;->max(II)I

    .line 446
    .line 447
    .line 448
    move-result v7

    .line 449
    if-ne v13, v10, :cond_13

    .line 450
    .line 451
    int-to-float v10, v7

    .line 452
    div-float v11, v26, v29

    .line 453
    .line 454
    cmpg-float v10, v10, v11

    .line 455
    .line 456
    if-gez v10, :cond_13

    .line 457
    .line 458
    shl-int/lit8 v7, v7, 0x1

    .line 459
    .line 460
    :cond_13
    iput v7, v3, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 461
    .line 462
    sget-object v10, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->JPEG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 463
    .line 464
    if-ne v9, v10, :cond_14

    .line 465
    .line 466
    const/16 v9, 0x8

    .line 467
    .line 468
    invoke-static {v7, v9}, Ljava/lang/Math;->min(II)I

    .line 469
    .line 470
    .line 471
    move-result v9

    .line 472
    int-to-float v9, v9

    .line 473
    div-float v10, p6, v9

    .line 474
    .line 475
    float-to-double v10, v10

    .line 476
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 477
    .line 478
    .line 479
    move-result-wide v10

    .line 480
    double-to-int v10, v10

    .line 481
    div-float v11, v36, v9

    .line 482
    .line 483
    move v13, v10

    .line 484
    float-to-double v9, v11

    .line 485
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 486
    .line 487
    .line 488
    move-result-wide v9

    .line 489
    double-to-int v9, v9

    .line 490
    div-int/lit8 v10, v7, 0x8

    .line 491
    .line 492
    if-lez v10, :cond_19

    .line 493
    .line 494
    div-int v11, v13, v10

    .line 495
    .line 496
    div-int/2addr v9, v10

    .line 497
    move v10, v11

    .line 498
    goto :goto_15

    .line 499
    :cond_14
    sget-object v10, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 500
    .line 501
    if-eq v9, v10, :cond_1a

    .line 502
    .line 503
    sget-object v10, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG_A:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 504
    .line 505
    if-ne v9, v10, :cond_15

    .line 506
    .line 507
    goto :goto_14

    .line 508
    :cond_15
    invoke-virtual {v9}, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->isWebp()Z

    .line 509
    .line 510
    .line 511
    move-result v9

    .line 512
    if-eqz v9, :cond_16

    .line 513
    .line 514
    int-to-float v9, v7

    .line 515
    div-float v10, p6, v9

    .line 516
    .line 517
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 518
    .line 519
    .line 520
    move-result v10

    .line 521
    div-float v11, v36, v9

    .line 522
    .line 523
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    .line 524
    .line 525
    .line 526
    move-result v9

    .line 527
    goto :goto_15

    .line 528
    :cond_16
    rem-int v11, v31, v7

    .line 529
    .line 530
    if-nez v11, :cond_17

    .line 531
    .line 532
    rem-int v9, v34, v7

    .line 533
    .line 534
    if-eqz v9, :cond_18

    .line 535
    .line 536
    :cond_17
    const/4 v10, 0x1

    .line 537
    goto :goto_12

    .line 538
    :cond_18
    div-int v10, v31, v7

    .line 539
    .line 540
    div-int v9, v34, v7

    .line 541
    .line 542
    goto :goto_15

    .line 543
    :goto_12
    iput-boolean v10, v3, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 544
    .line 545
    invoke-static {v2, v3, v8, v12}, Ls0/s;->c(Ll0/h;Landroid/graphics/BitmapFactory$Options;Ls0/r;Lm0/d;)Landroid/graphics/Bitmap;

    .line 546
    .line 547
    .line 548
    const/4 v9, 0x0

    .line 549
    iput-boolean v9, v3, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 550
    .line 551
    iget v11, v3, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 552
    .line 553
    iget v13, v3, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 554
    .line 555
    filled-new-array {v11, v13}, [I

    .line 556
    .line 557
    .line 558
    move-result-object v11

    .line 559
    aget v13, v11, v9

    .line 560
    .line 561
    aget v9, v11, v10

    .line 562
    .line 563
    :cond_19
    :goto_13
    move v10, v13

    .line 564
    goto :goto_15

    .line 565
    :cond_1a
    :goto_14
    int-to-float v9, v7

    .line 566
    div-float v10, p6, v9

    .line 567
    .line 568
    float-to-double v10, v10

    .line 569
    invoke-static {v10, v11}, Ljava/lang/Math;->floor(D)D

    .line 570
    .line 571
    .line 572
    move-result-wide v10

    .line 573
    double-to-int v10, v10

    .line 574
    div-float v11, v36, v9

    .line 575
    .line 576
    move v13, v10

    .line 577
    float-to-double v9, v11

    .line 578
    invoke-static {v9, v10}, Ljava/lang/Math;->floor(D)D

    .line 579
    .line 580
    .line 581
    move-result-wide v9

    .line 582
    double-to-int v9, v9

    .line 583
    goto :goto_13

    .line 584
    :goto_15
    invoke-virtual {v0, v10, v9, v1, v5}, Ls0/q;->b(IIII)F

    .line 585
    .line 586
    .line 587
    move-result v0

    .line 588
    move-object v13, v12

    .line 589
    float-to-double v11, v0

    .line 590
    const-wide/high16 v34, 0x3ff0000000000000L    # 1.0

    .line 591
    .line 592
    cmpg-double v0, v11, v34

    .line 593
    .line 594
    if-gtz v0, :cond_1b

    .line 595
    .line 596
    move-wide/from16 v36, v11

    .line 597
    .line 598
    goto :goto_16

    .line 599
    :cond_1b
    div-double v36, v34, v11

    .line 600
    .line 601
    :goto_16
    const-wide v38, 0x41dfffffffc00000L    # 2.147483647E9

    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    mul-double v36, v36, v38

    .line 607
    .line 608
    move-wide/from16 v40, v11

    .line 609
    .line 610
    invoke-static/range {v36 .. v37}, Ljava/lang/Math;->round(D)J

    .line 611
    .line 612
    .line 613
    move-result-wide v11

    .line 614
    long-to-int v11, v11

    .line 615
    move-object/from16 p3, v13

    .line 616
    .line 617
    int-to-double v12, v11

    .line 618
    mul-double v12, v12, v40

    .line 619
    .line 620
    add-double v12, v12, v32

    .line 621
    .line 622
    double-to-int v12, v12

    .line 623
    int-to-float v13, v12

    .line 624
    int-to-float v11, v11

    .line 625
    div-float/2addr v13, v11

    .line 626
    move v11, v7

    .line 627
    float-to-double v7, v13

    .line 628
    div-double v7, v40, v7

    .line 629
    .line 630
    int-to-double v12, v12

    .line 631
    mul-double/2addr v7, v12

    .line 632
    add-double v7, v7, v32

    .line 633
    .line 634
    double-to-int v7, v7

    .line 635
    iput v7, v3, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 636
    .line 637
    if-gtz v0, :cond_1c

    .line 638
    .line 639
    move-wide/from16 v34, v40

    .line 640
    .line 641
    goto :goto_17

    .line 642
    :cond_1c
    div-double v34, v34, v40

    .line 643
    .line 644
    :goto_17
    mul-double v34, v34, v38

    .line 645
    .line 646
    invoke-static/range {v34 .. v35}, Ljava/lang/Math;->round(D)J

    .line 647
    .line 648
    .line 649
    move-result-wide v7

    .line 650
    long-to-int v0, v7

    .line 651
    iput v0, v3, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 652
    .line 653
    iget v7, v3, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 654
    .line 655
    if-lez v7, :cond_1d

    .line 656
    .line 657
    if-lez v0, :cond_1d

    .line 658
    .line 659
    if-eq v7, v0, :cond_1d

    .line 660
    .line 661
    const/4 v7, 0x1

    .line 662
    iput-boolean v7, v3, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 663
    .line 664
    :goto_18
    const/4 v7, 0x2

    .line 665
    goto :goto_19

    .line 666
    :cond_1d
    const/4 v7, 0x0

    .line 667
    iput v7, v3, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 668
    .line 669
    iput v7, v3, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 670
    .line 671
    goto :goto_18

    .line 672
    :goto_19
    invoke-static {v4, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 673
    .line 674
    .line 675
    move-result v0

    .line 676
    if-eqz v0, :cond_1f

    .line 677
    .line 678
    const-string v0, "Calculate scaling, source: ["

    .line 679
    .line 680
    const-string v7, "], degreesToRotate: "

    .line 681
    .line 682
    invoke-static {v15, v14, v0, v6, v7}, La5/a;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 683
    .line 684
    .line 685
    move-result-object v0

    .line 686
    move/from16 v7, v30

    .line 687
    .line 688
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 689
    .line 690
    .line 691
    const-string v7, ", target: ["

    .line 692
    .line 693
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 694
    .line 695
    .line 696
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 697
    .line 698
    .line 699
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 700
    .line 701
    .line 702
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 703
    .line 704
    .line 705
    const-string v7, "], power of two scaled: ["

    .line 706
    .line 707
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 708
    .line 709
    .line 710
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 711
    .line 712
    .line 713
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 714
    .line 715
    .line 716
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 717
    .line 718
    .line 719
    const-string v7, "], exact scale factor: "

    .line 720
    .line 721
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 722
    .line 723
    .line 724
    move/from16 v7, v29

    .line 725
    .line 726
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 727
    .line 728
    .line 729
    const-string v7, ", power of 2 sample size: "

    .line 730
    .line 731
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 732
    .line 733
    .line 734
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 735
    .line 736
    .line 737
    const-string v7, ", adjusted scale factor: "

    .line 738
    .line 739
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 740
    .line 741
    .line 742
    move-wide/from16 v7, v40

    .line 743
    .line 744
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 745
    .line 746
    .line 747
    move-object/from16 v7, v27

    .line 748
    .line 749
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 750
    .line 751
    .line 752
    iget v8, v3, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 753
    .line 754
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 755
    .line 756
    .line 757
    move-object/from16 v8, v18

    .line 758
    .line 759
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 760
    .line 761
    .line 762
    iget v9, v3, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 763
    .line 764
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 765
    .line 766
    .line 767
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 768
    .line 769
    .line 770
    move-result-object v0

    .line 771
    invoke-static {v4, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 772
    .line 773
    .line 774
    :cond_1e
    :goto_1a
    move-object/from16 v9, p0

    .line 775
    .line 776
    goto/16 :goto_1c

    .line 777
    .line 778
    :cond_1f
    move-object/from16 v8, v18

    .line 779
    .line 780
    move-object/from16 v7, v27

    .line 781
    .line 782
    goto :goto_1a

    .line 783
    :cond_20
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 784
    .line 785
    const-string v1, "Cannot round with null rounding"

    .line 786
    .line 787
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 788
    .line 789
    .line 790
    throw v0

    .line 791
    :cond_21
    move v7, v13

    .line 792
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 793
    .line 794
    new-instance v3, Ljava/lang/StringBuilder;

    .line 795
    .line 796
    const-string v4, "Cannot scale with factor: "

    .line 797
    .line 798
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 799
    .line 800
    .line 801
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 802
    .line 803
    .line 804
    const-string v4, " from: "

    .line 805
    .line 806
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 807
    .line 808
    .line 809
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 810
    .line 811
    .line 812
    const-string v0, ", source: ["

    .line 813
    .line 814
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 815
    .line 816
    .line 817
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 818
    .line 819
    .line 820
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 821
    .line 822
    .line 823
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 824
    .line 825
    .line 826
    const-string v0, "], target: ["

    .line 827
    .line 828
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 829
    .line 830
    .line 831
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 832
    .line 833
    .line 834
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 835
    .line 836
    .line 837
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 838
    .line 839
    .line 840
    move-object/from16 v0, p6

    .line 841
    .line 842
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 843
    .line 844
    .line 845
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v0

    .line 849
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 850
    .line 851
    .line 852
    throw v2

    .line 853
    :goto_1b
    invoke-static {v4, v10}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 854
    .line 855
    .line 856
    move-result v11

    .line 857
    if-eqz v11, :cond_1e

    .line 858
    .line 859
    new-instance v10, Ljava/lang/StringBuilder;

    .line 860
    .line 861
    const-string v11, "Unable to determine dimensions for: "

    .line 862
    .line 863
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 867
    .line 868
    .line 869
    const-string v9, " with target ["

    .line 870
    .line 871
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 872
    .line 873
    .line 874
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 875
    .line 876
    .line 877
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 878
    .line 879
    .line 880
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 881
    .line 882
    .line 883
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 884
    .line 885
    .line 886
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 891
    .line 892
    .line 893
    goto :goto_1a

    .line 894
    :goto_1c
    iget-object v0, v9, Ls0/s;->e:Ls0/b0;

    .line 895
    .line 896
    move/from16 v10, v17

    .line 897
    .line 898
    move/from16 v11, v28

    .line 899
    .line 900
    invoke-virtual {v0, v1, v5, v10, v11}, Ls0/b0;->c(IIZZ)Z

    .line 901
    .line 902
    .line 903
    move-result v0

    .line 904
    if-eqz v0, :cond_22

    .line 905
    .line 906
    invoke-static {}, Landroidx/compose/ui/autofill/b;->c()Landroid/graphics/Bitmap$Config;

    .line 907
    .line 908
    .line 909
    move-result-object v10

    .line 910
    iput-object v10, v3, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 911
    .line 912
    const/4 v10, 0x0

    .line 913
    iput-boolean v10, v3, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    .line 914
    .line 915
    goto :goto_1d

    .line 916
    :cond_22
    const/4 v10, 0x0

    .line 917
    :goto_1d
    if-eqz v0, :cond_24

    .line 918
    .line 919
    :cond_23
    const/4 v11, 0x1

    .line 920
    goto :goto_20

    .line 921
    :cond_24
    sget-object v0, Lj0/b;->j:Lj0/b;

    .line 922
    .line 923
    move-object/from16 v11, p4

    .line 924
    .line 925
    if-eq v11, v0, :cond_27

    .line 926
    .line 927
    :try_start_3
    invoke-virtual {v2}, Ll0/h;->d()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 928
    .line 929
    .line 930
    move-result-object v0

    .line 931
    invoke-virtual {v0}, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->hasAlpha()Z

    .line 932
    .line 933
    .line 934
    move-result v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 935
    goto :goto_1e

    .line 936
    :catch_0
    move-exception v0

    .line 937
    const/4 v12, 0x3

    .line 938
    invoke-static {v4, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 939
    .line 940
    .line 941
    move-result v12

    .line 942
    if-eqz v12, :cond_25

    .line 943
    .line 944
    new-instance v12, Ljava/lang/StringBuilder;

    .line 945
    .line 946
    const-string v13, "Cannot determine whether the image has alpha or not from header, format "

    .line 947
    .line 948
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 949
    .line 950
    .line 951
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 952
    .line 953
    .line 954
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 955
    .line 956
    .line 957
    move-result-object v11

    .line 958
    invoke-static {v4, v11, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 959
    .line 960
    .line 961
    :cond_25
    move v0, v10

    .line 962
    :goto_1e
    if-eqz v0, :cond_26

    .line 963
    .line 964
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 965
    .line 966
    goto :goto_1f

    .line 967
    :cond_26
    sget-object v0, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 968
    .line 969
    :goto_1f
    iput-object v0, v3, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 970
    .line 971
    sget-object v11, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 972
    .line 973
    if-ne v0, v11, :cond_23

    .line 974
    .line 975
    const/4 v11, 0x1

    .line 976
    iput-boolean v11, v3, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 977
    .line 978
    goto :goto_20

    .line 979
    :cond_27
    const/4 v11, 0x1

    .line 980
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 981
    .line 982
    iput-object v0, v3, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 983
    .line 984
    :goto_20
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 985
    .line 986
    if-ltz v15, :cond_28

    .line 987
    .line 988
    if-ltz v14, :cond_28

    .line 989
    .line 990
    if-eqz p9, :cond_28

    .line 991
    .line 992
    move v10, v1

    .line 993
    goto/16 :goto_23

    .line 994
    .line 995
    :cond_28
    iget v1, v3, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 996
    .line 997
    if-lez v1, :cond_29

    .line 998
    .line 999
    iget v5, v3, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 1000
    .line 1001
    if-lez v5, :cond_29

    .line 1002
    .line 1003
    if-eq v1, v5, :cond_29

    .line 1004
    .line 1005
    move v5, v11

    .line 1006
    goto :goto_21

    .line 1007
    :cond_29
    move v5, v10

    .line 1008
    :goto_21
    if-eqz v5, :cond_2a

    .line 1009
    .line 1010
    int-to-float v1, v1

    .line 1011
    iget v5, v3, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 1012
    .line 1013
    int-to-float v5, v5

    .line 1014
    div-float/2addr v1, v5

    .line 1015
    goto :goto_22

    .line 1016
    :cond_2a
    move/from16 v1, v26

    .line 1017
    .line 1018
    :goto_22
    iget v5, v3, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 1019
    .line 1020
    int-to-float v12, v15

    .line 1021
    int-to-float v13, v5

    .line 1022
    div-float/2addr v12, v13

    .line 1023
    float-to-double v10, v12

    .line 1024
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 1025
    .line 1026
    .line 1027
    move-result-wide v10

    .line 1028
    double-to-int v10, v10

    .line 1029
    int-to-float v11, v14

    .line 1030
    div-float/2addr v11, v13

    .line 1031
    float-to-double v11, v11

    .line 1032
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 1033
    .line 1034
    .line 1035
    move-result-wide v11

    .line 1036
    double-to-int v11, v11

    .line 1037
    int-to-float v10, v10

    .line 1038
    mul-float/2addr v10, v1

    .line 1039
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 1040
    .line 1041
    .line 1042
    move-result v10

    .line 1043
    int-to-float v11, v11

    .line 1044
    mul-float/2addr v11, v1

    .line 1045
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    .line 1046
    .line 1047
    .line 1048
    move-result v11

    .line 1049
    const/4 v12, 0x2

    .line 1050
    invoke-static {v4, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1051
    .line 1052
    .line 1053
    move-result v13

    .line 1054
    if-eqz v13, :cond_2b

    .line 1055
    .line 1056
    const-string v12, "Calculated target ["

    .line 1057
    .line 1058
    const-string v13, "] for source ["

    .line 1059
    .line 1060
    invoke-static {v10, v11, v12, v6, v13}, La5/a;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v12

    .line 1064
    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1065
    .line 1066
    .line 1067
    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1068
    .line 1069
    .line 1070
    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1071
    .line 1072
    .line 1073
    const-string v13, "], sampleSize: "

    .line 1074
    .line 1075
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1079
    .line 1080
    .line 1081
    const-string v5, ", targetDensity: "

    .line 1082
    .line 1083
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1084
    .line 1085
    .line 1086
    iget v5, v3, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 1087
    .line 1088
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1089
    .line 1090
    .line 1091
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1092
    .line 1093
    .line 1094
    iget v5, v3, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 1095
    .line 1096
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1097
    .line 1098
    .line 1099
    const-string v5, ", density multiplier: "

    .line 1100
    .line 1101
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1102
    .line 1103
    .line 1104
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 1105
    .line 1106
    .line 1107
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v1

    .line 1111
    invoke-static {v4, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1112
    .line 1113
    .line 1114
    :cond_2b
    move v5, v11

    .line 1115
    :goto_23
    const/16 v1, 0x1a

    .line 1116
    .line 1117
    if-lez v10, :cond_2f

    .line 1118
    .line 1119
    if-lez v5, :cond_2f

    .line 1120
    .line 1121
    if-lt v0, v1, :cond_2d

    .line 1122
    .line 1123
    iget-object v11, v3, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 1124
    .line 1125
    invoke-static {}, Landroidx/compose/ui/autofill/b;->c()Landroid/graphics/Bitmap$Config;

    .line 1126
    .line 1127
    .line 1128
    move-result-object v12

    .line 1129
    if-ne v11, v12, :cond_2c

    .line 1130
    .line 1131
    goto :goto_25

    .line 1132
    :cond_2c
    invoke-static {v3}, Lokhttp3/b;->d(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap$Config;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v11

    .line 1136
    goto :goto_24

    .line 1137
    :cond_2d
    move-object/from16 v11, v19

    .line 1138
    .line 1139
    :goto_24
    if-nez v11, :cond_2e

    .line 1140
    .line 1141
    iget-object v11, v3, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 1142
    .line 1143
    :cond_2e
    move-object/from16 v13, p3

    .line 1144
    .line 1145
    invoke-interface {v13, v10, v5, v11}, Lm0/d;->a(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v5

    .line 1149
    iput-object v5, v3, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 1150
    .line 1151
    goto :goto_26

    .line 1152
    :cond_2f
    :goto_25
    move-object/from16 v13, p3

    .line 1153
    .line 1154
    :goto_26
    if-eqz p5, :cond_32

    .line 1155
    .line 1156
    const/16 v5, 0x1c

    .line 1157
    .line 1158
    if-lt v0, v5, :cond_33

    .line 1159
    .line 1160
    sget-object v0, Lj0/k;->j:Lj0/k;

    .line 1161
    .line 1162
    move-object/from16 v5, p5

    .line 1163
    .line 1164
    if-ne v5, v0, :cond_30

    .line 1165
    .line 1166
    invoke-static {v3}, Lokhttp3/b;->e(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/ColorSpace;

    .line 1167
    .line 1168
    .line 1169
    move-result-object v0

    .line 1170
    if-eqz v0, :cond_30

    .line 1171
    .line 1172
    invoke-static {v3}, Lokhttp3/b;->e(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/ColorSpace;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v0

    .line 1176
    invoke-static {v0}, Lokhttp3/b;->y(Landroid/graphics/ColorSpace;)Z

    .line 1177
    .line 1178
    .line 1179
    move-result v0

    .line 1180
    if-eqz v0, :cond_30

    .line 1181
    .line 1182
    const/4 v11, 0x1

    .line 1183
    goto :goto_27

    .line 1184
    :cond_30
    const/4 v11, 0x0

    .line 1185
    :goto_27
    if-eqz v11, :cond_31

    .line 1186
    .line 1187
    invoke-static {}, Landroidx/compose/ui/autofill/b;->o()Landroid/graphics/ColorSpace$Named;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v0

    .line 1191
    goto :goto_28

    .line 1192
    :cond_31
    invoke-static {}, Landroidx/compose/ui/autofill/b;->q()Landroid/graphics/ColorSpace$Named;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v0

    .line 1196
    :goto_28
    invoke-static {v0}, Landroidx/compose/ui/graphics/e;->f(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v0

    .line 1200
    invoke-static {v3, v0}, Lokhttp3/b;->t(Landroid/graphics/BitmapFactory$Options;Landroid/graphics/ColorSpace;)V

    .line 1201
    .line 1202
    .line 1203
    :cond_32
    :goto_29
    move-object/from16 v1, p10

    .line 1204
    .line 1205
    goto :goto_2a

    .line 1206
    :cond_33
    if-lt v0, v1, :cond_32

    .line 1207
    .line 1208
    invoke-static {}, Landroidx/compose/ui/autofill/b;->q()Landroid/graphics/ColorSpace$Named;

    .line 1209
    .line 1210
    .line 1211
    invoke-static {}, Landroidx/core/app/d;->p()Landroid/graphics/ColorSpace;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v0

    .line 1215
    invoke-static {v3, v0}, Lokhttp3/b;->t(Landroid/graphics/BitmapFactory$Options;Landroid/graphics/ColorSpace;)V

    .line 1216
    .line 1217
    .line 1218
    goto :goto_29

    .line 1219
    :goto_2a
    invoke-static {v2, v3, v1, v13}, Ls0/s;->c(Ll0/h;Landroid/graphics/BitmapFactory$Options;Ls0/r;Lm0/d;)Landroid/graphics/Bitmap;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v0

    .line 1223
    invoke-interface {v1, v0, v13}, Ls0/r;->g(Landroid/graphics/Bitmap;Lm0/d;)V

    .line 1224
    .line 1225
    .line 1226
    const/4 v12, 0x2

    .line 1227
    invoke-static {v4, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1228
    .line 1229
    .line 1230
    move-result v1

    .line 1231
    if-eqz v1, :cond_34

    .line 1232
    .line 1233
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1234
    .line 1235
    const-string v2, "Decoded "

    .line 1236
    .line 1237
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1238
    .line 1239
    .line 1240
    invoke-static {v0}, Ls0/s;->d(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v2

    .line 1244
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1245
    .line 1246
    .line 1247
    const-string v2, " from ["

    .line 1248
    .line 1249
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1250
    .line 1251
    .line 1252
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1253
    .line 1254
    .line 1255
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1256
    .line 1257
    .line 1258
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1259
    .line 1260
    .line 1261
    const-string v2, "] "

    .line 1262
    .line 1263
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1264
    .line 1265
    .line 1266
    move-object/from16 v2, v22

    .line 1267
    .line 1268
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1269
    .line 1270
    .line 1271
    const-string v2, " with inBitmap "

    .line 1272
    .line 1273
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1274
    .line 1275
    .line 1276
    iget-object v2, v3, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 1277
    .line 1278
    invoke-static {v2}, Ls0/s;->d(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v2

    .line 1282
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1283
    .line 1284
    .line 1285
    const-string v2, " for ["

    .line 1286
    .line 1287
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1288
    .line 1289
    .line 1290
    move/from16 v2, p7

    .line 1291
    .line 1292
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1293
    .line 1294
    .line 1295
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1296
    .line 1297
    .line 1298
    move/from16 v2, p8

    .line 1299
    .line 1300
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1301
    .line 1302
    .line 1303
    const-string v2, "], sample size: "

    .line 1304
    .line 1305
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1306
    .line 1307
    .line 1308
    iget v2, v3, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 1309
    .line 1310
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1311
    .line 1312
    .line 1313
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1314
    .line 1315
    .line 1316
    iget v2, v3, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 1317
    .line 1318
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1319
    .line 1320
    .line 1321
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1322
    .line 1323
    .line 1324
    iget v2, v3, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 1325
    .line 1326
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1327
    .line 1328
    .line 1329
    const-string v2, ", thread: "

    .line 1330
    .line 1331
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1332
    .line 1333
    .line 1334
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v2

    .line 1338
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v2

    .line 1342
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1343
    .line 1344
    .line 1345
    const-string v2, ", duration: "

    .line 1346
    .line 1347
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1348
    .line 1349
    .line 1350
    invoke-static/range {v20 .. v21}, Lf1/k;->a(J)D

    .line 1351
    .line 1352
    .line 1353
    move-result-wide v2

    .line 1354
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 1355
    .line 1356
    .line 1357
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v1

    .line 1361
    invoke-static {v4, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1362
    .line 1363
    .line 1364
    :cond_34
    if-eqz v0, :cond_36

    .line 1365
    .line 1366
    iget-object v1, v9, Ls0/s;->b:Landroid/util/DisplayMetrics;

    .line 1367
    .line 1368
    iget v1, v1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 1369
    .line 1370
    invoke-virtual {v0, v1}, Landroid/graphics/Bitmap;->setDensity(I)V

    .line 1371
    .line 1372
    .line 1373
    packed-switch v23, :pswitch_data_3

    .line 1374
    .line 1375
    .line 1376
    move-object v1, v0

    .line 1377
    goto :goto_2c

    .line 1378
    :pswitch_6
    new-instance v1, Landroid/graphics/Matrix;

    .line 1379
    .line 1380
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 1381
    .line 1382
    .line 1383
    const/high16 v2, 0x43340000    # 180.0f

    .line 1384
    .line 1385
    const/high16 v3, 0x42b40000    # 90.0f

    .line 1386
    .line 1387
    const/high16 v4, -0x3d4c0000    # -90.0f

    .line 1388
    .line 1389
    const/high16 v5, -0x40800000    # -1.0f

    .line 1390
    .line 1391
    packed-switch v23, :pswitch_data_4

    .line 1392
    .line 1393
    .line 1394
    goto :goto_2b

    .line 1395
    :pswitch_7
    invoke-virtual {v1, v4}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1396
    .line 1397
    .line 1398
    goto :goto_2b

    .line 1399
    :pswitch_8
    invoke-virtual {v1, v4}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1400
    .line 1401
    .line 1402
    move/from16 v4, v26

    .line 1403
    .line 1404
    invoke-virtual {v1, v5, v4}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 1405
    .line 1406
    .line 1407
    goto :goto_2b

    .line 1408
    :pswitch_9
    invoke-virtual {v1, v3}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1409
    .line 1410
    .line 1411
    goto :goto_2b

    .line 1412
    :pswitch_a
    move/from16 v4, v26

    .line 1413
    .line 1414
    invoke-virtual {v1, v3}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1415
    .line 1416
    .line 1417
    invoke-virtual {v1, v5, v4}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 1418
    .line 1419
    .line 1420
    goto :goto_2b

    .line 1421
    :pswitch_b
    move/from16 v4, v26

    .line 1422
    .line 1423
    invoke-virtual {v1, v2}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1424
    .line 1425
    .line 1426
    invoke-virtual {v1, v5, v4}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 1427
    .line 1428
    .line 1429
    goto :goto_2b

    .line 1430
    :pswitch_c
    invoke-virtual {v1, v2}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1431
    .line 1432
    .line 1433
    goto :goto_2b

    .line 1434
    :pswitch_d
    move/from16 v4, v26

    .line 1435
    .line 1436
    invoke-virtual {v1, v5, v4}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 1437
    .line 1438
    .line 1439
    :goto_2b
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 1440
    .line 1441
    .line 1442
    move-result v2

    .line 1443
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 1444
    .line 1445
    .line 1446
    move-result v3

    .line 1447
    const/4 v4, 0x1

    .line 1448
    const/4 v5, 0x0

    .line 1449
    const/4 v6, 0x0

    .line 1450
    move-object/from16 p1, v0

    .line 1451
    .line 1452
    move-object/from16 p6, v1

    .line 1453
    .line 1454
    move/from16 p4, v2

    .line 1455
    .line 1456
    move/from16 p5, v3

    .line 1457
    .line 1458
    move/from16 p7, v4

    .line 1459
    .line 1460
    move/from16 p2, v5

    .line 1461
    .line 1462
    move/from16 p3, v6

    .line 1463
    .line 1464
    invoke-static/range {p1 .. p7}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 1465
    .line 1466
    .line 1467
    move-result-object v0

    .line 1468
    move-object/from16 v1, p1

    .line 1469
    .line 1470
    :goto_2c
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1471
    .line 1472
    .line 1473
    move-result v2

    .line 1474
    if-nez v2, :cond_35

    .line 1475
    .line 1476
    invoke-interface {v13, v1}, Lm0/d;->b(Landroid/graphics/Bitmap;)V

    .line 1477
    .line 1478
    .line 1479
    :cond_35
    move-object/from16 v19, v0

    .line 1480
    .line 1481
    :cond_36
    return-object v19

    .line 1482
    nop

    .line 1483
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    :pswitch_data_1
    .packed-switch 0x3
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    :pswitch_data_2
    .packed-switch 0x2
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch

    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    :pswitch_data_3
    .packed-switch 0x2
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
    .end packed-switch

    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    :pswitch_data_4
    .packed-switch 0x2
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch
.end method
