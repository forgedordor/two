package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.BatteryManager;
import android.telephony.PhoneNumberUtils;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ciqt implements ehwh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet");
    public final fdjx b;
    public final Context c;
    public final crnp d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final cmqj i;
    public final bbdl j;
    public final dqsn k;
    public final fcsu l;
    public final fcsu m;
    public final ecjh n;
    public final cogw o;
    public final fctc p;
    private final fcyh q;
    private final ains r;
    private final alrj s;
    private final avpc t;
    private final aofc u;
    private final fcsu v;
    private final fcsu w;
    private final cqba x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ciqt(fdjx fdjxVar, fcyh fcyhVar, cqba cqbaVar, Context context, ains ainsVar, crnp crnpVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cmqj cmqjVar, alrj alrjVar, avpc avpcVar, bbdl bbdlVar, aofc aofcVar, dqsn dqsnVar, fcsu fcsuVar5, fcsu fcsuVar6, ecjh ecjhVar, cogw cogwVar, fcsu fcsuVar7, fcsu fcsuVar8) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        cqbaVar.getClass();
        context.getClass();
        ainsVar.getClass();
        crnpVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        cmqjVar.getClass();
        alrjVar.getClass();
        avpcVar.getClass();
        bbdlVar.getClass();
        aofcVar.getClass();
        dqsnVar.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        ecjhVar.getClass();
        cogwVar.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        this.b = fdjxVar;
        this.q = fcyhVar;
        this.x = cqbaVar;
        this.c = context;
        this.r = ainsVar;
        this.d = crnpVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = cmqjVar;
        this.s = alrjVar;
        this.t = avpcVar;
        this.j = bbdlVar;
        this.u = aofcVar;
        this.k = dqsnVar;
        this.l = fcsuVar5;
        this.m = fcsuVar6;
        this.n = ecjhVar;
        this.o = cogwVar;
        this.v = fcsuVar7;
        this.w = fcsuVar8;
        this.p = fctd.a(new fdae() { // from class: cipn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Object systemService = this.a.c.getSystemService("batterymanager");
                systemService.getClass();
                return (BatteryManager) systemService;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List i(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
            ArrayList arrayList2 = new ArrayList(fcva.p(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ParticipantsTable.BindData) it.next()).R());
            }
            if (!arrayList2.contains(bindData.R())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.ehwh
    public final /* bridge */ /* synthetic */ ListenableFuture a() throws IOException {
        eieu eieuVarH = eiiy.h("RepairForkedMmsGroupSynclet#sync");
        try {
            eiju eijuVarC = auvw.c(this.b, fcyi.a, fdjz.a, new ciqr(this, null));
            fczl.a(eieuVarH, null);
            return eijuVarC;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011c, code lost:
    
        if (r1 != r3) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0252 A[LOOP:1: B:71:0x024c->B:73:0x0252, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v0, types: [ciqt] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0155 -> B:48:0x0156). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(boolean z, fcxy fcxyVar) throws Throwable {
        cipx cipxVar;
        boolean z2;
        Object objA;
        Iterator it;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Iterator it2;
        if (fcxyVar instanceof cipx) {
            cipxVar = (cipx) fcxyVar;
            int i = cipxVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                cipxVar.h = i - Integer.MIN_VALUE;
            } else {
                cipxVar = new cipx(this, fcxyVar);
            }
        }
        Object objA2 = cipxVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = cipxVar.h;
        int i3 = 4;
        if (i2 == 0) {
            fctl.b(objA2);
            z2 = z;
            cipxVar.a = z2;
            cipxVar.h = 1;
            objA = eicj.a(this.q, new ciqm(this, null), cipxVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            boolean z3 = cipxVar.a;
            fctl.b(objA2);
            objA = objA2;
            z2 = z3;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    fctl.b(objA2);
                    Iterable iterable = (Iterable) objA2;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), 16));
                    it = iterable.iterator();
                    linkedHashMap = linkedHashMap3;
                    if (it.hasNext()) {
                    }
                    return fcylVar;
                }
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ?? r2 = cipxVar.b;
                    fctl.b(objA2);
                    linkedHashMap2 = r2;
                    Map mapA = fcvs.a(new ciqn(linkedHashMap2.values()));
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    for (Map.Entry entry : mapA.entrySet()) {
                        if (((Number) entry.getValue()).intValue() > 0) {
                            linkedHashMap4.put(entry.getKey(), entry.getValue());
                        }
                    }
                    it2 = linkedHashMap4.entrySet().iterator();
                    while (it2.hasNext()) {
                        this.r.f("Bugle.Rcs.Groups.RepairForkedMmsGroup.Result.Counts", ((cipq) ((Map.Entry) it2.next()).getKey()).h, ((Number) r3.getValue()).intValue());
                    }
                    return new cipv(linkedHashMap2);
                }
                ?? r4 = cipxVar.e;
                ?? r8 = cipxVar.d;
                ?? r9 = cipxVar.c;
                ?? r10 = cipxVar.b;
                fctl.b(objA2);
                bojh bojhVar = r4;
                LinkedHashMap linkedHashMap5 = r8;
                Iterator it3 = r9;
                cipq cipqVar = (cipq) objA2;
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleGroupManagement");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                bojh bojhVar2 = bojhVar;
                ekrdVar.X(cqnc.s, bojhVar2.C());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "doSyncInTrace", 197, "RepairForkedMmsGroupSynclet.kt")).t("Repair result: %s", cipqVar);
                fcti fctiVar = new fcti(bojhVar2.C(), cipqVar);
                linkedHashMap5.put(fctiVar.a, fctiVar.b);
                linkedHashMap = r10;
                i3 = 4;
                it = it3;
                if (it.hasNext()) {
                    bojh bojhVar3 = (bojh) it.next();
                    cipxVar.b = linkedHashMap;
                    cipxVar.c = it;
                    cipxVar.d = linkedHashMap;
                    cipxVar.e = bojhVar3;
                    cipxVar.h = i3;
                    objA2 = h(bojhVar3, cipxVar);
                    if (objA2 != fcylVar) {
                        r10 = linkedHashMap;
                        bojhVar = bojhVar3;
                        linkedHashMap5 = linkedHashMap;
                        it3 = it;
                        cipq cipqVar2 = (cipq) objA2;
                        ekrw ekrwVarH2 = a.h();
                        ekrwVarH2.X(eksq.a, "BugleGroupManagement");
                        ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                        bojh bojhVar22 = bojhVar;
                        ekrdVar2.X(cqnc.s, bojhVar22.C());
                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "doSyncInTrace", 197, "RepairForkedMmsGroupSynclet.kt")).t("Repair result: %s", cipqVar2);
                        fcti fctiVar2 = new fcti(bojhVar22.C(), cipqVar2);
                        linkedHashMap5.put(fctiVar2.a, fctiVar2.b);
                        linkedHashMap = r10;
                        i3 = 4;
                        it = it3;
                        if (it.hasNext()) {
                            cipxVar.b = linkedHashMap;
                            cipxVar.c = null;
                            cipxVar.d = null;
                            cipxVar.e = null;
                            cipxVar.h = 5;
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                if (((cipq) entry2.getValue()) != cipq.e) {
                                    linkedHashMap6.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            Set setKeySet = linkedHashMap6.keySet();
                            final ArrayList arrayList = new ArrayList(fcva.p(setKeySet, 10));
                            Iterator it4 = setKeySet.iterator();
                            while (it4.hasNext()) {
                                arrayList.add(((ConversationIdType) it4.next()).a());
                            }
                            Object objB = crrj.b(this.n, new fdap() { // from class: cipp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    List list = arrayList;
                                    ciqu ciquVar = (ciqu) obj;
                                    LinkedHashMap linkedHashMap7 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
                                    for (Object obj2 : list) {
                                        linkedHashMap7.put(obj2, true);
                                    }
                                    ciquVar.copyOnWrite();
                                    ciqw ciqwVar = (ciqw) ciquVar.instance;
                                    ciqw ciqwVar2 = ciqw.a;
                                    evub evubVar = ciqwVar.d;
                                    if (!evubVar.b) {
                                        ciqwVar.d = evubVar.a();
                                    }
                                    ciqwVar.d.putAll(linkedHashMap7);
                                    return fctx.a;
                                }
                            }, cipxVar);
                            if (objB != fcylVar) {
                                objB = fctx.a;
                            }
                            if (objB != fcylVar) {
                                linkedHashMap2 = linkedHashMap;
                                Map mapA2 = fcvs.a(new ciqn(linkedHashMap2.values()));
                                LinkedHashMap linkedHashMap42 = new LinkedHashMap();
                                while (r1.hasNext()) {
                                }
                                it2 = linkedHashMap42.entrySet().iterator();
                                while (it2.hasNext()) {
                                }
                                return new cipv(linkedHashMap2);
                            }
                        }
                    }
                }
                return fcylVar;
            }
            fctl.b(objA2);
            if (!((Boolean) objA2).booleanValue()) {
                ekrw ekrwVarH3 = a.h();
                ekrwVarH3.X(eksq.a, "BugleGroupManagement");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "doSyncInTrace", 189, "RepairForkedMmsGroupSynclet.kt")).q("Battery is low, skip repair forked MMS groups.");
                return cipt.a;
            }
            ekrw ekrwVarH4 = a.h();
            ekrwVarH4.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "doSyncInTrace", 193, "RepairForkedMmsGroupSynclet.kt")).q("Starting repair forked MMS groups.");
            cipxVar.h = 3;
            objA2 = d(cipxVar);
        }
        if (!((Boolean) objA).booleanValue()) {
            ekrw ekrwVarH5 = a.h();
            ekrwVarH5.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "doSyncInTrace", 179, "RepairForkedMmsGroupSynclet.kt")).q("GM is not the default SMS app, skip repair forked MMS groups.");
            return cipu.a;
        }
        if (!z2 && this.x.a) {
            ekrw ekrwVarH6 = a.h();
            ekrwVarH6.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH6.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "doSyncInTrace", 184, "RepairForkedMmsGroupSynclet.kt")).q("App is not background, skip repair forked MMS groups.");
            return cips.a;
        }
        cipxVar.h = 2;
        objA2 = eicj.a(this.q, new ciql(this, null), cipxVar);
        if (objA2 != fcylVar) {
            if (!((Boolean) objA2).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        ciqa ciqaVar;
        if (fcxyVar instanceof ciqa) {
            ciqaVar = (ciqa) fcxyVar;
            int i = ciqaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ciqaVar.c = i - Integer.MIN_VALUE;
            } else {
                ciqaVar = new ciqa(this, fcxyVar);
            }
        }
        Object objA = ciqaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ciqaVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            String[] strArr = MessagesTable.a;
            brec brecVar = new brec();
            brecVar.m(conversationIdType);
            brecVar.ae(100);
            brecVar.ac();
            brdv brdvVar = new brdv(brecVar);
            fcyh fcyhVar = this.q;
            ciqb ciqbVar = new ciqb(this, brdvVar, null);
            ciqaVar.c = 1;
            objA = eicj.a(fcyhVar, ciqbVar, ciqaVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        MessageCoreData messageCoreData = (MessageCoreData) objA;
        if (messageCoreData != null) {
            return messageCoreData.u();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        ciqc ciqcVar;
        if (fcxyVar instanceof ciqc) {
            ciqcVar = (ciqc) fcxyVar;
            int i = ciqcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ciqcVar.c = i - Integer.MIN_VALUE;
            } else {
                ciqcVar = new ciqc(this, fcxyVar);
            }
        }
        Object objA = ciqcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ciqcVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVar = this.q;
            ciqf ciqfVar = new ciqf(this, null);
            ciqcVar.c = 1;
            objA = eicj.a(fcyhVar, ciqfVar, ciqcVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        ciqg ciqgVar;
        if (fcxyVar instanceof ciqg) {
            ciqgVar = (ciqg) fcxyVar;
            int i = ciqgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ciqgVar.c = i - Integer.MIN_VALUE;
            } else {
                ciqgVar = new ciqg(this, fcxyVar);
            }
        }
        Object objC = ciqgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ciqgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.n.a();
            listenableFutureA.getClass();
            ciqgVar.c = 1;
            objC = fdxs.c(listenableFutureA, ciqgVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(((ciqw) objC).d);
        mapUnmodifiableMap.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            Boolean bool = (Boolean) entry.getValue();
            bool.getClass();
            if (bool.booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(fcva.p(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(barn.b((String) it.next()));
        }
        return fcva.av(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bojh bojhVar, fcxy fcxyVar) throws Throwable {
        ciqi ciqiVar;
        Optional optionalO;
        if (fcxyVar instanceof ciqi) {
            ciqiVar = (ciqi) fcxyVar;
            int i = ciqiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ciqiVar.c = i - Integer.MIN_VALUE;
            } else {
                ciqiVar = new ciqi(this, fcxyVar);
            }
        }
        Object objC = ciqiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ciqiVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            SelfIdentityId selfIdentityIdC = aofa.c(bojhVar.T());
            if (selfIdentityIdC == null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleGroupManagement");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "getSelfMessagingIdentity", 325, "RepairForkedMmsGroupSynclet.kt")).q("Current self id is not present.");
                return null;
            }
            eiju eijuVarE = this.u.e(selfIdentityIdC);
            ciqiVar.c = 1;
            objC = fdxs.c(eijuVarE, ciqiVar);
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
        aoer aoerVar = (aoer) fdct.b((Optional) objC);
        if (aoerVar == null || (optionalO = aoerVar.o()) == null) {
            return null;
        }
        return (alqm) fdct.b(optionalO);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        ciqk ciqkVar;
        if (fcxyVar instanceof ciqk) {
            ciqkVar = (ciqk) fcxyVar;
            int i = ciqkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ciqkVar.c = i - Integer.MIN_VALUE;
            } else {
                ciqkVar = new ciqk(this, fcxyVar);
            }
        }
        Object objC = ciqkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ciqkVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.n.a();
            listenableFutureA.getClass();
            ciqkVar.c = 1;
            objC = fdxs.c(listenableFutureA, ciqkVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        evvp evvpVar = ((ciqw) objC).c;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        evvpVar.getClass();
        fcsu fcsuVar = this.v;
        Instant instantD = evxd.d(evvpVar);
        Object objB = fcsuVar.b();
        objB.getClass();
        return Boolean.valueOf(instantD.plus(evxd.c((evrj) objB)).isBefore(this.o.f()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0255, code lost:
    
        if (r0 == r7) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0287, code lost:
    
        if (r0 != r7) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(bojh bojhVar, fcxy fcxyVar) throws Throwable {
        ciqq ciqqVar;
        Object obj;
        Uri uri;
        Object objA;
        Uri uri2;
        Object obj2;
        axcy axcyVar;
        alqm alqmVar;
        alqm alqmVar2;
        axcy axcyVar2;
        List list;
        ArrayList<String> arrayList;
        List arrayList2;
        axcy axcyVar3;
        Object obj3;
        bojh bojhVar2;
        if (fcxyVar instanceof ciqq) {
            ciqqVar = (ciqq) fcxyVar;
            int i = ciqqVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ciqqVar.f = i - Integer.MIN_VALUE;
            } else {
                ciqqVar = new ciqq(this, fcxyVar);
            }
        }
        ciqq ciqqVar2 = ciqqVar;
        Object objC = ciqqVar2.d;
        Object obj4 = fcyl.a;
        switch (ciqqVar2.f) {
            case 0:
                fctl.b(objC);
                ConversationIdType conversationIdTypeC = bojhVar.C();
                conversationIdTypeC.getClass();
                obj = bojhVar;
                ciqqVar2.a = obj;
                ciqqVar2.f = 1;
                objC = c(conversationIdTypeC, ciqqVar2);
                if (objC != obj4) {
                    uri = (Uri) objC;
                    if (uri != null) {
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleGroupManagement");
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "repairConversationIfNeeded", 234, "RepairForkedMmsGroupSynclet.kt")).q("No incoming message that has smsMessage Uri");
                        return cipq.d;
                    }
                    ciqqVar2.a = obj;
                    ciqqVar2.b = uri;
                    ciqqVar2.f = 2;
                    SelfIdentityId selfIdentityIdC = aofa.c(((bojh) obj).T());
                    if (selfIdentityIdC == null) {
                        ekrw ekrwVarJ2 = a.j();
                        ekrwVarJ2.X(eksq.a, "BugleGroupManagement");
                        ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "getSubscription", 313, "RepairForkedMmsGroupSynclet.kt")).q("Current self id is not present.");
                        objA = null;
                    } else {
                        objA = eicj.a(this.q, new ciqj(this, selfIdentityIdC, null), ciqqVar2);
                    }
                    if (objA != obj4) {
                        Object obj5 = objA;
                        uri2 = uri;
                        objC = obj5;
                        obj2 = obj;
                        axcyVar = (axcy) objC;
                        if (axcyVar != null) {
                            ekrw ekrwVarJ3 = a.j();
                            ekrwVarJ3.X(eksq.a, "BugleGroupManagement");
                            ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "repairConversationIfNeeded", 240, "RepairForkedMmsGroupSynclet.kt")).q("no subscription found for self identity.");
                            return cipq.e;
                        }
                        ciqqVar2.a = obj2;
                        ciqqVar2.b = uri2;
                        ciqqVar2.c = axcyVar;
                        ciqqVar2.f = 3;
                        objC = f((bojh) obj2, ciqqVar2);
                        if (objC != obj4) {
                            alqmVar = (alqm) objC;
                            if (alqmVar != null) {
                                ekrw ekrwVarJ4 = a.j();
                                ekrwVarJ4.X(eksq.a, "BugleGroupManagement");
                                ((ekrd) ekrwVarJ4.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "repairConversationIfNeeded", 245, "RepairForkedMmsGroupSynclet.kt")).q("Self number is not available.");
                                return cipq.e;
                            }
                            ciqqVar2.a = obj2;
                            ciqqVar2.b = axcyVar;
                            ciqqVar2.c = alqmVar;
                            ciqqVar2.f = 4;
                            Object objA2 = eicj.a(this.q, new ciqh(this, uri2, null), ciqqVar2);
                            if (objA2 != obj4) {
                                axcy axcyVar4 = axcyVar;
                                alqmVar2 = alqmVar;
                                objC = objA2;
                                axcyVar2 = axcyVar4;
                                list = (List) objC;
                                arrayList = new ArrayList();
                                for (Object obj6 : list) {
                                    if (!PhoneNumberUtils.compare(alqmVar2.l(), (String) obj6)) {
                                        arrayList.add(obj6);
                                    }
                                }
                                if (list.size() != arrayList.size()) {
                                    ekrw ekrwVarJ5 = a.j();
                                    ekrwVarJ5.X(eksq.a, "BugleGroupManagement");
                                    ((ekrd) ekrwVarJ5.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "repairConversationIfNeeded", 257, "RepairForkedMmsGroupSynclet.kt")).q("Self identity is not present in the raw participants.");
                                    return cipq.g;
                                }
                                if (arrayList.size() < 2) {
                                    ekrw ekrwVarJ6 = a.j();
                                    ekrwVarJ6.X(eksq.a, "BugleGroupManagement");
                                    ((ekrd) ekrwVarJ6.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet", "repairConversationIfNeeded", 265, "RepairForkedMmsGroupSynclet.kt")).r("Conversation has %d participants excluding self.", arrayList.size());
                                    return cipq.f;
                                }
                                arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                                for (String str : arrayList) {
                                    arrayList2.add(this.s.n(str));
                                }
                                eiju eijuVarJ = this.t.j(ekfv.a(arrayList));
                                ciqqVar2.a = obj2;
                                ciqqVar2.b = axcyVar2;
                                ciqqVar2.c = arrayList2;
                                ciqqVar2.f = 5;
                                objC = fdxs.c(eijuVarJ, ciqqVar2);
                                if (objC != obj4) {
                                    axcyVar3 = axcyVar2;
                                    obj3 = obj2;
                                    objC.getClass();
                                    bojhVar2 = (bojh) fdct.b((Optional) objC);
                                    if (bojhVar2 != null) {
                                        ConversationIdType conversationIdTypeC2 = ((bojh) obj3).C();
                                        conversationIdTypeC2.getClass();
                                        int iE = axcyVar3.e();
                                        ciqqVar2.a = null;
                                        ciqqVar2.b = null;
                                        ciqqVar2.c = null;
                                        ciqqVar2.f = 6;
                                        Object objA3 = eicj.a(this.q, new cipz(this, arrayList2, conversationIdTypeC2, iE, null), ciqqVar2);
                                        if (objA3 != obj4) {
                                            objA3 = fctx.a;
                                            break;
                                        }
                                    } else {
                                        bojh bojhVar3 = (bojh) obj3;
                                        if (fdbq.f(bojhVar2.C(), bojhVar3.C())) {
                                            return cipq.a;
                                        }
                                        ciqqVar2.a = null;
                                        ciqqVar2.b = null;
                                        ciqqVar2.c = null;
                                        ciqqVar2.f = 7;
                                        Object objA4 = eicj.a(this.q, new ciqp(this, bojhVar3, bojhVar2, null), ciqqVar2);
                                        if (objA4 != obj4) {
                                            objA4 = fctx.a;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return obj4;
            case 1:
                obj = ciqqVar2.a;
                fctl.b(objC);
                uri = (Uri) objC;
                if (uri != null) {
                }
                break;
            case 2:
                Uri uri3 = (Uri) ciqqVar2.b;
                Object obj7 = ciqqVar2.a;
                fctl.b(objC);
                obj2 = obj7;
                uri2 = uri3;
                axcyVar = (axcy) objC;
                if (axcyVar != null) {
                }
                break;
            case 3:
                axcyVar = (axcy) ciqqVar2.c;
                uri2 = (Uri) ciqqVar2.b;
                obj2 = ciqqVar2.a;
                fctl.b(objC);
                alqmVar = (alqm) objC;
                if (alqmVar != null) {
                }
                break;
            case 4:
                alqmVar2 = (alqm) ciqqVar2.c;
                axcyVar2 = (axcy) ciqqVar2.b;
                obj2 = ciqqVar2.a;
                fctl.b(objC);
                list = (List) objC;
                arrayList = new ArrayList();
                while (r14.hasNext()) {
                }
                if (list.size() != arrayList.size()) {
                }
                break;
            case 5:
                arrayList2 = (List) ciqqVar2.c;
                axcyVar3 = (axcy) ciqqVar2.b;
                obj3 = ciqqVar2.a;
                fctl.b(objC);
                objC.getClass();
                bojhVar2 = (bojh) fdct.b((Optional) objC);
                if (bojhVar2 != null) {
                }
                return obj4;
            case 6:
                fctl.b(objC);
                return cipq.c;
            case 7:
                fctl.b(objC);
                return cipq.b;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
