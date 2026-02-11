package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kml extends fdbr implements fdap {
    final /* synthetic */ knx a;
    final /* synthetic */ koa b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kml(knx knxVar, koa koaVar) {
        super(1);
        this.a = knxVar;
        this.b = koaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        knx knxVar = this.a;
        knxVar.d = this.b;
        knxVar.m();
        return new kmk();
    }
}
