package defpackage;

import com.google.android.gms.auth.folsom.SecurityDomainMember;
import com.google.android.gms.common.Feature;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyda {
    public final Optional c;
    public final fdjx d;
    public String e;
    public final cpgl f;
    private final egyt h;
    private final egbf i;
    private final fcsu j;
    public static final cqce a = cqce.g("BugleCms", "KeyRetrievalClientData");
    private static final Map g = fcwa.g(new fcti(0, "UNKNOWN"), new fcti(1, "CANNOT_GENERATE_KEY_UNSUPPORTED_FRAMEWORK"), new fcti(2, "CANNOT_GENERATE_MISSING_LSKF"), new fcti(3, "WAITING_FOR_KEY_GENERATION"), new fcti(4, "WAITING_FOR_KEY_SNAPSHOT"), new fcti(5, "WAITING_FOR_CONSENT"), new fcti(6, "SYNC_IN_PROGRESS"), new fcti(7, "SYNCED"), new fcti(8, "PERMANENT_FAILURE"));
    public static final Map b = fcwa.g(new fcti(0, "UNSPECIFIED"), new fcti(1, "PHYSICAL_DEVICE"), new fcti(2, "LOCKSCREEN_KNOWLEDGE_FACTOR"), new fcti(3, "GAIA_PASSWORD"));

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyda(egyt egytVar, egbf egbfVar, egej egejVar, Optional optional, fcsu fcsuVar, fdjx fdjxVar) {
        egytVar.getClass();
        egbfVar.getClass();
        egejVar.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.h = egytVar;
        this.i = egbfVar;
        this.c = optional;
        this.j = fcsuVar;
        this.d = fdjxVar;
        this.e = "";
        this.f = ((cpgn) fcsuVar.b()).a(cpgm.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cycq cycqVar;
        if (fcxyVar instanceof cycq) {
            cycqVar = (cycq) fcxyVar;
            int i = cycqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycqVar.c = i - Integer.MIN_VALUE;
            } else {
                cycqVar = new cycq(this, fcxyVar);
            }
        }
        Object objC = cycqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cycqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.h.a(this.i.b(), egzr.DONT_CARE);
            listenableFutureA.getClass();
            cycqVar.c = 1;
            objC = fdxs.c(listenableFutureA, cycqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        List list = (List) objC;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            egbe egbeVar = (egbe) obj;
            if (egbeVar != null && !fdbq.f(egbeVar.b().k, "pseudonymous")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cyct cyctVar;
        if (fcxyVar instanceof cyct) {
            cyctVar = (cyct) fcxyVar;
            int i = cyctVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cyctVar.c = i - Integer.MIN_VALUE;
            } else {
                cyctVar = new cyct(this, fcxyVar);
            }
        }
        Object objC = cyctVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cyctVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarB = this.f.b(this.e);
                cyctVar.c = 1;
                objC = fdxs.c(eijuVarB, cyctVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            Integer num = (Integer) objC;
            return num + " " + g.get(num);
        } catch (dcff e) {
            e.toString();
            return "Failed. ".concat(e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cycu cycuVar;
        if (fcxyVar instanceof cycu) {
            cycuVar = (cycu) fcxyVar;
            int i = cycuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycuVar.c = i - Integer.MIN_VALUE;
            } else {
                cycuVar = new cycu(this, fcxyVar);
            }
        }
        Object objC = cycuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cycuVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                cpgl cpglVar = this.f;
                String str = this.e;
                str.getClass();
                dciz dcizVar = new dciz();
                dbuu dbuuVar = ((cphq) cpglVar).d;
                dcizVar.a = new dbut(str);
                dcizVar.b = new Feature[]{dbwc.b};
                dcizVar.c = 1583;
                defn defnVarJ = dbuuVar.j(dcizVar.a());
                final fdap fdapVar = new fdap() { // from class: cpgw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        List list = (List) obj;
                        list.getClass();
                        cqbd cqbdVarC = cphq.a.c();
                        cqbdVarC.I("listRecoveredSecurityDomains Succeeded.");
                        cqbdVarC.A("domains", list);
                        cqbdVarC.r();
                        return fctx.a;
                    }
                };
                defnVarJ.a(new defh() { // from class: cpgx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.defh
                    public final void e(Object obj) {
                        fdapVar.invoke(obj);
                    }
                });
                defnVarJ.t(new defe() { // from class: cpgy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.defe
                    public final void d(Exception exc) {
                        cqbd cqbdVarE = cphq.a.e();
                        cqbdVarE.I("listRecoveredSecurityDomains Failed.");
                        cqbdVarE.s(exc);
                    }
                });
                eiju eijuVarG = eiju.g(drgi.a(defnVarJ));
                eijuVarG.getClass();
                cycuVar.c = 1;
                objC = fdxs.c(eijuVarG, cycuVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            List list = (List) objC;
            String str2 = "Recovered security domains size " + list.size() + "\n\n" + list;
            a.p(a.v(str2, "Recovered Security Domains: \n\n"));
            return str2;
        } catch (dcff e) {
            e.toString();
            return "Failed. ".concat(e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        cycv cycvVar;
        if (fcxyVar instanceof cycv) {
            cycvVar = (cycv) fcxyVar;
            int i = cycvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycvVar.c = i - Integer.MIN_VALUE;
            } else {
                cycvVar = new cycv(this, fcxyVar);
            }
        }
        Object objC = cycvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cycvVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarC = this.f.c(this.e);
                cycvVar.c = 1;
                objC = fdxs.c(eijuVarC, cycvVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            List list = (List) objC;
            int size = list.size();
            list.getClass();
            String str = "Security domain members size " + size + "\n***********************************\n\n" + fcva.aF(list, "\n***********************************\n\n", null, null, new fdap() { // from class: cyco
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    SecurityDomainMember securityDomainMember = (SecurityDomainMember) obj;
                    cqce cqceVar = cyda.a;
                    securityDomainMember.getClass();
                    etov etovVar = (etov) evsn.parseFrom(etov.a, securityDomainMember.b, evrr.a());
                    etovVar.getClass();
                    int i3 = securityDomainMember.a;
                    return "type: \t" + i3 + ", " + cyda.b.get(Integer.valueOf(i3)) + "\nmetadata.getUsableForRetrieval: \t" + etovVar.b + "\n";
                }
            }, 30);
            a.p(a.v(str, "Security Domain Members: \n\n"));
            return str;
        } catch (Exception e) {
            e.toString();
            return "Failed. ".concat(e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        cycw cycwVar;
        if (fcxyVar instanceof cycw) {
            cycwVar = (cycw) fcxyVar;
            int i = cycwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycwVar.c = i - Integer.MIN_VALUE;
            } else {
                cycwVar = new cycw(this, fcxyVar);
            }
        }
        Object objC = cycwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cycwVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                cpgl cpglVar = this.f;
                String str = this.e;
                str.getClass();
                dciz dcizVar = new dciz();
                dbuu dbuuVar = ((cphq) cpglVar).d;
                dcizVar.a = new dbue(str);
                dcizVar.b = new Feature[]{dbwc.c};
                dcizVar.c = 1641;
                defn defnVarJ = dbuuVar.j(dcizVar.a());
                final fdap fdapVar = new fdap() { // from class: cpha
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        cphq.a.p("listVaults Succeeded.");
                        return fctx.a;
                    }
                };
                defnVarJ.a(new defh() { // from class: cphb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.defh
                    public final void e(Object obj) {
                        fdapVar.invoke(obj);
                    }
                });
                defnVarJ.t(new defe() { // from class: cphc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.defe
                    public final void d(Exception exc) {
                        cqbd cqbdVarE = cphq.a.e();
                        cqbdVarE.I("listVaults Failed.");
                        cqbdVarE.s(exc);
                    }
                });
                eiju eijuVarG = eiju.g(drgi.a(defnVarJ));
                eijuVarG.getClass();
                cycwVar.c = 1;
                objC = fdxs.c(eijuVarG, cycwVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            List list = (List) objC;
            int size = list.size();
            list.getClass();
            String str2 = "vaults size " + size + "\n***********************************\n\n" + fcva.aF(list, "\n***********************************\n\n", null, null, new fdap() { // from class: cycp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    byte[] bArr = (byte[]) obj;
                    cqce cqceVar = cyda.a;
                    bArr.getClass();
                    eqrw eqrwVar = (eqrw) evsn.parseFrom(eqrw.a, bArr, evrr.a());
                    eqrwVar.getClass();
                    String str3 = eqrwVar.b;
                    eqry eqryVar = eqrwVar.c;
                    if (eqryVar == null) {
                        eqryVar = eqry.a;
                    }
                    evqs evqsVar = eqrwVar.d;
                    evqs evqsVar2 = eqrwVar.e;
                    evtg evtgVar = eqrwVar.f;
                    evqs evqsVar3 = eqrwVar.g;
                    int i3 = eqrwVar.h;
                    evrj evrjVar = eqrwVar.i;
                    if (evrjVar == null) {
                        evrjVar = evrj.a;
                    }
                    return "name:\t" + str3 + "\nvault_parameters:\t" + eqryVar + "\nvault_metadata:\t" + evqsVar + "\nrecovery_key:\t" + evqsVar2 + "\napplication_keys:\t" + evtgVar + "\nchallenge:\t" + evqsVar3 + "\nbad_guess_counter:\t" + i3 + "\ncool_off_period:\t" + evrjVar + "\ndusi:\t" + eqrwVar.j + "\n\n";
                }
            }, 30);
            a.p(a.v(str2, "vaults: \n\n"));
            return str2;
        } catch (Exception e) {
            e.toString();
            return "Failed. ".concat(e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        cycx cycxVar;
        if (fcxyVar instanceof cycx) {
            cycxVar = (cycx) fcxyVar;
            int i = cycxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycxVar.c = i - Integer.MIN_VALUE;
            } else {
                cycxVar = new cycx(this, fcxyVar);
            }
        }
        Object obj = cycxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cycxVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return "markLocalKeysAsStale succeeded.";
            }
            fctl.b(obj);
            cpgl cpglVar = this.f;
            String str = this.e;
            str.getClass();
            dciz dcizVar = new dciz();
            dbuu dbuuVar = ((cphq) cpglVar).d;
            dcizVar.a = new dbur(str);
            dcizVar.b = new Feature[]{dbwc.a};
            dcizVar.c = 1582;
            defn defnVarJ = dbuuVar.j(dcizVar.a());
            final fdap fdapVar = new fdap() { // from class: cpgo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    cphq.a.p("markLocalKeysAsStale Succeeded.");
                    return fctx.a;
                }
            };
            defnVarJ.a(new defh() { // from class: cpgs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.defh
                public final void e(Object obj2) {
                    fdapVar.invoke(obj2);
                }
            });
            defnVarJ.t(new defe() { // from class: cpgz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.defe
                public final void d(Exception exc) {
                    cqbd cqbdVarE = cphq.a.e();
                    cqbdVarE.I("markLocalKeysAsStale Failed.");
                    cqbdVarE.s(exc);
                }
            });
            eiju eijuVarG = eiju.g(drgi.a(defnVarJ));
            eijuVarG.getClass();
            cycxVar.c = 1;
            return fdxs.c(eijuVarG, cycxVar) != fcylVar ? "markLocalKeysAsStale succeeded." : fcylVar;
        } catch (dcff e) {
            e.toString();
            return "markLocalKeysAsStale failed. ".concat(e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        cycy cycyVar;
        if (fcxyVar instanceof cycy) {
            cycyVar = (cycy) fcxyVar;
            int i = cycyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycyVar.c = i - Integer.MIN_VALUE;
            } else {
                cycyVar = new cycy(this, fcxyVar);
            }
        }
        Object obj = cycyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cycyVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return "Success";
            }
            fctl.b(obj);
            eiju eijuVarD = this.f.d(this.e);
            cycyVar.c = 1;
            return fdxs.c(eijuVarD, cycyVar) != fcylVar ? "Success" : fcylVar;
        } catch (dcff e) {
            e.toString();
            return "Failed. ".concat(e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, fcxy fcxyVar) throws Throwable {
        cycz cyczVar;
        if (fcxyVar instanceof cycz) {
            cyczVar = (cycz) fcxyVar;
            int i = cyczVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cyczVar.c = i - Integer.MIN_VALUE;
            } else {
                cyczVar = new cycz(this, fcxyVar);
            }
        }
        Object obj = cyczVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cyczVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return "Success";
            }
            fctl.b(obj);
            eiju eijuVarE = this.f.e(this.e, z);
            cyczVar.c = 1;
            return fdxs.c(eijuVarE, cyczVar) != fcylVar ? "Success" : fcylVar;
        } catch (dcff e) {
            e.toString();
            return "Failed. ".concat(e.toString());
        }
    }
}
