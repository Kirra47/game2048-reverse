.class public final synthetic Lb3/s;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f:Lcom/magicalstory/game2048/ourAppsActivity$c;

.field public final synthetic g:Lcom/magicalstory/game2048/ourAppsActivity$d;


# direct methods
.method public synthetic constructor <init>(Lcom/magicalstory/game2048/ourAppsActivity$c;Lcom/magicalstory/game2048/ourAppsActivity$d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb3/s;->f:Lcom/magicalstory/game2048/ourAppsActivity$c;

    iput-object p2, p0, Lb3/s;->g:Lcom/magicalstory/game2048/ourAppsActivity$d;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lb3/s;->f:Lcom/magicalstory/game2048/ourAppsActivity$c;

    iget-object v0, p0, Lb3/s;->g:Lcom/magicalstory/game2048/ourAppsActivity$d;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    iget-object v1, v0, Lcom/magicalstory/game2048/ourAppsActivity$d;->a:Ljava/lang/String;

    iget-object v2, p1, Lcom/magicalstory/game2048/ourAppsActivity$c;->b:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v2, v2, Lcom/magicalstory/game2048/ourAppsActivity;->v:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object p1, p1, Lcom/magicalstory/game2048/ourAppsActivity$c;->b:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v0, p1, Lcom/magicalstory/game2048/ourAppsActivity;->w:Ljava/lang/String;

    const-string v1, ""

    invoke-static {p1, v0, v1}, Lb3/c;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-boolean v1, v0, Lcom/magicalstory/game2048/ourAppsActivity$d;->g:Z

    if-eqz v1, :cond_2

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity$d;->f:Ljava/lang/String;

    iget-object p1, p1, Lcom/magicalstory/game2048/ourAppsActivity$c;->b:Lcom/magicalstory/game2048/ourAppsActivity;

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    invoke-virtual {v1, v0}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    const-string v1, "\u8be5\u5e94\u7528\u672a\u5b89\u88c5\uff01"

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_0

    :cond_1
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    goto :goto_0

    .line 3
    :cond_2
    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity$d;->d:Ljava/lang/String;

    iget-object p1, p1, Lcom/magicalstory/game2048/ourAppsActivity$c;->b:Lcom/magicalstory/game2048/ourAppsActivity;

    .line 4
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.intent.action.VIEW"

    invoke-direct {v1, v2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    :goto_0
    return-void
.end method
