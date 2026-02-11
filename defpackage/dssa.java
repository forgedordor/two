package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dssa extends fcyz implements fdat {
    int a;
    final /* synthetic */ dssc b;
    final /* synthetic */ dsbi c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dssa(dssc dsscVar, dsbi dsbiVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dsscVar;
        this.c = dsbiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dssa) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        if (r5.a.a(r1, null, r4) == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        dssc dsscVar = this.b;
        dsbi dsbiVar = this.c;
        dsoo dsooVar = dsoo.SUCCESS;
        this.a = 1;
        if (dsscVar.a.b(dsbiVar, dsooVar, this) != fcylVar) {
        }
        return fcylVar;
        dssc dsscVar2 = this.b;
        dsbi dsbiVar2 = this.c;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dssa(this.b, this.c, fcxyVar);
    }
}
