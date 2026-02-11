package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Map;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awer implements awen {
    public final fdjx a;
    private final fcsu b;
    private final avpc c;
    private final fcsu d;
    private final alrj e;
    private final eksp f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awer(fdjx fdjxVar, fcsu fcsuVar, avpc avpcVar, fcsu fcsuVar2, byeq byeqVar, alrj alrjVar, byjc byjcVar, fcsu fcsuVar3, aurx aurxVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        avpcVar.getClass();
        fcsuVar2.getClass();
        byeqVar.getClass();
        alrjVar.getClass();
        byjcVar.getClass();
        fcsuVar3.getClass();
        aurxVar.getClass();
        this.a = fdjxVar;
        this.b = fcsuVar;
        this.c = avpcVar;
        this.d = fcsuVar2;
        this.e = alrjVar;
        this.f = eksp.c("BugleBCM");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:82:0x0267) to fix multi-entry loop: BACK_EDGE: B:82:0x0267 -> B:17:0x0068 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v1, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v19, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0264, code lost:
    
        if (defpackage.fdxs.c(r1, r2) == r3) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0068, code lost:
    
        r6 = r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        awep awepVar;
        ekqh it;
        ekgb<bojh> ekgbVar;
        Object next;
        int i;
        ConversationIdType conversationIdTypeC;
        if (fcxyVar instanceof awep) {
            awepVar = (awep) fcxyVar;
            int i2 = awepVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awepVar.c = i2 - Integer.MIN_VALUE;
            } else {
                awepVar = new awep(this, fcxyVar);
            }
        }
        Object objC = awepVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = awepVar.c;
        int i4 = 1;
        if (i3 == 0) {
            fctl.b(objC);
            botb botbVarE = botm.e();
            botbVarE.A("ConversationDedupingWorkDelegateImpl#logAllDuplicateConversations");
            botbVarE.g(new Function() { // from class: aweo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bopp) obj).a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            botbVarE.s();
            ekgb ekgbVarG = botbVarE.b().g();
            ekgbVarG.getClass();
            it = ekgbVarG.iterator();
            it.getClass();
        } else if (i3 == 1) {
            it = awepVar.d;
            fctl.b(objC);
            ekgbVar = (ekgb) objC;
            if (ekgbVar.size() > i4) {
                ((eksl) this.f.h()).q("logAllDuplicateConversations, matches not found");
                i4 = i4;
            } else {
                ekgbVar.getClass();
                ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
                Iterator<E> it2 = ekgbVar.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((bojh) it2.next()).C());
                }
                Iterator<E> it3 = ekgbVar.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                    List listK = ((bakt) this.d.b()).K(((bojh) next).C());
                    listK.getClass();
                    if (!listK.isEmpty()) {
                        Iterator it4 = listK.iterator();
                        if (it4.hasNext()) {
                            ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) it4.next();
                            if (this.e.q(bindData).C() && (fdbq.f(bindData.M(), bindData.V()) || fdbq.f(bindData.T(), bindData.V()))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                bojh bojhVar = (bojh) next;
                if (bojhVar == null || (conversationIdTypeC = bojhVar.C()) == null) {
                    bojh bojhVar2 = (bojh) ekgbVar.get(0);
                    int i5 = 0;
                    for (bojh bojhVar3 : ekgbVar) {
                        HashMap map = new HashMap();
                        Iterator it5 = ((bakt) this.d.b()).K(bojhVar3.C()).iterator();
                        while (it5.hasNext()) {
                            alqm alqmVarQ = this.e.q((ParticipantsTable.BindData) it5.next());
                            if (!alqmVarQ.f().isEmpty()) {
                                int i6 = i4;
                                int iIntValue = ((Number) Map.EL.getOrDefault(map, alqmVarQ.f().get(), 0)).intValue() + 1;
                                if (iIntValue >= i5) {
                                    bojhVar2 = bojhVar3;
                                }
                                if (iIntValue >= i5) {
                                    i5 = iIntValue;
                                }
                                map.put(alqmVarQ.f().get(), Integer.valueOf(iIntValue));
                                i4 = i6;
                            }
                        }
                    }
                    i = i4;
                    conversationIdTypeC = bojhVar2.C();
                    conversationIdTypeC.getClass();
                } else {
                    i = i4;
                }
                final awfv awfvVar = (awfv) this.b.b();
                ekgb ekgbVarA = ekfv.a(arrayList);
                awfh awfhVarA = awfvVar.c.a(awfvVar.b.a());
                ekfw ekfwVar = new ekfw();
                int size = ekgbVarA.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ekfwVar.h(awfv.a(awfhVarA, (ConversationIdType) ekgbVarA.get(i7)));
                }
                final ekgb ekgbVarG2 = ekfwVar.g();
                eiju eijuVarI = awfv.a(awfhVarA, conversationIdTypeC).i(new eooz() { // from class: awfq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        final awfg awfgVar = (awfg) obj;
                        eiju eijuVarA = eijx.a(ekgbVarG2);
                        final awfv awfvVar2 = awfvVar;
                        return eijuVarA.h(new ejvr() { // from class: awfj
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: E */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                ekgb ekgbVarN = ekgb.n((List) obj2);
                                emvd emvdVar = (emvd) emve.a.createBuilder();
                                int size2 = ekgbVarN.size();
                                for (int i8 = 0; i8 < size2; i8++) {
                                    emuh emuhVarA = ((awfg) ekgbVarN.get(i8)).a();
                                    emvdVar.copyOnWrite();
                                    emve emveVar = (emve) emvdVar.instance;
                                    evtg evtgVar = emveVar.e;
                                    if (!evtgVar.c()) {
                                        emveVar.e = evsn.mutableCopy(evtgVar);
                                    }
                                    emveVar.e.add(emuhVarA);
                                }
                                awfg awfgVar2 = awfgVar;
                                int size3 = ekgbVarN.size();
                                emvdVar.copyOnWrite();
                                emve emveVar2 = (emve) emvdVar.instance;
                                emveVar2.b |= 1;
                                emveVar2.c = size3;
                                if (awfgVar2 != null) {
                                    emuh emuhVarA2 = awfgVar2.a();
                                    emvdVar.copyOnWrite();
                                    emve emveVar3 = (emve) emvdVar.instance;
                                    emveVar3.d = emuhVarA2;
                                    emveVar3.b |= 2;
                                }
                                awfv awfvVar3 = awfvVar2;
                                emve emveVar4 = (emve) emvdVar.build();
                                aill aillVar = (aill) awfvVar3.e.b();
                                ellg ellgVar = (ellg) ellh.a.createBuilder();
                                ellf ellfVar = ellf.BUGLE_CONVERSATION_MERGING_MATCHED_CONVERSATIONS_INFO;
                                ellgVar.copyOnWrite();
                                ellh ellhVar = (ellh) ellgVar.instance;
                                ellhVar.j = ellfVar.f11do;
                                ellhVar.b |= 1;
                                ellgVar.copyOnWrite();
                                ellh ellhVar2 = (ellh) ellgVar.instance;
                                emveVar4.getClass();
                                ellhVar2.by = emveVar4;
                                ellhVar2.g |= 1024;
                                aillVar.j(ellgVar);
                                return null;
                            }
                        }, awfvVar2.d);
                    }
                }, awfvVar.d);
                awepVar.d = (ekfx) it;
                awepVar.c = 2;
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = awepVar.d;
            fctl.b(objC);
        }
        if (!it.hasNext()) {
            List listK2 = ((bakt) this.d.b()).K((ConversationIdType) it.next());
            listK2.getClass();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listK2) {
                if (((ParticipantsTable.BindData) obj).T() != null) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                String strT = ((ParticipantsTable.BindData) it6.next()).T();
                if (strT != null) {
                    arrayList3.add(strT);
                }
            }
            eiju eijuVarH = this.c.h(ekfv.a(arrayList3));
            awepVar.d = (ekfx) it;
            awepVar.c = i4;
            objC = fdxs.c(eijuVarH, awepVar);
            if (objC != fcylVar) {
                ekgbVar = (ekgb) objC;
                if (ekgbVar.size() > i4) {
                }
                if (!it.hasNext()) {
                    return fctx.a;
                }
            }
            return fcylVar;
        }
    }
}
