package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnhg implements eqhs {
    private static final ejvj b = new cnaf().fH();
    private static final ejvj c = new cnbb().fH();
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/tachygram/chat/TachygramTransportMessageHandlerChapiAdapter");
    public final awjh a;
    private final asrc e;
    private final fcsu f;
    private final fcsu g;
    private final cnck h;
    private final cnas i;
    private final cnlh j;
    private final awxo k;
    private final awnf l;
    private final awjd m;
    private final arph n;
    private final fdjx o;
    private final aqnx p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnhg(asrc asrcVar, fcsu fcsuVar, fcsu fcsuVar2, cnck cnckVar, cnas cnasVar, cnlh cnlhVar, awxo awxoVar, awjh awjhVar, awnf awnfVar, awjd awjdVar, arph arphVar, fdjx fdjxVar, fcyh fcyhVar, ains ainsVar, aqnx aqnxVar) {
        asrcVar.getClass();
        fcsuVar.getClass();
        cnckVar.getClass();
        cnasVar.getClass();
        cnlhVar.getClass();
        awxoVar.getClass();
        awjhVar.getClass();
        awnfVar.getClass();
        awjdVar.getClass();
        arphVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        ainsVar.getClass();
        this.e = asrcVar;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.h = cnckVar;
        this.i = cnasVar;
        this.j = cnlhVar;
        this.k = awxoVar;
        this.a = awjhVar;
        this.l = awnfVar;
        this.m = awjdVar;
        this.n = arphVar;
        this.o = fdjxVar;
        this.p = aqnxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.eqhs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, eqeq eqeqVar, Instant instant, fcxy fcxyVar) throws Throwable {
        cnhe cnheVar;
        if (fcxyVar instanceof cnhe) {
            cnheVar = (cnhe) fcxyVar;
            int i = cnheVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnheVar.c = i - Integer.MIN_VALUE;
            } else {
                cnheVar = new cnhe(this, fcxyVar);
            }
        }
        Object obj = cnheVar.a;
        Object obj2 = fcyl.a;
        int i2 = cnheVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (list.isEmpty()) {
                    throw new IllegalArgumentException("Incoming messages list should not be empty.");
                }
                cnheVar.d = eqeqVar;
                cnheVar.c = 1;
                if (e(list, eqeqVar, instant, cnheVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eqeqVar = cnheVar.d;
                fctl.b(obj);
            }
            return fctx.a;
        } catch (cnfx e) {
            ekrw ekrwVarJ = d.j();
            ekrwVarJ.X(eksq.a, "BugleTachygram");
            ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
            ekrdVar.X(cqnc.e, eqeqVar.a);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramTransportMessageHandlerChapiAdapter", "handleMessages", 105, "TachygramTransportMessageHandlerChapiAdapter.kt")).q("Transient failure to process incoming Tachygram message");
            throw e;
        } catch (Throwable th) {
            ekrw ekrwVarI = d.i();
            ekrwVarI.X(eksq.a, "BugleTachygram");
            ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarI).g(th);
            ekrdVar2.X(cqnc.e, eqeqVar.a);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramTransportMessageHandlerChapiAdapter", "handleMessages", 114, "TachygramTransportMessageHandlerChapiAdapter.kt")).q("Failed to process incoming Tachygram message");
            throw th;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: eygb.a(eyfy):evwo */
    /* JADX DEBUG: Class process forced to load method for inline: eygf.c(eygc):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r10v16. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r10v2. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v10. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v13. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v21. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v28. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v31. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v11. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v9. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x027c A[LOOP:1: B:69:0x0276->B:71:0x027c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02c9 A[LOOP:2: B:73:0x02c3->B:75:0x02c9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v0, types: [cnhg] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Iterable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, eqeq eqeqVar, Instant instant, fcxy fcxyVar) throws Throwable {
        cngy cngyVar;
        aufj aufjVarA;
        fdkf fdkfVarB;
        List list2;
        Instant instant2;
        aufj aufjVar;
        Object objH;
        aufj aufjVar2;
        aufj aufjVar3;
        Instant instant3;
        Object obj;
        eqeq eqeqVar2;
        eqeq eqeqVar3;
        aufj aufjVar4;
        fdkf fdkfVar;
        aufj aufjVar5;
        aufj aufjVar6;
        Instant instant4;
        Object obj2;
        aufj aufjVar7;
        aufj aufjVar8;
        Instant instant5;
        aubq aubqVar;
        aufj aufjVar9;
        aufj aufjVar10;
        aufj aufjVar11;
        eqeq eqeqVar4;
        ?? r3;
        String str;
        ekqh it;
        Iterator it2;
        ezol ezolVar;
        String str2;
        eqeq eqeqVar5 = eqeqVar;
        if (fcxyVar instanceof cngy) {
            cngyVar = (cngy) fcxyVar;
            int i = cngyVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cngyVar.e = i - Integer.MIN_VALUE;
            } else {
                cngyVar = new cngy(this, fcxyVar);
            }
        }
        Object objC = cngyVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cngyVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            aufjVarA = aufi.a((aufe) aufh.b.createBuilder());
            fdkfVarB = fdin.b(this.o, eicg.a(fcyi.a), fdjz.a, new cngz(null, this, eqeqVar5));
            if (this.n.a()) {
                awxo awxoVar = this.k;
                ezol ezolVar2 = eqeqVar5.c;
                list2 = list;
                cngyVar.a = list2;
                cngyVar.f = eqeqVar5;
                cngyVar.g = instant;
                cngyVar.h = aufjVarA;
                cngyVar.i = aufjVarA;
                cngyVar.b = fdkfVarB;
                cngyVar.e = 1;
                objH = awxoVar.h(ezolVar2, cngyVar);
                if (objH != fcylVar) {
                    instant2 = instant;
                    aufjVar = aufjVarA;
                }
                return fcylVar;
            }
            list2 = list;
            instant2 = instant;
            aufjVar = aufjVarA;
            if (cngx.a(eqeqVar5)) {
                Instant instant6 = instant2;
                aufjVar2 = aufjVarA;
                aufjVar3 = aufjVar;
                instant3 = instant6;
                obj = list2;
                eqeqVar2 = eqeqVar5;
                cngyVar.a = obj;
                cngyVar.f = eqeqVar2;
                cngyVar.g = instant3;
                cngyVar.h = aufjVar3;
                cngyVar.i = aufjVar2;
                cngyVar.b = null;
                cngyVar.j = null;
                cngyVar.e = 3;
                objC = fdkfVarB.c(cngyVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            }
            ezol ezolVar3 = eqeqVar5.f;
            if (ezolVar3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            awnf awnfVar = this.l;
            cngyVar.a = list2;
            cngyVar.f = eqeqVar5;
            cngyVar.g = instant2;
            cngyVar.h = aufjVar;
            cngyVar.i = aufjVarA;
            cngyVar.b = fdkfVarB;
            cngyVar.j = aufjVarA;
            cngyVar.e = 2;
            Object objL = awnfVar.l(ezolVar3, cngyVar);
            if (objL != fcylVar) {
                eqeqVar3 = eqeqVar5;
                aufjVar4 = aufjVarA;
                fdkfVar = fdkfVarB;
                objC = objL;
                obj = list2;
                aufjVar5 = aufjVar;
                instant3 = instant2;
                aufjVar2 = aufjVar4;
                aufjVar4.d(awou.b((awpx) objC));
                fdkfVarB = fdkfVar;
                aufjVar3 = aufjVar5;
                eqeqVar2 = eqeqVar3;
                cngyVar.a = obj;
                cngyVar.f = eqeqVar2;
                cngyVar.g = instant3;
                cngyVar.h = aufjVar3;
                cngyVar.i = aufjVar2;
                cngyVar.b = null;
                cngyVar.j = null;
                cngyVar.e = 3;
                objC = fdkfVarB.c(cngyVar);
                if (objC != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                aufjVar4 = cngyVar.j;
                fdkfVar = (fdkf) cngyVar.b;
                aufjVar2 = cngyVar.i;
                aufjVar5 = cngyVar.h;
                instant3 = cngyVar.g;
                eqeqVar3 = cngyVar.f;
                obj = cngyVar.a;
                fctl.b(objC);
                aufjVar4.d(awou.b((awpx) objC));
                fdkfVarB = fdkfVar;
                aufjVar3 = aufjVar5;
                eqeqVar2 = eqeqVar3;
                cngyVar.a = obj;
                cngyVar.f = eqeqVar2;
                cngyVar.g = instant3;
                cngyVar.h = aufjVar3;
                cngyVar.i = aufjVar2;
                cngyVar.b = null;
                cngyVar.j = null;
                cngyVar.e = 3;
                objC = fdkfVarB.c(cngyVar);
                if (objC != fcylVar) {
                    aufjVar6 = aufjVar2;
                    instant4 = instant3;
                    obj2 = obj;
                    awjl awjlVar = (awjl) objC;
                    aufjVar6.f(awjj.b(awjlVar));
                    cngyVar.a = obj2;
                    cngyVar.f = eqeqVar2;
                    cngyVar.g = instant4;
                    cngyVar.h = aufjVar3;
                    cngyVar.i = aufjVar6;
                    cngyVar.b = awjlVar;
                    cngyVar.j = aufjVar6;
                    cngyVar.e = 4;
                    objC = c(awjlVar, cngyVar);
                    if (objC != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i2 == 3) {
                aufjVar6 = cngyVar.i;
                aufjVar3 = cngyVar.h;
                instant4 = cngyVar.g;
                eqeqVar2 = cngyVar.f;
                obj2 = cngyVar.a;
                fctl.b(objC);
                awjl awjlVar2 = (awjl) objC;
                aufjVar6.f(awjj.b(awjlVar2));
                cngyVar.a = obj2;
                cngyVar.f = eqeqVar2;
                cngyVar.g = instant4;
                cngyVar.h = aufjVar3;
                cngyVar.i = aufjVar6;
                cngyVar.b = awjlVar2;
                cngyVar.j = aufjVar6;
                cngyVar.e = 4;
                objC = c(awjlVar2, cngyVar);
                if (objC != fcylVar) {
                    aufjVar7 = aufjVar3;
                    aufjVar8 = aufjVar6;
                    instant5 = instant4;
                    aubq aubqVar2 = (aubq) objC;
                    aubqVar2.getClass();
                    aufe aufeVar = aufjVar6.a;
                    aufeVar.copyOnWrite();
                    aufh aufhVar = (aufh) aufeVar.instance;
                    evsy evsyVar = aufh.a;
                    aufhVar.d = aubqVar2;
                    aufhVar.c |= 1;
                    aubqVar = ((aufh) aufjVar8.a.instance).d;
                    if (aubqVar == null) {
                    }
                    aubqVar.getClass();
                    cngyVar.a = obj2;
                    cngyVar.f = eqeqVar2;
                    cngyVar.g = instant5;
                    cngyVar.h = aufjVar7;
                    cngyVar.i = aufjVar8;
                    cngyVar.b = aufjVar8;
                    cngyVar.j = null;
                    cngyVar.e = 5;
                    objC = f(eqeqVar2, aubqVar, cngyVar);
                    if (objC != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aufjVar9 = (aufj) cngyVar.b;
                aufjVar10 = cngyVar.i;
                aufjVar11 = cngyVar.h;
                instant5 = cngyVar.g;
                eqeqVar4 = cngyVar.f;
                Object obj3 = cngyVar.a;
                fctl.b(objC);
                r3 = obj3;
                aubq aubqVar3 = (aubq) objC;
                aubqVar3.getClass();
                aufe aufeVar2 = aufjVar9.a;
                aufeVar2.copyOnWrite();
                aufh aufhVar2 = (aufh) aufeVar2.instance;
                evsy evsyVar2 = aufh.a;
                aufhVar2.f = aubqVar3;
                aufhVar2.c |= 8;
                Object objFM = c.fM(eqeqVar4.c);
                objFM.getClass();
                aufe aufeVar3 = aufjVar10.a;
                aufeVar3.copyOnWrite();
                aufh aufhVar3 = (aufh) aufeVar3.instance;
                aufhVar3.h = (aubq) objFM;
                aufhVar3.c |= 64;
                aufeVar3.copyOnWrite();
                aufh aufhVar4 = (aufh) aufeVar3.instance;
                aufhVar4.c |= 256;
                aufhVar4.j = eqeqVar4.a;
                str = "";
                if (cngx.a(eqeqVar4) && (ezolVar = eqeqVar4.f) != null && (str2 = ezolVar.c) != null) {
                    str = str2;
                }
                str.getClass();
                aufeVar3.copyOnWrite();
                aufh aufhVar5 = (aufh) aufeVar3.instance;
                aufhVar5.c |= 512;
                aufhVar5.k = str;
                ekgb ekgbVar = eqeqVar4.e;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                it = ekgbVar.iterator();
                it.getClass();
                while (it.hasNext()) {
                    eqem eqemVar = (eqem) it.next();
                    String str3 = eqemVar.a;
                    String str4 = eqemVar.b;
                    String str5 = eqemVar.c;
                    Object linkedHashMap2 = linkedHashMap.get(str3);
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap.put(str3, linkedHashMap2);
                    }
                    ((Map) linkedHashMap2).put(str4, str5);
                }
                eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
                eyfyVar.getClass();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str6 = (String) entry.getKey();
                    Map map = (Map) entry.getValue();
                    eygb.a(eyfyVar);
                    eygc eygcVar = (eygc) eyge.a.createBuilder();
                    eygcVar.getClass();
                    DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((eyge) eygcVar.instance).b)).getClass();
                    eygf.b(map, eygcVar);
                    eygb.c(str6, eygf.a(eygcVar), eyfyVar);
                }
                aufjVar10.c(eygb.b(eyfyVar));
                aufjVar10.b();
                ArrayList arrayList = new ArrayList(fcva.p((Iterable) r3, 10));
                it2 = r3.iterator();
                while (it2.hasNext()) {
                    Object objFM2 = b.fM((eqdb) it2.next());
                    objFM2.getClass();
                    arrayList.add((aubt) objFM2);
                }
                aufeVar3.copyOnWrite();
                aufh aufhVar6 = (aufh) aufeVar3.instance;
                aufhVar6.a();
                evpz.addAll(arrayList, aufhVar6.m);
                evvp evvpVarB = evxd.b(instant5);
                aufeVar3.copyOnWrite();
                aufh aufhVar7 = (aufh) aufeVar3.instance;
                aufhVar7.n = evvpVarB;
                aufhVar7.c |= 2048;
                elpg elpgVarA = cnbk.a();
                elpgVarA.getClass();
                aufeVar3.copyOnWrite();
                aufh aufhVar8 = (aufh) aufeVar3.instance;
                aufhVar8.o = elpgVarA;
                aufhVar8.c |= 4096;
                new evsz(aufhVar8.q, aufh.a);
                aufeVar3.a(fcva.g(aufg.POSITIVE_DELIVERY, aufg.DISPLAY, aufg.NEGATIVE_DELIVERY));
                return aufjVar11.a();
            }
            aufjVar6 = cngyVar.j;
            aufjVar8 = cngyVar.i;
            aufjVar7 = cngyVar.h;
            instant4 = cngyVar.g;
            eqeqVar2 = cngyVar.f;
            obj2 = cngyVar.a;
            fctl.b(objC);
            instant5 = instant4;
            aubq aubqVar22 = (aubq) objC;
            aubqVar22.getClass();
            aufe aufeVar4 = aufjVar6.a;
            aufeVar4.copyOnWrite();
            aufh aufhVar9 = (aufh) aufeVar4.instance;
            evsy evsyVar3 = aufh.a;
            aufhVar9.d = aubqVar22;
            aufhVar9.c |= 1;
            aubqVar = ((aufh) aufjVar8.a.instance).d;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            aubqVar.getClass();
            cngyVar.a = obj2;
            cngyVar.f = eqeqVar2;
            cngyVar.g = instant5;
            cngyVar.h = aufjVar7;
            cngyVar.i = aufjVar8;
            cngyVar.b = aufjVar8;
            cngyVar.j = null;
            cngyVar.e = 5;
            objC = f(eqeqVar2, aubqVar, cngyVar);
            if (objC != fcylVar) {
                aufjVar9 = aufjVar8;
                aufjVar10 = aufjVar9;
                aufjVar11 = aufjVar7;
                eqeqVar4 = eqeqVar2;
                r3 = obj2;
                aubq aubqVar32 = (aubq) objC;
                aubqVar32.getClass();
                aufe aufeVar22 = aufjVar9.a;
                aufeVar22.copyOnWrite();
                aufh aufhVar22 = (aufh) aufeVar22.instance;
                evsy evsyVar22 = aufh.a;
                aufhVar22.f = aubqVar32;
                aufhVar22.c |= 8;
                Object objFM3 = c.fM(eqeqVar4.c);
                objFM3.getClass();
                aufe aufeVar32 = aufjVar10.a;
                aufeVar32.copyOnWrite();
                aufh aufhVar32 = (aufh) aufeVar32.instance;
                aufhVar32.h = (aubq) objFM3;
                aufhVar32.c |= 64;
                aufeVar32.copyOnWrite();
                aufh aufhVar42 = (aufh) aufeVar32.instance;
                aufhVar42.c |= 256;
                aufhVar42.j = eqeqVar4.a;
                str = "";
                if (cngx.a(eqeqVar4)) {
                    str = str2;
                }
                str.getClass();
                aufeVar32.copyOnWrite();
                aufh aufhVar52 = (aufh) aufeVar32.instance;
                aufhVar52.c |= 512;
                aufhVar52.k = str;
                ekgb ekgbVar2 = eqeqVar4.e;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                it = ekgbVar2.iterator();
                it.getClass();
                while (it.hasNext()) {
                }
                eyfy eyfyVar2 = (eyfy) eyga.a.createBuilder();
                eyfyVar2.getClass();
                while (r7.hasNext()) {
                }
                aufjVar10.c(eygb.b(eyfyVar2));
                aufjVar10.b();
                ArrayList arrayList2 = new ArrayList(fcva.p((Iterable) r3, 10));
                it2 = r3.iterator();
                while (it2.hasNext()) {
                }
                aufeVar32.copyOnWrite();
                aufh aufhVar62 = (aufh) aufeVar32.instance;
                aufhVar62.a();
                evpz.addAll(arrayList2, aufhVar62.m);
                evvp evvpVarB2 = evxd.b(instant5);
                aufeVar32.copyOnWrite();
                aufh aufhVar72 = (aufh) aufeVar32.instance;
                aufhVar72.n = evvpVarB2;
                aufhVar72.c |= 2048;
                elpg elpgVarA2 = cnbk.a();
                elpgVarA2.getClass();
                aufeVar32.copyOnWrite();
                aufh aufhVar82 = (aufh) aufeVar32.instance;
                aufhVar82.o = elpgVarA2;
                aufhVar82.c |= 4096;
                new evsz(aufhVar82.q, aufh.a);
                aufeVar32.a(fcva.g(aufg.POSITIVE_DELIVERY, aufg.DISPLAY, aufg.NEGATIVE_DELIVERY));
                return aufjVar11.a();
            }
            return fcylVar;
        }
        fdkf fdkfVar2 = (fdkf) cngyVar.b;
        aufjVarA = cngyVar.i;
        aufj aufjVar12 = cngyVar.h;
        instant2 = cngyVar.g;
        eqeq eqeqVar6 = cngyVar.f;
        ?? r14 = cngyVar.a;
        fctl.b(objC);
        fdkfVarB = fdkfVar2;
        eqeqVar5 = eqeqVar6;
        list2 = r14;
        aufjVar = aufjVar12;
        objH = objC;
        aufjVarA.e(awzn.b(((awxn) objH).b()));
        if (cngx.a(eqeqVar5)) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(awjl awjlVar, fcxy fcxyVar) throws Throwable {
        cnhb cnhbVar;
        if (fcxyVar instanceof cnhb) {
            cnhbVar = (cnhb) fcxyVar;
            int i = cnhbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnhbVar.c = i - Integer.MIN_VALUE;
            } else {
                cnhbVar = new cnhb(this, fcxyVar);
            }
        }
        Object objE = cnhbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cnhbVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            if (this.p.a()) {
                awjh awjhVar = this.a;
                cnhbVar.c = 1;
                Object objI = awjhVar.i(awjlVar, cnhbVar);
                if (objI != fcylVar) {
                    return objI;
                }
            } else {
                awjh awjhVar2 = this.a;
                cnhbVar.c = 2;
                objE = awjhVar2.e(awjlVar, cnhbVar);
                if (objE != fcylVar) {
                }
            }
        }
        if (i2 == 1) {
            fctl.b(objE);
            return objE;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
            return objE;
        }
        fctl.b(objE);
        awjf awjfVarA = this.m.a((awjb) objE);
        cnhbVar.c = 3;
        Object objA = awjfVarA.a(cnhbVar);
        return objA == fcylVar ? fcylVar : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v15, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ac, code lost:
    
        if (r15 == r1) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ezol ezolVar, final aubq aubqVar, aubq aubqVar2, fcxy fcxyVar) throws Throwable {
        cnhc cnhcVar;
        ezol ezolVar2;
        cnas cnasVar;
        aubq aubqVar3;
        ezol ezolVar3;
        cnar cnarVar;
        if (fcxyVar instanceof cnhc) {
            cnhcVar = (cnhc) fcxyVar;
            int i = cnhcVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnhcVar.e = i - Integer.MIN_VALUE;
            } else {
                cnhcVar = new cnhc(this, fcxyVar);
            }
        }
        Object objC = cnhcVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cnhcVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            final cnck cnckVar = this.h;
            final String str = ezolVar.c;
            eiju eijuVarH = eijx.g(new Callable() { // from class: cnbu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    eksp ekspVar = cnck.a;
                    bsbo bsboVarE = ParticipantsTable.e();
                    bsboVarE.A("needsGroupSync");
                    String[] strArr = boiv.a;
                    boiq boiqVar = new boiq(boiv.a);
                    botb botbVarE = botm.e();
                    final String str2 = str;
                    botbVarE.i(new Function() { // from class: cnbv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            botl botlVar = (botl) obj;
                            eksp ekspVar2 = cnck.a;
                            botlVar.E(str2);
                            int iIntValue = botm.g().intValue();
                            if (iIntValue < 40050) {
                                dqru.x("rcs_conference_uri", iIntValue);
                            }
                            botlVar.ap(new dqpj("conversations.rcs_conference_uri", 11, "sip:%"));
                            return botlVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bosz boszVarB = botbVarE.b();
                    bopq bopqVar = botm.c.a;
                    boic boicVar = boiv.c;
                    boiqVar.E(dqts.i(boszVarB, bopqVar, boicVar.a).g());
                    boiqVar.f(new Function() { // from class: cnbw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            boiu boiuVar = (boiu) obj;
                            eksp ekspVar2 = cnck.a;
                            auej auejVar = auej.JOINED;
                            boiuVar.ap(new dqty("conversation_to_participants.rcs_group_join_status", 1, Integer.valueOf(auejVar == null ? 0 : auejVar.e)));
                            return boiuVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bsboVarE.E(dqts.i(boiqVar.b(), boicVar.b, ParticipantsTable.c.a).g());
                    bsbx bsbxVar = new bsbx();
                    final aubq aubqVar4 = aubqVar;
                    bsbxVar.b(new Function() { // from class: cnbx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            bsbx bsbxVar2 = (bsbx) obj;
                            eksp ekspVar2 = cnck.a;
                            int iIntValue = ParticipantsTable.i().intValue();
                            if (iIntValue < 54040) {
                                dqru.x("comparable_destination", iIntValue);
                            }
                            aubq aubqVar5 = aubqVar4;
                            bsbxVar2.ap(new dqpn("participants.comparable_destination", 5));
                            bsbxVar2.r(aubqVar5.d);
                            return bsbxVar2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Function() { // from class: cnby
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            bsbx bsbxVar2 = (bsbx) obj;
                            eksp ekspVar2 = cnck.a;
                            int iIntValue = ParticipantsTable.i().intValue();
                            if (iIntValue < 54040) {
                                dqru.x("comparable_destination", iIntValue);
                            }
                            aubq aubqVar5 = aubqVar4;
                            bsbxVar2.ap(new dqpn("participants.comparable_destination", 6));
                            String str3 = aubqVar5.d;
                            int iIntValue2 = ParticipantsTable.i().intValue();
                            if (iIntValue2 < 54040) {
                                dqru.x("comparable_destination", iIntValue2);
                            }
                            bsbxVar2.ap(new dqpj("participants.comparable_destination", 1, String.valueOf(str3)));
                            return bsbxVar2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bsboVarE.g(bsbxVar);
                    return Boolean.valueOf(bsboVarE.b().h() == 0);
                }
            }, cnckVar.c).h(new ejvr() { // from class: cnca
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    Boolean bool = (Boolean) obj;
                    if (bool.booleanValue()) {
                        String str2 = str;
                        cnck cnckVar2 = cnckVar;
                        eksl ekslVar = (eksl) cnck.a.j();
                        ekslVar.X(cqnc.N, str2);
                        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramDatabaseOperations", "needsGroupSync", 150, "TachygramDatabaseOperations.java")).q("Group sync needed");
                        cnckVar2.b.c("Bugle.Tachygram.NeedsGroupSync.Counts");
                    }
                    return bool;
                }
            }, cnckVar.d);
            cnhcVar.a = ezolVar;
            cnhcVar.f = aubqVar2;
            cnhcVar.e = 1;
            objC = fdxs.c(eijuVarH, cnhcVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objC);
                return ((Optional) objC).get();
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cnarVar = (cnar) cnhcVar.a;
                    fctl.b(objC);
                    Object objOrElseThrow = ((Optional) objC).orElseThrow(new cnhd(cnarVar));
                    objOrElseThrow.getClass();
                    return objOrElseThrow;
                }
                ezolVar3 = (ezol) cnhcVar.a;
                fctl.b(objC);
                cnar cnarVar2 = (cnar) objC;
                eiju eijuVarC = ((cnhz) this.g.b()).c(ezolVar3);
                cnhcVar.a = cnarVar2;
                cnhcVar.e = 5;
                objC = fdxs.c(eijuVarC, cnhcVar);
                if (objC != fcylVar) {
                    cnarVar = cnarVar2;
                    Object objOrElseThrow2 = ((Optional) objC).orElseThrow(new cnhd(cnarVar));
                    objOrElseThrow2.getClass();
                    return objOrElseThrow2;
                }
                return fcylVar;
            }
            Object obj = cnhcVar.b;
            aubqVar3 = cnhcVar.f;
            ezolVar2 = (ezol) cnhcVar.a;
            fctl.b(objC);
            cnasVar = obj;
            cnaz cnazVarA = cnasVar.a((eqfb) objC);
            eqdc eqdcVar = new eqdc();
            eqdcVar.c(ezolVar2);
            eqdr eqdrVarA = eqdcVar.a();
            cnhcVar.a = ezolVar2;
            cnhcVar.f = null;
            cnhcVar.b = null;
            cnhcVar.e = 4;
            objC = cnazVarA.a(eqdrVarA, aubqVar3, cnhcVar);
            if (objC != fcylVar) {
                ezolVar3 = ezolVar2;
                cnar cnarVar22 = (cnar) objC;
                eiju eijuVarC2 = ((cnhz) this.g.b()).c(ezolVar3);
                cnhcVar.a = cnarVar22;
                cnhcVar.e = 5;
                objC = fdxs.c(eijuVarC2, cnhcVar);
                if (objC != fcylVar) {
                }
            }
            return fcylVar;
        }
        aubqVar2 = cnhcVar.f;
        ezolVar = (ezol) cnhcVar.a;
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            cnas cnasVar2 = this.i;
            cnlh cnlhVar = this.j;
            cnhcVar.a = ezolVar;
            cnhcVar.f = aubqVar2;
            cnhcVar.b = cnasVar2;
            cnhcVar.e = 3;
            objC = cnlhVar.e(aubqVar2, null, cnhcVar);
            if (objC != fcylVar) {
                aubq aubqVar4 = aubqVar2;
                ezolVar2 = ezolVar;
                cnasVar = cnasVar2;
                aubqVar3 = aubqVar4;
                cnaz cnazVarA2 = cnasVar.a((eqfb) objC);
                eqdc eqdcVar2 = new eqdc();
                eqdcVar2.c(ezolVar2);
                eqdr eqdrVarA2 = eqdcVar2.a();
                cnhcVar.a = ezolVar2;
                cnhcVar.f = null;
                cnhcVar.b = null;
                cnhcVar.e = 4;
                objC = cnazVarA2.a(eqdrVarA2, aubqVar3, cnhcVar);
                if (objC != fcylVar) {
                }
            }
        } else {
            eiju eijuVarC3 = ((cnhz) this.g.b()).c(ezolVar);
            cnhcVar.a = null;
            cnhcVar.f = null;
            cnhcVar.e = 2;
            objC = fdxs.c(eijuVarC3, cnhcVar);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(List list, eqeq eqeqVar, Instant instant, fcxy fcxyVar) throws Throwable {
        cnhf cnhfVar;
        eqeq eqeqVar2;
        aubk aubkVarB;
        aubk aubkVarB2;
        int iOrdinal;
        aubk aubkVarB3;
        aubk aubkVarB4;
        if (fcxyVar instanceof cnhf) {
            cnhfVar = (cnhf) fcxyVar;
            int i = cnhfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnhfVar.c = i - Integer.MIN_VALUE;
            } else {
                cnhfVar = new cnhf(this, fcxyVar);
            }
        }
        Object objB = cnhfVar.a;
        Object obj = fcyl.a;
        int i2 = cnhfVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            cnhfVar.d = eqeqVar;
            cnhfVar.c = 1;
            objB = b(list, eqeqVar, instant, cnhfVar);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eqeqVar2 = cnhfVar.d;
            fctl.b(objB);
            aubl aublVar = (aubl) objB;
            aublVar.getClass();
            ekrg ekrgVar = d;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleTachygram");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrz ekrzVar2 = atnw.b;
            aubkVarB = aubk.b(aublVar.c);
            if (aubkVarB == null) {
                aubkVarB = aubk.UNKNOWN_STATUS;
            }
            ekrdVar.X(ekrzVar2, aubkVarB);
            ekrdVar.X(cqnc.e, eqeqVar2.a);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramTransportMessageHandlerChapiAdapter", "processIncomingChatApiResult", 134, "TachygramTransportMessageHandlerChapiAdapter.kt")).q("IncomingChatApi has finished processing the message");
            aubkVarB2 = aubk.b(aublVar.c);
            if (aubkVarB2 == null) {
                aubkVarB2 = aubk.UNKNOWN_STATUS;
            }
            iOrdinal = aubkVarB2.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            throw new cnfx("IncomingChatApi returned a transient error.", false);
                        }
                        if (iOrdinal != 4) {
                            throw new fctg();
                        }
                    }
                }
                return fctx.a;
            }
            ekrw ekrwVarJ = ekrgVar.j();
            ekrwVarJ.X(ekrzVar, "BugleTachygram");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramTransportMessageHandlerChapiAdapter", "processIncomingChatApiResult", 146, "TachygramTransportMessageHandlerChapiAdapter.kt");
            aubkVarB3 = aubk.b(aublVar.c);
            if (aubkVarB3 == null) {
                aubkVarB3 = aubk.UNKNOWN_STATUS;
            }
            ekrdVar2.t("IncomingChatApi returned an unexpected status: %s", aubkVarB3);
            aubkVarB4 = aubk.b(aublVar.c);
            if (aubkVarB4 == null) {
                aubkVarB4 = aubk.UNKNOWN_STATUS;
            }
            throw new IllegalStateException("IncomingChatApi returned an unexpected status: " + aubkVarB4.f);
        }
        eqeqVar = cnhfVar.d;
        fctl.b(objB);
        eiju eijuVarF = this.e.f((aufh) objB);
        eijuVarF.getClass();
        cnhfVar.d = eqeqVar;
        cnhfVar.c = 2;
        objB = fdxs.c(eijuVarF, cnhfVar);
        if (objB != obj) {
            eqeqVar2 = eqeqVar;
            aubl aublVar2 = (aubl) objB;
            aublVar2.getClass();
            ekrg ekrgVar2 = d;
            ekrw ekrwVarH2 = ekrgVar2.h();
            ekrz ekrzVar3 = eksq.a;
            ekrwVarH2.X(ekrzVar3, "BugleTachygram");
            ekrd ekrdVar3 = (ekrd) ekrwVarH2;
            ekrz ekrzVar22 = atnw.b;
            aubkVarB = aubk.b(aublVar2.c);
            if (aubkVarB == null) {
            }
            ekrdVar3.X(ekrzVar22, aubkVarB);
            ekrdVar3.X(cqnc.e, eqeqVar2.a);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramTransportMessageHandlerChapiAdapter", "processIncomingChatApiResult", 134, "TachygramTransportMessageHandlerChapiAdapter.kt")).q("IncomingChatApi has finished processing the message");
            aubkVarB2 = aubk.b(aublVar2.c);
            if (aubkVarB2 == null) {
            }
            iOrdinal = aubkVarB2.ordinal();
            if (iOrdinal != 0) {
            }
            ekrw ekrwVarJ2 = ekrgVar2.j();
            ekrwVarJ2.X(ekrzVar3, "BugleTachygram");
            ekrd ekrdVar22 = (ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramTransportMessageHandlerChapiAdapter", "processIncomingChatApiResult", 146, "TachygramTransportMessageHandlerChapiAdapter.kt");
            aubkVarB3 = aubk.b(aublVar2.c);
            if (aubkVarB3 == null) {
            }
            ekrdVar22.t("IncomingChatApi returned an unexpected status: %s", aubkVarB3);
            aubkVarB4 = aubk.b(aublVar2.c);
            if (aubkVarB4 == null) {
            }
            throw new IllegalStateException("IncomingChatApi returned an unexpected status: " + aubkVarB4.f);
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(eqeq eqeqVar, aubq aubqVar, fcxy fcxyVar) throws Throwable {
        cnha cnhaVar;
        if (fcxyVar instanceof cnha) {
            cnhaVar = (cnha) fcxyVar;
            int i = cnhaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnhaVar.c = i - Integer.MIN_VALUE;
            } else {
                cnhaVar = new cnha(this, fcxyVar);
            }
        }
        Object obj = cnhaVar.a;
        Object obj2 = fcyl.a;
        int i2 = cnhaVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            aubq aubqVar2 = ((awmp) obj).a().d;
            if (aubqVar2 == null) {
                aubqVar2 = aubq.a;
            }
            aubqVar2.getClass();
            return aubqVar2;
        }
        fctl.b(obj);
        if (!cngx.a(eqeqVar)) {
            return aubqVar;
        }
        ezol ezolVar = eqeqVar.f;
        if (ezolVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object objFM = c.fM(eqeqVar.c);
        objFM.getClass();
        aubq aubqVar3 = (aubq) objFM;
        cfep cfepVar = (cfep) this.f.b();
        String str = aubqVar3.d;
        str.getClass();
        cfepVar.a(str, 26);
        cnhaVar.c = 2;
        Object objD = d(ezolVar, aubqVar, aubqVar3, cnhaVar);
        return objD == obj2 ? obj2 : objD;
    }
}
