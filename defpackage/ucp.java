package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ucp extends fcyz implements fdat {
    int a;
    final /* synthetic */ ucr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ucp(ucr ucrVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ucrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ucp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        if (defpackage.fdxs.c(r5, r4) == r0) goto L13;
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
            ekrw ekrwVarH = ucr.a.h();
            ekrwVarH.X(eksq.a, "BugleCms");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/bnroptout/BnrOptOutSyncletTask$run$1", "invokeSuspend", 85, "BnrOptOutSyncletTask.kt")).q("BnrOptOutSyncletTask successfully opted out of backup and restore.");
            return fctx.a;
        }
        eiju eijuVarA = ((axky) this.b.c.b()).a();
        this.a = 1;
        obj = fdxs.c(eijuVarA, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        eiju eijuVarC = this.b.b.c((efwo) obj, 4);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ucp(this.b, fcxyVar);
    }
}
