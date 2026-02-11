package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dstm implements dbyj, dstf {
    private static final eksp c = eksp.c("GnpSdk");
    public final diep a;
    public final dsml b;
    private final eosc d;
    private final String e;
    private final dxgk f;
    private final fdjx g;
    private final fcyh h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dstm(dskl dsklVar, eosc eoscVar, diep diepVar, dxgk dxgkVar, fdjx fdjxVar, fcyh fcyhVar) {
        dsklVar.getClass();
        eoscVar.getClass();
        diepVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        this.d = eoscVar;
        this.e = "ANDROID_MESSAGING";
        this.a = diepVar;
        this.f = dxgkVar;
        this.g = fdjxVar;
        this.h = fcyhVar;
        this.b = new dsml(dsklVar, eoscVar, dxgkVar);
        dbyl.m.add(0, this);
        fdil.d(fdjxVar, null, null, new dsti(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.dbyj
    public final void a(dbyk dbykVar) throws IOException {
        if (fbcz.b() && !((dbyl) dbykVar.a).e() && fdbq.f(this.e, dbykVar.k)) {
            dxgk dxgkVar = this.f;
            eifp eifpVarA = dxgkVar.a("GrowthKitRastaPlugin_apply");
            try {
                dxgkVar.b();
                String str = dbykVar.j;
                try {
                    ListenableFuture listenableFutureD = this.b.d(str, this.a.f().toEpochMilli());
                    if (listenableFutureD.isDone()) {
                        Object objQ = ((eooi) listenableFutureD).q();
                        objQ.getClass();
                        Iterable iterable = (Iterable) objQ;
                        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(((ethm) ((dsmz) it.next()).a).c));
                        }
                        int[] iArrAC = fcva.aC(arrayList);
                        dbykVar.i(iArrAC);
                        ekrw ekrwVarO = c.o();
                        String string = Arrays.toString(iArrAC);
                        string.getClass();
                        ekrwVarO.t("RastaPlugin added %s to log event", string);
                    }
                } catch (InterruptedException e) {
                    ((eksl) ((eksl) c.j()).g(e)).t("Could not retrieve experiments for account %s, continuing without adding experiments to log", str);
                } catch (ExecutionException e2) {
                    ((eksl) ((eksl) c.j()).g(e2)).t("Could not retrieve experiments for account %s, continuing without adding experiments to log", str);
                }
                fczl.a(eifpVarA, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    fczl.a(eifpVarA, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dstf
    public final Object b(String str, ethn ethnVar, fcxy fcxyVar) {
        return fdin.a(this.h, new dstk(this, str, ethnVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dstf
    public final Object c(fcxy fcxyVar) {
        return fdin.a(this.h, new dstj(this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        dstl dstlVar;
        if (fcxyVar instanceof dstl) {
            dstlVar = (dstl) fcxyVar;
            int i = dstlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dstlVar.c = i - Integer.MIN_VALUE;
            } else {
                dstlVar = new dstl(this, fcxyVar);
            }
        }
        Object obj = dstlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dstlVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                ListenableFuture listenableFutureE = this.b.e();
                dstlVar.c = 1;
                if (fdxs.c(listenableFutureE, dstlVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
            c.o().q("RastaPlugin cache warmed up");
        } catch (Exception e) {
            ((eksl) ((eksl) c.j()).g(e)).q("Failed to warm up RastaPlugin cache");
        }
        return fctx.a;
    }
}
