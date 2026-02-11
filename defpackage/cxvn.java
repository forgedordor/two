package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cxvn extends fcyz implements fdat {
    int a;
    final /* synthetic */ cxvq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxvn(cxvq cxvqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cxvqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cxvn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        if (r1.a(r8, r7) == r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (axlg unused) {
            ekrw ekrwVarH = cxvq.a.h();
            ekrwVarH.X(eksq.a, "BugleCms");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/ui/debug/cloudstore/CloudStoreDebugMenuProviderImpl$linkAccount$1", "invokeSuspend", 392, "CloudStoreDebugMenuProviderImpl.kt")).q("No linked account.");
        }
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarA = ((axky) this.b.i.b()).a();
            this.a = 1;
            obj = fdxs.c(eijuVarA, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        efwo efwoVar = (efwo) obj;
        if (efwoVar == null) {
            ekrw ekrwVarH2 = cxvq.a.h();
            ekrwVarH2.X(eksq.a, "BugleCms");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/ui/debug/cloudstore/CloudStoreDebugMenuProviderImpl$linkAccount$1", "invokeSuspend", 387, "CloudStoreDebugMenuProviderImpl.kt")).q("No account to link.");
            return fctx.a;
        }
        cedc cedcVar = this.b.j;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cxvn(this.b, fcxyVar);
    }
}
