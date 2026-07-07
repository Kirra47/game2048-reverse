.class public Lcom/magicalstory/game2048/settingActivity;
.super Ld/h;
.source ""


# static fields
.field public static final synthetic u:I


# instance fields
.field public s:Lc3/a;

.field public t:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ld/h;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/magicalstory/game2048/settingActivity;->t:I

    return-void
.end method


# virtual methods
.method public click(Landroid/view/View;)V
    .locals 6

    iget p1, p0, Lcom/magicalstory/game2048/settingActivity;->t:I

    const/4 v0, 0x1

    add-int/2addr p1, v0

    iput p1, p0, Lcom/magicalstory/game2048/settingActivity;->t:I

    const/4 v1, 0x3

    if-le p1, v1, :cond_0

    const/16 p1, -0x2710

    iput p1, p0, Lcom/magicalstory/game2048/settingActivity;->t:I

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->d:Ljava/lang/Object;

    check-cast p1, Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    invoke-virtual {p1, v0}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->setRunning(Z)V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->d:Ljava/lang/Object;

    check-cast p1, Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    invoke-virtual {p1}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->d()V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->d:Ljava/lang/Object;

    check-cast p1, Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->c:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->c:Landroid/widget/TextView;

    const/4 v2, 0x2

    new-array v2, v2, [F

    fill-array-data v2, :array_0

    const-string v3, "alpha"

    invoke-static {p1, v3, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    move-result-object p1

    const-wide/16 v2, 0x3e8

    invoke-virtual {p1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object v4

    const-string v5, "win"

    invoke-virtual {v4, v5, v0}, Lcom/tencent/mmkv/MMKV;->c(Ljava/lang/String;Z)Z

    new-instance v4, Landroid/os/Handler;

    invoke-direct {v4}, Landroid/os/Handler;-><init>()V

    new-instance v5, Lb3/u;

    invoke-direct {v5, p0, v1}, Lb3/u;-><init>(Lcom/magicalstory/game2048/settingActivity;I)V

    invoke-virtual {v4, v5, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    new-instance v1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    invoke-virtual {p1, v1}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lb3/u;

    invoke-direct {v1, p0, v0}, Lb3/u;-><init>(Lcom/magicalstory/game2048/settingActivity;I)V

    const-wide/16 v2, 0xbb8

    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 14

    invoke-super {p0, p1}, Landroidx/fragment/app/p;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    const v0, 0x7f0b001e

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 1
    invoke-virtual {p1, v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const v0, 0x7f080076

    .line 2
    invoke-static {p1, v0}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Landroid/widget/TextView;

    if-eqz v5, :cond_1

    const v0, 0x7f08008f

    invoke-static {p1, v0}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    if-eqz v6, :cond_1

    const v0, 0x7f0800c3

    invoke-static {p1, v0}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Landroid/widget/ImageView;

    if-eqz v7, :cond_1

    const v0, 0x7f080176

    invoke-static {p1, v0}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Landroid/widget/Switch;

    if-eqz v8, :cond_1

    const v0, 0x7f080177

    invoke-static {p1, v0}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Landroid/widget/Switch;

    if-eqz v9, :cond_1

    const v0, 0x7f080178

    invoke-static {p1, v0}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Landroid/widget/Switch;

    if-eqz v10, :cond_1

    const v0, 0x7f08019d

    invoke-static {p1, v0}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v11, v1

    check-cast v11, Landroid/widget/TextView;

    if-eqz v11, :cond_1

    const v0, 0x7f08019e

    invoke-static {p1, v0}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v12, v1

    check-cast v12, Landroid/widget/TextView;

    if-eqz v12, :cond_1

    const v0, 0x7f0801a4

    invoke-static {p1, v0}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v13, v1

    check-cast v13, Landroidx/appcompat/widget/Toolbar;

    if-eqz v13, :cond_1

    new-instance v0, Lc3/a;

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    move-object v3, v0

    move-object v4, p1

    invoke-direct/range {v3 .. v13}, Lc3/a;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Lcom/magicalstory/game2048/HealthSignInStarAnimView;Landroid/widget/ImageView;Landroid/widget/Switch;Landroid/widget/Switch;Landroid/widget/Switch;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/appcompat/widget/Toolbar;)V

    .line 3
    iput-object v0, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    const/4 v0, 0x1

    invoke-virtual {p0, p1}, Ld/h;->setContentView(Landroid/view/View;)V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->e:Ljava/lang/Object;

    check-cast p1, Landroid/widget/Switch;

    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object v1

    const-string v3, "music"

    invoke-virtual {v1, v3, v0}, Lcom/tencent/mmkv/MMKV;->a(Ljava/lang/String;Z)Z

    move-result v1

    invoke-virtual {p1, v1}, Landroid/widget/Switch;->setChecked(Z)V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->g:Ljava/lang/Object;

    check-cast p1, Landroid/widget/Switch;

    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object v1

    const-string v3, "vibrator"

    invoke-virtual {v1, v3, v0}, Lcom/tencent/mmkv/MMKV;->a(Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/Switch;->setChecked(Z)V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->f:Ljava/lang/Object;

    check-cast p1, Landroid/widget/Switch;

    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object v0

    const-string v1, "music_kit"

    invoke-virtual {v0, v1, v2}, Lcom/tencent/mmkv/MMKV;->a(Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/Switch;->setChecked(Z)V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->f:Ljava/lang/Object;

    check-cast p1, Landroid/widget/Switch;

    sget-object v0, Lb3/t;->b:Lb3/t;

    invoke-virtual {p1, v0}, Landroid/widget/Switch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->e:Ljava/lang/Object;

    check-cast p1, Landroid/widget/Switch;

    sget-object v0, Lb3/t;->c:Lb3/t;

    invoke-virtual {p1, v0}, Landroid/widget/Switch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->g:Ljava/lang/Object;

    check-cast p1, Landroid/widget/Switch;

    sget-object v0, Lb3/t;->d:Lb3/t;

    invoke-virtual {p1, v0}, Landroid/widget/Switch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    invoke-virtual {p0}, Ld/h;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p1

    const-string v0, "ClearSans-Bold.ttf"

    invoke-static {p1, v0}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->d:Ljava/lang/Object;

    check-cast p1, Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    .line 4
    invoke-virtual {p1}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->b()V

    invoke-virtual {p1}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->c()V

    invoke-virtual {p1}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->d()V

    .line 5
    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object p1

    const-string v0, "win"

    invoke-virtual {p1, v0, v2}, Lcom/tencent/mmkv/MMKV;->a(Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->c:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_0
    return-void

    .line 6
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Missing required view with ID: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
