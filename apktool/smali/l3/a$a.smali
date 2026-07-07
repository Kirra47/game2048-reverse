.class public final Ll3/a$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Ll3/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Ll3/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ll3/a;-><init>(Lv2/e;)V

    sput-object v0, Ll3/a$a;->a:Ll3/a;

    return-void
.end method
