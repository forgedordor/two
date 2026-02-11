package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fhco {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Exception exc, fcxy fcxyVar) throws Throwable {
        fhcm fhcmVar;
        if (fcxyVar instanceof fhcm) {
            fhcmVar = (fhcm) fcxyVar;
            int i = fhcmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fhcmVar.c = i - Integer.MIN_VALUE;
            } else {
                fhcmVar = new fhcm(fcxyVar);
            }
        }
        Object obj = fhcmVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = fhcmVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = fhcmVar.a;
            fctl.b(obj);
            throw new fcta();
        }
        fctl.b(obj);
        fhcmVar.a = exc;
        fhcmVar.c = 1;
        fdkq.a.a(fhcmVar.u(), new fhcn(fhcmVar, exc));
        fhcmVar.getClass();
        return fcylVar;
    }
}
