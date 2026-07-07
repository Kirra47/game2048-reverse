.class public Landroidx/appcompat/widget/y;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/l;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/appcompat/widget/y;->f:Ljava/lang/Object;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    return-void

    .line 2
    :cond_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object p1, p0, Landroidx/appcompat/widget/y;->f:Ljava/lang/Object;

    new-instance p1, Ln/a;

    invoke-direct {p1}, Ln/a;-><init>()V

    iput-object p1, p0, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/appcompat/widget/y;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Le1/d;La1/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/appcompat/widget/y;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Z)Ljava/util/Map;
    .locals 0

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/appcompat/widget/y;->f:Ljava/lang/Object;

    :goto_0
    check-cast p1, Ljava/util/Map;

    return-object p1
.end method

.method public b()Landroid/view/textclassifier/TextClassifier;
    .locals 2

    iget-object v0, p0, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroid/view/textclassifier/TextClassifier;

    if-nez v1, :cond_1

    iget-object v0, p0, Landroidx/appcompat/widget/y;->f:Ljava/lang/Object;

    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getContext()Landroid/content/Context;

    move-result-object v0

    const-class v1, Landroid/view/textclassifier/TextClassificationManager;

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/textclassifier/TextClassificationManager;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/textclassifier/TextClassificationManager;->getTextClassifier()Landroid/view/textclassifier/TextClassifier;

    move-result-object v0

    return-object v0

    :cond_0
    sget-object v0, Landroid/view/textclassifier/TextClassifier;->NO_OP:Landroid/view/textclassifier/TextClassifier;

    return-object v0

    :cond_1
    check-cast v0, Landroid/view/textclassifier/TextClassifier;

    return-object v0
.end method

.method public g(La1/j;)La1/c;
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    check-cast v0, La1/l;

    invoke-interface {v0, p1}, La1/l;->g(La1/j;)La1/c;

    move-result-object p1

    return-object p1
.end method

.method public l(Ljava/lang/Object;Ljava/io/File;La1/j;)Z
    .locals 3

    check-cast p1, Ld1/t;

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    check-cast v0, La1/l;

    new-instance v1, Lk1/c;

    invoke-interface {p1}, Ld1/t;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object p1

    iget-object v2, p0, Landroidx/appcompat/widget/y;->f:Ljava/lang/Object;

    check-cast v2, Le1/d;

    invoke-direct {v1, p1, v2}, Lk1/c;-><init>(Landroid/graphics/Bitmap;Le1/d;)V

    invoke-interface {v0, v1, p2, p3}, La1/d;->l(Ljava/lang/Object;Ljava/io/File;La1/j;)Z

    move-result p1

    return p1
.end method
