.class public Lb3/o;
.super Landroid/view/View;
.source ""


# static fields
.field public static final U:Ljava/lang/String;


# instance fields
.field public A:F

.field public B:I

.field public C:F

.field public D:F

.field public E:I

.field public F:I

.field public G:I

.field public H:Landroid/graphics/drawable/Drawable;

.field public I:Landroid/graphics/drawable/Drawable;

.field public J:Landroid/graphics/drawable/Drawable;

.field public K:Landroid/graphics/Bitmap;

.field public L:Landroid/graphics/drawable/BitmapDrawable;

.field public M:Landroid/graphics/drawable/BitmapDrawable;

.field public N:Landroid/graphics/drawable/BitmapDrawable;

.field public O:I

.field public P:I

.field public Q:I

.field public R:I

.field public S:I

.field public T:I

.field private V:Z

.field public W:Lcom/magicalstory/game2048/MainActivity;

.field public final f:[Landroid/graphics/drawable/BitmapDrawable;

.field public final g:Lb3/n;

.field public final h:Landroid/graphics/Paint;

.field public i:Z

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:Z

.field public u:Z

.field public v:J

.field public w:F

.field public x:F

.field public y:F

.field public z:F


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-class v0, Lb3/o;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb3/o;->U:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 5

    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const/16 v0, 0x1f

    new-array v0, v0, [Landroid/graphics/drawable/BitmapDrawable;

    iput-object v0, p0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lb3/o;->h:Landroid/graphics/Paint;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lb3/o;->i:Z

    const/4 v2, 0x1

    iput-boolean v2, p0, Lb3/o;->t:Z

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v3

    iput-wide v3, p0, Lb3/o;->v:J

    iput v1, p0, Lb3/o;->B:I

    const/4 v3, 0x0

    iput v3, p0, Lb3/o;->C:F

    iput v3, p0, Lb3/o;->D:F

    iput v1, p0, Lb3/o;->E:I

    const/4 v1, 0x0

    iput-object v1, p0, Lb3/o;->K:Landroid/graphics/Bitmap;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    new-instance v3, Lb3/n;

    invoke-direct {v3, p1, p0}, Lb3/n;-><init>(Landroid/content/Context;Lb3/o;)V

    iput-object v3, p0, Lb3/o;->g:Lb3/n;

    const v3, 0x7f070057

    :try_start_0
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, p0, Lb3/o;->H:Landroid/graphics/drawable/Drawable;

    const v3, 0x7f070089

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, p0, Lb3/o;->I:Landroid/graphics/drawable/Drawable;

    const v3, 0x7f070073

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, p0, Lb3/o;->J:Landroid/graphics/drawable/Drawable;

    const v3, 0x7f05001d

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-virtual {p0, v3}, Landroid/view/View;->setBackgroundColor(I)V

    invoke-virtual {v1}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v1

    const-string v3, "ClearSans-Bold.ttf"

    invoke-static {v1, v3}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    sget-object v1, Lb3/o;->U:Ljava/lang/String;

    const-string v2, "Error getting assets?"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_0
    new-instance v0, Lb3/i;

    invoke-direct {v0, p0, p1}, Lb3/i;-><init>(Lb3/o;Landroid/content/Context;)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    iget-object p1, p0, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1}, Lb3/n;->i()V

    return-void
.end method

.method private drawDiyOverlay(Landroid/graphics/Canvas;)V
    .locals 14

    move-object v0, p1

    iget-object v1, p0, Lb3/o;->g:Lb3/n;

    iget-boolean v2, v1, Lb3/n;->diyMode:Z

    if-eqz v2, :cond_2

    iget v1, p0, Lb3/o;->B:I

    iget v13, p0, Lb3/o;->E:I

    add-int v12, v1, v13

    iget-object v6, p0, Lb3/o;->h:Landroid/graphics/Paint;

    const/16 v7, 0x8c

    const/16 v8, 0xb0

    invoke-static {v7, v8, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v7

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    sget-object v7, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const/4 v7, 0x0

    :goto_0
    const/4 v8, 0x4

    if-ge v7, v8, :cond_1

    const/4 v9, 0x0

    :goto_1
    if-ge v9, v8, :cond_0

    iget v4, p0, Lb3/o;->j:I

    add-int/2addr v4, v13

    iget v5, p0, Lb3/o;->k:I

    add-int/2addr v5, v13

    mul-int v10, v12, v9

    add-int/2addr v10, v4

    mul-int v11, v12, v7

    add-int/2addr v11, v5

    iget v1, p0, Lb3/o;->B:I

    add-int v3, v10, v1

    add-int v8, v11, v1

    int-to-float v1, v10

    int-to-float v2, v11

    int-to-float v3, v3

    int-to-float v4, v8

    move-object v5, v6

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v1, p0, Lb3/o;->g:Lb3/n;

    iget v2, v1, Lb3/n;->diySelRow:I

    if-ltz v2, :cond_2

    iget v1, v1, Lb3/n;->diySelCol:I

    iget v4, p0, Lb3/o;->j:I

    add-int/2addr v4, v13

    iget v5, p0, Lb3/o;->k:I

    add-int/2addr v5, v13

    mul-int v7, v12, v1

    add-int/2addr v7, v4

    mul-int v2, v12, v2

    add-int/2addr v2, v5

    move v11, v2

    iget v10, p0, Lb3/o;->B:I

    add-int v8, v7, v10

    add-int v9, v11, v10

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const-string v1, "#f59563"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColor(I)V

    const/high16 v1, 0x40a00000    # 5.0f

    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    int-to-float v1, v7

    int-to-float v2, v11

    int-to-float v3, v8

    int-to-float v4, v9

    move-object v5, v6

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    const-string v1, "#edc22e"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColor(I)V

    const/high16 v1, 0x40400000    # 3.0f

    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    int-to-float v1, v7

    int-to-float v2, v11

    int-to-float v3, v8

    int-to-float v4, v9

    move-object v5, v6

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :cond_2
    iget-object v6, p0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    return-void
.end method

.method private getCellRectangleIds()[I
    .locals 4

    const/16 v0, 0x1f

    new-array v1, v0, [I

    const/4 v2, 0x0

    const v3, 0x7f070060

    aput v3, v1, v2

    const v2, 0x7f070064

    const/4 v3, 0x1

    aput v2, v1, v3

    const/4 v2, 0x2

    const v3, 0x7f070068

    aput v3, v1, v2

    const/4 v2, 0x3

    const v3, 0x7f07006c

    aput v3, v1, v2

    const/4 v2, 0x4

    const v3, 0x7f070063

    aput v3, v1, v2

    const/4 v2, 0x5

    const v3, 0x7f070067

    aput v3, v1, v2

    const/4 v2, 0x6

    const v3, 0x7f07006b

    aput v3, v1, v2

    const/4 v2, 0x7

    const v3, 0x7f070062

    aput v3, v1, v2

    const/16 v2, 0x8

    const v3, 0x7f070066

    aput v3, v1, v2

    const/16 v2, 0x9

    const v3, 0x7f07006a

    aput v3, v1, v2

    const/16 v2, 0xa

    const v3, 0x7f070061

    aput v3, v1, v2

    const/16 v2, 0xb

    const v3, 0x7f070065

    aput v3, v1, v2

    const/16 v2, 0xc

    :goto_0
    if-ge v2, v0, :cond_0

    const v3, 0x7f070069

    aput v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method private layoutOverlayControls()V
    .locals 1

    iget-object v0, p0, Lb3/o;->W:Lcom/magicalstory/game2048/MainActivity;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/magicalstory/game2048/MainActivity;->layoutToolItemsBar()V

    :cond_0
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 2

    iget-object v0, p0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->descent()F

    move-result v0

    iget-object v1, p0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->ascent()F

    move-result v1

    add-float/2addr v1, v0

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr v1, v0

    float-to-int v0, v1

    return v0
.end method

.method public final b(Landroid/graphics/Canvas;ZZ)V
    .locals 7

    iget v0, p0, Lb3/o;->l:I

    iget v1, p0, Lb3/o;->j:I

    sub-int/2addr v0, v1

    iget v1, p0, Lb3/o;->m:I

    iget v2, p0, Lb3/o;->k:I

    sub-int/2addr v1, v2

    div-int/lit8 v2, v0, 0x2

    div-int/lit8 v3, v1, 0x2

    const/16 v4, 0x7f

    const/16 v5, 0xff

    const/4 v6, 0x0

    if-eqz p2, :cond_1

    iget-object p2, p0, Lb3/o;->I:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object p2, p0, Lb3/o;->I:Landroid/graphics/drawable/Drawable;

    .line 1
    invoke-virtual {p2, v6, v6, v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 2
    iget-object p2, p0, Lb3/o;->I:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2, v5}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object p2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f0500d8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {p2, v5}, Landroid/graphics/Paint;->setAlpha(I)V

    iget-object p2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v0, p0, Lb3/o;->A:F

    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object p2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    invoke-virtual {p0}, Lb3/o;->a()I

    move-result p2

    sub-int/2addr v3, p2

    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object p2

    const/4 v0, 0x1

    const-string v1, "win"

    invoke-virtual {p2, v1, v0}, Lcom/tencent/mmkv/MMKV;->a(Ljava/lang/String;Z)Z

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v0, 0x7f0f0071

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    int-to-float v0, v2

    int-to-float v1, v3

    iget-object v2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {p1, p2, v0, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    iget-object p2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v1, p0, Lb3/o;->x:F

    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    if-eqz p3, :cond_0

    const p3, 0x7f0f002e

    goto :goto_0

    :cond_0
    const p3, 0x7f0f002b

    :goto_0
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    iget p3, p0, Lb3/o;->F:I

    mul-int/lit8 p3, p3, 0x2

    add-int/2addr p3, v3

    invoke-virtual {p0}, Lb3/o;->a()I

    move-result v1

    mul-int/lit8 v1, v1, 0x2

    sub-int/2addr p3, v1

    int-to-float p3, p3

    iget-object v1, p0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {p1, p2, v0, p3, v1}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    goto :goto_1

    :cond_1
    iget-object p2, p0, Lb3/o;->J:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object p2, p0, Lb3/o;->J:Landroid/graphics/drawable/Drawable;

    .line 3
    invoke-virtual {p2, v6, v6, v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 4
    iget-object p2, p0, Lb3/o;->J:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2, v5}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object p2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v0, 0x7f0500d6

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p3

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {p2, v5}, Landroid/graphics/Paint;->setAlpha(I)V

    iget-object p2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    iget p3, p0, Lb3/o;->A:F

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object p2, p0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object p3, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f0f002d

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    int-to-float p3, v2

    invoke-virtual {p0}, Lb3/o;->a()I

    move-result v0

    sub-int/2addr v3, v0

    int-to-float v0, v3

    iget-object v1, p0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {p1, p2, p3, v0, v1}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    :goto_1
    return-void
.end method

.method public final c(Landroid/graphics/Canvas;Z)V
    .locals 6

    if-eqz p2, :cond_0

    iget-object p2, p0, Lb3/o;->I:Landroid/graphics/drawable/Drawable;

    goto :goto_0

    .line 1
    :cond_0
    iget-object p2, p0, Lb3/o;->H:Landroid/graphics/drawable/Drawable;

    .line 2
    :goto_0
    iget v0, p0, Lb3/o;->p:I

    iget v1, p0, Lb3/o;->n:I

    iget v2, p0, Lb3/o;->s:I

    add-int v3, v0, v2

    add-int/2addr v2, v1

    .line 3
    invoke-virtual {p2, v0, v1, v3, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v0, 0x7f070075

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    iget v0, p0, Lb3/o;->p:I

    iget v1, p0, Lb3/o;->G:I

    add-int v2, v0, v1

    iget v3, p0, Lb3/o;->n:I

    add-int v4, v3, v1

    iget v5, p0, Lb3/o;->s:I

    add-int/2addr v0, v5

    sub-int/2addr v0, v1

    add-int/2addr v3, v5

    sub-int/2addr v3, v1

    .line 5
    invoke-virtual {p2, v2, v4, v0, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public d()V
    .locals 2

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iput-wide v0, p0, Lb3/o;->v:J

    return-void
.end method

.method public e(Landroid/graphics/Canvas;)V
    .locals 9

    iget-object v0, p0, Lb3/o;->h:Landroid/graphics/Paint;

    const v1, -0x1ac6cb

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget v1, p0, Lb3/o;->s:I

    int-to-float v2, v1

    const/high16 v3, 0x40a00000    # 5.0f

    div-float v3, v2, v3

    iget v4, p0, Lb3/o;->r:I

    add-int/2addr v4, v1

    iget v6, p0, Lb3/o;->n:I

    div-int/lit8 v5, v1, 0x8

    sub-int/2addr v4, v5

    add-int/2addr v6, v5

    int-to-float v4, v4

    int-to-float v6, v6

    invoke-virtual {p1, v4, v6, v3, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    const/4 v2, -0x1

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    const/high16 v2, 0x40000000    # 2.0f

    mul-float v5, v3, v2

    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v2, p0, Lb3/o;->g:Lb3/n;

    iget v2, v2, Lb3/n;->x0:I

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Landroid/graphics/Paint;->ascent()F

    move-result v5

    invoke-virtual {v0}, Landroid/graphics/Paint;->descent()F

    move-result v7

    add-float/2addr v5, v7

    const/high16 v7, 0x40000000    # 2.0f

    div-float/2addr v5, v7

    sub-float v5, v6, v5

    invoke-virtual {p1, v2, v4, v5, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    return-void
.end method

.method public getCellCenterXY(II[F)V
    .locals 3

    iget v0, p0, Lb3/o;->j:I

    iget v1, p0, Lb3/o;->E:I

    add-int/2addr v0, v1

    iget v2, p0, Lb3/o;->B:I

    add-int/2addr v2, v1

    mul-int p2, v2, p2

    add-int/2addr v0, p2

    iget p2, p0, Lb3/o;->B:I

    div-int/lit8 p2, p2, 0x2

    add-int/2addr v0, p2

    int-to-float v0, v0

    const/4 p2, 0x0

    aput v0, p3, p2

    iget p2, p0, Lb3/o;->k:I

    add-int/2addr p2, v1

    mul-int/2addr v2, p1

    add-int/2addr p2, v2

    iget p1, p0, Lb3/o;->B:I

    div-int/lit8 p1, p1, 0x2

    add-int/2addr p2, p1

    int-to-float p1, p2

    const/4 p2, 0x1

    aput p1, p3, p2

    return-void
.end method

.method public findCellAt(FF)Lb3/e;
    .locals 8

    float-to-int v0, p1

    iget v1, p0, Lb3/o;->j:I

    iget v2, p0, Lb3/o;->E:I

    add-int/2addr v1, v2

    sub-int/2addr v0, v1

    if-ltz v0, :cond_0

    float-to-int p1, p2

    iget p2, p0, Lb3/o;->k:I

    add-int/2addr p2, v2

    sub-int/2addr p1, p2

    if-ltz p1, :cond_0

    iget p2, p0, Lb3/o;->B:I

    add-int v1, p2, v2

    div-int v3, v0, v1

    div-int v4, p1, v1

    const/4 v5, 0x4

    if-ge v3, v5, :cond_0

    if-ge v4, v5, :cond_0

    rem-int v0, v0, v1

    if-ge v0, p2, :cond_0

    rem-int p1, p1, v1

    if-ge p1, p2, :cond_0

    new-instance v0, Lb3/e;

    invoke-direct {v0, v4, v3}, Lb3/e;-><init>(II)V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lb3/o;->K:Landroid/graphics/Bitmap;

    iget-object v3, v0, Lb3/o;->h:Landroid/graphics/Paint;

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v4, v4, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    invoke-virtual {v0, v1}, Lb3/o;->e(Landroid/graphics/Canvas;)V

    invoke-direct {v0, v1}, Lb3/o;->drawDiyOverlay(Landroid/graphics/Canvas;)V

    .line 1
    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v3, v0, Lb3/o;->x:F

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    const-string v3, ""

    invoke-static {v3}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, v0, Lb3/o;->g:Lb3/n;

    iget-wide v5, v5, Lb3/n;->j:J

    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v2

    float-to-int v2, v2

    iget-object v4, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-static {v3}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v5, v0, Lb3/o;->g:Lb3/n;

    iget-wide v5, v5, Lb3/n;->i:J

    invoke-virtual {v3, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v3

    float-to-int v3, v3

    iget v4, v0, Lb3/o;->S:I

    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget v4, v0, Lb3/o;->F:I

    mul-int/lit8 v4, v4, 0x2

    add-int/2addr v4, v2

    iget v2, v0, Lb3/o;->T:I

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget v3, v0, Lb3/o;->F:I

    mul-int/lit8 v5, v3, 0x2

    add-int/2addr v5, v2

    div-int/lit8 v2, v4, 0x2

    div-int/lit8 v6, v5, 0x2

    iget v7, v0, Lb3/o;->l:I

    sub-int v4, v7, v4

    sub-int v3, v4, v3

    sub-int v5, v3, v5

    iget-object v8, v0, Lb3/o;->H:Landroid/graphics/drawable/Drawable;

    iget v9, v0, Lb3/o;->O:I

    iget v10, v0, Lb3/o;->R:I

    invoke-virtual {v8, v4, v9, v7, v10}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object v7, v0, Lb3/o;->H:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v7, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    iget-object v7, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v8, v0, Lb3/o;->w:F

    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v7, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const v9, 0x7f0500d7

    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getColor(I)I

    move-result v8

    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f0f0030

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v7

    add-int/2addr v4, v2

    int-to-float v2, v4

    iget v4, v0, Lb3/o;->P:I

    int-to-float v4, v4

    iget-object v8, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v1, v7, v2, v4, v8}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    iget-object v4, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v7, v0, Lb3/o;->x:F

    invoke-virtual {v4, v7}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v4, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f0500d8

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getColor(I)I

    move-result v7

    invoke-virtual {v4, v7}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v4, v0, Lb3/o;->g:Lb3/n;

    iget-wide v10, v4, Lb3/n;->j:J

    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v4

    iget v7, v0, Lb3/o;->Q:I

    int-to-float v7, v7

    iget-object v10, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v1, v4, v2, v7, v10}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    iget-object v2, v0, Lb3/o;->H:Landroid/graphics/drawable/Drawable;

    iget v4, v0, Lb3/o;->O:I

    iget v7, v0, Lb3/o;->R:I

    invoke-virtual {v2, v5, v4, v3, v7}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object v2, v0, Lb3/o;->H:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v3, v0, Lb3/o;->w:F

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3, v9}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0f006e

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    add-int/2addr v5, v6

    int-to-float v3, v5

    iget v4, v0, Lb3/o;->P:I

    int-to-float v4, v4

    iget-object v5, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v4, v0, Lb3/o;->x:F

    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getColor(I)I

    move-result v4

    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v2, v0, Lb3/o;->g:Lb3/n;

    iget-wide v4, v2, Lb3/n;->i:J

    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v2

    iget v4, v0, Lb3/o;->Q:I

    int-to-float v4, v4

    iget-object v5, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 2
    iget-object v2, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {v2}, Lb3/n;->g()Z

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_0

    iget-object v2, v0, Lb3/o;->g:Lb3/n;

    iget-object v2, v2, Lb3/n;->g:Lb3/b;

    invoke-virtual {v2}, Lb3/b;->b()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v0, v1, v3}, Lb3/o;->c(Landroid/graphics/Canvas;Z)V

    .line 3
    :cond_0
    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v3, v0, Lb3/o;->C:F

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    const/4 v2, 0x0

    :goto_0
    iget-object v3, v0, Lb3/o;->g:Lb3/n;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v3, 0x4

    const/4 v4, -0x1

    if-ge v2, v3, :cond_e

    const/4 v5, 0x0

    :goto_1
    iget-object v6, v0, Lb3/o;->g:Lb3/n;

    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-ge v5, v3, :cond_d

    iget v3, v0, Lb3/o;->j:I

    iget v6, v0, Lb3/o;->E:I

    add-int/2addr v3, v6

    iget v7, v0, Lb3/o;->B:I

    add-int v8, v7, v6

    mul-int v9, v8, v2

    add-int/2addr v9, v3

    add-int v3, v9, v7

    iget v10, v0, Lb3/o;->k:I

    add-int/2addr v10, v6

    mul-int v8, v8, v5

    add-int/2addr v8, v10

    add-int/2addr v7, v8

    iget-object v6, v0, Lb3/o;->g:Lb3/n;

    iget-object v6, v6, Lb3/n;->f:Landroidx/fragment/app/h0;

    .line 4
    invoke-virtual {v6, v2, v5}, Landroidx/fragment/app/h0;->o(II)Z

    move-result v10

    if-eqz v10, :cond_1

    iget-object v6, v6, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v6, [[Lb3/q;

    aget-object v6, v6, v2

    aget-object v6, v6, v5

    goto :goto_2

    :cond_1
    const/4 v6, 0x0

    :goto_2
    if-eqz v6, :cond_b

    .line 5
    iget v10, v6, Lb3/q;->c:I

    if-lez v10, :cond_a

    .line 6
    invoke-static {v10}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v10

    rsub-int/lit8 v10, v10, 0x1f

    .line 7
    iget-object v11, v0, Lb3/o;->g:Lb3/n;

    iget-object v11, v11, Lb3/n;->g:Lb3/b;

    .line 8
    iget-object v11, v11, Lb3/b;->b:[[Ljava/util/ArrayList;

    aget-object v11, v11, v2

    aget-object v11, v11, v5

    .line 9
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v12

    add-int/lit8 v12, v12, -0x1

    const/4 v13, 0x0

    :goto_3
    if-ltz v12, :cond_9

    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lb3/a;

    .line 10
    iget v15, v14, Lb3/a;->d:I

    if-ne v15, v4, :cond_2

    const/4 v13, 0x1

    :cond_2
    move/from16 v16, v5

    .line 11
    iget-wide v4, v14, Lb3/a;->g:J

    move/from16 v17, v12

    move/from16 v18, v13

    iget-wide v12, v14, Lb3/a;->f:J

    cmp-long v19, v4, v12

    if-ltz v19, :cond_3

    const/4 v4, 0x1

    goto :goto_4

    :cond_3
    const/4 v4, 0x0

    :goto_4
    if-nez v4, :cond_4

    move-object/from16 v19, v6

    move/from16 v13, v18

    move v6, v2

    move-object/from16 v18, v11

    move-object v2, v1

    goto/16 :goto_9

    :cond_4
    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, -0x1

    if-ne v15, v5, :cond_5

    .line 12
    invoke-virtual {v14}, Lb3/a;->a()D

    move-result-wide v12

    double-to-float v5, v12

    iget-object v12, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v13, v0, Lb3/o;->C:F

    mul-float v13, v13, v5

    invoke-virtual {v12, v13}, Landroid/graphics/Paint;->setTextSize(F)V

    iget v12, v0, Lb3/o;->B:I

    div-int/lit8 v12, v12, 0x2

    int-to-float v12, v12

    sub-float/2addr v4, v5

    mul-float v4, v4, v12

    iget-object v5, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    aget-object v5, v5, v10

    int-to-float v12, v9

    add-float/2addr v12, v4

    float-to-int v12, v12

    int-to-float v13, v8

    add-float/2addr v13, v4

    float-to-int v13, v13

    int-to-float v14, v3

    sub-float/2addr v14, v4

    float-to-int v14, v14

    int-to-float v15, v7

    sub-float/2addr v15, v4

    float-to-int v4, v15

    invoke-virtual {v5, v12, v13, v14, v4}, Landroid/graphics/drawable/BitmapDrawable;->setBounds(IIII)V

    iget-object v4, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    aget-object v4, v4, v10

    goto :goto_5

    :cond_5
    const/4 v5, 0x1

    if-ne v15, v5, :cond_6

    invoke-virtual {v14}, Lb3/a;->a()D

    move-result-wide v12

    const-wide/high16 v14, 0x3fd8000000000000L    # 0.375

    mul-double v14, v14, v12

    const-wide/high16 v18, 0x3ff0000000000000L    # 1.0

    add-double v14, v14, v18

    const-wide/high16 v18, -0x4020000000000000L    # -0.5

    mul-double v18, v18, v12

    mul-double v18, v18, v12

    const-wide/high16 v12, 0x4000000000000000L    # 2.0

    div-double v18, v18, v12

    add-double v12, v18, v14

    double-to-float v5, v12

    iget-object v12, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v13, v0, Lb3/o;->C:F

    mul-float v13, v13, v5

    invoke-virtual {v12, v13}, Landroid/graphics/Paint;->setTextSize(F)V

    iget v12, v0, Lb3/o;->B:I

    div-int/lit8 v12, v12, 0x2

    int-to-float v12, v12

    sub-float/2addr v4, v5

    mul-float v4, v4, v12

    iget-object v5, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    aget-object v5, v5, v10

    int-to-float v12, v9

    add-float/2addr v12, v4

    float-to-int v12, v12

    int-to-float v13, v8

    add-float/2addr v13, v4

    float-to-int v13, v13

    int-to-float v14, v3

    sub-float/2addr v14, v4

    float-to-int v14, v14

    int-to-float v15, v7

    sub-float/2addr v15, v4

    float-to-int v4, v15

    invoke-virtual {v5, v12, v13, v14, v4}, Landroid/graphics/drawable/BitmapDrawable;->setBounds(IIII)V

    iget-object v4, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    aget-object v4, v4, v10

    :goto_5
    invoke-virtual {v4, v1}, Landroid/graphics/drawable/BitmapDrawable;->draw(Landroid/graphics/Canvas;)V

    goto :goto_7

    :cond_6
    if-nez v15, :cond_8

    invoke-virtual {v14}, Lb3/a;->a()D

    move-result-wide v4

    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v12

    const/4 v13, 0x2

    if-lt v12, v13, :cond_7

    add-int/lit8 v12, v10, -0x1

    goto :goto_6

    :cond_7
    move v12, v10

    :goto_6
    iget-object v13, v14, Lb3/a;->c:[I

    const/4 v14, 0x0

    aget v14, v13, v14

    const/4 v15, 0x1

    aget v13, v13, v15

    .line 13
    iget v15, v6, Lb3/e;->a:I

    move-object/from16 v18, v11

    .line 14
    iget v11, v6, Lb3/e;->b:I

    sub-int/2addr v15, v14

    .line 15
    iget v14, v0, Lb3/o;->B:I

    move-object/from16 v19, v6

    iget v6, v0, Lb3/o;->E:I

    add-int/2addr v14, v6

    mul-int v15, v15, v14

    move v6, v2

    int-to-double v1, v15

    const-wide/high16 v20, 0x3ff0000000000000L    # 1.0

    sub-double v4, v4, v20

    mul-double v1, v1, v4

    mul-double v1, v1, v20

    double-to-int v1, v1

    sub-int/2addr v11, v13

    mul-int v11, v11, v14

    int-to-double v13, v11

    mul-double v13, v13, v4

    mul-double v13, v13, v20

    double-to-int v2, v13

    iget-object v4, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    aget-object v4, v4, v12

    add-int v5, v9, v1

    add-int v11, v8, v2

    add-int/2addr v1, v3

    add-int/2addr v2, v7

    invoke-virtual {v4, v5, v11, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;->setBounds(IIII)V

    iget-object v1, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    aget-object v1, v1, v12

    move-object/from16 v2, p1

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/BitmapDrawable;->draw(Landroid/graphics/Canvas;)V

    goto :goto_8

    :cond_8
    :goto_7
    move-object/from16 v19, v6

    move-object/from16 v18, v11

    move v6, v2

    move-object v2, v1

    :goto_8
    const/4 v1, 0x1

    const/4 v13, 0x1

    :goto_9
    add-int/lit8 v12, v17, -0x1

    const/4 v4, -0x1

    move-object v1, v2

    move v2, v6

    move/from16 v5, v16

    move-object/from16 v11, v18

    move-object/from16 v6, v19

    goto/16 :goto_3

    :cond_9
    move v6, v2

    move/from16 v16, v5

    move-object v2, v1

    if-nez v13, :cond_c

    iget-object v1, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    aget-object v1, v1, v10

    invoke-virtual {v1, v9, v8, v3, v7}, Landroid/graphics/drawable/BitmapDrawable;->setBounds(IIII)V

    iget-object v1, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    aget-object v1, v1, v10

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/BitmapDrawable;->draw(Landroid/graphics/Canvas;)V

    goto :goto_a

    .line 16
    :cond_a
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v1

    :cond_b
    move v6, v2

    move/from16 v16, v5

    move-object v2, v1

    :cond_c
    :goto_a
    add-int/lit8 v5, v16, 0x1

    const/4 v3, 0x4

    const/4 v4, -0x1

    move-object v1, v2

    move v2, v6

    goto/16 :goto_1

    :cond_d
    move v6, v2

    move-object v2, v1

    add-int/lit8 v1, v6, 0x1

    move-object/from16 v22, v2

    move v2, v1

    move-object/from16 v1, v22

    goto/16 :goto_0

    :cond_e
    move-object v2, v1

    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 17
    iget-object v1, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {v1}, Lb3/n;->g()Z

    move-result v1

    if-nez v1, :cond_14

    const/4 v1, 0x0

    .line 18
    iput-boolean v1, v0, Lb3/o;->i:Z

    iget-object v1, v0, Lb3/o;->g:Lb3/n;

    iget-object v1, v1, Lb3/n;->g:Lb3/b;

    iget-object v1, v1, Lb3/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_f
    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_10

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb3/a;

    .line 19
    iget v6, v5, Lb3/a;->d:I

    if-nez v6, :cond_f

    .line 20
    invoke-virtual {v5}, Lb3/a;->a()D

    move-result-wide v3

    goto :goto_b

    :cond_10
    iget-object v1, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {v1}, Lb3/n;->e()Z

    move-result v1

    if-eqz v1, :cond_12

    iget-object v1, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {v1}, Lb3/n;->b()Z

    move-result v1

    if-eqz v1, :cond_11

    const/4 v1, 0x1

    iput-boolean v1, v0, Lb3/o;->i:Z

    iget-object v1, v0, Lb3/o;->M:Landroid/graphics/drawable/BitmapDrawable;

    goto :goto_c

    :cond_11
    iget-object v1, v0, Lb3/o;->N:Landroid/graphics/drawable/BitmapDrawable;

    goto :goto_c

    :cond_12
    iget-object v1, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {v1}, Lb3/n;->d()Z

    move-result v1

    if-eqz v1, :cond_13

    iget-object v1, v0, Lb3/o;->L:Landroid/graphics/drawable/BitmapDrawable;

    goto :goto_c

    :cond_13
    const/4 v1, 0x0

    :goto_c
    if-eqz v1, :cond_14

    iget v5, v0, Lb3/o;->j:I

    iget v6, v0, Lb3/o;->k:I

    iget v7, v0, Lb3/o;->l:I

    iget v8, v0, Lb3/o;->m:I

    invoke-virtual {v1, v5, v6, v7, v8}, Landroid/graphics/drawable/BitmapDrawable;->setBounds(IIII)V

    const-wide v5, 0x406fe00000000000L    # 255.0

    mul-double v3, v3, v5

    double-to-int v3, v3

    invoke-virtual {v1, v3}, Landroid/graphics/drawable/BitmapDrawable;->setAlpha(I)V

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/BitmapDrawable;->draw(Landroid/graphics/Canvas;)V

    .line 21
    :cond_14
    iget-object v1, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {v1}, Lb3/n;->b()Z

    move-result v1

    if-nez v1, :cond_15

    .line 22
    iget-object v1, v0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    iget-object v1, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v3, v0, Lb3/o;->x:F

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v1, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f0500d6

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f0f0026

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    iget v3, v0, Lb3/o;->j:I

    int-to-float v3, v3

    iget v4, v0, Lb3/o;->n:I

    invoke-virtual/range {p0 .. p0}, Lb3/o;->a()I

    move-result v5

    mul-int/lit8 v5, v5, 0x2

    sub-int/2addr v4, v5

    int-to-float v4, v4

    iget-object v5, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v2, v1, v3, v4, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 23
    :cond_15
    iget-object v1, v0, Lb3/o;->g:Lb3/n;

    iget-object v1, v1, Lb3/n;->g:Lb3/b;

    invoke-virtual {v1}, Lb3/b;->b()Z

    move-result v1

    if-eqz v1, :cond_20

    iget v1, v0, Lb3/o;->j:I

    iget v2, v0, Lb3/o;->k:I

    iget v3, v0, Lb3/o;->l:I

    iget v4, v0, Lb3/o;->m:I

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/view/View;->invalidate(IIII)V

    .line 24
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    iget-object v3, v0, Lb3/o;->g:Lb3/n;

    iget-object v3, v3, Lb3/n;->g:Lb3/b;

    iget-wide v4, v0, Lb3/o;->v:J

    sub-long v4, v1, v4

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iget-object v7, v3, Lb3/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_16
    :goto_d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_18

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lb3/a;

    .line 26
    iget-wide v9, v8, Lb3/a;->g:J

    add-long/2addr v9, v4

    iput-wide v9, v8, Lb3/a;->g:J

    .line 27
    iget-wide v11, v8, Lb3/a;->e:J

    iget-wide v13, v8, Lb3/a;->f:J

    add-long/2addr v11, v13

    cmp-long v13, v11, v9

    if-gez v13, :cond_17

    const/4 v9, 0x1

    goto :goto_e

    :cond_17
    const/4 v9, 0x0

    :goto_e
    if-eqz v9, :cond_16

    .line 28
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v8, v3, Lb3/b;->c:I

    add-int/lit8 v8, v8, -0x1

    iput v8, v3, Lb3/b;->c:I

    goto :goto_d

    :cond_18
    iget-object v7, v3, Lb3/b;->b:[[Ljava/util/ArrayList;

    array-length v8, v7

    const/4 v9, 0x0

    :goto_f
    if-ge v9, v8, :cond_1d

    aget-object v10, v7, v9

    array-length v11, v10

    const/4 v12, 0x0

    :goto_10
    if-ge v12, v11, :cond_1c

    aget-object v13, v10, v12

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_11
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_1b

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lb3/a;

    move-object v15, v7

    move/from16 v16, v8

    .line 29
    iget-wide v7, v14, Lb3/a;->g:J

    add-long/2addr v7, v4

    iput-wide v7, v14, Lb3/a;->g:J

    move-wide/from16 v17, v4

    .line 30
    iget-wide v4, v14, Lb3/a;->e:J

    move-object/from16 p1, v10

    move/from16 v19, v11

    iget-wide v10, v14, Lb3/a;->f:J

    add-long/2addr v4, v10

    cmp-long v10, v4, v7

    if-gez v10, :cond_19

    const/4 v4, 0x1

    goto :goto_12

    :cond_19
    const/4 v4, 0x0

    :goto_12
    if-eqz v4, :cond_1a

    .line 31
    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v4, v3, Lb3/b;->c:I

    add-int/lit8 v4, v4, -0x1

    iput v4, v3, Lb3/b;->c:I

    :cond_1a
    move-object/from16 v10, p1

    move-object v7, v15

    move/from16 v8, v16

    move-wide/from16 v4, v17

    move/from16 v11, v19

    goto :goto_11

    :cond_1b
    move-wide/from16 v17, v4

    move-object v15, v7

    move/from16 v16, v8

    move-object/from16 p1, v10

    move/from16 v19, v11

    add-int/lit8 v12, v12, 0x1

    goto :goto_10

    :cond_1c
    move-wide/from16 v17, v4

    move-object v15, v7

    move/from16 v16, v8

    add-int/lit8 v9, v9, 0x1

    goto :goto_f

    :cond_1d
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_13
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb3/a;

    .line 32
    iget v6, v5, Lb3/e;->a:I

    const/4 v7, -0x1

    if-ne v6, v7, :cond_1e

    .line 33
    iget v8, v5, Lb3/e;->b:I

    if-ne v8, v7, :cond_1e

    .line 34
    iget-object v6, v3, Lb3/b;->a:Ljava/util/ArrayList;

    goto :goto_14

    :cond_1e
    iget-object v7, v3, Lb3/b;->b:[[Ljava/util/ArrayList;

    aget-object v6, v7, v6

    .line 35
    iget v7, v5, Lb3/e;->b:I

    .line 36
    aget-object v6, v6, v7

    :goto_14
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_13

    .line 37
    :cond_1f
    iput-wide v1, v0, Lb3/o;->v:J

    goto :goto_15

    .line 38
    :cond_20
    iget-object v1, v0, Lb3/o;->g:Lb3/n;

    invoke-virtual {v1}, Lb3/n;->g()Z

    move-result v1

    if-nez v1, :cond_21

    iget-boolean v1, v0, Lb3/o;->t:Z

    if-eqz v1, :cond_21

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lb3/o;->t:Z

    :cond_21
    :goto_15
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    invoke-super/range {p0 .. p4}, Landroid/view/View;->onSizeChanged(IIII)V

    const/4 v3, 0x0

    iput-boolean v3, v0, Lb3/o;->V:Z

    .line 1
    iget-object v3, v0, Lb3/o;->g:Lb3/n;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    div-int/lit8 v3, v1, 0x5

    iget-object v4, v0, Lb3/o;->g:Lb3/n;

    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    div-int/lit8 v4, v2, 0x7

    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    move-result v3

    iput v3, v0, Lb3/o;->B:I

    div-int/lit8 v4, v3, 0x7

    iput v4, v0, Lb3/o;->E:I

    div-int/lit8 v4, v1, 0x2

    div-int/lit8 v5, v2, 0x2

    div-int/lit8 v3, v3, 0x2

    add-int/2addr v5, v3

    iput v3, v0, Lb3/o;->s:I

    iget-object v3, v0, Lb3/o;->g:Lb3/n;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v0, Lb3/o;->g:Lb3/n;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    int-to-double v3, v4

    iget v6, v0, Lb3/o;->B:I

    iget v7, v0, Lb3/o;->E:I

    add-int v8, v6, v7

    int-to-double v8, v8

    const-wide/high16 v10, 0x4000000000000000L    # 2.0

    mul-double v8, v8, v10

    sub-double v12, v3, v8

    div-int/lit8 v7, v7, 0x2

    int-to-double v14, v7

    sub-double/2addr v12, v14

    double-to-int v7, v12

    iput v7, v0, Lb3/o;->j:I

    add-double/2addr v3, v8

    add-double/2addr v3, v14

    double-to-int v3, v3

    iput v3, v0, Lb3/o;->l:I

    int-to-double v4, v5

    sub-double v12, v4, v8

    sub-double/2addr v12, v14

    double-to-int v12, v12

    iput v12, v0, Lb3/o;->k:I

    add-double/2addr v8, v4

    add-double/2addr v8, v14

    double-to-int v4, v8

    iput v4, v0, Lb3/o;->m:I

    sub-int/2addr v3, v7

    int-to-float v3, v3

    iget-object v4, v0, Lb3/o;->h:Landroid/graphics/Paint;

    int-to-float v5, v6

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setTextSize(F)V

    iget v4, v0, Lb3/o;->B:I

    mul-int v5, v4, v4

    int-to-float v5, v5

    int-to-float v4, v4

    iget-object v6, v0, Lb3/o;->h:Landroid/graphics/Paint;

    const-string v7, "0000"

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v6

    invoke-static {v4, v6}, Ljava/lang/Math;->max(FF)F

    move-result v4

    div-float/2addr v5, v4

    iput v5, v0, Lb3/o;->C:F

    iget-object v4, v0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object v5, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    iget-object v4, v0, Lb3/o;->h:Landroid/graphics/Paint;

    const/high16 v5, 0x447a0000    # 1000.0f

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v4, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f0f0032

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v4

    div-float v4, v3, v4

    mul-float v4, v4, v5

    iget v6, v0, Lb3/o;->C:F

    const/high16 v8, 0x3fc00000    # 1.5f

    div-float/2addr v6, v8

    invoke-static {v4, v6}, Ljava/lang/Math;->min(FF)F

    move-result v4

    iput v4, v0, Lb3/o;->z:F

    iget v4, v0, Lb3/o;->E:I

    mul-int/lit8 v4, v4, 0x2

    int-to-float v4, v4

    sub-float v4, v3, v4

    iget-object v6, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const v9, 0x7f0f002d

    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v6

    div-float/2addr v4, v6

    mul-float v4, v4, v5

    iget v6, v0, Lb3/o;->C:F

    const/high16 v8, 0x40000000    # 2.0f

    mul-float v6, v6, v8

    invoke-static {v4, v6}, Ljava/lang/Math;->min(FF)F

    move-result v4

    iget v6, v0, Lb3/o;->E:I

    mul-int/lit8 v6, v6, 0x2

    int-to-float v6, v6

    sub-float/2addr v3, v6

    iget-object v6, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    const v12, 0x7f0f0071

    invoke-virtual {v9, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v9}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v6

    div-float/2addr v3, v6

    mul-float v3, v3, v5

    invoke-static {v4, v3}, Ljava/lang/Math;->min(FF)F

    move-result v3

    iput v3, v0, Lb3/o;->A:F

    iget-object v3, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v4, v0, Lb3/o;->B:I

    int-to-float v4, v4

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    iget v3, v0, Lb3/o;->C:F

    iput v3, v0, Lb3/o;->D:F

    const/high16 v4, 0x40400000    # 3.0f

    div-float v4, v3, v4

    iput v4, v0, Lb3/o;->w:F

    float-to-double v5, v3

    const-wide/high16 v12, 0x3ff8000000000000L    # 1.5

    div-double/2addr v5, v12

    double-to-int v5, v5

    int-to-float v5, v5

    iput v5, v0, Lb3/o;->x:F

    mul-float v5, v3, v8

    iput v5, v0, Lb3/o;->y:F

    float-to-int v5, v4

    iput v5, v0, Lb3/o;->F:I

    const/high16 v5, 0x40a00000    # 5.0f

    div-float/2addr v3, v5

    float-to-int v3, v3

    iput v3, v0, Lb3/o;->G:I

    iget-object v3, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual/range {p0 .. p0}, Lb3/o;->a()I

    move-result v3

    iget v4, v0, Lb3/o;->k:I

    int-to-double v4, v4

    iget v6, v0, Lb3/o;->B:I

    int-to-double v14, v6

    mul-double v14, v14, v12

    sub-double/2addr v4, v14

    double-to-int v4, v4

    iput v4, v0, Lb3/o;->O:I

    iget v5, v0, Lb3/o;->F:I

    add-int/2addr v4, v5

    int-to-float v4, v4

    iget v6, v0, Lb3/o;->w:F

    div-float/2addr v6, v8

    add-float/2addr v4, v6

    int-to-float v3, v3

    sub-float/2addr v4, v3

    float-to-int v3, v4

    iput v3, v0, Lb3/o;->P:I

    add-int/2addr v3, v5

    int-to-float v3, v3

    add-float/2addr v6, v3

    iget v3, v0, Lb3/o;->x:F

    div-float/2addr v3, v8

    add-float/2addr v3, v6

    float-to-int v3, v3

    iput v3, v0, Lb3/o;->Q:I

    iget-object v3, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v5, 0x7f0f0030

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v3

    float-to-int v3, v3

    iput v3, v0, Lb3/o;->S:I

    iget-object v3, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v5, 0x7f0f006e

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v3

    float-to-int v3, v3

    iput v3, v0, Lb3/o;->T:I

    iget-object v3, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v4, v0, Lb3/o;->x:F

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual/range {p0 .. p0}, Lb3/o;->a()I

    move-result v3

    iget v4, v0, Lb3/o;->Q:I

    add-int/2addr v4, v3

    int-to-float v3, v4

    iget v4, v0, Lb3/o;->x:F

    div-float/2addr v4, v8

    add-float/2addr v4, v3

    iget v3, v0, Lb3/o;->F:I

    int-to-float v3, v3

    add-float/2addr v4, v3

    float-to-int v3, v4

    iput v3, v0, Lb3/o;->R:I

    iget v4, v0, Lb3/o;->k:I

    add-int/2addr v4, v3

    div-int/lit8 v4, v4, 0x2

    iget v3, v0, Lb3/o;->s:I

    div-int/lit8 v5, v3, 0x2

    sub-int/2addr v4, v5

    iput v4, v0, Lb3/o;->n:I

    iget v4, v0, Lb3/o;->l:I

    sub-int/2addr v4, v3

    iput v4, v0, Lb3/o;->o:I

    iput v4, v0, Lb3/o;->p:I

    int-to-double v8, v3

    const-wide v12, 0x3ff199999999999aL    # 1.1

    mul-double v8, v8, v12

    iget v3, v0, Lb3/o;->G:I

    int-to-double v12, v3

    iget v3, v0, Lb3/o;->p:I

    int-to-double v3, v3

    sub-double/2addr v3, v8

    sub-double/2addr v3, v12

    double-to-int v3, v3

    iput v3, v0, Lb3/o;->r:I

    iget v3, v0, Lb3/o;->r:I

    int-to-double v3, v3

    sub-double/2addr v3, v8

    sub-double/2addr v3, v12

    double-to-int v3, v3

    iput v3, v0, Lb3/o;->q:I

    invoke-direct/range {p0 .. p0}, Lb3/o;->layoutOverlayControls()V

    invoke-virtual/range {p0 .. p0}, Lb3/o;->d()V

    .line 2
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-direct/range {p0 .. p0}, Lb3/o;->getCellRectangleIds()[I

    move-result-object v4

    iget-object v5, v0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object v6, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    const/4 v5, 0x1

    const/4 v6, 0x1

    :goto_0
    iget-object v8, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    array-length v8, v8

    const v9, 0x7f0500d6

    const/4 v12, 0x0

    if-ge v6, v8, :cond_1

    int-to-double v13, v6

    invoke-static {v10, v11, v13, v14}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v13

    double-to-int v8, v13

    iget-object v13, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v14, v0, Lb3/o;->D:F

    invoke-virtual {v13, v14}, Landroid/graphics/Paint;->setTextSize(F)V

    iget v13, v0, Lb3/o;->D:F

    iget v14, v0, Lb3/o;->B:I

    int-to-float v14, v14

    mul-float v13, v13, v14

    const v15, 0x3f666666    # 0.9f

    mul-float v13, v13, v15

    mul-float v14, v14, v15

    iget-object v15, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v15, v10}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v10

    invoke-static {v14, v10}, Ljava/lang/Math;->max(FF)F

    move-result v10

    div-float/2addr v13, v10

    iget-object v10, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v10, v13}, Landroid/graphics/Paint;->setTextSize(F)V

    iget v10, v0, Lb3/o;->B:I

    sget-object v11, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v10, v10, v11}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v10

    new-instance v11, Landroid/graphics/Canvas;

    invoke-direct {v11, v10}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    aget v13, v4, v6

    invoke-virtual {v3, v13}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v13

    iget v14, v0, Lb3/o;->B:I

    .line 3
    invoke-virtual {v13, v12, v12, v14, v14}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v13, v11}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 4
    invoke-virtual/range {p0 .. p0}, Lb3/o;->a()I

    move-result v12

    const/16 v13, 0x8

    if-lt v8, v13, :cond_0

    iget-object v9, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    const v14, 0x7f0500d8

    move-object v14, v13

    move-object v13, v9

    const v9, 0x7f0500d8

    goto :goto_1

    :cond_0
    iget-object v13, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v14

    :goto_1
    invoke-virtual {v14, v9}, Landroid/content/res/Resources;->getColor(I)I

    move-result v9

    invoke-virtual {v13, v9}, Landroid/graphics/Paint;->setColor(I)V

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, ""

    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    iget v9, v0, Lb3/o;->B:I

    div-int/lit8 v9, v9, 0x2

    int-to-float v13, v9

    sub-int/2addr v9, v12

    int-to-float v9, v9

    iget-object v12, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v11, v8, v13, v9, v12}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 5
    iget-object v8, v0, Lb3/o;->f:[Landroid/graphics/drawable/BitmapDrawable;

    new-instance v9, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v9, v3, v10}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    aput-object v9, v8, v6

    add-int/lit8 v6, v6, 0x1

    const-wide/high16 v10, 0x4000000000000000L    # 2.0

    goto/16 :goto_0

    .line 6
    :cond_1
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, v0, Lb3/o;->K:Landroid/graphics/Bitmap;

    new-instance v1, Landroid/graphics/Canvas;

    iget-object v2, v0, Lb3/o;->K:Landroid/graphics/Bitmap;

    invoke-direct {v1, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 7
    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v3, v0, Lb3/o;->y:F

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3, v9}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    invoke-virtual/range {p0 .. p0}, Lb3/o;->a()I

    move-result v2

    mul-int/lit8 v2, v2, 0x2

    iget v3, v0, Lb3/o;->O:I

    sub-int/2addr v3, v2

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v4, 0x7f0f002c

    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    iget v4, v0, Lb3/o;->j:I

    int-to-float v4, v4

    int-to-float v3, v3

    iget-object v6, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v1, v2, v4, v3, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 8
    invoke-virtual {v0, v1, v12}, Lb3/o;->c(Landroid/graphics/Canvas;Z)V

    .line 9
    iget-object v2, v0, Lb3/o;->H:Landroid/graphics/drawable/Drawable;

    iget v3, v0, Lb3/o;->r:I

    iget v4, v0, Lb3/o;->n:I

    iget v6, v0, Lb3/o;->s:I

    add-int v8, v3, v6

    add-int/2addr v6, v4

    .line 10
    invoke-virtual {v2, v3, v4, v8, v6}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 11
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f070076

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    iget v3, v0, Lb3/o;->r:I

    iget v4, v0, Lb3/o;->G:I

    add-int v6, v3, v4

    iget v8, v0, Lb3/o;->n:I

    add-int v9, v8, v4

    iget v10, v0, Lb3/o;->s:I

    add-int/2addr v3, v10

    sub-int/2addr v3, v4

    add-int/2addr v8, v10

    sub-int/2addr v8, v4

    .line 12
    invoke-virtual {v2, v6, v9, v3, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 13
    iget-object v2, v0, Lb3/o;->H:Landroid/graphics/drawable/Drawable;

    iget v3, v0, Lb3/o;->q:I

    iget v4, v0, Lb3/o;->n:I

    iget v6, v0, Lb3/o;->s:I

    add-int v8, v3, v6

    add-int/2addr v6, v4

    .line 14
    invoke-virtual {v2, v3, v4, v8, v6}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 15
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f070084

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    iget v3, v0, Lb3/o;->q:I

    iget v4, v0, Lb3/o;->G:I

    add-int v6, v3, v4

    iget v8, v0, Lb3/o;->n:I

    add-int v9, v8, v4

    iget v10, v0, Lb3/o;->s:I

    add-int/2addr v3, v10

    sub-int/2addr v3, v4

    add-int/2addr v8, v10

    sub-int/2addr v8, v4

    .line 16
    invoke-virtual {v2, v6, v9, v3, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 21
    iget-object v2, v0, Lb3/o;->H:Landroid/graphics/drawable/Drawable;

    iget v3, v0, Lb3/o;->j:I

    iget v4, v0, Lb3/o;->k:I

    iget v6, v0, Lb3/o;->l:I

    iget v8, v0, Lb3/o;->m:I

    .line 22
    invoke-virtual {v2, v3, v4, v6, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 23
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f070060

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    const/4 v3, 0x0

    :goto_2
    iget-object v4, v0, Lb3/o;->g:Lb3/n;

    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v4, 0x4

    if-ge v3, v4, :cond_3

    const/4 v6, 0x0

    :goto_3
    iget-object v8, v0, Lb3/o;->g:Lb3/n;

    invoke-static {v8}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-ge v6, v4, :cond_2

    iget v8, v0, Lb3/o;->j:I

    iget v9, v0, Lb3/o;->E:I

    add-int/2addr v8, v9

    iget v10, v0, Lb3/o;->B:I

    add-int v11, v10, v9

    mul-int v13, v11, v3

    add-int/2addr v13, v8

    add-int v8, v13, v10

    iget v14, v0, Lb3/o;->k:I

    add-int/2addr v14, v9

    mul-int v11, v11, v6

    add-int/2addr v11, v14

    add-int/2addr v10, v11

    .line 24
    invoke-virtual {v2, v13, v11, v8, v10}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    .line 25
    :cond_3
    iget-boolean v2, v0, Lb3/o;->u:Z

    if-eqz v2, :cond_4

    .line 26
    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    iget v3, v0, Lb3/o;->z:F

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v2, v0, Lb3/o;->h:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    invoke-virtual/range {p0 .. p0}, Lb3/o;->a()I

    move-result v2

    mul-int/lit8 v2, v2, 0x2

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    iget v4, v0, Lb3/o;->j:I

    int-to-float v4, v4

    iget v6, v0, Lb3/o;->m:I

    sub-int/2addr v6, v2

    iget v2, v0, Lb3/o;->F:I

    add-int/2addr v6, v2

    int-to-float v2, v6

    iget-object v6, v0, Lb3/o;->h:Landroid/graphics/Paint;

    invoke-virtual {v1, v3, v4, v2, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 27
    :cond_4
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    iget v2, v0, Lb3/o;->l:I

    iget v3, v0, Lb3/o;->j:I

    sub-int/2addr v2, v3

    iget v3, v0, Lb3/o;->m:I

    iget v4, v0, Lb3/o;->k:I

    sub-int/2addr v3, v4

    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v2, v3, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    new-instance v3, Landroid/graphics/Canvas;

    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v3, v5, v5}, Lb3/o;->b(Landroid/graphics/Canvas;ZZ)V

    new-instance v3, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v3, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    iput-object v3, v0, Lb3/o;->M:Landroid/graphics/drawable/BitmapDrawable;

    iget v2, v0, Lb3/o;->l:I

    iget v3, v0, Lb3/o;->j:I

    sub-int/2addr v2, v3

    iget v3, v0, Lb3/o;->m:I

    iget v4, v0, Lb3/o;->k:I

    sub-int/2addr v3, v4

    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v2, v3, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    new-instance v3, Landroid/graphics/Canvas;

    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v3, v5, v12}, Lb3/o;->b(Landroid/graphics/Canvas;ZZ)V

    new-instance v3, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v3, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    iput-object v3, v0, Lb3/o;->N:Landroid/graphics/drawable/BitmapDrawable;

    iget v2, v0, Lb3/o;->l:I

    iget v3, v0, Lb3/o;->j:I

    sub-int/2addr v2, v3

    iget v3, v0, Lb3/o;->m:I

    iget v4, v0, Lb3/o;->k:I

    sub-int/2addr v3, v4

    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v2, v3, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    new-instance v3, Landroid/graphics/Canvas;

    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v3, v12, v12}, Lb3/o;->b(Landroid/graphics/Canvas;ZZ)V

    new-instance v3, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v3, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    iput-object v3, v0, Lb3/o;->L:Landroid/graphics/drawable/BitmapDrawable;

    return-void
.end method
