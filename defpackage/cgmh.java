package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cgmh extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    long g;
    int h;
    final /* synthetic */ eiju i;
    final /* synthetic */ cgmj j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgmh(eiju eijuVar, cgmj cgmjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.i = eijuVar;
        this.j = cgmjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cgmh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v18, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r15v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v23, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003d, code lost:
    
        if (r2 != r1) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00cd -> B:18:0x00cf). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object obj2;
        Iterator it;
        fcww fcwwVar;
        fcww fcwwVar2;
        Iterator it2;
        Stream map;
        cgmj cgmjVar;
        cgpw cgpwVar;
        fcww fcwwVar3;
        fcww fcwwVar4;
        fcww fcwwVar5;
        cgmh cgmhVar = this;
        fcyl fcylVar = fcyl.a;
        int i = cgmhVar.h;
        String str = "invokeSuspend";
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVar = cgmhVar.i;
            cgmhVar.h = 1;
            objC = fdxs.c(eijuVar, cgmhVar);
        } else {
            if (i != 1) {
                final long j = cgmhVar.g;
                Object obj3 = cgmhVar.f;
                Object obj4 = cgmhVar.e;
                Object obj5 = cgmhVar.d;
                Object obj6 = cgmhVar.c;
                Object obj7 = cgmhVar.b;
                Object obj8 = cgmhVar.a;
                fctl.b(obj);
                badt badtVarB = obj3;
                String str2 = "invokeSuspend";
                Object objA = obj;
                Object obj9 = obj8;
                Object obj10 = obj4;
                Iterator it3 = obj5;
                fcww fcwwVar6 = obj6;
                fcww fcwwVar7 = obj7;
                cgrc cgrcVar = (cgrc) objA;
                ekrg ekrgVar = cgmj.a;
                ekrw ekrwVarH = ekrgVar.h();
                ekrz ekrzVar = eksq.a;
                ekrwVarH.X(ekrzVar, "BugleNotifications");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                fcyl fcylVar2 = fcylVar;
                ekrz ekrzVar2 = cqnc.s;
                ekrdVar.X(ekrzVar2, obj10);
                Object obj11 = obj9;
                String str3 = str2;
                badt badtVar = badtVarB;
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/ConversationAndMessagesDataCreatorExtension$createConversationAndMessagesDataListWithMuteSettings$1", str3, 87, "ConversationAndMessagesDataCreatorExtension.kt")).t("Conversation mute threshold = %s", cgrcVar.name());
                cgmj cgmjVar2 = (cgmj) obj11;
                final cgpw cgpwVar2 = cgmjVar2.c;
                if (cgpwVar2.f.a()) {
                    it2 = it3;
                    map = Collection.EL.stream(((baua) cgpwVar2.b.b()).c((ConversationIdType) obj10)).map(new Function() { // from class: cgps
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj12) {
                            return ((baeb) cgpwVar2.e.b()).d((bfsb) obj12);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                } else {
                    it2 = it3;
                    map = Collection.EL.stream(((baua) cgpwVar2.b.b()).d((ConversationIdType) obj10)).map(new Function() { // from class: cgpr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj12) {
                            return ((baeb) cgpwVar2.e.b()).b((bdxm) obj12);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                }
                if (cgpwVar2.g.a()) {
                    cgmjVar = cgmjVar2;
                    cgpwVar = cgpwVar2;
                    fcwwVar3 = fcwwVar6;
                    fcwwVar4 = fcwwVar7;
                } else {
                    fcwwVar4 = fcwwVar7;
                    fcwwVar3 = fcwwVar6;
                    cgpwVar = cgpwVar2;
                    cgmjVar = cgmjVar2;
                    ((eksl) ((eksl) cgpw.a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageNotificationQueries", "getLatestMessagesAfterTimestampSyncWithMuteException", 143, "IncomingMessageNotificationQueries.java")).t("enableMuteChatNotification = true, conversationMuteThreshold = %s", cgrcVar);
                    int iOrdinal = cgrcVar.ordinal();
                    if (iOrdinal == 2) {
                        map = map.filter(new Predicate() { // from class: cgpt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            /* renamed from: negate */
                            public final /* synthetic */ Predicate mo538negate() {
                                return Predicate$CC.$default$negate(this);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj12) {
                                eksp ekspVar = cgpw.a;
                                return ((baea) obj12).v() != cgrd.b;
                            }
                        });
                    } else if (iOrdinal == 3) {
                        map = map.filter(new Predicate() { // from class: cgpu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            /* renamed from: negate */
                            public final /* synthetic */ Predicate mo538negate() {
                                return Predicate$CC.$default$negate(this);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj12) {
                                eksp ekspVar = cgpw.a;
                                return ((baea) obj12).v() == cgrd.d;
                            }
                        });
                    } else if (iOrdinal == 4) {
                        map = Stream.CC.empty();
                    }
                }
                Stream streamFilter = map.filter(new Predicate() { // from class: cgpv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    /* renamed from: negate */
                    public final /* synthetic */ Predicate mo538negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj12) {
                        baea baeaVar = (baea) obj12;
                        eksp ekspVar = cgpw.a;
                        boolean zAf = baeaVar.af();
                        long j2 = j;
                        return zAf ? baeaVar.i() >= j2 : baeaVar.h() >= j2;
                    }
                });
                int i2 = ekgb.d;
                ekgb ekgbVarA = ((ekgb) streamFilter.collect(ekcv.a)).a();
                ekgbVarA.getClass();
                ekgb ekgbVar = true != ekgbVarA.isEmpty() ? null : ekgbVarA;
                if (ekgbVar != null) {
                    ekrw ekrwVarH2 = ekrgVar.h();
                    ekrwVarH2.X(ekrzVar, "BugleNotifications");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                    ekrdVar2.X(ekrzVar2, obj10);
                    ekrdVar2.X(cgey.r, new Long(j));
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/ConversationAndMessagesDataCreatorExtension$createConversationAndMessagesDataListWithMuteSettings$1", str3, 103, "ConversationAndMessagesDataCreatorExtension.kt")).q("messagesData is null or empty, skipping");
                    fcwwVar5 = fcwwVar3;
                } else {
                    String strAF = fcva.aF(ekgbVar, ",", null, null, new fdap() { // from class: cgmg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj12) {
                            String string = ((baea) obj12).r().toString();
                            string.getClass();
                            return string;
                        }
                    }, 30);
                    ekrw ekrwVarH3 = ekrgVar.h();
                    ekrwVarH3.X(ekrzVar, "BugleNotifications");
                    ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                    ekrdVar3.X(ekrzVar2, obj10);
                    ekrdVar3.X(cgpl.e, strAF);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/ConversationAndMessagesDataCreatorExtension$createConversationAndMessagesDataListWithMuteSettings$1", str3, 112, "ConversationAndMessagesDataCreatorExtension.kt")).q("Queried message ids");
                    cgmj cgmjVar3 = cgmjVar;
                    badt badtVar2 = badtVar;
                    fcww fcwwVar8 = fcwwVar3;
                    fcwwVar8.add(cglz.h((ConversationIdType) obj10, cgrcVar, j, badtVar2, ekgbVar, cgmjVar3.d.a(cgmjVar3.e, (baea) fcva.S(ekgbVar), badtVar.Q(), badtVar2.o()), cgrcVar != cgrc.b ? ekgbVar.size() : cgpwVar.a((ConversationIdType) obj10, j)));
                    fcwwVar5 = fcwwVar8;
                }
                cgmhVar = this;
                obj2 = obj11;
                str = str3;
                fcylVar = fcylVar2;
                it = it2;
                fcwwVar = fcwwVar4;
                fcwwVar2 = fcwwVar5;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str4 = (String) entry.getKey();
                    cgov cgovVar = (cgov) entry.getValue();
                    ConversationIdType conversationIdTypeB = barn.b(str4);
                    j = cgovVar.c;
                    cgmj cgmjVar4 = (cgmj) obj2;
                    badtVarB = cgmjVar4.c.b(conversationIdTypeB);
                    if (badtVarB != null) {
                        str2 = str;
                        ConversationId conversationIdH = badtVarB.H();
                        conversationIdH.getClass();
                        cgmhVar.a = obj2;
                        cgmhVar.b = fcwwVar;
                        cgmhVar.c = fcwwVar2;
                        cgmhVar.d = it;
                        cgmhVar.e = conversationIdTypeB;
                        cgmhVar.f = badtVarB;
                        cgmhVar.g = j;
                        Object obj12 = obj2;
                        cgmhVar.h = 2;
                        objA = cgmjVar4.a(cgovVar, conversationIdH, cgmhVar);
                        if (objA != fcylVar) {
                            obj9 = obj12;
                            obj10 = conversationIdTypeB;
                            it3 = it;
                            fcwwVar6 = fcwwVar2;
                            fcwwVar7 = fcwwVar;
                            cgrc cgrcVar2 = (cgrc) objA;
                            ekrg ekrgVar2 = cgmj.a;
                            ekrw ekrwVarH4 = ekrgVar2.h();
                            ekrz ekrzVar3 = eksq.a;
                            ekrwVarH4.X(ekrzVar3, "BugleNotifications");
                            ekrd ekrdVar4 = (ekrd) ekrwVarH4;
                            fcyl fcylVar22 = fcylVar;
                            ekrz ekrzVar22 = cqnc.s;
                            ekrdVar4.X(ekrzVar22, obj10);
                            Object obj112 = obj9;
                            String str32 = str2;
                            badt badtVar3 = badtVarB;
                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/ConversationAndMessagesDataCreatorExtension$createConversationAndMessagesDataListWithMuteSettings$1", str32, 87, "ConversationAndMessagesDataCreatorExtension.kt")).t("Conversation mute threshold = %s", cgrcVar2.name());
                            cgmj cgmjVar22 = (cgmj) obj112;
                            final cgpw cgpwVar22 = cgmjVar22.c;
                            if (cgpwVar22.f.a()) {
                            }
                            if (cgpwVar22.g.a()) {
                            }
                            Stream streamFilter2 = map.filter(new Predicate() { // from class: cgpv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                /* renamed from: negate */
                                public final /* synthetic */ Predicate mo538negate() {
                                    return Predicate$CC.$default$negate(this);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj122) {
                                    baea baeaVar = (baea) obj122;
                                    eksp ekspVar = cgpw.a;
                                    boolean zAf = baeaVar.af();
                                    long j2 = j;
                                    return zAf ? baeaVar.i() >= j2 : baeaVar.h() >= j2;
                                }
                            });
                            int i22 = ekgb.d;
                            ekgb ekgbVarA2 = ((ekgb) streamFilter2.collect(ekcv.a)).a();
                            ekgbVarA2.getClass();
                            if (true != ekgbVarA2.isEmpty()) {
                            }
                            if (ekgbVar != null) {
                            }
                            cgmhVar = this;
                            obj2 = obj112;
                            str = str32;
                            fcylVar = fcylVar22;
                            it = it2;
                            fcwwVar = fcwwVar4;
                            fcwwVar2 = fcwwVar5;
                            while (it.hasNext()) {
                            }
                        }
                        return fcylVar;
                    }
                    ekrw ekrwVarH5 = cgmj.a.h();
                    ekrwVarH5.X(eksq.a, "BugleNotifications");
                    ekrd ekrdVar5 = (ekrd) ekrwVarH5;
                    ekrdVar5.X(cqnc.s, conversationIdTypeB);
                    ekrdVar5.X(cgey.r, new Long(j));
                    ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/ConversationAndMessagesDataCreatorExtension$createConversationAndMessagesDataListWithMuteSettings$1", str, 75, "ConversationAndMessagesDataCreatorExtension.kt")).q("conversationData is null, skipping");
                }
                return ekfv.a(fcva.a(fcwwVar));
            }
            fctl.b(obj);
            objC = obj;
        }
        obj2 = cgmhVar.j;
        Map map2 = (Map) objC;
        fcww fcwwVar9 = new fcww((byte[]) null);
        map2.getClass();
        it = map2.entrySet().iterator();
        fcww fcwwVar10 = fcwwVar9;
        fcwwVar = fcwwVar10;
        fcwwVar2 = fcwwVar10;
        while (it.hasNext()) {
        }
        return ekfv.a(fcva.a(fcwwVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cgmh(this.i, this.j, fcxyVar);
    }
}
