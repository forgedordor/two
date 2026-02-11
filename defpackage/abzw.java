package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class abzw extends fcyz implements fdat {
    int a;
    final /* synthetic */ acaa b;
    final /* synthetic */ efwo c;
    final /* synthetic */ String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abzw(acaa acaaVar, efwo efwoVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = acaaVar;
        this.c = efwoVar;
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((abzw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r6 == r0) goto L16;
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
                ListenableFuture listenableFutureC = ((egbf) this.b.e.b()).c(this.c);
                this.a = 1;
                obj = fdxs.c(listenableFutureC, this);
                if (obj == fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                return (abzu) obj;
            }
            fctl.b(obj);
            egbe egbeVar = (egbe) obj;
            acaa acaaVar = this.b;
            egbeVar.getClass();
            String str = this.d;
            this.a = 2;
            obj = acaaVar.c(egbeVar, str, this);
        } catch (Throwable th) {
            ekrw ekrwVarJ = acaa.a.j();
            ekrwVarJ.X(eksq.a, "BugleGaia");
            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/gaia/capability/GmsGaiaCapabilityRetriever$hasCapability$1$1", "invokeSuspend", 75, "GmsGaiaCapabilityRetriever.kt")).q("Retrieving capability failed");
            this.b.d(1);
            return abzu.FAILED;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new abzw(this.b, this.c, this.d, fcxyVar);
    }
}
