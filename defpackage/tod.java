package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tod extends fcyz implements fdat {
    int a;
    final /* synthetic */ tof b;
    final /* synthetic */ int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tod(tof tofVar, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = tofVar;
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tod) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r4.a(r3) == r0) goto L17;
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
        cobl coblVar = (cobl) this.b.b.b();
        this.a = 1;
        if (coblVar.g(this) != fcylVar) {
        }
        return fcylVar;
        if (this.c - 1 != 0) {
            this.b.a.a.ab(autt.INITIAL_BACKUP_NEEDS_RETRY);
        } else {
            this.b.a.g();
        }
        tof tofVar = this.b;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new tod(this.b, this.c, fcxyVar);
    }
}
