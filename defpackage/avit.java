package defpackage;

import j$.time.Instant;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avit implements avii {
    public static final eksp a = eksp.c("BugleContacts");
    public final cmfo b;
    public final avdr c;
    public final avdm d;
    public final fcsu e;
    public final avkx f;
    public final avlc g;
    private final fcyh h;
    private final fcyh i;
    private final cogw j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final bvwk p;
    private final aqvc q;
    private final byeq r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avit(fcyh fcyhVar, fcyh fcyhVar2, cogw cogwVar, byeq byeqVar, cmfo cmfoVar, avdr avdrVar, avdm avdmVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, avkx avkxVar, avlc avlcVar, fcsu fcsuVar6, bvwk bvwkVar, aqvc aqvcVar) {
        fcyhVar.getClass();
        fcyhVar2.getClass();
        cogwVar.getClass();
        byeqVar.getClass();
        cmfoVar.getClass();
        avdrVar.getClass();
        avdmVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        avkxVar.getClass();
        avlcVar.getClass();
        fcsuVar6.getClass();
        aqvcVar.getClass();
        this.h = fcyhVar;
        this.i = fcyhVar2;
        this.j = cogwVar;
        this.r = byeqVar;
        this.b = cmfoVar;
        this.c = avdrVar;
        this.d = avdmVar;
        this.k = fcsuVar;
        this.l = fcsuVar2;
        this.m = fcsuVar3;
        this.e = fcsuVar4;
        this.n = fcsuVar5;
        this.f = avkxVar;
        this.g = avlcVar;
        this.o = fcsuVar6;
        this.p = bvwkVar;
        this.q = aqvcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avii
    public final Object a(int i, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.h), new avis(null, this, i), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0118, code lost:
    
        if (defpackage.fdkj.c(r5, r1) == r3) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0118 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, double d, fdap fdapVar, fcxy fcxyVar) throws Exception {
        avim avimVar;
        double d2;
        avim avimVar2;
        int i;
        fdci fdciVar;
        long j2;
        fdap fdapVar2;
        int iIntValue;
        fdap fdapVar3;
        fdci fdciVar2;
        long j3;
        double d3;
        int i2;
        int i3;
        Exception e;
        cczi ccziVar;
        char c;
        if (fcxyVar instanceof avim) {
            avimVar = (avim) fcxyVar;
            int i4 = avimVar.g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                avimVar.g = i4 - Integer.MIN_VALUE;
            } else {
                avimVar = new avim(this, fcxyVar);
            }
        }
        Object obj = avimVar.e;
        fcyl fcylVar = fcyl.a;
        int i5 = avimVar.g;
        if (i5 == 0) {
            fctl.b(obj);
            Integer num = (Integer) avbs.d.e();
            Long l = (Long) avbs.e.e();
            fdci fdciVar3 = new fdci();
            fdciVar3.a = l;
            d2 = d;
            avimVar2 = avimVar;
            i = 0;
            fdciVar = fdciVar3;
            j2 = j;
            fdapVar2 = fdapVar;
            iIntValue = num.intValue() - 1;
            if (i >= iIntValue) {
            }
            return fcylVar;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            i3 = avimVar.d;
            i2 = avimVar.c;
            d3 = avimVar.b;
            j3 = avimVar.a;
            fdciVar2 = avimVar.h;
            fdapVar3 = avimVar.i;
            fctl.b(obj);
            c = 2;
            avim avimVar3 = avimVar;
            fdapVar2 = fdapVar3;
            fdciVar = fdciVar2;
            fdciVar.a = new Long(fddu.k((long) (((Number) fdciVar.a).doubleValue() * d3), j3));
            i = i3 + 1;
            iIntValue = i2;
            avimVar2 = avimVar3;
            d2 = d3;
            j2 = j3;
            if (i >= iIntValue) {
                try {
                } catch (Exception e2) {
                    e = e2;
                    fdci fdciVar4 = fdciVar;
                    fdapVar3 = fdapVar2;
                    avimVar = avimVar2;
                    long j4 = j2;
                    i2 = iIntValue;
                    d3 = d2;
                    i3 = i;
                    fdciVar2 = fdciVar4;
                    j3 = j4;
                    ccziVar = avbs.j;
                    if (!((Boolean) ccziVar.e()).booleanValue()) {
                    }
                    eksl ekslVar = (eksl) ((eksl) a.j()).g(e);
                    Object obj2 = fdciVar2.a;
                    obj2.getClass();
                    ekslVar.s("Retrying with exponential backoff: %s ms", ((Number) obj2).longValue());
                    Object obj3 = fdciVar2.a;
                    obj3.getClass();
                    long jLongValue = ((Number) obj3).longValue();
                    avimVar.i = (avir) fdapVar3;
                    avimVar.h = fdciVar2;
                    avimVar.a = j3;
                    avimVar.b = d3;
                    avimVar.c = i2;
                    avimVar.d = i3;
                    c = 2;
                    avimVar.g = 2;
                }
                avimVar2.i = (avir) fdapVar2;
                avimVar2.h = fdciVar;
                avimVar2.a = j2;
                avimVar2.b = d2;
                avimVar2.c = iIntValue;
                avimVar2.d = i;
                avimVar2.g = 1;
                Object objInvoke = fdapVar2.invoke(avimVar2);
                if (objInvoke != fcylVar) {
                    return objInvoke;
                }
            } else {
                avimVar2.i = null;
                avimVar2.h = null;
                avimVar2.g = 3;
                Object objInvoke2 = fdapVar2.invoke(avimVar2);
                if (objInvoke2 != fcylVar) {
                    return objInvoke2;
                }
            }
            return fcylVar;
        }
        i3 = avimVar.d;
        i2 = avimVar.c;
        d3 = avimVar.b;
        j3 = avimVar.a;
        fdciVar2 = avimVar.h;
        fdapVar3 = avimVar.i;
        try {
            fctl.b(obj);
            return obj;
        } catch (Exception e3) {
            e = e3;
            ccziVar = avbs.j;
            if (!((Boolean) ccziVar.e()).booleanValue() && (!((Boolean) ccziVar.e()).booleanValue() || !avcb.a(e))) {
                throw e;
            }
            eksl ekslVar2 = (eksl) ((eksl) a.j()).g(e);
            Object obj22 = fdciVar2.a;
            obj22.getClass();
            ekslVar2.s("Retrying with exponential backoff: %s ms", ((Number) obj22).longValue());
            Object obj32 = fdciVar2.a;
            obj32.getClass();
            long jLongValue2 = ((Number) obj32).longValue();
            avimVar.i = (avir) fdapVar3;
            avimVar.h = fdciVar2;
            avimVar.a = j3;
            avimVar.b = d3;
            avimVar.c = i2;
            avimVar.d = i3;
            c = 2;
            avimVar.g = 2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, fcxy fcxyVar) throws Throwable {
        avin avinVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof avin) {
            avinVar = (avin) fcxyVar;
            int i2 = avinVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avinVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avinVar = new avin(this, fcxyVar);
            }
        }
        Object obj = avinVar.a;
        Object obj2 = fcyl.a;
        int i3 = avinVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("ContactsChangeSync#sync");
            try {
                ((eksl) a.e()).q("Syncing changed contacts");
                Object objB = this.m.b();
                objB.getClass();
                avbu.b((ains) objB, 1);
                avinVar.d = eieuVarH;
                avinVar.c = 1;
                if (d(i, avinVar) == obj2) {
                    return obj2;
                }
                eieuVar = eieuVarH;
                fczl.a(eieuVar, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                Object objB2 = this.m.b();
                objB2.getClass();
                avbu.b((ains) objB2, 3);
                throw th;
            }
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        eieuVar = avinVar.d;
        try {
            fctl.b(obj);
            fczl.a(eieuVar, null);
            return fctx.a;
        } catch (Throwable th3) {
            th = th3;
            try {
                Object objB22 = this.m.b();
                objB22.getClass();
                avbu.b((ains) objB22, 3);
                throw th;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v38, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v40, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v36, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v23, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0515, code lost:
    
        if (defpackage.fdin.a(r2, r3, r11) != r8) goto L175;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0295 A[LOOP:12: B:70:0x028f->B:72:0x0295, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x034e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(int i, fcxy fcxyVar) throws Throwable {
        avip avipVar;
        dzub dzubVarA;
        int i2;
        int i3;
        dzub dzubVar;
        int i4;
        ArrayList arrayList;
        avip avipVar2;
        final evvp evvpVar;
        final ArrayList arrayList2;
        final ArrayList arrayList3;
        fcsu fcsuVar;
        int size;
        ArrayList arrayList4;
        avip avipVar3;
        List list;
        Iterator it;
        avip avipVar4;
        eiju eijuVarB;
        ArrayList arrayList5;
        List list2;
        dzub dzubVar2;
        int i5;
        int i6;
        Iterator it2;
        int i7;
        dzfh dzfhVar;
        dzfh dzfhVar2;
        avit avitVar = this;
        if (fcxyVar instanceof avip) {
            avipVar = (avip) fcxyVar;
            int i8 = avipVar.g;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                avipVar.g = i8 - Integer.MIN_VALUE;
            } else {
                avipVar = new avip(avitVar, fcxyVar);
            }
        }
        avip avipVar5 = avipVar;
        Object objC = avipVar5.e;
        fcyl fcylVar = fcyl.a;
        int i9 = avipVar5.g;
        if (i9 == 0) {
            fctl.b(objC);
            dzubVarA = ((ajfo) avitVar.k.b()).a();
            eiju eijuVarH = avitVar.b.h();
            i2 = i;
            avipVar5.i = i2;
            avipVar5.h = dzubVarA;
            avipVar5.g = 1;
            objC = fdxs.c(eijuVarH, avipVar5);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i9 != 1) {
            if (i9 == 2) {
                Object obj = avipVar5.d;
                Object obj2 = avipVar5.c;
                Object obj3 = avipVar5.b;
                evvp evvpVar2 = (evvp) avipVar5.a;
                dzub dzubVar3 = avipVar5.h;
                i3 = avipVar5.i;
                fctl.b(objC);
                arrayList3 = obj;
                avipVar2 = avipVar5;
                arrayList = obj3;
                dzubVar = dzubVar3;
                i4 = 4;
                evvpVar = evvpVar2;
                arrayList2 = obj2;
                fcsuVar = avitVar.e;
                int size2 = arrayList.size();
                size = !((Boolean) fcsuVar.b()).booleanValue() ? arrayList3.size() : arrayList2.size();
                eksp ekspVar = a;
                ((eksl) ekspVar.h()).r("%d changed contacts", size2);
                if (size > 0) {
                    ((eksl) ekspVar.h()).r("%d empty number contacts to be deleted", size);
                }
                fcsu fcsuVar2 = avitVar.l;
                ((ains) fcsuVar2.b()).e("Bugle.Contacts.Sync.ChangedContacts.Count", size2);
                ((ains) fcsuVar2.b()).e("Bugle.Contacts.Sync.ChangedContacts.EmptyNumberDeleted.Count", size);
                avdm avdmVar = avitVar.d;
                if (((Boolean) fcsuVar.b()).booleanValue()) {
                    arrayList4 = arrayList;
                } else {
                    arrayList4 = new ArrayList();
                    for (Object obj4 : arrayList) {
                        if (avdq.c((avdp) obj4)) {
                            arrayList4.add(obj4);
                        }
                    }
                }
                List listB = avdmVar.b(arrayList4);
                if (avitVar.q.a()) {
                    avipVar3 = avipVar2;
                    list = listB;
                } else {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj5 : listB) {
                        if (((bncf) obj5).n() != null) {
                            arrayList6.add(obj5);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj6 : arrayList6) {
                        String strN = ((bncf) obj6).n();
                        Object arrayList7 = linkedHashMap.get(strN);
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            linkedHashMap.put(strN, arrayList7);
                        }
                        ((List) arrayList7).add(obj6);
                    }
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        String str = (String) entry.getKey();
                        List list3 = (List) entry.getValue();
                        bvxb bvxbVar = (bvxb) bvxc.a.createBuilder();
                        bvxbVar.getClass();
                        bvxf.e(bvxbVar);
                        avip avipVar6 = avipVar2;
                        List list4 = listB;
                        ArrayList arrayList9 = new ArrayList(fcva.p(list3, 10));
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            arrayList9.add(((bncf) it3.next()).m());
                        }
                        bvxf.c(arrayList9, bvxbVar);
                        str.getClass();
                        bvxf.b(str, bvxbVar);
                        arrayList8.add(bvxf.a(bvxbVar));
                        avipVar2 = avipVar6;
                        listB = list4;
                    }
                    avipVar3 = avipVar2;
                    list = listB;
                    bvwk bvwkVar = avitVar.p;
                    bvxa bvxaVar = (bvxa) bvxd.a.createBuilder();
                    bvxaVar.getClass();
                    DesugarCollections.unmodifiableList(((bvxd) bvxaVar.instance).e).getClass();
                    bvxaVar.copyOnWrite();
                    bvxd bvxdVar = (bvxd) bvxaVar.instance;
                    bvxdVar.a();
                    evpz.addAll(arrayList8, bvxdVar.e);
                    bvwkVar.a(bvxe.a(bvxaVar));
                }
                ArrayList arrayList10 = new ArrayList(fcva.p(arrayList, 10));
                it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList10.add(new Long(((avdp) it.next()).b));
                }
                final List listAb = fcva.ab(arrayList10);
                avipVar4 = avipVar3;
                final List list5 = list;
                avitVar = this;
                eijuVarB = avitVar.r.b("ContactsChangeSync#sync", new Runnable() { // from class: avil
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        List arrayList11;
                        avdm.d(listAb);
                        avit avitVar2 = this.a;
                        avitVar2.d.c(list5);
                        if (((Boolean) avitVar2.e.b()).booleanValue()) {
                            List list6 = arrayList3;
                            arrayList11 = new ArrayList(fcva.p(list6, 10));
                            Iterator it4 = list6.iterator();
                            while (it4.hasNext()) {
                                arrayList11.add(Long.valueOf(((avcy) it4.next()).a));
                            }
                        } else {
                            arrayList11 = arrayList2;
                        }
                        final evvp evvpVar3 = evvpVar;
                        avdm.d(arrayList11);
                        cmfo cmfoVar = avitVar2.b;
                        final fdap fdapVar = new fdap() { // from class: avij
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj7) {
                                eksp ekspVar2 = avit.a;
                                avda avdaVar = (avda) ((avde) obj7).toBuilder();
                                avdaVar.copyOnWrite();
                                avde avdeVar = (avde) avdaVar.instance;
                                evvp evvpVar4 = evvpVar3;
                                evvpVar4.getClass();
                                avdeVar.e = evvpVar4;
                                avdeVar.b |= 2;
                                return (avde) avdaVar.build();
                            }
                        };
                        cmfoVar.m(new ejvr() { // from class: avik
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj7) {
                                eksp ekspVar2 = avit.a;
                                return fdapVar.invoke(obj7);
                            }
                        });
                    }
                });
                eijuVarB.getClass();
                avipVar4.i = i3;
                avipVar4.h = dzubVar;
                avipVar4.a = arrayList;
                avipVar4.b = arrayList3;
                avipVar4.c = null;
                avipVar4.d = null;
                avipVar4.g = 3;
                if (fdxs.c(eijuVarB, avipVar4) != fcylVar) {
                    arrayList5 = arrayList3;
                    list2 = arrayList;
                    dzubVar2 = dzubVar;
                    i5 = i3;
                    ((ajfo) avitVar.k.b()).g(dzubVar2, avbv.i);
                    if (!list2.isEmpty()) {
                    }
                    if (((Boolean) avitVar.e.b()).booleanValue()) {
                    }
                    return fctx.a;
                }
                return fcylVar;
            }
            if (i9 != 3) {
                if (i9 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                ((eksl) a.h()).q("Enqueued contacts for ContactRecipientChangeSync");
                return fctx.a;
            }
            Object obj7 = avipVar5.b;
            list2 = (List) avipVar5.a;
            dzubVar2 = avipVar5.h;
            i5 = avipVar5.i;
            fctl.b(objC);
            avipVar4 = avipVar5;
            i4 = 4;
            arrayList5 = obj7;
            ((ajfo) avitVar.k.b()).g(dzubVar2, avbv.i);
            if (!list2.isEmpty()) {
                int i10 = i5 - 1;
                if (i5 == 0) {
                    throw null;
                }
                if (i10 == 1) {
                    dzfhVar = avbv.m;
                } else if (i10 != 2) {
                    dzfhVar2 = null;
                    if (dzfhVar2 != null) {
                        long epochMilli = avitVar.j.f().toEpochMilli();
                        long epochMilli2 = avdq.b(list2).toEpochMilli();
                        if (epochMilli2 <= epochMilli) {
                            ((dztw) avitVar.o.b()).b(dzfhVar2, epochMilli2, epochMilli, dzua.SUCCESS);
                        } else {
                            ((eksl) a.j()).t("Invalid duration for %s", dzfhVar2.a);
                        }
                    }
                } else {
                    dzfhVar = avbv.o;
                }
                dzfhVar2 = dzfhVar;
                if (dzfhVar2 != null) {
                }
            }
            if (((Boolean) avitVar.e.b()).booleanValue()) {
                int i11 = i5 - 1;
                ArrayList arrayList11 = new ArrayList(fcva.p(list2, 10));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList11.add(avdq.a((avdp) it4.next()));
                }
                int iLongValue = (int) ((Number) avitVar.n.b()).longValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Object obj8 : arrayList11) {
                    Long lValueOf = Long.valueOf(((avlk) obj8).d);
                    Object arrayList12 = linkedHashMap2.get(lValueOf);
                    if (arrayList12 == null) {
                        arrayList12 = new ArrayList();
                        linkedHashMap2.put(lValueOf, arrayList12);
                    }
                    ((List) arrayList12).add(obj8);
                }
                ArrayList<List> arrayList13 = new ArrayList();
                ArrayList arrayList14 = new ArrayList();
                Iterator it5 = linkedHashMap2.values().iterator();
                while (it5.hasNext()) {
                    arrayList14.addAll((List) it5.next());
                    if (arrayList14.size() >= iLongValue) {
                        arrayList13.add(arrayList14);
                        arrayList14 = new ArrayList();
                    }
                }
                if (fcva.ay(arrayList14)) {
                    arrayList13.add(arrayList14);
                }
                ArrayList arrayList15 = new ArrayList(fcva.p(arrayList13, 10));
                for (List list6 : arrayList13) {
                    avkv avkvVar = (avkv) avkw.a.createBuilder();
                    avkvVar.a(list6);
                    if (i5 == 0) {
                        throw null;
                    }
                    if (i11 == 0) {
                        i7 = 2;
                    } else if (i11 == 1) {
                        i7 = 3;
                    } else if (i11 == 2) {
                        i7 = i4;
                    } else {
                        if (i11 != 3) {
                            throw new fctg();
                        }
                        i7 = 6;
                    }
                    avkvVar.copyOnWrite();
                    avkw avkwVar = (avkw) avkvVar.instance;
                    avkwVar.f = avko.a(i7);
                    avkwVar.b |= 4;
                    arrayList15.add((avkw) avkvVar.build());
                }
                ArrayList arrayList16 = new ArrayList();
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    Object next = it6.next();
                    avcy avcyVar = (avcy) next;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        it2 = it6;
                        List list7 = list2;
                        arrayList16.add(next);
                        list2 = list7;
                    } else {
                        Iterator it7 = list2.iterator();
                        while (it7.hasNext()) {
                            it2 = it6;
                            list2 = list2;
                            if (((avdp) it7.next()).b == avcyVar.a) {
                                break;
                            }
                            it6 = it2;
                        }
                        it2 = it6;
                        List list72 = list2;
                        arrayList16.add(next);
                        list2 = list72;
                    }
                    it6 = it2;
                }
                avla avlaVar = (avla) avlb.a.createBuilder();
                ArrayList arrayList17 = new ArrayList(fcva.p(arrayList16, 10));
                Iterator it8 = arrayList16.iterator();
                while (it8.hasNext()) {
                    arrayList17.add(avcz.a((avcy) it8.next()));
                }
                avlaVar.a(arrayList17);
                if (i5 == 0) {
                    throw null;
                }
                if (i11 == 0) {
                    i6 = 2;
                } else if (i11 == 1) {
                    i6 = 3;
                } else if (i11 == 2) {
                    i6 = i4;
                } else {
                    if (i11 != 3) {
                        throw new fctg();
                    }
                    i6 = 5;
                }
                avlaVar.copyOnWrite();
                avlb avlbVar = (avlb) avlaVar.instance;
                avlbVar.e = avll.a(i6);
                avlbVar.b |= 1;
                evsn evsnVarBuild = avlaVar.build();
                evsnVarBuild.getClass();
                fcyh fcyhVarA = eicg.a(avitVar.i);
                avio avioVar = new avio(null, arrayList15, avitVar, (avlb) evsnVarBuild);
                avipVar4.i = 0;
                avipVar4.h = null;
                avipVar4.a = null;
                avipVar4.b = null;
                avipVar4.g = i4;
            }
            return fctx.a;
        }
        dzubVarA = avipVar5.h;
        i2 = avipVar5.i;
        fctl.b(objC);
        i3 = i2;
        evvp evvpVar3 = ((avde) objC).e;
        if (evvpVar3 == null) {
            evvpVar3 = evvp.a;
        }
        Instant instantOfEpochMilli = Instant.ofEpochMilli(evxc.a(evvpVar3));
        evvp evvpVarC = evxc.c(avitVar.j.f().toEpochMilli());
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        ArrayList arrayList20 = new ArrayList();
        dzubVar = dzubVarA;
        i4 = 4;
        avir avirVar = new avir(arrayList18, this, instantOfEpochMilli, arrayList20, arrayList19, null);
        avipVar5.i = i3;
        avipVar5.h = dzubVar;
        avipVar5.a = evvpVarC;
        avipVar5.b = arrayList18;
        avipVar5.c = arrayList19;
        avipVar5.d = arrayList20;
        avipVar5.g = 2;
        arrayList = arrayList18;
        avitVar = this;
        if (avitVar.b(30000L, 2.0d, avirVar, avipVar5) != fcylVar) {
            avipVar2 = avipVar5;
            evvpVar = evvpVarC;
            arrayList2 = arrayList19;
            arrayList3 = arrayList20;
            fcsuVar = avitVar.e;
            int size22 = arrayList.size();
            if (!((Boolean) fcsuVar.b()).booleanValue()) {
            }
            eksp ekspVar2 = a;
            ((eksl) ekspVar2.h()).r("%d changed contacts", size22);
            if (size > 0) {
            }
            fcsu fcsuVar22 = avitVar.l;
            ((ains) fcsuVar22.b()).e("Bugle.Contacts.Sync.ChangedContacts.Count", size22);
            ((ains) fcsuVar22.b()).e("Bugle.Contacts.Sync.ChangedContacts.EmptyNumberDeleted.Count", size);
            avdm avdmVar2 = avitVar.d;
            if (((Boolean) fcsuVar.b()).booleanValue()) {
            }
            List listB2 = avdmVar2.b(arrayList4);
            if (avitVar.q.a()) {
            }
            ArrayList arrayList102 = new ArrayList(fcva.p(arrayList, 10));
            it = arrayList.iterator();
            while (it.hasNext()) {
            }
            final List listAb2 = fcva.ab(arrayList102);
            avipVar4 = avipVar3;
            final List list52 = list;
            avitVar = this;
            eijuVarB = avitVar.r.b("ContactsChangeSync#sync", new Runnable() { // from class: avil
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    List arrayList112;
                    avdm.d(listAb2);
                    avit avitVar2 = this.a;
                    avitVar2.d.c(list52);
                    if (((Boolean) avitVar2.e.b()).booleanValue()) {
                        List list62 = arrayList3;
                        arrayList112 = new ArrayList(fcva.p(list62, 10));
                        Iterator it42 = list62.iterator();
                        while (it42.hasNext()) {
                            arrayList112.add(Long.valueOf(((avcy) it42.next()).a));
                        }
                    } else {
                        arrayList112 = arrayList2;
                    }
                    final evvp evvpVar32 = evvpVar;
                    avdm.d(arrayList112);
                    cmfo cmfoVar = avitVar2.b;
                    final fdap fdapVar = new fdap() { // from class: avij
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj72) {
                            eksp ekspVar22 = avit.a;
                            avda avdaVar = (avda) ((avde) obj72).toBuilder();
                            avdaVar.copyOnWrite();
                            avde avdeVar = (avde) avdaVar.instance;
                            evvp evvpVar4 = evvpVar32;
                            evvpVar4.getClass();
                            avdeVar.e = evvpVar4;
                            avdeVar.b |= 2;
                            return (avde) avdaVar.build();
                        }
                    };
                    cmfoVar.m(new ejvr() { // from class: avik
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj72) {
                            eksp ekspVar22 = avit.a;
                            return fdapVar.invoke(obj72);
                        }
                    });
                }
            });
            eijuVarB.getClass();
            avipVar4.i = i3;
            avipVar4.h = dzubVar;
            avipVar4.a = arrayList;
            avipVar4.b = arrayList3;
            avipVar4.c = null;
            avipVar4.d = null;
            avipVar4.g = 3;
            if (fdxs.c(eijuVarB, avipVar4) != fcylVar) {
            }
        }
        return fcylVar;
    }
}
