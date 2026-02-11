package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ucy extends fcyz implements fdat {
    int a;
    final /* synthetic */ ucz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ucy(ucz uczVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = uczVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ucy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (r4.d(r3) == r0) goto L23;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (Throwable th) {
            this.b.f("Bugle.Cms.Folsom.Conversion.Encrypt.Failed");
            ucz.a.s("Exception thrown in EncryptCmsBackupSyncletTask", th);
        }
        if (i == 0) {
            fctl.b(obj);
            if (((Boolean) ((cczi) cpxw.f.get()).e()).booleanValue() && cpyl.a()) {
                auso ausoVar = this.b.b;
                this.a = 1;
                obj = ausoVar.g(this);
                if (obj == fcylVar) {
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i != 1) {
            fctl.b(obj);
            this.b.f("Bugle.Cms.Folsom.Conversion.Encrypt.Success");
            return fctx.a;
        }
        fctl.b(obj);
        if (obj != ausl.b) {
            return fctx.a;
        }
        auso ausoVar2 = this.b.b;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ucy(this.b, fcxyVar);
    }
}
