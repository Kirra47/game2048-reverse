.class public Lb3/g;
.super Landroid/animation/AnimatorListenerAdapter;
.source ""


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/magicalstory/game2048/HealthSignInStarAnimView;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;Landroid/view/View;)V
    .locals 0

    iput-object p1, p0, Lb3/g;->b:Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    iput-object p2, p0, Lb3/g;->a:Landroid/view/View;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    iget-object p1, p0, Lb3/g;->b:Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    iget-object v0, p0, Lb3/g;->a:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    return-void
.end method
