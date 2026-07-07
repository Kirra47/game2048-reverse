.class public Lcom/magicalstory/game2048/MainActivity;
.super Ld/h;
.source ""


# instance fields
.field public s:Lb3/o;

.field public t:Z

.field public u:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ld/h;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/magicalstory/game2048/MainActivity;->t:Z

    return-void
.end method

.method private updateItemBadge(Landroid/widget/TextView;I)V
    .locals 2

    if-gtz p2, :cond_0

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/16 v0, 0x63

    if-le p2, v0, :cond_1

    const-string v0, "99+"

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public finish()V
    .locals 0

    invoke-super {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public layoutToolItemsBar()V
    .locals 12

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    if-eqz v0, :cond_5

    const v1, 0x7f0800ae

    invoke-virtual {p0, v1}, Ld/h;->findViewById(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_5

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getChildCount()I

    move-result v2

    const/4 v3, 0x3

    if-lt v2, v3, :cond_0

    const/4 v3, 0x2

    invoke-virtual {v1, v3}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v3, 0x1

    if-lt v2, v3, :cond_5

    invoke-virtual {v1, v3}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    :goto_0
    if-eqz v2, :cond_5

    check-cast v2, Landroid/widget/LinearLayout;

    iget v1, v0, Lb3/o;->q:I

    if-lez v1, :cond_5

    iget v3, v0, Lb3/o;->n:I

    if-lez v3, :cond_5

    iget v4, v0, Lb3/o;->s:I

    if-lez v4, :cond_5

    iget v5, v0, Lb3/o;->G:I

    div-int/lit8 v6, v4, 0x6

    add-int/2addr v6, v5

    mul-int/lit8 v7, v4, 0x2

    mul-int/lit8 v8, v6, 0x2

    add-int/2addr v7, v8

    sub-int v7, v1, v7

    if-gez v7, :cond_1

    const/4 v7, 0x0

    :cond_1
    invoke-virtual {v2}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v8

    const/4 v9, 0x0

    :goto_1
    if-ge v9, v8, :cond_4

    invoke-virtual {v2, v9}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v10

    new-instance v11, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v11, v4, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    add-int/lit8 v1, v8, -0x1

    if-ge v9, v1, :cond_2

    iput v6, v11, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    :cond_2
    invoke-virtual {v10, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    check-cast v10, Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    invoke-virtual {v10, v1}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_3

    new-instance v11, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v0, -0x1

    invoke-direct {v11, v0, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_3
    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_4
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x2

    invoke-direct {v1, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    const/16 v4, 0x30

    iput v4, v1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    iput v7, v1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    iput v3, v1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v2}, Landroid/view/View;->bringToFront()V

    :cond_5
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 7

    invoke-super {p0, p1}, Landroidx/fragment/app/p;->onCreate(Landroid/os/Bundle;)V

    new-instance v0, Lb3/o;

    invoke-direct {v0, p0}, Lb3/o;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iput-object p0, v0, Lb3/o;->W:Lcom/magicalstory/game2048/MainActivity;

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    const-string v2, "save_state"

    const/4 v3, 0x0

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_0

    const-string v0, "hasState"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->s()V

    :cond_0
    const p1, 0x7f0b001c

    invoke-virtual {p0, p1}, Ld/h;->setContentView(I)V

    const p1, 0x7f0800ae

    invoke-virtual {p0, p1}, Ld/h;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Ld/h;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f05001d

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-static {p0, v0}, Lb3/p;->a(Landroid/app/Activity;I)V

    .line 1
    sget-object v0, Lb3/d;->a:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, Lb3/d;->b:Landroid/media/SoundPool;

    const v4, 0x7f0e0005

    const/4 v5, 0x1

    invoke-virtual {v2, p0, v4, v5}, Landroid/media/SoundPool;->load(Landroid/content/Context;II)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v1, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lb3/d;->a:Ljava/util/HashMap;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/high16 v6, 0x7f0e0000

    invoke-virtual {v2, p0, v6, v5}, Landroid/media/SoundPool;->load(Landroid/content/Context;II)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v1, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lb3/d;->a:Ljava/util/HashMap;

    const/4 v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v2, p0, v4, v5}, Landroid/media/SoundPool;->load(Landroid/content/Context;II)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lb3/d;->a:Ljava/util/HashMap;

    const/4 v1, 0x3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const v4, 0x7f0e0004

    invoke-virtual {v2, p0, v4, v5}, Landroid/media/SoundPool;->load(Landroid/content/Context;II)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lb3/d;->a:Ljava/util/HashMap;

    const/4 v1, 0x4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const v4, 0x7f0e0001

    invoke-virtual {v2, p0, v4, v5}, Landroid/media/SoundPool;->load(Landroid/content/Context;II)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lb3/d;->a:Ljava/util/HashMap;

    const/4 v1, 0x5

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const v4, 0x7f0e0003

    invoke-virtual {v2, p0, v4, v5}, Landroid/media/SoundPool;->load(Landroid/content/Context;II)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    const-string v0, "ratchet"

    const-string v1, "raw"

    invoke-virtual {v4, v0, v1, v6}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v4

    sget-object v2, Lb3/d;->b:Landroid/media/SoundPool;

    invoke-virtual {v2, p0, v4, v5}, Landroid/media/SoundPool;->load(Landroid/content/Context;II)I

    move-result v4

    sget-object v0, Lb3/d;->a:Ljava/util/HashMap;

    const/4 v1, 0x6

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->u:Landroid/view/View;

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    invoke-virtual {p1, v0, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;I)V

    const p1, 0x7f080076

    invoke-virtual {p0, p1}, Ld/h;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p0}, Ld/h;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    const-string v1, "ClearSans-Bold.ttf"

    invoke-static {v0, v1}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 3
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    invoke-static {}, Lcom/magicalstory/game2048/b;->b()Lcom/magicalstory/game2048/b;

    move-result-object v0

    new-instance v1, Lcom/magicalstory/game2048/a;

    invoke-direct {v1, p0, p1}, Lcom/magicalstory/game2048/a;-><init>(Lcom/magicalstory/game2048/MainActivity;Landroid/os/Handler;)V

    const-string p1, "https://www.9292922.cn/app/AppVersion/2048Version.txt"

    invoke-virtual {v0, p1, v1}, Lcom/magicalstory/game2048/b;->a(Ljava/lang/String;Lcom/magicalstory/game2048/b$c;)V

    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->refreshItems()V

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    new-instance v1, Lcom/magicalstory/game2048/c;

    invoke-direct {v1, p0}, Lcom/magicalstory/game2048/c;-><init>(Lcom/magicalstory/game2048/MainActivity;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 3

    const/4 v0, 0x1

    const/16 v1, 0x52

    if-ne p1, v1, :cond_0

    return v0

    :cond_0
    const/16 v1, 0x14

    if-ne p1, v1, :cond_1

    iget-object p1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    const/4 p2, 0x2

    invoke-virtual {p1, p2}, Lb3/n;->h(I)V

    return v0

    :cond_1
    const/16 v1, 0x13

    const/4 v2, 0x0

    if-ne p1, v1, :cond_2

    iget-object p1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1, v2}, Lb3/n;->h(I)V

    return v0

    :cond_2
    const/16 v1, 0x15

    if-ne p1, v1, :cond_3

    iget-object p1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    const/4 p2, 0x3

    invoke-virtual {p1, p2}, Lb3/n;->h(I)V

    return v0

    :cond_3
    const/16 v1, 0x16

    if-ne p1, v1, :cond_4

    iget-object p1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1, v0}, Lb3/n;->h(I)V

    return v0

    :cond_4
    const/4 v1, 0x4

    if-ne p1, v1, :cond_6

    iget-boolean p1, p0, Lcom/magicalstory/game2048/MainActivity;->t:Z

    if-eqz p1, :cond_5

    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->finish()V

    goto :goto_0

    :cond_5
    const-string p1, "\u518d\u6309\u4e00\u6b21\u9000\u51fa\u6e38\u620f\u5e76\u81ea\u52a8\u4fdd\u5b58"

    invoke-static {p0, p1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    iput-boolean v0, p0, Lcom/magicalstory/game2048/MainActivity;->t:Z

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance p2, Lb3/j;

    invoke-direct {p2, p0, v2}, Lb3/j;-><init>(Ljava/lang/Object;I)V

    const-wide/16 v1, 0x5dc

    invoke-virtual {p1, p2, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :goto_0
    return v0

    :cond_6
    invoke-super {p0, p1, p2}, Ld/h;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public onPause()V
    .locals 1

    invoke-super {p0}, Landroidx/fragment/app/p;->onPause()V

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lb3/o;->g:Lb3/n;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb3/n;->cancelDiyPlace()V

    :cond_0
    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->t()V

    return-void
.end method

.method public onResume()V
    .locals 1

    invoke-super {p0}, Landroidx/fragment/app/p;->onResume()V

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lb3/o;->g:Lb3/n;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb3/n;->cancelDiyPlace()V

    :cond_0
    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->s()V

    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->applyExperienceGiftIfNeeded()V

    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->refreshItems()V

    return-void
.end method

.method public applyExperienceGiftIfNeeded()V
    .locals 3

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "peas_debug_gift_v3"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_1

    return-void

    :cond_1
    iget-object v2, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    if-eqz v2, :cond_0

    iget-object v2, v2, Lb3/o;->g:Lb3/n;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lb3/n;->applyExperienceGift()V

    :cond_0
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->refreshItems()V

    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onSaveInstanceState(Landroid/os/Bundle;)V

    const-string v0, "hasState"

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->t()V

    return-void
.end method

.method public refreshItems()V
    .locals 6

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "badge_clear"

    const-string v4, "id"

    invoke-virtual {v1, v3, v4, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    invoke-virtual {p0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    if-eqz v3, :cond_0

    iget v5, v0, Lb3/n;->s:I

    invoke-direct {p0, v3, v5}, Lcom/magicalstory/game2048/MainActivity;->updateItemBadge(Landroid/widget/TextView;I)V

    :cond_0
    const-string v3, "badge_diy"

    invoke-virtual {v1, v3, v4, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :cond_1

    iget v0, v0, Lb3/n;->r:I

    invoke-direct {p0, v1, v0}, Lcom/magicalstory/game2048/MainActivity;->updateItemBadge(Landroid/widget/TextView;I)V

    :cond_1
    invoke-virtual {p0}, Lcom/magicalstory/game2048/MainActivity;->layoutToolItemsBar()V

    return-void
.end method

.method public final s()V
    .locals 10

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v0, v0, Lb3/o;->g:Lb3/n;

    iget-object v0, v0, Lb3/n;->g:Lb3/b;

    invoke-virtual {v0}, Lb3/b;->a()V

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    iget-object v3, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v3, v3, Lb3/o;->g:Lb3/n;

    iget-object v4, v3, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v4, v4, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    array-length v4, v4

    if-ge v2, v4, :cond_6

    const/4 v3, 0x0

    :goto_1
    iget-object v4, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v4, v4, Lb3/o;->g:Lb3/n;

    iget-object v4, v4, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v4, v4, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    aget-object v4, v4, v1

    array-length v4, v4

    if-ge v3, v4, :cond_5

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v6, -0x1

    invoke-interface {v0, v4, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    const/4 v7, 0x0

    if-lez v4, :cond_0

    iget-object v8, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v8, v8, Lb3/o;->g:Lb3/n;

    iget-object v8, v8, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v8, v8, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v8, [[Lb3/q;

    aget-object v8, v8, v2

    new-instance v9, Lb3/q;

    invoke-direct {v9, v2, v3, v4}, Lb3/q;-><init>(III)V

    aput-object v9, v8, v3

    goto :goto_2

    :cond_0
    if-nez v4, :cond_1

    iget-object v8, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v8, v8, Lb3/o;->g:Lb3/n;

    iget-object v8, v8, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v8, v8, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v8, [[Lb3/q;

    aget-object v8, v8, v2

    aput-object v7, v8, v3

    :cond_1
    :goto_2
    iget-object v8, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v8, v8, Lb3/o;->g:Lb3/n;

    iget-object v8, v8, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v8, v8, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v8, [[Lb3/q;

    aget-object v8, v8, v2

    aget-object v8, v8, v3

    if-eqz v8, :cond_2

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v7, "diy"

    invoke-direct {v9, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const/4 v7, 0x0

    invoke-interface {v0, v9, v7}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    iput-boolean v7, v8, Lb3/q;->e:Z

    const/4 v7, 0x0

    :cond_2
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "undo"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v5, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    if-lez v5, :cond_3

    iget-object v4, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v4, v4, Lb3/o;->g:Lb3/n;

    iget-object v4, v4, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v4, v4, Landroidx/fragment/app/h0;->g:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    aget-object v4, v4, v2

    new-instance v6, Lb3/q;

    invoke-direct {v6, v2, v3, v5}, Lb3/q;-><init>(III)V

    aput-object v6, v4, v3

    goto :goto_3

    :cond_3
    if-nez v4, :cond_4

    iget-object v4, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v4, v4, Lb3/o;->g:Lb3/n;

    iget-object v4, v4, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v4, v4, Landroidx/fragment/app/h0;->g:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    aget-object v4, v4, v2

    aput-object v7, v4, v3

    :cond_4
    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_1

    :cond_5
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_6
    iget-wide v1, v3, Lb3/n;->i:J

    const-string v4, "score"

    invoke-interface {v0, v4, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v1

    iput-wide v1, v3, Lb3/n;->i:J

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget-wide v2, v1, Lb3/n;->j:J

    const-string v4, "high score temp"

    invoke-interface {v0, v4, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    iput-wide v2, v1, Lb3/n;->j:J

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget-wide v2, v1, Lb3/n;->k:J

    const-string v4, "undo score"

    invoke-interface {v0, v4, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    iput-wide v2, v1, Lb3/n;->k:J

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget-boolean v2, v1, Lb3/n;->h:Z

    const-string v3, "can undo"

    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, v1, Lb3/n;->h:Z

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget v2, v1, Lb3/n;->a:I

    const-string v3, "game state"

    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    iput v2, v1, Lb3/n;->a:I

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget v2, v1, Lb3/n;->b:I

    const-string v3, "undo game state"

    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, v1, Lb3/n;->b:I

    return-void
.end method

.method public final t()V
    .locals 9

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget-object v1, v1, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v2, v1, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v2, [[Lb3/q;

    iget-object v1, v1, Landroidx/fragment/app/h0;->g:Ljava/lang/Object;

    check-cast v1, [[Lb3/q;

    array-length v3, v2

    const-string v4, "width"

    invoke-interface {v0, v4, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    array-length v3, v2

    const-string v4, "height"

    invoke-interface {v0, v4, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    array-length v5, v2

    if-ge v4, v5, :cond_4

    const/4 v5, 0x0

    :goto_1
    aget-object v6, v2, v3

    array-length v6, v6

    if-ge v5, v6, :cond_3

    aget-object v6, v2, v4

    aget-object v6, v6, v5

    const-string v7, " "

    if-eqz v6, :cond_0

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    aget-object v8, v2, v4

    aget-object v8, v8, v5

    .line 1
    iget v8, v8, Lb3/q;->c:I

    .line 2
    invoke-interface {v0, v6, v8}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    :cond_0
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v6, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    :goto_2
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "diy"

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v8, 0x0

    aget-object v7, v2, v4

    aget-object v7, v7, v5

    if-eqz v7, :cond_1

    iget-boolean v8, v7, Lb3/q;->e:Z

    :cond_1
    invoke-interface {v0, v6, v8}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    const-string v7, " "

    aget-object v6, v1, v4

    aget-object v6, v6, v5

    const-string v8, "undo"

    if-eqz v6, :cond_2

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    aget-object v7, v1, v4

    aget-object v7, v7, v5

    .line 3
    iget v7, v7, Lb3/q;->c:I

    .line 4
    invoke-interface {v0, v6, v7}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    goto :goto_3

    :cond_2
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v6, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    :goto_3
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_1

    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_0

    :cond_4
    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget-wide v1, v1, Lb3/n;->i:J

    const-string v3, "score"

    invoke-interface {v0, v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget-wide v1, v1, Lb3/n;->j:J

    const-string v3, "high score temp"

    invoke-interface {v0, v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget-wide v1, v1, Lb3/n;->k:J

    const-string v3, "undo score"

    invoke-interface {v0, v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget-boolean v1, v1, Lb3/n;->h:Z

    const-string v2, "can undo"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget v1, v1, Lb3/n;->a:I

    const-string v2, "game state"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    iget-object v1, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v1, v1, Lb3/o;->g:Lb3/n;

    iget v1, v1, Lb3/n;->b:I

    const-string v2, "undo game state"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public useClear(Landroid/view/View;)V
    .locals 4

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v0, v0, Lb3/o;->g:Lb3/n;

    iget v1, v0, Lb3/n;->s:I

    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v3, "\u6e05\u9664\u9053\u5177"

    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string p1, "\u4f5c\u7528\uff1a\u4e00\u6b21\u5220\u9664\u68cb\u76d8\u4e0a\u6240\u6709\u6570\u503c \u2264128 \u7684\u65b9\u5757\u3002\n\n\u5982\u679c\u5220\u9664\u540e\u68cb\u76d8\u4e3a\u7a7a\uff0c\u4f1a\u5728\u968f\u673a\u7a7a\u4f4d\u751f\u6210\u4e00\u4e2a 2 \u6216 4\uff0c\u786e\u4fdd\u6e38\u620f\u53ef\u4ee5\u7ee7\u7eed\u3002\u6e05\u9664\u4e0d\u4f1a\u589e\u52a0\u6216\u6263\u9664\u5206\u6570\uff0c\u5e76\u4e14\u53ef\u4ee5\u64a4\u56de\u3002\n\n\u83b7\u5f97\u65b9\u5f0f\uff1a\u6bcf\u6210\u529f\u5408\u6210\u4e00\u4e2a 512 \u65b9\u5757\uff0c\u83b7\u5f97 1 \u6b21\u3002\n\u5f53\u524d\u6570\u91cf\uff1a"

    invoke-direct {v3, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    if-lez v1, :cond_0

    const-string v1, "\u4f7f\u7528"

    new-instance v3, Lb3/z;

    invoke-direct {v3, v0}, Lb3/z;-><init>(Lb3/n;)V

    invoke-virtual {v2, v1, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    const-string v0, "\u53d6\u6d88"

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    goto :goto_0

    :cond_0
    const-string v0, "\u77e5\u9053\u4e86"

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    :goto_0
    invoke-virtual {v2}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    return-void
.end method

.method public useDiy(Landroid/view/View;)V
    .locals 4

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v0, v0, Lb3/o;->g:Lb3/n;

    iget v1, v0, Lb3/n;->r:I

    if-lez v1, :cond_0

    iget-object v1, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    invoke-virtual {v1}, Landroidx/fragment/app/h0;->k()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    new-instance v1, Landroid/widget/NumberPicker;

    invoke-direct {v1, p0}, Landroid/widget/NumberPicker;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/widget/NumberPicker;->setMinValue(I)V

    const/16 v3, 0x1d

    invoke-virtual {v1, v3}, Landroid/widget/NumberPicker;->setMaxValue(I)V

    const/4 v3, 0x7

    invoke-virtual {v1, v3}, Landroid/widget/NumberPicker;->setValue(I)V

    invoke-virtual {v1, v2}, Landroid/widget/NumberPicker;->setWrapSelectorWheel(Z)V

    new-instance v2, Lb3/x;

    invoke-direct {v2}, Lb3/x;-><init>()V

    invoke-virtual {v1, v2}, Landroid/widget/NumberPicker;->setFormatter(Landroid/widget/NumberPicker$Formatter;)V

    new-instance v2, Lb3/w;

    invoke-direct {v2}, Lb3/w;-><init>()V

    invoke-virtual {v1, v2}, Landroid/widget/NumberPicker;->setOnValueChangedListener(Landroid/widget/NumberPicker$OnValueChangeListener;)V

    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v3, "\u9009\u62e9 DIY \u65b9\u5757\uff08\u4e0d\u7acb\u5373\u8ba1\u5206\uff09"

    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    const-string v3, "\u4e0a\u4e0b\u6ed1\u52a8\u9009\u62e9 2 \u7684\u500d\u6570\u65b9\u5757\uff082\uff5e2^29\uff09\u3002\u786e\u8ba4\u540e\u68cb\u76d8\u8fdb\u5165\u7070\u8272\u653e\u7f6e\u6a21\u5f0f\uff0c\u70b9\u51fb\u4efb\u610f\u7a7a\u767d\u683c\u5373\u53ef\u5728\u8be5\u4f4d\u7f6e\u751f\u6210\u3002\u70b9\u51fb\u5df2\u6709\u65b9\u5757\u6216\u68cb\u76d8\u5916\u533a\u57df\u4f1a\u53d6\u6d88\u653e\u7f6e\u3002\n\nDIY \u65b9\u5757\u672c\u8eab\u4e0d\u589e\u52a0\u5206\u6570\uff1b\u4e0e\u81ea\u7136\u5408\u6210\u7684\u540c\u503c\u65b9\u5757\u5408\u5e76\u65f6\u624d\u8ba1\u5206\u3002\u4e24\u4e2a DIY \u65b9\u5757\u4e92\u76f8\u5408\u5e76\u4e0d\u8ba1\u5206\u3002\n\n\u83b7\u5f97\u65b9\u5f0f\uff1a\u6bcf\u6210\u529f\u5408\u6210\u4e00\u4e2a 1024 \u65b9\u5757\uff0c\u83b7\u5f97 1 \u6b21\u3002"

    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v2, v1}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    const-string v3, "\u4e0b\u4e00\u6b65"

    new-instance p1, Lb3/v;

    invoke-direct {p1, v0, v1}, Lb3/v;-><init>(Lb3/n;Landroid/widget/NumberPicker;)V

    invoke-virtual {v2, v3, p1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    const-string v0, "\u53d6\u6d88"

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v2}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    return-void

    :cond_0
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v1, "DIY \u9053\u5177"

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    const-string v1, "\u4f5c\u7528\uff1a\u4ece 2\uff5e2^29 \u4e2d\u9009\u62e9\u4e00\u4e2a\u7b26\u5408 2048 \u89c4\u5219\u7684\u65b9\u5757\uff0c\u5728\u6307\u5b9a\u7a7a\u767d\u683c\u751f\u6210\u3002\n\n\u786e\u8ba4\u65b9\u5757\u540e\u68cb\u76d8\u4f1a\u53d8\u7070\uff0c\u70b9\u51fb\u4efb\u610f\u7a7a\u767d\u683c\u5373\u53ef\u751f\u6210\u3002DIY \u65b9\u5757\u751f\u6210\u65f6\u4e0d\u8ba1\u5206\uff1b\u4e0e\u81ea\u7136\u5408\u6210\u7684\u540c\u503c\u65b9\u5757\u5408\u5e76\u540e\u624d\u6309\u65b0\u65b9\u5757\u6570\u503c\u8ba1\u5206\u3002\n\n\u83b7\u5f97\u65b9\u5f0f\uff1a\u6bcf\u6210\u529f\u5408\u6210\u4e00\u4e2a 1024 \u65b9\u5757\uff0c\u83b7\u5f97 1 \u6b21\u3002\n\u5f53\u524d\u6570\u91cf\uff1a0"

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    const-string v1, "\u77e5\u9053\u4e86"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    return-void

    :cond_1
    const-string v0, "\u68cb\u76d8\u6ca1\u6709\u7a7a\u4f4d\uff0c\u6682\u65f6\u65e0\u6cd5\u751f\u6210 DIY \u65b9\u5757"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public useUndo(Landroid/view/View;)V
    .locals 1

    iget-object v0, p0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    iget-object v0, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {v0}, Lb3/n;->n()V

    return-void
.end method
