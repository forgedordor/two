package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anvq implements anvh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/recipient/kids/RecipientsTrustedContactsApiImpl");
    public final fcsu b;
    public final fcsu c;
    public final aqcc d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final aofc h;
    private final cdni i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anvq(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, aofc aofcVar, cdni cdniVar, aqcc aqccVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        aofcVar.getClass();
        cdniVar.getClass();
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.b = fcsuVar4;
        this.c = fcsuVar5;
        this.h = aofcVar;
        this.i = cdniVar;
        this.d = aqccVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean f(alqm alqmVar) {
        return alqmVar.t() || alqmVar.A();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anvh
    public final eiju a(alqm alqmVar) {
        alqmVar.getClass();
        Object objB = this.g.b();
        objB.getClass();
        return auvw.c((fdjx) objB, fcyi.a, fdjz.a, new anvp(this, alqmVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r7 != r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.anvh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fcxy fcxyVar) throws Throwable {
        anvk anvkVar;
        List list2;
        if (fcxyVar instanceof anvk) {
            anvkVar = (anvk) fcxyVar;
            int i = anvkVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                anvkVar.d = i - Integer.MIN_VALUE;
            } else {
                anvkVar = new anvk(this, fcxyVar);
            }
        }
        Object objA = anvkVar.b;
        Object obj = fcyl.a;
        int i2 = anvkVar.d;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objA);
            cdni cdniVar = this.i;
            anvkVar.a = list;
            anvkVar.d = 1;
            objA = cdniVar.a(anvkVar);
            list2 = list;
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            Collection collectionValues = ((Map) objA).values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!((Boolean) it.next()).booleanValue()) {
                        z = false;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
        Object obj2 = anvkVar.a;
        fctl.b(objA);
        list2 = obj2;
        if (((Boolean) objA).booleanValue()) {
            Set setZ = fcva.Z(list2);
            anvkVar.a = null;
            anvkVar.d = 2;
            objA = c(setZ, anvkVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v19, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v20, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021d A[LOOP:2: B:68:0x0217->B:70:0x021d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.anvh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Set set, fcxy fcxyVar) throws Throwable {
        anvn anvnVar;
        Set<alqm> set2;
        Iterator it;
        dzub dzubVar;
        LinkedHashMap linkedHashMap;
        Object objD;
        Map map;
        dzub dzubVar2;
        LinkedHashMap linkedHashMap2;
        if (fcxyVar instanceof anvn) {
            anvnVar = (anvn) fcxyVar;
            int i = anvnVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                anvnVar.f = i - Integer.MIN_VALUE;
            } else {
                anvnVar = new anvn(this, fcxyVar);
            }
        }
        Object objA = anvnVar.d;
        Object obj = fcyl.a;
        int i2 = anvnVar.f;
        if (i2 == 0) {
            fctl.b(objA);
            cdni cdniVar = this.i;
            set2 = set;
            anvnVar.a = set2;
            anvnVar.f = 1;
            objA = cdniVar.a(anvnVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                set2 = (Set) anvnVar.a;
                fctl.b(objA);
                if (((Boolean) objA).booleanValue()) {
                    dzub dzubVarD = ((dzuc) this.c.b()).d();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(set2, 10)), 16));
                    for (alqm alqmVar : set2) {
                        linkedHashMap3.put(alqmVar, this.d.a() ? alqmVar.l() : alqmVar.o());
                    }
                    Set setKeySet = linkedHashMap3.keySet();
                    anvnVar.a = dzubVarD;
                    anvnVar.b = linkedHashMap3;
                    anvnVar.f = 3;
                    Object objB = this.f.b();
                    objB.getClass();
                    Object objA2 = fdin.a(eicg.a((fcyh) objB), new anvj(null, setKeySet, this), anvnVar);
                    if (objA2 != obj) {
                        dzubVar = dzubVarD;
                        objA = objA2;
                        linkedHashMap = linkedHashMap3;
                        Map map2 = (Map) objA;
                        anvnVar.a = dzubVar;
                        anvnVar.b = linkedHashMap;
                        anvnVar.c = map2;
                        anvnVar.f = 4;
                        objD = d(anvnVar);
                        if (objD != obj) {
                        }
                    }
                    return obj;
                }
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleTrustedContacts");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.S, "RecipientTrustedContactsApiImpl");
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/recipient/kids/RecipientsTrustedContactsApiImpl", "isEachParticipantAllowed", 81, "RecipientsTrustedContactsApiImpl.kt")).q("Devices not under supervision, all numbers are allowed.");
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(set2, 10)), 16));
                it = set2.iterator();
                while (it.hasNext()) {
                    linkedHashMap4.put((alqm) it.next(), true);
                }
                return linkedHashMap4;
            }
            if (i2 == 3) {
                Object obj2 = anvnVar.b;
                dzubVar = (dzub) anvnVar.a;
                fctl.b(objA);
                linkedHashMap = obj2;
                Map map22 = (Map) objA;
                anvnVar.a = dzubVar;
                anvnVar.b = linkedHashMap;
                anvnVar.c = map22;
                anvnVar.f = 4;
                objD = d(anvnVar);
                if (objD != obj) {
                    map = map22;
                    objA = objD;
                    dzubVar2 = dzubVar;
                    linkedHashMap2 = linkedHashMap;
                    List list = (List) objA;
                    fcwh fcwhVar = new fcwh(new HashMap(), new fdap() { // from class: anvi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj3) {
                            ((alqm) obj3).getClass();
                            return false;
                        }
                    });
                    while (r4.hasNext()) {
                    }
                    ((dzuc) this.c.b()).f(dzubVar2, cdmd.e, null, dzua.SUCCESS);
                    return fcwhVar;
                }
                return obj;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = anvnVar.c;
            Object obj4 = anvnVar.b;
            dzubVar2 = (dzub) anvnVar.a;
            fctl.b(objA);
            map = obj3;
            linkedHashMap2 = obj4;
            List list2 = (List) objA;
            fcwh fcwhVar2 = new fcwh(new HashMap(), new fdap() { // from class: anvi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj32) {
                    ((alqm) obj32).getClass();
                    return false;
                }
            });
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                alqm alqmVar2 = (alqm) entry.getKey();
                String str = (String) entry.getValue();
                if (str == null) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleTrustedContacts");
                    ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                    ekrdVar2.X(cqnc.S, "RecipientTrustedContactsApiImpl");
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/api/messaging/recipient/kids/RecipientsTrustedContactsApiImpl", "isEachParticipantAllowed", 108, "RecipientsTrustedContactsApiImpl.kt")).q("MessagingIdentity does not have a destination, default to not allowed by parents.");
                    fcwhVar2.put(alqmVar2, false);
                } else {
                    if (map.get(str) == null) {
                        ekrw ekrwVarJ2 = a.j();
                        ekrwVarJ2.X(eksq.a, "BugleTrustedContacts");
                        ekrd ekrdVar3 = (ekrd) ekrwVarJ2;
                        ekrdVar3.X(cqnc.S, "RecipientTrustedContactsApiImpl");
                        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/api/messaging/recipient/kids/RecipientsTrustedContactsApiImpl", "isEachParticipantAllowed", 115, "RecipientsTrustedContactsApiImpl.kt")).q("A queried phone number is missing from the result returned by the ParentalControls API.");
                    }
                    Boolean bool = (Boolean) map.get(str);
                    fcwhVar2.put(alqmVar2, Boolean.valueOf(!f(alqmVar2) && ((bool != null ? bool.booleanValue() : false) || alqmVar2.u() || fcva.az(list2, alqmVar2.l()))));
                }
            }
            ((dzuc) this.c.b()).f(dzubVar2, cdmd.e, null, dzua.SUCCESS);
            return fcwhVar2;
        }
        set2 = (Set) anvnVar.a;
        fctl.b(objA);
        if (((Boolean) objA).booleanValue()) {
            anvnVar.a = set2;
            anvnVar.f = 2;
            objA = cdmc.a();
            if (objA != obj) {
                if (((Boolean) objA).booleanValue()) {
                }
            }
            return obj;
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleTrustedContacts");
        ekrd ekrdVar4 = (ekrd) ekrwVarH2;
        ekrdVar4.X(cqnc.S, "RecipientTrustedContactsApiImpl");
        ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/api/messaging/recipient/kids/RecipientsTrustedContactsApiImpl", "isEachParticipantAllowed", 81, "RecipientsTrustedContactsApiImpl.kt")).q("Devices not under supervision, all numbers are allowed.");
        LinkedHashMap linkedHashMap42 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(set2, 10)), 16));
        it = set2.iterator();
        while (it.hasNext()) {
        }
        return linkedHashMap42;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        anvl anvlVar;
        if (fcxyVar instanceof anvl) {
            anvlVar = (anvl) fcxyVar;
            int i = anvlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                anvlVar.c = i - Integer.MIN_VALUE;
            } else {
                anvlVar = new anvl(this, fcxyVar);
            }
        }
        Object objC = anvlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = anvlVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.h.a().b();
            eijuVarB.getClass();
            anvlVar.c = 1;
            objC = fdxs.c(eijuVarB, anvlVar);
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
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objC) {
            if (((aoer) obj).o().isPresent()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strL = ((alqm) ((aoer) it.next()).o().get()).l();
            strL.getClass();
            arrayList2.add(strL);
        }
        return arrayList2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(alqm alqmVar, fcxy fcxyVar) throws Throwable {
        anvo anvoVar;
        alqm alqmVar2;
        alqm alqmVar3;
        String strL;
        alqm alqmVar4;
        if (fcxyVar instanceof anvo) {
            anvoVar = (anvo) fcxyVar;
            int i = anvoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                anvoVar.d = i - Integer.MIN_VALUE;
            } else {
                anvoVar = new anvo(this, fcxyVar);
            }
        }
        Object objA = anvoVar.b;
        Object obj = fcyl.a;
        int i2 = anvoVar.d;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objA);
            cdni cdniVar = this.i;
            anvoVar.a = alqmVar;
            anvoVar.d = 1;
            objA = cdniVar.a(anvoVar);
            alqmVar2 = alqmVar;
            if (objA != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Object obj2 = anvoVar.a;
                fctl.b(objA);
                alqmVar3 = obj2;
                alqm alqmVar5 = alqmVar3;
                if (((Boolean) objA).booleanValue()) {
                    strL = alqmVar5.l();
                    anvoVar.a = alqmVar5;
                    anvoVar.e = strL;
                    anvoVar.d = 3;
                    objA = d(anvoVar);
                    alqmVar4 = alqmVar5;
                    if (objA != obj) {
                        boolean zAz = fcva.az((Iterable) objA, alqmVar4.l());
                        if (f(alqmVar4)) {
                        }
                        return Boolean.valueOf(z);
                    }
                }
                return true;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return objA;
            }
            strL = anvoVar.e;
            Object obj3 = anvoVar.a;
            fctl.b(objA);
            alqmVar4 = obj3;
            boolean zAz2 = fcva.az((Iterable) objA, alqmVar4.l());
            if (f(alqmVar4)) {
                z = false;
            } else if (!alqmVar4.u() && !zAz2) {
                if (strL != null) {
                    anvoVar.a = null;
                    anvoVar.e = null;
                    anvoVar.d = 4;
                    Object objB = this.f.b();
                    objB.getClass();
                    Object objA2 = fdin.a(eicg.a((fcyh) objB), new anvm(null, this, alqmVar4), anvoVar);
                    return objA2 == obj ? obj : objA2;
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }
        Object obj4 = anvoVar.a;
        fctl.b(objA);
        alqmVar2 = obj4;
        if (((Boolean) objA).booleanValue()) {
            anvoVar.a = alqmVar2;
            anvoVar.d = 2;
            objA = cdmc.a();
            alqmVar3 = alqmVar2;
            if (objA != obj) {
                alqm alqmVar52 = alqmVar3;
                if (((Boolean) objA).booleanValue()) {
                }
            }
        }
        return true;
    }
}
