.class public Lx0/i$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lq1/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx0/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final a:Lq1/l;


# direct methods
.method public constructor <init>(Lq1/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx0/i$c;->a:Lq1/l;

    return-void
.end method
