package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Stream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atwr extends cayv {
    public static final eksp a = eksp.c("BugleGroupManagement");
    public final eosc b;
    public final eosc c;
    public final attm d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final cogw i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final arob n;
    private final cbtr o;
    private final bbdl p;
    private final bxkp q;
    private final fcsu r;
    private final fcsu s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atwr(eosc eoscVar, eosc eoscVar2, fcsu fcsuVar, attm attmVar, cbtr cbtrVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, bbdl bbdlVar, bxkp bxkpVar, fcsu fcsuVar5, cogw cogwVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, arob arobVar) {
        this.b = eoscVar;
        this.c = eoscVar2;
        this.k = fcsuVar;
        this.d = attmVar;
        this.o = cbtrVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.p = bbdlVar;
        this.q = bxkpVar;
        this.h = fcsuVar5;
        this.i = cogwVar;
        this.r = fcsuVar6;
        this.j = fcsuVar7;
        this.s = fcsuVar8;
        this.l = fcsuVar9;
        this.m = fcsuVar10;
        this.n = arobVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekgb m(audk audkVar) {
        Stream map = Collection.EL.stream(audkVar.h).map(new atwl());
        int i = ekgb.d;
        return (ekgb) map.collect(ekcv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String n(aufo aufoVar) {
        int i = aufoVar.b;
        int iA = aufn.a(i);
        if (iA == 0) {
            throw null;
        }
        int i2 = iA - 1;
        if (i2 == 0) {
            return (i == 1 ? (audc) aufoVar.c : audc.c).e;
        }
        if (i2 != 1) {
            return "unknown";
        }
        return (i == 2 ? (audk) aufoVar.c : audk.b).d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("IncomingGroupChatNotificationRequestHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return aufo.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final String f() {
        return "incoming_chat_api_queue";
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    protected final /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        final aufo aufoVar = (aufo) evuhVar;
        eieu eieuVarK = eiiy.k("IncomingGroupChatNotificationRequestHandler#processPendingWorkItemAsync");
        try {
            eieu eieuVarK2 = eiiy.k("IncomingGroupChatNotificationRequestHandler#ensureProvisioningEngineIsInitialized");
            try {
                eiju eijuVarG = eiju.g(((dggw) this.s.b()).g());
                eieuVarK2.b(eijuVarG);
                eieuVarK2.close();
                eiju eijuVarI = eijuVarG.i(new eooz() { // from class: atwh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x00d9  */
                    @Override // defpackage.eooz
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final ListenableFuture a(Object obj) {
                        eiju eijuVarF;
                        final aufo aufoVar2 = aufoVar;
                        int iA = aufn.a(aufoVar2.b);
                        if (iA == 0) {
                            throw null;
                        }
                        int i = iA - 1;
                        final atwr atwrVar = this.a;
                        attm attmVar = atwrVar.d;
                        if (i != 0) {
                            if (i != 1) {
                                throw new IllegalArgumentException("No notification set in IncomingGroupChatNotificationRequest");
                            }
                            if (attmVar.o.a()) {
                                if (((aufoVar2.b == 2 ? (audk) aufoVar2.c : audk.b).c & 4) != 0) {
                                    awnf awnfVar = attmVar.p;
                                    awso awsoVar = (aufoVar2.b == 2 ? (audk) aufoVar2.c : audk.b).e;
                                    if (awsoVar == null) {
                                        awsoVar = awso.a;
                                    }
                                    awjl awjlVarA = awnfVar.a(awou.a(awsoVar));
                                    aubq aubqVar = (aufoVar2.b == 2 ? (audk) aufoVar2.c : audk.b).m;
                                    if (aubqVar == null) {
                                        aubqVar = aubq.a;
                                    }
                                    eijuVarF = attmVar.g(awjlVarA, aubqVar);
                                }
                            } else {
                                aubq aubqVar2 = (aufoVar2.b == 2 ? (audk) aufoVar2.c : audk.b).m;
                                if (aubqVar2 == null) {
                                    aubqVar2 = aubq.a;
                                }
                                eijuVarF = attmVar.f(aubqVar2, (aufoVar2.b == 2 ? (audk) aufoVar2.c : audk.b).d);
                            }
                        } else if (attmVar.o.a()) {
                            if (((aufoVar2.b == 1 ? (audc) aufoVar2.c : audc.c).d & 4) != 0) {
                                awnf awnfVar2 = attmVar.p;
                                awso awsoVar2 = (aufoVar2.b == 1 ? (audc) aufoVar2.c : audc.c).f;
                                if (awsoVar2 == null) {
                                    awsoVar2 = awso.a;
                                }
                                awjl awjlVarA2 = awnfVar2.a(awou.a(awsoVar2));
                                aubq aubqVar3 = (aufoVar2.b == 1 ? (audc) aufoVar2.c : audc.c).t;
                                if (aubqVar3 == null) {
                                    aubqVar3 = aubq.a;
                                }
                                eijuVarF = attmVar.g(awjlVarA2, aubqVar3);
                            }
                        } else {
                            aubq aubqVar4 = (aufoVar2.b == 1 ? (audc) aufoVar2.c : audc.c).t;
                            if (aubqVar4 == null) {
                                aubqVar4 = aubq.a;
                            }
                            eijuVarF = attmVar.f(aubqVar4, (aufoVar2.b == 1 ? (audc) aufoVar2.c : audc.c).e);
                        }
                        eooz eoozVar = new eooz() { // from class: atwf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) {
                                eiju eijuVarA;
                                eiju eijuVarI2;
                                final atwr atwrVar2 = atwrVar;
                                final atrj atrjVar = (atrj) obj2;
                                final aufo aufoVar3 = aufoVar2;
                                if (atrjVar != null) {
                                    int iA2 = aufn.a(aufoVar3.b);
                                    if (iA2 == 0) {
                                        throw null;
                                    }
                                    int i2 = iA2 - 1;
                                    if (i2 == 0) {
                                        eijuVarA = ((atsj) atwrVar2.f.b()).a(aufoVar3.b == 1 ? (audc) aufoVar3.c : audc.c, atrjVar);
                                    } else {
                                        if (i2 != 1) {
                                            if (i2 != 2) {
                                                throw new IllegalArgumentException("No case handled in getGroupConversationMetadata");
                                            }
                                            throw new IllegalArgumentException("No notification set in IncomingGroupChatNotificationRequest");
                                        }
                                        eijuVarA = ((atsj) atwrVar2.e.b()).a(aufoVar3.b == 2 ? (audk) aufoVar3.c : audk.b, atrjVar);
                                    }
                                    eooz eoozVar2 = new eooz() { // from class: atwo
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eooz
                                        public final ListenableFuture a(Object obj3) {
                                            final auey aueyVar = (auey) obj3;
                                            final atrs atrsVar = (atrs) atwrVar2.g.b();
                                            atqx atqxVar = atrsVar.c;
                                            final ConversationIdType conversationIdTypeF = atrjVar.f();
                                            eiju eijuVarA2 = atqxVar.a(conversationIdTypeF, aueyVar);
                                            eooz eoozVar3 = new eooz() { // from class: atrk
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    return atrs.a(atrsVar.b, conversationIdTypeF, aueyVar, (cbcw) obj4);
                                                }
                                            };
                                            eosc eoscVar = atrsVar.h;
                                            return eijuVarA2.i(eoozVar3, eoscVar).i(new eooz() { // from class: atrl
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    return atrs.a(atrsVar.e, conversationIdTypeF, aueyVar, (cbcw) obj4);
                                                }
                                            }, eoscVar).i(new eooz() { // from class: atrm
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    cbcw cbcwVar = (cbcw) obj4;
                                                    atrs atrsVar2 = atrsVar;
                                                    if (!((area) atrsVar2.k.b()).a()) {
                                                        return eijx.e(cbcwVar);
                                                    }
                                                    auey aueyVar2 = aueyVar;
                                                    return atrs.a(atrsVar2.f, conversationIdTypeF, aueyVar2, cbcwVar);
                                                }
                                            }, eoscVar).i(new eooz() { // from class: atrn
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    return atrs.a(atrsVar.g, conversationIdTypeF, aueyVar, (cbcw) obj4);
                                                }
                                            }, eoscVar).i(new eooz() { // from class: atro
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    return atrs.a(atrsVar.d, conversationIdTypeF, aueyVar, (cbcw) obj4);
                                                }
                                            }, eoscVar).i(new eooz() { // from class: atrp
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    return atrs.a(atrsVar.i, conversationIdTypeF, aueyVar, (cbcw) obj4);
                                                }
                                            }, eoscVar).i(new eooz() { // from class: atrq
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    return atrs.a(atrsVar.j, conversationIdTypeF, aueyVar, (cbcw) obj4);
                                                }
                                            }, eoscVar).e(attn.class, new ejvr() { // from class: atrr
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj4) {
                                                    eksl ekslVar = (eksl) ((eksl) atrs.a.j()).g((attn) obj4);
                                                    ekslVar.X(cqnc.s, conversationIdTypeF);
                                                    ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/GroupMetadataActuator", "apply", 100, "GroupMetadataActuator.java")).q("Failed to retrieve GroupConversationMetadata while processing metadata update");
                                                    return cbcw.k();
                                                }
                                            }, eoscVar);
                                        }
                                    };
                                    eosc eoscVar = atwrVar2.b;
                                    eiju eijuVarH = eijuVarA.i(eoozVar2, eoscVar).h(new ejvr() { // from class: atwp
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj3) {
                                            aufo aufoVar4 = aufoVar3;
                                            cbcw cbcwVar = (cbcw) obj3;
                                            int i3 = aufoVar4.b;
                                            int iA3 = aufn.a(i3);
                                            atwr atwrVar3 = atwrVar2;
                                            atrj atrjVar2 = atrjVar;
                                            if (iA3 == 2) {
                                                ((cifv) atwrVar3.l.b()).b(aufoVar4.b == 2 ? (audk) aufoVar4.c : audk.b, atrjVar2, ewxh.GROUP_FULL_STATE_UPDATE_NOTIFICATION);
                                                return cbcwVar;
                                            }
                                            if (aufn.a(i3) == 1) {
                                                cifv cifvVar = (cifv) atwrVar3.l.b();
                                                audc audcVar = aufoVar4.b == 1 ? (audc) aufoVar4.c : audc.c;
                                                audcVar.getClass();
                                                ConversationIdType conversationIdTypeF = atrjVar2.f();
                                                if (conversationIdTypeF.b()) {
                                                    ((eksl) cifv.a.j()).q("Propagating invalid groupConversationId. Impossible to log participant count.");
                                                    return cbcwVar;
                                                }
                                                auvw.k(cifvVar.f, null, null, new cift(cifvVar, audcVar, conversationIdTypeF, null), 3);
                                            }
                                            return cbcwVar;
                                        }
                                    }, atwrVar2.c);
                                    return atwrVar2.n.a() ? eijuVarH.i(new eooz() { // from class: atwq
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eooz
                                        public final ListenableFuture a(Object obj3) {
                                            cbcw cbcwVar = (cbcw) obj3;
                                            if (!cbcwVar.e()) {
                                                return eijx.e(cbcwVar);
                                            }
                                            aufo aufoVar4 = aufoVar3;
                                            return atwrVar2.l(atrjVar, aufoVar4);
                                        }
                                    }, eoscVar) : eijuVarH;
                                }
                                int i3 = aufoVar3.b;
                                if (aufn.a(i3) != 2) {
                                    eksl ekslVar = (eksl) atwr.a.j();
                                    ekslVar.X(cqnc.N, atwr.n(aufoVar3));
                                    ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingGroupChatNotificationRequestHandler", "createNewGroup", 243, "IncomingGroupChatNotificationRequestHandler.java")).q("Received group event for nonexistent group");
                                    return eijx.e(cbcw.k());
                                }
                                final attm attmVar2 = atwrVar2.d;
                                final audk audkVar = i3 == 2 ? (audk) aufoVar3.c : audk.b;
                                aubq aubqVar5 = audkVar.m;
                                if (aubqVar5 == null) {
                                    aubqVar5 = aubq.a;
                                }
                                final aubq aubqVar6 = aubqVar5;
                                final evtg<auek> evtgVar = audkVar.h;
                                int i4 = ekgb.d;
                                ekfw ekfwVar = new ekfw();
                                for (auek auekVar : evtgVar) {
                                    auej auejVarB = auej.b(auekVar.d);
                                    if (auejVarB == null) {
                                        auejVarB = auej.UNKNOWN_STATE;
                                    }
                                    if (!auejVarB.equals(auej.JOINED)) {
                                        auej auejVarB2 = auej.b(auekVar.d);
                                        if (auejVarB2 == null) {
                                            auejVarB2 = auej.UNKNOWN_STATE;
                                        }
                                        if (!auejVarB2.equals(auej.PENDING)) {
                                            auej auejVarB3 = auej.b(auekVar.d);
                                            if (auejVarB3 == null) {
                                                auejVarB3 = auej.UNKNOWN_STATE;
                                            }
                                            if (!auejVarB3.equals(auej.UNKNOWN_STATE)) {
                                                ekrw ekrwVarE = attm.a.e();
                                                ekrwVarE.X(eksq.a, "BugleGroupManagement");
                                                ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/IncomingRcsGroupNotificationConversationGetter", "getParticipantDataListFromGroupParticipantList", 626, "IncomingRcsGroupNotificationConversationGetter.java")).q("Server participant list contains a user not in the JOINED, PENDING or UNKNOWN state. Ignoring participant for creating conversation.");
                                            }
                                        }
                                    }
                                    aubq aubqVar7 = auekVar.c;
                                    if (aubqVar7 == null) {
                                        aubqVar7 = aubq.a;
                                    }
                                    ekfwVar.h(bbbd.b(aubqVar7.d));
                                }
                                final ekgb ekgbVarG = ekfwVar.g();
                                if (attm.j(audkVar) || attmVar2.k()) {
                                    final boolean zJ = attm.j(audkVar);
                                    final boolean zK = attmVar2.k();
                                    ekrw ekrwVarH = attm.a.h();
                                    ekrwVarH.X(eksq.a, "BugleGroupManagement");
                                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/IncomingRcsGroupNotificationConversationGetter", "tryToUpgradeExistingMmsGroup", 415, "IncomingRcsGroupNotificationConversationGetter.java")).q(true != zJ ? "Searching MMS group to upgrade because implicit upgrade is enabled." : "Searching MMS group to upgrade because group notification was explicitly flagged.");
                                    final String str = aubqVar6.d;
                                    eijuVarI2 = ((avpc) attmVar2.f.b()).j((ekgb) Collection.EL.stream(ekgbVarG).distinct().map(new Function() { // from class: atsq
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj3) {
                                            return ejwk.b(((ParticipantsTable.BindData) obj3).T());
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }).filter(new Predicate() { // from class: atsr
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
                                        public final boolean test(Object obj3) {
                                            return !((String) obj3).equals(str);
                                        }
                                    }).collect(ekcv.a)).i(new eooz() { // from class: atsy
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eooz
                                        public final ListenableFuture a(Object obj3) {
                                            Optional optional = (Optional) obj3;
                                            boolean zIsEmpty = optional.isEmpty();
                                            final attm attmVar3 = attmVar2;
                                            boolean z = zJ;
                                            boolean z2 = true;
                                            if (zIsEmpty || !bvdi.e(((bojh) optional.get()).k())) {
                                                ekrw ekrwVarH2 = attm.a.h();
                                                ekrwVarH2.X(eksq.a, "BugleGroupManagement");
                                                ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/IncomingRcsGroupNotificationConversationGetter", "tryToUpgradeExistingMmsGroup", 429, "IncomingRcsGroupNotificationConversationGetter.java")).q("No MMS conversation found to upgrade, creating new RCS group instead.");
                                                if (z) {
                                                    ConversationIdType conversationIdType = (ConversationIdType) optional.map(new Function() { // from class: attg
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj4) {
                                                            return ((bojh) obj4).C();
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    }).orElse(barn.a);
                                                    fcsu fcsuVar = attmVar3.j;
                                                    ((ciok) fcsuVar.b()).b(conversationIdType);
                                                    ciok ciokVar = (ciok) fcsuVar.b();
                                                    conversationIdType.getClass();
                                                    enbz enbzVar = (enbz) encn.b.createBuilder();
                                                    enbzVar.getClass();
                                                    enuu.b(((aika) ciokVar.a.b()).b(conversationIdType), enbzVar);
                                                    enuu.c(5, enbzVar);
                                                    enuu.e(3, enbzVar);
                                                    enuu.d(3, enbzVar);
                                                    enbzVar.copyOnWrite();
                                                    encn encnVar = (encn) enbzVar.instance;
                                                    encnVar.k = 1;
                                                    encnVar.c |= 32;
                                                    ciokVar.a(enuu.a(enbzVar));
                                                }
                                                return eijx.e(null);
                                            }
                                            final boolean z3 = zK;
                                            final ConversationIdType conversationIdTypeC = ((bojh) optional.get()).C();
                                            if (z) {
                                                ((ciok) attmVar3.j.b()).b(conversationIdTypeC);
                                            } else {
                                                z2 = false;
                                                if (z3) {
                                                    ciok ciokVar2 = (ciok) attmVar3.j.b();
                                                    conversationIdTypeC.getClass();
                                                    enbz enbzVar2 = (enbz) encn.b.createBuilder();
                                                    enbzVar2.getClass();
                                                    enuu.b(((aika) ciokVar2.a.b()).b(conversationIdTypeC), enbzVar2);
                                                    enuu.c(3, enbzVar2);
                                                    enuu.e(2, enbzVar2);
                                                    enuu.d(3, enbzVar2);
                                                    ciokVar2.a(enuu.a(enbzVar2));
                                                }
                                            }
                                            final boolean z4 = z2;
                                            audk audkVar2 = audkVar;
                                            final String str2 = audkVar2.d;
                                            aubq aubqVar8 = audkVar2.f;
                                            if (aubqVar8 == null) {
                                                aubqVar8 = aubq.a;
                                            }
                                            String str3 = aubqVar8.d;
                                            auet auetVar = audkVar2.i;
                                            if (auetVar == null) {
                                                auetVar = auet.a;
                                            }
                                            String str4 = auetVar.c;
                                            audo audoVar = audkVar2.j;
                                            if (audoVar == null) {
                                                audoVar = audo.a;
                                            }
                                            ekgb ekgbVar = ekgbVarG;
                                            aubq aubqVar9 = aubqVar6;
                                            alrj alrjVar = attmVar3.l;
                                            String str5 = audoVar.c;
                                            alqm alqmVarB = alrjVar.b(aubqVar9);
                                            SelfIdentityId selfIdentityIdF = attmVar3.b(aubqVar9, (bojh) optional.get()).f();
                                            cigb cigbVarD = attmVar3.d(audkVar2);
                                            cioj ciojVar = (cioj) attmVar3.i.b();
                                            conversationIdTypeC.getClass();
                                            str2.getClass();
                                            str3.getClass();
                                            str5.getClass();
                                            ekgbVar.getClass();
                                            return auvw.c(ciojVar.c, fcyi.a, fdjz.a, new cioi(ciojVar, conversationIdTypeC, str2, str3, cigbVarD, str4, str5, alqmVarB, selfIdentityIdF, ekgbVar, null)).h(new ejvr() { // from class: atth
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj4) {
                                                    boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                                    final ConversationIdType conversationIdType2 = conversationIdTypeC;
                                                    String str6 = str2;
                                                    if (!zBooleanValue) {
                                                        ekrw ekrwVarJ = attm.a.j();
                                                        ekrwVarJ.X(eksq.a, "BugleGroupManagement");
                                                        ekrd ekrdVar = (ekrd) ekrwVarJ;
                                                        ekrdVar.X(cqnc.s, conversationIdType2);
                                                        ekrdVar.X(cqnc.N, str6);
                                                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/IncomingRcsGroupNotificationConversationGetter", "tryToUpgradeExistingMmsGroup", 492, "IncomingRcsGroupNotificationConversationGetter.java")).q("Upgrade of MMS group to RCS failed.");
                                                        return null;
                                                    }
                                                    boolean z5 = z4;
                                                    attm attmVar4 = attmVar3;
                                                    ekrw ekrwVarH3 = attm.a.h();
                                                    ekrwVarH3.X(eksq.a, "BugleGroupManagement");
                                                    ekrd ekrdVar2 = (ekrd) ekrwVarH3;
                                                    ekrdVar2.X(cqnc.s, conversationIdType2);
                                                    ekrdVar2.X(cqnc.N, str6);
                                                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/groups/groupupdate/IncomingRcsGroupNotificationConversationGetter", "tryToUpgradeExistingMmsGroup", 499, "IncomingRcsGroupNotificationConversationGetter.java")).q("Upgrade of MMS group to RCS was successful.");
                                                    if (z5) {
                                                        ciok ciokVar3 = (ciok) attmVar4.j.b();
                                                        conversationIdType2.getClass();
                                                        enbz enbzVar3 = (enbz) encn.b.createBuilder();
                                                        enbzVar3.getClass();
                                                        enuu.b(((aika) ciokVar3.a.b()).b(conversationIdType2), enbzVar3);
                                                        enuu.c(4, enbzVar3);
                                                        enuu.e(3, enbzVar3);
                                                        enuu.d(3, enbzVar3);
                                                        ciokVar3.a(enuu.a(enbzVar3));
                                                    } else if (z3) {
                                                        ciok ciokVar4 = (ciok) attmVar4.j.b();
                                                        conversationIdType2.getClass();
                                                        enbz enbzVar4 = (enbz) encn.b.createBuilder();
                                                        enbzVar4.getClass();
                                                        enuu.b(((aika) ciokVar4.a.b()).b(conversationIdType2), enbzVar4);
                                                        enuu.c(4, enbzVar4);
                                                        enuu.e(2, enbzVar4);
                                                        enuu.d(3, enbzVar4);
                                                        ciokVar4.a(enuu.a(enbzVar4));
                                                    }
                                                    Stream map = Collection.EL.stream(attmVar4.m).map(new Function() { // from class: atso
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj5) {
                                                            return ((ciol) obj5).a(conversationIdType2);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    });
                                                    int i5 = ekgb.d;
                                                    eijx.a((ekgb) map.collect(ekcv.a)).k(auvh.b(), attmVar4.c);
                                                    return conversationIdType2;
                                                }
                                            }, attmVar3.c);
                                        }
                                    }, attmVar2.d).i(new eooz() { // from class: attd
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eooz
                                        public final ListenableFuture a(Object obj3) {
                                            ConversationIdType conversationIdType = (ConversationIdType) obj3;
                                            if (conversationIdType != null) {
                                                return eijx.e(conversationIdType);
                                            }
                                            ekgb ekgbVar = ekgbVarG;
                                            final audk audkVar2 = audkVar;
                                            final attm attmVar3 = attmVar2;
                                            return attmVar3.e(audkVar2, ekgbVar).h(new ejvr() { // from class: atss
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj4) {
                                                    ConversationIdType conversationIdType2 = (ConversationIdType) obj4;
                                                    if (conversationIdType2 != null && attm.j(audkVar2)) {
                                                        bakt baktVar = (bakt) attmVar3.h.b();
                                                        String[] strArr = botm.a;
                                                        bote boteVar = new bote();
                                                        boteVar.B(cins.j);
                                                        boteVar.h(bvdk.ARCHIVED);
                                                        baktVar.W(conversationIdType2, boteVar);
                                                    }
                                                    return conversationIdType2;
                                                }
                                            }, attmVar3.c);
                                        }
                                    }, attmVar2.b);
                                } else {
                                    eijuVarI2 = attmVar2.e(audkVar, ekgbVarG);
                                }
                                return eijuVarI2.h(new ejvr() { // from class: attk
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: E */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj3) {
                                        ConversationIdType conversationIdType = (ConversationIdType) obj3;
                                        if (conversationIdType == null) {
                                            return null;
                                        }
                                        List list = evtgVar;
                                        final attm attmVar3 = attmVar2;
                                        ekgp ekgpVar = (ekgp) Collection.EL.stream(list).collect(ekcv.a(new Function() { // from class: atte
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj4) {
                                                aubq aubqVar8 = ((auek) obj4).c;
                                                if (aubqVar8 == null) {
                                                    aubqVar8 = aubq.a;
                                                }
                                                return aubqVar8.d;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }, new Function() { // from class: attf
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj4) {
                                                auej auejVarB4 = auej.b(((auek) obj4).d);
                                                return auejVarB4 == null ? auej.UNKNOWN_STATE : auejVarB4;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }));
                                        fcsu fcsuVar = attmVar3.h;
                                        ekgb ekgbVarX = ((bakt) fcsuVar.b()).x(conversationIdType);
                                        int size = ekgbVarX.size();
                                        for (int i5 = 0; i5 < size; i5++) {
                                            bgvm bgvmVar = (bgvm) ekgbVarX.get(i5);
                                            auej auejVar = (auej) ekgpVar.get(bgvmVar.g());
                                            if (auejVar != null && !auejVar.equals(bgvmVar.f())) {
                                                bakt baktVar = (bakt) fcsuVar.b();
                                                bgvmVar.aA(1, "participant_id");
                                                baktVar.al(conversationIdType, Long.toString(bgvmVar.a), new barf(auejVar));
                                            }
                                        }
                                        if (attmVar3.o.a()) {
                                            audk audkVar2 = audkVar;
                                            if ((audkVar2.c & 4) != 0) {
                                                awnf awnfVar3 = attmVar3.p;
                                                awso awsoVar3 = audkVar2.e;
                                                if (awsoVar3 == null) {
                                                    awsoVar3 = awso.a;
                                                }
                                                awjl awjlVarA3 = awnfVar3.a(awou.a(awsoVar3));
                                                String[] strArr = botm.a;
                                                bote boteVar = new bote();
                                                boteVar.p(awjlVarA3);
                                                boteVar.f(conversationIdType);
                                            }
                                        }
                                        final aubq aubqVar8 = aubqVar6;
                                        return (atrj) botm.k(conversationIdType, new Function() { // from class: attj
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj4) {
                                                return attmVar3.a(aubqVar8, (bojh) obj4);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                    }
                                }, attmVar2.d).i(new eooz() { // from class: atwk
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj3) {
                                        final atrj atrjVar2 = (atrj) obj3;
                                        if (atrjVar2 == null) {
                                            return eijx.e(cbcw.m());
                                        }
                                        final aufo aufoVar4 = aufoVar3;
                                        final atwr atwrVar3 = atwrVar2;
                                        return atwrVar3.l(atrjVar2, aufoVar4).h(new ejvr() { // from class: atwn
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj4) {
                                                auek auekVar2;
                                                cbcw cbcwVarI;
                                                long epochMilli;
                                                cbcw cbcwVar = (cbcw) obj4;
                                                final atwr atwrVar4 = atwrVar3;
                                                if (atwrVar4.n.a() && !cbcwVar.e()) {
                                                    return cbcwVar;
                                                }
                                                aufo aufoVar5 = aufoVar4;
                                                audk audkVar2 = aufoVar5.b == 2 ? (audk) aufoVar5.c : audk.b;
                                                final atrj atrjVar3 = atrjVar2;
                                                if (atrjVar3.p()) {
                                                    cbcwVarI = cbcw.i();
                                                } else {
                                                    Iterator<E> it = audkVar2.h.iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            auekVar2 = null;
                                                            break;
                                                        }
                                                        auekVar2 = (auek) it.next();
                                                        aubq aubqVarC = atrjVar3.c();
                                                        aubq aubqVar8 = auekVar2.c;
                                                        if (aubqVar8 == null) {
                                                            aubqVar8 = aubq.a;
                                                        }
                                                        if (aubqVarC.equals(aubqVar8)) {
                                                            break;
                                                        }
                                                    }
                                                    if (auekVar2 == null) {
                                                        cbcwVarI = cbcw.k();
                                                    } else {
                                                        final aufb aufbVar = aufb.a;
                                                        aufb aufbVar2 = auekVar2.e;
                                                        if (aufbVar2 == null) {
                                                            aufbVar2 = aufbVar;
                                                        }
                                                        if (aufbVar.equals(aufbVar2)) {
                                                            ekrw ekrwVarN = atwr.a.n();
                                                            ekrwVarN.X(cqnc.r, atrjVar3.f().toString());
                                                            ekrwVarN.X(cqnc.N, atrjVar3.o());
                                                            ((eksl) ekrwVarN.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingGroupChatNotificationRequestHandler", "insertNewConversationParticipantTombstoneNoReferrer", 406, "IncomingGroupChatNotificationRequestHandler.java")).q("New incoming RCS group conversation without referrer.");
                                                            Stream map = Collection.EL.stream(atwr.m(audkVar2)).map(new Function() { // from class: atwd
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj5) {
                                                                    return atwrVar4.k((aubq) obj5, atrjVar3);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            });
                                                            int i5 = ekgb.d;
                                                            for (ParticipantsTable.BindData bindData : (List) map.collect(ekcv.a)) {
                                                                ((byeb) atwrVar4.h.b()).k(Optional.empty(), atrjVar3.f(), atrjVar3.e(), bindData, new ArrayList(ekgb.r(bindData)), BasePaymentResult.ERROR_REQUEST_FAILED, atwrVar4.i.f().toEpochMilli(), -1L);
                                                            }
                                                        } else {
                                                            aufb aufbVar3 = auekVar2.e;
                                                            if (aufbVar3 != null) {
                                                                aufbVar = aufbVar3;
                                                            }
                                                            ekrw ekrwVarN2 = atwr.a.n();
                                                            ekrwVarN2.X(cqnc.r, atrjVar3.f().toString());
                                                            ekrwVarN2.X(cqnc.N, atrjVar3.o());
                                                            ((eksl) ekrwVarN2.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingGroupChatNotificationRequestHandler", "insertNewConversationParticipantTombstoneWithReferrer", 440, "IncomingGroupChatNotificationRequestHandler.java")).q("New incoming RCS group conversation with referrer.");
                                                            Stream streamFilter = Collection.EL.stream(atwr.m(audkVar2)).filter(new Predicate() { // from class: atwm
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
                                                                public final boolean test(Object obj5) {
                                                                    aubq aubqVar9 = (aubq) obj5;
                                                                    eksp ekspVar = atwr.a;
                                                                    aubq aubqVar10 = aufbVar.c;
                                                                    if (aubqVar10 == null) {
                                                                        aubqVar10 = aubq.a;
                                                                    }
                                                                    return !aubqVar9.equals(aubqVar10);
                                                                }
                                                            });
                                                            int i6 = ekgb.d;
                                                            Collector collector = ekcv.a;
                                                            List list = (List) Collection.EL.stream((ekgb) streamFilter.collect(collector)).map(new Function() { // from class: atwi
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj5) {
                                                                    return atwrVar4.k((aubq) obj5, atrjVar3);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            }).collect(collector);
                                                            aubq aubqVar9 = aufbVar.c;
                                                            if (aubqVar9 == null) {
                                                                aubqVar9 = aubq.a;
                                                            }
                                                            ParticipantsTable.BindData bindDataK = atwrVar4.k(aubqVar9, atrjVar3);
                                                            byeb byebVar = (byeb) atwrVar4.h.b();
                                                            Optional optionalEmpty = Optional.empty();
                                                            ConversationIdType conversationIdTypeF = atrjVar3.f();
                                                            axcy axcyVarE = atrjVar3.e();
                                                            if ((aufbVar.b & 2) != 0) {
                                                                evvp evvpVar = aufbVar.d;
                                                                if (evvpVar == null) {
                                                                    evvpVar = evvp.a;
                                                                }
                                                                epochMilli = evxc.a(evvpVar);
                                                            } else {
                                                                epochMilli = atwrVar4.i.f().toEpochMilli();
                                                            }
                                                            final MessageCoreData messageCoreDataK = byebVar.k(optionalEmpty, conversationIdTypeF, axcyVarE, bindDataK, list, BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED, epochMilli, -1L);
                                                            if (messageCoreDataK != null) {
                                                                ((awlc) atwrVar4.m.b()).d(new Consumer() { // from class: atwj
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Consumer
                                                                    /* renamed from: accept */
                                                                    public final void z(Object obj5) throws IOException {
                                                                        eksp ekspVar = atwr.a;
                                                                        ((cscb) obj5).a.a(messageCoreDataK, null, null);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                                    }
                                                                });
                                                            }
                                                        }
                                                        cbcwVarI = cbcw.i();
                                                    }
                                                }
                                                bvvu bvvuVar = (bvvu) atwrVar4.j.b();
                                                final Set setE = ((cozg) atwrVar4.k.b()).e();
                                                Stream streamFilter2 = Collection.EL.stream(audkVar2.h).map(new atwl()).filter(new Predicate() { // from class: atwe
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
                                                    public final boolean test(Object obj5) {
                                                        return setE.contains((aubq) obj5);
                                                    }
                                                });
                                                int i7 = ekgb.d;
                                                ekgb ekgbVar = (ekgb) streamFilter2.collect(ekcv.a);
                                                bvvs bvvsVar = (bvvs) bvvt.a.createBuilder();
                                                String strA = atrjVar3.f().a();
                                                bvvsVar.copyOnWrite();
                                                bvvt bvvtVar = (bvvt) bvvsVar.instance;
                                                strA.getClass();
                                                bvvtVar.b = strA;
                                                bvvsVar.copyOnWrite();
                                                bvvt bvvtVar2 = (bvvt) bvvsVar.instance;
                                                bvvtVar2.a();
                                                evpz.addAll(ekgbVar, bvvtVar2.c);
                                                bvvuVar.a((bvvt) bvvsVar.build());
                                                ((cifv) atwrVar4.l.b()).b(aufoVar5.b == 2 ? (audk) aufoVar5.c : audk.b, atrjVar3, ewxh.GROUP_FULL_STATE_NOTIFICATION);
                                                return cbcwVarI;
                                            }
                                        }, atwrVar3.c);
                                    }
                                }, atwrVar2.c);
                            }
                        };
                        eosc eoscVar = atwrVar.b;
                        return eijuVarF.i(eoozVar, eoscVar).e(atuf.class, new ejvr() { // from class: atwg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                eksl ekslVar = (eksl) ((eksl) atwr.a.j()).g((atuf) obj2);
                                ekslVar.X(cqnc.N, atwr.n(aufoVar2));
                                ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingGroupChatNotificationRequestHandler", "process", 188, "IncomingGroupChatNotificationRequestHandler.java")).q("Failed to retrieve self MSISDN");
                                return cbcw.m();
                            }
                        }, eoscVar);
                    }
                }, this.b);
                eieuVarK.b(eijuVarI);
                eieuVarK.close();
                return eijuVarI;
            } finally {
            }
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ParticipantsTable.BindData k(aubq aubqVar, atrj atrjVar) {
        aubq aubqVarC = atrjVar.c();
        brvp brvpVarF = bbbd.f(aubqVar.d);
        if (!aubqVar.equals(aubqVarC)) {
            brvpVarF.v(((bbca) this.r.b()).j(brvpVarF));
            this.q.e(brvpVarF, 3);
            return brvpVarF.a();
        }
        axcy axcyVarE = this.p.e(atrjVar.b());
        axcyVarE.getClass();
        brvpVarF.T(axcyVarE.e());
        brvpVarF.v(((bbca) this.r.b()).j(brvpVarF));
        return brvpVarF.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju l(atrj atrjVar, aufo aufoVar) {
        if (!this.n.a()) {
            return eijx.e(cbcw.i());
        }
        cbtr cbtrVar = this.o;
        if (!cbtrVar.c.a()) {
            return eijx.e(cbcw.i());
        }
        ekrw ekrwVarE = cbtr.a.e();
        ekrwVarE.X(eksq.a, "BugleE2ee");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/e2ee/group/update/EncryptionStatusGroupMetadataProcessor", "process", 54, "EncryptionStatusGroupMetadataProcessor.java")).q("Processing group metadata encryption status changes.");
        final ArrayList arrayList = new ArrayList();
        ekqg ekqgVarListIterator = ((ekph) cbtrVar.b).listIterator();
        while (ekqgVarListIterator.hasNext()) {
            arrayList.add(((cbtp) ekqgVarListIterator.next()).a(atrjVar, aufoVar));
        }
        return eijx.l(arrayList).a(new Callable() { // from class: cbtq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ArrayList<atav> arrayList2 = new ArrayList();
                ArrayList arrayList3 = arrayList;
                int size = arrayList3.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add((atav) eork.q((eiju) arrayList3.get(i)));
                }
                cbcw cbcwVarI = cbcw.i();
                for (atav atavVar : arrayList2) {
                    if (atavVar == atav.FAIL_NO_RETRY) {
                        return cbcw.k();
                    }
                    if (atavVar == atav.FAIL_RETRY) {
                        cbcwVarI = cbcw.m();
                    }
                }
                return cbcwVarI;
            }
        }, cbtrVar.d);
    }
}
