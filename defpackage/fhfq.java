package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fhfq extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fhft c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fhfq(fhft fhftVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fhftVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fhfq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r5 != r0) goto L16;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String str;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
        } catch (axlg unused) {
            str = "";
        }
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarA = this.c.a.a();
            this.b = 1;
            obj = fdxs.c(eijuVarA, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                obj2 = this.a;
                fctl.b(obj);
                return new fhfv((String) obj2, ((Boolean) obj).booleanValue());
            }
            fctl.b(obj);
            str = ((egbe) obj).b().g;
            str.getClass();
            fhft fhftVar = this.c;
            this.a = str;
            this.b = 3;
            Object objA = fhftVar.a(fhftVar.f, this);
            if (objA != fcylVar) {
                obj2 = str;
                obj = objA;
                return new fhfv((String) obj2, ((Boolean) obj).booleanValue());
            }
            return fcylVar;
        }
        fctl.b(obj);
        ListenableFuture listenableFutureC = this.c.b.c((efwo) obj);
        this.b = 2;
        obj = fdxs.c(listenableFutureC, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new fhfq(this.c, fcxyVar);
    }
}
