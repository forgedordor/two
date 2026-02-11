package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chgy implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportMlsSigningInterceptor");
    private final fcsu b;
    private final fcsu c;
    private final cgxm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chgy(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar3;
        this.d = new cgxm("SendRcsReportMlsSigningInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(chhb chhbVar, fcxy fcxyVar) {
        chgx chgxVar;
        if (fcxyVar instanceof chgx) {
            chgxVar = (chgx) fcxyVar;
            int i = chgxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chgxVar.c = i - Integer.MIN_VALUE;
            } else {
                chgxVar = new chgx(this, fcxyVar);
            }
        }
        Object obj = chgxVar.a;
        int i2 = chgxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarG = a.g();
            ekrwVarG.X(eksq.a, "BugleSending");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportMlsSigningInterceptor", "execute", 47, "SendRcsReportMlsSigningInterceptor.kt")).q("SendRcsReportMlsSigningInterceptor skipping because no MLS");
            return;
        }
        try {
            if (i2 == 1) {
                fctl.b(obj);
                if (obj == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                throw null;
            }
            if (i2 == 2) {
                fctl.b(obj);
                throw null;
            }
            if (i2 == 3) {
                fctl.b(obj);
                throw null;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            throw null;
        } catch (ccsn unused) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleSending");
            throw null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final /* bridge */ /* synthetic */ Object c(Object obj, fcxy fcxyVar) {
        chhb chhbVar = (chhb) obj;
        b(chhbVar, fcxyVar);
        return chhbVar;
    }
}
