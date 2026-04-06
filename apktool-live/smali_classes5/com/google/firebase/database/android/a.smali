.class public final synthetic Lcom/google/firebase/database/android/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/google/firebase/appcheck/interop/AppCheckTokenListener;
.implements Lcom/google/firebase/inject/Deferred$DeferredHandler;
.implements Lcom/google/firebase/auth/internal/IdTokenListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/util/concurrent/ExecutorService;

.field public final synthetic l:Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/ExecutorService;Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/firebase/database/android/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/firebase/database/android/a;->k:Ljava/util/concurrent/ExecutorService;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/google/firebase/database/android/a;->l:Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public handle(Lcom/google/firebase/inject/Provider;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/firebase/database/android/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/firebase/database/android/a;->k:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/google/firebase/database/android/a;->l:Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;

    .line 9
    .line 10
    invoke-static {v0, v1, p1}, Lcom/google/firebase/database/android/AndroidAuthTokenProvider;->e(Ljava/util/concurrent/ExecutorService;Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;Lcom/google/firebase/inject/Provider;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lcom/google/firebase/database/android/a;->k:Ljava/util/concurrent/ExecutorService;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/google/firebase/database/android/a;->l:Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;

    .line 17
    .line 18
    invoke-static {v0, v1, p1}, Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider;->d(Ljava/util/concurrent/ExecutorService;Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;Lcom/google/firebase/inject/Provider;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public onAppCheckTokenChanged(Lcom/google/firebase/appcheck/AppCheckTokenResult;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/database/android/a;->k:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/firebase/database/android/a;->l:Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider;->e(Ljava/util/concurrent/ExecutorService;Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;Lcom/google/firebase/appcheck/AppCheckTokenResult;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onIdTokenChanged(Lcom/google/firebase/internal/InternalTokenResult;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/database/android/a;->k:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/firebase/database/android/a;->l:Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/google/firebase/database/android/AndroidAuthTokenProvider;->b(Ljava/util/concurrent/ExecutorService;Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;Lcom/google/firebase/internal/InternalTokenResult;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
