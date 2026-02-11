package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class aoak extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ aoan e;
    final /* synthetic */ ekgb f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aoak(aoan aoanVar, ekgb ekgbVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = aoanVar;
        this.f = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aoak) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b3 A[PHI: r2 r3 r5
      0x01b3: PHI (r2v5 aoad) = (r2v4 aoad), (r2v15 aoad) binds: [B:49:0x01b1, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x01b3: PHI (r3v12 java.lang.Object) = (r3v11 java.lang.Object), (r3v18 java.lang.Object) binds: [B:49:0x01b1, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x01b3: PHI (r5v14 java.util.Map) = (r5v13 java.util.Map), (r5v24 java.util.Map) binds: [B:49:0x01b1, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f2  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Map linkedHashMap;
        Object objF;
        List list;
        aoad aoadVar;
        List list2;
        Map map;
        Object objE;
        Object objJ;
        aoad aoadVar2;
        ekgb ekgbVar;
        ekgb ekgbVarA;
        aoan aoanVar;
        ekgb ekgbVar2;
        aoad aoadVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        boolean z = true;
        if (i == 0) {
            fctl.b(obj);
            linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            aoad aoadVar4 = new aoad();
            ekgb ekgbVar3 = this.f;
            ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVar3, 10));
            Iterator<E> it = ekgbVar3.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((avdp) it.next()).b));
            }
            ekhx ekhxVarF = ekfv.f(arrayList2);
            aoan aoanVar2 = this.e;
            this.a = linkedHashMap;
            this.b = arrayList;
            this.c = aoadVar4;
            this.d = 1;
            objF = aoanVar2.f(ekhxVarF, this);
            if (objF != fcylVar) {
                list = arrayList;
                aoadVar = aoadVar4;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                aoadVar = (aoad) this.c;
                list2 = (List) this.b;
                Map map2 = (Map) this.a;
                fctl.b(obj);
                map = map2;
                aoan aoanVar3 = this.e;
                this.a = map;
                this.b = aoadVar;
                this.c = null;
                this.d = 3;
                objE = aoanVar3.e(list2, this);
                if (objE != fcylVar) {
                    ekgb ekgbVarA2 = ekfv.a((Collection) objE);
                    aoadVar.a(ekgbVarA2.size());
                    aoan aoanVar4 = this.e;
                    this.a = aoadVar;
                    this.b = ekgbVarA2;
                    this.d = 4;
                    objJ = aoanVar4.j(map, aoadVar, this);
                    if (objJ != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 3) {
                aoadVar = (aoad) this.b;
                map = (Map) this.a;
                fctl.b(obj);
                objE = obj;
                ekgb ekgbVarA22 = ekfv.a((Collection) objE);
                aoadVar.a(ekgbVarA22.size());
                aoan aoanVar42 = this.e;
                this.a = aoadVar;
                this.b = ekgbVarA22;
                this.d = 4;
                objJ = aoanVar42.j(map, aoadVar, this);
                if (objJ != fcylVar) {
                    aoadVar2 = aoadVar;
                    ekgbVar = ekgbVarA22;
                    ekgbVarA = ekfv.a((Collection) objJ);
                    aoadVar2.e = ekgbVarA.size();
                    aoanVar = this.e;
                    this.a = aoadVar2;
                    this.b = ekgbVar;
                    this.c = ekgbVarA;
                    this.d = 5;
                    if (aoanVar.i(ekgbVarA, ekgbVar, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i != 4) {
                ekgbVar2 = (ekgb) this.c;
                ekgbVar = (ekgb) this.b;
                aoadVar3 = (aoad) this.a;
                fctl.b(obj);
                aoan aoanVar5 = this.e;
                aoanVar5.k(ekgbVar.size());
                ekrg ekrgVar = aoan.a;
                ekrw ekrwVarH = ekrgVar.h();
                ekrz ekrzVar = eksq.a;
                ekrwVarH.X(ekrzVar, "BugleRecipientSync");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl$syncRecipientsWithChangedContacts$1", "invokeSuspend", 175, "RecipientContactDataServiceImpl.kt")).r("Updated contact data for %d recipients matching contacts", ekgbVar2.size());
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrwVarH2.X(ekrzVar, "BugleRecipientSync");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl$syncRecipientsWithChangedContacts$1", "invokeSuspend", 178, "RecipientContactDataServiceImpl.kt")).r("Cleared contact data for %d recipients no longer matching any contacts", ekgbVar.size());
                aoanVar5.l(aoadVar3);
                return null;
            }
            ekgbVar = (ekgb) this.b;
            aoad aoadVar5 = (aoad) this.a;
            fctl.b(obj);
            aoadVar2 = aoadVar5;
            objJ = obj;
            ekgbVarA = ekfv.a((Collection) objJ);
            aoadVar2.e = ekgbVarA.size();
            aoanVar = this.e;
            this.a = aoadVar2;
            this.b = ekgbVar;
            this.c = ekgbVarA;
            this.d = 5;
            if (aoanVar.i(ekgbVarA, ekgbVar, this) != fcylVar) {
                ekgbVar2 = ekgbVarA;
                aoadVar3 = aoadVar2;
                aoan aoanVar52 = this.e;
                aoanVar52.k(ekgbVar.size());
                ekrg ekrgVar2 = aoan.a;
                ekrw ekrwVarH3 = ekrgVar2.h();
                ekrz ekrzVar2 = eksq.a;
                ekrwVarH3.X(ekrzVar2, "BugleRecipientSync");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl$syncRecipientsWithChangedContacts$1", "invokeSuspend", 175, "RecipientContactDataServiceImpl.kt")).r("Updated contact data for %d recipients matching contacts", ekgbVar2.size());
                ekrw ekrwVarH22 = ekrgVar2.h();
                ekrwVarH22.X(ekrzVar2, "BugleRecipientSync");
                ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl$syncRecipientsWithChangedContacts$1", "invokeSuspend", 178, "RecipientContactDataServiceImpl.kt")).r("Cleared contact data for %d recipients no longer matching any contacts", ekgbVar.size());
                aoanVar52.l(aoadVar3);
                return null;
            }
            return fcylVar;
        }
        aoadVar = (aoad) this.c;
        list = (List) this.b;
        linkedHashMap = (Map) this.a;
        fctl.b(obj);
        objF = obj;
        aoan aoanVar6 = this.e;
        ekgb ekgbVar4 = this.f;
        Map map3 = (Map) objF;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : ekgbVar4) {
            boolean z2 = z;
            Long lValueOf = Long.valueOf(((avdp) obj2).b);
            Object arrayList3 = linkedHashMap2.get(lValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap2.put(lValueOf, arrayList3);
            }
            ((List) arrayList3).add(obj2);
            z = z2;
        }
        Iterator it2 = map3.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            List<ParticipantsTable.BindData> list3 = (List) entry.getValue();
            List list4 = (List) Map.EL.getOrDefault(linkedHashMap2, Long.valueOf(jLongValue), fcvo.a);
            for (ParticipantsTable.BindData bindData : list3) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : list4) {
                    avdp avdpVar = (avdp) obj3;
                    avdpVar.getClass();
                    Iterator it3 = it2;
                    if (fdbq.f(bindData.N(), aoan.m(avdpVar))) {
                        arrayList4.add(obj3);
                    }
                    it2 = it3;
                }
                Iterator it4 = it2;
                avdp avdpVar2 = (avdp) fcva.P(aoan.o(arrayList4));
                if (avdpVar2 != null) {
                    linkedHashMap.put(bindData, avdpVar2);
                } else {
                    Boolean.valueOf(list.add(bindData)).getClass();
                    aoadVar.d++;
                }
                it2 = it4;
            }
        }
        this.a = linkedHashMap;
        this.b = list;
        this.c = aoadVar;
        this.d = 2;
        if (aoanVar6.g(ekgbVar4, linkedHashMap, list, this) != fcylVar) {
            list2 = list;
            map = linkedHashMap;
            aoan aoanVar32 = this.e;
            this.a = map;
            this.b = aoadVar;
            this.c = null;
            this.d = 3;
            objE = aoanVar32.e(list2, this);
            if (objE != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aoak(this.e, this.f, fcxyVar);
    }
}
