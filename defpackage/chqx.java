package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chqx extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ chqz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chqx(chqz chqzVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = chqzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chqx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object objC;
        Object obj3;
        Boolean bool;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        boolean z = true;
        if (i == 0) {
            fctl.b(obj);
            ctcm ctcmVar = (ctcm) this.d.h.b();
            this.c = 1;
            obj = ctcmVar.a(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                obj3 = this.b;
                obj2 = this.a;
                fctl.b(obj);
                egbe egbeVar = (egbe) obj;
                bool = (Boolean) obj3;
                if ((bool.booleanValue() || !fdbq.f(obj2, this.d.b)) && (bool.booleanValue() || !fdbq.f(egbeVar.b().k, "pseudonymous"))) {
                }
                return Boolean.valueOf(z);
            }
            obj2 = this.a;
            fctl.b(obj);
            chqz chqzVar = this.d;
            Boolean bool2 = (Boolean) obj;
            ListenableFuture listenableFutureC = chqzVar.c.c(chqzVar.b);
            this.a = obj2;
            this.b = bool2;
            this.c = 3;
            objC = fdxs.c(listenableFutureC, this);
            if (objC != fcylVar) {
                obj3 = bool2;
                obj = objC;
                egbe egbeVar2 = (egbe) obj;
                bool = (Boolean) obj3;
                z = bool.booleanValue() ? false : false;
                return Boolean.valueOf(z);
            }
            return fcylVar;
        }
        fctl.b(obj);
        efwo efwoVar = (efwo) obj;
        eiju eijuVarA = ((cdku) this.d.i.b()).a();
        this.a = efwoVar;
        this.c = 2;
        Object objC2 = fdxs.c(eijuVarA, this);
        if (objC2 != fcylVar) {
            obj2 = efwoVar;
            obj = objC2;
            chqz chqzVar2 = this.d;
            Boolean bool22 = (Boolean) obj;
            ListenableFuture listenableFutureC2 = chqzVar2.c.c(chqzVar2.b);
            this.a = obj2;
            this.b = bool22;
            this.c = 3;
            objC = fdxs.c(listenableFutureC2, this);
            if (objC != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new chqx(this.d, fcxyVar);
    }
}
