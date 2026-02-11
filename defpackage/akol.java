package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akol implements aknm {
    public static final akzh a;
    private static final cczv e = cdag.m(cdag.b, "use_guessed_min_match_value", false);
    public final fcsu b;
    public final fcsu c;
    public final Locale d;
    private final Context f;
    private final fdjx g;
    private final fdjx h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final eksp m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String[] strArr = akzi.a;
        akzh akzhVar = new akzh();
        Function[] functionArr = {new Function() { // from class: aknv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                akzh akzhVar2 = (akzh) obj;
                akzh akzhVar3 = akol.a;
                int iIntValue = akzi.c().intValue();
                if (iIntValue < 10007) {
                    dqru.x("conv_type", iIntValue);
                }
                akzhVar2.ap(new dqty("conversations.conv_type", 2, 2));
                return akzhVar2;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new Function() { // from class: aknw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                akzh akzhVar2 = (akzh) obj;
                akzh akzhVar3 = akol.a;
                int iIntValue = akzi.c().intValue();
                if (iIntValue < 10006) {
                    dqru.x("join_state", iIntValue);
                }
                akzhVar2.ap(new dqty("conversations.join_state", 1, 0));
                return akzhVar2;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }};
        akzh[] akzhVarArr = new akzh[2];
        for (int i = 0; i < 2; i++) {
            akzhVarArr[i] = (akzh) functionArr[i].apply(new akzh());
        }
        akzhVar.aq(akzhVarArr);
        a = akzhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akol(Context context, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6) {
        context.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        this.f = context;
        this.g = fdjxVar;
        this.h = fdjxVar2;
        this.b = fcsuVar;
        this.i = fcsuVar2;
        this.j = fcsuVar3;
        this.k = fcsuVar4;
        this.l = fcsuVar5;
        this.c = fcsuVar6;
        this.d = craf.c(context);
        this.m = eksp.c("BugleConversation");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final eiju e(ekgb ekgbVar, Optional optional, boolean z, boolean z2, Integer num, boolean z3, boolean z4) throws IOException {
        eieu eieuVarH = eiiy.h("ConversationSearcherImpl#findConversationExactMatch");
        try {
            ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
            Iterator<E> it = ekgbVar.iterator();
            while (it.hasNext()) {
                arrayList.add(((Recipient) it.next()).g());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String strN = ((alqm) it2.next()).n();
                if (strN != null) {
                    arrayList2.add(strN);
                }
            }
            ekgb ekgbVarA = ekfv.a(arrayList2);
            eksp ekspVar = this.m;
            ((eksl) ekspVar.e()).u("requiredDestination size is: %s, requiredRecipient size is: %s", ekgbVarA.size(), ekgbVar.size());
            if (!ekgbVarA.isEmpty()) {
                eiju eijuVarC = auvw.c(this.g, fcyi.a, fdjz.a, new akoi(this, ekgbVarA, optional, z, z2, num, z3, z4, null));
                fczl.a(eieuVarH, null);
                return eijuVarC;
            }
            ((eksl) ekspVar.j()).q("Unable to findConversationExactMatch: Empty destination list.");
            eiju eijuVarD = eijx.d(new IllegalArgumentException("Unable to findConversationExactMatch: Empty destination list."));
            eijuVarD.getClass();
            fczl.a(eieuVarH, null);
            return eijuVarD;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fczl.a(eieuVarH, th);
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.aknm
    public final eiju a(akzk akzkVar) throws IOException {
        eieu eieuVarH;
        int i = akzkVar.h - 1;
        if (i == 0) {
            return e(akzkVar.a, akzkVar.c, akzkVar.d, true, akzkVar.e, akzkVar.f, akzkVar.g);
        }
        if (i == 1) {
            ekgb ekgbVar = akzkVar.a;
            ekgb ekgbVar2 = akzkVar.b;
            Optional optional = akzkVar.c;
            boolean z = akzkVar.d;
            Integer num = akzkVar.e;
            boolean z2 = akzkVar.f;
            boolean z3 = akzkVar.g;
            eieuVarH = eiiy.h("ConversationSearcherImpl#findConversationPartialMatch");
            try {
                ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
                Iterator<E> it = ekgbVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Recipient) it.next()).g());
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String strN = ((alqm) it2.next()).n();
                    if (strN != null) {
                        arrayList2.add(strN);
                    }
                }
                ekgb ekgbVarA = ekfv.a(arrayList2);
                ArrayList arrayList3 = new ArrayList(fcva.p(ekgbVar2, 10));
                Iterator<E> it3 = ekgbVar2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Recipient) it3.next()).g());
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    String strN2 = ((alqm) it4.next()).n();
                    if (strN2 != null) {
                        arrayList4.add(strN2);
                    }
                }
                ekgb ekgbVarA2 = ekfv.a(arrayList4);
                eksp ekspVar = this.m;
                ((eksl) ekspVar.e()).J("requiredDestination size is: %s, requiredRecipient size is: %s, optionalDestination size is: %s, optionalRecipient size is: %s", Integer.valueOf(ekgbVarA.size()), Integer.valueOf(ekgbVar.size()), Integer.valueOf(ekgbVarA2.size()), Integer.valueOf(ekgbVar2.size()));
                if (!ekgbVarA.isEmpty() || !ekgbVarA2.isEmpty() || optional.isPresent()) {
                    eiju eijuVarC = auvw.c(this.g, fcyi.a, fdjz.a, new akoj(this, ekgbVarA, ekgbVarA2, optional, z, num, z2, z3, null));
                    fczl.a(eieuVarH, null);
                    return eijuVarC;
                }
                ((eksl) ekspVar.j()).q("Unable to findConversationPartialMatch: Empty destination list and name.");
                eiju eijuVarD = eijx.d(new IllegalArgumentException("Unable to findConversationPartialMatch: Empty destination list and name."));
                eijuVarD.getClass();
                fczl.a(eieuVarH, null);
                return eijuVarD;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        if (i != 2) {
            return e(akzkVar.a, akzkVar.c, akzkVar.d, false, null, akzkVar.f, akzkVar.g);
        }
        ekgb ekgbVar3 = akzkVar.a;
        boolean z4 = akzkVar.g;
        eieuVarH = eiiy.h("ConversationSearcherImpl#findConversationBestMatch");
        try {
            if (ekgbVar3.isEmpty()) {
                ((eksl) this.m.j()).q("Unable to findConversationBestMatch: Empty recipient list.");
                eiju eijuVarD2 = eijx.d(new IllegalArgumentException("Unable to findConversationBestMatch: Empty recipient list."));
                eijuVarD2.getClass();
                fczl.a(eieuVarH, null);
                return eijuVarD2;
            }
            ArrayList arrayList5 = new ArrayList(fcva.p(ekgbVar3, 10));
            Iterator<E> it5 = ekgbVar3.iterator();
            while (it5.hasNext()) {
                arrayList5.add(((Recipient) it5.next()).g());
            }
            List listAb = fcva.ab(arrayList5);
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : listAb) {
                ((alqm) obj).o();
                arrayList6.add(obj);
            }
            eiju eijuVarC2 = auvw.c(this.h, fcyi.a, fdjz.a, new akoh(((avpc) this.i.b()).k(ekfv.a(arrayList6)), z4, this, null));
            fczl.a(eieuVarH, null);
            return eijuVarC2;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r6 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0098, code lost:
    
        if (r6 != r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        akok akokVar;
        if (fcxyVar instanceof akok) {
            akokVar = (akok) fcxyVar;
            int i = akokVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akokVar.c = i - Integer.MIN_VALUE;
            } else {
                akokVar = new akok(this, fcxyVar);
            }
        }
        Object objC = akokVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akokVar.c;
        if (i2 != 0) {
            if (i2 == 1) {
                fctl.b(objC);
                objC.getClass();
                Optional optional = (Optional) objC;
                return new Integer((!optional.isPresent() || ((Number) optional.get()).intValue() < 6) ? awcn.a() : ((Number) optional.get()).intValue());
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            return objC;
        }
        fctl.b(objC);
        if (((Boolean) e.e()).booleanValue()) {
            eiju eijuVarA = ((awfd) this.l.b()).a();
            eijuVarA.getClass();
            akokVar.c = 1;
            objC = fdxs.c(eijuVarA, akokVar);
        } else {
            eiju eijuVarB = awcn.b();
            eijuVarB.getClass();
            akokVar.c = 2;
            objC = fdxs.c(eijuVarB, akokVar);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(boolean z, ConversationIdType conversationIdType) {
        return z && !((akbs) this.c.b()).f(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final boolean d(ekhx ekhxVar, String str, int i) throws IOException {
        eieu eieuVarH = eiiy.h("ConversationSearcherImpl#isParticipantsIncluding");
        try {
            ekqg ekqgVarListIterator = ekhxVar.listIterator();
            ekqgVarListIterator.getClass();
            while (ekqgVarListIterator.hasNext()) {
                if (((awcn) this.k.b()).f((String) ekqgVarListIterator.next(), str, i, ((crnb) this.j.b()).b()) != 4) {
                    fczl.a(eieuVarH, null);
                    return true;
                }
            }
            fczl.a(eieuVarH, null);
            return false;
        } finally {
        }
    }
}
