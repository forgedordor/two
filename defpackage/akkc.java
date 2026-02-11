package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akkc {
    public static final fdap a = new fdap() { // from class: akjo
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            alqm alqmVar = (alqm) obj;
            alqmVar.getClass();
            Optional optionalE = alqmVar.e();
            optionalE.getClass();
            aubq aubqVar = (aubq) fdct.b(optionalE);
            String str = aubqVar != null ? aubqVar.d : null;
            if (str != null) {
                return fdgn.X(fdgn.q(str, "+", "")).toString();
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    };
    public final ajvr b;
    public final fcsu c;
    private final cogw d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final asyh j;
    private final aswq k;
    private final aprv l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akkc(ajvr ajvrVar, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, asyh asyhVar, cirj cirjVar, aswq aswqVar, aprv aprvVar) {
        ajvrVar.getClass();
        cogwVar.getClass();
        fcsuVar6.getClass();
        cirjVar.getClass();
        this.b = ajvrVar;
        this.d = cogwVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.c = fcsuVar6;
        this.j = asyhVar;
        this.k = aswqVar;
        this.l = aprvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean g(awhp awhpVar, int i) {
        Integer numG;
        String strA = awhpVar.a("mms-group-upgrade");
        return ((strA == null || (numG = fdgn.g(strA)) == null) ? Integer.parseInt("0") : numG.intValue()) >= i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, asxy asxyVar, fcxy fcxyVar) throws Throwable {
        akjt akjtVar;
        if (fcxyVar instanceof akjt) {
            akjtVar = (akjt) fcxyVar;
            int i = akjtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akjtVar.c = i - Integer.MIN_VALUE;
            } else {
                akjtVar = new akjt(this, fcxyVar);
            }
        }
        Object objC = akjtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akjtVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Optional optionalE = ((ResolvedRecipient) it.next()).g().e();
                optionalE.getClass();
                aubq aubqVar = (aubq) fdct.b(optionalE);
                if (aubqVar != null) {
                    arrayList.add(aubqVar);
                }
            }
            eiju eijuVarA = asxyVar.a(arrayList);
            akjtVar.c = 1;
            objC = fdxs.c(eijuVarA, akjtVar);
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
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        if (r1 != r3) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b5, code lost:
    
        if (r1 != r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00b5 -> B:23:0x00b7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(BugleConversationId bugleConversationId, List list, fcxy fcxyVar) throws Throwable {
        akjv akjvVar;
        final BugleConversationId bugleConversationId2;
        Iterator fdftVar;
        if (fcxyVar instanceof akjv) {
            akjvVar = (akjv) fcxyVar;
            int i = akjvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akjvVar.d = i - Integer.MIN_VALUE;
            } else {
                akjvVar = new akjv(this, fcxyVar);
            }
        }
        Object objC = akjvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = akjvVar.d;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarH = this.b.h(new akzk(ekfv.a(list), null, null, 4, true, null, false, false, 230));
            bugleConversationId2 = bugleConversationId;
            akjvVar.a = bugleConversationId2;
            akjvVar.d = 1;
            objC = fdxs.c(eijuVarH, akjvVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdftVar = (Iterator) akjvVar.a;
                fctl.b(objC);
                if (((ajts) objC).S()) {
                    z = true;
                } else if (fdftVar.hasNext()) {
                    eiju eijuVarB = ((BugleConversation) fdftVar.next()).n().b();
                    eijuVarB.getClass();
                    akjvVar.a = fdftVar;
                    akjvVar.d = 2;
                    objC = fdxs.c(eijuVarB, akjvVar);
                }
                return Boolean.valueOf(z);
            }
            bugleConversationId2 = (BugleConversationId) akjvVar.a;
            fctl.b(objC);
        }
        objC.getClass();
        fdftVar = new fdft((fdfu) fdey.j(new fdeq(new fdeq(fcva.ax((Iterable) objC), true, akju.a), false, new fdap() { // from class: akjp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                BugleConversationId bugleConversationId3 = (BugleConversationId) obj;
                bugleConversationId3.getClass();
                return Boolean.valueOf(fdbq.f(bugleConversationId3, bugleConversationId2));
            }
        }), new fdap() { // from class: akjq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                BugleConversationId bugleConversationId3 = (BugleConversationId) obj;
                bugleConversationId3.getClass();
                return this.a.b.L(bugleConversationId3, false);
            }
        }));
        if (fdftVar.hasNext()) {
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(BugleConversation bugleConversation, fcxy fcxyVar) throws Throwable {
        akjw akjwVar;
        if (fcxyVar instanceof akjw) {
            akjwVar = (akjw) fcxyVar;
            int i = akjwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akjwVar.c = i - Integer.MIN_VALUE;
            } else {
                akjwVar = new akjw(this, fcxyVar);
            }
        }
        Object objC = akjwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akjwVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarO = bugleConversation.m().O(1);
            akjwVar.c = 1;
            objC = fdxs.c(eijuVarO, akjwVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        ekgbVar.getClass();
        ajlt ajltVar = (ajlt) fcva.P(ekgbVar);
        if (ajltVar == null) {
            return false;
        }
        cogw cogwVar = this.d;
        fcsu fcsuVar = this.e;
        Instant instantO = ajltVar.o();
        Instant instantF = cogwVar.f();
        Object objB = fcsuVar.b();
        objB.getClass();
        return Boolean.valueOf(instantO.isAfter(instantF.minus(Duration.ofDays(((Number) objB).longValue()))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v17, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v28, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x03ee, code lost:
    
        if (r2 == r4) goto L144;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x03ee -> B:116:0x03f2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(BugleConversationId bugleConversationId, fcxy fcxyVar) throws Throwable {
        akjy akjyVar;
        Object objC;
        BugleConversation bugleConversation;
        int i;
        BugleConversationId bugleConversationId2;
        int i2;
        BugleConversation bugleConversation2;
        aoer aoerVarH;
        BugleConversationId bugleConversationId3;
        aoer aoerVar;
        List list;
        BugleConversationId bugleConversationId4;
        List list2;
        Object obj;
        List list3;
        int i3;
        Optional optionalF;
        crnc crncVar;
        List listI;
        List list4;
        fdci fdciVar;
        int i4;
        fdci fdciVar2;
        int i5;
        Map map;
        List list5;
        int i6;
        Iterator it;
        Iterator it2;
        ResolvedRecipient resolvedRecipient;
        BugleConversationId bugleConversationId5 = bugleConversationId;
        if (fcxyVar instanceof akjy) {
            akjyVar = (akjy) fcxyVar;
            int i7 = akjyVar.j;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                akjyVar.j = i7 - Integer.MIN_VALUE;
            } else {
                akjyVar = new akjy(this, fcxyVar);
            }
        }
        Object objF = akjyVar.h;
        Object obj2 = fcyl.a;
        int i8 = 0;
        switch (akjyVar.j) {
            case 0:
                fctl.b(objF);
                BugleConversation bugleConversationL = this.b.L(bugleConversationId5, false);
                akjyVar.a = bugleConversationId5;
                akjyVar.b = bugleConversationL;
                akjyVar.f = 0;
                akjyVar.j = 1;
                objC = c(bugleConversationL, akjyVar);
                if (objC != obj2) {
                    bugleConversation = bugleConversationL;
                    i = 0;
                    if (((Boolean) objC).booleanValue()) {
                        return new akjn(akkf.c, 0, 6);
                    }
                    eiju eijuVarB = bugleConversation.n().b();
                    eijuVarB.getClass();
                    akjyVar.a = bugleConversationId5;
                    akjyVar.b = bugleConversation;
                    akjyVar.f = i;
                    akjyVar.j = 2;
                    Object objC2 = fdxs.c(eijuVarB, akjyVar);
                    if (objC2 != obj2) {
                        BugleConversation bugleConversation3 = bugleConversation;
                        bugleConversationId2 = bugleConversationId5;
                        i2 = i;
                        objF = objC2;
                        bugleConversation2 = bugleConversation3;
                        aoerVarH = ((ajts) objF).h();
                        if (aoerVarH != null) {
                            return new akjn(akkf.d, 0, 6);
                        }
                        eiju eijuVarB2 = bugleConversation2.i().b();
                        eijuVarB2.getClass();
                        akjyVar.a = bugleConversationId2;
                        akjyVar.b = aoerVarH;
                        akjyVar.f = i2;
                        akjyVar.j = 3;
                        Object objC3 = fdxs.c(eijuVarB2, akjyVar);
                        if (objC3 != obj2) {
                            bugleConversationId3 = bugleConversationId2;
                            aoerVar = aoerVarH;
                            objF = objC3;
                            BugleConversationId bugleConversationId6 = bugleConversationId3;
                            list = (ekgb) objF;
                            list.getClass();
                            if (list.size() + 1 <= aoerVar.j().a()) {
                                return new akjn(akkf.e, 0, 6);
                            }
                            if (list.size() + 1 > ((Number) this.h.b()).longValue()) {
                                return new akjn(akkf.k, 0, 6);
                            }
                            akjyVar.a = bugleConversationId6;
                            akjyVar.b = aoerVar;
                            akjyVar.c = list;
                            akjyVar.f = i2;
                            akjyVar.j = 4;
                            Object objE = e(aoerVar, akjyVar);
                            if (objE != obj2) {
                                bugleConversationId4 = bugleConversationId6;
                                list2 = list;
                                objF = objE;
                                if (((Boolean) objF).booleanValue()) {
                                    return new akjn(akkf.f, 0, 6);
                                }
                                akjyVar.a = bugleConversationId4;
                                akjyVar.b = aoerVar;
                                akjyVar.c = list2;
                                akjyVar.f = i2;
                                akjyVar.j = 5;
                                objF = f(aoerVar, akjyVar);
                                if (objF != obj2) {
                                    obj = objF;
                                    int i9 = i2;
                                    list3 = list2;
                                    if (((Boolean) obj).booleanValue()) {
                                        return new akjn(akkf.g, 0, 6);
                                    }
                                    ekqh it3 = list3.iterator();
                                    it3.getClass();
                                    while (it3.hasNext()) {
                                        ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) it3.next();
                                        resolvedRecipient2.getClass();
                                        if (!resolvedRecipient2.g().e().isPresent()) {
                                            akkf akkfVar = akkf.j;
                                            alwk alwkVarA = resolvedRecipient2.g().a();
                                            alwkVarA.getClass();
                                            int length = resolvedRecipient2.g().j().length();
                                            Optional optionalC = resolvedRecipient2.g().c();
                                            optionalC.getClass();
                                            String str = (String) fdct.b(optionalC);
                                            int length2 = str != null ? str.length() : 0;
                                            Optional optionalF2 = resolvedRecipient2.g().f();
                                            alqm alqmVar = (alqm) fdct.b(aoerVar.o());
                                            boolean zEquals = optionalF2.equals(alqmVar != null ? alqmVar.f() : null);
                                            alqm alqmVar2 = (alqm) fdct.b(aoerVar.o());
                                            if (alqmVar2 != null && (optionalF = alqmVar2.f()) != null && (crncVar = (crnc) fdct.b(optionalF)) != null) {
                                                i8 = crncVar.a;
                                            }
                                            return new akjn(akkfVar, i9, new akke(alwkVarA, length, length2, zEquals, i8));
                                        }
                                    }
                                    list3.getClass();
                                    ArrayList arrayList = new ArrayList(fcva.p(list3, 10));
                                    Iterator<E> it4 = list3.iterator();
                                    while (it4.hasNext()) {
                                        arrayList.add(((ResolvedRecipient) it4.next()).g());
                                    }
                                    if (arrayList.contains(fdct.b(aoerVar.o()))) {
                                        return new akjn(akkf.n, 0, 6);
                                    }
                                    i3 = 6;
                                    akjyVar.a = aoerVar;
                                    akjyVar.b = list3;
                                    akjyVar.c = null;
                                    akjyVar.j = 6;
                                    objF = b(bugleConversationId4, list3, akjyVar);
                                    if (objF != obj2) {
                                        if (!((Boolean) objF).booleanValue()) {
                                            return new akjn(akkf.m, 0, i3);
                                        }
                                        listI = fcva.i((alqm) aoerVar.o().get());
                                        fdci fdciVar3 = new fdci();
                                        fdciVar3.a = aoerVar.o().get();
                                        Object objB = this.i.b();
                                        objB.getClass();
                                        Duration durationOfMinutes = Duration.ofMinutes(((Number) objB).longValue());
                                        aszs aszsVar = new aszs();
                                        aszsVar.c(durationOfMinutes);
                                        aszsVar.b(durationOfMinutes);
                                        aszw aszwVarA = aszsVar.a();
                                        asxy asxyVarA = this.l.a() ? this.k.a(aszwVarA, null) : this.j.i(aszwVarA);
                                        list3.getClass();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj3 : list3) {
                                            ResolvedRecipient resolvedRecipient3 = (ResolvedRecipient) obj3;
                                            resolvedRecipient3.getClass();
                                            alqm alqmVarG = resolvedRecipient3.g();
                                            if (alqmVarG.r()) {
                                                Optional optionalE = alqmVarG.e();
                                                final fdap fdapVar = new fdap() { // from class: akjr
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdap
                                                    public final Object invoke(Object obj4) {
                                                        return Boolean.valueOf(((dggw) this.a.c.b()).v(((aubq) obj4).d));
                                                    }
                                                };
                                                Boolean bool = (Boolean) optionalE.map(new Function() { // from class: akjs
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj4) {
                                                        return fdapVar.invoke(obj4);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }).orElse(false);
                                                if (bool != null && bool.booleanValue()) {
                                                    alqm alqmVarG2 = resolvedRecipient3.g();
                                                    alqmVarG2.getClass();
                                                    listI.add(alqmVarG2);
                                                    fdciVar3.a = fcxl.d(fdciVar3.a, resolvedRecipient3.g(), new akjz(a));
                                                }
                                            }
                                            arrayList2.add(obj3);
                                        }
                                        List listA = ekfv.a(arrayList2);
                                        akjyVar.a = listA;
                                        akjyVar.b = listI;
                                        akjyVar.c = fdciVar3;
                                        akjyVar.f = 1;
                                        akjyVar.g = 0;
                                        akjyVar.j = 7;
                                        Object objA = a(listA, asxyVarA, akjyVar);
                                        if (objA != obj2) {
                                            list4 = listA;
                                            fdciVar = fdciVar3;
                                            objF = objA;
                                            i4 = 1;
                                            int i10 = i8;
                                            fdciVar2 = fdciVar;
                                            i5 = i10;
                                            map = (Map) objF;
                                            list5 = listI;
                                            i6 = i4;
                                            it = fcva.al(list4, new akjx()).iterator();
                                            if (!it.hasNext()) {
                                                return new akjn(akkf.a, i6, 4);
                                            }
                                            ResolvedRecipient resolvedRecipient4 = (ResolvedRecipient) it.next();
                                            resolvedRecipient4.getClass();
                                            akjyVar.a = list5;
                                            akjyVar.b = fdciVar2;
                                            akjyVar.c = map;
                                            akjyVar.d = it;
                                            akjyVar.e = resolvedRecipient4;
                                            akjyVar.f = i6;
                                            akjyVar.g = i5;
                                            akjyVar.j = 8;
                                            Optional optionalE2 = resolvedRecipient4.g().e();
                                            optionalE2.getClass();
                                            Object objB2 = fdct.b(optionalE2);
                                            if (objB2 == null) {
                                                throw new IllegalArgumentException("Required value was null.");
                                            }
                                            objF = awhq.b(((asts) Map.EL.getOrDefault(map, (aubq) objB2, asts.d())).a());
                                            resolvedRecipient = resolvedRecipient4;
                                            it2 = it;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 1:
                int i11 = akjyVar.f;
                BugleConversation bugleConversation4 = (BugleConversation) akjyVar.b;
                BugleConversationId bugleConversationId7 = (BugleConversationId) akjyVar.a;
                fctl.b(objF);
                i = i11;
                bugleConversationId5 = bugleConversationId7;
                bugleConversation = bugleConversation4;
                objC = objF;
                if (((Boolean) objC).booleanValue()) {
                }
                break;
            case 2:
                i2 = akjyVar.f;
                bugleConversation2 = (BugleConversation) akjyVar.b;
                bugleConversationId2 = (BugleConversationId) akjyVar.a;
                fctl.b(objF);
                aoerVarH = ((ajts) objF).h();
                if (aoerVarH != null) {
                }
                break;
            case 3:
                i2 = akjyVar.f;
                aoer aoerVar2 = (aoer) akjyVar.b;
                BugleConversationId bugleConversationId8 = (BugleConversationId) akjyVar.a;
                fctl.b(objF);
                bugleConversationId3 = bugleConversationId8;
                aoerVar = aoerVar2;
                BugleConversationId bugleConversationId62 = bugleConversationId3;
                list = (ekgb) objF;
                list.getClass();
                if (list.size() + 1 <= aoerVar.j().a()) {
                }
                break;
            case 4:
                i2 = akjyVar.f;
                list2 = (ekgb) akjyVar.c;
                aoerVar = (aoer) akjyVar.b;
                bugleConversationId4 = (BugleConversationId) akjyVar.a;
                fctl.b(objF);
                if (((Boolean) objF).booleanValue()) {
                }
                break;
            case 5:
                i2 = akjyVar.f;
                list2 = (ekgb) akjyVar.c;
                aoerVar = (aoer) akjyVar.b;
                bugleConversationId4 = (BugleConversationId) akjyVar.a;
                fctl.b(objF);
                obj = objF;
                int i92 = i2;
                list3 = list2;
                if (((Boolean) obj).booleanValue()) {
                }
                break;
            case 6:
                list3 = (ekgb) akjyVar.b;
                aoer aoerVar3 = (aoer) akjyVar.a;
                fctl.b(objF);
                aoerVar = aoerVar3;
                i3 = 6;
                if (!((Boolean) objF).booleanValue()) {
                }
                break;
            case 7:
                i8 = akjyVar.g;
                i4 = akjyVar.f;
                fdciVar = (fdci) akjyVar.c;
                listI = (List) akjyVar.b;
                list4 = (ekgb) akjyVar.a;
                fctl.b(objF);
                int i102 = i8;
                fdciVar2 = fdciVar;
                i5 = i102;
                map = (java.util.Map) objF;
                list5 = listI;
                i6 = i4;
                it = fcva.al(list4, new akjx()).iterator();
                if (!it.hasNext()) {
                }
                break;
            case 8:
                i5 = akjyVar.g;
                i6 = akjyVar.f;
                Object obj4 = akjyVar.e;
                Object obj5 = akjyVar.d;
                map = (java.util.Map) akjyVar.c;
                fdciVar2 = (fdci) akjyVar.b;
                list5 = (List) akjyVar.a;
                fctl.b(objF);
                resolvedRecipient = obj4;
                it2 = obj5;
                awhp awhpVar = (awhp) objF;
                if (!awhpVar.g()) {
                    return new akjn(akkf.h, i6, 4);
                }
                it = it2;
                if (g(awhpVar, Integer.parseInt("1"))) {
                    if (g(awhpVar, (int) ((Number) this.f.b()).longValue())) {
                        fdap fdapVar2 = a;
                        Object objInvoke = fdapVar2.invoke(fdciVar2.a);
                        alqm alqmVarG3 = resolvedRecipient.g();
                        alqmVarG3.getClass();
                        if (((String) objInvoke).compareTo((String) fdapVar2.invoke(alqmVarG3)) > 0) {
                            return new akjn(akkf.b, i6, 4);
                        }
                        alqm alqmVarG4 = resolvedRecipient.g();
                        alqmVarG4.getClass();
                        list5.add(alqmVarG4);
                        it = it2;
                    } else {
                        i5++;
                        it = it2;
                        if (i5 > ((Number) this.g.b()).longValue()) {
                            return new akjn(akkf.i, i6, 4);
                        }
                    }
                }
                if (!it.hasNext()) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(aoer aoerVar, fcxy fcxyVar) throws Throwable {
        akka akkaVar;
        eiju eijuVarB;
        if (fcxyVar instanceof akka) {
            akkaVar = (akka) fcxyVar;
            int i = akkaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akkaVar.c = i - Integer.MIN_VALUE;
            } else {
                akkaVar = new akka(this, fcxyVar);
            }
        }
        Object objC = akkaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akkaVar.c;
        boolean zA = false;
        if (i2 == 0) {
            fctl.b(objC);
            anpj anpjVarF = aoerVar.f();
            if (anpjVarF != null && (eijuVarB = anpjVarF.b()) != null) {
                akkaVar.c = 1;
                objC = fdxs.c(eijuVarB, akkaVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(zA);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        aoio aoioVar = (aoio) objC;
        if (aoioVar != null) {
            zA = aoioVar.a();
        }
        return Boolean.valueOf(zA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(aoer aoerVar, fcxy fcxyVar) throws Throwable {
        akkb akkbVar;
        if (fcxyVar instanceof akkb) {
            akkbVar = (akkb) fcxyVar;
            int i = akkbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akkbVar.c = i - Integer.MIN_VALUE;
            } else {
                akkbVar = new akkb(this, fcxyVar);
            }
        }
        Object objC = akkbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akkbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarN = aoerVar.n(ajna.RICH);
            akkbVar.c = 1;
            objC = fdxs.c(eijuVarN, akkbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Boolean bool = (Boolean) objC;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
