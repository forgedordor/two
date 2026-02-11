package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbmm {
    public final fduf a;
    final /* synthetic */ cbmx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbmm(cbmx cbmxVar, fduf fdufVar) {
        this.b = cbmxVar;
        this.a = fdufVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cbmk a() {
        return (cbmk) this.a.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x010f */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0120, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0121, code lost:
    
        r14 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0125, code lost:
    
        if ((r14 instanceof java.util.concurrent.CancellationException) != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0127, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0131, code lost:
    
        r13.b.a.a(((defpackage.cbdg) r0.next()).m());
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0143, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014d, code lost:
    
        r13.b.a.b(((defpackage.cbdg) r0.next()).m(), defpackage.cbcw.k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0163, code lost:
    
        throw r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0164, code lost:
    
        r0 = r13.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0166, code lost:
    
        r1 = r0.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017a, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        throw r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [cbml, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        ?? cbmlVar;
        Object objC;
        cbmk cbmkVar;
        ArrayList arrayList;
        Throwable th;
        eieu eieuVar;
        List<cbdg> list2;
        Object objC2;
        Object objC3;
        cbmk cbmkVar2;
        if (fcxyVar instanceof cbml) {
            cbml cbmlVar2 = (cbml) fcxyVar;
            int i = cbmlVar2.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbmlVar2.d = i - Integer.MIN_VALUE;
                cbmlVar = cbmlVar2;
            } else {
                cbmlVar = new cbml(this, fcxyVar);
            }
        }
        Object objInvoke = cbmlVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cbmlVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objInvoke);
                fduf fdufVar = this.a;
                do {
                    objC = fdufVar.c();
                    cbmkVar = (cbmk) objC;
                    arrayList = new ArrayList(fcva.p(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Long(((cbdg) it.next()).m()));
                    }
                } while (!fdufVar.g(objC, cbmk.a(cbmkVar, arrayList, 0, 5)));
                eieu eieuVarH = eiiy.h("WorkQueueWorkerTracker::runTranche");
                try {
                    cbmlVar.a = list;
                    cbmlVar.e = eieuVarH;
                    cbmlVar.d = 1;
                    objInvoke = fdapVar.invoke(cbmlVar);
                    if (objInvoke == fcylVar) {
                        return fcylVar;
                    }
                    list2 = list;
                    eieuVar = eieuVarH;
                } catch (Throwable th2) {
                    th = th2;
                    eieuVar = eieuVarH;
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = cbmlVar.e;
                ?? r1 = cbmlVar.a;
                try {
                    fctl.b(objInvoke);
                    list2 = r1;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        fczl.a(eieuVar, th);
                        throw th4;
                    }
                }
            }
            cbcw cbcwVar = (cbcw) objInvoke;
            fczl.a(eieuVar, null);
            fduf fdufVar2 = this.a;
            do {
                objC2 = fdufVar2.c();
            } while (!fdufVar2.g(objC2, cbmk.a((cbmk) objC2, fcvo.a, 0, 5)));
            cbmx cbmxVar = this.b;
            long epochMilli = cbmxVar.b.f().toEpochMilli();
            for (cbdg cbdgVar : list2) {
                cbmxVar.a.b(cbdgVar.m(), cbcwVar);
                ((ains) cbmxVar.c.b()).g("Bugle.Pwq.WorkQueueStart.Latency", epochMilli - Math.max(cbdgVar.n(), cbdgVar.s().getTime()));
            }
            if (cbcwVar.e()) {
                do {
                    objC3 = fdufVar2.c();
                    cbmkVar2 = (cbmk) objC3;
                } while (!fdufVar2.g(objC3, cbmk.a(cbmkVar2, null, cbmkVar2.c + list2.size(), 3)));
            }
            return fctx.a;
        } catch (Exception e) {
            e = e;
        }
    }
}
