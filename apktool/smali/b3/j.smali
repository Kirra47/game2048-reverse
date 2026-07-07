.class public final synthetic Lb3/j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb3/j;->f:I

    iput-object p1, p0, Lb3/j;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Lb3/j;->f:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    iget-object v0, p0, Lb3/j;->g:Ljava/lang/Object;

    check-cast v0, Lcom/magicalstory/game2048/MainActivity;

    const/4 v1, 0x0

    .line 1
    iput-boolean v1, v0, Lcom/magicalstory/game2048/MainActivity;->t:Z

    return-void

    .line 2
    :goto_0
    iget-object v0, p0, Lb3/j;->g:Ljava/lang/Object;

    check-cast v0, Lcom/magicalstory/game2048/ourAppsActivity$b$a;

    .line 3
    iget-object v1, v0, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    iget-object v1, v1, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v1, v1, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object v1, v1, Lc3/a;->g:Ljava/lang/Object;

    check-cast v1, Landroid/widget/ProgressBar;

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    new-instance v1, Lcom/magicalstory/game2048/ourAppsActivity$c;

    iget-object v2, v0, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    iget-object v2, v2, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    invoke-direct {v1, v2}, Lcom/magicalstory/game2048/ourAppsActivity$c;-><init>(Lcom/magicalstory/game2048/ourAppsActivity;)V

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity$b$a;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object v0, v0, Lc3/a;->h:Ljava/lang/Object;

    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lw0/a;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
