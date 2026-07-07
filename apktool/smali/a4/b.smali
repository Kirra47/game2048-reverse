.class public final La4/b;
.super La4/a;
.source ""


# instance fields
.field public final synthetic e:Lr3/a;


# direct methods
.method public constructor <init>(Lr3/a;Ljava/lang/String;ZLjava/lang/String;Z)V
    .locals 0

    iput-object p1, p0, La4/b;->e:Lr3/a;

    invoke-direct {p0, p4, p5}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 2

    iget-object v0, p0, La4/b;->e:Lr3/a;

    invoke-interface {v0}, Lr3/a;->b()Ljava/lang/Object;

    const-wide/16 v0, -0x1

    return-wide v0
.end method
