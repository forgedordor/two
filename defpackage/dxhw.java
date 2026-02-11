package defpackage;

import android.content.Context;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxhw implements dxht {
    public static final eksp a = eksp.c("GnpSdk");
    public final Context b;
    public final Map c;
    public final dxgk d;
    public final eygg e;
    private final fcyh f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxhw(Context context, Map map, dxgk dxgkVar, eygg eyggVar, fcyh fcyhVar) {
        context.getClass();
        eyggVar.getClass();
        fcyhVar.getClass();
        this.b = context;
        this.c = map;
        this.d = dxgkVar;
        this.e = eyggVar;
        this.f = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2, types: [eicw] */
    @Override // defpackage.dxht
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(pzs pzsVar, int i, fcxy fcxyVar) throws Throwable {
        dxhu dxhuVar;
        Throwable th;
        eicw eicwVar;
        if (fcxyVar instanceof dxhu) {
            dxhuVar = (dxhu) fcxyVar;
            int i2 = dxhuVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dxhuVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dxhuVar = new dxhu(this, fcxyVar);
            }
        }
        Object objA = dxhuVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = dxhuVar.c;
        if (i3 == 0) {
            fctl.b(objA);
            final eifn eifnVarC = eidc.c();
            eidc.g(eieo.a);
            ?? r2 = new eifp() { // from class: eicw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    eidc.g(eifnVarC);
                }
            };
            try {
                fcyh fcyhVar = this.f;
                dxhv dxhvVar = new dxhv(this, pzsVar, i, null);
                dxhuVar.d = r2;
                dxhuVar.c = 1;
                objA = fdin.a(fcyhVar, dxhvVar, dxhuVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                eicwVar = r2;
            } catch (Throwable th2) {
                th = th2;
                eicwVar = r2;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eicwVar = dxhuVar.d;
            try {
                fctl.b(objA);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eicwVar, th);
                    throw th4;
                }
            }
        }
        qap qapVar = (qap) objA;
        fczl.a(eicwVar, null);
        qapVar.getClass();
        return qapVar;
    }
}
