package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class csmc extends fcyz implements fdat {
    int a;
    final /* synthetic */ csme b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csmc(csme csmeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = csmeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csmc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (r5 == r0) goto L17;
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
            if (i != 1) {
            }
            return fctx.a;
        }
        csms csmsVar = (csms) this.b.b.b();
        this.a = 1;
        obj = csmsVar.a(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        efwo efwoVar = (efwo) obj;
        if (efwoVar == null) {
            ekrw ekrwVarH = csme.a.h();
            ekrwVarH.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsChecker$getAccountIdAndCheckSpatulaSettings$1$1$1", "invokeSuspend", 63, "SpatulaSettingsChecker.kt")).q("No active account found from SpatulaAccountDataService.");
            return fctx.a;
        }
        csmf csmfVar = (csmf) this.b.c.b();
        this.a = 2;
        obj = csmfVar.c(efwoVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new csmc(this.b, fcxyVar);
    }
}
