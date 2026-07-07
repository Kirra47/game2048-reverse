.class public final Lf3/b$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lf3/b;

.field public static final b:Lf3/b$a;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lf3/b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lf3/b;-><init>(Lv2/e;)V

    sput-object v0, Lf3/b$a;->a:Lf3/b;

    return-void
.end method
