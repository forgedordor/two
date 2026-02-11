package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import j$.time.Instant;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akjh extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ akjm g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akjh(akjm akjmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = akjmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akjh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0081  */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x00a2 -> B:11:0x00a3). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ekqh it;
        Object obj2;
        LinkedHashMap linkedHashMap;
        fcyl fcylVar = fcyl.a;
        int i = 0;
        if (this.f != 0) {
            Object next = this.e;
            ?? r4 = this.d;
            ?? r5 = this.c;
            ?? r6 = this.b;
            obj2 = this.a;
            fctl.b(obj);
            LinkedHashMap linkedHashMap2 = r4;
            ekqh ekqhVar = r5;
            linkedHashMap2.put(next, (akjn) obj);
            linkedHashMap = r6;
            it = ekqhVar;
            if (it.hasNext()) {
                next = it.next();
                BugleConversationId bugleConversationId = (BugleConversationId) next;
                bugleConversationId.getClass();
                this.a = obj2;
                this.b = linkedHashMap;
                this.c = it;
                this.d = linkedHashMap;
                this.e = next;
                this.f = 1;
                ekrg ekrgVar = akjm.a;
                obj = ((akjm) obj2).d(bugleConversationId, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                r6 = linkedHashMap;
                linkedHashMap2 = linkedHashMap;
                ekqhVar = it;
                linkedHashMap2.put(next, (akjn) obj);
                linkedHashMap = r6;
                it = ekqhVar;
                if (it.hasNext()) {
                    Iterator it2 = linkedHashMap.values().iterator();
                    while (it2.hasNext()) {
                        i += ((akjn) it2.next()).b;
                    }
                    akjm akjmVar = this.g;
                    ekrg ekrgVar2 = akjm.a;
                    fcsu fcsuVar = akjmVar.f;
                    ((ains) fcsuVar.b()).d("Bugle.MmsGroupUpgrade.CapabilityCheck.Global.RequestCount", i);
                    ((ains) fcsuVar.b()).e("Bugle.MmsGroupUpgrade.CapabilityCheck.Histogram.RequestCount", i);
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        akkf akkfVar = ((akjn) entry.getValue()).a;
                        ekrg ekrgVar3 = akjm.a;
                        if (akjm.g(akkfVar)) {
                            linkedHashMap3.put(entry.getKey(), entry.getValue());
                        }
                    }
                    return ekfv.a(linkedHashMap3.keySet());
                }
            }
        } else {
            fctl.b(obj);
            botb botbVarE = botm.e();
            botbVarE.A("getAllUpgradableMmsGroupConversations");
            botbVarE.s();
            botbVarE.i(new Function() { // from class: akjd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    botl botlVar = (botl) obj3;
                    botlVar.j(1);
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            botbVarE.i(new Function() { // from class: akje
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    botl botlVar = (botl) obj3;
                    Set set = akjm.b;
                    int iIntValue = botm.g().intValue();
                    if (iIntValue < 60050) {
                        dqru.x("mms_group_upgrade_status", iIntValue);
                    }
                    botlVar.ap(new dqpm("conversations.mms_group_upgrade_status", 3, botl.as((Iterable) ekpo.a(set).map(new Function() { // from class: botg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj4) {
                            return Integer.valueOf(((cins) obj4).ordinal());
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toCollection(new both()))), true));
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            final akjm akjmVar2 = this.g;
            botbVarE.i(new Function() { // from class: akjf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    botl botlVar = (botl) obj3;
                    akjm akjmVar3 = akjmVar2;
                    Instant instantF = akjmVar3.d.f();
                    Object objB = akjmVar3.e.b();
                    objB.getClass();
                    botlVar.ap(new dqty("conversations.sort_timestamp", 7, Long.valueOf(instantF.minus(eoob.a(((Number) objB).longValue())).toEpochMilli())));
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            botbVarE.e(new bosy(botm.c.D, true));
            ekgb ekgbVarA = botbVarE.b().A(new dqqd() { // from class: akjg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.dqqd
                public final Object a(Object obj3) {
                    return new BugleConversationId(((bojh) obj3).C());
                }
            });
            ekgbVarA.getClass();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(ekgbVarA, 10)), 16));
            it = ekgbVarA.iterator();
            obj2 = akjmVar2;
            linkedHashMap = linkedHashMap4;
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akjh(this.g, fcxyVar);
    }
}
