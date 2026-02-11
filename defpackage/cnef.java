package defpackage;

import j$.time.Instant;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnef implements eqfa {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/tachygram/chat/TachygramGroupHandlerChapiAdapterKt");
    public static final Set b = fcwm.d(aubk.OK, aubk.FAILED_PERMANENTLY);
    public final asrc c;
    public final fcsu d;
    public final fcsu e;
    public final ardl f;
    public final ardo g;
    public final aubq h;
    private final fcsu i;
    private final fcyh j;
    private final awnf k;
    private final arob l;
    private final cbtn m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnef(asrc asrcVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, ezol ezolVar, fcyh fcyhVar, awnf awnfVar, cbtn cbtnVar, ardl ardlVar, arob arobVar, ardo ardoVar) {
        asrcVar.getClass();
        fcsuVar.getClass();
        fcsuVar3.getClass();
        fcyhVar.getClass();
        awnfVar.getClass();
        ardlVar.getClass();
        arobVar.getClass();
        ardoVar.getClass();
        this.c = asrcVar;
        this.i = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.j = fcyhVar;
        this.k = awnfVar;
        this.m = cbtnVar;
        this.f = ardlVar;
        this.l = arobVar;
        this.g = ardoVar;
        Object objFM = new cnbb().fH().fM(ezolVar);
        if (objFM == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        aubq aubqVar = (aubq) objFM;
        if (fdbq.f(aubqVar, aubq.a)) {
            throw new IllegalStateException("SelfChatEndpoint missing");
        }
        this.h = aubqVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: aufc.a(aufa):aufb */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, ezol ezolVar, Instant instant, audg audgVar, fcxy fcxyVar) throws Throwable {
        cndv cndvVar;
        aude audeVarA;
        Object obj;
        audg audgVar2;
        aude audeVar;
        aude audeVar2;
        if (fcxyVar instanceof cndv) {
            cndvVar = (cndv) fcxyVar;
            int i = cndvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cndvVar.c = i - Integer.MIN_VALUE;
            } else {
                cndvVar = new cndv(this, fcxyVar);
            }
        }
        Object obj2 = cndvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cndvVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            audeVarA = audd.a((audb) audc.c.createBuilder());
            audeVarA.b(str);
            awnf awnfVar = this.k;
            cndvVar.d = ezolVar;
            cndvVar.e = instant;
            cndvVar.f = audgVar;
            cndvVar.g = audeVarA;
            cndvVar.h = audeVarA;
            cndvVar.i = audeVarA;
            cndvVar.c = 1;
            Object objM = awnfVar.m(str, cndvVar);
            if (objM == fcylVar) {
                return fcylVar;
            }
            obj = objM;
            audgVar2 = audgVar;
            audeVar = audeVarA;
            audeVar2 = audeVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            audeVar = cndvVar.i;
            aude audeVar3 = cndvVar.h;
            aude audeVar4 = cndvVar.g;
            audg audgVar3 = cndvVar.f;
            Instant instant2 = cndvVar.e;
            ezol ezolVar2 = cndvVar.d;
            fctl.b(obj2);
            audeVarA = audeVar3;
            ezolVar = ezolVar2;
            audgVar2 = audgVar3;
            audeVar2 = audeVar4;
            instant = instant2;
            obj = obj2;
        }
        audeVar.e(awou.b((awpx) obj));
        if (ezolVar != null) {
            aufa aufaVar = (aufa) aufb.a.createBuilder();
            aufaVar.getClass();
            Object objFM = new cnbb().fH().fM(ezolVar);
            if (objFM == null) {
                throw new IllegalStateException("Required value was null.");
            }
            aufc.b((aubq) objFM, aufaVar);
            aufc.c(evxd.b(instant), aufaVar);
            aufb aufbVarA = aufc.a(aufaVar);
            audb audbVar = audeVarA.a;
            audbVar.copyOnWrite();
            audc audcVar = (audc) audbVar.instance;
            evsy evsyVar = audc.a;
            audcVar.r = aufbVarA;
            audcVar.d |= 1024;
        }
        audeVarA.c(this.h);
        audgVar2.getClass();
        audb audbVar2 = audeVarA.a;
        audbVar2.copyOnWrite();
        audc audcVar2 = (audc) audbVar2.instance;
        evsy evsyVar2 = audc.a;
        audcVar2.v = audgVar2;
        audcVar2.d |= 16384;
        return audeVar2.a();
    }

    /* JADX DEBUG: Class process forced to load method for inline: auie.a(auic):auid */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v14, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, eqdo eqdoVar, evqs evqsVar, fcxy fcxyVar) throws Throwable {
        cndw cndwVar;
        Object obj;
        aude audeVar;
        Iterable iterable;
        aude audeVar2;
        ArrayList arrayList;
        aude audeVar3;
        if (fcxyVar instanceof cndw) {
            cndwVar = (cndw) fcxyVar;
            int i = cndwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cndwVar.e = i - Integer.MIN_VALUE;
            } else {
                cndwVar = new cndw(this, fcxyVar);
            }
        }
        Object obj2 = cndwVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cndwVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            aude audeVarA = audd.a((audb) audc.c.createBuilder());
            Iterable iterableA = cnct.a(eqdoVar);
            List list = cndt.a;
            ArrayList arrayList2 = new ArrayList();
            fcue fcueVar = new fcue((fcuh) list);
            while (fcueVar.hasNext()) {
                Object next = fcueVar.next();
                if (((aucp) next) != aucp.UNKNOWN_TYPE) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                iterableA.getClass();
                if (!fcva.az(iterableA, (aucp) obj3)) {
                    arrayList3.add(obj3);
                }
            }
            audeVarA.b(str);
            awnf awnfVar = this.k;
            cndwVar.a = evqsVar;
            cndwVar.f = audeVarA;
            cndwVar.g = audeVarA;
            cndwVar.i = (ekoe) iterableA;
            cndwVar.b = arrayList3;
            cndwVar.h = audeVarA;
            cndwVar.e = 1;
            Object objM = awnfVar.m(str, cndwVar);
            if (objM == fcylVar) {
                return fcylVar;
            }
            obj = evqsVar;
            audeVar = audeVarA;
            obj2 = objM;
            iterable = iterableA;
            audeVar2 = audeVar;
            arrayList = arrayList3;
            audeVar3 = audeVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            audeVar2 = cndwVar.h;
            Object obj4 = cndwVar.b;
            iterable = cndwVar.i;
            audeVar = cndwVar.g;
            audeVar3 = cndwVar.f;
            obj = cndwVar.a;
            fctl.b(obj2);
            arrayList = obj4;
        }
        audeVar2.e(awou.b((awpx) obj2));
        audb audbVar = audeVar.a;
        new evsz(((audc) audbVar.instance).i, audc.a);
        iterable.getClass();
        audbVar.b(iterable);
        new evsz(((audc) audbVar.instance).j, audc.b);
        arrayList.getClass();
        audbVar.d(arrayList);
        audeVar.c(this.h);
        if (this.f.a()) {
            auic auicVar = (auic) auid.a.createBuilder();
            auicVar.getClass();
            auie.b((evqs) obj, auicVar);
            auid auidVarA = auie.a(auicVar);
            audbVar.copyOnWrite();
            audc audcVar = (audc) audbVar.instance;
            audcVar.u = auidVarA;
            audcVar.d |= 8192;
        }
        return audeVar3.a();
    }

    /* JADX DEBUG: Class process forced to load method for inline: audp.a(audn):audo */
    /* JADX DEBUG: Class process forced to load method for inline: audx.a(audv):audw */
    /* JADX DEBUG: Class process forced to load method for inline: auel.a(aueh):auek */
    /* JADX DEBUG: Class process forced to load method for inline: auew.a(aues):auet */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(eqds eqdsVar, ezol ezolVar, Instant instant, audg audgVar, fcxy fcxyVar) throws Throwable {
        cndx cndxVar;
        aufb aufbVarA;
        eqds eqdsVar2;
        audg audgVar2;
        audm audmVar;
        audm audmVar2;
        audm audmVar3;
        if (fcxyVar instanceof cndx) {
            cndxVar = (cndx) fcxyVar;
            int i = cndxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cndxVar.c = i - Integer.MIN_VALUE;
            } else {
                cndxVar = new cndx(this, fcxyVar);
            }
        }
        Object obj = cndxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cndxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            audm audmVarA = audl.a((audj) audk.b.createBuilder());
            if (ezolVar != null) {
                aufa aufaVar = (aufa) aufb.a.createBuilder();
                aufaVar.getClass();
                aubq aubqVarA = ((asqx) this.i.b()).a(ezolVar.c, false);
                aubqVarA.getClass();
                aufc.b(aubqVarA, aufaVar);
                aufc.c(evxd.b(instant), aufaVar);
                aufbVarA = aufc.a(aufaVar);
            } else {
                aufbVarA = null;
            }
            audmVarA.m();
            Iterable iterableA = cnct.a(eqdsVar.c);
            iterableA.getClass();
            audmVarA.k(iterableA);
            aues auesVar = (aues) auet.a.createBuilder();
            auesVar.getClass();
            eqed eqedVar = eqdsVar.b;
            auew.b(eqedVar.a, auesVar);
            if (aufbVarA != null) {
                auesVar.copyOnWrite();
                auet auetVar = (auet) auesVar.instance;
                auetVar.d = aufbVarA;
                auetVar.b |= 2;
            }
            audmVarA.i(auew.a(auesVar));
            audmVarA.e(cnaq.a(eqedVar.c));
            audn audnVar = (audn) audo.a.createBuilder();
            audnVar.getClass();
            audp.b(eqedVar.d.b, audnVar);
            if (aufbVarA != null) {
                audnVar.copyOnWrite();
                audo audoVar = (audo) audnVar.instance;
                audoVar.d = aufbVarA;
                audoVar.b |= 2;
            }
            audmVarA.g(audp.a(audnVar));
            if (this.g.a()) {
                eqdw eqdwVar = eqedVar.e;
                if (eqdwVar instanceof eqdv) {
                    audv audvVar = (audv) audw.a.createBuilder();
                    audvVar.getClass();
                    String string = ((eqdv) eqdwVar).a.toString();
                    string.getClass();
                    audx.b(string, audvVar);
                    audmVarA.h(audx.a(audvVar));
                }
            }
            audmVarA.c(this.h);
            ezol ezolVar2 = eqdsVar.a.a;
            String str = ezolVar2.c;
            str.getClass();
            audmVarA.b(str);
            awnf awnfVar = this.k;
            cndxVar.d = eqdsVar;
            cndxVar.e = audgVar;
            cndxVar.f = audmVarA;
            cndxVar.g = audmVarA;
            cndxVar.h = aufbVarA;
            cndxVar.i = audmVarA;
            cndxVar.c = 1;
            Object objL = awnfVar.l(ezolVar2, cndxVar);
            if (objL == fcylVar) {
                return fcylVar;
            }
            eqdsVar2 = eqdsVar;
            audgVar2 = audgVar;
            audmVar = audmVarA;
            audmVar2 = audmVar;
            obj = objL;
            audmVar3 = audmVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            audmVar = cndxVar.i;
            aufbVarA = cndxVar.h;
            audmVar3 = cndxVar.g;
            audmVar2 = cndxVar.f;
            audgVar2 = cndxVar.e;
            eqdsVar2 = cndxVar.d;
            fctl.b(obj);
        }
        audmVar.f(awou.b((awpx) obj));
        asqx asqxVar = (asqx) this.i.b();
        eqdr eqdrVar = eqdsVar2.a;
        aubq aubqVarA2 = asqxVar.a(((URI) eqdrVar.b.get()).toString(), true);
        aubqVarA2.getClass();
        audmVar3.d(aubqVarA2);
        audmVar3.n();
        ejvj ejvjVarFH = new cnbb().fH();
        ekhx ekhxVar = eqdsVar2.d;
        ArrayList arrayList = new ArrayList(fcva.p(ekhxVar, 10));
        Iterator<E> it = ekhxVar.iterator();
        while (it.hasNext()) {
            Object objFM = ejvjVarFH.fM(((eqea) it.next()).b());
            if (objFM == null) {
                throw new IllegalStateException("Required value was null.");
            }
            aueh auehVar = (aueh) auek.a.createBuilder();
            auehVar.getClass();
            auel.b((aubq) objFM, auehVar);
            auel.c(auej.JOINED, auehVar);
            if (aufbVarA != null) {
                auehVar.copyOnWrite();
                auek auekVar = (auek) auehVar.instance;
                auekVar.e = aufbVarA;
                auekVar.b |= 4;
            }
            arrayList.add(auel.a(auehVar));
        }
        audmVar3.l(arrayList);
        if (this.f.a()) {
            auic auicVar = (auic) auid.a.createBuilder();
            auicVar.getClass();
            evqs evqsVar = eqdrVar.a.e;
            evqsVar.getClass();
            auie.b(evqsVar, auicVar);
            audmVar3.j(auie.a(auicVar));
        }
        audgVar2.getClass();
        audj audjVar = audmVar3.a;
        audjVar.copyOnWrite();
        audk audkVar = (audk) audjVar.instance;
        evsy evsyVar = audk.a;
        audkVar.p = audgVar2;
        audkVar.c |= 2048;
        return audmVar2.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfa
    public final Object d(ezol ezolVar, eqee eqeeVar, ezol ezolVar2, Instant instant, eqfu eqfuVar, fcxy fcxyVar) {
        Object objA = eicj.a(this.j, new cndz(ezolVar, ezolVar2, eqeeVar, this, instant, eqfuVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfa
    public final Object e(ezol ezolVar, Iterable iterable, ezol ezolVar2, Instant instant, eqfu eqfuVar, fcxy fcxyVar) {
        Object objA = eicj.a(this.j, new cnea(ezolVar, ezolVar2, this, instant, eqfuVar, iterable, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfa
    public final Object f(ezol ezolVar, Iterable iterable, ezol ezolVar2, Instant instant, eqfu eqfuVar, fcxy fcxyVar) {
        Object objA = eicj.a(this.j, new cneb(ezolVar, ezolVar2, this, instant, eqfuVar, iterable, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfa
    public final Object g(eqds eqdsVar, ezol ezolVar, Instant instant, eqfu eqfuVar, fcxy fcxyVar) {
        Object objA = eicj.a(this.j, new cnec(eqdsVar, this, ezolVar, instant, eqfuVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfa
    public final Object h(ezol ezolVar, ezol ezolVar2, Instant instant, eqfu eqfuVar, fcxy fcxyVar) {
        Object objA = eicj.a(this.j, new cned(ezolVar, ezolVar2, this, instant, eqfuVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (r8 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0084, code lost:
    
        if (r8 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(audc audcVar, String str, fcxy fcxyVar) throws Throwable {
        cnee cneeVar;
        aubl aublVar;
        if (fcxyVar instanceof cnee) {
            cneeVar = (cnee) fcxyVar;
            int i = cneeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cneeVar.c = i - Integer.MIN_VALUE;
            } else {
                cneeVar = new cnee(this, fcxyVar);
            }
        }
        Object objC = cneeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cneeVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (this.f.a()) {
                asrc asrcVar = this.c;
                aueg auegVarA = auef.a((aued) auee.a.createBuilder());
                auegVarA.d(auegVarA.b(), audcVar);
                eiju eijuVarE = asrcVar.e(auegVarA.a());
                eijuVarE.getClass();
                cneeVar.d = str;
                cneeVar.c = 1;
                objC = fdxs.c(eijuVarE, cneeVar);
            } else {
                eiju eijuVarC = this.c.c(audcVar);
                eijuVarC.getClass();
                cneeVar.d = str;
                cneeVar.c = 2;
                objC = fdxs.c(eijuVarC, cneeVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            str = cneeVar.d;
            fctl.b(objC);
            aublVar = (aubl) objC;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = cneeVar.d;
            fctl.b(objC);
            aublVar = (aubl) objC;
        }
        aublVar.getClass();
        cnds.a(aublVar, str);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfa
    public final Object j(ezol ezolVar, eqdo eqdoVar, fcxy fcxyVar) {
        Object objA = eicj.a(this.j, new cndy(ezolVar, this, eqdoVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Class process forced to load method for inline: audh.a(audf):audg */
    /* JADX DEBUG: Class process forced to load method for inline: cbtn.a(java.lang.String):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object k(eqfu eqfuVar) {
        if (!this.l.a()) {
            audf audfVar = (audf) audg.a.createBuilder();
            audfVar.getClass();
            return audh.a(audfVar);
        }
        if (!this.m.b.a()) {
            audf audfVar2 = (audf) audg.a.createBuilder();
            audfVar2.getClass();
            return audh.a(audfVar2);
        }
        if (!(eqfuVar instanceof cbtm)) {
            cbtn.a("Opaque data is not E2EE OpaqueData.");
            audf audfVar3 = (audf) audg.a.createBuilder();
            audfVar3.getClass();
            return audh.a(audfVar3);
        }
        cbtm cbtmVar = (cbtm) eqfuVar;
        eyya eyyaVar = cbtmVar.b;
        eyxz eyxzVar = (eyxz) eyya.a.createBuilder();
        eyxzVar.getClass();
        evsn evsnVarBuild = eyxzVar.build();
        evsnVarBuild.getClass();
        if (fdbq.f(eyyaVar, (eyya) evsnVarBuild)) {
            cbtn.a("serverMlsControlMessage is empty.");
            audf audfVar4 = (audf) audg.a.createBuilder();
            audfVar4.getClass();
            return audh.a(audfVar4);
        }
        ekrw ekrwVarE = cbtn.a.e();
        ekrwVarE.X(eksq.a, "BugleE2ee");
        ekrd ekrdVar = (ekrd) ekrwVarE;
        ekrdVar.X(cqnc.S, "E2eeOpaqueDataConverter");
        String str = cbtmVar.a;
        ekrdVar.X(cqnc.e, str);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/group/E2eeOpaqueDataConverter", "convert", 40, "E2eeOpaqueDataConverter.kt")).q("Converting opaqueData to groupEventOpaqueData.");
        audf audfVar5 = (audf) audg.a.createBuilder();
        audfVar5.getClass();
        audfVar5.copyOnWrite();
        audg audgVar = (audg) audfVar5.instance;
        audgVar.b |= 1;
        audgVar.c = str;
        audfVar5.copyOnWrite();
        audg audgVar2 = (audg) audfVar5.instance;
        audgVar2.d = eyyaVar;
        audgVar2.b |= 2;
        return audh.a(audfVar5);
    }
}
