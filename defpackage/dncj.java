package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dncj {
    public final Context a;
    public final eony b;
    public final String c = "emotify";
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dncj(fdjx fdjxVar, Context context, eony eonyVar) {
        this.d = fdjxVar;
        this.a = context;
        this.b = eonyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(doig doigVar, fcxy fcxyVar) throws Throwable {
        dnch dnchVar;
        if (fcxyVar instanceof dnch) {
            dnchVar = (dnch) fcxyVar;
            int i = dnchVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnchVar.c = i - Integer.MIN_VALUE;
            } else {
                dnchVar = new dnch(this, fcxyVar);
            }
        }
        Object objA = dnchVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnchVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarHE = this.d.hE();
            dnci dnciVar = new dnci(this, doigVar, null);
            dnchVar.c = 1;
            objA = fdin.a(fcyhVarHE, dnciVar, dnchVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
