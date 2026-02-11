package defpackage;

import android.database.Cursor;
import android.net.Uri;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agmd implements agla {
    public static final eksp a = eksp.c("BugleNudge");
    public final fcyh b;
    public final fcsu c;
    public final avdr d;
    public final cohc e;
    private final Executor f;
    private final egxv g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agmd(fcyh fcyhVar, Executor executor, egxv egxvVar, fcsu fcsuVar, cohc cohcVar, avdr avdrVar) {
        fcyhVar.getClass();
        executor.getClass();
        egxvVar.getClass();
        avdrVar.getClass();
        this.b = fcyhVar;
        this.f = executor;
        this.g = egxvVar;
        this.c = fcsuVar;
        this.e = cohcVar;
        this.d = avdrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, String[] strArr, ehvv ehvvVar, final fdap fdapVar, fcxy fcxyVar) throws Throwable {
        agmb agmbVar;
        if (fcxyVar instanceof agmb) {
            agmbVar = (agmb) fcxyVar;
            int i = agmbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agmbVar.c = i - Integer.MIN_VALUE;
            } else {
                agmbVar = new agmb(this, fcxyVar);
            }
        }
        Object objC = agmbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agmbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eopy eopyVarA = this.g.a(uri, strArr, ehvvVar, null);
            final fdat fdatVar = new fdat() { // from class: aglw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    eksp ekspVar = agmd.a;
                    return fdey.g(new fdez(new agmc((Cursor) obj2, fdapVar, null)));
                }
            };
            eoqt eoqtVarG = eopyVarA.e(new eopo() { // from class: aglx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eopo
                public final Object a(eopt eoptVar, Object obj) {
                    eksp ekspVar = agmd.a;
                    return fdatVar.a(eoptVar, obj);
                }
            }, this.f).g();
            eoqtVarG.getClass();
            agmbVar.c = 1;
            objC = fdxs.c(eoqtVarG, agmbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
