.class public interface abstract Lx3/n;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final e:Lx3/n;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv2/e;

    invoke-direct {v0}, Lv2/e;-><init>()V

    sput-object v0, Lx3/n;->e:Lx3/n;

    return-void
.end method


# virtual methods
.method public abstract b(Ljava/lang/String;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/net/InetAddress;",
            ">;"
        }
    .end annotation
.end method
