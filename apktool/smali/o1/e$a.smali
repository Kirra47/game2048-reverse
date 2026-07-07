.class public Lo1/e$a;
.super Lu1/d;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo1/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu1/d<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:Landroid/os/Handler;

.field public final e:I

.field public final f:J

.field public g:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(Landroid/os/Handler;IJ)V
    .locals 0

    invoke-direct {p0}, Lu1/d;-><init>()V

    iput-object p1, p0, Lo1/e$a;->d:Landroid/os/Handler;

    iput p2, p0, Lo1/e$a;->e:I

    iput-wide p3, p0, Lo1/e$a;->f:J

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lv1/b;)V
    .locals 2

    check-cast p1, Landroid/graphics/Bitmap;

    .line 1
    iput-object p1, p0, Lo1/e$a;->g:Landroid/graphics/Bitmap;

    iget-object p1, p0, Lo1/e$a;->d:Landroid/os/Handler;

    const/4 p2, 0x1

    invoke-virtual {p1, p2, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    iget-object p2, p0, Lo1/e$a;->d:Landroid/os/Handler;

    iget-wide v0, p0, Lo1/e$a;->f:J

    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    return-void
.end method
