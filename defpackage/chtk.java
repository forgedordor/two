package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chtk {
    private static final ekrg f = ekrg.c("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider");
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final fcyh d;
    public final fdjx e;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcyh k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chtk(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcyh fcyhVar, fcyh fcyhVar2, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fdjxVar.getClass();
        this.a = fcsuVar;
        this.g = fcsuVar2;
        this.b = fcsuVar3;
        this.h = fcsuVar4;
        this.c = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
        this.d = fcyhVar;
        this.k = fcyhVar2;
        this.e = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final aubq a(int i) {
        ekrg ekrgVar = f;
        ekrw ekrwVarE = ekrgVar.e();
        ekrz ekrzVar = eksq.a;
        ekrwVarE.X(ekrzVar, "Bugle");
        ekrd ekrdVar = (ekrd) ekrwVarE;
        ekrz ekrzVar2 = cqnc.w;
        Integer numValueOf = Integer.valueOf(i);
        ekrdVar.X(ekrzVar2, numValueOf);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider", "getLocalIdentityOrNull", 90, "RcsLocalIdentityProvider.kt")).q("Attempt to get self identity.");
        dggq.a(i);
        dggk dggkVarB = ((dghj) this.a.b()).b(i);
        if (dggkVarB == null) {
            chsp chspVar = (chsp) this.h.b();
            auvw.k(chspVar.d, null, null, new chso(chspVar, i, null), 3);
        }
        if (dggkVarB == null) {
            return null;
        }
        aubq aubqVarC = ((asqx) this.c.b()).c(dggkVarB.a);
        aubqVarC.getClass();
        ekrw ekrwVarE2 = ekrgVar.e();
        ekrwVarE2.X(ekrzVar, "Bugle");
        ekrd ekrdVar2 = (ekrd) ekrwVarE2;
        ekrdVar2.X(ekrzVar2, numValueOf);
        ekrdVar2.X(cqnc.I, aubqVarC.d);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider", "getLocalIdentityOrNull", 99, "RcsLocalIdentityProvider.kt")).q("Retrieved phone number for given sub id.");
        return aubqVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final aubq b(int i) {
        aubq aubqVarA = a(i);
        if (aubqVarA != null) {
            return aubqVarA;
        }
        throw new chsq(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c() {
        return auvw.c(this.e, fcyi.a, fdjz.a, new chsw(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju d(SelfIdentityId selfIdentityId) {
        selfIdentityId.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new chsx(this, selfIdentityId, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju e(ConversationIdType conversationIdType) {
        conversationIdType.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new chsy(this, conversationIdType, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f(int i) {
        return auvw.c(this.e, fcyi.a, fdjz.a, new chtf(this, i, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju g(int i) {
        return auvw.c(this.e, fcyi.a, fdjz.a, new chth(this, i, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        chsv chsvVar;
        if (fcxyVar instanceof chsv) {
            chsvVar = (chsv) fcxyVar;
            int i = chsvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chsvVar.c = i - Integer.MIN_VALUE;
            } else {
                chsvVar = new chsv(this, fcxyVar);
            }
        }
        Object objJ = chsvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chsvVar.c;
        if (i2 == 0) {
            fctl.b(objJ);
            dghj dghjVar = (dghj) this.a.b();
            chsvVar.c = 1;
            objJ = dghjVar.j(chsvVar);
            if (objJ == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objJ);
        }
        Iterable iterable = (Iterable) objJ;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((asqx) this.c.b()).c(((dggk) it.next()).a));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v0, types: [chtk] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(aoer aoerVar, fcxy fcxyVar) throws Throwable {
        chtd chtdVar;
        aubq aubqVar;
        ?? r6;
        if (fcxyVar instanceof chtd) {
            chtdVar = (chtd) fcxyVar;
            int i = chtdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chtdVar.c = i - Integer.MIN_VALUE;
            } else {
                chtdVar = new chtd(this, fcxyVar);
            }
        }
        Object obj = chtdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chtdVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (aoerVar == null) {
                ekrw ekrwVarJ = f.j();
                ekrwVarJ.X(eksq.a, "Bugle");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.Z(eksk.MEDIUM);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider", "getLocalIdentityFromSelfIdentityOrThrow", 251, "RcsLocalIdentityProvider.kt")).q("Active self identity is not set in the conversation.");
                throw new chtp();
            }
            Optional optionalO = aoerVar.o();
            final fdap fdapVar = new fdap() { // from class: chst
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    return ((alqm) obj2).e();
                }
            };
            Optional optionalFlatMap = optionalO.flatMap(new Function() { // from class: chsu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return fdapVar.invoke(obj2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            optionalFlatMap.getClass();
            aubqVar = (aubq) fdct.b(optionalFlatMap);
            if (aubqVar == null) {
                throw new chtp();
            }
            chtdVar.d = aubqVar;
            chtdVar.c = 1;
            Object objN = n(aubqVar, 2, chtdVar);
            r6 = objN;
            if (objN == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aubqVar = chtdVar.d;
            fctl.b(obj);
            r6 = ((fctk) obj).a;
        }
        if (fctk.d(r6)) {
            int i3 = ((dggr) r6).a;
        } else {
            aubqVar = r6;
        }
        fctl.b(aubqVar);
        return aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        chte chteVar;
        Object objK;
        if (fcxyVar instanceof chte) {
            chteVar = (chte) fcxyVar;
            int i = chteVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chteVar.c = i - Integer.MIN_VALUE;
            } else {
                chteVar = new chte(this, fcxyVar);
            }
        }
        Object obj = chteVar.a;
        Object obj2 = fcyl.a;
        int i2 = chteVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            chteVar.c = 1;
            objK = k(conversationIdType, 1, chteVar);
            if (objK == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objK = ((fctk) obj).a;
        }
        if (objK instanceof fctj) {
            return null;
        }
        return objK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(ConversationIdType conversationIdType, int i, fcxy fcxyVar) throws Throwable {
        chsz chszVar;
        if (fcxyVar instanceof chsz) {
            chszVar = (chsz) fcxyVar;
            int i2 = chszVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chszVar.c = i2 - Integer.MIN_VALUE;
            } else {
                chszVar = new chsz(this, fcxyVar);
            }
        }
        Object objA = chszVar.a;
        Object obj = fcyl.a;
        int i3 = chszVar.c;
        if (i3 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.k);
            chta chtaVar = new chta(null, this, conversationIdType);
            chszVar.d = conversationIdType;
            chszVar.e = i;
            chszVar.c = 1;
            objA = fdin.a(fcyhVarA, chtaVar, chszVar);
            if (objA != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return ((fctk) objA).a;
        }
        i = chszVar.e;
        conversationIdType = chszVar.d;
        fctl.b(objA);
        bojh bojhVar = (bojh) objA;
        String strT = bojhVar != null ? bojhVar.T() : null;
        if (strT != null) {
            SelfIdentityId selfIdentityIdB = aofa.b(strT);
            chszVar.d = null;
            chszVar.e = 0;
            chszVar.c = 2;
            Object objM = m(selfIdentityIdB, i, chszVar);
            return objM == obj ? obj : objM;
        }
        if (i == 1) {
            ekrw ekrwVarJ = f.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.Z(eksk.MEDIUM);
            ekrdVar.X(cqnc.s, conversationIdType);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider", "getLocalIdentityFromConversationId-0E7RQCE", 238, "RcsLocalIdentityProvider.kt")).q("Active self identity is not set in the conversation.");
        }
        return fctl.a(new chtl());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(aoer aoerVar, int i, fcxy fcxyVar) throws Throwable {
        chtb chtbVar;
        Object objN;
        aubq aubqVar;
        if (fcxyVar instanceof chtb) {
            chtbVar = (chtb) fcxyVar;
            int i2 = chtbVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chtbVar.c = i2 - Integer.MIN_VALUE;
            } else {
                chtbVar = new chtb(this, fcxyVar);
            }
        }
        Object obj = chtbVar.a;
        Object obj2 = fcyl.a;
        int i3 = chtbVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            Optional optionalO = aoerVar.o();
            final fdap fdapVar = new fdap() { // from class: chsr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    return ((alqm) obj3).e();
                }
            };
            Optional optionalFlatMap = optionalO.flatMap(new Function() { // from class: chss
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    return fdapVar.invoke(obj3);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            optionalFlatMap.getClass();
            aubq aubqVar2 = (aubq) fdct.b(optionalFlatMap);
            if (aubqVar2 == null) {
                if (i == 1) {
                    ekrw ekrwVarJ = f.j();
                    ekrwVarJ.X(eksq.a, "Bugle");
                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                    ekrdVar.Z(eksk.MEDIUM);
                    ekrdVar.X(cqnc.p, aoerVar.h().b());
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider", "getLocalIdentityFromSelfIdentity-0E7RQCE", 277, "RcsLocalIdentityProvider.kt")).q("Self identity does not contain any chat endpoint.");
                }
                return fctl.a(new chtp());
            }
            chtbVar.d = aubqVar2;
            chtbVar.c = 1;
            objN = n(aubqVar2, i, chtbVar);
            if (objN == obj2) {
                return obj2;
            }
            aubqVar = aubqVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aubqVar = chtbVar.d;
            fctl.b(obj);
            objN = ((fctk) obj).a;
        }
        if (!fctk.d(objN)) {
            return objN;
        }
        int i4 = ((dggr) objN).a;
        return aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(SelfIdentityId selfIdentityId, int i, fcxy fcxyVar) throws Throwable {
        chtc chtcVar;
        SelfIdentityId selfIdentityId2;
        if (fcxyVar instanceof chtc) {
            chtcVar = (chtc) fcxyVar;
            int i2 = chtcVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chtcVar.d = i2 - Integer.MIN_VALUE;
            } else {
                chtcVar = new chtc(this, fcxyVar);
            }
        }
        Object objC = chtcVar.b;
        Object obj = fcyl.a;
        int i3 = chtcVar.d;
        if (i3 == 0) {
            fctl.b(objC);
            fdkf fdkfVarE = auvw.e(((aofc) this.g.b()).e(selfIdentityId));
            chtcVar.a = selfIdentityId;
            chtcVar.e = i;
            chtcVar.d = 1;
            objC = fdkfVarE.c(chtcVar);
            selfIdentityId2 = selfIdentityId;
            if (objC != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return ((fctk) objC).a;
        }
        i = chtcVar.e;
        Object obj2 = chtcVar.a;
        fctl.b(objC);
        selfIdentityId2 = obj2;
        objC.getClass();
        aoer aoerVar = (aoer) fdct.b((Optional) objC);
        if (aoerVar != null) {
            chtcVar.a = null;
            chtcVar.e = 0;
            chtcVar.d = 2;
            Object objL = l(aoerVar, i, chtcVar);
            return objL == obj ? obj : objL;
        }
        if (i == 1) {
            ekrw ekrwVarJ = f.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.Z(eksk.MEDIUM);
            ekrdVar.X(cqnc.p, selfIdentityId2.b());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider", "getLocalIdentityFromSelfIdentityId-0E7RQCE", 159, "RcsLocalIdentityProvider.kt")).q("Self identity does not exist for the given id.");
        }
        return fctl.a(new chtq());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(aubq aubqVar, int i, fcxy fcxyVar) throws Throwable {
        chtj chtjVar;
        if (fcxyVar instanceof chtj) {
            chtjVar = (chtj) fcxyVar;
            int i2 = chtjVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chtjVar.c = i2 - Integer.MIN_VALUE;
            } else {
                chtjVar = new chtj(this, fcxyVar);
            }
        }
        Object objL = chtjVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = chtjVar.c;
        if (i3 == 0) {
            fctl.b(objL);
            String str = aubqVar.d;
            str.getClass();
            if (str.length() == 0 || !((crmx) this.j.b()).I(aubqVar.d)) {
                if (i == 1) {
                    ekrw ekrwVarJ = f.j();
                    ekrwVarJ.X(eksq.a, "Bugle");
                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                    ekrdVar.Z(eksk.MEDIUM);
                    ekrdVar.X(cqnc.I, aubqVar.d);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider", "toSubscriptionId-0E7RQCE", 294, "RcsLocalIdentityProvider.kt")).q("Chat endpoint has invalid phone number.");
                }
                return fctl.a(new chtm());
            }
            dghj dghjVar = (dghj) this.a.b();
            dggl dgglVar = (dggl) this.i.b();
            String str2 = aubqVar.d;
            str2.getClass();
            dggk dggkVarA = dgglVar.a(str2);
            chtjVar.d = aubqVar;
            chtjVar.e = i;
            chtjVar.c = 1;
            objL = dghjVar.l(dggkVarA, chtjVar);
            if (objL == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = chtjVar.e;
            aubqVar = chtjVar.d;
            fctl.b(objL);
        }
        dggr dggrVar = (dggr) objL;
        if (dggrVar == null) {
            if (i == 1) {
                ekrw ekrwVarJ2 = f.j();
                ekrwVarJ2.X(eksq.a, "Bugle");
                ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
                ekrdVar2.Z(eksk.MEDIUM);
                ekrdVar2.X(cqnc.I, aubqVar.d);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider", "toSubscriptionIdInternal-FVOka_M", 316, "RcsLocalIdentityProvider.kt")).q("Chat endpoint id does not exist in identity mapping.");
            }
            return fctl.a(new chto());
        }
        int i4 = dggrVar.a;
        if (i4 >= 0) {
            return dggrVar;
        }
        ekrw ekrwVarJ3 = f.j();
        ekrwVarJ3.X(eksq.a, "Bugle");
        ekrd ekrdVar3 = (ekrd) ekrwVarJ3;
        ekrdVar3.Z(eksk.MEDIUM);
        ekrdVar3.X(cqnc.I, aubqVar.d);
        ekrdVar3.X(cqnc.w, Integer.valueOf(i4));
        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/provisioning/RcsLocalIdentityProvider", "toSubscriptionIdInternal-FVOka_M", 329, "RcsLocalIdentityProvider.kt")).q("The sub id of the provided self chat endpoint is not valid.");
        return fctl.a(new chtn());
    }
}
