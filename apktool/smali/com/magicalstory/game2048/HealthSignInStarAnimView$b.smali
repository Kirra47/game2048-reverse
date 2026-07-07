.class public Lcom/magicalstory/game2048/HealthSignInStarAnimView$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/magicalstory/game2048/HealthSignInStarAnimView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic f:Lcom/magicalstory/game2048/HealthSignInStarAnimView;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;)V
    .locals 0

    iput-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$b;->f:Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    new-instance v0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$b;->f:Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    .line 1
    iget-object v2, v1, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->f:Landroid/content/Context;

    .line 2
    invoke-direct {v0, v1, v2}, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;-><init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;Landroid/content/Context;)V

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$b;->f:Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$b;->f:Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    .line 3
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    new-instance v2, Landroid/graphics/PointF;

    new-instance v3, Ljava/util/Random;

    invoke-direct {v3}, Ljava/util/Random;-><init>()V

    iget v4, v1, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->g:I

    invoke-virtual {v3, v4}, Ljava/util/Random;->nextInt(I)I

    move-result v3

    int-to-float v3, v3

    const/high16 v4, -0x3db80000    # -50.0f

    invoke-direct {v2, v3, v4}, Landroid/graphics/PointF;-><init>(FF)V

    new-instance v3, Landroid/graphics/PointF;

    new-instance v4, Ljava/util/Random;

    invoke-direct {v4}, Ljava/util/Random;-><init>()V

    iget v5, v1, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->g:I

    invoke-virtual {v4, v5}, Ljava/util/Random;->nextInt(I)I

    move-result v4

    int-to-float v4, v4

    iget v5, v1, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->h:I

    int-to-float v5, v5

    invoke-direct {v3, v4, v5}, Landroid/graphics/PointF;-><init>(FF)V

    new-instance v4, Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;

    const/4 v5, 0x1

    invoke-virtual {v1, v5}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->a(I)Landroid/graphics/PointF;

    move-result-object v6

    const/4 v7, 0x2

    invoke-virtual {v1, v7}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->a(I)Landroid/graphics/PointF;

    move-result-object v8

    invoke-direct {v4, v1, v6, v8}, Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;-><init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;Landroid/graphics/PointF;Landroid/graphics/PointF;)V

    new-array v6, v7, [Ljava/lang/Object;

    const/4 v7, 0x0

    aput-object v2, v6, v7

    aput-object v3, v6, v5

    invoke-static {v4, v6}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object v2

    new-instance v3, Lb3/f;

    invoke-direct {v3, v0, v7}, Lb3/f;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget-object v3, v1, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->m:[Landroid/view/animation/Interpolator;

    new-instance v4, Ljava/util/Random;

    invoke-direct {v4}, Ljava/util/Random;-><init>()V

    const/4 v5, 0x4

    invoke-virtual {v4, v5}, Ljava/util/Random;->nextInt(I)I

    move-result v4

    aget-object v3, v3, v4

    invoke-virtual {v2, v3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    invoke-virtual {v2, v0}, Landroid/animation/ValueAnimator;->setTarget(Ljava/lang/Object;)V

    const-wide/16 v3, 0x1388

    invoke-virtual {v2, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance v3, Lb3/g;

    invoke-direct {v3, v1, v0}, Lb3/g;-><init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;Landroid/view/View;)V

    invoke-virtual {v2, v3}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method
