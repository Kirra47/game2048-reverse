.class public final Lj2/a;
.super Landroid/animation/AnimatorListenerAdapter;
.source ""


# instance fields
.field public final synthetic a:Lj2/d;


# direct methods
.method public constructor <init>(Lj2/d;)V
    .locals 0

    iput-object p1, p0, Lj2/a;->a:Lj2/d;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    iget-object p1, p0, Lj2/a;->a:Lj2/d;

    invoke-interface {p1}, Lj2/d;->b()V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    iget-object p1, p0, Lj2/a;->a:Lj2/d;

    invoke-interface {p1}, Lj2/d;->a()V

    return-void
.end method
