package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnam {
    public final fdjx a;
    private final fcsu b;
    private final fcsu c;
    private final awnf d;
    private final ardl e;
    private final ardo f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnam(fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar, awnf awnfVar, ardl ardlVar, ardo ardoVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        awnfVar.getClass();
        ardlVar.getClass();
        ardoVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.a = fdjxVar;
        this.d = awnfVar;
        this.e = ardlVar;
        this.f = ardoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object c(cnam cnamVar, List list, aubq aubqVar, fcxy fcxyVar) {
        return cnamVar.b(list, aubqVar, fcvo.a, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(eqds eqdsVar, aubq aubqVar, fcxy fcxyVar) {
        return c(this, fcva.b(eqdsVar), aubqVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v16, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v2, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r15v2, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v14, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0304, code lost:
    
        if (r1 == r3) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x018a A[LOOP:1: B:34:0x0184->B:36:0x018a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00f4 -> B:26:0x00fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0282 -> B:49:0x0285). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, aubq aubqVar, List list2, fcxy fcxyVar) throws Throwable {
        cnal cnalVar;
        ArrayList arrayList;
        Iterator it;
        aubq aubqVar2;
        cnal cnalVar2;
        List list3;
        aubq aubqVar3;
        Iterator it2;
        ArrayList arrayList2;
        Collection collection;
        if (fcxyVar instanceof cnal) {
            cnalVar = (cnal) fcxyVar;
            int i = cnalVar.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnalVar.k = i - Integer.MIN_VALUE;
            } else {
                cnalVar = new cnal(this, fcxyVar);
            }
        }
        Object objC = cnalVar.i;
        fcyl fcylVar = fcyl.a;
        int i2 = cnalVar.k;
        boolean z = true;
        z = true;
        if (i2 == 0) {
            fctl.b(objC);
            if (!this.e.a()) {
                throw new IllegalStateException("Should be called with enabling EnableGroupPrimitiveForTachygramGroupNotification.");
            }
            arrayList = new ArrayList(fcva.p(list, 10));
            it = list.iterator();
            aubqVar2 = aubqVar;
            cnalVar2 = cnalVar;
            list3 = list2;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objC);
                    objC.getClass();
                    return objC;
                }
                collection = (Collection) cnalVar.g;
                aude audeVarA = (aude) cnalVar.f;
                aude audeVar = (aude) cnalVar.e;
                aude audeVar2 = (aude) cnalVar.d;
                Object obj = cnalVar.c;
                Object obj2 = cnalVar.b;
                Object obj3 = cnalVar.a;
                aubqVar3 = cnalVar.l;
                fctl.b(objC);
                Iterator it3 = obj;
                Collection collection2 = obj2;
                ArrayList arrayList3 = obj3;
                audeVarA.e(awou.b((awpx) objC));
                audeVar.i();
                audeVar.g(aubqVar3);
                audeVar.c(aubqVar3);
                collection.add(audeVar2.a());
                collection = collection2;
                it2 = it3;
                arrayList2 = arrayList3;
                if (it2.hasNext()) {
                    eqdr eqdrVar = (eqdr) it2.next();
                    audeVarA = audd.a((audb) audc.c.createBuilder());
                    ezol ezolVar = eqdrVar.a;
                    String str = ezolVar.c;
                    str.getClass();
                    audeVarA.b(str);
                    awnf awnfVar = this.d;
                    cnalVar.l = aubqVar3;
                    cnalVar.a = arrayList2;
                    cnalVar.b = collection;
                    cnalVar.c = it2;
                    cnalVar.d = audeVarA;
                    cnalVar.e = audeVarA;
                    cnalVar.f = audeVarA;
                    cnalVar.g = collection;
                    cnalVar.h = null;
                    cnalVar.k = 2;
                    objC = awnfVar.l(ezolVar, cnalVar);
                    if (objC != fcylVar) {
                        collection2 = collection;
                        audeVar = audeVarA;
                        audeVar2 = audeVar;
                        it3 = it2;
                        arrayList3 = arrayList2;
                        audeVarA.e(awou.b((awpx) objC));
                        audeVar.i();
                        audeVar.g(aubqVar3);
                        audeVar.c(aubqVar3);
                        collection.add(audeVar2.a());
                        collection = collection2;
                        it2 = it3;
                        arrayList2 = arrayList3;
                        if (it2.hasNext()) {
                            asrc asrcVar = (asrc) this.c.b();
                            aueg auegVarA = auef.a((aued) auee.a.createBuilder());
                            auegVarA.c();
                            arrayList2.getClass();
                            aued auedVar = auegVarA.a;
                            auedVar.copyOnWrite();
                            auee aueeVar = (auee) auedVar.instance;
                            aueeVar.b();
                            evpz.addAll(arrayList2, aueeVar.b);
                            auegVarA.b();
                            collection.getClass();
                            auedVar.copyOnWrite();
                            auee aueeVar2 = (auee) auedVar.instance;
                            aueeVar2.a();
                            evpz.addAll(collection, aueeVar2.c);
                            eiju eijuVarE = asrcVar.e(auegVarA.a());
                            eijuVarE.getClass();
                            cnalVar.l = null;
                            cnalVar.a = null;
                            cnalVar.b = null;
                            cnalVar.c = null;
                            cnalVar.d = null;
                            cnalVar.e = null;
                            cnalVar.f = null;
                            cnalVar.g = null;
                            cnalVar.h = null;
                            cnalVar.k = 3;
                            objC = fdxs.c(eijuVarE, cnalVar);
                        }
                    }
                }
                return fcylVar;
            }
            Object obj4 = cnalVar.h;
            audm audmVar = (audm) cnalVar.g;
            audm audmVar2 = (audm) cnalVar.f;
            audm audmVar3 = (audm) cnalVar.e;
            eqds eqdsVar = (eqds) cnalVar.d;
            Object obj5 = cnalVar.c;
            Object obj6 = cnalVar.b;
            Object obj7 = cnalVar.a;
            aubq aubqVar4 = cnalVar.l;
            fctl.b(objC);
            cnal cnalVar3 = cnalVar;
            list3 = obj7;
            Iterator it4 = obj5;
            eqds eqdsVar2 = eqdsVar;
            audm audmVar4 = audmVar3;
            audm audmVar5 = audmVar2;
            audm audmVar6 = audmVar;
            ArrayList arrayList4 = obj4;
            ArrayList arrayList5 = obj6;
            audmVar6.f(awou.b((awpx) objC));
            asqx asqxVar = (asqx) this.b.b();
            eqdr eqdrVar2 = eqdsVar2.a;
            aubq aubqVarA = asqxVar.a(((URI) eqdrVar2.b.get()).toString(), z);
            aubqVarA.getClass();
            audmVar5.d(aubqVarA);
            aues auesVar = (aues) auet.a.createBuilder();
            auesVar.getClass();
            eqed eqedVar = eqdsVar2.b;
            auew.b(eqedVar.a, auesVar);
            audmVar5.i(auew.a(auesVar));
            audmVar5.n();
            ArrayList<aubq> arrayList6 = new ArrayList();
            Iterator<E> it5 = eqdsVar2.d.iterator();
            while (it5.hasNext()) {
                aubq aubqVar5 = (aubq) new cnbb().fH().fM(((eqea) it5.next()).b());
                if (aubqVar5 != null) {
                    arrayList6.add(aubqVar5);
                }
            }
            ArrayList arrayList7 = new ArrayList(fcva.p(arrayList6, 10));
            for (aubq aubqVar6 : arrayList6) {
                aueh auehVar = (aueh) auek.a.createBuilder();
                auehVar.getClass();
                auel.b(aubqVar6, auehVar);
                auel.c(auej.JOINED, auehVar);
                arrayList7.add(auel.a(auehVar));
            }
            audmVar5.l(arrayList7);
            audmVar5.c(aubqVar4);
            audn audnVar = (audn) audo.a.createBuilder();
            audnVar.getClass();
            audp.b(eqedVar.d.b, audnVar);
            audmVar5.g(audp.a(audnVar));
            if (this.f.a()) {
                eqdw eqdwVar = eqedVar.e;
                if (eqdwVar instanceof eqdv) {
                    audv audvVar = (audv) audw.a.createBuilder();
                    audvVar.getClass();
                    String string = ((eqdv) eqdwVar).a.toString();
                    string.getClass();
                    audx.b(string, audvVar);
                    audmVar5.h(audx.a(audvVar));
                }
            }
            audmVar5.e(cnaq.a(eqedVar.c));
            auic auicVar = (auic) auid.a.createBuilder();
            auicVar.getClass();
            evqs evqsVar = eqdrVar2.a.e;
            evqsVar.getClass();
            auie.b(evqsVar, auicVar);
            audmVar5.j(auie.a(auicVar));
            arrayList4.add(audmVar4.a());
            aubqVar2 = aubqVar4;
            cnalVar2 = cnalVar3;
            arrayList = arrayList5;
            it = it4;
            z = true;
            if (it.hasNext()) {
                eqds eqdsVar3 = (eqds) it.next();
                audm audmVarA = audl.a((audj) audk.b.createBuilder());
                audmVarA.m();
                Iterable iterableA = cnct.a(eqdsVar3.c);
                iterableA.getClass();
                audmVarA.k(iterableA);
                ezol ezolVar2 = eqdsVar3.a.a;
                String str2 = ezolVar2.c;
                str2.getClass();
                audmVarA.b(str2);
                awnf awnfVar2 = this.d;
                cnalVar2.l = aubqVar2;
                cnalVar2.a = list3;
                cnalVar2.b = arrayList;
                cnalVar2.c = it;
                cnalVar2.d = eqdsVar3;
                cnalVar2.e = audmVarA;
                cnalVar2.f = audmVarA;
                cnalVar2.g = audmVarA;
                cnalVar2.h = arrayList;
                cnalVar2.k = z ? 1 : 0;
                Object objL = awnfVar2.l(ezolVar2, cnalVar2);
                if (objL != fcylVar) {
                    ArrayList arrayList8 = arrayList;
                    audmVar5 = audmVarA;
                    it4 = it;
                    aubqVar4 = aubqVar2;
                    cnalVar3 = cnalVar2;
                    arrayList4 = arrayList8;
                    objC = objL;
                    eqdsVar2 = eqdsVar3;
                    audmVar6 = audmVar5;
                    audmVar4 = audmVar6;
                    arrayList5 = arrayList8;
                    audmVar6.f(awou.b((awpx) objC));
                    asqx asqxVar2 = (asqx) this.b.b();
                    eqdr eqdrVar22 = eqdsVar2.a;
                    aubq aubqVarA2 = asqxVar2.a(((URI) eqdrVar22.b.get()).toString(), z);
                    aubqVarA2.getClass();
                    audmVar5.d(aubqVarA2);
                    aues auesVar2 = (aues) auet.a.createBuilder();
                    auesVar2.getClass();
                    eqed eqedVar2 = eqdsVar2.b;
                    auew.b(eqedVar2.a, auesVar2);
                    audmVar5.i(auew.a(auesVar2));
                    audmVar5.n();
                    ArrayList<aubq> arrayList62 = new ArrayList();
                    Iterator<E> it52 = eqdsVar2.d.iterator();
                    while (it52.hasNext()) {
                    }
                    ArrayList arrayList72 = new ArrayList(fcva.p(arrayList62, 10));
                    while (r1.hasNext()) {
                    }
                    audmVar5.l(arrayList72);
                    audmVar5.c(aubqVar4);
                    audn audnVar2 = (audn) audo.a.createBuilder();
                    audnVar2.getClass();
                    audp.b(eqedVar2.d.b, audnVar2);
                    audmVar5.g(audp.a(audnVar2));
                    if (this.f.a()) {
                    }
                    audmVar5.e(cnaq.a(eqedVar2.c));
                    auic auicVar2 = (auic) auid.a.createBuilder();
                    auicVar2.getClass();
                    evqs evqsVar2 = eqdrVar22.a.e;
                    evqsVar2.getClass();
                    auie.b(evqsVar2, auicVar2);
                    audmVar5.j(auie.a(auicVar2));
                    arrayList4.add(audmVar4.a());
                    aubqVar2 = aubqVar4;
                    cnalVar2 = cnalVar3;
                    arrayList = arrayList5;
                    it = it4;
                    z = true;
                    if (it.hasNext()) {
                        ArrayList arrayList9 = new ArrayList(fcva.p(list3, 10));
                        aubqVar3 = aubqVar2;
                        it2 = list3.iterator();
                        cnalVar = cnalVar2;
                        arrayList2 = arrayList;
                        collection = arrayList9;
                        if (it2.hasNext()) {
                        }
                    }
                }
                return fcylVar;
            }
        }
    }
}
