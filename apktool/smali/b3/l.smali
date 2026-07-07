.class public final synthetic Lb3/l;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic f:Lcom/magicalstory/game2048/a$a;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/magicalstory/game2048/a$a;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb3/l;->f:Lcom/magicalstory/game2048/a$a;

    iput-object p2, p0, Lb3/l;->g:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    iget-object p1, p0, Lb3/l;->f:Lcom/magicalstory/game2048/a$a;

    iget-object p2, p0, Lb3/l;->g:Ljava/lang/String;

    .line 1
    iget-object p1, p1, Lcom/magicalstory/game2048/a$a;->g:Lcom/magicalstory/game2048/a;

    iget-object p1, p1, Lcom/magicalstory/game2048/a;->b:Lcom/magicalstory/game2048/MainActivity;

    .line 2
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p2

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-direct {v0, v1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
