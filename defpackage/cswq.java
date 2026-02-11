package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cswq extends fcyz implements fdat {
    int a;
    final /* synthetic */ cswx b;
    final /* synthetic */ ekgb c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cswq(fcxy fcxyVar, cswx cswxVar, ekgb ekgbVar) {
        super(2, fcxyVar);
        this.b = cswxVar;
        this.c = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cswq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r5 == r0) goto L16;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                cswx cswxVar = this.b;
                ekgb ekgbVar = this.c;
                this.a = 1;
                obj = cswxVar.e(ekgbVar, this);
                if (obj == fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                return (Boolean) obj;
            }
            fctl.b(obj);
            this.a = 2;
            obj = fdxs.c((ListenableFuture) obj, this);
        } catch (Exception e) {
            ekrw ekrwVarJ = cswx.a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/video/BugleVideoCalling2$callRecipients$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 191, "BugleVideoCalling2.kt")).q("launchCallOrSetup failed");
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cswq cswqVar = new cswq(fcxyVar, this.b, this.c);
        cswqVar.d = obj;
        return cswqVar;
    }
}
