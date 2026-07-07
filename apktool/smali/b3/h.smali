.class public final synthetic Lb3/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb3/h;->f:I

    iput-object p1, p0, Lb3/h;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    iget p1, p0, Lb3/h;->f:I

    packed-switch p1, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    iget-object p1, p0, Lb3/h;->g:Ljava/lang/Object;

    check-cast p1, Lb3/i;

    .line 1
    iget-object p1, p1, Lb3/i;->f:Lb3/o;

    iget-object p1, p1, Lb3/o;->g:Lb3/n;

    invoke-virtual {p1}, Lb3/n;->i()V

    return-void

    .line 2
    :goto_0
    iget-object p1, p0, Lb3/h;->g:Ljava/lang/Object;

    check-cast p1, Lcom/magicalstory/game2048/a$a;

    .line 3
    iget-object p1, p1, Lcom/magicalstory/game2048/a$a;->g:Lcom/magicalstory/game2048/a;

    iget-object p1, p1, Lcom/magicalstory/game2048/a;->b:Lcom/magicalstory/game2048/MainActivity;

    const-string p2, "com.magicalstory.game2048"

    const-string v0, ""

    invoke-static {p1, p2, v0}, Lb3/c;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
