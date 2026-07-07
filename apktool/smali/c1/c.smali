.class public Lc1/c;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final f:Ls/d;


# instance fields
.field public final a:Ls/d;

.field public final b:Lc1/b;

.field public final c:Le1/b;

.field public final d:Landroid/content/ContentResolver;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "La1/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ls/d;

    invoke-direct {v0}, Ls/d;-><init>()V

    sput-object v0, Lc1/c;->f:Ls/d;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Lc1/b;Le1/b;Landroid/content/ContentResolver;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "La1/f;",
            ">;",
            "Lc1/b;",
            "Le1/b;",
            "Landroid/content/ContentResolver;",
            ")V"
        }
    .end annotation

    sget-object v0, Lc1/c;->f:Ls/d;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc1/c;->a:Ls/d;

    iput-object p2, p0, Lc1/c;->b:Lc1/b;

    iput-object p3, p0, Lc1/c;->c:Le1/b;

    iput-object p4, p0, Lc1/c;->d:Landroid/content/ContentResolver;

    iput-object p1, p0, Lc1/c;->e:Ljava/util/List;

    return-void
.end method
