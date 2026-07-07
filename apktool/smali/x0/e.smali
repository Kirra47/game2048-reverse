.class public Lx0/e;
.super Landroid/content/ContextWrapper;
.source ""


# static fields
.field public static final h:Lx0/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx0/j<",
            "**>;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Le1/b;

.field public final b:Lx0/g;

.field public final c:Ls/d;

.field public final d:Lt1/d;

.field public final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lx0/j<",
            "**>;>;"
        }
    .end annotation
.end field

.field public final f:Ld1/k;

.field public final g:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lx0/b;

    invoke-direct {v0}, Lx0/b;-><init>()V

    sput-object v0, Lx0/e;->h:Lx0/j;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Le1/b;Lx0/g;Ls/d;Lt1/d;Ljava/util/Map;Ld1/k;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Le1/b;",
            "Lx0/g;",
            "Ls/d;",
            "Lt1/d;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lx0/j<",
            "**>;>;",
            "Ld1/k;",
            "I)V"
        }
    .end annotation

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lx0/e;->a:Le1/b;

    iput-object p3, p0, Lx0/e;->b:Lx0/g;

    iput-object p4, p0, Lx0/e;->c:Ls/d;

    iput-object p5, p0, Lx0/e;->d:Lt1/d;

    iput-object p6, p0, Lx0/e;->e:Ljava/util/Map;

    iput-object p7, p0, Lx0/e;->f:Ld1/k;

    iput p8, p0, Lx0/e;->g:I

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method
