package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.MonthDay;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tfh {
    public final fcsu a;
    private final fcsu b;
    private final fcyh c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tfh(fcsu fcsuVar, fcyh fcyhVar, fcyh fcyhVar2, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.b = fcsuVar;
        this.c = fcyhVar2;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.a = fcsuVar4;
        this.f = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008f, code lost:
    
        if (r12 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) {
        tfc tfcVar;
        Instant instantB;
        Instant instantMinus;
        tfh tfhVar;
        if (fcxyVar instanceof tfc) {
            tfcVar = (tfc) fcxyVar;
            int i = tfcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tfcVar.c = i - Integer.MIN_VALUE;
            } else {
                tfcVar = new tfc(this, fcxyVar);
            }
        }
        Object objA = tfcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tfcVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            Object objB = this.b.b();
            objB.getClass();
            instantB = tep.b((cogw) objB);
            instantMinus = instantB.minus(Duration.ofDays(1L));
            aglr aglrVar = (aglr) this.e.b();
            instantMinus.getClass();
            MonthDay monthDayD = tep.d(instantMinus);
            tfcVar.d = instantB;
            tfcVar.e = instantMinus;
            tfcVar.c = 1;
            objA = aglrVar.a(monthDayD, tfcVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            tfhVar = this;
            int iIntValue = ((Number) objA).intValue();
            if (iIntValue > 0) {
                ellg ellgVar = (ellg) ellh.a.createBuilder();
                ellf ellfVar = ellf.BUGLE_BIRTHDAY_CONVERSATION_INFO;
                ellgVar.copyOnWrite();
                ellh ellhVar = (ellh) ellgVar.instance;
                ellhVar.j = ellfVar.f11do;
                ellhVar.b |= 1;
                emrd emrdVar = (emrd) emre.a.createBuilder();
                emrdVar.copyOnWrite();
                emre emreVar = (emre) emrdVar.instance;
                emreVar.b |= 1;
                emreVar.c = iIntValue;
                ellgVar.copyOnWrite();
                ellh ellhVar2 = (ellh) ellgVar.instance;
                emre emreVar2 = (emre) emrdVar.build();
                emreVar2.getClass();
                ellhVar2.bb = emreVar2;
                ellhVar2.f |= 16;
                ((aill) tfhVar.a.b()).o(ellgVar);
            }
            return fctx.a;
        }
        instantMinus = tfcVar.e;
        instantB = tfcVar.d;
        fctl.b(objA);
        bngt bngtVar = (bngt) objA;
        fcyh fcyhVarA = eicg.a(this.c);
        tfhVar = this;
        tfb tfbVar = new tfb(null, bngtVar, tfhVar, instantMinus, instantB);
        tfcVar.d = null;
        tfcVar.e = null;
        tfcVar.c = 2;
        objA = fdin.a(fcyhVarA, tfbVar, tfcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e6, code lost:
    
        if (r10 != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        tff tffVar;
        Instant instantMinus;
        if (fcxyVar instanceof tff) {
            tffVar = (tff) fcxyVar;
            int i = tffVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tffVar.c = i - Integer.MIN_VALUE;
            } else {
                tffVar = new tff(this, fcxyVar);
            }
        }
        Object objA = tffVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tffVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (((Boolean) ((cczi) tet.b.get()).e()).booleanValue()) {
                Object objB = this.b.b();
                objB.getClass();
                instantMinus = tep.b((cogw) objB).minus(Duration.ofDays(1L));
                aglr aglrVar = (aglr) this.e.b();
                instantMinus.getClass();
                MonthDay monthDayD = tep.d(instantMinus);
                tffVar.d = instantMinus;
                tffVar.c = 1;
                objA = aglrVar.a(monthDayD, tffVar);
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            objA.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Iterable) objA) {
                brlo brloVar = (brlo) obj;
                ezgg ezggVar = brloVar.p().e;
                if (ezggVar == null) {
                    ezggVar = ezgg.b;
                }
                if (new evsz(ezggVar.h, ezgg.a).contains(ezar.SUGGESTION_TAG_BIRTHDAY) && brloVar.p().c != 24) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (cren.a.contains(((brlo) obj2).m())) {
                    arrayList2.add(obj2);
                }
            }
            int size2 = arrayList2.size();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (((brlo) obj3).m().equals(ezai.CLICKED)) {
                    arrayList3.add(obj3);
                }
            }
            int size3 = arrayList3.size();
            if (size > 0 || size2 > 0 || size3 > 0) {
                ellg ellgVar = (ellg) ellh.a.createBuilder();
                ellf ellfVar = ellf.BUGLE_BIRTHDAY_SUGGESTION_INFO;
                ellgVar.copyOnWrite();
                ellh ellhVar = (ellh) ellgVar.instance;
                ellhVar.j = ellfVar.f11do;
                ellhVar.b |= 1;
                emrf emrfVar = (emrf) emrg.a.createBuilder();
                emrfVar.copyOnWrite();
                emrg emrgVar = (emrg) emrfVar.instance;
                emrgVar.b = 1 | emrgVar.b;
                emrgVar.c = size;
                emrfVar.copyOnWrite();
                emrg emrgVar2 = (emrg) emrfVar.instance;
                emrgVar2.b = 2 | emrgVar2.b;
                emrgVar2.d = size2;
                emrfVar.copyOnWrite();
                emrg emrgVar3 = (emrg) emrfVar.instance;
                emrgVar3.b |= 4;
                emrgVar3.e = size3;
                ellgVar.copyOnWrite();
                ellh ellhVar2 = (ellh) ellgVar.instance;
                emrg emrgVar4 = (emrg) emrfVar.build();
                emrgVar4.getClass();
                ellhVar2.bc = emrgVar4;
                ellhVar2.f |= 32;
                ((aill) this.a.b()).o(ellgVar);
            }
            return fctx.a;
        }
        instantMinus = tffVar.d;
        fctl.b(objA);
        final bngt bngtVar = (bngt) objA;
        botb botbVarE = botm.e();
        botbVarE.A("+birthdayConversationsQuery");
        botbVarE.i(new Function() { // from class: tex
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj4) {
                botl botlVar = (botl) obj4;
                botlVar.u(bngtVar.f());
                return botlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        final bosz boszVarB = botbVarE.b();
        final long epochMilli = ((cogw) this.b.b()).f().minus(Duration.ofDays(364L)).toEpochMilli();
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("+recentBirthdayConversationMessagesQuery");
        brdrVarD.f(new Function() { // from class: tey
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj4) {
                return ((bran) obj4).a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brdrVarD.h(new Function() { // from class: tez
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj4) {
                brec brecVar = (brec) obj4;
                brecVar.o(boszVarB.g());
                long j = epochMilli;
                brecVar.Y(j);
                brecVar.Q(j);
                brecVar.aq(brecVar);
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brdp brdpVarB = brdrVarD.b();
        fcyh fcyhVarA = eicg.a(this.c);
        tfe tfeVar = new tfe(null, brdpVarB, instantMinus);
        tffVar.d = null;
        tffVar.c = 2;
        objA = fdin.a(fcyhVarA, tfeVar, tffVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ConversationIdType conversationIdType, int i, aukf aukfVar, fcxy fcxyVar) {
        tfa tfaVar;
        if (fcxyVar instanceof tfa) {
            tfaVar = (tfa) fcxyVar;
            int i2 = tfaVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tfaVar.c = i2 - Integer.MIN_VALUE;
            } else {
                tfaVar = new tfa(this, fcxyVar);
            }
        }
        Object objB = tfaVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = tfaVar.c;
        if (i3 == 0) {
            fctl.b(objB);
            bakh bakhVar = (bakh) this.f.b();
            tfaVar.d = i;
            tfaVar.c = 1;
            objB = bakhVar.b(conversationIdType, aukfVar, tfaVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = tfaVar.d;
            fctl.b(objB);
        }
        ekgb ekgbVar = (ekgb) objB;
        if (ekgbVar.size() != 1) {
            return fctx.a;
        }
        bnfk bnfkVar = (bnfk) ekgbVar.get(0);
        aika aikaVar = (aika) this.d.b();
        bnfkVar.aA(0, "_id");
        long jC = aikaVar.c(String.valueOf(bnfkVar.a));
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellf ellfVar = ellf.BUGLE_CONVERSATION_CLASSIFICATION;
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.j = ellfVar.f11do;
        ellhVar.b |= 1;
        elkk elkkVar = (elkk) elkl.a.createBuilder();
        elkkVar.copyOnWrite();
        elkl elklVar = (elkl) elkkVar.instance;
        int i4 = i - 1;
        if (i == 0) {
            throw null;
        }
        elklVar.c = i4;
        elklVar.b |= 1;
        elkkVar.copyOnWrite();
        elkl elklVar2 = (elkl) elkkVar.instance;
        elklVar2.b |= 2;
        elklVar2.d = jC;
        bnfkVar.getClass();
        elwk elwkVar = (elwk) elwl.a.createBuilder();
        aukf aukfVarN = bnfkVar.n();
        elwkVar.copyOnWrite();
        elwl elwlVar = (elwl) elwkVar.instance;
        elwlVar.c = aukfVarN.a();
        elwlVar.b |= 1;
        evsn evsnVarBuild = elwkVar.build();
        evsnVarBuild.getClass();
        elwl elwlVar2 = (elwl) evsnVarBuild;
        elkkVar.copyOnWrite();
        elkl elklVar3 = (elkl) elkkVar.instance;
        evtg evtgVar = elklVar3.e;
        if (!evtgVar.c()) {
            elklVar3.e = evsn.mutableCopy(evtgVar);
        }
        elklVar3.e.add(elwlVar2);
        ellgVar.copyOnWrite();
        ellh ellhVar2 = (ellh) ellgVar.instance;
        elkl elklVar4 = (elkl) elkkVar.build();
        elklVar4.getClass();
        ellhVar2.ba = elklVar4;
        ellhVar2.f |= 8;
        ((aill) this.a.b()).j(ellgVar);
        return fctx.a;
    }
}
