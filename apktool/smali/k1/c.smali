.class public Lk1/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld1/t;
.implements Ld1/q;


# instance fields
.field public final synthetic f:I

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;Ld1/t;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lk1/c;->f:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Argument must not be null"

    .line 2
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    iput-object p1, p0, Lk1/c;->g:Ljava/lang/Object;

    iput-object p2, p0, Lk1/c;->h:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/graphics/Bitmap;Le1/d;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lk1/c;->f:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Bitmap must not be null"

    .line 5
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lk1/c;->g:Ljava/lang/Object;

    const-string p1, "BitmapPool must not be null"

    .line 7
    invoke-static {p2, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    iput-object p2, p0, Lk1/c;->h:Ljava/lang/Object;

    return-void
.end method

.method public static f(Landroid/content/res/Resources;Ld1/t;)Ld1/t;
    .locals 1

    if-nez p1, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, Lk1/c;

    invoke-direct {v0, p0, p1}, Lk1/c;-><init>(Landroid/content/res/Resources;Ld1/t;)V

    return-object v0
.end method

.method public static g(Landroid/graphics/Bitmap;Le1/d;)Lk1/c;
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, Lk1/c;

    invoke-direct {v0, p0, p1}, Lk1/c;-><init>(Landroid/graphics/Bitmap;Le1/d;)V

    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 2

    iget v0, p0, Lk1/c;->f:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    iget-object v0, p0, Lk1/c;->h:Ljava/lang/Object;

    check-cast v0, Le1/d;

    iget-object v1, p0, Lk1/c;->g:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    invoke-interface {v0, v1}, Le1/d;->e(Landroid/graphics/Bitmap;)V

    return-void

    .line 2
    :goto_0
    iget-object v0, p0, Lk1/c;->h:Ljava/lang/Object;

    check-cast v0, Ld1/t;

    invoke-interface {v0}, Ld1/t;->a()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b()V
    .locals 2

    iget v0, p0, Lk1/c;->f:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    iget-object v0, p0, Lk1/c;->g:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    return-void

    .line 2
    :goto_0
    iget-object v0, p0, Lk1/c;->h:Ljava/lang/Object;

    check-cast v0, Ld1/t;

    instance-of v1, v0, Ld1/q;

    if-eqz v1, :cond_0

    check-cast v0, Ld1/q;

    invoke-interface {v0}, Ld1/q;->b()V

    :cond_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public c()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lk1/c;->f:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    iget-object v0, p0, Lk1/c;->g:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    return-object v0

    .line 2
    :goto_0
    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    iget-object v1, p0, Lk1/c;->g:Ljava/lang/Object;

    check-cast v1, Landroid/content/res/Resources;

    iget-object v2, p0, Lk1/c;->h:Ljava/lang/Object;

    check-cast v2, Ld1/t;

    invoke-interface {v2}, Ld1/t;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/Bitmap;

    invoke-direct {v0, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public d()I
    .locals 1

    iget v0, p0, Lk1/c;->f:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    iget-object v0, p0, Lk1/c;->g:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    invoke-static {v0}, Lx1/h;->d(Landroid/graphics/Bitmap;)I

    move-result v0

    return v0

    .line 2
    :goto_0
    iget-object v0, p0, Lk1/c;->h:Ljava/lang/Object;

    check-cast v0, Ld1/t;

    invoke-interface {v0}, Ld1/t;->d()I

    move-result v0

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public e()Ljava/lang/Class;
    .locals 1

    iget v0, p0, Lk1/c;->f:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    const-class v0, Landroid/graphics/Bitmap;

    return-object v0

    .line 2
    :goto_0
    const-class v0, Landroid/graphics/drawable/BitmapDrawable;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
