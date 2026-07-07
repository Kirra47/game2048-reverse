.class public Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;
.super Landroid/view/View;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/magicalstory/game2048/HealthSignInStarAnimView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public f:I

.field public g:I

.field public h:I

.field public i:Landroid/graphics/Paint;

.field public j:[Landroid/graphics/PointF;

.field public k:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;Landroid/content/Context;)V
    .locals 7

    const/4 p1, 0x0

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p2, v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 p2, 0x1e

    iput p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->f:I

    iput p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->g:I

    const/16 p2, 0xa

    iput p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    iput-object v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->i:Landroid/graphics/Paint;

    iput-object v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->j:[Landroid/graphics/PointF;

    iput-object v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->k:[Ljava/lang/String;

    const-string v1, "#ef56c3"

    const-string v2, "#fffd6d"

    const-string v3, "#e7efff"

    const-string v4, "#8c9ae4"

    const-string v5, "#98e9f4"

    const-string v6, "#7697ff"

    .line 2
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->k:[Ljava/lang/String;

    const/4 p2, 0x4

    new-array p2, p2, [Landroid/graphics/PointF;

    iput-object p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->j:[Landroid/graphics/PointF;

    new-instance v0, Landroid/graphics/PointF;

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    int-to-float v1, v1

    new-instance v2, Ljava/util/Random;

    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    iget v3, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->g:I

    iget v4, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    sub-int/2addr v3, v4

    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    move-result v2

    int-to-float v2, v2

    invoke-direct {v0, v1, v2}, Landroid/graphics/PointF;-><init>(FF)V

    aput-object v0, p2, p1

    iget-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->j:[Landroid/graphics/PointF;

    new-instance p2, Landroid/graphics/PointF;

    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    iget v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->f:I

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    sub-int/2addr v1, v2

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    iget v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    add-int/2addr v0, v1

    int-to-float v0, v0

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    int-to-float v1, v1

    invoke-direct {p2, v0, v1}, Landroid/graphics/PointF;-><init>(FF)V

    const/4 v0, 0x1

    aput-object p2, p1, v0

    iget-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->j:[Landroid/graphics/PointF;

    new-instance p2, Landroid/graphics/PointF;

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->f:I

    iget v3, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    sub-int/2addr v2, v3

    add-int/2addr v2, v1

    int-to-float v1, v2

    new-instance v2, Ljava/util/Random;

    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    iget v3, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->g:I

    iget v4, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    sub-int/2addr v3, v4

    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    move-result v2

    iget v3, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    add-int/2addr v2, v3

    int-to-float v2, v2

    invoke-direct {p2, v1, v2}, Landroid/graphics/PointF;-><init>(FF)V

    const/4 v1, 0x2

    aput-object p2, p1, v1

    iget-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->j:[Landroid/graphics/PointF;

    new-instance p2, Landroid/graphics/PointF;

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->f:I

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    iget v2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    sub-int/2addr v1, v2

    int-to-float v1, v1

    new-instance v2, Ljava/util/Random;

    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    iget v3, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    move-result v2

    iget v3, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->g:I

    iget v4, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->h:I

    sub-int/2addr v3, v4

    add-int/2addr v3, v2

    int-to-float v2, v3

    invoke-direct {p2, v1, v2}, Landroid/graphics/PointF;-><init>(FF)V

    const/4 v1, 0x3

    aput-object p2, p1, v1

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->i:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setDither(Z)V

    iget-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->i:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->i:Landroid/graphics/Paint;

    iget-object p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->k:[Ljava/lang/String;

    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->k:[Ljava/lang/String;

    array-length v1, v1

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    aget-object p2, p2, v0

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->i:Landroid/graphics/Paint;

    sget-object p2, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    return-void
.end method


# virtual methods
.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->j:[Landroid/graphics/PointF;

    const/4 v2, 0x0

    aget-object v3, v1, v2

    iget v3, v3, Landroid/graphics/PointF;->x:F

    aget-object v1, v1, v2

    iget v1, v1, Landroid/graphics/PointF;->y:F

    invoke-virtual {v0, v3, v1}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->j:[Landroid/graphics/PointF;

    const/4 v2, 0x1

    aget-object v3, v1, v2

    iget v3, v3, Landroid/graphics/PointF;->x:F

    aget-object v1, v1, v2

    iget v1, v1, Landroid/graphics/PointF;->y:F

    invoke-virtual {v0, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->j:[Landroid/graphics/PointF;

    const/4 v2, 0x2

    aget-object v3, v1, v2

    iget v3, v3, Landroid/graphics/PointF;->x:F

    aget-object v1, v1, v2

    iget v1, v1, Landroid/graphics/PointF;->y:F

    invoke-virtual {v0, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->j:[Landroid/graphics/PointF;

    const/4 v2, 0x3

    aget-object v3, v1, v2

    iget v3, v3, Landroid/graphics/PointF;->x:F

    aget-object v1, v1, v2

    iget v1, v1, Landroid/graphics/PointF;->y:F

    invoke-virtual {v0, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->i:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method

.method public onMeasure(II)V
    .locals 0

    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    iget p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->f:I

    iget p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$c;->g:I

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method
