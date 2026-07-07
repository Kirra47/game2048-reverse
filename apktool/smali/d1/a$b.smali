.class public final Ld1/a$b;
.super Ljava/lang/ref/WeakReference;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ref/WeakReference<",
        "Ld1/o<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final a:La1/h;

.field public final b:Z

.field public c:Ld1/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/t<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(La1/h;Ld1/o;Ljava/lang/ref/ReferenceQueue;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/h;",
            "Ld1/o<",
            "*>;",
            "Ljava/lang/ref/ReferenceQueue<",
            "-",
            "Ld1/o<",
            "*>;>;Z)V"
        }
    .end annotation

    invoke-direct {p0, p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    const-string p3, "Argument must not be null"

    .line 1
    invoke-static {p1, p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Ld1/a$b;->a:La1/h;

    .line 3
    iget-boolean p1, p2, Ld1/o;->f:Z

    if-eqz p1, :cond_0

    if-eqz p4, :cond_0

    .line 4
    iget-object p1, p2, Ld1/o;->l:Ld1/t;

    .line 5
    invoke-static {p1, p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iput-object p1, p0, Ld1/a$b;->c:Ld1/t;

    .line 7
    iget-boolean p1, p2, Ld1/o;->f:Z

    .line 8
    iput-boolean p1, p0, Ld1/a$b;->b:Z

    return-void
.end method
