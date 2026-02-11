package defpackage;

import android.content.Intent;
import com.google.android.ims.util.common.RcsIntents;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmjw extends fcyz implements fdat {
    int a;
    final /* synthetic */ cmjx b;
    final /* synthetic */ eoaz c;
    Object d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cmjw(fcxy fcxyVar, cmjx cmjxVar, eoaz eoazVar) {
        super(2, fcxyVar);
        this.b = cmjxVar;
        this.c = eoazVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cmjw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x002f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:91:0x0015 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e8 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:20:0x004c, B:57:0x019e, B:58:0x01ad, B:60:0x01b3, B:61:0x01bf, B:62:0x01c3, B:65:0x01cd, B:66:0x0210, B:68:0x0221, B:70:0x0233, B:71:0x024e, B:72:0x0259, B:73:0x027b, B:75:0x0281, B:76:0x029a, B:24:0x0060, B:38:0x00ce, B:39:0x00e2, B:41:0x00e8, B:43:0x00f7, B:44:0x00fb, B:46:0x0101, B:48:0x0118, B:49:0x0146, B:51:0x014c, B:52:0x015c, B:55:0x017e), top: B:91:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0118 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:20:0x004c, B:57:0x019e, B:58:0x01ad, B:60:0x01b3, B:61:0x01bf, B:62:0x01c3, B:65:0x01cd, B:66:0x0210, B:68:0x0221, B:70:0x0233, B:71:0x024e, B:72:0x0259, B:73:0x027b, B:75:0x0281, B:76:0x029a, B:24:0x0060, B:38:0x00ce, B:39:0x00e2, B:41:0x00e8, B:43:0x00f7, B:44:0x00fb, B:46:0x0101, B:48:0x0118, B:49:0x0146, B:51:0x014c, B:52:0x015c, B:55:0x017e), top: B:91:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017e A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:20:0x004c, B:57:0x019e, B:58:0x01ad, B:60:0x01b3, B:61:0x01bf, B:62:0x01c3, B:65:0x01cd, B:66:0x0210, B:68:0x0221, B:70:0x0233, B:71:0x024e, B:72:0x0259, B:73:0x027b, B:75:0x0281, B:76:0x029a, B:24:0x0060, B:38:0x00ce, B:39:0x00e2, B:41:0x00e8, B:43:0x00f7, B:44:0x00fb, B:46:0x0101, B:48:0x0118, B:49:0x0146, B:51:0x014c, B:52:0x015c, B:55:0x017e), top: B:91:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b3 A[Catch: all -> 0x0066, LOOP:0: B:58:0x01ad->B:60:0x01b3, LOOP_END, TryCatch #1 {all -> 0x0066, blocks: (B:20:0x004c, B:57:0x019e, B:58:0x01ad, B:60:0x01b3, B:61:0x01bf, B:62:0x01c3, B:65:0x01cd, B:66:0x0210, B:68:0x0221, B:70:0x0233, B:71:0x024e, B:72:0x0259, B:73:0x027b, B:75:0x0281, B:76:0x029a, B:24:0x0060, B:38:0x00ce, B:39:0x00e2, B:41:0x00e8, B:43:0x00f7, B:44:0x00fb, B:46:0x0101, B:48:0x0118, B:49:0x0146, B:51:0x014c, B:52:0x015c, B:55:0x017e), top: B:91:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01cd A[Catch: all -> 0x0066, LOOP:1: B:62:0x01c3->B:65:0x01cd, LOOP_END, TRY_ENTER, TryCatch #1 {all -> 0x0066, blocks: (B:20:0x004c, B:57:0x019e, B:58:0x01ad, B:60:0x01b3, B:61:0x01bf, B:62:0x01c3, B:65:0x01cd, B:66:0x0210, B:68:0x0221, B:70:0x0233, B:71:0x024e, B:72:0x0259, B:73:0x027b, B:75:0x0281, B:76:0x029a, B:24:0x0060, B:38:0x00ce, B:39:0x00e2, B:41:0x00e8, B:43:0x00f7, B:44:0x00fb, B:46:0x0101, B:48:0x0118, B:49:0x0146, B:51:0x014c, B:52:0x015c, B:55:0x017e), top: B:91:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0221 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:20:0x004c, B:57:0x019e, B:58:0x01ad, B:60:0x01b3, B:61:0x01bf, B:62:0x01c3, B:65:0x01cd, B:66:0x0210, B:68:0x0221, B:70:0x0233, B:71:0x024e, B:72:0x0259, B:73:0x027b, B:75:0x0281, B:76:0x029a, B:24:0x0060, B:38:0x00ce, B:39:0x00e2, B:41:0x00e8, B:43:0x00f7, B:44:0x00fb, B:46:0x0101, B:48:0x0118, B:49:0x0146, B:51:0x014c, B:52:0x015c, B:55:0x017e), top: B:91:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0281 A[Catch: all -> 0x0066, LOOP:2: B:73:0x027b->B:75:0x0281, LOOP_END, TryCatch #1 {all -> 0x0066, blocks: (B:20:0x004c, B:57:0x019e, B:58:0x01ad, B:60:0x01b3, B:61:0x01bf, B:62:0x01c3, B:65:0x01cd, B:66:0x0210, B:68:0x0221, B:70:0x0233, B:71:0x024e, B:72:0x0259, B:73:0x027b, B:75:0x0281, B:76:0x029a, B:24:0x0060, B:38:0x00ce, B:39:0x00e2, B:41:0x00e8, B:43:0x00f7, B:44:0x00fb, B:46:0x0101, B:48:0x0118, B:49:0x0146, B:51:0x014c, B:52:0x015c, B:55:0x017e), top: B:91:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02d3  */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [feav] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        feav feavVar;
        Object objG;
        feav feavVar2;
        ArrayList arrayList;
        cmjx cmjxVar;
        List list;
        List<cmmh> list2;
        Iterator it;
        Iterator it2;
        cmjx cmjxVar2;
        Object objJ;
        feav feavVar3;
        List list3;
        Object objM;
        List list4;
        feav feavVar4;
        List list5;
        List list6;
        fcyl fcylVar = fcyl.a;
        ?? r2 = this.a;
        ?? r7 = 2;
        try {
            try {
                if (r2 == 0) {
                    fctl.b(obj);
                    feavVar = cmjx.b;
                    this.f = feavVar;
                    this.a = 1;
                    if (feavVar.b(this) != fcylVar) {
                    }
                    return fcylVar;
                }
                if (r2 != 1) {
                    if (r2 == 2) {
                        ?? r22 = this.d;
                        feav feavVar5 = (feav) this.f;
                        fctl.b(obj);
                        objG = obj;
                        arrayList = r22;
                        feavVar2 = feavVar5;
                        List listAo = fcva.ao((Iterable) objG);
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : listAo) {
                            if (arrayList.contains(((cmmh) obj2).c)) {
                                arrayList2.add(obj2);
                            } else {
                                arrayList3.add(obj2);
                            }
                        }
                        fcti fctiVar = new fcti(arrayList2, arrayList3);
                        List list7 = (List) fctiVar.a;
                        List list8 = (List) fctiVar.b;
                        cmjxVar = this.b;
                        if (cmjxVar.m.a()) {
                            cmkj cmkjVar = (cmkj) cmjxVar.i.b();
                            Set setAv = fcva.av(list7);
                            eoaz eoazVar = this.c;
                            fcvq fcvqVar = fcvq.a;
                            this.f = feavVar2;
                            this.d = list7;
                            this.e = list8;
                            this.a = 4;
                            list2 = list8;
                            list = list7;
                            r7 = feavVar2;
                            if (cmkjVar.o(setAv, true, eoazVar, fcvqVar) != fcylVar) {
                                ArrayList arrayList4 = new ArrayList(fcva.p(list2, 10));
                                it = list2.iterator();
                                while (it.hasNext()) {
                                }
                                it2 = arrayList4.iterator();
                                while (it2.hasNext()) {
                                }
                                cmjxVar2 = this.b;
                                if (((ascg) cmjxVar2.l.b()).a()) {
                                }
                                ekrw ekrwVarH = cmjx.a.h();
                                ekrwVarH.X(eksq.a, "BugleSimStateTracker");
                                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl$verifySimRemoval$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 501, "PhoneSimsStateUpdaterImpl.kt");
                                ArrayList arrayList5 = new ArrayList(fcva.p(list2, 10));
                                while (r2.hasNext()) {
                                }
                                ekrdVar.t("Broadcasting SimRemoval for: %s", arrayList5);
                                cmkj cmkjVar2 = (cmkj) cmjxVar2.i.b();
                                this.f = r7;
                                this.d = list;
                                this.e = null;
                                this.a = 5;
                                objJ = cmkjVar2.j();
                                if (objJ != fcylVar) {
                                }
                            }
                            return fcylVar;
                        }
                        Set setJ = cmjx.j(fcva.av(list7), fcva.av(listAo));
                        ekrw ekrwVarH2 = cmjx.a.h();
                        ekrwVarH2.X(eksq.a, "BugleSimStateTracker");
                        ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl$verifySimRemoval$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 473, "PhoneSimsStateUpdaterImpl.kt");
                        ArrayList arrayList6 = new ArrayList(fcva.p(setJ, 10));
                        Iterator it3 = setJ.iterator();
                        while (it3.hasNext()) {
                            arrayList6.add(((eoay) it3.next()).name());
                        }
                        ekrdVar2.t("SimSubscriptionInfosDifferenceTypes: %s", arrayList6);
                        cmkj cmkjVar3 = (cmkj) cmjxVar.i.b();
                        Set setAv2 = fcva.av(list7);
                        eoaz eoazVar2 = this.c;
                        this.f = feavVar2;
                        this.d = list7;
                        this.e = list8;
                        this.a = 3;
                        if (cmkjVar3.o(setAv2, true, eoazVar2, setJ) != fcylVar) {
                            list2 = list8;
                            list = list7;
                            r7 = feavVar2;
                            ArrayList arrayList42 = new ArrayList(fcva.p(list2, 10));
                            it = list2.iterator();
                            while (it.hasNext()) {
                            }
                            it2 = arrayList42.iterator();
                            while (it2.hasNext()) {
                            }
                            cmjxVar2 = this.b;
                            if (((ascg) cmjxVar2.l.b()).a()) {
                            }
                            ekrw ekrwVarH3 = cmjx.a.h();
                            ekrwVarH3.X(eksq.a, "BugleSimStateTracker");
                            ekrd ekrdVar3 = (ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl$verifySimRemoval$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 501, "PhoneSimsStateUpdaterImpl.kt");
                            ArrayList arrayList52 = new ArrayList(fcva.p(list2, 10));
                            while (r2.hasNext()) {
                            }
                            ekrdVar3.t("Broadcasting SimRemoval for: %s", arrayList52);
                            cmkj cmkjVar22 = (cmkj) cmjxVar2.i.b();
                            this.f = r7;
                            this.d = list;
                            this.e = null;
                            this.a = 5;
                            objJ = cmkjVar22.j();
                            if (objJ != fcylVar) {
                            }
                        }
                        return fcylVar;
                    }
                    if (r2 == 3) {
                        ?? r23 = this.e;
                        list6 = r23;
                        list5 = this.d;
                        feavVar4 = (feav) this.f;
                    } else {
                        if (r2 != 4) {
                            if (r2 != 5) {
                                ?? r0 = this.d;
                                feav feavVar6 = (feav) this.f;
                                fctl.b(obj);
                                feavVar3 = feavVar6;
                                objM = obj;
                                list4 = r0;
                                cmmd cmmdVar = (cmmd) cmme.a.createBuilder();
                                cmmdVar.getClass();
                                DesugarCollections.unmodifiableList(((cmme) cmmdVar.instance).c).getClass();
                                cmmf.c(list4, cmmdVar);
                                cmmf.b((cmmb) objM, cmmdVar);
                                cmme cmmeVarA = cmmf.a(cmmdVar);
                                this.b.h.b(cmmeVarA);
                                feavVar3.d();
                                return cmmeVarA;
                            }
                            ?? r24 = this.d;
                            feavVar3 = (feav) this.f;
                            try {
                                fctl.b(obj);
                                list3 = r24;
                                objJ = obj;
                                cmjx cmjxVar3 = this.b;
                                cmmb cmmbVarD = cmjxVar3.d((cmmb) objJ);
                                cmkj cmkjVar4 = (cmkj) cmjxVar3.i.b();
                                this.f = feavVar3;
                                this.d = list3;
                                this.a = 6;
                                objM = cmkjVar4.m(cmmbVarD);
                                if (objM != fcylVar) {
                                    return fcylVar;
                                }
                                list4 = list3;
                                cmmd cmmdVar2 = (cmmd) cmme.a.createBuilder();
                                cmmdVar2.getClass();
                                DesugarCollections.unmodifiableList(((cmme) cmmdVar2.instance).c).getClass();
                                cmmf.c(list4, cmmdVar2);
                                cmmf.b((cmmb) objM, cmmdVar2);
                                cmme cmmeVarA2 = cmmf.a(cmmdVar2);
                                this.b.h.b(cmmeVarA2);
                                feavVar3.d();
                                return cmmeVarA2;
                            } catch (Throwable th) {
                                th = th;
                                r2 = feavVar3;
                                r2.d();
                                throw th;
                            }
                        }
                        ?? r25 = this.e;
                        list6 = r25;
                        list5 = this.d;
                        feavVar4 = (feav) this.f;
                    }
                    fctl.b(obj);
                    list2 = list6;
                    list = list5;
                    r7 = feavVar4;
                    ArrayList arrayList422 = new ArrayList(fcva.p(list2, 10));
                    it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList422.add(((cmmh) it.next()).c);
                    }
                    it2 = arrayList422.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        cmjx cmjxVar4 = this.b;
                        str.getClass();
                        ekrw ekrwVarH4 = cmjx.a.h();
                        ekrwVarH4.X(eksq.a, "BugleSimStateTracker");
                        Iterator it4 = it2;
                        ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "broadcastSimRemovalIntent", 526, "PhoneSimsStateUpdaterImpl.kt")).t("Broadcasting SimRemoval for: %s", dhiz.SIM_ID.c(str));
                        Intent intent = new Intent(RcsIntents.ACTION_RCS_SIM_REMOVED);
                        intent.putExtra(RcsIntents.EXTRA_PREVIOUS_SIM_ID, str);
                        dhjm.b(cmjxVar4.c, intent, "com.google.android.apps.messaging.rcsprovisioning.RcsProvisioningBroadcastReceiver", dhjl.SIM_STATE_TRACKER);
                        it2 = it4;
                    }
                    cmjxVar2 = this.b;
                    if (((ascg) cmjxVar2.l.b()).a()) {
                        Set setAv3 = fcva.av(list2);
                        Set set = (Set) cmjxVar2.k.b();
                        if (set.isEmpty()) {
                            ekrw ekrwVarE = cmjx.a.e();
                            ekrwVarE.X(eksq.a, "BugleSimStateTracker");
                            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "handleSimRemoval", 650, "PhoneSimsStateUpdaterImpl.kt")).q("No sim changed listeners registered.");
                        } else {
                            auvw.k(cmjxVar2.d, null, null, new cmjq(set, setAv3, null), 3);
                        }
                    }
                    ekrw ekrwVarH32 = cmjx.a.h();
                    ekrwVarH32.X(eksq.a, "BugleSimStateTracker");
                    ekrd ekrdVar32 = (ekrd) ekrwVarH32.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl$verifySimRemoval$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 501, "PhoneSimsStateUpdaterImpl.kt");
                    ArrayList arrayList522 = new ArrayList(fcva.p(list2, 10));
                    for (cmmh cmmhVar : list2) {
                        arrayList522.add(new fcti(dhiz.SIM_ID.c(cmmhVar.c), cmmhVar.p));
                    }
                    ekrdVar32.t("Broadcasting SimRemoval for: %s", arrayList522);
                    cmkj cmkjVar222 = (cmkj) cmjxVar2.i.b();
                    this.f = r7;
                    this.d = list;
                    this.e = null;
                    this.a = 5;
                    objJ = cmkjVar222.j();
                    if (objJ != fcylVar) {
                        feavVar3 = r7;
                        list3 = list;
                        cmjx cmjxVar32 = this.b;
                        cmmb cmmbVarD2 = cmjxVar32.d((cmmb) objJ);
                        cmkj cmkjVar42 = (cmkj) cmjxVar32.i.b();
                        this.f = feavVar3;
                        this.d = list3;
                        this.a = 6;
                        objM = cmkjVar42.m(cmmbVarD2);
                        if (objM != fcylVar) {
                        }
                    }
                    return fcylVar;
                }
                feavVar = (feav) this.f;
                fctl.b(obj);
                cmjx cmjxVar5 = this.b;
                List listM = ((crny) cmjxVar5.e.b()).m();
                ArrayList arrayList7 = new ArrayList(fcva.p(listM, 10));
                Iterator it5 = listM.iterator();
                while (it5.hasNext()) {
                    arrayList7.add(cmjxVar5.h(((crof) it5.next()).a()));
                }
                cmkj cmkjVar5 = (cmkj) cmjxVar5.i.b();
                this.f = feavVar;
                this.d = arrayList7;
                this.a = 2;
                objG = cmkjVar5.g();
                if (objG != fcylVar) {
                    feavVar2 = feavVar;
                    arrayList = arrayList7;
                    List listAo2 = fcva.ao((Iterable) objG);
                    ArrayList arrayList22 = new ArrayList();
                    ArrayList arrayList32 = new ArrayList();
                    while (r15.hasNext()) {
                    }
                    fcti fctiVar2 = new fcti(arrayList22, arrayList32);
                    List list72 = (List) fctiVar2.a;
                    List list82 = (List) fctiVar2.b;
                    cmjxVar = this.b;
                    if (cmjxVar.m.a()) {
                    }
                }
                return fcylVar;
            } catch (Throwable th2) {
                th = th2;
                r2 = r7;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cmjw cmjwVar = new cmjw(fcxyVar, this.b, this.c);
        cmjwVar.f = obj;
        return cmjwVar;
    }
}
