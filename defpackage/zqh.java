package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zqh implements zqe, vwm {
    private final ajmh a;
    private final fdjx b;
    private final fdue c;
    private final fduj d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zqh(ajmh ajmhVar, fdjx fdjxVar) {
        ajmhVar.getClass();
        fdjxVar.getClass();
        this.a = ajmhVar;
        this.b = fdjxVar;
        fdue fdueVarE = fdun.e(1, 0, 2, 2);
        this.c = fdueVarE;
        this.d = fdueVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vwm
    public final void a(vvw vvwVar) {
        auvw.k(this.b, null, null, new zqf(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zqe
    public final Object b(int i, fcxy fcxyVar) {
        Object objFO = this.c.fO(new Integer(i), fcxyVar);
        return objFO == fcyl.a ? objFO : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r6.fO(r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.zqe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageId messageId, fcxy fcxyVar) throws Throwable {
        zqg zqgVar;
        if (fcxyVar instanceof zqg) {
            zqgVar = (zqg) fcxyVar;
            int i = zqgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zqgVar.c = i - Integer.MIN_VALUE;
            } else {
                zqgVar = new zqg(this, fcxyVar);
            }
        }
        Object objC = zqgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zqgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarD = this.a.e().d(messageId);
            eijuVarD.getClass();
            zqgVar.c = 1;
            objC = fdxs.c(eijuVarD, zqgVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        fctl.b(objC);
        fdue fdueVar = this.c;
        Integer num = (Integer) objC;
        num.getClass();
        zqgVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zqe
    public final fduj d() {
        return this.d;
    }
}
