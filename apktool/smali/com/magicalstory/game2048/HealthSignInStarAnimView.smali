.class public Lcom/magicalstory/game2048/HealthSignInStarAnimView;
.super Landroid/widget/FrameLayout;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;,
        Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;
    }
.end annotation


# static fields
.field public static final synthetic q:I


# instance fields
.field public f:Landroid/content/Context;

.field public g:I

.field public h:I

.field public i:Landroid/view/animation/Interpolator;

.field public j:Landroid/view/animation/Interpolator;

.field public k:Landroid/view/animation/Interpolator;

.field public l:Landroid/view/animation/Interpolator;

.field public m:[Landroid/view/animation/Interpolator;

.field public n:Landroid/os/Handler;

.field public o:Z

.field public p:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x0

    iput-object p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->f:Landroid/content/Context;

    iput v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->g:I

    iput v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->h:I

    new-instance v1, Landroid/view/animation/LinearInterpolator;

    invoke-direct {v1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    iput-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->i:Landroid/view/animation/Interpolator;

    new-instance v1, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    iput-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->j:Landroid/view/animation/Interpolator;

    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    iput-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->k:Landroid/view/animation/Interpolator;

    new-instance v1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    iput-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->l:Landroid/view/animation/Interpolator;

    iput-object p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->m:[Landroid/view/animation/Interpolator;

    new-instance p2, Landroid/os/Handler;

    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    iput-object p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->n:Landroid/os/Handler;

    iput-boolean v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->o:Z

    new-instance p2, Lcom/magicalstory/game2048/HealthSignInStarAnimView$b;

    invoke-direct {p2, p0}, Lcom/magicalstory/game2048/HealthSignInStarAnimView$b;-><init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;)V

    iput-object p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->p:Ljava/lang/Runnable;

    iput-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->f:Landroid/content/Context;

    invoke-virtual {p0}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->b()V

    invoke-virtual {p0}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->c()V

    invoke-virtual {p0}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->d()V

    .line 2
    iput-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->f:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final a(I)Landroid/graphics/PointF;
    .locals 3

    new-instance v0, Landroid/graphics/PointF;

    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->g:I

    mul-int/lit8 v2, v2, 0x2

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->g:I

    div-int/lit8 v2, v2, 0x2

    sub-int/2addr v1, v2

    int-to-float v1, v1

    iput v1, v0, Landroid/graphics/PointF;->x:F

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->h:I

    div-int/lit8 v2, v2, 0x2

    mul-int v2, v2, p1

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result p1

    int-to-float p1, p1

    iput p1, v0, Landroid/graphics/PointF;->y:F

    return-object v0
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->f:Landroid/content/Context;

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    new-instance v1, Landroid/util/DisplayMetrics;

    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    iget v0, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    iput v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->g:I

    iget v0, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    iput v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->h:I

    return-void
.end method

.method public final c()V
    .locals 3

    const/4 v0, 0x4

    new-array v0, v0, [Landroid/view/animation/Interpolator;

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->i:Landroid/view/animation/Interpolator;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->j:Landroid/view/animation/Interpolator;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->k:Landroid/view/animation/Interpolator;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->l:Landroid/view/animation/Interpolator;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    iput-object v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->m:[Landroid/view/animation/Interpolator;

    return-void
.end method

.method public d()V
    .locals 1

    new-instance v0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$a;

    invoke-direct {v0, p0}, Lcom/magicalstory/game2048/HealthSignInStarAnimView$a;-><init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public onMeasure(II)V
    .locals 0

    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    iget p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->g:I

    iget p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->h:I

    invoke-virtual {p0, p1, p2}, Landroid/widget/FrameLayout;->setMeasuredDimension(II)V

    return-void
.end method

.method public setRunning(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->o:Z

    return-void
.end method
