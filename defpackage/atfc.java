package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atfc extends fcyz implements fdat {
    int a;
    final /* synthetic */ athf b;
    final /* synthetic */ atfx c;
    final /* synthetic */ athh d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atfc(fcxy fcxyVar, athf athfVar, atfx atfxVar, athh athhVar) {
        super(2, fcxyVar);
        this.b = athfVar;
        this.c = atfxVar;
        this.d = athhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((atfc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        if (r5.c.i(r1, r4) != r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            athf athfVar = this.b;
            this.a = 1;
            if (athfVar.a.b(this) != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return fctx.a;
        }
        atfx atfxVar = this.c;
        athh athhVar = this.d;
        this.a = 3;
        athf athfVar2 = this.b;
        this.a = 2;
        if (athfVar2.c.c(this) != fcylVar) {
            atfx atfxVar2 = this.c;
            athh athhVar2 = this.d;
            this.a = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        atfc atfcVar = new atfc(fcxyVar, this.b, this.c, this.d);
        atfcVar.e = obj;
        return atfcVar;
    }
}
