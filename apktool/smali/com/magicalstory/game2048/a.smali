.class public Lcom/magicalstory/game2048/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lcom/magicalstory/game2048/b$c;


# instance fields
.field public final synthetic a:Landroid/os/Handler;

.field public final synthetic b:Lcom/magicalstory/game2048/MainActivity;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/MainActivity;Landroid/os/Handler;)V
    .locals 0

    iput-object p1, p0, Lcom/magicalstory/game2048/a;->b:Lcom/magicalstory/game2048/MainActivity;

    iput-object p2, p0, Lcom/magicalstory/game2048/a;->a:Landroid/os/Handler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lx3/d;Ljava/io/IOException;)V
    .locals 0

    return-void
.end method

.method public b(Lx3/d;Lx3/y;)V
    .locals 0

    .line 1
    iget-object p1, p2, Lx3/y;->l:Lx3/a0;

    .line 2
    invoke-virtual {p1}, Lx3/a0;->C()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Lcom/magicalstory/game2048/a$a;

    invoke-direct {p2, p0, p1}, Lcom/magicalstory/game2048/a$a;-><init>(Lcom/magicalstory/game2048/a;Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    return-void
.end method
