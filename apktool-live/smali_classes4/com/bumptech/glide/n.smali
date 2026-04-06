.class public final Lcom/bumptech/glide/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/bumptech/glide/n;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/bumptech/glide/n;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/bumptech/glide/n;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/bumptech/glide/n;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ls8/m9;

    .line 9
    .line 10
    iget-object v0, v0, Ls8/m9;->l:Li8/b;

    .line 11
    .line 12
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Lcom/bumptech/glide/n;->k:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Ll0/d;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    :goto_0
    :try_start_0
    iget-object v1, v0, Ll0/d;->d:Ljava/lang/ref/ReferenceQueue;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/ref/ReferenceQueue;->remove()Ljava/lang/ref/Reference;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ll0/c;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ll0/d;->b(Ll0/c;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_1
    iget-object v0, p0, Lcom/bumptech/glide/n;->k:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lcom/google/android/material/textfield/TextInputLayout;

    .line 46
    .line 47
    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->l:Lg3/p;

    .line 48
    .line 49
    iget-object v0, v0, Lg3/p;->p:Lcom/google/android/material/internal/CheckableImageButton;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :pswitch_2
    iget-object v0, p0, Lcom/bumptech/glide/n;->k:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lc3/d;

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    iput-boolean v1, v0, Lc3/d;->c:Z

    .line 64
    .line 65
    iget-object v1, v0, Lc3/d;->e:Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;

    .line 66
    .line 67
    check-cast v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 68
    .line 69
    iget-object v1, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->X:Landroidx/customview/widget/ViewDragHelper;

    .line 70
    .line 71
    if-eqz v1, :cond_0

    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    invoke-virtual {v1, v2}, Landroidx/customview/widget/ViewDragHelper;->continueSettling(Z)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_0

    .line 79
    .line 80
    iget v1, v0, Lc3/d;->b:I

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lc3/d;->a(I)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_0
    iget-object v1, v0, Lc3/d;->e:Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;

    .line 87
    .line 88
    check-cast v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 89
    .line 90
    iget v2, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->W:I

    .line 91
    .line 92
    const/4 v3, 0x2

    .line 93
    if-ne v2, v3, :cond_1

    .line 94
    .line 95
    iget v0, v0, Lc3/d;->b:I

    .line 96
    .line 97
    invoke-virtual {v1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->r(I)V

    .line 98
    .line 99
    .line 100
    :cond_1
    :goto_1
    return-void

    .line 101
    :pswitch_3
    iget-object v0, p0, Lcom/bumptech/glide/n;->k:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Lcom/facebook/ads/MediaView;

    .line 104
    .line 105
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 106
    .line 107
    .line 108
    const/4 v1, 0x0

    .line 109
    invoke-static {v0, v1}, Lcom/facebook/ads/MediaView;->access$002(Lcom/facebook/ads/MediaView;Lcom/facebook/ads/internal/api/AdComponentViewApi;)Lcom/facebook/ads/internal/api/AdComponentViewApi;

    .line 110
    .line 111
    .line 112
    invoke-static {v0}, Lcom/facebook/ads/MediaView;->access$200(Lcom/facebook/ads/MediaView;)Lcom/facebook/ads/internal/api/AdViewConstructorParams;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v1}, Lcom/facebook/ads/internal/api/AdViewConstructorParams;->getContext()Landroid/content/Context;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-static {v1}, Lcom/facebook/ads/internal/dynamicloading/DynamicLoaderFactory;->makeLoader(Landroid/content/Context;)Lcom/facebook/ads/internal/dynamicloading/DynamicLoader;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-interface {v1}, Lcom/facebook/ads/internal/dynamicloading/DynamicLoader;->createMediaViewApi()Lcom/facebook/ads/internal/api/MediaViewApi;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {v0, v1}, Lcom/facebook/ads/MediaView;->access$102(Lcom/facebook/ads/MediaView;Lcom/facebook/ads/internal/api/MediaViewApi;)Lcom/facebook/ads/internal/api/MediaViewApi;

    .line 129
    .line 130
    .line 131
    invoke-static {v0}, Lcom/facebook/ads/MediaView;->access$100(Lcom/facebook/ads/MediaView;)Lcom/facebook/ads/internal/api/MediaViewApi;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-static {v0, v1}, Lcom/facebook/ads/MediaView;->access$300(Lcom/facebook/ads/MediaView;Lcom/facebook/ads/internal/api/AdComponentViewApiProvider;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v0}, Lcom/facebook/ads/MediaView;->access$100(Lcom/facebook/ads/MediaView;)Lcom/facebook/ads/internal/api/MediaViewApi;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-static {v0}, Lcom/facebook/ads/MediaView;->access$200(Lcom/facebook/ads/MediaView;)Lcom/facebook/ads/internal/api/AdViewConstructorParams;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-interface {v1, v2, v0}, Lcom/facebook/ads/internal/api/MediaViewApi;->initialize(Lcom/facebook/ads/internal/api/AdViewConstructorParams;Lcom/facebook/ads/MediaView;)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :pswitch_4
    iget-object v0, p0, Lcom/bumptech/glide/n;->k:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v0, Lcom/bumptech/glide/p;

    .line 153
    .line 154
    iget-object v1, v0, Lcom/bumptech/glide/p;->l:Ly0/h;

    .line 155
    .line 156
    invoke-interface {v1, v0}, Ly0/h;->f(Ly0/j;)V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    nop

    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
