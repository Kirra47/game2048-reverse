.class public Lt0/h;
.super Landroid/animation/AnimatorListenerAdapter;
.source ""


# instance fields
.field public final synthetic a:Ln/a;

.field public final synthetic b:Lt0/g;


# direct methods
.method public constructor <init>(Lt0/g;Ln/a;)V
    .locals 0

    iput-object p1, p0, Lt0/h;->b:Lt0/g;

    iput-object p2, p0, Lt0/h;->a:Ln/a;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object v0, p0, Lt0/h;->a:Ln/a;

    invoke-virtual {v0, p1}, Ln/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lt0/h;->b:Lt0/g;

    iget-object v0, v0, Lt0/g;->r:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget-object v0, p0, Lt0/h;->b:Lt0/g;

    iget-object v0, v0, Lt0/g;->r:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method
