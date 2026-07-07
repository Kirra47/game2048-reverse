.class public Lcom/magicalstory/game2048/a$a;
.super Ljava/lang/Thread;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/magicalstory/game2048/a;->b(Lx3/d;Lx3/y;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lcom/magicalstory/game2048/a;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/a;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/magicalstory/game2048/a$a;->g:Lcom/magicalstory/game2048/a;

    iput-object p2, p0, Lcom/magicalstory/game2048/a$a;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    invoke-super {p0}, Ljava/lang/Thread;->run()V

    iget-object v0, p0, Lcom/magicalstory/game2048/a$a;->g:Lcom/magicalstory/game2048/a;

    iget-object v0, v0, Lcom/magicalstory/game2048/a;->b:Lcom/magicalstory/game2048/MainActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    :try_start_0
    iget-object v1, p0, Lcom/magicalstory/game2048/a$a;->g:Lcom/magicalstory/game2048/a;

    iget-object v1, v1, Lcom/magicalstory/game2048/a;->b:Lcom/magicalstory/game2048/MainActivity;

    invoke-virtual {v1}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Landroid/content/pm/PackageManager$NameNotFoundException;->printStackTrace()V

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/magicalstory/game2048/a$a;->f:Ljava/lang/String;

    const-string v2, "<Build>"

    invoke-static {v1, v2, v2}, Lv2/e;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/magicalstory/game2048/a$a;->f:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v1, "0"

    :cond_0
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Landroid/content/pm/PackageInfo;

    iget v0, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    if-le v1, v0, :cond_1

    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v0, v2, v3}, Lcom/tencent/mmkv/MMKV;->a(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/magicalstory/game2048/a$a;->g:Lcom/magicalstory/game2048/a;

    iget-object v0, v0, Lcom/magicalstory/game2048/a;->a:Landroid/os/Handler;

    iget-object v2, p0, Lcom/magicalstory/game2048/a$a;->f:Ljava/lang/String;

    new-instance v3, Lb3/m;

    invoke-direct {v3, p0, v2, v1}, Lb3/m;-><init>(Lcom/magicalstory/game2048/a$a;Ljava/lang/String;I)V

    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method
