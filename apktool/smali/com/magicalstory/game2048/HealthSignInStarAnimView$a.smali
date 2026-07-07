.class public Lcom/magicalstory/game2048/HealthSignInStarAnimView$a;
.super Ljava/lang/Thread;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/magicalstory/game2048/HealthSignInStarAnimView;->d()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic f:Lcom/magicalstory/game2048/HealthSignInStarAnimView;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/HealthSignInStarAnimView;)V
    .locals 0

    iput-object p1, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$a;->f:Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    invoke-super {p0}, Ljava/lang/Thread;->run()V

    :goto_0
    iget-object v0, p0, Lcom/magicalstory/game2048/HealthSignInStarAnimView$a;->f:Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    iget-boolean v1, v0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->o:Z

    if-eqz v1, :cond_0

    .line 1
    iget-object v1, v0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->n:Landroid/os/Handler;

    .line 2
    iget-object v0, v0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->p:Ljava/lang/Runnable;

    .line 3
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    const-wide/16 v0, 0x32

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/InterruptedException;->printStackTrace()V

    goto :goto_0

    :cond_0
    return-void
.end method
