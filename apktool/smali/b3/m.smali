.class public final synthetic Lb3/m;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:Lcom/magicalstory/game2048/a$a;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lcom/magicalstory/game2048/a$a;Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb3/m;->f:Lcom/magicalstory/game2048/a$a;

    iput-object p2, p0, Lb3/m;->g:Ljava/lang/String;

    iput p3, p0, Lb3/m;->h:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, Lb3/m;->f:Lcom/magicalstory/game2048/a$a;

    iget-object v1, p0, Lb3/m;->g:Ljava/lang/String;

    iget v2, p0, Lb3/m;->h:I

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "<url>"

    .line 1
    invoke-static {v1, v3, v3}, Lv2/e;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "<message>"

    invoke-static {v1, v4, v4}, Lv2/e;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v4, Landroidx/appcompat/app/b$a;

    iget-object v5, v0, Lcom/magicalstory/game2048/a$a;->g:Lcom/magicalstory/game2048/a;

    iget-object v5, v5, Lcom/magicalstory/game2048/a;->b:Lcom/magicalstory/game2048/MainActivity;

    const v6, 0x7f1000e6

    invoke-direct {v4, v5, v6}, Landroidx/appcompat/app/b$a;-><init>(Landroid/content/Context;I)V

    .line 2
    iget-object v5, v4, Landroidx/appcompat/app/b$a;->a:Landroidx/appcompat/app/AlertController$b;

    const-string v6, "\u6e38\u620f\u66f4\u65b0\u5566"

    iput-object v6, v5, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    const-string v5, "\n\u66f4\u65b0\u5185\u5bb9:"

    .line 3
    invoke-static {v5}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, "|"

    const-string v7, "\n"

    invoke-virtual {v1, v6, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 4
    iget-object v5, v4, Landroidx/appcompat/app/b$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v1, v5, Landroidx/appcompat/app/AlertController$b;->f:Ljava/lang/CharSequence;

    .line 5
    new-instance v1, Lb3/l;

    invoke-direct {v1, v0, v3}, Lb3/l;-><init>(Lcom/magicalstory/game2048/a$a;Ljava/lang/String;)V

    const-string v3, "\u5b98\u65b9\u66f4\u65b0"

    .line 6
    iput-object v3, v5, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    iput-object v1, v5, Landroidx/appcompat/app/AlertController$b;->h:Landroid/content/DialogInterface$OnClickListener;

    .line 7
    new-instance v1, Lb3/h;

    const/4 v3, 0x1

    invoke-direct {v1, v0, v3}, Lb3/h;-><init>(Ljava/lang/Object;I)V

    const-string v3, "\u5e94\u7528\u5e02\u573a"

    .line 8
    iput-object v3, v5, Landroidx/appcompat/app/AlertController$b;->i:Ljava/lang/CharSequence;

    iput-object v1, v5, Landroidx/appcompat/app/AlertController$b;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 9
    new-instance v1, Lb3/k;

    invoke-direct {v1, v0, v2}, Lb3/k;-><init>(Lcom/magicalstory/game2048/a$a;I)V

    const-string v0, "\u5ffd\u7565"

    .line 10
    iput-object v0, v5, Landroidx/appcompat/app/AlertController$b;->k:Ljava/lang/CharSequence;

    iput-object v1, v5, Landroidx/appcompat/app/AlertController$b;->l:Landroid/content/DialogInterface$OnClickListener;

    .line 11
    invoke-virtual {v4}, Landroidx/appcompat/app/b$a;->a()Landroidx/appcompat/app/b;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method
