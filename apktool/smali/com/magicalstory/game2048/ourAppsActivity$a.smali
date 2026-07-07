.class public Lcom/magicalstory/game2048/ourAppsActivity$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/magicalstory/game2048/ourAppsActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/magicalstory/game2048/ourAppsActivity;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/ourAppsActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity$a;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(IFI)V
    .locals 0

    return-void
.end method

.method public b(I)V
    .locals 0

    return-void
.end method

.method public c(I)V
    .locals 4

    iget-object v0, p0, Lcom/magicalstory/game2048/ourAppsActivity$a;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget v0, v0, Lcom/magicalstory/game2048/ourAppsActivity;->t:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, Lcom/magicalstory/game2048/ourAppsActivity$a;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v1, v1, Lcom/magicalstory/game2048/ourAppsActivity;->u:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/magicalstory/game2048/ourAppsActivity$d;

    iget p1, p1, Lcom/magicalstory/game2048/ourAppsActivity$d;->c:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object v1, p0, Lcom/magicalstory/game2048/ourAppsActivity$a;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iput v2, v1, Lcom/magicalstory/game2048/ourAppsActivity;->t:I

    new-instance v1, Landroid/animation/ArgbEvaluator;

    invoke-direct {v1}, Landroid/animation/ArgbEvaluator;-><init>()V

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x1

    aput-object p1, v2, v0

    invoke-static {v1, v2}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object p1

    new-instance v1, Lb3/f;

    invoke-direct {v1, p0, v0}, Lb3/f;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    const-wide/16 v0, 0x190

    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method
