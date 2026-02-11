package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiiy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public static eieu a(String str) {
        return k(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiev b(eiew eiewVar) {
        eiev eievVarD = eiev.d(2);
        for (eifn eifnVarC = eidc.c(); eifnVarC != null; eifnVarC = eifnVarC.a()) {
            eievVarD = eifnVarC.j(eiewVar);
            if (eievVarD.c() - 1 == 0) {
                break;
            }
        }
        return eievVarD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        r2 = r0.j(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if ((r2.c() - 1) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        r0 = r0.a();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static eiev c(eiew eiewVar) {
        eifn eifnVarC = eidc.c();
        List list = eicf.c;
        if (eifnVarC == null) {
            return eiev.d(2);
        }
        eiev eievVarD = eiev.d(3);
        loop0: while (eifnVarC != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (eifnVarC.j((eiew) it.next()).b()) {
                    break loop0;
                }
            }
        }
        return eievVarD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String d() {
        eifn eifnVarC = eidc.c();
        return eifnVarC == null ? "<no trace>" : eidc.o(eifnVarC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e() {
        eidc.z(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean f(eifn eifnVar) {
        return (eifnVar == null || (eifnVar instanceof eicp) || (eifnVar instanceof eidy) || (eifnVar instanceof eieo) || (eifnVar instanceof eied)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eieu g(String str, int i, Class cls, String str2) {
        return k(cls.getName() + ": " + str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public static eieu h(String str) {
        return k(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eieu i(String str, eiez eiezVar, boolean z) {
        boolean z2;
        eifn eifnVarI;
        boolean z3;
        eidw eidwVar;
        eifi eifiVarB = eidc.b();
        eifn eifnVar = eifiVarB.c;
        if (eifnVar == eieo.a) {
            eifnVar = null;
            eidc.h(eifiVarB, null);
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = z2;
        if (eifnVar == null) {
            UUID uuidB = eidg.a.b();
            String strHo = eibd.ho(uuidB);
            if (eifo.a()) {
                eicn eicnVar = new eicn();
                eidw.m();
                z3 = z;
                eidwVar = new eidw(uuidB, strHo, str, eiezVar, eicnVar, z3, eidc.u(eicnVar), eifiVarB);
            } else {
                z3 = z;
                eicn eicnVar2 = eidu.a;
                eidw.m();
                eidwVar = new eidw(uuidB, strHo, str, eiezVar, eicnVar2, z3, false, eifiVarB);
            }
            boolean z5 = eidwVar.a;
            eifnVarI = eidwVar;
            eifnVarI = eidwVar;
            if (!z5 && z3) {
                eidc.y();
                eifnVarI = eidwVar;
            }
        } else {
            eifnVarI = eifnVar instanceof eicp ? ((eicp) eifnVar).i(str, eiezVar, z, eifiVarB) : eifnVar.s(str, eiezVar, eifiVarB);
        }
        eidc.h(eifiVarB, eifnVarI);
        return new eieu(eifnVarI, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eieu j(String str, eiez eiezVar) {
        return i(str, eiezVar, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eieu k(String str) {
        return j(str, eiey.a);
    }
}
