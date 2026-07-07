.class public interface abstract Lx3/l;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final d:Lx3/l;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ls/d;

    invoke-direct {v0}, Ls/d;-><init>()V

    sput-object v0, Lx3/l;->d:Lx3/l;

    return-void
.end method


# virtual methods
.method public abstract i(Lx3/s;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx3/s;",
            ")",
            "Ljava/util/List<",
            "Lx3/k;",
            ">;"
        }
    .end annotation
.end method

.method public abstract n(Lx3/s;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx3/s;",
            "Ljava/util/List<",
            "Lx3/k;",
            ">;)V"
        }
    .end annotation
.end method
