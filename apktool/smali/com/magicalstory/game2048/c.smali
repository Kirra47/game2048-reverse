.class public Lcom/magicalstory/game2048/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/magicalstory/game2048/MainActivity;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/MainActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/magicalstory/game2048/c;->a:Lcom/magicalstory/game2048/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    iget-object v0, p0, Lcom/magicalstory/game2048/c;->a:Lcom/magicalstory/game2048/MainActivity;

    invoke-virtual {v0}, Lcom/magicalstory/game2048/MainActivity;->layoutToolItemsBar()V

    return-void
.end method
