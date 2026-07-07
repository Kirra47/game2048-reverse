.class public final synthetic Lb3/u;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Lcom/magicalstory/game2048/settingActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/magicalstory/game2048/settingActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb3/u;->f:I

    iput-object p1, p0, Lb3/u;->g:Lcom/magicalstory/game2048/settingActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Lb3/u;->f:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    iget-object v0, p0, Lb3/u;->g:Lcom/magicalstory/game2048/settingActivity;

    sget v2, Lcom/magicalstory/game2048/settingActivity;->u:I

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "\u4f60\u53d1\u73b0\u4e86\u4e2a\u5f69\u86cb\ud83c\udf89\ud83c\udf89\ud83c\udf89"

    .line 1
    invoke-static {v0, v2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void

    .line 2
    :goto_0
    iget-object v0, p0, Lb3/u;->g:Lcom/magicalstory/game2048/settingActivity;

    .line 3
    iget-object v0, v0, Lcom/magicalstory/game2048/settingActivity;->s:Lc3/a;

    iget-object v0, v0, Lc3/a;->d:Ljava/lang/Object;

    check-cast v0, Lcom/magicalstory/game2048/HealthSignInStarAnimView;

    invoke-virtual {v0, v1}, Lcom/magicalstory/game2048/HealthSignInStarAnimView;->setRunning(Z)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
