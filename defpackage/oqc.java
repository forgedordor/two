package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class oqc extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdpl c;
    final /* synthetic */ fdau d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqc(fdpl fdplVar, fdau fdauVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdplVar;
        this.d = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((oqc) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004b, code lost:
    
        if (r7.a(r5, r6) == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdpm fdpmVar2 = (fdpm) this.e;
            fdci fdciVar = new fdci();
            fdciVar.a = null;
            Object obj3 = fdciVar.a;
            this.e = fdpmVar2;
            this.a = fdciVar;
            this.b = 1;
            if (fdpmVar2.fO(obj3, this) != fcylVar) {
                fdpmVar = fdpmVar2;
                obj2 = fdciVar;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj4 = this.a;
        fdpmVar = (fdpm) this.e;
        fctl.b(obj);
        obj2 = obj4;
        fdpl fdplVar = this.c;
        oqb oqbVar = new oqb((fdci) obj2, this.d, fdpmVar);
        this.e = null;
        this.a = null;
        this.b = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        oqc oqcVar = new oqc(this.c, this.d, fcxyVar);
        oqcVar.e = obj;
        return oqcVar;
    }
}
