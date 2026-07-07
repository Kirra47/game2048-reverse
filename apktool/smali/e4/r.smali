.class public interface abstract Le4/r;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Le4/r;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ls/d;

    invoke-direct {v0}, Ls/d;-><init>()V

    sput-object v0, Le4/r;->a:Le4/r;

    return-void
.end method


# virtual methods
.method public abstract a(ILj4/g;IZ)Z
.end method

.method public abstract b(ILjava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Le4/c;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract c(ILjava/util/List;Z)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Le4/c;",
            ">;Z)Z"
        }
    .end annotation
.end method

.method public abstract j(ILe4/b;)V
.end method
