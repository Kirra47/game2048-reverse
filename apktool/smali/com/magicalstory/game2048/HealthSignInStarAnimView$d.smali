.class public Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/animation/TypeEvaluator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/magicalstory/game2048/HealthSignInStarAnimView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/animation/TypeEvaluator<",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Landroid/graphics/PointF;

.field public b:Landroid/graphics/PointF;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;Landroid/graphics/PointF;Landroid/graphics/PointF;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;->a:Landroid/graphics/PointF;

    iput-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;->b:Landroid/graphics/PointF;

    iput-object p2, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;->a:Landroid/graphics/PointF;

    iput-object p3, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;->b:Landroid/graphics/PointF;

    return-void
.end method


# virtual methods
.method public evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p2, Landroid/graphics/PointF;

    check-cast p3, Landroid/graphics/PointF;

    .line 1
    new-instance v0, Landroid/graphics/PointF;

    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    iget v1, p2, Landroid/graphics/PointF;->x:F

    const/high16 v2, 0x3f800000    # 1.0f

    sub-float/2addr v2, p1

    mul-float v3, v2, v2

    mul-float v4, v3, v2

    mul-float v1, v1, v4

    iget-object v5, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;->a:Landroid/graphics/PointF;

    iget v6, v5, Landroid/graphics/PointF;->x:F

    const/high16 v7, 0x40400000    # 3.0f

    mul-float v6, v6, v7

    mul-float v6, v6, p1

    mul-float v6, v6, v3

    add-float/2addr v6, v1

    iget-object v1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$d;->b:Landroid/graphics/PointF;

    iget v8, v1, Landroid/graphics/PointF;->x:F

    mul-float v8, v8, v7

    mul-float v9, p1, p1

    mul-float v8, v8, v9

    mul-float v8, v8, v2

    add-float/2addr v8, v6

    iget v6, p3, Landroid/graphics/PointF;->x:F

    mul-float v10, v9, p1

    mul-float v6, v6, v10

    add-float/2addr v6, v8

    iput v6, v0, Landroid/graphics/PointF;->x:F

    iget p2, p2, Landroid/graphics/PointF;->y:F

    mul-float p2, p2, v4

    iget v4, v5, Landroid/graphics/PointF;->y:F

    mul-float v4, v4, v7

    mul-float v4, v4, p1

    mul-float v4, v4, v3

    add-float/2addr v4, p2

    iget p1, v1, Landroid/graphics/PointF;->y:F

    mul-float p1, p1, v7

    mul-float p1, p1, v9

    mul-float p1, p1, v2

    add-float/2addr p1, v4

    iget p2, p3, Landroid/graphics/PointF;->y:F

    mul-float p2, p2, v10

    add-float/2addr p2, p1

    iput p2, v0, Landroid/graphics/PointF;->y:F

    return-object v0
.end method
