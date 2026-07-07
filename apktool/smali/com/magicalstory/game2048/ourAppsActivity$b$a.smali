.class public Lcom/magicalstory/game2048/ourAppsActivity$b$a;
.super Ljava/lang/Thread;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/magicalstory/game2048/ourAppsActivity$b;->b(Lx3/d;Lx3/y;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lcom/magicalstory/game2048/ourAppsActivity$b;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/ourAppsActivity$b;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    iput-object p2, p0, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 17

    move-object/from16 v1, p0

    invoke-super/range {p0 .. p0}, Ljava/lang/Thread;->run()V

    iget-object v0, v1, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->f:Ljava/lang/String;

    const-string v2, "<\u5206\u5272\u7ebf>"

    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_0
    const/4 v6, 0x1

    if-ge v5, v3, :cond_5

    aget-object v0, v2, v5

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_0

    goto/16 :goto_4

    :cond_0
    const-string v7, "<name>"

    invoke-static {v0, v7, v7}, Lv2/e;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    iget-object v7, v1, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    iget-object v7, v7, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v7, v7, Lcom/magicalstory/game2048/ourAppsActivity;->v:Ljava/lang/String;

    invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    goto :goto_4

    :cond_1
    const-string v7, "<icon>"

    invoke-static {v0, v7, v7}, Lv2/e;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v7, "<color>"

    invoke-static {v0, v7, v7}, Lv2/e;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "<url>"

    invoke-static {v0, v8, v8}, Lv2/e;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const-string v8, "<introduction>"

    invoke-static {v0, v8, v8}, Lv2/e;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "|"

    const-string v11, "\n"

    invoke-virtual {v8, v9, v11}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v11

    const-string v8, "<packetName>"

    invoke-static {v0, v8, v8}, Lv2/e;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    new-instance v12, Lcom/magicalstory/game2048/ourAppsActivity$d;

    iget-object v0, v1, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    iget-object v9, v0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v7

    iget-object v0, v1, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    if-eqz v15, :cond_4

    .line 1
    invoke-virtual {v15}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_2

    goto :goto_2

    :cond_2
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {v0, v15, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    const/4 v8, 0x0

    invoke-virtual {v0}, Landroid/content/pm/PackageManager$NameNotFoundException;->printStackTrace()V

    move-object v0, v8

    :goto_1
    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    const/16 v16, 0x1

    goto :goto_3

    :cond_4
    :goto_2
    const/16 v16, 0x0

    :goto_3
    move-object v8, v12

    move-object v6, v12

    move v12, v7

    .line 2
    invoke-direct/range {v8 .. v16}, Lcom/magicalstory/game2048/ourAppsActivity$d;-><init>(Lcom/magicalstory/game2048/ourAppsActivity;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    iget-object v0, v1, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity;->u:Ljava/util/ArrayList;

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_4
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_0

    :cond_5
    iget-object v0, v1, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity;->x:Landroid/os/Handler;

    new-instance v2, Lb3/j;

    invoke-direct {v2, v1, v6}, Lb3/j;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
