.class public Lcom/magicalstory/game2048/ourAppsActivity;
.super Ld/h;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/magicalstory/game2048/ourAppsActivity$c;,
        Lcom/magicalstory/game2048/ourAppsActivity$d;
    }
.end annotation


# instance fields
.field public s:Lc3/a;

.field public t:I

.field public u:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/magicalstory/game2048/ourAppsActivity$d;",
            ">;"
        }
    .end annotation
.end field

.field public v:Ljava/lang/String;

.field public w:Ljava/lang/String;

.field public x:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ld/h;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/magicalstory/game2048/ourAppsActivity;->u:Ljava/util/ArrayList;

    const-string v0, "2048\u6c89\u6d78\u7248"

    iput-object v0, p0, Lcom/magicalstory/game2048/ourAppsActivity;->v:Ljava/lang/String;

    const-string v0, "com.magicalstory.cleaner"

    iput-object v0, p0, Lcom/magicalstory/game2048/ourAppsActivity;->w:Ljava/lang/String;

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/magicalstory/game2048/ourAppsActivity;->x:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public back(Landroid/view/View;)V
    .locals 0

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 14

    invoke-super {p0, p1}, Landroidx/fragment/app/p;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/Window;->setNavigationBarColor(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    const v1, 0x7f0b001d

    const/4 v2, 0x0

    .line 1
    invoke-virtual {p1, v1, v2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const v1, 0x7f080056

    .line 2
    invoke-static {p1, v1}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Landroid/widget/TextView;

    const v2, 0x7f0801b5

    const v3, 0x7f0801a2

    const v4, 0x7f0801a0

    if-eqz v5, :cond_4

    const v1, 0x7f08005a

    invoke-static {p1, v1}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/ImageView;

    if-eqz v6, :cond_4

    const v1, 0x7f0800c4

    invoke-static {p1, v1}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/ImageView;

    if-eqz v7, :cond_4

    const v1, 0x7f0800c5

    invoke-static {p1, v1}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Landroid/widget/ImageView;

    if-eqz v8, :cond_4

    const v1, 0x7f080130

    invoke-static {p1, v1}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Landroid/widget/ProgressBar;

    if-eqz v9, :cond_4

    move-object v1, p1

    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-static {p1, v4}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v4

    move-object v11, v4

    check-cast v11, Landroid/widget/TextView;

    if-eqz v11, :cond_3

    invoke-static {p1, v3}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v12, v3

    check-cast v12, Landroid/widget/TextView;

    if-eqz v12, :cond_2

    invoke-static {p1, v2}, Ls/d;->I(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Landroidx/viewpager/widget/ViewPager;

    if-eqz v13, :cond_1

    new-instance p1, Lc3/a;

    move-object v3, p1

    move-object v4, v1

    move-object v10, v1

    invoke-direct/range {v3 .. v13}, Lc3/a;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ProgressBar;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/viewpager/widget/ViewPager;)V

    .line 3
    iput-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    invoke-virtual {p0, v1}, Ld/h;->setContentView(Landroid/view/View;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 4
    new-instance p1, Lg3/b;

    invoke-direct {p1}, Lg3/b;-><init>()V

    .line 5
    iget-object v1, p1, Lg3/b;->b:Lg3/a;

    .line 6
    invoke-virtual {v1}, Lg3/a;->a()V

    .line 7
    iget-object v1, p1, Lg3/b;->d:Lg3/a;

    .line 8
    invoke-virtual {v1}, Lg3/a;->a()V

    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p1, Lg3/b;->a:Z

    .line 10
    iput-boolean v0, p1, Lg3/b;->c:Z

    .line 11
    invoke-virtual {p1}, Lg3/b;->a()Lg3/b;

    .line 12
    invoke-static {p0}, Lh3/c;->j(Landroidx/fragment/app/p;)V

    .line 13
    sget-object v1, Lf3/b$a;->b:Lf3/b$a;

    .line 14
    sget-object v1, Lf3/b$a;->a:Lf3/b;

    .line 15
    invoke-virtual {v1, p0}, Lf3/b;->l(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v1

    .line 16
    iget-boolean v1, v1, Lg3/b;->c:Z

    iget-boolean v2, p1, Lg3/b;->c:Z

    .line 17
    invoke-static {p0, v1, v2}, Ls/d;->b0(Landroidx/fragment/app/p;ZZ)V

    invoke-static {p0, p1}, Lh3/c;->m(Landroidx/fragment/app/p;Lg3/b;)V

    invoke-static {p0}, Lh3/c;->c(Landroidx/fragment/app/p;)V

    invoke-static {p0}, Lh3/c;->b(Landroidx/lifecycle/g;)V

    .line 18
    new-instance p1, Lcom/magicalstory/game2048/ourAppsActivity$d;

    iget-object v5, p0, Lcom/magicalstory/game2048/ourAppsActivity;->v:Ljava/lang/String;

    invoke-virtual {p0}, Ld/h;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050061

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v7

    const/4 v11, 0x1

    const-string v6, "\u4f53\u9a8c\u6700\u521d\u7b80\u7b80\u5355\u5355\u5feb\u4e50\ud83c\udf89"

    const-string v8, "https://www.coolapk.com/apk/com.magicalstory.game2048"

    const-string v9, "https://www.9292922.cn/app/icon/2048.png"

    const-string v10, "com.magicalstory.game2048"

    move-object v3, p1

    move-object v4, p0

    invoke-direct/range {v3 .. v11}, Lcom/magicalstory/game2048/ourAppsActivity$d;-><init>(Lcom/magicalstory/game2048/ourAppsActivity;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    iget-object v1, p0, Lcom/magicalstory/game2048/ourAppsActivity;->u:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget p1, p1, Lcom/magicalstory/game2048/ourAppsActivity$d;->c:I

    iput p1, p0, Lcom/magicalstory/game2048/ourAppsActivity;->t:I

    iget-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->h:Ljava/lang/Object;

    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    iget-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->h:Ljava/lang/Object;

    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    const/high16 v1, 0x41f00000    # 30.0f

    invoke-static {p0, v1}, Ls/d;->F(Landroid/content/Context;F)I

    move-result v2

    invoke-static {p0, v1}, Ls/d;->F(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {p1, v2, v0, v1, v0}, Landroid/view/ViewGroup;->setPadding(IIII)V

    iget-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->h:Ljava/lang/Object;

    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    const/high16 v0, 0x41200000    # 10.0f

    invoke-static {p0, v0}, Ls/d;->F(Landroid/content/Context;F)I

    move-result v0

    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setPageMargin(I)V

    iget-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->d:Ljava/lang/Object;

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    iget v0, p0, Lcom/magicalstory/game2048/ourAppsActivity;->t:I

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setBackgroundColor(I)V

    iget p1, p0, Lcom/magicalstory/game2048/ourAppsActivity;->t:I

    invoke-static {p0, p1}, Lb3/p;->a(Landroid/app/Activity;I)V

    iget-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object p1, p1, Lc3/a;->h:Ljava/lang/Object;

    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    new-instance v0, Lcom/magicalstory/game2048/ourAppsActivity$a;

    invoke-direct {v0, p0}, Lcom/magicalstory/game2048/ourAppsActivity$a;-><init>(Lcom/magicalstory/game2048/ourAppsActivity;)V

    .line 19
    iget-object v1, p1, Landroidx/viewpager/widget/ViewPager;->V:Ljava/util/List;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p1, Landroidx/viewpager/widget/ViewPager;->V:Ljava/util/List;

    :cond_0
    iget-object p1, p1, Landroidx/viewpager/widget/ViewPager;->V:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    invoke-static {}, Lcom/magicalstory/game2048/b;->b()Lcom/magicalstory/game2048/b;

    move-result-object p1

    new-instance v0, Lcom/magicalstory/game2048/ourAppsActivity$b;

    invoke-direct {v0, p0}, Lcom/magicalstory/game2048/ourAppsActivity$b;-><init>(Lcom/magicalstory/game2048/ourAppsActivity;)V

    const-string v1, "https://www.9292922.cn/app/apps.ini"

    invoke-virtual {p1, v1, v0}, Lcom/magicalstory/game2048/b;->a(Ljava/lang/String;Lcom/magicalstory/game2048/b$c;)V

    return-void

    :cond_1
    const v1, 0x7f0801b5

    goto :goto_0

    :cond_2
    const v1, 0x7f0801a2

    goto :goto_0

    :cond_3
    const v1, 0x7f0801a0

    .line 21
    :cond_4
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Missing required view with ID: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
