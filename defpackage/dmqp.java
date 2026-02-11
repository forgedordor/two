package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmqp extends fcyz implements fdau {
    int a;
    final /* synthetic */ dmqz b;
    final /* synthetic */ hox c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmqp(dmqz dmqzVar, hox hoxVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.b = dmqzVar;
        this.c = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        long j = ((ihs) obj2).a;
        dmqp dmqpVar = new dmqp(this.b, this.c, (fcxy) obj3);
        dmqpVar.d = (dwn) obj;
        return dmqpVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Type inference failed for: r3v3, types: [dwn, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        hox hoxVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            hoxVar = this.c;
            if (dmqw.d(hoxVar)) {
                this.b.b.invoke();
                dmqw.c(hoxVar, false);
            }
        } else {
            ?? r3 = this.d;
            if (this.b != null) {
                this.a = 1;
                if (r3.a(this) == fcylVar) {
                    return fcylVar;
                }
                hoxVar = this.c;
                if (dmqw.d(hoxVar)) {
                }
            }
        }
        return fctx.a;
    }
}
