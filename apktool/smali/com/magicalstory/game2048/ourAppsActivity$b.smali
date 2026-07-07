.class public Lcom/magicalstory/game2048/ourAppsActivity$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lcom/magicalstory/game2048/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/magicalstory/game2048/ourAppsActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/magicalstory/game2048/ourAppsActivity;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/ourAppsActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lx3/d;Ljava/io/IOException;)V
    .locals 1

    iget-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object p1, p1, Lcom/magicalstory/game2048/ourAppsActivity;->x:Landroid/os/Handler;

    new-instance p2, Lb3/r;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, Lb3/r;-><init>(Lcom/magicalstory/game2048/ourAppsActivity$b;I)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public b(Lx3/d;Lx3/y;)V
    .locals 1

    .line 1
    iget-object p1, p2, Lx3/y;->l:Lx3/a0;

    .line 2
    invoke-virtual {p1}, Lx3/a0;->C()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p2, Lcom/magicalstory/game2048/ourAppsActivity$b$a;

    invoke-direct {p2, p0, p1}, Lcom/magicalstory/game2048/ourAppsActivity$b$a;-><init>(Lcom/magicalstory/game2048/ourAppsActivity$b;Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object p1, p1, Lcom/magicalstory/game2048/ourAppsActivity;->x:Landroid/os/Handler;

    new-instance p2, Lb3/r;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, Lb3/r;-><init>(Lcom/magicalstory/game2048/ourAppsActivity$b;I)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_1
    return-void
.end method
