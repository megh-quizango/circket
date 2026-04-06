.class public Lcom/personal/sdk/AppSecure/SecureText;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static ecipher:Ljavax/crypto/Cipher; = null

.field private static iterationCount:I = 0x7d0

.field private static iv:[B

.field private static pass:Ljava/lang/String;

.field private static salt:[B


# instance fields
.field context:Landroid/content/Context;

.field secret:Ljavax/crypto/SecretKey;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    sput-object v0, Lcom/personal/sdk/AppSecure/SecureText;->salt:[B

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iput-object p1, p0, Lcom/personal/sdk/AppSecure/SecureText;->context:Landroid/content/Context;

    .line 5
    .line 6
    sput-object p2, Lcom/personal/sdk/AppSecure/SecureText;->pass:Ljava/lang/String;

    .line 7
    .line 8
    new-instance p1, Ljava/security/SecureRandom;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/security/SecureRandom;-><init>()V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/personal/sdk/AppSecure/SecureText;->salt:[B

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 16
    .line 17
    .line 18
    const-string p1, "ECC1C5AFFC6A1D65FECEEEBF15AF2848C715A298BE1645D682C2CDBAD89651CA"

    .line 19
    .line 20
    invoke-static {p1}, Lcom/personal/sdk/AppSecure/Secure;->decryptA(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Ljavax/crypto/SecretKeyFactory;->getInstance(Ljava/lang/String;)Ljavax/crypto/SecretKeyFactory;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Ljavax/crypto/spec/PBEKeySpec;

    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/String;->toCharArray()[C

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    sget-object v1, Lcom/personal/sdk/AppSecure/SecureText;->salt:[B

    .line 35
    .line 36
    sget v2, Lcom/personal/sdk/AppSecure/SecureText;->iterationCount:I

    .line 37
    .line 38
    const/16 v3, 0x100

    .line 39
    .line 40
    invoke-direct {v0, p2, v1, v2, v3}, Ljavax/crypto/spec/PBEKeySpec;-><init>([C[BII)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljavax/crypto/SecretKeyFactory;->generateSecret(Ljava/security/spec/KeySpec;)Ljavax/crypto/SecretKey;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance p2, Ljavax/crypto/spec/SecretKeySpec;

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/security/Key;->getEncoded()[B

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v0, "05652C468BFD07EC567CDB1CFF985586"

    .line 54
    .line 55
    invoke-static {v0}, Lcom/personal/sdk/AppSecure/Secure;->decryptA(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-direct {p2, p1, v0}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iput-object p2, p0, Lcom/personal/sdk/AppSecure/SecureText;->secret:Ljavax/crypto/SecretKey;

    .line 63
    .line 64
    const-string p1, "19C7E3413D19681AB406CF2CE098B0F6FDA2AF4C96009E42874D0C9AFA543CB6"

    .line 65
    .line 66
    invoke-static {p1}, Lcom/personal/sdk/AppSecure/Secure;->decryptA(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p1}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    sput-object p1, Lcom/personal/sdk/AppSecure/SecureText;->ecipher:Ljavax/crypto/Cipher;

    .line 75
    .line 76
    iget-object p2, p0, Lcom/personal/sdk/AppSecure/SecureText;->secret:Ljavax/crypto/SecretKey;

    .line 77
    .line 78
    const/4 v0, 0x1

    .line 79
    invoke-virtual {p1, v0, p2}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;)V

    .line 80
    .line 81
    .line 82
    sget-object p1, Lcom/personal/sdk/AppSecure/SecureText;->ecipher:Ljavax/crypto/Cipher;

    .line 83
    .line 84
    invoke-virtual {p1}, Ljavax/crypto/Cipher;->getParameters()Ljava/security/AlgorithmParameters;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    const-class p2, Ljavax/crypto/spec/IvParameterSpec;

    .line 89
    .line 90
    invoke-virtual {p1, p2}, Ljava/security/AlgorithmParameters;->getParameterSpec(Ljava/lang/Class;)Ljava/security/spec/AlgorithmParameterSpec;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Ljavax/crypto/spec/IvParameterSpec;

    .line 95
    .line 96
    invoke-virtual {p1}, Ljavax/crypto/spec/IvParameterSpec;->getIV()[B

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    sput-object p1, Lcom/personal/sdk/AppSecure/SecureText;->iv:[B
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    :catch_0
    return-void
.end method


# virtual methods
.method public EncryptToFinalTransferText(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "UTF8"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lcom/personal/sdk/AppSecure/SecureText;->ecipher:Ljavax/crypto/Cipher;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {p1, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    sget-object p1, Lcom/personal/sdk/AppSecure/SecureText;->salt:[B

    .line 27
    .line 28
    invoke-static {p1, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    sget-object p1, Lcom/personal/sdk/AppSecure/SecureText;->iv:[B

    .line 36
    .line 37
    invoke-static {p1, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    return-object p1

    .line 49
    :catch_0
    const/4 p1, 0x0

    .line 50
    return-object p1
.end method

.method public decrypt(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    add-int/lit8 p1, p1, -0x26

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p2, v0, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    add-int/lit8 v1, v1, -0x26

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    add-int/lit8 v2, v2, -0x19

    .line 23
    .line 24
    invoke-virtual {p2, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    add-int/lit8 v2, v2, -0x19

    .line 33
    .line 34
    invoke-virtual {p2, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {v1, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {p2, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const/4 v2, 0x0

    .line 47
    :try_start_0
    const-string v3, "ECC1C5AFFC6A1D65FECEEEBF15AF2848C715A298BE1645D682C2CDBAD89651CA"

    .line 48
    .line 49
    invoke-static {v3}, Lcom/personal/sdk/AppSecure/Secure;->decryptA(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-static {v3}, Ljavax/crypto/SecretKeyFactory;->getInstance(Ljava/lang/String;)Ljavax/crypto/SecretKeyFactory;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    new-instance v4, Ljavax/crypto/spec/PBEKeySpec;

    .line 58
    .line 59
    sget-object v5, Lcom/personal/sdk/AppSecure/SecureText;->pass:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v5}, Ljava/lang/String;->toCharArray()[C

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    sget v6, Lcom/personal/sdk/AppSecure/SecureText;->iterationCount:I

    .line 66
    .line 67
    const/16 v7, 0x100

    .line 68
    .line 69
    invoke-direct {v4, v5, v1, v6, v7}, Ljavax/crypto/spec/PBEKeySpec;-><init>([C[BII)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, v4}, Ljavax/crypto/SecretKeyFactory;->generateSecret(Ljava/security/spec/KeySpec;)Ljavax/crypto/SecretKey;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v3, Ljavax/crypto/spec/SecretKeySpec;

    .line 77
    .line 78
    invoke-interface {v1}, Ljava/security/Key;->getEncoded()[B

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const-string v4, "05652C468BFD07EC567CDB1CFF985586"

    .line 83
    .line 84
    invoke-static {v4}, Lcom/personal/sdk/AppSecure/Secure;->decryptA(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-direct {v3, v1, v4}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v1, "19C7E3413D19681AB406CF2CE098B0F6FDA2AF4C96009E42874D0C9AFA543CB6"

    .line 92
    .line 93
    invoke-static {v1}, Lcom/personal/sdk/AppSecure/Secure;->decryptA(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-static {v1}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    new-instance v4, Ljavax/crypto/spec/IvParameterSpec;

    .line 102
    .line 103
    invoke-direct {v4, p2}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    .line 104
    .line 105
    .line 106
    const/4 p2, 0x2

    .line 107
    invoke-virtual {v1, p2, v3, v4}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {v1, p1}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    new-instance p2, Ljava/lang/String;

    .line 119
    .line 120
    const-string v1, "UTF8"

    .line 121
    .line 122
    invoke-direct {p2, p1, v1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_0
    .catch Ljavax/crypto/BadPaddingException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    .line 124
    .line 125
    return-object p2

    .line 126
    :catch_0
    move-exception p1

    .line 127
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 128
    .line 129
    .line 130
    return-object v2

    .line 131
    :catch_1
    iget-object p1, p0, Lcom/personal/sdk/AppSecure/SecureText;->context:Landroid/content/Context;

    .line 132
    .line 133
    const-string p2, "Wrong password"

    .line 134
    .line 135
    invoke-static {p1, p2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 140
    .line 141
    .line 142
    return-object v2
.end method
