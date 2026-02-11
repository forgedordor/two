package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asro {
    private final fcsu a;
    private final fcsu b;
    private final fcsu c;
    private final aqnx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asro(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, aqnx aqnxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = aqnxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object g(awjb awjbVar, fcxy fcxyVar) {
        return this.d.a() ? ((awjh) this.a.b()).i(awjbVar.a, fcxyVar) : ((awjd) this.c.b()).a(awjbVar).a(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(awjl awjlVar, fcxy fcxyVar) throws Throwable {
        asri asriVar;
        if (fcxyVar instanceof asri) {
            asriVar = (asri) fcxyVar;
            int i = asriVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                asriVar.c = i - Integer.MIN_VALUE;
            } else {
                asriVar = new asri(this, fcxyVar);
            }
        }
        Object objE = asriVar.a;
        Object obj = fcyl.a;
        int i2 = asriVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            awjh awjhVar = (awjh) this.a.b();
            asriVar.c = 1;
            objE = awjhVar.e(awjlVar, asriVar);
            if (objE != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
            return objE;
        }
        fctl.b(objE);
        asriVar.c = 2;
        Object objB = b((awjb) objE, asriVar);
        return objB == obj ? obj : objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(awjb awjbVar, fcxy fcxyVar) throws Throwable {
        asrj asrjVar;
        if (fcxyVar instanceof asrj) {
            asrjVar = (asrj) fcxyVar;
            int i = asrjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                asrjVar.c = i - Integer.MIN_VALUE;
            } else {
                asrjVar = new asrj(this, fcxyVar);
            }
        }
        Object objG = asrjVar.a;
        Object obj = fcyl.a;
        int i2 = asrjVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            awja awjaVar = awjbVar.b;
            if (awjaVar != awja.a && awjaVar != awja.b && awjaVar != awja.d) {
                throw new IllegalArgumentException("Creating a one to one RecipientsDescriptor for an unsupported destination type (" + awjaVar + "). destinationToken=" + awjbVar.a + ".");
            }
            asrjVar.c = 1;
            objG = g(awjbVar, asrjVar);
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
        }
        return new asrg((aubq) objG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(awjl awjlVar, awpx awpxVar, fcxy fcxyVar) throws Throwable {
        asrk asrkVar;
        if (fcxyVar instanceof asrk) {
            asrkVar = (asrk) fcxyVar;
            int i = asrkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                asrkVar.c = i - Integer.MIN_VALUE;
            } else {
                asrkVar = new asrk(this, fcxyVar);
            }
        }
        Object objE = asrkVar.a;
        Object obj = fcyl.a;
        int i2 = asrkVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            awjh awjhVar = (awjh) this.a.b();
            asrkVar.d = awpxVar;
            asrkVar.c = 1;
            objE = awjhVar.e(awjlVar, asrkVar);
            if (objE != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
            return objE;
        }
        awpxVar = asrkVar.d;
        fctl.b(objE);
        asrkVar.d = null;
        asrkVar.c = 2;
        Object objD = d((awjb) objE, awpxVar, asrkVar);
        return objD == obj ? obj : objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(awjb awjbVar, awpx awpxVar, fcxy fcxyVar) throws Throwable {
        asrl asrlVar;
        audu auduVar;
        if (fcxyVar instanceof asrl) {
            asrlVar = (asrl) fcxyVar;
            int i = asrlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                asrlVar.d = i - Integer.MIN_VALUE;
            } else {
                asrlVar = new asrl(this, fcxyVar);
            }
        }
        Object objH = asrlVar.b;
        Object obj = fcyl.a;
        int i2 = asrlVar.d;
        if (i2 == 0) {
            fctl.b(objH);
            awja awjaVar = awjbVar.b;
            if (awjaVar != awja.a) {
                throw new IllegalArgumentException(a.h(awjaVar, "Recipient for private message in group must be of type PHONE_E164, not ", "."));
            }
            awnf awnfVar = (awnf) this.b.b();
            asrlVar.a = awjbVar;
            asrlVar.d = 1;
            objH = awnfVar.h(awpxVar, asrlVar);
            if (objH != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            auduVar = (audu) asrlVar.a;
            fctl.b(objH);
            return new asrg(auduVar, ekfv.a(fcva.b(objH)), true);
        }
        awjbVar = (awjb) asrlVar.a;
        fctl.b(objH);
        audu auduVarA = ((awmp) objH).a();
        asrlVar.a = auduVarA;
        asrlVar.d = 2;
        objH = g(awjbVar, asrlVar);
        if (objH != obj) {
            auduVar = auduVarA;
            return new asrg(auduVar, ekfv.a(fcva.b(objH)), true);
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(awjl awjlVar, axcm axcmVar, awpx awpxVar, fcxy fcxyVar) throws Throwable {
        asrm asrmVar;
        axcm axcmVar2;
        if (fcxyVar instanceof asrm) {
            asrmVar = (asrm) fcxyVar;
            int i = asrmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                asrmVar.d = i - Integer.MIN_VALUE;
            } else {
                asrmVar = new asrm(this, fcxyVar);
            }
        }
        Object objE = asrmVar.b;
        Object obj = fcyl.a;
        int i2 = asrmVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            awjh awjhVar = (awjh) this.a.b();
            asrmVar.a = awjlVar;
            asrmVar.e = axcmVar;
            asrmVar.f = awpxVar;
            asrmVar.d = 1;
            objE = awjhVar.e(awjlVar, asrmVar);
            if (objE != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                axcmVar2 = (axcm) asrmVar.a;
                fctl.b(objE);
                asrmVar.a = null;
                asrmVar.d = 3;
                Object objF = f(axcmVar2, (awpx) objE, asrmVar);
                return objF != obj ? obj : objF;
            }
            if (i2 == 3) {
                fctl.b(objE);
                return objE;
            }
            if (i2 == 4) {
                fctl.b(objE);
                return objE;
            }
            if (i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
            return objE;
        }
        awpxVar = asrmVar.f;
        axcmVar = asrmVar.e;
        awjlVar = (awjl) asrmVar.a;
        fctl.b(objE);
        awjb awjbVar = (awjb) objE;
        awja awjaVar = awjbVar.b;
        if (awjaVar == awja.c) {
            awnf awnfVar = (awnf) this.b.b();
            asrmVar.a = axcmVar;
            asrmVar.e = null;
            asrmVar.f = null;
            asrmVar.d = 2;
            objE = awnfVar.k(awjlVar, asrmVar);
            if (objE != obj) {
                axcmVar2 = axcmVar;
                asrmVar.a = null;
                asrmVar.d = 3;
                Object objF2 = f(axcmVar2, (awpx) objE, asrmVar);
                if (objF2 != obj) {
                }
            }
        } else if (awjaVar != awja.a || awpxVar == null) {
            asrmVar.a = null;
            asrmVar.e = null;
            asrmVar.f = null;
            asrmVar.d = 5;
            Object objB = b(awjbVar, asrmVar);
            if (objB != obj) {
                return objB;
            }
        } else {
            asrmVar.a = null;
            asrmVar.e = null;
            asrmVar.f = null;
            asrmVar.d = 4;
            Object objD = d(awjbVar, awpxVar, asrmVar);
            if (objD != obj) {
                return objD;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0135, code lost:
    
        if (r15 != r1) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v0, types: [asro] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0115 -> B:41:0x0116). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(axcm axcmVar, awpx awpxVar, fcxy fcxyVar) throws Throwable {
        asrn asrnVar;
        awpx awpxVar2;
        awpx awpxVar3;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        if (fcxyVar instanceof asrn) {
            asrnVar = (asrn) fcxyVar;
            int i = asrnVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                asrnVar.g = i - Integer.MIN_VALUE;
            } else {
                asrnVar = new asrn(this, fcxyVar);
            }
        }
        Object objH = asrnVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = asrnVar.g;
        if (i2 == 0) {
            fctl.b(objH);
            awnf awnfVar = (awnf) this.b.b();
            asrnVar.a = axcmVar;
            asrnVar.b = awpxVar;
            asrnVar.g = 1;
            objH = awnfVar.h(awpxVar, asrnVar);
            if (objH != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                awpxVar2 = (awpx) asrnVar.a;
                fctl.b(objH);
                Iterable iterable = (Iterable) objH;
                awpxVar3 = awpxVar2;
                arrayList = new ArrayList(fcva.p(iterable, 10));
                it = iterable.iterator();
                if (!it.hasNext()) {
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                arrayList2 = (List) asrnVar.a;
                fctl.b(objH);
                return new asrg(((awmp) objH).a(), ekfv.a(arrayList2), false);
            }
            ?? r13 = asrnVar.d;
            ?? r14 = asrnVar.c;
            ?? r2 = (Collection) asrnVar.b;
            awpxVar3 = (awpx) asrnVar.a;
            fctl.b(objH);
            ArrayList arrayList3 = r13;
            Iterator it2 = r14;
            arrayList3.add((aubq) objH);
            arrayList = r2;
            it = it2;
            if (!it.hasNext()) {
                awjb awjbVar = (awjb) it.next();
                asrnVar.a = awpxVar3;
                asrnVar.b = arrayList;
                asrnVar.c = it;
                asrnVar.d = arrayList;
                asrnVar.g = 3;
                objH = g(awjbVar, asrnVar);
                if (objH != fcylVar) {
                    r2 = arrayList;
                    arrayList3 = arrayList;
                    it2 = it;
                    arrayList3.add((aubq) objH);
                    arrayList = r2;
                    it = it2;
                    if (!it.hasNext()) {
                        arrayList2 = arrayList;
                        awnf awnfVar2 = (awnf) this.b.b();
                        asrnVar.a = arrayList2;
                        asrnVar.b = null;
                        asrnVar.c = null;
                        asrnVar.d = null;
                        asrnVar.g = 4;
                        objH = awnfVar2.h(awpxVar3, asrnVar);
                    }
                }
            }
            return fcylVar;
        }
        awpxVar = (awpx) asrnVar.b;
        axcmVar = (axcm) asrnVar.a;
        fctl.b(objH);
        awnn awnnVar = ((awmp) objH).c;
        axcmVar.getClass();
        Set set = awnnVar.b;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : set) {
            if (!fdbq.f(((awnk) obj).a, awnnVar.c.get(axcmVar))) {
                arrayList4.add(obj);
            }
        }
        Set setAv = fcva.av(arrayList4);
        ArrayList arrayList5 = new ArrayList(fcva.p(setAv, 10));
        Iterator it3 = setAv.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((awnk) it3.next()).a);
        }
        awjh awjhVar = (awjh) this.a.b();
        asrnVar.a = awpxVar;
        asrnVar.b = null;
        asrnVar.g = 2;
        objH = awjhVar.f(arrayList5, asrnVar);
        if (objH != fcylVar) {
            awpxVar2 = awpxVar;
            Iterable iterable2 = (Iterable) objH;
            awpxVar3 = awpxVar2;
            arrayList = new ArrayList(fcva.p(iterable2, 10));
            it = iterable2.iterator();
            if (!it.hasNext()) {
            }
        }
        return fcylVar;
    }
}
