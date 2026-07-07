.class public Lf1/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lf1/a$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf1/d$a;
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:Lf1/d$a;


# direct methods
.method public constructor <init>(Lf1/d$a;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p2, p0, Lf1/d;->a:J

    iput-object p1, p0, Lf1/d;->b:Lf1/d$a;

    return-void
.end method
