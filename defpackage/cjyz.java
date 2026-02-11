package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cjyz extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cjzf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjyz(cjzf cjzfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cjzfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cjyz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003f, code lost:
    
        if (r7 != r0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ((ekrd) cjzf.a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$resetCarrierTosConsentForAllSimsFuture$1", "invokeSuspend", 313, "CarrierTosDataServiceImpl.kt")).q("Resetting explicit carrier tos consent all sims");
            cmlb cmlbVar = (cmlb) this.c.f.b();
            this.b = 1;
            obj = cmlbVar.t();
        } else {
            if (i != 1) {
                Object obj2 = this.a;
                fctl.b(obj);
                it = obj2;
                while (it.hasNext()) {
                    dggn dggnVar = (dggn) it.next();
                    cjzf cjzfVar = this.c;
                    this.a = it;
                    this.b = 2;
                    if (cjzfVar.o(dggnVar, this) == fcylVar) {
                        return fcylVar;
                    }
                }
                return null;
            }
            fctl.b(obj);
        }
        it = ((Set) obj).iterator();
        while (it.hasNext()) {
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cjyz(this.c, fcxyVar);
    }
}
