.class public Lb3/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final f:Lb3/o;

.field public g:F

.field public h:F

.field public i:F

.field public j:F

.field public k:F

.field public l:F

.field public m:F

.field public n:F

.field public o:I

.field public p:I

.field public q:Z

.field public r:Z

.field public s:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lb3/o;Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lb3/i;->o:I

    iput v0, p0, Lb3/i;->p:I

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb3/i;->q:Z

    iput-boolean v0, p0, Lb3/i;->r:Z

    iput-object p2, p0, Lb3/i;->s:Landroid/content/Context;

    iput-object p1, p0, Lb3/i;->f:Lb3/o;

    return-void
.end method


# virtual methods
.method public final a(II)Z
    .locals 4

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lb3/i;->c(I)Z

    move-result v1

    if-eqz v1, :cond_0

    int-to-float v1, p1

    iget v2, p0, Lb3/i;->g:F

    iget-object v3, p0, Lb3/i;->f:Lb3/o;

    iget v3, v3, Lb3/o;->s:I

    add-int/2addr p1, v3

    int-to-float p1, p1

    invoke-virtual {p0, v1, v2, p1}, Lb3/i;->b(FFF)Z

    move-result p1

    if-eqz p1, :cond_0

    int-to-float p1, p2

    iget v1, p0, Lb3/i;->h:F

    iget-object v2, p0, Lb3/i;->f:Lb3/o;

    iget v2, v2, Lb3/o;->s:I

    add-int/2addr p2, v2

    int-to-float p2, p2

    invoke-virtual {p0, p1, v1, p2}, Lb3/i;->b(FFF)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final b(FFF)Z
    .locals 0

    cmpg-float p1, p1, p2

    if-gtz p1, :cond_0

    cmpg-float p1, p2, p3

    if-gtz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final c(I)Z
    .locals 2

    invoke-virtual {p0}, Lb3/i;->d()F

    move-result v0

    iget-object v1, p0, Lb3/i;->f:Lb3/o;

    iget v1, v1, Lb3/o;->s:I

    mul-int v1, v1, v1

    mul-int v1, v1, p1

    int-to-float p1, v1

    cmpg-float p1, v0, p1

    if-gtz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final d()F
    .locals 4

    iget v0, p0, Lb3/i;->g:F

    iget v1, p0, Lb3/i;->m:F

    sub-float v2, v0, v1

    sub-float/2addr v0, v1

    mul-float v0, v0, v2

    iget v1, p0, Lb3/i;->h:F

    iget v2, p0, Lb3/i;->n:F

    sub-float v3, v1, v2

    invoke-static {v1, v2, v3, v0}, Landroidx/activity/result/a;->d(FFFF)F

    move-result v0

    return v0
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 10

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_1f

    const/4 v3, 0x2

    if-eq p1, v1, :cond_12

    if-eq p1, v3, :cond_0

    goto/16 :goto_7

    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    iput p1, p0, Lb3/i;->g:F

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iput p1, p0, Lb3/i;->h:F

    iget-object v9, p0, Lb3/i;->f:Lb3/o;

    iget-object v9, v9, Lb3/o;->g:Lb3/n;

    iget-boolean v9, v9, Lb3/n;->diyMode:Z

    if-nez v9, :cond_11

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1}, Lb3/n;->g()Z

    move-result p1

    if-eqz p1, :cond_11

    iget-boolean p1, p0, Lb3/i;->r:Z

    if-nez p1, :cond_11

    iget p1, p0, Lb3/i;->g:F

    iget p2, p0, Lb3/i;->k:F

    sub-float/2addr p1, p2

    iget p2, p0, Lb3/i;->i:F

    add-float/2addr p2, p1

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    iget v4, p0, Lb3/i;->i:F

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v5

    add-float/2addr v5, v4

    const/high16 v4, 0x41200000    # 10.0f

    cmpg-float p2, p2, v5

    if-gez p2, :cond_1

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p2

    cmpl-float p2, p2, v4

    if-lez p2, :cond_1

    iget p2, p0, Lb3/i;->g:F

    iget v5, p0, Lb3/i;->m:F

    sub-float/2addr p2, v5

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    cmpl-float p2, p2, v2

    if-lez p2, :cond_1

    iget p2, p0, Lb3/i;->g:F

    iput p2, p0, Lb3/i;->m:F

    iget p2, p0, Lb3/i;->h:F

    iput p2, p0, Lb3/i;->n:F

    iput p1, p0, Lb3/i;->i:F

    iget p2, p0, Lb3/i;->p:I

    iput p2, p0, Lb3/i;->o:I

    :cond_1
    iget p2, p0, Lb3/i;->i:F

    cmpl-float p2, p2, v2

    if-nez p2, :cond_2

    iput p1, p0, Lb3/i;->i:F

    :cond_2
    iget p2, p0, Lb3/i;->h:F

    iget v5, p0, Lb3/i;->l:F

    sub-float/2addr p2, v5

    iget v5, p0, Lb3/i;->j:F

    add-float/2addr v5, p2

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v5

    iget v6, p0, Lb3/i;->j:F

    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    move-result v6

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v7

    add-float/2addr v7, v6

    cmpg-float v5, v5, v7

    if-gez v5, :cond_3

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v5

    cmpl-float v4, v5, v4

    if-lez v4, :cond_3

    iget v4, p0, Lb3/i;->h:F

    iget v5, p0, Lb3/i;->n:F

    sub-float/2addr v4, v5

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpl-float v4, v4, v2

    if-lez v4, :cond_3

    iget v4, p0, Lb3/i;->g:F

    iput v4, p0, Lb3/i;->m:F

    iget v4, p0, Lb3/i;->h:F

    iput v4, p0, Lb3/i;->n:F

    iput p2, p0, Lb3/i;->j:F

    iget v4, p0, Lb3/i;->p:I

    iput v4, p0, Lb3/i;->o:I

    :cond_3
    iget v4, p0, Lb3/i;->j:F

    cmpl-float v4, v4, v2

    if-nez v4, :cond_4

    iput p2, p0, Lb3/i;->j:F

    :cond_4
    invoke-virtual {p0}, Lb3/i;->d()F

    move-result v4

    cmpl-float v2, v4, v2

    if-lez v2, :cond_11

    iget-boolean v2, p0, Lb3/i;->q:Z

    if-nez v2, :cond_11

    const/high16 v2, -0x3c860000    # -250.0f

    const/high16 v4, -0x3e380000    # -25.0f

    const/high16 v5, 0x437a0000    # 250.0f

    const/high16 v6, 0x41c80000    # 25.0f

    const/4 v7, 0x3

    cmpl-float v8, p2, v6

    if-ltz v8, :cond_5

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v8

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v9

    cmpl-float v8, v8, v9

    if-gez v8, :cond_6

    :cond_5
    iget v8, p0, Lb3/i;->h:F

    iget v9, p0, Lb3/i;->n:F

    sub-float/2addr v8, v9

    cmpl-float v8, v8, v5

    if-ltz v8, :cond_7

    :cond_6
    iget v8, p0, Lb3/i;->o:I

    rem-int/lit8 v9, v8, 0x2

    if-eqz v9, :cond_7

    mul-int/lit8 v8, v8, 0x2

    iput v8, p0, Lb3/i;->o:I

    iput v3, p0, Lb3/i;->p:I

    iget-object v0, p0, Lb3/i;->f:Lb3/o;

    iget-object v0, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {v0, v3}, Lb3/n;->h(I)V

    goto :goto_0

    :cond_7
    cmpg-float v3, p2, v4

    if-gtz v3, :cond_8

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v3

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v8

    cmpl-float v3, v3, v8

    if-gez v3, :cond_9

    :cond_8
    iget v3, p0, Lb3/i;->h:F

    iget v8, p0, Lb3/i;->n:F

    sub-float/2addr v3, v8

    cmpg-float v3, v3, v2

    if-gtz v3, :cond_a

    :cond_9
    iget v3, p0, Lb3/i;->o:I

    rem-int/lit8 v8, v3, 0x3

    if-eqz v8, :cond_a

    mul-int/lit8 v3, v3, 0x3

    iput v3, p0, Lb3/i;->o:I

    iput v7, p0, Lb3/i;->p:I

    iget-object v3, p0, Lb3/i;->f:Lb3/o;

    iget-object v3, v3, Lb3/o;->g:Lb3/n;

    invoke-virtual {v3, v0}, Lb3/n;->h(I)V

    :goto_0
    const/4 v0, 0x1

    :cond_a
    cmpl-float v3, p1, v6

    if-ltz v3, :cond_b

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v3

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v6

    cmpl-float v3, v3, v6

    if-gez v3, :cond_c

    :cond_b
    iget v3, p0, Lb3/i;->g:F

    iget v6, p0, Lb3/i;->m:F

    sub-float/2addr v3, v6

    cmpl-float v3, v3, v5

    if-ltz v3, :cond_d

    :cond_c
    iget v3, p0, Lb3/i;->o:I

    rem-int/lit8 v5, v3, 0x5

    if-eqz v5, :cond_d

    const/4 p1, 0x5

    mul-int/lit8 v3, v3, 0x5

    iput v3, p0, Lb3/i;->o:I

    iput p1, p0, Lb3/i;->p:I

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1, v1}, Lb3/n;->h(I)V

    goto :goto_1

    :cond_d
    cmpg-float v3, p1, v4

    if-gtz v3, :cond_e

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    cmpl-float p1, p1, p2

    if-gez p1, :cond_f

    :cond_e
    iget p1, p0, Lb3/i;->g:F

    iget p2, p0, Lb3/i;->m:F

    sub-float/2addr p1, p2

    cmpg-float p1, p1, v2

    if-gtz p1, :cond_10

    :cond_f
    iget p1, p0, Lb3/i;->o:I

    rem-int/lit8 p2, p1, 0x7

    if-eqz p2, :cond_10

    const/4 p2, 0x7

    mul-int/lit8 p1, p1, 0x7

    iput p1, p0, Lb3/i;->o:I

    iput p2, p0, Lb3/i;->p:I

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1, v7}, Lb3/n;->h(I)V

    :goto_1
    const/4 v0, 0x1

    :cond_10
    if-eqz v0, :cond_11

    iput-boolean v1, p0, Lb3/i;->q:Z

    iget p1, p0, Lb3/i;->g:F

    iput p1, p0, Lb3/i;->m:F

    iget p1, p0, Lb3/i;->h:F

    iput p1, p0, Lb3/i;->n:F

    :cond_11
    iget p1, p0, Lb3/i;->g:F

    iput p1, p0, Lb3/i;->k:F

    iget p1, p0, Lb3/i;->h:F

    iput p1, p0, Lb3/i;->l:F

    return v1

    :cond_12
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    iput p1, p0, Lb3/i;->g:F

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iput p1, p0, Lb3/i;->h:F

    iput v1, p0, Lb3/i;->o:I

    iput v1, p0, Lb3/i;->p:I

    iget-boolean p1, p0, Lb3/i;->q:Z

    if-eqz p1, :cond_13

    goto/16 :goto_7

    :cond_13
    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget-object p2, p1, Lb3/o;->g:Lb3/n;

    iget-boolean v2, p2, Lb3/n;->diyMode:Z

    if-eqz v2, :cond_15

    iget v2, p0, Lb3/i;->g:F

    iget v3, p0, Lb3/i;->h:F

    invoke-virtual {p1, v2, v3}, Lb3/o;->findCellAt(FF)Lb3/e;

    move-result-object p1

    if-eqz p1, :cond_14

    iget v2, p1, Lb3/e;->a:I

    iget p1, p1, Lb3/e;->b:I

    invoke-virtual {p2, v2, p1}, Lb3/n;->handleDiyTap(II)Z

    goto/16 :goto_7

    :cond_14
    invoke-virtual {p2}, Lb3/n;->cancelDiyPlace()V

    goto/16 :goto_7

    :cond_15
    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget p2, p1, Lb3/o;->p:I

    iget p1, p1, Lb3/o;->n:I

    invoke-virtual {p0, p2, p1}, Lb3/i;->a(II)Z

    move-result p1

    const/4 p2, 0x0

    if-eqz p1, :cond_17

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1}, Lb3/n;->d()Z

    move-result p1

    if-nez p1, :cond_16

    new-instance p1, Landroid/app/AlertDialog$Builder;

    iget-object v2, p0, Lb3/i;->f:Lb3/o;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {p1, v2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const v2, 0x7f0f006b

    new-instance v3, Lb3/h;

    invoke-direct {v3, p0, v0}, Lb3/h;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v2, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    const v0, 0x7f0f0025

    invoke-virtual {p1, v0, p2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    const p2, 0x7f0f006d

    invoke-virtual {p1, p2}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    const p2, 0x7f0f006c

    invoke-virtual {p1, p2}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    goto/16 :goto_7

    :cond_16
    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1}, Lb3/n;->i()V

    goto/16 :goto_7

    :cond_17
    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget v2, p1, Lb3/o;->r:I

    iget p1, p1, Lb3/o;->n:I

    invoke-virtual {p0, v2, p1}, Lb3/i;->a(II)Z

    move-result p1

    if-eqz p1, :cond_1b

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1}, Lb3/n;->n()V

    goto/16 :goto_7

    .line 6
    :cond_1b
    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget p2, p1, Lb3/o;->q:I

    iget p1, p1, Lb3/o;->n:I

    invoke-virtual {p0, p2, p1}, Lb3/i;->a(II)Z

    move-result p1

    if-eqz p1, :cond_1c

    iget-object p1, p0, Lb3/i;->s:Landroid/content/Context;

    new-instance p2, Landroid/content/Intent;

    iget-object v0, p0, Lb3/i;->s:Landroid/content/Context;

    const-class v2, Lcom/magicalstory/game2048/settingActivity;

    invoke-direct {p2, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    :goto_5
    invoke-virtual {p1, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    goto :goto_7

    :cond_1c
    :goto_6
    invoke-virtual {p0, v3}, Lb3/i;->c(I)Z

    move-result p1

    if-eqz p1, :cond_1e

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget p2, p1, Lb3/o;->j:I

    int-to-float p2, p2

    iget v0, p0, Lb3/i;->g:F

    iget p1, p1, Lb3/o;->l:I

    int-to-float p1, p1

    invoke-virtual {p0, p2, v0, p1}, Lb3/i;->b(FFF)Z

    move-result p1

    if-eqz p1, :cond_1e

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget p2, p1, Lb3/o;->k:I

    int-to-float p2, p2

    iget v0, p0, Lb3/i;->h:F

    iget p1, p1, Lb3/o;->m:I

    int-to-float p1, p1

    invoke-virtual {p0, p2, v0, p1}, Lb3/i;->b(FFF)Z

    move-result p1

    if-eqz p1, :cond_1e

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget-boolean p2, p1, Lb3/o;->i:Z

    if-eqz p2, :cond_1e

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    .line 7
    iput v3, p1, Lb3/n;->a:I

    iget-object p2, p1, Lb3/n;->e:Lb3/o;

    invoke-virtual {p2}, Landroid/view/View;->invalidate()V

    iget-object p1, p1, Lb3/n;->e:Lb3/o;

    iput-boolean v1, p1, Lb3/o;->t:Z

    :cond_1e
    :goto_7
    return v1

    .line 8
    :cond_1f
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    iput p1, p0, Lb3/i;->g:F

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iput p1, p0, Lb3/i;->h:F

    iget p2, p0, Lb3/i;->g:F

    iput p2, p0, Lb3/i;->m:F

    iput p1, p0, Lb3/i;->n:F

    iput p2, p0, Lb3/i;->k:F

    iput p1, p0, Lb3/i;->l:F

    iput v2, p0, Lb3/i;->i:F

    iput v2, p0, Lb3/i;->j:F

    iput-boolean v0, p0, Lb3/i;->q:Z

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget p2, p1, Lb3/o;->p:I

    iget p1, p1, Lb3/o;->n:I

    invoke-virtual {p0, p2, p1}, Lb3/i;->a(II)Z

    move-result p1

    if-nez p1, :cond_20

    iget-object p1, p0, Lb3/i;->f:Lb3/o;

    iget p2, p1, Lb3/o;->r:I

    iget p1, p1, Lb3/o;->n:I

    invoke-virtual {p0, p2, p1}, Lb3/i;->a(II)Z

    move-result p1

    if-eqz p1, :cond_21

    :cond_20
    const/4 v0, 0x1

    :cond_21
    iput-boolean v0, p0, Lb3/i;->r:Z

    return v1
.end method
