package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chlu implements ajmu {
    public final chng b;
    public final fcsu c;
    public final fcsu d;
    private final fcsu f;
    private final fcsu g;
    private final fcyh h;
    private final cdni i;
    private static final eksp e = eksp.c("BugleProfiles");
    public static final String a = new String();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chlu(chng chngVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, chsm chsmVar, fcsu fcsuVar8, fdjx fdjxVar, fcyh fcyhVar, cdni cdniVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        chsmVar.getClass();
        fcsuVar8.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        cdniVar.getClass();
        this.b = chngVar;
        this.c = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.d = fcsuVar5;
        this.h = fcyhVar;
        this.i = cdniVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r9 != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ajmu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aoer aoerVar, fcxy fcxyVar) throws Throwable {
        chlk chlkVar;
        alqm alqmVar;
        String strO;
        if (fcxyVar instanceof chlk) {
            chlkVar = (chlk) fcxyVar;
            int i = chlkVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chlkVar.d = i - Integer.MIN_VALUE;
            } else {
                chlkVar = new chlk(this, fcxyVar);
            }
        }
        Object objA = chlkVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = chlkVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.h);
            chlj chljVar = new chlj(null, this);
            chlkVar.a = aoerVar;
            chlkVar.d = 1;
            objA = fdin.a(fcyhVarA, chljVar, chlkVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strO = (String) chlkVar.a;
            fctl.b(objA);
            chmc chmcVar = (chmc) objA;
            if ((chmcVar.b & 1) != 0) {
                strO.getClass();
                if (chmcVar.e.containsKey(strO)) {
                    return true;
                }
            }
            return false;
        }
        aoerVar = (aoer) chlkVar.a;
        fctl.b(objA);
        chmd chmdVar = (chmd) objA;
        if (chmdVar != null && (alqmVar = (alqm) fdct.b(aoerVar.o())) != null) {
            strO = alqmVar.o();
            chlkVar.a = strO;
            chlkVar.d = 2;
            objA = chmdVar.b(chlkVar);
        }
        return false;
    }

    /* JADX DEBUG: Class process forced to load method for inline: chpl.a(chpj):chpk */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:123:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x003e */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e2, code lost:
    
        if (r0 != r3) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0353 A[LOOP:2: B:106:0x034d->B:108:0x0353, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x030a A[LOOP:0: B:96:0x0304->B:98:0x030a, LOOP_END] */
    /* JADX WARN: Type inference failed for: r11v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00bf -> B:34:0x00e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e2 -> B:33:0x00e4). Please report as a decompilation issue!!! */
    @Override // defpackage.ajmu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, boolean z, fcxy fcxyVar) throws Throwable {
        chll chllVar;
        boolean z2;
        ArrayList arrayList;
        Iterator it;
        chll chllVar2;
        Object obj;
        Object obj2;
        ArrayList arrayList2;
        Iterator it2;
        ResolvedRecipient resolvedRecipient;
        boolean z3;
        List list2;
        ?? r4;
        Iterable iterable;
        ?? r2;
        Object objA;
        Throwable thC;
        Iterator it3;
        Iterator it4;
        if (fcxyVar instanceof chll) {
            chllVar = (chll) fcxyVar;
            int i = chllVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                chllVar.h = i - Integer.MIN_VALUE;
            } else {
                chllVar = new chll(this, fcxyVar);
            }
        }
        Object objA2 = chllVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = chllVar.h;
        boolean z4 = true;
        if (i2 == 0) {
            fctl.b(objA2);
            z2 = z;
            ((eksl) e.h()).x("getMergedProfileWithInteraction called with recipients size = %d, fullRefresh = %b", list.size(), z2);
            arrayList = new ArrayList();
            it = list.iterator();
            chllVar2 = chllVar;
            obj = list;
            if (it.hasNext()) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) chllVar.c;
                r4 = chllVar.b;
                obj = chllVar.a;
                try {
                    fctl.b(objA2);
                    obj = obj;
                    r4 = r4;
                    objA = (Map) objA2;
                    r2 = obj;
                    iterable = r4;
                } catch (Throwable th) {
                    th = th;
                    objA = fctl.a(th);
                    r2 = obj;
                    iterable = r4;
                    thC = fctk.c(objA);
                    Object obj3 = objA;
                    if (thC != null) {
                    }
                    Map map = (Map) obj3;
                    eksp ekspVar = e;
                    ((eksl) ekspVar.h()).r("getMergedProfileWithInteraction #peopleApiProfiles=%d", map.size());
                    ArrayList arrayList3 = new ArrayList(fcva.p(iterable, 10));
                    it3 = iterable.iterator();
                    while (it3.hasNext()) {
                    }
                    Set setAv = fcva.av(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    while (r3.hasNext()) {
                    }
                    ArrayList arrayList5 = new ArrayList(fcva.p(arrayList4, 10));
                    it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                    }
                    Set setG = fcwm.g(setAv, fcva.av(arrayList5));
                    ((eksl) ekspVar.h()).r("getMergedProfileWithInteraction #newRecipientsWithEmptyProfiles=%d", setG.size());
                    fcww fcwwVar = new fcww((byte[]) null);
                    chpj chpjVar = (chpj) chpk.a.createBuilder();
                    chpjVar.getClass();
                    chpl.c(false, chpjVar);
                    chpk chpkVarA = chpl.a(chpjVar);
                    while (r2.hasNext()) {
                    }
                    return fcva.a(fcwwVar);
                }
                thC = fctk.c(objA);
                Object obj32 = objA;
                if (thC != null) {
                    ((eksl) ((eksl) e.h()).g(thC)).q("PeopleApiClient encountered an unknown exception");
                    obj32 = fcvp.a;
                }
                Map map2 = (Map) obj32;
                eksp ekspVar2 = e;
                ((eksl) ekspVar2.h()).r("getMergedProfileWithInteraction #peopleApiProfiles=%d", map2.size());
                ArrayList arrayList32 = new ArrayList(fcva.p(iterable, 10));
                it3 = iterable.iterator();
                while (it3.hasNext()) {
                    arrayList32.add(((ResolvedRecipient) it3.next()).F());
                }
                Set setAv2 = fcva.av(arrayList32);
                ArrayList arrayList42 = new ArrayList();
                for (Object obj4 : list2) {
                    if (!map2.containsKey(((ResolvedRecipient) obj4).F())) {
                        arrayList42.add(obj4);
                    }
                }
                ArrayList arrayList52 = new ArrayList(fcva.p(arrayList42, 10));
                it4 = arrayList42.iterator();
                while (it4.hasNext()) {
                    arrayList52.add(((ResolvedRecipient) it4.next()).F());
                }
                Set setG2 = fcwm.g(setAv2, fcva.av(arrayList52));
                ((eksl) ekspVar2.h()).r("getMergedProfileWithInteraction #newRecipientsWithEmptyProfiles=%d", setG2.size());
                fcww fcwwVar2 = new fcww((byte[]) null);
                chpj chpjVar2 = (chpj) chpk.a.createBuilder();
                chpjVar2.getClass();
                chpl.c(false, chpjVar2);
                chpk chpkVarA2 = chpl.a(chpjVar2);
                for (ResolvedRecipient resolvedRecipient2 : r2) {
                    anue anueVarF = resolvedRecipient2.F();
                    if (setG2.contains(anueVarF)) {
                        fcwwVar2.add(((chom) this.f.b()).a(resolvedRecipient2, chpkVarA2));
                    }
                    if (map2.containsKey(anueVarF)) {
                        fcwwVar2.add(((chom) this.f.b()).a(resolvedRecipient2, (chpk) map2.get(anueVarF)));
                    }
                }
                return fcva.a(fcwwVar2);
            }
            z3 = chllVar.e;
            ?? r11 = chllVar.d;
            it2 = (Iterator) chllVar.c;
            ?? r13 = chllVar.b;
            obj2 = chllVar.a;
            fctl.b(objA2);
            ResolvedRecipient resolvedRecipient3 = r11;
            ArrayList arrayList6 = r13;
            fcti fctiVar = new fcti(resolvedRecipient3, objA2);
            ArrayList arrayList7 = arrayList6;
            it = it2;
            arrayList = arrayList7;
            z2 = z3;
            chllVar2 = chllVar;
            obj = obj2;
            arrayList.add(fctiVar);
            if (it.hasNext()) {
                ResolvedRecipient resolvedRecipient4 = (ResolvedRecipient) it.next();
                chllVar2.a = obj;
                chllVar2.b = arrayList;
                chllVar2.c = it;
                chllVar2.d = resolvedRecipient4;
                chllVar2.e = z2;
                chllVar2.h = 1;
                Object objA3 = this.i.a(chllVar2);
                if (objA3 != fcylVar) {
                    arrayList2 = arrayList;
                    objA2 = objA3;
                    obj2 = obj;
                    chllVar = chllVar2;
                    z3 = z2;
                    it2 = it;
                    resolvedRecipient = resolvedRecipient4;
                    if (((Boolean) objA2).booleanValue()) {
                        fcyh fcyhVarA = eicg.a(this.h);
                        chln chlnVar = new chln(null, resolvedRecipient);
                        chllVar.a = obj2;
                        chllVar.b = arrayList2;
                        chllVar.c = it2;
                        chllVar.d = resolvedRecipient;
                        chllVar.e = z3;
                        chllVar.h = 2;
                        objA2 = fdin.a(fcyhVarA, chlnVar, chllVar);
                        resolvedRecipient3 = resolvedRecipient;
                        arrayList6 = arrayList2;
                    } else {
                        fctiVar = new fcti(resolvedRecipient, antt.b);
                        arrayList7 = arrayList2;
                        it = it2;
                        arrayList = arrayList7;
                        z2 = z3;
                        chllVar2 = chllVar;
                        obj = obj2;
                        arrayList.add(fctiVar);
                        if (it.hasNext()) {
                            ArrayList arrayList8 = new ArrayList();
                            for (Object obj5 : arrayList) {
                                if (((ResolvedRecipient) ((fcti) obj5).a).k().c()) {
                                    arrayList8.add(obj5);
                                }
                            }
                            ArrayList arrayList9 = new ArrayList();
                            for (Object obj6 : arrayList8) {
                                antt anttVar = (antt) ((fcti) obj6).b;
                                boolean z5 = z4;
                                antt[] anttVarArr = new antt[2];
                                anttVarArr[0] = antt.b;
                                anttVarArr[z5 ? 1 : 0] = antt.a;
                                if (fcva.g(anttVarArr).contains(anttVar)) {
                                    arrayList9.add(obj6);
                                }
                                z4 = z5 ? 1 : 0;
                            }
                            ArrayList arrayList10 = new ArrayList(fcva.p(arrayList9, 10));
                            Iterator it5 = arrayList9.iterator();
                            while (it5.hasNext()) {
                                arrayList10.add((ResolvedRecipient) ((fcti) it5.next()).a);
                            }
                            ArrayList arrayList11 = new ArrayList();
                            for (Object obj7 : arrayList) {
                                if (fcva.b(antt.c).contains((antt) ((fcti) obj7).b)) {
                                    arrayList11.add(obj7);
                                }
                            }
                            ArrayList arrayList12 = new ArrayList(fcva.p(arrayList11, 10));
                            Iterator it6 = arrayList11.iterator();
                            while (it6.hasNext()) {
                                arrayList12.add((ResolvedRecipient) ((fcti) it6.next()).a);
                            }
                            ArrayList arrayList13 = new ArrayList();
                            for (Object obj8 : arrayList) {
                                if (fcva.b(antt.d).contains((antt) ((fcti) obj8).b)) {
                                    arrayList13.add(obj8);
                                }
                            }
                            List arrayList14 = new ArrayList(fcva.p(arrayList13, 10));
                            Iterator it7 = arrayList13.iterator();
                            while (it7.hasNext()) {
                                arrayList14.add((ResolvedRecipient) ((fcti) it7.next()).a);
                            }
                            eksp ekspVar3 = e;
                            ((eksl) ekspVar3.h()).I("getMergedProfileWithInteraction #WhoShouldNotHaveProfiles=%d, #LikelyUpToDate=%d, #Stale=%d", new Integer(arrayList10.size()), new Integer(arrayList12.size()), new Integer(arrayList14.size()));
                            if (z2) {
                                arrayList14 = fcva.ah(arrayList12, arrayList14);
                            }
                            List list3 = arrayList14;
                            ((eksl) ekspVar3.h()).r("getMergedProfileWithInteraction #eligibleRecipientsForPeopleApi=%d", list3.size());
                            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list3, 10)), 16));
                            for (Object obj9 : list3) {
                                linkedHashMap.put(((choy) ((ResolvedRecipient) obj9).k()).b, obj9);
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(linkedHashMap.size()));
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                linkedHashMap2.put(entry.getKey(), ((ResolvedRecipient) entry.getValue()).F());
                            }
                            try {
                                fcyh fcyhVarA2 = eicg.a(this.h);
                                chlm chlmVar = new chlm(null, this, list3, linkedHashMap2);
                                chllVar2.a = obj;
                                chllVar2.b = arrayList10;
                                chllVar2.c = list3;
                                chllVar2.d = null;
                                chllVar2.h = 3;
                                objA2 = fdin.a(fcyhVarA2, chlmVar, chllVar2);
                            } catch (Throwable th2) {
                                th = th2;
                                list2 = list3;
                                r4 = arrayList10;
                                objA = fctl.a(th);
                                r2 = obj;
                                iterable = r4;
                                thC = fctk.c(objA);
                                Object obj322 = objA;
                                if (thC != null) {
                                }
                                Map map22 = (Map) obj322;
                                eksp ekspVar22 = e;
                                ((eksl) ekspVar22.h()).r("getMergedProfileWithInteraction #peopleApiProfiles=%d", map22.size());
                                ArrayList arrayList322 = new ArrayList(fcva.p(iterable, 10));
                                it3 = iterable.iterator();
                                while (it3.hasNext()) {
                                }
                                Set setAv22 = fcva.av(arrayList322);
                                ArrayList arrayList422 = new ArrayList();
                                while (r3.hasNext()) {
                                }
                                ArrayList arrayList522 = new ArrayList(fcva.p(arrayList422, 10));
                                it4 = arrayList422.iterator();
                                while (it4.hasNext()) {
                                }
                                Set setG22 = fcwm.g(setAv22, fcva.av(arrayList522));
                                ((eksl) ekspVar22.h()).r("getMergedProfileWithInteraction #newRecipientsWithEmptyProfiles=%d", setG22.size());
                                fcww fcwwVar22 = new fcww((byte[]) null);
                                chpj chpjVar22 = (chpj) chpk.a.createBuilder();
                                chpjVar22.getClass();
                                chpl.c(false, chpjVar22);
                                chpk chpkVarA22 = chpl.a(chpjVar22);
                                while (r2.hasNext()) {
                                }
                                return fcva.a(fcwwVar22);
                            }
                            if (objA2 != fcylVar) {
                                list2 = list3;
                                r4 = arrayList10;
                                obj = obj;
                                objA = (Map) objA2;
                                r2 = obj;
                                iterable = r4;
                                thC = fctk.c(objA);
                                Object obj3222 = objA;
                                if (thC != null) {
                                }
                                Map map222 = (Map) obj3222;
                                eksp ekspVar222 = e;
                                ((eksl) ekspVar222.h()).r("getMergedProfileWithInteraction #peopleApiProfiles=%d", map222.size());
                                ArrayList arrayList3222 = new ArrayList(fcva.p(iterable, 10));
                                it3 = iterable.iterator();
                                while (it3.hasNext()) {
                                }
                                Set setAv222 = fcva.av(arrayList3222);
                                ArrayList arrayList4222 = new ArrayList();
                                while (r3.hasNext()) {
                                }
                                ArrayList arrayList5222 = new ArrayList(fcva.p(arrayList4222, 10));
                                it4 = arrayList4222.iterator();
                                while (it4.hasNext()) {
                                }
                                Set setG222 = fcwm.g(setAv222, fcva.av(arrayList5222));
                                ((eksl) ekspVar222.h()).r("getMergedProfileWithInteraction #newRecipientsWithEmptyProfiles=%d", setG222.size());
                                fcww fcwwVar222 = new fcww((byte[]) null);
                                chpj chpjVar222 = (chpj) chpk.a.createBuilder();
                                chpjVar222.getClass();
                                chpl.c(false, chpjVar222);
                                chpk chpkVarA222 = chpl.a(chpjVar222);
                                while (r2.hasNext()) {
                                }
                                return fcva.a(fcwwVar222);
                            }
                        }
                    }
                }
            }
            return fcylVar;
        }
        z3 = chllVar.e;
        ?? r112 = chllVar.d;
        it2 = (Iterator) chllVar.c;
        ?? r132 = chllVar.b;
        obj2 = chllVar.a;
        fctl.b(objA2);
        resolvedRecipient = r112;
        arrayList2 = r132;
        if (((Boolean) objA2).booleanValue()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0128 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.ajmu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(aoer aoerVar, boolean z, fcxy fcxyVar) throws Throwable {
        chls chlsVar;
        aoer aoerVar2;
        boolean z2;
        String str;
        evvp evvpVar;
        alqm alqmVar;
        evvp evvpVar2;
        String str2;
        evtg evtgVar;
        efwm efwmVar;
        String str3;
        if (fcxyVar instanceof chls) {
            chlsVar = (chls) fcxyVar;
            int i = chlsVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                chlsVar.e = i - Integer.MIN_VALUE;
            } else {
                chlsVar = new chls(this, fcxyVar);
            }
        }
        Object objA = chlsVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = chlsVar.e;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.h);
            chlq chlqVar = new chlq(null, this);
            chlsVar.a = aoerVar;
            chlsVar.b = z;
            chlsVar.e = 1;
            objA = fdin.a(fcyhVarA, chlqVar, chlsVar);
            if (objA != fcylVar) {
                aoerVar2 = aoerVar;
                z2 = z;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                antv antvVar = (antv) chlsVar.a;
                fctl.b(objA);
                return antvVar;
            }
            z2 = chlsVar.b;
            String str4 = chlsVar.g;
            evvp evvpVar3 = chlsVar.f;
            str = (String) chlsVar.a;
            fctl.b(objA);
            str2 = str4;
            evvpVar2 = evvpVar3;
            String str5 = str;
            str3 = (String) objA;
            if (str3 != null) {
                return null;
            }
            ((eksl) e.h()).t("Token synced, invalidatePriorTokens=%s", Boolean.valueOf(z2));
            antv antvVar2 = new antv(str3, str5, evvpVar2);
            Object objB = this.c.b();
            objB.getClass();
            chmd chmdVar = (chmd) fdct.b((Optional) objB);
            if (chmdVar != null) {
                fcyh fcyhVarA2 = eicg.a(this.h);
                chlt chltVar = new chlt(null, chmdVar, str2, str3, str5, evvpVar2);
                chlsVar.a = antvVar2;
                chlsVar.f = null;
                chlsVar.g = null;
                chlsVar.e = 3;
                if (fdin.a(fcyhVarA2, chltVar, chlsVar) == fcylVar) {
                    return fcylVar;
                }
            }
            return antvVar2;
        }
        z2 = chlsVar.b;
        aoerVar2 = (aoer) chlsVar.a;
        fctl.b(objA);
        efvz efvzVar = (efvz) objA;
        str = efvzVar != null ? efvzVar.c : null;
        if (efvzVar == null) {
            evvpVar = evvp.a;
            evvpVar.getClass();
            alqmVar = (alqm) fdct.b(aoerVar2.o());
            if (alqmVar != null) {
                return null;
            }
            fcyh fcyhVar = this.h;
            String strO = alqmVar.o();
            fcyh fcyhVarA3 = eicg.a(fcyhVar);
            chlr chlrVar = new chlr(null, this, strO, z2);
            chlsVar.a = str;
            chlsVar.f = evvpVar;
            chlsVar.g = strO;
            chlsVar.b = z2;
            chlsVar.e = 2;
            Object objA2 = fdin.a(fcyhVarA3, chlrVar, chlsVar);
            if (objA2 != fcylVar) {
                evvpVar2 = evvpVar;
                objA = objA2;
                str2 = strO;
                String str52 = str;
                str3 = (String) objA;
                if (str3 != null) {
                }
            }
        } else {
            efwf efwfVar = efvzVar.d;
            if (efwfVar == null) {
                efwfVar = efwf.a;
            }
            if (efwfVar != null) {
                efvv efvvVar = efwfVar.b;
                if (efvvVar == null) {
                    efvvVar = efvv.a;
                }
                if (efvvVar != null && (evtgVar = efvvVar.b) != null && (efwmVar = (efwm) fcva.P(evtgVar)) != null) {
                    evvpVar = efwmVar.b;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    if (evvpVar == null) {
                    }
                    alqmVar = (alqm) fdct.b(aoerVar2.o());
                    if (alqmVar != null) {
                    }
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ajmu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        chlp chlpVar;
        evvp evvpVar;
        String str;
        if (fcxyVar instanceof chlp) {
            chlpVar = (chlp) fcxyVar;
            int i = chlpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chlpVar.c = i - Integer.MIN_VALUE;
            } else {
                chlpVar = new chlp(this, fcxyVar);
            }
        }
        Object objA = chlpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chlpVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.h);
            chlo chloVar = new chlo(null, this);
            chlpVar.c = 1;
            objA = fdin.a(fcyhVarA, chloVar, chlpVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        euda eudaVar = (euda) objA;
        if (eudaVar == null) {
            return null;
        }
        efvz efvzVar = eudaVar.c;
        if (efvzVar == null) {
            efvzVar = efvz.a;
        }
        efvzVar.getClass();
        evtg evtgVar = efvzVar.g;
        evtgVar.getClass();
        efvx efvxVar = (efvx) fcva.P(evtgVar);
        evtg evtgVar2 = efvzVar.h;
        evtgVar2.getClass();
        efwh efwhVar = (efwh) fcva.P(evtgVar2);
        chpj chpjVar = (chpj) chpk.a.createBuilder();
        chpjVar.getClass();
        if (efvxVar != null) {
            chpd chpdVar = (chpd) chpe.a.createBuilder();
            chpdVar.getClass();
            String str2 = efvxVar.d;
            str2.getClass();
            chpf.c(str2, chpdVar);
            String str3 = efvxVar.e;
            str3.getClass();
            chpf.d(str3, chpdVar);
            String str4 = efvxVar.c;
            str4.getClass();
            chpf.b(str4, chpdVar);
            chpf.e(chpq.PROFILE_PEOPLE_SHARING_SOURCE, chpdVar);
            chpl.e(chpf.a(chpdVar), chpjVar);
        }
        if (efwhVar != null) {
            chpg chpgVar = (chpg) chph.a.createBuilder();
            chpgVar.getClass();
            if (efvzVar.h.size() > 0) {
                evtg evtgVar3 = efvzVar.h;
                evtgVar3.getClass();
                if (((efwh) fcva.N(evtgVar3)).e) {
                    str = a;
                } else {
                    evtg evtgVar4 = efvzVar.h;
                    evtgVar4.getClass();
                    str = ((efwh) fcva.N(evtgVar4)).d;
                    str.getClass();
                }
                chpi.c(str, chpgVar);
                chpi.b(chpq.PROFILE_PEOPLE_SHARING_SOURCE, chpgVar);
                chpl.f(chpi.a(chpgVar), chpjVar);
            }
        }
        String str5 = efvzVar.c;
        boolean z = false;
        if (str5 != null && str5.length() != 0) {
            z = true;
        }
        chpl.b(z, chpjVar);
        chpjVar.copyOnWrite();
        chpk chpkVar = (chpk) chpjVar.instance;
        chpkVar.b |= 128;
        chpkVar.h = true;
        efwf efwfVar = efvzVar.d;
        if (efwfVar == null) {
            efwfVar = efwf.a;
        }
        efvv efvvVar = efwfVar.b;
        if (efvvVar == null) {
            efvvVar = efvv.a;
        }
        evtg evtgVar5 = efvvVar.b;
        evtgVar5.getClass();
        efwm efwmVar = (efwm) fcva.P(evtgVar5);
        if (efwmVar == null) {
            evvpVar = evvp.a;
            evvpVar.getClass();
        } else {
            evvpVar = efwmVar.b;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            if (evvpVar == null) {
            }
        }
        chpl.d(evvpVar, chpjVar);
        chos chosVarA = ((chot) this.g.b()).a(chpl.a(chpjVar));
        chosVarA.d();
        return chosVarA;
    }
}
