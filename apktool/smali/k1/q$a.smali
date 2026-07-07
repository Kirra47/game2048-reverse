.class public Lk1/q$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lk1/j$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk1/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Lk1/o;

.field public final b:Lx1/c;


# direct methods
.method public constructor <init>(Lk1/o;Lx1/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk1/q$a;->a:Lk1/o;

    iput-object p2, p0, Lk1/q$a;->b:Lx1/c;

    return-void
.end method


# virtual methods
.method public a(Le1/d;Landroid/graphics/Bitmap;)V
    .locals 1

    iget-object v0, p0, Lk1/q$a;->b:Lx1/c;

    .line 1
    iget-object v0, v0, Lx1/c;->g:Ljava/io/IOException;

    if-eqz v0, :cond_1

    if-eqz p2, :cond_0

    .line 2
    invoke-interface {p1, p2}, Le1/d;->e(Landroid/graphics/Bitmap;)V

    :cond_0
    throw v0

    :cond_1
    return-void
.end method

.method public b()V
    .locals 2

    iget-object v0, p0, Lk1/q$a;->a:Lk1/o;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lk1/o;->f:[B

    array-length v1, v1

    iput v1, v0, Lk1/o;->h:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
