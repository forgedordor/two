package defpackage;

import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dawk implements egrw {
    public static final dawh a = new dawh();
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/welcome/v1/consent/ProfilesConsentWorker");
    public final efwo c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    private final fdjx k;
    private final fcsu l;
    private final fcsu m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dawk(efwo efwoVar, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9) {
        efwoVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        this.c = efwoVar;
        this.k = fdjxVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.l = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.m = fcsuVar6;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
        this.j = fcsuVar9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsp
    public final /* synthetic */ ListenableFuture a(WorkerParameters workerParameters) {
        return egso.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egrw, defpackage.egsp
    public final ListenableFuture b(WorkerParameters workerParameters) {
        workerParameters.getClass();
        return auvw.c(this.k, fcyi.a, fdjz.a, new dawj(this, workerParameters, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final qap d(WorkerParameters workerParameters) {
        fcsu fcsuVar = this.l;
        long jLongValue = ((Number) fcsuVar.b()).longValue();
        int i = workerParameters.e;
        if (i < jLongValue) {
            dawh.c(a.g(i, "Marking for retry. Current attempt count is "));
            return new qan();
        }
        dawh.c("Max attempt count " + fcsuVar.b() + " reached. Failing");
        davn davnVar = (davn) this.j.b();
        Object objB = davnVar.a.b();
        objB.getClass();
        auvw.k((fdjx) objB, null, null, new davj(davnVar, null), 3);
        return new qam();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b8, code lost:
    
        if (r7.i((defpackage.ekhx) r2, r4, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        dawi dawiVar;
        Object objF;
        if (fcxyVar instanceof dawi) {
            dawiVar = (dawi) fcxyVar;
            int i = dawiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dawiVar.d = i - Integer.MIN_VALUE;
            } else {
                dawiVar = new dawi(this, fcxyVar);
            }
        }
        Object objJ = dawiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dawiVar.d;
        if (i2 == 0) {
            fctl.b(objJ);
            dghj dghjVar = (dghj) this.m.b();
            dawiVar.d = 1;
            objJ = dghjVar.j(dawiVar);
            if (objJ != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objJ);
                return fctx.a;
            }
            objF = dawiVar.a;
            fctl.b(objJ);
            if (!fdbq.f((ekhx) objJ, objF)) {
                dawh.c("Caching RCS provisioning data");
                ctcm ctcmVar = (ctcm) this.d.b();
                Instant instantF = ((cogw) this.h.b()).f();
                dawiVar.a = null;
                dawiVar.d = 3;
            }
            return fctx.a;
        }
        fctl.b(objJ);
        Iterable iterable = (Iterable) objJ;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((dggk) it.next()).a);
        }
        objF = ekfv.f(arrayList);
        ctcm ctcmVar2 = (ctcm) this.d.b();
        dawiVar.a = objF;
        dawiVar.d = 2;
        objJ = ctcmVar2.e(dawiVar);
        if (objJ != fcylVar) {
            if (!fdbq.f((ekhx) objJ, objF)) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    @Override // defpackage.egsp
    public final /* synthetic */ void c(egsf egsfVar) {
    }
}
