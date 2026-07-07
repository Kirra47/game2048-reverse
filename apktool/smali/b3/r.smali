.class public final synthetic Lb3/r;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Lcom/magicalstory/game2048/ourAppsActivity$b;


# direct methods
.method public synthetic constructor <init>(Lcom/magicalstory/game2048/ourAppsActivity$b;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb3/r;->f:I

    iput-object p1, p0, Lb3/r;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Lb3/r;->f:I

    const/4 v1, 0x4

    const-string v2, "\u83b7\u53d6\u4f5c\u54c1\u96c6\u5931\u8d25"

    const/4 v3, -0x1

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    iget-object v0, p0, Lb3/r;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    .line 1
    iget-object v4, v0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v4, v4, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object v4, v4, Lc3/a;->h:Ljava/lang/Object;

    check-cast v4, Landroidx/viewpager/widget/ViewPager;

    invoke-static {v4, v2, v3}, Lcom/google/android/material/snackbar/Snackbar;->j(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    move-result-object v2

    invoke-virtual {v2}, Lcom/google/android/material/snackbar/Snackbar;->k()V

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object v0, v0, Lc3/a;->g:Ljava/lang/Object;

    check-cast v0, Landroid/widget/ProgressBar;

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    return-void

    .line 2
    :goto_0
    iget-object v0, p0, Lb3/r;->g:Lcom/magicalstory/game2048/ourAppsActivity$b;

    .line 3
    iget-object v4, v0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v4, v4, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object v4, v4, Lc3/a;->h:Ljava/lang/Object;

    check-cast v4, Landroidx/viewpager/widget/ViewPager;

    invoke-static {v4, v2, v3}, Lcom/google/android/material/snackbar/Snackbar;->j(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    move-result-object v2

    invoke-virtual {v2}, Lcom/google/android/material/snackbar/Snackbar;->k()V

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity$b;->a:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity;->s:Lc3/a;

    iget-object v0, v0, Lc3/a;->g:Ljava/lang/Object;

    check-cast v0, Landroid/widget/ProgressBar;

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
