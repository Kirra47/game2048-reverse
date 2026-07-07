.class public Lm1/c;
.super Lm1/b;
.source ""


# instance fields
.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroid/graphics/drawable/Drawable;I)V
    .locals 0

    .line 1
    iput p2, p0, Lm1/c;->g:I

    invoke-direct {p0, p1}, Lm1/b;-><init>(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    iget v0, p0, Lm1/c;->g:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    return-void

    .line 1
    :goto_0
    iget-object v0, p0, Lm1/b;->f:Landroid/graphics/drawable/Drawable;

    check-cast v0, Lo1/c;

    invoke-virtual {v0}, Lo1/c;->stop()V

    iget-object v0, p0, Lm1/b;->f:Landroid/graphics/drawable/Drawable;

    check-cast v0, Lo1/c;

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, v0, Lo1/c;->i:Z

    iget-object v0, v0, Lo1/c;->f:Lo1/c$a;

    iget-object v0, v0, Lo1/c$a;->a:Lo1/e;

    .line 3
    iget-object v2, v0, Lo1/e;->c:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 4
    iget-object v2, v0, Lo1/e;->l:Landroid/graphics/Bitmap;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    iget-object v4, v0, Lo1/e;->e:Le1/d;

    invoke-interface {v4, v2}, Le1/d;->e(Landroid/graphics/Bitmap;)V

    iput-object v3, v0, Lo1/e;->l:Landroid/graphics/Bitmap;

    :cond_0
    const/4 v2, 0x0

    .line 5
    iput-boolean v2, v0, Lo1/e;->f:Z

    .line 6
    iget-object v2, v0, Lo1/e;->i:Lo1/e$a;

    if-eqz v2, :cond_1

    iget-object v4, v0, Lo1/e;->d:Lx0/i;

    invoke-virtual {v4, v2}, Lx0/i;->l(Lu1/f;)V

    iput-object v3, v0, Lo1/e;->i:Lo1/e$a;

    :cond_1
    iget-object v2, v0, Lo1/e;->k:Lo1/e$a;

    if-eqz v2, :cond_2

    iget-object v4, v0, Lo1/e;->d:Lx0/i;

    invoke-virtual {v4, v2}, Lx0/i;->l(Lu1/f;)V

    iput-object v3, v0, Lo1/e;->k:Lo1/e$a;

    :cond_2
    iget-object v2, v0, Lo1/e;->n:Lo1/e$a;

    if-eqz v2, :cond_3

    iget-object v4, v0, Lo1/e;->d:Lx0/i;

    invoke-virtual {v4, v2}, Lx0/i;->l(Lu1/f;)V

    iput-object v3, v0, Lo1/e;->n:Lo1/e$a;

    :cond_3
    iget-object v2, v0, Lo1/e;->a:Lz0/a;

    invoke-interface {v2}, Lz0/a;->clear()V

    iput-boolean v1, v0, Lo1/e;->j:Z

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b()V
    .locals 1

    iget v0, p0, Lm1/c;->g:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Lm1/b;->b()V

    return-void

    .line 1
    :pswitch_0
    iget-object v0, p0, Lm1/b;->f:Landroid/graphics/drawable/Drawable;

    check-cast v0, Lo1/c;

    invoke-virtual {v0}, Lo1/c;->b()Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public d()I
    .locals 4

    iget v0, p0, Lm1/c;->g:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    iget-object v0, p0, Lm1/b;->f:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v0

    iget-object v1, p0, Lm1/b;->f:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v1

    mul-int v1, v1, v0

    mul-int/lit8 v1, v1, 0x4

    const/4 v0, 0x1

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    return v0

    .line 2
    :goto_0
    iget-object v0, p0, Lm1/b;->f:Landroid/graphics/drawable/Drawable;

    check-cast v0, Lo1/c;

    .line 3
    iget-object v0, v0, Lo1/c;->f:Lo1/c$a;

    iget-object v0, v0, Lo1/c$a;->a:Lo1/e;

    .line 4
    iget-object v1, v0, Lo1/e;->a:Lz0/a;

    invoke-interface {v1}, Lz0/a;->b()I

    move-result v1

    .line 5
    invoke-virtual {v0}, Lo1/e;->a()Landroid/graphics/Bitmap;

    move-result-object v2

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    invoke-virtual {v0}, Lo1/e;->a()Landroid/graphics/Bitmap;

    move-result-object v3

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    invoke-virtual {v0}, Lo1/e;->a()Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v0

    invoke-static {v2, v3, v0}, Lx1/h;->c(IILandroid/graphics/Bitmap$Config;)I

    move-result v0

    add-int/2addr v0, v1

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public e()Ljava/lang/Class;
    .locals 1

    iget v0, p0, Lm1/c;->g:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    iget-object v0, p0, Lm1/b;->f:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    return-object v0

    .line 2
    :goto_0
    const-class v0, Lo1/c;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
