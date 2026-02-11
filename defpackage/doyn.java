package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class doyn implements doyo {
    public final ebun a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public doyn(ebun ebunVar) {
        this.a = ebunVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.doyo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        doyj doyjVar;
        if (fcxyVar instanceof doyj) {
            doyjVar = (doyj) fcxyVar;
            int i = doyjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                doyjVar.c = i - Integer.MIN_VALUE;
            } else {
                doyjVar = new doyj(this, fcxyVar);
            }
        }
        Object objC = doyjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doyjVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureE = this.a.e(str);
            doyjVar.c = 1;
            objC = fdxs.c(listenableFutureE, doyjVar);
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
        return new doyt((etyp) objC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.doyo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(doyu doyuVar, fcxy fcxyVar) throws Throwable {
        doyk doykVar;
        if (fcxyVar instanceof doyk) {
            doykVar = (doyk) fcxyVar;
            int i = doykVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                doykVar.c = i - Integer.MIN_VALUE;
            } else {
                doykVar = new doyk(this, fcxyVar);
            }
        }
        Object objC = doykVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doykVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureC = this.a.c(doyuVar.a);
            doykVar.c = 1;
            objC = fdxs.c(listenableFutureC, doykVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        etyu etyuVar = (etyu) objC;
        etyuVar.getClass();
        return new doyu(etyuVar, this.a.m(etyuVar.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.doyo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        doyl doylVar;
        if (fcxyVar instanceof doyl) {
            doylVar = (doyl) fcxyVar;
            int i = doylVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                doylVar.c = i - Integer.MIN_VALUE;
            } else {
                doylVar = new doyl(this, fcxyVar);
            }
        }
        Object objC = doylVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doylVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureB = this.a.b();
            doylVar.c = 1;
            objC = fdxs.c(listenableFutureB, doylVar);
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
        List listAe = fcva.ae((Iterable) objC);
        ArrayList arrayList = new ArrayList(fcva.p(listAe, 10));
        Iterator it = listAe.iterator();
        while (it.hasNext()) {
            arrayList.add(new doyu((etyu) it.next(), false));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.doyo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        doym doymVar;
        if (fcxyVar instanceof doym) {
            doymVar = (doym) fcxyVar;
            int i = doymVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                doymVar.c = i - Integer.MIN_VALUE;
            } else {
                doymVar = new doym(this, fcxyVar);
            }
        }
        Object objC = doymVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doymVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureD = this.a.d();
            doymVar.c = 1;
            objC = fdxs.c(listenableFutureD, doymVar);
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
        List<etyu> listAe = fcva.ae((Iterable) objC);
        ArrayList arrayList = new ArrayList(fcva.p(listAe, 10));
        for (etyu etyuVar : listAe) {
            arrayList.add(new doyu(etyuVar, this.a.m(etyuVar.b)));
        }
        return arrayList;
    }
}
